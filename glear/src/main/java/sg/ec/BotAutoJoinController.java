package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.StringUtil;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.scores.Objective;
public final class BotAutoJoinController {
   private static final String Жс = "выбор сервера";
   private static final String Жх = null;
   private static final String Ж必 = null;
   private static final String ЩШ必 = new String("Нет подключённых ботов для автозахода");
   private static final int Гф = 0;
   private static final long 必Е = 0L;
   private static final long 必З = 0L;
   private static final long 必Н = 0L;
   private static final long 必Щ = 0L;
   private static final long 必а = 0L;
   private static final long 必с = 0L;
   private static final int Гл = 0;
   private final BotSessionManager с;
   private final Map<String, BotAutoJoinController.JoinSession> НЛ = new LinkedHashMap<>();
   private static final String ЩШП = new String(", ");
   private static final String ЩШф = new String("Автозаход не запущен");
   private static final String ЩШл = new String("Автозаход остановлен.");
   private static final long ЩШД = 3000L;
   private static final String ЩШШ = new String("ботом управляет игрок");
   private static final String ЩШР = new String("/hub");
   private static final long ЩШз = 300L;
   private static final long ЩШр = 3000L;
   private static final long ЩШГ = 300L;
   private static final long ЩШт = 300L;
   private static final String ЩША = new String("у бота нет компаса в хотбаре");
   private static final long ЩШг = 300L;
   private static final long ЩШЖ = 5000L;
   private static final String ЩШЭ = new String("меню захода не открылось");
   private static final long ЩШЙ = 300L;
   private static final long ЩШФ = 5000L;
   private static final String ЩШЮ = new String("не удалось прочитать название меню");
   private static final long ЩШъ = 5000L;
   private static final String ЩШЛ = new String("сервер не открыл следующее меню");
   private static final long ЩШO = 5000L;
   private static final long ЩШТ = 300L;
   private static final long ЩШЧ = 20000L;
   private static final String ЩШв = new String("выбор сервера");
   private static final String ЩШж = new String("гриф выживание (1.21.11)");
   private static final String ЩШщ = new String("выбор мира грифа");
   private static final long ЩШ7 = 300L;
   private static final long ЩШl = 1000L;
   private static final String ЩШо = new String("Укажи гриф или диапазон: 20 или 1-54");
   private static final String ЩШЪ = new String("-");
   private static final String ЩШй = new String("Грифы: 20 или 1-54");
   private static final String ЩШЯ = new String("Диапазон грифов: сначала меньшее число, потом большее");
   private static final String ЩШЦ = new String("Гриф должен быть числом от 1 до 88");
   private static final String ЩШ4 = new String("Гриф должен быть от 1 до 88");
   private static final String ЩШя = new String("\\n");
   private static final String ЩШ5 = new String(" ");
   private static final String ЩШэ = new String("не удалось подключиться к серверу newgrief-");
   private static final String ЩШ2 = new String("не удалось подключиться к серверу grief-");
   private static final String ЩШ6 = new String("большой поток игроков");
   private static final String ЩШ8 = new String("сервер переполнен");
   private static final String ЩШю = new String("reallyworld");
   private static final String ЩШм = new String("подождите несколько секунд");
   private static final String ЩШь = new String("подключением");
   private static final String ЩШи = new String("stop");
   private static final String ЩШе = new String("close");
   private static final String ЩШМ = new String("slot");
   private static final String ЩШч = new String("(?i)гриф\\s*#\\s*(\\d+)");
   private static final Pattern ш = Pattern.compile(ЩШч);

   private void ь(BotAutoJoinController.JoinSession var1, String var2) {
      if (this.НЛ.remove(ь诶(var1.аВ)) != null) {
         this.ъ(var1);
         ChatMessages.show("Бот " + var1.аВ + ": автозаход остановлен — " + var2 + ".");
      }
   }

   private void ь(BotAutoJoinController.JoinSession var1, BotClientWorld var2, long var3) {
      if (var3 >= var1.НТ) {
         if (!var1.Ще) {
            try {
               this.с.Ф(var1.аВ, ЩШР);
            } catch (RuntimeException var6) {
            }

            var1.Ще = true;
            var1.НO = var3;
            var1.Ф = var2.level;
            var1.НТ = var3 + 300L;
         } else if (var3 >= var1.НТ && (var2.level != var1.Ф || var3 - var1.НO >= 3000L)) {
            var1.field_417__zNYywyWgYTJXBJsr_qxM7cGV0s9xWVT9p_kui0ap = BotAutoJoinController.JoinPhase.OPEN;
            var1.НТ = var3 + 300L;
         }
      }
   }

