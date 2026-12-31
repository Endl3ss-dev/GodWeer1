package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Random;
import java.util.function.Supplier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;
import org.joml.Vector2fc;

public final class SnapReturnRotationStrategy extends RotationStrategy {
   private static final int хП = Integer.MIN_VALUE;
   private static final int хф = 0;
   private static final float х5 = 0.0F;
   private static final float хэ = 0.0F;
   private boolean ЩЪ;
   private final Random ф = new Random();
   private final Supplier<? extends Entity> а;
   private final Supplier<Vector2f> с;
   private SnapReturnRotationStrategy.RotationPhase field_417__oefEc8dl7feww1dn_YWQfoerRFJ9yNKX6_tamxun = SnapReturnRotationStrategy.RotationPhase.IDLE;
   private int хл = Integer.MIN_VALUE;
   private int хД = -1;
   private float х2;
   private float х6;
   private float х8;
   private int хШ;
   private int хР;
   private boolean Щй;
   private boolean ЩЯ;
   private boolean ЩЦ;
   private SnapReturnRotationStrategy.Easing field_417__oefEc8dl7feww1dn_Ym83b3F1Ygnfj4Ez_2zoltz = SnapReturnRotationStrategy.Easing.CUBIC_BEZIER;
   private boolean Щ4;
   private int хз;
   private int хр = 1;
   private Vector2f з;
   private Vector2f р;
   private float хю;
   private float хм;
   private float хь = 0.68F;
   private float хи;
   private float хе;
   private float хМ;
   private float хч;
   private float хп;
   private float хЫ;
   private float х诶;
   private float хБ;
   private float х西;
   private SnapReturnRotationStrategy.Easing Н = SnapReturnRotationStrategy.Easing.CUBIC_BEZIER;
   private boolean Щя;
   private int хГ;
   private int хт = 1;
   private float хК;
   private float х弟;
   private Vector2f Г;
   private SnapReturnRotationStrategy.Easing Щ = SnapReturnRotationStrategy.Easing.CUBIC_BEZIER;
   private Vector2f т;
   private Vector2f А;
   private float хО;
   private static final int ЕтС = Integer.MIN_VALUE;
   private static final float Етд = 0.68F;
   private static final float ЕтИ = 0.38F;
   private static final double Ет9 = 1.0E-8;
   private static final float Етк = 90.0F;
   private static final int Ет3 = Integer.MIN_VALUE;
   private static final float Ет衣 = 3.0F;
   private static final float ЕтХ = -90.0F;
   private static final float Ет1 = 90.0F;
   private static final float Етн = 1.5F;
   private static final float Ет_ = 1.5F;
   private static final float Ет0 = -90.0F;
   private static final float Ету = 90.0F;
   private static final double ЕтI = Math.PI;
   private static final double Еты = Math.PI;
   private static final float Етш = -90.0F;
   private static final float Етц = 90.0F;
   private static final float ЕАЕ = 0.001F;
   private static final double ЕАЗ = 3.0;
   private static final double ЕАН = 1.5;
   private static final double ЕАЩ = 0.001;
   private static final float ЕАа = 0.22F;
   private static final float ЕАс = 0.28F;
   private static final float ЕАх = 0.35F;
   private static final float ЕА必 = 5.0F;
   private static final float ЕАП = 0.12F;
   private static final float ЕАф = 0.2F;
   private static final float ЕАл = 3.5F;
   private static final float ЕАД = 0.8F;
   private static final float ЕАШ = 0.15F;
   private static final float ЕАР = 0.58F;
   private static final float ЕАз = 0.78F;
   private static final float ЕАр = 0.25F;
   private static final float ЕАГ = 3.2F;
   private static final float ЕАт = 0.8F;
   private static final float ЕАА = 0.08F;
   private static final float ЕАг = -1.0F;
   private static final float ЕАЖ = 0.15F;
   private static final float ЕАЭ = 1.8F;
   private static final float ЕАЙ = 0.5F;
   private static final float ЕАФ = 0.08F;
   private static final float ЕАЮ = 0.08F;
   private static final float ЕАъ = 0.42F;
   private static final float ЕАЛ = -1.0F;
   private static final float ЕАO = 0.05F;
   private static final float ЕАТ = 0.28F;
   private static final float ЕАЧ = -1.0F;
   private static final float ЕАв = (float) (Math.PI * 2);
   private static final float ЕАж = 5.5F;
   private static final float ЕАщ = 9.5F;
   private static final float ЕА7 = -0.055F;
   private static final float ЕАl = 0.095F;
   private static final float ЕАо = 0.02F;
   private static final float ЕАЪ = 0.22F;
   private static final float ЕАй = 0.72F;
   private static final float ЕАЯ = 0.98F;
   private static final float ЕАЦ = 0.68F;
   private static final float ЕА4 = 0.02F;
   private static final float ЕАя = 0.14F;
   private static final float ЕА5 = 0.82F;
   private static final float ЕАэ = 0.97F;
   private static final float ЕА2 = -25.0F;
   private static final float ЕА6 = 25.0F;
   private static final float ЕА8 = -25.0F;
   private static final float ЕАю = 25.0F;
   private static final float ЕАм = -25.0F;
   private static final float ЕАь = 1.5F;
   private static final float ЕАи = 25.0F;
   private static final float ЕАе = -25.0F;
   private static final double ЕАМ = Math.PI;
   private static final double ЕАч = 0.5;
   private static final float ЕАп = 0.5F;
   private static final float ЕАЫ = -2.0F;
   private static final double ЕА诶 = 2.0;
   private static final float ЕАБ = 0.5F;
   private static final float ЕА西 = 0.5F;
   private static final float ЕАК = 8.0F;
   private static final float ЕА弟 = -2.0F;
   private static final double ЕАО = 4.0;
   private static final float ЕАВ = 0.5F;
   private static final float ЕАЬ = 3.0F;
   private static final float ЕАУ = 3.0F;
   private static final float ЕАб = -90.0F;
   private static final float ЕАС = 90.0F;
   private static final float ЕАд = 0.1F;
   private static final float ЕАИ = -1.0F;
   private static final float ЕА9 = 0.68F;
   private static final float ЕАк = (float) (Math.PI / 180.0);
   private static final float ЕА3 = (float) (Math.PI / 180.0);

