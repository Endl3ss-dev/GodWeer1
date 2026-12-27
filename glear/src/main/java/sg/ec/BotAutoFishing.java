package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.Items;
import sg.mx.FishingHookAccessor;
public final class BotAutoFishing {
   private final BotAutoFishing.AutoMessage field_417__H0557502aBtVBcS3_kqIUvz6tK0UeoMHI_1g6620a = new BotAutoFishing.AutoMessage();
   private final FishingCycle fishingCycle = new FishingCycle();
   private boolean сп;
   private boolean сЫ;
   private InteractionHand л;
   private long ЩС;
   private BotAutoFishing.FishingMode field_417__H0557502aBtVBcS3_D7Z4johsM4Z53BKe_ld3aa2 = BotAutoFishing.FishingMode.DEFAULT;
   private final ReallyWorldAutoFishing field_417__fx7LD9j34eWqMnDV_1jjw26x = new ReallyWorldAutoFishing();
   private static final String МЛ = new String("default");
   private static final String МO = new String("{nick}");
   private static final String МТ = new String("Авторыбалка ждёт удочку в панели или второй руке.");
   private static final long МЧ = 200L;
   private static final long Мв = 1500L;
   private static final String Мж = new String("slot");

   void П(double var1, String var3, long var4) {
      this.field_417__H0557502aBtVBcS3_kqIUvz6tK0UeoMHI_1g6620a.к(var1, var3, var4);
   }

   void зФ(String var1) {
      BotAutoFishing.FishingMode var2 = BotAutoFishing.FishingMode.С(var1);
      this.field_417__fx7LD9j34eWqMnDV_1jjw26x.еЬ();
      this.field_417__H0557502aBtVBcS3_D7Z4johsM4Z53BKe_ld3aa2 = var2;
      this.сп = true;
      this.fishingCycle.reset();
      this.л = null;
      this.ЩС = 0L;
      this.сЫ = false;
   }

   void П(BotClientWorld var1, long var2) {
      if (var1.isReady() && !BotWorldContexts.isVisible(var1)) {
         String var4 = this.field_417__H0557502aBtVBcS3_kqIUvz6tK0UeoMHI_1g6620a.method_35(var2);
         if (var4 != null) {
            BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().Ф(var1.session.nickname(), var4.replace(МO, var1.session.nickname()));
         }

         if (this.сп) {
            BotWorldContexts.run(var1, () -> {
               if (this.field_417__H0557502aBtVBcS3_D7Z4johsM4Z53BKe_ld3aa2 == BotAutoFishing.FishingMode.REALLYWORLD) {
                  this.field_417__fx7LD9j34eWqMnDV_1jjw26x.р(var1, var2);
               } else {
                  this.诶(var1, var2);
               }
            });
         }
      } else {
         this.fishingCycle.reset();
         this.field_417__fx7LD9j34eWqMnDV_1jjw26x.ж(var2);
      }
   }

   void вМ() {
      this.зФ(МЛ);
   }

   void вч() {
      this.field_417__H0557502aBtVBcS3_kqIUvz6tK0UeoMHI_1g6620a.ЬЙ();
      this.вР();
   }

   void вф() {
      this.field_417__H0557502aBtVBcS3_kqIUvz6tK0UeoMHI_1g6620a.ЬЙ();
   }

   private void 诶(BotClientWorld var1, long var2) {
      LocalPlayer var4 = var1.player;
      if (var4.containerMenu != var4.inventoryMenu) {
         this.fishingCycle.reset();
      } else {
         InteractionHand var5 = П(var1);
         if (var5 == null) {
            this.fishingCycle.reset();
            this.л = null;
            if (!this.сЫ) {
               var1.session.message(МТ);
            }

            this.сЫ = true;
         } else {
            this.сЫ = false;
            if (var5 != this.л) {
               this.fishingCycle.reset();
               this.л = var5;
               this.ЩС = var2 + 200L;
            }

            FishingHook var6 = var4.fishing;
            if (var6 != null && (var6.isRemoved() || var6.getPlayerOwner() != var4)) {
               var6 = null;
            }

            boolean var7 = var6 != null && ((FishingHookAccessor)var6).dimasik$isBiting();
            FishingCycle.Action var8 = this.fishingCycle.update(var2, var6, var7, true);
            if (var8 != FishingCycle.Action.NONE || var6 == null && var2 >= this.ЩС) {
               var1.gameMode.useItem(var4, var5);
               this.ЩС = var2 + 1500L;
            }
         }
      }
   }

   void вР() {
      this.сп = false;
      this.fishingCycle.reset();
      this.л = null;
      this.ЩС = 0L;
      this.field_417__fx7LD9j34eWqMnDV_1jjw26x.еЬ();
   }

   static InteractionHand П(BotClientWorld var0) {
      LocalPlayer var1 = var0.player;
      InteractionHand var2 = var1.getMainHandItem().is(Items.FISHING_ROD)
         ? InteractionHand.MAIN_HAND
         : (var1.getOffhandItem().is(Items.FISHING_ROD) ? InteractionHand.OFF_HAND : null);
      if (var2 == null) {
         for (int var3 = 0; var3 < 9; var3++) {
            if (var1.getInventory().getItem(var3).is(Items.FISHING_ROD)) {
               var0.actions.execute(Мж, var3 + 1, 0, 0);
               var2 = InteractionHand.MAIN_HAND;
               break;
            }
         }
      }

      return var2;
   }

   static final class AutoMessage {
      private String Да;
      private long хЫ;
      private long х诶;
      private static final double 诶I = 86400.0;
      private static final String 诶ы = new String("Интервал сообщений: от 1 до 86400 секунд");
      private static final String 诶ш = new String("\n");
      private static final String 诶ц = new String("\r");
      private static final String БЕ = new String("/");
      private static final String БЗ = new String("Укажи сообщение или /команду от 1 до 256 символов в одной строке");
      private static final double БН = 1000.0;

      String method_35(long var1) {
         if (this.Да != null && var1 >= this.х诶) {
            this.х诶 = var1 + this.хЫ;
            return this.Да;
         } else {
            return null;
         }
      }

      void ЬЙ() {
         this.Да = null;
         this.х诶 = 0L;
      }

      void к(double var1, String var3, long var4) {
         if (Double.isFinite(var1) && !(var1 < 1.0) && !(var1 > 86400.0)) {
            if (var3 != null && !var3.isBlank() && var3.length() <= 256 && !var3.contains(诶ш) && !var3.contains(诶ц) && !var3.equals(БЕ)) {
               this.хЫ = Math.round(var1 * 1000.0);
               this.Да = var3;
               this.х诶 = var4 + this.хЫ;
            } else {
               throw new IllegalArgumentException(БЗ);
            }
         } else {
            throw new IllegalArgumentException(诶ы);
         }
      }
   }

   static enum FishingMode {
      DEFAULT,
      REALLYWORLD;

      static BotAutoFishing.FishingMode С(String var0) {
         String var1 = var0.toLowerCase(Locale.ROOT);

         return switch (var1) {
            case "default" -> DEFAULT;
            case "reallyworld" -> REALLYWORLD;
            default -> throw new IllegalArgumentException("Режим рыбалки: default или reallyworld");
         };
      }
   }
}
