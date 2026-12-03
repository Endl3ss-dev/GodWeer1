package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.Mth;

public class ElytraBoosterModule extends Module {
   private static final long Щр = 190000000L;
   private static final float Пю = 0.0F;
   private static final int П1 = 0;
   private static final String аКД = new String("ReallyWorld");
   public final ModeSetting modeSetting;
   public final BooleanSetting displayCurrentRotationSetting;
   public final BooleanSetting Еу;
   public final SettingLabel Щ;
   public final SliderSetting axisXRange0To5Setting;
   public final SliderSetting axisXRange5To10Setting;
   public final SliderSetting axisXRange10To15Setting;
   public final SliderSetting axisXRange15To20Setting;
   public final SliderSetting axisXRange20To25Setting;
   public final SliderSetting axisXRange25To30Setting;
   public final SliderSetting axisXRange30To35Setting;
   public final SliderSetting axisXRange35To40Setting;
   public final SliderSetting axisXRange40To45Setting;
   public final SettingLabel field_430__SettingLabel_1wbuqtv;
   public final SliderSetting axisYRange0To5Setting;
   public final SliderSetting axisYRange5To10Setting;
   public final SliderSetting axisYRange10To15Setting;
   public final SliderSetting axisYRange15To20Setting;
   public final SliderSetting axisYRange20To25Setting;
   public final SliderSetting axisYRange25To30Setting;
   public final SliderSetting axisYRange30To35Setting;
   public final SliderSetting axisYRange35To40Setting;
   public final SliderSetting axisYRange40To45Setting;
   private final ElytraBoosterModule.NotificationHistory field_417__ElytraBoosterModule_w2gIVneaxkXESB4c_hosavy;
   private final ElytraBoosterModule.NotificationHistory Н;
   private final ElytraBoostPredictor field_417__cZxXlsxxIbcygoWc_qx33iv;
   private final ElytraFlightController field_417__EUp5FZSZxzlmClIG_hhfvao;
   private final EventListener<PacketSendObservedEvent> packetSendObservedEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PlayerSyncEvent> playerSyncEventListener;
   private final EventListener<PlayerSyncEvent.Post> postListener;
   private final EventListener<GlidingVelocityEvent> glidingVelocityEventListener;
   RateLimitedRotationStrategy rateLimitedRotationStrategy;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private final EventListener<FireworkBoostEvent> fireworkBoostEventListener;
   private static final String MODULE_NAME = new String("ElytraBooster");
   private static final float аКШ = -59.0F;
   private static final String MODULE_DESCRIPTION = new String("Усиливает ускорение от фейерверков при полёте на элитрах");
   private static final String аКр = new String("Мод");
   private static final String аКГ = new String("ReallyWorld");
   private static final String аКт = new String("GroundedGrim");
   private static final String аКА = new String("BravoHvH");
   private static final String аКг = new String("Custom");
   private static final String аКЖ = new String("Рисовать текущий Yaw или Pitch");
   private static final String аКЭ = new String("Антитаргет");
   private static final String аКЙ = new String("Бустер по X");
   private static final String аКФ = new String("0-5 По X");
   private static final String аКТ = new String("5-10 По X");
   private static final float аКЮ = 1.5F;
   private static final float аКъ = 1.5F;
   private static final float аКЛ = 2.5F;
   private static final float аКO = 0.01F;
   private static final String аК7 = new String("10-15 По X");
   private static final float аКЧ = 1.5F;
   private static final float аКв = 1.5F;
   private static final float аКж = 2.5F;
   private static final float аКщ = 0.01F;
   private static final String аКЯ = new String("15-20 По X");
   private static final float аКl = 1.5F;
   private static final float аКо = 1.5F;
   private static final float аКЪ = 2.5F;
   private static final float аКй = 0.01F;
   private static final String аКэ = new String("20-25 По X");
   private static final float аКЦ = 1.5F;
   private static final float аК4 = 1.5F;
   private static final float аКя = 2.5F;
   private static final float аК5 = 0.01F;
   private static final String аКм = new String("25-30 По X");
   private static final float аК2 = 1.5F;
   private static final float аК6 = 1.5F;
   private static final float аК8 = 2.5F;
   private static final float аКю = 0.01F;
   private static final String аКч = new String("30-35 По X");
   private static final float аКь = 1.5F;
   private static final float аКи = 1.5F;
   private static final float аКе = 2.5F;
   private static final float аКМ = 0.01F;
   private static final String аК西 = new String("35-40 По X");
   private static final float аКп = 1.5F;
   private static final float аКЫ = 1.5F;
   private static final float аК诶 = 2.5F;
   private static final float аКБ = 0.01F;
   private static final String аКЬ = new String("40-45 По X");
   private static final float аКК = 1.5F;
   private static final float аК弟 = 1.5F;
   private static final float аКО = 2.5F;
   private static final float аКВ = 0.01F;
   private static final String аКИ = new String("Бустер по Y");
   private static final float аКУ = 1.5F;
   private static final float аКб = 1.5F;
   private static final float аКС = 2.5F;
   private static final float аКд = 0.01F;
   private static final String аК9 = new String("0-5 По Y");
   private static final String аК1 = new String("5-10 По Y");
   private static final float аКк = 1.5F;
   private static final float аК3 = 1.5F;
   private static final float аК衣 = 2.5F;
   private static final float аКХ = 0.01F;
   private static final String аКI = new String("10-15 По Y");
   private static final float аКн = 1.5F;
   private static final float аК_ = 1.5F;
   private static final float аК0 = 2.5F;
   private static final float аКу = 0.01F;
   private static final String а弟З = new String("15-20 По Y");
   private static final float аКы = 1.5F;
   private static final float аКш = 1.5F;
   private static final float аКц = 2.5F;
   private static final float а弟Е = 0.01F;
   private static final String а弟х = new String("20-25 По Y");
   private static final float а弟Н = 1.5F;
   private static final float а弟Щ = 1.5F;
   private static final float а弟а = 2.5F;
   private static final float а弟с = 0.01F;
   private static final String а弟Д = new String("25-30 По Y");
   private static final float а弟必 = 1.5F;
   private static final float а弟П = 1.5F;
   private static final float а弟ф = 2.5F;
   private static final float а弟л = 0.01F;
   private static final String а弟Г = new String("30-35 По Y");
   private static final float а弟Ш = 1.5F;
   private static final float а弟Р = 1.5F;
   private static final float а弟з = 2.5F;
   private static final float а弟р = 0.01F;
   private static final String а弟Э = new String("35-40 По Y");
   private static final float а弟т = 1.5F;
   private static final float а弟А = 1.5F;
   private static final float а弟г = 2.5F;
   private static final float а弟Ж = 0.01F;
   private static final String а弟Л = new String("40-45 По Y");
   private static final float а弟Й = 1.5F;
   private static final float а弟Ф = 1.5F;
   private static final float а弟Ю = 2.5F;
   private static final float а弟ъ = 0.01F;
   private static final String а弟ж = new String("Тестовый");
   private static final float а弟O = 1.5F;
   private static final float а弟Т = 1.5F;
   private static final float а弟Ч = 2.5F;
   private static final float а弟в = 0.01F;
   private static final String а弟щ = new String("ReallyWorld");
   private static final String а弟7 = new String("ReallyWorld 1.16.5");
   private static final String а弟l = new String("ReallyWorld");
   private static final String а弟о = new String("ReallyWorld 1.21.11");
   private static final String а弟Ъ = new String("ReallyWorld");
   private static final String а弟й = new String("Yaw: ");
   private static final String а弟Ц = new String("Pitch: ");
   private static final float а弟Я = 40.0F;
   private static final String а弟ь = new String("°");
   private static final float а弟4 = 70.0F;
   private static final float а弟я = 20.0F;
   private static final float а弟5 = 1.05F;
   private static final double а弟э = 3.0;
   private static final float а弟2 = 6.0F;
   private static final double а弟6 = Math.PI;
   private static final float а弟8 = 0.28F;
   private static final float а弟ю = 6.0F;
   private static final float а弟м = 6.0F;
   private static final String а弟е = new String("GroundedGrim");
   private static final float а弟и = 20.0F;
   private static final String а弟М = new String("ReallyWorld");
   private static final String а弟К = new String("BravoHvH");
   private static final float а弟ч = 1.5F;
   private static final float а弟п = 1.5F;
   private static final float а弟Ы = 45.0F;
   private static final float а弟诶 = 90.0F;
   private static final float а弟Б = 45.0F;
   private static final float а弟西 = 90.0F;
   private static final String аОЭ = new String("Custom");
   private static final float а弟弟 = 5.0F;
   private static final float а弟О = 5.0F;
   private static final float а弟В = 10.0F;
   private static final float а弟Ь = 10.0F;
   private static final float а弟У = 15.0F;
   private static final float а弟б = 15.0F;
   private static final float а弟С = 20.0F;
   private static final float а弟д = 20.0F;
   private static final float а弟И = 25.0F;
   private static final float а弟9 = 25.0F;
   private static final float а弟к = 30.0F;
   private static final float а弟3 = 30.0F;
   private static final float а弟衣 = 35.0F;
   private static final float а弟Х = 35.0F;
   private static final float а弟1 = 40.0F;
   private static final float а弟н = 40.0F;
   private static final float а弟_ = 45.0F;
   private static final float а弟0 = 45.0F;
   private static final float а弟у = 2.05F;
   private static final float а弟I = 2.05F;
   private static final float а弟ы = 2.01F;
   private static final float а弟ш = 1.87F;
   private static final float а弟ц = 1.77F;
   private static final float аОЕ = 1.73F;
   private static final float аОЗ = 1.68F;
   private static final float аОН = 1.67F;
   private static final float аОЩ = 1.64F;
   private static final float аОа = 5.0F;
   private static final float аОс = 1.65F;
   private static final float аОх = 10.0F;
   private static final float аО必 = 1.7F;
   private static final float аОП = 15.0F;
   private static final float аОф = 1.71F;
   private static final float аОл = 20.0F;
   private static final float аОД = 1.74F;
   private static final float аОШ = 25.0F;
   private static final float аОР = 1.79F;
   private static final float аОз = 30.0F;
   private static final float аОр = 1.91F;
   private static final float аОГ = 35.0F;
   private static final float аОт = 2.01F;
   private static final float аОА = 40.0F;
   private static final float аОг = 2.02F;
   private static final float аОЖ = 2.02F;
   private static final String аО诶 = new String("GroundedGrim");
   private static final float аОЙ = 5.0F;
   private static final float аОФ = 5.0F;
   private static final float аОЮ = 10.0F;
   private static final float аОъ = 10.0F;
   private static final float аОЛ = 15.0F;
   private static final float аОO = 15.0F;
   private static final float аОТ = 20.0F;
   private static final float аОЧ = 20.0F;
   private static final float аОв = 25.0F;
   private static final float аОж = 25.0F;
   private static final float аОщ = 30.0F;
   private static final float аО7 = 30.0F;
   private static final float аОl = 35.0F;
   private static final float аОо = 35.0F;
   private static final float аОЪ = 40.0F;
   private static final float аОй = 40.0F;
   private static final float аОЯ = 45.0F;
   private static final float аОЦ = 45.0F;
   private static final float аО4 = 5.0F;
   private static final float аОя = 10.0F;
   private static final float аО5 = 15.0F;
   private static final float аОэ = 20.0F;
   private static final float аО2 = 25.0F;
   private static final float аО6 = 30.0F;
   private static final float аО8 = 35.0F;
   private static final float аОю = 40.0F;
   private static final float аОм = 1.5F;
   private static final float аОь = 1.5F;
   private static final float аОи = 1.5F;
   private static final float аОе = 180.0F;
   private static final float аОМ = 90.0F;
   private static final float аОч = 180.0F;
   private static final float аОп = -90.0F;
   private static final float аОЫ = 180.0F;
   private static final String аОБ = new String("ReallyWorld");
   private static final String аО西 = new String("ReallyWorld");
   private static final String аОК = new String("GroundedGrim");
   private static final String аО弟 = new String("ReallyWorld");
   private static final String аОО = new String("GroundedGrim");
   private static final String аОВ = new String("GroundedGrim");
   private static final String аОЬ = new String("Custom");
   private static final String аОУ = new String("Custom");
   private static final String аОб = new String("Custom");
   private static final String аОС = new String("Custom");
   private static final String аОд = new String("Custom");
   private static final String аОИ = new String("Custom");
   private static final String аО9 = new String("Custom");
   private static final String аОк = new String("Custom");
   private static final String аО3 = new String("Custom");
   private static final String аО衣 = new String("Custom");
   private static final String аОХ = new String("Custom");
   private static final String аО1 = new String("Custom");
   private static final String аОн = new String("Custom");
   private static final String аО_ = new String("Custom");
   private static final String аО0 = new String("Custom");
   private static final String аОу = new String("Custom");
   private static final String аОI = new String("Custom");
   private static final String аОы = new String("Custom");
   private static final String аОш = new String("Custom");
   private static final String аОц = new String("Custom");
   private static final String аВЕ = new String("ReallyWorld");
   private static final float Пм = -((float)Math.toDegrees(Math.atan(1.0 / Math.sqrt(2.0))));
   private static final double аВЗ = 2.0;

