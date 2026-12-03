package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.Settings;
import java.lang.System.Logger;
import java.lang.System.Logger.Level;

public final class BaritoneClientControls {
   private static final String STOP_FAILURE_MESSAGE = new String("Unable to stop Baritone");
   private static final Logger LOGGER = System.getLogger(BaritoneClientControls.class.getName());

   public static void cancelAll() {
      applySettings();

      for (IBaritone baritone : BaritoneAPI.getProvider().getAllBaritones()) {
         try {
            baritone.getPathingBehavior().cancelEverything();
            baritone.getPathingBehavior().forceCancel();
         } catch (RuntimeException var6) {
            LOGGER.log(Level.WARNING, STOP_FAILURE_MESSAGE, var6);
         } finally {
            baritone.getInputOverrideHandler().clearAllKeys();
         }
      }
   }

   private BaritoneClientControls() {
   }

   public static void applySettings() {
      Settings settings = BaritoneAPI.getSettings();
      settings.prefix.value = BaritoneModule.getCommandPrefix();
      settings.prefixControl.value = !UnhookState.诶Б();
      settings.chatControl.value = false;
      settings.chatControlAnyway.value = false;
   }
}