   BotAutoJoinController(BotSessionManager var1) {
      this.с = var1;
   }

   private void ь(BotAutoJoinController.JoinSession var1) {
      BotSession var2 = var1.Н;
      var2.stopAutomation();
      BotClientWorld var3 = var2.world();
      if (var3 != null) {
         var3.suppressScreen = true;
         BotContainerPresentation.clearWorld(var3);
         if (var3.isReady()) {
            try {
               BotWorldContexts.run(var3, () -> {
                  var3.actions.execute(ЩШи, 0, 0, 0);
                  if (var3.player.containerMenu != var3.player.inventoryMenu) {
                     var3.actions.execute(ЩШе, 0, 0, 0);
                  }

                  var3.baritone.cancel();
               });
            } catch (RuntimeException var5) {
            }

            var1.field_417__zNYywyWgYTJXBJsr_qxM7cGV0s9xWVT9p_kui0ap = BotAutoJoinController.JoinPhase.HUB;
            var1.Ще = false;
            var1.НТ = System.currentTimeMillis() + 300L;
         }
      }
   }

   private void з(BotAutoJoinController.JoinSession var1, BotClientWorld var2, long var3) {
      if (var2.player.containerMenu != var2.player.inventoryMenu) {
         var1.field_417__zNYywyWgYTJXBJsr_qxM7cGV0s9xWVT9p_kui0ap = BotAutoJoinController.JoinPhase.MENU;
         var1.хТ = var2.player.containerMenu.containerId;
         var1.Нв = var3;
         var1.НТ = var3 + 300L;
      } else if (var3 >= var1.НТ) {
         int var5 = ъ(var2);
         if (var5 < 0) {
            this.ь(var1, var3, ЩША);
         } else {
            var2.suppressScreen = true;
            BotWorldContexts.run(var2, () -> {
               var2.actions.execute(ЩШМ, var5 + 1, 0, 0);
               var2.gameMode.useItem(var2.player, InteractionHand.MAIN_HAND);
            });
            var1.field_417__zNYywyWgYTJXBJsr_qxM7cGV0s9xWVT9p_kui0ap = BotAutoJoinController.JoinPhase.MENU;
            var1.хТ = -1;
            var1.Нв = var3;
            var1.НТ = var3 + 300L;
         }
      }
   }

   private BotAutoJoinController.JoinChoice ь(BotClientWorld var1, BotAutoJoinController.JoinSession var2, AbstractContainerMenu var3, String var4) {
      if (var4.contains(ЩШв)) {
         Slot var6 = ь(var1, var3, ЩШж);
         return var6 == null ? null : new BotAutoJoinController.JoinChoice(var6.index, false);
      } else if (var4.contains(ЩШщ)) {
         Slot var5 = ь(var1, var3, var2.хO);
         return var5 == null ? null : new BotAutoJoinController.JoinChoice(var5.index, true);
      } else {
         return null;
      }
   }

   private static String ь诶(String var0) {
      return var0.toLowerCase(Locale.ROOT);
   }

   private static Slot ь(BotClientWorld var0, AbstractContainerMenu var1, String var2) {
      for (Slot var4 : var1.slots) {
         if (var4.container != var0.player.getInventory() && var4.hasItem() && ь西(var4.getItem().getHoverName().getString()).contains(var2)) {
            return var4;
         }
      }

      return null;
   }

   private void ъ(BotAutoJoinController.JoinSession var1, BotClientWorld var2, long var3) {
      AbstractContainerMenu var5 = var2.player.containerMenu;
      if (var5 == var2.player.inventoryMenu) {
         if (var3 - var1.Нв >= 5000L) {
            this.ь(var1, var3, ЩШЭ);
         }
      } else {
         if (var5.containerId != var1.хТ) {
            var1.ЩМ = false;
            var1.хТ = var5.containerId;
            var1.Нв = var3;
            var1.НТ = var3 + 300L;
         }

         String var6 = ь西(var2.containerTitle);
         if (var6.isEmpty()) {
            if (var3 - var1.Нв >= 5000L) {
               this.ь(var1, var3, ЩШЮ);
            }
         } else if (var3 >= var1.НТ) {
            if (var1.ЩМ) {
               if (var3 - var1.Нв >= 5000L) {
                  this.ь(var1, var3, ЩШЛ);
               }
            } else {
               BotAutoJoinController.JoinChoice var7 = this.ь(var2, var1, var5, var6);
               if (var7 == null) {
                  if (var3 - var1.Нв >= 5000L) {
                     this.ь(var1, var3, "не нашёл гриф " + var1.хO + " в меню");
                  }
               } else {
                  var1.хЧ = 0;
                  var1.НТ = var3 + 300L;
                  if (var7.join()) {
                     var1.field_417__zNYywyWgYTJXBJsr_qxM7cGV0s9xWVT9p_kui0ap = BotAutoJoinController.JoinPhase.JOIN;
                     var1.Нж = var3;
                     var1.Ю = var2.level;
                     var1.field_417__zNYywyWgYTJXBJsr_C_6fgjnMJiI6VCo0YP_1u96hsr = BotAutoJoinController.JoinFailure.NONE;
                  }

                  var1.ЩМ = !var7.join();
                  var1.Нв = var3;
                  Т(var2, var7.slot());
               }
            }
         }
      }
   }

