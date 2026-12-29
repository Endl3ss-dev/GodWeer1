package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.resources.ResourceLocation;

public final class TexturePathCompatibility {
   private static final String с4 = "textures/block/";
   private static final String ся = null;
   private static final String с5 = null;
   private static final String сэ = null;
   private static final String с2 = null;
   private static final String с6 = null;
   private static final String с8 = null;
   private static final String сю = null;
   private static final String см = null;
   private static final String сь = null;
   private static final String си = null;
   private static final String се = null;
   private static final String сМ = null;
   private static final String сч = null;
   private static final String сп = null;
   private static final String сЫ = null;
   private static final String с诶 = null;
   private static final String сБ = null;
   private static final String с西 = null;
   private static final String сК = null;
   private static final String с弟 = null;
   private static final String сО = null;
   private static final String сВ = null;
   private static final String сЬ = null;
   private static final String сУ = null;
   private static final String сб = null;
   private static final String сС = null;
   private static final int field_5fc5_41c__int = 0;
   private static final String ЩТу = new String("glass");
   private static final String ЩТI = new String("break");
   private static final String ЩТы = new String("place");
   private static final String ЩТш = new String("hit");
   private static final String ЩТц = new String("step");
   private static final String ЩЧЕ = new String("break");
   private static final String ЩЧЗ = new String("place");
   private static final String ЩЧН = new String("hit");
   private static final String ЩЧЩ = new String("fall");
   private static final String ЩЧа = new String("This is a utility class and cannot be instantiated");
   private static final String сд = null;
   private static final String сИ = null;
   private static final String с9 = null;
   private static final String ск = null;
   private static final String с3 = null;
   private static final String с衣 = null;
   private static final String сХ = null;
   private static final String с1 = null;
   private static final String сн = null;
   private static final String с_ = null;
   private static final String с0 = null;
   private static final String су = null;
   private static final String сI = null;
   private static final String сы = null;
   private static final String сш = null;
   private static final String сц = null;
   private static final String хЕ = null;
   private static final String хЗ = null;
   private static final String хН = null;
   private static final String хЩ = null;
   private static final String ха = null;
   private static final String хс = null;
   private static final String хх = null;
   private static final String х必 = null;
   private static final String хП = null;
   private static final String хф = null;
   private static final String хл = null;
   private static final String хД = null;
   private static final String хШ = null;
   private static final String хР = null;
   private static final String хз = null;
   private static final String хр = null;
   private static final String хГ = null;
   private static final String хт = null;
   private static final String хА = null;
   private static final String хг = null;
   private static final String хЖ = null;
   private static final String хЭ = null;
   private static final String хЙ = null;
   private static final String хФ = null;
   private static final String хЮ = null;
   private static final String хъ = null;
   private static final String хЛ = null;
   private static final String хO = null;
   private static final String хТ = null;
   private static final String хЧ = null;
   private static final String хв = null;
   private static final String хж = null;
   private static final String хщ = null;
   private static final String х7 = null;
   private static final String хl = null;
   private static final String хо = null;
   private static final String хЪ = null;
   private static final String хй = null;
   private static final String хЯ = null;
   private static final String хЦ = null;
   private static final String х4 = null;
   private static final String хя = null;
   private static final String х5 = null;
   private static final String хэ = null;
   private static final String х2 = null;
   private static final String х6 = null;
   private static final String х8 = null;
   private static final String хю = null;
   private static final String хм = null;
   private static final String хь = null;
   private static final String хи = null;
   private static final String хе = null;
   private static final String хМ = null;
   private static final String хч = null;
   private static final String хп = null;
   private static final String хЫ = null;
   private static final String х诶 = null;
   private static final String хБ = null;
   private static final String х西 = null;
   private static final String хК = null;
   private static final String х弟 = null;
   private static final String хО = null;
   private static final String хВ = null;
   private static final String хЬ = null;
   private static final String хУ = null;
   private static final String хб = null;
   private static final String хС = null;
   private static final String хд = null;
   private static final String хИ = null;
   private static final String х9 = null;
   private static final String хк = null;
   private static final String х3 = null;
   private static final String х衣 = null;
   private static final String хХ = null;
   private static final String х1 = null;
   private static final String хн = null;
   private static final String х_ = null;
   private static final String х0 = null;
   private static final String ху = null;
   private static final String хI = null;
   private static final String хы = null;
   private static final String хш = null;
   private static final String хц = null;
   private static final String 必Е = null;
   private static final String 必З = null;
   private static final String 必Н = null;
   private static final String 必Щ = null;
   private static final String 必а = null;
   private static final String 必с = null;
   private static final String 必х = null;
   private static final String 必必 = null;
   private static final String 必П = null;
   private static final String 必ф = null;
   private static final String 必л = null;
   private static final String 必Д = null;
   private static final String 必Ш = null;
   private static final String 必Р = null;
   private static final String 必з = null;
   private static final String 必р = null;
   private static final String 必Г = null;
   private static final String 必т = null;
   private static final String 必А = null;
   private static final String 必г = null;
   private static final String 必Ж = null;
   private static final String 必Э = null;
   private static final String 必Й = null;
   private static final String 必Ф = null;
   private static final String 必Ю = null;
   private static final String 必ъ = null;
   private static final String 必Л = null;
   private static final String 必O = null;
   private static final String 必Т = null;
   private static final String 必Ч = null;
   private static final String 必в = null;
   private static final String 必ж = null;
   private static final String 必щ = null;
   private static final String 必7 = null;
   private static final String 必l = null;
   private static final String 必о = null;
   private static final String 必Ъ = null;
   private static final String 必й = null;
   private static final String 必Я = null;
   private static final String 必Ц = null;
   private static final String 必4 = null;
   private static final String 必я = null;
   private static final String 必5 = null;
   private static final String 必э = null;
   private static final String 必2 = null;
   private static final String 必6 = null;
   private static final String 必8 = null;
   private static final String 必ю = null;
   private static final String 必м = null;
   private static final String 必ь = null;
   private static final String 必и = null;
   private static final String 必е = null;
   private static final String field_5fc5_41c__String_10kvj7p = null;
   private static final String 必ч = null;
   private static final String 必п = null;
   private static final String 必Ы = null;
   private static final String 必诶 = null;
   private static final String 必Б = null;
   private static final String 必西 = null;
   private static final String 必К = null;
   private static final String 必弟 = null;
   private static final String 必О = null;
   private static final String 必В = null;
   private static final String 必Ь = null;
   private static final String ЩЧс = new String("textures/entity/");
   private static final String ЩЧх = new String(".png");
   private static final String ЩЧ必 = new String("_");
   private static final String ЩЧП = new String("_");
   private static final String ЩЧф = new String("_");
   private static final String ЩЧл = new String("_");
   private static final String ЩЧД = new String("/");
   private static final String ЩЧШ = new String("textures/block/");
   private static final String ЩЧР = new String("textures/block/");
   private static final String ЩЧз = new String("textures/item/");
   private static final String ЩЧр = new String("textures/item/");
   private static final String ЩЧГ = new String("textures/entity/equipment/humanoid/");
   private static final String ЩЧт = new String("textures/entity/equipment/humanoid_leggings/");
   private static final String ЩЧА = new String("textures/models/armor/");
   private static final String ЩЧг = new String("textures/entity/equipment/wings/");
   private static final String ЩЧЖ = new String("textures/entity/");
   private static final String ЩЧЭ = new String("sounds/");
   private static final String ЩЧЙ = new String("sounds/dig/");
   private static final String ЩЧФ = new String("sounds/step/");
   private static final String ЩЧЮ = new String("sounds/random/");
   private static final String ЩЧъ = new String("sounds/fire/");
   private static final String ЩЧЛ = new String("sounds/portal/");
   private static final String ЩЧO = new String("sounds/mob/");
   private static final String ЩЧТ = new String("textures/blocks/");
   private static final String ЩЧЧ = new String("textures/blocks/");
   private static final String ЩЧв = new String("textures/items/");
   private static final String ЩЧж = new String("textures/items/");
   private static final String ЩЧщ = new String("textures/entity/elytra.png");
   private static final String ЩЧ7 = new String("textures/entity/equipment/wings/elytra.png");
   private static final String ЩЧl = new String("textures/entity/equipment/humanoid/");
   private static final String ЩЧо = new String("textures/entity/equipment/humanoid_leggings/");
   private static final String ЩЧЪ = new String("_overlay");
   private static final String ЩЧй = new String("sounds/block/fire/ambient.ogg");
   private static final String ЩЧЯ = new String("sounds/fire/fire.ogg");
   private static final String ЩЧЦ = new String("sounds/item/flintandsteel/use.ogg");
   private static final String ЩЧ4 = new String("sounds/item/firecharge/use.ogg");
   private static final String ЩЧя = new String("sounds/fire/ignite.ogg");
   private static final String ЩЧ5 = new String("sounds/block/portal/ambient.ogg");
   private static final String ЩЧэ = new String("sounds/portal/portal.ogg");
   private static final String ЩЧ2 = new String("sounds/block/portal/travel.ogg");
   private static final String ЩЧ6 = new String("sounds/portal/trigger.ogg");
   private static final String ЩЧ8 = new String("sounds/entity/wither/death.ogg");
   private static final String ЩЧю = new String("sounds/mob/wither/death.ogg");
   private static final String ЩЧм = new String("sounds/entity/player/burp.ogg");
   private static final String ЩЧь = new String("sounds/random/burp.ogg");
   private static final String ЩЧи = new String("sounds/entity/generic/drink.ogg");
   private static final String ЩЧе = new String("sounds/random/drink.ogg");
   private static final String ЩЧМ = new String("sounds/entity/arrow/shoot.ogg");
   private static final String ЩЧч = new String("sounds/random/bow.ogg");
   private static final String ЩЧп = new String("sounds/entity/player/attack/crit.ogg");
   private static final String ЩЧЫ = new String("sounds/entity/player/attack/strong.ogg");
   private static final String ЩЧ诶 = new String("sounds/random/successful_hit.ogg");
   private static final String ЩЧБ = new String("1");
   private static final String ЩЧ西 = new String("sounds/entity/generic/eat.ogg");
   private static final String ЩЧК = new String("sounds/random/eat1.ogg");
   private static final String ЩЧ弟 = new String("sounds/entity/generic/explode.ogg");
   private static final String ЩЧО = new String("sounds/random/explode1.ogg");
   private static final String ЩЧВ = new String("\"blocks/");
   private static final String ЩЧЬ = new String("\"block/");
   private static final String ЩЧУ = new String("\"items/");
   private static final String ЩЧб = new String("\"item/");
   private static final String ЩЧС = new String(":blocks/");
   private static final String ЩЧд = new String(":block/");
   private static final String ЩЧИ = new String(":items/");
   private static final String ЩЧ9 = new String(":item/");
   private static final String ЩЧк = new String("textures/blocks/");
   private static final String ЩЧ3 = new String("textures/block/");
   private static final String ЩЧ衣 = new String("textures/items/");
   private static final String ЩЧХ = new String("textures/item/");
   private static final String ЩЧ1 = new String("wool");
   private static final String ЩЧн = new String("cloth");
   private static final String ЩЧ_ = new String("_wood");
   private static final String ЩЧ0 = new String("wood");
   private static final String ЩЧу = new String("wood");
   private static final String ЩЧI = new String("stone");
   private static final String ЩЧы = new String("deepslate");
   private static final String ЩЧш = new String("basalt");
   private static final String ЩЧц = new String("stone");
   private static final String ЩвЕ = new String("grass");
   private static final String ЩвЗ = new String("grass");
   private static final String ЩвН = new String("gravel");
   private static final String ЩвЩ = new String("gravel");
   private static final String Щва = new String("sand");
   private static final String Щвс = new String("sand");
   private static final String Щвх = new String("snow");
   private static final String Щв必 = new String("snow");
   private static final String ЩвП = new String("textures/entity/equipment/wings/elytra.png");
   private static final String Щвф = new String("textures/entity/elytra.png");
   private static final String Щвл = new String("cloth");
   private static final String ЩвД = new String("wool");
   private static final String ЩвШ = new String("textures/entity/equipment/humanoid/");
   private static final String ЩвР = new String(".png");
   private static final String Щвз = new String("textures/entity/equipment/humanoid/");
   private static final String Щвр = new String(".png");
   private static final String ЩвГ = new String("textures/entity/equipment/humanoid_leggings/");
   private static final String Щвт = new String(".png");
   private static final String ЩвА = new String("textures/entity/equipment/humanoid_leggings/");
   private static final String Щвг = new String(".png");
   private static final String ЩвЖ = new String("_overlay");
   private static final String ЩвЭ = new String("_overlay");
   private static final String ЩвЙ = new String("_overlay");
   private static final String ЩвФ = new String("textures/block/");
   private static final String ЩвЮ = new String("textures/block/");
   private static final String Щвъ = new String("textures/blocks/");
   private static final String ЩвЛ = new String("textures/item/");
   private static final String ЩвO = new String("textures/item/");
   private static final String ЩвТ = new String("textures/items/");
   private static final String ЩвЧ = new String("sounds/");
   private static final String Щвв = new String("textures/misc/enchanted_glint_item.png");
   private static final String Щвж = new String("textures/misc/enchanted_glint_armor.png");
   private static final String Щвщ = new String("textures/misc/enchanted_item_glint.png");
   private static final String Щв7 = new String("textures/entity/");
   private static final String Щвl = new String(".png");
   private static final String Щво = new String("sounds/fire/fire.ogg");
   private static final String ЩвЪ = new String("sounds/block/fire/ambient.ogg");
   private static final String Щвй = new String("sounds/fire/ignite.ogg");
   private static final String ЩвЯ = new String("sounds/item/flintandsteel/use.ogg");
   private static final String ЩвЦ = new String("sounds/portal/portal.ogg");
   private static final String Щв4 = new String("sounds/block/portal/ambient.ogg");
   private static final String Щвя = new String("sounds/portal/trigger.ogg");
   private static final String Щв5 = new String("sounds/block/portal/travel.ogg");
   private static final String Щвэ = new String("sounds/mob/wither/death.ogg");
   private static final String Щв2 = new String("sounds/entity/wither/death.ogg");
   private static final String Щв6 = new String("sounds/random/burp.ogg");
   private static final String Щв8 = new String("sounds/entity/player/burp.ogg");
   private static final String Щвю = new String("sounds/random/drink.ogg");
   private static final String Щвм = new String("sounds/entity/generic/drink.ogg");
   private static final String Щвь = new String("sounds/random/bow.ogg");
   private static final String Щви = new String("sounds/entity/arrow/shoot.ogg");
   private static final String Щве = new String("sounds/random/successful_hit.ogg");
   private static final String ЩвМ = new String("sounds/entity/player/attack/crit.ogg");
   private static final String Щвч = new String("step");
   private static final String Щвп = new String("step");
   private static final String ЩвЫ = new String("break");
   private static final String Щв诶 = new String("_baby");
   private static final String ЩвБ = new String("_baby");
   private static final String Щв西 = new String("baby");
   private static final String ЩвК = new String(".png");
   private static final String Щв弟 = new String(".png");
   private static final String ЩвО = new String("/");
   private static final String ЩвВ = new String("textures/entity/armorstand/armorstand.png");
   private static final String ЩвЬ = new String("textures/entity/armorstand/wood.png");
   private static final String ЩвУ = new String("textures/entity/turtle/turtle.png");
   private static final String Щвб = new String("textures/entity/turtle/big_sea_turtle.png");
   private static final String ЩвС = new String("^textures/models/armor/([a-z0-9_]+)_layer_([12])(_overlay)?\\.png$");
   private static final String Щвд = new String("^sounds/block/([a-z0-9_]+)/([a-z0-9_]+?)(\\d+)\\.ogg$");
   private static final String ЩвИ = new String("^sounds/block/([a-z0-9_]+)/([a-z0-9_]+)\\.ogg$");
   private static final String Щв9 = new String("^sounds/entity/generic/eat(\\d+)\\.ogg$");
   private static final String Щвк = new String("^sounds/entity/generic/explode(\\d+)\\.ogg$");
   private static final String Щв3 = new String("^sounds/(dig|step)/([a-z0-9_]+)(\\d+)\\.ogg$");
   private static final String Щв衣 = new String("^sounds/random/glass(\\d+)\\.ogg$");
   private static final String ЩвХ = new String("^sounds/random/eat(\\d+)\\.ogg$");
   private static final String Щв1 = new String("^sounds/random/explode(\\d+)\\.ogg$");
   private static final Map<String, String> ЕВ = Map.of(ЩвВ, ЩвЬ, ЩвУ, Щвб);
   private static final Pattern о = Pattern.compile(ЩвС);
   private static final Pattern Ъ = Pattern.compile(Щвд);
   private static final Pattern й = Pattern.compile(ЩвИ);
   private static final Pattern Я = Pattern.compile(Щв9);
   private static final Pattern Ц = Pattern.compile(Щвк);
   private static final Pattern field_34 = Pattern.compile(Щв3);
   private static final Pattern я = Pattern.compile(Щв衣);
   private static final Pattern field_35 = Pattern.compile(ЩвХ);
   private static final Pattern э = Pattern.compile(Щв1);

