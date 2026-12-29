package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.NativeImage;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;

public final class LegacyGuiSpriteAtlas {
   public static final String З9 = "textures/gui/sprites";
   public static final String Зк = null;
   private static final String сйЕ = new String("textures/gui/icons.png");
   private static final String З3 = null;
   private static final String З衣 = null;
   private static final String ЗХ = null;
   private static final String З1 = null;
   private static final String Зн = null;
   private static final String З_ = null;
   private static final String З0 = null;
   private static final String Зу = null;
   private static final String ЗI = null;
   private static final String Зы = null;
   private static final String Зш = null;
   private static final int Щи = 0;
   private static final int Ще = 0;
   private static final int ЩМ = 0;
   private static final int Щч = 0;
   private static final int Щп = 0;
   private static final int ЩЫ = 0;
   private static final int Щ诶 = 0;
   private static final int ЩБ = 0;
   private static final int Щ西 = 0;
   private static final int ЩК = 0;
   private static final int Щ弟 = 0;
   private static final int ЩО = 0;
   private static final String Зц = null;
   private static final int ЩВ = 0;
   private static final String сйЗ = new String("textures/gui/sprites/hud/crosshair");
   private static final String НЕ = null;
   private static final String НЗ = null;
   private static final String НН = null;
   private static final String НЩ = null;
   private static final String На = null;
   private static final String Нс = null;
   private static final String Нх = null;
   private static final String Н必 = null;
   private static final String НП = null;
   private static final String Нф = null;
   private static final String Нл = null;
   private static final String НД = null;
   private static final String НШ = null;
   private static final String НР = null;
   private static final String Нз = null;
   private static final String Нр = null;
   private static final String НГ = null;
   private static final String Нт = null;
   private static final String НА = null;
   private static final String Нг = null;
   private static final String НЖ = null;
   private static final String НЭ = null;
   private static final String НЙ = null;
   private static final String НФ = null;
   private static final String НЮ = null;
   private static final String Нъ = null;
   private static final String НЛ = null;
   private static final String НO = null;
   private static final String НТ = null;
   private static final String НЧ = null;
   private static final String Нв = null;
   private static final String Нж = null;
   private static final String Нщ = null;
   private static final String Н7 = null;
   private static final String Нl = null;
   private static final String Но = null;
   private static final String НЪ = null;
   private static final String Нй = null;
   private static final String НЯ = null;
   private static final String НЦ = null;
   private static final String Н4 = null;
   private static final String Ня = null;
   private static final String Н5 = null;
   private static final String Нэ = null;
   private static final String Н2 = null;
   private static final String Н6 = null;
   private static final String Н8 = null;
   private static final String Ню = null;
   private static final String Нм = null;
   private static final String Нь = null;
   private static final String Ни = null;
   private static final String Не = null;
   private static final String НМ = null;
   private static final String Нч = null;
   private static final String Нп = null;
   private static final String НЫ = null;
   private static final String Н诶 = null;
   private static final String НБ = null;
   private static final String Н西 = null;
   private static final String НК = null;
   private static final String Н弟 = null;
   private static final String НО = null;
   private static final String НВ = null;
   private static final String НЬ = null;
   private static final String НУ = null;
   private static final String Нб = null;
   private static final String НС = null;
   private static final String Нд = null;
   private static final String НИ = null;
   private static final String Н9 = null;
   private static final String Нк = null;
   private static final String Н3 = null;
   private static final String Н衣 = null;
   private static final String НХ = null;
   private static final String Н1 = null;
   private static final String Нн = null;
   private static final String Н_ = null;
   private static final String Н0 = null;
   private static final String Ну = null;
   private static final String НI = null;
   private static final String Ны = null;
   private static final String Нш = null;
   private static final String Нц = null;
   private static final String ЩЕ = null;
   private static final String ЩЗ = null;
   private static final String ЩН = null;
   private static final String ЩЩ = null;
   private static final String Ща = null;
   private static final String Щс = null;
   private static final String Щх = null;
   private static final String Щ必 = null;
   private static final String ЩП = null;
   private static final String сйН = new String("textures/gui/icons.png");
   private static final String сйЩ = new String("textures/gui/sprites/hud/crosshair_attack_indicator_background");
   private static final String сйа = new String("textures/gui/icons.png");
   private static final String сйс = new String("textures/gui/sprites/hud/crosshair_attack_indicator_progress");
   private static final String сйх = new String("textures/gui/icons.png");
   private static final String сй必 = new String("textures/gui/sprites/hud/crosshair_attack_indicator_full");
   private static final String сйП = new String("textures/gui/icons.png");
   private static final String сйф = new String("textures/gui/sprites/hud/hotbar_attack_indicator_background");
   private static final String сйл = new String("textures/gui/icons.png");
   private static final String сйД = new String("textures/gui/sprites/hud/hotbar_attack_indicator_progress");
   private static final String сйШ = new String("textures/gui/icons.png");
   private static final String сйР = new String("textures/gui/sprites/hud/armor_empty");
   private static final String сйз = new String("textures/gui/sprites/hud/armor_half");
   private static final String сйр = new String("textures/gui/sprites/hud/armor_full");
   private static final String сйГ = new String("textures/gui/sprites/hud/air");
   private static final String сйт = new String("textures/gui/sprites/hud/air_bursting");
   private static final String сйА = new String("textures/gui/sprites/hud/food_empty");
   private static final String сйг = new String("textures/gui/sprites/hud/food_full");
   private static final String сйЖ = new String("textures/gui/sprites/hud/food_half");
   private static final String сйЭ = new String("textures/gui/sprites/hud/food_full_hunger");
   private static final String сйЙ = new String("textures/gui/sprites/hud/food_half_hunger");
   private static final String сйФ = new String("textures/gui/sprites/hud/food_empty_hunger");
   private static final String сйЮ = new String("textures/gui/sprites/hud/heart/vehicle_container");
   private static final String сйъ = new String("textures/gui/sprites/hud/heart/vehicle_full");
   private static final String сйЛ = new String("textures/gui/sprites/hud/heart/vehicle_half");
   private static final String сйO = new String("textures/gui/sprites/hud/experience_bar_background");
   private static final String сйТ = new String("textures/gui/icons.png");
   private static final String сйЧ = new String("textures/gui/sprites/hud/experience_bar_progress");
   private static final String сйв = new String("textures/gui/icons.png");
   private static final String сйж = new String("textures/gui/sprites/hud/jump_bar_cooldown");
   private static final String сйщ = new String("textures/gui/icons.png");
   private static final String сй7 = new String("textures/gui/sprites/hud/jump_bar_background");
   private static final String сйl = new String("textures/gui/icons.png");
   private static final String сйо = new String("textures/gui/sprites/hud/jump_bar_progress");
   private static final String сйЪ = new String("textures/gui/icons.png");
   private static final String сйй = new String("hardcore_");
   private static final String сйЯ = new String("textures/gui/sprites/hud/hotbar");
   private static final String сйЦ = new String("textures/gui/widgets.png");
   private static final String сй4 = new String("textures/gui/sprites/hud/hotbar_selection");
   private static final String сйя = new String("textures/gui/widgets.png");
   private static final String сй5 = new String("textures/gui/sprites/hud/hotbar_offhand_left");
   private static final String сйэ = new String("textures/gui/widgets.png");
   private static final String сй2 = new String("textures/gui/sprites/hud/hotbar_offhand_right");
   private static final String сй6 = new String("textures/gui/widgets.png");
   private static final String сй8 = new String("pink");
   private static final String сйю = new String("blue");
   private static final String сйм = new String("red");
   private static final String сйь = new String("green");
   private static final String сйи = new String("yellow");
   private static final String сйе = new String("purple");
   private static final String сйМ = new String("white");
   private static final String сйч = new String("textures/gui/sprites/hud/effect_background");
   private static final String сйп = new String("textures/gui/container/inventory.png");
   private static final String сйЫ = new String("textures/gui/sprites/hud/effect_background_ambient");
   private static final String сй诶 = new String("textures/gui/container/inventory.png");
   private static final String сйБ = new String("generic_");
   private static final String сй西 = new String("splash_");
   private static final String сйК = new String("effect_");
   private static final String сй弟 = new String("spell_");
   private static final String сйО = new String("spark_");
   private static final String сйВ = new String("glitter_");
   private static final String сйЬ = new String("bubble");
   private static final String сйУ = new String("flame");
   private static final String сйб = new String("lava");
   private static final String сйС = new String("note");
   private static final String сйд = new String("critical_hit");
   private static final String сйИ = new String("enchanted_hit");
   private static final String сй9 = new String("damage");
   private static final String сйк = new String("heart");
   private static final String сй3 = new String("angry");
   private static final String сй衣 = new String("glint");
   private static final String сйХ = new String("drip_hang");
   private static final String сй1 = new String("drip_fall");
   private static final String сйн = new String("drip_land");
   private static final String сй_ = new String("textures/particle/flash.png");
   private static final String сй0 = new String("textures/particle/particles.png");
   private static final String сйу = new String("abcdefghijklmnopqrstuvwxyz");
   private static final String сйI = new String("abcdefghijklmnopqrstuvwxyz");
   private static final String сйы = new String("textures/entity/explosion.png");
   private static final String сйш = new String("textures/particle/particles.png");
   private static final String сйц = new String("textures/gui/bars.png");
   private static final String сЯЕ = new String("textures/gui/bars.png");
   private static final String сЯЗ = new String("container");
   private static final String сЯН = new String("container_hardcore");
   private static final String сЯЩ = new String("poisoned_");
   private static final String сЯа = new String("withered_");
   private static final String сЯс = new String("absorbing_");
   private static final String сЯх = new String("frozen_");
   private static final String сЯ必 = new String("textures/gui/sprites");
   private static final String сЯП = new String("textures/particle");
   public static final List<String> О = List.of(сЯ必, сЯП);
   private static final Map<String, LegacyGuiSpriteAtlas.SpriteRegion> 弟 = method_43b__Map_i9eozg();

