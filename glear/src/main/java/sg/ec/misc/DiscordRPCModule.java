package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class DiscordRPCModule extends Module {
   private final DiscordPresenceController controller = new DiscordPresenceController(DefaultDiscordActivity.CONFIG, MC);
   private final EventListener<PlayerTickEvent> tickListener = this::onPlayerTick;
   private static final String MODULE_NAME = new String("DiscordRPC");
   private static final String MODULE_DESCRIPTION = new String("Отображает клиент в активности дискорда");

   @Override
   public void onEnable() {
      super.onEnable();
      this.controller.start();
   }

   public DiscordRPCModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
   }

   private void onPlayerTick(PlayerTickEvent event) {
      this.controller.tick();
   }

   @Override
   public void onDisable() {
      this.controller.stop();
      super.onDisable();
   }
}
