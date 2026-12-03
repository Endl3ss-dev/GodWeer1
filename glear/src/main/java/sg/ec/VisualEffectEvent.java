package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class VisualEffectEvent extends CancellableEvent implements Event {
   private final VisualEffectEvent.Type type;

   public VisualEffectEvent.Type getType() {
      return this.type;
   }

   public VisualEffectEvent(VisualEffectEvent.Type type) {
      this.type = type;
   }

   public static enum Type {
      FIRE,
      BOSSBAR,
      SCOREBOARD,
      TITLE,
      TOTEM,
      HURT_TIME,
      DESTROY_PARTICLES,
      RAIN,
      CAMERA_CLIP,
      SHADOWS,
      SMOKE,
      VIGNETTE,
      HOLOGRAMS,
      GRASS,
      HEALTH,
      BAD_EFFECTS,
      GLOWING,
      UNDERWATER_BLUR,
      DYNAMIC_FOV,
      POWDER_SNOW;
   }
}
