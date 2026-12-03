package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;

public final class CosmeticSettings {
   private static boolean wingsEnabled;
   private static final String З7к = new String("@");
   private static boolean weaponsEnabled;
   private static final String З73 = new String("@");
   private static final float З7衣 = 8.0F;
   private static final float З7Х = 8.0F;
   private static final float З71 = 8.0F;
   private static final float З7н = 8.0F;
   private static final float З7_ = 8.0F;
   private static boolean hatsEnabled;
   private static final float З70 = 8.0F;
   private static boolean masksEnabled;
   private static WingVariant wingVariant = WingVariant.ANGEL;
   private static boolean backpacksEnabled;
   private static int meleeInspectKey = 341;
   private static boolean petsEnabled;
   private static boolean showOnSelf = true;
   private static boolean showOnFriends = true;
   private static boolean showOnOthers = true;
   private static WeaponModelVariant swordVariant = WeaponModelVariant.ABOMINABLE_BLADE;
   private static WeaponModelVariant maceVariant = WeaponModelVariant.ABOMINABLE_BLADE;
   private static String hatKey = HatRegistry.defaultKey();
   private static MaskVariant maskVariant = MaskVariant.SMILING_SUNGLASSES;
   private static BackpackVariant backpackVariant = BackpackVariant.LEATHER;
   private static final Map<CosmeticCategory, String> selectedCatalogNames = new EnumMap<>(CosmeticCategory.class);
   private static final EnumSet<CosmeticCategory> catalogCategories = EnumSet.noneOf(CosmeticCategory.class);
   private static final EnumSet<CosmeticCategory> enabledCategories = EnumSet.noneOf(CosmeticCategory.class);
   private static final Map<CosmeticCategory, TimedAnimation> categoryAnimations = new EnumMap<>(CosmeticCategory.class);
   private static final TimedAnimation wingAnimation = new TimedAnimation(0.0F, 8.0F, DoubleEasings.CUBIC_OUT);
   private static final TimedAnimation hatAnimation = new TimedAnimation(0.0F, 8.0F, DoubleEasings.CUBIC_OUT);
   private static final TimedAnimation maskAnimation = new TimedAnimation(0.0F, 8.0F, DoubleEasings.CUBIC_OUT);
   private static final TimedAnimation backpackAnimation = new TimedAnimation(0.0F, 8.0F, DoubleEasings.CUBIC_OUT);
   private static final TimedAnimation petAnimation = new TimedAnimation(0.0F, 8.0F, DoubleEasings.CUBIC_OUT);

   public static void setLegacyItemVariant(WeaponModelVariant variant) {
      swordVariant = variant;
   }

   public static boolean shouldRenderForPlayer(Player player, Minecraft client) {
      if (UnhookState.诶Б()) {
         return false;
      } else if (client.player != null && player.getUUID().equals(client.player.getUUID())) {
         return showOnSelf;
      } else {
         boolean partyVisible = isPartyCosmeticsEnabled();
         if (!partyVisible && PartyController.method_418__lPc430LIkyo22MjR_waxm6x().method_418__boolean(player.getUUID(), player.getGameProfile().name())) {
            return false;
         } else {
            CosmeticSelection remoteSelection = PartyController.method_418__lPc430LIkyo22MjR_waxm6x()
               .getPlayerSelection(player.getUUID(), player.getGameProfile().name());
            if (remoteSelection != null) {
               return partyVisible && !remoteSelection.models().isEmpty();
            } else {
               boolean friend = DimasikClient.getInstance() != null
                  && DimasikClient.getInstance().getManagers() != null
                  && DimasikClient.getInstance().getManagers().getFriends().containsName(player.getGameProfile().name());
               return friend ? showOnFriends : showOnOthers;
            }
         }
      }
   }

   public static void setWingVariant(WingVariant variant) {
      wingVariant = variant;
      catalogCategories.remove(CosmeticCategory.WINGS);
   }

   public static CosmeticDefinition getSelectedCosmetic(CosmeticCategory category) {
      String name = selectedCatalogNames.computeIfAbsent(category, CosmeticCatalog::defaultName);
      CosmeticDefinition cosmetic = CosmeticCatalog.get(category, name);
      if (cosmetic != null) {
         return cosmetic;
      } else {
         String fallback = CosmeticCatalog.defaultName(category);
         selectedCatalogNames.put(category, fallback);
         return CosmeticCatalog.get(category, fallback);
      }
   }

   public static boolean shouldRenderWings(Player player, Minecraft client) {
      return !wingsEnabled ? false : shouldRenderForPlayer(player, client);
   }

   public static void setShowOnFriends(boolean enabled) {
      showOnFriends = enabled;
   }

   public static MaskVariant getMaskVariant() {
      return maskVariant;
   }

   public static boolean areMasksEnabled() {
      return masksEnabled;
   }

   public static float getBackpackProgress() {
      backpackAnimation.update(backpacksEnabled ? 1.0F : 0.0F);
      return backpackAnimation.getValue();
   }

   public static void setWingsEnabled(boolean enabled) {
      wingsEnabled = enabled;
   }

