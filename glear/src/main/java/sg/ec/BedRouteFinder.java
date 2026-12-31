package sg.ec;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.Arrays;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

/**
 * Weighted A* over player-sized cells, spread across ticks by {@link #advance(int)}.
 * The goal is any standing cell from which the target block is within reach, or the cell on top of it.
 */
public final class BedRouteFinder implements MinecraftAccess {
   public static final double HALF_WIDTH = 0.3;
   public static final double HEIGHT = 1.8;
   private static final double STANDING_EYE_HEIGHT = 1.62;
   private static final double SUPPORT_DEPTH = 0.1;
   private static final int MAX_NODES = 30000;
   private static final int INITIAL_CAPACITY = 1024;
   private static final float HEURISTIC_WEIGHT = 1.5F;
   private static final int[] STEP_X = {1, -1, 0, 0, 0, 0};
   private static final int[] STEP_Y = {0, 0, 0, 0, 1, -1};
   private static final int[] STEP_Z = {0, 0, 1, -1, 0, 0};
   private final LongOpenHashSet visited = new LongOpenHashSet();
   private final LongOpenHashSet goals = new LongOpenHashSet();
   private final BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
   private int[] nodeX = new int[INITIAL_CAPACITY];
   private int[] nodeY = new int[INITIAL_CAPACITY];
   private int[] nodeZ = new int[INITIAL_CAPACITY];
   private int[] nodeCost = new int[INITIAL_CAPACITY];
   private int[] nodeParent = new int[INITIAL_CAPACITY];
   private float[] nodePriority = new float[INITIAL_CAPACITY];
   private boolean[] nodeOpenAir = new boolean[INITIAL_CAPACITY];
   private int[] heap = new int[INITIAL_CAPACITY];
   private int nodeCount;
   private int heapSize;
   private int targetX;
   private int targetY;
   private int targetZ;
   private int[] route = new int[0];
   private int routeLength;

   public enum Result {
      SEARCHING,
      FOUND,
      FAILED
   }

   /** @return false when the search cannot start: no standing cell near the block or the player is walled in. */
   public boolean begin(BlockPos block, double reach) {
      this.reset(block);
      this.collectGoals(reach);
      return this.start();
   }

   /** The cell of the block itself is used when it has no collision, like grass or a flower. */
   public boolean beginOnTop(BlockPos block) {
      this.reset(block);

      for (int y = this.targetY + 1; y >= this.targetY && this.goals.isEmpty(); y--) {
         if (this.isStandable(this.targetX, y, this.targetZ)) {
            this.goals.add(BlockPos.asLong(this.targetX, y, this.targetZ));
         }
      }

      return this.start();
   }

   private void reset(BlockPos block) {
      this.visited.clear();
      this.goals.clear();
      this.nodeCount = 0;
      this.heapSize = 0;
      this.routeLength = 0;
      this.targetX = block.getX();
      this.targetY = block.getY();
      this.targetZ = block.getZ();
   }

   private boolean start() {
      if (this.goals.isEmpty()) {
         return false;
      }

      int startX = floor(MC.player.getX());
      int startY = floor(MC.player.getY());
      int startZ = floor(MC.player.getZ());
      AABB playerBox = boxAt(MC.player.getX(), MC.player.getY(), MC.player.getZ());

      for (int offset = 0; offset <= 1; offset++) {
         AABB cellBox = boxAt(startX + 0.5, startY + offset, startZ + 0.5);
         if (MC.level.noCollision(MC.player, playerBox.minmax(cellBox))) {
            this.visited.add(BlockPos.asLong(startX, startY + offset, startZ));
            this.push(startX, startY + offset, startZ, 0, -1, false);
            return true;
         }
      }

      return false;
   }

   public Result advance(int expansions) {
      for (int expansion = 0; expansion < expansions; expansion++) {
         if (this.heapSize == 0) {
            return Result.FAILED;
         }

         int node = this.pop();
         if (this.goals.contains(BlockPos.asLong(this.nodeX[node], this.nodeY[node], this.nodeZ[node]))) {
            this.buildRoute(node);
            return Result.FOUND;
         }

         for (int direction = 0; direction < 6; direction++) {
            this.visit(node, direction);
         }

         if (this.nodeCount >= MAX_NODES) {
            return Result.FAILED;
         }
      }

      return Result.SEARCHING;
   }

   public int getRouteLength() {
      return this.routeLength;
   }

   public double getRouteX(int index) {
      return this.nodeX[this.route[index]] + 0.5;
   }

   public double getRouteY(int index) {
      return this.nodeY[this.route[index]];
   }

   public double getRouteZ(int index) {
      return this.nodeZ[this.route[index]] + 0.5;
   }

   public static AABB boxAt(double x, double y, double z) {
      return new AABB(x - HALF_WIDTH, y, z - HALF_WIDTH, x + HALF_WIDTH, y + HEIGHT, z + HALF_WIDTH);
   }

   public static boolean isWithinReach(double eyeX, double eyeY, double eyeZ, int blockX, int blockY, int blockZ, double reach) {
      double dx = eyeX - Math.clamp(eyeX, (double)blockX, blockX + 1.0);
      double dy = eyeY - Math.clamp(eyeY, (double)blockY, blockY + 1.0);
      double dz = eyeZ - Math.clamp(eyeZ, (double)blockZ, blockZ + 1.0);
      return dx * dx + dy * dy + dz * dz <= reach * reach;
   }

