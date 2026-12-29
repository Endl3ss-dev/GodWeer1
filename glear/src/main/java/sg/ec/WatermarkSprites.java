package sg.ec;

import sg.ec.compat.GpuTextureView;
import net.minecraft.resources.ResourceLocation;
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
   private static final ResourceLocation SHEET = ResourceIdentifiers.image("hud/watermark/smooth");
   private static final ResourceLocation LOGO_GLOW = ResourceIdentifiers.image("hud/watermark/logo_l_glow");
   private static final ResourceLocation LOGO_FLAT = ResourceIdentifiers.image("hud/watermark/logo_l_flat");
   private static final Vector4f NO_RADIUS = new Vector4f();
   private static final float LOGO_BAND = 1.0F / 6.0F;
   private final Vector4f logoUv = new Vector4f();
   private static final float LOGO_SIZE = 114.0F;
   private static final float LOGO_OFFSET_X = (WatermarkLayout.LOGO_WIDTH - LOGO_SIZE) * 0.5F;
   private static final float LOGO_OFFSET_Y = (WatermarkLayout.HEIGHT - LOGO_SIZE) * 0.5F;
   private final Vector4f uv = new Vector4f();
   private final Vector4i tint = new Vector4i();
   private GpuTextureView view;
   private GpuTextureView logoGlowView;
   private GpuTextureView logoFlatView;
   private int row;

   void prepare(float scale) {
      // [!] Each 336-unit band integrates a pixel footprint at .125, .18, .25, .36, .50 or .71.
      // Sampling a single high-resolution outline at 1/8 size loses entire strokes.
      int level = scale < .15F ? 0 : scale < .212F ? 1 : scale < .30F ? 2
         : scale < .424F ? 3 : scale < .596F ? 4 : 5;
      this.row = 336 * level;
      // Logo sheets use the same six coverage levels as the adjacent icons.
      this.logoUv.set(0.0F, level * LOGO_BAND, 1.0F, LOGO_BAND);
      // Resolve texture views after resource reloads. drawFlippedTexture uses LINEAR and top-down UVs.
      var manager = MC.getTextureManager();
      this.view = manager.getTexture(SHEET).getTextureView();
      this.logoGlowView = manager.getTexture(LOGO_GLOW).getTextureView();
      this.logoFlatView = manager.getTexture(LOGO_FLAT).getTextureView();
   }

   void icon(int slot, float centerX, float rowY) {
      icon(slot, centerX, rowY, 255);
   }

   void icon(int slot, float centerX, float rowY, int alpha) {
      this.draw(centerX - 40, rowY + 24.5F, 80, 80, 4 + 88 * slot, 254, 80, alpha);
   }

   void logo(float x, float y, int accentColor, boolean themed) {
      logo(x, y, accentColor, themed, 255);
   }

   void logo(float x, float y, int accentColor, boolean themed, int alpha) {
      // Default: white L with baked soft glow. Themed: crisp flat L tinted with theme accent (no glow).
      GpuTextureView target = themed ? this.logoFlatView : this.logoGlowView;
      int color = (Math.clamp(alpha, 0, 255) << 24) | (themed ? accentColor & 0x00FFFFFF : 0x00FFFFFF);
      GuiDrawing.drawFlippedTexture(
         x + LOGO_OFFSET_X, y + LOGO_OFFSET_Y, LOGO_SIZE, LOGO_SIZE, NO_RADIUS, this.logoUv, this.tint.set(color), target
      );
   }

   private void draw(float x, float y, float w, float h, int u, int v, int sourceWidth, int alpha) {
      this.uv.set(u / 640F, (this.row + v) / 2016F, sourceWidth / 640F, h / 2016F);
      int color = (Math.clamp(alpha, 0, 255) << 24) | 0x00FFFFFF;
      GuiDrawing.drawFlippedTexture(x, y, w, h, NO_RADIUS, this.uv, this.tint.set(color), this.view);
   }
}