   @Override
   public void onAttack() {
      Vector2f var1 = this.т != null ? this.т : this.р;
      this.А = this.и(var1);
      this.хО = this.х2;
      this.Щ4 = false;
      this.хД = -1;
      this.ЩЪ = true;
      if (this.ф.nextFloat(0.0F, 1.0F) > 0.38F) {
         this.field_417__oefEc8dl7feww1dn_YWQfoerRFJ9yNKX6_tamxun = SnapReturnRotationStrategy.RotationPhase.RETURN_CAMERA;
         this.Щя = false;
      } else {
         this.field_417__oefEc8dl7feww1dn_YWQfoerRFJ9yNKX6_tamxun = SnapReturnRotationStrategy.RotationPhase.HOLD_LAST;
      }
   }

   private void Эс() {
      if (!this.Щй) {
         this.Щй = true;
         this.х2 = this.ф.nextBoolean() ? -25.0F : 25.0F;
         this.х6 = this.х2;
         this.х8 = this.х2 == -25.0F ? 25.0F : -25.0F;
         this.хШ = 0;
         this.хР = this.Яь();
         this.field_417__oefEc8dl7feww1dn_Ym83b3F1Ygnfj4Ez_2zoltz = this.method_8bf6__oefEc8dl7feww1dn_Ym83b3F1Ygnfj4Ez_2zoltz();
      }

      Entity var1 = this.а.get();
      this.хШ = Math.min(this.хШ + 1, this.хР);
      float var2 = Mth.clamp((float)this.хШ / (float)this.хР, 0.0F, 1.0F);
      float var3 = this.诶(this.field_417__oefEc8dl7feww1dn_Ym83b3F1Ygnfj4Ez_2zoltz, var2);
      this.х2 = Mth.lerp(var3, this.х6, this.х8) * Math.clamp(1.5F / var1.distanceTo(MC.player), 0.0F, 1.0F);
      if (this.хШ >= this.хР) {
         this.х6 = this.х8;
         this.х8 = this.х8 <= 0.0F ? 25.0F : -25.0F;
         this.хШ = 0;
         this.хР = this.Яь();
         this.field_417__oefEc8dl7feww1dn_Ym83b3F1Ygnfj4Ez_2zoltz = this.method_8bf6__oefEc8dl7feww1dn_Ym83b3F1Ygnfj4Ez_2zoltz();
      }
   }

