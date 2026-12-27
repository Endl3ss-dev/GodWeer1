package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Objects;
import net.minecraft.network.protocol.common.ClientboundDisconnectPacket;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.StatusOnly;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class NoFallModule extends Module {
   private static final int лм = 2;
   private final ModeSetting у;
   public int ль;
   public boolean хП;
   private boolean хф;
   private int ли;
   private boolean хл;
   private boolean хД;
   private int ле;
   private final ElapsedTimer р;
   private final ElapsedTimer Г;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<MovementInputEvent> movementInputEventListener;
   private final EventListener<MovementInputEvent.AfterCorrection> ЩЯ;
   private final EventListener<MovementInputEvent.AfterCorrection> ЩЦ;
   private final EventListener<ClientWorldTickEvent> clientWorldTickEventListener;
   private final EventListener<PacketSendEvent> packetSendEventListener;
   private static final String MODULE_NAME = new String("NoFall");
   private static final String MODULE_DESCRIPTION = new String("Убирает урон от падения");
   private static final String ЩНЛ = new String("Обход");
   private static final String ЩНO = new String("Grim 72");
   private static final String ЩНТ = new String("Grim 73");
   private static final String ЩНЧ = new String("ReallyWorld");
   private static final String ЩНв = new String("FunTime");
   private static final String ЩНж = new String("ReallyWorld");
   private static final String ЩНщ = new String("NoFall ReallyWorld: нужны надетые исправные элитры");
   private static final String ЩН7 = new String("Grim 72");
   private static final String ЩНl = new String("ReallyWorld");
   private static final String ЩНо = new String("Grim 72");
   private static final double ЩНЪ = 3.0;
   private static final double ЩНй = 200.0;
   private static final double ЩНЯ = 300.0;
   private static final double ЩНЦ = 3.0;
   private static final float ЩН4 = 0.5F;
   private static final double ЩНя = 300.0;
   private static final String ЩН5 = new String("ReallyWorld");
   private static final String ЩНэ = new String("Grim 72");
   private static final String ЩН2 = new String("Grim 73");
   private static final String ЩН6 = new String("FunTime");
   private static final String ЩН8 = new String("FunTime");
   private static final String ЩНю = new String("ReallyWorld");

   @Override
   public void onEnable() {
      this.тК();
      if (this.у.is(ЩНж) && MC.player != null && !this.Ро()) {
         ChatMessages.show(ЩНщ);
      }
   }

   private void тД() {
      if (this.хл) {
         TickRateScale.setBaseScale(1.0F);
         this.хл = false;
      }
   }

   private static void п(MovementInputEvent var0, boolean var1) {
      var0.setForwardImpulse(0.0F);
      var0.setLeftImpulse(0.0F);
      var0.setForwardPressed(false);
      var0.setBackwardPressed(false);
      var0.setLeftPressed(false);
      var0.setRightPressed(false);
      var0.setJumping(var1);
      var0.setSneaking(false);
      var0.setSprinting(false);
   }

   private void П(MovementInputEvent var1) {
      if (MC.player != null && MC.level != null) {
         if (this.хД) {
            var1.setJumping(false);
            this.хД = false;
         } else if (!MC.player.onGround()
            && !MC.player.isFallFlying()
            && !MC.player.isPassenger()
            && !MC.player.getAbilities().flying
            && !MC.player.isInWater()
            && !MC.player.isInLava()
            && !MC.player.onClimbable()
            && !MC.player.hasEffect(MobEffects.LEVITATION)
            && !(MC.player.getDeltaMovement().y >= 0.0)
            && MC.player.tickCount >= this.ле
            && this.Ро()) {
            if (MC.player.input.keyPresses.jump()) {
               var1.setJumping(false);
            } else {
               var1.setJumping(true);
               this.хД = true;
               this.ле = MC.player.tickCount + 2;
            }
         }
      }
   }

   private boolean Р4() {
      return this.у.is(ЩН8)
         && MC.player != null
         && !MC.player.onGround()
         && MC.player.fallDistance > 0.0
         && MC.player.getDeltaMovement().y < 0.0
         && !MC.player.isFallFlying()
         && !MC.player.isInWater()
         && !MC.player.isInLava()
         && !MC.player.isPassenger()
         && !MC.player.getAbilities().flying;
   }

   private void method_38(MovementInputEvent var1) {
      if (!this.у.is(ЩН5)) {
         if (this.Р4()) {
            п(var1, false);
         }

         if (this.у.is(ЩНэ)) {
            if (this.хф) {
               var1.setJumping(false);
            }

            if (this.ли == 2) {
               var1.setJumping(false);
            }

            if (this.ли == 1) {
               var1.setJumping(true);
            }
         } else {
            if (this.хф) {
               var1.setJumping(false);
            }

            if (this.ль == 2) {
               var1.setJumping(false);
            }

            if (this.ль == 1) {
               var1.setJumping(true);
            }
         }
      }
   }

   private boolean Ро() {
      ItemStack var1 = MC.player.getItemBySlot(EquipmentSlot.CHEST);
      return var1.is(Items.ELYTRA) && var1.getDamageValue() < var1.getMaxDamage() - 1;
   }

   public NoFallModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.у = new ModeSetting(ЩНЛ, new SettingOption(ЩНO), new SettingOption(ЩНТ), new SettingOption(ЩНЧ), new SettingOption(ЩНв));
      this.р = new ElapsedTimer();
      this.Г = new ElapsedTimer();
      this.packetReceiveEventListener = this::诶;
      this.playerTickEventListener = this::кИ;
      this.movementInputEventListener = this::method_38;
      this.ЩЯ = var1 -> {
         if (this.у.is(ЩНю)) {
            this.П(var1.getInput());
         }
      };
      this.ЩЦ = new EventListener<MovementInputEvent.AfterCorrection>() {
         private static final int сОз = Integer.MIN_VALUE;

         {
            Objects.requireNonNull(NoFallModule.this);
         }

         public void onEvent(MovementInputEvent.AfterCorrection event) {
            this.handleEvent(event);
         }

         public void handleEvent(MovementInputEvent.AfterCorrection event) {
            if (NoFallModule.this.Р4()) {
               NoFallModule.п(event.getInput(), NoFallModule.this.ль == 1);
            }
         }

         @Override
         public int getPriority() {
            return Integer.MIN_VALUE;
         }
      };
      this.clientWorldTickEventListener = this::Й;
      this.packetSendEventListener = this::а;
      this.addSettings(new Setting[]{this.у});
   }

   private void а(PacketSendEvent var1) {
      if (this.Р_() && var1.getPacket() instanceof ServerboundMovePlayerPacket var2 && this.хП && var2.isOnGround() && this.ль == 0) {
         SilentPacketSender.sendSilently(new StatusOnly(true, false));
         this.р.reset();
         this.хф = true;
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.тК();
   }

   public void тК() {
      this.тД();
      this.ль = 0;
      this.ли = 0;
      this.хП = false;
      this.хф = false;
      this.хД = false;
      this.ле = 0;
   }

   private boolean Р_() {
      return this.у.is(ЩН2) || this.у.is(ЩН6);
   }

   private void кИ(PlayerTickEvent var1) {
      if (MC.player == null || MC.level == null) {
         this.тК();
      } else if (this.у.is(ЩНl)) {
         this.тД();
         this.хф = false;
         this.хП = false;
         this.ль = 0;
         this.ли = 0;
         if (MC.player.onGround()) {
            this.хД = false;
            this.ле = 0;
         }
      } else {
         this.хД = false;
         this.ле = 0;
         if (!this.Р_()) {
            this.тД();
         }

         if (this.у.is(ЩНо)) {
            this.хП = MC.player.fallDistance > 3.0;
            if (this.ли > 0) {
               this.ли--;
            }

            if (this.хП && !MC.player.onGround() && SimulatedPlayer.В(1).аН && this.Г.hasElapsed(200.0)) {
               boolean var2 = false;
               SilentPacketSender.sendSilently(new ServerboundPlayerCommandPacket(MC.player, Action.START_FALL_FLYING));
               SilentPacketSender.sendSilently(new ServerboundPlayerCommandPacket(MC.player, Action.START_FALL_FLYING));
               this.Г.reset();
               this.хф = true;
               this.р.reset();
            }

            if (this.р.hasElapsed(300.0)) {
               this.хф = false;
               this.ли = 0;
            }
         }

         if (this.Р_()) {
            this.хП = MC.player.fallDistance > 3.0;
            if (this.ль == 2) {
               TickRateScale.setBaseScale(0.5F);
               this.хл = true;
            }

            if (this.ль <= 1) {
               this.тД();
            }

            if (this.ль > 0) {
               this.ль--;
            }

            if (this.р.hasElapsed(300.0)) {
               this.хф = false;
               this.ль = 0;
            }
         }
      }
   }

   private void 诶(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundLoginPacket
         || var1.getPacket() instanceof ClientboundDisconnectPacket
         || var1.getPacket() instanceof ClientboundRespawnPacket) {
         this.тК();
      }

      if (var1.getPacket() instanceof ClientboundPlayerPositionPacket && this.хф) {
         if (this.у.is(ЩН7)) {
            this.ли = 2;
         } else if (this.Р_()) {
            this.ль = 2;
         }

         this.хф = false;
      }
   }

   private void Й(ClientWorldTickEvent var1) {
   }
}
