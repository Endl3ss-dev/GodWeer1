package baritone.utils.schematic.schematica;

import baritone.api.schematic.IStaticSchematic;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public final class SchematicAdapter implements IStaticSchematic {
   private final SchematicaHelper.Bindings bindings;
   private final Object world;

   SchematicAdapter(SchematicaHelper.Bindings bindings, Object world) {
      this.bindings = bindings;
      this.world = world;
   }

   @Override
   public BlockState getDirect(int x, int y, int z) {
      return (BlockState)SchematicaHelper.Bindings.invoke(this.bindings.blockState, this.bindings.schematic(this.world), new BlockPos(x, y, z));
   }

   @Override
   public int heightY() {
      return (Integer)SchematicaHelper.Bindings.invoke(this.bindings.height, this.bindings.schematic(this.world));
   }

   @Override
   public int lengthZ() {
      return (Integer)SchematicaHelper.Bindings.invoke(this.bindings.length, this.bindings.schematic(this.world));
   }

   @Override
   public BlockState desiredState(int x, int y, int z, BlockState current, List<BlockState> available) {
      return this.getDirect(x, y, z);
   }

   @Override
   public int widthX() {
      return (Integer)SchematicaHelper.Bindings.invoke(this.bindings.width, this.bindings.schematic(this.world));
   }
}
