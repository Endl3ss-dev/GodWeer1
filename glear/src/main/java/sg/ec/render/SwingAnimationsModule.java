package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.math.Axis;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;

public class SwingAnimationsModule extends Module {
   public ModeSetting swingsSetting;
   private SliderSetting angleSetting;
   private SliderSetting itemSizeSetting;
   private SliderSetting tiltStrengthSetting;
   private final SliderSetting swingSmoothnessSetting;
   private BooleanSetting changeSwingSpeedSetting;
   private BooleanSetting cubicAccelerationSetting;
   private SliderSetting speedSetting;
   public BooleanSetting onlyWithAuraSetting;
   public BooleanSetting onlyOnAttackSetting;
   public BooleanSetting attackWithLeftHandSetting;
   public ModeSetting useAnimationSetting;
   private final EventListener<HandSwingEvent> handSwingEventListener;
   private final EventListener<HandSwingDurationEvent> handSwingDurationEventListener;
   private final EventListener<EatBobbingEvent> eatBobbingEventListener;
   private static final String MODULE_NAME = new String("SwingAnimations");
   private static final String MODULE_DESCRIPTION = new String("Анимирует вашу руку");
   private static final String ЩхЩ = new String("Свинги");
   private static final String Щха = new String("Обычный");
   private static final String Щхс = new String("Мод 1");
   private static final String Щхх = new String("Мод 2");
   private static final String Щх必 = new String("Мод 3");
   private static final String ЩхП = new String("Мод 4");
   private static final String Щхф = new String("Мод 5");
   private static final String Щхл = new String("Мод 6");
   private static final String ЩхД = new String("Мод 7");
   private static final String ЩхШ = new String("Мод 8");
   private static final String ЩхР = new String("Мод 9");
   private static final String Щхз = new String("Мод 10");
   private static final String Щхр = new String("Мод 11");
   private static final String ЩхГ = new String("Мод 12");
   private static final String Щхт = new String("Мод 13");
   private static final String ЩхА = new String("Мод 14");
   private static final String Щхг = new String("HMI");
   private static final String ЩхЖ = new String("Угол");
   private static final float ЩхЭ = 100.0F;
   private static final float ЩхЙ = 10.0F;
   private static final float ЩхФ = 180.0F;
   private static final String ЩхЮ = new String("Размер предмета");
   private static final float Щхъ = 0.2F;
   private static final float ЩхЛ = 0.05F;
   private static final String ЩхO = new String("Сила наклона");
   private static final float ЩхТ = 5.0F;
   private static final float ЩхЧ = 10.0F;
   private static final String Щхв = new String("Плавность взмаха");
   private static final float Щхж = 4.0F;
   private static final String Щхщ = new String("Менять скорость свинга");
   private static final String Щх7 = new String("Кубическое ускорение");
   private static final String Щхl = new String("Скорость");
   private static final float Щхо = 7.0F;
   private static final float ЩхЪ = 10.0F;
   private static final String Щхй = new String("Только с аурой");
   private static final String ЩхЯ = new String("Только при ударе");
   private static final String ЩхЦ = new String("Бить левой рукой");
   private static final String Щх4 = new String("Анимация использования");
   private static final String Щхя = new String("Обычная");
   private static final String Щх5 = new String("Укороченная");
   private static final String Щхэ = new String("Полная отмена");
   private static final String Щх2 = new String("Обычная");
   private static final String Щх6 = new String("Укороченная");
   private static final String Щх8 = new String("Полная отмена");
   private static final float Щхю = 0.02F;
   private static final String Щхм = new String("HMI");
   private static final double Щхь = Math.PI;
   private static final String Щхи = new String("Мод 13");
   private static final String Щхе = new String("Мод 14");
   private static final String ЩхМ = new String("Мод 1");
   private static final String Щхч = new String("Мод 2");
   private static final String Щхп = new String("Мод 3");
   private static final String ЩхЫ = new String("Мод 4");
   private static final String Щх诶 = new String("Мод 5");
   private static final String ЩхБ = new String("Мод 12");
   private static final String Щх西 = new String("Мод 6");
   private static final String ЩхК = new String("Мод 7");
   private static final String Щх弟 = new String("Мод 8");
   private static final String ЩхО = new String("Мод 9");
   private static final String ЩхВ = new String("Мод 10");
   private static final String ЩхЬ = new String("Мод 11");
   private static final float ЩхУ = 10.0F;
   private static final float Щхб = 5.0F;
   private static final double ЩхС = 0.1;
   private static final float Щхд = 360.0F;
   private static final double ЩхИ = -0.1;
   private static final float Щх9 = 45.0F;
   private static final float Щхк = (float) Math.PI;
   private static final float Щх3 = 4.0F;
   private static final float Щх衣 = -20.0F;
   private static final float ЩхХ = (float) Math.PI;
   private static final float Щх1 = -20.0F;
   private static final float Щхн = (float) Math.PI;
   private static final float Щх_ = 10.0F;
   private static final float Щх0 = (float) Math.PI;
   private static final float Щху = 10.0F;
   private static final double ЩхI = 0.15;
   private static final double Щхы = -0.3F;
   private static final float Щхш = -90.0F;
   private static final float Щхц = 90.0F;
   private static final float Щ必Е = 60.0F;
   private static final float Щ必З = -60.0F;
   private static final float Щ必Н = 10.0F;
   private static final float Щ必Щ = (float) Math.PI;
   private static final double Щ必а = 0.15;
   private static final double Щ必с = -0.3F;
   private static final float Щ必х = -70.0F;
   private static final float Щ必必 = 70.0F;
   private static final float Щ必П = 10.0F;
   private static final float Щ必ф = -10.0F;
   private static final float Щ必л = 10.0F;
   private static final float Щ必Д = (float) Math.PI;
   private static final double Щ必Ш = 0.15;
   private static final double Щ必Р = -0.3F;
   private static final float Щ必з = -70.0F;
   private static final float Щ必р = 70.0F;
   private static final float Щ必Г = 10.0F;
   private static final float Щ必т = -10.0F;
   private static final float Щ必А = -70.0F;
   private static final float Щ必г = 10.0F;
   private static final float Щ必Ж = (float) Math.PI;
   private static final float Щ必Э = -1.0F;
   private static final float Щ必Й = (float) Math.PI;
   private static final float Щ必Ф = 0.56F;
   private static final float Щ必Ю = 0.72F;
   private static final float Щ必ъ = 0.72F;
   private static final float Щ必Л = 0.56F;
   private static final float Щ必O = -0.52F;
   private static final float Щ必Т = 24.0F;
   private static final float Щ必Ч = -0.72F;
   private static final float Щ必в = 90.0F;
   private static final float Щ必ж = -30.0F;
   private static final float Щ必щ = -90.0F;
   private static final double Щ必7 = 0.15;
   private static final double Щ必l = -0.3F;
   private static final float Щ必о = -70.0F;
   private static final float Щ必Ъ = 20.0F;
   private static final float Щ必й = 70.0F;
   private static final float Щ必Я = 20.0F;
   private static final float Щ必Ц = 10.0F;
   private static final float Щ必4 = 60.0F;
   private static final float Щ必я = -10.0F;
   private static final float Щ必5 = 60.0F;
   private static final float Щ必э = -100.0F;
   private static final float Щ必2 = 10.0F;
   private static final double Щ必6 = 0.15;
   private static final double Щ必8 = -0.3F;
   private static final float Щ必ю = -90.0F;
   private static final float Щ必м = 90.0F;
   private static final float Щ必ь = 60.0F;
   private static final float Щ必и = -60.0F;
   private static final float Щ必е = 10.0F;
   private static final float Щ必М = -50.0F;
   private static final float Щ必ч = 0.5F;
   private static final float Щ必п = -0.15F;
   private static final float Щ必Ы = -0.65F;
   private static final float Щ必诶 = 45.0F;
   private static final float Щ必Б = (float) Math.PI;
   private static final float Щ必西 = (float) Math.PI;
   private static final float Щ必К = -20.0F;
   private static final float Щ必弟 = -20.0F;
   private static final float Щ必О = 10.0F;
   private static final float Щ必В = -0.5F;
   private static final float Щ必Ь = 0.2F;
   private static final float Щ必У = -80.0F;
   private static final float Щ必б = 45.0F;
   private static final float Щ必С = (float) Math.PI;
   private static final float Щ必д = -20.0F;
   private static final float Щ必И = (float) Math.PI;
   private static final float Щ必9 = -20.0F;
   private static final float Щ必к = (float) Math.PI;
   private static final float Щ必3 = -80.0F;
   private static final float Щ必衣 = 0.4F;
   private static final float Щ必Х = 0.2F;
   private static final float Щ必1 = 0.2F;
   private static final float Щ必н = -0.5F;
   private static final float Щ必_ = 0.08F;
   private static final float Щ必0 = 20.0F;
   private static final float Щ必у = -80.0F;
   private static final float Щ必I = 20.0F;
   private static final double Щ必ы = 0.5;
   private static final double Щ必ш = -0.15F;
   private static final double Щ必ц = -0.65F;
   private static final float ЩПЕ = -0.2F;
   private static final float ЩПЗ = (float) Math.PI;
   private static final float ЩПН = 45.0F;
   private static final float ЩПЩ = (float) Math.PI;
   private static final float ЩПа = -20.0F;
   private static final float ЩПс = -20.0F;
   private static final float ЩПх = -80.0F;
   private static final float ЩП必 = 30.0F;
   private static final float ЩПП = -80.0F;
   private static final float ЩПф = 60.0F;
   private static final long ЩПл = 255L;
   private static final long ЩПД = 255L;
   private static final long ЩПШ = 127L;
   private static final long ЩПР = 255L;
   private static final long ЩПз = 255L;
   private static final long ЩПр = 255L;
   private static final long ЩПГ = 2L;
   private static final double ЩПт = 0.5;
   private static final float ЩПА = 90.0F;
   private static final float ЩПг = -90.0F;
   private static final float ЩПЖ = -10.0F;
   private static final float ЩПЭ = 10.0F;
   private static final float ЩПЙ = 10.0F;
   private static final float ЩПФ = 110.0F;
   private static final float ЩПЮ = 10.0F;
   private static final float ЩПъ = 0.8F;
   private static final float ЩПЛ = 1.25F;
   private static final float ЩПO = 0.8F;
   private static final float ЩПТ = 5.0F;
   private static final String ЩПЧ = new String("Обычный");
   private static final float ЩПв = 3.0F;
   private static final float ЩПж = 3.0F;
   private static final float ЩПщ = 0.5F;
   private static final float ЩП7 = (float) Math.PI;
   private static final float ЩПl = 0.5F;
   private static final String ЩПо = new String("HMI");
   private static final String ЩПЪ = new String("HMI");
   private static final String ЩПй = new String("HMI");
   private static final String ЩПЯ = new String("HMI");
   private static final String ЩПЦ = new String("HMI");
   private static final String ЩП4 = new String("HMI");
   private static final String ЩПя = new String("Мод 3");
   private static final String ЩП5 = new String("Мод 4");

