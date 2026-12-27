package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;
public final class TeleportConfirmationTracker {
   private static final long М = 200000000L;
   private static final long ч = 0L;
   private static final double 诶 = 0.0;
   private final Minecraft Н;
   private boolean field_39;
   private boolean к;
   private long п;
   private int ЕП;
   private Vec3 а;
   private Runnable с;
   private static final double Е1М = 0.5;
   private static final double Е1ч = 0.5;
   private static final long Е1п = 10L;
   private static final long Е1Ы = 200000000L;
   private static final double Е1诶 = 0.001;
   private static final double Е1Б = 0.001;
   private static final double Е1西 = 0.001;

   void йl() {
      this.йэ();
      this.а = null;
      this.к = false;
      this.п = 0L;
   }

   boolean method_31() {
      return this.field_39;
   }

   void йэ() {
      this.field_39 = false;
      this.с = null;
      this.ЕП++;
   }

   TeleportConfirmationTracker(Minecraft var1) {
      this.Н = var1;
   }

   boolean method_419__boolean() {
      return this.Н.player != null && this.а != null
         ? Math.abs(this.Н.player.getX() - this.а.x) <= 0.001
            && Math.abs(this.Н.player.getY() - this.а.y) <= 0.001
            && Math.abs(this.Н.player.getZ() - this.а.z) <= 0.001
         : false;
   }

   private void н(int var1) {
      if (this.field_39 && var1 == this.ЕП) {
         this.field_39 = false;
         Runnable var2 = this.с;
         this.с = null;
         if (this.method_419__boolean() && var2 != null) {
            var2.run();
         }
      }
   }

   boolean method_32(double var1, double var3, double var5, Runnable var7) {
      if (this.Н.player != null && !this.field_39 && this.method_39__boolean()) {
         double var8 = Math.floor(var1) + 0.5;
         double var10 = Math.floor(var5) + 0.5;
         this.а = new Vec3(var8, var3, var10);
         this.с = var7;
         this.field_39 = true;
         int var12 = ++this.ЕП;
         this.Н.player.setPos(var8, var3, var10);
         this.к = true;
         this.п = System.nanoTime();
         CompletableFuture.delayedExecutor(10L, TimeUnit.MILLISECONDS).execute(() -> this.Н.execute(() -> this.н(var12)));
         return true;
      } else {
         return false;
      }
   }

   boolean method_39__boolean() {
      return !this.к || System.nanoTime() - this.п >= 200000000L;
   }
}