   private static String Тl(String var0) {
      return Щвл.equals(var0) ? ЩвД : var0;
   }

   private static void х(String var0, String var1, Set<ResourceLocation> var2) {
      if (ЩЧй.equals(var1)) {
         х(var2, var0, ЩЧЯ);
      }

      if (ЩЧЦ.equals(var1) || ЩЧ4.equals(var1)) {
         х(var2, var0, ЩЧя);
      }

      if (ЩЧ5.equals(var1)) {
         х(var2, var0, ЩЧэ);
      }

      if (ЩЧ2.equals(var1)) {
         х(var2, var0, ЩЧ6);
      }

      if (ЩЧ8.equals(var1)) {
         х(var2, var0, ЩЧю);
      }

      if (ЩЧм.equals(var1)) {
         х(var2, var0, ЩЧь);
      }

      if (ЩЧи.equals(var1)) {
         х(var2, var0, ЩЧе);
      }

      if (ЩЧМ.equals(var1)) {
         х(var2, var0, ЩЧч);
      }

      if (ЩЧп.equals(var1) || ЩЧЫ.equals(var1)) {
         х(var2, var0, ЩЧ诶);
      }

      Matcher var3 = Ъ.matcher(var1);
      if (var3.matches()) {
         String var4 = var3.group(1);
         String var5 = var3.group(2);
         String var6 = var3.group(3);
         х(var2, var0, var4, var5, var6);
      }

      Matcher var7 = й.matcher(var1);
      if (var7.matches()) {
         String var8 = var7.group(1);
         String var10 = var7.group(2);
         х(var2, var0, var8, var10, ЩЧБ);
      }

      Matcher var9 = Я.matcher(var1);
      if (var9.matches()) {
         х(var2, var0, "sounds/random/eat" + var9.group(1) + ".ogg");
      }

      Matcher var11 = Ц.matcher(var1);
      if (var11.matches()) {
         х(var2, var0, "sounds/random/explode" + var11.group(1) + ".ogg");
      }

      if (ЩЧ西.equals(var1)) {
         х(var2, var0, ЩЧК);
      }

      if (ЩЧ弟.equals(var1)) {
         х(var2, var0, ЩЧО);
      }
   }

