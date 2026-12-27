package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.textures.FilterMode;
import net.minecraft.resources.Identifier;
import offline.safety.LocalIdentity;
import offline.safety.OptionalProfile;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public final class ClickGuiProfilePanel implements MinecraftAccess {
   private static final String фЫ = "\ue120";
   private static final String ф诶 = null;
   private static final String фБ = null;
   private static final String ф西 = null;
   private static final String фК = null;
   private static final String ф弟 = null;
   private final ModuleBrowserScreen screen;
   private final TimedAnimation openAnimation = new TimedAnimation(0.0F, 7.5F, DoubleEasings.CUBIC_OUT);
   private final ClickGuiProfilePanel.ControlState profileControl = new ClickGuiProfilePanel.ControlState();
   private final ClickGuiProfilePanel.ControlState closeControl = new ClickGuiProfilePanel.ControlState();
   private final ClickGuiProfilePanel.ControlState layoutControl = new ClickGuiProfilePanel.ControlState();
   private final ClickGuiProfilePanel.ControlState scaleControl = new ClickGuiProfilePanel.ControlState();
   private final ClickGuiProfilePanel.ControlState[] layoutChoices = createControlStates(ClickGuiConfig.LayoutMode.values().length);
   private final ClickGuiProfilePanel.ControlState[] languageChoices = createControlStates(2);
   private final ClickGuiProfilePanel.ControlState[] viewChoices = createControlStates(ClickGuiConfig.ModuleViewMode.values().length);
   private final TimedAnimation scaleAnimation = new TimedAnimation(0.0F, 14.0F, DoubleEasings.CUBIC_OUT);
   private boolean open;
   private boolean draggingScale;
   private float dragScale;
   private boolean layoutDropdownOpen;
   private final TimedAnimation dropdownAnimation = new TimedAnimation(0.0F, 14.0F, DoubleEasings.CUBIC_OUT);
   private static final float 衣Д = 7.5F;
   private static final float 衣Ш = 14.0F;
   private static final float 衣Р = 14.0F;
   private static final float 衣з = 0.001F;
   private static final float 衣р = 32.0F;
   private static final float 衣Г = 74.0F;
   private static final float 衣т = 12.0F;
   private static final float 衣А = 0.5F;
   private static final float 衣г = 96.0F;
   private static final float 衣Ж = 0.5F;
   private static final float 衣Э = 12.0F;
   private static final float 衣Й = 84.0F;
   private static final float 衣Ф = 12.0F;
   private static final float 衣Ю = 46.0F;
   private static final float 衣ъ = 34.0F;
   private static final float 衣Л = 0.5F;
   private static final float 衣O = 6.0F;
   private static final float 衣Т = 16.0F;
   private static final float 衣Ч = 58.0F;
   private static final float 衣в = 8.0F;
   private static final float 衣ж = 10.0F;
   private static final float 衣щ = 49.0F;
   private static final float 衣7 = 18.0F;
   private static final float 衣l = 45.0F;
   private static final float 衣о = 0.025F;
   private static final float 衣Ъ = 4.0F;
   private static final float 衣й = 6.0F;
   private static final float 衣Я = 32.0F;
   private static final float 衣Ц = 0.01F;
   private static final float 衣4 = 70.0F;
   private static final float 衣я = 40.0F;
   private static final float 衣5 = 42.0F;
   private static final float 衣э = 45.0F;
   private static final float 衣2 = 66.0F;
   private static final float 衣6 = 44.0F;
   private static final float 衣8 = 23.0F;
   private static final float 衣ю = 12.0F;
   private static final float 衣м = 66.0F;
   private static final float 衣ь = 44.0F;
   private static final float 衣и = 8.0F;
   private static final float 衣е = 10.0F;
   private static final String 衣М = new String("\ue127");
   private static final float 衣ч = 15.0F;
   private static final float 衣п = 16.0F;
   private static final float 衣Ы = 12.0F;
   private static final float 衣诶 = 10.0F;
   private static final float 衣Б = 49.0F;
   private static final float 衣西 = 18.0F;
   private static final double 衣К = 45.0;
   private static final float 衣弟 = 0.001F;
   private static final String 衣О = new String("Настройки интерфейса");
   private static final String 衣В = new String("Interface settings");
   private static final float 衣Ь = 9.0F;
   private static final float 衣У = 16.0F;
   private static final String 衣б = new String("Внешний вид, язык и поведение GUI");
   private static final String 衣С = new String("Appearance, language and GUI behavior");
   private static final float 衣д = 32.0F;
   private static final float 衣И = 11.0F;
   private static final float 衣9 = 72.0F;
   private static final float 衣к = 16.0F;
   private static final float 衣3 = 20.0F;
   private static final float 衣衣 = 30.0F;
   private static final float 衣Х = 280.0F;
   private static final float 衣1 = 58.0F;
   private static final float 衣н = 18.0F;
   private static final float 衣_ = 13.0F;
   private static final float 衣0 = 280.0F;
   private static final float 衣у = 58.0F;
   private static final float 衣I = 38.0F;
   private static final float 衣ы = 10.0F;
   private static final String 衣ш = new String("—");
   private static final String 衣ц = new String("—");
   private static final float ХЕ = 160.0F;
   private static final float ХЗ = 0.4F;
   private static final float ХН = 44.0F;
   private static final float ХЩ = 160.0F;
   private static final float Ха = 0.4F;
   private static final float Хс = 31.0F;
   private static final float Хх = 10.0F;
   private static final float Х必 = 32.0F;
   private static final float ХП = 23.0F;
   private static final double Хф = 22.0;
   private static final double Хл = 26.0;
   private static final String ХД = new String("9");
   private static final float ХШ = 25.0F;
   private static final float ХР = 31.0F;
   private static final float Хз = 9.0F;
   private static final String Хр = new String("\ue120");
   private static final String ХГ = new String("Язык");
   private static final String Хт = new String("Language");
   private static final String ХА = new String("Выберите язык названий модулей, настроек и подсказок. Перевод применяется сразу.");
   private static final String Хг = new String("Choose the language for module names, settings and hints. Changes apply immediately.");
   private static final String ХЖ = new String("\ue125");
   private static final String ХЭ = new String("Масштаб");
   private static final String ХЙ = new String("Scale");
   private static final String ХФ = new String("Настройте размер текста, кнопок и панелей. Перетаскивайте ползунок, чтобы подобрать удобный масштаб.");
   private static final String ХЮ = new String("Adjust the size of text, buttons and panels. Drag the slider to find a comfortable interface scale.");
   private static final String Хъ = new String("\ue126");
   private static final String ХЛ = new String("Компоновка");
   private static final String ХO = new String("Layout");
   private static final String ХТ = new String(
      "Выберите расположение меню и панелей настроек. Компактный вид экономит место, полный показывает больше настроек."
   );
   private static final String ХЧ = new String(
      "Choose how menus and settings panels are arranged. Compact layouts save space; full layouts show more settings."
   );
   private static final String Хв = new String("\ue126");
   private static final String Хж = new String("Модули");
   private static final String Хщ = new String("Modules");
   private static final String Х7 = new String("Карточки сразу раскрывают настройки модулей. Группы собирают их в компактные списки с раскрытием по нажатию.");
   private static final String Хl = new String("Cards show module settings immediately. Groups arrange modules in compact lists that expand when clicked.");
   private static final float Хо = 14.0F;
   private static final float ХЪ = 6.0F;
   private static final String Хй = new String("Русский");
   private static final String ХЯ = new String("English");
   private static final float ХЦ = 0.7F;
   private static final float Х4 = 0.5F;
   private static final float Хя = 100.0F;
   private static final float Х5 = 14.0F;
   private static final float Хэ = 16.0F;
   private static final float Х2 = 12.0F;
   private static final float Х6 = 18.0F;
   private static final float Х8 = 36.0F;
   private static final float Хю = 16.0F;
   private static final float Хм = 4.0F;
   private static final float Хь = 12.0F;
   private static final float Хи = 8.0F;
   private static final double Хе = 24.0;
   private static final float ХМ = 7.0F;
   private static final float Хч = 1.5F;
   private static final float Хп = 3.0F;
   private static final float ХЫ = 1.5F;
   private static final float Х诶 = 0.18F;
   private static final float ХБ = 1.5F;
   private static final float Х西 = 3.0F;
   private static final float ХК = 3.0F;
   private static final float Х弟 = 1.5F;
   private static final float ХО = 0.5F;
   private static final float ХВ = 0.5F;
   private static final float ХЬ = 0.5F;
   private static final float ХУ = 14.0F;
   private static final float Хб = 28.0F;
   private static final double ХС = 30.0;
   private static final float Хд = 30.0F;
   private static final float ХИ = 34.0F;
   private static final float Х9 = 10.0F;
   private static final float Хк = 10.0F;
   private static final float Х3 = 11.0F;
   private static final String Х衣 = new String("<");
   private static final String ХХ = new String(">");
   private static final float Х1 = 20.0F;
   private static final float Хн = 11.0F;
   private static final float Х_ = 9.0F;
   private static final String Х0 = new String("Карточки");
   private static final String Ху = new String("Cards");
   private static final String ХI = new String("Группы");
   private static final String Хы = new String("Groups");
   private static final float Хш = 14.0F;
   private static final float Хц = 6.0F;
   private static final float field_31_415 = 0.001F;
   private static final int field_31_417 = -16777216;
   private static final int field_31_41d = 16777215;
   private static final float field_31_429 = 8.0F;
   private static final float field_31_430 = 8.0F;
   private static final float field_31_441 = 3.0F;
   private static final float field_31_445 = 6.0F;
   private static final double field_31_5fc5 = 27.0;
   private static final float field_31_41f = 0.18F;
   private static final float field_31_444 = 0.08F;
   private static final float field_31_43b = 0.001F;
   private static final float field_31_414 = 4.0F;
   private static final float field_31_428 = 8.0F;
   private static final float field_31_420 = 25.0F;
   private static final float field_31_437 = 5.0F;
   private static final float field_31_440 = 24.0F;
   private static final float field_31_413 = 12.0F;
   private static final float field_31_442 = 8.0F;
   private static final float field_31_410 = 11.0F;
   private static final float field_31_433 = 14.0F;
   private static final float field_31_416 = 17.0F;
   private static final float field_31_42d = 12.0F;
   private static final float field_31_419 = 34.0F;
   private static final float field_31_424 = 16.0F;
   private static final float field_31_42e = 13.0F;
   private static final float field_31_44a = 28.0F;
   private static final float field_31_41b = 44.0F;
   private static final float field_31_4f = 12.0F;
   private static final String field_31_422 = new String("\\s+");
   private static final float field_31_427 = 14.0F;
   private static final float field_31_432 = 36.0F;
   private static final float field_31_436 = 10.0F;
   private static final float field_31_449 = 14.0F;
   private static final float field_31_37 = 36.0F;
   private static final float field_31_6c = 10.0F;
   private static final double field_31_43e = 30.0;
   private static final float field_31_42a = 30.0F;
   private static final float field_31_439 = 0.5F;
   private static final float field_31_42f = 10.0F;
   private static final float field_31_426 = 11.0F;
   private static final float field_31_34 = 14.0F;
   private static final float field_31_44f = 28.0F;
   private static final double field_31_35 = 27.0;
   private static final float field_31_44d = 32.0F;
   private static final float field_31_32 = 23.0F;
   private static final double field_31_36 = 22.0;
   private static final double field_31_38 = 26.0;
   private static final float field_31_44e = 14.0F;
   private static final float field_31_43c = 6.0F;
   private static final double field_31_44c = 30.0;
   private static final float field_31_438 = 14.0F;
   private static final float field_31_435 = 4.0F;
   private static final float field_31_41c = 28.0F;
   private static final double field_31_447 = 24.0;
   private static final double field_31_43f = 30.0;
   private static final float field_31_42b = 14.0F;
   private static final float field_31_8bf6 = 6.0F;
   private static final double field_31_411 = 30.0;
   private static final float field_31_897f = 0.7F;
   private static final float field_31_41a = 18.0F;
   private static final float field_31_5f1f = 36.0F;
   private static final float field_31_41e = 0.5F;
   private static final float field_31_412 = 20.0F;
   private static final float field_31_42c = 20.0F;
   private static final float field_31_423 = 0.7F;
   private static final float field_31_431 = 1.2F;
   private static final float field_31_421 = 0.7F;
   private static final float field_31_434 = 0.5F;
   private static final float field_31_418 = 16.0F;
   private static final float field_31_39 = 12.0F;
   private static final float field_31_43a = 36.0F;
   private static final float field_31_33 = 11.0F;
   private static final float field_31_8863 = 17.0F;
   private static final float field_31_425 = 10.0F;
   private static final float field_31_31 = 7.0F;
   private static final float field_31_43d = 0.06F;
   private static final float field_31_5f = 0.08F;
   private static final float field_31_30 = 0.14F;
   private static final float field_31_443 = 7.0F;
   private static final float field_31_49 = 0.35F;
   private static final float field_31_44b = 0.35F;
   private static final float field_31_448 = 16.0F;
   private static final float field_31_446 = 32.0F;
   private static final float нЕ = 40.0F;
   private static final float нЗ = 40.0F;
   private static final String нН = new String("Пользователь");
   private static final String нЩ = new String("User");
   private static final float на = 0.5F;
   private static final String нс = new String("D");
   private static final String нх = new String("D");
   private static final float н必 = 0.5F;
   private static final String нП = new String("D");
   private static final float нф = 0.5F;
   private static final float нл = 15.0F;
   private static final float нД = 15.0F;
   private static final float нШ = 0.5F;
   private static final float нР = 0.5F;
   private static final float нз = 0.5F;

   private float getContentY() {
      return this.screen.getModuleViewportY() + 58.0F + 8.0F * (1.0F - this.getOpenProgress());
   }

   private static LocalIdentity.Profile getProfile() {
      try {
         OptionalProfile api = OptionalProfile.get();
         return api == null ? null : api.getModel();
      } catch (ReflectiveOperationException var1) {
         return null;
      }
   }

   private static int accentColor() {
      return WindowThemePalette.getColor(ThemeColorRole.MAIN);
   }

   private float getContentWidth() {
      return this.screen.getModuleViewportWidth() - 32.0F;
   }

   public void updateOpenAnimation() {
      this.openAnimation.update(this.open ? 1.0F : 0.0F);
   }

   private void resetControlStates() {
      this.dropdownAnimation.reset(0.0F);
      this.profileControl.reset(false);
      this.closeControl.reset(false);
      this.layoutControl.reset(false);
      this.scaleControl.reset(false);
      this.scaleAnimation.reset((ClickGuiConfig.getScale() - 0.7F) / 0.5F);

      for (ClickGuiConfig.LayoutMode layout : ClickGuiConfig.LayoutMode.values()) {
         this.layoutChoices[layout.ordinal()].reset(layout == ClickGuiConfig.getLayout());
      }

      for (ClickGuiConfig.ModuleViewMode view : ClickGuiConfig.ModuleViewMode.values()) {
         this.viewChoices[view.ordinal()].reset(view == ClickGuiConfig.getModuleView());
      }

      for (int languageIndex = 0; languageIndex < this.languageChoices.length; languageIndex++) {
         this.languageChoices[languageIndex].reset(languageIndex == (ClickGuiConfig.isEnglish() ? 1 : 0));
      }
   }

   private static String ellipsize(String text, float maxWidth, int fontSize) {
      if (GuiRenderContext.getTextWidth(SdfFonts.medium(), text, fontSize) <= maxWidth) {
         return text;
      } else {
         while (!text.isEmpty() && GuiRenderContext.getTextWidth(SdfFonts.medium(), text + "…", fontSize) > maxWidth) {
            text = text.substring(0, text.offsetByCodePoints(text.length(), -1));
         }

         return text + "…";
      }
   }

   public void mouseDragged(float mouseX) {
      this.updateScaleDrag(mouseX);
   }

   public void finishScaleDrag() {
      if (this.draggingScale) {
         ClickGuiConfig.setScale(this.dragScale);
         this.draggingScale = false;
         this.saveConfig();
      }
   }

   public boolean isOpen() {
      return this.open;
   }

   private void drawRightAlignedText(String text, float y, int color) {
      drawText(text, this.getContentX() + this.getContentWidth() - 17.0F - GuiRenderContext.getTextWidth(SdfFonts.medium(), text, 10), y, 10.0F, color);
   }

   private float getCardWidth() {
      return (this.getContentWidth() - 12.0F) * 0.5F;
   }

   private void drawDivider(float y) {
      GuiRenderContext.drawRoundedRect(
         this.getContentX() + 16.0F, y, this.getContentWidth() - 32.0F, 1.0F, 0.0F, WindowThemePalette.getColor(ThemeColorRole.OUTLINE)
      );
   }

   public void close() {
      this.finishScaleDrag();
      this.open = false;
      this.layoutDropdownOpen = false;
   }

   private static int activeTextColor() {
      return WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT);
   }

   private static String getProfileName(LocalIdentity.Profile profile) {
      return profile != null && profile.getName() != null && !profile.getName().isBlank() ? profile.getName() : MC.getUser().getName();
   }

   private float getContentHeight() {
      return this.screen.getModuleViewportHeight() - 74.0F;
   }

   private void drawChoice(ClickGuiProfilePanel.ControlState control, float x, float y, float width, String label, boolean selected, float mouseX, float mouseY) {
      control.update(ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)x, (double)y, (double)width, 30.0), selected);
      drawControlBackground(x, y, width, 30.0F, control);
      drawText(label, x + (width - GuiRenderContext.getTextWidth(SdfFonts.medium(), label, 11)) * 0.5F, y + 10.0F, 11.0F, control.getTextColor());
   }

   private void renderSettings(float mouseX, float mouseY) {
      this.dropdownAnimation.update(this.layoutDropdownOpen ? 1.0F : 0.0F);
      float contentX = this.getContentX();
      float contentY = this.getContentY();
      float contentWidth = this.getContentWidth();
      drawCardBackground(contentX, contentY, contentWidth, 72.0F);
      LocalIdentity.Profile profile = getProfile();
      drawAvatar(contentX + 16.0F, contentY + 20.0F, 30.0F);
      drawText(ellipsize(getProfileName(profile), contentWidth - 280.0F, 13), contentX + 58.0F, contentY + 18.0F, 13.0F, activeTextColor());
      drawText(ellipsize(getProfileRole(profile), contentWidth - 280.0F, 10), contentX + 58.0F, contentY + 38.0F, 10.0F, inactiveTextColor());
      String uid = profile == null ? 衣ш : String.valueOf(profile.getUserIdentifier());
      String subscription = profile != null && profile.getSubscriptionObject() != null ? profile.getSubscriptionObject().getStringTill() : 衣ц;
      String accountInfo = "UID " + uid + " · " + subscription;
      drawText(
         ellipsize(accountInfo, Math.min(160.0F, contentWidth * 0.4F), 10),
         contentX
            + contentWidth
            - 44.0F
            - GuiRenderContext.getTextWidth(SdfFonts.medium(), ellipsize(accountInfo, Math.min(160.0F, contentWidth * 0.4F), 10), 10),
         contentY + 31.0F,
         10.0F,
         inactiveTextColor()
      );
      this.closeControl
         .update(
            ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(contentX + contentWidth - 32.0F), (double)(contentY + 23.0F), 22.0, 26.0),
            false
         );
      drawIcon(ХД, contentX + contentWidth - 25.0F, contentY + 31.0F, 9.0F, this.closeControl.getTextColor());
      this.drawSettingsCard(0, Хр, Localization.choose(ХГ, Хт), Localization.choose(ХА, Хг));
      this.drawSettingsCard(1, ХЖ, Localization.choose(ХЭ, ХЙ), Localization.choose(ХФ, ХЮ));
      this.drawSettingsCard(2, Хъ, Localization.choose(ХЛ, ХO), Localization.choose(ХТ, ХЧ));
      this.drawSettingsCard(3, Хв, Localization.choose(Хж, Хщ), Localization.choose(Х7, Хl));

      for (int languageIndex = 0; languageIndex < 2; languageIndex++) {
         this.drawChoice(
            this.languageChoices[languageIndex],
            this.getCardX(0) + 14.0F + (float)languageIndex * (this.getChoiceWidth() + 6.0F),
            this.getControlY(0),
            this.getChoiceWidth(),
            languageIndex == 0 ? Хй : ХЯ,
            ClickGuiConfig.isEnglish() == (languageIndex == 1),
            mouseX,
            mouseY
         );
      }

      float scale = this.draggingScale ? this.dragScale : ClickGuiConfig.getScale();
      float normalizedScale = Math.clamp((scale - 0.7F) / 0.5F, 0.0F, 1.0F);
      if (this.draggingScale) {
         this.scaleAnimation.reset(normalizedScale);
      } else {
         this.scaleAnimation.update(normalizedScale);
      }

      String scaleLabel = Math.round(scale * 100.0F) + "%";
      drawText(
         scaleLabel,
         this.getCardX(1) + this.getCardWidth() - 14.0F - GuiRenderContext.getTextWidth(SdfFonts.medium(), scaleLabel, 12),
         this.getCardY(1) + 16.0F,
         12.0F,
         accentColor()
      );
      float trackX = this.getCardX(1) + 18.0F;
      float trackWidth = this.getCardWidth() - 36.0F;
      float trackY = this.getControlY(1) + 16.0F;
      this.scaleControl
         .update(
            ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(trackX - 4.0F), (double)(trackY - 12.0F), (double)(trackWidth + 8.0F), 24.0),
            this.draggingScale
         );
      float filledWidth = trackWidth * this.scaleAnimation.getValue();
      float thumbSize = 7.0F + this.scaleControl.getHover();
      GuiRenderContext.drawRoundedRect(trackX, trackY - 1.5F, trackWidth, 3.0F, 1.5F, ColorUtils.withOpacity(inactiveTextColor(), 0.18F));
      GuiRenderContext.drawRoundedRect(trackX, trackY - 1.5F, Math.max(3.0F, filledWidth), 3.0F, 1.5F, accentColor());
      GuiRenderContext.drawRoundedRect(
         trackX + filledWidth - thumbSize * 0.5F, trackY - thumbSize * 0.5F, thumbSize, thumbSize, thumbSize * 0.5F, activeTextColor()
      );
      float layoutX = this.getCardX(2) + 14.0F;
      float layoutWidth = this.getCardWidth() - 28.0F;
      this.layoutControl
         .update(
            ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)layoutX, (double)this.getControlY(2), (double)layoutWidth, 30.0),
            this.layoutDropdownOpen
         );
      drawControlBackground(layoutX, this.getControlY(2), layoutWidth, 30.0F, this.layoutControl);
      drawText(
         ellipsize(ClickGuiConfig.getLayout().getLabel(), layoutWidth - 34.0F, 11), layoutX + 10.0F, this.getControlY(2) + 10.0F, 11.0F, activeTextColor()
      );
      drawIcon(this.layoutDropdownOpen ? Х衣 : ХХ, layoutX + layoutWidth - 20.0F, this.getControlY(2) + 11.0F, 9.0F, inactiveTextColor());

      for (ClickGuiConfig.ModuleViewMode view : ClickGuiConfig.ModuleViewMode.values()) {
         String viewLabel = view == ClickGuiConfig.ModuleViewMode.CARDS ? Localization.choose(Х0, Ху) : Localization.choose(ХI, Хы);
         this.drawChoice(
            this.viewChoices[view.ordinal()],
            this.getCardX(3) + 14.0F + (float)view.ordinal() * (this.getChoiceWidth() + 6.0F),
            this.getControlY(3),
            this.getChoiceWidth(),
            viewLabel,
            view == ClickGuiConfig.getModuleView(),
            mouseX,
            mouseY
         );
      }

      if (this.dropdownAnimation.getValue() > 0.001F) {
         float previousOpacity = GuiRenderContext.getOpacity();
         GuiRenderContext.setOpacity(previousOpacity * this.dropdownAnimation.getValue());
         float dropdownHeight = (float)(ClickGuiConfig.LayoutMode.values().length * 27 + 4);
         int dropdownColor = 0xFF000000 | WindowThemePalette.getPanelBackground() & 16777215;
         GuiRenderContext.drawRoundedRect(layoutX, this.getLayoutDropdownY(), layoutWidth, dropdownHeight, 8.0F, dropdownColor);
         GuiRenderContext.drawOutline(layoutX, this.getLayoutDropdownY(), layoutWidth, dropdownHeight, 1.0F, 8.0F, WindowThemePalette.getOutlineColor());

         for (ClickGuiConfig.LayoutMode layout : ClickGuiConfig.LayoutMode.values()) {
            float choiceY = this.getLayoutDropdownY() + 2.0F + (float)(layout.ordinal() * 27);
            ClickGuiProfilePanel.ControlState control = this.layoutChoices[layout.ordinal()];
            control.update(
               ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(layoutX + 3.0F), (double)choiceY, (double)(layoutWidth - 6.0F), 27.0),
               layout == ClickGuiConfig.getLayout()
            );
            float highlightAlpha = 0.18F * control.getSelection() + 0.08F * control.getHover();
            if (highlightAlpha > 0.001F) {
               GuiRenderContext.drawRoundedRect(
                  layoutX + 4.0F, choiceY + 1.0F, layoutWidth - 8.0F, 25.0F, 5.0F, ColorUtils.withOpacity(accentColor(), highlightAlpha)
               );
            }

            drawText(ellipsize(layout.getLabel(), layoutWidth - 24.0F, 11), layoutX + 12.0F, choiceY + 8.0F, 11.0F, control.getTextColor());
         }

         GuiRenderContext.setOpacity(previousOpacity);
      }
   }

   private static void drawIcon(String icon, float x, float y, float size, int color) {
      int fontSize = Math.round(size);
      float glyphWidth = SdfFonts.icons().getRenderer().getGlyphWidth(icon.codePointAt(0), (float)fontSize);
      GuiRenderContext.drawText(
         SdfFonts.icons(),
         icon,
         x + (size - glyphWidth) * 0.5F,
         GuiRenderContext.getTextCenteredY(SdfFonts.icons(), icon, y + size * 0.5F, (float)fontSize),
         fontSize,
         color
      );
   }

   private float getOpenProgress() {
      return Math.clamp(this.openAnimation.getValue(), 0.0F, 1.0F);
   }

   public void renderPanel(float mouseX, float mouseY) {
      float progress = this.getOpenProgress();
      if (!(progress < 0.001F)) {
         float previousOpacity = GuiRenderContext.getOpacity();
         GuiRenderContext.pushScissor(
            this.screen.getModuleViewportX(), this.screen.getModuleViewportY(), this.screen.getModuleViewportWidth(), this.screen.getModuleViewportHeight()
         );

         try {
            GuiRenderContext.setOpacity(previousOpacity * progress);
            drawText(Localization.choose(衣О, 衣В), this.getContentX(), this.screen.getModuleViewportY() + 9.0F, 16.0F, activeTextColor());
            drawText(Localization.choose(衣б, 衣С), this.getContentX(), this.screen.getModuleViewportY() + 32.0F, 11.0F, inactiveTextColor());
            this.renderSettings(mouseX, mouseY);
         } finally {
            GuiRenderContext.setOpacity(previousOpacity);
            GuiRenderContext.popScissor();
         }
      }
   }

   private static void drawAvatar(float x, float y, float size) {
      Identifier texture = DiscordAvatarTexture.getAvatarTexture();
      if (texture == null) {
         GuiRenderContext.drawRoundedRect(x, y, size, size, size * 0.5F, WindowThemePalette.getInactiveStateColor());
         drawText(
            нс,
            x + (size - GuiRenderContext.getTextWidth(SdfFonts.medium(), нх, 15)) * 0.5F,
            GuiRenderContext.getTextCenteredY(SdfFonts.medium(), нП, y + size * 0.5F, 15.0F),
            15.0F,
            inactiveTextColor()
         );
      } else {
         GuiRenderContext.drawTexture(
            x, y, size, size, new Vector4f(size * 0.5F), new Vector4f(0.0F, 0.0F, 1.0F, 1.0F), new Vector4i(-1), texture, FilterMode.LINEAR
         );
      }
   }

   private static void drawCardBackground(float x, float y, float width, float height) {
      GuiRenderContext.drawRoundedRect(x, y, width, height, WindowThemePalette.negativeRadius(40.0F), WindowThemePalette.getTranslucentBackground());
      GuiRenderContext.drawOutline(x, y, width, height, 1.0F, WindowThemePalette.negativeRadius(40.0F), WindowThemePalette.getOutlineColor());
   }

   public float getLeftInset() {
      return 0.0F;
   }

   private float getCardY(int index) {
      return this.getContentY() + 84.0F + (float)(index / 2) * (this.getCardHeight() + 12.0F);
   }

   public void reset() {
      this.close();
      this.openAnimation.reset(0.0F);
      this.resetControlStates();
   }

   public boolean isProfileHovered(float mouseX, float mouseY) {
      return ScreenProjection.containsPoint(
         (double)mouseX,
         (double)mouseY,
         (double)(this.screen.getGuiX() + 10.0F),
         (double)(this.screen.getGuiY() + 49.0F),
         (double)(this.screen.getSidebarWidth() - 18.0F),
         45.0
      );
   }

   private float getContentX() {
      return this.screen.getModuleViewportX() + 16.0F;
   }

   private float getCardHeight() {
      return (this.getContentHeight() - 96.0F) * 0.5F;
   }

   public void toggle() {
      this.profileControl.markPressed();
      if (this.open) {
         this.close();
      } else {
         this.open = true;
         this.layoutDropdownOpen = false;
      }
   }

   private static String getProfileRole(LocalIdentity.Profile profile) {
      return profile != null && profile.getRole() != null ? profile.getRole().toString() : Localization.choose(нН, нЩ);
   }

   private float getChoiceWidth() {
      return (this.getCardWidth() - 34.0F) * 0.5F;
   }

   public boolean keyPressed(int keyCode) {
      if (!this.open) {
         return false;
      } else {
         if (keyCode == 256) {
            if (this.layoutDropdownOpen) {
               this.layoutDropdownOpen = false;
            } else {
               this.close();
            }
         }

         return true;
      }
   }

   private float getCardX(int index) {
      return this.getContentX() + (float)(index % 2) * (this.getCardWidth() + 12.0F);
   }

   public boolean mouseClicked(float mouseX, float mouseY, int button) {
      if (!this.open) {
         return false;
      } else if (!ScreenProjection.containsPoint(
         (double)mouseX,
         (double)mouseY,
         (double)this.screen.getModuleViewportX(),
         (double)this.screen.getModuleViewportY(),
         (double)this.screen.getModuleViewportWidth(),
         (double)this.screen.getModuleViewportHeight()
      )) {
         this.close();
         return false;
      } else if (button != 0) {
         return true;
      } else {
         float dropdownX = this.getCardX(2) + 14.0F;
         float dropdownWidth = this.getCardWidth() - 28.0F;
         if (this.layoutDropdownOpen) {
            for (ClickGuiConfig.LayoutMode layout : ClickGuiConfig.LayoutMode.values()) {
               if (ScreenProjection.containsPoint(
                  (double)mouseX,
                  (double)mouseY,
                  (double)dropdownX,
                  (double)(this.getLayoutDropdownY() + 2.0F + (float)(layout.ordinal() * 27)),
                  (double)dropdownWidth,
                  27.0
               )) {
                  this.layoutChoices[layout.ordinal()].markPressed();
                  this.layoutDropdownOpen = false;
                  this.screen.setLayout(layout);
                  this.saveConfig();
                  return true;
               }
            }

            this.layoutDropdownOpen = false;
            return true;
         } else if (ScreenProjection.containsPoint(
            (double)mouseX, (double)mouseY, (double)(this.getContentX() + this.getContentWidth() - 32.0F), (double)(this.getContentY() + 23.0F), 22.0, 26.0
         )) {
            this.close();
            return true;
         } else {
            for (int languageIndex = 0; languageIndex < 2; languageIndex++) {
               if (ScreenProjection.containsPoint(
                  (double)mouseX,
                  (double)mouseY,
                  (double)(this.getCardX(0) + 14.0F + (float)languageIndex * (this.getChoiceWidth() + 6.0F)),
                  (double)this.getControlY(0),
                  (double)this.getChoiceWidth(),
                  30.0
               )) {
                  this.languageChoices[languageIndex].markPressed();
                  ClickGuiConfig.setEnglish(languageIndex == 1);
                  this.saveConfig();
                  return true;
               }
            }

            if (ScreenProjection.containsPoint(
               (double)mouseX,
               (double)mouseY,
               (double)(this.getCardX(1) + 14.0F),
               (double)(this.getControlY(1) + 4.0F),
               (double)(this.getCardWidth() - 28.0F),
               24.0
            )) {
               this.draggingScale = true;
               this.updateScaleDrag(mouseX);
               return true;
            } else if (ScreenProjection.containsPoint(
               (double)mouseX, (double)mouseY, (double)dropdownX, (double)this.getControlY(2), (double)dropdownWidth, 30.0
            )) {
               this.layoutDropdownOpen = true;
               return true;
            } else {
               for (ClickGuiConfig.ModuleViewMode view : ClickGuiConfig.ModuleViewMode.values()) {
                  if (ScreenProjection.containsPoint(
                     (double)mouseX,
                     (double)mouseY,
                     (double)(this.getCardX(3) + 14.0F + (float)view.ordinal() * (this.getChoiceWidth() + 6.0F)),
                     (double)this.getControlY(3),
                     (double)this.getChoiceWidth(),
                     30.0
                  )) {
                     this.viewChoices[view.ordinal()].markPressed();
                     this.screen.setModuleView(view);
                     this.saveConfig();
                     return true;
                  }
               }

               return true;
            }
         }
      }
   }

   private static void drawControlBackground(float x, float y, float width, float height, ClickGuiProfilePanel.ControlState control) {
      float selection = control.getSelection();
      GuiRenderContext.drawRoundedRect(
         x,
         y,
         width,
         height,
         7.0F,
         ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.SELECTED), 0.06F + 0.08F * control.getHover() + 0.14F * selection)
      );
      GuiRenderContext.drawOutline(
         x,
         y,
         width,
         height,
         1.0F,
         7.0F,
         ColorUtils.lerpRgbaVector(
            WindowThemePalette.getColor(ThemeColorRole.OUTLINE), ColorUtils.withOpacity(accentColor(), 0.35F), Math.max(selection, control.getHover() * 0.35F)
         )
      );
   }

   private float getLayoutDropdownY() {
      return this.getControlY(2) - (float)(ClickGuiConfig.LayoutMode.values().length * 27) - 6.0F;
   }

   private float getControlY(int index) {
      return this.getCardY(index) + this.getCardHeight() - 46.0F;
   }

   private static int inactiveTextColor() {
      return WindowThemePalette.getColor(ThemeColorRole.DEACTIVE_TEXT);
   }

   public boolean isVisible() {
      return this.open || this.getOpenProgress() > 0.001F;
   }

   private static ClickGuiProfilePanel.ControlState[] createControlStates(int count) {
      ClickGuiProfilePanel.ControlState[] states = new ClickGuiProfilePanel.ControlState[count];

      for (int index = 0; index < count; index++) {
         states[index] = new ClickGuiProfilePanel.ControlState();
      }

      return states;
   }

   private void drawSettingsCard(int index, String icon, String title, String description) {
      float cardX = this.getCardX(index);
      float cardY = this.getCardY(index);
      drawCardBackground(cardX, cardY, this.getCardWidth(), this.getCardHeight());
      drawIcon(icon, cardX + 14.0F, cardY + 17.0F, 12.0F, accentColor());
      drawText(title, cardX + 34.0F, cardY + 16.0F, 13.0F, activeTextColor());
      float textWidth = this.getCardWidth() - 28.0F;
      int maxLines = Math.max(1, Math.min(3, (int)((this.getControlY(index) - cardY - 44.0F) / 12.0F)));
      String line = "";
      int lineIndex = 0;

      for (String word : description.split(field_31_422)) {
         String candidateLine = line.isEmpty() ? word : line + " " + word;
         if (!line.isEmpty() && GuiRenderContext.getTextWidth(SdfFonts.medium(), candidateLine, 10) > textWidth) {
            drawText(ellipsize(line, textWidth, 10), cardX + 14.0F, cardY + 36.0F + (float)(lineIndex * 12), 10.0F, inactiveTextColor());
            if (++lineIndex >= maxLines) {
               return;
            }

            line = word;
         } else {
            line = candidateLine;
         }
      }

      if (!line.isEmpty()) {
         drawText(ellipsize(line, textWidth, 10), cardX + 14.0F, cardY + 36.0F + (float)(lineIndex * 12), 10.0F, inactiveTextColor());
      }
   }

   public void renderProfile(float mouseX, float mouseY) {
      float profileX = this.screen.getGuiX() + 10.0F;
      float profileY = this.screen.getGuiY() + 49.0F;
      float profileWidth = this.screen.getSidebarWidth() - 18.0F;
      this.profileControl.update(this.isProfileHovered(mouseX, mouseY), this.open);
      Matrix4f previousMatrix = new Matrix4f(GuiRenderContext.getMatrix());
      ScreenProjection.scaleAroundRect(profileX, profileY, profileWidth, 45.0F, 1.0F - this.profileControl.getPress() * 0.025F);

      try {
         drawAvatar(profileX + 4.0F, profileY + 6.0F, 32.0F);
         float labelAlpha = this.screen.getSidebarLabelAlpha();
         if (labelAlpha > 0.01F && profileWidth > 70.0F) {
            float previousOpacity = GuiRenderContext.getOpacity();
            GuiRenderContext.pushScissor(profileX + 40.0F, profileY, Math.max(0.0F, profileWidth - 42.0F), 45.0F);

            try {
               GuiRenderContext.setOpacity(previousOpacity * labelAlpha);
               LocalIdentity.Profile profile = getProfile();
               drawText(ellipsize(getProfileName(profile), profileWidth - 66.0F, 12), profileX + 44.0F, profileY + 23.0F, 12.0F, activeTextColor());
               drawText(ellipsize(getProfileRole(profile), profileWidth - 66.0F, 10), profileX + 44.0F, profileY + 8.0F, 10.0F, inactiveTextColor());
               drawIcon(衣М, profileX + profileWidth - 15.0F, profileY + 16.0F, 12.0F, inactiveTextColor());
            } finally {
               GuiRenderContext.setOpacity(previousOpacity);
               GuiRenderContext.popScissor();
            }
         }
      } finally {
         GuiRenderContext.setMatrix(previousMatrix);
      }
   }

   private static void drawText(String text, float x, float y, float size, int color) {
      GuiRenderContext.drawText(SdfFonts.medium(), text, x, y, Math.round(size), color);
   }

   private void drawSectionHeader(String icon, String text, float y) {
      drawIcon(icon, this.getContentX() + 16.0F, y + 1.0F, 12.0F, inactiveTextColor());
      drawText(text, this.getContentX() + 36.0F, y + 1.0F, 11.0F, activeTextColor());
   }

   public ClickGuiProfilePanel(ModuleBrowserScreen screen) {
      this.screen = screen;
      this.resetControlStates();
   }

   public void saveConfig() {
      ConfigRegistry configs = DimasikClient.getInstance().getManagers().getConfigs();
      String activeConfig = configs.getActiveConfigName();
      configs.getModules().save();
      configs.setActiveConfigName(activeConfig);
   }

   private void updateScaleDrag(float mouseX) {
      if (this.draggingScale) {
         this.dragScale = Math.clamp(
            (float)Math.round((0.7F + (mouseX - this.getCardX(1) - 18.0F) / (this.getCardWidth() - 36.0F) * 0.5F) * 20.0F) / 20.0F, 0.7F, 1.2F
         );
      }
   }

   private static final class ControlState {
      private final TimedAnimation hoverAnimation = new TimedAnimation(0.0F, 12.0F, DoubleEasings.CUBIC_OUT);
      private final TimedAnimation selectionAnimation = new TimedAnimation(0.0F, 9.0F, DoubleEasings.CUBIC_OUT);
      private final TimedAnimation pressAnimation = new TimedAnimation(0.0F, 24.0F, DoubleEasings.CUBIC_OUT);
      private long pressedAt;
      private static final float Ейы = 12.0F;
      private static final float Ейш = 9.0F;
      private static final float Ейц = 24.0F;
      private static final long ЕЯЕ = 110000000L;
      private static final float ЕЯЗ = 0.025F;
      private static final float ЕЯН = 0.045F;

      int getTextColor() {
         return ColorUtils.lerpRgbaVector(
            ColorUtils.lerpRgbaVector(ClickGuiProfilePanel.inactiveTextColor(), ClickGuiProfilePanel.activeTextColor(), this.getHover()),
            ClickGuiProfilePanel.accentColor(),
            this.getSelection()
         );
      }

      float getHover() {
         return this.hoverAnimation.getValue();
      }

      float getPress() {
         return this.pressAnimation.getValue();
      }

      float getSelection() {
         return this.selectionAnimation.getValue();
      }

      void markPressed() {
         this.pressedAt = System.nanoTime();
      }

      float getScale() {
         return 1.0F + 0.025F * this.getHover() - 0.045F * this.getPress();
      }

      void reset(boolean selected) {
         this.hoverAnimation.reset(0.0F);
         this.selectionAnimation.reset(selected ? 1.0F : 0.0F);
         this.pressAnimation.reset(0.0F);
         this.pressedAt = 0L;
      }

      void update(boolean hovered, boolean selected) {
         this.hoverAnimation.update(hovered ? 1.0F : 0.0F);
         this.selectionAnimation.update(selected ? 1.0F : 0.0F);
         this.pressAnimation.update(this.pressedAt != 0L && System.nanoTime() - this.pressedAt < 110000000L ? 1.0F : 0.0F);
      }
   }
}
