package sg.ec;

import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;
import sg.ec.render.HudModule;

/**
 * Watermark-styled (Darkness 100) collapsible HUD element dock shown in the
 * bottom-right corner while ChatScreen is open. Remembers its expanded state
 * across chat open/close cycles.
 */
final class HudQuickDock implements MinecraftAccess {
   private static final Identifier ICON_ATLAS = ResourceIdentifiers.image("hud/dock_icons");
   private static final int ICON_COUNT = 10;
   private static final float ICON_UV_WIDTH = 1.0F / ICON_COUNT;

   private static final int FALLBACK_RGB = 0x101218;
   private static final int WHITE = 0xFFFFFFFF;
   private static final int DIM_ICON = 0x7AFFFFFF;
   private static final int HOVER_OFF_ICON = 0xC8FFFFFF;
   private static final int BORDER_IDLE = 0x26FFFFFF;

   // Dimensions in pixels scaled by dockScale (matched to Watermark / Keybinds visual weight).
   private static final float TOGGLE_SIZE = 38.0F;
   private static final float TOGGLE_ICON_SIZE = 18.0F;
   private static final float TOGGLE_RADIUS = 11.0F;
   private static final float BAR_GAP = 8.0F;
   private static final float BAR_PAD_X = 6.0F;
   private static final float BAR_PAD_Y = 4.0F;
   private static final float BAR_HEIGHT = 38.0F;
   private static final float BAR_RADIUS = 11.0F;
   private static final float SLOT_SIZE = 30.0F;
   private static final float SLOT_GAP = 4.0F;
   private static final float SLOT_RADIUS = 8.0F;
   private static final float SLOT_ICON_SIZE = 18.0F;
   private static final float RIGHT_MARGIN = 12.0F;
   private static final float TOOLTIP_GAP = 8.0F;
   private static final float TOOLTIP_PAD_X = 10.0F;
   private static final float TOOLTIP_HEIGHT = 24.0F;
   private static final float TOOLTIP_RADIUS = 8.0F;
   private static final int TOOLTIP_FONT_SIZE = 11;
   private static final String TOGGLE_TOOLTIP = "Интерфейсы HUD";

   private static final DockItem[] ITEMS = new DockItem[]{
      new DockItem("Горячие клавиши", 1),
      new DockItem("Логотип", 2),
      new DockItem("ArrayList", 3),
      new DockItem("Активные зелья", 4),
      new DockItem("Персонал", 5),
      new DockItem("Информация о цели", 6),
      new DockItem("Кол-во тотемов", 7),
      new DockItem("Скорость", 8),
      new DockItem("Уведомления", 9)
   };

   // Persistent across chat open/close cycles as requested.
   private boolean expanded;
   private boolean lastChatOpen;
   private int hoveredIndex = -2; // -2 none, -1 toggle button, 0..N-1 item slot
   private int tooltipIndex = -2;

