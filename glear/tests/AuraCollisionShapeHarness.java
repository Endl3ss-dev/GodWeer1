package sg.ec.render;

import java.util.Map;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Uses cached Minecraft 26.2 classes, without bootstrapping or launching the game. */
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
      System.out.println("PASS AuraCollisionShape: " + checks + " checks against Minecraft VoxelShape; block/slabs/stairs/fence/thin/ledge/void");
   }

   private static double surface(Map<Integer, VoxelShape> blocks, double x, double feetY, double z) {
      return AuraSurface.findY(feetY, -64, 319, y -> y + blocks.getOrDefault(y, Shapes.empty()).max(Direction.Axis.Y, z, x));
   }

   private static void near(double actual, double expected, String label) {
      checks++;
      if (Double.isNaN(expected) ? !Double.isNaN(actual) : !Double.isFinite(actual) || Math.abs(actual - expected) > 1.0E-9) {
         throw new AssertionError(label + ": " + actual + " != " + expected);
      }
   }
}
