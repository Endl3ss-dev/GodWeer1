package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.resources.ResourceLocation;

public enum WingVariant {
   ANGEL("Ангел", "angel"),
   PARROT("Попугай", "parrot"),
   BAT("Летучая мышь", "bat"),
   DRAGON("Дракон", "dragon"),
   EVIL("Демон", "evil"),
   FIRE("Огонь", "fire"),
   METALLIC("Металл", "metallic"),
   BLUE_BUTTERFLY("Синяя бабочка", "blue_butterfly"),
   MONARCH("Бабочка монарх", "monarch_butterfly"),
   FAIRY("Фея", "fairy"),
   SLIME("Слизень", "slime"),
   KANEKI_KAGUNE("Кагуне Канеки", "kaneki_kagune");

   private final String displayName;
   private final ResourceLocation texture;

   private WingVariant(String displayName, String textureName) {
      this.displayName = displayName;
      this.texture = ResourceLocation.fromNamespaceAndPath("dimasik", "textures/wings/" + textureName + "_wings.png");
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public ResourceLocation getTexture() {
      return this.texture;
   }

   public WingType getType() {
      String var1 = this.name();
      if (this == MONARCH) {
         var1 = "MONARCH_BUTTERFLY";
      }

      return WingType.valueOf(var1);
   }
}
