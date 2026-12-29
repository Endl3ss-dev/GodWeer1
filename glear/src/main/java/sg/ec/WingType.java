package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.resources.ResourceLocation;

public enum WingType {
   ANGEL("Ангел", "angel", WingType.ModelFamily.AVIAN),
   PARROT("Попугай", "parrot", WingType.ModelFamily.AVIAN),
   BAT("Летучая мышь", "bat", WingType.ModelFamily.AVIAN),
   DRAGON("Дракон", "dragon", WingType.ModelFamily.AVIAN),
   EVIL("Демон", "evil", WingType.ModelFamily.AVIAN),
   FIRE("Огонь", "fire", WingType.ModelFamily.AVIAN),
   METALLIC("Металл", "metallic", WingType.ModelFamily.AVIAN),
   GOD("Бог", "god", WingType.ModelFamily.AVIAN),
   BLUE_BUTTERFLY("Синяя бабочка", "blue_butterfly", WingType.ModelFamily.INSECTOID),
   MONARCH_BUTTERFLY("Бабочка монарх", "monarch_butterfly", WingType.ModelFamily.INSECTOID),
   FAIRY("Фея", "fairy", WingType.ModelFamily.INSECTOID),
   SLIME("Слизень", "slime", WingType.ModelFamily.INSECTOID),
   KANEKI_KAGUNE("Кагуне Канеки", "kaneki_kagune", WingType.ModelFamily.KAGUNE);

   private static WingModel avianModel;
   private static WingModel insectoidModel;
   private static WingModel kaguneModel;
   private static WingModel allayModel;
   private final String displayName;
   private final ResourceLocation texture;
   private final WingType.ModelFamily modelFamily;

   private WingType(String displayName, String textureName, WingType.ModelFamily modelFamily) {
      this.displayName = displayName;
      this.texture = ResourceLocation.fromNamespaceAndPath("dimasik", "textures/wings/" + textureName + "_wings.png");
      this.modelFamily = modelFamily;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public ResourceLocation getTexture() {
      return this.texture;
   }

   public WingAnimator createAnimator() {
      return (WingAnimator)(switch (this.modelFamily) {
         case AVIAN, ALLAY -> new AvianWingAnimator();
         case INSECTOID, KAGUNE -> new InsectoidWingAnimator();
      });
   }

   public WingModel getModel() {
      return switch (this.modelFamily) {
         case AVIAN -> {
            if (avianModel == null) {
               avianModel = new AvianWingModel();
            }

            yield avianModel;
         }
         case INSECTOID -> {
            if (insectoidModel == null) {
               insectoidModel = new InsectoidWingModel();
            }

            yield insectoidModel;
         }
         case KAGUNE -> {
            if (kaguneModel == null) {
               kaguneModel = new KaguneWingModel();
            }

            yield kaguneModel;
         }
         case ALLAY -> {
            if (allayModel == null) {
               allayModel = new AllayWingModel();
            }

            yield allayModel;
         }
      };
   }

   public static String[] getDisplayNames() {
      WingType[] var0 = values();
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].displayName;
      }

      return var1;
   }

   public static WingType fromDisplayName(String displayName) {
      for (WingType var4 : values()) {
         if (var4.displayName.equals(displayName)) {
            return var4;
         }
      }

      return ANGEL;
   }

   private static enum ModelFamily {
      AVIAN,
      INSECTOID,
      KAGUNE,
      ALLAY;
   }
}
