package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.resources.ResourceLocation;
import org.joml.Vector4f;

public enum MainMenuBackground {
   NEW_YEAR("new_year", "Новый год", "mainmenu/new_year_cabin", 1672, 941, -10713942),
   SAKURA("sakura", "Сакура", "mainmenu/dimasik_background", 1920, 1080, -1282136),
   GROTTO("grotto", "Грот", "mainmenu/gavs_background", 1672, 941, -9663248),
   FOREST("forest", "Лес", "mainmenu/forest", 1672, 941, -2516402),
   SUNSET("sunset", "Закат", "mainmenu/singleplayer", 1920, 1080, -38342),
   VALLEY("valley", "Долина", "mainmenu/multiplayer", 1280, 720, -9401898),
   NIGHT("night", "Ночь", "mainmenu/accounts", 1536, 1024, -12610616),
   REDSTONE("redstone", "Редстоун", "mainmenu/settings", 1024, 576, -11614012),
   MIDNIGHT("midnight", "Полночь", "mainmenu/legacy/img", 1672, 941, -11624470),
   SHADER("shader", "Шейдер", "mainmenu/dimasik_background", 1920, 1080, -11624470);

   private final String id;
   private final String label;
   private final ResourceLocation texture;
   private final int width;
   private final int height;
   private final float aspectRatio;
   private final int accentColor;

   private MainMenuBackground(String id, String label, String texture, int width, int height, int accentColor) {
      this.id = id;
      this.label = label;
      this.texture = ResourceIdentifiers.image(texture);
      this.width = width;
      this.height = height;
      this.aspectRatio = (float)width / (float)height;
      this.accentColor = accentColor;
   }

   public String getId() {
      return this.id;
   }

   public String getLabel() {
      return this.label;
   }

   public ResourceLocation getTexture() {
      return this.texture;
   }

   public int getWidth() {
      return this.width;
   }

   public int getHeight() {
      return this.height;
   }

   public int getAccentColor() {
      return this == SHADER ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.accentColor;
   }

   public Vector4f cropUv(float width, float height) {
      float targetRatio = width / Math.max(1.0F, height);
      if (targetRatio > this.aspectRatio) {
         float cropHeight = this.aspectRatio / targetRatio;
         return new Vector4f(0.0F, (1.0F - cropHeight) * 0.5F, 1.0F, cropHeight);
      } else {
         float cropWidth = targetRatio / this.aspectRatio;
         return new Vector4f((1.0F - cropWidth) * 0.5F, 0.0F, cropWidth, 1.0F);
      }
   }

   public static MainMenuBackground fromId(String id) {
      if (id != null && !id.isBlank()) {
         for (MainMenuBackground background : values()) {
            if (background.id.equalsIgnoreCase(id)) {
               return background;
            }
         }

         return SAKURA;
      } else {
         return SAKURA;
      }
   }
}
