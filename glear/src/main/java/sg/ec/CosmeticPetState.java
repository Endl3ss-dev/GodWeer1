package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import java.util.Random;
import java.util.Set;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
public final class CosmeticPetState implements MinecraftAccess {
   private static final String INITIAL_ANIMATION = new String("idle");
   private static final String RESET_ANIMATION = new String("idle");
   private final CosmeticClipTransition clipTransition = new CosmeticClipTransition();
   private final Random random = new Random();
   private float hoverHeight;
   private double x;
   private double y;
   private double z;
   private double previousX;
   private double previousY;
   private double previousZ;
   private float yaw;
   private float previousYaw;
   private float targetYaw;
   private boolean initialized;
   private boolean moving;
   private boolean flying;
   private double animationSpeed = 1.0;
   private float animationTime;
   private String animationName = INITIAL_ANIMATION;
   private Vec3 smoothedTarget;
   private int sideSign = 1;
   private static final String BOAR_NAME = new String("boar");
   private static final String TABBY_CAT_NAME = new String("cat_tabby");
   private static final double TICKS_PER_SECOND = 20.0;
   private static final float MIN_RENDER_PROGRESS = 0.01F;
   private static final float FLIPPED_FACING_DEGREES = 180.0F;
   private static final float MODEL_UNITS = 16.0F;
   private static final float FLIP_DEGREES = 180.0F;
   private static final String BLACK_CAT_NAME = new String("cat_black");
   private static final String CALICO_CAT_NAME = new String("cat_calico");
   private static final String LAMB_NAME = new String("lamb");
   private static final String FLY_ANIMATION = new String("fly");
   private static final String IDLE_ANIMATION = new String("idle");
   private static final float BOAR_FLIP_OFFSET = 23.5F;
   private static final float CAT_FLIP_OFFSET = 24.0F;
   private static final float LAMB_FLIP_OFFSET = 21.0F;
   private static final double TELEPORT_DISTANCE_SQUARED = 324.0;
   private static final double FLY_SMOOTH_BASE = 0.22;
   private static final double FLY_SMOOTH_VELOCITY_FACTOR = 0.06;
   private static final double FLY_SMOOTH_DISTANCE_START = 1.4;
   private static final double FLY_SMOOTH_DISTANCE_FACTOR = 0.02;
   private static final double MIN_FLY_SMOOTH = 0.22;
   private static final double MAX_FLY_SMOOTH = 0.48;
   private static final double GROUND_SMOOTH_BASE = 0.42;
   private static final double GROUND_SMOOTH_VELOCITY_FACTOR = 0.35;
   private static final double GROUND_SMOOTH_DISTANCE_START = 1.6;
   private static final double GROUND_SMOOTH_DISTANCE_FACTOR = 0.04;
   private static final double MIN_GROUND_SMOOTH = 0.42;
   private static final double MAX_GROUND_SMOOTH = 0.78;
   private static final double OWNER_MOVING_HORIZONTAL_THRESHOLD = 0.03;
   private static final double OWNER_MOVING_VERTICAL_THRESHOLD = 0.08;
   private static final double GROUND_IDLE_HORIZONTAL_DISTANCE = 0.42;
   private static final double GROUND_IDLE_VERTICAL_DISTANCE = 0.35;
   private static final double FLY_MOVING_DISTANCE = 0.12;
   private static final double FLY_SPEED_BASE = 0.22;
   private static final double FALL_FLYING_SPEED_VELOCITY_FACTOR = 2.2;
   private static final double FLY_SPEED_VELOCITY_FACTOR = 1.45;
   private static final double FLY_SPEED_DISTANCE_FACTOR = 0.16;
   private static final double FLY_SPEED_EFFECT_FACTOR = 0.06;
   private static final double MIN_FLY_SPEED = 0.16;
   private static final double FALL_FLYING_FAR_DISTANCE = 12.0;
   private static final double FALL_FLYING_FAR_SPEED_CAP = 5.0;
   private static final double FALL_FLYING_MID_DISTANCE = 7.0;
   private static final double FALL_FLYING_MID_SPEED_CAP = 3.4;
   private static final double FALL_FLYING_NEAR_SPEED_CAP = 1.8;
   private static final double FLY_FAR_DISTANCE = 10.0;
   private static final double FLY_FAR_SPEED_CAP = 2.4;
   private static final double FLY_MID_DISTANCE = 6.0;
   private static final double FLY_MID_SPEED_CAP = 1.5;
   private static final double FLY_NEAR_SPEED_CAP = 0.9;
   private static final double FLY_ANIMATION_BASE = 1.1;
   private static final double FLY_ANIMATION_DISTANCE_START = 1.2;
   private static final double FLY_ANIMATION_DISTANCE_FACTOR = 0.2;
   private static final double FLY_ANIMATION_VELOCITY_FACTOR = 1.2;
   private static final double FALL_FLYING_ANIMATION_CAP = 2.8;
   private static final double FLY_ANIMATION_CAP = 2.2;
   private static final double GROUND_EASING_DISTANCE_START = 0.25;
   private static final double GROUND_EASING_DISTANCE_SPAN = 1.4;
   private static final double GROUND_EASING_MIN = 0.18;
   private static final double GROUND_SPEED_BASE = 0.08;
   private static final double GROUND_SPEED_VELOCITY_FACTOR = 1.05;
   private static final double GROUND_SPEED_DISTANCE_START = 1.5;
   private static final double GROUND_SPEED_DISTANCE_FACTOR = 0.12;
   private static final double GROUND_SPEED_EFFECT_FACTOR = 0.03;
   private static final double GROUND_SPRINT_SPEED_BONUS = 0.04;
   private static final double MIN_GROUND_SPEED = 0.06;
   private static final double MAX_GROUND_SPEED = 0.62;
   private static final double GROUND_ANIMATION_DISTANCE_START = 1.3;
   private static final double GROUND_ANIMATION_DISTANCE_FACTOR = 0.16;
   private static final double GROUND_ANIMATION_VELOCITY_FACTOR = 1.05;
   private static final double GROUND_ANIMATION_EFFECT_FACTOR = 0.1;
   private static final double GROUND_SPRINT_ANIMATION_BONUS = 0.08;
   private static final double MIN_GROUND_ANIMATION_SPEED = 0.95;
   private static final double MAX_GROUND_ANIMATION_SPEED = 1.9;
   private static final double GROUND_MOVING_DISTANCE = 0.08;
   private static final double FLY_STEP_DISTANCE_THRESHOLD = 0.02;
   private static final double MIN_FLY_STEP = 0.012;
   private static final double FLY_YAW_DISTANCE_THRESHOLD = 1.0E-4;
   private static final double FLY_IDLE_VERTICAL_THRESHOLD = 0.001;
   private static final double MAX_FLY_IDLE_VERTICAL_STEP = 0.04;
   private static final double FLY_ANIMATION_MOVING_DISTANCE = 0.02;
   private static final float FLY_MOVING_YAW_STEP = 14.0F;
   private static final float FLY_IDLE_YAW_STEP = 6.0F;
   private static final double GROUND_STEP_DISTANCE_THRESHOLD = 0.045;
   private static final double MIN_GROUND_STEP = 0.012;
   private static final double GROUND_ANIMATION_MOVING_DISTANCE = 0.045;
   private static final float GROUND_MOVING_YAW_STEP = 18.0F;
   private static final float GROUND_IDLE_YAW_STEP = 5.0F;
   private static final String RUN_ANIMATION = new String("run");
   private static final String WALK_ANIMATION = new String("walk");
   private static final double RUN_ANIMATION_SPEED_THRESHOLD = 1.4;
   private static final String LEFT_FLY_ROPE = new String("fly_rope_left");
   private static final String RIGHT_FLY_ROPE = new String("fly_rope_right");
   private static final double OWNER_DIRECTION_EPSILON_SQUARED = 1.0E-4;
   private static final float OWNER_YAW_TO_RADIANS = (float) (Math.PI / 180.0);
   private static final double FALL_FLYING_FOLLOW_DISTANCE = 1.55;
   private static final double FLY_FOLLOW_DISTANCE = 1.25;
   private static final double GROUND_FOLLOW_DISTANCE = 1.35;
   private static final double FLY_SIDE_DISTANCE = 0.7;
   private static final double GROUND_SIDE_DISTANCE = 0.8;
   private static final double FLY_LOOKAHEAD_BASE = 0.5;
   private static final double FLY_LOOKAHEAD_VELOCITY_FACTOR = 4.2;
   private static final double MIN_FLY_LOOKAHEAD = 0.5;
   private static final double MAX_FLY_LOOKAHEAD = 2.4;
   private static final double GROUND_LOOKAHEAD_BASE = 0.35;
   private static final double GROUND_LOOKAHEAD_VELOCITY_FACTOR = 3.4;
   private static final double MIN_GROUND_LOOKAHEAD = 0.35;
   private static final double MAX_GROUND_LOOKAHEAD = 1.35;
   private static final double FALL_FLYING_HEIGHT_OFFSET = 0.22;
   private static final double FLY_HEIGHT_OFFSET = 0.32;
   private static final double MIN_SEPARATION_SQUARED = 0.4225;
   private static final double SEPARATION_EPSILON = 1.0E-4;
   private static final float SEPARATION_YAW_TO_RADIANS = (float) (Math.PI / 180.0);
   private static final double MIN_SEPARATION = 0.65;
   private static final double MIN_TARGET_SEPARATION_SQUARED = 0.4225;
   private static final double TARGET_SEPARATION_EPSILON = 1.0E-4;
   private static final float TARGET_YAW_TO_RADIANS = (float) (Math.PI / 180.0);
   private static final double MIN_TARGET_SEPARATION = 0.65;
   private static final double INITIAL_GROUND_DIFFERENCE = Double.MAX_VALUE;
   private static final double MAX_GROUND_DIFFERENCE = 3.0;
   private static final double LIGHT_SAMPLE_HEIGHT = 0.4;
   private static final float YAW_OFFSET_DEGREES = 90.0F;
   private static final String LEFT_FLY_ROPE_TIP = new String("fly_rope_left_tip");
   private static final String RIGHT_FLY_ROPE_TIP = new String("fly_rope_right_tip");
   private static final String GROUND_ROPE_SPIN = new String("rope_spin");
   private static final String GROUND_LEFT_HANDLE = new String("left_handle");
   private static final String GROUND_RIGHT_HANDLE = new String("right_handle");
   private static final Set<String> FLYING_ROPE_BONES = Set.of(LEFT_FLY_ROPE, RIGHT_FLY_ROPE, LEFT_FLY_ROPE_TIP, RIGHT_FLY_ROPE_TIP);
   private static final Set<String> GROUND_ROPE_BONES = Set.of(GROUND_ROPE_SPIN, GROUND_LEFT_HANDLE, GROUND_RIGHT_HANDLE);

