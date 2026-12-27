package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
public final class MessengerAnimationContext implements MessengerPanel.Painter {
   private final Map<String, MessengerAnimationContext.AnimationEntry> ЗТ = new HashMap<>();
   private final ArrayDeque<MessengerAnimationContext.Transform> Д = new ArrayDeque<>();
   private final ArrayDeque<MessengerAnimationContext.ClipRect> Ш = new ArrayDeque<>();
   private MessengerPanel.Painter Н;
   private MessengerAnimationContext.Transform З = new MessengerAnimationContext.Transform(0.0F, 0.0F, 1.0F, true);
   private long Щ0;
   private long Щу;
   private long ЩI;
   private float л8;
   private static final float х诶з = 0.25F;
   private static final float х诶р = 1.0E9F;
   private static final float х诶Г = 0.001F;
   private static final float х诶т = 0.08F;
   private static final int х诶А = 16777215;
   private static final long х诶г = 10000000000L;

   void м(String var1, float var2) {
      MessengerAnimationContext.AnimationEntry var3 = new MessengerAnimationContext.AnimationEntry(var2);
      var3.сШ = this.Щу;
      this.ЗТ.put(var1, var3);
   }

   void б(MessengerPanel.Painter var1) {
      this.Н = var1;
      this.Щу = System.nanoTime();
      this.л8 = this.ЩI == 0L ? 0.0F : Math.min(0.25F, (float)(this.Щу - this.ЩI) / 1.0E9F);
      this.ЩI = this.Щу;
      this.Щ0++;
      this.Д.clear();
      this.Ш.clear();
      this.З = new MessengerAnimationContext.Transform(0.0F, 0.0F, 1.0F, true);
      this.ЗТ.entrySet().removeIf(var1x -> this.Щу - var1x.getValue().сШ > 10000000000L);
   }

   @Override
   public void ю(float var1, float var2, float var3, float var4) {
      float var5 = this.ъс(var1);
      float var6 = this.ъщ(var2);
      float var7 = var5 + var3;
      float var8 = var6 + var4;
      if (!this.Ш.isEmpty()) {
         MessengerAnimationContext.ClipRect var9 = this.Ш.peek();
         var5 = Math.max(var5, var9.x);
         var6 = Math.max(var6, var9.y);
         var7 = Math.min(var7, var9.right);
         var8 = Math.min(var8, var9.bottom);
      }

      this.Ш.push(new MessengerAnimationContext.ClipRect(var5, var6, var7, var8));
      this.Н.ю(var5, var6, Math.max(0.0F, var7 - var5), Math.max(0.0F, var8 - var6));
   }

   @Override
   public String method_36_425(String var1) {
      return this.Н.method_36_425(var1);
   }

   @Override
   public void Чб() {
      this.Н.Чб();
   }

   @Override
   public void а(float var1, float var2, float var3, int var4) {
      this.Н.Ч(this.ъс(0.0F), this.ъщ(0.0F), var1, var2, var3, this.Ь(var4));
   }

   @Override
   public void р(float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      this.Н.р(this.ъс(var1), this.ъщ(var2), var3, var4, var5, var6, this.Ь(var7));
   }

   float ъс(float var1) {
      return var1 + this.З.x;
   }

   @Override
   public void ъ(String var1, float var2, float var3, float var4, float var5) {
      this.Н.Ъ(var1, this.ъс(var2), this.ъщ(var3), var4, var5, this.З.alpha);
   }

   private int Ь(int var1) {
      return var1 & 16777215 | Math.round((float)(var1 >>> 24) * this.З.alpha) << 24;
   }

   @Override
   public float В(String var1, float var2, int var3) {
      return this.Н.В(var1, var2, var3);
   }

   float м(String var1, float var2, float var3, float var4) {
      MessengerAnimationContext.AnimationEntry var5 = this.ЗТ.computeIfAbsent(var1, var1x -> new MessengerAnimationContext.AnimationEntry(var3));
      var5.сШ = this.Щу;
      if (var5.сД != this.Щ0) {
         var5.Д1 = var5.Д1 + (var2 - var5.Д1) * (1.0F - (float)Math.exp((double)(-var4 * this.л8)));
         if (Math.abs(var2 - var5.Д1) < 0.001F) {
            var5.Д1 = var2;
         }

         var5.сД = this.Щ0;
      }

      return var5.Д1;
   }

   @Override
   public void а(String var1, float var2, float var3, float var4, int var5, int var6) {
      this.Н.а(var1, this.ъс(var2), this.ъщ(var3), var4, var5, this.Ь(var6));
   }

   @Override
   public void ъ(int var1, float var2, float var3, float var4) {
      this.Н.ъ(var1, this.ъс(var2), this.ъщ(var3), var4, this.З.alpha);
   }

   void ХЕ() {
      this.З = this.Д.pop();
   }

   void б(float var1, float var2, float var3, boolean var4) {
      this.Д.push(this.З);
      this.З = new MessengerAnimationContext.Transform(
         this.З.x + var1, this.З.y + var2, this.З.alpha * Math.clamp(var3, 0.0F, 1.0F), this.З.interactive && var4
      );
   }

   float ъщ(float var1) {
      return var1 + this.З.y;
   }

   @Override
   public void х(float var1, float var2, float var3, float var4, float var5, int var6) {
      this.Н.х(this.ъс(var1), this.ъщ(var2), var3, var4, var5, this.Ь(var6));
   }

   @Override
   public void ЧЛ() {
      this.Ш.pop();
      this.Н.ЧЛ();
   }

   MessengerPanel.HitRegion б(MessengerPanel.HitRegion var1) {
      if (this.З.interactive && !(this.З.alpha < 0.08F)) {
         float var2 = var1.x() + this.З.x;
         float var3 = var1.y() + this.З.y;
         float var4 = var2 + var1.width();
         float var5 = var3 + var1.height();
         if (!this.Ш.isEmpty()) {
            MessengerAnimationContext.ClipRect var6 = this.Ш.peek();
            var2 = Math.max(var2, var6.x);
            var3 = Math.max(var3, var6.y);
            var4 = Math.min(var4, var6.right);
            var5 = Math.min(var5, var6.bottom);
         }

         return var4 > var2 && var5 > var3
            ? new MessengerPanel.HitRegion(var2, var3, var4 - var2, var5 - var3, var1.action(), var1.item(), var1.secondary(), var1.argument())
            : null;
      } else {
         return null;
      }
   }

   @Override
   public void Э(float var1, float var2, float var3, float var4, float var5, float var6) {
      this.Н.Й(this.ъс(var1), this.ъщ(var2), var3, var4, var5, var6, this.З.alpha);
   }

   private static final class AnimationEntry {
      private float Д1;
      private long сД = -1L;
      private long сШ;
      private static final long ЩOO = -1L;

      private AnimationEntry(float var1) {
         this.Д1 = var1;
      }
   }

   private static record ClipRect(float x, float y, float right, float bottom) {
   }

   private static record Transform(float x, float y, float alpha, boolean interactive) {
   }
}
