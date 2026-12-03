package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.TooltipContext;

public final class AuctionAnarchyCommand extends ClientCommand implements MinecraftAccess {
   private final List<AuctionAnarchyCommand.ObservedPrice> ЕТ = new ArrayList<>();
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener = this::я;
   private final EventListener<PlayerTickEvent> playerTickEventListener = this::рЯ;
   private String сг;
   private AuctionAnarchyCommand.EntryQuantity З;
   private static final String Т6 = new String("ah");
   private static final String Т8 = new String("sell");
   private static final String Тю = new String("процент");
   private static final String Тм = new String("Авто-продажа недоступна для обычных предметов — только для донатных");
   private static final double Ть = 100.0;
   private static final String Ти = new String("(?i)§[0-9A-FK-ORX]");
   private static final String Те = new String(" ");
   private static final String ТМ = new String("\\[\\d+x\\d+]");
   private static final String Тч = new String(" ");
   private static final String Тп = new String("\\[[^\\]]*]");
   private static final String ТЫ = new String(" ");
   private static final String Т诶 = new String("(?i)\\bxxx\\b");
   private static final String ТБ = new String(" ");
   private static final String Т西 = new String("[^\\p{L}\\p{N}\\-\\s]");
   private static final String ТК = new String(" ");
   private static final String Т弟 = new String("\\s+");
   private static final String ТО = new String(" ");
   private static final String ТВ = new String("Товар не актуален");
   private static final String ТЬ = new String("$ Ценa: ");
   private static final String ТУ = new String("$ Ценa: ");
   private static final String Тб = new String("$ Ценa: ");
   private static final String ТС = new String(",");
   private static final String Тд = new String("$");
   private static final String ТИ = new String("\\s+");
   private static final long Т9 = 15000L;
   private static final double Тк = 0.75;
   private static final String Т3 = new String("Нажмите, чтобы забрать");
   private static final String Т衣 = new String("процент");

   private String ю(ItemStack var1) {
      String var2 = var1.getHoverName().getString();
      return var2.replaceAll(Ти, Те).replaceAll(ТМ, Тч).replaceAll(Тп, ТЫ).replaceAll(Т诶, ТБ).replaceAll(Т西, ТК).trim().replaceAll(Т弟, ТО);
   }

   private void я(PacketReceiveEvent var1) {
      if (this.З != null
         && this.сг == null
         && var1.getPacket() != null
         && var1.getPacket() instanceof ClientboundContainerSetContentPacket var2
         && var2.containerId() != 0) {
         List<ItemStack> var7 = var2.items();
         List<Integer> var4 = var7.subList(0, Math.max(0, var7.size() - 36))
            .stream()
            .filter(
               var1x -> this.З.entry().matches(var1x)
                     && var1x.getTooltipLines(TooltipContext.EMPTY, MC.player, TooltipFlag.NORMAL).stream().noneMatch(var0 -> var0.getString().contains(Т3))
            )
            .mapToInt(AuctionAnarchyCommand::method_31)
            .filter(var0 -> var0 > 0)
            .sorted()
            .boxed()
            .toList();
         if (!var4.isEmpty()) {
            int var5 = var4.get(Math.min(2, var4.size() - 1));
            int var6 = var4.stream().filter(var1x -> (double)var1x.intValue() >= (double)var5 * 0.75).findFirst().orElse(var5);
            this.ЕТ.removeIf(var1x -> var1x.entry() == this.З.entry());
            this.ЕТ.add(new AuctionAnarchyCommand.ObservedPrice(this.З.entry(), var6, System.currentTimeMillis()));
            this.Ц(this.З, var6);
         }

         this.З = null;
      }
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)var1.executes(var1x -> {
         ItemStack var2 = MC.player.getMainHandItem();
         if (!var2.isEmpty()) {
            MC.player.connection.sendCommand("ah search " + this.ю(var2));
         }

         return 1;
      })).then(((LiteralArgumentBuilder)this.literal(Т8).executes(var1x -> {
         this.р1(0.0F);
         return 1;
      })).then(this.argument(Тю, FloatArgumentType.floatArg()).executes(var1x -> {
         this.р1(FloatArgumentType.getFloat(var1x, Т衣));
         return 1;
      })));
   }

   private void р1(float var1) {
      ItemStack var2 = MC.player.getMainHandItem();
      SpecialItemCatalog.CatalogItem var3 = SpecialItemCatalog.method_35(var2);
      if (var3 == null) {
         ChatMessages.show(Тм);
      } else {
         AuctionAnarchyCommand.EntryQuantity var4 = new AuctionAnarchyCommand.EntryQuantity(var3, var2.getCount(), var1);
         AuctionAnarchyCommand.ObservedPrice var5 = this.ЕТ
            .stream()
            .filter(var1x -> var1x.entry() == var3 && System.currentTimeMillis() - var1x.timestamp() < 15000L)
            .findFirst()
            .orElse(null);
         if (var5 != null) {
            this.Ц(var4, var5.price());
         } else {
            MC.player.connection.sendCommand("ah search " + this.ю(var2));
            this.З = var4;
         }
      }
   }

   private void рЯ(PlayerTickEvent var1) {
      if (this.сг != null && MC.player != null) {
         if (MC.gui.screen() != null) {
            MC.player.closeContainer();
         } else {
            MC.player.connection.sendCommand(this.сг);
            this.сг = null;
         }
      }
   }

   public AuctionAnarchyCommand() {
      super(Т6);
   }

   private static int method_31(ItemStack var0) {
      if (var0.isEmpty()) {
         return -1;
      } else {
         List<String> var1 = var0.getTooltipLines(TooltipContext.EMPTY, MC.player, TooltipFlag.NORMAL)
            .stream()
            .skip(1L)
            .map(var0x -> var0x.getString())
            .toList();
         if (!var0.getItemName().getString().contains(ТВ) && var0.getItem() != Items.DYE.gray()) {
            for (String var3 : var1) {
               if (var3.contains(ТЬ)) {
                  String var4 = var3.substring(var3.indexOf(ТУ) + Тб.length()).trim().replace(ТС, "").replace(Тд, "").replaceAll(ТИ, "");
                  if (!var4.isEmpty()) {
                     try {
                        return Integer.parseInt(var4) / (var0.getCount() > 0 ? var0.getCount() : 1);
                     } catch (NumberFormatException var6) {
                        return -1;
                     }
                  }
               }
            }

            return -1;
         } else {
            return -1;
         }
      }
   }

   private void Ц(AuctionAnarchyCommand.EntryQuantity var1, int var2) {
      long var3 = Math.max(1L, Math.round((double)var2 * (1.0 - (double)var1.percent() / 100.0) * (double)Math.max(1, var1.count())));
      String var5 = var1.entry().name();
      ChatMessages.show("Выставляю &c" + var5 + " &7за &c" + var3 + " &7(-" + var5 + "% от " + (int)var1.percent() + ")");
      this.сг = "ah sell " + var3;
   }

   private static record EntryQuantity(SpecialItemCatalog.CatalogItem entry, int count, float percent) {
   }

   private static record ObservedPrice(SpecialItemCatalog.CatalogItem entry, int price, long timestamp) {
   }
}