   public static String getRemoteBuiltinVariant(Player player, CosmeticCategory category) {
      Minecraft client = Minecraft.getInstance();
      if (client.player == null || player.getUUID().equals(client.player.getUUID())) {
         return null;
      } else if (!isPartyCosmeticsEnabled()) {
         return null;
      } else {
         CosmeticSelection selection = PartyController.method_418__lPc430LIkyo22MjR_waxm6x()
            .getPlayerSelection(player.getUUID(), player.getGameProfile().name());
         if (selection != null && !selection.models().isEmpty()) {
            String name = selection.models().get(category.getId());
            return name != null && name.startsWith(З73) ? name.substring(1) : null;
         } else {
            return null;
         }
      }
   }

   public static int getMeleeInspectKey() {
      return meleeInspectKey;
   }

   public static void setMaskVariant(MaskVariant variant) {
      if (variant != null) {
         maskVariant = variant;
         catalogCategories.remove(CosmeticCategory.MASKS);
      }
   }

   public static CosmeticDefinition getPlayerCosmetic(Player player, CosmeticCategory category) {
      Minecraft client = Minecraft.getInstance();
      if (client.player == null || player.getUUID().equals(client.player.getUUID())) {
         return isCatalogSelection(category) && isCategoryEnabled(category) ? getSelectedCosmetic(category) : null;
      } else if (!isPartyCosmeticsEnabled()) {
         return null;
      } else {
         CosmeticSelection selection = PartyController.method_418__lPc430LIkyo22MjR_waxm6x()
            .getPlayerSelection(player.getUUID(), player.getGameProfile().name());
         if (selection != null && !selection.models().isEmpty()) {
            String name = selection.models().get(category.getId());
            return name != null && !name.startsWith(З7к) ? CosmeticCatalog.get(category, name) : null;
         } else {
            return null;
         }
      }
   }

   public static float getCategoryProgress(CosmeticCategory category) {
      return switch (category) {
         case HATS -> getHatProgress();
         case MASKS -> getMaskProgress();
         case WINGS -> getWingProgress();
         case BACKPACKS -> getBackpackProgress();
         case PETS -> getPetProgress();
         case EARS, TAILS, PAWS, STOCKINGS, HEADS, PLAYERS, AURAS -> getAdditionalCategoryProgress(category);
      };
   }

   public static void setSelectedCosmetic(CosmeticDefinition cosmetic) {
      if (cosmetic != null) {
         setSelectedCosmetic(cosmetic.category(), cosmetic.name());
      }
   }

   public static void setMaceVariant(WeaponModelVariant variant) {
      if (variant != null) {
         maceVariant = variant;
      }
   }

   public static boolean hasRemoteSelection(Player player) {
      Minecraft client = Minecraft.getInstance();
      return client.player != null
         && !player.getUUID().equals(client.player.getUUID())
         && PartyController.method_418__lPc430LIkyo22MjR_waxm6x().getPlayerSelection(player.getUUID(), player.getGameProfile().name()) != null;
   }

   public static String getSelectedCosmeticName(CosmeticCategory category) {
      return selectedCatalogNames.get(category);
   }

   public static void setHatKey(String key) {
      if (HatRegistry.getHat(key) != null) {
         hatKey = key;
         catalogCategories.remove(CosmeticCategory.HATS);
      }
   }

   public static boolean isShownOnOthers() {
      return showOnOthers;
   }

   public static String getWeaponDisplayName() {
      return weaponsEnabled ? swordVariant.getDisplayName() : "";
   }

   public static float getPetProgress() {
      petAnimation.update(petsEnabled ? 1.0F : 0.0F);
      return petAnimation.getValue();
   }

   public static void setWeaponsEnabled(boolean enabled) {
      weaponsEnabled = enabled;
   }

   public static WeaponModelVariant getSwordVariant() {
      return swordVariant;
   }

   public static boolean areHatsEnabled() {
      return hatsEnabled;
   }

   public static void setSelectedCosmetic(CosmeticCategory category, String name) {
      if (category != null && name != null && !name.isEmpty()) {
         selectedCatalogNames.put(category, name);
         catalogCategories.add(category);
      }
   }

   public static void clearSelectedCosmetic(CosmeticCategory category) {
      selectedCatalogNames.remove(category);
      catalogCategories.remove(category);
   }

   public static boolean isShownOnFriends() {
      return showOnFriends;
   }

   public static void setSwordVariant(WeaponModelVariant variant) {
      if (variant != null) {
         swordVariant = variant;
      }
   }

   public static float getMaskProgress() {
      maskAnimation.update(masksEnabled ? 1.0F : 0.0F);
      return maskAnimation.getValue();
   }

   public static boolean isShownOnSelf() {
      return showOnSelf;
   }

   public static void setShowOnSelf(boolean enabled) {
      showOnSelf = enabled;
   }

   private CosmeticSettings() {
   }

   public static float getWingProgress() {
      wingAnimation.update(wingsEnabled ? 1.0F : 0.0F);
      return wingAnimation.getValue();
   }

   public static void setPetsEnabled(boolean enabled) {
      petsEnabled = enabled;
   }

