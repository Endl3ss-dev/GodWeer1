package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;

public class DropdownCategoryPanel implements DropdownGuiElement {
   private ModuleCategory category;
   protected float x;
   protected float y;
   protected float width = 240.0F;
   protected float height = 440.0F;
   private final List<DropdownModuleEntry> modules = new ArrayList<>();
   protected final VerticalScrollController scroll = new VerticalScrollController();
   private float contentHeight;
   private DropdownModuleEntry highlightedModule;
   private long highlightDeadline;
   private static final long Н衣Ж = 1500L;
   private static final float Н衣Э = 8.0F;
   private static final float Н衣Й = 51.0F;
   private static final float Н衣Ф = 16.0F;
   private static final float Н衣Ю = 59.0F;
   private static final float Н衣ъ = 240.0F;
   private static final float Н衣Л = 440.0F;
   private static final float Н衣O = 16.0F;
   private static final float Н衣Т = 24.0F;
   private static final float Н衣Ч = 30.0F;
   private static final float Н衣в = 12.0F;
   private static final float Н衣ж = 12.0F;
   private static final String Н衣щ = new String("Темы");
   private static final float Н衣7 = 13.0F;
   private static final float Н衣l = 16.0F;
   private static final float Н衣о = 7.0F;
   private static final float Н衣Ъ = 0.5F;
   private static final float Н衣й = 18.0F;
   private static final float Н衣Я = 7.0F;
   private static final float Н衣Ц = 16.0F;
   private static final float Н衣4 = 8.0F;
   private static final float Н衣я = 24.0F;
   private static final float Н衣5 = 59.0F;
   private static final float Н衣э = 59.0F;
   private static final float Н衣2 = 14.0F;
   private static final float Н衣6 = 8.0F;
   private static final float Н衣8 = 51.0F;
   private static final float Н衣ю = 16.0F;
   private static final float Н衣м = 59.0F;
   private static final float Н衣ь = 51.0F;
   private static final float Н衣и = 8.0F;
   private static final float Н衣е = 8.0F;
   private static final float Н衣М = 51.0F;
   private static final float Н衣ч = 16.0F;
   private static final float Н衣п = 900.0F;
   private static final float Н衣Ы = 32.0F;
   private static final float Н衣诶 = 8.0F;
   private static final float Н衣Б = 0.7F;
   private static final float Н衣西 = 8.0F;
   private static final float Н衣К = 8.0F;
   private static final float Н衣弟 = 5.0F;
   private static final float Н衣О = 51.0F;
   private static final float Н衣В = 5.0F;
   private static final float Н衣Ь = 51.0F;
   private static final float Н衣У = 51.0F;
   private static final float Н衣б = 8.0F;
   private static final float Н衣С = 51.0F;
   private static final float Н衣д = 8.0F;
   private static final float Н衣И = 59.0F;

