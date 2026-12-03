package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.joml.Vector2f;

public record GuiPreviewViewport(float clipX, float clipY, float offsetX, float offsetY, float scaleX, float scaleY, int x1, int y1, int x2, int y2) {
   public float localY(float y) {
      return this.offsetY + (y - this.clipY) * this.scaleY;
   }

   public boolean overlaps(GuiPreviewViewport other) {
      return this.x1 < other.x2 && this.x2 > other.x1 && this.y1 < other.y2 && this.y2 > other.y1;
   }

   public ScreenRectangle clip() {
      return new ScreenRectangle(this.x1, this.y1, this.x2 - this.x1, this.y2 - this.y1);
   }

   public ScreenRectangle clipWithin(GuiPreviewViewport other) {
      int var2 = Math.max(this.x1, other.x1);
      int var3 = Math.max(this.y1, other.y1);
      return new ScreenRectangle(var2, var3, Math.max(0, Math.min(this.x2, other.x2) - var2), Math.max(0, Math.min(this.y2, other.y2) - var3));
   }

   public float screenY(float y) {
      return (float)this.y1 + this.localY(y);
   }

   public static GuiPreviewViewport of(float x, float y, float width, float height) {
      Vector2f var4 = ScreenProjection.transformPixelPosition(x, y);
      Vector2f var5 = ScreenProjection.transformPixelPosition(x + width, y + height);
      float var6 = (float)Minecraft.getInstance().getWindow().getGuiScale();
      int var7 = (int)Math.floor((double)(var4.x / var6));
      int var8 = (int)Math.floor((double)(var4.y / var6));
      int var9 = (int)Math.ceil((double)(var5.x / var6));
      int var10 = (int)Math.ceil((double)(var5.y / var6));
      return new GuiPreviewViewport(
         x,
         y,
         var4.x / var6 - (float)var7,
         var4.y / var6 - (float)var8,
         (var5.x - var4.x) / (width * var6),
         (var5.y - var4.y) / (height * var6),
         var7,
         var8,
         var9,
         var10
      );
   }

   public float localX(float x) {
      return this.offsetX + (x - this.clipX) * this.scaleX;
   }

   public float screenX(float x) {
      return (float)this.x1 + this.localX(x);
   }
}