   public void Эч() {
      this.т = null;
      this.А = null;
      this.хО = this.х2;
      this.Щ4 = false;
      this.Щя = false;
   }

   private float 诶(SnapReturnRotationStrategy.Easing var1, float var2) {
      float var3 = Mth.clamp(var2, 0.0F, 1.0F);

      return switch (var1) {
         case CUBIC_BEZIER -> this.诶(0.0F, 0.0F, 1.0F, 1.0F, var3);
         case SINE_IN_OUT -> (float)(-(Math.cos(Math.PI * (double)var3) - 1.0) * 0.5);
         case QUADRATIC_IN_OUT -> var3 < 0.5F ? 2.0F * var3 * var3 : 1.0F - (float)Math.pow((double)(-2.0F * var3 + 2.0F), 2.0) * 0.5F;
         case QUARTIC_IN_OUT -> var3 < 0.5F ? 8.0F * var3 * var3 * var3 * var3 : 1.0F - (float)Math.pow((double)(-2.0F * var3 + 2.0F), 4.0) * 0.5F;
      };
   }

   private float 诶(float var1, float var2, float var3, float var4, float var5) {
      float var6 = 1.0F - var5;
      return var6 * var6 * var6 * var1 + 3.0F * var6 * var6 * var5 * var2 + 3.0F * var6 * var5 * var5 * var3 + var5 * var5 * var5 * var4;
   }

   private boolean method_8bf6__boolean(Vector2f var1, Entity var2) {
      Vec3 var3 = MC.player.getEyePosition();
      double var4 = Math.max(3.0, var3.distanceTo(var2.getBoundingBox().getCenter()) + 1.5);
      Vec3 var6 = var3.add(this.method_412__Vec3_1tpvibv(var1).scale(var4));
      return var2.getBoundingBox().inflate(0.001).clip(var3, var6).isPresent();
   }

   private boolean 西(LivingEntity var1) {
      if (MC.player != null && var1 != null) {
         Vec3 var2 = var1.getBoundingBox().getCenter().subtract(MC.player.getEyePosition());
         if (var2.x * var2.x + var2.z * var2.z < 1.0E-8) {
            return true;
         } else {
            float var3 = (float)Math.toDegrees(Math.atan2(-var2.x, var2.z));
            float var4 = DimasikClient.getInstance().getServices().getRequestedRotationService().getCameraRotation().x;
            return Math.abs(Mth.wrapDegrees(var3 - var4)) <= 90.0F;
         }
      } else {
         return false;
      }
   }

   private void method_8bf6__void(Vector2f var1) {
      this.Щя = true;
      this.Г = this.и(var1);
      this.хГ = 0;
      this.хт = 6 + this.ф.nextInt(5);
      this.хК = this.method_38(0.02F, 0.14F);
      this.х弟 = this.method_38(0.82F, 0.97F);
      this.Щ = this.method_8bf6__oefEc8dl7feww1dn_Ym83b3F1Ygnfj4Ez_2zoltz();
   }

   public SnapReturnRotationStrategy(Vec3 var1, Supplier<? extends Entity> var2, Supplier<Vector2f> var3) {
      super(var1, RotationStrategy.UpdateRate.SLOWNESS);
      this.а = var2;
      this.с = var3;
   }

   private void ЭO() {
      this.field_417__oefEc8dl7feww1dn_YWQfoerRFJ9yNKX6_tamxun = SnapReturnRotationStrategy.RotationPhase.IDLE;
      this.Эз();
   }