   public void С(HandSwingEvent var1) {
      if ((!this.Ш1() || var1.arm == MC.player.getMainArm()) && !this.swingsSetting.is(Щхм) && this.ШЕ()) {
         int var2 = var1.arm == HumanoidArm.RIGHT ? 1 : -1;
         float sx = this.Ш1() ? 0.0F : Mth.clamp(var1.swingProgress, 0.0F, 1.0F);
         float sxx = this.СД(sx);
         float sxxx = this.cubicAccelerationSetting.getValue() ? Сх(sxx) : sxx;
         float sxxxx = (float)Math.sin((double)sxxx * Math.PI);
         if (!this.onlyWithAuraSetting.getValue()
            || DimasikClient.getInstance().getManagers().getModules().getAttackAura().method_420__LivingEntity_2zo57r() != null) {
            var1.poseStack.scale(this.itemSizeSetting.getValue(), this.itemSizeSetting.getValue(), this.itemSizeSetting.getValue());
            if (var1.arm == MC.player.getMainArm()) {
               String var7 = this.swingsSetting.getSelectedOption().getName();
               switch (var7) {
                  case "Мод 13":
                     var1.poseStack.translate(0.0F, 0.0F, -sxxxx * this.tiltStrengthSetting.getValue() / 10.0F);
                     var1.poseStack.mulPose(Axis.YP.rotationDegrees((float)var2 * sxxxx * this.tiltStrengthSetting.getValue() * 5.0F));
                     break;
                  case "Мод 14":
                     var1.poseStack.translate(0.0, 0.1, 0.0);
                     var1.poseStack.mulPose(Axis.XP.rotationDegrees(sxxx * 360.0F));
                     var1.poseStack.translate(0.0, -0.1, 0.0);
                     break;
                  case "Мод 1":
                     float sxxxxx = Mth.sqrt(sxxx);
                     var1.poseStack.mulPose(Axis.YP.rotationDegrees((float)var2 * (45.0F + Mth.sin((double)(sxxx * sxxx * (float) Math.PI)) / 4.0F * -20.0F)));
                     var1.poseStack.mulPose(Axis.ZP.rotationDegrees((float)var2 * Mth.sin((double)(sxxxxx * (float) Math.PI)) * -20.0F));
                     var1.poseStack
                        .mulPose(Axis.XP.rotationDegrees(Mth.sin((double)(sxxxxx * (float) Math.PI)) * -this.tiltStrengthSetting.getValue() * 10.0F));
                     var1.poseStack.mulPose(Axis.YP.rotationDegrees((float)(-var2 * 45)));
                     break;
                  case "Мод 2":
                     var1.poseStack
                        .mulPose(Axis.XP.rotationDegrees((float)var2 * (sxxx * (float) Math.PI - this.tiltStrengthSetting.getValue() * 10.0F * sxxxx)));
                     break;
                  case "Мод 3":
                     float sxxxxxxxxxxxxxxx = Mth.sqrt(sxxx);
                     var1.poseStack.translate(0.0, 0.15, -0.3F);
                     var1.poseStack.mulPose(Axis.YP.rotationDegrees(var1.arm == HumanoidArm.LEFT ? -90.0F : 90.0F));
                     var1.poseStack.mulPose(Axis.ZP.rotationDegrees(var1.arm == HumanoidArm.LEFT ? 60.0F : -60.0F));
                     var1.poseStack
                        .mulPose(
                           Axis.XP
                              .rotationDegrees(
                                 -this.angleSetting.getValue()
                                    - this.tiltStrengthSetting.getValue() * 10.0F * Mth.sin((double)(Mth.sqrt(sxxx) * (float) Math.PI))
                              )
                        );
                     break;
                  case "Мод 4":
                     var1.poseStack.translate(0.0, 0.15, -0.3F);
                     var1.poseStack.mulPose(Axis.YP.rotationDegrees(var1.arm == HumanoidArm.LEFT ? -70.0F : 70.0F));
                     var1.poseStack.mulPose(Axis.ZP.rotationDegrees(var1.arm == HumanoidArm.LEFT ? 10.0F : -10.0F));
                     var1.poseStack
                        .mulPose(
                           Axis.XP
                              .rotationDegrees(
                                 -this.angleSetting.getValue()
                                    - this.tiltStrengthSetting.getValue() * 10.0F * Mth.sin((double)(Mth.sqrt(sxxx) * (float) Math.PI))
                              )
                        );
                     break;
                  case "Мод 5":
                     var1.poseStack.translate(0.0, 0.15, -0.3F);
                     var1.poseStack.mulPose(Axis.YP.rotationDegrees(var1.arm == HumanoidArm.LEFT ? -70.0F : 70.0F));
                     var1.poseStack.mulPose(Axis.ZP.rotationDegrees(var1.arm == HumanoidArm.LEFT ? 10.0F : -10.0F));
                     var1.poseStack
                        .mulPose(
                           Axis.XP.rotationDegrees(-70.0F - this.tiltStrengthSetting.getValue() * 10.0F * Mth.sin((double)(Mth.sqrt(sxxx) * (float) Math.PI)))
                        );
                     break;
                  case "Мод 12":
                     float sxxxxxxxxxxxxx = var1.arm == HumanoidArm.LEFT ? -1.0F : 1.0F;
                     float sxxxxxxxxxxxxxx = Mth.sin((double)(Mth.sqrt(sxxx) * (float) Math.PI));
                     var1.poseStack.translate(-sxxxxxxxxxxxxx * 0.56F, 0.72F, 0.72F);
                     var1.poseStack.translate(0.56F * sxxxxxxxxxxxxx, -0.52F - sxxxxxxxxxxxxxx * this.tiltStrengthSetting.getValue() / 24.0F, -0.72F);
                     var1.poseStack.mulPose(Axis.YP.rotationDegrees(90.0F * sxxxxxxxxxxxxx));
                     var1.poseStack.mulPose(Axis.ZP.rotationDegrees(-30.0F * sxxxxxxxxxxxxx));
                     var1.poseStack.mulPose(Axis.XP.rotationDegrees(-90.0F));
                     break;
                  case "Мод 6":
                     var1.poseStack.translate(0.0, 0.15, -0.3F);
                     var1.poseStack.mulPose(Axis.YP.rotationDegrees(var1.arm == HumanoidArm.LEFT ? -70.0F - 20.0F * sxxxx : 70.0F + 20.0F * sxxxx));
                     var1.poseStack.mulPose(Axis.ZP.rotationDegrees(var1.arm == HumanoidArm.LEFT ? 10.0F + 60.0F * sxxxx : -10.0F - 60.0F * sxxxx));
                     var1.poseStack.mulPose(Axis.XP.rotationDegrees(-100.0F - this.tiltStrengthSetting.getValue() * 10.0F * sxxxx));
                     break;
                  case "Мод 7":
                     var1.poseStack.translate(0.0, 0.15, -0.3F);
                     var1.poseStack.mulPose(Axis.YP.rotationDegrees(var1.arm == HumanoidArm.LEFT ? -90.0F : 90.0F));
                     var1.poseStack
                        .mulPose(Axis.ZP.rotationDegrees(var1.arm == HumanoidArm.LEFT ? 60.0F : -60.0F - this.tiltStrengthSetting.getValue() * 10.0F * sxxxx));
                     var1.poseStack.mulPose(Axis.XP.rotationDegrees(-50.0F));
                     break;
                  case "Мод 8":
                     var1.poseStack.translate(0.5F, -0.15F, -0.65F);
                     var1.poseStack.mulPose(Axis.YP.rotationDegrees(45.0F));
                     float sxxxxxxxxxxx = Mth.sin((double)(sxxx * sxxx * (float) Math.PI));
                     float sxxxxxxxxxxxx = Mth.sin((double)(Mth.sqrt(sxxx) * (float) Math.PI));
                     var1.poseStack.mulPose(Axis.YP.rotationDegrees(sxxxxxxxxxxx * -20.0F));
                     var1.poseStack.mulPose(Axis.ZP.rotationDegrees(sxxxxxxxxxxxx * -20.0F));
                     var1.poseStack.mulPose(Axis.XP.rotationDegrees(sxxxxxxxxxxxx * -this.tiltStrengthSetting.getValue() * 10.0F));
                     var1.poseStack.translate(-0.5F, 0.2F, 0.0F);
                     var1.poseStack.mulPose(Axis.YP.rotationDegrees(var1.arm == HumanoidArm.LEFT ? -60.0F : 30.0F));
                     var1.poseStack.mulPose(Axis.XP.rotationDegrees(-80.0F));
                     var1.poseStack.mulPose(Axis.YP.rotationDegrees(var1.arm == HumanoidArm.LEFT ? -60.0F : 60.0F));
                     break;
                  case "Мод 9":
                     var1.poseStack.mulPose(Axis.YP.rotationDegrees((float)var2 * 45.0F));
                     var1.poseStack.mulPose(Axis.XP.rotationDegrees(Mth.sin((double)(Mth.sqrt(sxxx) * (float) Math.PI)) * -20.0F));
                     var1.poseStack.mulPose(Axis.ZP.rotationDegrees((float)var2 * Mth.sin((double)(Mth.sqrt(sxxx) * (float) Math.PI)) * -20.0F));
                     var1.poseStack.mulPose(Axis.XP.rotationDegrees(Mth.sin((double)(Mth.sqrt(sxxx) * (float) Math.PI)) * -80.0F));
                     var1.poseStack.translate((float)var2 * 0.4F, 0.2F, 0.2F);
                     var1.poseStack.translate((float)var2 * -0.5F, 0.08F, 0.0F);
                     var1.poseStack.mulPose(Axis.YP.rotationDegrees((float)var2 * 20.0F));
                     var1.poseStack.mulPose(Axis.XP.rotationDegrees(-80.0F));
                     var1.poseStack.mulPose(Axis.YP.rotationDegrees((float)var2 * 20.0F));
                     break;
                  case "Мод 10":
                     var1.poseStack.translate(0.5, -0.15F, -0.65F);
                     float sxxxxxx = -0.2F * Mth.sin((double)(sxxx * (float) Math.PI));
                     var1.poseStack.mulPose(Axis.YP.rotationDegrees(45.0F));
                     float sxxxxxxx = Mth.sin(0.0);
                     float sxxxxxxxx = Mth.sin((double)(Mth.sqrt(0.0F) * (float) Math.PI));
                     var1.poseStack.mulPose(Axis.YP.rotationDegrees(sxxxxxxx * -20.0F));
                     var1.poseStack.mulPose(Axis.ZP.rotationDegrees(sxxxxxxxx * -20.0F));
                     var1.poseStack.mulPose(Axis.XP.rotationDegrees(sxxxxxxxx * -80.0F));
                     var1.poseStack.mulPose(Axis.YP.rotationDegrees(30.0F));
                     var1.poseStack.mulPose(Axis.XP.rotationDegrees(-80.0F));
                     var1.poseStack.mulPose(Axis.YP.rotationDegrees(60.0F));
                     int sxxxxxxxxx = (int)Math.min(
                        255L,
                        (
                              System.currentTimeMillis() % 255L > 127L
                                 ? Math.abs(Math.abs(System.currentTimeMillis()) % 255L - 255L)
                                 : System.currentTimeMillis() % 255L
                           )
                           * 2L
                     );
                     float sxxxxxxxxxx = (double)sxxxxxx > 0.5 ? 1.0F - sxxxxxx : sxxxxxx;
                     var1.poseStack.mulPose(Axis.ZP.rotationDegrees(0.0F));
                     var1.poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
                     var1.poseStack.mulPose(Axis.XP.rotationDegrees(-90.0F));
                     var1.poseStack.mulPose(Axis.XP.rotationDegrees(-10.0F));
                     var1.poseStack.mulPose(Axis.XP.rotationDegrees(-sxxxxxxxxxx * 10.0F));
                     var1.poseStack.mulPose(Axis.YP.rotationDegrees(10.0F));
                     var1.poseStack
                        .mulPose(
                           Axis.ZP.rotationDegrees(MC.player.swinging ? (float)(-sxxxxxxxxx) / (110.0F - this.tiltStrengthSetting.getValue() * 10.0F) : 1.0F)
                        );
                     break;
                  case "Мод 11":
                     float verticalOffset;
                     if (sxxx < 0.8F) {
                        verticalOffset = -sxxx * 1.25F;
                     } else {
                        float easedProgress = (sxxx - 0.8F) * 5.0F;
                        verticalOffset = -(1.0F - easedProgress);
                     }

                     var1.poseStack.translate(0.0F, verticalOffset, 0.0F);
               }

               if (!this.swingsSetting.is(ЩПЧ)) {
                  var1.setCancelled(true);
               }
            }
         }
      }
   }

