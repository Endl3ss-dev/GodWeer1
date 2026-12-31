package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public enum CosmeticAttachment {
   HEAD,
   BODY,
   ARMS,
   LEGS,
   PAWS,
   STOCKINGS,
   WORLD,
   PLAYER;

   public static CosmeticAttachment parse(String id) {
      return switch (id) {
         case "head" -> HEAD;
         case "body" -> BODY;
         case "arms" -> ARMS;
         case "legs" -> LEGS;
         case "paws" -> PAWS;
         case "stockings" -> STOCKINGS;
         case "world" -> WORLD;
         case "player" -> PLAYER;
         default -> throw new IllegalArgumentException(id);
      };
   }

   public static CosmeticAttachment fromCategory(CosmeticCategory category) {
      return switch (category) {
         case HATS, MASKS, EARS, HEADS -> HEAD;
         case PAWS -> PAWS;
         case STOCKINGS -> STOCKINGS;
         case WINGS, BACKPACKS, PETS, TAILS, AURAS -> BODY;
         case PLAYERS -> PLAYER;
      };
   }

   public boolean isWorld() {
      return this == WORLD;
   }
}
