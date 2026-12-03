package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import java.util.Objects;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.synth.SimplexNoise;
import net.minecraft.world.phys.Vec3;

public final class AvianWingAnimator implements WingAnimator {
   private final AvianWingAnimator.Pose basePose = new AvianWingAnimator.BasePose();
   private AvianWingAnimator.Pose pose = new AvianWingAnimator.RestPose();
   private float previousPhase;
   private float phase;

   private float getPhase(float delta) {
      return WingAnimationMath.lerpClamped(this.previousPhase, this.phase, delta);
   }

   float getSegmentWeight(int segment) {
      return (float)Math.min(Math.abs(segment - 1), 2) / 2.0F;
   }

   private void advancePhase(float phaseStep) {
      this.phase += phaseStep;
   }

   private void setPose(AvianWingAnimator.Pose pose) {
      this.pose.onReplaced();
      this.pose = pose;
   }

   public Vec3 getFeatherRotation(int segment, float delta) {
      return this.pose.getFeatherRotation(segment, delta);
   }

   @Override
   public void rest() {
      this.blendTo(new AvianWingAnimator.RestPose(), 18);
   }

   @Override
   public void fall() {
      this.blendTo(new AvianWingAnimator.FallingPose(), 8);
   }

   @Override
   public void flap() {
      this.blendTo(new AvianWingAnimator.FlappingPose(), 20);
   }

   @Override
   public void dive() {
      this.blendTo(new AvianWingAnimator.DivingPose(), 60);
   }

   public Vec3 getBoneRotation(int segment, float delta) {
      return this.pose.getBoneRotation(segment, delta);
   }

   private void blendTo(AvianWingAnimator.Pose target, int durationTicks) {
      this.setPose(new AvianWingAnimator.BlendPose(this.pose, target, durationTicks));
   }

   @Override
   public void tick() {
      this.previousPhase = this.phase;
      this.advancePhase(this.pose.tickAndGetPhaseStep());
   }

   @Override
   public void fastFlap() {
      this.blendTo(new AvianWingAnimator.FastFlappingPose(), 2);
   }

   private static final class BasePose implements AvianWingAnimator.Pose {
      private final AvianWingAnimator.SegmentRotations boneRotations = AvianWingAnimator.SegmentRotations.builder()
         .put(0, 0.0, -23.5, -16.0)
         .put(1, 0.0, 13.0, 29.0)
         .put(2, 0.0, 12.0, -28.0)
         .put(3, 0.0, 4.0, 18.3)
         .build();
      private final AvianWingAnimator.SegmentRotations featherRotations = AvianWingAnimator.SegmentRotations.builder().put(0, 0.0, 0.0, 23.48).build();
      private static final double ЩOТ = -23.5;
      private static final double ЩOЧ = -16.0;
      private static final double ЩOв = 13.0;
      private static final double ЩOж = 29.0;
      private static final double ЩOщ = 12.0;
      private static final double ЩO7 = -28.0;
      private static final double ЩOl = 4.0;
      private static final double ЩOо = 18.3;
      private static final double ЩOЪ = 23.48;

      @Override
      public Vec3 getFeatherRotation(int segment, float delta) {
         return this.featherRotations.get(segment);
      }

      @Override
      public Vec3 getBoneRotation(int segment, float delta) {
         return this.boneRotations.get(segment);
      }

      @Override
      public float tickAndGetPhaseStep() {
         return 0.0F;
      }
   }

   private final class BlendPose implements AvianWingAnimator.Pose {
      private final AvianWingAnimator.Pose source;
      private final AvianWingAnimator.Pose target;
      private final int durationTicks;
      private int previousTicks;
      private int ticks;
      private boolean active;

      @Override
      public Vec3 getFeatherRotation(int segment, float delta) {
         return this.blendRotation(segment, delta, false);
      }

      @Override
      public float tickAndGetPhaseStep() {
         this.previousTicks = this.ticks;
         float var1 = this.source.tickAndGetPhaseStep();
         float var2 = this.target.tickAndGetPhaseStep();
         float var3 = WingAnimationMath.lerpClamped(var1, var2, (float)this.ticks / (float)this.durationTicks);
         if (this.ticks < this.durationTicks) {
            this.ticks++;
         } else if (this.active) {
            AvianWingAnimator.this.setPose(this.target);
         }

         return var3;
      }

