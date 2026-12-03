package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.FontDescription.Resource;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;

public class CustomFontModule extends Module {
   private static CustomFontModule instance;
   private Map<String, Resource> localFontOptions = Map.of();
   private static final String MODULE_NAME = new String("CustomFont");
   private final ActionSetting openFolderAction;
   private final ActionSetting reloadAction;
   private static final String MODULE_DESCRIPTION = new String("Заменяет шрифт Minecraft шрифтами клиента");
   private final ModeSetting fontSetting;
   private static final String OPEN_FOLDER_LABEL = new String("Открыть папку");
   private static final String RELOAD_FONTS_LABEL = new String("Обновить шрифты");
   private static final String FONT_LABEL = new String("Шрифт");
   private static final String BUILTIN_FONT_NAMESPACE = new String("dimasik");
   private static final String VANILLA_FONT_NAMESPACE = new String("minecraft");
   private static final String VANILLA_DEFAULT_FONT = new String("default");
   private static final String VANILLA_UNIFORM_FONT = new String("uniform");
   private static final String VANILLA_ALT_FONT = new String("alt");
   private static final String SF_MEDIUM_LABEL = new String("SF Medium");
   private static final String SF_SEMIBOLD_LABEL = new String("SF Semibold");
   private static final String SF_BOLD_LABEL = new String("SF Bold");
   private static final String INTER_MEDIUM_LABEL = new String("Inter Medium");
   private static final String INTER_SEMIBOLD_LABEL = new String("Inter Semibold");
   private static final String INTER_BOLD_LABEL = new String("Inter Bold");
   private static final String INTER_EXTRABOLD_LABEL = new String("Inter ExtraBold");
   private static final String SF_MEDIUM_ID = new String("sf_medium");
   private static final String SF_SEMIBOLD_ID = new String("sf_semibold");
   private static final String SF_BOLD_ID = new String("sf_bold");
   private static final String INTER_MEDIUM_ID = new String("inter_500");
   private static final String INTER_SEMIBOLD_ID = new String("inter_600");
   private static final String INTER_BOLD_ID = new String("inter_700");
   private static final String INTER_EXTRABOLD_ID = new String("inter_800");
   private static final String[] BUILTIN_FONT_NAMES = new String[]{
      SF_MEDIUM_LABEL, SF_SEMIBOLD_LABEL, SF_BOLD_LABEL, INTER_MEDIUM_LABEL, INTER_SEMIBOLD_LABEL, INTER_BOLD_LABEL, INTER_EXTRABOLD_LABEL
   };
   private static final Resource[] BUILTIN_FONT_RESOURCES = new Resource[]{
      builtinFont(SF_MEDIUM_ID),
      builtinFont(SF_SEMIBOLD_ID),
      builtinFont(SF_BOLD_ID),
      builtinFont(INTER_MEDIUM_ID),
      builtinFont(INTER_SEMIBOLD_ID),
      builtinFont(INTER_BOLD_ID),
      builtinFont(INTER_EXTRABOLD_ID)
   };

   @Override
   public void onDisable() {
      this.refreshTextCaches();
   }

   public ActionSetting getReloadAction() {
      return this.reloadAction;
   }

   @Override
   public void onEnable() {
      this.refreshTextCaches();
   }

   private void refreshTextCaches() {
      FontCacheRevision.invalidate();
      ComponentTransformCache.invalidateAll();
      MC.execute(() -> {
         if (MC.gui != null && MC.gui.hud != null) {
            MC.gui.hud.getChat().rescaleChat();
         }
      });
   }

   public ActionSetting getOpenFolderAction() {
      return this.openFolderAction;
   }

   private void reloadFonts() {
      MC.reloadResourcePacks().whenComplete((ignoredResult, failure) -> MC.execute(() -> {
            if (failure != null) {
               ChatMessages.show("[CustomFont] Ошибка загрузки шрифтов: " + failure.getMessage());
            } else {
               ChatMessages.show("[CustomFont] Шрифты обновлены. Своих файлов: " + LocalFontResources.getLocalFonts().size());
            }
         }));
   }