   private static int е(byte[] var0, int var1) {
      return (var0[var1] & 0xFF) << 24 | (var0[var1 + 1] & 0xFF) << 16 | (var0[var1 + 2] & 0xFF) << 8 | var0[var1 + 3] & 0xFF;
   }

   public static NativeImage е(InputStream var0) throws Exception {
      byte[] var1 = var0.readNBytes(24);
      if (е(var1)) {
         return null;
      } else {
         byte[] var2 = var0.readAllBytes();
         byte[] var3 = new byte[var1.length + var2.length];
         System.arraycopy(var1, 0, var3, 0, var1.length);
         System.arraycopy(var2, 0, var3, var1.length, var2.length);
         return NativeImage.read(var3);
      }
   }

   public static List<String> method_5fc5__List_1wvunsu(String var0) {
      ArrayList var1 = new ArrayList();

      for (String var3 : 弟.keySet()) {
         if (var3.startsWith(var0)) {
            var1.add(var3);
         }
      }

      return var1;
   }

   private static void е(Map<String, LegacyGuiSpriteAtlas.SpriteRegion> var0, String var1, String var2, int var3) {
      е(var0, var1, var2, 0, var3, 182, 5);
   }

   private LegacyGuiSpriteAtlas() {
   }

   private static void ш(Map<String, LegacyGuiSpriteAtlas.SpriteRegion> var0) {
      е(var0, сйБ, 8, 0, 0);
      е(var0, сй西, 4, 24, 8);
      е(var0, сйК, 8, 0, 64);
      е(var0, сй弟, 8, 0, 72);
      е(var0, сйО, 8, 0, 80);
      е(var0, сйВ, 8, 0, 88);
      method_35(var0, сйЬ, 0, 16);
      method_35(var0, сйУ, 0, 24);
      method_35(var0, сйб, 8, 24);
      method_35(var0, сйС, 0, 32);
      method_35(var0, сйд, 8, 32);
      method_35(var0, сйИ, 16, 32);
      method_35(var0, сй9, 24, 32);
      method_35(var0, сйк, 0, 40);
      method_35(var0, сй3, 8, 40);
      method_35(var0, сй衣, 16, 40);
      method_35(var0, сйХ, 0, 56);
      method_35(var0, сй1, 8, 56);
      method_35(var0, сйн, 16, 56);
      var0.put(сй_, new LegacyGuiSpriteAtlas.SpriteRegion(сй0, 128, 32, 16, 32, 32));

      for (int var1 = 0; var1 < сйу.length(); var1++) {
         int var2 = var1 < 15 ? 8 + var1 * 8 : (var1 - 15) * 8;
         int var3 = var1 < 15 ? 112 : 120;
         method_35(var0, "sga_" + сйI.charAt(var1), var2, var3);
      }

      for (int var4 = 0; var4 < 16; var4++) {
         var0.put("textures/particle/explosion_" + var4 + ".png", new LegacyGuiSpriteAtlas.SpriteRegion(сйы, 128, var4 % 4 * 32, var4 / 4 * 32, 32, 32));
      }
   }

