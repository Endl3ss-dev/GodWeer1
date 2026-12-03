package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.repository.PackRepository;

public final class HoldMyItemsIntegration {
   private static final String BUILTIN_PACK_ID = "holdmyitems:pack_test";
   private static boolean initialized;
   private static Boolean lastEnabled;
   private static final String HMI_MODE_NAME = new String("HMI");
   private static final String SELECTED_PACK_ID = new String("holdmyitems:pack_test");
   private static final String PRESENT_PACK_ID = new String("holdmyitems:pack_test");
   private static final String ENABLE_PACK_ID = new String("holdmyitems:pack_test");
   private static final String DISABLE_PACK_ID = new String("holdmyitems:pack_test");

   private HoldMyItemsIntegration() {
   }

   public static void syncSelectedPack() {
      if (initialized) {
         if (UnhookState.诶Б()) {
            lastEnabled = null;
         } else {
            Minecraft minecraft = Minecraft.getInstance();
            PackRepository packs = minecraft.getResourcePackRepository();
            boolean enabled = isEnabled();
            if (lastEnabled == null || lastEnabled != enabled) {
               lastEnabled = enabled;
               boolean selected = packs.getSelectedIds().contains(SELECTED_PACK_ID);
               if (selected != enabled) {
                  ArrayList selection = new ArrayList(packs.getSelectedIds());
                  if (enabled) {
                     if (!selection.contains(PRESENT_PACK_ID)) {
                        selection.add(ENABLE_PACK_ID);
                     }
                  } else {
                     selection.remove(DISABLE_PACK_ID);
                  }

                  packs.setSelected(selection);
                  minecraft.reloadResourcePacks();
               }
            }
         }
      }
   }

   public static void initialize() {
      if (!initialized) {
         initialized = true;
         new HoldMyItemsClient().onInitialize();
      }
   }

   public static boolean isEnabled() {
      DimasikClient client = DimasikClient.getInstance();
      if (client != null && client.getManagers() != null && client.getManagers().getModules() != null) {
         SwingAnimationsModule swingAnimations = client.getManagers().getModules().getSwingAnimations();
         return swingAnimations != null && swingAnimations.isEnabled() && swingAnimations.swingsSetting.is(HMI_MODE_NAME);
      } else {
         return false;
      }
   }
}
