package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class AutoFarmMath {
   private static final double сНж = 0.15;
   private static final double сНщ = Math.PI / 4;
   private static final float сН7 = -1.0F;
   private static final float сНl = -1.0F;

   public static int toInventoryIndex(int menuIndex, int containerSlots) {
      int inventoryIndex = menuIndex - containerSlots;
      return inventoryIndex < 27 ? inventoryIndex + 9 : inventoryIndex - 27;
   }

   public static boolean canMoveItem(boolean matchesFilter, int fortuneLevel, boolean sameSlot) {
      return matchesFilter && fortuneLevel == 0 && !sameSlot;
   }

   public static AutoFarmMath.MovementInput movementToward(double deltaX, double deltaZ, float yaw) {
      double distance = Math.hypot(deltaX, deltaZ);
      double yawRadians = Math.toRadians((double)yaw);
      if (distance <= 0.15) {
         return new AutoFarmMath.MovementInput(0.0F, 0.0F);
      } else {
         double forward = (deltaZ * Math.cos(yawRadians) - deltaX * Math.sin(yawRadians)) / distance;
         double strafe = (deltaX * Math.cos(yawRadians) + deltaZ * Math.sin(yawRadians)) / distance;
         int octant = (int)Math.round(Math.atan2(strafe, forward) / (Math.PI / 4));
         return new AutoFarmMath.MovementInput(
            Math.abs(octant) < 2 ? 1.0F : (Math.abs(octant) > 2 ? -1.0F : 0.0F), octant > 0 && octant < 4 ? 1.0F : (octant < 0 && octant > -4 ? -1.0F : 0.0F)
         );
      }
   }

   private AutoFarmMath() {
   }

   public static record MovementInput(float forward, float strafe) {
   }
}