   void tick(Player owner, CosmeticDefinition cosmetic) {
      this.hoverHeight = cosmetic.model().petHover;
      if (owner != null && MC.level != null) {
         if (!this.initialized) {
            this.initialize(owner);
         }

         this.previousX = this.x;
         this.previousY = this.y;
         this.previousZ = this.z;
         this.previousYaw = this.yaw;
         this.updateMovement(owner);
         this.animationTime = this.animationTime + (float)(this.animationSpeed / 20.0);
      } else {
         this.reset();
      }
   }

   private void updateMovement(Player owner) {
      Vec3 position = new Vec3(this.x, this.y, this.z);
      double distanceSquared = position.distanceToSqr(owner.position());
      double distance = Math.sqrt(distanceSquared);
      double ownerSpeed = owner.getDeltaMovement().horizontalDistance();
      boolean flyingNow = this.hoverHeight > 0.0F || owner.isFallFlying() || owner.getAbilities().flying;
      Vec3 target = this.computeTarget(owner, flyingNow);
      if (distanceSquared > 324.0) {
         this.teleportTo(target);
         this.moveToward(target, 0.0, false, flyingNow, 1.0);
      } else {
         double smoothing = flyingNow
            ? Math.clamp(0.22 + owner.getDeltaMovement().length() * 0.06 + Math.max(0.0, distance - 1.4) * 0.02, 0.22, 0.48)
            : Math.clamp(0.42 + ownerSpeed * 0.35 + Math.max(0.0, distance - 1.6) * 0.04, 0.42, 0.78);
         this.smoothedTarget = this.smoothedTarget == null ? target : this.smoothedTarget.lerp(target, smoothing);
         Vec3 delta = this.smoothedTarget.subtract(position);
         double horizontalDistance = Math.hypot(delta.x, delta.z);
         double targetDistance = delta.length();
         boolean ownerMoving = ownerSpeed > 0.03 || Math.abs(owner.getDeltaMovement().y) > 0.08;
         boolean nearTarget = horizontalDistance < 0.42 && Math.abs(delta.y) < 0.35;
         if (!flyingNow && nearTarget && !ownerMoving) {
            this.targetYaw = yawTo(owner.getX() - this.x, owner.getZ() - this.z);
            this.moveToward(this.snapToGround(position, owner.getY()), 0.0, false, false, 1.0);
         } else {
            MobEffectInstance speedEffect = owner.getEffect(MobEffects.SPEED);
            int speedLevel = speedEffect != null ? speedEffect.getAmplifier() + 1 : 0;
            if (flyingNow) {
               boolean shouldMove = targetDistance > 0.12 || ownerMoving;
               double flySpeed = Math.clamp(
                  0.22
                     + owner.getDeltaMovement().length() * (owner.isFallFlying() ? 2.2 : 1.45)
                     + Math.max(0.0, distance - 1.0) * 0.16
                     + (double)speedLevel * 0.06,
                  0.16,
                  owner.isFallFlying() ? (distance > 12.0 ? 5.0 : (distance > 7.0 ? 3.4 : 1.8)) : (distance > 10.0 ? 2.4 : (distance > 6.0 ? 1.5 : 0.9))
               );
               double flyAnimationSpeed = Math.clamp(
                  1.1 + Math.max(0.0, distance - 1.2) * 0.2 + owner.getDeltaMovement().length() * 1.2, 1.0, owner.isFallFlying() ? 2.8 : 2.2
               );
               this.moveToward(this.smoothedTarget, flySpeed, shouldMove, true, flyAnimationSpeed);
               this.enforceSeparation(owner);
            } else {
               double easing = Math.clamp((horizontalDistance - 0.25) / 1.4, 0.18, 1.0);
               double groundSpeed = Math.clamp(
                     0.08 + ownerSpeed * 1.05 + Math.max(0.0, distance - 1.5) * 0.12 + (double)speedLevel * 0.03 + (owner.isSprinting() ? 0.04 : 0.0),
                     0.06,
                     0.62
                  )
                  * easing;
               double groundAnimationSpeed = Math.clamp(
                  1.0 + Math.max(0.0, distance - 1.3) * 0.16 + ownerSpeed * 1.05 + (double)speedLevel * 0.1 + (owner.isSprinting() ? 0.08 : 0.0), 0.95, 1.9
               );
               this.moveToward(this.smoothedTarget, groundSpeed, horizontalDistance > 0.08 || ownerMoving, false, groundAnimationSpeed);
               this.enforceSeparation(owner);
            }
         }
      }
   }

