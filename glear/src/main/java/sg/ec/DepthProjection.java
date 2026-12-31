package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class DepthProjection {
   private static final float MIN_DEPTH = 0.001F;
   private static final float HALF_RANGE = 0.5F;

   private DepthProjection() {
   }

   public static float normalize(float depth, float offset, float scale, boolean zeroToOne) {
      float projected = scale / Math.max(depth, 0.001F) - offset;
      return Math.clamp(zeroToOne ? projected : (projected + 1.0F) * 0.5F, 0.0F, 1.0F);
   }
}
