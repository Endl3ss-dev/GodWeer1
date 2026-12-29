package sg.ec.compat;
// 1.21.4 не имеет VegetationBlock; заглушка.
public class VegetationBlock extends net.minecraft.world.level.block.BushBlock {
   public VegetationBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(properties);
   }
}
