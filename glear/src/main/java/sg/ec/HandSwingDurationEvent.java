package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.InteractionHand;

public class HandSwingDurationEvent extends CancellableEvent implements Event {
   private InteractionHand hand;
   private int duration;

   public void setDuration(int duration) {
      this.duration = duration;
   }

   public int getDuration() {
      return this.duration;
   }

   public HandSwingDurationEvent(InteractionHand hand, int duration) {
      this.hand = hand;
      this.duration = duration;
   }

   public void setHand(InteractionHand hand) {
      this.hand = hand;
   }

   public InteractionHand getHand() {
      return this.hand;
   }
}
