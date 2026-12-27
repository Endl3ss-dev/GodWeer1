package sg.ec.misc;

import sg.ec.Module;
import sg.ec.ModuleCategory;
import sg.ec.MinecraftAccess;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Applies vanilla Survival-mode mining behavior locally while the player starts or continues
 * breaking a slab in Adventure mode. The surrounding client mode is restored immediately after
 * each vanilla mining call; the server's game mode and permissions are never changed.
 *
 * <p>This lets the normal Survival mining path run on the client, but does not grant server-side
 * permission. An Adventure server can still reject the action unless its own rules allow it.
 */
public final class SlabBreakerModule extends Module {
   private static final String MODULE_NAME = "SlabBreaker";
   private static final String MODULE_DESCRIPTION = "Временно применяет локальную логику Survival при ломании полублоков в Adventure";

   /** Returns true for any slab block, regardless of material or slab half. */
   public boolean isAllowedBlock(BlockPos position) {
      if (MinecraftAccess.MC.level == null || position == null) {
         return false;
      }

      BlockState state = MinecraftAccess.MC.level.getBlockState(position);
      return state.getBlock() instanceof SlabBlock;
   }

   /** The module is deliberately limited to Adventure; Survival/Creative remain vanilla. */
   public boolean isActiveInCurrentMode() {
      return this.isEnabled()
         && MinecraftAccess.MC.gameMode != null
         && MinecraftAccess.MC.gameMode.getPlayerMode() == GameType.ADVENTURE;
   }

   public SlabBreakerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
   }
}
