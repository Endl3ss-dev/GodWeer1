package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;

public class NoEntityTraceModule extends Module {
   private final BooleanSetting ignorePlayers;
   private final BooleanSetting allowFriends;
   private final EventListener<PlayerAttackEvent> attackListener;
   private static final String MODULE_NAME = new String("NoEntityTrace");
   private static final String MODULE_DESCRIPTION = new String("Отменяет урон по сущностям");
   private static final String IGNORE_PLAYERS_LABEL = new String("Не трейсить игроков");
   private static final String ALLOW_FRIENDS_LABEL = new String("Не трогать друзей");

   private void onPlayerAttack(PlayerAttackEvent event) {
      if (this.ignorePlayers.getValue()
         && event.getTarget() instanceof Player player
         && !(player instanceof LocalPlayer)
         && (!this.allowFriends.getValue() || !DimasikClient.getInstance().getManagers().getFriends().containsName(player.getGameProfile().name()))) {
         event.setCancelled(true);
      }
   }

   public NoEntityTraceModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.ignorePlayers = new BooleanSetting(IGNORE_PLAYERS_LABEL, true);
      this.allowFriends = new BooleanSetting(ALLOW_FRIENDS_LABEL, true).visibleWhen(this.ignorePlayers::getValue);
      this.attackListener = this::onPlayerAttack;
      this.addSettings(new Setting[]{this.ignorePlayers, this.allowFriends});
   }
}