   private static void method_35(Map<String, LegacyGuiSpriteAtlas.SpriteRegion> var0) {
      е(var0, сйЗ, сйН, 0, 0, 15, 15);
      е(var0, сйЩ, сйа, 36, 94, 16, 4);
      е(var0, сйс, сйх, 52, 94, 16, 4);
      е(var0, сй必, сйП, 68, 94, 16, 16);
      е(var0, сйф, сйл, 0, 94, 18, 18);
      е(var0, сйД, сйШ, 18, 94, 18, 18);
      е(var0, сйР, 16, 9);
      е(var0, сйз, 25, 9);
      е(var0, сйр, 34, 9);
      е(var0, сйГ, 16, 18);
      е(var0, сйт, 25, 18);
      е(var0, сйА, 16, 27);
      е(var0, сйг, 52, 27);
      е(var0, сйЖ, 61, 27);
      е(var0, сйЭ, 88, 27);
      е(var0, сйЙ, 97, 27);
      е(var0, сйФ, 133, 27);
      е(var0, сйЮ, 52, 9);
      е(var0, сйъ, 88, 9);
      е(var0, сйЛ, 97, 9);
      е(var0, сйO, сйТ, 64);
      е(var0, сйЧ, сйв, 69);
      е(var0, сйж, сйщ, 74);
      е(var0, сй7, сйl, 84);
      е(var0, сйо, сйЪ, 89);
      method_35(var0, "", 0);
      method_35(var0, сйй, 45);
      е(var0, сйЯ, сйЦ, 0, 0, 182, 22);
      е(var0, сй4, сйя, 0, 22, 24, 23);
      е(var0, сй5, сйэ, 24, 22, 29, 24);
      е(var0, сй2, сй6, 53, 22, 29, 24);
      String[] var1 = new String[]{сй8, сйю, сйм, сйь, сйи, сйе, сйМ};

      for (int var2 = 0; var2 < var1.length; var2++) {
         е(var0, var1[var2], var2 * 2 * 5);
      }

      int[] var4 = new int[]{6, 10, 12, 20};

      for (int var3 = 0; var3 < var4.length; var3++) {
         е(var0, "notched_" + var4[var3], 80 + var3 * 2 * 5);
      }

      е(var0, сйч, сйп, 141, 166, 24, 24);
      е(var0, сйЫ, сй诶, 165, 166, 24, 24);
   }

