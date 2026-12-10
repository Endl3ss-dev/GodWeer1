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

   /**
    * Быстрый путь для вопроса «подавлен ли эффект».
    *
    * <p>Метод вызывается на каждую сущность и на каждый кадр для HUD, а прежняя реализация
    * создавала новый {@code VisualEffectEvent} всегда — даже когда на этот тип события никто не
    * подписан (все модули, которые это делали, сейчас выключены или удалены). Теперь объект не
    * создаётся вовсе, если подписчиков нет.
    */
   public static boolean isSuppressed(VisualEffectEvent.Type effect) {
      DimasikClient client = DimasikClient.getInstance();
      if (client == null || client.getEventBus() == null || !client.getEventBus().hasActiveListeners(VisualEffectEvent.class)) {
         return false;
      }

      VisualEffectEvent event = new VisualEffectEvent(effect);
      client.getEventBus().post(event);
      return event.isCancelled();
   }
}
