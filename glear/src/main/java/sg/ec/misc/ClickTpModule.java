package sg.ec.misc;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.Vec3;
import sg.ec.BedRouteFinder;
import sg.ec.BooleanSetting;
import sg.ec.BotWorldContexts;
import sg.ec.ChatMessages;
import sg.ec.DimasikClient;
import sg.ec.EventListener;
import sg.ec.GradientBoxRenderer;
import sg.ec.InputKeyEvent;
import sg.ec.KeybindSetting;
import sg.ec.LocalPlayerMoveEvent;
import sg.ec.Module;
import sg.ec.ModuleCategory;
import sg.ec.PlayerPositionCorrectionEvent;
import sg.ec.PlayerSyncEvent;
import sg.ec.PlayerTickEvent;
import sg.ec.RouteFollower;
import sg.ec.Setting;
import sg.ec.SliderSetting;
import sg.ec.ThemeColorRole;
import sg.ec.ThemeEditor;
import sg.ec.WorldRenderEvent;
import sg.ec.XrayRenderTypes;

/**
 * Teleports to the block under the crosshair: on top of it, or next to it within block reach when there is no room above
 * (beds, walls), so it can be broken at once.
 *
 * <p>The block selection follows ClickTp from LiquidBounce (GPL-3.0). Its teleport is made for the Vulcan anticheat, so
 * the movement here is the vanilla one shared with BedTeleport.
 */
public final class ClickTpModule extends Module {
   private static final String MODULE_NAME = "ClickTp";
   private static final String MODULE_DESCRIPTION = "Телепортирует к блоку под прицелом, чтобы его можно было сразу сломать";
   private static final String NO_BLOCK_MESSAGE = "ClickTp: под прицелом нет блока в пределах дальности";
   private static final String NO_ROUTE_MESSAGE = "ClickTp: к этому блоку нет прохода";
   private static final String ROLLBACK_MESSAGE = "ClickTp: сервер возвращает назад, уменьши шаг или число пакетов";
   private static final String CANNOT_MOVE_MESSAGE = "ClickTp: сейчас нельзя: шифт, элитры, транспорт, наблюдатель или опасное падение";
   private static final String BED_TELEPORT_MESSAGE = "ClickTp: сначала выключи BedTeleport";
   private static final int MIDDLE_MOUSE_BUTTON = 2;
   private static final double REACH_MARGIN = 0.2;
   private static final double SAFE_FALL = 3.0;
   private static final int EXPANSIONS_PER_TICK = 5000;
   private static final int MAX_ATTEMPTS = 3;
   /** With latency the rollback of the last packets arrives after the client has already finished the route. */
   private static final int SETTLING_TICKS = 10;
   private static final float HIGHLIGHT_OPACITY = 0.8F;
   private static final float NO_SCAN_LINE = -1.0F;

   private enum State {
      IDLE,
      ROUTING,
      TRAVELLING,
      SETTLING
   }

   private final KeybindSetting teleportKey = new KeybindSetting("Кнопка телепорта", MIDDLE_MOUSE_BUTTON);
   private final SliderSetting range = new SliderSetting("Дальность телепорта", 160.0F, 10.0F, 500.0F).withStep(1.0F);
   private final SliderSetting stepDistance = new SliderSetting("Блоков за пакет", 4.4F, 1.0F, 9.9F).withStep(0.1F);
   private final SliderSetting packetsPerTick = new SliderSetting("Пакетов за тик", 2.0F, 1.0F, 5.0F).withStep(1.0F);
   private final BooleanSetting highlight = new BooleanSetting("Подсвечивать цель", true);
   private final EventListener<InputKeyEvent> keyListener = this::onInputKey;
   private final EventListener<PlayerTickEvent> tickListener = this::onPlayerTick;
   private final EventListener<LocalPlayerMoveEvent> moveListener = this::onLocalPlayerMove;
   private final EventListener<PlayerSyncEvent> syncListener = this::onPlayerSync;
   private final EventListener<PlayerPositionCorrectionEvent> correctionListener = this::onPositionCorrection;
   private final EventListener<WorldRenderEvent> renderListener = this::onWorldRender;
   private final BedRouteFinder routeFinder = new BedRouteFinder();
   private final RouteFollower routeFollower = new RouteFollower(this.routeFinder);
   private State state = State.IDLE;
   private ClientLevel currentLevel;
   private BlockPos target;
   private AABB highlightBox;
   private int attempts;
   private int settlingTicks;
   private boolean clicked;
   private boolean corrected;

