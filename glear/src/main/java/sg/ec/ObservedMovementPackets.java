package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;

public final class ObservedMovementPackets {
   private static final Object Й = new Object();
   private static final Map<Connection, ObservedMovementPackets.MutableState> ЕЖ = new WeakHashMap<>();

   private static boolean Е(float var0, float var1) {
      return Float.isFinite(var0) && Float.isFinite(var1);
   }

   public static void ш(Connection var0, Packet<?> var1) {
      if (var0 != null && var1 instanceof ServerboundMovePlayerPacket var2) {
         synchronized (Й) {
            ObservedMovementPackets.MutableState var4 = ЕЖ.computeIfAbsent(var0, var0x -> new ObservedMovementPackets.MutableState());
            var4.Щб++;
            var4.си = true;
            var4.се = var2.isOnGround();
            var4.сМ = var2.horizontalCollision();
            if (var2.hasPosition()) {
               double var5 = var4.сю ? var4.Щж : 0.0;
               double var7 = var4.сю ? var4.Щщ : 0.0;
               double var9 = var4.сю ? var4.Щ7 : 0.0;
               double var11 = var2.getX(var5);
               double var13 = var2.getY(var7);
               double var15 = var2.getZ(var9);
               var4.с8 = true;
               var4.ЩЬ++;
               var4.Щж = var11;
               var4.Щщ = var13;
               var4.Щ7 = var15;
               var4.сю = ч(var11, var13, var15);
            }

            if (var2.hasRotation()) {
               float var19 = var4.сь ? var4.лт : 0.0F;
               float var6 = var4.сь ? var4.лА : 0.0F;
               float var20 = var2.getYRot(var19);
               float var8 = var2.getXRot(var6);
               var4.см = true;
               var4.ЩУ++;
               var4.лт = var20;
               var4.лА = var8;
               var4.сь = Е(var20, var8);
            }
         }
      }
   }

   private static boolean ч(double var0, double var2, double var4) {
      return Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4);
   }

   public static ObservedMovementPackets.Observation ш(ObservedMovementPackets.Snapshot var0) {
      if (var0 == null) {
         return new ObservedMovementPackets.Observation(0.0, 0.0, 0.0, false, 0.0F, 0.0F, false, false, false, false, false, false, false, false);
      } else {
         Connection var1 = var0.connection();
         if (var1 == null) {
            return new ObservedMovementPackets.Observation(
               var0.x(),
               var0.y(),
               var0.z(),
               var0.positionKnown(),
               var0.yaw(),
               var0.pitch(),
               var0.rotationKnown(),
               var0.groundKnown(),
               var0.onGround(),
               var0.horizontalCollision(),
               false,
               false,
               false,
               false
            );
         } else {
            synchronized (Й) {
               ObservedMovementPackets.MutableState var3 = ЕЖ.get(var1);
               return var3 == null
                  ? new ObservedMovementPackets.Observation(
                     var0.x(),
                     var0.y(),
                     var0.z(),
                     var0.positionKnown(),
                     var0.yaw(),
                     var0.pitch(),
                     var0.rotationKnown(),
                     var0.groundKnown(),
                     var0.onGround(),
                     var0.horizontalCollision(),
                     false,
                     false,
                     false,
                     var1.isConnected()
                  )
                  : new ObservedMovementPackets.Observation(
                     var3.Щж,
                     var3.Щщ,
                     var3.Щ7,
                     var3.сю,
                     var3.лт,
                     var3.лА,
                     var3.сь,
                     var3.си,
                     var3.се,
                     var3.сМ,
                     var3.Щб != var0.movementRevision(),
                     var3.ЩЬ != var0.positionRevision(),
                     var3.ЩУ != var0.lookRevision(),
                     var1.isConnected()
                  );
            }
         }
      }
   }

   private ObservedMovementPackets() {
   }

   public static ObservedMovementPackets.Snapshot ш(Connection var0, double var1, double var3, double var5, float var7, float var8, boolean var9, boolean var10) {
      if (var0 == null) {
         boolean var15 = ч(var1, var3, var5);
         boolean var16 = Е(var7, var8);
         return new ObservedMovementPackets.Snapshot(null, 0L, 0L, 0L, var1, var3, var5, var15, var7, var8, var16, true, var9, var10);
      } else {
         synchronized (Й) {
            ObservedMovementPackets.MutableState var12 = ЕЖ.computeIfAbsent(var0, var0x -> new ObservedMovementPackets.MutableState());
            if (!var12.с8 && ч(var1, var3, var5)) {
               var12.с8 = true;
               var12.сю = true;
               var12.Щж = var1;
               var12.Щщ = var3;
               var12.Щ7 = var5;
            }

            if (!var12.см && Е(var7, var8)) {
               var12.см = true;
               var12.сь = true;
               var12.лт = var7;
               var12.лА = var8;
            }

            if (!var12.си) {
               var12.си = true;
               var12.се = var9;
               var12.сМ = var10;
            }

            return new ObservedMovementPackets.Snapshot(
               var0, var12.Щб, var12.ЩЬ, var12.ЩУ, var12.Щж, var12.Щщ, var12.Щ7, var12.сю, var12.лт, var12.лА, var12.сь, var12.си, var12.се, var12.сМ
            );
         }
      }
   }

   private static final class MutableState {
      private boolean с8;
      private boolean сю;
      private double Щж;
      private double Щщ;
      private double Щ7;
      private long ЩЬ;
      private boolean см;
      private boolean сь;
      private float лт;
      private float лА;
      private long ЩУ;
      private boolean си;
      private boolean се;
      private boolean сМ;
      private long Щб;
   }

   public static record Observation(
      double x,
      double y,
      double z,
      boolean positionKnown,
      float yaw,
      float pitch,
      boolean rotationKnown,
      boolean groundKnown,
      boolean onGround,
      boolean horizontalCollision,
      boolean movementObserved,
      boolean positionObserved,
      boolean lookObserved,
      boolean connectionOpen
   ) {
      public boolean usableRotation() {
         return this.rotationKnown && this.connectionOpen;
      }
   }

   public static record Snapshot(
      Connection connection,
      long movementRevision,
      long positionRevision,
      long lookRevision,
      double x,
      double y,
      double z,
      boolean positionKnown,
      float yaw,
      float pitch,
      boolean rotationKnown,
      boolean groundKnown,
      boolean onGround,
      boolean horizontalCollision
   ) {
   }
}
