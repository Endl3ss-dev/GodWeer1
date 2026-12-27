package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class DropdownSettingWidgets {
   private DropdownSettingWidgets() {
   }

   public static DropdownComponent create(Setting<?> setting) {
      if (setting instanceof MinMaxSetting range) return new DropdownMinMaxWidget(range);
      if (setting instanceof BooleanSetting booleanSetting) {
         return new DropdownBooleanWidget(booleanSetting);
      } else if (setting instanceof SliderSetting sliderSetting) {
         return new DropdownSliderWidget(sliderSetting);
      } else if (setting instanceof ModeSetting modeSetting) {
         return new DropdownModeWidget(modeSetting);
      } else if (setting instanceof MultiToggleSetting multiToggleSetting) {
         return new DropdownMultiToggleWidget(multiToggleSetting);
      } else if (setting instanceof TextSetting textSetting) {
         return new DropdownTextWidget(textSetting);
      } else if (setting instanceof KeybindSetting keybindSetting) {
         return new DropdownKeybindWidget(keybindSetting);
      } else if (setting instanceof ColorSetting colorSetting) {
         return new DropdownColorWidget(colorSetting);
      } else if (setting instanceof Vector2Setting vectorSetting) {
         return new DropdownVector2Widget(vectorSetting);
      } else if (setting instanceof ActionSetting actionSetting) {
         return new DropdownActionWidget(actionSetting);
      } else {
         return setting instanceof SettingLabel label ? new DropdownLabelWidget(label) : null;
      }
   }
}