   private static void е(Map<String, LegacyGuiSpriteAtlas.SpriteRegion> var0, String var1, int var2, int var3) {
      е(var0, var1, сйЕ, var2, var3, 9, 9);
   }

   private static Map<String, LegacyGuiSpriteAtlas.SpriteRegion> method_43b__Map_i9eozg() {
      LinkedHashMap var0 = new LinkedHashMap();
      method_35(var0);
      ш(var0);
      return Map.copyOf(var0);
   }

   private static void method_35(Map<String, LegacyGuiSpriteAtlas.SpriteRegion> var0, String var1, int var2) {
      String var3 = "textures/gui/sprites/hud/heart/" + (var1.isEmpty() ? сЯЗ : сЯН);
      е(var0, var3, 16, var2);
      е(var0, var3 + "_blinking", 25, var2);
      String[] var4 = new String[]{"", сЯЩ, сЯа};

      for (int var5 = 0; var5 < var4.length; var5++) {
         String var6 = "textures/gui/sprites/hud/heart/" + var4[var5] + var1;
         int var7 = 52 + var5 * 36;
         е(var0, var6 + "full", var7, var2);
         е(var0, var6 + "half", var7 + 9, var2);
         е(var0, var6 + "full_blinking", var7 + 18, var2);
         е(var0, var6 + "half_blinking", var7 + 27, var2);
      }

      String[] var9 = new String[]{сЯс, сЯх};

      for (int var10 = 0; var10 < var9.length; var10++) {
         String var11 = "textures/gui/sprites/hud/heart/" + var9[var10] + var1;
         int var8 = 160 + var10 * 18;
         е(var0, var11 + "full", var8, var2);
         е(var0, var11 + "half", var8 + 9, var2);
         е(var0, var11 + "full_blinking", var8, var2);
         е(var0, var11 + "half_blinking", var8 + 9, var2);
      }
   }

