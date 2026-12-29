package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.FilterMode;
import java.lang.System.Logger.Level;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.AlertScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import sg.ec.compat.CharacterEvent;
import sg.ec.compat.KeyEvent;
import sg.ec.compat.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import offline.safety.LocalIdentity;
import offline.safety.OptionalProfile;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector4f;

public final class DimasikMainMenuScreen extends Screen implements MinecraftAccess {
   private static final float т = 1920.0F;
   private static final float А = 0.0F;
   private static final float г = 0.0F;
   private static final float Ж = 0.0F;
   private static final float field_42d__float = 0.0F;
   private static final float Й = 0.0F;
   private static final int л = 0;
   private static final float Ф = 0.0F;
   private static final float Ю = 0.0F;
   private static final float ъ = 0.0F;
   private static final float Л = 0.0F;
   private static final float O = 0.0F;
   private static final float Т = 0.0F;
   private static final float Ч = 0.0F;
   private static final float в = 0.0F;
   private static final float ж = 0.0F;
   private static final float щ = 0.0F;
   private static final float field_37 = 0.0F;
   private static final float l = 0.0F;
   private static final float о = 0.0F;
   private static final float Ъ = 0.0F;
   private static final float й = 0.0F;
   private static final float Я = 0.0F;
   private static final float Ц = 0.0F;
   private static final int Д = 0;
   private static final float field_34 = 0.0F;
   private static final float я = 0.0F;
   private static final long field_428__long = 0L;
   private static final long field_420__long = 0L;
   private static final int field_428__int = 0;
   private static final int field_420__int = 0;
   private static final int field_437__int = 0;
   private static final int field_440__int = 0;
   private static final int field_413__int = 0;
   private static final String SCREEN_TITLE = new String("Main Menu");
   private static final String хЙС = new String("Dimasik");
   private static final String хЙI = new String("С возвращением в игру,");
   private final List<DimasikMainMenuScreen.MenuHitRegion> hitRegions = new ArrayList<>();
   private final DimasikMainMenuScreen.MenuEntry[] menuEntries = createMenuEntries();
   private final AccountManagerPanel accountOverlay = new AccountManagerPanel();
   private final float[] hoverProgress = new float[this.menuEntries.length];
   private long appearStartedNanos;
   private long previousFrameNanos = System.nanoTime();
   private float deltaSeconds = 0.016666668F;
   private boolean resumingFromOverlay;
   private MainMenuSnowRenderer snowRenderer;
   private final long createdNanos = System.nanoTime();
   private static final String хФа = new String("Добро пожаловать в этот клиент");
   private static final float хЙэ = 0.016666668F;
   private static final float хЙ2 = 0.001F;
   private static final float хЙ6 = 255.0F;
   private static final float хЙ8 = 1.04F;
   private static final float хЙю = 1.04F;
   private static final float хЙм = 0.5F;
   private static final float хЙь = -0.8F;
   private static final float хЙи = 0.5F;
   private static final float хЙе = -0.8F;
   private static final float хЙМ = 0.5F;
   private static final float хЙч = 0.5F;
   private static final float хЙп = 1.0E9F;
   private static final float хЙЫ = 0.47F;
   private static final float хЙ诶 = 0.5F;
   private static final float хЙБ = 72.0F;
   private static final float хЙ西 = 255.0F;
   private static final float хЙК = 255.0F;
   private static final float хЙ弟 = 72.0F;
   private static final float хЙО = 3.0F;
   private static final float хЙВ = 0.87F;
   private static final float хЙЬ = 0.55F;
   private static final float хЙУ = 0.45F;
   private static final float хЙб = 346.0F;
   private static final String хФП = new String("удачи тебе с Dimasik.");
   private static final float хЙд = 23.4F;
   private static final long хЙИ = 2000000000L;
   private static final float хЙ9 = 2.0E9F;
   private static final float хЙк = 0.5F;
   private static final float хЙ3 = 0.5F;
   private static final double хЙ衣 = Math.PI;
   private static final int хЙХ = -2298625;
   private static final float хЙ1 = 0.65F;
   private static final float хЙн = 96.0F;
   private static final float хЙ_ = 16.0F;
   private static final float хЙ0 = 16.0F;
   private static final int хЙу = -2298625;
   private static final String хФР = new String("D");
   private static final float хЙы = 96.0F;
   private static final float хЙш = 404.0F;
   private static final float хЙц = 34.0F;
   private static final float хФЕ = 96.0F;
   private static final float хФЗ = 444.0F;
   private static final float хФН = 34.0F;
   private static final float хФЩ = 484.0F;
   private static final String FALLBACK_PLAYER_NAME = new String("Player");
   private static final float хФс = 96.0F;
   private static final float хФх = 12.0F;
   private static final int хФ必 = -1929379841;
   private static final String SINGLEPLAYER_LABEL = new String("Одиночная игра");
   private static final float хФф = 96.0F;
   private static final float хФл = 17.0F;
   private static final float хФД = 12.0F;
   private static final int хФШ = -1929379841;
   private static final String SINGLEPLAYER_ICON = new String("\ue132");
   private static final float хФз = 16.0F;
   private static final float хФр = 1.38F;
   private static final float хФГ = 0.6969697F;
   private static final float хФт = 96.0F;
   private static final float хФА = 0.5F;
   private static final float хФг = 0.5F;
   private static final float хФЖ = 16.0F;
   private static final float хФЭ = 0.5F;
   private static final float хФЙ = 1.7F;
   private static final double хФФ = 10.0;
   private static final float хФЮ = 0.87F;
   private static final float хФъ = 0.82F;
   private static final float хФЛ = 526.0F;
   private static final float хФO = 96.0F;
   private static final float хФТ = 216.0F;
   private static final float хФЧ = 37.0F;
   private static final float хФв = 323.0F;
   private static final float хФж = 117.0F;
   private static final float хФщ = 37.0F;
   private static final float хФ7 = 48.0F;
   private static final float хФl = 96.0F;
   private static final float хФо = 344.0F;
   private static final float хФЪ = 37.0F;
   private static final float хФй = 48.0F;
   private static final float хФЯ = 14.0F;
   private static final int хФЦ = -16777216;
   private static final float хФ4 = 0.3F;
   private static final float хФя = 0.6F;
   private static final float хФ5 = 37.0F;
   private static final float хФэ = 16.0F;
   private static final float хФ2 = 9.0F;
   private static final float хФ6 = 0.01F;
   private static final float хФ8 = 37.0F;
   private static final float хФю = 14.0F;
   private static final float хФм = 0.6F;
   private static final float хФь = 37.0F;
   private static final float хФи = 9.0F;
   private static final int хФе = -1206775017;
   private static final float хФМ = 0.2F;
   private static final float хФч = 37.0F;
   private static final float хФп = 9.0F;
   private static final float хФЫ = 37.0F;
   private static final float хФ诶 = 9.0F;
   private static final int хФБ = 285212671;
   private static final int хФ西 = -689642262;
   private static final int хФК = -1329281844;
   private static final float хФ弟 = 18.5F;
   private static final float хФО = 17.0F;
   private static final float хФВ = 13.0F;
   private static final float хФЬ = 17.0F;
   private static final float хФУ = 17.0F;
   private static final float хФб = 8.5F;
   private static final float хФС = 17.0F;
   private static final float хФд = 37.0F;
   private static final float хФИ = 0.5F;
   private static final float хФ9 = 0.5F;
   private static final float хФк = 0.5F;
   private static final float хФ3 = 0.5F;
   private static final long APPEAR_STAGGER_MS = 55L;
   private static final float APPEAR_DURATION_MS = 650.0F;
   private static final float хФ1 = 14.0F;
   private static final String MULTIPLAYER_LABEL = new String("Мультиплеерная игра");
   private static final float хФ_ = 1.0E9F;
   private static final float хФ0 = 0.004166667F;
   private static final float хФу = 0.05F;
   private static final float хФI = 1920.0F;
   private static final float хФы = 1080.0F;
   private static final float хФш = 1920.0F;
   private static final float хФц = 0.5F;
   private static final float хЮЕ = 1080.0F;
   private static final float хЮЗ = 0.5F;
   private static final float хЮН = 1920.0F;
   private static final float хЮЩ = 1080.0F;
   private static final String MULTIPLAYER_ICON = new String("\ue130");
   private static final String ACCOUNTS_LABEL = new String("Ваши аккаунты");
   private static final String ACCOUNTS_ICON = new String("\ue128");
   private static final String REPLAY_MOD_ID = new String("replaymod");
   private static final String REPLAYS_LABEL = new String("Повторы");
   private static final String REPLAYS_ICON = new String("\ue135");
   private static final String SETTINGS_LABEL = new String("Настройки");
   private static final String SETTINGS_ICON = new String("\ue133");
   private static final String QUIT_LABEL = new String("Выход");
   private static final String QUIT_ICON = new String("\ue134");
   private static final String REPLAY_API_CLASS = new String("com.replaymod.replay.ReplayModReplay");
   private static final String REPLAY_VIEWER_CLASS = new String("com.replaymod.replay.gui.screen.GuiReplayViewer");
   private static final String REPLAY_INSTANCE_FIELD = new String("instance");
   private static final String REPLAY_DISPLAY_METHOD = new String("display");
   private static final String REPLAY_OPEN_ERROR = new String("Failed to open Replay Mod viewer");
   private static final String REPLAY_ALERT_TITLE = new String("Replay Mod");
   private static final String REPLAY_ALERT_MESSAGE = new String("Could not open the replay viewer. See latest.log for details.");
   private static final String BADGE_HAT_PATH = new String("mainmenu/santa_hat");
   private static final MainMenuBackground BACKGROUND = MainMenuBackground.NEW_YEAR;
   private static final ResourceLocation BADGE_HAT_TEXTURE = ResourceIdentifiers.image(BADGE_HAT_PATH);
   private static final long NANOS_PER_MILLISECOND = 1000000L;
   private static final int RGB_MASK = 16777215;
   private static final Vector4f FULL_UV = new Vector4f(0.0F, 0.0F, 1.0F, 1.0F);

