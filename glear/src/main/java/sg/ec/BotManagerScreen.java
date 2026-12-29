package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import sg.ec.compat.CharacterEvent;
import sg.ec.compat.KeyEvent;
import sg.ec.compat.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.joml.Vector2f;

public final class BotManagerScreen extends Screen {
   private static final float фД = 780.0F;
   private static final float фШ = 0.0F;
   private static final float фР = 0.0F;
   private static final float фз = 0.0F;
   private static final float фр = 0.0F;
   private final Screen previousScreen;
   private final BotManagerPanel controller;
   private final TimedAnimation searchFocusAnimation = new TimedAnimation(0.0F, 8.0F, DoubleEasings.CUBIC_OUT);
   private String searchText = "";
   private boolean searchFocused;
   private boolean searchSelected;
   private float panelX;
   private float panelY;
   private float scale = 1.0F;
   private float introProgress;
   private long lastFrameNanos;
   private static final String аеы = new String("Bots");
   private static final float аеш = 8.0F;
   private static final float аец = 0.1F;
   private static final float аМЕ = 24.0F;
   private static final float аМЗ = 780.0F;
   private static final float аМН = 24.0F;
   private static final float аМЩ = 516.0F;
   private static final float аМа = 780.0F;
   private static final float аМс = 0.5F;
   private static final float аМх = 516.0F;
   private static final float аМ必 = 0.5F;
   private static final float аМП = 0.016666668F;
   private static final float аМф = 1.0E9F;
   private static final float аМл = 0.1F;
   private static final float аМД = 0.2F;
   private static final double аМШ = 3.0;
   private static final float аМР = 780.0F;
   private static final float аМз = 516.0F;
   private static final float аМр = 255.0F;
   private static final float аМГ = 780.0F;
   private static final float аМт = 516.0F;
   private static final float аМА = 24.0F;
   private static final float аМг = 780.0F;
   private static final float аМЖ = 516.0F;
   private static final float аМЭ = 22.0F;
   private static final float аМЙ = 20.0F;
   private static final float аМФ = 780.0F;
   private static final float аМЮ = 516.0F;
   private static final float аМъ = 20.0F;
   private static final float аМЛ = 780.0F;
   private static final float аМO = 516.0F;
   private static final float аМТ = 20.0F;
   private static final float аМЧ = 16.0F;
   private static final float аМв = 64.0F;
   private static final float аМж = 748.0F;
   private static final float аМщ = 780.0F;
   private static final float аМ7 = 516.0F;
   private static final String аМl = new String("P");
   private static final float аМо = 23.0F;
   private static final float аМЪ = 25.0F;
   private static final String аМй = new String("Client /");
   private static final float аМЯ = 49.0F;
   private static final float аМЦ = 27.0F;
   private static final float аМ4 = 112.0F;
   private static final float аМя = 25.0F;
   private static final float аМ5 = 17.0F;
   private static final String аМэ = new String("Bots");
   private static final float аМ2 = 136.0F;
   private static final float аМ6 = 27.0F;
   private static final float аМ8 = 255.0F;
   private static final float аМю = 0.18F;
   private static final float аМм = 0.08F;
   private static final float аМь = 0.001F;
   private static final float аМи = 264.0F;
   private static final float аМе = 20.0F;
   private static final float аММ = 372.0F;
   private static final float аМч = 30.0F;
   private static final float аМп = 9.0F;
   private static final float аМЫ = 0.13F;
   private static final float аМ诶 = 264.0F;
   private static final float аМБ = 20.0F;
   private static final float аМ西 = 372.0F;
   private static final float аМК = 30.0F;
   private static final float аМ弟 = 22.0F;
   private static final float аМО = 9.0F;
   private static final float аМВ = 264.0F;
   private static final float аМЬ = 20.0F;
   private static final float аМУ = 372.0F;
   private static final float аМб = 30.0F;
   private static final float аМС = 9.0F;
   private static final float аМд = 264.0F;
   private static final float аМИ = 20.0F;
   private static final float аМ9 = 372.0F;
   private static final float аМк = 30.0F;
   private static final float аМ3 = 9.0F;
   private static final String аМ衣 = new String("t");
   private static final float аМХ = 264.0F;
   private static final float аМ1 = 11.0F;
   private static final float аМн = 29.0F;
   private static final String аМ_ = new String("CTRL F");
   private static final float аМ0 = 588.0F;
   private static final float аМу = 31.0F;
   private static final float аМI = 264.0F;
   private static final float аМы = 30.0F;
   private static final float аМш = 23.0F;
   private static final float аМц = 282.0F;
   private static final float ачЕ = 24.0F;
   private static final float ачЗ = 372.0F;
   private static final float ачН = 98.0F;
   private static final float ачЩ = 296.0F;
   private static final float ача = 26.0F;
   private static final float ачс = 18.0F;
   private static final float ачх = 0.22F;
   private static final String ач必 = new String("Поиск по нику или серверу...");
   private static final String ачП = new String("Search nickname or server...");
   private static final float ачф = 29.0F;
   private static final long ачл = 1000L;
   private static final long ачД = 550L;
   private static final float ачШ = 27.0F;
   private static final float ачР = 16.0F;
   private static final float ачз = 0.5F;
   private static final float ачр = 652.0F;
   private static final float ачГ = 20.0F;
   private static final float ачт = 112.0F;
   private static final float ачА = 30.0F;
   private static final float ачг = 652.0F;
   private static final float ачЖ = 20.0F;
   private static final float ачЭ = 112.0F;
   private static final float ачЙ = 30.0F;
   private static final float ачФ = 8.0F;
   private static final float ачЮ = 0.6F;
   private static final String ачъ = new String("‹");
   private static final float ачЛ = 662.0F;
   private static final float ачO = 24.0F;
   private static final String ачТ = new String("Назад");
   private static final String ачЧ = new String("Back");
   private static final float ачв = 682.0F;
   private static final float ачж = 28.0F;
   private static final String ачщ = new String("ESC");
   private static final float ач7 = 735.0F;
   private static final float ачl = 31.0F;
   private static final float ачо = 652.0F;
   private static final float ачЪ = 20.0F;
   private static final float ачй = 112.0F;
   private static final float ачЯ = 30.0F;
   private static final float ачЦ = 264.0F;
   private static final float ач4 = 20.0F;
   private static final float ачя = 372.0F;
   private static final float ач5 = 30.0F;
   private static final String ачэ = new String("[\\p{Cntrl}§]");
   private static final float ач2 = 390.0F;
   private static final float ач6 = 258.0F;

