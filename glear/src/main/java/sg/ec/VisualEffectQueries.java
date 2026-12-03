package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class VisualEffectQueries {
   private static final String UTILITY_CONSTRUCTOR_MESSAGE = new String("This is a utility class and cannot be instantiated");

   public static boolean shouldHideWeather() {
      if (DimasikClient.getInstance() == null) {
         return false;
      } else {
         AmbienceModule ambience = DimasikClient.getInstance().getManagers().getModules().getAmbience();
         return RainModule.г5() || isSuppressed(VisualEffectEvent.Type.RAIN) || ambience != null && ambience.method_49__boolean();
      }
   }

   private VisualEffectQueries() {
      throw new UnsupportedOperationException(UTILITY_CONSTRUCTOR_MESSAGE);
   }

   public static boolean isSuppressed(VisualEffectEvent.Type effect) {
      if (DimasikClient.getInstance() != null && DimasikClient.getInstance().getEventBus() != null) {
         VisualEffectEvent event = new VisualEffectEvent(effect);
         DimasikClient.getInstance().getEventBus().post(event);
         return event.isCancelled();
      } else {
         return false;
      }
   }
}
