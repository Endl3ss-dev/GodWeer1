package sg.ec.compat;
// 1.21.4 не имеет CopperChestBlock (добавлен позже); заглушка сохраняет компиляцию ссылок.
public class CopperChestBlock extends net.minecraft.world.level.block.Block {
   public CopperChestBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(properties);
   }
}
