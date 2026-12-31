package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.StringUtil;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.scores.Objective;

public final class BotServerJoinController {
   private static final String Зб = "выбор сервера";
   private static final String ЗС = null;
   private static final String Зд = null;
   private static final String ЗИ = null;
   private static final String ЕШь = new String("Гриф 1.16.5 должен быть от 1 до 96");
   private static final long Ен = 0L;
   private static final long Е_ = 0L;
   private static final long Е0 = 0L;
   private static final long Еу = 0L;
   private static final long ЕI = 0L;
   private static final long Еы = 0L;
   private static final int Щю = 0;
   private final BotSessionManager З;
   private final Map<String, BotServerJoinController.JoinSession> К = new LinkedHashMap<>();
   private static final String ЕШи = new String("Бот фермы не подключён");
   private static final long ЕШе = 3000L;
   private static final String ЕШМ = new String("ботом управляет игрок");
   private static final String ЕШч = new String("/hub");
   private static final long ЕШп = 300L;
   private static final long ЕШЫ = 3000L;
   private static final long ЕШ诶 = 300L;
   private static final long ЕШБ = 300L;
   private static final long ЕШ西 = 5000L;
   private static final String ЕШК = new String("у бота нет компаса в хотбаре");
   private static final long ЕШ弟 = 300L;
   private static final long ЕШО = 5000L;
   private static final String ЕШВ = new String("меню захода не открылось");
   private static final long ЕШЬ = 300L;
   private static final long ЕШУ = 5000L;
   private static final String ЕШб = new String("не удалось прочитать название меню");
   private static final long ЕШС = 5000L;
   private static final String ЕШд = new String("сервер не открыл следующее меню");
   private static final long ЕШИ = 5000L;
   private static final long ЕШ9 = 300L;
   private static final long ЕШк = 20000L;
   private static final String ЕШ3 = new String("выбор сервера");
   private static final String ЕШ衣 = new String("гриф выживание (1.16.5)");
   private static final String ЕШХ = new String("выбор мира грифа");
   private static final String ЕШ1 = new String("следующая страница");
   private static final long ЕШн = 300L;
   private static final long ЕШ_ = 1000L;
   private static final String ЕШ0 = new String("\\n");
   private static final String ЕШу = new String(" ");
   private static final String ЕШI = new String("не удалось подключиться к серверу newgrief-");
   private static final String ЕШы = new String("не удалось подключиться к серверу grief-");
   private static final String ЕШш = new String("большой поток игроков");
   private static final String ЕШц = new String("сервер переполнен");
   private static final String ЕРЕ = new String("reallyworld");
   private static final String ЕРЗ = new String("подождите несколько секунд");
   private static final String ЕРН = new String("подключением");
   private static final String ЕРЩ = new String("stop");
   private static final String ЕРа = new String("close");
   private static final String ЕРс = new String("slot");
   private static final String ЕРх = new String("(?i)гриф\\s*#\\s*(\\d+)");
   private static final Pattern Ю = Pattern.compile(ЕРх);

   private void Г(BotServerJoinController.JoinSession var1, long var2, String var4) {
      if (++var1.ф4 >= 3) {
         this.Г(var1, var4);
      } else {
         this.method_34(var1, var2);
      }
   }

