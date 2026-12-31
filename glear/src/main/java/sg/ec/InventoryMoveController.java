package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.InputConstants;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractCommandBlockEditScreen;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import net.minecraft.client.gui.screens.inventory.StructureBlockEditScreen;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.world.inventory.ContainerInput;
public final class InventoryMoveController implements MinecraftAccess {
   private final List<ServerboundContainerClickPacket> Зъ = new ArrayList<>();
   private final PlayerTickTimer playerTickTimer = new PlayerTickTimer();
   private InventoryMoveController.PausePhase З = InventoryMoveController.PausePhase.READY;
   private Object Б;
   private Object 西;
   private Object К;
   private Object 弟;
   private int Дд;
   private int ДИ;
   private boolean хИ;
   private boolean х9;

   public boolean method_38(boolean var1) {
      if (!this.х9 && this.лО() && MC.player != null) {
         if (this.З == InventoryMoveController.PausePhase.READY) {
            if ((!var1 || !this.лч()) && this.Зъ.isEmpty()) {
               return false;
            }

            this.ШЩ();
            this.З = InventoryMoveController.PausePhase.STOPPING;
         }

         MC.gui.setScreen(null);
         return true;
      } else {
         return false;
      }
   }

   private void ШЩ() {
      if (!this.лФ()) {
         this.Б = MC.player;
         this.西 = MC.level;
         this.К = MC.getConnection();
         this.弟 = MC.player.containerMenu;
         this.Дд = MC.player.containerMenu.containerId;
      }
   }

   private boolean л3() {
      return this.Б == MC.player && this.西 == MC.level && this.К == MC.getConnection();
   }

   public boolean А(int var1, ContainerInput var2) {
      return !this.х9
         && this.лО()
         && (!this.Зъ.isEmpty() || this.лч())
         && (var1 == 1 && var2 != ContainerInput.SWAP && var2 != ContainerInput.THROW || var2 == ContainerInput.PICKUP_ALL);
   }

   private boolean лО() {
      Screen var1 = MC.gui.screen();
      return !BotWorldContexts.isBackgroundContext()
         && !BotWorldContexts.isIsolatedScreenContext()
         && var1 != null
         && !(var1 instanceof ChatScreen)
         && !(var1 instanceof AbstractSignEditScreen)
         && !(var1 instanceof AnvilScreen)
         && !(var1 instanceof AbstractCommandBlockEditScreen)
         && !(var1 instanceof StructureBlockEditScreen)
         && (!(var1.getFocused() instanceof EditBox var2) || !var2.isFocused());
   }

   private boolean лч() {
      return MC.player != null && MC.player.input.getMoveVector().lengthSquared() > 0.0F;
   }

   public boolean method_5f(ServerboundContainerClickPacket var1) {
      if (!this.х9 && this.лО() && (!this.Зъ.isEmpty() || this.лч())) {
         this.ШЩ();
         if (this.л3() && this.弟 == MC.player.containerMenu) {
            this.Зъ.add(var1);
            return true;
         } else {
            this.Ш9();
            return false;
         }
      } else {
         return false;
      }
   }

   private void Ша() {
      this.х9 = true;

      try {
         MC.player.closeContainer();
      } finally {
         this.х9 = false;
         this.Ш9();
      }
   }

   void Ш9() {
      if (this.хИ && this.л3() && MC.player != null) {
         for (KeyMapping var4 : this.А()) {
            var4.setDown(InputConstants.isKeyDown(MC.getWindow(), var4.key.getValue()));
         }
      }

      this.Зъ.clear();
      this.З = InventoryMoveController.PausePhase.READY;
      this.хИ = this.х9 = false;
      this.Б = this.西 = this.К = this.弟 = null;
   }

   private void ШЛ() {
      this.х9 = true;

      try {
         for (ServerboundContainerClickPacket var2 : List.copyOf(this.Зъ)) {
            SilentPacketSender.sendSilently(var2);
         }

         this.Зъ.clear();
         if (MC.gameMode != null) {
            MC.gameMode.handleContainerInput(this.Дд, 0, 0, ContainerInput.PICKUP_ALL, MC.player);
         }
      } finally {
         this.х9 = false;
      }
   }

   private void ШЮ() {
      this.хИ = true;

      for (KeyMapping var4 : this.А()) {
         var4.setDown(false);
      }

      MC.player.setSprinting(false);
   }

   public void Б(MovementInputEvent var1) {
      if (this.хИ) {
         var1.setForwardImpulse(0.0F);
         var1.setLeftImpulse(0.0F);
         var1.setForwardPressed(false);
         var1.setBackwardPressed(false);
         var1.setLeftPressed(false);
         var1.setRightPressed(false);
         var1.setJumping(false);
         var1.setSprinting(false);
      }
   }

   public boolean л必() {
      return this.хИ;
   }

   private KeyMapping[] А() {
      return new KeyMapping[]{MC.options.keyUp, MC.options.keyDown, MC.options.keyLeft, MC.options.keyRight, MC.options.keyJump, MC.options.keySprint};
   }

   public void method_5f(boolean var1, int var2) {
      if (MC.player == null || !this.л3()) {
         this.Ш9();
      } else if (this.лФ() && this.弟 != MC.player.containerMenu) {
         this.Ш9();
      } else {
         if (!var1 && !this.Зъ.isEmpty() && this.З == InventoryMoveController.PausePhase.READY) {
            this.З = InventoryMoveController.PausePhase.STOPPING;
         }

         switch (this.З) {
            case STOPPING:
               this.ШЮ();
               this.ДИ = Math.max(0, var2);
               this.З = InventoryMoveController.PausePhase.WAIT_STOP;
               break;
            case WAIT_STOP:
               this.ШЮ();
               if (!FlightMovementHelper.method_37_42d()) {
                  if (!this.Зъ.isEmpty()) {
                     this.ШЛ();
                  }

                  this.playerTickTimer.reset();
                  this.З = InventoryMoveController.PausePhase.RESUME;
                  if (this.playerTickTimer.hasElapsed(this.ДИ)) {
                     this.Ша();
                  }
               }
               break;
            case RESUME:
               this.ШЮ();
               if (!FlightMovementHelper.method_37_42d() && this.playerTickTimer.hasElapsed(this.ДИ)) {
                  this.Ша();
               }
         }
      }
   }

   public void ШШ() {
      if (this.л3() && MC.player != null && this.弟 == MC.player.containerMenu && !this.Зъ.isEmpty()) {
         this.ШЮ();
         this.ШЛ();
      }

      this.Ш9();
   }

   public boolean лФ() {
      return this.З != InventoryMoveController.PausePhase.READY || !this.Зъ.isEmpty();
   }

   private static enum PausePhase {
      READY,
      STOPPING,
      WAIT_STOP,
      RESUME;
   }
}
