package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.player.Player;

public class ClickFriendModule extends Module {
   private final KeybindSetting keybind;
   private final EventListener<InputKeyEvent> keyListener;
   private static final String MODULE_NAME = new String("ClickFriend");
   private static final String KEYBIND_LABEL = new String("Bind");

   public ClickFriendModule() {
      super(MODULE_NAME, "", ModuleCategory.MISC);
      this.keybind = new KeybindSetting(KEYBIND_LABEL, -1);
      this.keyListener = this::onInputKey;
      this.addSettings(new Setting[]{this.keybind});
   }

   public void onInputKey(InputKeyEvent event) {
      if (MC.gui.screen() == null && event.getAction() == 1 && event.getKeyCode() == this.keybind.getValue() && MC.crosshairPickEntity instanceof Player player
         )
       {
         String name = player.getGameProfile().name();
         if (DimasikClient.getInstance().getManagers().getFriends().containsName(name)) {
            DimasikClient.getInstance().getManagers().getFriends().removeIf(friend -> friend.getName().equalsIgnoreCase(name));
         } else {
            DimasikClient.getInstance().getManagers().getFriends().put(name, null);
         }

         DimasikClient.getInstance().getManagers().getConfigs().getFriends().save();
      }
   }
}