      @Override
      public Vec3 getBoneRotation(int segment, float delta) {
         return this.blendRotation(segment, delta, true);
      }

      @Override
      public void onReplaced() {
         this.active = false;
      }

      private BlendPose(AvianWingAnimator.Pose source, AvianWingAnimator.Pose target, int durationTicks) {
         Objects.requireNonNull(AvianWingAnimator.this);
         super();
         this.active = true;
         this.source = source;
         this.target = target;
         this.durationTicks = durationTicks;
      }

      private Vec3 blendRotation(int segment, float delta, boolean bone) {
         Vec3 var4 = bone ? this.source.getBoneRotation(segment, delta) : this.source.getFeatherRotation(segment, delta);
         Vec3 var5 = bone ? this.target.getBoneRotation(segment, delta) : this.target.getFeatherRotation(segment, delta);
         float var6 = WingAnimationMath.easeInOutSine(
            WingAnimationMath.lerpClamped((float)this.previousTicks, (float)this.ticks, delta) / (float)this.durationTicks
         );
         return new Vec3(
            WingAnimationMath.lerpAngle(var4.x, var5.x, (double)var6),
            WingAnimationMath.lerpAngle(var4.y, var5.y, (double)var6),
            WingAnimationMath.lerpAngle(var4.z, var5.z, (double)var6)
         );
      }
   }

   private final class DivingPose implements AvianWingAnimator.Pose {
      private final SimplexNoise noise;
      private int ticks;
      private static final long БЩ = 1234L;
      private static final double Ба = 5.0;
      private static final double Бс = 14.0;
      private static final double Бх = 0.17;
      private static final double Б必 = 0.13;
      private static final double БП = 1.25;
      private static final float Бф = 0.045F;

      @Override
      public Vec3 getBoneRotation(int segment, float delta) {
         float var3 = AvianWingAnimator.this.getSegmentWeight(segment);
         float sx = AvianWingAnimator.this.getPhase(delta);
         double sxx = (Math.sin((double)sx) * 5.0 - 14.0) * (double)var3;
         return AvianWingAnimator.this.basePose.getBoneRotation(segment, delta).add(0.0, sxx, 0.0);
      }

      @Override
      public Vec3 getFeatherRotation(int segment, float delta) {
         double var3 = this.noise.getValue((double)((float)this.ticks + delta) * 0.17, (double)segment * 0.13) * 1.25;
         return AvianWingAnimator.this.basePose.getFeatherRotation(segment, delta).add(var3, 0.0, 0.0);
      }

      @Override
      public float tickAndGetPhaseStep() {
         this.ticks++;
         return 0.045F;
      }

      private DivingPose() {
         Objects.requireNonNull(AvianWingAnimator.this);
         super();
         this.noise = new SimplexNoise(RandomSource.create(1234L));
      }
   }

   private static final class FallingPose implements AvianWingAnimator.Pose {
      private final SimplexNoise noise = new SimplexNoise(RandomSource.create(1234L));
      private final AvianWingAnimator.SegmentRotations boneRotations = AvianWingAnimator.SegmentRotations.builder()
         .put(0, 30.0, -23.0, -50.0)
         .put(1, -10.0, 5.0, -10.0)
         .put(2, -30.0, -20.0, -20.0)
         .put(3, -20.0, 0.0, 20.0)
         .build();
      private int ticks;
      private static final long ЯЫ = 1234L;
      private static final double Я诶 = 30.0;
      private static final double ЯБ = -23.0;
      private static final double Я西 = -50.0;
      private static final double ЯК = -10.0;
      private static final double Я弟 = 5.0;
      private static final double ЯО = -10.0;
      private static final double ЯВ = -30.0;
      private static final double ЯЬ = -20.0;
      private static final double ЯУ = -20.0;
      private static final double Яб = -20.0;
      private static final double ЯС = 20.0;
      private static final double Яд = 0.18;
      private static final double ЯИ = 0.13;
      private static final double Я9 = 0.92;
      private static final double Як = 0.2;
      private static final double Я3 = 0.13;
      private static final double Я衣 = 1.75;
      private static final double ЯХ = 4.0;

