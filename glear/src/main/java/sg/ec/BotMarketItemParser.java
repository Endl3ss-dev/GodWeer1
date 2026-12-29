package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.ChatFormatting;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerScoreEntry;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
public final class BotMarketItemParser implements MinecraftAccess {
   private static final String НЧп = new String("шахт");
   private static final String НЧЫ = new String("скуп");
   private static final String НЧ诶 = new String("окуп");
   private static final String НЧБ = new String("mine");
   private static final String НЧ西 = new String("sell");
   private static final String НЧК = new String("шахт");
   private static final String НЧ弟 = new String("скуп");
   private static final String НЧО = new String("окуп");
   private static final String НЧВ = new String("sellmine");
   private static final String НЧЬ = new String("продать");
   private static final String НЧд = new String("баланс");
   private static final String НЧк = new String("баланс");
   private static final long НЧУ = -1L;
   private static final long НЧб = -1L;
   private static final long НЧС = -1L;
   private static final String НЧ衣 = new String("баланс");
   private static final long НЧИ = -1L;
   private static final long НЧ9 = -1L;
   private static final String НЧн = new String("[^0-9]");
   private static final long НЧ3 = -1L;
   private static final String НЧу = new String("coal");
   private static final long НЧХ = -1L;
   private static final long НЧ1 = -1L;
   private static final String НЧI = new String("coal_ore");
   private static final long НЧ_ = -1L;
   private static final long НЧ0 = -1L;
   private static final String НЧы = new String("deepslate_coal");
   private static final String НЧш = new String("minecraft:coal_ore");
   private static final String НЧц = new String("coal_ore");
   private static final String НвЕ = new String("руда");
   private static final String НвЗ = new String("угольная");
   private static final String НвН = new String("ore");
   private static final String НвЩ = new String("древесн");
   private static final String Нва = new String("блок");
   private static final String Нвс = new String("minecraft:coal");
   private static final String Нвх = new String("уголь");
   private static final String Нв必 = new String("цена продажи");
   private static final String НвП = new String("§[0-9a-fk-or]");
   private static final String Нвф = new String("баланс\\s*[:\\-–—]?\\s*([\\d\\s,  ]+)");
   private static final String Нвл = new String("([\\d][\\d\\s,  ]*)");
   private static final Pattern б = Pattern.compile(Нвф, 66);
   private static final Pattern С = Pattern.compile(Нвл);

