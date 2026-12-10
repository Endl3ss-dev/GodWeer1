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

/**
 * SlabBreaker даёт ломать полублоки в режиме «приключение».
 *
 * <p>Почему без модуля нельзя начать. {@code MultiPlayerGameMode.startDestroyBlock} первым делом
 * вызывает {@code blockActionRestricted}: тот читает {@code GameType.isBlockPlacingRestricted()}
 * (истина для «приключения» и наблюдателя) и {@code Player.mayBuild()}. При {@code mayBuild = false}
 * возвращается {@code true}, разрушение не начинается, {@code ServerboundPlayerActionPacket} не уходит —
 * далёкий сервер не узнаёт о попытке. Модуль снимает ровно эту проверку для полублоков
 * (любой {@code SlabBlock}), а не ставит {@code mayBuild} в {@code true} на весь клиент: иначе вместе
 * с полублоком он открыл бы и установку блоков, и ломание чего уугодно.
 *
 * <p>Что происходит дальше. Начало разрушения уходит на сервер обычным путём. Если сервер считает,
 * что ломать нельзя, он вернёт блок через {@code ClientboundBlockUpdatePacket}; если разрешает — блок
 * сломается. Права на регион и правила разрушения решает сервер: модуль лишь доводит попытку до него.
 *
 * <p>Инварианты модуля: действует только в режиме «приключение» (наблюдатель не трогается никогда) и
 * никогда не переключает режим игры — ни при включении, ни при выключении. Настроек нет.
 */
public final class SlabBreakerModule extends Module {
   private static final String MODULE_NAME = new String("SlabBreaker");
   private static final String MODULE_DESCRIPTION = new String("Даёт ломать полублоки в режиме приключения");

   /**
    * Проверяет блок: любой полублок ({@code SlabBlock}) — верхняя половина, нижняя или двойной.
    *
    * <p>Материал не важен — подходит дуб, камень, медь и прочие полублоки. Проверяется сам блок,
    * а не конкретное состояние: ломать разрешено любую половину полублока.
    */
   public boolean isAllowedBlock(BlockPos position) {
      if (MC.level == null || position == null) {
         return false;
      }

      BlockState state = MC.level.getBlockState(position);
      return state.getBlock() instanceof SlabBlock;
   }

   /**
    * Проверяет, что модуль должен действовать: он включён, а игра — в режиме «приключение».
    *
    * <p>Наблюдатель не трогается никогда: там сервер сам управляет режимом, и клиентская подмена
    * ничего не даёт. В выживании и творчестве ломать можно и без модуля.
    */
   public boolean isActiveInCurrentMode() {
      return this.isEnabled() && MC.gameMode != null && MC.gameMode.getPlayerMode() == GameType.ADVENTURE;
   }

   public SlabBreakerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
   }
}
