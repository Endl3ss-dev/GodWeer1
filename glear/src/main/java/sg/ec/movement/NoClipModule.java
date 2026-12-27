package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ServerboundKeepAlivePacket;
import net.minecraft.network.protocol.common.ServerboundPongPacket;
import net.minecraft.network.protocol.game.ClientboundBlockChangedAckPacket;
import net.minecraft.network.protocol.game.ClientboundBlockDestructionPacket;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import sg.mx.MinecraftItemUseCooldownAccessor;
import sg.mx.MultiPlayerGameModeAccessor;

public class NoClipModule extends Module {
   private static final int тз = 1;
   private static final int тр = 0;
   private static final long 必O = 0L;
   private static final double сК = 0.0;
   private static final double с弟 = 0.0;
   private static final double сО = 0.0;
   private static final String MODULE_NAME = new String("NoClip");
   private final ModeSetting modeSetting;
   private final SliderSetting delaySetting;
   private final SliderSetting jumpDelaySetting;
   private final SliderSetting breakingSpeedSetting;
   private final SliderSetting useDelayMillisSetting;
   private final BooleanSetting Ща;
   private final SliderSetting аЙ;
   private final BooleanSetting Щс;
   private final BooleanSetting Щх;
   private final BooleanSetting Щ必;
   private final BooleanSetting ЩП;
   private final BooleanSetting Щф;
   private final BooleanSetting Щл;
   private final BooleanSetting ЩД;
   private final BooleanSetting breakOccupiedBlocksSetting;
   private final BooleanSetting preventGhostBlocksSetting;
   private final BooleanSetting Щз;
   private final SliderSetting аФ;
   private final SliderSetting аЮ;
   private final BooleanSetting Щр;
   private final ElapsedTimer field_37;
   private final ElapsedTimer l;
   private final ElapsedTimer о;
   private final ElapsedTimer Ъ;
   private final ElapsedTimer й;
   private final List<BlockPos> Нт;
   private final List<BlockPos> НА;
   private final Map<BlockPos, Long> Н2;
   private final CopyOnWriteArrayList<Packet<?>> Д;
   private BlockPos field_32;
   private BlockPos field_36;
   private BlockPos field_38;
   private long 必Т;
   private long 必Ч;
   private long 必в;
   private long 必ж;
   private int тГ;
   private int тт;
   private boolean фп;
   private boolean фЫ;
   private boolean ф诶;
   private boolean фБ;
   private boolean ф西;
   private boolean фК;
   private boolean ф弟;
   private final List<Packet<?>> Нг;
   private final List<BlockPos> НЖ;
   private volatile NoClipModule.PacketMode З;
   private volatile boolean фО;
   private int тА;
   private boolean фВ;
   private final EventListener<PlayerTickEvent.Post> postListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<PacketSendEvent> packetSendEventListener;
   private final EventListener<MovementInputEvent> movementInputEventListener;
   private final EventListener<PlayerPoseEvent> playerPoseEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private final EventListener<InputKeyEvent> inputKeyEventListener;
   private final EventListener<PlayerSyncEvent> playerSyncEventListener;
   private static final String MODULE_DESCRIPTION = new String("Позволяет вам ходить через стены и двери");
   private static final String ЩСю = new String("Режим");
   private static final String ЩСм = new String("Блоки");
   private static final String ЩСь = new String("Флай (RW)");
   private static final String ЩСи = new String("Двери");
   private static final String ЩСе = new String("Бета");
   private static final String ЩСМ = new String("Задержка");
   private static final String ЩС诶 = new String("Задержка прыжка");
   private static final float ЩСч = 500.0F;
   private static final float ЩСп = 500.0F;
   private static final float ЩСЫ = 50.0F;
   private static final String ЩС西 = new String("Скорость ломания");
   private static final float ЩСБ = 10.0F;
   private static final String ЩСО = new String("Задержка ПКМ (мс)");
   private static final float ЩСК = 0.1F;
   private static final float ЩС弟 = 0.05F;
   private static final String ЩСб = new String("Увеличивать пинг");
   private static final float ЩСВ = 400.0F;
   private static final float ЩСЬ = 2000.0F;
   private static final float ЩСУ = 10.0F;
   private static final String ЩСС = new String("Пинг)");
   private static final String ЩС3 = new String("Менять порядок ломания");
   private static final float ЩСд = 200.0F;
   private static final float ЩСИ = 50.0F;
   private static final float ЩС9 = 2000.0F;
   private static final float ЩСк = 25.0F;
   private static final String ЩС衣 = new String("Ломать только один блок перед собой в позе лежа");
   private static final String ЩСХ = new String("Сквозь люки");
   private static final String ЩС1 = new String("Бурмалда");
   private static final String ЩСн = new String("Анти-лежак");
   private static final String ЩС_ = new String("Байпассик дорогой");
   private static final String ЩС0 = new String("Бурмалдаяц");
   private static final String ЩСу = new String("Ломать блоки в которых ты находишься");
   private static final String ЩСI = new String("Анти-фантом");
   private static final String ЩСы = new String("Фикс усадки хитбокса");
   private static final String ЩСш = new String("Интервал перелома (мс)");
   private static final String ЩдН = new String("БПС");
   private static final float ЩСц = 200.0F;
   private static final float ЩдЕ = 2000.0F;
   private static final float ЩдЗ = 10.0F;
   private static final String Щдс = new String("Скрывать ломание");
   private static final float ЩдЩ = 12.0F;
   private static final float Щда = 20.0F;
   private static final String Щдх = new String("Блоки");
   private static final String Щд必 = new String("Блоки 2");
   private static final String ЩдП = new String("Двери");
   private static final String Щдф = new String("Бета");
   private static final String Щдл = new String("Флай (RW)");
   private static final String ЩдД = new String("Двери");
   private static final String ЩдШ = new String("Блоки");
   private static final String Щдз = new String("Блоки");
   private static final long ЩдР = 50L;
   private static final String Щдр = new String("Блоки 2");
   private static final String ЩдГ = new String("Блоки");
   private static final String Щдт = new String("Блоки 2");
   private static final String ЩдА = new String("Блоки");
   private static final String Щдг = new String("Блоки");
   private static final String ЩдЭ = new String("Бета");
   private static final double ЩдЖ = 1.5;
   private static final String ЩдЙ = new String("Флай (RW)");
   private static final String ЩдФ = new String("Двери");
   private static final String ЩдЮ = new String("Бета");
   private static final String Щдъ = new String("Блоки");
   private static final String ЩдЛ = new String("Бета");
   private static final String ЩдO = new String("Бета");
   private static final String ЩдТ = new String("Бета");
   private static final String ЩдЧ = new String("Бета");
   private static final String Щдя = new String("На предмете нет зачарования \"Эффективность 7\", будьте аккуратны тк есть шанс кика.");
   private static final int Щдв = -8355712;
   private static final double Щдж = 0.3;
   private static final double Щдщ = Double.MAX_VALUE;
   private static final double Щд7 = 0.5;
   private static final double Щдl = 0.5;
   private static final double Щдо = 0.08;
   private static final double ЩдЪ = 0.08;
   private static final double Щдй = 0.03;
   private static final double ЩдЯ = 0.08;
   private static final double ЩдЦ = 0.08;
   private static final long Щд4 = 8000L;
   private static final String Щд5 = new String("ВНИМАНИЕ !!! ");
   private static final String Щдэ = new String(
      "Для использования модуля нужно зачарование на кирке/топоре/лопате эффективность 7. Иначе модуль будет работать хуже."
   );
   private static final String Щди = new String("Блоки");
   private static final long Щд2 = 3000L;
   private static final long Щд6 = 8000L;
   private static final long Щд8 = 200L;
   private static final double Щдю = 1000.0;
   private static final long Щдм = 4000L;
   private static final double Щдь = Double.MAX_VALUE;
   private static final String Щде = new String("Блоки 2");
   private static final String ЩдМ = new String("Блоки 2");
   private static final String Щдч = new String("Блоки");
   private static final String Щдп = new String("Блоки 2");
   private static final String ЩдЫ = new String("Блоки");
   private static final String Щд诶 = new String("Блоки 2");
   private static final String ЩдБ = new String("Блоки");
   private static final String Щд西 = new String("Блоки 2");
   private static final String ЩдК = new String("Блоки");
   private static final String Щд弟 = new String("Блоки");
   private static final String ЩдО = new String("Блоки");
   private static final String ЩдВ = new String("Блоки");
   private static final String ЩдЬ = new String("Двери");
   private static final String ЩдУ = new String("Двери");
   private static final String Щдб = new String("Блоки");
   private static final String ЩдС = new String("Блоки");
   private static final String Щдд = new String("Блоки");
   private static final String ЩдИ = new String("Двери");
   private static final String Щд9 = new String("Блоки");
   private static final String Щдк = new String("Бета");
   private static final String Щд3 = new String("Флай (RW)");
   private static final Set<BlockPos> ЕЛ = ConcurrentHashMap.newKeySet();

