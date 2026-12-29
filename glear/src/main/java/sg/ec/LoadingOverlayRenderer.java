package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.FilterMode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;
import org.joml.Vector4i;

public final class LoadingOverlayRenderer {
   private static final String LOGO_GLYPH = new String("P");
   private static final String TEXTURE_NAMESPACE = new String("dimasik");
   private static LoadingOverlayRenderer.LoadingFrame pendingFrame;
   private static final String ICON_TEXTURE_PATH = new String("fonts/icons.png");
   private static long lastUpdateMillis;
   private static float smoothedProgress;
   private static float elapsedSeconds;
   private static final float MIN_BACKGROUND_ALPHA = 0.001F;
   private static final float INDETERMINATE_PROGRESS = -1.0F;
   private static final float MIN_FRAME_ALPHA = 0.001F;
   private static final float MILLIS_PER_SECOND = 1000.0F;
   private static final float LOGO_CENTER_X_RATIO = 0.5F;
   private static final float LOGO_CENTER_Y_RATIO = 0.46F;
   private static final float LOGO_SIZE = 68.0F;
   private static final float ACCENT_BRIGHTEN = 0.34F;
   private static final float LOGO_FIRST_DELAY_MS = 90.0F;
   private static final float LOGO_FIRST_DURATION_MS = 1050.0F;
   private static final float LOGO_SECOND_DELAY_MS = 860.0F;
   private static final float LOGO_SECOND_DURATION_MS = 620.0F;
   private static final float LOGO_THIRD_DELAY_MS = 1530.0F;
   private static final float LOGO_THIRD_DURATION_MS = 850.0F;
   private static final float BACKGROUND_WIDTH_SCALE = 1.04F;
   private static final float BACKGROUND_HEIGHT_SCALE = 1.04F;
   private static final float BACKGROUND_CENTER_X_RATIO = 0.5F;
   private static final float BACKGROUND_CENTER_Y_RATIO = 0.5F;
   private static final int BACKGROUND_SHADE_COLOR = 1241513984;
   private static final float DELTA_MILLIS_PER_SECOND = 1000.0F;
   private static final float MAX_DELTA_SECONDS = 0.05F;
   private static final float PROGRESS_FOLLOW_EXPONENT = -10.0F;
   private static final float PROGRESS_SNAP_EPSILON = 0.001F;
   private static final float BAR_APPEAR_DELAY_MS = 720.0F;
   private static final float BAR_APPEAR_DURATION_MS = 420.0F;
   private static final float BAR_WIDTH = 224.0F;
   private static final float BAR_HEIGHT = 8.0F;
   private static final float BAR_CENTER_X_RATIO = 0.5F;
   private static final float BAR_LOGO_OFFSET_RATIO = 0.5F;
   private static final float BAR_OFFSET_Y = 43.0F;
   private static final float BAR_BORDER = 1.5F;
   private static final float INDETERMINATE_WIDTH_RATIO = 0.34F;
   private static final float SWEEP_MIDPOINT = 0.5F;
   private static final float SWEEP_AMPLITUDE = 0.5F;
   private static final float SWEEP_SPEED = 1.4F;
   private static final float MIN_BAR_ALPHA = 0.001F;
   private static final float MIN_GLOW_WIDTH = 0.35F;
   private static final float MIN_LOGO_ALPHA = 0.001F;
   private static final float LOGO_CENTER_RATIO = 0.5F;
   private static final MainMenuBackground BACKGROUND = MainMenuBackground.NEW_YEAR;
   private static final float MIN_BAR_VISIBLE = 0.001F;
   private static final float BAR_CORNER_RATIO = 0.5F;
   private static final float SHADOW_RADIUS = 26.0F;
   private static final float REFERENCE_WIDTH = 1920.0F;
   private static final float REFERENCE_HEIGHT = 1080.0F;
   private static final int BAR_BORDER_COLOR = 587202559;
   private static final int BAR_BACKGROUND_COLOR = 1242567450;
   private static final float FILL_HEIGHT_RADIUS_RATIO = 0.5F;
   private static final float FILL_WIDTH_RADIUS_RATIO = 0.5F;
   private static final float FILL_PRIMARY_ALPHA = 0.96F;
   private static final float FILL_SECONDARY_ALPHA = 0.96F;
   private static final int OPAQUE_ALPHA = -16777216;
   private static final float CUBIC_COEFFICIENT = 3.0F;
   private static final float QUINTIC_COEFFICIENT_6 = 6.0F;
   private static final float QUINTIC_COEFFICIENT_15 = 15.0F;
   private static final float QUINTIC_COEFFICIENT_10 = 10.0F;
   private static final int RGB_MASK = 16777215;
   private static final ResourceLocation ICON_TEXTURE = ResourceLocation.fromNamespaceAndPath(TEXTURE_NAMESPACE, ICON_TEXTURE_PATH);
   private static long session = Long.MIN_VALUE;
   private static final long NO_SESSION = Long.MIN_VALUE;

