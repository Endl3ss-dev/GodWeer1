package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CopyOnWriteArrayList;

public class ThemeRegistry extends CopyOnWriteArrayList<ThemePalette> {
   private final EnumMap<ThemeColorRole, ColorSetting> colorSettings = new EnumMap<>(ThemeColorRole.class);
   private final Map<String, int[]> builtinPalettes = new LinkedHashMap<>();
   private ThemePalette selectedTheme;
   private ThemePalette presetTheme;
   private boolean rainbow;
   private int[] lastSavedColors;
   private boolean loading;
   private Runnable changeListener = () -> {
   };
   private static final String хцэ = new String("User");
   private static final String хц2 = new String("Готовые");
   private static final String хц6 = new String("listed");
   private static final String хц8 = new String("ready");
   private static final String хцю = new String("rainbow");
   private static final String хцм = new String("name");
   private static final String хць = new String("colors");
   private static final String хци = new String("ready");
   private static final String хце = new String("ready");
   private static final String хцМ = new String("rainbow");
   private static final String хцч = new String("rainbow");
   private static final String хцп = new String("name");
   private static final String хцЫ = new String("name");
   private static final String хц诶 = new String("listed");
   private static final String хцБ = new String("listed");
   private static final String хц西 = new String("Ready");
   private static final String хцК = new String("Готовые");
   private static final String хц弟 = new String("colors");
   private static final String хцО = new String("colors");
   private static final String хцВ = new String("colors");
   private static final String хцЬ = new String("Готовые");
   private static final String хцУ = new String("dimasik");
   private static final String хцб = new String("Ocean");
   private static final String хцС = new String("Interface");
   private static final String хцд = new String("Interface");
   private static final String хцИ = new String("Ocean");
   private static final String хц9 = new String("Ocean");
   private static final String хцк = new String("Готовые");

   public synchronized boolean select(ThemePalette theme) {
      if (theme == null) {
         return false;
      } else {
         ThemePalette storedTheme = this.findByName(theme.getName());
         if (storedTheme == null) {
            return false;
         } else {
            if (this.presetTheme == null && this.selectedTheme != null && this.selectedTheme.isEditable()) {
               this.saveSelectedColors();
            }

            this.presetTheme = null;
            this.rainbow = false;
            this.selectedTheme = storedTheme;
            this.applyColors(this.selectedTheme.getColors());
            this.lastSavedColors = this.getColors();
            this.notifyChanged();
            return true;
         }
      }
   }

   private int[] getFallbackColors() {
      int[] colors = this.builtinPalettes.get(хцИ);
      return colors != null ? colors : BuiltinThemePalettes.getAll().get(хц9);
   }

   public synchronized JsonObject saveState() {
      JsonObject json = new JsonObject();
      json.addProperty(хц6, this.getSelectedName());
      json.addProperty(хц8, this.presetTheme != null);
      json.addProperty(хцю, this.isRainbow());
      json.addProperty(хцм, this.getCurrentName());
      JsonArray colors = new JsonArray();

      for (int color : this.getColors()) {
         colors.add(color);
      }

      json.add(хць, colors);
      return json;
   }

   public ThemeRegistry() {
      for (ThemeColorRole role : ThemeColorRole.values()) {
         this.colorSettings.put(role, new ColorSetting(role.getLabel(), true, 0));
      }

      this.builtinPalettes.putAll(BuiltinThemePalettes.getAll());
      this.registerBuiltins();
      this.selectDefault();
      this.lastSavedColors = this.getColors();
   }

   public synchronized boolean selectByName(String name) {
      ThemePalette theme = this.findByName(name);
      return theme == null ? false : this.select(theme);
   }

   public synchronized boolean deleteByName(String name) {
      ThemePalette theme = this.findByName(name);
      if (theme != null && theme.isEditable()) {
         boolean wasSelected = this.selectedTheme == theme;
         boolean removed = super.remove(theme);
         if (!removed) {
            return false;
         } else {
            if (wasSelected) {
               this.selectDefault();
            }

            this.notifyChanged();
            return true;
         }
      } else {
         return false;
      }
   }

   public synchronized boolean containsName(String name) {
      return this.findByName(name) != null;
   }

   public synchronized boolean isEditable() {
      return this.presetTheme == null && this.selectedTheme != null && this.selectedTheme.isEditable();
   }

   private String normalizeName(String name) {
      return name == null ? "" : name.trim();
   }

   public synchronized void commitEdits() {
      if (!this.loading && this.presetTheme == null && this.selectedTheme != null && this.selectedTheme.isEditable()) {
         int[] colors = this.getColors();
         this.selectedTheme.setColors(colors);
         this.lastSavedColors = Arrays.copyOf(colors, colors.length);
         this.notifyChanged();
      }
   }