   private final TimedAnimation chatAnim = new TimedAnimation(0.0F, 13.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation expandAnim = new TimedAnimation(0.0F, 13.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation toggleHoverAnim = new TimedAnimation(0.0F, 16.0F);
   private final TimedAnimation tooltipAnim = new TimedAnimation(0.0F, 16.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation[] slotHoverAnims = new TimedAnimation[ITEMS.length];
   private final TimedAnimation[] slotActiveAnims = new TimedAnimation[ITEMS.length];

   private final Matrix4f renderMatrix = new Matrix4f();
   private final Vector4f radii = new Vector4f();
   private final Vector4f uv = new Vector4f();
   private final Vector4i color = new Vector4i();
   private final SdfFont[] fonts = new SdfFont[1];

   // Cached layout geometry for accurate hit testing.
   private float scale = 1.0F;
   private float toggleX, toggleY, toggleSize;
   private float barFullWidth, barHeight, barRight, barY;
   private float slotSize, slotGap, barPadX, barPadY;
   private float screenWidth, screenHeight;

   HudQuickDock() {
      for (int i = 0; i < ITEMS.length; i++) {
         this.slotHoverAnims[i] = new TimedAnimation(0.0F, 16.0F);
         this.slotActiveAnims[i] = new TimedAnimation(0.0F, 14.0F);
      }
   }

   void onChatClosed() {
      this.hoveredIndex = -2;
      this.lastChatOpen = false;
      this.tooltipAnim.reset(0.0F);
   }

   void onHudDisabled() {
      this.hoveredIndex = -2;
      this.lastChatOpen = false;
      this.chatAnim.reset(0.0F);
      this.tooltipAnim.reset(0.0F);
   }

   boolean isPointInside(float mouseX, float mouseY) {
      if (!this.lastChatOpen || this.chatAnim.getValue() <= 0.05F) {
         return false;
      }
      if (hitRect(mouseX, mouseY, this.toggleX, this.toggleY, this.toggleSize, this.toggleSize)) {
         return true;
      }
      float open = this.expandAnim.getValue();
      if (open > 0.02F) {
         float currentWidth = this.barFullWidth * open;
         float currentX = this.barRight - currentWidth;
         return hitRect(mouseX, mouseY, currentX, this.barY, currentWidth, this.barHeight);
      }
      return false;
   }

   boolean mouseClicked(float mouseX, float mouseY, int button) {
      if (!this.lastChatOpen || button != 0 || this.chatAnim.getValue() <= 0.05F) {
         return false;
      }
      this.updateGeometry();

      if (hitRect(mouseX, mouseY, this.toggleX, this.toggleY, this.toggleSize, this.toggleSize)) {
         this.expanded = !this.expanded;
         return true;
      }

      float open = this.expandAnim.getValue();
      if (this.expanded && open > 0.2F) {
         float currentWidth = this.barFullWidth * open;
         float currentX = this.barRight - currentWidth;
         if (hitRect(mouseX, mouseY, currentX, this.barY, currentWidth, this.barHeight)) {
            int slot = this.findSlotAt(mouseX, mouseY, currentX);
            if (slot >= 0) {
               this.toggleElement(ITEMS[slot].optionName);
            }
            return true;
         }
      }
      return false;
   }

   void render(boolean chatOpen, float mouseX, float mouseY) {
      this.lastChatOpen = chatOpen;
      this.chatAnim.update(chatOpen ? 1.0F : 0.0F);
      float visibility = this.chatAnim.getValue();
      if (!chatOpen && visibility <= 0.005F) {
         return;
      }

      HudModule hud = DimasikClient.getInstance().getManagers().getModules().getHud();
      if (hud == null) {
         return;
      }
      MultiToggleSetting elements = hud.getElementsSetting();
      this.updateGeometry();
      this.expandAnim.update(this.expanded ? 1.0F : 0.0F);
      float open = this.expandAnim.getValue();
      float barWidth = this.barFullWidth * open;
      float barX = this.barRight - barWidth;

      // Update hover target only while chat is actually open.
      int newHover = -2;
      if (chatOpen) {
         if (hitRect(mouseX, mouseY, this.toggleX, this.toggleY, this.toggleSize, this.toggleSize)) {
            newHover = -1;
         } else if (open > 0.2F && hitRect(mouseX, mouseY, barX, this.barY, barWidth, this.barHeight)) {
            int slot = this.findSlotAt(mouseX, mouseY, barX);
            if (slot >= 0) {
               newHover = slot;
            }
         }
      }
      this.hoveredIndex = newHover;
      if (newHover != -2) {
         this.tooltipIndex = newHover;
      }
      this.toggleHoverAnim.update(newHover == -1 ? 1.0F : 0.0F);
      this.tooltipAnim.update(newHover != -2 ? 1.0F : 0.0F);
      for (int i = 0; i < ITEMS.length; i++) {
         this.slotHoverAnims[i].update(newHover == i ? 1.0F : 0.0F);
         this.slotActiveAnims[i].update(elements.isSelected(ITEMS[i].optionName) ? 1.0F : 0.0F);
      }

      SdfFont font = MessengerFonts.get(600);
      this.fonts[0] = font;
      GpuTextureView atlas = MC.getTextureManager().getTexture(ICON_ATLAS).getTextureView();
      int accent = ColorUtils.animatedAccent(0) | 0xFF000000;
      float s = this.scale;
      float slideY = (1.0F - visibility) * 14.0F * s;
      float drawToggleY = this.toggleY + slideY;
      float drawBarY = this.barY + slideY;

      // Compute tooltip geometry before backdrop begin so its pill shares the single snapshot pass.
      float tipAlpha = visibility * this.tooltipAnim.getValue();
      String tipText = null;
      boolean tipHasDot = false;
      boolean tipActive = false;
      float tipX = 0.0F, tipY = 0.0F, tipW = 0.0F, tipH = 0.0F;
      int tipFontSize = Math.max(8, Math.round(TOOLTIP_FONT_SIZE * s));
      float dotSize = 5.0F * s;
      float dotGap = 6.0F * s;
      if (tipAlpha > 0.01F && this.tooltipIndex != -2) {
         if (this.tooltipIndex == -1) {
            tipText = TOGGLE_TOOLTIP;
         } else {
            DockItem item = ITEMS[this.tooltipIndex];
            tipText = item.optionName;
            tipHasDot = true;
            tipActive = elements.isSelected(item.optionName);
         }
         float textW = font.getRenderer().getWidth(tipText, (float)tipFontSize, 0.0F);
         float padX = TOOLTIP_PAD_X * s;
         tipW = textW + padX * 2.0F + (tipHasDot ? dotSize + dotGap : 0.0F);
         tipH = TOOLTIP_HEIGHT * s;
         float anchorCenterX = this.tooltipIndex == -1
            ? this.toggleX + this.toggleSize * 0.5F
            : this.getSlotLeft(this.tooltipIndex, barX) + this.slotSize * 0.5F;
         float margin = 6.0F * s;
         tipX = Math.clamp(anchorCenterX - tipW * 0.5F, margin, Math.max(margin, this.screenWidth - tipW - margin));
         float lift = (1.0F - this.tooltipAnim.getValue()) * 4.0F * s;
         tipY = drawToggleY - tipH - TOOLTIP_GAP * s + lift;
      }

      // Compute combined backdrop bounds (toggle + expanded bar + optional tooltip).
      float minX = this.toggleX;
      float minY = drawToggleY;
      float maxX = this.toggleX + this.toggleSize;
      float maxY = drawToggleY + this.toggleSize;
      if (open > 0.01F && barWidth > 2.0F) {
         minX = Math.min(minX, barX);
         minY = Math.min(minY, drawBarY);
         maxX = Math.max(maxX, this.barRight);
         maxY = Math.max(maxY, drawBarY + this.barHeight);
      }
      if (tipText != null) {
         minX = Math.min(minX, tipX);
         minY = Math.min(minY, tipY);
         maxX = Math.max(maxX, tipX + tipW);
         maxY = Math.max(maxY, tipY + tipH);
      }

      GuiRenderContext.setMatrix(this.renderMatrix.identity());
      GuiRenderContext.resetOpacity();
      GuiDrawing.flushPending();
      boolean shader = WatermarkBackdrop.begin(
         0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, accent, minX, minY, maxX, maxY
      );

      float toggleRadius = TOGGLE_RADIUS * s;
      float barRadius = BAR_RADIUS * s;
      float tipRadius = TOOLTIP_RADIUS * s;

      // 1) Draw Darkness-100 backdrop panels.
      shader = this.drawBackdropPanel(shader, this.toggleX, drawToggleY, this.toggleSize, this.toggleSize, toggleRadius, visibility);
      if (open > 0.01F && barWidth > 2.0F) {
         float barOpacity = visibility * Math.min(1.0F, open * 1.4F);
         shader = this.drawBackdropPanel(shader, barX, drawBarY, barWidth, this.barHeight, barRadius, barOpacity);
      }
      if (tipText != null) {
         this.drawBackdropPanel(shader, tipX, tipY, tipW, tipH, tipRadius, tipAlpha);
      }

      // 2) Draw crisp borders, active highlights, icons, and tooltip text in one batch.
      GuiDrawing.beginBatch(this.fonts);
      try {
         // Toggle button highlight & icon.
         float tHover = this.toggleHoverAnim.getValue();
         if (tHover > 0.01F || open > 0.01F) {
            float glowStrength = Math.max(open * 0.22F, tHover * 0.14F);
            int bg = ColorUtils.withOpacity(accent, glowStrength * visibility);
            GuiDrawing.drawRoundedRect(this.toggleX + 2.0F * s, drawToggleY + 2.0F * s, this.toggleSize - 4.0F * s, this.toggleSize - 4.0F * s,
               this.radii.set(Math.max(4.0F, toggleRadius - 2.0F * s)), this.color.set(bg));
         }
         int toggleBorder = lerpColor(BORDER_IDLE, accent, Math.max(open * 0.85F, tHover * 0.55F));
         GuiDrawing.drawOutline(this.toggleX, drawToggleY, this.toggleSize, this.toggleSize, Math.max(1.0F, s),
            this.radii.set(toggleRadius), this.color.set(scaleAlpha(toggleBorder, visibility)));
         float tIconBase = TOGGLE_ICON_SIZE * s * (1.0F + 0.06F * tHover);
         float tIconX = this.toggleX + (this.toggleSize - tIconBase) * 0.5F;
         float tIconY = drawToggleY + (this.toggleSize - tIconBase) * 0.5F;
         int tIconColor = lerpColor(WHITE, accent, open);
         this.drawAtlasIcon(atlas, 0, tIconX, tIconY, tIconBase, scaleAlpha(tIconColor, visibility));

         // Expanded dock bar border + 9 HUD icons with staggered reveal.
         if (open > 0.01F && barWidth > 2.0F) {
            float barOpacity = visibility * Math.min(1.0F, open * 1.4F);
            GuiDrawing.drawOutline(barX, drawBarY, barWidth, this.barHeight, Math.max(1.0F, s),
               this.radii.set(barRadius), this.color.set(scaleAlpha(BORDER_IDLE, barOpacity)));

            float slotR = SLOT_RADIUS * s;
            for (int i = 0; i < ITEMS.length; i++) {
               float targetSlotLeft = this.getSlotLeft(i, this.barRight - this.barFullWidth);
               // Reveal right-to-left as the bar emerges from the toggle button.
               float orderFromRight = (ITEMS.length - 1 - i) / (float)ITEMS.length;
               float reveal = Math.clamp((open - orderFromRight * 0.55F) / 0.45F, 0.0F, 1.0F);
               if (reveal <= 0.02F) {
                  continue;
               }
               float smoothReveal = reveal * reveal * (3.0F - 2.0F * reveal);
               float slotX = targetSlotLeft + (1.0F - smoothReveal) * 14.0F * s;
               if (slotX < barX + 1.0F) {
                  continue;
               }
               float slotY = drawBarY + this.barPadY;
               float slotAlpha = visibility * smoothReveal;
               float active = this.slotActiveAnims[i].getValue();
               float hover = this.slotHoverAnims[i].getValue();

               // Slot background fill (active / hover).
               float fillStrength = active * 0.22F + hover * 0.14F;
               if (fillStrength > 0.005F) {
                  int slotBg = lerpColor(WHITE, accent, active);
                  GuiDrawing.drawRoundedRect(slotX, slotY, this.slotSize, this.slotSize,
                     this.radii.set(slotR), this.color.set(scaleAlpha(ColorUtils.withOpacity(slotBg, fillStrength), slotAlpha)));
               }
               if (active > 0.02F || hover > 0.02F) {
                  float outlineStrength = Math.max(active * 0.45F, hover * 0.28F);
                  int outlineColor = lerpColor(WHITE, accent, active);
                  GuiDrawing.drawOutline(slotX, slotY, this.slotSize, this.slotSize, Math.max(0.9F, 0.9F * s),
                     this.radii.set(slotR), this.color.set(scaleAlpha(ColorUtils.withOpacity(outlineColor, outlineStrength), slotAlpha)));
               }

               // Crisp icon (centered, gentle zoom on hover).
               float iconDim = SLOT_ICON_SIZE * s * (1.0F + 0.09F * hover);
               float iconX = slotX + (this.slotSize - iconDim) * 0.5F;
               float iconY = slotY + (this.slotSize - iconDim) * 0.5F - active * 1.2F * s;
               int offColor = lerpColor(DIM_ICON, HOVER_OFF_ICON, hover);
               int iconColor = lerpColor(offColor, WHITE, active);
               this.drawAtlasIcon(atlas, ITEMS[i].iconSlot, iconX, iconY, iconDim, scaleAlpha(iconColor, slotAlpha));

               // Compact bottom accent indicator when enabled.
               if (active > 0.02F) {
                  float barW = 10.0F * s * active;
                  float barH = Math.max(1.8F, 2.0F * s);
                  float indicatorX = slotX + (this.slotSize - barW) * 0.5F;
                  float indicatorY = slotY + this.slotSize - barH - 2.0F * s;
                  GuiDrawing.drawRoundedRect(indicatorX, indicatorY, barW, barH,
                     this.radii.set(barH * 0.5F), this.color.set(scaleAlpha(accent, slotAlpha * active)));
               }
            }
         }

         // Tooltip overlay.
         if (tipText != null) {
            GuiDrawing.drawOutline(tipX, tipY, tipW, tipH, Math.max(0.9F, 0.9F * s),
               this.radii.set(tipRadius), this.color.set(scaleAlpha(BORDER_IDLE, tipAlpha)));
            float textX = tipX + TOOLTIP_PAD_X * s;
            if (tipHasDot) {
               int dotColor = tipActive ? accent : 0x80FFFFFF;
               GuiDrawing.drawRoundedRect(textX, tipY + (tipH - dotSize) * 0.5F, dotSize, dotSize,
                  this.radii.set(dotSize * 0.5F), this.color.set(scaleAlpha(dotColor, tipAlpha)));
               textX += dotSize + dotGap;
            }
            float textY = tipY + tipH * 0.5F - font.getRenderer().getVerticalCenter((float)tipFontSize);
            GuiDrawing.drawText(font, tipText, textX, textY, tipFontSize, scaleAlpha(WHITE, tipAlpha));
         }
      } finally {
         GuiDrawing.endBatch(this.fonts);
         GuiRenderContext.resetOpacity();
      }
   }

   private boolean drawBackdropPanel(boolean shader, float x, float y, float w, float h, float r, float opacity) {
      if (opacity <= 0.005F) {
         return shader;
      }
      if (shader) {
         shader = WatermarkBackdrop.panel(x, y, w, h, r, opacity);
      }
      if (!shader) {
         int alpha = Math.round(248.0F * Math.clamp(opacity, 0.0F, 1.0F));
         if (alpha > 0) {
            GuiDrawing.drawRoundedRect(x, y, w, h, this.radii.set(r), this.color.set((alpha << 24) | FALLBACK_RGB));
         }
      }
      return shader;
   }

   private void drawAtlasIcon(GpuTextureView atlas, int slot, float x, float y, float size, int argb) {
      this.uv.set(slot * ICON_UV_WIDTH, 0.0F, ICON_UV_WIDTH, 1.0F);
      GuiDrawing.drawFlippedTexture(x, y, size, size, this.radii.set(0.0F), this.uv, this.color.set(argb), atlas);
   }

   private void updateGeometry() {
      Minecraft mc = MC;
      if (mc == null || mc.getWindow() == null) {
         return;
      }
      this.screenWidth = (float)mc.getWindow().getScreenWidth();
      this.screenHeight = (float)mc.getWindow().getScreenHeight();
      float guiScale = (float)mc.getWindow().getGuiScale();
      this.scale = Math.clamp(guiScale * 0.45F, 0.85F, 1.35F);

      this.toggleSize = TOGGLE_SIZE * this.scale;
      this.barHeight = BAR_HEIGHT * this.scale;
      this.barPadX = BAR_PAD_X * this.scale;
      this.barPadY = BAR_PAD_Y * this.scale;
      this.slotSize = SLOT_SIZE * this.scale;
      this.slotGap = SLOT_GAP * this.scale;
      this.barFullWidth = this.barPadX * 2.0F + ITEMS.length * this.slotSize + (ITEMS.length - 1) * this.slotGap;

      float marginRight = RIGHT_MARGIN * this.scale;
      // Stay cleanly above vanilla MC chat input bar (14 gui px height + gap).
      float bottomOffset = Math.max(20.0F * guiScale, 26.0F * this.scale);
      this.toggleX = this.screenWidth - marginRight - this.toggleSize;
      this.toggleY = Math.max(8.0F, this.screenHeight - bottomOffset - this.toggleSize);
      this.barRight = this.toggleX - BAR_GAP * this.scale;
      this.barY = this.toggleY + (this.toggleSize - this.barHeight) * 0.5F;

      // Safety clamp for narrow screens.
      float maxAvailableBar = Math.max(60.0F, this.barRight - 8.0F);
      if (this.barFullWidth > maxAvailableBar) {
         float shrink = maxAvailableBar / this.barFullWidth;
         this.barPadX *= shrink;
         this.slotSize *= shrink;
         this.slotGap *= shrink;
         this.barFullWidth = maxAvailableBar;
      }
   }

   private float getSlotLeft(int index, float barLeft) {
      return barLeft + this.barPadX + index * (this.slotSize + this.slotGap);
   }

   private int findSlotAt(float mouseX, float mouseY, float barLeft) {
      if (mouseY < this.barY || mouseY > this.barY + this.barHeight) {
         return -1;
      }
      for (int i = 0; i < ITEMS.length; i++) {
         float sx = this.getSlotLeft(i, barLeft);
         if (mouseX >= sx - this.slotGap * 0.4F && mouseX <= sx + this.slotSize + this.slotGap * 0.4F) {
            return i;
         }
      }
      return -1;
   }

   private void toggleElement(String optionName) {
      HudModule hud = DimasikClient.getInstance().getManagers().getModules().getHud();
      if (hud == null) {
         return;
      }
      List<SettingOption> options = hud.getElementsSetting().getValue();
      for (int i = 0; i < options.size(); i++) {
         SettingOption option = options.get(i);
         if (option.getName().equals(optionName)) {
            option.setSelected(!option.isSelected());
            return;
         }
      }
   }

   private static boolean hitRect(float mx, float my, float x, float y, float w, float h) {
      return mx >= x && mx <= x + w && my >= y && my <= y + h;
   }

   private static int scaleAlpha(int argb, float factor) {
      int a = Math.clamp(Math.round(((argb >>> 24) & 0xFF) * factor), 0, 255);
      return (a << 24) | (argb & 0x00FFFFFF);
   }

   private static int lerpColor(int from, int to, float t) {
      float k = Math.clamp(t, 0.0F, 1.0F);
      int a = Math.round(((from >>> 24) & 0xFF) + (((to >>> 24) & 0xFF) - ((from >>> 24) & 0xFF)) * k);
      int r = Math.round(((from >>> 16) & 0xFF) + (((to >>> 16) & 0xFF) - ((from >>> 16) & 0xFF)) * k);
      int g = Math.round(((from >>> 8) & 0xFF) + (((to >>> 8) & 0xFF) - ((from >>> 8) & 0xFF)) * k);
      int b = Math.round((from & 0xFF) + ((to & 0xFF) - (from & 0xFF)) * k);
      return (a << 24) | (r << 16) | (g << 8) | b;
   }

   private static record DockItem(String optionName, int iconSlot) {
   }
}