   private boolean 诶(LivingEntity var1, float var2) {
      if (!this.西(var1)) {
         if (this.Цк()) {
            return true;
         } else {
            DimasikClient.getInstance().getServices().getSelectedRotationService().finishReturn();
            this.ЩЦ = true;
            return false;
         }
      } else {
         if (this.ЩЦ) {
            this.Эч();
            this.ЩЦ = false;
         }

         if (var1 != null && !DimasikClient.getInstance().getManagers().getModules().getWindHop().l2() && (!MC.player.isUsingItem() || MC.player.isBlocking())) {
            ElytraTargetModule var3 = DimasikClient.getInstance().getManagers().getModules().getElytraTarget();
            float var4 = var3.т8() ? var3.getDistanceSetting().getValue() : var2;
            int var5 = AttackReadinessPredictor.findEarliestAttackTick(var1, true, true, true, var4, 5);
            this.诶((Entity)var1, var5);
            return true;
         } else {
            this.诶((Entity)var1, -1);
            return true;
         }
      }
   }

   private Vector2f method_8bf6__Vector2f_j3d7p3(Vector2f var1) {
      Vector2f var2 = this.Б();
      float var3 = this.method_33(var1.x, var2.x);
      Vector2f var4 = this.西(new Vector2f(var3 + this.х2, Mth.clamp(var2.y, -90.0F, 90.0F)));
      return this.Ю(var4);
   }

   private SnapReturnRotationStrategy.Easing method_8bf6__oefEc8dl7feww1dn_Ym83b3F1Ygnfj4Ez_2zoltz() {
      SnapReturnRotationStrategy.Easing[] var1 = SnapReturnRotationStrategy.Easing.values();
      return var1[this.ф.nextInt(var1.length)];
   }

   private void Э4() {
      this.Щя = false;
      this.хГ = 0;
      this.хт = 1;
      this.хК = 0.0F;
      this.х弟 = 1.0F;
      this.Г = null;
      this.Щ = SnapReturnRotationStrategy.Easing.CUBIC_BEZIER;
   }

   private Vector2f Б() {
      return new Vector2f((Vector2fc)this.с.get());
   }

   private Vector2f Ц(Vector2f var1) {
      if (this.А == null) {
         this.А = this.и(this.т != null ? this.т : var1);
         this.хО = this.х2;
      }

      Vector2f var2 = this.西(new Vector2f(this.А.x + (this.х2 - this.хО), this.А.y));
      return this.Ю(var2);
   }

   private float ЯЦ(float var1) {
      if (Math.abs(var1) > 0.1F) {
         return Math.signum(var1);
      } else {
         return this.ф.nextBoolean() ? 1.0F : -1.0F;
      }
   }

   @Override
   public Vector2f step(Vector2f var1, Vector2f var2) {
      if (this.а.get() != null && this.а.get() instanceof LivingEntity var3) {
         this.诶(var3, 3.0F);
      }

      Entity var5 = this.а.get();
      if (var1 != null && var2 != null && var5 != null && MC.player != null) {
         this.Эс();

         return switch (this.field_417__oefEc8dl7feww1dn_YWQfoerRFJ9yNKX6_tamxun) {
            case IDLE -> this.method_8bf6__Vector2f_j3d7p3(var1);
            case SNAP -> this.诶(var1, var2, var5);
            case RETURN_CAMERA -> this.method_412__Vector2f_j3d7p3(var1);
            case HOLD_LAST -> this.Ц(var1);
            case HOLD_CAMERA -> this.method_416__Vector2f_j3d7p3();
         };
      } else {
         return var1 != null ? var1 : var2;
      }
   }

   private int Яь() {
      return 5 + this.ф.nextInt(6);
   }

