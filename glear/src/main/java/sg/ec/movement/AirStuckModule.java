package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.InputConstants;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.lang.reflect.Method;
import java.util.Objects;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.network.protocol.game.ServerboundClientTickEndPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerInputPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.StatusOnly;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.PositionMoveRotation;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public class AirStuckModule extends Module {
   private final ModeSetting modeSetting;
   private volatile Vec3 Е2;
   private volatile Vec3 Е6;
   private volatile LocalPlayer г;
   private volatile Object к;
   private volatile Object field_33;
   private boolean фГ;
   private volatile int ГШ;
   private volatile Packet<?> а;
   private volatile Packet<?> с;
   private volatile boolean фт;
   private boolean фА;
   private float Гх;
   private float Г必;
   private final BooleanSetting Нп;
   private final BooleanSetting swapChestplateSetting;
   private final BooleanSetting extraDistanceSetting;
   private final SliderSetting distanceSetting;
   private Vec3 Е8;
   private final InventoryActionPause П;
   private LocalPlayer Ж;
   private int ГР;
   private int Гз;
   private boolean фг;
   private boolean фЖ;
   private final AirStuckModule.WorldTickBridge З;
   private final EventListener<PlayerSyncEvent> playerSyncEventListener;
   private final EventListener<LocalPlayerMoveEvent> localPlayerMoveEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PlayerMoveEvent> playerMoveEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<PacketSendObservedEvent> packetSendObservedEventListener;
   private static final String MODULE_NAME = new String("AirStuck");
   private static final String MODULE_DESCRIPTION = new String("Замораживает модель игрока в воздухе");
   private static final String ЕВ弟 = new String("Режим");
   private static final String ЕВО = new String("Обычный");
   private static final String ЕВВ = new String("ReallyWorld");
   private static final String ЕВЬ = new String("RwTest");
   private static final String ЕВУ = new String("Reallyworld 360 (1.17.1)");
   private static final String ЕВб = new String("Свап нагрудника");
   private static final String ЕВС = new String("Дополнительная дистанция");
   private static final String ЕВд = new String("Дистанция");
   private static final float ЕВИ = 6.0F;
   private static final float ЕВ9 = 5.0F;
   private static final float ЕВк = 0.1F;
   private static final String ЕВ3 = new String("ReallyWorld");
   private static final String ЕВ衣 = new String("RwTest");
   private static final String ЕВХ = new String("Легитный");
   private static final String ЕВ1 = new String("ReallyWorld");
   private static final String ЕВн = new String("ReallyWorld");
   private static final double ЕВ_ = -0.05;
   private static final String ЕВ0 = new String("ReallyWorld");
   private static final String ЕВу = new String("RwTest");
   private static final String ЕВI = new String("ReallyWorld");
   private static final String ЕВы = new String("ReallyWorld");
   private static final float ЕВш = 0.001F;
   private static final float ЕВц = 0.001F;
   private static final double ЕЬЕ = 0.03;
   private static final String ЕЬЗ = new String("ReallyWorld");
   private static final String ЕЬН = new String("ReallyWorld");
   private static final String ЕЬЩ = new String("ReallyWorld");
   private static final String ЕЬа = new String("use");
   private static final String ЕЬс = new String("ReallyWorld");

   public void П(LocalPlayerMoveEvent var1) {
      if (this.Iл()) {
         if (!this.Iю()) {
            return;
         }
      } else {
         var1.setCancelled(true);
      }
   }

   public void т(PlayerSyncEvent var1) {
      if (this.modeSetting.is(ЕВ3)) {
         if (this.Iю()) {
            this.уд();
            var1.setCancelled(true);
         }
      } else if (this.modeSetting.is(ЕВ衣)) {
         if (this.Iю()) {
            this.уд();
            var1.setCancelled(true);
         }
      } else {
         var1.setCancelled(true);
      }
   }

   public SliderSetting getDistanceSetting() {
      return this.distanceSetting;
   }

   private Packet<?> П(float var1, float var2) {
      ProtocolVersion var3 = ClientProtocolVersion.getTargetVersion();
      if ((var3 == null || !var3.olderThan(ProtocolVersion.v1_21)) && !MC.player.isUsingItem()) {
         ItemStack var4 = MC.player.getMainHandItem();
         if (!var4.isEmpty() && var4.getUseDuration(MC.player) == 0) {
            boolean var5 = var4.getItem() instanceof BlockItem
               || var4.is(Items.END_CRYSTAL)
               || var4.is(ItemTags.SWORDS)
               || var4.is(ItemTags.PICKAXES)
               || var4.is(ItemTags.AXES)
               || var4.is(ItemTags.SHOVELS)
               || var4.is(ItemTags.HOES);
            if (!var5) {
               return null;
            } else {
               BlockStatePredictionHandler var6 = MC.level.getBlockStatePredictionHandler().startPredicting();

               ServerboundUseItemPacket var7;
               try {
                  var7 = new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, var6.currentSequence(), var1, var2);
               } catch (Throwable var10) {
                  if (var6 != null) {
                     try {
                        var6.close();
                     } catch (Throwable var9) {
                        var10.addSuppressed(var9);
                     }
                  }

                  throw var10;
               }

               if (var6 != null) {
                  var6.close();
               }

               return var7;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private boolean у(float var1, float var2) {
      ObservedMovementPackets.Observation var3 = this.l();
      return !var3.rotationKnown() || Math.abs(Mth.wrapDegrees(var1 - var3.yaw())) > 0.001F || Math.abs(var2 - var3.pitch()) > 0.001F;
   }

   public boolean IЩ() {
      return this.isEnabled() && this.Iл() && this.Iю();
   }

   private void уп() {
      if (this.фЖ) {
         DimasikClient.getInstance().getEventBus().unregister(this.З);
         this.фЖ = false;
      }
   }

   public boolean н(Packet<?> var1) {
      if (!this.IЩ()) {
         return false;
      } else if (var1 == this.а) {
         this.а = null;
         return false;
      } else if (this.Iщ() && this.modeSetting.is(ЕВI) && var1 instanceof ServerboundUseItemPacket var8) {
         StatusOnly var10 = new StatusOnly(this.фГ, MC.player.horizontalCollision);
         this.а = var10;
         SilentPacketSender.sendSilently(var10);
         AttackAuraModule var13 = DimasikClient.getInstance().getManagers().getModules().getAttackAura();
         if (var13.isEnabled() && var13.method_420__LivingEntity_2zo57r() != null) {
            Vector2f var15 = DimasikClient.getInstance().getServices().getSelectedRotationService().getAppliedRotation();
            ServerboundUseItemPacket var16 = new ServerboundUseItemPacket(var8.getHand(), var8.getSequence(), var15.x, var15.y);
            this.а = var16;
            SilentPacketSender.sendSilently(var16);
            return true;
         } else {
            return false;
         }
      } else {
         if (this.Iщ() && var1 instanceof ServerboundAttackPacket var2) {
            AttackAuraModule var3 = DimasikClient.getInstance().getManagers().getModules().getAttackAura();
            if (var3.isEnabled()
               && var3.method_420__LivingEntity_2zo57r() != null
               && var3.method_420__LivingEntity_2zo57r().getId() == var2.entityId()
               && !this.л(var2.entityId())) {
               Vector2f var4 = DimasikClient.getInstance().getServices().getSelectedRotationService().getAppliedRotation();
               if (this.у(var4.x, var4.y)) {
                  Rot var5 = new Rot(var4.x, var4.y, this.фГ, MC.player.horizontalCollision);
                  this.а = var5;
                  SilentPacketSender.sendSilently(var5);
                  this.фт = true;
               }
            }
         }

         if (this.Iщ() && ъ(var1)) {
            if (var1 instanceof ServerboundUseItemPacket) {
               return false;
            } else {
               float var7 = MC.player.getYRot();
               float var9 = MC.player.getXRot();
               if (this.modeSetting.is(ЕВы) && var1 instanceof ServerboundPlayerActionPacket var11 && var11.getAction() == Action.RELEASE_USE_ITEM) {
                  AttackAuraModule var14 = DimasikClient.getInstance().getManagers().getModules().getAttackAura();
                  if (var14.isEnabled() && var14.method_420__LivingEntity_2zo57r() != null) {
                     Vector2f var6 = DimasikClient.getInstance().getServices().getSelectedRotationService().getAppliedRotation();
                     var7 = var6.x;
                     var9 = var6.y;
                  }
               }

               this.Гх = var7;
               this.Г必 = var9;
               Packet var12 = this.П(this.Гх, this.Г必);
               if (var12 == null) {
                  if (!this.у(this.Гх, this.Г必)) {
                     return false;
                  }

                  var12 = new Rot(this.Гх, this.Г必, this.фГ, MC.player.horizontalCollision);
                  this.фт = true;
               }

               this.а = var12;
               SilentPacketSender.sendSilently(var12);
               return false;
            }
         } else if (var1 instanceof ServerboundMovePlayerPacket) {
            return true;
         } else if (var1 instanceof ServerboundClientTickEndPacket) {
            if (this.Iщ() && !this.фА && (var1 == this.с || this.фт)) {
               this.с = null;
               this.фт = false;
               this.фА = true;
               return false;
            } else {
               return true;
            }
         } else {
            return var1 instanceof ServerboundPlayerInputPacket || var1 instanceof ServerboundPlayerCommandPacket;
         }
      }
   }

   private void уO() {
      if (MC.player != null) {
         this.фГ = MC.player.onGround();
         this.Гх = MC.player.getYRot();
         this.Г必 = MC.player.getXRot();
         this.Е2 = MC.player.position();
         if (this.IЩ() && MC.getConnection() != null) {
            ServerboundPlayerInputPacket var1 = new ServerboundPlayerInputPacket(Input.EMPTY);
            this.а = var1;
            SilentPacketSender.sendSilently(var1);
            if (DimasikClient.getInstance().getServices().getOutgoingPlayerState().isSprinting()) {
               ServerboundPlayerCommandPacket var2 = new ServerboundPlayerCommandPacket(
                  MC.player, net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action.STOP_SPRINTING
               );
               this.а = var2;
               SilentPacketSender.sendSilently(var2);
            }
         }
      }
   }

   public boolean I0() {
      return this.isEnabled() && this.extraDistanceSetting.getValue();
   }

   private int П3() {
      return this.Гз >= 0 && MC.player.inventoryMenu.getSlot(this.Гз).getItem().is(Items.ELYTRA)
         ? this.Гз
         : TrackedInventoryActions.findItemMenuSlot(Items.ELYTRA);
   }

   private boolean Iл() {
      return this.modeSetting.is(ЕВ0) || this.modeSetting.is(ЕВу);
   }

   private void у4() {
      if (this.фг) {
         GuiMoveModule var1 = DimasikClient.getInstance().getManagers().getModules().getGuiMove();
         var1.з(false);
         if (MC.gui.screen() == null && !var1.method_34_36()) {
            KeyMapping[] var2 = new KeyMapping[]{
               MC.options.keyUp, MC.options.keyDown, MC.options.keyLeft, MC.options.keyRight, MC.options.keyJump, MC.options.keySprint
            };

            for (KeyMapping var6 : var2) {
               var6.setDown(InputConstants.isKeyDown(MC.getWindow(), var6.key.getValue()));
            }
         }
      }

      this.П.必O();
      this.фг = false;
      this.ГР = -1;
   }

   private boolean Iщ() {
      return this.Нп.getValue() && this.IЩ();
   }

   private ObservedMovementPackets.Observation l() {
      return ObservedMovementPackets.ш(
         ObservedMovementPackets.ш(
            MC.getConnection().getConnection(),
            MC.player.getX(),
            MC.player.getY(),
            MC.player.getZ(),
            Float.NaN,
            Float.NaN,
            MC.player.onGround(),
            MC.player.horizontalCollision
         )
      );
   }

   private boolean Iю() {
      return this.Е2 != null && MC.player == this.г && MC.level == this.к && MC.getConnection() == this.field_33;
   }

   private void уд() {
      if (this.Iю()) {
         MC.player.setDeltaMovement(Vec3.ZERO);
         MC.player.setPos(this.Е2.x, this.Е2.y, this.Е2.z);
      }
   }

   private void уЛ() {
      this.ГР = -1;
      boolean var1 = MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
      if (this.фЖ != var1) {
         int var2 = this.фЖ ? this.П3() : InventoryActions.findBestChestplateSlot();
         if (var2 >= 0) {
            if (TrackedInventoryActions.isHotbarMenuSlot(var2)) {
               TrackedInventoryActions.swapWithHotbar(TrackedInventoryActions.toInventorySlot(var2), 6);
            } else {
               TrackedInventoryActions.swapWithHotbar(8, var2);
               TrackedInventoryActions.swapWithHotbar(8, 6);
               TrackedInventoryActions.swapWithHotbar(8, var2);
            }

            if (!this.фЖ) {
               this.Гз = var2;
            }
         }
      }
   }

   private static boolean ъ(Packet<?> var0) {
      if (!(var0 instanceof ServerboundUseItemPacket) && !(var0 instanceof ServerboundUseItemOnPacket)) {
         return var0 instanceof ServerboundPlayerActionPacket var1
            ? var1.getAction() == Action.RELEASE_USE_ITEM || var1.getAction() == Action.DROP_ITEM || var1.getAction() == Action.DROP_ALL_ITEMS
            : false;
      } else {
         return true;
      }
   }

   @Override
   public void onDisable() {
      this.у4();
      boolean var1 = this.modeSetting.is(ЕВ1) || this.Нп.getValue();
      if (this.Е2 != null && this.Е6 != null && MC.player == this.г) {
         MC.player.setPos(this.Е6.x, this.Е6.y, this.Е6.z);
         MC.player.setDeltaMovement(Vec3.ZERO);
      }

      if (var1 && this.Iл() && this.Iю() && MC.getConnection() != null) {
         Vec3 var2 = this.Е6 == null ? this.Е2 : this.Е6;
         MC.player.setPos(var2.x, var2.y, var2.z);
         MC.player.setDeltaMovement(this.modeSetting.is(ЕВн) ? new Vec3(this.Е8.x, 0.0, this.Е8.z) : (this.Е6 == null ? Vec3.ZERO : this.Е8));
         boolean var3 = MC.player.getDeltaMovement().y <= 0.0 && !MC.level.noCollision(MC.player, MC.player.getBoundingBox().move(0.0, -0.05, 0.0));
         MC.player.setOnGround(var3);
         SilentPacketSender.sendSilently(new ServerboundPlayerInputPacket(MC.player.input.keyPresses));
         boolean var4 = DimasikClient.getInstance().getServices().getOutgoingPlayerState().isSprinting();
         if (var4 != MC.player.isSprinting()) {
            SilentPacketSender.sendSilently(
               new ServerboundPlayerCommandPacket(
                  MC.player,
                  MC.player.isSprinting()
                     ? net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action.START_SPRINTING
                     : net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action.STOP_SPRINTING
               )
            );
         }
      }

      this.Е2 = this.Е6 = null;
      this.а = null;
      this.с = null;
      this.фт = false;
      this.фА = false;
      this.г = null;
      this.к = this.field_33 = null;
      if (!this.Iл() && MC.player != null && MC.player == this.Ж) {
         MC.player.setDeltaMovement(this.Е8);
      }

      this.Е8 = Vec3.ZERO;
      if (this.Гз >= 0 && MC.player != null && MC.player == this.Ж) {
         if (!this.фЖ) {
            this.фЖ = true;
            DimasikClient.getInstance().getEventBus().register(this.З);
         }

         this.у8();
      } else {
         this.у9();
      }
   }

   private void у8() {
      if (this.ГР >= 0 || this.фг || this.фЖ) {
         if (MC.player == null || MC.player != this.Ж || MC.level == null || MC.gameMode == null || !MC.player.isAlive()) {
            this.у9();
         } else if (!this.фЖ && !this.swapChestplateSetting.getValue()) {
            this.у4();
         } else if (MC.gui.screen() == null && MC.player.containerMenu == MC.player.inventoryMenu) {
            GuiMoveModule var1 = DimasikClient.getInstance().getManagers().getModules().getGuiMove();
            if (!this.фг) {
               if (var1.method_34_36()) {
                  return;
               }

               if (this.фЖ) {
                  if (MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA) || this.П3() < 0) {
                     this.у9();
                     return;
                  }
               } else {
                  if (!MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
                     this.у4();
                     return;
                  }

                  this.ГР = InventoryActions.findBestChestplateSlot();
                  if (this.ГР < 0) {
                     return;
                  }
               }
            }

            if (!this.фг && !var1.getSwapModeSetting().is(ЕВХ)) {
               this.уЛ();
               if (this.фЖ) {
                  this.у9();
               }
            } else {
               boolean var2 = this.П.к(this::уЛ, true) == InventoryActionPause.ActionResult.SUCCESS;
               this.фг = !var2 && var1.method_34_36();
               if (var2 && this.фЖ) {
                  this.у9();
               }
            }
         } else if (this.фг) {
            this.у4();
         }
      }
   }

   private boolean л(int var1) {
      Entity var2 = MC.level.getEntity(var1);
      if (var2 != null && var2.isAlive()) {
         ObservedMovementPackets.Observation var3 = this.l();
         if (!var3.rotationKnown()) {
            return false;
         } else {
            Vec3 var4 = MC.player.getEyePosition();
            Vec3 var5 = var4.add(Vec3.directionFromRotation(var3.pitch(), var3.yaw()).scale(MC.player.entityInteractionRange()));
            return var2.getBoundingBox().deflate(0.03).clip(var4, var5).isPresent();
         }
      } else {
         return false;
      }
   }

   @Override
   public void onEnable() {
      this.Е2 = null;
      if (this.Iл()) {
         DimasikClient.getInstance().getManagers().getModules().getFakeLag().onDisable();
      }

      this.г = MC.player;
      this.к = MC.level;
      this.field_33 = MC.getConnection();
      this.уO();
      this.а = null;
      this.с = null;
      this.фт = false;
      this.фА = false;
      this.Е6 = null;
      this.у4();
      this.уп();
      if (MC.player != this.Ж || MC.player == null || MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
         this.Гз = -1;
      }

      this.Ж = MC.player;
      this.Е8 = MC.player == null ? Vec3.ZERO : MC.player.getDeltaMovement();
      if (this.swapChestplateSetting.getValue() && MC.player != null && MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
         this.ГР = InventoryActions.findBestChestplateSlot();
         this.у8();
      }
   }

   public AirStuckModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.modeSetting = new ModeSetting(ЕВ弟, new SettingOption(ЕВО), new SettingOption(ЕВВ), new SettingOption(ЕВЬ));
      this.Нп = new BooleanSetting(ЕВУ, true).visibleWhen(this::Iл);
      this.swapChestplateSetting = new BooleanSetting(ЕВб, false);
      this.extraDistanceSetting = new BooleanSetting(ЕВС, false);
      this.distanceSetting = new SliderSetting(ЕВд, 6.0F, 1.0F, 5.0F).withStep(0.1F).visibleWhen(this.extraDistanceSetting::getValue);
      this.Е8 = Vec3.ZERO;
      this.П = new InventoryActionPause();
      this.ГР = -1;
      this.Гз = -1;
      this.З = new AirStuckModule.WorldTickBridge();
      this.playerSyncEventListener = this::т;
      this.localPlayerMoveEventListener = this::П;
      this.playerTickEventListener = var1 -> {
         if (this.Iщ() && this.Iю() && MC.player != null) {
            AttackAuraModule var2 = DimasikClient.getInstance().getManagers().getModules().getAttackAura();
            Vector2f var3 = DimasikClient.getInstance().getServices().getSelectedRotationService().getAppliedRotation();
            float var4 = var2.isEnabled() && var2.method_420__LivingEntity_2zo57r() != null ? var3.x : MC.player.getYRot();
            float var5 = var2.isEnabled() && var2.method_420__LivingEntity_2zo57r() != null ? var3.y : MC.player.getXRot();
            Rot var6 = new Rot(var4, var5, this.фГ, MC.player.horizontalCollision);
            this.а = var6;
            SilentPacketSender.sendSilently(var6);
            if (this.modeSetting.is(ЕЬЩ) && !MC.player.isUsingItem()) {
               ItemStack var7 = MC.player.getMainHandItem();
               if (!var7.isEmpty()
                  && var7.getUseDuration(MC.player) == 0
                  && !var7.has(DataComponents.FOOD)
                  && !var7.has(DataComponents.CONSUMABLE)
                  && !var7.has(DataComponents.EQUIPPABLE)
                  && !var7.has(DataComponents.BLOCKS_ATTACKS)
                  && !var7.has(DataComponents.KINETIC_WEAPON)
                  && !var7.has(DataComponents.USE_REMAINDER)
                  && !var7.has(DataComponents.USE_COOLDOWN)) {
                  try {
                     Method var8 = var7.getItem().getClass().getMethod(ЕЬа, Level.class, Player.class, InteractionHand.class);
                     if (var8.getDeclaringClass() == Item.class) {
                        BlockStatePredictionHandler var9 = MC.level.getBlockStatePredictionHandler().startPredicting();

                        try {
                           ServerboundUseItemPacket var10 = new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, var9.currentSequence(), var4, var5);
                           this.а = var10;
                           SilentPacketSender.sendSilently(var10);
                        } catch (Throwable var13) {
                           if (var9 != null) {
                              try {
                                 var9.close();
                              } catch (Throwable var12) {
                                 var13.addSuppressed(var12);
                              }
                           }

                           throw var13;
                        }

                        if (var9 != null) {
                           var9.close();
                        }
                     }
                  } catch (SecurityException | ReflectiveOperationException var14) {
                  }
               }
            }
         }

         if (this.Iщ() && this.modeSetting.is(ЕЬс) && MC.player.isUsingItem()) {
            int var15 = MC.player.getTicksUsingItem();
            if (var15 > 0 && var15 % 20 == 0) {
               StatusOnly var16 = new StatusOnly(this.фГ, MC.player.horizontalCollision);
               this.а = var16;
               SilentPacketSender.sendSilently(var16);
            }
         }

         if (this.Iщ() && this.фт && !this.фА) {
            this.с = new ServerboundClientTickEndPacket();
            SilentPacketSender.sendSilently(this.с);
         }

         this.фА = false;
         if (this.Iл() && this.Iю()) {
            this.уд();
         }

         this.у8();
      };
      this.playerMoveEventListener = var1 -> {
         if (this.Iл() && this.Iю()) {
            var1.setMovement(Vec3.ZERO);
            this.уд();
         }
      };
      this.packetReceiveEventListener = var1 -> {
         if (this.Iл() && this.Iю() && !var1.isCancelled() && var1.getPacket() instanceof ClientboundPlayerPositionPacket var2) {
            PositionMoveRotation var4 = PositionMoveRotation.calculateAbsolute(
               new PositionMoveRotation(this.Е6 == null ? this.Е2 : this.Е6, this.Е8, this.Гх, this.Г必), var2.change(), var2.relatives()
            );
            this.Е6 = var4.position();
            if (!this.modeSetting.is(ЕЬЗ)) {
               this.Е8 = var4.deltaMovement();
            }

            if (this.modeSetting.is(ЕЬН)) {
               this.Е2 = this.Е6;
            }
         }
      };
      this.packetSendObservedEventListener = var1 -> {
         if (this.IЩ() && var1.packet() instanceof ServerboundAcceptTeleportationPacket) {
            MC.execute(this::уд);
         }
      };
      this.addSettings(new Setting[]{this.modeSetting, this.Нп, this.swapChestplateSetting, this.extraDistanceSetting, this.distanceSetting});
   }

   private void у9() {
      this.у4();
      this.уп();
      this.Гз = -1;
      if (!this.isEnabled()) {
         this.Ж = null;
      }
   }

   private final class WorldTickBridge {
      private final EventListener<ClientWorldTickEvent> clientWorldTickEventListener;

      private WorldTickBridge() {
         Objects.requireNonNull(AirStuckModule.this);
         super();
         this.clientWorldTickEventListener = var1x -> {
            if (AirStuckModule.this.фЖ) {
               AirStuckModule.this.у8();
            }
         };
      }
   }
}
