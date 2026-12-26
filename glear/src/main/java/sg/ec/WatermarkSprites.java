package sg.ec;

import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.resources.Identifier;
import org.joml.Vector4f;
import org.joml.Vector4i;

/** [+] Local, coverage-filtered HUD art. One sampler for all sizes, no change to other widgets. */
final class WatermarkSprites implements MinecraftAccess {
   static final int PERSON = 0;
   static final int MONITOR = 1;
   static final int WIFI = 2;
   static final int CLOCK = 3;
   static final int PIN = 4;
   static final int SERVER = 5;
   static final int SEPARATOR = 6;
   private static final Identifier SHEET = ResourceIdentifiers.image("hud/watermark/smooth");
   private static final Vector4f NO_RADIUS = new Vector4f();
   private static final Vector4i WHITE = new Vector4i(0xFFFFFFFF);
   private final Vector4f uv = new Vector4f();
   private final Vector4i accent = new Vector4i();
   private GpuTextureView view;
   private int row;

   void prepare(float scale) {
      // [!] Each 336-unit band integrates a pixel footprint at .125, .18, .25, .36, .50 or .71.
      // Sampling a single high-resolution outline at 1/8 size loses entire strokes.
      int level = scale < .15F ? 0 : scale < .212F ? 1 : scale < .30F ? 2
         : scale < .424F ? 3 : scale < .596F ? 4 : 5;
      this.row = 336 * level;
      // Resolve the texture view after resource reloads. drawFlippedTexture uses LINEAR and top-down UVs.
      this.view = MC.getTextureManager().getTexture(SHEET).getTextureView();
   }

   void icon(int slot, float centerX, float rowY) {
      this.draw(centerX - 40, rowY + 24.5F, 80, 80, 4 + 88 * slot, 254, 80);
   }

   void logo(float x, float y, int color) {
      // White coverage + halo, tinted at draw time rather than a baked green tile.
      this.uv.set(4 / 640F, (this.row + 4) / 2016F, 128 / 640F, 128 / 2016F);
      GuiDrawing.drawFlippedTexture(x + 15.5F, y + .5F, 128, 128, NO_RADIUS, this.uv, accent.set(color), this.view);
   }

   private void draw(float x, float y, float w, float h, int u, int v, int sourceWidth) {
      this.uv.set(u / 640F, (this.row + v) / 2016F, sourceWidth / 640F, h / 2016F);
      GuiDrawing.drawFlippedTexture(x, y, w, h, NO_RADIUS, this.uv, WHITE, this.view);
   }
}
