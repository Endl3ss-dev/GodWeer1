package sg.ec;

import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.List;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;
import sg.ec.render.HudModule;

/**
 * Minimalist HUD element dock shown in the bottom-right corner while ChatScreen is open.
 * Uses the exact same 4x reference units, corner radii ratio, and WatermarkBackdrop pass
 * as WatermarkHud, KeybindsHud, and ArrayListHud. Remembers expanded state across chat toggles.
 */
final class HudQuickDock implements MinecraftAccess {
   private static final Identifier ICON_ATLAS = ResourceIdentifiers.image("hud/dock_icons");
   private static final int ICON_COUNT = 10;
   private static final float ICON_UV_WIDTH = 1.0F / ICON_COUNT;

   // Match WatermarkLayout / KeybindsHud / ArrayListHud 4x units and corner proportions (~0.295-0.305).
   private static final float HUD_SCALE = 0.25F;
   private static final float FALLBACK_RGB_ALPHA_BASE = 150.0F;
   private static final float FALLBACK_RGB_ALPHA_DARK = 100.0F;
   private static final int FALLBACK_RGB = 0x101218;

   private static final int WHITE = 0xFFFFFFFF;
   private static final int TOGGLE_IDLE_ICON = 0xE6FFFFFF;
   private static final int OFF_ICON = 0x8CFFFFFF;
   private static final int OFF_HOVER_ICON = 0xE8FFFFFF;

   // 4x reference units (at HUD_SCALE = 0.25F: toggle/bar = 45px, slot = 37px, icon = 24px).
   private static final float BAR_HEIGHT_REF = 180.0F;
   private static final float PANEL_RADIUS_REF = 54.0F; // 54/180 = 0.300 (matches Keybinds/Watermark)
   private static final float BAR_PAD_REF = 16.0F;
   private static final float BAR_GAP_REF = 24.0F;
   private static final float SLOT_SIZE_REF = 148.0F;
   private static final float SLOT_GAP_REF = 16.0F;
   private static final float SLOT_RADIUS_REF = 44.0F; // 44/148 = 0.297 (matches Keybinds/ArrayList)
   private static final float ICON_SIZE_REF = 96.0F;
   private static final float ACTIVE_OUTLINE_REF = 4.5F; // ~1.1px
   private static final float RIGHT_MARGIN_REF = 48.0F;
   private static final float TOOLTIP_GAP_REF = 14.0F; // sits right above the dock
   private static final float TOOLTIP_PAD_X_REF = 40.0F;
   private static final float TOOLTIP_HEIGHT_REF = 96.0F; // matches ArrayList/Keybinds row pill
   private static final float TOOLTIP_RADIUS_REF = 28.0F; // 28/96 = 0.292 (exact match)
   private static final int TOOLTIP_FONT_SIZE = 44;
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

   // Persistent across chat open/close cycles.
   private boolean expanded;
   private boolean lastChatOpen;
   private int hoveredIndex = -2; // -2 none, -1 toggle button, 0..N-1 item slot
   private int tooltipIndex = -2;

