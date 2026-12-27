package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class ScriptHitCapabilities {
   @ScriptMemberName("canDamage")
   public boolean canDamage;
   @ScriptMemberName("canKnockback")
   public boolean canKnockback;
   @ScriptMemberName("canDismount")
   public boolean canDismount;
   @ScriptMemberName("hitImpact")
   public boolean hitImpact;

   public ScriptHitCapabilities(boolean canDamage, boolean canKnockback, boolean canDismount, boolean hitImpact) {
      this.canDamage = canDamage;
      this.canKnockback = canKnockback;
      this.canDismount = canDismount;
      this.hitImpact = hitImpact;
   }
}
