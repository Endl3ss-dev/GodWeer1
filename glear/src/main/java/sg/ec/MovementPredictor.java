package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class MovementPredictor {
   private static final double GROUND_PROBE_Y = -0.08;
   private static final double WEB_X_MULTIPLIER = 0.25;
   private static final double WEB_Y_MULTIPLIER = 0.05;
   private static final double WEB_Z_MULTIPLIER = 0.25;
   private static final double GROUND_COLLISION_EPSILON = 1.0E-7;
   private static final double X_COLLISION_EPSILON = 1.0E-7;
   private static final double Z_COLLISION_EPSILON = 1.0E-7;
   private static final double Y_COLLISION_EPSILON = 1.0E-7;
   private static final double AIR_X_DRAG = 0.98;
   private static final double AIR_Y_DRAG = 0.98;
   private static final double AIR_Z_DRAG = 0.98;

   public static List<MovementPredictor.TickPrediction> predict(
      AABB initialBox,
      Vec3 initialVelocity,
      boolean initiallyGrounded,
      double gravity,
      int tickCount,
      MovementPredictor.CollisionResolver collisionResolver,
      Predicate<AABB> cobwebPredicate
   ) {
      List var8 = new ArrayList();
      var8.add(new MovementPredictor.TickPrediction(0, initialBox, initiallyGrounded));

      for (int sx = 1; sx <= Math.clamp((long)tickCount, 0, 12); sx++) {
         boolean sxx = cobwebPredicate.test(initialBox);
         Vec3 sxxx = initialVelocity;
         if (initiallyGrounded && initialVelocity.y <= 0.0) {
            sxxx = new Vec3(initialVelocity.x, -0.08, initialVelocity.z);
         }

         if (sxx) {
            sxxx = sxxx.multiply(0.25, 0.05, 0.25);
         }

         Vec3 sxxxx = collisionResolver.resolve(initialBox, sxxx);
         initiallyGrounded = sxxx.y < 0.0 && Math.abs(sxxxx.y - sxxx.y) > 1.0E-7;
         initialBox = initialBox.move(sxxxx);
         var8.add(new MovementPredictor.TickPrediction(sx, initialBox, initiallyGrounded));
         double sxxxxx = Math.abs(sxxxx.x - sxxx.x) > 1.0E-7 ? 0.0 : sxxx.x;
         double sxxxxxx = Math.abs(sxxxx.z - sxxx.z) > 1.0E-7 ? 0.0 : sxxx.z;
         double sxxxxxxx = Math.abs(sxxxx.y - sxxx.y) > 1.0E-7 ? 0.0 : sxxx.y;
         initialVelocity = new Vec3(
            sxxxxx * (initiallyGrounded ? 1.0 : 0.98), initiallyGrounded ? 0.0 : (sxxxxxxx - gravity) * 0.98, sxxxxxx * (initiallyGrounded ? 1.0 : 0.98)
         );
      }

      return var8;
   }

   private MovementPredictor() {
   }

   @FunctionalInterface
   public interface CollisionResolver {
      Vec3 resolve(AABB var1, Vec3 var2);
   }

   public static record TickPrediction(int tick, AABB box, boolean grounded) {
   }
}