   private static void е(Map<String, LegacyGuiSpriteAtlas.SpriteRegion> var0, String var1, int var2, int var3, int var4) {
      for (int var5 = 0; var5 < var2; var5++) {
         method_35(var0, var1 + var5, var3 + var5 * 8, var4);
      }
   }

   public static LegacyGuiSpriteAtlas.SpriteRegion е(ResourceLocation var0) {
      return 弟.get(var0.getPath());
   }

   private static void method_35(Map<String, LegacyGuiSpriteAtlas.SpriteRegion> var0, String var1, int var2, int var3) {
      var0.put("textures/particle/" + var1 + ".png", new LegacyGuiSpriteAtlas.SpriteRegion(сйш, 128, var2, var3, 8, 8));
   }

   private static void е(Map<String, LegacyGuiSpriteAtlas.SpriteRegion> var0, String var1, int var2) {
      е(var0, "textures/gui/sprites/boss_bar/" + var1 + "_background", сйц, var2);
      е(var0, "textures/gui/sprites/boss_bar/" + var1 + "_progress", сЯЕ, var2 + 5);
   }

   public static boolean е(byte[] var0) {
      if (var0.length < 24) {
         return true;
      } else {
         int var1 = е(var0, 16);
         int var2 = е(var0, 20);
         return var1 <= 0 || var2 <= 0 || var1 > 8192 || var2 > 8192;
      }
   }

   private static void е(Map<String, LegacyGuiSpriteAtlas.SpriteRegion> var0, String var1, String var2, int var3, int var4, int var5, int var6) {
      var0.put(var1 + ".png", new LegacyGuiSpriteAtlas.SpriteRegion(var2, 256, var3, var4, var5, var6));
   }

   public static byte[] е(NativeImage var0, LegacyGuiSpriteAtlas.SpriteRegion var1) {
      int var2 = var0.getWidth();
      if (var2 >= var1.Дъ && var2 % var1.Дъ == 0) {
         int var3 = var2 / var1.Дъ;
         int var4 = var1.ДЛ * var3;
         int var5 = var1.ДO * var3;
         int var6 = var1.ДТ * var3;
         int var7 = var1.ДЧ * var3;
         if (var4 + var6 <= var2 && var5 + var7 <= var0.getHeight()) {
            NativeImage var8 = new NativeImage(var6, var7, false);

            byte[] var9;
            try {
               var0.copyRect(var8, var4, var5, 0, 0, var6, var7, false, false);
               var9 = RgbaPngEncoder.encode(var8.getPixelBytes(), var6, var7);
            } catch (Throwable var12) {
               try {
                  var8.close();
               } catch (Throwable var11) {
                  var12.addSuppressed(var11);
               }

               throw var12;
            }

            var8.close();
            return var9;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static final class SpriteRegion {
      private final String ф7;
      private final int Дъ;
      private final int ДЛ;
      private final int ДO;
      private final int ДТ;
      private final int ДЧ;

      public String ЖК() {
         return this.ф7;
      }

      public int method_33_43f() {
         return this.Дъ;
      }

      public int method_33_44e() {
         return this.ДЧ;
      }

      public int method_33_436() {
         return this.ДТ;
      }

      public int method_33_42d() {
         return this.ДO;
      }

      public int method_33_438() {
         return this.ДЛ;
      }

      private SpriteRegion(String var1, int var2, int var3, int var4, int var5, int var6) {
         this.ф7 = var1;
         this.Дъ = var2;
         this.ДЛ = var3;
         this.ДO = var4;
         this.ДТ = var5;
         this.ДЧ = var6;
      }
   }
}
