package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.PriorityQueue;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Plane;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
public final class BotPathInput extends ClientInput {
   private final BotClientWorld world;
   private final ArrayDeque<BlockPos> path = new ArrayDeque<>();
   private Vec3 target;
   private boolean following;
   private int pathTicks;
   private int failedPaths;
   private int jumpTicks;
   private double arrivalRadius = 1.1;
   private boolean fishing;
   private static final double INITIAL_ARRIVAL_RADIUS = 1.1;
   private static final double DEFAULT_ARRIVAL_RADIUS = 1.1;
   private static final double FISHING_ARRIVAL_RADIUS = 0.06;
   private static final double TARGET_CHANGE_EPSILON_SQUARED = 0.01;
   private static final double MIN_ARRIVAL_RADIUS = 0.15;
   private static final String FOLLOW_STATUS = new String("следует за тобой");
   private static final String TARGET_STATUS = new String("идёт к точке");
   private static final String IDLE_STATUS = new String("ожидает");
   private static final String DIMENSION_CHANGED_MESSAGE = new String("Следование остановлено: игрок в другом измерении.");
   private static final double FOLLOW_DISTANCE = 2.5;
   private static final String ARRIVED_MESSAGE = new String("Пришёл к точке.");
   private static final String NO_PATH_MESSAGE = new String("Путь не найден в загруженных чанках. Подведи бота ближе вручную.");
   private static final double PATH_NODE_RADIUS = 0.5;
   private static final double FISHING_HORIZONTAL_THRESHOLD_SQUARED = 0.25;
   private static final double AUTO_JUMP_HEIGHT = 0.6;
   private static final double FISHING_SNEAK_DISTANCE_SQUARED = 2.25;
   private static final double MAX_SEARCH_DISTANCE_SQUARED = 2304.0;
   private static final double STEP_COST = 0.4;
   private static final double BODY_MIN_X_OFFSET = 0.3;
   private static final double BODY_MIN_Z_OFFSET = 0.3;
   private static final double BODY_MAX_X_OFFSET = 0.3;
   private static final double BODY_HEIGHT = 1.8;
   private static final double BODY_MAX_Z_OFFSET = 0.3;
   private static final double CLEARANCE_MIN_X = 0.2;
   private static final double CLEARANCE_MIN_Z = 0.2;
   private static final double CLEARANCE_MAX_X = 0.8;
   private static final double CLEARANCE_HEIGHT = 1.8;
   private static final double CLEARANCE_MAX_Z = 0.8;
   private static final double HEURISTIC_Y_WEIGHT = 0.4;

