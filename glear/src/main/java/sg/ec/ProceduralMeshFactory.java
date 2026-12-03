package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import org.joml.Vector3f;

public final class ProceduralMeshFactory {
   private static final String Е7д = new String("type");
   private static final String Е7И = new String("type");
   private static final String Е79 = new String("fur");
   private static final String Е7к = new String("type");
   private static final String Е73 = new String("type");
   private static final String Е7衣 = new String("prism");
   private static final String Е7Х = new String("type");
   private static final String Е71 = new String("type");
   private static final String Е7н = new String("tube");
   private static final String Е7_ = new String("center");
   private static final String Е70 = new String("radii");
   private static final String Е7у = new String("region");
   private static final String Е7I = new String("region");
   private static final String Е7ы = new String("face");
   private static final String Е7ш = new String("face");
   private static final String Е7ц = new String("minLatitude");
   private static final String ЕlЕ = new String("minLatitude");
   private static final double ЕlЗ = -Math.PI / 2;
   private static final String ЕlН = new String("maxLatitude");
   private static final String ЕlЩ = new String("maxLatitude");
   private static final double Еlа = Math.PI / 2;
   private static final String Еlс = new String("uvBounds");
   private static final String Еlх = new String("uvBounds");
   private static final String Еl必 = new String("frontUv");
   private static final String ЕlП = new String("frontUv");
   private static final String Еlф = new String("rows");
   private static final String Еlл = new String("rows");
   private static final String ЕlД = new String("columns");
   private static final String ЕlШ = new String("columns");
   private static final double ЕlР = Math.PI * 2;
   private static final double Еlз = Math.PI * 2;
   private static final double Еlр = 2.0;
   private static final double ЕlГ = 0.25;
   private static final float Еlт = 0.5F;
   private static final float ЕlА = 0.47F;
   private static final float Еlг = 3.0F;
   private static final float ЕlЖ = 0.05F;
   private static final double ЕlЭ = Math.PI * 2;
   private static final float ЕlЙ = 0.9F;
   private static final float ЕlФ = 3.0F;
   private static final float ЕlЮ = 0.5F;
   private static final float Еlъ = 0.47F;
   private static final float ЕlЛ = 3.0F;
   private static final float ЕlO = 2.05F;
   private static final double ЕlТ = Math.PI / 2;
   private static final double ЕlЧ = Math.PI;
   private static final float Еlв = 0.9F;
   private static final float Еlж = 3.0F;
   private static final float Еlщ = 0.5F;
   private static final float Еl7 = 0.47F;
   private static final double Еll = Math.PI * 2;
   private static final String Еlо = new String("uvLongitudeWarp");
   private static final double ЕlЪ = Math.PI;
   private static final String Еlй = new String("uvLongitudeWarp");
   private static final float ЕlЯ = 0.5F;
   private static final float ЕlЦ = 0.47F;
   private static final double Еl4 = Math.PI / 2;
   private static final double Еlя = Math.PI;
   private static final float Еl5 = 16.0F;
   private static final float Еlэ = 16.0F;
   private static final float Еl2 = 16.0F;
   private static final double Еl6 = 2.0;
   private static final double Еl8 = 2.0;
   private static final String Еlю = new String("points");
   private static final String Еlм = new String("uvBounds");
   private static final String Еlь = new String("sides");
   private static final String Еlи = new String("sides");
   private static final float Еlе = 0.95F;
   private static final double ЕlМ = Math.PI;
   private static final double Еlч = 2.0;
   private static final float Еlп = 0.5F;
   private static final float ЕlЫ = 0.5F;
   private static final float Еl诶 = 16.0F;
   private static final float ЕlБ = 16.0F;
   private static final float Еl西 = 16.0F;
   private static final float ЕlК = 16.0F;
   private static final float Еl弟 = 16.0F;
   private static final float ЕlО = 16.0F;
   private static final float ЕlВ = 16.0F;
   private static final float ЕlЬ = 16.0F;
   private static final float ЕlУ = 16.0F;
   private static final float Еlб = 16.0F;
   private static final float ЕlС = 16.0F;
   private static final float Еlд = 16.0F;
   private static final String ЕlИ = new String("center");
   private static final String Еl9 = new String("radii");
   private static final String Еlк = new String("uvBounds");
   private static final String Еl3 = new String("topWidth");
   private static final String Еl衣 = new String("leanX");
   private static final float ЕlХ = 0.35F;
   private static final float Еl1 = 0.35F;
   private static final float Еlн = 0.35F;
   private static final float Еl_ = 0.35F;
   private static final float Еl0 = 16.0F;
   private static final float Еlу = 16.0F;
   private static final float ЕlI = 16.0F;