   private void icon(String glyph, float x, float y, float size, int color) {
      SdfFont font = SdfFonts.icons();
      float glyphWidth = font.getRenderer().getGlyphWidth(glyph.codePointAt(0), size);
      GuiRenderContext.drawStyledText(
         font, glyph, x + (size - glyphWidth) * 0.5F, GuiRenderContext.getTextCenteredY(font, glyph, y + size * 0.5F, size), size, color, 0.0F, 0.5F, 1.0F
      );
   }

   @Override
   public boolean keyPressed(int keyCode, int scancode, int modifiers) {
      return this.keyPressedOriginalCompat(new sg.ec.compat.KeyEvent(keyCode, scancode, 1, modifiers));
   }

   public boolean keyPressedOriginalCompat(KeyEvent event) {
      return this.accountOverlay.Ю(event) ? true : super.keyPressed(event.key(), event.scancode(), event.modifiers());
   }

   public boolean shouldCloseOnEsc() {
      return false;
   }

   private void renderBackground(Vector2f mouse) {
      float width = (float)this.minecraft.getWindow().getScreenWidth();
      float height = (float)this.minecraft.getWindow().getScreenHeight();
      float imageWidth = width * 1.04F;
      float imageHeight = height * 1.04F;
      float parallaxX = (mouse.x / Math.max(1.0F, width) - 0.5F) * (imageWidth - width) * -0.8F;
      float parallaxY = (mouse.y / Math.max(1.0F, height) - 0.5F) * (imageHeight - height) * -0.8F;
      float x = (width - imageWidth) * 0.5F + parallaxX;
      float y = (height - imageHeight) * 0.5F + parallaxY;
      GuiRenderContext.drawTexture(
         x, y, imageWidth, imageHeight, 0.0F, BACKGROUND.cropUv(imageWidth, imageHeight), -1, BACKGROUND.getTexture(), FilterMode.LINEAR
      );
      this.renderShade(width, height);
      if (this.snowRenderer == null) {
         this.snowRenderer = new MainMenuSnowRenderer();
      }

      this.snowRenderer.draw(width, height, (float)(System.nanoTime() - this.createdNanos) / 1.0E9F);
   }