   public void tick() {
      this.keyPresses = Input.EMPTY;
      this.moveVector = Vec2.ZERO;
      if (this.world.isReady()) {
         boolean jump = this.jumpTicks > 0 && this.world.player.onGround();
         if (this.jumpTicks > 0) {
            this.jumpTicks--;
         }

         if (jump) {
            this.jumpTicks = 0;
            this.keyPresses = new Input(false, false, false, false, true, false, false);
         }

         if (this.following) {
            LocalPlayer primaryPlayer = BotWorldContexts.getPrimaryPlayer();
            if (primaryPlayer == null || !this.world.level.dimension().equals(primaryPlayer.level().dimension())) {
               this.stop();
               this.world.session.message(Localization.translate(DIMENSION_CHANGED_MESSAGE));
               return;
            }

            this.target = primaryPlayer.position();
         }

         if (this.target != null) {
            double radius = this.following ? 2.5 : this.arrivalRadius;
            if (SupportSurfaceGeometry.isNear(this.world.player.position(), this.target, radius)) {
               this.path.clear();
               if (!this.following) {
                  this.stop();
                  if (!this.fishing) {
                     this.world.session.message(Localization.translate(ARRIVED_MESSAGE));
                  }
               }
            } else {
               if (++this.pathTicks % 10 == 0 || this.path.isEmpty()) {
                  this.path.clear();
                  this.path
                     .addAll(this.findPath(SupportSurfaceGeometry.supportBlock(this.world.player.position()), SupportSurfaceGeometry.supportBlock(this.target)));
                  if (this.path.isEmpty()) {
                     if (++this.failedPaths >= 20) {
                        this.stop();
                        if (!this.fishing) {
                           this.world.session.message(Localization.translate(NO_PATH_MESSAGE));
                        }
                     }

                     return;
                  }

                  this.failedPaths = 0;
               }

               while (
                  !this.path.isEmpty()
                     && this.standing(this.path.peek()) != null
                     && SupportSurfaceGeometry.isNear(this.world.player.position(), this.standing(this.path.peek()), 0.5)
               ) {
                  this.path.remove();
               }

               Vec3 next = this.path.isEmpty() || this.path.size() == 1 && this.path.peek().equals(SupportSurfaceGeometry.supportBlock(this.target))
                  ? this.target
                  : this.standing(this.path.peek());
               if (next == null) {
                  this.path.clear();
               } else {
                  double dx = next.x - this.world.player.getX();
                  double dz = next.z - this.world.player.getZ();
                  this.world.player.setYRot((float)Math.toDegrees(Math.atan2(-dx, dz)));
                  this.world.player.setXRot(0.0F);
                  boolean fishingAligned = this.fishing && horizontalDistanceSquared(this.world.player.position(), this.target) < 0.25;
                  boolean autoJump = this.world.player.onGround()
                     && !fishingAligned
                     && (next.y > this.world.player.getY() + 0.6 || this.world.player.horizontalCollision);
                  boolean sneak = this.fishing && this.world.player.position().distanceToSqr(this.target) < 2.25;
                  this.keyPresses = new Input(true, false, false, false, autoJump || jump, sneak, false);
                  this.moveVector = new Vec2(0.0F, 1.0F);
               }
            }
         }
      }
   }

   void comeFishing(Vec3 target) {
      this.come(target);
      this.arrivalRadius = 0.06;
      this.fishing = true;
   }

   private static double estimate(BlockPos start, BlockPos goal) {
      return (double)(Math.abs(start.getX() - goal.getX()) + Math.abs(start.getZ() - goal.getZ())) + (double)Math.abs(start.getY() - goal.getY()) * 0.4;
   }

   private Vec3 standing(BlockPos position) {
      return !this.world.level.hasChunkAt(position)
         ? null
         : SupportSurfaceGeometry.projectOnShape(
            Vec3.atBottomCenterOf(position), this.world.level.getBlockState(position.below()).getCollisionShape(this.world.level, position.below())
         );
   }

   BotPathInput(BotClientWorld world) {
      this.world = world;
   }

   private ArrayDeque<BlockPos> findPath(BlockPos start, BlockPos goal) {
      record PathNode(BlockPos pos, double score) {
      }

      PriorityQueue frontier = new PriorityQueue<>(Comparator.comparingDouble(PathNode::score));
      HashMap<BlockPos, BlockPos> cameFrom = new HashMap<>();
      HashMap<BlockPos, Double> costs = new HashMap<>();
      HashSet visited = new HashSet();
      costs.put(start, 0.0);
      frontier.add(new PathNode(start, estimate(start, goal)));
      BlockPos best = start;

      for (int iterations = 0; !frontier.isEmpty() && iterations < 2048; iterations++) {
         BlockPos current = ((PathNode)frontier.remove()).pos();
         if (visited.add(current)) {
            if (estimate(current, goal) < estimate(best, goal)) {
               best = current;
            }

            if (current.equals(goal)) {
               best = current;
               break;
            }

            for (Direction direction : Plane.HORIZONTAL) {
               BlockPos neighbor = current.relative(direction);

               for (int stepY : new int[]{0, 1, -1, -2}) {
                  BlockPos candidate = neighbor.offset(0, stepY, 0);
                  if (!(candidate.distSqr(start) > 2304.0) && this.walkable(candidate) && (stepY <= 0 || this.clear(current.above()))) {
                     double cost = costs.get(current) + 1.0 + (double)Math.abs(stepY) * 0.4;
                     if (cost < costs.getOrDefault(candidate, Double.POSITIVE_INFINITY)) {
                        costs.put(candidate, cost);
                        cameFrom.put(candidate, current);
                        frontier.add(new PathNode(candidate, cost + estimate(candidate, goal)));
                     }
                     break;
                  }
               }
            }
         }
      }

      ArrayDeque result = new ArrayDeque();
      if (start.equals(goal)) {
         result.add(goal);
      }

      while (!best.equals(start) && cameFrom.containsKey(best)) {
         result.addFirst(best);
         best = cameFrom.get(best);
      }

      return result;
   }

