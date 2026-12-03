package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public final class ModelRotationStrategy extends RotationStrategy {
   private final NeuralRotationState field_417__tCoGLHVp022z446P_4rhqc7 = new NeuralRotationState();
   private final Vector2f Щ = new Vector2f();
   private int Зк = Integer.MIN_VALUE;
   private int З3 = Integer.MIN_VALUE;
   private int З衣;
   private Object Р;
   private Object з;
   private boolean Е6;
   private boolean Е8;
   private float ЗВ;
   private float ЗЬ;
   private double Е必;
   private double ЕП;
   private double Еф;
   private long ЕГ;
   private final Supplier<LivingEntity> field_417__Supplier_mgr7r7;
   private static final int ЕР必 = Integer.MIN_VALUE;
   private static final int ЕРП = Integer.MIN_VALUE;
   private static final int ЕРф = Integer.MIN_VALUE;
   private static final float ЕРл = 0.35F;
   private static final float ЕРД = 0.35F;
   private static final float ЕРШ = -90.0F;
   private static final float ЕРР = 90.0F;
   private static final String ЕРз = new String("AttackAura ML: не удалось загрузить обученную модель");
   private static final double ЕРр = 0.86;
   private static final double ЕРГ = 0.025;
   private static final double ЕРт = 0.16;
   private static final double ЕРА = 0.16;
   private static final double ЕРг = 0.86;
   private static final double ЕРЖ = 0.025;
   private static final double ЕРЭ = 0.16;
   private static final double ЕРЙ = 0.16;
   private static final double ЕРФ = 0.86;
   private static final double ЕРЮ = 0.025;
   private static final double ЕРъ = 0.16;
   private static final double ЕРЛ = 0.16;
   private static final double ЕРO = 0.05;
   private static final float ЕРТ = 90.0F;
   private static final double ЕРЧ = 2.0;
   private static final float ЕРв = 0.5F;
   private static final double ЕРж = 2.0;
   private static final float ЕРщ = 0.5F;
   private static final float ЕР7 = 0.65F;
   private static final float ЕРl = 0.2F;
   private static final float ЕРо = 0.28F;
   private static final float ЕРЪ = 0.7F;
   private static final float ЕРй = 0.8F;
   private static final float ЕРЯ = 1.1F;
   private static final float ЕРЦ = -90.0F;
   private static final float ЕР4 = 90.0F;

   public boolean жб() {
      return BundledGruModel.method_438__FAq7vRxu6gZ1QmYB_1h1rw9p() != null;
   }

   @Override
   public void onAttack() {
      this.Е6 = true;
   }

   public ModelRotationStrategy(Vec3 var1, Supplier<LivingEntity> var2) {
      super(var1);
      this.field_417__Supplier_mgr7r7 = var2;
   }

   @Override
   public void onDeactivate() {
      this.field_417__tCoGLHVp022z446P_4rhqc7.бя();
      this.Зк = this.З3 = Integer.MIN_VALUE;
      this.Р = this.з = null;
      this.Е6 = false;
      this.ЗВ = this.ЗЬ = 0.0F;
      this.З衣 = 0;
      this.Е必 = this.ЕП = this.Еф = 0.0;
   }

   @Override
   public Vector2f step(Vector2f var1, Vector2f var2) {
      if (this.returningToCamera) {
         this.onDeactivate();
         return new Vector2f(var1.x + Mth.wrapDegrees(var2.x - var1.x) * 0.35F, Mth.clamp(var1.y + (var2.y - var1.y) * 0.35F, -90.0F, 90.0F));
      } else if (MC.player != null && MC.level != null) {
         LivingEntity var3 = this.field_417__Supplier_mgr7r7.get();
         if (var3 != null && var3.isAlive() && !var3.isRemoved() && var3.level() == MC.level) {
            BundledGruModel var4 = BundledGruModel.method_438__FAq7vRxu6gZ1QmYB_1h1rw9p();
            if (var4 == null) {
               if (!this.Е8) {
                  this.Е8 = true;
                  ChatMessages.show(ЕРз);
               }

               return new Vector2f(var1);
            } else {
               if (MC.player != this.Р || MC.level != this.з || var3.getId() != this.Зк) {
                  this.onDeactivate();
               }

               if (MC.player.tickCount == this.З3) {
                  return new Vector2f(var1);
               } else {
                  AABB var5 = var3.getBoundingBox();
                  ThreadLocalRandom var6 = ThreadLocalRandom.current();
                  this.Е必 = Mth.clamp(this.Е必 * 0.86 + var6.nextGaussian() * var5.getXsize() * 0.025, -var5.getXsize() * 0.16, var5.getXsize() * 0.16);
                  this.ЕП = Mth.clamp(this.ЕП * 0.86 + var6.nextGaussian() * var5.getYsize() * 0.025, -var5.getYsize() * 0.16, var5.getYsize() * 0.16);
                  this.Еф = Mth.clamp(this.Еф * 0.86 + var6.nextGaussian() * var5.getZsize() * 0.025, -var5.getZsize() * 0.16, var5.getZsize() * 0.16);
                  Vec3 var7 = MC.player.getEyePosition();
                  Vec3 var8 = var5.getCenter().add(this.Е必, this.ЕП, this.Еф).subtract(var7);
                  double var9 = Math.max(var8.horizontalDistance(), 0.05);
                  float var11 = (float)Math.toDegrees(Math.atan2(var8.z, var8.x)) - 90.0F;
                  float var12 = (float)(-Math.toDegrees(Math.atan2(var8.y, var9)));
                  float var13 = Math.max((float)Math.toDegrees(Math.atan2(var5.getXsize() / 2.0, var9)), 0.5F);
                  float var14 = Math.max((float)Math.toDegrees(Math.atan2(var5.getYsize() / 2.0, var9)), 0.5F);
                  double var15 = Math.max(Math.max(var5.minX - var7.x, 0.0), var7.x - var5.maxX);
                  double var17 = Math.max(Math.max(var5.minY - var7.y, 0.0), var7.y - var5.maxY);
                  double var19 = Math.max(Math.max(var5.minZ - var7.z, 0.0), var7.z - var5.maxZ);
                  double var21 = Math.sqrt(var15 * var15 + var17 * var17 + var19 * var19);
                  if (!this.field_417__tCoGLHVp022z446P_4rhqc7.ъ9()) {
                     this.field_417__tCoGLHVp022z446P_4rhqc7.э(var4, var1.x, var1.y, var11, var12);
                  }

                  this.Р = MC.player;
                  this.з = MC.level;
                  this.Зк = var3.getId();
                  this.З3 = MC.player.tickCount;
                  if (this.З衣-- <= 0) {
                     this.ЗЬ = Math.min(0.65F, 0.2F * var4.у(ThreadLocalRandom.current().nextFloat()));
                     this.З衣 = ThreadLocalRandom.current().nextInt(5, 10);
                  }

                  this.ЗВ = this.ЗВ + (this.ЗЬ - this.ЗВ) * 0.28F;
                  float[] var23 = new float[2];
                  if (this.field_417__tCoGLHVp022z446P_4rhqc7
                        .э(var4, var1.x, var1.y, var11, var12, var13, var14, var21, this.ЗВ, 6, 0.7F, 8, MC.player.isUnderWater() ? 0.8F : 1.1F, var23)
                     && Float.isFinite(var23[0])
                     && Float.isFinite(var23[1])) {
                     if (this.Е6) {
                        this.field_417__tCoGLHVp022z446P_4rhqc7.бЧ();
                        this.Е6 = false;
                     } else {
                        this.field_417__tCoGLHVp022z446P_4rhqc7.бе();
                     }

                     this.Щ.set(var1.x + var23[0], Mth.clamp(var1.y + var23[1], -90.0F, 90.0F));
                     this.field_417__tCoGLHVp022z446P_4rhqc7.ъ(var1.x, var1.y, var11, var12, var23[0], this.Щ.y - var1.y);
                     this.ЕГ++;
                     return new Vector2f(this.Щ);
                  } else {
                     this.onDeactivate();
                     return new Vector2f(var1);
                  }
               }
            }
         } else {
            this.onDeactivate();
            return new Vector2f(var1);
         }
      } else {
         this.onDeactivate();
         return new Vector2f(var1);
      }
   }
}
