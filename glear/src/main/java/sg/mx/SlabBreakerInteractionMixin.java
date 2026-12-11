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
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import sg.ec.BotWorldContexts;
import sg.ec.DimasikClient;
import sg.ec.misc.SlabBreakerModule;

/**
 * Снимает клиентскую блокировку разрушения для полублоков (SlabBreaker).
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
 * <p>Область действия — любой полублок ({@code SlabBlock}), только при включённом модуле и только в
 * режиме «приключение». Ответ ванильного метода вычисляется всегда: если он уже вернул
 * {@code false} (ломать можно), хук отдаёт это значение как есть. Поэтому модуль не превращается в
 * «разрешить ломать всё», не влияет на креатив и никогда не переключает режим игры.
 *
 * <p>[!/?] Владелец вызова в байткоде может быть как {@code LocalPlayer}, так и {@code Player}
 * (декомпиляторы показывают {@code Player.blockActionRestricted}). При несовпадении дескриптора
 * хук с {@code require = 0} молча не применялся — блок «не ломался». Поэтому стоит двойной хук:
 * оба дескриптора, совпадёт ровно один.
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
      return this.dimasik$resolve(original.call(player, level, position, mode), position);
   }

   @WrapOperation(
      method = {"startDestroyBlock"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/Player;blockActionRestricted(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/GameType;)Z"
      ),
      require = 0
   )
   private boolean dimasik$allowSlabBreakPlayer(Player player, Level level, BlockPos position, GameType mode, Operation<Boolean> original) {
      return this.dimasik$resolve(original.call(player, level, position, mode), position);
   }

   private boolean dimasik$resolve(boolean restricted, BlockPos position) {
      if (!restricted) {
         return false;
      }

      // Снимаем ограничение только тогда, когда блок действительно разрешён модулем.
      // Раньше здесь стояло !original.call(...): в креативе ванильный метод уже возвращал
      // false, условие не срабатывало, и модуль молча ничего не делал — зато любой другой
      // случай «ограничено» превращался в «можно» без проверки режима и материала.
      SlabBreakerModule module = this.dimasik$module();
      if (module != null && module.isActiveInCurrentMode() && module.isAllowedBlock(position)) {
         return false;
      }

      return true;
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