   public CustomFontModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.openFolderAction = new ActionSetting(OPEN_FOLDER_LABEL).onAction(this::openFontsFolder).method_418__ActionSetting_1k40qf3();
      this.reloadAction = new ActionSetting(RELOAD_FONTS_LABEL).onAction(this::reloadFonts).method_418__ActionSetting_1k40qf3();
      this.fontSetting = new ModeSetting(
         FONT_LABEL,
         new SettingOption(BUILTIN_FONT_NAMES[0]),
         new SettingOption(BUILTIN_FONT_NAMES[1]),
         new SettingOption(BUILTIN_FONT_NAMES[2]),
         new SettingOption(BUILTIN_FONT_NAMES[3]),
         new SettingOption(BUILTIN_FONT_NAMES[4]),
         new SettingOption(BUILTIN_FONT_NAMES[5]),
         new SettingOption(BUILTIN_FONT_NAMES[6])
      ) {
         {
            Objects.requireNonNull(CustomFontModule.this);
         }

         @Override
         public void select(SettingOption option) {
            super.select(option);
            if (CustomFontModule.this.isEnabled()) {
               CustomFontModule.this.refreshTextCaches();
            }
         }

         @Override
         public void resetSelection() {
            super.resetSelection();
            if (CustomFontModule.this.isEnabled()) {
               CustomFontModule.this.refreshTextCaches();
            }
         }

         @Override
         public void selectByName(String name) {
            super.selectByName(name);
            if (CustomFontModule.this.isEnabled()) {
               CustomFontModule.this.refreshTextCaches();
            }
         }
      };
      instance = this;
      this.addSettings(new Setting[]{this.fontSetting, this.openFolderAction, this.reloadAction});

      try {
         LocalFontResources.scan(LocalFontResources.getFontsDirectory());
      } catch (IOException var2) {
         System.err.println("CustomFont: " + var2.getMessage());
      }

      refreshOptions();
   }

   public Map<String, Resource> getAvailableFonts() {
      return this.localFontOptions;
   }

   private static Resource builtinFont(String fontName) {
      return new Resource(Identifier.fromNamespaceAndPath(BUILTIN_FONT_NAMESPACE, "custom/" + fontName));
   }

   private void openFontsFolder() {
      try {
         Files.createDirectories(LocalFontResources.getFontsDirectory());
         Util.getPlatform().openPath(LocalFontResources.getFontsDirectory());
      } catch (IOException var2) {
         ChatMessages.show("[CustomFont] Не удалось открыть папку: " + var2.getMessage());
      }
   }

   public static FontDescription selectFont(FontDescription font) {
      CustomFontModule module = instance;
      if (module != null && module.isEnabled() && font instanceof Resource resource) {
         Identifier fontId = resource.id();
         if (VANILLA_FONT_NAMESPACE.equals(fontId.getNamespace())
            && (VANILLA_DEFAULT_FONT.equals(fontId.getPath()) || VANILLA_UNIFORM_FONT.equals(fontId.getPath()) || VANILLA_ALT_FONT.equals(fontId.getPath()))) {
            SettingOption option = module.fontSetting.getSelectedOption();
            if (option != null) {
               Resource localFont = module.localFontOptions.get(option.getName());
               if (localFont != null) {
                  return localFont;
               }

               for (int index = 0; index < BUILTIN_FONT_NAMES.length; index++) {
                  if (BUILTIN_FONT_NAMES[index].equals(option.getName())) {
                     return BUILTIN_FONT_RESOURCES[index];
                  }
               }
            }

            return BUILTIN_FONT_RESOURCES[0];
         } else {
            return font;
         }
      } else {
         return font;
      }
   }

   public ModeSetting getFontSetting() {
      return this.fontSetting;
   }

   public static void refreshOptions() {
      CustomFontModule module = instance;
      if (module != null) {
         ArrayList options = new ArrayList();
         LinkedHashMap localFontsByName = new LinkedHashMap();

         for (String builtinName : BUILTIN_FONT_NAMES) {
            options.add(
               module.fontSetting
                  .getValue()
                  .stream()
                  .filter(var1x -> builtinName.equals(var1x.getName()))
                  .findFirst()
                  .orElseGet(() -> new SettingOption(builtinName))
            );
         }

         for (String localName : LocalFontResources.getLocalFonts().keySet()) {
            localFontsByName.put(localName, new Resource(LocalFontResources.getLocalFonts().get(localName).font()));
            options.add(
               module.fontSetting
                  .getValue()
                  .stream()
                  .filter(var1x -> localName.equals(var1x.getName()))
                  .findFirst()
                  .orElseGet(() -> new SettingOption(localName))
            );
         }

         module.localFontOptions = Map.copyOf(localFontsByName);
         module.fontSetting.replaceOptions(options);
         if (!options.contains(module.fontSetting.getSelectedOption())) {
            module.fontSetting.select((SettingOption)options.getFirst());
         }

         module.refreshTextCaches();
      }
   }
}
