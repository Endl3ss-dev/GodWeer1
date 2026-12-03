package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownSplashPotion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class AutoDodgeModule extends Module {
   private static final int лц = 20;
   private static final double аШ = 0.0;
   private final MultiToggleSetting dodgeTargetsSetting;
   private final EventListener<MovementInputEvent.AfterCorrection> movementInputListener;
   private final DodgePathSelector pathSelector;
   private ClientLevel lastWorld;
   private static final String MODULE_NAME = new String("AutoDodge");
   private static final String MODULE_DESCRIPTION = new String("Корректирует движение при угрозе попадания снаряда");
   private static final String DODGE_TARGETS_LABEL = new String("Уворачиваться от");
   private static final String ARROWS_OPTION = new String("Стрелы");
   private static final String HARMFUL_POTIONS_OPTION = new String("Вредные зелья");
   private static final String TRIDENTS_OPTION = new String("Трезубцы");
   private static final double MIN_JUMP_STRENGTH = 1.0E-5;
   private static final double MIN_JUMP_GRAVITY = 1.0E-5;
   private static final String KEEP_INPUT_ACTION = new String("keep-input");
   private static final String DODGE_ACTION = new String("dodge");
   private static final long TRACE_INTERVAL_TICKS = 2L;
   private static final String TRACE_PREFIX = new String("[AutoDodge/trace] tick=");
   private static final String TRACE_PING_LABEL = new String(" ping=");
   private static final String TRACE_BOX_LABEL = new String(" box=");
   private static final String TRACE_ENTITY_PREFIX = new String(" {id=");
   private static final String TRACE_POSITION_LABEL = new String(" pos=");
   private static final String TRACE_VELOCITY_LABEL = new String(" vel=");
   private static final String TRACE_SPLASH_LABEL = new String(" splash=");
   private static final String TRACE_RISK_LABEL = new String(" risk=");
   private static final String TRACE_STEP_PREFIX = new String(" p");
   private static final String TRACE_IMPACT_LABEL = new String(" impact=");
   private static final double JUMP_FLIGHT_TIME_SCALE = 2.0;
   private static final double JUMP_FLIGHT_MIN_GRAVITY = 0.01;
   private static final double PROJECTILE_SEARCH_RADIUS = 64.0;
   private static final double MIN_PROJECTILE_SPEED_SQUARED = 1.0E-5;
   private static final String TRIDENT_SELECTION = new String("Трезубцы");
   private static final String ARROW_SELECTION = new String("Стрелы");
   private static final String HARMFUL_POTION_SELECTION = new String("Вредные зелья");
   private static final double IMMEDIATE_IMPACT_FRACTION = 1.0E-4;
   private static final double POTION_WATER_DRAG = 0.8;
   private static final double TRIDENT_WATER_DRAG = 0.99;
   private static final double ARROW_WATER_DRAG = 0.6;
   private static final double PROJECTILE_AIR_DRAG = 0.99;
   private static final double OWNER_COLLISION_MARGIN = 0.3;
   private static final double ENTITY_COLLISION_MARGIN = 0.3;
   private static final double PROJECTILE_SPEED_SQUARED_EPSILON = 1.0E-9;
   private static final double PROJECTILE_RADIUS = 0.3;
   private static final double JUMP_SUPPORT_SAMPLE_OFFSET = 0.500001;
   private static final double ITEM_USE_INPUT_SCALE = 0.2;
   private static final double INPUT_NORMALIZATION_EPSILON = 1.0E-6;
   private static final double INPUT_MOVEMENT_SCALE = 0.98;
   private static final double HORIZONTAL_AIR_DRAG_SCALE = 0.09;
   private static final double VERTICAL_AIR_DRAG_SCALE = 0.02;
   private static final double FRICTION_SUPPORT_SAMPLE_OFFSET = 0.500001;
   private static final double SLIPPERY_FRICTION_THRESHOLD = 0.6;
   private static final double GROUND_ACCELERATION_SCALE = 0.216;
   private static final double SPRINT_AIR_ACCELERATION = 0.026;
   private static final double AIR_ACCELERATION = 0.02;
   private static final double MIN_X_VELOCITY = 0.003;
   private static final double MIN_Y_VELOCITY = 0.003;
   private static final double MIN_Z_VELOCITY = 0.003;
   private static final double SPRINT_JUMP_BOOST = 0.2;
   private static final double GROUND_COLLISION_EPSILON = 1.0E-7;
   private static final double GROUND_PROBE_OFFSET = -0.01;
   private static final double VERTICAL_COLLISION_EPSILON = 1.0E-7;
   private static final double LEVITATION_SPEED_PER_LEVEL = 0.05;
   private static final double LEVITATION_INTERPOLATION = 0.2;
   private static final double SLOW_FALL_GRAVITY_LIMIT = 0.01;
   private static final double SPEED_SUPPORT_SAMPLE_OFFSET = 0.500001;
   private static final double HORIZONTAL_X_COLLISION_EPSILON = 1.0E-7;
   private static final double HORIZONTAL_Z_COLLISION_EPSILON = 1.0E-7;
   private static final double JUMP_HEIGHT_EPSILON = 1.0E-5;
   private static final double SAFETY_BOX_DEFLATION = 1.0E-5;
   private static final double MAX_SAFE_DROP = 0.5;
   private static final double JUMP_CLEARANCE_HEIGHT = 0.01;
   private static final double SUPPORT_PROBE_OFFSET = -0.01;
   private static final double LEDGE_PROBE_OFFSET = -0.6;
   private static final double LANDING_PROBE_OFFSET = -0.05;

   private ProjectileThreatGeometry.Flight predictProjectile(Projectile projectile, boolean splash, int tickCount) {
      return this.predictProjectile(
         projectile, projectile.position(), projectile.getDeltaMovement(), splash, projectile instanceof ThrownTrident, projectile.getGravity(), tickCount
      );
   }

   private void onMovementInput(MovementInputEvent input) {
      if (this.lastWorld != MC.level) {
         this.pathSelector.reset();
         this.lastWorld = MC.level;
      }

      if (this.isEnabled()
         && !input.isCancelled()
         && MC.player != null
         && MC.level != null
         && MC.gui.screen() == null
         && MC.player.isAlive()
         && !MC.player.isSpectator()
         && !MC.player.isPassenger()
         && !MC.player.isFallFlying()
         && !MC.player.getAbilities().flying
         && !MC.player.isInWater()
         && !MC.player.isInLava()
         && !MC.player.onClimbable()) {
         byte horizonTicks = 20;
         List<DodgePathSelector.Threat> threats = this.collectThreats(horizonTicks);
         if (threats.isEmpty()) {
            this.pathSelector.reset();
         } else {
            DodgePathSelector.Candidate current = this.createCandidate(
               input.getForwardImpulse(), input.getLeftImpulse(), input.isJumping(), input, horizonTicks
            );
            if (this.pathSelector.hasTrackedThreats()
               || !threats.stream().noneMatch(possibleThreat -> ProjectileThreatGeometry.scoreFlight(possibleThreat.flight(), current.path()) > 0.0)) {
               ArrayList candidates = new ArrayList();
               candidates.add(current);
               boolean canTryJump = !input.isJumping()
                  && MC.player.onGround()
                  && MC.player.noJumpDelay == 0
                  && this.getJumpStrength() > 1.0E-5
                  && MC.player.getGravity() > 1.0E-5;

               for (int forward = -1; forward <= 1; forward++) {
                  for (int strafe = -1; strafe <= 1; strafe++) {
                     candidates.add(this.createCandidate((float)forward, (float)strafe, input.isJumping(), input, horizonTicks));
                     if (canTryJump) {
                        candidates.add(this.createCandidate((float)forward, (float)strafe, true, input, horizonTicks));
                     }
                  }
               }

               DodgePathSelector.Candidate selected = this.pathSelector.select(MC.level.getGameTime(), threats, current, candidates);
               double currentTotalRisk = 0.0;
               double selectedTotalRisk = 0.0;
               double currentMaxRisk = 0.0;
               double selectedMaxRisk = 0.0;

               for (DodgePathSelector.Threat threat : threats) {
                  double currentRisk = ProjectileThreatGeometry.scoreFlight(threat.flight(), current.path());
                  double selectedRisk = ProjectileThreatGeometry.scoreFlight(threat.flight(), selected.path());
                  currentTotalRisk += currentRisk;
                  selectedTotalRisk += selectedRisk;
                  currentMaxRisk = Math.max(currentMaxRisk, currentRisk);
                  selectedMaxRisk = Math.max(selectedMaxRisk, selectedRisk);
               }

               System.out
                  .println(
                     "[AutoDodge] tick="
                        + MC.level.getGameTime()
                        + " threats="
                        + threats.size()
                        + " action="
                        + (selected == current ? KEEP_INPUT_ACTION : DODGE_ACTION)
                        + " input="
                        + current.forward()
                        + "/"
                        + current.strafe()
                        + "/jump="
                        + current.jump()
                        + " selected="
                        + selected.forward()
                        + "/"
                        + selected.strafe()
                        + "/jump="
                        + selected.jump()
                        + " risk="
                        + currentTotalRisk
                        + " -> "
                        + selectedTotalRisk
                        + " priority="
                        + currentMaxRisk
                        + " -> "
                        + selectedMaxRisk
                        + " holding="
                        + this.pathSelector.hasTrackedThreats()
                        + " onGround="
                        + MC.player.onGround()
                        + " jumpCooldown="
                        + MC.player.noJumpDelay
                        + " pos="
                        + MC.player.position()
                        + " velocity="
                        + MC.player.getDeltaMovement()
                        + " predictedStep="
                        + selected.path().get(1).getCenter().subtract(selected.path().getFirst().getCenter())
                        + " yaw="
                        + MC.player.getYRot()
                        + " health="
                        + MC.player.getHealth()
                        + " hurtTime="
                        + MC.player.hurtTime
                  );
               if (selectedTotalRisk > 0.0 || MC.player.hurtTime > 0 || MC.level.getGameTime() % 2L == 0L) {
                  PlayerInfo playerInfo = MC.getConnection() == null ? null : MC.getConnection().getPlayerInfo(MC.player.getUUID());
                  StringBuilder trace = new StringBuilder(TRACE_PREFIX)
                     .append(MC.level.getGameTime())
                     .append(TRACE_PING_LABEL)
                     .append(playerInfo == null ? -1 : playerInfo.getLatency())
                     .append(TRACE_BOX_LABEL)
                     .append(MC.player.getBoundingBox());
                  int tracedThreats = 0;

                  for (DodgePathSelector.Threat tracedThreat : threats) {
                     if (tracedThreats++ >= 8) {
                        break;
                     }

                     trace.append(TRACE_ENTITY_PREFIX)
                        .append(tracedThreat.id())
                        .append(TRACE_POSITION_LABEL)
                        .append(tracedThreat.position())
                        .append(TRACE_VELOCITY_LABEL)
                        .append(tracedThreat.velocity())
                        .append(TRACE_SPLASH_LABEL)
                        .append(tracedThreat.flight().splash())
                        .append(TRACE_RISK_LABEL)
                        .append(ProjectileThreatGeometry.scoreFlight(tracedThreat.flight(), selected.path()));
                     int tracedSteps = Math.min(3, tracedThreat.flight().steps().size());

                     for (int stepIndex = 0; stepIndex < tracedSteps; stepIndex++) {
                        ProjectileThreatGeometry.Step step = tracedThreat.flight().steps().get(stepIndex);
                        trace.append(TRACE_STEP_PREFIX).append(stepIndex + 1).append('=').append(step.to()).append(TRACE_IMPACT_LABEL).append(step.impact());
                     }

                     trace.append('}');
                  }

                  System.out.println(trace);
               }

               if (selected != current) {
                  input.setForwardImpulse(selected.forward());
                  input.setLeftImpulse(selected.strafe());
                  input.setForwardPressed(selected.forward() > 0.0F);
                  input.setBackwardPressed(selected.forward() < 0.0F);
                  input.setLeftPressed(selected.strafe() > 0.0F);
                  input.setRightPressed(selected.strafe() < 0.0F);
                  input.setJumping(selected.jump());
               }
            }
         }
      } else {
         this.pathSelector.reset();
      }
   }

   private static boolean isHarmfulPotion(ThrownSplashPotion potion) {
      PotionContents contents = (PotionContents)potion.getItem().get(DataComponents.POTION_CONTENTS);
      if (contents == null) {
         return false;
      } else {
         for (MobEffectInstance effect : contents.getAllEffects()) {
            if (((MobEffect)effect.getEffect().value()).getCategory() == MobEffectCategory.HARMFUL) {
               return true;
            }
         }

         return false;
      }
   }

   private List<DodgePathSelector.Threat> collectThreats(int tickCount) {
      ArrayList threats = new ArrayList();
      double radius = 64.0;

      for (Entity entity : MC.level.getEntities(MC.player, MC.player.getBoundingBox().inflate(radius), candidate -> candidate instanceof Projectile)) {
         Projectile projectile = (Projectile)entity;
         if (!projectile.isRemoved() && projectile.getOwner() != MC.player && !(projectile.getDeltaMovement().lengthSqr() < 1.0E-5)) {
            boolean splash = projectile instanceof ThrownSplashPotion;
            if (projectile instanceof ThrownTrident) {
               ThrownTrident trident = (ThrownTrident)projectile;
               if (!this.dodgeTargetsSetting.isSelected(TRIDENT_SELECTION) || trident.clientSideReturnTridentTickCount > 0) {
                  continue;
               }
            } else if (projectile instanceof AbstractArrow) {
               if (!this.dodgeTargetsSetting.isSelected(ARROW_SELECTION)) {
                  continue;
               }
            } else {
               if (!(projectile instanceof ThrownSplashPotion)) {
                  continue;
               }

               ThrownSplashPotion potion = (ThrownSplashPotion)projectile;
               if (!this.dodgeTargetsSetting.isSelected(HARMFUL_POTION_SELECTION) || !isHarmfulPotion(potion)) {
                  continue;
               }
            }

            ProjectileThreatGeometry.Flight flight = this.predictProjectile(projectile, splash, tickCount);
            if (splash || flight.steps().isEmpty() || !flight.steps().getFirst().impact() || !(flight.steps().getFirst().fraction() < 1.0E-4)) {
               threats.add(new DodgePathSelector.Threat(projectile.getId(), projectile.position(), projectile.getDeltaMovement(), flight));
            }
         }
      }

      return threats;
   }

   private boolean isSafePlayerPath(List<AABB> path, boolean jumping) {
      AABB startBounds = path.getFirst();
      if (jumping && path.get(1).minY - startBounds.minY < this.getJumpStrength() - 1.0E-5) {
         return false;
      } else {
         for (int tick = 1; tick < path.size(); tick++) {
            AABB bounds = path.get(tick);
            if (!MC.level.noCollision(MC.player, bounds.deflate(1.0E-5))) {
               return false;
            }

            if (MC.player.onGround() && bounds.minY < path.getFirst().minY - 0.5) {
               return false;
            }

            if (MC.player.onGround()
               && (!jumping || bounds.minY <= startBounds.minY + 0.01)
               && !MC.level.noCollision(MC.player, startBounds.move(0.0, -0.01, 0.0))
               && MC.level.noCollision(MC.player, bounds.move(0.0, -0.6, 0.0))) {
               return false;
            }
         }

         return !jumping || !MC.level.noCollision(MC.player, path.getLast().move(0.0, -0.05, 0.0));
      }
   }

   public AutoDodgeModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.dodgeTargetsSetting = new MultiToggleSetting(
         DODGE_TARGETS_LABEL, new SettingOption(ARROWS_OPTION, true), new SettingOption(HARMFUL_POTIONS_OPTION, true), new SettingOption(TRIDENTS_OPTION, true)
      );
      this.movementInputListener = event -> this.onMovementInput(event.getInput());
      this.pathSelector = new DodgePathSelector();
      this.addSettings(new Setting[]{this.dodgeTargetsSetting});
   }

   private DodgePathSelector.Candidate createCandidate(float forward, float strafe, boolean jump, MovementInputEvent input, int tickCount) {
      boolean jumping = jump && MC.player.onGround() && MC.player.noJumpDelay == 0;
      int horizonTicks = jumping
         ? Math.max(tickCount, Math.min(80, (int)Math.ceil(2.0 * this.getJumpStrength() / Math.max(0.01, MC.player.getGravity())) + 8))
         : tickCount;
      List<AABB> path = this.predictPlayerPath(forward, strafe, jump, input, horizonTicks);
      Vec3 direction = ProjectileThreatGeometry.inputDirection(MC.player.getYRot(), forward, strafe);
      return new DodgePathSelector.Candidate(forward, strafe, jump, direction, path, this.isSafePlayerPath(path, jumping));
   }

   private List<AABB> predictPlayerPath(float forward, float strafe, boolean jump, MovementInputEvent input, int tickCount) {
      ArrayList path = new ArrayList(tickCount + 1);
      AABB bounds = MC.player.getBoundingBox();
      Vec3 velocity = MC.player.getDeltaMovement();
      Vec3 inputDirection = ProjectileThreatGeometry.inputDirection(MC.player.getYRot(), forward, strafe);
      double inputSpeedScale = !input.isSneaking() && !MC.player.isMovingSlowly() ? 1.0 : MC.player.getAttributeValue(Attributes.SNEAKING_SPEED);
      if (MC.player.isUsingItem()) {
         inputSpeedScale *= 0.2;
      }

      double inputLength = Math.hypot((double)forward, (double)strafe);
      double diagonalScale = inputLength / Math.max(1.0E-6, (double)Math.max(Math.abs(forward), Math.abs(strafe)));
      inputDirection = inputDirection.scale(Math.min(1.0, inputSpeedScale * 0.98 * diagonalScale));
      double frictionModifier = MC.player.getAttributeValue(Attributes.FRICTION_MODIFIER);
      double airDragModifier = MC.player.getAttributeValue(Attributes.AIR_DRAG_MODIFIER);
      double horizontalDrag = Math.clamp(1.0 - 0.09 * airDragModifier, 0.0, 1.0);
      double verticalDrag = Math.clamp(1.0 - 0.02 * airDragModifier, 0.0, 1.0);
      MobEffectInstance levitation = MC.player.getEffect(MobEffects.LEVITATION);
      boolean grounded = MC.player.onGround();
      path.add(bounds);

      for (int tick = 0; tick < tickCount; tick++) {
         BlockPos supportPosition = BlockPos.containing(bounds.getCenter().x, bounds.minY - 0.500001, bounds.getCenter().z);
         double blockFriction = grounded
            ? Math.clamp(1.0 - (double)(1.0F - MC.level.getBlockState(supportPosition).getBlock().getFriction()) * frictionModifier, 0.0, 1.0)
            : 1.0;
         double combinedFriction = blockFriction * horizontalDrag;
         double acceleration = grounded
            ? (double)MC.player.getSpeed() * (blockFriction > 0.6 ? 0.216 / (blockFriction * blockFriction * blockFriction) : 1.0)
            : (MC.player.isSprinting() ? 0.026 : 0.02);
         velocity = new Vec3(
            Math.abs(velocity.x) < 0.003 ? 0.0 : velocity.x, Math.abs(velocity.y) < 0.003 ? 0.0 : velocity.y, Math.abs(velocity.z) < 0.003 ? 0.0 : velocity.z
         );
         velocity = velocity.add(inputDirection.scale(acceleration));
         if (tick == 0 && jump && grounded && MC.player.noJumpDelay == 0) {
            velocity = new Vec3(velocity.x, Math.max(velocity.y, this.getJumpStrength()), velocity.z);
            if (MC.player.isSprinting()) {
               velocity = velocity.add(ProjectileThreatGeometry.inputDirection(MC.player.getYRot(), 1.0F, 0.0F).scale(0.2));
            }
         }

         Vec3 movement = Entity.collideBoundingBox(MC.player, velocity, bounds, MC.level, List.of());
         bounds = bounds.move(movement);
         path.add(bounds);
         grounded = velocity.y < 0.0 && Math.abs(movement.y - velocity.y) > 1.0E-7
            || velocity.y <= 0.0 && !MC.level.noCollision(MC.player, bounds.move(0.0, -0.01, 0.0));
         double verticalVelocity = Math.abs(movement.y - velocity.y) > 1.0E-7 ? 0.0 : velocity.y;
         if (levitation != null) {
            verticalVelocity += (0.05 * (double)(levitation.getAmplifier() + 1) - verticalVelocity) * 0.2;
         } else {
            double gravity = MC.player.getGravity();
            if (verticalVelocity <= 0.0 && MC.player.hasEffect(MobEffects.SLOW_FALLING)) {
               gravity = Math.min(gravity, 0.01);
            }

            verticalVelocity -= gravity;
         }

         BlockPos feetPosition = BlockPos.containing(bounds.getCenter().x, bounds.minY, bounds.getCenter().z);
         double blockSpeedFactor = (double)MC.level.getBlockState(feetPosition).getBlock().getSpeedFactor();
         if (blockSpeedFactor == 1.0) {
            BlockPos speedSupportPosition = BlockPos.containing(bounds.getCenter().x, bounds.minY - 0.500001, bounds.getCenter().z);
            blockSpeedFactor = (double)MC.level.getBlockState(speedSupportPosition).getBlock().getSpeedFactor();
         }

         velocity = new Vec3(
            Math.abs(movement.x - velocity.x) > 1.0E-7 ? 0.0 : velocity.x * blockSpeedFactor * combinedFriction,
            verticalVelocity * verticalDrag,
            Math.abs(movement.z - velocity.z) > 1.0E-7 ? 0.0 : velocity.z * blockSpeedFactor * combinedFriction
         );
      }

      return path;
   }

   @Override
   public void onEnable() {
      this.pathSelector.reset();
      this.lastWorld = null;
   }

   @Override
   public void onDisable() {
      this.pathSelector.reset();
      this.lastWorld = null;
   }

   private double getJumpStrength() {
      double jumpFactor = (double)MC.level.getBlockState(MC.player.blockPosition()).getBlock().getJumpFactor();
      if (jumpFactor == 1.0) {
         BlockPos supportPosition = BlockPos.containing(MC.player.getX(), MC.player.getY() - 0.500001, MC.player.getZ());
         jumpFactor = (double)MC.level.getBlockState(supportPosition).getBlock().getJumpFactor();
      }

      return MC.player.getAttributeValue(Attributes.JUMP_STRENGTH) * jumpFactor + (double)MC.player.getJumpBoostPower();
   }

   private ProjectileThreatGeometry.Flight predictProjectile(
      Entity entity, Vec3 position, Vec3 velocity, boolean splash, boolean trident, double gravity, int tickCount
   ) {
      ArrayList steps = new ArrayList();
      Entity owner = entity instanceof Projectile projectile ? projectile.getOwner() : entity;

      for (int tick = 0; tick < tickCount; tick++) {
         boolean inWater = MC.level.getFluidState(BlockPos.containing(position)).is(FluidTags.WATER);
         double drag = inWater ? (splash ? 0.8 : (trident ? 0.99 : 0.6)) : 0.99;
         if (splash) {
            velocity = velocity.add(0.0, -gravity, 0.0).scale(drag);
         }

         Vec3 nextPosition = position.add(velocity);
         BlockHitResult blockHit = MC.level.clip(new ClipContext(position, nextPosition, Block.COLLIDER, Fluid.NONE, entity));
         boolean impact = blockHit.getType() != Type.MISS;
         if (impact) {
            nextPosition = blockHit.getLocation();
         }

         AABB sweptBounds = new AABB(position, nextPosition).inflate(1.0);

         for (Entity target : MC.level
            .getEntities(
               entity,
               sweptBounds,
               candidate -> candidate != MC.player
                     && candidate.isAlive()
                     && candidate.isPickable()
                     && !candidate.isSpectator()
                     && !(candidate instanceof Projectile)
            )) {
            if (target != owner || !target.getBoundingBox().inflate(0.3).contains(position)) {
               AABB targetBounds = target.getBoundingBox().inflate(0.3);
               Optional<Vec3> intersection = targetBounds.clip(position, nextPosition);
               Vec3 entityHit = targetBounds.contains(position) ? position : intersection.orElse(null);
               if (entityHit != null && entityHit.distanceToSqr(position) <= nextPosition.distanceToSqr(position)) {
                  nextPosition = entityHit;
                  impact = true;
               }
            }
         }

         double fraction = velocity.lengthSqr() < 1.0E-9 ? 0.0 : Math.min(1.0, position.distanceTo(nextPosition) / velocity.length());
         steps.add(new ProjectileThreatGeometry.Step(position, nextPosition, fraction, impact));
         if (impact) {
            break;
         }

         position = nextPosition;
         if (!splash) {
            velocity = velocity.scale(drag).add(0.0, -gravity, 0.0);
         }
      }

      return new ProjectileThreatGeometry.Flight(steps, splash, 0.3);
   }
}