   @Override
   public void loadSettings(JsonObject var1) {
      JsonObject var2 = SettingOptionMigration.migrate(var1, this.modeSetting.getName(), а弟ж, а弟щ);
      var2 = SettingOptionMigration.migrate(var2, this.modeSetting.getName(), а弟7, а弟l);
      var2 = SettingOptionMigration.migrate(var2, this.modeSetting.getName(), а弟о, а弟Ъ);
      super.loadSettings(var2);
   }

   @Override
   public void onDisable() {
      this.field_417__cZxXlsxxIbcygoWc_qx33iv.ьЙ();
      this.field_417__EUp5FZSZxzlmClIG_hhfvao.бЬ();
   }

   public void Ц(FireworkBoostEvent var1) {
      if (MC.player != null) {
         if (this.modeSetting.is(а弟е)) {
            this.field_417__EUp5FZSZxzlmClIG_hhfvao.И(var1);
         } else if (this.modeSetting.is(а弟М)) {
            if (var1.getEntity() == MC.player && !MC.player.isInWater()) {
               this.field_417__cZxXlsxxIbcygoWc_qx33iv.и(var1, MC.player);
            }
         } else {
            float var2 = Mth.wrapDegrees(MC.player.getYRot());
            float var3 = MC.player.getXRot();
            float var4 = this.ЮС(var2);
            float var5 = Math.abs(var4);
            float var6 = 1.5F;
            float var7 = 1.5F;
            if (var5 > 45.0F) {
               var5 = 90.0F - var5;
            }

            float var8 = this.ЮС(var3);
            float var9 = Math.abs(var8);
            if (var9 > 45.0F) {
               var9 = 90.0F - var9;
            }

            if (this.modeSetting.is(а弟К)) {
               if (var5 <= 5.0F && var9 <= 5.0F) {
                  var6 = 1.64F;
               } else if (var5 <= 10.0F && var9 <= 10.0F) {
                  var6 = 1.67F;
               } else if (var5 <= 15.0F && var9 <= 15.0F) {
                  var6 = 1.68F;
               } else if (var5 <= 20.0F && var9 <= 20.0F) {
                  var6 = 1.73F;
               } else if (var5 <= 25.0F && var9 <= 25.0F) {
                  var6 = 1.77F;
               } else if (var5 <= 30.0F && var9 <= 30.0F) {
                  var6 = 1.87F;
               } else if (var5 <= 35.0F && var9 <= 35.0F) {
                  var6 = 2.01F;
               } else if (var5 <= 40.0F && var9 <= 40.0F) {
                  var6 = 2.05F;
               } else if (var5 <= 45.0F || var9 <= 45.0F) {
                  var6 = 2.05F;
               }

               if (var9 <= 5.0F) {
                  var7 = 1.65F;
               } else if (var9 <= 10.0F) {
                  var7 = 1.7F;
               } else if (var9 <= 15.0F) {
                  var7 = 1.71F;
               } else if (var9 <= 20.0F) {
                  var7 = 1.74F;
               } else if (var9 <= 25.0F) {
                  var7 = 1.79F;
               } else if (var9 <= 30.0F) {
                  var7 = 1.91F;
               } else if (var9 <= 35.0F) {
                  var7 = 2.01F;
               } else if (var9 <= 40.0F) {
                  var7 = 2.02F;
               } else {
                  var7 = 2.02F;
               }
            }

            if (this.modeSetting.is(аОЭ)) {
               if (var5 <= 5.0F && var9 <= 5.0F) {
                  var6 = this.axisXRange0To5Setting.getValue();
               } else if (var5 <= 10.0F && var9 <= 10.0F) {
                  var6 = this.axisXRange5To10Setting.getValue();
               } else if (var5 <= 15.0F && var9 <= 15.0F) {
                  var6 = this.axisXRange10To15Setting.getValue();
               } else if (var5 <= 20.0F && var9 <= 20.0F) {
                  var6 = this.axisXRange15To20Setting.getValue();
               } else if (var5 <= 25.0F && var9 <= 25.0F) {
                  var6 = this.axisXRange20To25Setting.getValue();
               } else if (var5 <= 30.0F && var9 <= 30.0F) {
                  var6 = this.axisXRange25To30Setting.getValue();
               } else if (var5 <= 35.0F && var9 <= 35.0F) {
                  var6 = this.axisXRange30To35Setting.getValue();
               } else if (var5 <= 40.0F && var9 <= 40.0F) {
                  var6 = this.axisXRange35To40Setting.getValue();
               } else if (var5 <= 45.0F || var9 <= 45.0F) {
                  var6 = this.axisXRange40To45Setting.getValue();
               }

               if (var9 <= 5.0F) {
                  var7 = this.axisYRange0To5Setting.getValue();
               } else if (var9 <= 10.0F) {
                  var7 = this.axisYRange5To10Setting.getValue();
               } else if (var9 <= 15.0F) {
                  var7 = this.axisYRange10To15Setting.getValue();
               } else if (var9 <= 20.0F) {
                  var7 = this.axisYRange15To20Setting.getValue();
               } else if (var9 <= 25.0F) {
                  var7 = this.axisYRange20To25Setting.getValue();
               } else if (var9 <= 30.0F) {
                  var7 = this.axisYRange25To30Setting.getValue();
               } else if (var9 <= 35.0F) {
                  var7 = this.axisYRange30To35Setting.getValue();
               } else if (var9 <= 40.0F) {
                  var7 = this.axisYRange35To40Setting.getValue();
               } else {
                  var7 = this.axisYRange40To45Setting.getValue();
               }

               if (var7 > var6) {
                  var6 = var7;
               }
            }

            var1.setBoostX(var6);
            var1.setBoostY(var7);
            var1.setBoostZ(var6);
         }
      }
   }