   private static MeshGeometry createPrism(JsonObject json) {
      JsonArray var1 = json.getAsJsonArray(ЕlИ);
      JsonArray var2 = json.getAsJsonArray(Еl9);
      JsonArray var3 = json.getAsJsonArray(Еlк);
      float var4 = var1.get(0).getAsFloat();
      float var5 = var1.get(1).getAsFloat();
      float var6 = var1.get(2).getAsFloat();
      float var7 = var2.get(0).getAsFloat();
      float var8 = var2.get(1).getAsFloat();
      float var9 = var2.get(2).getAsFloat();
      float var10 = json.get(Еl3).getAsFloat();
      float var11 = json.get(Еl衣).getAsFloat();
      float[][] var12 = new float[][]{
         {-var7, -var8, -var9},
         {var7, -var8, -var9},
         {var7, -var8, var9},
         {-var7, -var8, var9},
         {-var7 * var10 + var11, var8, -var9 * 0.35F},
         {var7 * var10 + var11, var8, -var9 * 0.35F},
         {var7 * var10 + var11, var8, var9 * 0.35F},
         {-var7 * var10 + var11, var8, var9 * 0.35F}
      };
      int[][] var13 = new int[][]{{0, 4, 5, 1}, {1, 5, 6, 2}, {2, 6, 7, 3}, {3, 7, 4, 0}, {4, 7, 6, 5}, {0, 1, 2, 3}};
      MeshFace[] var14 = new MeshFace[6];

      for (int var15 = 0; var15 < 6; var15++) {
         MeshVertex[] var16 = new MeshVertex[4];

         for (int var17 = 0; var17 < 4; var17++) {
            float[] var18 = var12[var13[var15][3 - var17]];
            float var19 = var3.get(var17 >= 2 ? 2 : 0).getAsFloat();
            float var20 = var3.get(var17 != 1 && var17 != 2 ? 3 : 1).getAsFloat();
            var16[var17] = new MeshVertex(-(var4 + var18[0]) / 16.0F, (var5 + var18[1]) / 16.0F, (var6 + var18[2]) / 16.0F, var19, var20);
         }

         MeshVector3 var31 = var16[0].position;
         MeshVector3 var32 = var16[1].position;
         MeshVector3 var33 = var16[2].position;
         float var34 = var32.x - var31.x;
         float var21 = var32.y - var31.y;
         float var22 = var32.z - var31.z;
         float var23 = var33.x - var31.x;
         float var24 = var33.y - var31.y;
         float var25 = var33.z - var31.z;
         float var26 = var21 * var25 - var22 * var24;
         float var27 = var22 * var23 - var34 * var25;
         float var28 = var34 * var24 - var21 * var23;
         float var29 = (float)Math.sqrt((double)(var26 * var26 + var27 * var27 + var28 * var28));
         var14[var15] = new MeshFace(var16, var26 / var29, var27 / var29, var28 / var29);
      }

      MeshGeometry var30 = new MeshGeometry(var7 * 2.0F, var8 * 2.0F, var9 * 2.0F);
      var30.faces = var14;
      return var30;
   }

