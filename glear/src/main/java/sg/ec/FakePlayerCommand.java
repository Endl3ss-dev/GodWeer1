package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class FakePlayerCommand extends ClientCommand {
   private static final String сВ1 = new String("fakeplayer");
   private static final String сВн = new String("fake");
   private static final String сВ_ = new String("add");
   private static final String сВ0 = new String("name");
   private static final String сВу = new String("remove");
   private static final String сВI = new String("name");
   private static final String сВы = new String("equip");
   private static final String сВш = new String("name");
   private static final String сВц = new String("slot");
   private static final String сЬЕ = new String("item");
   private static final String сЬЗ = new String("count");
   private static final String сЬН = new String("give");
   private static final String сЬЩ = new String("name");
   private static final String сЬа = new String("item");
   private static final String сЬс = new String("count");
   private static final String сЬх = new String("copy");
   private static final String сЬ必 = new String("name");
   private static final String сЬП = new String("list");
   private static final String сЬф = new String("clear");
   private static final String сЬл = new String("Не удалось добавить FakePlayer: имя занято или мир не загружен.");
   private static final String сЬД = new String("Не удалось выдать предмет: игрок не найден или инвентарь заполнен.");
   private static final String сЬШ = new String("Список FakePlayer пуст.");
   private static final String сЬР = new String(", ");
   private static final String сЬз = new String(":");
   private static final String сЬр = new String(":");
   private static final String сЬГ = new String("minecraft");
   private static final String сЬт = new String("name");
   private static final String сЬА = new String("name");
   private static final String сЬг = new String("item");
   private static final String сЬЖ = new String("count");
   private static final String сЬЭ = new String("name");
   private static final String сЬЙ = new String("item");
   private static final String сЬФ = new String("name");
   private static final String сЬЮ = new String("slot");
   private static final String сЬъ = new String("item");
   private static final String сЬЛ = new String("count");
   private static final String сЬO = new String("name");
   private static final String сЬТ = new String("slot");
   private static final String сЬЧ = new String("item");
   private static final String сЬв = new String("name");
   private static final String сЬж = new String("name");
   private static final String сЬщ = new String("head");
   private static final String сЬ7 = new String("chest");
   private static final String сЬl = new String("legs");
   private static final String сЬо = new String("feet");
   private static final String сЬЪ = new String("mainhand");
   private static final String сЬй = new String("offhand");
   private static final FakePlayerCommand.ItemTokenArgument З = new FakePlayerCommand.ItemTokenArgument();
   private static final Map<String, EquipmentSlot> П = Map.of(
      сЬщ,
      EquipmentSlot.HEAD,
      сЬ7,
      EquipmentSlot.CHEST,
      сЬl,
      EquipmentSlot.LEGS,
      сЬо,
      EquipmentSlot.FEET,
      сЬЪ,
      EquipmentSlot.MAINHAND,
      сЬй,
      EquipmentSlot.OFFHAND
   );

   private int Р(String var1) {
      RemotePlayer var2 = this.method_42b__FakePlayerModule_1opza57().Ы(var1);
      if (var2 == null) {
         ChatMessages.show(сЬл);
         return 1;
      } else {
         ChatMessages.show("Добавлен FakePlayer: " + var2.getGameProfile().name());
         return 1;
      }
   }

   private ResourceLocation parseItemId(String var1) {
      if (var1 != null && !var1.isBlank()) {
         String var2 = var1.trim().toLowerCase(Locale.ROOT);
         if (!var2.contains(сЬз)) {
            var2 = "minecraft:" + var2;
         }

         return ResourceLocation.tryParse(var2);
      } else {
         return null;
      }
   }

   private int method_429__int() {
      int var1 = this.method_42b__FakePlayerModule_1opza57().ЫД();
      ChatMessages.show("Удалено FakePlayer: " + var1);
      return 1;
   }

   private int С(String var1) {
      if (!this.method_42b__FakePlayerModule_1opza57().ЧO(var1)) {
         ChatMessages.show("FakePlayer не найден: " + var1);
         return 1;
      } else {
         ChatMessages.show("Экипировка и инвентарь скопированы на " + var1);
         return 1;
      }
   }

   private CompletableFuture<Suggestions> Х(SuggestionsBuilder var1) {
      String prefix = var1.getRemaining().toLowerCase(Locale.ROOT);
      П.keySet().stream().sorted().filter(var1x -> var1x.startsWith(prefix)).forEach(var1::suggest);
      return var1.buildFuture();
   }

   private int Ы(String var1, String var2, int var3) {
      ItemStack var4 = this.Ы(var2, var3);
      if (var4 == null) {
         return 1;
      } else if (!this.method_42b__FakePlayerModule_1opza57().Ы(var1, var4)) {
         ChatMessages.show(сЬД);
         return 1;
      } else {
         ChatMessages.show("Выдано " + var1 + ": " + BuiltInRegistries.ITEM.getKey(var4.getItem()) + " x" + var4.getCount());
         return 1;
      }
   }

   private ItemStack Ы(String var1, int var2) {
      ResourceLocation var3 = this.parseItemId(var1);
      if (var3 != null && BuiltInRegistries.ITEM.containsKey(var3)) {
         Item var4 = (Item)BuiltInRegistries.ITEM.getValue(var3);
         ItemStack var5 = new ItemStack(var4);
         var5.setCount(Math.clamp((long)var2, 1, var5.getMaxStackSize()));
         return var5;
      } else {
         ChatMessages.show("Предмет не найден: " + var1);
         return null;
      }
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)var1.executes(var1x -> this.method_8863__int()))
         .then(
            ((LiteralArgumentBuilder)this.literal(сВ_).executes(var1x -> this.Р(null)))
               .then(this.argument(сВ0, StringArgumentType.word()).executes(var1x -> this.Р(StringArgumentType.getString(var1x, сЬж))))
         )
         .then(
            this.literal(сВу)
               .then(
                  this.argument(сВI, StringArgumentType.word())
                     .suggests((var1x, var2) -> this.Ы(var2))
                     .executes(var1x -> this.З(StringArgumentType.getString(var1x, сЬв)))
               )
         )
         .then(
            this.literal(сВы)
               .then(
                  this.argument(сВш, StringArgumentType.word())
                     .suggests((var1x, var2) -> this.Ы(var2))
                     .then(
                        this.argument(сВц, StringArgumentType.word())
                           .suggests((var1x, var2) -> this.Х(var2))
                           .then(
                              ((RequiredArgumentBuilder)this.argument(сЬЕ, З)
                                    .suggests((var1x, var2) -> this.method_35(var2))
                                    .executes(
                                       var1x -> this.Ы(
                                             StringArgumentType.getString(var1x, сЬO),
                                             StringArgumentType.getString(var1x, сЬТ),
                                             (String)var1x.getArgument(сЬЧ, String.class),
                                             1
                                          )
                                    ))
                                 .then(
                                    this.argument(сЬЗ, IntegerArgumentType.integer(1, 99))
                                       .executes(
                                          var1x -> this.Ы(
                                                StringArgumentType.getString(var1x, сЬФ),
                                                StringArgumentType.getString(var1x, сЬЮ),
                                                (String)var1x.getArgument(сЬъ, String.class),
                                                IntegerArgumentType.getInteger(var1x, сЬЛ)
                                             )
                                       )
                                 )
                           )
                     )
               )
         )
         .then(
            this.literal(сЬН)
               .then(
                  this.argument(сЬЩ, StringArgumentType.word())
                     .suggests((var1x, var2) -> this.Ы(var2))
                     .then(
                        ((RequiredArgumentBuilder)this.argument(сЬа, З)
                              .suggests((var1x, var2) -> this.method_35(var2))
                              .executes(var1x -> this.Ы(StringArgumentType.getString(var1x, сЬЭ), (String)var1x.getArgument(сЬЙ, String.class), 1)))
                           .then(
                              this.argument(сЬс, IntegerArgumentType.integer(1, 99))
                                 .executes(
                                    var1x -> this.Ы(
                                          StringArgumentType.getString(var1x, сЬА),
                                          (String)var1x.getArgument(сЬг, String.class),
                                          IntegerArgumentType.getInteger(var1x, сЬЖ)
                                       )
                                 )
                           )
                     )
               )
         )
         .then(
            this.literal(сЬх)
               .then(
                  this.argument(сЬ必, StringArgumentType.word())
                     .suggests((var1x, var2) -> this.Ы(var2))
                     .executes(var1x -> this.С(StringArgumentType.getString(var1x, сЬт)))
               )
         )
         .then(this.literal(сЬП).executes(var1x -> this.method_8863__int()))
         .then(this.literal(сЬф).executes(var1x -> this.method_429__int()));
   }

   private int Ы(String var1, String var2, String var3, int var4) {
      EquipmentSlot var5 = П.get(var2.toLowerCase(Locale.ROOT));
      if (var5 == null) {
         ChatMessages.show("Неизвестный слот: " + var2);
         return 1;
      } else {
         ItemStack var6 = this.Ы(var3, var4);
         if (var6 == null) {
            return 1;
         } else if (!this.method_42b__FakePlayerModule_1opza57().Ы(var1, var5, var6)) {
            ChatMessages.show("FakePlayer не найден: " + var1);
            return 1;
         } else {
            ChatMessages.show("FakePlayer " + var1 + ": " + var2 + " = " + BuiltInRegistries.ITEM.getKey(var6.getItem()) + " x" + var6.getCount());
            return 1;
         }
      }
   }

   private int З(String var1) {
      if (!this.method_42b__FakePlayerModule_1opza57().Ч诶(var1)) {
         ChatMessages.show("FakePlayer не найден: " + var1);
         return 1;
      } else {
         ChatMessages.show("Удалён FakePlayer: " + var1);
         return 1;
      }
   }

   private CompletableFuture<Suggestions> method_35(SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().toLowerCase(Locale.ROOT);
      boolean var3 = var2.contains(сЬр);
      BuiltInRegistries.ITEM.keySet().stream().sorted(Comparator.comparing(ResourceLocation::toString)).forEach(var3xx -> {
         String var4 = var3xx.toString();
         if (var4.startsWith(var2)) {
            var1.suggest(var4);
         }

         if (!var3 && var3xx.getNamespace().equals(сЬГ) && var3xx.getPath().startsWith(var2)) {
            var1.suggest(var3xx.getPath());
         }
      });
      return var1.buildFuture();
   }

   private FakePlayerModule method_42b__FakePlayerModule_1opza57() {
      return DimasikClient.getInstance().getManagers().getModules().getFakePlayer();
   }

   private int method_8863__int() {
      List var1 = this.method_42b__FakePlayerModule_1opza57().Ч8();
      if (var1.isEmpty()) {
         ChatMessages.show(сЬШ);
         return 1;
      } else {
         ChatMessages.show("FakePlayer: " + String.join(сЬР, var1));
         return 1;
      }
   }

   private CompletableFuture<Suggestions> Ы(SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().toLowerCase(Locale.ROOT);
      this.method_42b__FakePlayerModule_1opza57()
         .Ч8()
         .stream()
         .sorted(String.CASE_INSENSITIVE_ORDER)
         .filter(var1x -> var1x.toLowerCase(Locale.ROOT).startsWith(var2))
         .forEach(var1::suggest);
      return var1.buildFuture();
   }

   public FakePlayerCommand() {
      super(сВ1, сВн);
   }

   private static final class ItemTokenArgument implements ArgumentType<String> {
      private static final String сlб = new String("Ожидался предмет");
      private static final SimpleCommandExceptionType Н = new SimpleCommandExceptionType(Component.literal(сlб));

      public String parse(StringReader reader) throws CommandSyntaxException {
         int start = reader.getCursor();

         while (reader.canRead() && !Character.isWhitespace(reader.peek())) {
            reader.skip();
         }

         if (reader.getCursor() == start) {
            throw Н.createWithContext(reader);
         } else {
            return reader.getString().substring(start, reader.getCursor());
         }
      }
   }
}