   private float ЮС(float var1) {
      float var2 = var1 % 180.0F;
      if (var2 > 90.0F) {
         var2 -= 180.0F;
      } else if (var2 < -90.0F) {
         var2 += 180.0F;
      }

      return var2;
   }

   public float Ц8() {
      FireworkBoostEvent var1 = new FireworkBoostEvent(1.5F, 1.5F, 1.5F);
      this.Ц(var1);
      return var1.getBoostX();
   }

   public void х(HudRenderEvent var1) {
      if (this.displayCurrentRotationSetting.getValue() && MC.player != null && MC.level != null) {
         int var2 = (int)this.ЮС(MC.player.getYRot());
         int var3 = (int)this.ЮС(MC.player.getXRot());
         this.field_417__ElytraBoosterModule_w2gIVneaxkXESB4c_hosavy.Ц6(var2);
         this.Н.Ц6(var3);
         float var4 = (float)MC.getWindow().getScreenWidth() / 2.0F;
         float var5 = (float)MC.getWindow().getScreenHeight() / 2.0F;
         GuiDrawing.beginBatch(SdfFonts.medium());
         this.з(а弟й, this.field_417__ElytraBoosterModule_w2gIVneaxkXESB4c_hosavy, var4, var5 + 40.0F);
         this.з(а弟Ц, this.Н, var4, var5 + 70.0F);
         GuiDrawing.endBatch(SdfFonts.medium());
      }
   }

