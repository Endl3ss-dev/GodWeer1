package sg.ec.render;

import java.util.Map;
import net.minecraft.SharedConstants;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Uses cached Minecraft 26.2 shapes and block registries; never launches a client/server or creates a world. */
public final class AuraCollisionShapeHarness {
   private static int checks;

   public static void main(String[] args) {
      VoxelShape block = Shapes.block();
      VoxelShape slab = Shapes.box(0, 0, 0, 1, 0.5, 1);
      VoxelShape topSlab = Shapes.box(0, 0.5, 0, 1, 1, 1);
      VoxelShape stair = Shapes.or(slab, Shapes.box(0.5, 0.5, 0, 1, 1, 1));
      Map<Integer, VoxelShape> floor = Map.of(63, block);
      for (double height : new double[]{64.0, 64.5, 65.25, 64.75, 64.0}) {
         near(surface(floor, 0.25, height, 0.75), 64, "jump and land over block");
      }
      near(surface(Map.of(63, slab), 0.25, 63.5, 0.75), 63.5, "standing on lower slab");
      near(surface(Map.of(63, slab), 0.25, 65, 0.75), 63.5, "jump over lower slab");
      near(surface(Map.of(63, topSlab), 0.25, 65, 0.75), 64, "upper slab");
      near(surface(Map.of(63, stair), 0.25, 65, 0.75), 63.5, "low stair side, asymmetric XZ");
      near(surface(Map.of(63, stair), 0.75, 65, 0.25), 64, "high stair side, asymmetric XZ");
      near(surface(Map.of(63, stair), 1.25, 65, 0.25), Double.NaN, "off ledge");
      near(surface(Map.of(), 0.25, 65, 0.75), Double.NaN, "void");
      near(surface(Map.of(63, Shapes.box(0.375, 0, 0.375, 0.625, 1.5, 0.625)), 0.5, 65, 0.5), 64.5, "tall fence collision");
      near(surface(Map.of(63, Shapes.box(0, 0, 0, 1, 0.125, 1)), 0.25, 65, 0.75), 63.125, "thin collision top");

      SharedConstants.tryDetectVersion();
      Bootstrap.bootStrap();
      BlockState stone = Blocks.STONE.defaultBlockState();
      for (int layers = 1; layers <= 8; layers++) {
         BlockState snow = Blocks.SNOW.defaultBlockState().setValue(SnowLayerBlock.LAYERS, layers);
         double collisionY = 64 + (layers - 1) / 8.0;
         double visibleY = 64 + layers / 8.0;
         near(outlineTop(snow, BlockPos.ZERO, 0.25, 0.75), layers / 8.0, "26.2 snow outline");
         near(collisionTop(snow, BlockPos.ZERO, 0.25, 0.75),
            layers == 1 ? Double.NEGATIVE_INFINITY : (layers - 1) / 8.0, "26.2 snow collision");
         for (double feetY : new double[]{collisionY, collisionY + 0.5, collisionY + 1.25, collisionY}) {
            near(visibleSurface(Map.of(63, stone, 64, snow), 0.25, feetY, 0.75), visibleY, "real snow surface through jump/landing");
         }
      }
      for (Block carpet : Blocks.CARPET.asList()) {
         BlockState state = carpet.defaultBlockState();
         near(visibleSurface(Map.of(63, stone, 64, state), 0.25, 64.0625, 0.75), 64.0625, "real carpet surface");
         near(visibleSurface(Map.of(63, stone, 64, state), 0.25, 65.25, 0.75), 64.0625, "jump over carpet");
      }
      for (Block covering : new Block[]{Blocks.MOSS_CARPET, Blocks.PALE_MOSS_CARPET}) {
         near(visibleSurface(Map.of(63, stone, 64, covering.defaultBlockState()), 0.25, 64.0625, 0.75), 64.0625, "moss carpet surface");
      }
      for (Block plant : new Block[]{Blocks.SHORT_GRASS, Blocks.DANDELION, Blocks.PINK_PETALS, Blocks.OAK_SAPLING}) {
         near(visibleSurface(Map.of(63, stone, 64, plant.defaultBlockState()), 0.25, 64, 0.75), 64, "plants never lift the aura onto selection boxes");
      }
      near(visibleSurface(Map.of(63, stone, 64, Blocks.OAK_TRAPDOOR.defaultBlockState()), 0.25, 64.1875, 0.75),
         64.1875, "closed trapdoor surface");
      near(visibleSurface(Map.of(63, stone, 64, stone), 0.25, 64.9, 0.75), 64, "solid block above feet is not a snow covering");
      near(visibleSurface(Map.of(63, stone, 65, stone), 0.25, 64, 0.75), 64, "ceiling does not lift aura");
      near(visibleSurface(Map.of(), 0.25, 64, 0.75), Double.NaN, "real empty column");
      Bootstrap.STDOUT.println("PASS AuraCollisionShape: " + checks
         + " checks against Minecraft 26.2; real snow 1-8, 16 carpets, moss carpets, plants, trapdoor, ceilings; slabs/stairs/fence/ledge/void");
   }

   private static double surface(Map<Integer, VoxelShape> blocks, double x, double feetY, double z) {
      return AuraSurface.findY(feetY, -64, 319, y -> y + blocks.getOrDefault(y, Shapes.empty()).max(Direction.Axis.Y, z, x));
   }

   private static double visibleSurface(Map<Integer, BlockState> blocks, double x, double feetY, double z) {
      BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
      BlockState air = Blocks.AIR.defaultBlockState();
      return AuraSurface.findY(feetY, -64, 319, y -> {
         pos.set(0, y, 0);
         return y + collisionTop(blocks.getOrDefault(y, air), pos, x, z);
      }, y -> {
         pos.set(0, y, 0);
         BlockState state = blocks.getOrDefault(y, air);
         return state.canOcclude() ? y + outlineTop(state, pos, x, z) : Double.NaN;
      });
   }

   private static double collisionTop(BlockState state, BlockPos pos, double x, double z) {
      return state.getCollisionShape(EmptyBlockGetter.INSTANCE, pos, CollisionContext.empty()).max(Direction.Axis.Y, z, x);
   }

   private static double outlineTop(BlockState state, BlockPos pos, double x, double z) {
      return state.getShape(EmptyBlockGetter.INSTANCE, pos, CollisionContext.empty()).max(Direction.Axis.Y, z, x);
   }

   private static void near(double actual, double expected, String label) {
      checks++;
      if (Double.isNaN(expected) ? !Double.isNaN(actual)
         : actual != expected && (!Double.isFinite(actual) || Math.abs(actual - expected) > 1.0E-9)) {
         throw new AssertionError(label + ": " + actual + " != " + expected);
      }
   }
}