   private static List<String> Д(String var0) {
      ArrayList var1 = new ArrayList();
      String var2 = ЕВ.get(var0);
      if (var2 != null) {
         var1.add(var2);
      }

      String var3 = var0.substring(ЩЧс.length(), var0.length() - ЩЧх.length());
      int var4 = var3.lastIndexOf(47) + 1;
      String var5 = var3.substring(0, var4);
      String var6 = var3.substring(var4);
      int var7 = var5.isEmpty() ? 0 : var5.lastIndexOf(47, var5.length() - 2) + 1;
      String var8 = var5.substring(0, var7);
      String var9 = var5.isEmpty() ? "" : var5.substring(var7, var5.length() - 1);
      if (Ф(var6, var9)) {
         return var1;
      } else {
         if (!var5.isEmpty()) {
            var1.add("textures/entity/" + var8 + var6 + ".png");
         }

         String[] var10 = var6.split(ЩЧ必);
         if (var10.length > 1) {
            var1.add("textures/entity/" + var5 + ь(var10, var10.length - 1) + ".png");
            var1.add("textures/entity/" + var5 + ь(var10, 1) + ".png");
         }

         String[] var11 = var9.split(ЩЧП);
         if (!var9.isEmpty() && var11.length < var10.length && ь(var10, var11)) {
            ArrayList var12 = new ArrayList<>(List.of(var10).subList(var11.length, var10.length));
            var1.add("textures/entity/" + var5 + String.join(ЩЧф, var12) + ".png");

            for (int var13 = 0; var13 <= var12.size(); var13++) {
               ArrayList var14 = new ArrayList(var12.subList(0, var13));
               var14.addAll(List.of(var11));
               var14.addAll(var12.subList(var13, var12.size()));
               var1.add("textures/entity/" + var5 + String.join(ЩЧл, var14) + ".png");
            }

            return var1;
         } else {
            return var1;
         }
      }
   }

