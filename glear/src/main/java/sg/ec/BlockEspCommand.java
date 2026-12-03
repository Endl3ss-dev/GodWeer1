package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.Property;

public final class BlockEspCommand extends ClientCommand {
   private static final int аЧ = 4;
   private static final String lз = new String("blockesp");
   private static final String lр = new String("color");
   private static final String lГ = new String("target");
   private static final String lт = new String("add");
   private static final String lА = new String("shulkers");
   private static final String lг = new String("color");
   private static final String lЖ = new String("target");
   private static final String lЭ = new String("remove");
   private static final String lЙ = new String("list");
   private static final String lФ = new String("clear");
   private static final String lЮ = new String("value");
   private static final String lъ = new String("property");
   private static final String lЛ = new String("target");
   private static final String lO = new String("color");
   private static final String lТ = new String("target");
   private static final String lЧ = new String("Флаги доступны только для блоков.");
   private static final String lв = new String("property");
   private static final String lж = new String("value");
   private static final String lщ = new String("Флаги доступны только для блоков.");
   private static final String l7 = new String("Список BlockESP пуст.");
   private static final String ll = new String("Список BlockESP:");
   private static final String lо = new String(":");
   private static final String lЪ = new String(":");
   private static final String lй = new String("minecraft");
   private static final String lЯ = new String("#ffffff");
   private static final String lЦ = new String("#FFFFFF");
   private static final String l4 = new String("property");
   private static final String lя = new String("property");
   private static final String l5 = new String("!");
   private static final String lэ = new String("target");
   private static final String l2 = new String("нет флагов");
   private static final String l6 = new String(", ");
   private static final String l8 = new String("#");
   private static final String lю = new String("0x");
   private static final String lм = new String("[0-9a-f]{6}|[0-9a-f]{8}");
   private static final int lь = 16777215;
   private static final String lи = new String("#%06X");
   private static final int lе = 16777215;
   private static final String lМ = new String("color");
   private static final String lч = new String("target");
   private static final String lп = new String("target");
   private static final String lЫ = new String("color");
   private static final String l诶 = new String("white");
   private static final int lБ = 16777215;
   private static final String l西 = new String("red");
   private static final int lК = 16711680;
   private static final String l弟 = new String("blue");
   private static final String lО = new String("green");
   private static final int lВ = 65280;
   private static final String lЬ = new String("yellow");
   private static final int lУ = 16776960;
   private static final String lб = new String("cyan");
   private static final int lС = 65535;
   private static final String lд = new String("magenta");
   private static final int lИ = 16711935;
   private static final String l9 = new String("black");
   private static final String lк = new String("gray");
   private static final int l3 = 8421504;
   private static final String l衣 = new String("orange");
   private static final int lХ = 16744448;
   private static final String l1 = new String("purple");
   private static final int lн = 8388863;
   private static final String l_ = new String("pink");
   private static final int l0 = 16738740;
   private static final String lу = new String("белый");
   private static final int lI = 16777215;
   private static final String lы = new String("красный");
   private static final int lш = 16711680;
   private static final String lц = new String("синий");
   private static final String оЕ = new String("зелёный");
   private static final int оЗ = 65280;
   private static final String оН = new String("зеленый");
   private static final int оЩ = 65280;
   private static final String оа = new String("жёлтый");
   private static final int ос = 16776960;
   private static final String ох = new String("желтый");
   private static final int о必 = 16776960;
   private static final String оП = new String("голубой");
   private static final int оф = 65535;
   private static final String ол = new String("фиолетовый");
   private static final int оД = 8388863;
   private static final String оШ = new String("розовый");
   private static final int оР = 16738740;
   private static final String оз = new String("чёрный");
   private static final String ор = new String("черный");
   private static final String оГ = new String("серый");
   private static final int от = 8421504;
   private static final String оА = new String("minecraft:shulker_box");
   private static final String ог = new String("minecraft:white_shulker_box");
   private static final String оЖ = new String("minecraft:orange_shulker_box");
   private static final String оЭ = new String("minecraft:magenta_shulker_box");
   private static final String оЙ = new String("minecraft:light_blue_shulker_box");
   private static final String оФ = new String("minecraft:yellow_shulker_box");
   private static final String оЮ = new String("minecraft:lime_shulker_box");
   private static final String оъ = new String("minecraft:pink_shulker_box");
   private static final String оЛ = new String("minecraft:gray_shulker_box");
   private static final String оO = new String("minecraft:light_gray_shulker_box");
   private static final String оТ = new String("minecraft:cyan_shulker_box");
   private static final String оЧ = new String("minecraft:purple_shulker_box");
   private static final String ов = new String("minecraft:blue_shulker_box");
   private static final String ож = new String("minecraft:brown_shulker_box");
   private static final String ощ = new String("minecraft:green_shulker_box");
   private static final String о7 = new String("minecraft:red_shulker_box");
   private static final String оl = new String("minecraft:black_shulker_box");
   private static final BlockEspCommand.TokenArgument З = new BlockEspCommand.TokenArgument();
   private static final Map<String, Integer> ЕЗ = Map.ofEntries(
      Map.entry(l诶, 16777215),
      Map.entry(l西, 16711680),
      Map.entry(l弟, 255),
      Map.entry(lО, 65280),
      Map.entry(lЬ, 16776960),
      Map.entry(lб, 65535),
      Map.entry(lд, 16711935),
      Map.entry(l9, 0),
      Map.entry(lк, 8421504),
      Map.entry(l衣, 16744448),
      Map.entry(l1, 8388863),
      Map.entry(l_, 16738740),
      Map.entry(lу, 16777215),
      Map.entry(lы, 16711680),
      Map.entry(lц, 255),
      Map.entry(оЕ, 65280),
      Map.entry(оН, 65280),
      Map.entry(оа, 16776960),
      Map.entry(ох, 16776960),
      Map.entry(оП, 65535),
      Map.entry(ол, 8388863),
      Map.entry(оШ, 16738740),
      Map.entry(оз, 0),
      Map.entry(ор, 0),
      Map.entry(оГ, 8421504)
   );
   private static final List<String> Х = List.of(оА, ог, оЖ, оЭ, оЙ, оФ, оЮ, оъ, оЛ, оO, оТ, оЧ, ов, ож, ощ, о7, оl);