   @Override
   public boolean keyPressed(int key, int scancode, int modifiers) {
      for (DropdownModuleEntry entry : this.modules) {
         if (entry.keyPressed(key, scancode, modifiers)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void clearFocus() {
      this.scroll.release();

      for (DropdownModuleEntry entry : this.modules) {
         entry.clearFocus();
      }
   }

   public VerticalScrollController getScroll() {
      return this.scroll;
   }

   public float getContentHeight() {
      return this.contentHeight;
   }

   public float getY() {
      return this.y;
   }

   public void setY(float y) {
      this.y = y;
   }

   public void setHighlightDeadline(long deadline) {
      this.highlightDeadline = deadline;
   }

   protected void renderHeader() {
      if (ThemePanels.isGlassStyle()) {
         ThemePanels.drawGlassWindow(this.x, this.y, this.width, this.height, 16.0F);
      } else {
         HudModule hud = DimasikClient.getInstance().getManagers().getModules().getHud();
         if (hud.getGlowSetting().getValue()) {
            GuiRenderContext.drawShadow(this.x, this.y, this.width, this.height, 24.0F, ThemeEditor.Я(ThemeColorRole.WINDOW_SHADOW));
         }

         if (hud.getBlurSetting().getValue()) {
            GuiRenderContext.drawBlur(this.x, this.y, this.width, this.height, 30.0F, 12.0F, -1);
         }

         ThemePanels.drawSolidPanel(this.x, this.y, this.width, this.height, 12.0F, false);
      }

      String title = this.category == ModuleCategory.THEMES ? Localization.translate(Н衣щ) : this.category.getDisplayName();
      float iconWidth = SdfFonts.icons().getRenderer().getWidth(this.category.getIconGlyph(), 13.0F, 0.0F);
      float titleWidth = SdfFonts.suisseIntl().getRenderer().getWidth(title, 16.0F, 0.0F);
      float titleX = this.x + (this.width - iconWidth - 7.0F - titleWidth) * 0.5F;
      GuiRenderContext.drawText(SdfFonts.icons(), this.category.getIconGlyph(), titleX, this.y + 18.0F, 13, ThemeEditor.Я(ThemeColorRole.MAIN));
      GuiRenderContext.drawText(SdfFonts.suisseIntl(), title, titleX + iconWidth + 7.0F, this.y + 16.0F, 16, ThemeEditor.Я(ThemeColorRole.TEXT));
   }

   public DropdownModuleEntry getHighlightedModule() {
      return this.highlightedModule;
   }

   public float getX() {
      return this.x;
   }

   @Override
   public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
      if (button == 0 && this.scroll.drag((float)mouseY, this.y + 51.0F)) {
         return true;
      } else {
         for (DropdownModuleEntry entry : this.modules) {
            if (entry.mouseDragged(mouseX, mouseY, button, deltaX, deltaY)) {
               return true;
            }
         }

         return false;
      }
   }

   public DropdownCategoryPanel(ModuleCategory category) {
      this.category = category;

      for (Module module : DimasikClient.getInstance().getManagers().getModules()) {
         if (module.getCategory() == category) {
            DropdownModuleEntry entry = new DropdownModuleEntry(module);
            entry.setPanel(this);
            this.modules.add(entry);
         }
      }
   }

   public void setCategory(ModuleCategory category) {
      this.category = category;
   }

   public void setContentHeight(float height) {
      this.contentHeight = height;
   }

   public float getWidth() {
      return this.width;
   }

   @Override
   public void mouseReleased(float mouseX, float mouseY, int button) {
      if (button == 0) {
         this.scroll.release();
      }

      for (DropdownModuleEntry entry : this.modules) {
         entry.mouseReleased(mouseX, mouseY, button);
      }
   }

   public void setWidth(float width) {
      this.width = width;
   }

   public List<DropdownModuleEntry> getModules() {
      return this.modules;
   }

   public float getHeight() {
      return this.height;
   }

   private void renderModules(float mouseX, float mouseY, float opacity) {
      if (this.highlightedModule != null) {
         float highlightOffset = 0.0F;

         for (DropdownModuleEntry precedingEntry : this.modules) {
            if (precedingEntry == this.highlightedModule) {
               break;
            }

            highlightOffset += precedingEntry.getHeight() + 8.0F;
         }

         this.scroll.setTargetOffset(highlightOffset - 24.0F);
      }

      this.scroll.update(this.contentHeight, this.height - 59.0F);
      float scrollOffset = this.scroll.getOffset();
      float remainingHeight = Math.max(0.0F, this.contentHeight - (this.height - 59.0F) - scrollOffset);
      float fadeHeight = 14.0F;
      float topFade = Math.clamp(scrollOffset, 0.0F, fadeHeight);
      float bottomFade = Math.clamp(remainingHeight, 0.0F, fadeHeight);
      float contentY = 0.0F;
      GuiRenderContext.pushScissor(this.x + 8.0F, this.y + 51.0F, this.width - 16.0F, this.height - 59.0F);
      GuiRenderContext.pushVerticalFade(this.y + 51.0F - fadeHeight + topFade, this.y + this.height - 8.0F + fadeHeight - bottomFade, fadeHeight);

      try {
         for (DropdownModuleEntry entry : this.modules) {
            entry.setX(this.x + 8.0F);
            entry.setY(this.y + contentY + 51.0F - scrollOffset);
            entry.setWidth(this.width - 16.0F);
            entry.render(mouseX, mouseY, opacity);
            if (entry == this.highlightedModule) {
               float highlightOpacity = Math.clamp((float)(this.highlightDeadline - System.currentTimeMillis()) / 900.0F, 0.0F, 1.0F);
               GuiRenderContext.drawOutline(
                  entry.getX(),
                  entry.getY(),
                  entry.getWidth(),
                  32.0F,
                  1.0F,
                  8.0F,
                  ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), highlightOpacity * 0.7F)
               );
            }

            contentY += entry.getHeight() + 8.0F;
         }
      } finally {
         GuiRenderContext.popVerticalFade();
         GuiRenderContext.popScissor();
      }

      this.contentHeight = Math.max(0.0F, contentY - 8.0F);
      if (System.currentTimeMillis() >= this.highlightDeadline) {
         this.highlightedModule = null;
      }

      this.scroll.render(this.x + this.width - 5.0F, this.y + 51.0F, mouseX, mouseY);
   }

