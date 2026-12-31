package sg.ec.movement;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.glfw.GLFW;
import sg.ec.BooleanSetting;
import sg.ec.ChatMessages;
import sg.ec.ElytraInventoryActions;
import sg.ec.EventListener;
import sg.ec.ModeSetting;
import sg.ec.Module;
import sg.ec.ModuleCategory;
import sg.ec.PacketReceiveEvent;
import sg.ec.PlayerTickEvent;
import sg.ec.Setting;
import sg.ec.SettingOption;
import sg.ec.SilentPacketSender;
import sg.ec.SliderSetting;
import sg.ec.TrackedInventoryActions;
import sg.mx.MultiPlayerGameModeAccessor;

/**
 * ElytraFly — полёт на элитре: порт ctln {@code ElytraPlus} (rage-модуль) в этот клиент целиком.
 *
 * <p>Режимы (ctln → glear):
 * <ul>
 *   <li>{@code FireWork} — ctln {@code FIRE_WORK} / {@code ElytraFlyBoost}: авто-экипировка элитры,
 *       пуск фейерверков из горячего слота ({@code fireSlot}) с тихим переключением слота,
 *       вращение в сторону движения + {@code rotate}, анти-кик, {@code ground-safe},
 *       {@code keep-flying}, {@code disable-on-flag}, {@code allow-fire-swap}.</li>
 *   <li>{@code Boost} — ctln {@code BOOST} / {@code ElytraFlyControl}: ванильный redeploy-цикл
 *       (без twoBee) либо 2b2t-техника {@code vanilla} (twoBee, по умолчанию выкл, как в ctln;
 *       включить для техники 2b2t): сервер откатывает (флаги — часть техники), клиент
 *       докопирует скорость. {@code lift} — вертикальный набор (бинд ctln → зажим пробела;
 *       X/Z обнуляются, движение по Y до +1.0, SetEntityData о позиции элитры глушится).
 *       {@code CruzeControl} + {@code ForceHeight}/{@code Height} + {@code MinUpSpeed} —
 *       удерживание высоты/круиз как в ctln.</li>
 *   <li>{@code Control} — ctln {@code CONTROL} / {@code ElytraFlyStrafe}: жёсткое задание скорости
 *       по вектору движения с ускорением {@code accelerateFactor}, {@code pitchControl}
 *       (вертикаль из pitch), glide-снижение {@code -0.08 * glide}.</li>
 *   <li>{@code Infinite} — ctln {@code INFINITE} / {@code ElytraFlyPlus}: циклы пикирование/набор
 *       по гистерезису 25↔150 км/ч ({@code infiniteMaxHeight} — ниже неё модуль не включится,
 *       сам выключится с сообщением, как ctln), raycast на 10 тиков вперёд → pitch -33°.</li>
 *   <li>{@code Packet} — ctln {@code PACKET} / {@code ElytraFlyGlide}: креативный полёт +
 *       re-assert START_FALL_FLYING каждый тик ({@code infDurability}), синтетические вертикали
 *       {@code ncpStrict} (Old/New/Motion), wobble при отсутствии ввода, обрезка малых скоростей,
 *       {@code stopOnGround}, {@code vertical} (±vertical по пробелу/шифту),
 *       скорость полёта {@code xzSpeed / 15} с разгоном {@code accelerate}.</li>
 *   <li>{@code SilentFireWork} — ctln {@code SILENT_FIRE_WORK} / {@code ElytraFlyFirework}:
 *       тихий взлёт (свап элитры на время взлёта, без открытия инвентаря), работают фейерверки
 *       из offhand ({@code offhandFirework}, обмен через SWAP 40 / три клика {@code altFireworkSwap}),
 *       {@code fireworkDelay}/{@code elytraDelay}, пауза при еде {@code pauseWhileEating},
 *       {@code minimizeClicks}, {@code stopMove} (Block — нет ввода → модуль молчит; Off/Timer —
 *       Timer непереносим, см. ниже), {@code pitchControl}, кастомная кривая ускорения
 *       {@code boost} + {@code customSpeed} + {@code degrees0..90} (ближайший узел по |pitch|).</li>
 * </ul>
 *
 * <p>Осознанные отличия от ctln (перенос невозможен без доработок glear):
 * <ul>
 *   <li>{@code TickService} (0.3× для InstantFly, 0.05 для StopMove Timer) в glear непереносим —
 *       slow-mo опущен; мгновенный рекаст (redeployDelay) и вся остальная механика сохранены.</li>
 *   <li>{@code FireWorkVelocityEvent}/{@code SetPoseEvent}/{@code PreElytraEvent} в glear не
 *       существуют. Кривая ускорения фейерверка ({@code boost}) применяется к движению каждый
 *       тик горения ракеты через те же формулы, что и у ctln; pitch самой ракеты не меняется.
 *       Pose-фильтр (STANDING) непереносим.</li>
 *   <li>INFINITE применяет pitch напрямую к игроку каждый тик (в ctln pitch подменялся только
 *       на время вычисления glide через события).</li>
 *   <li>STRAFE-нормализация ввода (ClientInputAccessor) отсутствует — косые страйфы идут как есть.</li>
 *   <li>{@code ground-safe} в ctln — анти-кик над землёй (y = 0.42); здесь так же.</li>
 *   <li>Дефолты приведены к ctln ({@code factor} 1.5, {@code maxSpeed} 2.5). Техника накопления
 *       скорости работает и с ними — просто медленнее, чем при 5.86/6.0.</li>
 * </ul>
 */
public final class ElytraFlyModule extends Module {
   private static final String MODULE_NAME = new String("ElytraFly");
   private static final String MODULE_DESCRIPTION = new String("Полёт на элитре без фейерверков и с ними (порт ctln ElytraPlus)");

   private static final String LABEL_MODE = new String("Режим");
   private static final String LABEL_TWOBEE = new String("Vanilla (2b2t)");
   private static final String LABEL_LIFT = new String("Lift (подъём, пробел)");
   private static final String LABEL_ONLY_SPACE = new String("Только пробел");
   private static final String LABEL_CRUISE = new String("Круиз-контроль");
   private static final String LABEL_FORCE_HEIGHT = new String("Фиксировать высоту");
   private static final String LABEL_MANUAL_HEIGHT = new String("Высота");
   private static final String LABEL_MIN_UP_SPEED = new String("Мин. скорость для набора");
   private static final String LABEL_FACTOR = new String("Фактор");
   private static final String LABEL_UP_SPEED = new String("Скорость вверх");
   private static final String LABEL_GLIDE = new String("Скольжение (glide)");
   private static final String LABEL_DOWN_SPEED = new String("Скорость вниз (Shift)");
   private static final String LABEL_STOP_MOTION = new String("Сброс перед redeploy");
   private static final String LABEL_REDEPLOY_INTERVAL = new String("Интервал redeploy, с");
   private static final String LABEL_REDEPLOY_TIMEOUT = new String("Таймаут redeploy, с");
   private static final String LABEL_REDEPLOY_DELAY = new String("Задержка redeploy, с");
   private static final String LABEL_INSTANT_FLY = new String("InstantFly");
   private static final String LABEL_SPEED_LIMIT = new String("Лимит скорости");
   private static final String LABEL_LIMIT_SPEED = new String("LimitSpeed (выброс, bps)");
   private static final String LABEL_MAX_SPEED = new String("Макс. скорость, б/т");
   private static final String LABEL_XZ_SPEED = new String("Скорость (XZ)");
   private static final String LABEL_ACCELERATION = new String("Разгон");
   private static final String LABEL_ACCELERATE_FACTOR = new String("Фактор разгона");
   private static final String LABEL_PITCH_CONTROL = new String("Pitch-контроль");
   private static final String LABEL_INFINITE_MAX_HEIGHT = new String("Инфинит. мин. высота");
   private static final String LABEL_Y_SPEED = new String("Вертикальная скорость");
   private static final String LABEL_FIRE_SLOT = new String("Слот фейерверка");
   private static final String LABEL_FIRE_DELAY = new String("Задержка фейерверка, с");
   private static final String LABEL_ANTI_KICK = new String("AntiKick");
   private static final String LABEL_ROTATE = new String("Поворот (pitch/yaw)");
   private static final String LABEL_GROUND_SAFE = new String("GroundSafe");
   private static final String LABEL_KEEP_FLYING = new String("Не сбрасывать скорость");
   private static final String LABEL_DISABLE_ON_FLAG = new String("Выкл при флаге");
   private static final String LABEL_ALLOW_FIRE_SWAP = new String("Авто-перенос фейерверков");
   private static final String LABEL_STOP_ON_GROUND = new String("Пауза на земле");
   private static final String LABEL_INF_DURABILITY = new String("Бесконечная прочность");
   private static final String LABEL_VERTICAL = new String("Вертикаль");
   private static final String LABEL_NCP_STRICT = new String("NCP-strict");
   private static final String LABEL_STOP_MOVE = new String("StopMove");
   private static final String LABEL_ELYTRA_DELAY = new String("Задержка элитры, тики");
   private static final String LABEL_FIREWORK_DELAY = new String("Задержка фейерверка, тики");
   private static final String LABEL_OFFHAND_FIREWORK = new String("Фейерверк в offhand");
   private static final String LABEL_ALT_FIREWORK_SWAP = new String("Альт. свап фейерверка");
   private static final String LABEL_PAUSE_WHILE_EATING = new String("Пауза при еде");
   private static final String LABEL_MINIMIZE_CLICKS = new String("Минимум кликов");
   private static final String LABEL_BOOST = new String("Буст скорость");
   private static final String LABEL_CUSTOM_SPEED = new String("Своя скорость по углам");

