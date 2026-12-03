package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class KillCardsHud extends HudElement {
   private boolean х必;
   private float Дв;
   private float Дж;
   private static final String field_37_39 = new String("KillCards");
   private static final float field_37_43a = 0.5F;
   private static final float field_37_33 = 0.5F;
   private static final float field_37_8863 = 80.0F;
   private static final float field_37_425 = 80.0F;

   public void method_36(float var1, float var2, float var3, float var4) {
      float var5 = this.method_431__float() > 0.0F ? this.method_431__float() : var3;
      float sx = this.Шт + var5 * 0.5F;
      float sxx = var1 + var3 * 0.5F;
      boolean sxxx = this.Шт == 0.0F && this.ША == 0.0F || Math.abs(sx - sxx) < 80.0F && Math.abs(this.ША - var2) < 80.0F;
      boolean sxxxx = this.х必 && Math.abs(this.Шт - this.Дв) < 2.0F && Math.abs(this.ША - this.Дж) < 2.0F;
      if (!this.х必 && sxxx || sxxxx) {
         this.Шт = var1;
         this.ША = var2;
      }

      this.Дв = var1;
      this.Дж = var2;
      this.х必 = true;
      if (var3 > 0.0F && var4 > 0.0F) {
         this.п(var3);
         this.О(var4);
      } else {
         this.п(0.0F);
         this.О(0.0F);
      }
   }

   public KillCardsHud() {
      super(field_37_39, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   @Override
   public float у诶() {
      return this.method_418__float();
   }

   @Override
   public float уе() {
      return this.method_431__float();
   }

   public boolean СЯ() {
      return this.х必 && (Math.abs(this.Шт - this.Дв) > 2.0F || Math.abs(this.ША - this.Дж) > 2.0F);
   }
}