   @Override
   public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
      if (!ScreenProjection.containsPoint(
         (double)((float)mouseX),
         (double)((float)mouseY),
         (double)(this.x + 8.0F),
         (double)(this.y + 51.0F),
         (double)(this.width - 8.0F),
         (double)(this.height - 59.0F)
      )) {
         return false;
      } else {
         this.highlightedModule = null;

         for (DropdownModuleEntry entry : this.modules) {
            if (entry.mouseScrolled(mouseX, mouseY, amount)) {
               return true;
            }
         }

         for (DropdownModuleEntry resetEntry : this.modules) {
            resetEntry.clearFocus();
            resetEntry.mouseReleased(0.0F, 0.0F, 0);
         }

         this.scroll.scroll(amount);
         return true;
      }
   }

   public ModuleCategory getCategory() {
      return this.category;
   }

   public boolean containsViewport(float mouseX, float mouseY) {
      return ScreenProjection.containsPoint(
         (double)mouseX, (double)mouseY, (double)(this.x + 8.0F), (double)(this.y + 51.0F), (double)(this.width - 16.0F), (double)(this.height - 59.0F)
      );
   }

   public void highlight(DropdownModuleEntry entry) {
      if (this.modules.contains(entry)) {
         entry.expanded = true;
         this.highlightedModule = entry;
         this.highlightDeadline = System.currentTimeMillis() + 1500L;
      }
   }

   public void setHeight(float height) {
      this.height = height;
   }

   public void setHighlightedModule(DropdownModuleEntry entry) {
      this.highlightedModule = entry;
   }

   @Override
   public boolean captureBinding(int keyOrButton) {
      for (DropdownModuleEntry entry : this.modules) {
         if (entry.captureBinding(keyOrButton)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean charTyped(char character, int modifiers) {
      for (DropdownModuleEntry entry : this.modules) {
         if (entry.charTyped(character, modifiers)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void render(float mouseX, float mouseY, float opacity) {
      this.renderHeader();
      this.renderModules(mouseX, mouseY, opacity);
   }

   public void setX(float x) {
      this.x = x;
   }

   public long getHighlightDeadline() {
      return this.highlightDeadline;
   }

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      this.highlightedModule = null;
      if (!this.scroll.mouseClicked(mouseX, mouseY, button, this.x + this.width - 5.0F, this.y + 51.0F) && this.containsViewport(mouseX, mouseY)) {
         for (DropdownModuleEntry entry : this.modules) {
            if (entry.contains(mouseX, mouseY)) {
               entry.mouseClicked(mouseX, mouseY, button);
               return;
            }
         }
      }
   }
}
