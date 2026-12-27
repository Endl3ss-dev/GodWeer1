package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.fabricmc.api.ClientModInitializer;

public class DimasikClientInitializer implements ClientModInitializer {
   public void onInitializeClient() {
      HoldMyItemsIntegration.initialize();
      new DimasikClient();
      ServerResolverWarmup.initialize();
   }
}
