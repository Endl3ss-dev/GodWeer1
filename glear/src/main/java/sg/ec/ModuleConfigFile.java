package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.Map.Entry;

public class ModuleConfigFile extends ConfigFile {
   private static final String Нн4 = new String("dimasik/configs");
   private static final String Ння = new String("module");
   private static final String Нн5 = new String("State");
   private static final String Ннэ = new String("AutoBuy");
   private static final String Нн2 = new String("Enabled");
   private static final String Нн6 = new String("Wing");
   private static final String Нн8 = new String("WingsOnSelf");
   private static final String Нню = new String("WingsOnFriends");
   private static final String Ннм = new String("WingsOnOthers");
   private static final String Ннь = new String("SkinChanger");
   private static final String Нни = new String("MeleeInspectKey");
   private static final String Нне = new String("ItemReplacer");
   private static final String НнМ = new String("SwordItemReplacer");
   private static final String Ннч = new String("MaceItemReplacer");
   private static final String Ннп = new String("HatsEnabled");
   private static final String НнЫ = new String("Hat");
   private static final String Нн诶 = new String("MasksEnabled");
   private static final String НнБ = new String("Mask");
   private static final String Нн西 = new String("BackpacksEnabled");
   private static final String НнК = new String("Backpack");
   private static final String Нн弟 = new String("PetsEnabled");
   private static final String НнО = new String("AurasEnabled");
   private static final String НнВ = new String("PlayerModelEnabled");
   private static final String НнЬ = new String("Customizations");
   private static final String НнУ = new String("Models");
   private static final String Ннб = new String("Furry");
   private static final String НнС = new String("Cosmetics");
   private static final String Ннд = new String("Theme");
   private static final String НнИ = new String("HudPositions");
   private static final String Нн9 = new String("AutoBuy");
   private static final String Ннк = new String("AutoBuy");
   private static final String Нн3 = new String("State");
   private static final String Нн衣 = new String("Cosmetics");
   private static final String НнХ = new String("Cosmetics");
   private static final String Нн1 = new String("Customizations");
   private static final String Ннн = new String("Customizations");
   private static final String Нн_ = new String("Customizations");
   private static final String Нн0 = new String("AurasEnabled");
   private static final String Нну = new String("AurasEnabled");
   private static final String НнI = new String("PlayerModelEnabled");
   private static final String Нны = new String("PlayerModelEnabled");
   private static final String Ннш = new String("Enabled");
   private static final String Ннц = new String("Enabled");
   private static final String Н_Е = new String("Wing");
   private static final String Н_З = new String("Wing");
   private static final String Н_Н = new String("WingsOnSelf");
   private static final String Н_Щ = new String("WingsOnSelf");
   private static final String Н_а = new String("WingsOnFriends");
   private static final String Н_с = new String("WingsOnFriends");
   private static final String Н_х = new String("WingsOnOthers");
   private static final String Н_必 = new String("WingsOnOthers");
   private static final String Н_П = new String("MeleeInspectKey");
   private static final String Н_ф = new String("MeleeInspectKey");
   private static final String Н_л = new String("SkinChanger");
   private static final String Н_Д = new String("SkinChanger");
   private static final String Н_Ш = new String("ItemReplacer");
   private static final String Н_Р = new String("ItemReplacer");
   private static final String Н_з = new String("SwordItemReplacer");
   private static final String Н_р = new String("SwordItemReplacer");
   private static final String Н_Г = new String("MaceItemReplacer");
   private static final String Н_т = new String("MaceItemReplacer");
   private static final String Н_А = new String("ItemReplacer");
   private static final String Н_г = new String("ItemReplacer");
   private static final String Н_Ж = new String("HatsEnabled");
   private static final String Н_Э = new String("HatsEnabled");
   private static final String Н_Й = new String("Hat");
   private static final String Н_Ф = new String("Hat");
   private static final String Н_Ю = new String("MasksEnabled");
   private static final String Н_ъ = new String("MasksEnabled");
   private static final String Н_Л = new String("Mask");
   private static final String Н_O = new String("Mask");
   private static final String Н_Т = new String("BackpacksEnabled");
   private static final String Н_Ч = new String("BackpacksEnabled");
   private static final String Н_в = new String("Backpack");
   private static final String Н_ж = new String("Backpack");
   private static final String Н_щ = new String("PetsEnabled");
   private static final String Н_7 = new String("PetsEnabled");
   private static final String Н_l = new String("Models");
   private static final String Н_о = new String("Models");
   private static final String Н_Ъ = new String("Models");
   private static final String Н_й = new String("Furry");
   private static final String Н_Я = new String("Furry");
   private static final String Н_Ц = new String("Furry");
   private static final String Н_4 = new String("Theme");
   private static final String Н_я = new String("Theme");
   private static final String Н_5 = new String("Theme");
   private static final String Н_э = new String("HudPositions");
   private static final String Н_2 = new String("HudPositions");
   private static final String Н_6 = new String("HudPositions");
   private static final String Н_8 = new String("MusicPlayer");
   private static final String Н_ю = new String("PezdaLupasit");
   private static final String Н_м = new String("PezdaLupasit");
   private static final String Н_ь = new String("TestElytraTarget");
   private static final String Н_и = new String("TestElytraTarget");
   private static final String Н_е = new String("TestElytraTarget");
   private static final String Н_М = new String("AnyDesk");
   private static final String Н_ч = new String("AnyDesk");
   private static final String Н_п = new String("AnyDesk");
   private static final String Н_Ы = new String("Settings");
   private static final String Н_诶 = new String("Settings");
   private static final String Н_Б = new String("Settings");
   private static final String Н_西 = new String("Режим");
   private static final String Н_К = new String("AnyDesk");
   private static final String Н_弟 = new String("Settings");

