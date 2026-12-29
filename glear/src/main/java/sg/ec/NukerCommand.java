package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.List;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;

public final class NukerCommand extends ClientCommand {
   private static final String Щ衣Ы = new String("nuker");
   private static final String Щ衣诶 = new String("add");
   private static final String Щ衣Б = new String("block");
   private static final String Щ衣西 = new String("remove");
   private static final String Щ衣К = new String("block");
   private static final String Щ衣弟 = new String("list");
   private static final String Щ衣О = new String("clear");
   private static final String Щ衣В = new String("Воздух нельзя добавить в Nuker.");
   private static final String Щ衣Ь = new String("добавлен ");
   private static final String Щ衣У = new String("уже добавлен ");
   private static final String Щ衣б = new String("удалён ");
   private static final String Щ衣С = new String("отсутствует в списке ");
   private static final String Щ衣д = new String("Список Nuker очищен.");
   private static final String Щ衣И = new String("Список Nuker пуст.");
   private static final String Щ衣9 = new String(", ");
   private static final String Щ衣к = new String("block");
   private static final String Щ衣3 = new String("block");

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.then(
                  this.literal(Щ衣诶)
                     .then(
                        this.argument(Щ衣Б, StringArgumentType.greedyString())
                           .suggests((var0, var1x) -> SharedSuggestionProvider.suggestResource(BuiltInRegistries.BLOCK.keySet(), var1x))
                           .executes(var1x -> this.Н((String)var1x.getArgument(Щ衣3, String.class), true))
                     )
               ))
               .then(
                  this.literal(Щ衣西)
                     .then(
                        this.argument(Щ衣К, StringArgumentType.greedyString())
                           .suggests(
                              (var1x, var2) -> SharedSuggestionProvider.suggestResource(
                                    this.method_428__C_2m7fV9wETwevjlTJ_z91xdp().copyBlocks().stream().map(ResourceLocation::parse), var2
                                 )
                           )
                           .executes(var1x -> this.Н((String)var1x.getArgument(Щ衣к, String.class), false))
                     )
               ))
            .then(this.literal(Щ衣弟).executes(var1x -> {
               List var2 = this.method_428__C_2m7fV9wETwevjlTJ_z91xdp().copyBlocks();
               ChatMessages.show(var2.isEmpty() ? Щ衣И : "Nuker: " + String.join(Щ衣9, var2));
               return 1;
            })))
         .then(this.literal(Щ衣О).executes(var1x -> {
            this.method_428__C_2m7fV9wETwevjlTJ_z91xdp().clearBlocks();
            this.БЭ();
            ChatMessages.show(Щ衣д);
            return 1;
         }));
   }

   public NukerCommand() {
      super(Щ衣Ы);
   }

   private int Н(String var1, boolean var2) {
      String var3 = NukerBlockRegistry.normalizeBlockId(var1);
      ResourceLocation var4 = var3 == null ? null : ResourceLocation.tryParse(var3);
      if (var4 != null && BuiltInRegistries.BLOCK.containsKey(var4)) {
         if (var2 && BuiltInRegistries.BLOCK.getOptional(var4).orElse(Blocks.AIR).defaultBlockState().isAir()) {
            ChatMessages.show(Щ衣В);
            return 1;
         } else {
            boolean var5 = var2 ? this.method_428__C_2m7fV9wETwevjlTJ_z91xdp().add(var3) : this.method_428__C_2m7fV9wETwevjlTJ_z91xdp().remove(var3);
            if (var5) {
               this.БЭ();
            }

            ChatMessages.show("Nuker: " + (var2 ? (var5 ? Щ衣Ь : Щ衣У) : (var5 ? Щ衣б : Щ衣С)) + var3);
            return 1;
         }
      } else {
         ChatMessages.show("Блок не найден: " + var1);
         return 1;
      }
   }

   private void БЭ() {
      DimasikClient.getInstance().getManagers().getConfigs().getNuker().save();
   }

   private NukerBlockRegistry method_428__C_2m7fV9wETwevjlTJ_z91xdp() {
      return DimasikClient.getInstance().getManagers().getNukerBlocks();
   }
}