   private void teleportTo(Vec3 position) {
      this.x = this.previousX = position.x;
      this.y = this.previousY = position.y;
      this.z = this.previousZ = position.z;
      this.smoothedTarget = position;
   }

   private void enforceSeparation(Player owner) {
      double dx = this.x - owner.getX();
      double dz = this.z - owner.getZ();
      double distanceSquared = dx * dx + dz * dz;
      if (!(distanceSquared >= 0.4225)) {
         double distance = Math.sqrt(distanceSquared);
         if (distance < 1.0E-4) {
            float ownerYaw = owner.getYRot() * (float) (Math.PI / 180.0);
            dx = (double)(-Mth.sin((double)ownerYaw));
            dz = (double)Mth.cos((double)ownerYaw);
            distance = 1.0;
         }

         double scale = 0.65 / distance;
         this.x = owner.getX() + dx * scale;
         this.z = owner.getZ() + dz * scale;
      }
   }

   void render(PoseStack poses, WorldRenderBuffers buffers, Vec3 cameraPosition, float partialTick, CosmeticDefinition cosmetic, float progress) {
      if (this.initialized && cosmetic != null && !(progress < 0.01F)) {
         CosmeticRenderOptions options = CosmeticRenderOptions.forCosmetic(cosmetic);
         CosmeticAnimationClip clip = options.resolveAnimation(cosmetic, this.animationName, cosmetic.clip(this.animationName));
         clip = this.clipTransition.update(clip, options.speed * (float)this.animationSpeed);
         RenderType renderType = RenderTypes.entityCutout(cosmetic.texture());
         VertexConsumer vertices = buffers.getBuffer(renderType);
         poses.pushPose();
         poses.translate(
            this.getInterpolatedX(partialTick) - cameraPosition.x,
            this.getInterpolatedY(partialTick) - cameraPosition.y,
            this.getInterpolatedZ(partialTick) - cameraPosition.z
         );
         float facing = cosmetic.model().petFacing + (getFlipOffset(cosmetic.name()) > 0.0F ? 180.0F : 0.0F);
         poses.mulPose(Axis.YP.rotationDegrees(-this.getInterpolatedYaw(partialTick) + facing));
         float scale = cosmetic.scale();
         poses.scale(scale, scale, scale);
         options.applyTransform(poses);
         float flipOffset = getFlipOffset(cosmetic.name());
         if (flipOffset > 0.0F) {
            poses.translate(0.0F, flipOffset / 16.0F, 0.0F);
            poses.mulPose(Axis.XP.rotationDegrees(180.0F));
         }

         CosmeticModelRenderer.render(
            poses,
            vertices,
            cosmetic.expressionModel(0),
            clip,
            this.clipTransition.getCurrentTime(),
            options.getLight(this.sampleLight()),
            OverlayTexture.NO_OVERLAY,
            options.getRed(),
            options.getGreen(),
            options.getBlue(),
            progress,
            this.flying ? GROUND_ROPE_BONES : FLYING_ROPE_BONES
         );
         poses.popPose();
         if (buffers instanceof WorldRenderBuffers.Buffer immediateBuffers) {
            immediateBuffers.flush(renderType);
         }
      }
   }