   private void 诶(Vector2f var1, Vector2f var2) {
      this.Щ4 = true;
      this.Н = this.method_8bf6__oefEc8dl7feww1dn_Ym83b3F1Ygnfj4Ez_2zoltz();
      this.з = this.и(var1);
      this.р = this.Ц(this.з, var2);
      float var3 = this.р.x - this.з.x;
      float var4 = this.р.y - this.з.y;
      float var5 = this.ЯЦ(var3);
      float var6 = this.ЯЦ(var4);
      float var7 = this.ф.nextFloat() < 0.22F ? -var5 : var5;
      float var8 = this.ф.nextFloat() < 0.28F ? -var6 : var6;
      this.хю = var7 * this.method_38(0.35F, Math.min(5.0F, 1.0F + Math.abs(var3) * 0.12F));
      this.хм = var8 * this.method_38(0.2F, Math.min(3.5F, 0.8F + Math.abs(var4) * 0.15F));
      this.хь = this.method_38(0.58F, 0.78F);
      this.хи = -var5 * this.method_38(0.25F, Math.min(3.2F, 0.8F + Math.abs(var3) * 0.08F));
      this.хе = (this.ф.nextBoolean() ? 1.0F : -1.0F) * this.method_38(0.15F, Math.min(1.8F, 0.5F + Math.abs(var4) * 0.08F));
      this.хМ = this.method_38(0.08F, 0.42F) * this.ЯЦ(this.method_38(-1.0F, 1.0F));
      this.хч = this.method_38(0.05F, 0.28F) * this.ЯЦ(this.method_38(-1.0F, 1.0F));
      this.хп = this.method_38(0.0F, (float) (Math.PI * 2));
      this.хЫ = this.method_38(5.5F, 9.5F);
      this.х诶 = this.method_38(-0.055F, 0.095F);
      this.хБ = this.method_38(0.02F, 0.22F);
      this.х西 = this.method_38(0.72F, 0.98F);
      this.А = null;
   }

   private Vector2f method_416__Vector2f_j3d7p3() {
      Vector2f var1 = this.Б();
      Vector2f var2 = this.西(new Vector2f(var1.x + this.х2, var1.y));
      return this.Ю(var2);
   }

   private Vector2f 西(Vector2f var1) {
      return new Vector2f(MouseSensitivityMath.quantizeCurrent(var1.x), MouseSensitivityMath.quantizeCurrent(var1.y));
   }

   private void method_412__void(Entity var1) {
      this.хл = var1.getId();
      this.field_417__oefEc8dl7feww1dn_YWQfoerRFJ9yNKX6_tamxun = SnapReturnRotationStrategy.RotationPhase.IDLE;
      this.хД = -1;
      this.т = null;
      this.А = null;
      this.хО = 0.0F;
      this.ЩЪ = false;
      this.Эз();
      this.Э4();
      this.ЭТ();
   }

   private void ЭТ() {
      this.Щй = false;
      this.ЩЯ = false;
      this.х2 = 0.0F;
      this.х6 = 0.0F;
      this.х8 = 0.0F;
      this.хШ = 0;
      this.хР = 1;
      this.field_417__oefEc8dl7feww1dn_Ym83b3F1Ygnfj4Ez_2zoltz = SnapReturnRotationStrategy.Easing.CUBIC_BEZIER;
   }

   private void Эз() {
      this.Щ4 = false;
      this.хз = 0;
      this.хр = 1;
      this.з = null;
      this.р = null;
      this.хю = 0.0F;
      this.хм = 0.0F;
      this.хь = 0.68F;
      this.хи = 0.0F;
      this.хе = 0.0F;
      this.хМ = 0.0F;
      this.хч = 0.0F;
      this.хп = 0.0F;
      this.хЫ = 0.0F;
      this.х诶 = 0.0F;
      this.хБ = 0.0F;
      this.х西 = 1.0F;
      this.Н = SnapReturnRotationStrategy.Easing.CUBIC_BEZIER;
   }

   private Vector2f и(Vector2f var1) {
      return var1 == null ? null : new Vector2f(var1.x, var1.y);
   }

   private float method_38(float var1, float var2) {
      return var1 + this.ф.nextFloat() * (var2 - var1);
   }

