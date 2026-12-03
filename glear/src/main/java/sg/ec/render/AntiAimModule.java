package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class AntiAimModule extends Module {
   private final ModeSetting modeSetting;
   private final ModeSetting field_36;
   private final SliderSetting spinSpeedSetting;
   private final SliderSetting yawOffsetSetting;
   private final SliderSetting pitchSetting;
   private final SliderSetting headOffsetSetting;
   private final SliderSetting jitterRangeSetting;
   private final SliderSetting changeIntervalMillisSetting;
   private final BooleanSetting bodyOnlySetting;
   private float 必щ;
   private float 必7;
   private float 必l;
   private float 必о;
   private float 必Ъ;
   private long Н2;
   private long Н6;
   private static final String MODULE_NAME = new String("AntiAim");
   private static final String MODULE_DESCRIPTION = new String("Визуальные антиаимы как в HVH читах");
   private static final String а2н = new String("Режим");
   private static final String а2_ = new String("Spin");
   private static final String а20 = new String("Jitter");
   private static final String а2у = new String("Static");
   private static final String а2I = new String("Sideways");
   private static final String а2ы = new String("Backwards");
   private static final String а2ш = new String("Fake Down");
   private static final String а2ц = new String("Fake Up");
   private static final String а6Е = new String("Spin Pitch");
   private static final String а6З = new String("Random");
   private static final String а6Н = new String("Legit");
   private static final String а6Щ = new String("Питч");
   private static final String а6а = new String("Режима");
   private static final String а6с = new String("Down");
   private static final String а6х = new String("Up");
   private static final String а6必 = new String("Zero");
   private static final String а6П = new String("Custom");
   private static final String а6ф = new String("Jitter");
   private static final String а6л = new String("Скорость спина");
   private static final float а6Д = 40.0F;
   private static final float а6Ш = 100.0F;
   private static final String а6Р = new String("Yaw оффсет");
   private static final float а6з = 180.0F;
   private static final float а6р = -180.0F;
   private static final float а6Г = 180.0F;
   private static final String а6т = new String("Питч значение");
   private static final float а6А = 89.0F;
   private static final float а6г = -90.0F;
   private static final float а6Ж = 90.0F;
   private static final String а6Э = new String("Голова оффсет");
   private static final float а6Й = -180.0F;
   private static final float а6Ф = 180.0F;
   private static final String а6Ю = new String("Jitter диапазон");
   private static final float а6ъ = 45.0F;
   private static final float а6Л = 5.0F;
   private static final float а6O = 180.0F;
   private static final String а6Т = new String("Смена (мс)");
   private static final float а6Ч = 120.0F;
   private static final float а6в = 20.0F;
   private static final float а6ж = 500.0F;
   private static final float а6щ = 10.0F;
   private static final String а67 = new String("Только тело");
   private static final String а6l = new String("Spin");
   private static final String а6о = new String("Jitter");
   private static final String а6Ъ = new String("Static");
   private static final String а6й = new String("Sideways");
   private static final String а6Я = new String("Backwards");
   private static final String а6Ц = new String("Fake Down");
   private static final String а64 = new String("Fake Up");
   private static final String а6я = new String("Spin Pitch");
   private static final String а65 = new String("Random");
   private static final String а6э = new String("Legit");
   private static final float а62 = 0.45F;
   private static final float а66 = 89.0F;
   private static final float а68 = 0.5F;
   private static final float а6ю = 0.5F;
   private static final float а6м = 0.15F;
   private static final float а6ь = -89.0F;
   private static final float а6и = 89.0F;
   private static final float а6е = -90.0F;
   private static final float а6М = 90.0F;
   private static final float а6ч = 180.0F;
   private static final float а6п = 180.0F;
   private static final float а6Ы = 89.0F;
   private static final float а6诶 = 180.0F;
   private static final float а6Б = -89.0F;
   private static final float а6西 = 0.45F;
   private static final double а6К = 180.0;
   private static final float а6弟 = 89.0F;
   private static final float а6О = -180.0F;
   private static final float а6В = 180.0F;
   private static final float а6Ь = -89.0F;
   private static final float а6У = 89.0F;
   private static final float а6б = 30.0F;
   private static final float а6С = 89.0F;
   private static final float а6д = -89.0F;
   private static final float а6И = 35.0F;
   private static final float а69 = 0.35F;
   private static final double а6к = 420.0;
   private static final float а63 = 12.0F;
   private static final double а6衣 = 510.0;
   private static final float а6Х = 8.0F;
   private static final float а61 = -45.0F;
   private static final float а6н = 45.0F;
   private static final String а6_ = new String("Down");
   private static final String а60 = new String("Up");
   private static final String а6у = new String("Zero");
   private static final String а6I = new String("Custom");
   private static final String а6ы = new String("Jitter");
   private static final float а6ш = 89.0F;
   private static final float а6ц = -89.0F;
   private static final float а8Е = -89.0F;
   private static final float а8З = 89.0F;
   private static final String а8Н = new String("Jitter");
   private static final String а8Щ = new String("Random");
   private static final String а8а = new String("Jitter");
   private static final String а8с = new String("Jitter");
   private static final String а8х = new String("Random");
   private static final String а8必 = new String("Jitter");
   private static final String а8П = new String("Custom");
   private static final String а8ф = new String("Static");
   private static final String а8л = new String("Fake Down");
   private static final String а8Д = new String("Fake Up");
   private static final String а8Ш = new String("Static");
   private static final String а8Р = new String("Sideways");
   private static final String а8з = new String("Backwards");
   private static final String а8р = new String("Legit");
   private static final String а8Г = new String("Spin");
   private static final String а8т = new String("Spin Pitch");
   private static final String а8А = new String("Jitter");

   public AntiAimModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.modeSetting = new ModeSetting(
         а2н,
         new SettingOption(а2_),
         new SettingOption(а20),
         new SettingOption(а2у),
         new SettingOption(а2I),
         new SettingOption(а2ы),
         new SettingOption(а2ш),
         new SettingOption(а2ц),
         new SettingOption(а6Е),
         new SettingOption(а6З),
         new SettingOption(а6Н)
      );
      this.field_36 = new ModeSetting(
         а6Щ, new SettingOption(а6а), new SettingOption(а6с), new SettingOption(а6х), new SettingOption(а6必), new SettingOption(а6П), new SettingOption(а6ф)
      );
      this.spinSpeedSetting = new SliderSetting(а6л, 40.0F, 1.0F, 100.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.modeSetting.is(а8Г) || this.modeSetting.is(а8т) || this.modeSetting.is(а8А));
      this.yawOffsetSetting = new SliderSetting(а6Р, 180.0F, -180.0F, 180.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.modeSetting.is(а8Ш) || this.modeSetting.is(а8Р) || this.modeSetting.is(а8з) || this.modeSetting.is(а8р));
      this.pitchSetting = new SliderSetting(а6т, 89.0F, -90.0F, 90.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.field_36.is(а8П) || this.modeSetting.is(а8ф) || this.modeSetting.is(а8л) || this.modeSetting.is(а8Д));
      this.headOffsetSetting = new SliderSetting(а6Э, 0.0F, -180.0F, 180.0F).withStep(1.0F);
      this.jitterRangeSetting = new SliderSetting(а6Ю, 45.0F, 5.0F, 180.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.modeSetting.is(а8с) || this.modeSetting.is(а8х) || this.field_36.is(а8必));
      this.changeIntervalMillisSetting = new SliderSetting(а6Т, 120.0F, 20.0F, 500.0F)
         .withStep(10.0F)
         .visibleWhen(() -> this.modeSetting.is(а8Н) || this.modeSetting.is(а8Щ) || this.field_36.is(а8а));
      this.bodyOnlySetting = new BooleanSetting(а67, false);
      this.addSettings(
         new Setting[]{
            this.modeSetting,
            this.field_36,
            this.spinSpeedSetting,
            this.yawOffsetSetting,
            this.pitchSetting,
            this.headOffsetSetting,
            this.jitterRangeSetting,
            this.changeIntervalMillisSetting,
            this.bodyOnlySetting
         }
      );
   }

   private void г(LivingEntity var1, LivingEntityRenderState var2) {
      if (MC.player != null && var1 == MC.player) {
         float var3 = MC.player.getYRot();
         float var4 = MC.player.getXRot();
         long var5 = System.currentTimeMillis();
         float var7 = var3;
         float var8 = var4;
         String var9 = this.modeSetting.getSelectedOption().getName();
         switch (var9) {
            case "Spin":
               this.必щ = Mth.wrapDegrees(this.必щ + this.spinSpeedSetting.getValue() * 0.45F);
               var7 = this.必щ;
               var8 = this.method_35_33(89.0F);
               break;
            case "Jitter":
               if ((float)(var5 - this.Н2) >= this.changeIntervalMillisSetting.getValue()) {
                  float var16 = this.jitterRangeSetting.getValue();
                  this.必7 = ThreadLocalRandom.current().nextFloat(-var16, var16);
                  this.必l = ThreadLocalRandom.current().nextFloat(-var16 * 0.5F, var16 * 0.5F);
                  this.Н2 = var5;
               }

               this.必щ = Mth.wrapDegrees(this.必щ + this.spinSpeedSetting.getValue() * 0.15F);
               var7 = Mth.wrapDegrees(var3 + this.必щ + this.必7);
               var8 = this.method_35_33(Mth.clamp(this.必l, -89.0F, 89.0F));
               break;
            case "Static":
               var7 = Mth.wrapDegrees(var3 + this.yawOffsetSetting.getValue());
               var8 = this.method_35_33(this.pitchSetting.getValue());
               break;
            case "Sideways":
               float var15 = this.yawOffsetSetting.getValue() < 0.0F ? -90.0F : 90.0F;
               var7 = Mth.wrapDegrees(var3 + var15);
               var8 = this.method_35_33(0.0F);
               break;
            case "Backwards":
               var7 = Mth.wrapDegrees(var3 + 180.0F + this.yawOffsetSetting.getValue());
               var8 = this.method_35_33(0.0F);
               break;
            case "Fake Down":
               var7 = Mth.wrapDegrees(var3 + 180.0F);
               var8 = this.method_35_33(this.pitchSetting.getValue() >= 0.0F ? this.pitchSetting.getValue() : 89.0F);
               break;
            case "Fake Up":
               var7 = Mth.wrapDegrees(var3 + 180.0F);
               float var14 = this.pitchSetting.getValue() <= 0.0F ? this.pitchSetting.getValue() : -89.0F;
               var8 = this.method_35_33(var14);
               break;
            case "Spin Pitch":
               this.必щ = Mth.wrapDegrees(this.必щ + this.spinSpeedSetting.getValue() * 0.45F);
               var7 = this.必щ;
               float var13 = (float)Math.sin((double)var5 / 180.0) * 89.0F;
               var8 = this.method_35_33(var13);
               break;
            case "Random":
               if ((float)(var5 - this.Н2) >= this.changeIntervalMillisSetting.getValue()) {
                  this.必о = ThreadLocalRandom.current().nextFloat(-180.0F, 180.0F);
                  this.必Ъ = ThreadLocalRandom.current().nextFloat(-89.0F, 89.0F);
                  if (Math.abs(this.必Ъ) < 30.0F) {
                     this.必Ъ = ThreadLocalRandom.current().nextBoolean() ? 89.0F : -89.0F;
                  }

                  this.Н2 = var5;
               }

               var7 = Mth.wrapDegrees(var3 + this.必о);
               var8 = this.method_35_33(this.必Ъ);
               break;
            case "Legit":
               float var11 = this.yawOffsetSetting.getValue() == 0.0F ? 35.0F : this.yawOffsetSetting.getValue() * 0.35F;
               float var12 = (float)Math.sin((double)var5 / 420.0) * 12.0F;
               var7 = Mth.wrapDegrees(var3 + var11 + var12);
               var8 = this.method_35_33(Mth.clamp(var4 + (float)Math.sin((double)var5 / 510.0) * 8.0F, -45.0F, 45.0F));
         }

         var2.bodyRot = var7;
         if (this.bodyOnlySetting.getValue()) {
            var2.yRot = Mth.wrapDegrees(var3 - var7);
            var2.xRot = var4;
         } else {
            var2.yRot = this.headOffsetSetting.getValue();
            var2.xRot = var8;
         }
      }
   }

   public static void 西(LivingEntity var0, LivingEntityRenderState var1) {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         AntiAimModule var2 = DimasikClient.getInstance().getManagers().getModules().getAntiAim();
         if (var2 != null && var2.isEnabled()) {
            var2.г(var0, var1);
         }
      }
   }

   @Override
   public void onEnable() {
      this.必щ = MC.player != null ? MC.player.getYRot() : 0.0F;
      this.必7 = 0.0F;
      this.必l = 0.0F;
      this.必о = 0.0F;
      this.必Ъ = 0.0F;
      this.Н2 = 0L;
      this.Н6 = 0L;
   }

   private float method_35_33(float var1) {
      String var2 = this.field_36.getSelectedOption().getName();

      return switch (var2) {
         case "Down" -> 89.0F;
         case "Up" -> -89.0F;
         case "Zero" -> 0.0F;
         case "Custom" -> this.pitchSetting.getValue();
         case "Jitter" -> {
            long var4 = System.currentTimeMillis();
            if ((float)(var4 - this.Н6) >= this.changeIntervalMillisSetting.getValue()) {
               float var6 = this.jitterRangeSetting.getValue();
               this.必l = ThreadLocalRandom.current().nextFloat(-var6, var6);
               this.Н6 = var4;
            }

            yield Mth.clamp(this.必l, -89.0F, 89.0F);
         }
         default -> var1;
      };
   }
}