   private static void х(JsonObject var0, Module var1) {
      if (var1 instanceof FlightModule) {
         var1.loadSettings(LegacyFlightConfigMigration.а(var0));
      } else if (var1 instanceof GrimGlideModule) {
         var1.loadSettings(LegacyFlightConfigMigration.Р(var0));
      } else if (var1 instanceof AttackAuraModule) {
         var1.loadSettings(ModuleConfigMigration.migrateAura(var0));
      } else {
         String var2 = var1.getName();
         if (var2.equals(Н_8) && !var0.has(var2) && var0.has(Н_ю)) {
            var2 = Н_м;
         }

         if (var1 instanceof ElytraTargetModule && var0.has(Н_ь) && var0.get(Н_и).isJsonObject()) {
            var2 = Н_е;
         }

         if (!var0.has(var2)) {
         }

         if (var0.has(var2) && var0.get(var2).isJsonObject()) {
            JsonObject sx = var0.getAsJsonObject(var2);
            if (var2.equals(Н_п)) {
               sx = sx.deepCopy();
               JsonObject sxx = sx.has(Н_Ы) && sx.get(Н_诶).isJsonObject() ? sx.getAsJsonObject(Н_Б) : new JsonObject();
               sxx.addProperty(Н_西, Н_К);
               sx.add(Н_弟, sxx);
            }

            var1.loadSettings(sx);
         }
      }
   }

   public ModuleConfigFile() {
      super(Нн4, Ння);
   }

   public void Л(Module var1) {
      String var2 = this.readText();
      if (!var2.isEmpty()) {
         JsonParser var3 = new JsonParser();
         JsonObject var4 = var3.parse(var2).getAsJsonObject();
         ModuleConfigMigration.migrateElytraRename(var4);
         х(var4, var1);
      }
   }