   private float layoutOffsetY() {
      return ((float)this.minecraft.getWindow().getScreenHeight() - 1080.0F * this.layoutScale()) * 0.5F;
   }

   private float layoutOffsetX() {
      return ((float)this.minecraft.getWindow().getScreenWidth() - 1920.0F * this.layoutScale()) * 0.5F;
   }

   protected void extractPanorama(GuiGraphics graphics, float partialTick) {
   }

   private static float slide(float progress) {
      return 14.0F * (1.0F - progress);
   }

   private static float power3Out(float progress) {
      progress = clamp(progress, 0.0F, 1.0F);
      float remaining = 1.0F - progress;
      return 1.0F - remaining * remaining * remaining;
   }

   private void updateClock() {
      long now = System.nanoTime();
      this.deltaSeconds = clamp((float)(now - this.previousFrameNanos) / 1.0E9F, 0.004166667F, 0.05F);
      this.previousFrameNanos = now;
   }

   private String playerName() {
      try {
         OptionalProfile profileApi = OptionalProfile.get();
         LocalIdentity.Profile profile = profileApi == null ? null : profileApi.getModel();
         String name = profile == null ? null : profile.getName();
         if (name != null && !name.isBlank()) {
            return name;
         }
      } catch (ReflectiveOperationException var4) {
      }

      String sessionName = this.minecraft.getUser().getName();
      return sessionName != null && !sessionName.isBlank() ? sessionName : FALLBACK_PLAYER_NAME;
   }

