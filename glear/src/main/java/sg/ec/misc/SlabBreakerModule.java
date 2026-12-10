package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.SlabType;

/**
 * SlabBreaker даёт ломать верхнюю половину любых полублоков в режиме «приключение».
 *
 * <p>Почему без модуля нельзя начать. {@code MultiPlayerGameMode.startDestroyBlock} первым делом
 * вызывает {@code LocalPlayer.blockActionRestricted}: тот читает {@code GameType.isBlockPlacingRestricted()}
 * (истина для «приключения» и наблюдателя) и {@code Player.mayBuild()}. При {@code mayBuild = false}
 * возвращается {@code true}, разрушение не начинается, {@code ServerboundPlayerActionPacket} не уходит —
 * далёкий сервер не узнаёт о попытке. Модуль снимает ровно эту проверку для одного вида блока
 * (любой {@code SlabBlock} в состоянии {@code SlabType.TOP}), а не ставит {@code mayBuild} в {@code true}
 * на весь клиент: иначе вместе с полублоком он открыл бы и установку блоков, и ломание чего угодно.
 *
 * <p>Что происходит дальше и откуда «застревание». Начало разрушения уходит на сервер обычным путём.
 * Если сервер считает, что ломать нельзя, {@code ServerPlayerGameMode.handleBlockBreakAction} делает две
 * вещи: пишет в debug-лог {@code "block action restricted"} и отправляет назад
 * {@code ClientboundBlockUpdatePacket} с текущим состоянием блока, чтобы клиент отменил своё
 * предсказание.
 *
 * <p>Именно этот возврат и создаёт ловушку. Клиент применил предсказание и уже убрал полублок, игрок
 * стоит на нижнем полублоке в той же клетке. Пришедший {@code ClientboundBlockUpdatePacket} идёт в
 * {@code ClientLevel.setServerVerifiedBlockState}; если {@code updateKnownServerState} не нашёл записи
 * предсказания, вызывается {@code Level.setBlock}, а не {@code syncBlockState}. Значит телепорта там нет,
 * но блок возвращается, и игрок оказывается внутри него — стоя на нижнем полублоке и занимая место
 * верхнего.
 *
 * <p>Настройка {@code Не откатывать после установки} закрывает вторую половину этой проблемы: она
 * убирает телепорт из {@code ClientLevel.syncBlockState} на тот случай, когда сервер всё же
 * подтверждает предсказание через {@code endPredictionsUpTo}. Откат самого блока при этом работает:
 * клиент не показывает блок, которого на сервере нет.
 *
 * <p>Чего модуль не делает: не подделывает пакеты, не подменяет блоки на клиенте и не заставляет сервер
 * принять разрушение. Права на регион и правила разрушения решает сервер, и если он отказывает,
 * полублок останется — модуль лишь доводит попытку до сервера.
 */
public final class SlabBreakerModule extends Module {
   private static final String MODULE_NAME = new String("SlabBreaker");
   private static final String MODULE_DESCRIPTION = new String("Даёт ломать верхнюю половину любых полублоков в режиме приключения");
   private static final String ADVENTURE_ONLY_LABEL = new String("Только в приключении");
   private static final String ADVENTURE_ONLY_DESCRIPTION = new String(
      "Вне приключения ничего не меняется: там ломать можно и без модуля"
   );
   private static final String CANCEL_ROLLBACK_LABEL = new String("Не откатывать после установки");
   private static final String CANCEL_ROLLBACK_DESCRIPTION = new String(
      "Убирает клиентский телепорт назад, когда сервер возвращает блок, а игрок уже стоит в нём"
   );
   private final BooleanSetting adventureOnlySetting = new BooleanSetting(ADVENTURE_ONLY_LABEL, true);
   private final BooleanSetting cancelRollbackSetting = new BooleanSetting(CANCEL_ROLLBACK_LABEL, true);

   /**
    * Проверяет блок: любой полублок ({@code SlabBlock}) в состоянии {@code SlabType.TOP}.
    *
    * <p>Материал не важен — подходит дуб, камень, медь и прочие полублоки. Проверяется состояние, а не
    * конкретный блок: нижняя половина того же полублока не проходит, потому что {@code SlabType.TOP} —
    * единственное состояние, которое занимает верхнюю половину клетки, то есть именно тот блок, в
    * который попадает игрок, стоя на нижнем полублоке.
    */
   public boolean isAllowedBlock(BlockPos position) {
      if (MC.level == null || position == null) {
         return false;
      }

      BlockState state = MC.level.getBlockState(position);
      return state.getBlock() instanceof SlabBlock && state.getValue(SlabBlock.TYPE) == SlabType.TOP;
   }

   /** Решение для хука на {@code ClientLevel.syncBlockState}: отменять ли телепорт назад. */
   public boolean shouldCancelRollback() {
      return this.isEnabled() && this.cancelRollbackSetting.getValue();
   }

   /**
    * Проверяет, что модуль должен действовать в текущем режиме.
    *
    * <p>Наблюдатель не трогается никогда: там сервер сам управляет режимом, и клиентская подмена ничего
    * не даёт. Настройка «только в приключении» ограничивает модуль тем режимом, для которого он нужен.
    */
   public boolean isActiveInCurrentMode() {
      if (MC.gameMode == null) {
         return false;
      }

      GameType mode = MC.gameMode.getPlayerMode();
      if (mode == GameType.SPECTATOR) {
         return false;
      }

      return !this.adventureOnlySetting.getValue() || mode == GameType.ADVENTURE;
   }

   public SlabBreakerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.addSettings(new Setting[]{this.adventureOnlySetting, this.cancelRollbackSetting});
   }
}