   private Vec3 computeTarget(Player owner, boolean flyingNow) {
      Vec3 velocity = new Vec3(owner.getDeltaMovement().x, 0.0, owner.getDeltaMovement().z);
      Vec3 forward;
      if (velocity.lengthSqr() < 1.0E-4) {
         float ownerYaw = owner.getYRot() * (float) (Math.PI / 180.0);
         forward = new Vec3((double)(-Mth.sin((double)ownerYaw)), 0.0, (double)Mth.cos((double)ownerYaw));
      } else {
         forward = velocity.normalize();
      }

      Vec3 right = new Vec3(-forward.z, 0.0, forward.x);
      double followDistance = flyingNow ? (owner.isFallFlying() ? 1.55 : 1.25) : 1.35;
      double sideDistance = (flyingNow ? 0.7 : 0.8) * (double)this.sideSign;
      double lookahead = flyingNow
         ? Math.clamp(0.5 + owner.getDeltaMovement().length() * 4.2, 0.5, 2.4)
         : Math.clamp(0.35 + velocity.length() * 3.4, 0.35, 1.35);
      Vec3 ahead = owner.position().add(forward.scale(lookahead));
      Vec3 target = ahead.subtract(forward.scale(followDistance)).add(right.scale(sideDistance));
      if (flyingNow) {
         double heightOffset = this.hoverHeight > 0.0F ? (double)this.hoverHeight : (owner.isFallFlying() ? 0.22 : 0.32);
         return new Vec3(target.x, owner.getY() + heightOffset, target.z);
      } else {
         return this.keepTargetSeparation(new Vec3(target.x, this.findGroundY(target.x, target.z, owner.getY()), target.z), owner);
      }
   }