   public synchronized ThemePalette create(String name, String author) {
      String normalizedName = this.normalizeName(name);
      if (normalizedName.isBlank()) {
         return null;
      } else if (this.containsName(normalizedName)) {
         return null;
      } else {
         ThemePalette theme = new ThemePalette(normalizedName, author, true, this.getColors());
         boolean added = super.add(theme);
         if (!added) {
            return null;
         } else {
            this.select(theme);
            return theme;
         }
      }
   }

   private ThemePalette findDefault() {
      ThemePalette ocean = this.findByName(хцб);
      if (ocean != null && !ocean.isEditable()) {
         return ocean;
      } else {
         for (ThemePalette theme : this) {
            if (!theme.isEditable()) {
               return theme;
            }
         }

         return null;
      }
   }

   public synchronized void load(List<ThemePalette> themes, String selectedName) {
      this.load(themes, selectedName, null);
   }

   public synchronized void notifyChanged() {
      if (!this.loading) {
         this.changeListener.run();
      }
   }

   public synchronized int[] getColors() {
      ThemeColorRole[] roles = ThemeColorRole.values();
      int[] colors = new int[roles.length];

      for (int index = 0; index < roles.length; index++) {
         ColorSetting setting = this.colorSettings.get(roles[index]);
         colors[index] = setting == null ? 0 : setting.getValue();
      }

      return colors;
   }

   public synchronized List<String> getNames() {
      ArrayList names = new ArrayList();

      for (ThemePalette theme : this) {
         names.add(theme.getName());
      }

      return names;
   }

   private void applyColors(int[] colors) {
      if (colors != null) {
         ThemeColorRole[] roles = ThemeColorRole.values();
         int[] fallback = this.getFallbackColors();

         for (int index = 0; index < roles.length; index++) {
            ColorSetting setting = this.colorSettings.get(roles[index]);
            if (setting != null) {
               int color;
               if (index < colors.length) {
                  color = colors[index];
               } else {
                  if (fallback == null || index >= fallback.length) {
                     continue;
                  }

                  color = fallback[index];
               }

               if (color >>> 24 == 0 && хцд.equals(roles[index].getGroup()) && fallback != null && index < fallback.length && fallback[index] >>> 24 != 0) {
                  color = fallback[index];
               }

               setting.setValue(Integer.valueOf(color));
            }
         }
      }
   }

   public synchronized boolean delete(ThemePalette theme) {
      return theme == null ? false : this.deleteByName(theme.getName());
   }

   public synchronized ThemePalette applyPreset(String name, int[] colors, boolean rainbow) {
      String normalizedName = this.normalizeName(name);
      if (!normalizedName.isBlank() && colors != null) {
         if (this.presetTheme == null && this.selectedTheme != null && this.selectedTheme.isEditable()) {
            this.saveSelectedColors();
         }

         this.removeIf(var0 -> var0.isEditable() && хцк.equals(var0.getAuthor()));
         this.presetTheme = new ThemePalette(normalizedName, хц2, false, colors);
         this.rainbow = rainbow || ThemePresets.isRainbow(normalizedName);
         this.applyColors(colors);
         this.lastSavedColors = this.getColors();
         this.notifyChanged();
         return this.presetTheme;
      } else {
         return null;
      }
   }

   public synchronized ThemePalette getCurrent() {
      return this.presetTheme != null ? this.presetTheme : this.selectedTheme;
   }

   public synchronized boolean isPreset() {
      return this.presetTheme != null;
   }

   public synchronized ThemePalette applyPreset(String name, int[] colors) {
      return this.applyPreset(name, colors, ThemePresets.isRainbow(name));
   }

   public synchronized boolean addUnique(ThemePalette theme) {
      if (theme != null && !this.containsName(theme.getName())) {
         boolean added = super.add(theme);
         if (added) {
            this.notifyChanged();
         }

         return added;
      } else {
         return false;
      }
   }

   public synchronized String getCurrentName() {
      ThemePalette theme = this.getCurrent();
      return theme == null ? "" : theme.getName();
   }

   private void saveSelectedColors() {
      if (this.selectedTheme != null && this.selectedTheme.isEditable()) {
         this.selectedTheme.setColors(this.getColors());
      }
   }

   public synchronized List<ThemePalette> getEditableThemes() {
      ArrayList themes = new ArrayList();

      for (ThemePalette theme : this) {
         if (theme.isEditable()) {
            themes.add(theme);
         }
      }

      return themes;
   }

   public synchronized boolean isRainbow() {
      return this.rainbow && this.presetTheme != null;
   }

   public synchronized void repairTransparentInterfaceColors() {
      int[] fallback = this.getFallbackColors();
      if (fallback != null) {
         ThemeColorRole[] roles = ThemeColorRole.values();
         boolean changed = false;

         for (int index = 0; index < roles.length; index++) {
            if (хцС.equals(roles[index].getGroup())) {
               ColorSetting setting = this.colorSettings.get(roles[index]);
               if (setting != null && setting.getValue() >>> 24 == 0) {
                  int color = index < fallback.length ? fallback[index] : 0;
                  if (color >>> 24 != 0) {
                     setting.setValue(Integer.valueOf(color));
                     changed = true;
                  }
               }
            }
         }

         if (changed) {
            this.lastSavedColors = this.getColors();
            if (this.selectedTheme != null && this.selectedTheme.isEditable()) {
               this.selectedTheme.setColors(this.lastSavedColors);
            }

            this.notifyChanged();
         }
      }
   }