   public static List<ResourceLocation> aliasesFor(ResourceLocation var0) {
      LinkedHashSet var1 = new LinkedHashSet();
      String var2 = var0.getNamespace();
      String var3 = var0.getPath();
      if (var3.startsWith(ЩвФ)) {
         String var4 = var3.substring(ЩвЮ.length());
         х(var1, var2, "textures/blocks/" + var4);
         ь(var1, var2, Щвъ, LegacyTextureNames.legacyBlockName(ТВ(var4)));
      }

      if (var3.startsWith(ЩвЛ)) {
         String var6 = var3.substring(ЩвO.length());
         х(var1, var2, "textures/items/" + var6);
         ь(var1, var2, ЩвТ, LegacyTextureNames.legacyItemName(ТВ(var6)));
      }

      if (var3.startsWith(ЩвЧ)) {
         х(var2, var3, var1);
      }

      if (Щвв.equals(var3) || Щвж.equals(var3)) {
         х(var1, var2, Щвщ);
      }

      П(var2, var3, var1);
      if (var3.startsWith(Щв7) && var3.endsWith(Щвl)) {
         for (String var5 : Р(var3)) {
            х(var1, var2, var5);
            П(var2, var5, var1);
         }
      }

      var1.remove(var0);
      return new ArrayList<>(var1);
   }