   private float getInterpolatedYaw(float partialTick) {
      return Mth.rotLerp(partialTick, this.previousYaw, this.yaw);
   }

   private Vec3 snapToGround(Vec3 position, double referenceY) {
      return new Vec3(position.x, this.findGroundY(position.x, position.z, referenceY), position.z);
   }

   private static float getFlipOffset(String name) {
      return switch (name) {
         case "boar" -> 23.5F;
         case "cat_tabby", "cat_black", "cat_calico" -> 24.0F;
         case "lamb" -> 21.0F;
         default -> 0.0F;
      };
   }

   private Vec3 keepTargetSeparation(Vec3 target, Player owner) {
      double dx = target.x - owner.getX();
      double dz = target.z - owner.getZ();
      double distanceSquared = dx * dx + dz * dz;
      if (distanceSquared >= 0.4225) {
         return target;
      } else {
         double distance = Math.sqrt(distanceSquared);
         if (distance < 1.0E-4) {
            float ownerYaw = owner.getYRot() * (float) (Math.PI / 180.0);
            dx = (double)(-Mth.sin((double)ownerYaw));
            dz = (double)Mth.cos((double)ownerYaw);
            distance = 1.0;
         }

         double scale = 0.65 / distance;
         return new Vec3(owner.getX() + dx * scale, target.y, owner.getZ() + dz * scale);
      }
   }

