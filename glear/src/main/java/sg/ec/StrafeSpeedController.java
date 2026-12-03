package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.phys.Vec3;

public class StrafeSpeedController implements MinecraftAccess {
   private double ае;
   private double аМ;
   private boolean 必ч;
   private boolean 必п;
   private int Рп;
   private int РЫ;
   private static final float а衣а = 0.88F;
   private static final float а衣с = 0.91F;
   private static final float а衣х = 0.16277136F;
   private static final float а衣必 = 0.2F;
   private static final float а衣П = 0.0255F;
   private static final double а衣ф = 0.25;
   private static final double а衣л = 0.08;
   private static final double а衣Д = 0.055;
   private static final double а衣Ш = 0.043;
   private static final double а衣Р = 0.3;
   private static final double а衣з = 0.019;
   private static final double а衣р = 0.25;
   private static final double а衣Г = 0.001;
   private static final double а衣т = 0.002;
   private static final float а衣А = 1.3F;
   private static final float а衣г = 0.91F;

   public double у(PlayerMoveEvent var1, boolean var2, boolean var3, boolean var4, float var5) {
      boolean var6 = MC.player.onGround();
      Vec3 sx = var1.getMovement();
      boolean sxx = var6 && sx.y <= 0.0;
      boolean sxxx = sx.y > 0.0;
      float sxxxx = this.у(MC.player);
      float sxxxxx = this.Ц(MC.player);
      float sxxxxxx = MC.player.hasEffect(MobEffects.JUMP_BOOST) && MC.player.isUsingItem() ? 0.88F : 0.91F;
      if (var6) {
         sxxxxxx = sxxxxx;
      }

      float sxxxxxxx = 0.16277136F / (sxxxxxx * sxxxxxx * sxxxxxx);
      float sxxxxxxxx;
      if (var6) {
         sxxxxxxxx = sxxxx * sxxxxxxx;
         if (sxxx) {
            sxxxxxxxx += 0.2F;
         }
      } else {
         sxxxxxxxx = !var2 || !var3 || !var4 && !MC.options.keyJump.isDown() ? 0.0255F : var5;
      }

      boolean sxxxxxxxxx = false;
      double sxxxxxxxxxx = this.ае + (double)sxxxxxxxx;
      double sxxxxxxxxxxx = 0.0;
      if (MC.player.isUsingItem() && !sxxx) {
         double sxxxxxxxxxxxx = this.ае + (double)sxxxxxxxx * 0.25;
         double sxxxxxxxxxxxxx = sx.y;
         if (sxxxxxxxxxxxxx != 0.0 && Math.abs(sxxxxxxxxxxxxx) < 0.08) {
            sxxxxxxxxxxxx += 0.055;
         }

         if (sxxxxxxxxxx > (sxxxxxxxxxxx = Math.max(0.043, sxxxxxxxxxxxx))) {
            sxxxxxxxxx = true;
            this.РЫ++;
         } else {
            this.РЫ = Math.max(this.РЫ - 1, 0);
         }
      } else {
         this.РЫ = 0;
      }

      if (this.РЫ > 3) {
         sxxxxxxxxxx = sxxxxxxxxxxx - (MC.player.hasEffect(MobEffects.JUMP_BOOST) && MC.player.isUsingItem() ? 0.3 : 0.019);
      } else {
         sxxxxxxxxxx = Math.max(sxxxxxxxxx ? 0.0 : 0.25, sxxxxxxxxxx) - (this.Рп++ % 2 == 0 ? 0.001 : 0.002);
      }

      this.аМ = (double)sxxxxxx;
      if (!sxx && !var6) {
         this.必ч = true;
      }

      if (!var6 && !sxx) {
         this.必п = !DimasikClient.getInstance().getServices().getOutgoingPlayerState().isSprinting();
      }

      if (sxx && var6) {
         this.必п = false;
      }

      return sxxxxxxxxxx;
   }

   public void method_435__void(double var1) {
      this.ае = var1;
   }

   private float у(LocalPlayer var1) {
      boolean var2 = var1.isSprinting();
      var1.setSprinting(false);
      float var3 = var1.getSpeed() * 1.3F;
      var1.setSprinting(var2);
      return var3;
   }

   public boolean Х0() {
      return this.必ч;
   }

   public boolean ХП() {
      return this.必п;
   }

   public void 弟(double var1) {
      this.ае = var1 * this.аМ;
   }

   public void method_34_446(boolean var1) {
      this.必п = var1;
   }

   private float Ц(LocalPlayer var1) {
      BlockPos var2 = BlockPos.containing(var1.getX(), var1.getBoundingBox().minY - 1.0, var1.getZ());
      return var1.level().getBlockState(var2).getBlock().getFriction() * 0.91F;
   }
}