   private void appendSearch(String text) {
      if (this.searchSelected) {
         this.searchText = "";
      }

      this.searchSelected = false;
      String sanitized = text.replaceAll(ачэ, "");
      int remainingCodepoints = 64 - this.searchText.codePointCount(0, this.searchText.length());
      int appendCodepoints = Math.min(remainingCodepoints, sanitized.codePointCount(0, sanitized.length()));
      this.searchText = this.searchText + sanitized.substring(0, sanitized.offsetByCodePoints(0, appendCodepoints));
   }

   public BotManagerScreen(Screen previousScreen, BotManagerPanel controller) {
      super(Component.literal(аеы));
      this.previousScreen = previousScreen;
      this.controller = controller;
      controller.弟у();
      controller.Ч("");
   }

   private Vector2f mouse(double mouseX, double mouseY) {
      Vector2f pixelMouse = ScreenProjection.guiToPixels(mouseX, mouseY);
      float centerX = this.panelX + 390.0F;
      float centerY = this.panelY + 258.0F;
      return new Vector2f(centerX + (pixelMouse.x - centerX) / this.scale, centerY + (pixelMouse.y - centerY) / this.scale);
   }

   private boolean inside(Vector2f mouse, float x, float y, float width, float height) {
      return ScreenProjection.containsPoint(
         (double)mouse.x, (double)mouse.y, (double)(this.panelX + x), (double)(this.panelY + y), (double)width, (double)height
      );
   }