   private static float yawTo(double dx, double dz) {
      return (float)Math.toDegrees(Mth.atan2(dz, dx)) - 90.0F;
   }

   private double getInterpolatedX(float partialTick) {
      return Mth.lerp((double)partialTick, this.previousX, this.x);
   }

   private void moveToward(Vec3 target, double speed, boolean shouldMove, boolean flyingNow, double animationRate) {
      this.flying = flyingNow;
      this.animationSpeed = animationRate;
      Vec3 position = new Vec3(this.x, this.y, this.z);
      Vec3 delta = target.subtract(position);
      double horizontalDistance = Math.hypot(delta.x, delta.z);
      double distance = delta.length();
      if (flyingNow) {
         if (shouldMove && distance > 0.02) {
            double flyStep = Math.min(distance, Math.max(0.012, speed));
            Vec3 movement = delta.normalize().scale(flyStep);
            this.x = this.x + movement.x;
            this.y = this.y + movement.y;
            this.z = this.z + movement.z;
            if (horizontalDistance > 1.0E-4) {
               this.targetYaw = yawTo(delta.x, delta.z);
            }
         } else if (Math.abs(delta.y) > 0.001) {
            this.y = this.y + Math.copySign(Math.min(Math.abs(delta.y), 0.04), delta.y);
         }

         this.moving = shouldMove && distance > 0.02;
         this.yaw = stepYaw(this.yaw, this.targetYaw, this.moving ? 14.0F : 6.0F);
      } else {
         if (shouldMove && horizontalDistance > 0.045) {
            this.targetYaw = yawTo(delta.x, delta.z);
            double groundStep = Math.min(horizontalDistance, Math.max(0.012, speed));
            this.x = this.x + delta.x / horizontalDistance * groundStep;
            this.z = this.z + delta.z / horizontalDistance * groundStep;
         }

         this.y = this.findGroundY(this.x, this.z, target.y);
         this.moving = shouldMove && horizontalDistance > 0.045;
         this.yaw = stepYaw(this.yaw, this.targetYaw, this.moving ? 18.0F : 5.0F);
      }

      String nextAnimation = this.flying ? FLY_ANIMATION : (!this.moving ? IDLE_ANIMATION : (this.animationSpeed >= 1.4 ? RUN_ANIMATION : WALK_ANIMATION));
      if (!nextAnimation.equals(this.animationName)) {
         this.animationName = nextAnimation;
         this.animationTime = 0.0F;
      }
   }

