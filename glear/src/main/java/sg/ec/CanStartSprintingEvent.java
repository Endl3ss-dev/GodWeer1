package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.player.LocalPlayer;

public class CanStartSprintingEvent extends CancellableEvent implements Event {
   public static final CanStartSprintingEvent INSTANCE = new CanStartSprintingEvent();
   private LocalPlayer player;
   private Boolean override;

   public Boolean getOverride() {
      return this.override;
   }

   public LocalPlayer getPlayer() {
      return this.player;
   }

   public boolean resolve(boolean original, LocalPlayer player) {
      this.player = player;
      this.override = null;
      this.setCancelled(false);
      DimasikClient.getInstance().getEventBus().post(this);
      if (this.override != null) {
         return this.override;
      } else {
         return this.isCancelled() ? player.input.keyPresses.forward() : original;
      }
   }

   public void setPlayer(LocalPlayer player) {
      this.player = player;
   }

   public void setOverride(Boolean override) {
      this.override = override;
   }
}