   private static String Т2(String var0) {
      if (ЩЧ1.equals(var0)) {
         return ЩЧн;
      } else if (var0.endsWith(ЩЧ_) || var0.contains(ЩЧ0)) {
         return ЩЧу;
      } else if (var0.contains(ЩЧI) || var0.contains(ЩЧы) || var0.contains(ЩЧш)) {
         return ЩЧц;
      } else if (var0.contains(ЩвЕ)) {
         return ЩвЗ;
      } else if (var0.contains(ЩвН)) {
         return ЩвЩ;
      } else if (var0.contains(Щва)) {
         return Щвс;
      } else {
         return var0.contains(Щвх) ? Щв必 : var0;
      }
   }

   private static void х(Set<ResourceLocation> var0, String var1, String var2, String var3, String var4) {
      String var5 = Т2(var2);
      if (ЩТу.equals(var2) && (ЩТI.equals(var3) || ЩТы.equals(var3) || ЩТш.equals(var3))) {
         х(var0, var1, "sounds/random/glass" + var4 + ".ogg");
      }

      if (ЩТц.equals(var3)) {
         х(var0, var1, "sounds/step/" + var5 + var4 + ".ogg");
         х(var0, var1, "sounds/dig/" + var5 + var4 + ".ogg");
      }

      if (ЩЧЕ.equals(var3) || ЩЧЗ.equals(var3) || ЩЧН.equals(var3) || ЩЧЩ.equals(var3)) {
         х(var0, var1, "sounds/dig/" + var5 + var4 + ".ogg");
         х(var0, var1, "sounds/step/" + var5 + var4 + ".ogg");
      }
   }

