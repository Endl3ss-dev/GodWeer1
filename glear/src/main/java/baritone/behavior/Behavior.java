package baritone.behavior;

import baritone.api.behavior.IBehavior;
import baritone.api.utils.IPlayerContext;

public class Behavior implements IBehavior {
   public final baritone.Baritone baritone;
   public final IPlayerContext ctx;

   protected Behavior(baritone.Baritone var1) {
      this.baritone = var1;
      this.ctx = var1.getPlayerContext();
   }
}