   @Override
   protected void writeContent() {
      JsonObject var1 = new JsonObject();

      for (Module var3 : DimasikClient.getInstance().getManagers().getModules()) {
         var1.add(var3.getName(), var3.saveSettings());
      }

      JsonObject var11 = DimasikClient.getInstance().getManagers().getModules().getFunTime().saveSettings();
      var11.addProperty(Нн5, false);
      var1.add(Ннэ, var11);
      JsonObject var12 = new JsonObject();
      var12.addProperty(Нн2, CosmeticSettings.areWingsEnabled());
      var12.addProperty(Нн6, CosmeticSettings.getSelectedWingVariant().name());
      var12.addProperty(Нн8, CosmeticSettings.isShownOnSelf());
      var12.addProperty(Нню, CosmeticSettings.isShownOnFriends());
      var12.addProperty(Ннм, CosmeticSettings.isShownOnOthers());
      var12.addProperty(Ннь, CosmeticSettings.areWeaponsEnabled());
      var12.addProperty(Нни, CosmeticSettings.getMeleeInspectKey());
      var12.addProperty(Нне, CosmeticSettings.getLegacyItemVariant().name());
      var12.addProperty(НнМ, CosmeticSettings.getSwordVariant().name());
      var12.addProperty(Ннч, CosmeticSettings.getMaceVariant().name());
      var12.addProperty(Ннп, CosmeticSettings.areHatsEnabled());
      var12.addProperty(НнЫ, CosmeticSettings.getHatKey());
      var12.addProperty(Нн诶, CosmeticSettings.areMasksEnabled());
      var12.addProperty(НнБ, CosmeticSettings.getMaskVariant().name());
      var12.addProperty(Нн西, CosmeticSettings.areBackpacksEnabled());
      var12.addProperty(НнК, CosmeticSettings.getSelectedBackpackVariant().name());
      var12.addProperty(Нн弟, CosmeticSettings.arePetsEnabled());
      var12.addProperty(НнО, CosmeticSettings.isCategoryEnabled(CosmeticCategory.AURAS));
      var12.addProperty(НнВ, CosmeticSettings.isCategoryEnabled(CosmeticCategory.PLAYERS));
      var12.add(НнЬ, CosmeticRenderOptions.writeAll());
      JsonObject var4 = new JsonObject();
      JsonObject var5 = new JsonObject();

      for (CosmeticCategory var9 : CosmeticCategory.values()) {
         if (CosmeticSettings.isCatalogSelection(var9)) {
            String var10 = CosmeticSettings.getSelectedCosmeticName(var9);
            if (var10 != null && !var10.isEmpty()) {
               var4.addProperty(var9.getId(), var10);
            }
         }

         if (var9.isBodyPart()) {
            var5.addProperty(var9.getId(), CosmeticSettings.isCategoryEnabled(var9));
         }
      }

      var12.add(НнУ, var4);
      var12.add(Ннб, var5);
      var1.add(НнС, var12);
      var1.add(Ннд, DimasikClient.getInstance().getManagers().getThemes().saveState());
      var1.add(НнИ, HudLayoutConfigFile.method_42e__JsonObject_76xh9f());
      this.writeJson(var1);
   }

   public ModuleConfigFile(String var1, String var2) {
      super(var1, var2);
   }

