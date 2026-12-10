package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.level.GameType;

/**
 * AdventurePlace возвращает установку блоков в режиме «приключение».
 *
 * <p>В «приключении» сервер присылает клиенту {@code Abilities.mayBuild = false}. Этот флаг — единственная
 * преграда на стороне клиента: {@code ItemStack.useOn} возвращает {@code PASS}, не дойдя до самого
 * предмета, поэтому {@code ServerboundUseItemOnPacket} не уходит вообще. Модуль возвращает флаг на
 * время игры, и дальше всё идёт штатным путём: {@code MultiPlayerGameMode.useItemOn} считает sequence,
 * делает клиентское предсказание и отправляет обычный пакет установки. Модуль не подделывает пакеты:
 * принятие блока по-прежнему решает сервер, у которого может не быть прав на этот участок.
 *
 * <p>Тот же флаг читает {@code Player.blockActionRestricted}, поэтому вместе с установкой снимается и
 * клиентская блокировка ломания: клиент начнёт отправлять начало разрушения, а подтвердит его сервер
 * только при наличии прав ({@code can_break} у предмета). Отдельного флага для «только установка»
 * в игре нет, поэтому модуль не притворяется, что умеет их разделять.
 *
 * <p>Флаг ставится на тике игрока, потому что сервер присылает способности пакетом
 * ({@code ClientboundPlayerAbilitiesPacket}) и перезаписывает их при респавне, смене измерения и входе
 * в мир. Выключение модуля возвращает клиенту присланное сервером значение, чтобы не оставлять его
 * в рассинхроне.
 */
public final class AdventurePlaceModule extends Module {
   private static final String MODULE_NAME = new String("AdventurePlace");
   private static final String MODULE_DESCRIPTION = new String("Разрешает ставить блоки в режиме приключения");
   private static final String REQUIRE_ADVENTURE_LABEL = new String("Только в приключении");
   private final BooleanSetting requireAdventureSetting = new BooleanSetting(REQUIRE_ADVENTURE_LABEL, true);
   private final EventListener<PlayerTickEvent> tickListener = this::onPlayerTick;
   // Значение mayBuild, которое прислал сервер: восстанавливается при выключении модуля и при выходе
   // из приключения, чтобы клиент не оставался с подменёнными способностями.
   private boolean serverMayBuild = true;

   @Override
   public void onEnable() {
      this.serverMayBuild = MC.player != null && MC.player.getAbilities().mayBuild;
   }

   @Override
   public void onDisable() {
      if (MC.player != null) {
         MC.player.getAbilities().mayBuild = this.serverMayBuild;
      }
   }

   private void onPlayerTick(PlayerTickEvent event) {
      // Флаг ставится каждый тик, поэтому перезапись способностей сервером не оставляет модуль
      // выключенным наполовину. Спектатора не трогаем: в нём сервер сам управляет режимом.
      if (MC.player == null) {
         return;
      }

      Abilities abilities = MC.player.getAbilities();
      if (MC.gameMode == null || MC.gameMode.getPlayerMode() == GameType.SPECTATOR) {
         return;
      }

      boolean adventureOnly = this.requireAdventureSetting.getValue();
      if (!adventureOnly || MC.gameMode.getPlayerMode() == GameType.ADVENTURE) {
         abilities.mayBuild = true;
      } else {
         abilities.mayBuild = this.serverMayBuild;
      }
   }

   public AdventurePlaceModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.addSettings(new Setting[]{this.requireAdventureSetting});
   }
}
