package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.fabricmc.loader.api.FabricLoader;

public class OptionalModPresence {
   private boolean viaFabricPlusLoaded = false;
   private static final String VIAFABRICPLUS_MOD_ID = new String("viafabricplus");
   private static final String VIAFABRICPLUS_FOUND_MESSAGE = new String("Found ViaFabricPlus!");

   public boolean isViaFabricPlusLoaded() {
      return this.viaFabricPlusLoaded;
   }

   public OptionalModPresence() {
      if (FabricLoader.getInstance().getModContainer(VIAFABRICPLUS_MOD_ID).isPresent()) {
         System.out.println(VIAFABRICPLUS_FOUND_MESSAGE);
         this.viaFabricPlusLoaded = true;
      }

      MultiplayerIntegrationScreens.initialize();
   }
}
