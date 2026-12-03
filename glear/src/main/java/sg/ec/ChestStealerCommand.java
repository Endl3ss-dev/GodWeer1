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
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public final class ChestStealerCommand extends ClientCommand {
   private static final String сОЖ = new String("stealer");
   private static final String сОЭ = new String("add");
   private static final String сОЙ = new String("item");
   private static final String сОФ = new String("remove");
   private static final String сОЮ = new String("item");
   private static final String сОъ = new String("list");
   private static final String сОЛ = new String("clear");
   private static final String сОO = new String("Кастомный список ChestStealer пуст.");
   private static final String сОТ = new String(", ");
   private static final String сОЧ = new String(":");
   private static final String сОв = new String(":");
   private static final String сОж = new String("minecraft");
   private static final String сОщ = new String("minecraft");
   private static final String сО7 = new String("item");
   private static final String сОl = new String("item");

   public ChestStealerCommand() {
      super(сОЖ);
   }

   private CompletableFuture<Suggestions> Т(SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().trim().toLowerCase(Locale.ROOT);
      boolean var3 = var2.contains(сОв);
      this.method_39__ChestStealerModule_13al6cb().getSelectedItems().stream().sorted(Comparator.comparing(Identifier::toString)).forEach(var3xx -> {
         String var4 = var3xx.toString();
         if (var4.startsWith(var2)) {
            var1.suggest(var4);
         }

         if (!var3 && var3xx.getNamespace().equals(сОж)) {
            String var5 = var3xx.getPath();
            if (var5.startsWith(var2)) {
               var1.suggest(var5);
            }
         }
      });
      return var1.buildFuture();
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)var1.executes(var1x -> this.method_33_433()))
         .then(
            this.literal(сОЭ)
               .then(
                  this.argument(сОЙ, StringArgumentType.word())
                     .suggests((var1x, var2) -> this.Ц(var2))
                     .executes(var1x -> this.addChestStealerItem(StringArgumentType.getString(var1x, сОl)))
               )
         )
         .then(
            this.literal(сОФ)
               .then(
                  this.argument(сОЮ, StringArgumentType.word())
                     .suggests((var1x, var2) -> this.Т(var2))
                     .executes(var1x -> this.ъ(StringArgumentType.getString(var1x, сО7)))
               )
         )
         .then(this.literal(сОъ).executes(var1x -> this.method_33_433()))
         .then(this.literal(сОЛ).executes(var1x -> this.method_33_43a()));
   }

   private int method_33_433() {
      List<Identifier> var1 = this.method_39__ChestStealerModule_13al6cb()
         .getSelectedItems()
         .stream()
         .sorted(Comparator.comparing(Identifier::toString))
         .toList();
      if (var1.isEmpty()) {
         ChatMessages.show(сОO);
         return 1;
      } else {
         ChatMessages.show("ChestStealer: " + String.join(сОТ, var1.stream().map(Identifier::toString).toList()));
         return 1;
      }
   }

   private void Тч() {
      DimasikClient.getInstance().getManagers().getConfigs().getChestStealer().save();
   }

   private int ъ(String var1) {
      Identifier var2 = this.Б(var1);
      if (var2 != null && this.method_39__ChestStealerModule_13al6cb().removeSelectedItem(var2)) {
         this.Тч();
         ChatMessages.show("Удалил из ChestStealer: " + var2);
         return 1;
      } else {
         ChatMessages.show("Предмет " + var1 + " отсутствует в списке ChestStealer.");
         return 1;
      }
   }

   private Identifier Б(String var1) {
      return var1 != null && !var1.isBlank() ? Identifier.tryParse(var1.trim().toLowerCase(Locale.ROOT)) : null;
   }

   private ChestStealerModule method_39__ChestStealerModule_13al6cb() {
      return DimasikClient.getInstance().getManagers().getModules().getChestStealer();
   }

   private int addChestStealerItem(String var1) {
      Identifier var2 = this.Б(var1);
      if (var2 != null && BuiltInRegistries.ITEM.containsKey(var2)) {
         ChestStealerModule var3 = this.method_39__ChestStealerModule_13al6cb();
         if (!var3.addSelectedItem(var2)) {
            ChatMessages.show("Предмет " + var2 + " уже есть в списке ChestStealer.");
            return 1;
         } else {
            this.Тч();
            ChatMessages.show("Добавил в ChestStealer: " + var2);
            return 1;
         }
      } else {
         ChatMessages.show("Предмет " + var1 + " не найден.");
         return 1;
      }
   }

   private CompletableFuture<Suggestions> Ц(SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().trim().toLowerCase(Locale.ROOT);
      boolean var3 = var2.contains(сОЧ);
      BuiltInRegistries.ITEM.keySet().stream().sorted(Comparator.comparing(Identifier::toString)).forEach(var3xx -> {
         String var4 = var3xx.toString();
         if (var4.startsWith(var2)) {
            var1.suggest(var4);
         }

         if (!var3 && var3xx.getNamespace().equals(сОщ)) {
            String var5 = var3xx.getPath();
            if (var5.startsWith(var2)) {
               var1.suggest(var5);
            }
         }
      });
      return var1.buildFuture();
   }

   private int method_33_43a() {
      int var1 = this.method_39__ChestStealerModule_13al6cb().getSelectedItems().size();
      this.method_39__ChestStealerModule_13al6cb().clearSelectedItems();
      this.Тч();
      ChatMessages.show("Очищен список ChestStealer. Удалено: " + var1);
      return 1;
   }
}
