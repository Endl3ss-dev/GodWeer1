package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import sg.ec.BotWorldContexts;
import sg.ec.DimasikClient;
import sg.ec.misc.SlabBreakerModule;

/**
 * Снимает клиентскую блокировку разрушения для верхней половины дубовых полублоков.
 *
 * <p>Проверка стоит в начале {@code MultiPlayerGameMode.startDestroyBlock}:
 * {@code player.blockActionRestricted(level, position, gameMode)}. Тот читает
 * {@code GameType.isBlockPlacingRestricted()} (истина для «приключения» и наблюдателя) и
 * {@code Player.mayBuild()}. Когда проверка говорит «ограничено», метод выходит, не отправив
 * {@code ServerboundPlayerActionPacket}, — сервер о попытке даже не узнаёт.
 *
 * <p>Перехватывается именно проверка, а не результат метода: возврат {@code false} означает «не
 * ограничено», и дальше разрушение идёт штатным путём — со своим {@code sequence}, клиентским
 * предсказанием и обычным пакетом. Ничего не подделывается, поэтому решение остаётся за сервером.
 *
 * <p>Область действия — один блок: {@code Blocks.DARK_OAK_SLAB} в состоянии {@code SlabType.TOP} и
 * только при включённом модуле. Для любого другого блока вызывается ванильный метод, поэтому модуль не
 * превращается в «разрешить ломать всё».
 */
@Mixin({MultiPlayerGameMode.class})
public class SlabBreakerInteractionMixin {
   @WrapOperation(
      method = {"startDestroyBlock"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;blockActionRestricted(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/GameType;)Z"
      ),
      require = 0
   )
   private boolean dimasik$allowSlabBreak(LocalPlayer player, Level level, BlockPos position, GameType mode, Operation<Boolean> original) {
      SlabBreakerModule module = this.dimasik$module();
      if (module != null
         && module.isActiveInCurrentMode()
         && module.isAllowedBlock(position)
         && !original.call(player, level, position, mode)) {
         return false;
      }

      return original.call(player, level, position, mode);
   }

   private SlabBreakerModule dimasik$module() {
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