   private boolean вз() {
      return this.Еу.getValue() && this.modeSetting.is(аКД) && MC.player != null && MC.level != null && MC.player.isFallFlying();
   }

   private void з(String var1, ElytraBoosterModule.NotificationHistory var2, float var3, float var4) {
      String var5 = var2.УМ();
      String var6 = var1 + var5 + "°";
      float var7 = var3 - GuiRenderContext.getTextWidth(SdfFonts.medium(), var6, 20.0F, 1.05F) / 2.0F;
      int var8 = ColorUtils.opaqueRgb(235, 235, 235);
      int var9 = ThemeEditor.Я(ThemeColorRole.MAIN);
      GuiDrawing.drawText(SdfFonts.medium(), var1, var7, var4, 20, var8);
      float var10 = var7 + this.п(var1);
      long var11 = System.nanoTime();

      for (int var13 = 0; var13 < var2.ЕХ.size(); var13++) {
         ElytraBoosterModule.StatusMessage var14 = var2.ЕХ.get(var13);
         float var15 = var10 + this.п(var5.substring(0, var13));
         float var16 = var14.Х(var11);
         float var17 = 1.0F - (float)Math.pow((double)(1.0F - var16), 3.0);
         if (var16 < 1.0F) {
            GuiDrawing.drawText(SdfFonts.medium(), var14.ъи, var15, var4 + var17 * 6.0F, 20, ColorUtils.withOpacity(var8, 1.0F - var17));
            float var18 = (float)Math.sin((double)var16 * Math.PI);
            int var19 = ColorUtils.lerpRgba(var8, var9, var18 * 0.28F);
            GuiDrawing.drawText(SdfFonts.medium(), var14.ъе, var15, var4 - 6.0F + var17 * 6.0F, 20, ColorUtils.withOpacity(var19, var17));
         } else {
            GuiDrawing.drawText(SdfFonts.medium(), var14.ъе, var15, var4, 20, var8);
         }
      }

      float var20 = var10 + this.п(var5);
      GuiDrawing.drawText(SdfFonts.medium(), а弟ь, var20, var4, 20, var8);
   }