      @Override
      public Vec3 getFeatherRotation(int segment, float delta) {
         double var3 = this.noise.getValue((double)((float)this.ticks + delta) * 0.2, (double)segment * 0.13) * 1.75;
         return new Vec3(-var3, var3 * 4.0, 0.0);
      }

      @Override
      public Vec3 getBoneRotation(int segment, float delta) {
         double var3 = this.noise.getValue((double)((float)this.ticks + delta) * 0.18, (double)segment * 0.13) * 0.92 * (double)(segment + 1);
         return this.boneRotations.get(segment).add(var3, 0.0, var3);
      }

      @Override
      public float tickAndGetPhaseStep() {
         this.ticks++;
         return 0.0F;
      }
   }

   private final class FastFlappingPose implements AvianWingAnimator.Pose {
      private static final float З2й = 1.2F;
      private static final double З2Я = (float) (Math.PI / 2);
      private static final double З2Ц = 2.0;
      private static final double З24 = 20.0;
      private static final double З2я = 50.0;
      private static final double З25 = 20.0;
      private static final double З2э = 14.0;
      private static final float З22 = (float) Math.PI;
      private static final double З26 = 2.0;
      private static final double З28 = 4.0;
      private static final float З2ю = 0.67F;

      private FastFlappingPose() {
         Objects.requireNonNull(AvianWingAnimator.this);
         super();
      }

      @Override
      public Vec3 getFeatherRotation(int segment, float delta) {
         return AvianWingAnimator.this.basePose.getFeatherRotation(segment, delta);
      }

      @Override
      public float tickAndGetPhaseStep() {
         return 0.67F;
      }

      @Override
      public Vec3 getBoneRotation(int segment, float delta) {
         float var3 = AvianWingAnimator.this.getSegmentWeight(segment + 1);
         float var4 = AvianWingAnimator.this.getPhase(delta);
         float var5 = var4 - var3 * 1.2F;
         double var6 = (Math.sin((double)var5 + (float) (Math.PI / 2)) - 1.0) / 2.0 * 20.0 + (1.0 - (double)var3) * 50.0;
         double var8 = (Math.sin((double)var5) * 20.0 + (1.0 - (double)var3) * 14.0)
            * (1.0 - (double)var3 * (Math.min(Math.sin((double)(var5 + (float) Math.PI)), 0.0) / 2.0 + 1.0) * Math.sin((double)var4));
         return AvianWingAnimator.this.basePose.getBoneRotation(segment, delta).add(var6, var8, 4.0);
      }
   }

   private final class FlappingPose implements AvianWingAnimator.Pose {
      private int ticks;
      private static final float Нфз = 1.2F;
      private static final double Нфр = (float) (Math.PI / 2);
      private static final double НфГ = 2.0;
      private static final double Нфт = 16.0;
      private static final double НфА = 8.0;
      private static final double Нфг = 26.0;
      private static final double НфЖ = 12.0;
      private static final float НфЭ = (float) Math.PI;
      private static final double НфЙ = 2.0;
      private static final float НфФ = 0.375F;
      private static final float НфЮ = 0.225F;
      private static final float Нфъ = 100.0F;

      private FlappingPose() {
         Objects.requireNonNull(AvianWingAnimator.this);
         super();
      }

      @Override
      public Vec3 getBoneRotation(int segment, float delta) {
         float var3 = AvianWingAnimator.this.getSegmentWeight(segment);
         float sx = AvianWingAnimator.this.getPhase(delta);
         float sxx = sx - var3 * 1.2F;
         double sxxx = (Math.sin((double)sxx + (float) (Math.PI / 2)) - 1.0) / 2.0 * 16.0 + 8.0;
         double sxxxx = (Math.sin((double)sxx) * 26.0 + 12.0)
            * (1.0 - (double)var3 * (Math.min(Math.sin((double)(sxx + (float) Math.PI)), 0.0) / 2.0 + 1.0) * Math.sin((double)sx));
         return AvianWingAnimator.this.basePose.getBoneRotation(segment, delta).add(sxxx, sxxxx, 0.0);
      }

      @Override
      public float tickAndGetPhaseStep() {
         float var1 = WingAnimationMath.lerpClamped(0.375F, 0.225F, (float)this.ticks / 100.0F);
         if (this.ticks < 100) {
            this.ticks++;
         }

         return var1;
      }

      @Override
      public Vec3 getFeatherRotation(int segment, float delta) {
         return AvianWingAnimator.this.basePose.getFeatherRotation(segment, delta);
      }
   }

