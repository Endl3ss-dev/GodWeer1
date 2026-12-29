package sg.ec.compat;

/** Порт 1.21.4: заглушка (в 1.21.4 отсутствует). */
public interface BlockTintSource {
   int colorInWorld(net.minecraft.world.level.block.state.BlockState state, net.minecraft.world.level.BlockGetter level, net.minecraft.core.BlockPos pos);
}