   private static final String MODE_BOOST = new String("Boost");
   private static final String MODE_CONTROL = new String("Control");
   private static final String MODE_INFINITE = new String("Infinite");
   private static final String MODE_FIREWORK = new String("FireWork");
   private static final String MODE_SILENT_FIREWORK = new String("SilentFireWork");
   private static final String MODE_PACKET = new String("Packet");

   private static final String ANTIKICK_JITTER = new String("Jitter");
   private static final String ANTIKICK_GLIDE = new String("Glide");
   private static final String ANTIKICK_OFF = new String("Off");

   private static final String NCP_OFF = new String("Off");
   private static final String NCP_OLD = new String("Old");
   private static final String NCP_NEW = new String("New");
   private static final String NCP_MOTION = new String("Motion");

   private static final String STOP_MOVE_BLOCK = new String("Block");
   private static final String STOP_MOVE_TIMER = new String("Timer");
   private static final String STOP_MOVE_OFF = new String("Off");

   /** Flying speed vanilla uses for creative flight; Packet mode restores it on disable. */
   private static final float STANDARD_FLYING_SPEED = 0.05F;
   /** ctln divides its XZ-speed slider by 15 to obtain a flying speed. */
   private static final float FLYING_SPEED_DIVISOR = 15.0F;
   private static final double NCP_NEW_Y = -1.0000889E-12;
   private static final double NCP_MOTION_Y = -4.0003556E-12;
   private static final double NCP_OLD_Y_BASE = 2.0E-4;
   private static final double NCP_OLD_Y_JITTER = 1.0E-6;
   private static final double WOBBLE_RADIUS = 0.12;
   private static final float WOBBLE_STEP_DEGREES = 4.5F;
   private static final int WOBBLE_PERIOD = 80;
   /** ctln stopped applying the wobble below this horizontal speed. */
   private static final double WOBBLE_MAX_SPEED = 0.121;
   /** xZ slider grows by 9 per tick (ctln byteValue3); ramp normalizes at 100. */
   private static final float RAMP_STEP = 9.0F;
   private static final float RAMP_MAX = 100.0F;

   /** Nearest-key lookup curve used by {@code boost} when {@code customSpeed} is off (ctln's static table). */
   private static final float[] BOOST_CURVE_DEGREES = {0.0F, 5.0F, 10.0F, 15.0F, 20.0F, 25.0F, 30.0F, 35.0F, 40.0F, 45.0F, 50.0F, 55.0F, 60.0F, 65.0F, 70.0F, 75.0F, 80.0F, 85.0F, 90.0F};
   private static final float[] BOOST_CURVE_DEFAULT = {0.155F, 0.16F, 0.19F, 0.22F, 0.22F, 0.27F, 0.28F, 0.34F, 0.37F, 0.37F, 0.34F, 0.34F, 0.2F, 0.18F, 0.16F, 0.16F, 0.13F, 0.13F, 0.13F};
   /** Rocket burn length in ticks after which {@code boost} stops applying. */
   private static final int FIREWORK_BOOST_TICKS = 30;
   private static final int LOOKAHEAD_RAYCAST_TICKS = 10;

   // ==================== Settings ====================

   private final ModeSetting modeSetting = new ModeSetting(LABEL_MODE,
      new SettingOption(MODE_FIREWORK), new SettingOption(MODE_BOOST), new SettingOption(MODE_CONTROL),
      new SettingOption(MODE_INFINITE), new SettingOption(MODE_PACKET), new SettingOption(MODE_SILENT_FIREWORK));

   // ==================== BOOST (ctln BOOST / ElytraFlyControl) ====================
   private final BooleanSetting twoBee = new BooleanSetting(LABEL_TWOBEE, false)
      .visibleWhen(() -> this.modeSetting.is(MODE_BOOST));
   private final BooleanSetting lift = new BooleanSetting(LABEL_LIFT, false)
      .visibleWhen(() -> this.modeSetting.is(MODE_BOOST) && this.twoBee.getValue());
   private final BooleanSetting onlySpace = new BooleanSetting(LABEL_ONLY_SPACE, true)
      .visibleWhen(() -> this.modeSetting.is(MODE_BOOST) && this.twoBee.getValue());
   private final BooleanSetting cruiseControl = new BooleanSetting(LABEL_CRUISE, false)
      .visibleWhen(() -> this.modeSetting.is(MODE_BOOST));
   private final BooleanSetting forceHeight = new BooleanSetting(LABEL_FORCE_HEIGHT, false)
      .visibleWhen(() -> this.modeSetting.is(MODE_BOOST) && this.cruiseControl.getValue());
   private final SliderSetting manualHeight = new SliderSetting(LABEL_MANUAL_HEIGHT, 121.0F, 1.0F, 256.0F)
      .withStep(1.0F)
      .visibleWhen(() -> this.modeSetting.is(MODE_BOOST) && this.cruiseControl.getValue() && this.forceHeight.getValue());
   private final SliderSetting minUpSpeed = new SliderSetting(LABEL_MIN_UP_SPEED, 0.5F, 0.1F, 5.0F)
      .withStep(0.1F)
      .visibleWhen(() -> this.modeSetting.is(MODE_BOOST) && this.cruiseControl.getValue());
   private final SliderSetting factor = new SliderSetting(LABEL_FACTOR, 1.5F, 0.1F, 50.0F)
      .withStep(0.01F)
      .visibleWhen(() -> this.modeSetting.is(MODE_BOOST));
   private final SliderSetting upSpeed = new SliderSetting(LABEL_UP_SPEED, 1.0F, 0.01F, 5.0F)
      .withStep(0.01F)
      .visibleWhen(() -> this.modeSetting.is(MODE_CONTROL) || (this.modeSetting.is(MODE_BOOST) && !this.twoBee.getValue()));
   private final SliderSetting glide = new SliderSetting(LABEL_GLIDE, 1.0F, 0.0F, 2.0F)
      .withStep(0.01F)
      .visibleWhen(() -> this.modeSetting.is(MODE_CONTROL) || (this.modeSetting.is(MODE_BOOST) && !this.twoBee.getValue()));
   private final BooleanSetting stopMotion = new BooleanSetting(LABEL_STOP_MOTION, true)
      .visibleWhen(() -> this.modeSetting.is(MODE_BOOST) && !this.twoBee.getValue());
   private final SliderSetting redeployInterval = new SliderSetting(LABEL_REDEPLOY_INTERVAL, 1.0F, 0.1F, 5.0F)
      .withStep(0.1F)
      .visibleWhen(() -> this.modeSetting.is(MODE_BOOST));
   private final SliderSetting redeployTimeout = new SliderSetting(LABEL_REDEPLOY_TIMEOUT, 5.0F, 0.1F, 20.0F)
      .withStep(0.1F)
      .visibleWhen(() -> this.modeSetting.is(MODE_BOOST) && !this.twoBee.getValue());
   private final SliderSetting redeployDelay = new SliderSetting(LABEL_REDEPLOY_DELAY, 0.5F, 0.1F, 1.0F)
      .withStep(0.1F)
      .visibleWhen(() -> this.modeSetting.is(MODE_CONTROL) || (this.modeSetting.is(MODE_BOOST) && !this.twoBee.getValue()));
   private final BooleanSetting instantFly = new BooleanSetting(LABEL_INSTANT_FLY, true)
      .visibleWhen(() -> this.modeSetting.is(MODE_CONTROL) || (this.modeSetting.is(MODE_BOOST) && !this.twoBee.getValue()));
   private final BooleanSetting speedLimit = new BooleanSetting(LABEL_SPEED_LIMIT, true)
      .visibleWhen(() -> this.modeSetting.is(MODE_BOOST));
   private final SliderSetting maxSpeed = new SliderSetting(LABEL_MAX_SPEED, 2.5F, 0.1F, 10.0F)
      .withStep(0.1F)
      .visibleWhen(() -> this.modeSetting.is(MODE_BOOST) && this.speedLimit.getValue());

   // ==================== CONTROL (ctln CONTROL / ElytraFlyStrafe) ====================
   private final SliderSetting xzSpeed = new SliderSetting(LABEL_XZ_SPEED, 1.55F, 0.1F, 10.0F)
      .withStep(0.05F)
      .visibleWhen(() -> this.modeSetting.is(MODE_CONTROL) || this.modeSetting.is(MODE_FIREWORK) || this.modeSetting.is(MODE_PACKET));
   private final SliderSetting downSpeed = new SliderSetting(LABEL_DOWN_SPEED, 1.0F, 0.01F, 5.0F)
      .withStep(0.01F)
      .visibleWhen(() -> this.modeSetting.is(MODE_CONTROL));
   private final BooleanSetting acceleration = new BooleanSetting(LABEL_ACCELERATION, false)
      .visibleWhen(() -> this.modeSetting.is(MODE_CONTROL) || this.modeSetting.is(MODE_PACKET));
   private final SliderSetting accelerateFactor = new SliderSetting(LABEL_ACCELERATE_FACTOR, 9.0F, 0.1F, 10.0F)
      .withStep(0.1F)
      .visibleWhen(() -> (this.modeSetting.is(MODE_CONTROL) || this.modeSetting.is(MODE_PACKET)) && this.acceleration.getValue());
   private final BooleanSetting pitchControl = new BooleanSetting(LABEL_PITCH_CONTROL, false)
      .visibleWhen(() -> this.modeSetting.is(MODE_CONTROL) || this.modeSetting.is(MODE_SILENT_FIREWORK));
   // CONTROL only: caps the horizontal speed released when the module is switched off (the "burst"),
   // so Vulcan does not see an impossible speed. 0 disables the limiter.
   private final SliderSetting limitSpeed = new SliderSetting(LABEL_LIMIT_SPEED, 36.0F, 0.0F, 200.0F)
      .withStep(1.0F)
      .visibleWhen(() -> this.modeSetting.is(MODE_CONTROL));