   private void collectGoals(double reach) {
      int radius = (int)Math.ceil(reach) + 1;

      for (int x = this.targetX - radius; x <= this.targetX + radius; x++) {
         for (int z = this.targetZ - radius; z <= this.targetZ + radius; z++) {
            if (MC.level.hasChunk(x >> 4, z >> 4)) {
               for (int y = this.targetY - radius - 1; y <= this.targetY + radius; y++) {
                  if (isWithinReach(x + 0.5, y + STANDING_EYE_HEIGHT, z + 0.5, this.targetX, this.targetY, this.targetZ, reach)
                     && this.isStandable(x, y, z)) {
                     this.goals.add(BlockPos.asLong(x, y, z));
                  }
               }
            }
         }
      }
   }

   private boolean isStandable(int x, int y, int z) {
      if (this.isHazard(x, y - 1, z) || this.isHazard(x, y, z) || this.isHazard(x, y + 1, z)) {
         return false;
      }

      double centerX = x + 0.5;
      double centerZ = z + 0.5;
      AABB support = new AABB(
         centerX - HALF_WIDTH, y - SUPPORT_DEPTH, centerZ - HALF_WIDTH, centerX + HALF_WIDTH, (double)y, centerZ + HALF_WIDTH
      );
      return !MC.level.noCollision(MC.player, support) && MC.level.noCollision(MC.player, boxAt(centerX, y, centerZ));
   }

   private void visit(int parent, int direction) {
      int x = this.nodeX[parent] + STEP_X[direction];
      int y = this.nodeY[parent] + STEP_Y[direction];
      int z = this.nodeZ[parent] + STEP_Z[direction];
      long key = BlockPos.asLong(x, y, z);
      if (this.visited.contains(key) || y < MC.level.getMinY() || y > MC.level.getMaxY() || !MC.level.hasChunk(x >> 4, z >> 4)) {
         return;
      }

      if (this.isHazard(x, y, z) || this.isHazard(x, y + 1, z)) {
         this.visited.add(key);
         return;
      }

      boolean openAir = this.isAir(x, y - 1, z) && this.isAir(x, y, z) && this.isAir(x, y + 1, z);
      if (!openAir || !this.nodeOpenAir[parent]) {
         // The whole sweep is tested, so thin shapes on a cell border (doors, panes) are not skipped.
         AABB sweep = boxAt(this.nodeX[parent] + 0.5, this.nodeY[parent], this.nodeZ[parent] + 0.5).minmax(boxAt(x + 0.5, y, z + 0.5));
         if (!MC.level.noCollision(MC.player, sweep)) {
            return;
         }
      }

      this.visited.add(key);
      this.push(x, y, z, this.nodeCost[parent] + 1, parent, openAir);
   }

   private boolean isAir(int x, int y, int z) {
      return MC.level.getBlockState(this.cursor.set(x, y, z)).isAir();
   }

   private boolean isHazard(int x, int y, int z) {
      BlockState state = MC.level.getBlockState(this.cursor.set(x, y, z));
      return !state.isAir()
         && (!state.getFluidState().isEmpty()
            || state.is(Blocks.COBWEB)
            || state.is(Blocks.SWEET_BERRY_BUSH)
            || state.is(Blocks.POWDER_SNOW)
            || state.is(Blocks.FIRE)
            || state.is(Blocks.SOUL_FIRE));
   }

   private void buildRoute(int goal) {
      int length = 0;

      for (int node = goal; node != -1; node = this.nodeParent[node]) {
         length++;
      }

      if (this.route.length < length) {
         this.route = new int[length];
      }

      this.routeLength = length;

      for (int node = goal; node != -1; node = this.nodeParent[node]) {
         this.route[--length] = node;
      }
   }

   private void push(int x, int y, int z, int cost, int parent, boolean openAir) {
      if (this.nodeCount == this.nodeX.length) {
         int capacity = this.nodeCount * 2;
         this.nodeX = Arrays.copyOf(this.nodeX, capacity);
         this.nodeY = Arrays.copyOf(this.nodeY, capacity);
         this.nodeZ = Arrays.copyOf(this.nodeZ, capacity);
         this.nodeCost = Arrays.copyOf(this.nodeCost, capacity);
         this.nodeParent = Arrays.copyOf(this.nodeParent, capacity);
         this.nodePriority = Arrays.copyOf(this.nodePriority, capacity);
         this.nodeOpenAir = Arrays.copyOf(this.nodeOpenAir, capacity);
         this.heap = Arrays.copyOf(this.heap, capacity);
      }

      int node = this.nodeCount++;
      int distance = Math.abs(x - this.targetX) + Math.abs(y - this.targetY) + Math.abs(z - this.targetZ);
      this.nodeX[node] = x;
      this.nodeY[node] = y;
      this.nodeZ[node] = z;
      this.nodeCost[node] = cost;
      this.nodeParent[node] = parent;
      this.nodePriority[node] = cost + distance * HEURISTIC_WEIGHT;
      this.nodeOpenAir[node] = openAir;
      int slot = this.heapSize++;

      while (slot > 0) {
         int parentSlot = slot - 1 >> 1;
         if (this.nodePriority[this.heap[parentSlot]] <= this.nodePriority[node]) {
            break;
         }

         this.heap[slot] = this.heap[parentSlot];
         slot = parentSlot;
      }

      this.heap[slot] = node;
   }

   private int pop() {
      int result = this.heap[0];
      int moved = this.heap[--this.heapSize];
      int slot = 0;

      while (slot * 2 + 1 < this.heapSize) {
         int child = slot * 2 + 1;
         if (child + 1 < this.heapSize && this.nodePriority[this.heap[child + 1]] < this.nodePriority[this.heap[child]]) {
            child++;
         }

         if (this.nodePriority[this.heap[child]] >= this.nodePriority[moved]) {
            break;
         }

         this.heap[slot] = this.heap[child];
         slot = child;
      }

      this.heap[slot] = moved;
      return result;
   }

   private static int floor(double value) {
      return (int)Math.floor(value);
   }
}