   private float follow(float speed) {
      return 1.0F - (float)Math.exp((double)(-this.deltaSeconds * speed));
   }

   private static long elapsedMs(long startedNanos) {
      return (System.nanoTime() - startedNanos) / 1000000L;
   }

   public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
      GuiRenderContext.setMatrix(new Matrix4f());
      GuiRenderContext.disableScissor();
      GuiRenderContext.resetOpacity();
      Vector2f screenMouse = ScreenProjection.transformPixelPosition((float)mouseX, (float)mouseY);
      Vector2f layoutMouse = this.toLayoutPosition(screenMouse);
      this.updateClock();
      this.accountOverlay.ГГ();
      this.hitRegions.clear();
      if (this.appearStartedNanos == 0L) {
         this.appearStartedNanos = System.nanoTime();
      }

      this.renderBackground(screenMouse);
      GuiRenderContext.setMatrix(this.layoutMatrix());
      float contentOpacity = this.accountOverlay.ЮУ();
      if (contentOpacity > 0.001F) {
         GuiRenderContext.setOpacity(255.0F * contentOpacity);

         try {
            this.renderHeader();
            this.renderButtons(layoutMouse.x, layoutMouse.y);
         } finally {
            GuiRenderContext.resetOpacity();
         }
      }

      this.accountOverlay.Ю(graphics, layoutMouse.x, layoutMouse.y, this.mainColor(), this.appear(2));
      GuiRenderContext.setMatrix(new Matrix4f());
   }

   private void drawLeft(SdfFont font, String text, float x, float centerY, float size, int color) {
      GuiRenderContext.drawStyledText(font, text, x, GuiRenderContext.getCenteredY(font, centerY, size), size, color, 0.0F, 0.5F, 1.0F);
   }

   void resumeFromOverlay() {
      this.resumingFromOverlay = true;
   }

   private void renderShade(float width, float height) {
      float shadeWidth = width * 0.47F;
      float remainingOpacity = 1.0F;

      for (int layer = 72; layer >= 1; layer--) {
         float progress = ((float)layer - 0.5F) / 72.0F;
         float targetOpacity = 1.0F - shade(progress);
         int alpha = Math.round(clamp(1.0F - targetOpacity / remainingOpacity, 0.0F, 1.0F) * 255.0F);
         if (alpha > 0) {
            remainingOpacity *= 1.0F - (float)alpha / 255.0F;
            GuiRenderContext.drawRoundedRect(0.0F, 0.0F, shadeWidth * (float)layer / 72.0F, height, 0.0F, alpha << 24);
         }
      }
   }

   public boolean isPauseScreen() {
      return false;
   }

   private void renderHeader() {
      SdfFont var1 = SdfFonts.mainMenuInter();
      float var2 = this.appear(0);
      float var3 = 346.0F + slide(var2);
      String var4 = хЙС;
      float var5 = var3 + 23.4F;
      float var6 = (float)(System.nanoTime() % 2000000000L) / 2.0E9F;
      float var7 = 0.5F - 0.5F * (float)Math.cos(Math.PI * (double)var6);
      int var8 = ColorUtils.lerpRgbaVector(-2298625, -1, 0.65F);
      GuiRenderContext.drawShinyText(var1, var4, 96.0F, GuiRenderContext.getCenteredY(var1, var5, 16.0F), 16.0F, applyOpacity(-2298625, var2), var8, var7);
      this.renderBadgeHat(var1, var5, var2);
      float var9 = this.appear(1);
      this.drawLeft(var1, Localization.translate(хЙI), 96.0F, 404.0F + slide(var9), 34.0F, applyOpacity(-1, var9));
      float var10 = this.appear(2);
      this.drawLeft(var1, this.playerName() + ".", 96.0F, 444.0F + slide(var10), 34.0F, applyOpacity(-1, var10));
      float var11 = this.appear(3);
      float var12 = 484.0F + slide(var11);
      this.drawLeft(var1, Localization.translate(хФа), 96.0F, var12, 12.0F, applyOpacity(-1929379841, var11));
      this.drawLeft(var1, Localization.translate(хФП), 96.0F, var12 + 17.0F, 12.0F, applyOpacity(-1929379841, var11));
   }

   protected void extractBlurredBackground(GuiGraphics graphics) {
   }

   protected void extractMenuBackground(GuiGraphics graphics, int left, int top, int right, int bottom) {
   }

   public boolean mouseScrolled(double x, double y, double horizontal, double vertical) {
      Vector2f position = this.toLayoutPosition(ScreenProjection.guiToPixels(x, y));
      return this.accountOverlay.Е(position.x, position.y, vertical) ? true : super.mouseScrolled(x, y, horizontal, vertical);
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      return this.mouseClickedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 1, 0), false);
   }

   public boolean mouseClickedOriginalCompat(MouseButtonEvent event, boolean doubleClick) {
      Vector2f position = this.toLayoutPosition(ScreenProjection.guiToPixels(event.x(), event.y()));
      if (this.accountOverlay.Я(position.x, position.y, event.button())) {
         return true;
      } else if (event.button() != 0) {
         return false;
      } else {
         for (int index = this.hitRegions.size() - 1; index >= 0; index--) {
            DimasikMainMenuScreen.MenuHitRegion region = this.hitRegions.get(index);
            if (contains((double)position.x, (double)position.y, region.x, region.y, region.w, region.h)) {
               switch (region.action) {
                  case SINGLEPLAYER:
                     this.minecraft.setScreen(new SelectWorldScreen(this));
                     break;
                  case MULTIPLAYER:
                     this.minecraft.setScreen(new JoinMultiplayerScreen(this));
                     break;
                  case ALT_MANAGER:
                     this.accountOverlay.Гк();
                     break;
                  case SETTINGS:
                     this.minecraft.setScreen(new OptionsScreen(this, this.minecraft.options, this.minecraft.level != null));
                     break;
                  case REPLAYS:
                     this.openReplayViewer();
                     break;
                  case QUIT:
                     this.minecraft.stop();
               }

               return true;
            }
         }

         return false;
      }
   }

   protected void init() {
      if (this.resumingFromOverlay) {
         this.resumingFromOverlay = false;
         this.previousFrameNanos = System.nanoTime();
      } else {
         this.appearStartedNanos = 0L;
         this.previousFrameNanos = System.nanoTime();

         for (int index = 0; index < this.hoverProgress.length; index++) {
            this.hoverProgress[index] = index == 0 ? 1.0F : 0.0F;
         }

         this.accountOverlay.ГЦ();
      }
   }

   private static int applyOpacity(int color, float opacity) {
      int alpha = color >>> 24 & 0xFF;
      int scaledAlpha = Math.round((float)alpha * clamp(opacity, 0.0F, 1.0F));
      return color & 16777215 | scaledAlpha << 24;
   }

   private static int mixColor(int from, int to, float progress) {
      progress = clamp(progress, 0.0F, 1.0F);
      int alpha = Math.round((float)(from >>> 24 & 0xFF) + (float)((to >>> 24 & 0xFF) - (from >>> 24 & 0xFF)) * progress);
      int red = Math.round((float)(from >>> 16 & 0xFF) + (float)((to >>> 16 & 0xFF) - (from >>> 16 & 0xFF)) * progress);
      int green = Math.round((float)(from >>> 8 & 0xFF) + (float)((to >>> 8 & 0xFF) - (from >>> 8 & 0xFF)) * progress);
      int blue = Math.round((float)(from & 0xFF) + (float)((to & 0xFF) - (from & 0xFF)) * progress);
      return alpha << 24 | red << 16 | green << 8 | blue;
   }

   private static float clamp(float value, float min, float max) {
      return Math.max(min, Math.min(max, value));
   }

   private float appear(int index) {
      long elapsed = elapsedMs(this.appearStartedNanos) - (long)index * 55L;
      return power3Out(clamp((float)elapsed / 650.0F, 0.0F, 1.0F));
   }

   @Override
   public boolean charTyped(char codePoint, int modifiers) {
      return this.charTypedOriginalCompat(new sg.ec.compat.CharacterEvent(codePoint, modifiers));
   }

   public boolean charTypedOriginalCompat(CharacterEvent event) {
      return this.accountOverlay.Ю(event) ? true : super.charTyped((char) event.codepoint(), event.modifiers());
   }

   private float layoutScale() {
      float width = Math.max(1.0F, (float)this.minecraft.getWindow().getScreenWidth());
      float height = Math.max(1.0F, (float)this.minecraft.getWindow().getScreenHeight());
      return Math.min(width / 1920.0F, height / 1080.0F);
   }

   private static float shade(float progress) {
      float remaining = 1.0F - clamp(progress, 0.0F, 1.0F);
      float smooth = remaining * remaining * (3.0F - 2.0F * remaining);
      return 0.87F * smooth * (0.55F + 0.45F * remaining);
   }

   private static boolean contains(double x, double y, float left, float top, float width, float height) {
      return x >= (double)left && y >= (double)top && x <= (double)(left + width) && y <= (double)(top + height);
   }

   private void renderButtons(float mouseX, float mouseY) {
      float[][] bounds = new float[this.menuEntries.length][];
      float nextY = 526.0F;

      for (int layoutIndex = 0; layoutIndex < this.menuEntries.length; layoutIndex++) {
         DimasikMainMenuScreen.MenuEntry layoutEntry = this.menuEntries[layoutIndex];
         if (layoutEntry.action == DimasikMainMenuScreen.MenuAction.SETTINGS) {
            bounds[layoutIndex] = new float[]{96.0F, nextY, 216.0F, 37.0F};
         } else if (layoutEntry.action == DimasikMainMenuScreen.MenuAction.QUIT) {
            bounds[layoutIndex] = new float[]{323.0F, nextY, 117.0F, 37.0F};
            nextY += 48.0F;
         } else {
            bounds[layoutIndex] = new float[]{96.0F, nextY, 344.0F, 37.0F};
            nextY += 48.0F;
         }
      }

      int hoveredIndex = -1;

      for (int hitIndex = 0; hitIndex < this.menuEntries.length; hitIndex++) {
         float[] hitBounds = bounds[hitIndex];
         if (contains((double)mouseX, (double)mouseY, hitBounds[0], hitBounds[1], hitBounds[2], hitBounds[3])) {
            hoveredIndex = hitIndex;
         }
      }

      float followFactor = this.follow(14.0F);

      for (int hoverIndex = 0; hoverIndex < this.menuEntries.length; hoverIndex++) {
         boolean overlayActive = this.menuEntries[hoverIndex].action == DimasikMainMenuScreen.MenuAction.ALT_MANAGER && this.accountOverlay.method_37_423();
         this.hoverProgress[hoverIndex] = this.hoverProgress[hoverIndex]
            + ((hoverIndex != 0 && hoverIndex != hoveredIndex && !overlayActive ? 0.0F : 1.0F) - this.hoverProgress[hoverIndex]) * followFactor;
      }

      int accentColor = this.mainColor();
      int appearIndex = 0;

      for (int index = 0; index < this.menuEntries.length; index++) {
         DimasikMainMenuScreen.MenuEntry entry = this.menuEntries[index];
         float[] entryBounds = bounds[index];
         float progress = this.appear(4 + appearIndex);
         if (entry.action != DimasikMainMenuScreen.MenuAction.SETTINGS) {
            appearIndex++;
         }

         float x = entryBounds[0];
         float y = entryBounds[1] + slide(progress);
         float width = entryBounds[2];
         float hover = clamp(this.hoverProgress[index], 0.0F, 1.0F);
         int backgroundColor = index == 0 ? accentColor : mixColor(accentColor, -16777216, 0.3F);
         float highlightScale = index == 0 ? 1.0F : 0.6F;
         GuiRenderContext.drawBlur(x, y, width, 37.0F, 16.0F, 9.0F, applyOpacity(-1, progress));
         if (hover > 0.01F) {
            GuiRenderContext.drawShadow(x, y, width, 37.0F, 14.0F, applyOpacity(backgroundColor, 0.6F * highlightScale * hover * progress));
         }

         GuiRenderContext.drawRoundedRect(x, y, width, 37.0F, 9.0F, applyOpacity(-1206775017, 0.2F * progress));
         GuiRenderContext.drawRoundedRect(x, y, width, 37.0F, 9.0F, applyOpacity(backgroundColor, highlightScale * hover * progress));
         GuiRenderContext.drawOutline(x, y, width, 37.0F, 1.0F, 9.0F, applyOpacity(285212671, (1.0F - hover) * progress));
         int labelColor = applyOpacity(mixColor(-689642262, -1, hover), progress);
         int iconColor = applyOpacity(mixColor(-1329281844, -1, hover), progress);
         float centerY = y + 18.5F;
         this.drawLeft(SdfFonts.mainMenuInter(), Localization.translate(entry.label), x + 17.0F, centerY, 13.0F, labelColor);
         this.icon(entry.icon, x + width - 17.0F - 17.0F, centerY - 8.5F, 17.0F, iconColor);
         this.hitRegions.add(new DimasikMainMenuScreen.MenuHitRegion(entry.action, x, entryBounds[1], width, 37.0F));
      }
   }

   public DimasikMainMenuScreen() {
      super(Component.literal(SCREEN_TITLE));
   }

   private void renderBadgeHat(SdfFont font, float centerY, float opacity) {
      float glyphWidth = font.getRenderer().getWidth(хФР, 16.0F, 0.0F);
      float hatWidth = glyphWidth * 1.38F;
      float hatHeight = hatWidth * 0.6969697F;
      float x = 96.0F + glyphWidth * 0.5F + 0.5F;
      float y = centerY - GuiRenderContext.getCapHeight(font, 16.0F) * 0.5F + 1.7F;
      float windowWidth = Math.max(1.0F, (float)this.minecraft.getWindow().getScreenWidth());
      float windowHeight = Math.max(1.0F, (float)this.minecraft.getWindow().getScreenHeight());
      float ndcX = 2.0F * x / windowWidth - 1.0F;
      float ndcY = 1.0F - 2.0F * y / windowHeight;
      Matrix4f previousMatrix = this.layoutMatrix();
      GuiRenderContext.setMatrix(
         new Matrix4f(previousMatrix)
            .translate(ndcX, ndcY, 0.0F)
            .scale(1.0F, windowWidth / windowHeight, 1.0F)
            .rotateZ((float)Math.toRadians(10.0))
            .scale(1.0F, windowHeight / windowWidth, 1.0F)
            .translate(-ndcX, -ndcY, 0.0F)
      );

      try {
         GuiRenderContext.drawTexture(
            x - hatWidth * 0.87F, y - hatHeight * 0.82F, hatWidth, hatHeight, 0.0F, FULL_UV, applyOpacity(-1, opacity), BADGE_HAT_TEXTURE, FilterMode.LINEAR
         );
      } finally {
         GuiRenderContext.setMatrix(previousMatrix);
      }
   }

   private void openReplayViewer() {
      try {
         Class replayClass = Class.forName(REPLAY_API_CLASS);
         Class viewerClass = Class.forName(REPLAY_VIEWER_CLASS);
         Object viewer = viewerClass.getConstructor(replayClass).newInstance(replayClass.getField(REPLAY_INSTANCE_FIELD).get(null));
         viewerClass.getMethod(REPLAY_DISPLAY_METHOD).invoke(viewer);
      } catch (LinkageError | ReflectiveOperationException var4) {
         System.getLogger(DimasikMainMenuScreen.class.getName()).log(Level.ERROR, REPLAY_OPEN_ERROR, var4);
         this.minecraft
            .gui
            .setScreen(
               new AlertScreen(() -> this.minecraft.setScreen(this), Component.literal(REPLAY_ALERT_TITLE), Component.literal(REPLAY_ALERT_MESSAGE))
            );
      }
   }

   int mainColor() {
      return BACKGROUND.getAccentColor();
   }

   private Vector2f toLayoutPosition(Vector2f position) {
      float scale = this.layoutScale();
      return new Vector2f((position.x - this.layoutOffsetX()) / scale, (position.y - this.layoutOffsetY()) / scale);
   }

   private Matrix4f layoutMatrix() {
      float width = Math.max(1.0F, (float)this.minecraft.getWindow().getScreenWidth());
      float height = Math.max(1.0F, (float)this.minecraft.getWindow().getScreenHeight());
      float scale = this.layoutScale();
      float translateX = scale * (1.0F - 1920.0F / width);
      float translateY = scale * (1080.0F / height - 1.0F);
      return new Matrix4f().translate(translateX, translateY, 0.0F).scale(scale, scale, 1.0F);
   }

   private static DimasikMainMenuScreen.MenuEntry[] createMenuEntries() {
      ArrayList<DimasikMainMenuScreen.MenuEntry> entries = new ArrayList<>(
         List.of(
            new DimasikMainMenuScreen.MenuEntry(SINGLEPLAYER_LABEL, SINGLEPLAYER_ICON, DimasikMainMenuScreen.MenuAction.SINGLEPLAYER),
            new DimasikMainMenuScreen.MenuEntry(MULTIPLAYER_LABEL, MULTIPLAYER_ICON, DimasikMainMenuScreen.MenuAction.MULTIPLAYER),
            new DimasikMainMenuScreen.MenuEntry(ACCOUNTS_LABEL, ACCOUNTS_ICON, DimasikMainMenuScreen.MenuAction.ALT_MANAGER)
         )
      );
      if (FabricLoader.getInstance().isModLoaded(REPLAY_MOD_ID)) {
         entries.add(new DimasikMainMenuScreen.MenuEntry(REPLAYS_LABEL, REPLAYS_ICON, DimasikMainMenuScreen.MenuAction.REPLAYS));
      }

      entries.add(new DimasikMainMenuScreen.MenuEntry(SETTINGS_LABEL, SETTINGS_ICON, DimasikMainMenuScreen.MenuAction.SETTINGS));
      entries.add(new DimasikMainMenuScreen.MenuEntry(QUIT_LABEL, QUIT_ICON, DimasikMainMenuScreen.MenuAction.QUIT));
      return entries.toArray(DimasikMainMenuScreen.MenuEntry[]::new);
   }

   private static enum MenuAction {
      SINGLEPLAYER,
      MULTIPLAYER,
      ALT_MANAGER,
      SETTINGS,
      REPLAYS,
      QUIT;
   }

   private static record MenuEntry(String label, String icon, DimasikMainMenuScreen.MenuAction action) {
   }

   private static record MenuHitRegion(DimasikMainMenuScreen.MenuAction action, float x, float y, float w, float h) {
   }
}