   private int ь(String var1, String var2, Map<String, String> var3) {
      String var4 = EspTargetRegistry.normalizeTarget(var1);
      Identifier sx = var4 == null ? null : Identifier.tryParse(var4);
      if (sx != null && (BuiltInRegistries.BLOCK.containsKey(sx) || BuiltInRegistries.ENTITY_TYPE.containsKey(sx))) {
         Integer sxx = this.д(var2);
         if (sxx == null) {
            ChatMessages.show("Неизвестный цвет: " + var2 + ". Используй название или #RRGGBB.");
            return 1;
         } else {
            Map sxxx = Map.of();
            if (var3 != null && !var3.isEmpty()) {
               Block sxxxx = (Block)BuiltInRegistries.BLOCK.getOptional(sx).orElse(null);
               if (sxxxx == null) {
                  ChatMessages.show(lщ);
                  return 1;
               }

               sxxx = this.ь(sxxxx, var3);
               if (sxxx == null) {
                  return 1;
               }
            }

            this.ь().put(var4, sxx, sxxx);
            this.БМ();
            ChatMessages.show("BlockESP: добавлен " + var4 + BlockStatePropertyArguments.formatProperties(sxxx) + " с цветом " + this.Б(sxx));
            return 1;
         }
      } else {
         ChatMessages.show("Блок или сущность " + var1 + " не найдены.");
         return 1;
      }
   }

   private int д(CommandContext<ClientSuggestionProvider> var1, int var2) {
      String var3 = (String)var1.getArgument(lТ, String.class);
      String var4 = EspTargetRegistry.normalizeTarget(var3);
      Identifier var5 = var4 == null ? null : Identifier.tryParse(var4);
      if (var5 != null && (BuiltInRegistries.BLOCK.containsKey(var5) || BuiltInRegistries.ENTITY_TYPE.containsKey(var5))) {
         Block var6 = (Block)BuiltInRegistries.BLOCK.getOptional(var5).orElse(null);
         if (var6 == null) {
            ChatMessages.show(lЧ);
            return 1;
         } else {
            Map<String, String> var7 = this.ь(var6, this.method_44c__Map_i9eozg(var1, var2));
            if (var7 == null) {
               return 1;
            } else if (!this.ь().remove(var4, var7)) {
               ChatMessages.show("Запись BlockESP не найдена: " + var4 + BlockStatePropertyArguments.formatProperties(var7));
               return 1;
            } else {
               this.БМ();
               ChatMessages.show("BlockESP: удалён " + var4 + BlockStatePropertyArguments.formatProperties(var7));
               return 1;
            }
         }
      } else {
         ChatMessages.show("Блок или сущность " + var3 + " не найдены.");
         return 1;
      }
   }

