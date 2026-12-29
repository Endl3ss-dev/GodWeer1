package net.skycore.client.module.movement;

import com.mojang.blaze3d.platform.InputConstants.Key;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.client.player.LocalPlayer;
import net.skycore.client.SkycoreClient;
import net.skycore.client.event.PlayerTickEndEvent;
import net.skycore.client.mixin.KeyMappingGetKeyAccessor;
import net.skycore.client.module.ClientModule;
import net.skycore.client.module.ModuleCategory;
import net.skycore.client.util.KeyState;

/**
 * Gui Move: keeps WASD and jump held down while a GUI is open, so the player keeps moving and the
 * vanilla inventory screen stays usable. Only the vanilla behaviour is left; the server specific
 * steal/queue modes (Reallyworld, Funtime, Holyworld, SpookyTime, LonyGrief) were removed together
 * with their packet queues and delays.
 */
public final class GuiMoveModule extends ClientModule {
   public static final GuiMoveModule INSTANCE = new GuiMoveModule();

   @Override
   public boolean affectsGameplay() {
      return false;
   }

   private void onUpdate() {
      if (!this.isEnabled()) {
         return;
      }

      Minecraft instance = Minecraft.getInstance();
      LocalPlayer player = instance.player;
      if (player == null || instance.getConnection() == null) {
         return;
      }

      if (instance.gui.screen() instanceof ChatScreen || instance.gui.screen() instanceof AbstractSignEditScreen) {
         return;
      }

      for (KeyMapping mapping : this.movementKeys(instance)) {
         mapping.setDown(this.isPressed(mapping));
      }
   }

   private KeyMapping[] movementKeys(Minecraft minecraft) {
      return new KeyMapping[]{
         minecraft.options.keyUp,
         minecraft.options.keyDown,
         minecraft.options.keyLeft,
         minecraft.options.keyRight,
         minecraft.options.keyJump
      };
   }

   private boolean isPressed(KeyMapping lookup) {
      KeyMappingGetKeyAccessor accessor = (KeyMappingGetKeyAccessor)lookup;
      Key key = accessor.skycore$getKey();
      int value = key.getValue();
      return value >= 0 && KeyState.isDown(value);
   }

   private GuiMoveModule() {
      super("Gui Move", "Allows movement while a GUI is open", ModuleCategory.MOVEMENT);
      SkycoreClient.events().subscribe(PlayerTickEndEvent.class, event -> this.onUpdate());
   }
}