   public static void setShowOnOthers(boolean enabled) {
      showOnOthers = enabled;
   }

   static boolean isPartyCosmeticsEnabled() {
      DimasikClient client = DimasikClient.getInstance();
      if (client != null && client.getManagers() != null && client.getManagers().getModules() != null) {
         PartyModule party = client.getManagers().getModules().getParty();
         return party == null || party.shouldShowCosmetics();
      } else {
         return true;
      }
   }

   public static String getHatKey() {
      return hatKey;
   }

   public static void setMeleeInspectKey(int keyCode) {
      meleeInspectKey = keyCode;
   }

   public static void setBackpacksEnabled(boolean enabled) {
      backpacksEnabled = enabled;
   }

   public static boolean areWeaponsEnabled() {
      return weaponsEnabled;
   }

   public static WeaponModelVariant getLegacyItemVariant() {
      return swordVariant;
   }

   public static void setBackpackVariant(BackpackVariant variant) {
      if (variant != null) {
         backpackVariant = variant;
         catalogCategories.remove(CosmeticCategory.BACKPACKS);
      }
   }

   public static boolean isCategoryEnabled(CosmeticCategory category) {
      return switch (category) {
         case HATS -> hatsEnabled;
         case MASKS -> masksEnabled;
         case WINGS -> wingsEnabled;
         case BACKPACKS -> backpacksEnabled;
         case PETS -> petsEnabled;
         case EARS, TAILS, PAWS, STOCKINGS, HEADS, PLAYERS, AURAS -> enabledCategories.contains(category);
      };
   }

   public static boolean areBackpacksEnabled() {
      return backpacksEnabled;
   }

   public static BackpackVariant getSelectedBackpackVariant() {
      return backpackVariant;
   }

   public static void setHatsEnabled(boolean enabled) {
      hatsEnabled = enabled;
   }

   public static void setCategoryEnabled(CosmeticCategory category, boolean enabled) {
      switch (category) {
         case HATS:
            setHatsEnabled(enabled);
            break;
         case MASKS:
            setMasksEnabled(enabled);
            break;
         case WINGS:
            setWingsEnabled(enabled);
            break;
         case BACKPACKS:
            setBackpacksEnabled(enabled);
            break;
         case PETS:
            setPetsEnabled(enabled);
            break;
         case EARS:
         case TAILS:
         case PAWS:
         case STOCKINGS:
         case HEADS:
         case PLAYERS:
         case AURAS:
            if (enabled) {
               enabledCategories.add(category);
            } else {
               enabledCategories.remove(category);
            }
      }
   }

   public static float getHatProgress() {
      hatAnimation.update(hatsEnabled ? 1.0F : 0.0F);
      return hatAnimation.getValue();
   }

   public static void setMasksEnabled(boolean enabled) {
      masksEnabled = enabled;
   }

   public static WingVariant getSelectedWingVariant() {
      return wingVariant;
   }

   public static CosmeticSelection getLocalSelection() {
      if (UnhookState.诶Б()) {
         return new CosmeticSelection(1, Map.of());
      } else {
         HashMap models = new HashMap();

         for (CosmeticCategory category : CosmeticCategory.values()) {
            if (isCategoryEnabled(category) && isCatalogSelection(category)) {
               String name = getSelectedCosmeticName(category);
               if (name != null && !name.isBlank()) {
                  models.put(category.getId(), name);
               }
            }
         }

         if (wingsEnabled && !isCatalogSelection(CosmeticCategory.WINGS)) {
            models.put(CosmeticCategory.WINGS.getId(), "@" + wingVariant.name());
         }

         if (hatsEnabled && !isCatalogSelection(CosmeticCategory.HATS)) {
            models.put(CosmeticCategory.HATS.getId(), "@" + hatKey);
         }

         if (masksEnabled && !isCatalogSelection(CosmeticCategory.MASKS)) {
            models.put(CosmeticCategory.MASKS.getId(), "@" + maskVariant.name());
         }

         if (backpacksEnabled && !isCatalogSelection(CosmeticCategory.BACKPACKS)) {
            models.put(CosmeticCategory.BACKPACKS.getId(), "@" + backpackVariant.name());
         }

         return new CosmeticSelection(1, Map.copyOf(models));
      }
   }

   private static float getAdditionalCategoryProgress(CosmeticCategory category) {
      TimedAnimation animation = categoryAnimations.computeIfAbsent(category, var0x -> new TimedAnimation(0.0F, 8.0F, DoubleEasings.CUBIC_OUT));
      animation.update(enabledCategories.contains(category) ? 1.0F : 0.0F);
      return animation.getValue();
   }

   public static boolean isCatalogSelection(CosmeticCategory category) {
      return catalogCategories.contains(category);
   }

   public static void toggleWings() {
      wingsEnabled = !wingsEnabled;
   }

   public static boolean areWingsEnabled() {
      return wingsEnabled;
   }

   public static boolean arePetsEnabled() {
      return petsEnabled;
   }

   public static WeaponModelVariant getMaceVariant() {
      return maceVariant;
   }
}
