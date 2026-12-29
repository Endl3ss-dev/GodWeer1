package sg.ec.compat;
// 1.21.4 не имеет LilyPadBlock; заглушка.
public class LilyPadBlock extends net.minecraft.world.level.block.BushBlock {
   public LilyPadBlock(net.minecraft.world.level.block.state.BlockBehaviour.Properties properties) {
      super(properties);
   }
}