   private static float stepYaw(float current, float target, float maxStep) {
      return current + Mth.clamp(Mth.wrapDegrees(target - current), -maxStep, maxStep);
   }

   void reset() {
      this.initialized = false;
      this.smoothedTarget = null;
      this.moving = false;
      this.flying = false;
      this.animationName = RESET_ANIMATION;
      this.animationTime = 0.0F;
   }

   private double getInterpolatedY(float partialTick) {
      return Mth.lerp((double)partialTick, this.previousY, this.y);
   }

   private double findGroundY(double targetX, double targetZ, double referenceY) {
      ClientLevel level = MC.level;
      if (level == null) {
         return referenceY;
      } else {
         int blockX = Mth.floor(targetX);
         int blockZ = Mth.floor(targetZ);
         int topY = Mth.floor(referenceY) + 2;
         int bottomY = Mth.floor(referenceY) - 8;
         MutableBlockPos cursor = new MutableBlockPos(blockX, topY, blockZ);
         double bestY = referenceY;
         double bestDifference = Double.MAX_VALUE;

         for (int blockY = topY; blockY >= bottomY; blockY--) {
            cursor.setY(blockY);
            BlockState state = level.getBlockState(cursor);
            if (!state.is(BlockTags.LEAVES)) {
               VoxelShape shape = state.getCollisionShape(level, cursor);
               if (!shape.isEmpty()) {
                  double surfaceY = (double)blockY + shape.max(net.minecraft.core.Direction.Axis.Y);
                  double difference = Math.abs(surfaceY - referenceY);
                  if (difference < bestDifference) {
                     bestDifference = difference;
                     bestY = surfaceY;
                  }
               }
            }
         }

         return bestDifference <= 3.0 ? bestY : referenceY;
      }
   }

   private void initialize(Player owner) {
      this.sideSign = this.random.nextBoolean() ? 1 : -1;
      Vec3 target = this.computeTarget(owner, this.hoverHeight > 0.0F || owner.isFallFlying() || owner.getAbilities().flying);
      this.x = this.previousX = target.x;
      this.y = this.previousY = target.y;
      this.z = this.previousZ = target.z;
      this.yaw = this.previousYaw = this.targetYaw = owner.getYRot();
      this.smoothedTarget = target;
      this.initialized = true;
   }

   private double getInterpolatedZ(float partialTick) {
      return Mth.lerp((double)partialTick, this.previousZ, this.z);
   }

   private int sampleLight() {
      if (MC.level == null) {
         return LightCoordsUtil.pack(15, 15);
      } else {
         BlockPos position = BlockPos.containing(this.x, this.y + 0.4, this.z);
         return LightCoordsUtil.pack(MC.level.getBrightness(LightLayer.BLOCK, position), MC.level.getBrightness(LightLayer.SKY, position));
      }
   }
}
