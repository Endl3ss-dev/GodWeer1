package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import dimasik.script.api.ClientModule;
import dimasik.script.api.ModuleOption;
import java.util.ArrayList;
import java.util.List;
import org.joml.Vector2f;
import org.joml.Vector2fc;
public final class ScriptModuleAccess {
   private static final String BIND_OPTION_ID = new String("bind");
   private static final String MODULE_BIND_LABEL = new String("Клавиша модуля");
   private static final String MODULE_BIND_TYPE = new String("bind");
   private static final String BOOLEAN_TYPE = new String("toggle");
   private static final String SLIDER_TYPE = new String("slider");
   private static final String MODE_TYPE = new String("choice");
   private static final String MULTI_TOGGLE_TYPE = new String("group");
   private static final String MULTI_OPTION_TYPE = new String("toggle");
   private static final String VECTOR_LOW_TYPE = new String("slider");
   private static final String VECTOR_HIGH_TYPE = new String("slider");
   private static final String TEXT_TYPE = new String("text");
   private static final String COLOR_TYPE = new String("color");
   private static final String COLOR_FORMAT = new String("%08X");
   private static final String KEYBIND_TYPE = new String("bind");
   private static final String READ_ONLY_GROUP_TYPE = new String("group");
   private static final String TRUE_TEXT = new String("true");
   private static final String FALSE_TEXT = new String("false");
   private static final String INVALID_BOOLEAN_MESSAGE = new String("Expected true or false");
   private static final String INVALID_KEY_MESSAGE = new String("Invalid key");
   private static final String INVALID_VALUE_MESSAGE = new String("Invalid setting value");
   private static final String BIND_MUTATION_ID = new String("bind");
   private static final String OPTION_SEPARATOR = new String(":");
   private static final String NONFINITE_SLIDER_MESSAGE = new String("Expected a finite number");
   private static final String UNKNOWN_CHOICE_MESSAGE = new String("Unknown choice");
   private static final String NONFINITE_VECTOR_MESSAGE = new String("Expected a finite number");
   private static final String VECTOR_LOW_COMPONENT = new String("low");
   private static final String COLOR_PREFIX_PATTERN = new String("^(#|0[xX])");
   private static final String ARGB_PATTERN = new String("[0-9a-fA-F]{8}");
   private static final String INVALID_COLOR_MESSAGE = new String("Цвет: 8 символов AARRGGBB");
   private static final String READ_ONLY_MESSAGE = new String("Setting is read-only");
   private static final String INVISIBLE_OPTION_MESSAGE = new String("Setting is no longer visible");

   private ScriptModuleAccess() {
   }

