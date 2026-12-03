package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import org.joml.Vector3f;

public final class ExtrudedSpriteModelPart extends TexturedModelPart {
   private static final float НМ3 = -1.0F;
   private static final float НМ衣 = 0.5F;
   private static final float НМХ = 0.5F;
   private static final float НМ1 = -1.0F;
   private static final float НМн = -1.0F;

   public static ExtrudedSpriteModelPart create(
      float x, float y, float z, int width, int height, int textureU, int textureV, int textureWidth, int textureHeight
   ) {
      return new ExtrudedSpriteModelPart(
         x, y, z, width, height, (float)textureU, (float)textureV, (float)(textureU + width), (float)(textureV + height), textureWidth, textureHeight
      );
   }

   private ExtrudedSpriteModelPart(
      float x, float y, float z, int width, int height, float u0, float v0, float u1, float v1, int textureWidth, int textureHeight
   ) {
      super(textureWidth, textureHeight, 0, 0);
      float var12 = x;
      float var13 = x + (float)width;
      float var14 = y;
      float var15 = y + (float)height;
      float var16 = z;
      float var17 = z + 1.0F;
      this.addFace(x, y, z, var13, var15, z, u0, v0, u1, v1, new Vector3f(0.0F, 0.0F, -1.0F), false);
      this.addFace(x, var15, var17, var13, y, var17, u0, v1, u1, v0, new Vector3f(0.0F, 0.0F, 1.0F), false);
      float var18 = 0.5F * (u0 - u1) / (float)width;
      float var19 = 0.5F * (v0 - v1) / (float)height;

      for (int var20 = 0; var20 < width; var20++) {
         float var21 = var12 + (float)var20;
         float var22 = u0 + (u1 - u0) * ((float)var20 / (float)width) - var18;
         this.addFace(var21, var14, var16, var21, var15, var17, var22, v0, var22, v1, new Vector3f(-1.0F, 0.0F, 0.0F), false);
      }

      for (int var23 = 0; var23 < width; var23++) {
         float var26 = u0 + (u1 - u0) * ((float)var23 / (float)width) - var18;
         float var29 = var12 + (float)(var23 + 1);
         this.addFace(var29, var15, var16, var29, var14, var17, var26, v1, var26, v0, new Vector3f(1.0F, 0.0F, 0.0F), false);
      }

      for (int var24 = 0; var24 < height; var24++) {
         float var27 = v0 + (v1 - v0) * ((float)var24 / (float)height) - var19;
         float var30 = var14 + (float)(var24 + 1);
         this.addFace(var12, var30, var16, var13, var30, var17, u0, var27, u1, var27, new Vector3f(0.0F, 1.0F, 0.0F), true);
      }

      for (int var25 = 0; var25 < height; var25++) {
         float var28 = var14 + (float)var25;
         float var31 = v0 + (v1 - v0) * ((float)var25 / (float)height) - var19;
         this.addFace(var13, var28, var16, var12, var28, var17, u1, var31, u0, var31, new Vector3f(0.0F, -1.0F, 0.0F), true);
      }
   }

   private void addFace(float x0, float y0, float z0, float x1, float y1, float z1, float u0, float v0, float u1, float v1, Vector3f normal, boolean horizontal) {
      float[][] var13 = new float[][]{{x1, y0, z0}, {x0, y0, horizontal ? z0 : z1}, {x0, y1, z1}, {x1, y1, horizontal ? z1 : z0}};
      this.addQuad(var13, u0, v0, u1, v1, normal);
   }
}
