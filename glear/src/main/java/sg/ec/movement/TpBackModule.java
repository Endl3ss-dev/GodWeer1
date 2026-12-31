package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.network.protocol.common.ClientboundDisconnectPacket;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.StatusOnly;

public class TpBackModule extends Module {
   public int гЩ;
   public boolean л9;
   private boolean лк;
   private final ElapsedTimer elapsedTimer = new ElapsedTimer();
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener = this::衣А;
   private final EventListener<PlayerTickEvent> playerTickEventListener = this::йЪ;
   private final EventListener<MovementInputEvent> movementInputEventListener = this::method_5f;
   private final EventListener<ClientWorldTickEvent> clientWorldTickEventListener = this::Л;
   private final EventListener<PacketSendEvent> packetSendEventListener = this::method_5f;
   private static final String MODULE_NAME = new String("TpBack");
   private static final String MODULE_DESCRIPTION = new String("Возвращает назад после падения");
   private static final double Е40 = 3.0;
   private static final float Е4у = 0.5F;
   private static final double Е4I = 300.0;

   private void Л(ClientWorldTickEvent var1) {
      this.Ж_();
   }

   @Override
   public void onEnable() {
      this.Жр();
      this.Ж_();
   }

   private void йЪ(PlayerTickEvent var1) {
      if (MC.player != null) {
         this.Ж_();
         this.л9 = MC.player.fallDistance > 3.0;
         if (this.гЩ == 2) {
            TickRateScale.setBaseScale(0.5F);
         } else if (this.гЩ <= 1) {
            TickRateScale.setBaseScale(1.0F);
         }

         if (this.гЩ > 0) {
            this.гЩ--;
         }

         if (this.elapsedTimer.hasElapsed(300.0)) {
            this.лк = false;
            this.гЩ = 0;
         }
      }
   }

   private void method_5f(PacketSendEvent var1) {
      if (var1.getPacket() instanceof ServerboundMovePlayerPacket var2 && this.л9 && var2.isOnGround() && this.гЩ == 0) {
         SilentPacketSender.sendSilently(new StatusOnly(true, false));
         this.elapsedTimer.reset();
         this.лк = true;
      }
   }

   public void Жр() {
      this.гЩ = 0;
      this.л9 = false;
      this.лк = false;
   }

   private void ЖЮ() {
      if (MC.options != null && MC.getWindow() != null) {
         MC.options.keyUp.setDown(InputConstants.isKeyDown(MC.getWindow(), MC.options.keyUp.key.getValue()));
         MC.options.keyJump.setDown(InputConstants.isKeyDown(MC.getWindow(), MC.options.keyJump.key.getValue()));
      }
   }

   private void 衣А(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundLoginPacket
         || var1.getPacket() instanceof ClientboundDisconnectPacket
         || var1.getPacket() instanceof ClientboundRespawnPacket) {
         this.Жр();
         TickRateScale.setBaseScale(1.0F);
         this.ЖЮ();
      }

      if (var1.getPacket() instanceof ClientboundPlayerPositionPacket && this.лк) {
         this.гЩ = 2;
         this.лк = false;
      }
   }

   public TpBackModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
   }

   private void Ж_() {
      if (MC.options != null && MC.gui.screen() == null) {
         MC.options.keyUp.setDown(true);
         MC.options.keyJump.setDown(true);
      }
   }

   @Override
   public void onDisable() {
      this.Жр();
      TickRateScale.setBaseScale(1.0F);
      this.ЖЮ();
      super.onDisable();
   }

   private void method_5f(MovementInputEvent var1) {
      if (this.лк) {
         var1.setJumping(false);
      }

      if (this.гЩ == 2) {
         var1.setJumping(false);
      }

      if (this.гЩ == 1) {
         var1.setJumping(true);
      }
   }
}
