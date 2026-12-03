package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Objects;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.world.effect.MobEffectInstance;
public class StatusEffectRow {
   private final MobEffectInstance З;
   private final int Шм;

   public String Яз() {
      return I18n.get(this.З.getDescriptionId(), new Object[0]);
   }

   public StatusEffectRow(MobEffectInstance var1, int var2) {
      this.З = var1;
      this.Шм = var2;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return var1 instanceof StatusEffectRow var2 ? this.Шм == var2.Шм && this.З.getEffect().equals(var2.З.getEffect()) : false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.З.getEffect(), this.Шм);
   }

   public MobEffectInstance method_444__MobEffectInstance_8ejp4p() {
      return this.З;
   }

   public int фЪ() {
      return this.Шм;
   }
}