   private int[] readColors(JsonObject json) {
      if (json != null && json.has(хц弟) && json.get(хцО).isJsonArray()) {
         JsonArray array = json.getAsJsonArray(хцВ);
         int[] colors = new int[array.size()];

         for (int index = 0; index < array.size(); index++) {
            colors[index] = array.get(index).getAsInt();
         }

         return colors;
      } else {
         return null;
      }
   }

   public synchronized void commitIfChanged() {
      if (!this.loading && this.presetTheme == null && this.selectedTheme != null && this.selectedTheme.isEditable()) {
         int[] colors = this.getColors();
         if (!Arrays.equals(this.lastSavedColors, colors)) {
            this.selectedTheme.setColors(colors);
            this.lastSavedColors = Arrays.copyOf(colors, colors.length);
            this.notifyChanged();
         }
      }
   }

   private void selectDefault() {
      this.presetTheme = null;
      this.rainbow = false;
      ThemePalette theme = this.findDefault();
      this.selectedTheme = theme;
      if (theme != null) {
         this.applyColors(theme.getColors());
      }

      this.lastSavedColors = this.getColors();
   }

   private void registerBuiltins() {
      for (Entry entry : this.builtinPalettes.entrySet()) {
         super.add(new ThemePalette((String)entry.getKey(), хцУ, false, (int[])entry.getValue()));
      }
   }

   public synchronized ThemePalette create(String name) {
      return this.create(name, хцэ);
   }

   public synchronized void setChangeListener(Runnable listener) {
      this.changeListener = listener == null ? () -> {
      } : listener;
   }

   public synchronized String getSelectedName() {
      return this.selectedTheme == null ? "" : this.selectedTheme.getName();
   }

   public synchronized ThemePalette findByName(String name) {
      if (name == null) {
         return null;
      } else {
         for (ThemePalette theme : this) {
            if (theme.getName().equalsIgnoreCase(name)) {
               return theme;
            }
         }

         return null;
      }
   }

   public synchronized void loadState(JsonObject json) {
      if (json != null) {
         this.loading = true;

         try {
            boolean preset = json.has(хци) && json.get(хце).getAsBoolean();
            boolean rainbowState = json.has(хцМ) && json.get(хцч).getAsBoolean();
            String name = json.has(хцп) ? json.get(хцЫ).getAsString() : "";
            String selectedName = json.has(хц诶) ? json.get(хцБ).getAsString() : "";
            int[] colors = this.readColors(json);
            if (preset && colors != null) {
               String normalizedName = this.normalizeName(name.isBlank() ? хц西 : name);
               this.presetTheme = new ThemePalette(normalizedName, хцК, false, colors);
               this.rainbow = rainbowState || ThemePresets.isRainbow(normalizedName);
               this.applyColors(colors);
               this.lastSavedColors = this.getColors();
               return;
            }

            this.presetTheme = null;
            this.rainbow = false;
            ThemePalette selected = this.findByName(selectedName.isBlank() ? name : selectedName);
            if (selected == null) {
               selected = this.findByName(name);
            }

            if (selected == null) {
               selected = this.findDefault();
            }

            this.selectedTheme = selected;
            if (colors != null) {
               this.applyColors(colors);
               if (this.selectedTheme != null && this.selectedTheme.isEditable()) {
                  this.selectedTheme.setColors(colors);
               }
            } else if (this.selectedTheme != null) {
               this.applyColors(this.selectedTheme.getColors());
            }

            this.lastSavedColors = this.getColors();
         } finally {
            this.loading = false;
         }
      }
   }

   public synchronized void load(List<ThemePalette> themes, String selectedName, JsonObject state) {
      this.loading = true;
      this.removeIf(ThemePalette::isEditable);
      if (themes != null) {
         for (ThemePalette theme : themes) {
            if (theme != null && theme.isEditable() && !хцЬ.equals(theme.getAuthor()) && !this.containsName(theme.getName())) {
               super.add(theme);
            }
         }
      }

      this.presetTheme = null;
      this.rainbow = false;
      ThemePalette selected = this.findByName(selectedName);
      if (selected == null) {
         selected = this.findDefault();
      }

      this.selectedTheme = selected;
      if (this.selectedTheme != null) {
         this.applyColors(this.selectedTheme.getColors());
      }

      this.lastSavedColors = this.getColors();
      this.loading = false;
      if (state != null) {
         this.loadState(state);
      }

      this.repairTransparentInterfaceColors();
   }

   public synchronized ColorSetting getColorSetting(ThemeColorRole role) {
      return this.colorSettings.get(role);
   }
}
