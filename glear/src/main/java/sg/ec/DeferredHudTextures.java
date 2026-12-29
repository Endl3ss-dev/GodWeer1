package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public final class DeferredHudTextures {
   private static final String CONSTRUCTOR_ERROR = new String("This is a utility class and cannot be instantiated");
   private static final List<DeferredHudTextures.DrawCall> pending = new ArrayList<>();

   public static void clear() {
      pending.clear();
   }

   public static void flush() {
      if (!pending.isEmpty()) {
         Matrix4f previousMatrix = new Matrix4f(GuiRenderContext.getMatrix());

         try {
            for (DeferredHudTextures.DrawCall draw : pending) {
               GuiRenderContext.setMatrix(draw.matrix);
               GuiRenderContext.drawTexture(draw.x, draw.y, draw.width, draw.height, draw.round, new Vector4f(0.0F, 0.0F, 1.0F, 1.0F), draw.color, draw.texture);
            }
         } finally {
            GuiRenderContext.setMatrix(previousMatrix);
            pending.clear();
         }
      }
   }

   private DeferredHudTextures() {
      throw new UnsupportedOperationException(CONSTRUCTOR_ERROR);
   }

   public static void enqueue(ResourceLocation texture, float x, float y, float width, float height, int color) {
      enqueue(texture, x, y, width, height, 0.0F, color);
   }

   public static void enqueue(ResourceLocation texture, float x, float y, float width, float height, float radius, int color) {
      if (texture != null && !(width <= 0.0F) && !(height <= 0.0F) && color >>> 24 > 0) {
         pending.add(new DeferredHudTextures.DrawCall(texture, x, y, width, height, radius, color, new Matrix4f(GuiRenderContext.getMatrix())));
      }
   }

   private static record DrawCall(ResourceLocation texture, float x, float y, float width, float height, float round, int color, Matrix4f matrix) {
   }
}