   // ==================== INFINITE (ctln INFINITE / ElytraFlyPlus) ====================
   private final SliderSetting infiniteMaxHeight = new SliderSetting(LABEL_INFINITE_MAX_HEIGHT, 200.0F, 50.0F, 360.0F)
      .withStep(1.0F)
      .visibleWhen(() -> this.modeSetting.is(MODE_INFINITE));

   // ==================== FIREWORK (ctln FIRE_WORK / ElytraFlyBoost) ====================
   private final SliderSetting ySpeed = new SliderSetting(LABEL_Y_SPEED, 0.47F, 0.0F, 2.0F)
      .withStep(0.01F)
      .visibleWhen(() -> this.modeSetting.is(MODE_FIREWORK) || (this.modeSetting.is(MODE_PACKET) && this.vertical.getValue()));
   private final SliderSetting fireSlot = new SliderSetting(LABEL_FIRE_SLOT, 1.0F, 1.0F, 9.0F)
      .withStep(1.0F)
      .visibleWhen(() -> this.modeSetting.is(MODE_FIREWORK));
   private final SliderSetting fireDelay = new SliderSetting(LABEL_FIRE_DELAY, 1.5F, 0.0F, 1.5F)
      .withStep(0.1F)
      .visibleWhen(() -> this.modeSetting.is(MODE_FIREWORK));
   private final ModeSetting antiKick = new ModeSetting(LABEL_ANTI_KICK,
      new SettingOption(ANTIKICK_JITTER), new SettingOption(ANTIKICK_GLIDE), new SettingOption(ANTIKICK_OFF))
      .visibleWhen(() -> this.modeSetting.is(MODE_FIREWORK));
   private final BooleanSetting rotate = new BooleanSetting(LABEL_ROTATE, true)
      .visibleWhen(() -> this.modeSetting.is(MODE_FIREWORK));
   private final BooleanSetting groundSafe = new BooleanSetting(LABEL_GROUND_SAFE, false)
      .visibleWhen(() -> this.modeSetting.is(MODE_FIREWORK));
   private final BooleanSetting keepFlying = new BooleanSetting(LABEL_KEEP_FLYING, false)
      .visibleWhen(() -> this.modeSetting.is(MODE_FIREWORK));
   private final BooleanSetting disableOnFlag = new BooleanSetting(LABEL_DISABLE_ON_FLAG, false)
      .visibleWhen(() -> this.modeSetting.is(MODE_FIREWORK));
   private final BooleanSetting allowFireSwap = new BooleanSetting(LABEL_ALLOW_FIRE_SWAP, false)
      .visibleWhen(() -> this.modeSetting.is(MODE_FIREWORK));

   // ==================== PACKET (ctln PACKET / ElytraFlyGlide) ====================
   private final BooleanSetting stopOnGround = new BooleanSetting(LABEL_STOP_ON_GROUND, false)
      .visibleWhen(() -> this.modeSetting.is(MODE_PACKET));
   private final BooleanSetting infDurability = new BooleanSetting(LABEL_INF_DURABILITY, true)
      .visibleWhen(() -> this.modeSetting.is(MODE_PACKET));
   private final BooleanSetting vertical = new BooleanSetting(LABEL_VERTICAL, false)
      .visibleWhen(() -> this.modeSetting.is(MODE_PACKET));
   private final ModeSetting ncpStrict = new ModeSetting(LABEL_NCP_STRICT,
      new SettingOption(NCP_OFF), new SettingOption(NCP_OLD), new SettingOption(NCP_NEW), new SettingOption(NCP_MOTION))
      .visibleWhen(() -> this.modeSetting.is(MODE_PACKET));

   // ==================== SILENT FIREWORK (ctln SILENT_FIRE_WORK / ElytraFlyFirework) ====================
   private final ModeSetting stopMove = new ModeSetting(LABEL_STOP_MOVE,
      new SettingOption(STOP_MOVE_BLOCK), new SettingOption(STOP_MOVE_TIMER), new SettingOption(STOP_MOVE_OFF))
      .visibleWhen(() -> this.modeSetting.is(MODE_SILENT_FIREWORK));
   private final SliderSetting elytraDelay = new SliderSetting(LABEL_ELYTRA_DELAY, 2.0F, 0.0F, 40.0F)
      .withStep(1.0F)
      .visibleWhen(() -> this.modeSetting.is(MODE_SILENT_FIREWORK));
   private final SliderSetting fireworkDelay = new SliderSetting(LABEL_FIREWORK_DELAY, 8.0F, 0.0F, 40.0F)
      .withStep(1.0F)
      .visibleWhen(() -> this.modeSetting.is(MODE_SILENT_FIREWORK));
   private final BooleanSetting offhandFirework = new BooleanSetting(LABEL_OFFHAND_FIREWORK, true)
      .visibleWhen(() -> this.modeSetting.is(MODE_SILENT_FIREWORK));
   private final BooleanSetting altFireworkSwap = new BooleanSetting(LABEL_ALT_FIREWORK_SWAP, false)
      .visibleWhen(() -> this.modeSetting.is(MODE_SILENT_FIREWORK) && this.offhandFirework.getValue());
   private final BooleanSetting pauseWhileEating = new BooleanSetting(LABEL_PAUSE_WHILE_EATING, true)
      .visibleWhen(() -> this.modeSetting.is(MODE_SILENT_FIREWORK));
   private final BooleanSetting minimizeClicks = new BooleanSetting(LABEL_MINIMIZE_CLICKS, false)
      .visibleWhen(() -> this.modeSetting.is(MODE_SILENT_FIREWORK));
   private final BooleanSetting boost = new BooleanSetting(LABEL_BOOST, false)
      .visibleWhen(() -> this.modeSetting.is(MODE_SILENT_FIREWORK));
   private final BooleanSetting customSpeed = new BooleanSetting(LABEL_CUSTOM_SPEED, false)
      .visibleWhen(() -> this.modeSetting.is(MODE_SILENT_FIREWORK) && this.boost.getValue());

   private final SliderSetting degrees0 = this.degreesSlider("0", 0);
   private final SliderSetting degrees5 = this.degreesSlider("5", 5);
   private final SliderSetting degrees10 = this.degreesSlider("10", 10);
   private final SliderSetting degrees15 = this.degreesSlider("15", 15);
   private final SliderSetting degrees20 = this.degreesSlider("20", 20);
   private final SliderSetting degrees25 = this.degreesSlider("25", 25);
   private final SliderSetting degrees30 = this.degreesSlider("30", 30);
   private final SliderSetting degrees35 = this.degreesSlider("35", 35);
   private final SliderSetting degrees40 = this.degreesSlider("40", 40);
   private final SliderSetting degrees45 = this.degreesSlider("45", 45);
   private final SliderSetting degrees50 = this.degreesSlider("50", 50);
   private final SliderSetting degrees55 = this.degreesSlider("55", 55);
   private final SliderSetting degrees60 = this.degreesSlider("60", 60);
   private final SliderSetting degrees65 = this.degreesSlider("65", 65);
   private final SliderSetting degrees70 = this.degreesSlider("70", 70);
   private final SliderSetting degrees75 = this.degreesSlider("75", 75);
   private final SliderSetting degrees80 = this.degreesSlider("80", 80);
   private final SliderSetting degrees85 = this.degreesSlider("85", 85);
   private final SliderSetting degrees90 = this.degreesSlider("90", 90);

   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;

   // ==================== Runtime state ====================
   private int glideStartTick = Integer.MIN_VALUE;
   private int lastRedeployTick = Integer.MIN_VALUE;
   private int lastRedeployTimeoutTick = Integer.MIN_VALUE;
   private int lastElytraSwapTick = Integer.MIN_VALUE;
   private int lastFireworkTick = Integer.MIN_VALUE;
   private int forcedJumpTicks;
   private int fireworkBoostTicks;
   private long lastRocketFireAt;
   private long liftStartMillis;
   private double fallAccum;
   private float xzRamp;
   private float yRamp;
   private float controlRamp;
   private float infinitePitch;
   private boolean infiniteDiving;
   private float cruiseHeight;
   private boolean cruiseHeightInitialized;
   private boolean recastSent;
   private boolean fireworkArmed;
   private boolean liftActive;
   private boolean autoEquippedElytra;
   private int elytraOriginMenuSlot = -1;
   /** True while a silent elytra swap is active, so onDisable() can reverse the fire-slot rocket move (ctln update5). */
   private boolean fireSwapActive;
   private int fireSwapOriginMenuSlot = -1;
   private boolean warnedNoElytra;
   private boolean warnedNoFireworks;
   private int lastWarnBlockedTick = Integer.MIN_VALUE;
   /** ctln disables INFINITE below the minimum height; the actual disable() happens on the first tick (enable() registers listeners after onEnable() returns). */
   private boolean pendingDisable;