   private void layout() {
      float screenWidth = (float)this.minecraft.getWindow().getScreenWidth();
      float screenHeight = (float)this.minecraft.getWindow().getScreenHeight();
      this.scale = Math.max(0.1F, Math.min(ClickGuiConfig.getScale(), Math.min((screenWidth - 24.0F) / 780.0F, (screenHeight - 24.0F) / 516.0F)));
      this.panelX = (screenWidth - 780.0F) * 0.5F;
      this.panelY = (screenHeight - 516.0F) * 0.5F;
   }

   public boolean isPauseScreen() {
      return false;
   }

   @Override
   public boolean keyPressed(int keyCode, int scancode, int modifiers) {
      return this.keyPressedOriginalCompat(new sg.ec.compat.KeyEvent(keyCode, scancode, 1, modifiers));
   }

   public boolean keyPressedOriginalCompat(KeyEvent event) {
      int key = event.key();
      boolean controlDown = (event.modifiers() & 2) != 0;
      if (this.controller.Жч()) {
         return this.controller.弟(key, event.modifiers());
      } else if (controlDown && key == 70) {
         this.controller.弟З();
         this.searchFocused = true;
         this.searchSelected = !this.searchText.isEmpty();
         return true;
      } else if (!this.searchFocused) {
         if (this.controller.弟(key, event.modifiers())) {
            return true;
         } else if (key == 256) {
            this.onClose();
            return true;
         } else {
            return super.keyPressed(event.key(), event.scancode(), event.modifiers());
         }
      } else {
         if (key == 256 || key == 257 || key == 335) {
            this.searchFocused = this.searchSelected = false;
         } else if (controlDown && key == 65) {
            this.searchSelected = !this.searchText.isEmpty();
         } else if (controlDown && key == 86) {
            this.appendSearch(this.minecraft.keyboardHandler.getClipboard());
         } else if (key == 261 || key == 259) {
            this.searchText = !this.searchSelected && key != 261 && !this.searchText.isEmpty()
               ? this.searchText.substring(0, this.searchText.offsetByCodePoints(this.searchText.length(), -1))
               : "";
            this.searchSelected = false;
         }

         return true;
      }
   }

   public void extractBackground(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
      this.minecraft.gui.hud.extractDeferredSubtitles();
   }

   public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
      long nowNanos = System.nanoTime();
      float deltaSeconds = this.lastFrameNanos == 0L ? 0.016666668F : Math.clamp((float)(nowNanos - this.lastFrameNanos) / 1.0E9F, 0.0F, 0.1F);
      this.lastFrameNanos = nowNanos;
      this.introProgress = Math.min(1.0F, this.introProgress + deltaSeconds / 0.2F);
      float opacity = 1.0F - (float)Math.pow((double)(1.0F - this.introProgress), 3.0);
      this.layout();
      Vector2f mouse = this.mouse((double)mouseX, (double)mouseY);
      GuiRenderContext.clearTransform();
      GuiRenderContext.disableScissor();
      ScreenProjection.scaleAroundRect(this.panelX, this.panelY, 780.0F, 516.0F, this.scale);
      GuiRenderContext.setOpacity(opacity * 255.0F);