   public void 诶(Entity var1, int var2) {
      if (var1 == null) {
         this.onDeactivate();
      } else {
         if (this.хл != var1.getId()) {
            this.method_412__void(var1);
         }

         if (this.ЩЪ) {
            if (var2 < 0 || var2 > 3) {
               return;
            }

            if (this.field_417__oefEc8dl7feww1dn_YWQfoerRFJ9yNKX6_tamxun == SnapReturnRotationStrategy.RotationPhase.RETURN_CAMERA) {
               return;
            }

            this.ЩЪ = false;
         }

         this.хД = var2;
         if (this.field_417__oefEc8dl7feww1dn_YWQfoerRFJ9yNKX6_tamxun == SnapReturnRotationStrategy.RotationPhase.SNAP) {
            if (var2 < 0) {
               this.ЭO();
            }
         } else if (var2 >= 0 && var2 <= 3) {
            this.field_417__oefEc8dl7feww1dn_YWQfoerRFJ9yNKX6_tamxun = SnapReturnRotationStrategy.RotationPhase.SNAP;
            this.Щ4 = false;
            this.хз = 0;
            this.хр = Math.max(2, var2 + 1);
         }
      }
   }

   private float method_33(float var1, float var2) {
      return var1 + Mth.wrapDegrees(var2 - var1);
   }

   private float 诶(float var1, float var2, float var3, float var4) {
      if (var1 < this.хь) {
         float var6 = Mth.clamp(var1 / this.хь, 0.0F, 1.0F);
         return Mth.lerp(this.诶(this.Н, var6), var2, var3);
      } else {
         float var5 = Mth.clamp((var1 - this.хь) / (1.0F - this.хь), 0.0F, 1.0F);
         return Mth.lerp(this.诶(this.Н, var5), var3, var4);
      }
   }

   private Vector2f 诶(Vector2f var1, Vector2f var2, Entity var3) {
      if (!this.Щ4) {
         this.诶(var1, var2);
      }

      if (this.хД == 0) {
         this.хз = this.хр;
      } else {
         this.хз = Math.min(this.хз + 1, this.хр);
      }

      float var4 = Mth.clamp((float)this.хз / (float)this.хр, 0.0F, 1.0F);
      Vector2f var5 = this.诶(this.Ц(this.з, var2), var4);
      this.method_8bf6__void(var5, var3);
      Vector2f var6 = new Vector2f(var5.x + this.х2, var5.y);
      Vector2f var7 = new Vector2f(var6.x + this.хю, Mth.clamp(var6.y + this.хм, -90.0F, 90.0F));
      float var8 = this.诶(0.0F, this.хБ, this.х西, 1.0F, var4);
      float var9 = Mth.clamp(var8 - this.х诶 * (float)Math.sin(Math.PI * (double)var8), 0.0F, 1.0F);
      Vector2f var10 = new Vector2f(this.诶(var8, this.з.x, var7.x, var6.x), this.诶(var9, this.з.y, var7.y, var6.y));
      float var11 = (float)Math.sin(Math.PI * (double)var4);
      float var12 = (float)Math.sin((double)(this.хп + var4 * this.хЫ));
      var10.add(this.хи * var11 + this.хМ * var12 * var11, this.хе * var11 + this.хч * var12 * var11);
      var10 = this.西(new Vector2f(var10.x, Mth.clamp(var10.y, -90.0F, 90.0F)));
      return this.Ю(var10);
   }

   private Vector2f Ю(Vector2f var1) {
      this.т = this.и(var1);
      return var1;
   }

   private Vector2f 诶(Vector2f var1, float var2) {
      if (this.р != null && !(var2 >= 1.0F)) {
         float var3 = Mth.lerp(this.诶(this.Н, var2), 0.68F, 1.0F);
         this.р = new Vector2f(Mth.lerp(var3, this.р.x, var1.x), Mth.lerp(var3, this.р.y, var1.y));
         return this.р;
      } else {
         this.р = var1;
         return var1;
      }
   }

   private boolean Ц0() {
      if (this.т == null) {
         return true;
      } else {
         Vector2f var1 = this.Б();
         return Math.abs(Mth.wrapDegrees(this.т.x - var1.x)) <= 1.5F && Math.abs(this.т.y - var1.y) <= 1.5F;
      }
   }

