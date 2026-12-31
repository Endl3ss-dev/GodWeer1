package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Optional;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class AabbAimMath {
   private static final double INSIDE_RAY_STEP = 0.01;
   private static final double RAY_BOX_INSET = 0.02;
   private static final double MIN_X_INSET = 0.02;
   private static final double MAX_X_INSET = 0.02;
   private static final double MIN_Y_INSET = 0.02;
   private static final double MAX_Y_INSET = 0.02;
   private static final double MIN_Z_INSET = 0.02;
   private static final double MAX_Z_INSET = 0.02;

   private AabbAimMath() {
   }

   public static boolean intersectsRay(AABB box, Vec3 origin, float yaw, float pitch, double reach) {
      return reach > 0.0 && (box.contains(origin) || box.clip(origin, origin.add(Vec3.directionFromRotation(pitch, yaw).scale(reach))).isPresent());
   }

   public static Vec3 findAimPoint(AABB box, Vec3 origin, float yaw, float pitch, double reach) {
      if (reach <= 0.0) {
         return null;
      } else {
         Vec3 var6 = Vec3.directionFromRotation(pitch, yaw);
         if (box.contains(origin)) {
            return origin.add(var6.scale(0.01));
         } else {
            Optional var7 = box.deflate(0.02).clip(origin, origin.add(var6.scale(reach)));
            if (var7.isPresent()) {
               return (Vec3)var7.get();
            } else {
               Vec3 var8 = new Vec3(
                  Mth.clamp(origin.x, box.minX + 0.02, box.maxX - 0.02),
                  Mth.clamp(origin.y, box.minY + 0.02, box.maxY - 0.02),
                  Mth.clamp(origin.z, box.minZ + 0.02, box.maxZ - 0.02)
               );
               return origin.distanceToSqr(var8) <= reach * reach ? var8 : null;
            }
         }
      }
   }
}