   private static long У(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.toLowerCase();
         if (!var1.contains(НЧк)) {
            return -1L;
         } else {
            Matcher sx = б.matcher(var1);
            if (sx.find()) {
               return н(sx.group(1));
            } else {
               int sxx = var1.indexOf(НЧ衣);
               return method_5fc5__long(var1.substring(sxx));
            }
         }
      } else {
         return -1L;
      }
   }

   private static boolean ЙЙ(ItemStack var0) {
      if (var0.isEmpty()) {
         return false;
      } else {
         Item var2 = var0.getItem();
         if (var2 == Items.COAL) {
            return true;
         } else if (var2 != Items.COAL_ORE && var2 != Items.COAL_BLOCK && var2 != Items.CHARCOAL) {
            ResourceLocation var3 = BuiltInRegistries.ITEM.getKey(var2);
            if (var3 != null) {
               String var4 = var3.getPath();
               if (НЧу.equals(var4)) {
                  return true;
               }

               if (var4.contains(НЧI) || var4.contains(НЧы)) {
                  return false;
               }
            }

            String var1;
            if ((var1 = Ц(var0).toLowerCase()).contains(НЧш) || var1.contains(НЧц)) {
               return false;
            } else if (!var1.contains(НвЕ) && !var1.contains(НвЗ) && !var1.contains(НвН)) {
               return !var1.contains(НвЩ) && !var1.contains(Нва) ? var1.contains(Нвс) || var1.contains(Нвх) && var1.contains(Нв必) : false;
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   static int ЪЭ() {
      if (MC.player != null && MC.player.containerMenu != null && MC.player.containerMenu != MC.player.inventoryMenu) {
         AbstractContainerMenu var2 = MC.player.containerMenu;
         int var3 = Math.max(0, var2.slots.size() - 36);

         for (int var1 = 0; var1 < var3; var1++) {
            ItemStack var0 = var2.getSlot(var1).getItem();
            if (!var0.isEmpty() && var0.getItem() == Items.COAL) {
               return var1;
            }
         }

         for (int var5 = 0; var5 < var3; var5++) {
            ItemStack var4 = var2.getSlot(var5).getItem();
            if (!var4.isEmpty() && ЙЙ(var4)) {
               return var5;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   static boolean фо() {
      if (MC.player == null) {
         return false;
      } else {
         for (int var0 = 0; var0 < 36; var0++) {
            ItemStack var1 = MC.player.getInventory().getItem(var0);
            if (!var1.isEmpty() && var1.getItem() == Items.COAL) {
               return true;
            }
         }

         ItemStack var2 = MC.player.getOffhandItem();
         return !var2.isEmpty() && var2.getItem() == Items.COAL;
      }
   }

   private static long method_5fc5__long(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         Matcher var1 = С.matcher(var0);
         return !var1.find() ? -1L : н(var1.group(1));
      } else {
         return -1L;
      }
   }

   private BotMarketItemParser() {
   }

   private static String Ц(ItemStack var0) {
      StringBuilder var1 = new StringBuilder();

      for (Component var3 : BotTaskContext.getTooltip(var0)) {
         String var4 = ChatFormatting.stripFormatting(var3.getString());
         if (var4 != null) {
            var1.append(var4).append(' ');
         }
      }

      return var1.toString();
   }

   private static boolean Ю(AbstractContainerMenu var0) {
      int var1 = Math.max(0, var0.slots.size() - 36);

      for (int var2 = 0; var2 < var1; var2++) {
         ItemStack var3 = var0.getSlot(var2).getItem();
         if (!var3.isEmpty()) {
            if (ЙЙ(var3)) {
               return true;
            }

            String var4 = Ц(var3).toLowerCase();
            if (var4.contains(НЧК) || var4.contains(НЧ弟) || var4.contains(НЧО) || var4.contains(НЧВ) || var4.contains(НЧЬ)) {
               return true;
            }
         }
      }

      return false;
   }

   static long method_434__long() {
      ClientPacketListener var0 = MC.getConnection();
      long var1 = var0 == null ? -1L : BotTaskContext.getBalance();
      if (var1 >= 0L) {
         return var1;
      } else if (MC.level == null) {
         return -1L;
      } else {
         Scoreboard var3 = MC.level.getScoreboard();
         Objective var4 = var3.getDisplayObjective(DisplaySlot.SIDEBAR);
         if (var4 == null) {
            return -1L;
         } else {
            long var5 = У(Йм(var4.getDisplayName().getString()));
            if (var5 >= 0L) {
               return var5;
            } else {
               for (PlayerScoreEntry var8 : var3.listPlayerScores(var4)) {
                  PlayerTeam var10 = var3.getPlayerTeam(var8.owner());
                  String var11 = "";
                  String var12 = "";
                  String var9;
                  if (var10 != null) {
                     var11 = Йм(var10.getPlayerPrefix().getString());
                     var12 = Йм(var10.getPlayerSuffix().getString());
                     var9 = var11 + var12;
                  } else {
                     var9 = Йм(var8.owner());
                  }

                  long var13 = У(var9);
                  if (var13 >= 0L) {
                     return var13;
                  }

                  if (var11.toLowerCase().contains(НЧд) && (var13 = method_5fc5__long(var12)) >= 0L) {
                     return var13;
                  }
               }

               return -1L;
            }
         }
      }
   }

   static boolean фу() {
      if (MC.player == null || MC.player.containerMenu == null) {
         return false;
      } else if (MC.player.containerMenu == MC.player.inventoryMenu) {
         return false;
      } else if (MC.player.containerMenu == MC.player.inventoryMenu) {
         return false;
      } else {
         String var1 = BotContextOperations.getContainerTitle().toLowerCase(Locale.ROOT);
         return !var1.contains(НЧп) && !var1.contains(НЧЫ) && !var1.contains(НЧ诶) && !var1.contains(НЧБ) && !var1.contains(НЧ西)
            ? Ю(MC.player.containerMenu)
            : true;
      }
   }

   private static String Йм(String var0) {
      String var1 = ChatFormatting.stripFormatting(var0);
      return var1 == null ? "" : var1.replaceAll(НвП, "");
   }

   private static long н(String var0) {
      String var1 = var0.replaceAll(НЧн, "");
      if (var1.isEmpty()) {
         return -1L;
      } else {
         try {
            return Long.parseLong(var1);
         } catch (NumberFormatException var3) {
            return -1L;
         }
      }
   }

   static boolean фШ() {
      return фо() ? false : method_434__long() > 0L;
   }
}