   private interface Pose {
      Vec3 getFeatherRotation(int var1, float var2);

      float tickAndGetPhaseStep();

      Vec3 getBoneRotation(int var1, float var2);

      default void onReplaced() {
      }
   }

   private final class RestPose implements AvianWingAnimator.Pose {
      private final AvianWingAnimator.SegmentRotations boneRotations;
      private final AvianWingAnimator.SegmentRotations featherRotations;
      private static final double Е弟б = 40.0;
      private static final double Е弟С = -60.0;
      private static final double Е弟д = -50.0;
      private static final double Е弟И = 72.0;
      private static final double Е弟9 = 10.0;
      private static final double Е弟к = 100.0;
      private static final double Е弟3 = -10.0;
      private static final double Е弟衣 = -120.0;
      private static final double Е弟Х = 10.0;
      private static final double Е弟1 = 100.0;
      private static final double Е弟н = 10.0;
      private static final double Е弟_ = 20.0;
      private static final double Е弟0 = 23.48;
      private static final double Е弟у = 20.0;
      private static final double Е弟I = -70.0;
      private static final double Е弟ы = 10.0;
      private static final double Е弟ш = 40.0;
      private static final double Е弟ц = -20.0;
      private static final double ЕОЕ = 20.0;
      private static final double ЕОЗ = 0.6;
      private static final double ЕОН = 5.0;
      private static final double ЕОЩ = 16.0;
      private static final double ЕОа = 0.6;
      private static final double ЕОс = 4.0;
      private static final double ЕОх = 11.0;
      private static final float ЕО必 = 0.06F;

      @Override
      public Vec3 getFeatherRotation(int segment, float delta) {
         float var3 = AvianWingAnimator.this.getSegmentWeight(segment);
         float sx = AvianWingAnimator.this.getPhase(delta);
         double sxx = Math.sin((double)sx - (double)var3 * 0.6);
         return this.featherRotations.get(segment).add(sxx * 4.0 * (double)var3, -sxx * 11.0 * (double)var3, 0.0);
      }

      private RestPose() {
         Objects.requireNonNull(AvianWingAnimator.this);
         super();
         this.boneRotations = AvianWingAnimator.SegmentRotations.builder()
            .put(0, 40.0, -60.0, -50.0)
            .put(1, 72.0, 10.0, 100.0)
            .put(2, 0.0, -10.0, -120.0)
            .put(3, 10.0, 0.0, 100.0)
            .build();
         this.featherRotations = AvianWingAnimator.SegmentRotations.builder()
            .put(0, 10.0, 20.0, 23.48)
            .put(1, 0.0, 20.0, -70.0)
            .put(2, 0.0, 10.0, 40.0)
            .put(3, -20.0, 0.0, 20.0)
            .build();
      }

      @Override
      public float tickAndGetPhaseStep() {
         return 0.06F;
      }

      @Override
      public Vec3 getBoneRotation(int segment, float delta) {
         float var3 = AvianWingAnimator.this.getSegmentWeight(segment);
         float var4 = AvianWingAnimator.this.getPhase(delta);
         double var5 = Math.sin((double)var4 - (double)var3 * 0.6);
         return this.boneRotations.get(segment).add(var5 * 5.0 * (double)var3, var5 * 16.0 * (double)var3, 0.0);
      }
   }

   private static final class RotationBuilder {
      private final Builder<Integer, Vec3> entries = ImmutableMap.builder();

      private AvianWingAnimator.SegmentRotations build() {
         return new AvianWingAnimator.SegmentRotations(this.entries.build());
      }

      private AvianWingAnimator.RotationBuilder put(int segment, double x, double y, double z) {
         this.entries.put(segment, new Vec3(x, y, z));
         return this;
      }
   }

   private static final class SegmentRotations {
      private final ImmutableMap<Integer, Vec3> rotations;

      private static AvianWingAnimator.RotationBuilder builder() {
         return new AvianWingAnimator.RotationBuilder();
      }

      private SegmentRotations(ImmutableMap<Integer, Vec3> rotations) {
         this.rotations = rotations;
      }

      public Vec3 get(int segment) {
         return (Vec3)this.rotations.getOrDefault(segment, Vec3.ZERO);
      }
   }
}