   private static List<String> Р(String var0) {
      ArrayList var1 = new ArrayList();
      var1.add(var0);

      for (int var2 = 0; var2 < var1.size() && var1.size() <= 24; var2++) {
         for (String var4 : Д((String)var1.get(var2))) {
            if (!var1.contains(var4)) {
               var1.add(var4);
            }
         }
      }

      return var1.subList(1, var1.size());
   }

   public static List<String> prefixAliases(String var0) {
      LinkedHashSet var1 = new LinkedHashSet();
      String var2 = var0.endsWith(ЩЧД) ? var0 : var0 + "/";
      if (var2.startsWith(ЩЧШ)) {
         method_36(var1, "textures/blocks/" + var2.substring(ЩЧР.length()));
      }

      if (var2.startsWith(ЩЧз)) {
         method_36(var1, "textures/items/" + var2.substring(ЩЧр.length()));
      }

      if (var2.startsWith(ЩЧГ) || var2.startsWith(ЩЧт)) {
         method_36(var1, ЩЧА);
      }

      if (var2.startsWith(ЩЧг)) {
         method_36(var1, ЩЧЖ);
      }

      if (var2.startsWith(ЩЧЭ)) {
         method_36(var1, ЩЧЙ);
         method_36(var1, ЩЧФ);
         method_36(var1, ЩЧЮ);
         method_36(var1, ЩЧъ);
         method_36(var1, ЩЧЛ);
         method_36(var1, ЩЧO);
      }

      return new ArrayList<>(var1);
   }

