package sg.ec;

import java.security.SecureRandom;
import java.util.function.Supplier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;
import sg.ec.combat.ElytraTargetModule;

/**
 * The sk 26.2 Aura "HvH" rotation
 * (sk 26.2/src/main/java/net/skycore/client/combat/AuraRotation.java) expressed as a glear
 * {@link RotationStrategy}, so the existing SelectedRotationService applies it.
 *
 * <p>Faithful parts, kept verbatim from {@code sunwayRotation}:
 * <ul>
 *   <li>aim at the closest point of the target bounding box to the eye
 *       ({@code CriticalHelper.getClosestVec}), converted with the same yawTo/pitchTo formulas;</li>
 *   <li>fall-distance scaled random jitter:
 *       yaw {@code (rand-0.5)*(2+fall*0.5)}, pitch {@code (rand-0.5)*(1.5+fall*0.3)}, plus an extra
 *       {@code (rand-0.5)*3} / {@code (rand-0.5)*2} when {@code fallDistance > 0.5};</li>
 *   <li>effectively unlimited turn speed (sk submitted speeds of ~4e13, i.e. a snap), GCD
 *       quantization via {@link MouseSensitivityMath#quantizeCurrent}, which is the exact glear
 *       equivalent of sk's MouseSensitivity + QuantizeHelper (same gain formula, scoped-camera
 *       branch included).</li>
 * </ul>
 *
 * <p>Adaptations forced by the glear rotation service:
 * <ul>
 *   <li>sk submitted rotations through its own RotationManager/RotationController/FreeLook
 *       subsystem once per pre-physics tick. glear owns that job in SelectedRotationService, so
 *       this strategy only computes {@code step(current, desired)}; the module selects it like the
 *       other strategies. Jitter is skipped while returning to the camera, mirroring
 *       SmoothRotationStrategy.</li>
 *   <li>The sk elytra branch aimed at {@code ElytraTargetModule.predictDonor} with an exact
 *       (already-stepped) submission. In glear AttackAuraModule already writes the ElytraTarget
 *       predicted point into {@code targetPosition} while ElytraTarget overtake is active, so
 *       this strategy falls back to {@code super.getDesiredRotation()} (that predicted point) in
 *       exactly that case and uses the closest-point aim otherwise.</li>
 * </ul>
 */
public final class AuraHvHRotationStrategy extends RotationStrategy {
   private static final SecureRandom RANDOM = new SecureRandom();

   private final Supplier<LivingEntity> targetSupplier;

   public AuraHvHRotationStrategy(Vec3 position, Supplier<LivingEntity> targetSupplier) {
      super(position, RotationStrategy.UpdateRate.SLOWNESS);
      this.targetSupplier = targetSupplier;
   }

   @Override
   public Vector2f getDesiredRotation() {
      if (MC.player == null || MC.level == null) {
         return new Vector2f(0.0F, 0.0F);
      }
      LivingEntity target = this.targetSupplier == null ? null : this.targetSupplier.get();
      if (target == null || this.targetPosition == null) {
         return new Vector2f(MC.player.getYRot(), MC.player.getXRot());
      }
      ElytraTargetModule elytraTarget = DimasikClient.getInstance().getManagers().getModules().getElytraTarget();
      if (elytraTarget != null && elytraTarget.method_416__boolean(target)) {
         // ElytraTarget prediction path (sk: ElytraTargetModule.predictDonor aim point).
         return super.getDesiredRotation();
      }
      Vec3 closestVec = CriticalHelper.getClosestVec(target);
      return new Vector2f(yawTo(closestVec), pitchTo(closestVec));
   }

   @Override
   public Vector2f step(Vector2f currentRotation, Vector2f targetRotation) {
      if (MC.player == null) {
         return new Vector2f(currentRotation);
      }
      float fallDistance = (float) MC.player.fallDistance;
      float yawJitter = 0.0F;
      float pitchJitter = 0.0F;
      if (!this.returningToCamera) {
         yawJitter = (RANDOM.nextFloat() - 0.5F) * (2.0F + fallDistance * 0.5F);
         pitchJitter = (RANDOM.nextFloat() - 0.5F) * (1.5F + fallDistance * 0.3F);
         if (fallDistance > 0.5F) {
            yawJitter += (RANDOM.nextFloat() - 0.5F) * 3.0F;
            pitchJitter += (RANDOM.nextFloat() - 0.5F) * 2.0F;
         }
         // sk also grew its (already astronomically large) speed limits when fallDistance > 1.0;
         // with unlimited speed that term never clamps anything, so it has no effect to port.
      }
      float nextYaw = currentRotation.x + Mth.wrapDegrees(targetRotation.x + yawJitter - currentRotation.x);
      float nextPitch = Mth.clamp(currentRotation.y + (targetRotation.y + pitchJitter - currentRotation.y), -90.0F, 90.0F);
      return new Vector2f(MouseSensitivityMath.quantizeCurrent(nextYaw), MouseSensitivityMath.quantizeCurrent(nextPitch));
   }

   private static float yawTo(Vec3 position) {
      double value = Math.toDegrees(Math.atan2(position.z, position.x)) - 90.0;
      return (float) Mth.wrapDegrees(value);
   }

   private static float pitchTo(Vec3 position) {
      double x = Math.atan2(position.y, Math.hypot(position.x, position.z));
      return Mth.clamp((float) (-Math.toDegrees(x)), -90.0F, 90.0F);
   }
}