   static List<ModuleOption> moduleOptions(String moduleName) {
      Module module = findModule(moduleName);
      ArrayList options = new ArrayList();
      options.add(simpleOption(BIND_OPTION_ID, Localization.translate(MODULE_BIND_LABEL), MODULE_BIND_TYPE, module.getKeyBinding().getKeyCode() + ""));
      List settings = module.getSettings();

      for (int settingIndex = 0; settingIndex < settings.size(); settingIndex++) {
         Setting setting = (Setting)settings.get(settingIndex);
         if (setting.getVisibility().getAsBoolean()) {
            String optionId = settingIndex + "";
            String displayName = setting.getName();
            if (setting instanceof BooleanSetting booleanSetting) {
               options.add(simpleOption(optionId, displayName, BOOLEAN_TYPE, booleanSetting.getValue() + ""));
            } else if (setting instanceof SliderSetting sliderSetting) {
               options.add(
                  new ModuleOption(
                     optionId,
                     displayName,
                     SLIDER_TYPE,
                     sliderSetting.getValue() + "",
                     (double)sliderSetting.getMinimum(),
                     (double)sliderSetting.getMaximum(),
                     (double)sliderSetting.getStep(),
                     List.of()
                  )
               );
            } else if (!(setting instanceof ModeSetting)) {
               if (setting instanceof MultiToggleSetting) {
                  MultiToggleSetting multiToggle = (MultiToggleSetting)setting;
                  options.add(simpleOption(optionId, displayName, MULTI_TOGGLE_TYPE, ""));

                  for (int toggleIndex = 0; toggleIndex < multiToggle.getValue().size(); toggleIndex++) {
                     SettingOption toggle = multiToggle.getValue().get(toggleIndex);
                     if (toggle.getVisibility().getAsBoolean()) {
                        options.add(simpleOption(optionId + ":" + toggleIndex, toggle.getName(), MULTI_OPTION_TYPE, toggle.isSelected() + ""));
                     }
                  }
               } else if (setting instanceof Vector2Setting vectorSetting) {
                  float minimumGap = Math.max(0.0F, vectorSetting.getMinimumGap());
                  options.add(
                     new ModuleOption(
                        optionId + ":low",
                        displayName + " · min",
                        VECTOR_LOW_TYPE,
                        vectorSetting.getValue().x + "",
                        (double)vectorSetting.getBounds().x,
                        (double)Math.max(vectorSetting.getBounds().x, vectorSetting.getValue().y - minimumGap),
                        (double)vectorSetting.getStep(),
                        List.of()
                     )
                  );
                  options.add(
                     new ModuleOption(
                        optionId + ":high",
                        displayName + " · max",
                        VECTOR_HIGH_TYPE,
                        vectorSetting.getValue().y + "",
                        (double)Math.min(vectorSetting.getBounds().y, vectorSetting.getValue().x + minimumGap),
                        (double)vectorSetting.getBounds().y,
                        (double)vectorSetting.getStep(),
                        List.of()
                     )
                  );
               } else if (setting instanceof TextSetting textSetting) {
                  options.add(simpleOption(optionId, displayName, TEXT_TYPE, textSetting.getValue()));
               } else if (setting instanceof ColorSetting colorSetting) {
                  options.add(simpleOption(optionId, displayName, COLOR_TYPE, String.format(COLOR_FORMAT, colorSetting.getValue())));
               } else if (setting instanceof KeybindSetting keybindSetting) {
                  options.add(simpleOption(optionId, displayName, KEYBIND_TYPE, keybindSetting.getValue() + ""));
               } else {
                  options.add(simpleOption(optionId, displayName, READ_ONLY_GROUP_TYPE, ""));
               }
            } else {
               ModeSetting modeSetting = (ModeSetting)setting;
               ArrayList choices = new ArrayList();

               for (SettingOption choice : modeSetting.getValue()) {
                  if (choice.getVisibility().getAsBoolean()) {
                     choices.add(choice.getName());
                  }
               }

               options.add(
                  new ModuleOption(
                     optionId,
                     displayName,
                     MODE_TYPE,
                     modeSetting.getSelectedOption() == null ? "" : modeSetting.getSelectedOption().getName(),
                     0.0,
                     0.0,
                     0.0,
                     choices
                  )
               );
            }
         }
      }

      return List.copyOf(options);
   }