   private String д(List<String> var1) {
      return var1.isEmpty() ? l2 : String.join(l6, var1);
   }

   private int OН() {
      int var1 = this.ь().clearRules();
      this.БМ();
      ChatMessages.show("Список BlockESP очищен. Удалено: " + var1);
      return 1;
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      RequiredArgumentBuilder var2 = (RequiredArgumentBuilder)this.argument(lр, З)
         .suggests((var1x, var2x) -> this.Щ(var2x))
         .executes(var1x -> this.д((String)var1x.getArgument(lп, String.class), (String)var1x.getArgument(lЫ, String.class)));
      var2.then(this.ь(this::method_44c__int));
      RequiredArgumentBuilder var3 = (RequiredArgumentBuilder)this.argument(lГ, З)
         .suggests((var1x, var2x) -> this.Е(var2x))
         .executes(var1x -> this.В((String)var1x.getArgument(lч, String.class)));
      var3.then(this.ь(this::д));
      ((LiteralArgumentBuilder)var1.then(
            ((LiteralArgumentBuilder)this.literal(lт)
                  .then(
                     this.literal(lА)
                        .then(
                           this.argument(lг, З)
                              .suggests((var1x, var2x) -> this.Щ(var2x))
                              .executes(var1x -> this.method_418__int((String)var1x.getArgument(lМ, String.class)))
                        )
                  ))
               .then(this.argument(lЖ, З).suggests((var1x, var2x) -> this.Б(var2x)).then(var2))
         ))
         .then(this.literal(lЭ).then(var3))
         .then(this.literal(lЙ).executes(var1x -> this.Oщ()))
         .then(this.literal(lФ).executes(var1x -> this.OН()));
   }

   private Integer д(String var1) {
      if (var1 != null && !var1.isBlank()) {
         String var2 = var1.trim().toLowerCase(Locale.ROOT);
         Integer var3 = ЕЗ.get(var2);
         if (var3 != null) {
            return var3;
         } else {
            if (var2.startsWith(l8)) {
               var2 = var2.substring(1);
            }

            if (var2.startsWith(lю)) {
               var2 = var2.substring(2);
            }

            if (!var2.matches(lм)) {
               return null;
            } else {
               try {
                  long var4 = Long.parseLong(var2, 16);
                  return (int)var4 & 16777215;
               } catch (NumberFormatException var61) {
                  return null;
               }
            }
         }
      } else {
         return null;
      }
   }

   private int В(String var1) {
      String var2 = EspTargetRegistry.normalizeTarget(var1);
      int var3 = var2 == null ? 0 : this.ь().removeAll(var2);
      if (var3 == 0) {
         ChatMessages.show("Запись BlockESP не найдена: " + var1);
         return 1;
      } else {
         this.БМ();
         ChatMessages.show("BlockESP: удалён " + var2 + (var3 > 1 ? " (записей: " + var3 + ")" : ""));
         return 1;
      }
   }

   private Block ь(CommandContext<ClientSuggestionProvider> var1) {
      String var2;
      try {
         var2 = (String)var1.getArgument(lэ, String.class);
      } catch (IllegalArgumentException var4) {
         return null;
      }

      return BlockStatePropertyArguments.resolveBlock(var2);
   }

   private static String п(String var0, int var1) {
      return var1 == 1 ? var0 : var0 + var1;
   }