   void follow() {
      this.following = true;
      this.target = null;
      this.path.clear();
      this.failedPaths = 0;
      this.fishing = false;
   }

   void stop() {
      this.jumpTicks = 0;
      this.following = false;
      this.target = null;
      this.path.clear();
      this.keyPresses = Input.EMPTY;
      this.moveVector = Vec2.ZERO;
   }

   void requestJump() {
      this.jumpTicks = 10;
   }

   private static double horizontalDistanceSquared(Vec3 first, Vec3 second) {
      return (first.x - second.x) * (first.x - second.x) + (first.z - second.z) * (first.z - second.z);
   }

   private boolean walkable(BlockPos position) {
      Vec3 feet = this.standing(position);
      if (feet != null && this.world.level.getFluidState(position).isEmpty() && this.world.level.getFluidState(BlockPos.containing(feet)).isEmpty()) {
         if (!this.world.level.noCollision(this.world.player, new AABB(feet.x - 0.3, feet.y, feet.z - 0.3, feet.x + 0.3, feet.y + 1.8, feet.z + 0.3))) {
            return false;
         } else {
            BlockState support = this.world.level.getBlockState(position.below());
            return !support.getCollisionShape(this.world.level, position.below()).isEmpty()
               && !support.is(Blocks.MAGMA_BLOCK)
               && !support.is(Blocks.CAMPFIRE)
               && !support.is(Blocks.SOUL_CAMPFIRE)
               && !support.is(Blocks.CACTUS);
         }
      } else {
         return false;
      }
   }

   String status() {
      return this.following
         ? Localization.translate(FOLLOW_STATUS)
         : (this.target != null ? Localization.translate(TARGET_STATUS) : Localization.translate(IDLE_STATUS));
   }

   boolean canReach(BlockPos goal) {
      ArrayDeque result = this.findPath(SupportSurfaceGeometry.supportBlock(this.world.player.position()), goal);
      return !result.isEmpty() && ((BlockPos)result.getLast()).equals(goal);
   }

   boolean active() {
      return this.target != null || this.following;
   }

   void comeWithin(Vec3 target, double radius) {
      if (this.target == null || !(this.target.distanceToSqr(target) < 0.01)) {
         this.come(target);
         this.arrivalRadius = Math.max(0.15, radius);
      }
   }

   void come(Vec3 target) {
      this.target = target;
      this.following = false;
      this.path.clear();
      this.failedPaths = 0;
      this.arrivalRadius = 1.1;
      this.fishing = false;
   }

   private boolean clear(BlockPos position) {
      if (this.world.level.hasChunkAt(position) && this.world.level.getFluidState(position).isEmpty()) {
         BlockState state = this.world.level.getBlockState(position);
         return !state.is(Blocks.FIRE) && !state.is(Blocks.SOUL_FIRE) && !state.is(Blocks.SWEET_BERRY_BUSH)
            ? this.world
               .level
               .noCollision(
                  this.world.player,
                  new AABB(
                     (double)position.getX() + 0.2,
                     (double)position.getY(),
                     (double)position.getZ() + 0.2,
                     (double)position.getX() + 0.8,
                     (double)position.getY() + 1.8,
                     (double)position.getZ() + 0.8
                  )
               )
            : false;
      } else {
         return false;
      }
   }
}