   public ClickTpModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.addSettings(new Setting[]{this.teleportKey, this.range, this.stepDistance, this.packetsPerTick, this.highlight});
   }

   @Override
   public void onEnable() {
      this.reset();
      super.onEnable();
   }

   @Override
   public void onDisable() {
      this.reset();
      super.onDisable();
   }

   private void onInputKey(InputKeyEvent event) {
      if (MC.gui.screen() == null && event.getAction() == 1 && event.getKeyCode() == this.teleportKey.getValue()) {
         this.clicked = true;
      }
   }

   private void onPlayerTick(PlayerTickEvent event) {
      if (MC.player == null || MC.level == null || MC.getConnection() == null || BotWorldContexts.isBackgroundContext()) {
         return;
      }

      if (this.currentLevel != MC.level) {
         this.reset();
         this.currentLevel = MC.level;
      }

      boolean rolledBack = this.corrected;
      this.corrected = false;
      if (this.state != State.IDLE && !this.canMove()) {
         this.state = State.IDLE;
      }

      switch (this.state) {
         case ROUTING:
            this.tickRouting();
            break;
         case TRAVELLING:
            if (rolledBack) {
               this.retry();
            }

            break;
         case SETTLING:
            if (rolledBack) {
               this.retry();
            } else if (--this.settlingTicks <= 0) {
               this.state = State.IDLE;
            }

            break;
         default:
            break;
      }

      boolean canClick = this.state == State.IDLE || this.state == State.SETTLING;
      BlockPos aimed = canClick && (this.clicked || this.highlight.getValue()) ? this.findAimedBlock() : null;
      this.highlightBox = aimed != null && this.highlight.getValue() ? new AABB(aimed) : null;
      if (this.clicked && canClick) {
         this.teleport(aimed);
      }

      this.clicked = false;
   }

   private void onLocalPlayerMove(LocalPlayerMoveEvent event) {
      if (this.state == State.TRAVELLING) {
         event.setCancelled(true);
      }
   }

   private void onPositionCorrection(PlayerPositionCorrectionEvent event) {
      this.corrected = true;
   }

   private void onPlayerSync(PlayerSyncEvent event) {
      if (this.state != State.TRAVELLING || event.isCancelled() || MC.player == null || MC.level == null || MC.getConnection() == null) {
         return;
      }

      event.setCancelled(true);
      switch (this.routeFollower.advance(this.stepDistance.getValue(), this.packetsPerTick.getValue().intValue())) {
         case ARRIVED:
            this.settlingTicks = SETTLING_TICKS;
            this.state = State.SETTLING;
            break;
         case BLOCKED:
            this.retry();
            break;
         default:
            break;
      }
   }

   private void onWorldRender(WorldRenderEvent event) {
      AABB box = this.highlightBox;
      if (box != null && MC.level != null && this.currentLevel == MC.level) {
         GradientBoxRenderer.render(
            event.getPoseStack(),
            event.getBuffers().getBuffer(XrayRenderTypes.QUADS),
            event.getCameraPosition(),
            box,
            ThemeEditor.Я(ThemeColorRole.MAIN),
            ThemeEditor.Я(ThemeColorRole.MAIN_TWO),
            HIGHLIGHT_OPACITY,
            NO_SCAN_LINE
         );
      }
   }

   private void teleport(BlockPos aimed) {
      if (aimed == null) {
         ChatMessages.show(NO_BLOCK_MESSAGE);
      } else if (DimasikClient.getInstance().getManagers().getModules().getBedTeleport().isEnabled()) {
         ChatMessages.show(BED_TELEPORT_MESSAGE);
      } else if (!this.canMove() || !this.isFallSurvivable()) {
         ChatMessages.show(CANNOT_MOVE_MESSAGE);
      } else {
         this.target = aimed;
         this.attempts = 0;
         this.startRoute();
      }
   }

   private void startRoute() {
      if (this.routeFinder.beginOnTop(this.target) || this.routeFinder.begin(this.target, MC.player.blockInteractionRange() - REACH_MARGIN)) {
         this.state = State.ROUTING;
      } else {
         this.fail(NO_ROUTE_MESSAGE);
      }
   }

   private void tickRouting() {
      switch (this.routeFinder.advance(EXPANSIONS_PER_TICK)) {
         case FOUND:
            this.routeFollower.restart();
            this.state = State.TRAVELLING;
            break;
         case FAILED:
            this.fail(NO_ROUTE_MESSAGE);
            break;
         default:
            break;
      }
   }

   private void retry() {
      if (++this.attempts >= MAX_ATTEMPTS) {
         this.fail(ROLLBACK_MESSAGE);
      } else {
         this.startRoute();
      }
   }

   private void fail(String message) {
      this.state = State.IDLE;
      ChatMessages.show(message);
   }

   /** Sneaking makes the server clamp moves at edges. */
   private boolean canMove() {
      return MC.player.isAlive() && !MC.player.isSpectator() && !MC.player.isPassenger() && !MC.player.isFallFlying() && !MC.player.isShiftKeyDown();
   }

   /** The first packet reports onGround, so the server applies the damage of the fall accumulated before the click. */
   private boolean isFallSurvivable() {
      return MC.player.fallDistance - SAFE_FALL < MC.player.getHealth();
   }

   private BlockPos findAimedBlock() {
      Vec3 eyes = MC.player.getEyePosition();
      Vec3 end = eyes.add(MC.player.getViewVector(1.0F).scale(this.range.getValue()));
      BlockHitResult hit = MC.level.clip(new ClipContext(eyes, end, Block.OUTLINE, Fluid.NONE, MC.player));
      return hit.getType() == Type.BLOCK ? hit.getBlockPos() : null;
   }

   private void reset() {
      this.state = State.IDLE;
      this.currentLevel = null;
      this.target = null;
      this.highlightBox = null;
      this.attempts = 0;
      this.clicked = false;
      this.corrected = false;
   }
}
