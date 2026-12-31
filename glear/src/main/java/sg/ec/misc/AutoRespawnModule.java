package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.DeathScreen;

public class AutoRespawnModule extends Module {
   private final EventListener<PlayerTickEvent> tickListener = this::onPlayerTick;
   private static final String MODULE_NAME = new String("AutoRespawn");
   private static final String MODULE_DESCRIPTION = new String("Автоматически возраждается");

   public AutoRespawnModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
   }

   public void onPlayerTick(PlayerTickEvent event) {
      if (Minecraft.getInstance().gui.screen() instanceof DeathScreen) {
         Minecraft.getInstance().player.respawn();
         Minecraft.getInstance().gui.setScreen(null);
      }
   }
}