   public static void queue(long session, long now, int width, int height, float progress) {
      queueFrame(session, now, width, height, 1.0F, progress, false);
   }

   private static void drawLogo(
      float centerX, float centerY, float size, float alpha, int primaryColor, int secondaryColor, float firstPhase, float secondPhase, float thirdPhase
   ) {
      if (!(alpha <= 0.001F)) {
         SdfFont font = SdfFonts.icons();
         float glyphWidth = font.getRenderer().getGlyphWidth(80, size);
         float x = centerX - glyphWidth * 0.5F;
         float y = GuiRenderContext.getTextCenteredY(font, LOGO_GLYPH, centerY, size);
         GuiRenderContext.drawGlyph(font, 80, x, y, size, applyOpacity(primaryColor, alpha), secondaryColor, firstPhase, secondPhase, thirdPhase);
      }
   }

   private static void update(LoadingOverlayRenderer.LoadingFrame frame) {
      if (session != frame.session) {
         session = frame.session;
         lastUpdateMillis = frame.now;
         smoothedProgress = 0.0F;
         elapsedSeconds = 0.0F;
      }

      float deltaSeconds = Mth.clamp((float)(frame.now - lastUpdateMillis) / 1000.0F, 0.0F, 0.05F);
      lastUpdateMillis = frame.now;
      elapsedSeconds += deltaSeconds;
      if (!(frame.progress < 0.0F)) {
         float follow = 1.0F - (float)Math.exp((double)(-10.0F * deltaSeconds));
         smoothedProgress = smoothedProgress + (frame.progress - smoothedProgress) * follow;
         if (frame.progress >= 1.0F && 1.0F - smoothedProgress < 0.001F) {
            smoothedProgress = 1.0F;
         }
      }
   }

   private static LoadingOverlayRenderer.ProgressBarLayout layoutBar(
      float centerX, float centerY, float logoSize, float scaleX, float scaleY, long elapsedMillis, float alpha, boolean cinematic, boolean indeterminate
   ) {
      float appear = cinematic ? cubicSmoothStep(Mth.clamp(((float)elapsedMillis - 720.0F) / 420.0F, 0.0F, 1.0F)) : 1.0F;
      float visible = alpha * appear;
      float width = 224.0F * scaleX;
      float height = 8.0F * scaleY;
      float x = centerX - width * 0.5F;
      float y = centerY + logoSize * 0.5F + 43.0F * scaleY;
      float border = Math.max(1.0F, Math.min(scaleX, scaleY));
      float inset = Math.max(1.0F, 1.5F * Math.min(scaleX, scaleY));
      float innerWidth = Math.max(0.0F, width - inset * 2.0F);
      float innerHeight = Math.max(1.0F, height - inset * 2.0F);
      float fillX = x + inset;
      float fillWidth;
      if (indeterminate) {
         fillWidth = innerWidth * 0.34F;
         float sweep = 0.5F + 0.5F * (float)Math.sin((double)(elapsedSeconds * 1.4F));
         fillX += (innerWidth - fillWidth) * sweep;
      } else {
         fillWidth = innerWidth * Mth.clamp(smoothedProgress, 0.0F, 1.0F);
      }

      float fillY = y + inset;
      float glow = visible > 0.001F && fillWidth > 0.35F ? visible : 0.0F;
      return new LoadingOverlayRenderer.ProgressBarLayout(x, y, width, height, border, visible, fillX, fillY, fillWidth, innerHeight, glow);
   }

