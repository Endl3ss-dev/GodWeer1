package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class DropdownModuleEntry extends DropdownComponent {
   private final Module module;
   private final TimedAnimation expansionAnimation = new TimedAnimation(0.0F, 9.0F, DoubleEasings.CUBIC_OUT);
   public boolean expanded;
   private final ObjectArrayList<DropdownComponent> widgets = new ObjectArrayList();
   private final List<DropdownComponent> baseWidgets = new ArrayList<>();
   private final Map<EntityEspCategorySettings, List<DropdownComponent>> categoryWidgets = new IdentityHashMap<>();
   private ModeSetting categorySetting;
   private DropdownComponent categoryWidget;
   private EntityEspCategorySettings selectedCategory;
   private static final float ЕЖ3 = 9.0F;
   private static final String ЕЖ衣 = new String("Предпросмотр");
   private static final String ЕЖХ = new String("Сущности");
   private static final float ЕЖ1 = 3.0F;
   private static final float ЕЖн = 5.0F;
   private static final float ЕЖ_ = 32.0F;
   private static final float ЕЖ0 = 5.0F;
   private static final double ЕЖу = 15.3;
   private static final double ЕЖI = 10.2;
   private static final double ЕЖы = 5.1;
   private static final double ЕЖш = 10.2;
   private static final double ЕЖц = 2.55;
   private static final double ЕЭЕ = 7.65;
   private static final float ЕЭЗ = 0.12F;
   private static final float ЕЭН = 8.0F;
   private static final float ЕЭЩ = 8.0F;
   private static final float ЕЭа = 8.0F;
   private static final float ЕЭс = 32.0F;
   private static final float ЕЭх = 1.3F;
   private static final float ЕЭ必 = 8.0F;
   private static final float ЕЭП = 18.0F;
   private static final float ЕЭф = 0.001F;
   private static final float ЕЭл = 10.0F;
   private static final float ЕЭД = 0.5F;
   private static final float ЕЭШ = 20.0F;
   private static final float ЕЭР = 1.5F;
   private static final float ЕЭз = 5.0F;
   private static final float ЕЭр = 0.45F;
   private static final float ЕЭГ = 10.0F;
   private static final float ЕЭт = 0.5F;
   private static final float ЕЭА = 20.0F;
   private static final float ЕЭг = 1.5F;
   private static final float ЕЭЖ = 0.75F;
   private static final String ЕЭЭ = new String("\ue139");
   private static final float ЕЭЙ = 14.0F;
   private static final String ЕЭФ = new String("...");
   private static final float ЕЭЮ = 0.5F;
   private static final String ЕЭъ = new String("...");
   private static final float ЕЭЛ = 16.0F;
   private static final double ЕЭO = 30.6;
   private static final double ЕЭТ = 91.8;
   private static final float ЕЭЧ = 0.75F;
   private static final float ЕЭв = 32.0F;
   private static final float ЕЭж = 31.0F;
   private static final float ЕЭщ = 32.0F;
   private static final float ЕЭ7 = 6.0F;
   private static final float ЕЭl = 6.0F;
   private static final float ЕЭо = 255.0F;
   private static final float ЕЭЪ = 10.0F;
   private static final float ЕЭй = 16.0F;
   private static final float ЕЭЯ = 14.0F;
   private static final float ЕЭЦ = 32.0F;
   private static final float ЕЭ4 = 5.0F;
   private static final float ЕЭя = 7.0F;
   private static final float ЕЭ5 = 32.0F;
   private static final float ЕЭэ = 32.0F;
   private static final float ЕЭ2 = 32.0F;
   private static final float ЕЭ6 = 255.0F;
   private static final float ЕЭ8 = 0.99F;
   private static final float ЕЭю = 32.0F;
   private static final float ЕЭм = 32.0F;
   private static final float ЕЭь = 5.0F;
   private static final double ЕЭи = 32.0;
   private static final float ЕЭе = 6.0F;
   private static final float ЕЭМ = 0.99F;
   private static final float ЕЭч = 32.0F;
   private static final float ЕЭп = 32.0F;
   private static final float ЕЭЫ = 0.99F;

   public TimedAnimation getExpansionAnimation() {
      return this.expansionAnimation;
   }

   public DropdownComponent getCategoryWidget() {
      return this.categoryWidget;
   }

   public DropdownModuleEntry(Module module) {
      this.module = module;

      for (Setting originalSetting : module.getDisplaySettings()) {
         Setting widgetSetting = originalSetting;
         if (module instanceof EntityESPModule && originalSetting instanceof ActionSetting previewAction) {
            widgetSetting = new ActionSetting(ЕЖ衣).onAction(previewAction.getAction());
         }

         DropdownComponent widget = DropdownSettingWidgets.create(widgetSetting);
         if (widget != null) {
            this.baseWidgets.add(widget);
         }
      }

      this.widgets.addAll(this.baseWidgets);
      if (module instanceof EntityESPModule esp) {
         SettingOption[] options = esp.getCategories().stream().map(var0 -> new SettingOption(var0.getDisplayName())).toArray(SettingOption[]::new);
         this.categorySetting = new ModeSetting(ЕЖХ, options);
         this.categorySetting.selectByName(esp.getPlayerSettings().getDisplayName());
         this.categoryWidget = new DropdownModeWidget(this.categorySetting);
         this.refreshCategory();
      }
   }

   @Override
   public boolean captureBinding(int keyOrButton) {
      if (!this.expanded) {
         return false;
      } else {
         ObjectListIterator var2 = this.widgets.iterator();

         while (var2.hasNext()) {
            DropdownComponent widget = (DropdownComponent)var2.next();
            if (widget.isVisible() && widget.captureBinding(keyOrButton)) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public boolean keyPressed(int key, int scancode, int modifiers) {
      ObjectListIterator var4 = this.widgets.iterator();

      while (var4.hasNext()) {
         DropdownComponent widget = (DropdownComponent)var4.next();
         if (widget.keyPressed(key, scancode, modifiers)) {
            return true;
         }
      }

      return false;
   }

   private void refreshCategory() {
      if (this.module instanceof EntityESPModule esp) {
         int categoryIndex = this.categorySetting.getValue().indexOf(this.categorySetting.getSelectedOption());
         EntityEspCategorySettings category = esp.getCategories().get(Math.clamp((long)categoryIndex, 0, esp.getCategories().size() - 1));
         if (this.selectedCategory != category) {
            this.clearFocus();
            this.mouseReleased(0.0F, 0.0F, 0);
            this.selectedCategory = category;
            this.widgets.clear();
            this.widgets.addAll(this.baseWidgets);
            this.widgets.add(this.categoryWidget);
            this.widgets.addAll(this.categoryWidgets.computeIfAbsent(category, var0 -> {
               ArrayList var1x = new ArrayList();

               for (Setting var3x : var0.getSettings()) {
                  DropdownComponent var4x = DropdownSettingWidgets.create(var3x);
                  if (var4x != null) {
                     var1x.add(var4x);
                  }
               }

               return var1x;
            }));
         }
      }
   }

   public Module getModule() {
      return this.module;
   }

   @Override
   public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
      if (this.expanded
         && ScreenProjection.containsPoint(
            (double)((float)mouseX),
            (double)((float)mouseY),
            (double)this.getX(),
            (double)(this.getY() + 32.0F),
            (double)this.getWidth(),
            (double)Math.max(0.0F, this.getHeight() - 32.0F)
         )) {
         ObjectListIterator var7 = this.widgets.iterator();

         while (var7.hasNext()) {
            DropdownComponent widget = (DropdownComponent)var7.next();
            if (widget.isVisible() && widget.getVisibilityAnimation().getValue() >= 0.99F && widget.mouseScrolled(mouseX, mouseY, amount)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public List<DropdownComponent> getBaseWidgets() {
      return this.baseWidgets;
   }

   public EntityEspCategorySettings getSelectedCategory() {
      return this.selectedCategory;
   }

   @Override
   public void render(float mouseX, float mouseY, float opacity) {
      this.refreshCategory();
      this.expansionAnimation.update(this.expanded ? 1.0F : 0.0F);
      float expansionProgress = this.expansionAnimation.getValue();
      float easedExpansion = expansionProgress * expansionProgress * (3.0F - 2.0F * expansionProgress);
      float settingsHeight = 0.0F;
      float maxVisibility = 0.0F;
      ObjectListIterator x = this.widgets.iterator();

      while (x.hasNext()) {
         DropdownComponent widget = (DropdownComponent)x.next();
         widget.setWidth(this.getWidth());
         if (!this.expanded || !widget.isVisible()) {
            widget.keyPressed(256, 0, 0);
            widget.mouseReleased(0.0F, 0.0F, 0);
         }

         widget.getVisibilityAnimation().update(widget.isVisible() ? 1.0F : 0.0F);
         float visibility = widget.getVisibilityAnimation().getValue();
         settingsHeight += (widget.getHeight() + 5.0F) * visibility;
         maxVisibility = Math.max(maxVisibility, visibility);
      }

      this.setHeight(32.0F + (5.0F * maxVisibility + settingsHeight) * expansionProgress);
      this.module.getAnimation().update(this.module.isEnabled() ? 1.0F : 0.0F);
      float xx = this.getX();
      float y = this.getY();
      float width = this.getWidth();
      float height = this.getHeight();
      float enabledProgress = this.module.getAnimation().getValue();
      int accentColor = ThemeEditor.Я(ThemeColorRole.MAIN);
      int outlineColor = ThemeAlphaColors.outline(15.3 + 10.2 * (double)enabledProgress);
      int headerColor = ThemeAlphaColors.outline(5.1 + 10.2 * (double)enabledProgress);
      int settingsColor = ThemeAlphaColors.outline(2.55 + 7.65 * (double)enabledProgress);
      int accentFill = ColorUtils.withOpacity(accentColor, 0.12F * enabledProgress);
      int accentLine = ColorUtils.withOpacity(accentColor, enabledProgress);
      int labelColor = ColorUtils.lerpRgbaVector(ThemeEditor.Я(ThemeColorRole.DEACTIVE_TEXT), ThemeEditor.Я(ThemeColorRole.TEXT), enabledProgress);
      float topRadius = 8.0F * (1.0F - expansionProgress);
      Vector4f radii = new Vector4f(topRadius, topRadius, 8.0F, 8.0F);
      GuiRenderContext.drawRoundedRect(xx, y, width, 32.0F, radii, new Vector4i(headerColor, headerColor, headerColor, accentFill));
      GuiRenderContext.drawOutline(xx, y, width, height, 1.3F, 8.0F, outlineColor);
      float iconX = xx + width - 18.0F;
      if (enabledProgress > 0.001F) {
         GuiRenderContext.drawShadow(iconX - 10.0F, y + 0.5F, 20.0F, 1.5F, 5.0F, ColorUtils.withOpacity(accentColor, 0.45F * enabledProgress));
         GuiRenderContext.drawRoundedRect(iconX - 10.0F, y + 0.5F, 20.0F, 1.5F, 0.75F, accentLine);
      }

      if (!this.widgets.isEmpty()) {
         String icon = ЕЭЭ;
         float iconSize = 14.0F;
         float iconWidth = SdfFonts.icons().getRenderer().getGlyphWidth(icon.charAt(0), iconSize);
         GuiRenderContext.drawText(
            SdfFonts.medium(),
            ЕЭФ,
            iconX - iconWidth * 0.5F,
            GuiRenderContext.getTextCenteredY(SdfFonts.medium(), ЕЭъ, y + 16.0F, iconSize),
            (int)iconSize,
            ThemeAlphaColors.text(30.6 + 91.8 * (double)Math.max(enabledProgress, expansionProgress * 0.75F))
         );
      }

      if (height > 32.0F) {
         GuiRenderContext.drawRoundedRect(
            xx,
            y + 31.0F,
            width,
            height - 32.0F,
            new Vector4f(6.0F, 6.0F, 0.0F, 0.0F),
            ColorUtils.withOpacity(settingsColor, (float)ColorUtils.alpha(settingsColor) / 255.0F * easedExpansion)
         );
      }

      GuiRenderContext.drawText(
         SdfFonts.suisseIntl(), this.module.getName(), xx + 10.0F, y + 16.0F - SdfFonts.medium().getRenderer().getLineBoxHeight(14.0F) / 2.0F, 14, labelColor
      );
      float cursorY = this.getY() + 32.0F + 5.0F * maxVisibility - 7.0F * (1.0F - expansionProgress);
      if (height > 32.0F) {
         float previousOpacity = GuiRenderContext.getOpacity();
         GuiRenderContext.pushScissor(xx, y + 32.0F, width, height - 32.0F);
         ObjectListIterator var36 = this.widgets.iterator();

         while (var36.hasNext()) {
            DropdownComponent child = (DropdownComponent)var36.next();
            float childVisibility = child.getVisibilityAnimation().getValue();
            if (childVisibility > 0.0F) {
               float childOpacity = previousOpacity * (opacity / 255.0F) * easedExpansion * childVisibility;
               GuiRenderContext.setOpacity(childOpacity);
               child.setX(xx);
               child.setY(cursorY);
               child.setWidth(width);
               float childHeight = child.getHeight() * childVisibility;
               GuiRenderContext.pushScissor(xx, cursorY, width, childHeight);
               boolean acceptsInput = this.expanded
                  && child.isVisible()
                  && childVisibility >= 0.99F
                  && this.getPanel().containsViewport(mouseX, mouseY)
                  && ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)xx, (double)(y + 32.0F), (double)width, (double)(height - 32.0F));
               child.render(acceptsInput ? mouseX : Float.NaN, acceptsInput ? mouseY : Float.NaN, this.module.getAnimation().getValue());
               GuiRenderContext.popScissor();
               cursorY += childHeight + 5.0F * childVisibility;
            }
         }

         GuiRenderContext.setOpacity(previousOpacity);
         GuiRenderContext.popScissor();
      }
   }

   public ObjectArrayList<DropdownComponent> getWidgets() {
      return this.widgets;
   }

   public Map<EntityEspCategorySettings, List<DropdownComponent>> getCategoryWidgets() {
      return this.categoryWidgets;
   }

   @Override
   public void clearFocus() {
      ObjectListIterator var1 = this.widgets.iterator();

      while (var1.hasNext()) {
         DropdownComponent widget = (DropdownComponent)var1.next();
         widget.clearFocus();
      }
   }

   public ModeSetting getCategorySetting() {
      return this.categorySetting;
   }

   public boolean isExpanded() {
      return this.expanded;
   }

   @Override
   public void mouseReleased(float mouseX, float mouseY, int button) {
      ObjectListIterator var4 = this.widgets.iterator();

      while (var4.hasNext()) {
         DropdownComponent widget = (DropdownComponent)var4.next();
         widget.mouseReleased(mouseX, mouseY, button);
      }
   }

   @Override
   public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
      if (!this.expanded) {
         return false;
      } else {
         ObjectListIterator var10 = this.widgets.iterator();

         while (var10.hasNext()) {
            DropdownComponent widget = (DropdownComponent)var10.next();
            if (widget.isVisible() && widget.mouseDragged(mouseX, mouseY, button, deltaX, deltaY)) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public boolean charTyped(char character, int modifiers) {
      ObjectListIterator var3 = this.widgets.iterator();

      while (var3.hasNext()) {
         DropdownComponent widget = (DropdownComponent)var3.next();
         if (widget.charTyped(character, modifiers)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      float x = this.getX();
      float y = this.getY();
      float width = this.getWidth();
      float height = this.getHeight();
      if (this.getPanel().containsViewport(mouseX, mouseY) && this.contains(mouseX, mouseY)) {
         if (ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)x, (double)y, (double)width, 32.0)) {
            if (button == 2) {
               DimasikClient.getInstance().getGuiScreens().getDropdown().openModuleBind(this.module, mouseX, mouseY - 6.0F);
            } else if (button == 0) {
               this.module.toggle();
            } else if (button == 1 && this.widgets.stream().anyMatch(DropdownComponent::isVisible)) {
               this.expanded = !this.expanded;
            }
         } else if (this.expanded && this.contains(mouseX, mouseY)) {
            ObjectListIterator var8 = this.widgets.iterator();

            while (var8.hasNext()) {
               DropdownComponent widget = (DropdownComponent)var8.next();
               if (widget.isVisible()
                  && widget.getVisibilityAnimation().getValue() >= 0.99F
                  && ScreenProjection.containsPoint(
                     (double)mouseX,
                     (double)mouseY,
                     (double)widget.getX(),
                     (double)widget.getY(),
                     (double)widget.getWidth(),
                     (double)(widget.getHeight() * widget.getVisibilityAnimation().getValue())
                  )) {
                  widget.mouseClicked(mouseX, mouseY, button);
                  return;
               }
            }
         }
      }
   }
}