   @Override
   protected void readContent() {
      String var1 = this.readText();
      if (!var1.isEmpty()) {
         JsonParser var2 = new JsonParser();
         JsonObject var3 = var2.parse(var1).getAsJsonObject();
         ModuleConfigMigration.migrateElytraRename(var3);

         for (Module var5 : DimasikClient.getInstance().getManagers().getModules()) {
            х(var3, var5);
         }

         DimasikClient.getInstance().getManagers().getModules().getClickGui().applyLanguage();
         if (var3.has(Нн9)) {
            JsonObject var18 = var3.getAsJsonObject(Ннк);
            var18.addProperty(Нн3, false);
            DimasikClient.getInstance().getManagers().getModules().getFunTime().loadSettings(var18);
         }

         if (var3.has(Нн衣)) {
            JsonObject var19 = var3.getAsJsonObject(НнХ);
            CosmeticRenderOptions.readAll(var19.has(Нн1) && var19.get(Ннн).isJsonObject() ? var19.getAsJsonObject(Нн_) : new JsonObject());
            CosmeticSettings.setCategoryEnabled(CosmeticCategory.AURAS, var19.has(Нн0) && var19.get(Нну).getAsBoolean());
            CosmeticSettings.setCategoryEnabled(CosmeticCategory.PLAYERS, var19.has(НнI) && var19.get(Нны).getAsBoolean());
            if (var19.has(Ннш)) {
               CosmeticSettings.setWingsEnabled(var19.get(Ннц).getAsBoolean());
            }

            if (var19.has(Н_Е)) {
               try {
                  CosmeticSettings.setWingVariant(WingVariant.valueOf(var19.get(Н_З).getAsString()));
               } catch (IllegalArgumentException var17) {
                  CosmeticSettings.setWingVariant(WingVariant.ANGEL);
               }
            }

            if (var19.has(Н_Н)) {
               CosmeticSettings.setShowOnSelf(var19.get(Н_Щ).getAsBoolean());
            }

            if (var19.has(Н_а)) {
               CosmeticSettings.setShowOnFriends(var19.get(Н_с).getAsBoolean());
            }

            if (var19.has(Н_х)) {
               CosmeticSettings.setShowOnOthers(var19.get(Н_必).getAsBoolean());
            }

            if (var19.has(Н_П)) {
               CosmeticSettings.setMeleeInspectKey(var19.get(Н_ф).getAsInt());
            }

            if (var19.has(Н_л)) {
               CosmeticSettings.setWeaponsEnabled(var19.get(Н_Д).getAsBoolean());
            }

            if (var19.has(Н_Ш)) {
               try {
                  CosmeticSettings.setLegacyItemVariant(WeaponModelVariant.valueOf(var19.get(Н_Р).getAsString()));
               } catch (IllegalArgumentException var16) {
                  CosmeticSettings.setLegacyItemVariant(WeaponModelVariant.ABOMINABLE_BLADE);
               }
            }

            if (var19.has(Н_з)) {
               try {
                  CosmeticSettings.setSwordVariant(WeaponModelVariant.valueOf(var19.get(Н_р).getAsString()));
               } catch (IllegalArgumentException var15) {
                  CosmeticSettings.setSwordVariant(WeaponModelVariant.ABOMINABLE_BLADE);
               }
            }

            if (var19.has(Н_Г)) {
               try {
                  CosmeticSettings.setMaceVariant(WeaponModelVariant.valueOf(var19.get(Н_т).getAsString()));
               } catch (IllegalArgumentException var14) {
                  CosmeticSettings.setMaceVariant(WeaponModelVariant.ABOMINABLE_BLADE);
               }
            } else if (var19.has(Н_А)) {
               try {
                  CosmeticSettings.setMaceVariant(WeaponModelVariant.valueOf(var19.get(Н_г).getAsString()));
               } catch (IllegalArgumentException var13) {
                  CosmeticSettings.setMaceVariant(WeaponModelVariant.ABOMINABLE_BLADE);
               }
            }

            if (var19.has(Н_Ж)) {
               CosmeticSettings.setHatsEnabled(var19.get(Н_Э).getAsBoolean());
            }

            if (var19.has(Н_Й)) {
               CosmeticSettings.setHatKey(var19.get(Н_Ф).getAsString());
            }

            if (var19.has(Н_Ю)) {
               CosmeticSettings.setMasksEnabled(var19.get(Н_ъ).getAsBoolean());
            }

            if (var19.has(Н_Л)) {
               try {
                  CosmeticSettings.setMaskVariant(MaskVariant.valueOf(var19.get(Н_O).getAsString()));
               } catch (IllegalArgumentException var12) {
                  CosmeticSettings.setMaskVariant(MaskVariant.SMILING_SUNGLASSES);
               }
            }

            if (var19.has(Н_Т)) {
               CosmeticSettings.setBackpacksEnabled(var19.get(Н_Ч).getAsBoolean());
            }

            if (var19.has(Н_в)) {
               try {
                  CosmeticSettings.setBackpackVariant(BackpackVariant.valueOf(var19.get(Н_ж).getAsString()));
               } catch (IllegalArgumentException var11) {
                  CosmeticSettings.setBackpackVariant(BackpackVariant.LEATHER);
               }
            }

            if (var19.has(Н_щ)) {
               CosmeticSettings.setPetsEnabled(var19.get(Н_7).getAsBoolean());
            }

            if (var19.has(Н_l) && var19.get(Н_о).isJsonObject()) {
               JsonObject var21 = var19.getAsJsonObject(Н_Ъ);

               for (Entry var7 : var21.entrySet()) {
                  try {
                     CosmeticSettings.setSelectedCosmetic(CosmeticCategory.parse((String)var7.getKey()), ((JsonElement)var7.getValue()).getAsString());
                  } catch (IllegalArgumentException var10) {
                  }
               }
            }

            if (var19.has(Н_й) && var19.get(Н_Я).isJsonObject()) {
               JsonObject var22 = var19.getAsJsonObject(Н_Ц);

               for (Entry var24 : var22.entrySet()) {
                  try {
                     CosmeticSettings.setCategoryEnabled(CosmeticCategory.parse((String)var24.getKey()), ((JsonElement)var24.getValue()).getAsBoolean());
                  } catch (IllegalArgumentException var9) {
                  }
               }
            }
         }

         if (var3.has(Н_4) && var3.get(Н_я).isJsonObject()) {
            ThemeRegistry var20 = DimasikClient.getInstance().getManagers().getThemes();
            var20.loadState(var3.getAsJsonObject(Н_5));
            var20.notifyChanged();
         }

         if (var3.has(Н_э) && var3.get(Н_2).isJsonObject()) {
            HudLayoutConfigFile.В(var3.getAsJsonObject(Н_6));
         }
      }
   }
}
