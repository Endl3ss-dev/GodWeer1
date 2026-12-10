package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import sg.ec.BotWorldContexts;
import sg.ec.DimasikClient;
import sg.ec.misc.SlabBreakerModule;

/**
 * Убирает клиентский откат игрока назад при подтверждении установки блока.
 *
 * <p>Телепорт находится в {@code ClientLevel.syncBlockState(pos, state, playerPos)}:
 *
 * <pre>
 * if (player.level() == this &amp;&amp; player.isColliding(pos, state)) {
 *    player.absMoveTo(playerPos.x, playerPos.y, playerPos.z);
 * }
 * </pre>
 *
 * <p>Ветку вызывает {@code BlockStatePredictionHandler.endPredictionsUpTo} на ack от сервера. Если сервер
 * установку не принял (приват, {@code can_place_on}), в ack приходит воздух, клиент возвращает воздух, а
 * игрок к этому моменту уже стоит на предсказанном блоке — пересечение находится, и его переносит назад
 * на позицию из момента предсказания. Отсюда «прыгнул на поставленный блок через полублок и меня
 * отбросило обратно».
 *
 * <p>Перехватывается только сам {@code absMoveTo}: блок откатывается как обычно, отменяется лишь
 * телепорт. Поэтому игрок остаётся там, куда дошёл, а несовпадение клиентского и серверного мира
 * остаётся видимым — модуль не прячет его.
 *
 * <p>Хук намеренно не перехватывает {@code syncBlockState} целиком: откат состояния блока должен
 * продолжать работать, иначе клиент показывал бы блок, которого на сервере нет.
 *
 * <p>Управляется настройкой модуля {@code SlabBreaker}, потому что сценарий ровно один и тот же: игрок
 * стоит в клетке с двумя полублоками, ломает верхний, сервер возвращает блок, и его переносит назад.
 */
@Mixin({ClientLevel.class})
public class SlabBreakerRollbackMixin {
   @WrapOperation(
      method = {"syncBlockState"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/Player;absMoveTo(DDD)V"
      ),
      require = 0
   )
   private void dimasik$skipPredictionRollback(Player player, double x, double y, double z, Operation<Void> original) {
      if (BotWorldContexts.isBackgroundContext()) {
         original.call(player, x, y, z);
         return;
      }

      DimasikClient client = DimasikClient.getInstance();
      if (client == null || client.getManagers() == null || client.getManagers().getModules() == null) {
         original.call(player, x, y, z);
         return;
      }

      SlabBreakerModule slabBreaker = client.getManagers().getModules().getSlabBreaker();
      if (slabBreaker == null || !slabBreaker.shouldCancelRollback()) {
         original.call(player, x, y, z);
      }
   }
}
