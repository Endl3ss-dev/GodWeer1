package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
public final class BotHeadFarmController {
   private static final int Дю = 5;
   private static final int Дм = 0;
   private static final double аЖ = 0.0;
   private static final long сР = 0L;
   private static final long сз = 0L;
   private static final long ср = 0L;
   private static final long сГ = 0L;
   private static final long ст = 0L;
   private static final long сА = 0L;
   private static final long сг = 0L;
   private static final long сЖ = 0L;
   private static final int Дь = 0;
   private static final int Ди = 0;
   private static final double аЭ = 0.0;
   private static final double аЙ = 0.0;
   private final BotSessionManager а;
   private final Map<String, BotHeadFarmController.FarmSession> З4 = new LinkedHashMap<>();
   private final Set<BlockPos> field_5f = new HashSet<>();
   private final List<String> ЗЖ = new ArrayList<>();
   private final List<List<String>> ЗЭ = new ArrayList<>();
   private BotHeadFarmController.FarmPhase З = BotHeadFarmController.FarmPhase.IDLE;
   private long сЭ;
   private long сЙ;
   private Vec3 Е必;
   private Vec3 ЕП;
   private int Де;
   private int ДМ;
   private int Дч;
   private int Дп;
   private int ДЫ;
   private String ф8 = "";
   private static final String с6к = new String("ферма: TPA");
   private static final String с63 = new String("ферма: проверка телепорта");
   private static final String с6衣 = new String("ферма: ломаю головы");
   private static final String с6Х = new String("ферма: вне зоны");
   private static final String с61 = new String("Ферма голов остановлена: боты больше не участвуют.");
   private static final String с6н = new String("Сначала зайди на сервер своим игроком");
   private static final String с6_ = new String("Сначала верни управление своему игроку: .bot return");
   private static final String с60 = new String("Боты ещё не вошли в мир. Подожди загрузки и повтори");
   private static final String с6у = new String(", ");
   private static final String с6I = new String(" до двух пустых домов подряд");
   private static final String с6ы = new String("Ферма голов остановлена: нет подключения к серверу.");
   private static final String с6ш = new String("Ферма голов остановлена: ты управляешь ботом.");
   private static final String с6ц = new String("Ферма голов остановлена: боты отключены.");
   private static final double с8Е = 4.0;
   private static final String с8З = new String("tpyes *");
   private static final long с8Н = 3000L;
   private static final long с8Щ = 4000L;
   private static final long с8а = 2000L;
   private static final long с8с = 2000L;
   private static final double с8х = 256.0;
   private static final double с8必 = 256.0;
   private static final long с8П = 90000L;
   private static final long с8ф = 1000L;
   private static final String с8л = new String("stop");
   private static final String с8Д = new String("stop");
   private static final String с8Ш = new String("close");