   public boolean Ш1() {
      return this.attackWithLeftHandSetting.getValue() && MC.player != null && MC.player.getMainArm() == HumanoidArm.RIGHT;
   }

   public void С(EatBobbingEvent var1) {
      if (!this.useAnimationSetting.is(Щх2)) {
         String var2 = this.useAnimationSetting.getSelectedOption().getName();
         switch (var2) {
            case "Укороченная":
               var1.setAmplitude(0.02F);
               break;
            case "Полная отмена":
               var1.setAmplitude(0.0F);
         }
      }
   }

   public void С(HandSwingDurationEvent var1) {
      if (!this.swingsSetting.is(ЩПо)
         && this.ШЕ()
         && (
            !this.onlyWithAuraSetting.getValue()
               || DimasikClient.getInstance().getManagers().getModules().getAttackAura().method_420__LivingEntity_2zo57r() != null
         )
         && var1.getHand() == InteractionHand.MAIN_HAND
         && this.changeSwingSpeedSetting.getValue()) {
         var1.setDuration(this.speedSetting.getValue().intValue());
         var1.setCancelled(true);
      }
   }

   public SwingAnimationsModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.swingsSetting = new ModeSetting(
         ЩхЩ,
         new SettingOption(Щха),
         new SettingOption(Щхс),
         new SettingOption(Щхх),
         new SettingOption(Щх必),
         new SettingOption(ЩхП),
         new SettingOption(Щхф),
         new SettingOption(Щхл),
         new SettingOption(ЩхД),
         new SettingOption(ЩхШ),
         new SettingOption(ЩхР),
         new SettingOption(Щхз),
         new SettingOption(Щхр),
         new SettingOption(ЩхГ),
         new SettingOption(Щхт),
         new SettingOption(ЩхА),
         new SettingOption(Щхг)
      );
      this.angleSetting = new SliderSetting(ЩхЖ, 100.0F, 10.0F, 180.0F)
         .visibleWhen(() -> this.swingsSetting.is(ЩПя) || this.swingsSetting.is(ЩП5))
         .withStep(1.0F);
      this.itemSizeSetting = new SliderSetting(ЩхЮ, 1.0F, 0.2F, 2.0F).withStep(0.05F);
      this.tiltStrengthSetting = new SliderSetting(ЩхO, 5.0F, 1.0F, 10.0F).visibleWhen(() -> !this.swingsSetting.is(ЩП4)).withStep(1.0F);
      this.swingSmoothnessSetting = new SliderSetting(Щхв, 1.0F, 1.0F, 4.0F).withStep(1.0F).visibleWhen(() -> !this.swingsSetting.is(ЩПЦ));
      this.changeSwingSpeedSetting = new BooleanSetting(Щхщ, false);
      this.cubicAccelerationSetting = new BooleanSetting(Щх7, false).visibleWhen(() -> !this.swingsSetting.is(ЩПЯ));
      this.speedSetting = new SliderSetting(Щхl, 7.0F, 0.0F, 10.0F).withStep(1.0F);
      this.onlyWithAuraSetting = new BooleanSetting(Щхй, true).visibleWhen(() -> !this.swingsSetting.is(ЩПй));
      this.onlyOnAttackSetting = new BooleanSetting(ЩхЯ, false).visibleWhen(() -> !this.swingsSetting.is(ЩПЪ));
      this.attackWithLeftHandSetting = new BooleanSetting(ЩхЦ, false);
      this.useAnimationSetting = new ModeSetting(Щх4, new SettingOption(Щхя), new SettingOption(Щх5), new SettingOption(Щхэ));
      this.handSwingEventListener = this::С;
      this.handSwingDurationEventListener = this::С;
      this.eatBobbingEventListener = this::С;
      this.addSettings(
         new Setting[]{
            this.swingsSetting,
            this.angleSetting,
            this.itemSizeSetting,
            this.tiltStrengthSetting,
            this.swingSmoothnessSetting,
            this.changeSwingSpeedSetting,
            this.cubicAccelerationSetting,
            this.speedSetting,
            this.onlyWithAuraSetting,
            this.onlyOnAttackSetting,
            this.attackWithLeftHandSetting,
            this.useAnimationSetting
         }
      );
   }

   public float Аэ() {
      return this.itemSizeSetting.getValue();
   }

   private float СД(float var1) {
      int var2 = Mth.clamp(2 + this.swingSmoothnessSetting.getValue().intValue(), 3, 6);
      if (var2 == 3) {
         return var1;
      } else {
         float var3 = ((float)var2 - 3.0F) / 3.0F;
         float var4 = 0.5F - (float)Math.cos((double)(var1 * (float) Math.PI)) * 0.5F;
         return Mth.clamp(Mth.lerp(var3, var1, var4), 0.0F, 1.0F);
      }
   }

   private static float Сх(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   public boolean ШЕ() {
      return !this.onlyOnAttackSetting.getValue() || MC.player != null && MC.player.swinging;
   }
}
