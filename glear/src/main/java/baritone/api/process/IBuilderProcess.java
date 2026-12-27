package baritone.api.process;

import baritone.api.schematic.ISchematic;
import java.io.File;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.block.state.BlockState;

public interface IBuilderProcess extends IBaritoneProcess {
   boolean build(String var1, File var2, Vec3i var3);

   void pause();

   void resume();

   List<BlockState> getApproxPlaceable();

   boolean isPaused();

   Optional<Integer> getMaxLayer();

   void clearArea(BlockPos var1, BlockPos var2);

   Optional<Integer> getMinLayer();

   void build(String var1, ISchematic var2, Vec3i var3);

   void buildOpenSchematic();

   @Deprecated
   default boolean build(String var1, BlockPos var2) {
      File var3 = new File(new File(Minecraft.getInstance().gameDirectory, "schematics"), var1);
      return this.build(var1, var3, var2);
   }

   void buildOpenLitematic(int var1);
}