   private final TimedAnimation chatAnim = new TimedAnimation(0.0F, 13.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation expandAnim = new TimedAnimation(0.0F, 13.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation tooltipAnim = new TimedAnimation(0.0F, 16.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation[] slotHoverAnims = new TimedAnimation[ITEMS.length];
   private final TimedAnimation[] slotActiveAnims = new TimedAnimation[ITEMS.length];

   private final Matrix4f renderMatrix = new Matrix4f();
   private final Vector4f radii = new Vector4f();
   private final Vector4f uv = new Vector4f();
   private final Vector4i color = new Vector4i();
   private final SdfFont[] fonts = new SdfFont[1];

   // Cached screen-space geometry for exact hit testing.
   private float renderScale = HUD_SCALE;
   private float toggleX, toggleY, toggleSize;
   private float barFullWidth, barHeight, barRight, barY;
   private float slotSize, slotGap, barPad;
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
      WatermarkStyle style = hud.getWatermark();
      this.updateGeometry();
      this.expandAnim.update(this.expanded ? 1.0F : 0.0F);
      float open = this.expandAnim.getValue();
      float barWidth = this.barFullWidth * open;
      float barX = this.barRight - barWidth;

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
      this.tooltipAnim.update(newHover != -2 ? 1.0F : 0.0F);
      for (int i = 0; i < ITEMS.length; i++) {
         this.slotHoverAnims[i].update(newHover == i ? 1.0F : 0.0F);
         this.slotActiveAnims[i].update(elements.isSelected(ITEMS[i].optionName) ? 1.0F : 0.0F);
      }

      SdfFont font = MessengerFonts.get(600);
      this.fonts[0] = font;
      GpuTextureView atlas = MC.getTextureManager().getTexture(ICON_ATLAS).getTextureView();
      int accent = ColorUtils.animatedAccent(0) | 0xFF000000;
      float s = this.renderScale;
      float slideY = (1.0F - visibility) * 48.0F * s;
      float drawToggleY = this.toggleY + slideY;
      float drawBarY = this.barY + slideY;

      // Tooltip geometry (in screen px, laid out from 4x reference units).
      float tipAlpha = visibility * this.tooltipAnim.getValue();
      String tipText = null;
      float tipX = 0.0F, tipY = 0.0F, tipW = 0.0F, tipH = 0.0F;
      if (tipAlpha > 0.01F && this.tooltipIndex != -2) {
         tipText = this.tooltipIndex == -1 ? TOGGLE_TOOLTIP : ITEMS[this.tooltipIndex].optionName;
         float textWRef = font.getRenderer().getWidth(tipText, TOOLTIP_FONT_SIZE, 0.0F);
         tipW = (textWRef + TOOLTIP_PAD_X_REF * 2.0F) * s;
         tipH = TOOLTIP_HEIGHT_REF * s;
         float anchorCenterX = this.tooltipIndex == -1
            ? this.toggleX + this.toggleSize * 0.5F
            : this.getSlotLeft(this.tooltipIndex, barX) + this.slotSize * 0.5F;
         float edgeMargin = 24.0F * s;
         tipX = Math.clamp(anchorCenterX - tipW * 0.5F, edgeMargin, Math.max(edgeMargin, this.screenWidth - tipW - edgeMargin));
         float lift = (1.0F - this.tooltipAnim.getValue()) * 10.0F * s;
         tipY = drawBarY - tipH - TOOLTIP_GAP_REF * s + lift;
      }

      // Single combined snapshot region matching WatermarkHud / KeybindsHud / ArrayListHud.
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

      float blur = style.blur();
      float glass = style.glass();
      float liquid = style.liquid();
      float dark = style.darkness();
      boolean shader = false;
      GuiRenderContext.setMatrix(this.renderMatrix.identity());
      GuiRenderContext.resetOpacity();
      if (blur > 0.0F || glass > 0.0F || liquid > 0.0F || dark > 0.0F || style.rim() > 0.0F || style.tint() > 0.0F) {
         GuiDrawing.flushPending();
         shader = WatermarkBackdrop.begin(
            blur, glass, liquid, dark, style.rim(), style.speed(), style.tint(), accent,
            minX, minY, maxX, maxY
         );
      }

      float panelRadiusPx = PANEL_RADIUS_REF * s;
      float tipRadiusPx = TOOLTIP_RADIUS_REF * s;

      // 1) Pure Darkness-100 backdrop panels — no gray border anywhere.
      shader = this.drawBackdropPanel(shader, this.toggleX, drawToggleY, this.toggleSize, this.toggleSize, panelRadiusPx, dark, visibility);
      if (open > 0.01F && barWidth > 2.0F) {
         float barOpacity = visibility * Math.min(1.0F, open * 1.4F);
         shader = this.drawBackdropPanel(shader, barX, drawBarY, barWidth, this.barHeight, panelRadiusPx, dark, barOpacity);
      }
      if (tipText != null) {
         this.drawBackdropPanel(shader, tipX, tipY, tipW, tipH, tipRadiusPx, dark, tipAlpha);
      }

      // 2) Draw icons, active theme outlines, and tooltip text in 4x reference units for crispness.
      GuiRenderContext.pushScale(0.0F, 0.0F, s);
      GuiDrawing.beginBatch(this.fonts);
      try {
         float toggleXRef = this.toggleX / s;
         float toggleYRef = drawToggleY / s;
         float toggleSizeRef = this.toggleSize / s;
         float iconSizeRef = ICON_SIZE_REF;

         // Toggle button: subtle theme outline only when expanded; no gray border and no hover outline.
         if (open > 0.02F) {
            int toggleOutline = scaleAlpha(ColorUtils.withOpacity(accent, 0.45F), visibility * open);
            GuiDrawing.drawOutline(
               toggleXRef + BAR_PAD_REF * 0.5F,
               toggleYRef + BAR_PAD_REF * 0.5F,
               toggleSizeRef - BAR_PAD_REF,
               toggleSizeRef - BAR_PAD_REF,
               ACTIVE_OUTLINE_REF,
               this.radii.set(PANEL_RADIUS_REF - BAR_PAD_REF * 0.5F),
               this.color.set(toggleOutline)
            );
         }
         int toggleIconColor = lerpColor(TOGGLE_IDLE_ICON, accent, open);
         float tIconX = toggleXRef + (toggleSizeRef - iconSizeRef) * 0.5F;
         float tIconY = toggleYRef + (toggleSizeRef - iconSizeRef) * 0.5F;
         this.drawAtlasIcon(atlas, 0, tIconX, tIconY, iconSizeRef, scaleAlpha(toggleIconColor, visibility));

         // Expanded bar: 9 HUD element icons.
         if (open > 0.01F && barWidth > 2.0F) {
            float barXRef = barX / s;
            float barYRef = drawBarY / s;
            float slotSizeRef = this.slotSize / s;
            float padRef = this.barPad / s;
            float gapRef = this.slotGap / s;
            float barLeftFullRef = (this.barRight - this.barFullWidth) / s;

            for (int i = 0; i < ITEMS.length; i++) {
               float targetSlotLeftRef = barLeftFullRef + padRef + i * (slotSizeRef + gapRef);
               // Smooth right-to-left stagger as the bar slides out from the toggle button.
               float orderFromRight = (ITEMS.length - 1 - i) / (float)ITEMS.length;
               float reveal = Math.clamp((open - orderFromRight * 0.52F) / 0.48F, 0.0F, 1.0F);
               if (reveal <= 0.02F) {
                  continue;
               }
               float smoothReveal = reveal * reveal * (3.0F - 2.0F * reveal);
               float slotXRef = targetSlotLeftRef + (1.0F - smoothReveal) * 40.0F;
               if (slotXRef < barXRef + 4.0F) {
                  continue;
               }
               float slotYRef = barYRef + padRef;
               float slotAlpha = visibility * smoothReveal;
               float active = this.slotActiveAnims[i].getValue();
               float hover = this.slotHoverAnims[i].getValue();

               // Enabled elements get a light theme-colored outline; hovered elements get NO outline.
               if (active > 0.02F) {
                  GuiDrawing.drawOutline(
                     slotXRef, slotYRef, slotSizeRef, slotSizeRef, ACTIVE_OUTLINE_REF,
                     this.radii.set(SLOT_RADIUS_REF),
                     this.color.set(scaleAlpha(ColorUtils.withOpacity(accent, 0.46F), slotAlpha * active))
                  );
               }

               // Icon stays strictly centered (no upward lift when enabled).
               float iconXRef = slotXRef + (slotSizeRef - iconSizeRef) * 0.5F;
               float iconYRef = slotYRef + (slotSizeRef - iconSizeRef) * 0.5F;
               int offColor = lerpColor(OFF_ICON, OFF_HOVER_ICON, hover);
               int iconColor = lerpColor(offColor, accent, active);
               this.drawAtlasIcon(atlas, ITEMS[i].iconSlot, iconXRef, iconYRef, iconSizeRef, scaleAlpha(iconColor, slotAlpha));
            }
         }

         // Clean tooltip right above the dock (no gray outline, no decorative dot).
         if (tipText != null) {
            float tipXRef = tipX / s;
            float tipYRef = tipY / s;
            float tipHRef = tipH / s;
            float textXRef = tipXRef + TOOLTIP_PAD_X_REF;
            float textYRef = tipYRef + tipHRef * 0.5F - font.getRenderer().getVerticalCenter(TOOLTIP_FONT_SIZE);
            GuiDrawing.drawText(font, tipText, textXRef, textYRef, TOOLTIP_FONT_SIZE, scaleAlpha(WHITE, tipAlpha));
         }
      } finally {
         GuiDrawing.endBatch(this.fonts);
         GuiRenderContext.resetOpacity();
         GuiRenderContext.popTransform();
      }
   }

   private boolean drawBackdropPanel(
      boolean shader, float x, float y, float w, float h, float r, float dark, float opacity
   ) {
      if (opacity <= 0.005F) {
         return shader;
      }
      if (shader) {
         shader = WatermarkBackdrop.panel(x, y, w, h, r, opacity);
      }
      if (!shader) {
         int alpha = Math.round((FALLBACK_RGB_ALPHA_BASE + FALLBACK_RGB_ALPHA_DARK * dark) * Math.clamp(opacity, 0.0F, 1.0F));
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
      if (MC == null || MC.getWindow() == null) {
         return;
      }
      this.screenWidth = (float)MC.getWindow().getScreenWidth();
      this.screenHeight = (float)MC.getWindow().getScreenHeight();
      float guiScale = (float)MC.getWindow().getGuiScale();

      // Match Watermark / Keybinds / ArrayList 0.25F reference scale; shrink only if screen is very narrow.
      float fullWidthBase = (BAR_PAD_REF * 2.0F + ITEMS.length * SLOT_SIZE_REF + (ITEMS.length - 1) * SLOT_GAP_REF
         + BAR_GAP_REF + BAR_HEIGHT_REF + RIGHT_MARGIN_REF * 2.0F) * HUD_SCALE;
      float shrink = fullWidthBase > this.screenWidth && this.screenWidth > 100.0F
         ? this.screenWidth / fullWidthBase
         : 1.0F;
      this.renderScale = HUD_SCALE * shrink;

      float s = this.renderScale;
      this.toggleSize = BAR_HEIGHT_REF * s;
      this.barHeight = BAR_HEIGHT_REF * s;
      this.barPad = BAR_PAD_REF * s;
      this.slotSize = SLOT_SIZE_REF * s;
      this.slotGap = SLOT_GAP_REF * s;
      this.barFullWidth = this.barPad * 2.0F + ITEMS.length * this.slotSize + (ITEMS.length - 1) * this.slotGap;

      float marginRight = RIGHT_MARGIN_REF * s;
      // Keep clear of vanilla chat input bar (14 gui px height + breathing room).
      float bottomOffset = Math.max(19.0F * guiScale, 28.0F * s * 4.0F);
      this.toggleX = this.screenWidth - marginRight - this.toggleSize;
      this.toggleY = Math.max(8.0F, this.screenHeight - bottomOffset - this.toggleSize);
      this.barRight = this.toggleX - BAR_GAP_REF * s;
      this.barY = this.toggleY;
   }

   private float getSlotLeft(int index, float barLeft) {
      return barLeft + this.barPad + index * (this.slotSize + this.slotGap);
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
