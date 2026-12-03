package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class HudScaleCoordinates {
   private static final String CONSTRUCTOR_ERROR = new String("This is a utility class and cannot be instantiated");

   public static float getScale() {
      try {
         return DimasikClient.getInstance() != null
               && DimasikClient.getInstance().getManagers() != null
               && DimasikClient.getInstance().getManagers().getModules() != null
               && DimasikClient.getInstance().getManagers().getModules().getHud() != null
            ? DimasikClient.getInstance().getManagers().getModules().getHud().getHudScale()
            : 1.0F;
      } catch (Throwable var1) {
         return 1.0F;
      }
   }

   public static float unscaleCoordinate(float position, float pivot) {
      return pivot + (position - pivot) / getScale();
   }

   public static float unscaleCoordinateAlias(float position, float pivot) {
      return pivot + (position - pivot) / getScale();
   }

   private HudScaleCoordinates() {
      throw new UnsupportedOperationException(CONSTRUCTOR_ERROR);
   }
}
