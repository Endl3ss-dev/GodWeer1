package sg.mx;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import java.util.function.BooleanSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.GameType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import sg.ec.BotWorldContexts;
import sg.ec.DimasikClient;
import sg.ec.misc.SlabBreakerModule;

/**
 * Runs the vanilla start/continue mining methods with a temporary local Survival game mode for
 * slabs only. The mode (including the previous-mode value) is restored in a finally block before
 * control returns to Minecraft's input loop. This changes no server state and bypasses no
 * server-side permission check.
 */
@Mixin({MultiPlayerGameMode.class})
public abstract class SlabBreakerInteractionMixin {
   @WrapMethod(method = {"startDestroyBlock"})
   private boolean dimasik$startSlabBreakingInSurvival(BlockPos position, Direction direction, Operation<Boolean> original) {
      return this.dimasik$withTemporarySurvival(position, () -> original.call(position, direction));
   }

   @WrapMethod(method = {"continueDestroyBlock"})
   private boolean dimasik$continueSlabBreakingInSurvival(BlockPos position, Direction direction, Operation<Boolean> original) {
      return this.dimasik$withTemporarySurvival(position, () -> original.call(position, direction));
   }

   @Unique
   private boolean dimasik$withTemporarySurvival(BlockPos position, BooleanSupplier miningCall) {
      MultiPlayerGameMode gameMode = (MultiPlayerGameMode)(Object)this;
      SlabBreakerModule module = this.dimasik$getModule();
      if (module == null
         || !module.isActiveInCurrentMode()
         || !module.isAllowedBlock(position)
         || Minecraft.getInstance().gameMode != gameMode) {
         return miningCall.getAsBoolean();
      }

      GameType originalMode = gameMode.getPlayerMode();
      GameType previousMode = gameMode.getPreviousPlayerMode();
      if (originalMode != GameType.ADVENTURE) {
         return miningCall.getAsBoolean();
      }

      try {
         gameMode.setLocalMode(GameType.SURVIVAL, previousMode);
         return miningCall.getAsBoolean();
      } finally {
         // Do not overwrite a different mode if Minecraft changed it while processing the call.
         if (gameMode.getPlayerMode() == GameType.SURVIVAL) {
            gameMode.setLocalMode(originalMode, previousMode);
         }
      }
   }

   @Unique
   private SlabBreakerModule dimasik$getModule() {
      if (BotWorldContexts.isBackgroundContext()) {
         return null;
      }

      DimasikClient client = DimasikClient.getInstance();
      if (client == null || client.getManagers() == null || client.getManagers().getModules() == null) {
         return null;
      }

      return client.getManagers().getModules().getSlabBreaker();
   }
}