   public static MeshGeometry create(JsonObject json) {
      if (json.has(Е7д) && json.get(Е7И).getAsString().equals(Е79)) {
         return FurMeshFactory.create(json);
      } else if (json.has(Е7к) && json.get(Е73).getAsString().equals(Е7衣)) {
         return createPrism(json);
      } else if (json.has(Е7Х) && json.get(Е71).getAsString().equals(Е7н)) {
         return createTube(json);
      } else {
         JsonArray var1 = json.getAsJsonArray(Е7_);
         JsonArray var2 = json.getAsJsonArray(Е70);
         float var3 = var1.get(0).getAsFloat();
         float var4 = var1.get(1).getAsFloat();
         float var5 = var1.get(2).getAsFloat();
         float var6 = var2.get(0).getAsFloat();
         float var7 = var2.get(1).getAsFloat();
         float var8 = var2.get(2).getAsFloat();
         int var9 = json.has(Е7у) ? json.get(Е7I).getAsInt() : 0;
         int var10 = json.has(Е7ы) ? json.get(Е7ш).getAsInt() : -1;
         double var11 = json.has(Е7ц) ? json.get(ЕlЕ).getAsDouble() : -Math.PI / 2;
         double var13 = json.has(ЕlН) ? json.get(ЕlЩ).getAsDouble() : Math.PI / 2;
         ArrayList<MeshFace> var15 = new ArrayList<>();
         JsonArray var16 = json.has(Еlс) ? json.getAsJsonArray(Еlх) : null;
         JsonArray var17 = json.has(Еl必) ? json.getAsJsonArray(ЕlП) : null;
         int var18 = json.has(Еlф) ? Math.clamp((long)json.get(Еlл).getAsInt(), 4, 64) : 24;
         int var19 = json.has(ЕlД) ? Math.clamp((long)json.get(ЕlШ).getAsInt(), 8, 96) : 40;

         for (int var20 = 0; var20 < var18; var20++) {
            for (int var21 = 0; var21 < var19; var21++) {
               double var22 = var11 + (var13 - var11) * (double)var20 / (double)var18;
               double var24 = var11 + (var13 - var11) * (double)(var20 + 1) / (double)var18;
               double var26 = (Math.PI * 2) * (double)var21 / (double)var19;
               double var28 = (Math.PI * 2) * (double)(var21 + 1) / (double)var19;
               boolean var30 = (var10 >= 0 || var17 != null) && Math.cos((var26 + var28) / 2.0) > 0.25;
               double[][] var31 = new double[][]{{var22, var26}, {var24, var26}, {var24, var28}, {var22, var28}};
               MeshVertex[] var32 = new MeshVertex[4];

               for (int var33 = 0; var33 < 4; var33++) {
                  double var34 = var31[var33][0];
                  double var36 = var31[var33][1];
                  float var38 = (float)(Math.cos(var34) * Math.sin(var36));
                  float var39 = (float)Math.sin(var34);
                  float var40 = (float)(-Math.cos(var34) * Math.cos(var36));
                  float var41 = var30
                     ? ((float)(var10 % 3) + 0.5F + var38 * 0.47F) / 3.0F
                     : ((float)var9 + 0.05F + (float)(var36 / (Math.PI * 2)) * 0.9F) / 3.0F;
                  float var42 = var30 ? ((float)(var10 / 3) + 0.5F - var39 * 0.47F) / 3.0F : (2.05F + (float)(((Math.PI / 2) - var34) / Math.PI) * 0.9F) / 3.0F;
                  if (var16 != null) {
                     JsonArray var43 = var30 && var17 != null ? var17 : var16;
                     float var44 = var30 && var17 != null ? 0.5F + var38 * 0.47F : (float)(var36 / (Math.PI * 2));
                     if (json.has(Еlо) && (!var30 || var17 == null)) {
                        var44 += (float)Math.sin((double)(var44 * 2.0F) * Math.PI) * json.get(Еlй).getAsFloat();
                     }

                     float var45 = var30 && var17 != null ? 0.5F - var39 * 0.47F : (float)(((Math.PI / 2) - var34) / Math.PI);
                     var41 = var43.get(0).getAsFloat() + var44 * (var43.get(2).getAsFloat() - var43.get(0).getAsFloat());
                     var42 = var43.get(1).getAsFloat() + var45 * (var43.get(3).getAsFloat() - var43.get(1).getAsFloat());
                  }

                  var32[var33] = new MeshVertex(-(var3 + var6 * var38) / 16.0F, (var4 + var7 * var39) / 16.0F, (var5 + var8 * var40) / 16.0F, var41, var42);
                  float var52 = -var38 / var6;
                  float var53 = var39 / var7;
                  float var54 = var40 / var8;
                  float var46 = 1.0F / (float)Math.sqrt((double)(var52 * var52 + var53 * var53 + var54 * var54));
                  var32[var33].normal = new MeshVector3(var52 * var46, var53 * var46, var54 * var46);
               }

               double var48 = (var22 + var24) / 2.0;
               double var35 = (var26 + var28) / 2.0;
               float var37 = (float)(-Math.cos(var48) * Math.sin(var35) / (double)var6);
               float var49 = (float)(Math.sin(var48) / (double)var7);
               float var50 = (float)(-Math.cos(var48) * Math.cos(var35) / (double)var8);
               float var51 = (float)Math.sqrt((double)(var37 * var37 + var49 * var49 + var50 * var50));
               var15.add(new MeshFace(new MeshVertex[]{var32[0], var32[3], var32[2], var32[1]}, var37 / var51, var49 / var51, var50 / var51));
            }
         }

         MeshGeometry var47 = new MeshGeometry(var6 * 2.0F, var7 * 2.0F, var8 * 2.0F);
         var47.faces = var15.toArray(MeshFace[]::new);
         return var47;
      }
   }