      try {
         GuiRenderContext.drawShadow(this.panelX, this.panelY, 780.0F, 516.0F, 24.0F, color(ThemeColorRole.SHADOW));
         if (ClickGuiConfig.getQuality() > 0) {
            GuiRenderContext.drawBlur(this.panelX, this.panelY, 780.0F, 516.0F, 22.0F, 20.0F, -1);
         }

         GuiRenderContext.drawRoundedRect(this.panelX, this.panelY, 780.0F, 516.0F, 20.0F, color(ThemeColorRole.BACKGROUND));
         GuiRenderContext.drawOutline(this.panelX, this.panelY, 780.0F, 516.0F, 1.0F, 20.0F, color(ThemeColorRole.OUTLINE));
         GuiRenderContext.drawRoundedRect(this.panelX + 16.0F, this.panelY + 64.0F, 748.0F, 1.0F, 0.0F, color(ThemeColorRole.LINE));
         this.renderHeader(mouse);
         this.controller.Ч(this.searchText);
         this.controller.弟(graphics, mouse.x, mouse.y, this.panelX, this.panelY, 780.0F, 516.0F);
      } finally {
         GuiRenderContext.disableScissor();
         GuiRenderContext.resetOpacity();
         GuiRenderContext.clearTransform();
      }
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
      Vector2f mouse = this.mouse(mouseX, mouseY);
      return this.controller.й(mouse.x, mouse.y, vertical);
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      return this.mouseClickedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 1, 0), false);
   }

   public boolean mouseClickedOriginalCompat(MouseButtonEvent event, boolean doubleClick) {
      this.layout();
      Vector2f mouse = this.mouse(event.x(), event.y());
      if (this.controller.Жч()) {
         return this.controller.Ъ(mouse.x, mouse.y, event.button());
      } else {
         if (event.button() == 0) {
            if (this.inside(mouse, 652.0F, 20.0F, 112.0F, 30.0F)) {
               ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.BUTTON);
               this.onClose();
               return true;
            }

            this.searchFocused = this.inside(mouse, 264.0F, 20.0F, 372.0F, 30.0F);
            this.searchSelected = false;
            if (this.searchFocused) {
               this.controller.弟З();
               return true;
            }
         }

         return this.controller.Ъ(mouse.x, mouse.y, event.button());
      }
   }

   protected void init() {
      this.layout();
   }

   @Override
   public boolean charTyped(char codePoint, int modifiers) {
      return this.charTypedOriginalCompat(new sg.ec.compat.CharacterEvent(codePoint, modifiers));
   }

   public boolean charTypedOriginalCompat(CharacterEvent event) {
      if (this.controller.Жч()) {
         return this.controller.х(event.codepointAsString());
      } else if (this.searchFocused) {
         this.appendSearch(event.codepointAsString());
         return true;
      } else {
         return this.controller.х(event.codepointAsString());
      }
   }

   private void text(String text, float x, float y, int fontSize, int color) {
      GuiRenderContext.drawText(SdfFonts.medium(), text, this.panelX + x, this.panelY + y, fontSize, color);
   }

   public void onClose() {
      this.minecraft.setScreen(this.previousScreen);
   }

   private void renderHeader(Vector2f mouse) {
      GuiRenderContext.drawText(SdfFonts.icons(), аМl, this.panelX + 23.0F, this.panelY + 25.0F, 17, color(ThemeColorRole.MAIN));
      this.text(аМй, 49.0F, 27.0F, 13, color(ThemeColorRole.DEACTIVE_TEXT));
      BotManagerPanel.弟(this.panelX + 112.0F, this.panelY + 25.0F, 17.0F, color(ThemeColorRole.MAIN));
      this.text(аМэ, 136.0F, 27.0F, 13, color(ThemeColorRole.ACTIVE_TEXT));
      this.searchFocusAnimation.update(this.searchFocused ? 1.0F : 0.0F);
      float focusProgress = Math.clamp(this.searchFocusAnimation.getValue(), 0.0F, 1.0F);
      float themeOpacity = ThemeEditor.method_37(ThemeColorRole.BACKGROUND) / 255.0F;
      int backgroundColor = ColorUtils.withOpacity(color(ThemeColorRole.BACKGROUND), themeOpacity * (0.18F + focusProgress * 0.08F));
      if (focusProgress > 0.001F) {
         GuiRenderContext.drawShadow(
            this.panelX + 264.0F, this.panelY + 20.0F, 372.0F, 30.0F, 9.0F, ColorUtils.withOpacity(color(ThemeColorRole.MAIN), 0.13F * focusProgress)
         );
      }

      GuiRenderContext.drawBlur(this.panelX + 264.0F, this.panelY + 20.0F, 372.0F, 30.0F, 22.0F, 9.0F, -1);
      GuiRenderContext.drawRoundedRect(this.panelX + 264.0F, this.panelY + 20.0F, 372.0F, 30.0F, 9.0F, backgroundColor);
      GuiRenderContext.drawOutline(
         this.panelX + 264.0F,
         this.panelY + 20.0F,
         372.0F,
         30.0F,
         1.0F,
         9.0F,
         ColorUtils.lerpRgbaVector(color(ThemeColorRole.OUTLINE), color(ThemeColorRole.MAIN), focusProgress)
      );
      int iconColor = ColorUtils.lerpRgbaVector(color(ThemeColorRole.DEACTIVE_TEXT), color(ThemeColorRole.ACTIVE_TEXT), focusProgress);
      GuiRenderContext.drawText(SdfFonts.icons(), аМ衣, this.panelX + 264.0F + 11.0F, this.panelY + 29.0F, 12, iconColor);
      this.text(аМ_, 588.0F, 31.0F, 9, color(ThemeColorRole.SUR_TEXT));
      GuiRenderContext.pushScissor(this.panelX + 264.0F + 30.0F, this.panelY + 23.0F, 282.0F, 24.0F);

      try {
         float textWidth = GuiRenderContext.getTextWidth(SdfFonts.medium(), this.searchText, 12);
         float scrollOffset = Math.max(0.0F, textWidth - 372.0F + 98.0F);
         float textX = 296.0F - scrollOffset;
         if (this.searchSelected && !this.searchText.isEmpty()) {
            GuiRenderContext.drawRoundedRect(
               this.panelX + textX - 1.0F, this.panelY + 26.0F, textWidth + 2.0F, 18.0F, 2.0F, ColorUtils.withOpacity(color(ThemeColorRole.MAIN), 0.22F)
            );
         }

         this.text(
            this.searchText.isEmpty() ? Localization.choose(ач必, ачП) : this.searchText,
            textX,
            29.0F,
            12,
            color(this.searchText.isEmpty() ? ThemeColorRole.DEACTIVE_TEXT : ThemeColorRole.ACTIVE_TEXT)
         );
         if (this.searchFocused && !this.searchSelected && System.currentTimeMillis() % 1000L < 550L) {
            GuiRenderContext.drawRoundedRect(this.panelX + textX + textWidth, this.panelY + 27.0F, 1.0F, 16.0F, 0.5F, color(ThemeColorRole.MAIN));
         }
      } finally {
         GuiRenderContext.popScissor();
      }

      boolean backHovered = !this.controller.Жч() && this.inside(mouse, 652.0F, 20.0F, 112.0F, 30.0F);
      GuiRenderContext.drawRoundedRect(
         this.panelX + 652.0F, this.panelY + 20.0F, 112.0F, 30.0F, 8.0F, ColorUtils.withOpacity(color(ThemeColorRole.SELECTED), backHovered ? 1.0F : 0.6F)
      );
      this.text(ачъ, 662.0F, 24.0F, 18, color(ThemeColorRole.MAIN));
      this.text(Localization.choose(ачТ, ачЧ), 682.0F, 28.0F, 12, color(ThemeColorRole.ACTIVE_TEXT));
      this.text(ачщ, 735.0F, 31.0F, 9, color(ThemeColorRole.SUR_TEXT));
   }

   public void removed() {
      this.controller.弟у();
      super.removed();
   }

   private static int color(ThemeColorRole role) {
      return ThemeEditor.Я(role);
   }
}