   private void l(BotServerJoinController.JoinSession var1, BotClientWorld var2, long var3) {
      AbstractContainerMenu var5 = var2.player.containerMenu;
      if (var5 == var2.player.inventoryMenu) {
         if (var3 - var1.Щ2 >= 5000L) {
            this.Г(var1, var3, ЕШВ);
         }
      } else {
         if (var5.containerId != var1.фЦ) {
            var1.сР = false;
            var1.фЦ = var5.containerId;
            var1.Щ2 = var3;
            var1.Щ5 = var3 + 300L;
         }

         String var6 = Т(var2.containerTitle);
         if (var6.isEmpty()) {
            if (var3 - var1.Щ2 >= 5000L) {
               this.Г(var1, var3, ЕШб);
            }
         } else if (var3 >= var1.Щ5) {
            if (var1.сР) {
               if (var3 - var1.Щ2 >= 5000L) {
                  this.Г(var1, var3, ЕШд);
               }
            } else {
               BotServerJoinController.JoinChoice var7 = this.Г(var2, var1, var5, var6);
               if (var7 == null) {
                  if (var3 - var1.Щ2 >= 5000L) {
                     this.Г(var1, var3, "не нашёл гриф " + var1.фЯ + " в меню");
                  }
               } else {
                  var1.ф4 = 0;
                  var1.Щ5 = var3 + 300L;
                  if (var7.join()) {
                     var1.field_417__JjNxb2XyJa4h74AW_ijl9hA29dqfDsD2V_1gb4jhf = BotServerJoinController.JoinPhase.JOIN;
                     var1.Щ6 = var3;
                     var1.о = var2.level;
                     var1.field_417__JjNxb2XyJa4h74AW_xh1C5UlPSPluIDa4_17is6j3 = BotServerJoinController.JoinFailure.NONE;
                  }

                  var1.сР = !var7.join();
                  var1.Щ2 = var3;
                  Г(var2, var7.slot());
               }
            }
         }
      }
   }