   private CompletableFuture<Suggestions> ь(CommandContext<ClientSuggestionProvider> var1, SuggestionsBuilder var2, int var3) {
      Block var4 = this.ь(var1);
      if (var4 == null) {
         return var2.buildFuture();
      } else {
         LinkedHashSet var5 = new LinkedHashSet();

         for (int var6 = 1; var6 < var3; var6++) {
            String var7 = (String)var1.getArgument(п(l4, var6), String.class);
            if (var7 != null) {
               var5.add(var7.toLowerCase(Locale.ROOT));
            }
         }

         String var9 = var2.getRemaining().toLowerCase(Locale.ROOT);

         for (String var8 : BlockStatePropertyArguments.getPropertyNames(var4)) {
            if (!var5.contains(var8) && var8.startsWith(var9)) {
               var2.suggest(var8);
            }
         }

         return var2.buildFuture();
      }
   }

   private CompletableFuture<Suggestions> Е(SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().toLowerCase(Locale.ROOT);
      boolean var3 = var2.contains(lЪ);
      this.ь()
         .copyRules()
         .stream()
         .map(EspTargetRegistry.TargetRule::target)
         .<Identifier>map(Identifier::tryParse)
         .filter(var0 -> var0 != null)
         .distinct()
         .sorted(Comparator.comparing(Identifier::toString))
         .forEach(var4 -> this.ь(var1, var2, var3, var4));
      return var1.buildFuture();
   }

   private CompletableFuture<Suggestions> Щ(SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().toLowerCase(Locale.ROOT);
      ЕЗ.keySet().stream().sorted().filter(var1x -> var1x.startsWith(var2)).forEach(var1::suggest);
      if (var2.isEmpty() || lЯ.startsWith(var2)) {
         var1.suggest(lЦ);
      }

      return var1.buildFuture();
   }

   private CompletableFuture<Suggestions> Б(SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().toLowerCase(Locale.ROOT);
      boolean var3 = var2.contains(lо);
      Stream.<Identifier>concat(BuiltInRegistries.BLOCK.keySet().stream(), BuiltInRegistries.ENTITY_TYPE.keySet().stream())
         .distinct()
         .sorted(Comparator.comparing(Identifier::toString))
         .forEach(var4 -> this.ь(var1, var2, var3, var4));
      return var1.buildFuture();
   }

   private int method_44c__int(CommandContext<ClientSuggestionProvider> var1, int var2) {
      return this.ь((String)var1.getArgument(lЛ, String.class), (String)var1.getArgument(lO, String.class), this.method_44c__Map_i9eozg(var1, var2));
   }

   private Map<String, String> method_44c__Map_i9eozg(CommandContext<ClientSuggestionProvider> var1, int var2) {
      LinkedHashMap var3 = new LinkedHashMap();

      for (int var4 = 1; var4 <= var2; var4++) {
         String var5 = (String)var1.getArgument(п(lв, var4), String.class);
         String var6 = (String)var1.getArgument(п(lж, var4), String.class);
         var3.put(var5, var6);
      }

      return var3;
   }

   private int д(String var1, String var2) {
      return this.ь(var1, var2, Map.of());
   }

   private int Oщ() {
      List<EspTargetRegistry.TargetRule> var1 = this.ь()
         .copyRules()
         .stream()
         .sorted(
            Comparator.comparing(EspTargetRegistry.TargetRule::target).thenComparing(var0 -> BlockStatePropertyArguments.formatProperties(var0.properties()))
         )
         .toList();
      if (var1.isEmpty()) {
         ChatMessages.show(l7);
         return 1;
      } else {
         ChatMessages.show(ll);

         for (EspTargetRegistry.TargetRule var3 : var1) {
            ChatMessages.show(var3.target() + BlockStatePropertyArguments.formatProperties(var3.properties()) + " — " + this.Б(var3.color()));
         }

         ChatMessages.show("Всего: " + var1.size());
         return 1;
      }
   }

   private EspTargetRegistry ь() {
      return DimasikClient.getInstance().getManagers().getEspTargets();
   }

   private void БМ() {
      DimasikClient.getInstance().getManagers().getConfigs().getBlockEsp().save();
   }

   private int method_418__int(String var1) {
      Integer var2 = this.д(var1);
      if (var2 == null) {
         ChatMessages.show("Неизвестный цвет: " + var1 + ". Используй название или #RRGGBB.");
         return 1;
      } else {
         for (String var4 : Х) {
            this.ь().put(var4, var2);
         }

         this.БМ();
         ChatMessages.show("BlockESP: добавлены все шалкеры с цветом " + this.Б(var2));
         return 1;
      }
   }

