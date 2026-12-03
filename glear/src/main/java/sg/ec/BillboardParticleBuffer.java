package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.lwjgl.system.MemoryUtil;

public final class BillboardParticleBuffer {
   public static final int VERTEX_STRIDE = 24;
   private static final float ф2 = 0.0F;
   private static final boolean сз = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN;
   private final Matrix4f Т = new Matrix4f();
   private final Matrix4f Ч = new Matrix4f();
   private final Quaternionf З = new Quaternionf();
   private final Quaternionf field_41d__Quaternionf_ach2vc = new Quaternionf();
   private final Quaternionf Щ = new Quaternionf();
   private ByteBuffer field_41d__ByteBuffer_1l6ybqo;
   private long Щ8;
   private int ф5;
   private float ф6 = 1.0F;
   private float ф8;
   private static final float сА9 = (float) (Math.PI / 180.0);
   private static final float сАк = (float) (Math.PI / 180.0);
   private static final float сА3 = (float) (Math.PI / 180.0);
   private static final float сА衣 = 0.5F;
   private static final int сАХ = -16711936;
   private static final long сА1 = 4L;
   private static final long сАн = 8L;
   private static final long сА_ = 12L;
   private static final long сА0 = 16L;
   private static final long сАу = 20L;

   public float rotationSin() {
      return this.ф8;
   }

   public void setRotationDegrees(float var1) {
      if (var1 == 0.0F) {
         this.ф6 = 1.0F;
         this.ф8 = 0.0F;
      } else {
         this.Щ.rotationZ(var1 * (float) (Math.PI / 180.0));
         this.ф6 = this.Щ.w * this.Щ.w - this.Щ.z * this.Щ.z;
         this.ф8 = 2.0F * this.Щ.z * this.Щ.w;
      }
   }

   public float rotationCos() {
      return this.ф6;
   }

   public void begin(Matrix4f var1, float var2, float var3, int var4) {
      int var5 = Math.multiplyExact(var4, 96);
      if (this.field_41d__ByteBuffer_1l6ybqo == null || this.field_41d__ByteBuffer_1l6ybqo.capacity() < var5) {
         int var6 = this.field_41d__ByteBuffer_1l6ybqo == null ? 4096 : this.field_41d__ByteBuffer_1l6ybqo.capacity();

         while (var6 < var5) {
            var6 = Math.multiplyExact(var6, 2);
         }

         this.field_41d__ByteBuffer_1l6ybqo = ByteBuffer.allocateDirect(var6).order(ByteOrder.nativeOrder());
         this.Щ8 = MemoryUtil.memAddress(this.field_41d__ByteBuffer_1l6ybqo);
      }

      this.field_41d__ByteBuffer_1l6ybqo.clear();
      this.ф5 = 0;
      this.Т.set(var1);
      this.Ч
         .set(var1)
         .rotate(this.З.rotationY(-var2 * (float) (Math.PI / 180.0)))
         .rotate(this.field_41d__Quaternionf_ach2vc.rotationX(var3 * (float) (Math.PI / 180.0)));
   }

   public void appendQuad(double var1, double var3, double var5, float var7, float var8, float var9, int var10) {
      if (this.field_41d__ByteBuffer_1l6ybqo.capacity() - this.ф5 < 96) {
         throw new BufferOverflowException();
      } else {
         float var11 = (float)var1;
         float var12 = (float)var3;
         float var13 = (float)var5;
         float var14 = this.Т.m00() * var11 + this.Т.m10() * var12 + this.Т.m20() * var13 + this.Т.m30();
         float var15 = this.Т.m01() * var11 + this.Т.m11() * var12 + this.Т.m21() * var13 + this.Т.m31();
         float var16 = this.Т.m02() * var11 + this.Т.m12() * var12 + this.Т.m22() * var13 + this.Т.m32();
         float var17 = var7 * 0.5F;
         float var18 = (this.Ч.m00() * var8 + this.Ч.m10() * var9) * var17;
         float var19 = (this.Ч.m01() * var8 + this.Ч.m11() * var9) * var17;
         float var20 = (this.Ч.m02() * var8 + this.Ч.m12() * var9) * var17;
         float var21 = (this.Ч.m10() * var8 - this.Ч.m00() * var9) * var17;
         float var22 = (this.Ч.m11() * var8 - this.Ч.m01() * var9) * var17;
         float var23 = (this.Ч.m12() * var8 - this.Ч.m02() * var9) * var17;
         int var24 = var10 & -16711936 | var10 >>> 16 & 0xFF | (var10 & 0xFF) << 16;
         if (!сз) {
            var24 = Integer.reverseBytes(var24);
         }

         this.writeVertex(var14 - var18 - var21, var15 - var19 - var22, var16 - var20 - var23, 0.0F, 0.0F, var24);
         this.writeVertex(var14 - var18 + var21, var15 - var19 + var22, var16 - var20 + var23, 0.0F, 1.0F, var24);
         this.writeVertex(var14 + var18 + var21, var15 + var19 + var22, var16 + var20 + var23, 1.0F, 1.0F, var24);
         this.writeVertex(var14 + var18 - var21, var15 + var19 - var22, var16 + var20 - var23, 1.0F, 0.0F, var24);
      }
   }

   public ByteBuffer vertices() {
      return this.field_41d__ByteBuffer_1l6ybqo.position(0).limit(this.ф5);
   }

   private void writeVertex(float var1, float var2, float var3, float var4, float var5, int var6) {
      long var7 = this.Щ8 + (long)this.ф5;
      MemoryUtil.memPutFloat(var7, var1);
      MemoryUtil.memPutFloat(var7 + 4L, var2);
      MemoryUtil.memPutFloat(var7 + 8L, var3);
      MemoryUtil.memPutFloat(var7 + 12L, var4);
      MemoryUtil.memPutFloat(var7 + 16L, var5);
      MemoryUtil.memPutInt(var7 + 20L, var6);
      this.ф5 += 24;
   }
}
