package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.resources.Identifier;

public final class ShaderDepthCompatibility {
   private static final String соЗ = new String("dimasik");
   private static final String соН = new String("#version");
   private static final String соЩ = new String("(value)");
   private static final String соа = new String("((value) * 2.0 - 1.0)");

   public static String injectDepthMacro(Identifier shaderId, String source) {
      if (source != null && shaderId.getNamespace().equals(соЗ)) {
         int var2 = source.indexOf(соН);
         int sx = var2 < 0 ? -1 : source.indexOf(10, var2);
         if (sx < 0) {
            return source;
         } else {
            String sxx = RenderSystem.getDevice().getDeviceInfo().isZZeroToOne() ? соЩ : соа;
            return source.substring(0, sx + 1) + "#define DIMASIK_DEPTH_TO_CLIP(value) " + sxx + "\n" + source.substring(sx + 1);
         }
      } else {
         return source;
      }
   }

   private ShaderDepthCompatibility() {
   }
}