   private Vector2f method_412__Vector2f_j3d7p3(Vector2f var1) {
      if (!this.Щя) {
         this.method_8bf6__void(var1);
      }

      Vector2f var2 = this.Б();
      float var3 = this.method_33(this.Г.x, var2.x + this.х2);
      this.хГ = Math.min(this.хГ + 1, this.хт);
      float var4 = Mth.clamp((float)this.хГ / (float)this.хт, 0.0F, 1.0F);
      float var5 = this.Щ == SnapReturnRotationStrategy.Easing.CUBIC_BEZIER ? this.诶(0.0F, this.хК, this.х弟, 1.0F, var4) : this.诶(this.Щ, var4);
      Vector2f var6 = this.西(new Vector2f(Mth.lerp(var5, this.Г.x, var3), Mth.lerp(var5, this.Г.y, var2.y)));
      this.Ю(var6);
      if (this.хГ >= this.хт) {
         this.field_417__oefEc8dl7feww1dn_YWQfoerRFJ9yNKX6_tamxun = SnapReturnRotationStrategy.RotationPhase.HOLD_CAMERA;
         this.Щя = false;
      }

      return var6;
   }

   private Vec3 method_412__Vec3_1tpvibv(Vector2f var1) {
      float var2 = var1.x * (float) (Math.PI / 180.0);
      float var3 = var1.y * (float) (Math.PI / 180.0);
      float var4 = Mth.cos((double)var3);
      return new Vec3((double)(-Mth.sin((double)var2) * var4), (double)(-Mth.sin((double)var3)), (double)(Mth.cos((double)var2) * var4));
   }

   @Override
   public void onDeactivate() {
      this.field_417__oefEc8dl7feww1dn_YWQfoerRFJ9yNKX6_tamxun = SnapReturnRotationStrategy.RotationPhase.IDLE;
      this.хл = Integer.MIN_VALUE;
      this.хД = -1;
      this.т = null;
      this.А = null;
      this.хО = 0.0F;
      this.ЩЪ = false;
      this.Эз();
      this.Э4();
      this.ЭТ();
   }

   public boolean Цк() {
      if (!this.ЩЪ) {
         return false;
      } else {
         if (this.field_417__oefEc8dl7feww1dn_YWQfoerRFJ9yNKX6_tamxun == SnapReturnRotationStrategy.RotationPhase.HOLD_LAST) {
            this.field_417__oefEc8dl7feww1dn_YWQfoerRFJ9yNKX6_tamxun = SnapReturnRotationStrategy.RotationPhase.RETURN_CAMERA;
            this.Щя = false;
         }

         return this.field_417__oefEc8dl7feww1dn_YWQfoerRFJ9yNKX6_tamxun == SnapReturnRotationStrategy.RotationPhase.RETURN_CAMERA
            ? true
            : this.field_417__oefEc8dl7feww1dn_YWQfoerRFJ9yNKX6_tamxun == SnapReturnRotationStrategy.RotationPhase.HOLD_CAMERA && !this.Ц0();
      }
   }

   private Vector2f Ц(Vector2f var1, Vector2f var2) {
      return new Vector2f(this.method_33(var1.x, var2.x), Mth.clamp(var2.y, -90.0F, 90.0F));
   }

   private void method_8bf6__void(Vector2f var1, Entity var2) {
      Vector2f var3 = new Vector2f(var1.x + this.х2, var1.y);
      boolean var4 = this.method_8bf6__boolean(var1, var2);
      boolean var5 = this.method_8bf6__boolean(var3, var2);
      if (var5) {
         this.ЩЯ = false;
      } else if (var4 && !this.ЩЯ) {
         this.ЩЯ = true;
         if (!(Math.abs(this.х2) < 0.001F)) {
            this.х6 = this.х2;
            this.х8 = -this.х2;
            this.хШ = 0;
            this.хР = Math.max(2, Math.max(1, this.хД) * 2);
            this.field_417__oefEc8dl7feww1dn_Ym83b3F1Ygnfj4Ez_2zoltz = this.method_8bf6__oefEc8dl7feww1dn_Ym83b3F1Ygnfj4Ez_2zoltz();
         }
      }
   }

   private static enum Easing {
      CUBIC_BEZIER,
      SINE_IN_OUT,
      QUADRATIC_IN_OUT,
      QUARTIC_IN_OUT;
   }

   private static enum RotationPhase {
      IDLE,
      SNAP,
      RETURN_CAMERA,
      HOLD_LAST,
      HOLD_CAMERA;
   }
}
