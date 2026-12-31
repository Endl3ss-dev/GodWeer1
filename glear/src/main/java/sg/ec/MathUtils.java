package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.SecureRandom;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public final class MathUtils {
   private static final double ЕУк = 180.0 / Math.PI;
   private static final double ЕУ3 = 90.0;
   private static final double ЕУ衣 = 180.0 / Math.PI;
   private static final double ЕУХ = 20.0;
   private static final double ЕУ1 = 0.02F;
   private static final double ЕУн = 0.7;
   private static final double ЕУ_ = 0.8;
   private static final double ЕУ0 = 0.1;
   private static final double ЕУу = 3.0;
   private static final double ЕУI = 0.5;
   private static final double ЕУы = 0.5;
   private static final String ЕУш = new String("This is a utility class and cannot be instantiated");

   public static float approachFrame(float current, float target, float rate) {
      return (float)((double)current + (double)(target - current) * Mth.clamp(getFrameDelta() * (double)rate, 0.0, 1.0));
   }

   public static double getSpeed3D(Entity entity) {
      double deltaX = entity.getX() - entity.xo;
      double deltaY = entity.getY() - entity.yo;
      double deltaZ = entity.getZ() - entity.zo;
      double distancePerTick = Math.sqrt(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ);
      return 20.0 * distancePerTick;
   }

   public static Vec3 lerpFrame(Vec3 current, Vec3 target, float rate) {
      return new Vec3(
         (double)lerpFrame((float)current.x(), (float)target.x(), rate),
         (double)lerpFrame((float)current.y(), (float)target.y(), rate),
         (double)lerpFrame((float)current.z(), (float)target.z(), rate)
      );
   }

   private MathUtils() {
      throw new UnsupportedOperationException(ЕУш);
   }

   public static float sampleBiased(float start, float end) {
      SecureRandom random = new SecureRandom();
      double shapeSample = random.nextDouble();
      double amplitudeSample = random.nextDouble();
      double noise = random.nextGaussian() * 0.02F;
      double shapedProgress = Math.pow(shapeSample, 1.0 + random.nextDouble() * 0.7);
      double amplitude = (amplitudeSample * 0.8 + 0.1) * (Math.log1p(shapeSample * 3.0) * 0.5 + 0.5);
      return (float)((double)start + (double)(end - start) * shapedProgress * amplitude + noise);
   }

   public static Vec3 clampToBox(Vec3 position, AABB box) {
      return new Vec3(Mth.clamp(position.x(), box.minX, box.maxX), Mth.clamp(position.y(), box.minY, box.maxY), Mth.clamp(position.z(), box.minZ, box.maxZ));
   }

   public static float lerpFrame(float current, float target, float rate) {
      return (1.0F - Mth.clamp((float)(getFrameDelta() * (double)rate), 0.0F, 1.0F)) * current
         + Mth.clamp((float)(getFrameDelta() * (double)rate), 0.0F, 1.0F) * target;
   }

   public static Vec3 lerp(Vec3 start, Vec3 end, float progress) {
      return new Vec3(Mth.lerp((double)progress, start.x, end.x), Mth.lerp((double)progress, start.y, end.y), Mth.lerp((double)progress, start.z, end.z));
   }

   public static double roundToStep(double value, double step) {
      double rounded = (double)Math.round(value / step) * step;
      BigDecimal decimal = new BigDecimal(rounded);
      decimal = decimal.setScale(2, RoundingMode.HALF_UP);
      return decimal.doubleValue();
   }

   public static Vec2 getRotationTo(Vec3 target) {
      return getRotationTo(target.x, target.y, target.z);
   }

   public static Vec2 getRotationTo(double x, double y, double z) {
      double deltaX = x - MinecraftAccess.MC.player.getX();
      double deltaY = y - MinecraftAccess.MC.player.getEyeY();
      double deltaZ = z - MinecraftAccess.MC.player.getZ();
      double horizontalDistance = (double)Mth.sqrt((float)(deltaX * deltaX + deltaZ * deltaZ));
      float yaw = (float)(Mth.atan2(deltaZ, deltaX) * (180.0 / Math.PI) - 90.0);
      float pitch = (float)(-Mth.atan2(deltaY, horizontalDistance) * (180.0 / Math.PI));
      return new Vec2(yaw, pitch);
   }

   public static float lerp(float start, float end, float progress) {
      return Mth.lerp(progress, start, end);
   }

   public static double getFrameDelta() {
      return MinecraftAccess.MC.getFps() > 0 ? 1.0 / (double)MinecraftAccess.MC.getFps() : 1.0;
   }
}