   private static MeshGeometry createTube(JsonObject json) {
      JsonArray var1 = json.getAsJsonArray(Еlю);
      JsonArray var2 = json.getAsJsonArray(Еlм);
      int var3 = json.has(Еlь) ? Math.clamp((long)json.get(Еlи).getAsInt(), 6, 24) : 10;
      Vector3f[][] var4 = new Vector3f[var1.size()][var3];

      for (int var5 = 0; var5 < var1.size(); var5++) {
         JsonArray var6 = var1.get(var5).getAsJsonArray();
         JsonArray var7 = var1.get(Math.max(0, var5 - 1)).getAsJsonArray();
         JsonArray var8 = var1.get(Math.min(var1.size() - 1, var5 + 1)).getAsJsonArray();
         Vector3f var9 = new Vector3f(
               var8.get(0).getAsFloat() - var7.get(0).getAsFloat(),
               var8.get(1).getAsFloat() - var7.get(1).getAsFloat(),
               var8.get(2).getAsFloat() - var7.get(2).getAsFloat()
            )
            .normalize();
         Vector3f var10 = Math.abs(var9.y) > 0.95F ? new Vector3f(1.0F, 0.0F, 0.0F) : new Vector3f(0.0F, 1.0F, 0.0F);
         Vector3f var11 = new Vector3f(var9).cross(var10).normalize();
         var10 = new Vector3f(var11).cross(var9).normalize();
         float var12 = var6.get(3).getAsFloat();

         for (int var13 = 0; var13 < var3; var13++) {
            double var14 = (double)var13 * Math.PI * 2.0 / (double)var3;
            var4[var5][var13] = new Vector3f(var6.get(0).getAsFloat(), var6.get(1).getAsFloat(), var6.get(2).getAsFloat())
               .add(new Vector3f(var11).mul((float)Math.cos(var14) * var12))
               .add(new Vector3f(var10).mul((float)Math.sin(var14) * var12));
         }
      }

      ArrayList<MeshFace> var17 = new ArrayList<>();
      float var18 = (var2.get(0).getAsFloat() + var2.get(2).getAsFloat()) * 0.5F;
      float var19 = (var2.get(1).getAsFloat() + var2.get(3).getAsFloat()) * 0.5F;

      for (int var20 = 0; var20 < var4.length - 1; var20++) {
         for (int var22 = 0; var22 < var3; var22++) {
            int var24 = (var22 + 1) % var3;
            Vector3f var25 = var4[var20][var22];
            Vector3f var26 = var4[var20 + 1][var22];
            Vector3f var27 = var4[var20 + 1][var24];
            Vector3f var28 = var4[var20][var24];
            Vector3f var15 = new Vector3f(var26).sub(var25).cross(new Vector3f(var27).sub(var25)).normalize();
            MeshVertex[] var16 = new MeshVertex[]{
               new MeshVertex(-var25.x / 16.0F, var25.y / 16.0F, var25.z / 16.0F, var18, var19),
               new MeshVertex(-var28.x / 16.0F, var28.y / 16.0F, var28.z / 16.0F, var18, var19),
               new MeshVertex(-var27.x / 16.0F, var27.y / 16.0F, var27.z / 16.0F, var18, var19),
               new MeshVertex(-var26.x / 16.0F, var26.y / 16.0F, var26.z / 16.0F, var18, var19)
            };
            var17.add(new MeshFace(var16, -var15.x, var15.y, var15.z));
         }
      }

      MeshGeometry var21 = new MeshGeometry(1.0F, 1.0F, 1.0F);
      var21.faces = var17.toArray(MeshFace[]::new);
      return var21;
   }

   private ProceduralMeshFactory() {
   }
}