   private void lъ(String var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var2.player != null && var2.getConnection() != null) {
         var2.player.connection.sendCommand(var1);
      }
   }

   boolean Кп(String var1) {
      return this.ЗЖ.stream().anyMatch(var1xx -> var1xx.equalsIgnoreCase(var1));
   }

   void Щ诶() {
      if (this._7()) {
         long var1 = System.currentTimeMillis();
         Minecraft var3 = Minecraft.getInstance();
         if (var3.player == null || var3.getConnection() == null) {
            this.l9(с6ы);
         } else if (BotWorldContexts.hasVisibleWorld()) {
            this.l9(с6ш);
         } else if (this.ЗЖ.stream().noneMatch(var1x -> {
            BotSession var2 = this.а.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var1x);
            return var2 != null && !var2.isClosed();
         })) {
            this.l9(с6ц);
         } else if (this.З == BotHeadFarmController.FarmPhase.BREAK) {
            this.е(var1);
         } else if (this.З == BotHeadFarmController.FarmPhase.NEXT_HOME) {
            if (var1 >= this.сЭ) {
               this.method_33(var1);
            }
         } else if (this.З == BotHeadFarmController.FarmPhase.WAIT_HOME) {
            Vec3 var4 = this.Б();
            boolean var5 = var4 != null && this.Е必 != null && var4.distanceToSqr(this.Е必) > 4.0;
            if (var5 || var1 >= this.сЭ) {
               this.Дч = 0;
               this.Дп = 0;
               this.д(var1);
            }
         } else if (var1 >= this.сЭ) {
            switch (this.З) {
               case ACCEPT:
                  this.lъ(с8З);
                  this.З = BotHeadFarmController.FarmPhase.VERIFY;
                  this.сЭ = var1 + 3000L;
                  break;
               case VERIFY:
                  this.ф(var1);
            }
         }
      }
   }

   private void ф(long var1) {
      List<String> var3 = this.КЬ();
      if (var3.isEmpty()) {
         this.衣(var1);
      } else {
         this.Дп++;
         if (this.Дп >= 4) {
            ChatMessages.show("Ферма: " + var3.size() + " бот(ов) не телепортировались, продолжаю без них.");
            this.衣(var1);
         } else {
            for (String var5 : var3) {
               BotSession var6 = this.а.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var5);
               if (var6 != null && !var6.isClosed()) {
                  this.а.Ф(var5, "/tpa " + this.ф8);
               }
            }

            this.З = BotHeadFarmController.FarmPhase.ACCEPT;
            this.сЭ = var1 + 2000L;
         }
      }
   }

   void l9(String var1) {
      boolean var2 = this._7();
      this.ЩД();
      if (var2) {
         ChatMessages.show(var1);
      }
   }

   void lЖ(String var1) {
      if (this._7()) {
         boolean var2 = this.ЗЖ.removeIf(var1xx -> var1xx.equalsIgnoreCase(var1));
         if (var2) {
            this.З4.entrySet().removeIf(var1xx -> {
               if (!var1xx.getKey().equalsIgnoreCase(var1)) {
                  return false;
               } else {
                  var1xx.getValue().method_31_38();
                  return true;
               }
            });
            if (this.ЗЖ.isEmpty()) {
               this.l9(с61);
            }
         }
      }
   }

   private void е(long var1) {
      boolean var3 = true;

      for (BotHeadFarmController.FarmSession var5 : this.З4.values()) {
         var5.щ(var1);
         var3 &= var5.Г(var1);
      }

      if (var3 || var1 - this.сЙ >= 90000L) {
         int var6 = this.З4.values().stream().mapToInt(var0 -> var0.ШБ).sum();
         this.Щ5();
         ChatMessages.show("Ферма: дом t" + this.Де + " — сломано голов: " + var6 + ".");
         if (var6 == 0) {
            this.ДЫ++;
         } else {
            this.ДЫ = 0;
         }

         if (this.ДМ > 0 && this.Де >= this.ДМ) {
            this.l9("Ферма голов завершена: домов " + this.ДМ + ".");
         } else if (this.ДМ == 0 && this.ДЫ >= 2) {
            this.l9("Ферма голов завершена: голов нет в " + this.ДЫ + " домах подряд.");
         } else {
            this.Де++;
            this.З = BotHeadFarmController.FarmPhase.NEXT_HOME;
            this.сЭ = var1 + 1000L;
         }
      }
   }

   private void ЩД() {
      for (String var2 : this.ЗЖ) {
         BotSession var3 = this.а.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var2);
         if (var3 != null && !var3.isClosed()) {
            BotClientWorld var4 = var3.world();
            if (var4 != null && var4.isReady()) {
               try {
                  BotWorldContexts.run(var4, () -> var4.actions.execute(с8л, 0, 0, 0));
               } catch (RuntimeException var6) {
               }
            }
         }
      }

      this.З = BotHeadFarmController.FarmPhase.IDLE;
      this.сЭ = 0L;
      this.сЙ = 0L;
      this.Е必 = null;
      this.ЕП = null;
      this.З4.clear();
      this.field_5f.clear();
      this.ЗЭ.clear();
      this.ЗЖ.clear();
      this.ф8 = "";
      this.Де = 0;
      this.ДМ = 0;
      this.Дч = 0;
      this.Дп = 0;
      this.ДЫ = 0;
   }

   BotHeadFarmController(BotSessionManager var1) {
      this.а = var1;
   }

   private void д(long var1) {
      if (this.Дч >= this.ЗЭ.size()) {
         this.method_30(var1);
      } else {
         this.Дп = 0;
         this.O(var1);
      }
   }

   private void 衣(long var1) {
      this.Дч++;
      if (this.Дч >= this.ЗЭ.size()) {
         this.method_30(var1);
      } else {
         this.Дп = 0;
         this.O(var1);
      }
   }

   private void method_33(long var1) {
      this.З = BotHeadFarmController.FarmPhase.WAIT_HOME;
      this.сЭ = var1 + 4000L;
      this.Е必 = this.Б();
      this.lъ("home t" + this.Де);
      ChatMessages.show("Ферма голов: /home t" + this.Де);
   }

   private void O(long var1) {
      for (String var5 : this.ЗЭ.get(this.Дч)) {
         if (this.Кп(var5)) {
            BotSession var6 = this.а.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var5);
            if (var6 != null && !var6.isClosed()) {
               try {
                  this.а.Ф(var5, "/tpa " + this.ф8);
               } catch (RuntimeException var7) {
                  ChatMessages.show("Ферма: " + var5 + " — " + var7.getMessage());
               }
            }
         }
      }

      this.З = BotHeadFarmController.FarmPhase.ACCEPT;
      this.сЭ = var1 + 2000L;
   }

   private void method_30(long var1) {
      this.З4.clear();
      this.field_5f.clear();
      Vec3 var3 = this.Б();
      ClientLevel var4 = Minecraft.getInstance().level;

      for (String var6 : this.ЗЖ) {
         LocalPlayer var7 = this.а.method_41a__LocalPlayer_w4tbgu(var6);
         if (var7 != null
            && var3 != null
            && var4 != null
            && var7.level().dimension().equals(var4.dimension())
            && !(var7.position().distanceToSqr(var3) > 256.0)) {
            this.З4.put(var6, new BotHeadFarmController.FarmSession(var6));
         }
      }

      if (this.З4.isEmpty()) {
         this.l9("Ферма голов остановлена: ни один бот не телепортировался к /home t" + this.Де + ".");
      } else {
         if (this.З4.size() < this.ЗЖ.size()) {
            ChatMessages.show("Ферма: " + (this.ЗЖ.size() - this.З4.size()) + " бот(ов) не рядом с тобой и пропущены.");
         }

         this.З = BotHeadFarmController.FarmPhase.BREAK;
         this.сЙ = var1;
         this.ЕП = var3 == null ? null : var3;
      }
   }

   void l(List<String> var1, int var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3.player != null && var3.getConnection() != null) {
         if (BotWorldContexts.hasVisibleWorld()) {
            throw new IllegalStateException(с6_);
         } else {
            ArrayList<String> var4 = new ArrayList<>();
            ArrayList var5 = new ArrayList();

            for (String var7 : var1) {
               BotSession var8 = this.а.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var7);
               if (var8 != null && !var8.isClosed()) {
                  boolean var9 = false;

                  for (String var11 : var4) {
                     var9 |= var11.equalsIgnoreCase(var7);
                  }

                  if (!var9) {
                     if (!var8.isInPlay()) {
                        var5.add(var8.nickname());
                     } else {
                        var4.add(var8.nickname());
                     }
                  }
               }
            }

            if (var4.isEmpty()) {
               throw new IllegalStateException(с60);
            } else {
               if (!var5.isEmpty()) {
                  ChatMessages.show("Ферма: ещё не в мире — " + String.join(с6у, var5) + ". Запускаю без них.");
               }

               this.ЩД();
               this.ф8 = var3.player.getGameProfile().name();
               this.ЗЖ.addAll(var4);
               int var12 = var4.size() == 1 ? 1 : 5;

               for (int var13 = 0; var13 < var4.size(); var13 += var12) {
                  this.ЗЭ.add(List.copyOf(var4.subList(var13, Math.min(var4.size(), var13 + var12))));
               }

               this.ДМ = Math.max(0, var2);
               this.Де = 1;
               this.Дч = 0;
               this.Дп = 0;
               this.ДЫ = 0;

               for (String var15 : var4) {
                  this.lк(var15);
               }

               ChatMessages.show("Ферма голов: ботов " + var4.size() + ", старт с /home t1" + (this.ДМ > 0 ? " по /home t" + this.ДМ : с6I) + ".");
               this.method_33(System.currentTimeMillis());
            }
         }
      } else {
         throw new IllegalStateException(с6н);
      }
   }

   private void lк(String var1) {
      BotSession var2 = this.а.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var1);
      if (var2 != null && !var2.isClosed()) {
         var2.stopAutomation();
         BotClientWorld var3 = var2.world();
         if (var3 != null) {
            var3.input.stop();
            if (var3.isReady()) {
               BotWorldContexts.run(var3, () -> {
                  var3.actions.execute(с8Д, 0, 0, 0);
                  if (var3.player.containerMenu != var3.player.inventoryMenu) {
                     var3.actions.execute(с8Ш, 0, 0, 0);
                  }

                  var3.baritone.cancel();
               });
            }
         }
      }
   }

   private void Щ5() {
      for (BotHeadFarmController.FarmSession var2 : this.З4.values()) {
         var2.method_31_38();
      }

      this.З4.clear();
      this.field_5f.clear();
   }

   void Щю() {
      this.ЩД();
   }

   boolean _7() {
      return this.З != BotHeadFarmController.FarmPhase.IDLE;
   }

   private Vec3 Б() {
      LocalPlayer var1 = Minecraft.getInstance().player;
      return var1 == null ? null : var1.position();
   }

   private static boolean Ц(BlockState var0) {
      return var0.is(Blocks.PLAYER_HEAD) || var0.is(Blocks.PLAYER_WALL_HEAD);
   }

   private List<String> КЬ() {
      Vec3 var1 = this.Б();
      ClientLevel var2 = Minecraft.getInstance().level;
      if (var1 != null && var2 != null) {
         ArrayList var3 = new ArrayList();

         for (String var5 : this.ЗЭ.get(this.Дч)) {
            if (this.Кп(var5)) {
               LocalPlayer var6 = this.а.method_41a__LocalPlayer_w4tbgu(var5);
               if (var6 == null || !var6.level().dimension().equals(var2.dimension()) || var6.position().distanceToSqr(var1) > 256.0) {
                  var3.add(var5);
               }
            }
         }

         return var3;
      } else {
         return this.ЗЭ.get(this.Дч);
      }
   }

   String Кй(String var1) {
      if (this._7() && this.Кп(var1)) {
         return switch (this.З) {
            case IDLE -> null;
            case WAIT_HOME, NEXT_HOME -> "ферма: /home t" + this.Де;
            case ACCEPT -> с6к;
            case VERIFY -> с63;
            case BREAK -> this.З4.keySet().stream().anyMatch(var1xx -> var1xx.equalsIgnoreCase(var1)) ? с6衣 : с6Х;
         };
      } else {
         return null;
      }
   }

   private static enum FarmPhase {
      IDLE,
      WAIT_HOME,
      ACCEPT,
      VERIFY,
      BREAK,
      NEXT_HOME;
   }

   private final class FarmSession {
      private final String фы;
      private final Set<BlockPos> ц;
      private BlockPos й;
      private long сЯ;
      private long сЦ;
      private long с4;
      private int ШБ;
      private static final long Щйф = 2500L;
      private static final double Щйл = 1024.0;
      private static final long ЩйД = 15000L;
      private static final long ЩйШ = 500L;
      private static final double ЩйР = Double.MAX_VALUE;
      private static final double Щйз = 16.0;
      private static final String Щйр = new String("stop");
      private static final String ЩйГ = new String("stop");
      private static final String Щйт = new String("stop");
      private static final String ЩйА = new String("break");

      private void г(BotClientWorld var1, boolean var2) {
         BlockPos var3 = this.й;
         if (var3 != null) {
            this.й = null;
            this.сЦ = 0L;
            BotHeadFarmController.this.field_5f.remove(var3);
            if (var2) {
               this.ШБ++;
            } else {
               this.ц.add(var3);
            }

            try {
               BotWorldContexts.run(var1, () -> var1.actions.execute(ЩйГ, 0, 0, 0));
            } catch (RuntimeException var5) {
            }
         }
      }

      private boolean Г(long var1) {
         return this.сЦ != 0L && var1 - this.сЦ >= 2500L;
      }

      private BlockPos г(BotClientWorld var1) {
         BlockPos var2 = var1.player.blockPosition();
         Vec3 var3 = var1.player.getEyePosition();
         BlockPos var4 = null;
         double var5 = Double.MAX_VALUE;

         for (BlockPos var8 : BlockPos.betweenClosed(var2.offset(-4, -4, -4), var2.offset(4, 4, 4))) {
            if (var1.level.hasChunkAt(var8) && !BotHeadFarmController.this.field_5f.contains(var8) && !this.ц.contains(var8)) {
               double var9 = Vec3.atCenterOf(var8).distanceToSqr(var3);
               if (!(var9 > 16.0)
                  && BotHeadFarmController.Ц(var1.level.getBlockState(var8))
                  && var1.player.isWithinBlockInteractionRange(var8, 0.0)
                  && var9 < var5) {
                  var5 = var9;
                  var4 = var8.immutable();
               }
            }
         }

         return var4;
      }

      private FarmSession(String var2) {
         Objects.requireNonNull(BotHeadFarmController.this);
         super();
         this.ц = new HashSet<>();
         this.фы = var2;
      }

      private void щ(long var1) {
         BotSession var3 = BotHeadFarmController.this.а.method_418__rpp1dTKyPPBFM5Qe_cvw0er(this.фы);
         if (var3 != null && !var3.isClosed()) {
            BotClientWorld var4 = var3.world();
            if (var4 == null) {
               this.р(var1);
            } else {
               LocalPlayer var5 = var4.player;
               if (var4.isReady() && !BotWorldContexts.isVisible(var4) && var5 != null && var4.level.hasChunkAt(var5.blockPosition())) {
                  Vec3 var6 = BotHeadFarmController.this.ЕП;
                  if (var6 != null && var5.position().distanceToSqr(var6) > 1024.0) {
                     if (this.й != null) {
                        this.г(var4, false);
                     }

                     this.р(var1);
                  } else {
                     if (this.й != null) {
                        if (!var4.level.hasChunkAt(this.й)) {
                           this.г(var4, false);
                        } else if (!BotHeadFarmController.Ц(var4.level.getBlockState(this.й))) {
                           this.г(var4, true);
                        } else if (!var5.isWithinBlockInteractionRange(this.й, 0.0)) {
                           this.г(var4, false);
                        } else {
                           if (var1 - this.сЯ < 15000L) {
                              this.сЦ = 0L;
                              return;
                           }

                           this.г(var4, false);
                        }
                     }

                     if (var1 >= this.с4) {
                        this.с4 = var1 + 500L;
                        BlockPos var7 = this.г(var4);
                        if (var7 == null) {
                           this.р(var1);
                        } else {
                           this.сЦ = 0L;

                           try {
                              BotWorldContexts.run(var4, () -> {
                                 var4.actions.execute(Щйт, 0, 0, 0);
                                 var4.actions.execute(ЩйА, var7.getX(), var7.getY(), var7.getZ());
                              });
                              this.й = var7;
                              this.сЯ = var1;
                              BotHeadFarmController.this.field_5f.add(var7);
                              var4.session.debug("FARM break " + var7);
                           } catch (RuntimeException var9) {
                              this.ц.add(var7);
                              BotHeadFarmController.this.field_5f.remove(var7);
                              var4.session.debug("FARM skip " + var7 + ": " + var9.getMessage());
                           }
                        }
                     }
                  }
               } else {
                  this.р(var1);
               }
            }
         } else {
            this.р(var1);
         }
      }

      private void method_31_38() {
         if (this.й != null) {
            BotHeadFarmController.this.field_5f.remove(this.й);
         }

         this.й = null;
         BotSession var1 = BotHeadFarmController.this.а.method_418__rpp1dTKyPPBFM5Qe_cvw0er(this.фы);
         if (var1 != null && !var1.isClosed()) {
            BotClientWorld var2 = var1.world();
            if (var2 != null && var2.isReady()) {
               try {
                  BotWorldContexts.run(var2, () -> var2.actions.execute(Щйр, 0, 0, 0));
               } catch (RuntimeException var4) {
               }
            }
         }
      }

      private void р(long var1) {
         if (this.сЦ == 0L) {
            this.сЦ = var1;
         }
      }
   }
}