   private static void ь(Set<ResourceLocation> var0, String var1, String var2, String var3) {
      if (var3 != null) {
         х(var0, var1, var2 + var3 + ".png");
      }
   }

   private TexturePathCompatibility() {
      throw new UnsupportedOperationException(ЩЧа);
   }

   private static void П(String var0, String var1, Set<ResourceLocation> var2) {
      if (ЩвП.equals(var1)) {
         х(var2, var0, Щвф);
      } else {
         String var3 = Та(var1);
         if (var3 != null) {
            х(var2, var0, var3);
         }
      }
   }

   private static String Та(String var0) {
      String var1;
      byte var2;
      if (var0.startsWith(ЩвШ) && var0.endsWith(ЩвР)) {
         var2 = 1;
         var1 = var0.substring(Щвз.length(), var0.length() - Щвр.length());
      } else {
         if (!var0.startsWith(ЩвГ) || !var0.endsWith(Щвт)) {
            return null;
         }

         var2 = 2;
         var1 = var0.substring(ЩвА.length(), var0.length() - Щвг.length());
      }

      if (var1.isEmpty()) {
         return null;
      } else {
         boolean var3 = var1.endsWith(ЩвЖ);
         String var4 = var3 ? var1.substring(0, var1.length() - ЩвЭ.length()) : var1;
         return var4.isEmpty() ? null : "textures/models/armor/" + var4 + "_layer_" + var2 + (var3 ? ЩвЙ : "") + ".png";
      }
   }

   private static boolean Ф(String var0, String var1) {
      return var0.endsWith(Щв诶) || var1.endsWith(ЩвБ) || Щв西.equals(var1);
   }

   private static String ТВ(String var0) {
      return var0.endsWith(ЩвК) ? var0.substring(0, var0.length() - Щв弟.length()) : var0;
   }

