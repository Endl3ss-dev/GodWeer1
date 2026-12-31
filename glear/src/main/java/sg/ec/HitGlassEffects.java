package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public final class HitGlassEffects {
   private static final int га = 8;
   public HitGlassEffects.Style field_417__lGKLkqFQyqEcKX9y_qkpgKG1NL1RLoDEw_1ut9ea6 = HitGlassEffects.Style.LENS;
   public float АБ = 520.0F;
   public float А西 = 0.85F;
   public String ЛА;
   public int гс;
   public boolean лш;
   public boolean лц;
   public float АК;
   public int гх;
   private final List<HitGlassEffects.GlassImpact> Нч;
   private final HitGlassRenderer field_417__rat3xA048wAx7Ufj_weaiqx;
   private static final float сд必 = 520.0F;
   private static final float сдП = 0.85F;
   private static final String сдф = new String("Theme");
   private static final int сдл = -12877066;
   private static final float сдД = 0.75F;
   private static final int сдШ = -15361294;
   private static final double сдР = 1.0E-6;
   private static final double сдз = -1.0;
   private static final double сдр = 1.0E-6;
   private static final float сдГ = 100.0F;
   private static final double сдт = Math.PI;
   private static final double сдА = 2.0;
   private static final double сдг = 22.0;
   private static final double сдЖ = 10.0;
   private static final float сдЭ = 0.1F;
   private static final float сдЙ = 3.0F;
   private static final float сдФ = 1.1F;
   private static final double сдЮ = 0.06;
   private static final double сдъ = 0.18;
   private static final float сдЛ = 100.0F;
   private static final float сдO = 2000.0F;
   private static final double сдТ = 1000000.0;
   private static final float сдЧ = 0.001F;
   private static final float сдв = 0.055F;
   private static final float сдж = 0.38F;
   private static final float сдщ = 3.0F;
   private static final float сд7 = 3.0F;
   private static final float сдl = 0.003F;
   private static final String сдо = new String("Custom");
   private static final String сдЪ = new String("Enemy");
   private static final int сдй = -52412;

   private int ЬI() {
      if (сдо.equalsIgnoreCase(this.ЛА)) {
         return this.гс;
      } else {
         return сдЪ.equalsIgnoreCase(this.ЛА) ? -52412 : this.гх;
      }
   }

   public void Я(Minecraft var1) {
      if (var1 != null && var1.player != null && var1.level != null && !this.Нч.isEmpty()) {
         long var2 = System.nanoTime();
         this.Нч.removeIf(var2xx -> var2 - var2xx.createdAt >= var2xx.lifetimeNanos);
         float var4 = Math.clamp(this.АК, 0.0F, 2.0F);
         if (!this.Нч.isEmpty() && !(var4 < 0.001F)) {
            HitGlassBlurRenderer.RenderInputs var5 = this.field_417__rat3xA048wAx7Ufj_weaiqx.я(this.лш);
            if (var5 != null) {
               int var6 = this.ЬI();

               for (HitGlassEffects.GlassImpact var8 : this.Нч) {
                  float var9 = Math.clamp((float)(var2 - var8.createdAt) / (float)var8.lifetimeNanos, 0.0F, 1.0F);
                  float var10 = Math.clamp(var9 / 0.055F, 0.0F, 1.0F);
                  float var11 = Math.clamp((1.0F - var9) / 0.38F, 0.0F, 1.0F);
                  float var12 = var10 * var10 * (3.0F - 2.0F * var10) * var11 * var11 * (3.0F - 2.0F * var11);
                  if (!(var12 < 0.003F)) {
                     this.field_417__rat3xA048wAx7Ufj_weaiqx
                        .я(
                           var5,
                           var8.position,
                           var8.axisU,
                           var8.axisV,
                           var8.radius,
                           var9,
                           var4,
                           var12,
                           var6,
                           var8.style.ordinal(),
                           var8.seed,
                           this.лш,
                           var8.critical
                        );
                  }
               }

               this.field_417__rat3xA048wAx7Ufj_weaiqx.я(var5);
            }
         }
      }
   }

   public void lК() {
      this.lц();
   }

   public void lц() {
      this.Нч.clear();
      this.field_417__rat3xA048wAx7Ufj_weaiqx.йМ();
   }

   public void ф(Minecraft var1, Vec3 var2, boolean var3) {
      if (var2 != null && var1 != null && var1.player != null && var1.level != null && (!this.лц || var3)) {
         Vec3 var4 = var1.gameRenderer.mainCamera().position().subtract(var2);
         if (var4.lengthSqr() < 1.0E-6) {
            var4 = var1.player.getViewVector(1.0F).scale(-1.0);
         }

         Vec3 var5 = var4.normalize();
         Vec3 var6 = new Vec3(0.0, 1.0, 0.0).cross(var5);
         if (var6.lengthSqr() < 1.0E-6) {
            var6 = new Vec3(1.0, 0.0, 0.0);
         } else {
            var6 = var6.normalize();
         }

         Vec3 var7 = var5.cross(var6).normalize();
         float var8 = ThreadLocalRandom.current().nextFloat() * 100.0F;
         double var9 = (double)var8 * Math.PI * 2.0;
         Vec3 var11 = var6.scale(Math.cos(var9)).add(var7.scale(Math.sin(var9)));
         Vec3 var12 = var7.scale(Math.cos(var9)).subtract(var6.scale(Math.sin(var9)));
         double var13 = Math.toRadians(22.0 + 10.0 * Math.sin((double)var8));
         var12 = var12.scale(Math.cos(var13)).add(var5.scale(Math.sin(var13))).normalize();
         float var15 = Math.clamp(this.А西, 0.1F, 3.0F) * 1.1F;
         long var16 = System.nanoTime();
         this.Нч.removeIf(var2x -> var16 - var2x.createdAt >= var2x.lifetimeNanos);
         if (this.Нч.size() >= 8) {
            this.Нч.removeFirst();
         }

         this.Нч
            .add(
               new HitGlassEffects.GlassImpact(
                  var2.add(var5.scale(0.06 + (double)var15 * 0.18)),
                  var11,
                  var12,
                  var16,
                  (long)((double)Math.clamp(this.АБ, 100.0F, 2000.0F) * 1000000.0),
                  var15,
                  this.field_417__lGKLkqFQyqEcKX9y_qkpgKG1NL1RLoDEw_1ut9ea6,
                  var8,
                  var3
               )
            );
      }
   }

   public HitGlassEffects() {
      this.ЛА = сдф;
      this.гс = -12877066;
      this.лш = true;
      this.лц = false;
      this.АК = 0.75F;
      this.гх = -15361294;
      this.Нч = new ArrayList<>();
      this.field_417__rat3xA048wAx7Ufj_weaiqx = new HitGlassRenderer();
   }

   private static record GlassImpact(
      Vec3 position, Vec3 axisU, Vec3 axisV, long createdAt, long lifetimeNanos, float radius, HitGlassEffects.Style style, float seed, boolean critical
   ) {
   }

   public static enum Style {
      FRACTURE,
      LIQUID,
      LENS;
   }
}