   private void ь(SuggestionsBuilder var1, String var2, boolean var3, Identifier var4) {
      String var5 = var4.toString();
      if (var5.startsWith(var2)) {
         var1.suggest(var5);
      }

      if (!var3 && var4.getNamespace().equals(lй)) {
         String var6 = var4.getPath();
         if (var6.startsWith(var2)) {
            var1.suggest(var6);
         }
      }
   }

   private CompletableFuture<Suggestions> д(CommandContext<ClientSuggestionProvider> var1, SuggestionsBuilder var2, int var3) {
      Block var4 = this.ь(var1);
      if (var4 == null) {
         return var2.buildFuture();
      } else {
         String var5 = (String)var1.getArgument(п(lя, var3), String.class);
         Property var6 = BlockStatePropertyArguments.findProperty(var4, var5);
         if (var6 == null) {
            return var2.buildFuture();
         } else {
            String var7 = var2.getRemaining().toLowerCase(Locale.ROOT);
            boolean var8 = var7.startsWith(l5);
            String var9 = var8 ? var7.substring(1) : var7;

            for (String var11 : BlockStatePropertyArguments.getValues(var6)) {
               if (var11.startsWith(var9)) {
                  var2.suggest(var8 ? "!" + var11 : var11);
               }
            }

            return var2.buildFuture();
         }
      }
   }

   private Map<String, String> ь(Block var1, Map<String, String> var2) {
      LinkedHashMap var3 = new LinkedHashMap();

      for (Entry var5 : var2.entrySet()) {
         Property var6 = BlockStatePropertyArguments.findProperty(var1, (String)var5.getKey());
         if (var6 == null) {
            ChatMessages.show("У блока нет флага " + (String)var5.getKey() + ". Доступно: " + this.д(BlockStatePropertyArguments.getPropertyNames(var1)));
            return null;
         }

         String var7 = BlockStatePropertyArguments.normalizeValue(var6, (String)var5.getValue());
         if (var7 == null) {
            ChatMessages.show(
               "Неверное значение "
                  + BlockStatePropertyArguments.stripNegation((String)var5.getValue())
                  + " для флага "
                  + var6.getName()
                  + ". Доступно: "
                  + this.д(BlockStatePropertyArguments.getValues(var6))
            );
            return null;
         }

         var3.put(var6.getName(), var7);
      }

      return var3;
   }

   private RequiredArgumentBuilder<ClientSuggestionProvider, String> ь(BlockEspCommand.PropertyExecutor var1) {
      RequiredArgumentBuilder var2 = null;

      for (int var3 = 4; var3 >= 1; var3--) {
         int var4 = var3;
         RequiredArgumentBuilder var5 = (RequiredArgumentBuilder)this.argument(п(lЮ, var4), З)
            .suggests((var2x, var3x) -> this.д(var2x, var3x, var4))
            .executes(var2x -> var1.execute(var2x, var4));
         if (var2 != null) {
            var5.then(var2);
         }

         RequiredArgumentBuilder var6 = (RequiredArgumentBuilder)this.argument(п(lъ, var4), З)
            .suggests((var2x, var3x) -> this.ь(var2x, var3x, var4))
            .then(var5);
         var2 = var6;
      }

      return var2;
   }

   public BlockEspCommand() {
      super(lз);
   }

   private String Б(int var1) {
      return String.format(lи, var1 & 16777215);
   }

   @FunctionalInterface
   private interface PropertyExecutor {
      int execute(CommandContext<ClientSuggestionProvider> var1, int var2);
   }

   private static final class TokenArgument implements ArgumentType<String> {
      private static final String НАO = new String("Ожидалось значение");
      private static final SimpleCommandExceptionType З = new SimpleCommandExceptionType(Component.literal(НАO));

      public String parse(StringReader reader) throws CommandSyntaxException {
         int start = reader.getCursor();

         while (reader.canRead() && !Character.isWhitespace(reader.peek())) {
            reader.skip();
         }

         if (reader.getCursor() == start) {
            throw З.createWithContext(reader);
         } else {
            return reader.getString().substring(start, reader.getCursor());
         }
      }
   }
}