   private void з(BotAutoJoinController.JoinSession var1) {
      this.НЛ.remove(ь诶(var1.аВ));
      this.ъ(var1);
      ChatMessages.show("Бот " + var1.аВ + ": автозаход на гриф " + var1.хO + " выполнен.");
   }

   void ь(List<String> var1, int var2, int var3) {
      int var4 = var3 - var2 + 1;
      int var5 = 0;
      int var6 = 0;
      ArrayList var7 = new ArrayList();

      for (String var9 : var1) {
         BotSession var10 = this.с.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var9);
         if (var10 != null && !var10.isClosed()) {
            BotAutoJoinController.JoinSession var11 = this.НЛ.remove(ь诶(var9));
            if (var11 != null) {
               this.ъ(var11);
            }

            int var12 = var2 + Math.floorMod(var5++, var4);
            BotAutoJoinController.JoinSession var13 = new BotAutoJoinController.JoinSession(var10.nickname(), var10, var12);
            this.НЛ.put(ь诶(var9), var13);
            this.ь(var13);
            var6++;
            var7.add(var10.nickname() + " → " + var12);
         }
      }

      if (var6 == 0) {
         throw new IllegalStateException(ЩШ必);
      } else {
         if (var7.size() <= 8) {
            ChatMessages.show("Автозаход: " + String.join(ЩШП, var7) + ".");
         } else {
            ChatMessages.show("Автозаход: ботов " + var6 + ", грифы " + var2 + "–" + var3 + ".");
         }
      }
   }

   private static String ь西(String var0) {
      String var1 = var0 == null ? "" : StringUtil.stripColor(var0);
      if (var1 == null) {
         var1 = var0 == null ? "" : var0;
      }

      return var1.toLowerCase(Locale.ROOT).replace('ё', 'е');
   }

   String ьТ(String var1) {
      BotAutoJoinController.JoinSession var2 = this.НЛ.get(ь诶(var1));
      if (var2 == null) {
         return null;
      } else {
         return switch (var2.field_417__zNYywyWgYTJXBJsr_qxM7cGV0s9xWVT9p_kui0ap) {
            case HUB -> "автозаход: переход в хаб (гриф " + var2.хO + ")";
            case OPEN, MENU -> "автозаход: меню (гриф " + var2.хO + ")";
            case JOIN -> "автозаход: подключаюсь к грифу " + var2.хO;
         };
      }
   }

   private void ь(BotAutoJoinController.JoinSession var1, BotClientWorld var2, long var3, int var5) {
      if (var1.field_417__zNYywyWgYTJXBJsr_C_6fgjnMJiI6VCo0YP_1u96hsr != BotAutoJoinController.JoinFailure.NONE) {
         var1.field_417__zNYywyWgYTJXBJsr_C_6fgjnMJiI6VCo0YP_1u96hsr = BotAutoJoinController.JoinFailure.NONE;
         this.з(var1, var3);
      } else if (var5 == var1.хO) {
         this.з(var1);
      } else {
         if (var2.level != var1.Ю) {
            if (var5 > 0) {
               this.з(var1, var3);
               return;
            }

            var1.Ю = var2.level;
            var1.Нж = var3;
         }

         if (var3 - var1.Нж >= 20000L) {
            this.з(var1, var3);
         }
      }
   }

   private void ь(BotAutoJoinController.JoinSession var1, long var2) {
      BotSession var4 = this.с.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var1.аВ);
      if (var4 != null && !var4.isClosed() && var4 == var1.Н) {
         BotClientWorld var5 = var4.world();
         if (var5 != null && var5.isReady()) {
            if (BotWorldContexts.isVisible(var5)) {
               this.ь(var1, ЩШШ);
            } else {
               if (!var5.suppressScreen) {
                  var5.suppressScreen = true;
                  BotContainerPresentation.clearWorld(var5);
               }

               int var6 = Т(var5);
               if (var1.Щч) {
                  var1.Щч = false;
                  if (var6 == var1.хO) {
                     this.з(var1);
                     return;
                  }
               }

               if (var2 >= var1.НЧ) {
                  switch (var1.field_417__zNYywyWgYTJXBJsr_qxM7cGV0s9xWVT9p_kui0ap) {
                     case HUB:
                        this.ь(var1, var5, var2);
                        break;
                     case OPEN:
                        this.з(var1, var5, var2);
                        break;
                     case MENU:
                        this.ъ(var1, var5, var2);
                        break;
                     case JOIN:
                        this.ь(var1, var5, var2, var6);
                  }
               }
            }
         }
      } else {
         this.НЛ.remove(ь诶(var1.аВ));
         this.ъ(var1);
      }
   }

   private static BotAutoJoinController.JoinFailure method_44c__zNYywyWgYTJXBJsr_C_6fgjnMJiI6VCo0YP_1u96hsr(String var0) {
      if (var0 == null) {
         return BotAutoJoinController.JoinFailure.NONE;
      } else {
         String var1 = ь西(var0).replace(ЩШя, ЩШ5).strip();
         boolean var2 = var1.startsWith(ЩШэ) || var1.startsWith(ЩШ2);
         if (var2 && var1.contains(ЩШ6)) {
            return BotAutoJoinController.JoinFailure.BUSY;
         } else if (var2 && var1.contains(ЩШ8)) {
            return BotAutoJoinController.JoinFailure.FULL;
         } else {
            return var1.startsWith(ЩШю) && var1.contains(ЩШм) && var1.contains(ЩШь)
               ? BotAutoJoinController.JoinFailure.COOLDOWN
               : BotAutoJoinController.JoinFailure.NONE;
         }
      }
   }

   static int Т(BotClientWorld var0) {
      if (var0 != null && var0.level != null) {
         for (Objective var2 : var0.level.getScoreboard().getObjectives()) {
            Matcher var3 = ш.matcher(ь西(var2.getDisplayName().getString()));
            if (var3.find()) {
               Integer var4 = Т(var3.group(1));
               return var4 == null ? -1 : var4;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   private void ъ(BotAutoJoinController.JoinSession var1) {
      BotClientWorld var2 = var1.Н.world();
      if (var2 != null) {
         var2.suppressScreen = false;
         BotContainerPresentation.clearWorld(var2);
      }
   }

   static int[] method_44c__intArray1(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String[] var1 = var0.trim().split(ЩШЪ, -1);
         if (var1.length >= 1 && var1.length <= 2) {
            int var2 = Х(var1[0]);
            int var3 = var1.length == 2 ? Х(var1[1]) : var2;
            if (var2 > var3) {
               throw new IllegalArgumentException(ЩШЯ);
            } else {
               return new int[]{var2, var3};
            }
         } else {
            throw new IllegalArgumentException(ЩШй);
         }
      } else {
         throw new IllegalArgumentException(ЩШо);
      }
   }

   private static Integer ь(ItemStack var0, boolean var1) {
      if (!var1) {
         Matcher var6 = ш.matcher(ь西(var0.getHoverName().getString()));
         return var6.find() ? Т(var6.group(1)) : null;
      } else {
         ItemLore var2 = (ItemLore)var0.getComponents().get(DataComponents.LORE);
         if (var2 == null) {
            return null;
         } else {
            for (Component var4 : var2.lines()) {
               Matcher var5 = ш.matcher(ь西(var4.getString()));
               if (var5.find()) {
                  return Т(var5.group(1));
               }
            }

            return null;
         }
      }
   }

   boolean чл() {
      return !this.НЛ.isEmpty();
   }

   void ыЮ() {
      if (this.НЛ.isEmpty()) {
         throw new IllegalStateException(ЩШф);
      } else {
         this.ы衣();
         ChatMessages.show(ЩШл);
      }
   }

   void Я(String var1, String var2) {
      BotAutoJoinController.JoinSession var3 = this.НЛ.get(ь诶(var1));
      if (var3 != null && var3.field_417__zNYywyWgYTJXBJsr_qxM7cGV0s9xWVT9p_kui0ap == BotAutoJoinController.JoinPhase.JOIN) {
         BotAutoJoinController.JoinFailure var4 = method_44c__zNYywyWgYTJXBJsr_C_6fgjnMJiI6VCo0YP_1u96hsr(var2);
         if (var4 != BotAutoJoinController.JoinFailure.NONE) {
            var3.field_417__zNYywyWgYTJXBJsr_C_6fgjnMJiI6VCo0YP_1u96hsr = var4;
            var3.НЧ = Math.max(var3.НЧ, System.currentTimeMillis() + 3000L);
         }
      }
   }

   void ыП() {
      if (!this.НЛ.isEmpty()) {
         long var1 = System.currentTimeMillis();

         for (BotAutoJoinController.JoinSession var4 : List.copyOf(this.НЛ.values())) {
            try {
               this.ь(var4, var1);
            } catch (RuntimeException var6) {
               this.ь(var4, var6.getMessage() == null ? "ошибка " + var6.getClass().getSimpleName() : var6.getMessage());
            }
         }
      }
   }

   private static int Х(String var0) {
      int var1;
      try {
         var1 = Integer.parseInt(var0.trim());
      } catch (NumberFormatException var3) {
         throw new IllegalArgumentException(ЩШЦ);
      }

      if (var1 >= 1 && var1 <= 88) {
         return var1;
      } else {
         throw new IllegalArgumentException(ЩШ4);
      }
   }

   private static Slot ь(BotClientWorld var0, AbstractContainerMenu var1, int var2) {
      for (Slot var4 : var1.slots) {
         if (var4.container != var0.player.getInventory() && var4.hasItem()) {
            Integer var5 = ь(var4.getItem(), false);
            if (var5 != null && var5 == var2) {
               return var4;
            }
         }
      }

      for (Slot var7 : var1.slots) {
         if (var7.container != var0.player.getInventory() && var7.hasItem()) {
            Integer var8 = ь(var7.getItem(), true);
            if (var8 != null && var8 == var2) {
               return var7;
            }
         }
      }

      return null;
   }

   void ы衣() {
      for (BotAutoJoinController.JoinSession var2 : List.copyOf(this.НЛ.values())) {
         this.ъ(var2);
      }

      this.НЛ.clear();
   }

   private void ь(BotAutoJoinController.JoinSession var1, long var2, String var4) {
      if (++var1.хЧ >= 3) {
         this.ь(var1, var4);
      } else {
         this.з(var1, var2);
      }
   }

   private void з(BotAutoJoinController.JoinSession var1, long var2) {
      var1.field_417__zNYywyWgYTJXBJsr_qxM7cGV0s9xWVT9p_kui0ap = BotAutoJoinController.JoinPhase.OPEN;
      var1.Ще = false;
      var1.НO = 0L;
      var1.НТ = var2 + 1000L;
      var1.хТ = -1;
      var1.ЩМ = false;
      var1.Нв = 0L;
      var1.Нж = 0L;
      var1.field_417__zNYywyWgYTJXBJsr_C_6fgjnMJiI6VCo0YP_1u96hsr = BotAutoJoinController.JoinFailure.NONE;
   }

   private static void Т(BotClientWorld var0, int var1) {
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

   private static Integer Т(String var0) {
      try {
         return Integer.parseInt(var0);
      } catch (NumberFormatException var2) {
         return null;
      }
   }

   private static int ъ(BotClientWorld var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         if (var0.player.getInventory().getItem(var1).is(Items.COMPASS)) {
            return var1;
         }
      }

      return -1;
   }

   void ьс(String var1) {
      BotAutoJoinController.JoinSession var2 = this.НЛ.remove(ь诶(var1));
      if (var2 != null) {
         this.ъ(var2);
      }
   }

   boolean method_37_42a(String var1) {
      return this.НЛ.containsKey(ь诶(var1));
   }

   private static record JoinChoice(int slot, boolean join) {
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
      private final String аВ;
      private final BotSession Н;
      private final int хO;
      private BotAutoJoinController.JoinPhase field_417__zNYywyWgYTJXBJsr_qxM7cGV0s9xWVT9p_kui0ap = BotAutoJoinController.JoinPhase.HUB;
      private BotAutoJoinController.JoinFailure field_417__zNYywyWgYTJXBJsr_C_6fgjnMJiI6VCo0YP_1u96hsr = BotAutoJoinController.JoinFailure.NONE;
      private boolean Ще;
      private long НO;
      private long НТ;
      private long НЧ;
      private boolean ЩМ;
      private int хТ = -1;
      private long Нв;
      private int хЧ;
      private boolean Щч = true;
      private ClientLevel Ф;
      private ClientLevel Ю;
      private long Нж;

      private JoinSession(String var1, BotSession var2, int var3) {
         this.аВ = var1;
         this.Н = var2;
         this.хO = var3;
      }
   }
}