   public ElytraBoosterModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.modeSetting = new ModeSetting(аКр, new SettingOption(аКГ), new SettingOption(аКт), new SettingOption(аКА), new SettingOption(аКг));
      this.displayCurrentRotationSetting = new BooleanSetting(аКЖ, false);
      this.Еу = new BooleanSetting(аКЭ, false).visibleWhen(() -> this.modeSetting.is(аВЕ));
      this.Щ = new SettingLabel(аКЙ, () -> this.modeSetting.is(аОц));
      this.axisXRange0To5Setting = new SliderSetting(аКФ, 1.5F, 1.5F, 2.5F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(аОш));
      this.axisXRange5To10Setting = new SliderSetting(аКТ, 1.5F, 1.5F, 2.5F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(аОы));
      this.axisXRange10To15Setting = new SliderSetting(аК7, 1.5F, 1.5F, 2.5F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(аОI));
      this.axisXRange15To20Setting = new SliderSetting(аКЯ, 1.5F, 1.5F, 2.5F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(аОу));
      this.axisXRange20To25Setting = new SliderSetting(аКэ, 1.5F, 1.5F, 2.5F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(аО0));
      this.axisXRange25To30Setting = new SliderSetting(аКм, 1.5F, 1.5F, 2.5F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(аО_));
      this.axisXRange30To35Setting = new SliderSetting(аКч, 1.5F, 1.5F, 2.5F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(аОн));
      this.axisXRange35To40Setting = new SliderSetting(аК西, 1.5F, 1.5F, 2.5F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(аО1));
      this.axisXRange40To45Setting = new SliderSetting(аКЬ, 1.5F, 1.5F, 2.5F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(аОХ));
      this.field_430__SettingLabel_1wbuqtv = new SettingLabel(аКИ, () -> this.modeSetting.is(аО衣));
      this.axisYRange0To5Setting = new SliderSetting(аК9, 1.5F, 1.5F, 2.5F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(аО3));
      this.axisYRange5To10Setting = new SliderSetting(аК1, 1.5F, 1.5F, 2.5F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(аОк));
      this.axisYRange10To15Setting = new SliderSetting(аКI, 1.5F, 1.5F, 2.5F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(аО9));
      this.axisYRange15To20Setting = new SliderSetting(а弟З, 1.5F, 1.5F, 2.5F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(аОИ));
      this.axisYRange20To25Setting = new SliderSetting(а弟х, 1.5F, 1.5F, 2.5F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(аОд));
      this.axisYRange25To30Setting = new SliderSetting(а弟Д, 1.5F, 1.5F, 2.5F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(аОС));
      this.axisYRange30To35Setting = new SliderSetting(а弟Г, 1.5F, 1.5F, 2.5F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(аОб));
      this.axisYRange35To40Setting = new SliderSetting(а弟Э, 1.5F, 1.5F, 2.5F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(аОУ));
      this.axisYRange40To45Setting = new SliderSetting(а弟Л, 1.5F, 1.5F, 2.5F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(аОЬ));
      this.field_417__ElytraBoosterModule_w2gIVneaxkXESB4c_hosavy = new ElytraBoosterModule.NotificationHistory();
      this.Н = new ElytraBoosterModule.NotificationHistory();
      this.field_417__cZxXlsxxIbcygoWc_qx33iv = new ElytraBoostPredictor();
      this.field_417__EUp5FZSZxzlmClIG_hhfvao = new ElytraFlightController();
      this.packetSendObservedEventListener = var1 -> {
         if (this.modeSetting.is(аОВ)) {
            this.field_417__EUp5FZSZxzlmClIG_hhfvao.И(var1.packet());
         }
      };
      this.packetReceiveEventListener = var1 -> {
         if (this.modeSetting.is(аОО)) {
            this.field_417__EUp5FZSZxzlmClIG_hhfvao.ь(var1.getPacket());
         }
      };
      this.playerTickEventListener = var1 -> {
         if (this.modeSetting.is(аОК)) {
            this.field_417__EUp5FZSZxzlmClIG_hhfvao.бХ();
         } else {
            this.field_417__EUp5FZSZxzlmClIG_hhfvao.бЬ();
         }

         this.Ьк();
         if (this.modeSetting.is(аО弟) && MC.player != null && MC.level != null && MC.player.isFallFlying()) {
            this.field_417__cZxXlsxxIbcygoWc_qx33iv.Ж(MC.player);
         } else {
            this.field_417__cZxXlsxxIbcygoWc_qx33iv.ьЙ();
         }
      };
      this.playerSyncEventListener = var1 -> {
         if (this.вз()) {
            this.Ьк();
            var1.setYaw(MC.player.getYRot());
            var1.setPitch(MC.player.getXRot());
         }
      };
      this.postListener = var1 -> {
         if (this.modeSetting.is(аО西) && MC.player != null) {
            this.field_417__cZxXlsxxIbcygoWc_qx33iv.и(MC.player, var1);
         }
      };
      this.glidingVelocityEventListener = var1 -> {
         if (this.modeSetting.is(аО诶)) {
            this.field_417__EUp5FZSZxzlmClIG_hhfvao.И(var1);
         }

         if (this.modeSetting.is(аОБ) && MC.player != null) {
            this.field_417__cZxXlsxxIbcygoWc_qx33iv.и(var1, MC.player);
         }
      };
      this.rateLimitedRotationStrategy = new RateLimitedRotationStrategy();
      this.hudRenderEventListener = this::х;
      this.fireworkBoostEventListener = this::Ц;
      this.addSettings(
         new Setting[]{
            this.modeSetting,
            this.Еу,
            this.Щ,
            this.axisXRange0To5Setting,
            this.axisXRange5To10Setting,
            this.axisXRange10To15Setting,
            this.axisXRange15To20Setting,
            this.axisXRange20To25Setting,
            this.axisXRange25To30Setting,
            this.axisXRange30To35Setting,
            this.axisXRange35To40Setting,
            this.axisXRange40To45Setting,
            this.field_430__SettingLabel_1wbuqtv,
            this.axisYRange0To5Setting,
            this.axisYRange5To10Setting,
            this.axisYRange10To15Setting,
            this.axisYRange15To20Setting,
            this.axisYRange20To25Setting,
            this.axisYRange25To30Setting,
            this.axisYRange30To35Setting,
            this.axisYRange35To40Setting,
            this.axisYRange40To45Setting,
            this.displayCurrentRotationSetting
         }
      );
   }

   private void Ьк() {
      if (this.вз()) {
         this.rateLimitedRotationStrategy.setAngles(MC.player.getYRot(), -59.0F);
         DimasikClient.getInstance().getManagers().getRotationRequests().request(this.rateLimitedRotationStrategy, 0, 100);
      }
   }

   private float п(String var1) {
      return SdfFonts.medium().getRenderer().getWidth(var1, 20.0F, 0.0F);
   }

   @Override
   public void onEnable() {
      this.field_417__cZxXlsxxIbcygoWc_qx33iv.ьЙ();
      this.field_417__EUp5FZSZxzlmClIG_hhfvao.бЬ();
   }

   private static final class NotificationHistory {
      private final List<ElytraBoosterModule.StatusMessage> ЕХ = new ArrayList<>();
      private String ПТ = "";
      private Integer Н;

      private void ЦЕ(String var1) {
         this.ЕХ.clear();

         for (int var2 = 0; var2 < var1.length(); var2++) {
            this.ЕХ.add(new ElytraBoosterModule.StatusMessage(var1.charAt(var2)));
         }
      }

      private void ЦЛ(String var1) {
         if (var1.length() != this.ЕХ.size()) {
            this.ПТ = var1;
            this.ЦЕ(var1);
         } else {
            long var2 = System.nanoTime();

            for (int var4 = 0; var4 < var1.length(); var4++) {
               this.ЕХ.get(var4).р(var1.charAt(var4), var2);
            }

            this.ПТ = var1;
         }
      }

      private boolean иа() {
         long var1 = System.nanoTime();

         for (ElytraBoosterModule.StatusMessage var4 : this.ЕХ) {
            if (var4.Х(var1) < 1.0F) {
               return true;
            }
         }

         return false;
      }

      private void Ц6(int var1) {
         String var2 = Integer.toString(var1);
         if (this.ПТ.isEmpty()) {
            this.ПТ = var2;
            this.ЦЕ(var2);
         } else {
            this.Н = this.ПТ.equals(var2) ? null : var1;
            if (!this.иа() && this.Н != null) {
               String var3 = Integer.toString(this.Н);
               this.Н = null;
               this.ЦЛ(var3);
            }
         }
      }

      private String УМ() {
         return this.ПТ;
      }
   }

   private static final class StatusMessage {
      private String ъи;
      private String ъе;
      private long 必ю;
      private static final float хЛю = 1.9E8F;

      private StatusMessage(char var1) {
         this.ъи = Character.toString(var1);
         this.ъе = this.ъи;
         this.必ю = 0L;
      }

      private void р(char var1, long var2) {
         String var4 = Character.toString(var1);
         if (!this.ъе.equals(var4)) {
            this.ъи = this.ъе;
            this.ъе = var4;
            this.必ю = var2;
         }
      }

      private float Х(long var1) {
         if (this.必ю == 0L) {
            return 1.0F;
         } else {
            float var3 = (float)(var1 - this.必ю) / 1.9E8F;
            return Math.max(0.0F, Math.min(1.0F, var3));
         }
      }
   }
}