   private boolean м(BlockState var1) {
      return var1.getBlock() instanceof DoorBlock || var1.getBlock() instanceof FenceGateBlock || var1.getBlock() instanceof TrapDoorBlock;
   }

   public static boolean method_30(BlockPos var0) {
      return var0 != null && ЕЛ.contains(var0);
   }

   private boolean ау() {
      return MC.player != null && MC.player.getPose() == Pose.SWIMMING;
   }

   private void lЧ() {
      MC.player.setShiftKeyDown(false);
      Input var1 = MC.player.input.keyPresses;
      MC.player.input.keyPresses = new Input(var1.forward(), var1.backward(), var1.left(), var1.right(), var1.jump(), false, var1.sprint());
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.field_37.reset();
      this.фК = this.ф弟 = false;
      CameraPositionSmoother.reset();
      this.Нг.clear();
      this.НЖ.clear();
      this.З = NoClipModule.PacketMode.CANCEL;
      this.тА = 0;
      this.фО = this.фВ = false;
      if (this.method_38_44d()) {
         ChatMessages.show(this.method_42e__Component_di5yuz());
      }
   }

   private boolean аМ() {
      return MC.level.getBlockState(this.method_38().below()).getBlock() instanceof TrapDoorBlock;
   }

   private void lЖ() {
      BlockPos var1 = MC.player.blockPosition().relative(MC.player.getDirection(), 1);
      this.НЖ.clear();
      this.НЖ.add(var1);
      this.НЖ.add(var1.above());
   }

   private boolean у(MovementInputEvent var1) {
      double var2 = (double)MC.player.blockPosition().getX() + 0.5 - MC.player.getX();
      double var4 = (double)MC.player.blockPosition().getZ() + 0.5 - MC.player.getZ();
      if (Math.abs(var2) < 0.08 && Math.abs(var4) < 0.08 && MC.player.getDeltaMovement().horizontalDistance() < 0.03) {
         return false;
      } else {
         double var6 = Math.toRadians((double)MC.player.getYRot());
         double var8 = Math.sin(var6);
         double var10 = Math.cos(var6);
         double var12 = -var2 * var8 + var4 * var10;
         double var14 = var2 * var10 + var4 * var8;
         this.И(var1, Math.abs(var12) < 0.08 ? 0.0F : (float)Math.signum(var12));
         var1.setLeftImpulse(Math.abs(var14) < 0.08 ? 0.0F : (float)Math.signum(var14));
         return true;
      }
   }

   private void шЮ() {
      this.фп = false;
      this.field_32 = null;
      this.Нт.clear();
      this.шА();
   }

   private void 诶(BlockPos var1) {
      this.Н2.remove(var1);
      NoClipBlockOverrides.POSITIONS.remove(var1);
      if (!this.preventGhostBlocksSetting.getValue()) {
         ЕЛ.remove(var1);
      }
   }

