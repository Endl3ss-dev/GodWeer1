package baritone.api.utils;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;

public class BlockUtils {
   private static transient Map<String, Block> resourceCache = new HashMap<>();

   public static Block stringToBlockNullable(String var0) {
      Block var1 = resourceCache.get(var0);
      if (var1 != null) {
         return var1;
      } else if (resourceCache.containsKey(var0)) {
         return null;
      } else {
         var1 = (Block)BuiltInRegistries.BLOCK.getOptional(ResourceLocation.tryParse(var0.contains(":") ? var0 : "minecraft:" + var0)).orElse(null);
         Map sx = new HashMap<>(resourceCache);
         sx.put(var0, var1);
         resourceCache = sx;
         return var1;
      }
   }

   public static Block stringToBlockRequired(String var0) {
      Block var1 = stringToBlockNullable(var0);
      if (var1 == null) {
         throw new IllegalArgumentException(String.format("Invalid block name %s", var0));
      } else {
         return var1;
      }
   }

   private BlockUtils() {
   }

   public static String blockToString(Block var0) {
      ResourceLocation var1 = BuiltInRegistries.BLOCK.getKey(var0);
      String sx = var1.getPath();
      if (!var1.getNamespace().equals("minecraft")) {
         sx = var1.toString();
      }

      return sx;
   }
}