   static void setModuleOption(String moduleName, String optionId, String value) {
      if (value != null && value.length() <= 2048) {
         Module module = findModule(moduleName);
         ModuleOption option = moduleOptions(moduleName)
            .stream()
            .filter(candidate -> candidate.id().equals(optionId))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException(INVISIBLE_OPTION_MESSAGE));
         if (optionId.equals(BIND_MUTATION_ID)) {
            module.getKeyBinding().setKeyCode(parseKey(value));
         } else {
            String[] components = optionId.split(OPTION_SEPARATOR, 2);
            Setting setting = module.getSettings().get(Integer.parseInt(components[0]));
            if (setting instanceof BooleanSetting booleanSetting) {
               booleanSetting.setValue(Boolean.valueOf(parseBoolean(value)));
            } else if (setting instanceof SliderSetting sliderSetting) {
               float sliderValue = Float.parseFloat(value);
               if (!Float.isFinite(sliderValue)) {
                  throw new IllegalArgumentException(NONFINITE_SLIDER_MESSAGE);
               }

               sliderSetting.setValue(sliderValue);
            } else if (setting instanceof ModeSetting modeSetting) {
               if (!option.choices().contains(value)) {
                  throw new IllegalArgumentException(UNKNOWN_CHOICE_MESSAGE);
               }

               modeSetting.selectByName(value);
            } else {
               if (setting instanceof MultiToggleSetting multiToggle && components.length == 2) {
                  multiToggle.getValue().get(Integer.parseInt(components[1])).setSelected(parseBoolean(value));
                  return;
               }

               if (setting instanceof Vector2Setting vectorSetting && components.length == 2) {
                  double roundedValue = Double.parseDouble(value);
                  if (!Double.isFinite(roundedValue)) {
                     throw new IllegalArgumentException(NONFINITE_VECTOR_MESSAGE);
                  }

                  if (option.step() > 0.0) {
                     roundedValue = (double)Math.round(roundedValue / option.step()) * option.step();
                  }

                  float componentValue = (float)Math.clamp(roundedValue, option.min(), option.max());
                  Vector2f vector = new Vector2f((Vector2fc)vectorSetting.getValue());
                  if (components[1].equals(VECTOR_LOW_COMPONENT)) {
                     vector.x = componentValue;
                  } else {
                     vector.y = componentValue;
                  }

                  vectorSetting.setValue(vector);
                  return;
               }

               if (setting instanceof TextSetting textSetting) {
                  textSetting.setValue(value);
               } else if (setting instanceof ColorSetting colorSetting) {
                  String hexColor = value.replaceFirst(COLOR_PREFIX_PATTERN, "");
                  if (!hexColor.matches(ARGB_PATTERN)) {
                     throw new IllegalArgumentException(Localization.translate(INVALID_COLOR_MESSAGE));
                  }

                  colorSetting.setValue(Integer.valueOf((int)Long.parseLong(hexColor, 16)));
               } else {
                  if (!(setting instanceof KeybindSetting keybindSetting)) {
                     throw new IllegalArgumentException(READ_ONLY_MESSAGE);
                  }

                  keybindSetting.setValue(Integer.valueOf(parseKey(value)));
               }
            }
         }
      } else {
         throw new IllegalArgumentException(INVALID_VALUE_MESSAGE);
      }
   }

   private static Module findModule(String moduleName) {
      for (Module module : DimasikClient.getInstance().getManagers().getModules()) {
         if (module.getName().equals(moduleName) && !(module instanceof ClickGuiModule)) {
            return module;
         }
      }

      throw new IllegalArgumentException("Unknown module: " + moduleName);
   }

   private static boolean parseBoolean(String value) {
      if (!value.equals(TRUE_TEXT) && !value.equals(FALSE_TEXT)) {
         throw new IllegalArgumentException(INVALID_BOOLEAN_MESSAGE);
      } else {
         return Boolean.parseBoolean(value);
      }
   }

   static void setModuleEnabled(String moduleName, boolean enabled) {
      Module module = findModule(moduleName);
      if (module.isEnabled() != enabled) {
         if (enabled) {
            module.enable();
         } else {
            module.disable();
         }
      }
   }

   static List<ClientModule> clientModules() {
      ArrayList modules = new ArrayList();

      for (Module module : DimasikClient.getInstance().getManagers().getModules()) {
         if (!(module instanceof ClickGuiModule)) {
            modules.add(new ClientModule(module.getName(), module.getDescription(), module.getCategory().name(), module.isEnabled()));
         }
      }

      return List.copyOf(modules);
   }

   private static int parseKey(String value) {
      int keyCode = Integer.parseInt(value);
      if (keyCode >= -1 && keyCode <= 348) {
         return keyCode;
      } else {
         throw new IllegalArgumentException(INVALID_KEY_MESSAGE);
      }
   }

   private static ModuleOption simpleOption(String id, String displayName, String kind, String value) {
      return new ModuleOption(id, displayName, kind, value, 0.0, 0.0, 0.0, List.of());
   }
}
