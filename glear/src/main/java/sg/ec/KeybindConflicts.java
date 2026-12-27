package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.chat.Component;

public final class KeybindConflicts {
   private static final double CONFLICT_ALPHA = 220.0;
   private static final String USER_SEPARATOR = new String(", ");
   private static final String CONFLICT_ICON = new String("I");
   private static final String RUSSIAN_BIND_PREFIX = new String("Бинд ");
   private static final String ENGLISH_BIND_PREFIX = new String("Bind ");
   private static final String RUSSIAN_CONFLICT_SEPARATOR = new String(" уже занят: ");
   private static final String ENGLISH_CONFLICT_SEPARATOR = new String(" is already used by: ");

   private static boolean hasConflictingBinding(Setting<?> setting) {
      if (setting instanceof KeybindSetting keybind) {
         return isKeySharedAcrossModules(keybind.getValue());
      } else if (setting instanceof BooleanSetting toggle) {
         return isKeySharedAcrossModules(toggle.getBinding().getKeyCode());
      } else if (setting instanceof ModeSetting mode) {
         for (SettingOption sx : mode.getValue()) {
            if (isKeySharedAcrossModules(sx.getBinding().getKeyCode())) {
               return true;
            }
         }

         return false;
      } else {
         if (setting instanceof MultiToggleSetting multiToggle) {
            for (SettingOption sxx : multiToggle.getValue()) {
               if (isKeySharedAcrossModules(sxx.getBinding().getKeyCode())) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public static boolean hasConflictForModule(int keyCode, Module module) {
      return module != null && module.isEnabled() && isKeySharedAcrossModules(keyCode);
   }

   private static boolean usesKey(Setting<?> setting, int keyCode) {
      if (setting instanceof KeybindSetting keybind) {
         return keybind.getValue() == keyCode;
      } else if (setting instanceof BooleanSetting toggle) {
         return toggle.getBinding().getKeyCode() == keyCode;
      } else if (setting instanceof ModeSetting mode) {
         for (SettingOption option : mode.getValue()) {
            if (option.getBinding().getKeyCode() == keyCode) {
               return true;
            }
         }

         return false;
      } else {
         if (setting instanceof MultiToggleSetting multiToggle) {
            for (SettingOption toggleOption : multiToggle.getValue()) {
               if (toggleOption.getBinding().getKeyCode() == keyCode) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public static void notifyConflict(int keyCode) {
      if (isKeySharedAcrossModules(keyCode)) {
         List users = getKeyUsers(keyCode);
         if (!users.isEmpty()) {
            String names = String.join(USER_SEPARATOR, users);
            NotificationOverlay.З(
               CONFLICT_ICON,
               Component.literal(
                  Localization.choose(RUSSIAN_BIND_PREFIX, ENGLISH_BIND_PREFIX)
                     + KeyDisplayNames.getLabel(keyCode)
                     + Localization.choose(RUSSIAN_CONFLICT_SEPARATOR, ENGLISH_CONFLICT_SEPARATOR)
                     + names
               ),
               -1
            );
         }
      }
   }

   public static boolean hasConflictForSetting(int keyCode, Setting<?> setting) {
      Module owner = findOwningModule(setting);
      return hasConflictForModule(keyCode, owner);
   }

   public static List<String> getKeyUsers(int keyCode) {
      ArrayList users = new ArrayList();
      if (keyCode >= 0 && DimasikClient.getInstance() != null && DimasikClient.getInstance().getManagers() != null) {
         for (Module module : DimasikClient.getInstance().getManagers().getModules()) {
            if (module.isEnabled()) {
               if (module.getKeyBinding().getKeyCode() == keyCode) {
                  users.add(module.getName());
               }

               for (Setting setting : module.getMutableSettings()) {
                  if (setting instanceof KeybindSetting keybind && keybind.getValue() == keyCode) {
                     users.add(module.getName() + " · " + setting.getName());
                     continue;
                  }

                  if (setting instanceof BooleanSetting toggle && toggle.getBinding().getKeyCode() == keyCode) {
                     users.add(module.getName() + " · " + setting.getName());
                     continue;
                  }

                  if (setting instanceof ModeSetting mode) {
                     for (SettingOption option : mode.getValue()) {
                        if (option.getBinding().getKeyCode() == keyCode) {
                           users.add(module.getName() + " · " + option.getName());
                        }
                     }
                  } else if (setting instanceof MultiToggleSetting multiToggle) {
                     for (SettingOption toggleOption : multiToggle.getValue()) {
                        if (toggleOption.getBinding().getKeyCode() == keyCode) {
                           users.add(module.getName() + " · " + toggleOption.getName());
                        }
                     }
                  }
               }
            }
         }

         return users;
      } else {
         return users;
      }
   }

   public static boolean hasAnyConflictingBinding(Module module) {
      if (module != null && module.isEnabled()) {
         if (isKeySharedAcrossModules(module.getKeyBinding().getKeyCode())) {
            return true;
         } else {
            for (Setting setting : module.getMutableSettings()) {
               if (hasConflictingBinding(setting)) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   public static int getBindingTextColor(int keyCode, boolean capturing, int normalColor, int captureColor, Setting<?> setting) {
      if (capturing) {
         return captureColor;
      } else {
         boolean conflicting = setting == null ? isKeySharedAcrossModules(keyCode) : hasConflictForSetting(keyCode, setting);
         return conflicting ? ColorUtils.packArgb(255, 92, 92, 220.0) : normalColor;
      }
   }

   private KeybindConflicts() {
   }

   private static Module findOwningModule(Setting<?> setting) {
      if (setting != null && DimasikClient.getInstance() != null && DimasikClient.getInstance().getManagers() != null) {
         for (Module module : DimasikClient.getInstance().getManagers().getModules()) {
            if (module.getMutableSettings().contains(setting)) {
               return module;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static int getBindingTextColor(int keyCode, boolean capturing, int normalColor, int captureColor) {
      return getBindingTextColor(keyCode, capturing, normalColor, captureColor, (Setting<?>)null);
   }

   private static boolean usesKey(Module module, int keyCode) {
      if (module.getKeyBinding().getKeyCode() == keyCode) {
         return true;
      } else {
         for (Setting setting : module.getMutableSettings()) {
            if (usesKey(setting, keyCode)) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean isKeySharedAcrossModules(int keyCode) {
      if (keyCode >= 0 && DimasikClient.getInstance() != null && DimasikClient.getInstance().getManagers() != null) {
         int matchingModules = 0;

         for (Module module : DimasikClient.getInstance().getManagers().getModules()) {
            if (module.isEnabled() && usesKey(module, keyCode)) {
               if (++matchingModules > 1) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }
}
