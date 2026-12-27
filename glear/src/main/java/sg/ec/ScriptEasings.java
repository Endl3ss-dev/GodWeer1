package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class ScriptEasings {
   private static final double хъх = 1.70158F;
   private static final double хъ必 = 1.525F;
   private static final double хъП = 0.5;
   private static final double хъф = 2.0;
   private static final double хъл = 2.0;
   private static final double хъД = 2.0;
   private static final double хъШ = 2.0;
   private static final double хъР = 2.0;
   private static final double хъз = 2.0;
   private static final double хър = 2.0;
   private static final double хъГ = 2.0;
   private static final double хът = 2.0;
   private static final double хъА = 2.0;
   private static final double хъг = 2.0;
   private static final double хъЖ = Math.PI;
   private static final double хъЭ = 2.0;
   private static final double хъЙ = Math.PI;
   private static final double хъФ = 2.0;
   private static final double хъЮ = Math.PI;
   private static final double хъъ = 2.0;
   private static final double хъЛ = 0.5;
   private static final double хъO = 2.0;
   private static final double хъТ = -2.0;
   private static final double хъЧ = 2.0;
   private static final double хъв = 2.0;
   private static final double хъж = 2.0;
   private static final double хъщ = 3.0;
   private static final double хъ7 = 0.5;
   private static final double хъl = 4.0;
   private static final double хъо = -2.0;
   private static final double хъЪ = 2.0;
   private static final double хъй = 3.0;
   private static final double хъЯ = 2.0;
   private static final double хъЦ = 4.0;
   private static final double хъ4 = 0.5;
   private static final double хъя = 8.0;
   private static final double хъ5 = -2.0;
   private static final double хъэ = 2.0;
   private static final double хъ2 = 4.0;
   private static final double хъ6 = 2.0;
   private static final double хъ8 = 5.0;
   private static final double хъю = 0.5;
   private static final double хъм = 16.0;
   private static final double хъь = -2.0;
   private static final double хъи = 2.0;
   private static final double хъе = 5.0;
   private static final double хъМ = 2.0;
   private static final double хъч = 2.0;
   private static final double хъп = 10.0;
   private static final double хъЫ = 10.0;
   private static final double хъ诶 = 2.0;
   private static final double хъБ = -10.0;
   private static final double хъ西 = 0.5;
   private static final double хъК = 2.0;
   private static final double хъ弟 = 20.0;
   private static final double хъО = 10.0;
   private static final double хъВ = 2.0;
   private static final double хъЬ = 2.0;
   private static final double хъУ = 2.0;
   private static final double хъб = -20.0;
   private static final double хъС = 10.0;
   private static final double хъд = 2.0;
   private static final double хъИ = 2.0;
   private static final double хъ9 = 2.0;
   private static final double хък = 0.5;
   private static final double хъ3 = 2.0;
   private static final double хъ衣 = 2.0;
   private static final double хъХ = 2.0;
   private static final double хъ1 = -2.0;
   private static final double хън = 2.0;
   private static final double хъ_ = 2.0;
   private static final double хъ0 = 2.0;
   private static final double хъу = 1.70158F;
   private static final double хъI = 1.70158F;
   private static final double хъы = 3.0;
   private static final double хъш = 2.0;
   private static final double хъц = Math.PI * 2.0 / 3.0;
   private static final double хЛЕ = 2.0;
   private static final double хЛЗ = 10.0;
   private static final double хЛН = 10.0;
   private static final double хЛЩ = 10.0;
   private static final double хЛа = 10.75;
   private static final double хЛс = Math.PI * 2.0 / 3.0;
   private static final double хЛх = 2.0;
   private static final double хЛ必 = -10.0;
   private static final double хЛП = 10.0;
   private static final double хЛф = 0.75;
   private static final double хЛл = Math.PI * 4.0 / 9.0;
   private static final double хЛД = 0.5;
   private static final double хЛШ = 2.0;
   private static final double хЛР = 20.0;
   private static final double хЛз = 10.0;
   private static final double хЛр = 20.0;
   private static final double хЛГ = 11.125;
   private static final double хЛт = 2.0;
   private static final double хЛА = 2.0;
   private static final double хЛг = -20.0;
   private static final double хЛЖ = 10.0;
   private static final double хЛЭ = 20.0;
   private static final double хЛЙ = 11.125;
   private static final double хЛФ = 2.0;
   private static final double хЛЮ = 7.5625;
   private static final double хЛъ = 2.75;
   private static final double хЛЛ = 2.0;
   private static final double хЛO = 1.5;
   private static final double хЛТ = 0.75;
   private static final double хЛЧ = 2.5;
   private static final double хЛв = 2.25;
   private static final double хЛж = 0.9375;
   private static final double хЛщ = 2.625;
   private static final double хЛ7 = 0.984375;
   private static final double хЛl = 0.5;
   private static final double хЛо = 2.0;
   private static final double хЛЪ = 2.0;
   private static final double хЛй = 2.0;
   private static final double хЛЯ = 2.0;
   private static final double хЛЦ = 3.0;
   private static final double хЛ4 = 2.0;

   @ScriptMemberName("easeInBack")
   public double easeInBack(double progress) {
      double var3 = 1.70158F;
      double sx = var3 + 1.0;
      return sx * progress * progress * progress - var3 * progress * progress;
   }

   @ScriptMemberName
   public double О(double progress) {
      return 1.0 - Math.pow(1.0 - progress, 3.0);
   }

   @ScriptMemberName
   public double method_32(double progress) {
      return progress < 0.5 ? 2.0 * progress * progress : 1.0 - Math.pow(-2.0 * progress + 2.0, 2.0) / 2.0;
   }

   @ScriptMemberName
   public double т(double progress) {
      double var3 = Math.PI * 2.0 / 3.0;
      return progress == 0.0 ? 0.0 : (progress == 1.0 ? 1.0 : -Math.pow(2.0, 10.0 * progress - 10.0) * Math.sin((progress * 10.0 - 10.75) * var3));
   }

   @ScriptMemberName("easeOutQuart")
   public double easeOutQuart(double progress) {
      return 1.0 - Math.pow(1.0 - progress, 4.0);
   }

   @ScriptMemberName
   public double о(double progress) {
      return progress * progress;
   }

   @ScriptMemberName
   public double Щ(double progress) {
      return 1.0 - Math.sqrt(1.0 - Math.pow(progress, 2.0));
   }

   @ScriptMemberName
   public double Ц(double progress) {
      return 1.0 - this.М(1.0 - progress);
   }

   @ScriptMemberName("easeInSine")
   public double easeInSine(double progress) {
      return 1.0 - Math.cos(progress * Math.PI / 2.0);
   }

   @ScriptMemberName
   public double я(double progress) {
      return progress < 0.5 ? 4.0 * progress * progress * progress : 1.0 - Math.pow(-2.0 * progress + 2.0, 3.0) / 2.0;
   }

   @ScriptMemberName
   public double 必(double progress) {
      double var3 = Math.PI * 4.0 / 9.0;
      if (progress == 0.0) {
         return 0.0;
      } else if (progress == 1.0) {
         return 1.0;
      } else {
         return progress < 0.5
            ? -(Math.pow(2.0, 20.0 * progress - 10.0) * Math.sin((20.0 * progress - 11.125) * var3)) / 2.0
            : Math.pow(2.0, -20.0 * progress + 10.0) * Math.sin((20.0 * progress - 11.125) * var3) / 2.0 + 1.0;
      }
   }

   @ScriptMemberName
   public double 诶(double progress) {
      return progress == 0.0 ? 0.0 : Math.pow(2.0, 10.0 * progress - 10.0);
   }

   @ScriptMemberName("easeOutBack")
   public double easeOutBack(double progress) {
      double var3 = 1.70158F;
      double var5 = var3 + 1.0;
      return 1.0 + var5 * Math.pow(progress - 1.0, 3.0) + var3 * Math.pow(progress - 1.0, 2.0);
   }

   @ScriptMemberName
   public double Ю(double progress) {
      return Math.sqrt(1.0 - Math.pow(progress - 1.0, 2.0));
   }

   @ScriptMemberName
   public double М(double progress) {
      double var3 = 7.5625;
      double var5 = 2.75;
      if (progress < 1.0 / var5) {
         return var3 * progress * progress;
      } else if (progress < 2.0 / var5) {
         progress -= 1.5 / var5;
         return var3 * progress * progress + 0.75;
      } else if (progress < 2.5 / var5) {
         progress -= 2.25 / var5;
         return var3 * progress * progress + 0.9375;
      } else {
         progress -= 2.625 / var5;
         return var3 * progress * progress + 0.984375;
      }
   }

   @ScriptMemberName("easeInOutExpo")
   public double easeInOutExpo(double progress) {
      if (progress == 0.0) {
         return 0.0;
      } else if (progress == 1.0) {
         return 1.0;
      } else {
         return progress < 0.5 ? Math.pow(2.0, 20.0 * progress - 10.0) / 2.0 : (2.0 - Math.pow(2.0, -20.0 * progress + 10.0)) / 2.0;
      }
   }

   @ScriptMemberName("easeInOutSine")
   public double easeInOutSine(double progress) {
      return -(Math.cos(Math.PI * progress) - 1.0) / 2.0;
   }

   @ScriptMemberName
   public double I(double progress) {
      return 1.0 - (1.0 - progress) * (1.0 - progress);
   }

   @ScriptMemberName
   public double Э(double progress) {
      return progress == 1.0 ? 1.0 : 1.0 - Math.pow(2.0, -10.0 * progress);
   }

   @ScriptMemberName("easeInOutBack")
   public double easeInOutBack(double progress) {
      double var3 = 1.70158F;
      double var5 = var3 * 1.525F;
      return progress < 0.5
         ? Math.pow(2.0 * progress, 2.0) * ((var5 + 1.0) * 2.0 * progress - var5) / 2.0
         : (Math.pow(2.0 * progress - 2.0, 2.0) * ((var5 + 1.0) * (progress * 2.0 - 2.0) + var5) + 2.0) / 2.0;
   }

   @ScriptMemberName
   public double ч(double progress) {
      return progress < 0.5
         ? (1.0 - Math.sqrt(1.0 - Math.pow(2.0 * progress, 2.0))) / 2.0
         : (Math.sqrt(1.0 - Math.pow(-2.0 * progress + 2.0, 2.0)) + 1.0) / 2.0;
   }

   @ScriptMemberName
   public double ы(double progress) {
      return progress < 0.5 ? (1.0 - this.М(1.0 - 2.0 * progress)) / 2.0 : (1.0 + this.М(2.0 * progress - 1.0)) / 2.0;
   }

   @ScriptMemberName
   public double и(double progress) {
      return progress < 0.5 ? 8.0 * progress * progress * progress * progress : 1.0 - Math.pow(-2.0 * progress + 2.0, 4.0) / 2.0;
   }

   @ScriptMemberName("easeInQuart")
   public double easeInQuart(double progress) {
      return progress * progress * progress * progress;
   }

   @ScriptMemberName
   public double Е(double progress) {
      return progress * progress * progress;
   }

   @ScriptMemberName
   public double ш(double progress) {
      double var3 = Math.PI * 2.0 / 3.0;
      return progress == 0.0 ? 0.0 : (progress == 1.0 ? 1.0 : Math.pow(2.0, -10.0 * progress) * Math.sin((progress * 10.0 - 0.75) * var3) + 1.0);
   }

   @ScriptMemberName("cubicEase")
   public double cubicEase(double progress) {
      return progress * progress * (3.0 - 2.0 * progress);
   }

   @ScriptMemberName
   public double Г(double progress) {
      return Math.sin(progress * Math.PI / 2.0);
   }

   @ScriptMemberName
   public double ф(double progress) {
      return progress * progress * progress * progress * progress;
   }

   @ScriptMemberName
   public double ц(double progress) {
      return 1.0 - Math.pow(1.0 - progress, 5.0);
   }

   @ScriptMemberName
   public double Я(double progress) {
      return progress < 0.5 ? 16.0 * progress * progress * progress * progress * progress : 1.0 - Math.pow(-2.0 * progress + 2.0, 5.0) / 2.0;
   }
}