   static int method_34(BotClientWorld var0) {
      if (var0 != null && var0.level != null) {
         for (Objective var2 : var0.level.getScoreboard().getObjectives()) {
            Matcher var3 = Ю.matcher(Т(var2.getDisplayName().getString()));
            if (var3.find()) {
               Integer var4 = method_413__Integer_1ozh5fu(var3.group(1));
               return var4 == null ? -1 : var4;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public BotServerJoinController(BotSessionManager var1) {
      this.З = var1;
   }

   private static int method_413__int(BotClientWorld var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         if (var0.player.getInventory().getItem(var1).is(Items.COMPASS)) {
            return var1;
         }
      }

      return -1;
   }

   private void Г(BotServerJoinController.JoinSession var1, String var2) {
      if (this.К.remove(Л(var1.ПХ)) != null) {
         this.l(var1);
         ChatMessages.show("Бот " + var1.ПХ + ": автозаход остановлен — " + var2 + ".");
      }
   }

   private static BotServerJoinController.JoinFailure method_413__JjNxb2XyJa4h74AW_xh1C5UlPSPluIDa4_17is6j3(String var0) {
      if (var0 == null) {
         return BotServerJoinController.JoinFailure.NONE;
      } else {
         String var1 = Т(var0).replace(ЕШ0, ЕШу).strip();
         boolean var2 = var1.startsWith(ЕШI) || var1.startsWith(ЕШы);
         if (var2 && var1.contains(ЕШш)) {
            return BotServerJoinController.JoinFailure.BUSY;
         } else if (var2 && var1.contains(ЕШц)) {
            return BotServerJoinController.JoinFailure.FULL;
         } else {
            return var1.startsWith(ЕРЕ) && var1.contains(ЕРЗ) && var1.contains(ЕРН)
               ? BotServerJoinController.JoinFailure.COOLDOWN
               : BotServerJoinController.JoinFailure.NONE;
         }
      }
   }

   private static String Л(String var0) {
      return var0.toLowerCase(Locale.ROOT);
   }

   public void СК() {
      if (!this.К.isEmpty()) {
         long var1 = System.currentTimeMillis();

         for (BotServerJoinController.JoinSession var4 : List.copyOf(this.К.values())) {
            try {
               this.Г(var4, var1);
            } catch (RuntimeException var6) {
               this.Г(var4, var6.getMessage() == null ? "ошибка " + var6.getClass().getSimpleName() : var6.getMessage());
            }
         }
      }
   }

   private void Г(BotServerJoinController.JoinSession var1) {
      BotSession var2 = var1.а;
      var2.stopAutomation();
      BotClientWorld var3 = var2.world();
      if (var3 != null) {
         var3.suppressScreen = true;
         BotContainerPresentation.clearWorld(var3);
         if (var3.isReady()) {
            try {
               BotWorldContexts.run(var3, () -> {
                  var3.actions.execute(ЕРЩ, 0, 0, 0);
                  if (var3.player.containerMenu != var3.player.inventoryMenu) {
                     var3.actions.execute(ЕРа, 0, 0, 0);
                  }

                  var3.baritone.cancel();
               });
            } catch (RuntimeException var5) {
            }

            var1.field_417__JjNxb2XyJa4h74AW_ijl9hA29dqfDsD2V_1gb4jhf = var1.сД
               ? BotServerJoinController.JoinPhase.OPEN
               : BotServerJoinController.JoinPhase.HUB;
            var1.сШ = false;
            var1.Щ5 = System.currentTimeMillis() + 300L;
         }
      }
   }

   static BotServerJoinController.JoinChoice Г(AbstractContainerMenu var0, String var1, int var2, Container var3) {
      String var4 = Т(var1);
      if (var4.contains(ЕШ3)) {
         for (Slot var6 : var0.slots) {
            if (var6.container != var3 && var6.getItem().is(Items.CRAFTING_TABLE)) {
               return new BotServerJoinController.JoinChoice(var6.index, false);
            }
         }
      }

      for (Slot var11 : var0.slots) {
         if (var11.container != var3 && var11.hasItem()) {
            String var7 = Т(var11.getItem().getHoverName().getString());
            if (var7.contains(ЕШ衣)) {
               return new BotServerJoinController.JoinChoice(var11.index, false);
            }
         }
      }

      if (!var4.contains(ЕШХ)) {
         return null;
      } else {
         boolean var10 = ReallyWorldText.isGriefMenuPage(var1, var2);

         for (Slot var13 : var0.slots) {
            if (var13.container != var3 && var13.hasItem()) {
               if (!var10 && Т(var13.getItem().getHoverName().getString()).contains(ЕШ1)) {
                  return new BotServerJoinController.JoinChoice(var13.index, false);
               }

               Integer var8 = Г(var13.getItem());
               if (var10 && var8 != null && var8 == var2) {
                  return new BotServerJoinController.JoinChoice(var13.index, true);
               }
            }
         }

         return null;
      }
   }

   private void method_34(BotServerJoinController.JoinSession var1, BotClientWorld var2, long var3) {
      if (var2.player.containerMenu != var2.player.inventoryMenu) {
         var1.field_417__JjNxb2XyJa4h74AW_ijl9hA29dqfDsD2V_1gb4jhf = BotServerJoinController.JoinPhase.MENU;
         var1.фЦ = var2.player.containerMenu.containerId;
         var1.Щ2 = var3;
         var1.Щ5 = var3 + 300L;
      } else if (var3 >= var1.Щ5) {
         int var5 = method_413__int(var2);
         if (var5 < 0) {
            if (var1.Щ2 == 0L) {
               var1.Щ2 = var3;
            }

            if (var3 - var1.Щ2 >= 5000L) {
               this.Г(var1, var3, ЕШК);
            }
         } else {
            var2.suppressScreen = true;
            BotWorldContexts.run(var2, () -> {
               var2.actions.execute(ЕРс, var5 + 1, 0, 0);
               var2.gameMode.useItem(var2.player, InteractionHand.MAIN_HAND);
            });
            var1.field_417__JjNxb2XyJa4h74AW_ijl9hA29dqfDsD2V_1gb4jhf = BotServerJoinController.JoinPhase.MENU;
            var1.фЦ = -1;
            var1.Щ2 = var3;
            var1.Щ5 = var3 + 300L;
         }
      }
   }

   private static void Г(BotClientWorld var0, int var1) {
      BotWorldContexts.run(var0, () -> {
         AbstractContainerMenu var2 = var0.player.containerMenu;
         if (var2 != var0.player.inventoryMenu && var1 >= 0 && var1 < var2.slots.size()) {
            var0.gameMode.handleContainerInput(var2.containerId, var1, 0, ContainerInput.PICKUP, var0.player);
            if (!var2.getCarried().isEmpty()) {
               var0.gameMode.handleContainerInput(var2.containerId, var1, 0, ContainerInput.PICKUP, var0.player);
            }
         }
      });
   }

   private static Integer Г(ItemStack var0) {
      Matcher var1 = Ю.matcher(Т(var0.getHoverName().getString()));
      return var1.find() ? method_413__Integer_1ozh5fu(var1.group(1)) : null;
   }

   private static String Т(String var0) {
      String var1 = var0 == null ? "" : StringUtil.stripColor(var0);
      if (var1 == null) {
         var1 = var0 == null ? "" : var0;
      }

      return var1.toLowerCase(Locale.ROOT).replace('ё', 'е');
   }

   private void Г(BotServerJoinController.JoinSession var1, BotClientWorld var2, long var3, int var5) {
      if (var1.field_417__JjNxb2XyJa4h74AW_xh1C5UlPSPluIDa4_17is6j3 != BotServerJoinController.JoinFailure.NONE) {
         var1.field_417__JjNxb2XyJa4h74AW_xh1C5UlPSPluIDa4_17is6j3 = BotServerJoinController.JoinFailure.NONE;
         this.method_34(var1, var3);
      } else if (var5 == var1.фЯ) {
         this.method_34(var1);
      } else {
         if (var2.level != var1.о) {
            if (var5 > 0) {
               this.method_34(var1, var3);
               return;
            }

            var1.о = var2.level;
            var1.Щ6 = var3;
         }

         if (var3 - var1.Щ6 >= 20000L) {
            this.method_34(var1, var3);
         }
      }
   }

   private void l(BotServerJoinController.JoinSession var1) {
      BotClientWorld var2 = var1.а.world();
      if (var2 != null) {
         var2.suppressScreen = false;
         BotContainerPresentation.clearWorld(var2);
      }
   }

   private static Integer method_413__Integer_1ozh5fu(String var0) {
      try {
         return Integer.parseInt(var0);
      } catch (NumberFormatException var2) {
         return null;
      }
   }

   private void method_34(BotServerJoinController.JoinSession var1) {
      this.К.remove(Л(var1.ПХ));
      this.l(var1);
      ChatMessages.show("Бот " + var1.ПХ + ": автозаход на гриф " + var1.фЯ + " выполнен.");
   }

   private void Г(BotServerJoinController.JoinSession var1, BotClientWorld var2, long var3) {
      if (var3 >= var1.Щ5) {
         if (!var1.сШ) {
            try {
               this.З.Ф(var1.ПХ, ЕШч);
            } catch (RuntimeException var6) {
            }

            var1.сШ = true;
            var1.Щя = var3;
            var1.l = var2.level;
            var1.Щ5 = var3 + 300L;
         } else if (var3 >= var1.Щ5 && (var2.level != var1.l || var3 - var1.Щя >= 3000L)) {
            var1.field_417__JjNxb2XyJa4h74AW_ijl9hA29dqfDsD2V_1gb4jhf = BotServerJoinController.JoinPhase.OPEN;
            var1.Щ5 = var3 + 300L;
         }
      }
   }

   public void method_34(String var1, String var2) {
      BotServerJoinController.JoinSession var3 = this.К.get(Л(var1));
      if (var3 != null && var3.field_417__JjNxb2XyJa4h74AW_ijl9hA29dqfDsD2V_1gb4jhf == BotServerJoinController.JoinPhase.JOIN) {
         BotServerJoinController.JoinFailure var4 = method_413__JjNxb2XyJa4h74AW_xh1C5UlPSPluIDa4_17is6j3(var2);
         if (var4 != BotServerJoinController.JoinFailure.NONE) {
            var3.field_417__JjNxb2XyJa4h74AW_xh1C5UlPSPluIDa4_17is6j3 = var4;
            var3.Щэ = Math.max(var3.Щэ, System.currentTimeMillis() + 3000L);
         }
      }
   }

   public void СЪ() {
      for (BotServerJoinController.JoinSession var2 : List.copyOf(this.К.values())) {
         this.l(var2);
      }

      this.К.clear();
   }

   private void method_34(BotServerJoinController.JoinSession var1, long var2) {
      var1.field_417__JjNxb2XyJa4h74AW_ijl9hA29dqfDsD2V_1gb4jhf = BotServerJoinController.JoinPhase.OPEN;
      var1.сШ = false;
      var1.Щя = 0L;
      var1.Щ5 = var2 + 1000L;
      var1.фЦ = -1;
      var1.сР = false;
      var1.Щ2 = 0L;
      var1.Щ6 = 0L;
      var1.field_417__JjNxb2XyJa4h74AW_xh1C5UlPSPluIDa4_17is6j3 = BotServerJoinController.JoinFailure.NONE;
   }

   private void Г(BotServerJoinController.JoinSession var1, long var2) {
      BotSession var4 = this.З.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var1.ПХ);
      if (var4 != null && !var4.isClosed() && var4 == var1.а) {
         BotClientWorld var5 = var4.world();
         if (var5 != null && var5.isReady()) {
            if (BotWorldContexts.isVisible(var5)) {
               this.Г(var1, ЕШМ);
            } else {
               if (!var5.suppressScreen) {
                  var5.suppressScreen = true;
                  BotContainerPresentation.clearWorld(var5);
               }

               int var6 = method_34(var5);
               if (var2 >= var1.Щэ) {
                  switch (var1.field_417__JjNxb2XyJa4h74AW_ijl9hA29dqfDsD2V_1gb4jhf) {
                     case HUB:
                        this.Г(var1, var5, var2);
                        break;
                     case OPEN:
                        this.method_34(var1, var5, var2);
                        break;
                     case MENU:
                        this.l(var1, var5, var2);
                        break;
                     case JOIN:
                        this.Г(var1, var5, var2, var6);
                  }
               }
            }
         }
      } else {
         this.К.remove(Л(var1.ПХ));
         this.l(var1);
      }
   }

   public boolean й(String var1) {
      return this.К.containsKey(Л(var1));
   }

   private BotServerJoinController.JoinChoice Г(BotClientWorld var1, BotServerJoinController.JoinSession var2, AbstractContainerMenu var3, String var4) {
      return Г(var3, var4, var2.фЯ, var1.player.getInventory());
   }

   public void Г(BotSession var1, int var2, boolean var3) {
      if (var2 < 1 || var2 > 96) {
         throw new IllegalArgumentException(ЕШь);
      } else if (var1 != null && !var1.isClosed()) {
         this.СЪ();
         BotServerJoinController.JoinSession var4 = new BotServerJoinController.JoinSession(var1.nickname(), var1, var2, var3);
         this.К.put(Л(var1.nickname()), var4);
         this.Г(var4);
      } else {
         throw new IllegalStateException(ЕШи);
      }
   }

   public boolean ГI() {
      return !this.К.isEmpty();
   }

   static record JoinChoice(int slot, boolean join) {
   }

   private static enum JoinFailure {
      NONE,
      BUSY,
      FULL,
      COOLDOWN;
   }

   private static enum JoinPhase {
      HUB,
      OPEN,
      MENU,
      JOIN;
   }

   private static final class JoinSession {
      private final String ПХ;
      private final BotSession а;
      private final int фЯ;
      private final boolean сД;
      private BotServerJoinController.JoinPhase field_417__JjNxb2XyJa4h74AW_ijl9hA29dqfDsD2V_1gb4jhf = BotServerJoinController.JoinPhase.HUB;
      private BotServerJoinController.JoinFailure field_417__JjNxb2XyJa4h74AW_xh1C5UlPSPluIDa4_17is6j3 = BotServerJoinController.JoinFailure.NONE;
      private boolean сШ;
      private long Щя;
      private long Щ5;
      private long Щэ;
      private boolean сР;
      private int фЦ = -1;
      private long Щ2;
      private int ф4;
      private ClientLevel l;
      private ClientLevel о;
      private long Щ6;

      private JoinSession(String var1, BotSession var2, int var3, boolean var4) {
         this.ПХ = var1;
         this.а = var2;
         this.фЯ = var3;
         this.сД = var4;
      }
   }
}
