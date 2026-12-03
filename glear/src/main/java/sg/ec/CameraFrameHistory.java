package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaterniond;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public final class CameraFrameHistory {
   public static final long FRAME_INTERVAL_NANOS = 16666666L;
   private static final long хо = 0L;
   private static final int зы = 0;
   private final CameraFrameHistory.Frame[] field_417__CameraFrameHistory_Frame_15kz8xuArray1 = new CameraFrameHistory.Frame[128];
   private final CameraFrameHistory.Frame frame = new CameraFrameHistory.Frame();
   private final Matrix4f п = new Matrix4f();
   private int зш;
   private int зц;
   private static final long аеХ = 250000000L;
   private static final double ае1 = 64.0;
   private static final long аен = 16666666L;
   private static final float ае_ = 180.0F;
   private static final float ае0 = 360.0F;
   private static final float аеу = 360.0F;

   public boolean recordFrame(long var1, Matrix4fc var3, Matrix4fc var4, double var5, double var7, double var9, float var11, float var12) {
      if (var3.isFinite()
         && var4.isFinite()
         && Double.isFinite(var5)
         && Double.isFinite(var7)
         && Double.isFinite(var9)
         && Float.isFinite(var11)
         && Float.isFinite(var12)) {
         if (this.зц > 0) {
            CameraFrameHistory.Frame var13 = this.frameAt(this.зц - 1);
            if (var1 <= var13.Н5 || var1 - var13.Н5 > 250000000L || var13.field_417__Vector3d_j3d7pw.distanceSquared(var5, var7, var9) > 64.0) {
               this.clear();
            }
         }

         int var22 = (this.зш + this.зц) % 128;
         CameraFrameHistory.Frame sx = this.field_417__CameraFrameHistory_Frame_15kz8xuArray1[var22];
         if (sx == null) {
            this.field_417__CameraFrameHistory_Frame_15kz8xuArray1[var22] = sx = new CameraFrameHistory.Frame();
         }

         sx.Н5 = var1;
         sx.Ф.set(var3);
         var4.getNormalizedRotation(sx.field_417__Quaterniond_ach2va);
         sx.field_417__Vector3d_j3d7pw.set(var5, var7, var9);
         sx.必Ф = var11;
         sx.必Ю = var12;
         if (this.зц == 128) {
            this.зш = (this.зш + 1) % 128;
         } else {
            this.зц++;
         }

         if (this.зц < 2) {
            return false;
         } else {
            long sxx;
            for (sxx = var1 - 16666666L; this.зц > 2 && this.frameAt(1).Н5 <= sxx; this.зц--) {
               this.зш = (this.зш + 1) % 128;
            }

            CameraFrameHistory.Frame sxxx = this.frameAt(0);
            CameraFrameHistory.Frame sxxxx = this.frameAt(1);
            double sxxxxx = Math.clamp((double)(sxx - sxxx.Н5) / (double)(sxxxx.Н5 - sxxx.Н5), 0.0, 1.0);
            sxxx.Ф.lerp(sxxxx.Ф, (float)sxxxxx, this.frame.Ф);
            sxxx.field_417__Quaterniond_ach2va.slerp(sxxxx.field_417__Quaterniond_ach2va, sxxxxx, this.frame.field_417__Quaterniond_ach2va).normalize();
            this.frame.field_417__Quaterniond_ach2va.get(this.п);
            sxxx.field_417__Vector3d_j3d7pw.lerp(sxxxx.field_417__Vector3d_j3d7pw, sxxxxx, this.frame.field_417__Vector3d_j3d7pw);
            float sxxxxxx = sxxxx.必Ф - sxxx.必Ф;
            sxxxxxx -= (float)Math.floor((double)((sxxxxxx + 180.0F) / 360.0F)) * 360.0F;
            this.frame.必Ф = sxxx.必Ф + sxxxxxx * (float)sxxxxx;
            this.frame.必Ю = sxxx.必Ю + (sxxxx.必Ю - sxxx.必Ю) * (float)sxxxxx;
            return true;
         }
      } else {
         this.clear();
         return false;
      }
   }

   public Matrix4fc interpolatedMatrix() {
      return this.frame.Ф;
   }

   public Matrix4fc interpolatedRotation() {
      return this.п;
   }

   public void clear() {
      this.зш = 0;
      this.зц = 0;
   }

   private CameraFrameHistory.Frame frameAt(int var1) {
      return this.field_417__CameraFrameHistory_Frame_15kz8xuArray1[(this.зш + var1) % 128];
   }

   public Vector3dc interpolatedPosition() {
      return this.frame.field_417__Vector3d_j3d7pw;
   }

   public float interpolatedYaw() {
      return this.frame.必Ф;
   }

   public float interpolatedPitch() {
      return this.frame.必Ю;
   }

   private static final class Frame {
      private long Н5;
      private final Matrix4f Ф = new Matrix4f();
      private final Quaterniond field_417__Quaterniond_ach2va = new Quaterniond();
      private final Vector3d field_417__Vector3d_j3d7pw = new Vector3d();
      private float 必Ф;
      private float 必Ю;
   }
}