   private LoadingOverlayRenderer() {
   }

   private static int applyOpacity(int color, float alpha) {
      int scaledAlpha = Math.round((float)(color >>> 24 & 0xFF) * Mth.clamp(alpha, 0.0F, 1.0F));
      return color & 16777215 | scaledAlpha << 24;
   }

   private static float quinticSmoothStep(float progress) {
      float clamped = Mth.clamp(progress, 0.0F, 1.0F);
      return clamped * clamped * clamped * (clamped * (clamped * 6.0F - 15.0F) + 10.0F);
   }

   private static void drawBackground(int width, int height, float alpha) {
      float imageWidth = (float)width * 1.04F;
      float imageHeight = (float)height * 1.04F;
      float x = ((float)width - imageWidth) * 0.5F;
      float y = ((float)height - imageHeight) * 0.5F;
      GuiRenderContext.drawTexture(
         x, y, imageWidth, imageHeight, 0.0F, BACKGROUND.cropUv(imageWidth, imageHeight), applyOpacity(-1, alpha), BACKGROUND.getTexture(), FilterMode.LINEAR
      );
      GuiRenderContext.drawRoundedRect(0.0F, 0.0F, (float)width, (float)height, 0.0F, applyOpacity(1241513984, alpha));
   }

   public static void renderBackground(float alpha) {
      Minecraft client = Minecraft.getInstance();
      int width = client.getWindow().getScreenWidth();
      int height = client.getWindow().getScreenHeight();
      if (width > 0 && height > 0 && !(alpha <= 0.001F)) {
         GuiRenderContext.setMatrix(new Matrix4f());
         GuiRenderContext.disableScissor();
         GuiRenderContext.resetOpacity();

         try {
            drawBackground(width, height, alpha);
         } catch (RuntimeException var5) {
         }
      }
   }

   private static void queueFrame(long session, long now, int width, int height, float alpha, float progress, boolean cinematic) {
      float clampedProgress = progress < 0.0F ? -1.0F : Mth.clamp(progress, 0.0F, 1.0F);
      pendingFrame = new LoadingOverlayRenderer.LoadingFrame(
         session, now, Math.max(1, width), Math.max(1, height), Mth.clamp(alpha, 0.0F, 1.0F), clampedProgress, cinematic
      );
   }

   public static void queueCinematic(long session, long now, int width, int height, float alpha, float progress) {
      queueFrame(session, now, width, height, alpha, progress, true);
   }

   private static int brighten(int color, float amount) {
      int red = color >> 16 & 0xFF;
      int green = color >> 8 & 0xFF;
      int blue = color & 0xFF;
      red = Math.round((float)red + (float)(255 - red) * amount);
      green = Math.round((float)green + (float)(255 - green) * amount);
      blue = Math.round((float)blue + (float)(255 - blue) * amount);
      return 0xFF000000 | red << 16 | green << 8 | blue;
   }