   private static ResourceLocation х(String var0, String var1) {
      if (Щво.equals(var1)) {
         return ResourceLocation.fromNamespaceAndPath(var0, ЩвЪ);
      } else if (Щвй.equals(var1)) {
         return ResourceLocation.fromNamespaceAndPath(var0, ЩвЯ);
      } else if (ЩвЦ.equals(var1)) {
         return ResourceLocation.fromNamespaceAndPath(var0, Щв4);
      } else if (Щвя.equals(var1)) {
         return ResourceLocation.fromNamespaceAndPath(var0, Щв5);
      } else if (Щвэ.equals(var1)) {
         return ResourceLocation.fromNamespaceAndPath(var0, Щв2);
      } else if (Щв6.equals(var1)) {
         return ResourceLocation.fromNamespaceAndPath(var0, Щв8);
      } else if (Щвю.equals(var1)) {
         return ResourceLocation.fromNamespaceAndPath(var0, Щвм);
      } else if (Щвь.equals(var1)) {
         return ResourceLocation.fromNamespaceAndPath(var0, Щви);
      } else if (Щве.equals(var1)) {
         return ResourceLocation.fromNamespaceAndPath(var0, ЩвМ);
      } else {
         Matcher var2 = field_34.matcher(var1);
         if (var2.matches()) {
            String var8 = var2.group(1);
            String var9 = var2.group(2);
            String var10 = Тl(var9);
            String var6 = var2.group(3);
            String var7 = Щвч.equals(var8) ? Щвп : ЩвЫ;
            return ResourceLocation.fromNamespaceAndPath(var0, "sounds/block/" + var10 + "/" + var7 + var6 + ".ogg");
         } else {
            Matcher var3 = я.matcher(var1);
            if (var3.matches()) {
               return ResourceLocation.fromNamespaceAndPath(var0, "sounds/block/glass/break" + var3.group(1) + ".ogg");
            } else {
               Matcher var4 = field_35.matcher(var1);
               if (var4.matches()) {
                  return ResourceLocation.fromNamespaceAndPath(var0, "sounds/entity/generic/eat" + var4.group(1) + ".ogg");
               } else {
                  Matcher var5 = э.matcher(var1);
                  return var5.matches() ? ResourceLocation.fromNamespaceAndPath(var0, "sounds/entity/generic/explode" + var5.group(1) + ".ogg") : null;
               }
            }
         }
      }
   }

   private static String ь(String[] var0, int var1) {
      StringBuilder var2 = new StringBuilder();

      for (int var3 = 0; var3 < var0.length; var3++) {
         if (var3 > 0) {
            var2.append('_');
         }

         var2.append(var0[(var1 + var3) % var0.length]);
      }

      return var2.toString();
   }

   public static ResourceLocation upgradeLegacyPath(ResourceLocation var0) {
      String var1 = var0.getNamespace();
      String var2 = var0.getPath();
      if (var2.startsWith(ЩЧТ)) {
         String var11 = var2.substring(ЩЧЧ.length());
         String var13 = LegacyTextureNames.modernBlockName(ТВ(var11));
         return ResourceLocation.fromNamespaceAndPath(var1, "textures/block/" + (var13 == null ? var11 : var13 + ".png"));
      } else if (var2.startsWith(ЩЧв)) {
         String var10 = var2.substring(ЩЧж.length());
         String var12 = LegacyTextureNames.modernItemName(ТВ(var10));
         return ResourceLocation.fromNamespaceAndPath(var1, "textures/item/" + (var12 == null ? var10 : var12 + ".png"));
      } else if (ЩЧщ.equals(var2)) {
         return ResourceLocation.fromNamespaceAndPath(var1, ЩЧ7);
      } else {
         ResourceLocation var3 = х(var1, var2);
         if (var3 != null) {
            return var3;
         } else {
            Matcher var4 = о.matcher(var2);
            if (!var4.matches()) {
               return null;
            } else {
               String var5 = var4.group(1);
               int var6 = Integer.parseInt(var4.group(2));
               boolean var7 = var4.group(3) != null;
               String var8 = var6 == 1 ? ЩЧl : ЩЧо;
               String var9 = var5 + (var7 ? ЩЧЪ : "") + ".png";
               return ResourceLocation.fromNamespaceAndPath(var1, var8 + var9);
            }
         }
      }
   }

   private static void method_36(Set<String> var0, String var1) {
      var0.add(var1.endsWith(ЩвО) ? var1.substring(0, var1.length() - 1) : var1);
   }

   private static boolean ь(String[] var0, String[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         if (!var0[var2].equals(var1[var2])) {
            return false;
         }
      }

      return true;
   }

   public static String upgradeLegacyReferences(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.replace(ЩЧВ, ЩЧЬ);
         var1 = var1.replace(ЩЧУ, ЩЧб);
         var1 = var1.replace(ЩЧС, ЩЧд);
         var1 = var1.replace(ЩЧИ, ЩЧ9);
         var1 = var1.replace(ЩЧк, ЩЧ3);
         return var1.replace(ЩЧ衣, ЩЧХ);
      } else {
         return var0;
      }
   }

   private static void х(Set<ResourceLocation> var0, String var1, String var2) {
      try {
         var0.add(ResourceLocation.fromNamespaceAndPath(var1, var2));
      } catch (Exception var4) {
      }
   }
}