   private boolean А(BlockState var1) {
      return switch (var1.getBlock()) {
         case DoorBlock var4 -> var1.getValue(DoorBlock.OPEN);
         case FenceGateBlock var5 -> var1.getValue(FenceGateBlock.OPEN);
         case TrapDoorBlock var6 -> var1.getValue(TrapDoorBlock.OPEN);
         default -> false;
      };
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.lС();
      if (MC.player != null) {
         MC.player.noPhysics = false;
      }

      CameraPositionSmoother.reset();
      this.шЮ();
      this.НА.clear();
      this.field_36 = null;
      ЕЛ.clear();
      this.Н2.clear();
      NoClipBlockOverrides.POSITIONS.clear();
      this.фК = this.фЫ = this.ф诶 = false;
      this.тт = 1;
      this.field_38 = BlockPos.ZERO;
      this.шА();
      this.lЬ();
      if (MC.player != null && (this.method_38_44d() || this.modeSetting.is(ЩдП))) {
         this.lЧ();
      }
   }

   private void шА() {
      this.lШ();
      if (this.тГ != -1) {
         if (MC.player != null && MC.gameMode != null) {
            MC.player.getInventory().setSelectedSlot(this.тГ);
            MC.gameMode.ensureHasSentCarriedItem();
         }

         this.тГ = -1;
      }
   }

   private void 必(MovementInputEvent var1) {
      if (this.фО && MC.player != null && MC.level != null) {
         if (this.З == NoClipModule.PacketMode.MOVE) {
            if (this.тА > 2) {
               this.И(var1, 1.0F);
            } else if (this.тА == 0) {
               this.З = NoClipModule.PacketMode.CANCEL;
            }

            if (this.тА > 0) {
               this.тА--;
            }
         } else {
            boolean var2 = this.аЯ();
            var1.setSprinting(var2 && !this.фВ);
            if (!var2) {
               this.И(var1, 0.0F);
               var1.setSprinting(false);
               this.фВ = true;
               this.тА = 1;
            } else {
               if (this.фВ) {
                  if (this.у(var1)) {
                     var1.setSprinting(false);
                     MC.player.setSprinting(false);
                     return;
                  }

                  this.фВ = false;
                  this.тА = 1;
                  var1.setSprinting(true);
               }

               this.И(var1, 1.0F);
               if (this.тА == 0 && MC.player.onGround()) {
                  var1.setJumping(true);
               }

               if (this.тА > 0) {
                  this.тА--;
               }
            }
         }
      }
   }

   private void lШ() {
      if (this.ф弟) {
         AutoToolModule var1 = this.method_41c__AutoToolModule_1aw06l7();
         if (var1 != null) {
            var1.endExternalControl();
         }

         this.ф弟 = false;
      }
   }

   private void lэ() {
      if (this.l.hasElapsed(this.useDelayMillisSetting.getValue().longValue())) {
         BlockPos var1 = this.method_38().below();
         if (!MC.level.isEmptyBlock(var1) && MC.level.getBlockState(var1).getBlock() instanceof TrapDoorBlock) {
            this.Щ(var1);
            this.l.reset();
         }
      }
   }