   public static void renderPending() {
      LoadingOverlayRenderer.LoadingFrame frame = pendingFrame;
      pendingFrame = null;
      if (frame != null) {
         Minecraft client = Minecraft.getInstance();
         int width = client.getWindow().getScreenWidth();
         int height = client.getWindow().getScreenHeight();
         if (width > 0 && height > 0) {
            update(frame);
            if (!(frame.alpha <= 0.001F)) {
               long elapsedMillis = (long)(elapsedSeconds * 1000.0F);
               float scaleX = (float)width / (float)frame.scaledWidth;
               float scaleY = (float)height / (float)frame.scaledHeight;
               float scale = Math.min(scaleX, scaleY);
               float centerX = (float)width * 0.5F;
               float centerY = (float)height * 0.46F;
               float logoSize = 68.0F * scale;
               int primaryColor = BACKGROUND.getAccentColor();
               int secondaryColor = brighten(primaryColor, 0.34F);
               GuiRenderContext.setMatrix(new Matrix4f());
               GuiRenderContext.disableScissor();
               GuiRenderContext.resetOpacity();

               try {
                  drawBackground(width, height, frame.alpha);
               } catch (RuntimeException var17) {
               }

               float firstPhase = frame.cinematic ? quinticSmoothStep(Mth.clamp(((float)elapsedMillis - 90.0F) / 1050.0F, 0.0F, 1.0F)) : 1.0F;
               float secondPhase = frame.cinematic ? quinticSmoothStep(Mth.clamp(((float)elapsedMillis - 860.0F) / 620.0F, 0.0F, 1.0F)) : 1.0F;
               LoadingOverlayRenderer.ProgressBarLayout bar = layoutBar(
                  centerX, centerY, logoSize, scaleX, scaleY, elapsedMillis, frame.alpha, frame.cinematic, frame.progress < 0.0F
               );
               drawLogo(
                  centerX,
                  centerY,
                  logoSize,
                  frame.alpha,
                  primaryColor,
                  secondaryColor,
                  firstPhase,
                  secondPhase,
                  frame.cinematic ? quinticSmoothStep(Mth.clamp(((float)elapsedMillis - 1530.0F) / 850.0F, 0.0F, 1.0F)) : 1.0F
               );
               drawBar(bar, primaryColor, secondaryColor, width, height);
               GuiRenderContext.disableScissor();
               GuiRenderContext.resetOpacity();
               GuiRenderContext.setMatrix(new Matrix4f());
            }
         }
      }
   }

   public static void preload(TextureManager textures) {
      for (MainMenuBackground background : MainMenuBackground.values()) {
         textures.registerAndLoad(background.getTexture(), new AssetTexture(background.getTexture()));
      }

      textures.registerAndLoad(ICON_TEXTURE, new AssetTexture(ICON_TEXTURE, true));
      GuiRenderContext.precompileShaders(ShaderSources.get());
   }

   private static float cubicSmoothStep(float progress) {
      float clamped = Mth.clamp(progress, 0.0F, 1.0F);
      return clamped * clamped * (3.0F - 2.0F * clamped);
   }

   private static void drawBar(LoadingOverlayRenderer.ProgressBarLayout bar, int primaryColor, int secondaryColor, int width, int height) {
      if (!(bar.visible <= 0.001F)) {
         float radius = bar.height * 0.5F;
         float shadowRadius = 26.0F * Math.min((float)width / 1920.0F, (float)height / 1080.0F);
         int shadowColor = applyOpacity(primaryColor, bar.visible);
         GuiRenderContext.drawShadow(bar.x, bar.y, bar.width, bar.height, shadowRadius, shadowColor);
         GuiRenderContext.drawShadow(bar.x, bar.y, bar.width, bar.height, shadowRadius, shadowColor);
         GuiRenderContext.drawRoundedRect(
            bar.x - bar.border,
            bar.y - bar.border,
            bar.width + bar.border * 2.0F,
            bar.height + bar.border * 2.0F,
            radius + bar.border,
            applyOpacity(587202559, bar.visible)
         );
         GuiRenderContext.drawRoundedRect(bar.x, bar.y, bar.width, bar.height, radius, applyOpacity(1242567450, bar.visible));
         if (!(bar.glow <= 0.0F)) {
            float fillRadius = Math.min(bar.fillH * 0.5F, bar.fillW * 0.5F);
            int primaryFill = applyOpacity(primaryColor, bar.visible * 0.96F);
            int secondaryFill = applyOpacity(secondaryColor, bar.visible * 0.96F);
            GuiRenderContext.drawRoundedRect(
               bar.fillX, bar.fillY, bar.fillW, bar.fillH, fillRadius, new Vector4i(primaryFill, secondaryFill, primaryFill, secondaryFill)
            );
         }
      }
   }

   private static record LoadingFrame(long session, long now, int scaledWidth, int scaledHeight, float alpha, float progress, boolean cinematic) {
   }

   private static record ProgressBarLayout(
      float x, float y, float width, float height, float border, float visible, float fillX, float fillY, float fillW, float fillH, float glow
   ) {
   }
}
