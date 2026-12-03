package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public final class ItemFinderCommand extends ClientCommand {
   private static final String field_33_414 = new String("find");
   private static final String field_33_428 = new String("clear");
   private static final String field_33_420 = new String("item");
   private static final String field_33_437 = new String("Использование: .find <предмет> или .find clear");
   private static final String field_33_440 = new String("Кеш сундуков ItemFinder очищен.");
   private static final String field_33_413 = new String("Модуль ItemFinder выключен. Включи его и открой сундуки.");
   private static final String field_33_442 = new String(":");
   private static final String field_33_410 = new String("minecraft");
   private static final String field_33_433 = new String("item");

   private CompletableFuture<Suggestions> 诶(SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().trim().toLowerCase(Locale.ROOT);
      boolean hasNamespace = var2.contains(field_33_442);
      BuiltInRegistries.ITEM.keySet().stream().sorted(Comparator.comparing(Identifier::toString)).forEach(var3x -> {
         String var4 = var3x.toString();
         if (var4.startsWith(var2)) {
            var1.suggest(var4);
         }

         if (!hasNamespace && var3x.getNamespace().equals(field_33_410)) {
            String var5 = var3x.getPath();
            if (var5.startsWith(var2)) {
               var1.suggest(var5);
            }
         }
      });
      return var1.buildFuture();
   }

   private ItemFinderModule method_42d__ItemFinderModule_1tjeg6m() {
      return DimasikClient.getInstance().getManagers().getModules().getItemFinder();
   }

   private int ЭЩ() {
      ChatMessages.show(field_33_437);
      return 1;
   }

   private int method_33(String var1) {
      Identifier var2 = this.诶(var1);
      if (var2 != null && BuiltInRegistries.ITEM.containsKey(var2)) {
         ItemFinderModule var3 = this.method_42d__ItemFinderModule_1tjeg6m();
         if (!var3.isEnabled()) {
            ChatMessages.show(field_33_413);
            return 1;
         } else {
            ArrayList<Entry<BlockPos, Integer>> var4 = new ArrayList<>();
            int var5 = 0;

            for (Entry<BlockPos, Map<Identifier, Integer>> var7 : var3.method_439__Map_i9eozg().entrySet()) {
               int var8 = var7.getValue().getOrDefault(var2, 0);
               if (var8 > 0) {
                  var4.add(Map.entry(var7.getKey(), var8));
                  var5 += var8;
               }
            }

            var3.Ф(var4.isEmpty() ? null : var2);
            if (var4.isEmpty()) {
               ChatMessages.show("ItemFinder: " + var2 + " не найден в кешированных сундуках.");
               return 1;
            } else {
               var4.sort(Entry.<BlockPos, Integer>comparingByValue().reversed());
               ChatMessages.show("ItemFinder: " + var2 + " — всего " + var5 + " шт. в " + var4.size() + " сундуках (подсвечены в мире)");

               for (Entry<BlockPos, Integer> var10 : var4) {
                  BlockPos var11 = var10.getKey();
                  ChatMessages.show(var11.getX() + " " + var11.getY() + " " + var11.getZ() + ": " + var10.getValue() + " шт.");
               }

               return 1;
            }
         }
      } else {
         ChatMessages.show("Предмет " + var1 + " не найден.");
         return 1;
      }
   }

   private Identifier 诶(String var1) {
      return var1 != null && !var1.isBlank() ? Identifier.tryParse(var1.trim().toLowerCase(Locale.ROOT)) : null;
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)var1.executes(var1x -> this.ЭЩ()))
         .then(this.literal(field_33_428).executes(var1x -> this.Э诶()))
         .then(
            this.argument(field_33_420, StringArgumentType.word())
               .suggests((var1x, var2) -> this.诶(var2))
               .executes(var1x -> this.method_33(StringArgumentType.getString(var1x, field_33_433)))
         );
   }

   private int Э诶() {
      this.method_42d__ItemFinderModule_1tjeg6m().у1();
      ChatMessages.show(field_33_440);
      return 1;
   }

   public ItemFinderCommand() {
      super(field_33_414);
   }
}