   public ElytraFlyModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.playerTickEventListener = this::onPlayerTick;
      this.packetReceiveEventListener = this::onPacketReceive;
      this.addSettings(new Setting[]{this.modeSetting,
         this.twoBee, this.lift, this.onlySpace, this.cruiseControl, this.forceHeight, this.manualHeight,
         this.minUpSpeed, this.factor, this.upSpeed, this.glide, this.stopMotion,
         this.redeployInterval, this.redeployTimeout, this.redeployDelay, this.instantFly,
         this.speedLimit, this.maxSpeed,
         this.xzSpeed, this.downSpeed, this.acceleration, this.accelerateFactor, this.pitchControl,
         this.limitSpeed,
         this.infiniteMaxHeight,
         this.ySpeed, this.fireSlot, this.fireDelay, this.antiKick, this.rotate,
         this.groundSafe, this.keepFlying, this.disableOnFlag, this.allowFireSwap,
         this.stopOnGround, this.infDurability, this.vertical, this.ncpStrict,
         this.stopMove, this.elytraDelay, this.fireworkDelay, this.offhandFirework, this.altFireworkSwap,
         this.pauseWhileEating, this.minimizeClicks, this.boost, this.customSpeed,
         this.degrees0, this.degrees5, this.degrees10, this.degrees15, this.degrees20, this.degrees25, this.degrees30,
         this.degrees35, this.degrees40, this.degrees45, this.degrees50, this.degrees55, this.degrees60, this.degrees65,
         this.degrees70, this.degrees75, this.degrees80, this.degrees85, this.degrees90});
   }

   private SliderSetting degreesSlider(String degrees, int ignored) {
      return new SliderSetting(new String("Скорость при " + degrees + "°"), 0.15F, 0.0F, 1.0F)
         .withStep(0.01F)
         .visibleWhen(() -> this.modeSetting.is(MODE_SILENT_FIREWORK) && this.boost.getValue() && this.customSpeed.getValue());
   }

   @Override
   public void onEnable() {
      this.glideStartTick = Integer.MIN_VALUE;
      this.lastRedeployTick = Integer.MIN_VALUE;
      this.lastRedeployTimeoutTick = Integer.MIN_VALUE;
      this.lastElytraSwapTick = Integer.MIN_VALUE;
      this.lastFireworkTick = Integer.MIN_VALUE;
      this.forcedJumpTicks = 0;
      this.fireworkBoostTicks = 0;
      this.lastRocketFireAt = 0L;
      this.liftStartMillis = -1L;
      this.fallAccum = 0.0D;
      this.xzRamp = 0.0F;
      this.yRamp = 0.0F;
      this.controlRamp = 0.0F;
      this.infinitePitch = 0.0F;
      this.infiniteDiving = false;
      this.cruiseHeightInitialized = false;
      this.recastSent = false;
      this.fireworkArmed = false;
      this.liftActive = false;
      this.autoEquippedElytra = false;
      this.elytraOriginMenuSlot = -1;
      this.fireSwapActive = false;
      this.fireSwapOriginMenuSlot = -1;
      this.warnedNoElytra = false;
      this.warnedNoFireworks = false;
      this.pendingDisable = false;
      if (MC.player != null) {
         this.cruiseHeight = (float)MC.player.getY();
         if (this.modeSetting.is(MODE_INFINITE) && MC.player.getY() < this.infiniteMaxHeight.getValue()) {
            // ctln disables INFINITE below the minimum height where the dive/climb cycle works.
            ChatMessages.show("ElytraFly: нужен старт выше " + this.infiniteMaxHeight.getValue().intValue() + " блоков");
            this.pendingDisable = true;
         }
      }
   }

   @Override
   public void onDisable() {
      if (MC.player != null) {
         // Packet mode leaves creative flight behind, like ctln's update2().
         Abilities abilities = MC.player.getAbilities();
         abilities.flying = false;
         abilities.setFlyingSpeed(STANDARD_FLYING_SPEED);
         // Undo any pending fire-slot rocket move regardless of the mode we are in now.
         this.restoreFireSlotSwap();
         if (this.modeSetting.is(MODE_FIREWORK)) {
            if (this.keepFlying.getValue()) {
               // ctln: keep the accumulated motion, re-assert the glide state server-side,
               // leave the elytra equipped and the motion untouched.
               if (MC.player.connection != null) {
                  MC.player.connection.send(new ServerboundPlayerCommandPacket(MC.player, Action.START_FALL_FLYING));
               }
            } else {
               Vec3 motion = MC.player.getDeltaMovement();
               MC.player.setDeltaMovement(0.0, motion.y, 0.0);
               if (MC.player.connection != null) {
                  MC.player.connection.send(new ServerboundPlayerCommandPacket(MC.player, Action.START_FALL_FLYING));
               }
               this.restoreChestplate();
            }
         } else {
            if (this.modeSetting.is(MODE_CONTROL)) {
               this.limitBurstSpeed();
            }
            this.restoreChestplate();
         }
      }
      this.glideStartTick = Integer.MIN_VALUE;
      this.forcedJumpTicks = 0;
      this.fireworkBoostTicks = 0;
      this.fallAccum = 0.0D;
      this.xzRamp = 0.0F;
      this.yRamp = 0.0F;
      this.controlRamp = 0.0F;
      this.infinitePitch = 0.0F;
      this.infiniteDiving = false;
      this.recastSent = false;
      this.fireworkArmed = false;
      this.liftActive = false;
      this.liftStartMillis = -1L;
      this.autoEquippedElytra = false;
      this.elytraOriginMenuSlot = -1;
      this.fireSwapActive = false;
      this.fireSwapOriginMenuSlot = -1;
   }

   // ==================== Tick dispatch ====================

   private void onPlayerTick(PlayerTickEvent event) {
      if (this.pendingDisable) {
         this.pendingDisable = false;
         this.disable();
         return;
      }

      if (MC.player == null || MC.level == null) {
         return;
      }

      // Glide tracking shared by all modes.
      boolean gliding = MC.player.isFallFlying();
      if (gliding && this.glideStartTick == Integer.MIN_VALUE) {
         this.glideStartTick = MC.player.tickCount;
      } else if (!gliding) {
         this.glideStartTick = Integer.MIN_VALUE;
      }

      // Accumulated fall distance (ctln WorldUtil.amount3): only while airborne and descending.
      boolean inLiquid = MC.player.isInWater() || MC.player.isInLava();
      if (!MC.player.onGround() && !inLiquid && MC.player.getDeltaMovement().y < 0.0) {
         this.fallAccum += -MC.player.getDeltaMovement().y;
      } else {
         this.fallAccum = 0.0;
      }

      // Release the forced jump (SilentFireWork takeoff assist) once its 3 ticks are up.
      if (this.forcedJumpTicks > 0) {
         this.forcedJumpTicks--;
         if (this.forcedJumpTicks == 0) {
            // ctln only lets go of the forced jump when the user is not physically holding Space.
            if (GLFW.glfwGetKey(MC.getWindow().handle(), GLFW.GLFW_KEY_SPACE) != GLFW.GLFW_PRESS) {
               MC.options.keyJump.setDown(false);
            }
         }
      }

      if (this.modeSetting.is(MODE_BOOST)) {
         this.tickBoost();
      } else if (this.modeSetting.is(MODE_CONTROL)) {
         this.tickControl();
      } else if (this.modeSetting.is(MODE_INFINITE)) {
         this.tickInfinite();
      } else if (this.modeSetting.is(MODE_FIREWORK)) {
         this.tickFirework();
      } else if (this.modeSetting.is(MODE_SILENT_FIREWORK)) {
         this.tickSilentFirework();
      } else if (this.modeSetting.is(MODE_PACKET)) {
         this.tickPacket();
      }
   }

   private int glideTicks() {
      return this.glideStartTick == Integer.MIN_VALUE ? 0 : MC.player.tickCount - this.glideStartTick;
   }

   private boolean hasElytraEquipped() {
      return MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
   }

   private boolean isValidElytra(ItemStack stack) {
      return stack.is(Items.ELYTRA) && stack.getMaxDamage() > 0 && stack.getDamageValue() < stack.getMaxDamage() - 1;
   }

   private boolean isInputMoving() {
      Vec2 move = MC.player.input.getMoveVector();
      return move.y != 0.0F || move.x != 0.0F;
   }

   /** Kilometres per hour measured from the actual per-tick position deltas (ctln WorldUtil.amount * 72). */
   private double horizontalSpeedKmh() {
      return Math.hypot(MC.player.getX() - MC.player.xo, MC.player.getZ() - MC.player.zo) * 72.0;
   }

   /** True while the given redeploy gate (in ticks) has elapsed. */
   private boolean redeployElapsed(int sinceTick, float seconds, float factor) {
      int ticks = Math.max(1, Math.round(seconds * factor));
      return sinceTick == Integer.MIN_VALUE || MC.player.tickCount - sinceTick >= ticks;
   }

   private boolean redeployIntervalElapsed() {
      // ctln tests 2000 * redeploy-interval milliseconds.
      return this.redeployElapsed(this.lastRedeployTick, this.redeployInterval.getValue(), 40.0F);
   }

   private boolean redeployTimeoutElapsed() {
      // ctln tests 1000 * redeploy-timeout milliseconds.
      return this.redeployElapsed(this.lastRedeployTimeoutTick, this.redeployTimeout.getValue(), 20.0F);
   }

   private boolean redeployDelayElapsed() {
      // ctln tests 1000 * redeploy-delay milliseconds.
      return this.redeployElapsed(this.lastRedeployTick, this.redeployDelay.getValue(), 20.0F);
   }

   private void sendStartFallFlying() {
      if (MC.player.connection != null) {
         MC.player.connection.send(new ServerboundPlayerCommandPacket(MC.player, Action.START_FALL_FLYING));
      }
   }

   private void startFallFlying() {
      MC.player.startFallFlying();
      this.sendStartFallFlying();
   }

   /**
    * Shared instant-recast used by BOOST and CONTROL (ctln onPreSync): re-sends START_FALL_FLYING
    * when the glide state dropped mid-air and we were grounded at some point since the last recast.
    */
   private void tickInstantRecast() {
      if (MC.player.onGround()) {
         this.recastSent = true;
         return;
      }

      if (MC.player.isFallFlying() || !this.instantFly.getValue() || this.fallAccum <= 0.0) {
         return;
      }

      if (!this.recastSent) {
         return;
      }

      if (MC.player.getDeltaMovement().y >= 0.0) {
         return;
      }

      if (!this.redeployDelayElapsed()) {
         return;
      }

      this.lastRedeployTick = MC.player.tickCount;
      this.sendStartFallFlying();
      this.recastSent = false;
   }

   /** Movement-vector with diagonal normalization (ctln WorldUtil.computeAmounts). */
   private double[] forward(double speed) {
      float moveForward = MC.player.input.getMoveVector().y;
      float strafe = MC.player.input.getMoveVector().x;
      float yaw = MC.player.getYRot();

      if (moveForward == 0.0F && strafe == 0.0F) {
         return new double[]{0.0, 0.0};
      }

      if (moveForward != 0.0F) {
         if (strafe > 0.0F) {
            yaw += moveForward > 0.0F ? -45.0F : 45.0F;
         } else if (strafe < 0.0F) {
            yaw += moveForward > 0.0F ? 45.0F : -45.0F;
         }
         strafe = 0.0F;
         moveForward = moveForward > 0.0F ? 1.0F : -1.0F;
      }

      double sin = Math.sin(Math.toRadians(yaw + 90.0F));
      double cos = Math.cos(Math.toRadians(yaw + 90.0F));
      return new double[]{
         moveForward * speed * cos + strafe * speed * sin,
         moveForward * speed * sin - strafe * speed * cos
      };
   }

   /** Movement heading in degrees (ctln WorldUtil.getAmount6), for the rotation spoof. */
   private float inputHeadingYaw() {
      float moveForward = MC.player.input.getMoveVector().y;
      float strafe = MC.player.input.getMoveVector().x;
      float yaw = MC.player.getYRot();
      if (moveForward == 0.0F && strafe == 0.0F) {
         return yaw;
      }
      if (strafe > 0.0F) {
         if (moveForward > 0.0F) {
            yaw -= 45.0F;
         } else if (moveForward == 0.0F) {
            yaw -= 90.0F;
         } else {
            yaw -= 135.0F;
         }
      } else if (strafe < 0.0F) {
         if (moveForward > 0.0F) {
            yaw += 45.0F;
         } else if (moveForward == 0.0F) {
            yaw += 90.0F;
         } else {
            yaw += 135.0F;
         }
      } else if (moveForward < 0.0F) {
         yaw += 180.0F;
      }
      return yaw;
   }

   // ==================== BOOST ====================

   private void tickBoost() {
      boolean twoBee = this.twoBee.getValue();
      // ctln's onPreSync (instant recast) is skipped entirely in twoBee — the 2b2t technique expects the server to drop the glide.
      if (!twoBee) {
         this.tickInstantRecast();
      }

      this.handleCruiseControl();

      ItemStack chest = MC.player.getItemBySlot(EquipmentSlot.CHEST);
      if (!chest.is(Items.ELYTRA) || !MC.player.isFallFlying() || MC.player.isInWater() || MC.player.isInLava()) {
         this.liftActive = false;
         return;
      }

      float moveForward = MC.player.input.getMoveVector().y;
      Vec3 velocity = MC.player.getDeltaMovement();
      double[] motion = {velocity.x, velocity.y, velocity.z};
      double factor = this.factor.getValue();

      if (this.cruiseControl.getValue()) {
         double speed = Math.hypot(motion[0], motion[2]);
         if (twoBee) {
            if (speed >= this.minUpSpeed.getValue()) {
               double degrees = Math.toDegrees(Math.atan2((this.cruiseHeight - MC.player.getY()) * -1.0, 10.0));
               MC.player.setXRot((float)Mth.clamp(Mth.wrapDegrees(degrees), -50.0, 50.0));
            } else {
               MC.player.setXRot(0.25F);
            }
         } else if (speed >= this.minUpSpeed.getValue() && this.redeployIntervalElapsed()) {
            double heightPercent = 1.0 - Math.sqrt(Mth.clamp(speed / 1.7, 0.0, 1.0));
            double value2 = -(44.4 * heightPercent + 0.6);
            double amount23 = (this.cruiseHeight + 1.0 - MC.player.getY()) * 2.0;
            double signum = -Math.toDegrees(Math.atan2(Math.abs(amount23), speed * 30.0)) * Math.signum(amount23);
            MC.player.setXRot((float)(value2 + (signum - value2) * Mth.clamp(Math.abs(amount23), 0.0, 1.0)));
         } else {
            MC.player.setXRot(0.25F);
            moveForward = 1.0F;
         }
      }

      if (twoBee) {
         boolean trigger = MC.options.keyJump.isDown() || !this.onlySpace.getValue() || this.cruiseControl.getValue();
         if (trigger) {
            double[] added = this.forwardWithoutStrafe(factor / 10.0);
            motion[0] += added[0];
            motion[1] += 0.003;
            motion[2] += added[1];
         }
      } else {
         Vec3 viewVector = MC.player.getLookAngle();
         double hypot = Math.hypot(viewVector.x, viewVector.z);
         double hypot2 = Math.hypot(motion[0], motion[2]);
         double pitchRadians = Math.toRadians(MC.player.getXRot());
         float f4 = (float)(Math.pow(Math.cos(pitchRadians), 2.0) * Math.min(1.0, viewVector.length() / 0.4));

         motion[1] = motion[1] + (-0.08D + (double)f4 * 0.06);

         if (motion[1] < 0.0 && hypot > 0.0) {
            double ySpd = motion[1] * -0.1 * (double)f4;
            motion[1] = motion[1] + ySpd;
            motion[0] = motion[0] + viewVector.x * ySpd / hypot;
            motion[2] = motion[2] + viewVector.z * ySpd / hypot;
         }

         if (MC.player.getXRot() < 0.0F && hypot > 0.0) {
            double ySpd = hypot2 * -Math.sin(pitchRadians) * 0.04;
            motion[1] = motion[1] + ySpd * 3.2;
            motion[0] = motion[0] - viewVector.x * ySpd / hypot;
            motion[2] = motion[2] - viewVector.z * ySpd / hypot;
         }

         if (hypot > 0.0) {
            motion[0] = motion[0] + (viewVector.x / hypot * hypot2 - motion[0]) * 0.1D;
            motion[2] = motion[2] + (viewVector.z / hypot * hypot2 - motion[2]) * 0.1D;
         }

         if (MC.player.getXRot() > 0.0F && motion[1] < 0.0 && this.hasElytraEquipped()) {
            if (moveForward != 0.0F
               && this.redeployIntervalElapsed()
               && this.redeployTimeoutElapsed()) {
               if (this.stopMotion.getValue()) {
                  motion[0] = 0.0;
                  motion[2] = 0.0;
               }
               this.lastRedeployTick = MC.player.tickCount;
               this.sendStartFallFlying();
            } else if (!this.redeployIntervalElapsed()) {
               // Between redeploys keep feeding forward velocity from Factor.
               motion[0] = motion[0] - moveForward * Math.sin(Math.toRadians(MC.player.getYRot())) * factor / 20.0F;
               motion[2] = motion[2] + moveForward * Math.cos(Math.toRadians(MC.player.getYRot())) * factor / 20.0F;
               this.lastRedeployTimeoutTick = MC.player.tickCount;
            }
         }
      }

      // Lift (ctln BOOST PlayerUpdate): vertical hover, kills horizontal motion, needs fall distance.
      // ctln gated this on the lift key bind; here the Space key is the documented activator.
      this.liftActive = false;
      if (twoBee && this.lift.getValue() && MC.options.keyJump.isDown()) {
         if (this.fallAccum > 0.0) {
            if (!MC.player.isFallFlying()) {
               this.startFallFlying();
               this.liftStartMillis = System.currentTimeMillis();
            } else if (this.liftStartMillis == -1L) {
               this.liftStartMillis = System.currentTimeMillis();
            }
            this.liftActive = true;
            double ramp = 0.05 * Math.min((System.currentTimeMillis() - this.liftStartMillis) / 100.0, 1.0);
            motion[0] = 0.0;
            motion[1] = Math.min(motion[1] + ramp, 1.0);
            motion[2] = 0.0;
         } else {
            this.liftStartMillis = -1L;
         }
      } else {
         this.liftStartMillis = -1L;
      }

      if (this.speedLimit.getValue()) {
         double speed = Math.hypot(motion[0], motion[2]);
         double max = this.maxSpeed.getValue();
         if (speed > max) {
            double scale = max / speed;
            motion[0] = motion[0] * scale;
            motion[2] = motion[2] * scale;
         }
      }

      MC.player.setDeltaMovement(motion[0], motion[1], motion[2]);
   }

   private void handleCruiseControl() {
      if (!this.cruiseControl.getValue()) {
         this.cruiseHeight = (float)MC.player.getY();
         this.cruiseHeightInitialized = true;
         return;
      }

      if (!this.cruiseHeightInitialized) {
         this.cruiseHeight = (float)MC.player.getY();
         this.cruiseHeightInitialized = true;
      }

      if (MC.options.keyJump.isDown()) {
         this.cruiseHeight += 1.0F;
      } else if (MC.options.keyShift.isDown()) {
         this.cruiseHeight -= 1.0F;
      }

      if (this.forceHeight.getValue()) {
         this.cruiseHeight = this.manualHeight.getValue();
      }
   }

   private double[] forwardWithoutStrafe(double speed) {
      double yawRad = Math.toRadians(MC.player.getYRot() + 90.0);
      return new double[]{speed * Math.cos(yawRad), speed * Math.sin(yawRad)};
   }

   // ==================== CONTROL ====================

   private void tickControl() {
      // ctln CONTROL shares BOOST's recast block (Strafe.onPreSync).
      this.tickInstantRecast();

      ItemStack chest = MC.player.getItemBySlot(EquipmentSlot.CHEST);
      if (!chest.is(Items.ELYTRA) || !MC.player.isFallFlying()) {
         return;
      }

      float value = 1.0F;
      if (this.acceleration.getValue()) {
         this.controlRamp += this.accelerateFactor.getValue();
         value = Math.min(this.controlRamp / RAMP_MAX, 1.0F);
      }

      double speed = this.xzSpeed.getValue() * value;
      double[] motion = this.forward(speed);

      float moveForward = MC.player.input.getMoveVector().y;
      double y;
      if (MC.options.keyJump.isDown()) {
         y = this.upSpeed.getValue();
      } else if (MC.options.keyShift.isDown()) {
         y = -this.downSpeed.getValue();
      } else {
         double pitchTerm = 0.0;
         if (this.pitchControl.getValue() && this.isInputMoving()) {
            pitchTerm = MC.player.getXRot() / 90.0 * -this.upSpeed.getValue() * Math.signum(moveForward);
         }
         y = pitchTerm - 0.08 * this.glide.getValue();
      }

      if (!this.isInputMoving()) {
         this.controlRamp = 0.0F;
      }

      MC.player.setDeltaMovement(motion[0], y, motion[1]);
   }

   /**
    * CONTROL burst limiter. While the module is active it drives the velocity itself, so the
    * horizontal speed can climb past what vanilla elytra would ever reach. Switching the module
    * off releases that accumulated speed in a single tick, and Vulcan reads the resulting
    * 40-60 bps jump as an impossible speed and rolls the player back. Clamp the released XZ
    * speed to {@link #limitSpeed} (blocks/sec) while keeping its direction and the vertical
    * component. It only touches the disable burst - the in-flight speed is left to the mode.
    */
   private void limitBurstSpeed() {
      float limitBps = this.limitSpeed.getValue();
      if (limitBps <= 0.0F || MC.player == null) {
         return;
      }

      double max = (double)limitBps / 20.0D;
      Vec3 motion = MC.player.getDeltaMovement();
      double speed = Math.hypot(motion.x, motion.z);
      if (speed > max) {
         double scale = max / speed;
         MC.player.setDeltaMovement(motion.x * scale, motion.y, motion.z * scale);
      }
   }

   // ==================== INFINITE ====================

   private void tickInfinite() {
      ItemStack chest = MC.player.getItemBySlot(EquipmentSlot.CHEST);
      if (!chest.is(Items.ELYTRA)) {
         return;
      }

      // ctln pitch loop: above the configured height we always dive; below it we use a 25<->150 km/h hysteresis.
      boolean aboveCap = MC.player.getY() >= this.infiniteMaxHeight.getValue();
      double speedKmh = this.horizontalSpeedKmh();
      if (aboveCap) {
         this.infiniteDiving = true;
      } else if (speedKmh < 25.0) {
         this.infiniteDiving = true;
      } else if (speedKmh > 150.0) {
         this.infiniteDiving = false;
      }

      this.infinitePitch += this.infiniteDiving ? 3.0F : -3.0F;

      // Block ahead within ~10 ticks of travel -> pitch -33 degrees (ctln raycast).
      Vec3 eye = MC.player.getEyePosition(1.0F);
      Vec3 delta = MC.player.getDeltaMovement();
      HitResult clip = MC.level.clip(new ClipContext(
         eye,
         eye.add(delta.x * LOOKAHEAD_RAYCAST_TICKS, delta.y * LOOKAHEAD_RAYCAST_TICKS, delta.z * LOOKAHEAD_RAYCAST_TICKS),
         Block.COLLIDER,
         Fluid.NONE,
         MC.player));
      boolean blocked = clip.getType() == HitResult.Type.BLOCK;

      this.infinitePitch = Mth.clamp(this.infinitePitch, -40.0F, 40.0F);
      if (blocked) {
         MC.player.setXRot(-33.0F);
         if (this.lastWarnBlockedTick == Integer.MIN_VALUE || MC.player.tickCount - this.lastWarnBlockedTick > 40) {
            this.lastWarnBlockedTick = MC.player.tickCount;
            ChatMessages.show("ElytraFly: блок по курсу");
         }
      } else {
         MC.player.setXRot(this.infinitePitch);
      }

      // Durability warning (ctln: damageValue > 380, at most every 100 ticks + explode sound).
      if (chest.getDamageValue() > 380 && MC.player.tickCount % 100 == 0) {
         ChatMessages.show("ElytraFly: элитра почти сломана");
         MC.player.playSound(net.minecraft.sounds.SoundEvents.GENERIC_EXPLODE.value(), 10.0F, 1.0F);
      }
   }

   // ==================== FIREWORK ====================

   private void tickFirework() {
      ItemStack chest = MC.player.getItemBySlot(EquipmentSlot.CHEST);
      boolean overLiquid = this.isOverLiquid();
      boolean feetInEmpty = MC.level.isEmptyBlock(BlockPos.containing(MC.player.getX(), MC.player.getY(), MC.player.getZ()));
      boolean falling = this.fallAccum > 0.0;
      boolean divingIntoLiquid = overLiquid && feetInEmpty && MC.player.getDeltaMovement().y < 0.0;

      if ((!falling || !feetInEmpty) && !divingIntoLiquid) {
         if (MC.player.onGround()) {
            this.recastSent = true;
            return;
         }
      } else {
         this.equipElytraSilently();
      }

      if (!this.isInputMoving()) {
         this.xzRamp = 0.0F;
      }

      if (!this.hasElytraEquipped()) {
         this.fireworkArmed = false;
         return;
      }

      Vec3 motion = MC.player.getDeltaMovement();
      if (!MC.player.isFallFlying()) {
         if (this.recastSent && !MC.player.onGround() && motion.y < 0.0) {
            this.startFallFlying();
            this.recastSent = false;
         }
         return;
      }

      // Rotation spoof (ctln ElytraFlyBoost.onPreSync + the <5-tick rule).
      if (this.rotate.getValue()) {
         if (MC.options.keyJump.isDown() && this.fireworkArmed) {
            MC.player.setXRot(-45.0F);
         } else if (MC.options.keyShift.isDown() && this.fireworkArmed) {
            MC.player.setXRot(45.0F);
         }
         MC.player.setYRot(this.inputHeadingYaw());
      }

      if (!this.isInputMoving() && MC.options.keyJump.isDown() && this.fireworkArmed) {
         MC.player.setXRot(-90.0F);
      }

      if (this.glideTicks() < 5 && !MC.player.onGround()) {
         MC.player.setXRot(-45.0F);
      }

      // Velocity ramp + scripted vertical (ctln onMove).
      if (MC.player.horizontalCollision || MC.player.verticalCollision) {
         this.xzRamp = 0.0F;
         this.yRamp = 0.0F;
      }

      double[] updated = {motion.x, motion.y, motion.z};

      if (this.glideTicks() < 4) {
         // First 4 ticks of a fresh glide: strong upward component (ctln e.setY(0.2)).
         updated[1] = 0.2D;
         this.applyFireworkMotion(updated);
         this.fireRocketIfReady();
         return;
      }

      if (MC.options.keyJump.isDown()) {
         this.yRamp += RAMP_STEP;
         updated[1] = this.ySpeed.getValue() * Math.min(this.yRamp / RAMP_MAX, 1.0F);
      } else if (MC.options.keyShift.isDown()) {
         this.yRamp += RAMP_STEP;
         updated[1] = -this.ySpeed.getValue() * Math.min(this.yRamp / RAMP_MAX, 1.0F);
      } else if (this.antiKick.is(ANTIKICK_JITTER)) {
         updated[1] = MC.player.tickCount % 2 == 0 ? 0.08 : -0.08;
      } else if (this.antiKick.is(ANTIKICK_GLIDE)) {
         updated[1] = -0.08;
      } else {
         updated[1] = 0.0;
      }

      this.xzRamp += RAMP_STEP;
      double[] horizontal = this.forward(this.xzSpeed.getValue() * Math.min(this.xzRamp / RAMP_MAX, 1.0F));
      updated[0] = horizontal[0];
      updated[2] = horizontal[1];

      if (this.groundSafe.getValue() && !this.noCollisionBelow(3.0) && this.glideTicks() > 10) {
         updated[1] = 0.42;
      }

      this.applyFireworkMotion(updated);

      // Fire rockets on the delay (ctln applyCurrentTimeMillis(true)).
      this.fireRocketIfReady();
   }

   private void applyFireworkMotion(double[] updated) {
      MC.player.setDeltaMovement(updated[0], updated[1], updated[2]);
   }

   private boolean isOverLiquid() {
      BlockPos above = BlockPos.containing(MC.player.getX(), MC.player.getY() - 0.1, MC.player.getZ());
      return MC.level.getBlockState(above).getBlock() instanceof net.minecraft.world.level.block.LiquidBlock;
   }

   private boolean noCollisionBelow(double distance) {
      return MC.player.getY() >= 0.0 && !MC.level.getBlockCollisions(MC.player, MC.player.getBoundingBox().move(0.0, -distance, 0.0)).iterator().hasNext();
   }

   /** Silently equips an elytra from the inventory into the chest slot (ctln ElytraFlyBoost.applyGetItem). */
   private void equipElytraSilently() {
      if (!ElytraInventoryActions.canUseInventory()) {
         return;
      }

      ItemStack chest = MC.player.getItemBySlot(EquipmentSlot.CHEST);
      if (chest.is(Items.ELYTRA) && this.isValidElytra(chest)) {
         return;
      }

      int menuSlot = TrackedInventoryActions.findItemMenuSlot(Items.ELYTRA);
      if (menuSlot < 0) {
         if (!this.warnedNoElytra) {
            this.warnedNoElytra = true;
            ChatMessages.show("ElytraFly: нет элитры в инвентаре");
         }
         return;
      }

      this.elytraOriginMenuSlot = menuSlot;
      this.handleContainerInput(menuSlot, 0, ContainerInput.PICKUP);
      this.handleContainerInput(6, 0, ContainerInput.PICKUP);
      this.handleContainerInput(menuSlot, 0, ContainerInput.PICKUP);
      this.closeContainer();
      this.autoEquippedElytra = true;
   }

   /** Undoes {@link #equipElytraSilently()} on disable. */
   private void restoreChestplate() {
      if (!this.autoEquippedElytra || MC.player == null || MC.gameMode == null) {
         return;
      }

      this.autoEquippedElytra = false;
      int origin = this.elytraOriginMenuSlot;
      if (origin < 0) {
         return;
      }

      this.handleContainerInput(origin, 0, ContainerInput.PICKUP);
      this.handleContainerInput(6, 0, ContainerInput.PICKUP);
      this.handleContainerInput(origin, 0, ContainerInput.PICKUP);
      this.closeContainer();
   }

   /** Reverses the allowFireSwap rocket move (ctln update5): the displaced item returns to the configured fire slot. */
   private void restoreFireSlotSwap() {
      if (!this.fireSwapActive) {
         return;
      }

      int origin = this.fireSwapOriginMenuSlot;
      this.fireSwapActive = false;
      this.fireSwapOriginMenuSlot = -1;
      if (origin < 0 || MC.player == null || MC.gameMode == null) {
         return;
      }

      int fireMenuSlot = 36 + this.fireSlotIndex();
      this.handleContainerInput(origin, 0, ContainerInput.PICKUP);
      this.handleContainerInput(fireMenuSlot, 0, ContainerInput.PICKUP);
      this.handleContainerInput(origin, 0, ContainerInput.PICKUP);
      this.closeContainer();
   }

   private void handleContainerInput(int menuSlot, int button, ContainerInput type) {
      if (MC.gameMode != null && MC.player != null) {
         MC.gameMode.handleContainerInput(0, menuSlot, button, type, MC.player);
      }
   }

   private void closeContainer() {
      SilentPacketSender.sendSilently(new ServerboundContainerClosePacket(0));
   }

   /** Uses the currently held/active hand item (ctln ContainerUtil.defaultImpl(hand, 0, 0, 6, null)). */
   private void useHand(InteractionHand hand) {
      MC.gameMode.useItem(MC.player, hand);
   }

   private int fireSlotIndex() {
      return Mth.clamp(Math.round(this.fireSlot.getValue()) - 1, 0, 8);
   }

   private void useFireworkViaSelection(int hotbarSlot) {
      int selected = MC.player.getInventory().getSelectedSlot();
      MC.player.getInventory().setSelectedSlot(hotbarSlot);
      ((MultiPlayerGameModeAccessor)MC.gameMode).syncSelectedSlot$drug();
      try {
         this.useHand(InteractionHand.MAIN_HAND);
      } finally {
         MC.player.getInventory().setSelectedSlot(selected);
         ((MultiPlayerGameModeAccessor)MC.gameMode).syncSelectedSlot$drug();
      }
   }

   /** Fires one rocket honoring the silent fireSlot swap rules (ctln applyCurrentTimeMillis). */
   private void fireRocketIfReady() {
      long now = System.currentTimeMillis();
      if (now - this.lastRocketFireAt < this.fireDelay.getValue() * 1000.0F) {
         return;
      }

      if (!MC.player.isFallFlying()) {
         return;
      }

      // Offhand rocket: direct use, no slot swaps at all.
      if (MC.player.getOffhandItem().is(Items.FIREWORK_ROCKET)) {
         this.useHand(InteractionHand.OFF_HAND);
         this.fireworkArmed = true;
         this.lastRocketFireAt = now;
         return;
      }

      int rocketSlot = TrackedInventoryActions.findItemMenuSlot(Items.FIREWORK_ROCKET);
      if (rocketSlot < 0) {
         if (!this.warnedNoFireworks) {
            this.warnedNoFireworks = true;
            ChatMessages.show("ElytraFly: нет фейерверков в инвентаре");
         }
         return;
      }

      int fireIndex = this.fireSlotIndex();
      int fireMenuSlot = 36 + fireIndex;
      if (TrackedInventoryActions.isHotbarMenuSlot(rocketSlot)) {
         this.useFireworkViaSelection(TrackedInventoryActions.toInventorySlot(rocketSlot));
      } else if (!this.allowFireSwap.getValue()) {
         // ctln falls back to the configured hotbar slot even without moving the rocket there.
         this.useFireworkViaSelection(fireIndex);
      } else {
         // ctln updateValue(): move one rocket into the configured hotbar slot first.
         this.handleContainerInput(rocketSlot, 0, ContainerInput.PICKUP);
         this.handleContainerInput(fireMenuSlot, 0, ContainerInput.PICKUP);
         this.handleContainerInput(rocketSlot, 0, ContainerInput.PICKUP);
         this.closeContainer();
         this.fireSwapOriginMenuSlot = rocketSlot;
         this.fireSwapActive = true;
         this.useFireworkViaSelection(fireIndex);
      }

      this.fireworkArmed = true;
      this.lastRocketFireAt = now;
   }

   // ==================== SILENT FIREWORK ====================

   private void tickSilentFirework() {
      boolean keysHeld = MC.options.keyUp.isDown()
         || MC.options.keyDown.isDown()
         || MC.options.keyLeft.isDown()
         || MC.options.keyRight.isDown()
         || MC.options.keyJump.isDown()
         || MC.options.keyShift.isDown();
      if (!keysHeld) {
         // ctln: Block cancels the player update entirely; Off behaves the same here, Timer would slow the world (not portable).
         if (this.stopMove.is(STOP_MOVE_BLOCK) || this.stopMove.is(STOP_MOVE_TIMER)) {
            return;
         }
      }

      // Firework burn acceleration curve (ctln onFireWorkVelocity, reapplied per burn tick).
      if (this.boost.getValue() && this.fireworkBoostTicks > 0) {
         this.fireworkBoostTicks--;
         this.applyFireworkVelocityCurve();
      }

      ItemStack chest = MC.player.getItemBySlot(EquipmentSlot.CHEST);
      int elytraMenuSlot = TrackedInventoryActions.findItemMenuSlot(Items.ELYTRA);
      boolean elytraAvailable = chest.is(Items.ELYTRA) || elytraMenuSlot >= 0;
      if (!elytraAvailable || MC.player.isInWater() || MC.player.isInLava()) {
         return;
      }

      boolean eating = this.pauseWhileEating.getValue()
         && MC.player.isUsingItem()
         && (MC.player.getMainHandItem().has(DataComponents.FOOD) || MC.player.getMainHandItem().has(DataComponents.POTION_CONTENTS));
      if (eating) {
         return;
      }

      if (MC.player.onGround()) {
         // ctln forces a jump for 3 ticks to hop into the glide.
         if (!MC.options.keyJump.isDown() && this.forcedJumpTicks == 0) {
            MC.options.keyJump.setDown(true);
            this.forcedJumpTicks = 3;
         }
         return;
      }

      // Airborne: silent elytra swap + recast + rocket (ctln onPlayerUpdate).
      boolean swapPerformed = false;
      if (elytraMenuSlot >= 0 && !MC.player.isFallFlying()
         && this.redeployElapsed(this.lastElytraSwapTick, this.elytraDelay.getValue().floatValue(), 1.0F)) {
         swapPerformed = true;
         this.lastElytraSwapTick = MC.player.tickCount;
         if (elytraMenuSlot >= 36 && elytraMenuSlot <= 44) {
            int hotbar = TrackedInventoryActions.toInventorySlot(elytraMenuSlot);
            this.handleContainerInput(6, hotbar, ContainerInput.SWAP);
            this.closeContainer();
            this.startFallFlying();
            this.handleContainerInput(6, hotbar, ContainerInput.SWAP);
            this.closeContainer();
         } else {
            boolean skipClicks = this.minimizeClicks.getValue();
            this.handleContainerInput(elytraMenuSlot, 0, ContainerInput.PICKUP);
            this.handleContainerInput(6, 0, ContainerInput.PICKUP);
            if (!skipClicks) {
               this.handleContainerInput(elytraMenuSlot, 0, ContainerInput.PICKUP);
               this.closeContainer();
            }
            this.startFallFlying();
            if (!skipClicks) {
               this.handleContainerInput(elytraMenuSlot, 0, ContainerInput.PICKUP);
            }
            this.handleContainerInput(6, 0, ContainerInput.PICKUP);
            this.handleContainerInput(elytraMenuSlot, 0, ContainerInput.PICKUP);
            this.closeContainer();
         }
      }

      // ctln launches the rocket inside the swap window; we do it right after it instead, so the
      // cursor is empty again (minimizeClicks would otherwise hold the chestplate while launching).
      if (swapPerformed && this.fireworkElapsed()) {
         this.launchFirework();
      }

      // Rotation spoof (ctln RotationManager + the jump/shift pitch overrides).
      float yaw = this.inputHeadingYaw();
      float pitch = MC.options.keyJump.isDown() ? -90.0F
         : MC.options.keyShift.isDown() ? 90.0F
         : this.pitchControl.getValue() ? MC.player.getXRot()
         : 0.0F;
      MC.player.setYRot(yaw);
      MC.player.setXRot(pitch);
   }

   private boolean fireworkElapsed() {
      return this.redeployElapsed(this.lastFireworkTick, this.fireworkDelay.getValue().floatValue(), 1.0F);
   }

   /** Launches a firework honoring offhand/alt-swap (ctln ElytraTarget.applyGetItem). */
   private boolean launchFirework() {
      if (MC.gameMode == null || MC.player == null) {
         return false;
      }

      if (this.offhandFirework.getValue()) {
         if (MC.player.getOffhandItem().is(Items.FIREWORK_ROCKET)) {
            this.useHand(InteractionHand.OFF_HAND);
            this.armBoost();
            return true;
         }

         int rocketSlot = TrackedInventoryActions.findItemMenuSlot(Items.FIREWORK_ROCKET);
         if (rocketSlot < 0) {
            if (!this.warnedNoFireworks) {
               this.warnedNoFireworks = true;
               ChatMessages.show("ElytraFly: нет фейерверков в инвентаре");
            }
            return false;
         }

         if (this.altFireworkSwap.getValue()) {
            // Three-click swap: pick up the rocket, click the offhand slot (45), put the leftover back.
            this.handleContainerInput(rocketSlot, 0, ContainerInput.PICKUP);
            this.handleContainerInput(45, 0, ContainerInput.PICKUP);
            this.handleContainerInput(rocketSlot, 0, ContainerInput.PICKUP);
         } else {
            this.handleContainerInput(rocketSlot, 40, ContainerInput.SWAP);
         }

         InteractionHand hand = MC.player.getOffhandItem().is(Items.FIREWORK_ROCKET) ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
         this.useHand(hand);
         this.handleContainerInput(rocketSlot, 40, ContainerInput.SWAP);
         this.closeContainer();
         this.armBoost();
         return true;
      }

      int rocketSlot = TrackedInventoryActions.findItemMenuSlot(Items.FIREWORK_ROCKET);
      if (rocketSlot < 0) {
         if (!this.warnedNoFireworks) {
            this.warnedNoFireworks = true;
            ChatMessages.show("ElytraFly: нет фейерверков в инвентаре");
         }
         return false;
      }

      if (TrackedInventoryActions.isHotbarMenuSlot(rocketSlot)) {
         this.useFireworkViaSelection(TrackedInventoryActions.toInventorySlot(rocketSlot));
      } else {
         int adjacent = TrackedInventoryActions.getAdjacentHotbarSlot();
         this.handleContainerInput(rocketSlot, adjacent, ContainerInput.SWAP);
         this.useFireworkViaSelection(adjacent);
         this.handleContainerInput(rocketSlot, adjacent, ContainerInput.SWAP);
         this.closeContainer();
      }

      this.armBoost();
      return true;
   }

   private void armBoost() {
      this.lastFireworkTick = MC.player.tickCount;
      if (this.boost.getValue()) {
         this.fireworkBoostTicks = FIREWORK_BOOST_TICKS;
      }
   }

   /** ctln onFireWorkVelocity: e\' velocity = motion + (look*k + (look*1.5 - motion) * 0.5), v queried by |pitch|. */
   private void applyFireworkVelocityCurve() {
      Vec3 motion = MC.player.getDeltaMovement();
      Vec3 look = MC.player.getLookAngle();
      float degrees = Math.abs((float)Math.toDegrees(-Math.atan2(look.y, Math.hypot(look.x, look.z))));
      float strength = this.customSpeed.getValue() ? this.customBoostMultiplier(degrees) : this.defaultBoostMultiplier(degrees);
      float value5 = 1.5F;
      MC.player.setDeltaMovement(
         motion.x + (look.x * strength + (look.x * value5 - motion.x) * 0.5F),
         motion.y + (look.y * strength + (look.y * value5 - motion.y) * 0.5F),
         motion.z + (look.z * strength + (look.z * value5 - motion.z) * 0.5F)
      );
   }

   private float customBoostMultiplier(float degrees) {
      float[] values = {this.degrees0.getValue(), this.degrees5.getValue(), this.degrees10.getValue(), this.degrees15.getValue(),
         this.degrees20.getValue(), this.degrees25.getValue(), this.degrees30.getValue(), this.degrees35.getValue(),
         this.degrees40.getValue(), this.degrees45.getValue(), this.degrees50.getValue(), this.degrees55.getValue(),
         this.degrees60.getValue(), this.degrees65.getValue(), this.degrees70.getValue(), this.degrees75.getValue(),
         this.degrees80.getValue(), this.degrees85.getValue(), this.degrees90.getValue()};
      return this.nearestBoostValue(degrees, values);
   }

   private float defaultBoostMultiplier(float degrees) {
      return this.nearestBoostValue(degrees, BOOST_CURVE_DEFAULT);
   }

   private float nearestBoostValue(float degrees, float[] values) {
      int best = 0;
      float bestDiff = Float.MAX_VALUE;
      for (int i = 0; i < BOOST_CURVE_DEGREES.length && i < values.length; i++) {
         float diff = Math.abs(degrees - BOOST_CURVE_DEGREES[i]);
         if (diff < bestDiff) {
            bestDiff = diff;
            best = i;
         }
      }
      return values[best];
   }

   // ==================== PACKET ====================

   private void tickPacket() {
      Abilities abilities = MC.player.getAbilities();
      abilities.flying = false;
      abilities.setFlyingSpeed(STANDARD_FLYING_SPEED);

      boolean nearGround = MC.level.getBlockCollisions(MC.player,
         MC.player.getBoundingBox().inflate(-0.25, 0.0, -0.25).move(0.0, -0.3, 0.0)).iterator().hasNext();
      boolean allowed = (!nearGround || !this.stopOnGround.getValue()) && this.hasElytraEquipped();
      if (!allowed) {
         this.controlRamp = 0.0F;
         return;
      }

      abilities.flying = true;
      double xzSpeed = this.xzSpeed.getValue() / FLYING_SPEED_DIVISOR;
      float value = 1.0F;
      if (this.acceleration.getValue()) {
         this.controlRamp += this.accelerateFactor.getValue();
         value = Math.min(this.controlRamp / RAMP_MAX, 1.0F);
      }
      abilities.setFlyingSpeed((float)(xzSpeed * value));

      // ctln re-asserts the fall-flying state every tick while infinite durability is on (or until gliding).
      if (this.infDurability.getValue() || !MC.player.isFallFlying()) {
         this.sendStartFallFlying();
      }

      Vec3 motion = MC.player.getDeltaMovement();

      // ctln: NCP Motion zeroes the motion on every third tick.
      if (this.ncpStrict.is(NCP_MOTION) && MC.player.tickCount % 3 == 0) {
         MC.player.setDeltaMovement(0.0, 0.0, 0.0);
         return;
      }

      double x = motion.x;
      double z = motion.z;
      if (Math.abs(x) < 0.05) {
         x = 0.0;
      }
      if (Math.abs(z) < 0.05) {
         z = 0.0;
      }

      double y = this.vertical.getValue()
         ? (MC.options.keyJump.isDown() ? this.ySpeed.getValue()
            : MC.options.keyShift.isDown() ? -this.ySpeed.getValue()
            : 0.0)
         : 0.0;

      if (this.ncpStrict.is(NCP_NEW)) {
         y = NCP_NEW_Y;
      } else if (this.ncpStrict.is(NCP_MOTION)) {
         y = NCP_MOTION_Y;
      } else if (this.ncpStrict.is(NCP_OLD)) {
         y = NCP_OLD_Y_BASE - (MC.player.tickCount % 2 == 0 ? 0.0 : NCP_OLD_Y_JITTER) + Math.random() * (NCP_OLD_Y_JITTER * 0.9);
      }

      if (MC.player.horizontalCollision && (this.ncpStrict.is(NCP_NEW) || this.ncpStrict.is(NCP_MOTION)) && MC.player.tickCount % 2 == 0) {
         y = -0.0784;
      }

      if ((this.infDurability.getValue() || this.ncpStrict.is(NCP_MOTION))
         && !this.isInputMoving()
         && Math.abs(x) < WOBBLE_MAX_SPEED
         && Math.abs(z) < WOBBLE_MAX_SPEED) {
         double radians = Math.toRadians(WOBBLE_STEP_DEGREES * (MC.player.tickCount % WOBBLE_PERIOD));
         x = Math.sin(radians) * WOBBLE_RADIUS;
         z = Math.cos(radians) * WOBBLE_RADIUS;
      }

      MC.player.setDeltaMovement(x, y, z);
   }

   // ==================== Packets ====================

   private void onPacketReceive(PacketReceiveEvent event) {
      if (MC.player == null) {
         return;
      }

      Packet<?> packet = event.getPacket();
      if (packet instanceof ClientboundPlayerPositionPacket) {
         // ctln: a teleport/set-back resets both velocity ramps (Boost/FireWork/Strafe).
         this.xzRamp = 0.0F;
         this.yRamp = 0.0F;
         if (this.disableOnFlag.getValue() && this.modeSetting.is(MODE_FIREWORK)) {
            // PacketReceiveEvent is posted on the netty thread; defer the module teardown to the client thread.
            MC.execute(() -> {
               ChatMessages.show("ElytraFly: флаг (телепорт) — модуль выключен");
               this.disable();
            });
         }
         return;
      }

      if (packet instanceof ClientboundSetEntityDataPacket data
         && this.liftActive
         && data.id() == MC.player.getId()
         && !data.packedItems().isEmpty()) {
         // ctln: swallow the elytra metadata update so the server does not flip the glide flag off while Lift is held.
         event.setCancelled(true);
      }
   }
}