   public NoClipModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.modeSetting = new ModeSetting(ЩСю, new SettingOption(ЩСм), new SettingOption(ЩСь), new SettingOption(ЩСи), new SettingOption(ЩСе));
      this.delaySetting = new SliderSetting(ЩСМ, 500.0F, 0.0F, 500.0F).withStep(50.0F).visibleWhen(() -> this.modeSetting.is(Щд3));
      this.jumpDelaySetting = new SliderSetting(ЩС诶, 0.0F, 0.0F, 10.0F).withStep(1.0F).visibleWhen(() -> !this.modeSetting.is(Щдк));
      this.breakingSpeedSetting = new SliderSetting(ЩС西, 1.0F, 0.1F, 1.0F).withStep(0.05F).visibleWhen(() -> this.modeSetting.is(Щд9));
      this.useDelayMillisSetting = new SliderSetting(ЩСО, 400.0F, 0.0F, 2000.0F).withStep(10.0F).visibleWhen(() -> this.modeSetting.is(ЩдИ));
      this.Ща = new BooleanSetting(ЩСб, false).visibleWhen(() -> this.modeSetting.is(Щдд));
      this.аЙ = new SliderSetting(ЩСС, 200.0F, 50.0F, 2000.0F).withStep(25.0F).visibleWhen(this.Ща::getValue);
      this.Щс = new BooleanSetting(ЩС3, false).visibleWhen(() -> this.modeSetting.is(ЩдС));
      this.Щх = new BooleanSetting(ЩС衣, false).visibleWhen(() -> this.modeSetting.is(Щдб));
      this.Щ必 = new BooleanSetting(ЩСХ, false).visibleWhen(() -> this.modeSetting.is(ЩдУ));
      this.ЩП = new BooleanSetting(ЩС1, false).visibleWhen(() -> this.modeSetting.is(ЩдЬ));
      this.Щф = new BooleanSetting(ЩСн, false).visibleWhen(() -> this.modeSetting.is(ЩдВ));
      this.Щл = new BooleanSetting(ЩС_, false).visibleWhen(() -> this.modeSetting.is(ЩдО));
      this.ЩД = new BooleanSetting(ЩС0, false).visibleWhen(() -> this.modeSetting.is(Щд弟));
      this.breakOccupiedBlocksSetting = new BooleanSetting(ЩСу, false).visibleWhen(() -> this.modeSetting.is(ЩдК));
      this.preventGhostBlocksSetting = new BooleanSetting(ЩСI, false).visibleWhen(() -> this.modeSetting.is(ЩдБ) || this.modeSetting.is(Щд西));
      this.Щз = new BooleanSetting(ЩСы, false).visibleWhen(() -> this.modeSetting.is(ЩдЫ) || this.modeSetting.is(Щд诶));
      this.аФ = new SliderSetting(ЩСш, 200.0F, 0.0F, 2000.0F).withStep(10.0F).visibleWhen(() -> this.modeSetting.is(Щдч) || this.modeSetting.is(Щдп));
      this.аЮ = new SliderSetting(ЩдН, 12.0F, 1.0F, 20.0F).withStep(1.0F).visibleWhen(() -> this.modeSetting.is(ЩдМ));
      this.Щр = new BooleanSetting(Щдс, true).visibleWhen(() -> this.modeSetting.is(Щди) || this.modeSetting.is(Щде));
      this.field_37 = new ElapsedTimer();
      this.l = new ElapsedTimer();
      this.о = new ElapsedTimer();
      this.Ъ = new ElapsedTimer();
      this.й = new ElapsedTimer();
      this.Нт = new ArrayList<>();
      this.НА = new ArrayList<>();
      this.Н2 = new ConcurrentHashMap<>();
      this.Д = new CopyOnWriteArrayList<>();
      this.field_38 = BlockPos.ZERO;
      this.тГ = -1;
      this.тт = 1;
      this.Нг = new CopyOnWriteArrayList<>();
      this.НЖ = new CopyOnWriteArrayList<>();
      this.З = NoClipModule.PacketMode.CANCEL;
      this.postListener = this::т;
      this.playerTickEventListener = this::у8;
      this.packetReceiveEventListener = this::Я衣;
      this.packetSendEventListener = this::必;
      this.movementInputEventListener = this::Х;
      this.playerPoseEventListener = this::у;
      this.worldRenderEventListener = this::Ях;
      this.inputKeyEventListener = this::Х;
      this.playerSyncEventListener = new EventListener<PlayerSyncEvent>() {
         private static final int аТл = Integer.MIN_VALUE;

         {
            Objects.requireNonNull(NoClipModule.this);
         }

         public void onEvent(PlayerSyncEvent event) {
            this.handleEvent(event);
         }

         public void handleEvent(PlayerSyncEvent event) {
            if (NoClipModule.this.isEnabled() && NoClipModule.this.method_38_44d()) {
               event.setPitch(0.0F);
            }
         }

         @Override
         public int getPriority() {
            return Integer.MIN_VALUE;
         }
      };
      this.addSettings(
         new Setting[]{
            this.modeSetting,
            this.delaySetting,
            this.jumpDelaySetting,
            this.breakingSpeedSetting,
            this.useDelayMillisSetting,
            this.ЩП,
            this.Щ必,
            this.Щф,
            this.аЮ,
            this.Щр,
            this.Щз,
            this.аФ
         }
      );
   }

   private boolean И(BlockPos var1, BlockState var2) {
      if (!this.ЯЯ(var1)) {
         return false;
      } else if (var2.isAir()) {
         this.Т(var1);
         return this.Щр.getValue();
      } else {
         this.诶(var1);
         if (!this.preventGhostBlocksSetting.getValue()) {
            return false;
         } else {
            this.з(var1);
            return true;
         }
      }
   }

   private void шИ() {
      this.field_32 = null;
      if (this.Нт.isEmpty()) {
         this.шЮ();
      } else {
         this.шт();
      }
   }

   private Component method_42e__Component_di5yuz() {
      return Component.literal(Щд5)
         .withStyle(new ChatFormatting[]{ChatFormatting.RED, ChatFormatting.BOLD})
         .append(Component.literal(Щдэ).withStyle(ChatFormatting.YELLOW));
   }

   private void Х(InputKeyEvent var1) {
      if (this.isEnabled() && this.modeSetting.is(ЩдТ) && this.фО && MC.gui.screen() == null && var1.getAction() == 1 && var1.getKeyCode() == 75) {
         this.l2();
      }
   }

   private Component method_44b__Component_di5yuz() {
      return Component.literal(Щдя).withStyle(ChatFormatting.GOLD);
   }

   private void Ях(WorldRenderEvent var1) {
      if (this.isEnabled() && this.modeSetting.is(ЩдЧ) && MC.player != null) {
         for (BlockPos var3 : this.НЖ) {
            WorldGeometryRenderer.drawBox(
               var1.getPoseStack(),
               var1.getBuffers().getBuffer(XrayRenderTypes.LINES),
               var1.getCameraPosition(),
               (double)var3.getX(),
               (double)var3.getY(),
               (double)var3.getZ(),
               (double)var3.getX() + 1.0,
               (double)var3.getY() + 1.0,
               (double)var3.getZ() + 1.0,
               this.фО ? -1 : -8355712,
               false
            );
         }
      }
   }

   private boolean Яу(BlockPos var1) {
      if (var1 != null && !MC.level.isEmptyBlock(var1)) {
         BlockState var2 = MC.level.getBlockState(var1);
         int var3 = this.method_418__int(var2);
         if (var3 != -1 && !this.ЯА(MC.player.getInventory().getItem(var3))) {
            this.у(var2, var3);
            return false;
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   private void l弟() {
      BlockPos var1 = null;
      if (this.З == NoClipModule.PacketMode.CANCEL && MC.gameMode != null) {
         for (BlockPos var3 : this.НЖ) {
            if (!MC.level.getBlockState(var3).isAir()) {
               var1 = var3;
               break;
            }
         }
      }

      if (var1 != null && MC.hitResult instanceof BlockHitResult var4) {
         this.а(MC.level.getBlockState(var1));
         Direction var6 = var4.getDirection();
         if (MC.gameMode.continueDestroyBlock(var1, var6)) {
            MC.level.addBreakingBlockEffect(var1, var6);
            MC.player.swing(InteractionHand.MAIN_HAND);
         }
      } else {
         this.lШ();
      }
   }

   private void Т(BlockPos var1) {
      this.Н2.remove(var1);
      if (this.Щр.getValue()) {
         ЕЛ.add(var1);
         NoClipBlockOverrides.POSITIONS.add(var1);
      } else {
         ЕЛ.remove(var1);
         NoClipBlockOverrides.POSITIONS.remove(var1);
      }
   }

   private boolean method_38_30() {
      return !this.аЯ() && (MC.player.horizontalCollision || this.О() <= 0.3);
   }

   private void lФ() {
      boolean var1 = MC.options.keyUp.isDown();
      double var2 = (MC.options.keyJump.isDown() ? 1.0 : 0.0) - (MC.options.keyShift.isDown() ? 1.0 : 0.0);
      if (!MC.player.onGround() && (var1 || var2 != 0.0) && this.field_37.hasElapsed(this.delaySetting.getValue().longValue())) {
         double var4 = 1.5;
         double var6 = Math.toRadians((double)MC.player.getYRot());
         if (MC.options.getCameraType().isFirstPerson()) {
            CameraPositionSmoother.beginTransition(MC.player);
         } else {
            CameraPositionSmoother.reset();
         }

         MC.player
            .setPos(MC.player.getX() + (var1 ? -Math.sin(var6) * var4 : 0.0), MC.player.getY() + var2, MC.player.getZ() + (var1 ? Math.cos(var6) * var4 : 0.0));
         this.field_37.reset();
      }
   }

   private void з(BlockPos var1) {
      if (MC.player != null && MC.getConnection() != null && MC.level != null && !MC.level.isEmptyBlock(var1)) {
         this.必(var1);
         Direction var2 = this.И(var1);
         MC.getConnection().send(new ServerboundPlayerActionPacket(Action.START_DESTROY_BLOCK, var1, var2));
         MC.getConnection().send(new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, var1, var2));
         this.шм();
      }
   }

   private double О() {
      Direction var1 = MC.player.getDirection();
      BlockPos var2 = MC.player.blockPosition().relative(var1, 1);
      AABB var3 = MC.player.getBoundingBox();

      return switch (var1) {
         case NORTH -> var3.minZ - ((double)var2.getZ() + 1.0);
         case SOUTH -> (double)var2.getZ() - var3.maxZ;
         case WEST -> var3.minX - ((double)var2.getX() + 1.0);
         case EAST -> (double)var2.getX() - var3.maxX;
         default -> Double.MAX_VALUE;
      };
   }

   private void 必(PacketSendEvent var1) {
      if (this.isEnabled() && this.modeSetting.is(ЩдЮ)) {
         this.Т(var1);
      } else if (this.isEnabled() && this.Ща.getValue() && this.modeSetting.is(Щдъ) && !this.фБ) {
         Packet var2 = var1.getPacket();
         if (!(var2 instanceof ServerboundKeepAlivePacket) && !(var2 instanceof ServerboundPongPacket)) {
            var1.setCancelled(true);
            this.Д.add(var2);
         }
      }
   }

   private void ш9() {
      if (this.НА.isEmpty()) {
         BlockPos var1 = this.method_38();
         Direction var2 = MC.player.getDirection();

         for (int var3 = 1; var3 <= 2; var3++) {
            for (int var4 = 0; var4 < 3; var4++) {
               this.у(this.НА, var1.relative(var2, var3).above(var4));
            }
         }
      }
   }

   public static boolean method_33(int var0) {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         NoClipModule var1 = DimasikClient.getInstance().getManagers().getModules().getNoClip();
         return var1 != null
            && var1.isEnabled()
            && var1.method_38_44d()
            && Minecraft.getInstance().player != null
            && Minecraft.getInstance().player.getId() == var0;
      } else {
         return false;
      }
   }

   private void у(PlayerPoseEvent var1) {
      if (this.isEnabled() && this.modeSetting.is(ЩдO) && this.фО) {
         var1.setPose(Pose.STANDING);
      }
   }

   private void Щ(BlockPos var1) {
      ((MinecraftItemUseCooldownAccessor)MC).setItemUseCooldown(0);
      MC.gameMode.useItemOn(MC.player, InteractionHand.MAIN_HAND, new BlockHitResult(Vec3.atCenterOf(var1), Direction.UP, var1, false));
      MC.player.swing(InteractionHand.MAIN_HAND);
   }

   private void Я衣(PacketReceiveEvent var1) {
      if (this.isEnabled() && this.modeSetting.is(ЩдЛ)) {
         this.Яр(var1);
      } else if (this.isEnabled() && this.method_38_44d()) {
         boolean var2 = this.Щр.getValue();
         Packet var10000 = var1.getPacket();
         Objects.requireNonNull(var10000);
         Object var3 = var10000;
         switch (var3) {
            case ClientboundBlockDestructionPacket var5:
               if (var2 && ЕЛ.contains(var5.getPos())) {
                  var1.setCancelled(true);
               }
               break;
            case ClientboundLevelEventPacket var6:
               if (var2 && var6.getType() == 2001 && ЕЛ.contains(var6.getPos())) {
                  var1.setCancelled(true);
               }
               break;
            case ClientboundSoundPacket var7:
               if (var2 && ЕЛ.contains(BlockPos.containing(var7.getX(), var7.getY(), var7.getZ()))) {
                  var1.setCancelled(true);
               }
               break;
            case ClientboundBlockUpdatePacket var8:
               if (this.И(var8.getPos().immutable(), var8.getBlockState())) {
                  var1.setCancelled(true);
               }
               break;
            case ClientboundSectionBlocksUpdatePacket var9:
               boolean[] var10 = new boolean[]{false};
               var9.runUpdates((var2x, var3x) -> var10[0] |= this.И(var2x.immutable(), var3x));
               if (var10[0]) {
                  var1.setCancelled(true);
               }
               break;
            default:
               break;
         }
      }
   }

   private void Т(PacketSendEvent var1) {
      if (this.фО && this.З == NoClipModule.PacketMode.CANCEL && MC.player != null && var1.getPacket() instanceof ServerboundPongPacket) {
         var1.setCancelled(true);
      }
   }

   private void шт() {
      if (this.Нт.isEmpty()) {
         this.шЮ();
      } else {
         this.field_32 = this.Нт.removeFirst();
         if (this.Яу(this.field_32)) {
            this.шИ();
         } else {
            this.必(this.field_32);
            MC.gameMode.startDestroyBlock(this.field_32, this.И(this.field_32));
            this.шм();
         }
      }
   }

   private void у(BlockState var1, int var2) {
      if (!this.а(var1)) {
         MC.player.getInventory().setSelectedSlot(var2);
      }

      MC.gameMode.ensureHasSentCarriedItem();
   }

   private void lУ() {
      long var1 = System.currentTimeMillis() - 8000L;
      this.Н2.forEach((var3, var4) -> {
         if (var4 < var1 && this.Н2.remove(var3, var4)) {
            ЕЛ.remove(var3);
         }
      });
   }

   private Direction И(BlockPos var1) {
      VoxelShape var2 = MC.level.getBlockState(var1).getCollisionShape(MC.level, var1);
      AABB var3 = var2.isEmpty() ? new AABB(var1) : var2.bounds().move(var1);
      Vec3 var4 = MC.player.getEyePosition();
      Direction var5 = this.у(var3, var4);
      if (var5 != null) {
         return var5;
      } else if (var4.y >= var3.maxY) {
         return Direction.UP;
      } else {
         return var4.y <= var3.minY ? Direction.DOWN : MC.player.getDirection().getOpposite();
      }
   }

   private AutoToolModule method_41c__AutoToolModule_1aw06l7() {
      return DimasikClient.getInstance().getManagers().getModules().getAutoTool();
   }

   private void шБ() {
      long var1 = System.currentTimeMillis();
      if (this.field_36 == null) {
         if (var1 >= this.必в) {
            while (!this.НА.isEmpty()) {
               BlockPos var3 = this.НА.removeFirst();
               if (!MC.level.isEmptyBlock(var3)) {
                  BlockState var4 = MC.level.getBlockState(var3);
                  int var5 = MC.player.getInventory().getSelectedSlot();
                  int var6 = this.method_418__int(var4);
                  this.тГ = -1;
                  if (var6 != -1 && var6 != var5) {
                     this.тГ = var5;
                     this.у(var4, var6);
                  }

                  this.必(var3);
                  MC.getConnection().send(new ServerboundPlayerActionPacket(Action.START_DESTROY_BLOCK, var3, this.И(var3)));
                  this.шм();
                  this.field_36 = var3;
                  this.必Ч = var1;
                  return;
               }
            }
         }
      } else if (MC.level.isEmptyBlock(this.field_36)) {
         this.шх();
      } else if (var1 - this.必Ч > 200L) {
         MC.getConnection().send(new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, this.field_36, this.И(this.field_36)));
         this.шх();
      }
   }

   private void ЯЪ(int var1) {
      this.НА.clear();
      BlockPos var2 = this.method_38();
      Direction var3 = MC.player.getDirection();

      for (int var4 = 1; var4 <= var1; var4++) {
         for (int var5 = 0; var5 < 2; var5++) {
            this.у(this.НА, var2.relative(var3, var4).above(var5));
         }
      }

      if (this.breakOccupiedBlocksSetting.getValue()) {
         for (int var6 = 0; var6 < 2; var6++) {
            this.у(this.НА, var2.above(var6));
         }
      }
   }

   private boolean ЯА(ItemStack var1) {
      return !var1.is(ItemTags.PICKAXES) && !var1.is(ItemTags.AXES) && !var1.is(ItemTags.SHOVELS);
   }

   private void у8(PlayerTickEvent var1) {
      if (this.isEnabled() && MC.player != null && MC.level != null && MC.gameMode != null) {
         this.фК = false;
         if (this.modeSetting.is(Щдф)) {
            this.lЕ();
         } else {
            if (this.фО || !this.Нг.isEmpty()) {
               this.lС();
            }

            if (this.modeSetting.is(Щдл)) {
               this.lФ();
            } else {
               boolean var2 = this.method_38_44d();
               boolean var3 = this.modeSetting.is(ЩдД);
               if (var2 || var3) {
                  if (var2 && this.Щз.getValue()) {
                     this.lв();
                  }

                  MC.player.noPhysics = false;
                  if (!var2 || !this.Щр.getValue()) {
                     ЕЛ.clear();
                     NoClipBlockOverrides.POSITIONS.clear();
                  }

                  this.lУ();
                  if (this.modeSetting.is(ЩдШ) && this.Щф.getValue() && this.ау()) {
                     this.шы();
                  }

                  if (var3) {
                     ((MinecraftItemUseCooldownAccessor)MC).setItemUseCooldown(0);
                  }

                  if (var2) {
                     ((MultiPlayerGameModeAccessor)MC.gameMode).setBlockBreakingCooldown(0);
                  }

                  if (var3 && this.Щ必.getValue() && this.аМ()) {
                     this.lэ();
                  } else {
                     MC.player.noJumpDelay = 0;
                     boolean var4 = MC.player.horizontalCollision;
                     if (MC.player.onGround() && this.field_37.hasElapsed(this.jumpDelaySetting.getValue().longValue() * 50L)) {
                        this.фК = true;
                        this.field_37.reset();
                        if (var3 && var4) {
                           this.шЯ();
                        }

                        if (this.modeSetting.is(Щдз) && !this.Щл.getValue()) {
                           this.шу();
                        }

                        if (this.modeSetting.is(Щдр) && !this.Щл.getValue()) {
                           this.ш9();
                        }
                     }
                  }

                  if (this.modeSetting.is(ЩдГ)) {
                     if (this.Щл.getValue()) {
                        this.ша();
                     } else if (this.фп) {
                        this.шI();
                     }
                  }

                  if (this.modeSetting.is(Щдт)) {
                     if (this.Щл.getValue()) {
                        this.ша();
                     } else {
                        this.ш9();
                        this.шБ();
                     }
                  }

                  if (var2 && !this.Щл.getValue() && this.аФ.getValue() > 0.0F && !this.фп && this.о.hasElapsed(this.аФ.getValue().longValue())) {
                     if (this.modeSetting.is(ЩдА)) {
                        this.шу();
                     } else {
                        this.ш9();
                     }

                     this.о.reset();
                  }

                  if (this.Ща.getValue() && this.modeSetting.is(Щдг)) {
                     if (!this.Д.isEmpty() && this.й.getElapsedMillis() > this.аЙ.getValue().longValue()) {
                        this.lЬ();
                     }
                  } else if (!this.Д.isEmpty()) {
                     this.lЬ();
                  }
               }
            }
         }
      }
   }

   private void шм() {
      if (MC.player != null) {
         MC.player.swing(InteractionHand.MAIN_HAND);
      }
   }

   private void lв() {
      if (this.isEnabled() && this.method_38_44d() && MC.player != null && MC.level != null) {
         this.lЧ();
         AABB var1 = MC.player.getDimensions(Pose.STANDING).makeBoundingBox(MC.player.position());
         if (MC.player.getPose() != Pose.STANDING && MC.level.noCollision(MC.player, var1)) {
            MC.player.setPose(Pose.STANDING);
         }
      }
   }

   private int method_418__int(BlockState var1) {
      int var2 = -1;
      float var3 = 1.0F;

      for (int var4 = 0; var4 < 9; var4++) {
         ItemStack var5 = MC.player.getInventory().getItem(var4);
         if (!var5.isEmpty() && this.Ям(var5)) {
            float var6 = var5.getDestroySpeed(var1);
            int var7 = this.п(var5);
            if (var6 > 1.0F && var7 > 0) {
               var6 += (float)(var7 * var7) + 1.0F;
            }

            if (var6 > var3) {
               var3 = var6;
               var2 = var4;
            }
         }
      }

      return var2;
   }

   private void шы() {
      int var1 = MC.player.getInventory().getSelectedSlot();
      BlockPos var2 = this.method_38();
      this.ь(var2);
      this.ь(var2.above());
      this.lШ();
      MC.player.getInventory().setSelectedSlot(var1);
      MC.gameMode.ensureHasSentCarriedItem();
   }

   private void шх() {
      this.шА();
      this.field_36 = null;
      this.必в = System.currentTimeMillis() + (long)(1000.0 / (double)this.аЮ.getValue().floatValue());
   }

   private boolean т(Packet<?> var1) {
      return var1 instanceof ClientboundBlockUpdatePacket
         || var1 instanceof ClientboundSectionBlocksUpdatePacket
         || var1 instanceof ClientboundBlockChangedAckPacket;
   }

   private void l2() {
      ClientPacketListener var1 = MC.getConnection();
      if (MC.level != null && var1 != null) {
         for (Packet var3 : this.Нг) {
            this.Нг.remove(var3);
            Objects.requireNonNull(var3);
            switch (var3) {
               case ClientboundBlockUpdatePacket var6:
                  var1.handleBlockUpdate(var6);
                  break;
               case ClientboundSectionBlocksUpdatePacket var7:
                  var1.handleChunkBlocksUpdate(var7);
                  break;
               case ClientboundBlockChangedAckPacket var8:
                  var1.handleBlockChangedAck(var8);
                  break;
               default:
                  break;
            }
         }

         if (this.Нг.isEmpty() && MC.player != null && MC.gameMode != null) {
            MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
         }
      } else {
         this.Нг.clear();
      }
   }

   private boolean Ям(ItemStack var1) {
      return var1.is(ItemTags.PICKAXES) || var1.is(ItemTags.AXES) || var1.is(ItemTags.SHOVELS) || var1.is(ItemTags.HOES);
   }

   private int п(ItemStack var1) {
      return EnchantmentHelper.getItemEnchantmentLevel(
         (Holder)MC.level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).get(Enchantments.EFFICIENCY).orElseThrow(), var1
      );
   }

   private void lС() {
      this.lШ();
      if (this.фО) {
         this.l2();
      } else {
         this.Нг.clear();
      }

      this.НЖ.clear();
      this.З = NoClipModule.PacketMode.CANCEL;
      this.тА = 0;
      this.фО = this.фВ = false;
   }

   private void Яр(PacketReceiveEvent var1) {
      if (this.фО && this.З == NoClipModule.PacketMode.CANCEL && MC.player != null) {
         Packet var2 = var1.getPacket();
         if (this.т(var2)) {
            this.Нг.add(var2);
            var1.setCancelled(true);
         } else if (var2 instanceof ClientboundPlayerPositionPacket) {
            MC.execute(this::l2);
            this.З = NoClipModule.PacketMode.MOVE;
            this.тА = 4;
         }
      }
   }

   private void у(List<BlockPos> var1, BlockPos var2) {
      if (!MC.level.isEmptyBlock(var2)) {
         var1.add(var2);
      }
   }

   private void 必(BlockPos var1) {
      if (var1 != null) {
         BlockPos var2 = var1.immutable();
         this.Н2.put(var2, System.currentTimeMillis());
         if (this.Щр.getValue()) {
            ЕЛ.add(var2);
         }
      }
   }

   private boolean ЯЯ(BlockPos var1) {
      return this.Н2.containsKey(var1) || ЕЛ.contains(var1) || NoClipBlockOverrides.POSITIONS.contains(var1);
   }

   private void И(MovementInputEvent var1, float var2) {
      var1.setForwardPressed(var2 > 0.0F);
      var1.setBackwardPressed(var2 < 0.0F);
      var1.setForwardImpulse(var2);
   }

   private void шЯ() {
      if (this.l.hasElapsed(this.useDelayMillisSetting.getValue().longValue())) {
         BlockPos var1 = this.method_445__BlockPos_8chxhf();
         if (var1 != null && !MC.level.isEmptyBlock(var1)) {
            BlockState var2 = MC.level.getBlockState(var1);
            if (this.м(var2) && !this.А(var2)) {
               this.Щ(var1);
            }

            this.l.reset();
         }
      }
   }

   private void ь(BlockPos var1) {
      if (var1 != null && !MC.level.isEmptyBlock(var1) && !this.Яу(var1)) {
         this.必(var1);
         Direction var2 = this.И(var1);
         MC.gameMode.startDestroyBlock(var1, var2);
         this.шм();
         MultiPlayerGameModeAccessor var3 = (MultiPlayerGameModeAccessor)MC.gameMode;
         var3.setBlockBreakingCooldown(0);
         var3.setCurrentBreakingProgress(this.breakingSpeedSetting.getValue());
         MC.gameMode.continueDestroyBlock(var1, var2);
      }
   }

   private boolean method_38_44d() {
      return this.modeSetting.is(Щдх) || this.modeSetting.is(Щд必);
   }

   private void Х(MovementInputEvent var1) {
      if (!this.isEnabled()) {
         this.фК = false;
      } else if (this.modeSetting.is(ЩдЭ)) {
         this.фК = false;
         this.必(var1);
      } else if (this.modeSetting.is(ЩдЙ)) {
         this.фК = false;
         var1.setSneaking(false);
      } else {
         boolean var2 = this.method_38_44d();
         boolean var3 = this.modeSetting.is(ЩдФ);
         if (!var2 && !var3) {
            this.фК = false;
         } else {
            if (var3 && this.ЩП.getValue()) {
               var1.setSneaking(true);
            }

            if (var2 && this.Щз.getValue()) {
               var1.setSneaking(false);
            }

            if (this.фК) {
               var1.setJumping(true);
               this.фК = false;
            }
         }
      }
   }

   private int М(BlockPos var1) {
      int var2 = var1.getX() - this.field_38.getX();
      int var3 = var1.getZ() - this.field_38.getZ();

      return switch (MC.player.getDirection()) {
         case NORTH -> -var3;
         case SOUTH -> var3;
         case WEST -> -var2;
         case EAST -> var2;
         default -> 0;
      };
   }

   private void т(PlayerTickEvent.Post var1) {
      if (this.isEnabled() && MC.player != null && MC.level != null && this.method_38_44d() && this.Щз.getValue()) {
         this.lв();
      }
   }

   private BlockPos method_445__BlockPos_8chxhf() {
      return MC.hitResult instanceof BlockHitResult var1 ? var1.getBlockPos() : null;
   }

   private void lЬ() {
      if (!this.Д.isEmpty()) {
         this.фБ = true;

         for (Packet var2 : this.Д) {
            SilentPacketSender.send(var2);
         }

         this.фБ = false;
         this.Д.clear();
         this.й.reset();
      }
   }

   private boolean а(BlockState var1) {
      AutoToolModule var2 = this.method_41c__AutoToolModule_1aw06l7();
      if (var2 != null && var2.beginExternalControl()) {
         this.ф弟 = true;
         var2.selectExternalTool(var1);
         return true;
      } else {
         return false;
      }
   }

   private BlockPos method_38() {
      return BlockPos.containing(MC.player.position());
   }

   private void ша() {
      if (!this.ф诶) {
         if (!this.фЫ) {
            this.ЯЪ(this.тт);
            this.field_38 = this.method_38();
            this.фЫ = true;
         }

         this.шБ();
         if (this.НА.isEmpty() && this.field_36 == null) {
            this.фЫ = false;
            this.ф诶 = true;
            this.Ъ.reset();
         }
      } else if (this.М(this.method_38()) >= this.тт || this.Ъ.hasElapsed(4000L)) {
         this.ф诶 = false;
         if (this.ЩД.getValue()) {
            this.тт = this.тт == 1 ? 2 : 1;
         }
      }
   }

   private void шу() {
      if (!this.фп) {
         Direction var1 = MC.player.getDirection();
         BlockPos var2 = this.method_38();
         this.Нт.clear();
         if (this.Щх.getValue() && this.ау()) {
            this.у(this.Нт, var2.relative(var1));
         } else {
            int var3 = this.ЩД.getValue() ? 2 : 1;

            for (int var4 = 1; var4 <= var3; var4++) {
               for (int var5 = 0; var5 < 2; var5++) {
                  this.у(this.Нт, var2.relative(var1, var4).above(var5));
               }
            }
         }

         if (this.breakOccupiedBlocksSetting.getValue()) {
            for (int var8 = 0; var8 < 2; var8++) {
               this.у(this.Нт, var2.above(var8));
            }
         }

         if (!this.Нт.isEmpty()) {
            boolean var9 = true;

            for (BlockPos var11 : this.Нт) {
               int var6 = this.method_418__int(MC.level.getBlockState(var11));
               if (var6 == -1) {
                  var9 = false;
               } else {
                  ItemStack var7 = MC.player.getInventory().getItem(var6);
                  if (this.ЯА(var7) || this.п(var7) < 7) {
                     var9 = false;
                  }
               }
            }

            this.ф西 = var9;
            if (!this.ф西 && System.currentTimeMillis() - this.必ж > 3000L) {
               ChatMessages.show(this.method_44b__Component_di5yuz());
               this.必ж = System.currentTimeMillis();
            }

            if (this.Щс.getValue()) {
               this.Нт
                  .sort(
                     Comparator.<BlockPos>comparingInt(var1x -> Math.abs(var1x.getX() - var2.getX()) + Math.abs(var1x.getZ() - var2.getZ()))
                        .thenComparingInt(Vec3i::getY)
                  );
            }

            this.тГ = MC.player.getInventory().getSelectedSlot();
            this.фп = true;
            this.必Т = System.currentTimeMillis();
            MC.gameMode.ensureHasSentCarriedItem();
            this.шт();
         }
      }
   }

   private Direction у(AABB var1, Vec3 var2) {
      Direction var3 = null;
      double var4 = Double.MAX_VALUE;
      if (var2.x <= var1.minX) {
         var4 = var1.minX - var2.x;
         var3 = Direction.WEST;
      }

      if (var2.x >= var1.maxX && var2.x - var1.maxX < var4) {
         var4 = var2.x - var1.maxX;
         var3 = Direction.EAST;
      }

      if (var2.z <= var1.minZ && var1.minZ - var2.z < var4) {
         var4 = var1.minZ - var2.z;
         var3 = Direction.NORTH;
      }

      if (var2.z >= var1.maxZ && var2.z - var1.maxZ < var4) {
         var3 = Direction.SOUTH;
      }

      return var3;
   }

   private void lЕ() {
      this.lЖ();
      if (!this.фО) {
         if (!this.method_38_30()) {
            return;
         }

         this.фО = true;
         this.З = NoClipModule.PacketMode.CANCEL;
         this.тА = 1;
         this.фВ = true;
      }

      this.l弟();
   }

   private void шI() {
      if (System.currentTimeMillis() - this.必Т > 8000L) {
         this.шЮ();
      } else if (!this.ф西) {
         if (this.field_32 != null && !MC.level.isEmptyBlock(this.field_32)) {
            if (this.ф弟) {
               this.а(MC.level.getBlockState(this.field_32));
            }

            ((MultiPlayerGameModeAccessor)MC.gameMode).setBlockBreakingCooldown(0);
            boolean var3 = MC.gameMode.continueDestroyBlock(this.field_32, this.И(this.field_32));
            this.шм();
            if (var3) {
               MC.gameMode.stopDestroyBlock();
               this.шИ();
            }
         } else {
            this.шИ();
         }
      } else {
         if (this.field_32 != null) {
            this.ь(this.field_32);
         }

         for (BlockPos var2 : this.Нт) {
            this.ь(var2);
         }

         this.шЮ();
      }
   }

   private boolean аЯ() {
      if (MC.level != null && !this.НЖ.isEmpty()) {
         for (BlockPos var2 : this.НЖ) {
            if (!MC.level.getBlockState(var2).isAir()) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private static enum PacketMode {
      CANCEL,
      MOVE;
   }
}
