package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Random;
import org.joml.Vector3f;

public final class FurMeshFactory {
   private static final String field_33_43c = new String("center");
   private static final String field_33_44c = new String("radii");
   private static final String field_33_438 = new String("uvBounds");
   private static final String field_33_435 = new String("count");
   private static final String field_33_41c = new String("length");
   private static final String field_33_447 = new String("width");
   private static final String field_33_43f = new String("faceClearance");
   private static final String field_33_42b = new String("faceClearance");
   private static final String field_33_8bf6 = new String("seed");
   private static final String field_33_411 = new String("seed");
   private static final long field_33_897f = 27L;
   private static final double field_33_41a = Math.PI;
   private static final double field_33_5f1f = 2.0;
   private static final double field_33_41e = 2.0;
   private static final float field_33_412 = -0.48F;
   private static final float field_33_42c = 0.77F;
   private static final float field_33_423 = 0.62F;
   private static final float field_33_431 = -0.7F;
   private static final float field_33_421 = 0.45F;
   private static final float field_33_434 = 0.75F;
   private static final float field_33_418 = 0.5F;
   private static final float field_33_39 = 0.7F;
   private static final float field_33_43a = -1.0F;
   private static final float field_33_33 = 0.001F;
   private static final float field_33_8863 = 0.001F;
   private static final float field_33_425 = 0.4F;
   private static final float field_33_31 = 0.8F;
   private static final float field_33_43d = 0.9F;
   private static final double field_33_5f = Math.PI * 2;
   private static final String field_33_30 = new String("uvLongitudeWarp");
   private static final double field_33_443 = Math.PI;
   private static final String field_33_49 = new String("uvLongitudeWarp");
   private static final double field_33_44b = Math.PI / 2;
   private static final double field_33_448 = Math.PI;
   private static final float field_33_446 = 0.5F;
   private static final float 衣Е = 0.05F;
   private static final float 衣З = 0.05F;
   private static final float 衣Н = 16.0F;
   private static final float 衣Щ = 16.0F;
   private static final float 衣а = 16.0F;
   private static final float 衣с = -6.0E-4F;
   private static final float 衣х = 6.0E-4F;
   private static final float 衣必 = -0.002F;

   private FurMeshFactory() {
   }

   public static MeshGeometry create(JsonObject json) {
      JsonArray var1 = json.getAsJsonArray(field_33_43c);
      JsonArray var2 = json.getAsJsonArray(field_33_44c);
      JsonArray var3 = json.getAsJsonArray(field_33_438);
      float var4 = var1.get(0).getAsFloat();
      float var5 = var1.get(1).getAsFloat();
      float var6 = var1.get(2).getAsFloat();
      float var7 = var2.get(0).getAsFloat();
      float var8 = var2.get(1).getAsFloat();
      float var9 = var2.get(2).getAsFloat();
      int var10 = Math.clamp((long)json.get(field_33_435).getAsInt(), 1, 7000);
      float var11 = json.get(field_33_41c).getAsFloat();
      float var12 = json.get(field_33_447).getAsFloat();
      boolean var13 = json.has(field_33_43f) && json.get(field_33_42b).getAsBoolean();
      Random var14 = new Random(json.has(field_33_8bf6) ? (long)json.get(field_33_411).getAsInt() : 27L);
      ArrayList<MeshFace> var15 = new ArrayList<>(var10 * 2);

      for (int var16 = 0; var16 < var10; var16++) {
         double var17 = var14.nextDouble() * Math.PI * 2.0;
         double var19 = Math.asin(var14.nextDouble() * 2.0 - 1.0);
         float var21 = (float)(Math.cos(var19) * Math.sin(var17));
         float var22 = (float)Math.sin(var19);
         float var23 = (float)(-Math.cos(var19) * Math.cos(var17));
         if (!var13 || !(var23 < -0.48F) || !(Math.abs(var21) < 0.77F) || !(var22 < 0.62F) || !(var22 > -0.7F)) {
            Vector3f var24 = new Vector3f(var21 / var7, var22 / var8, var23 / var9).normalize();
            Vector3f var25 = new Vector3f(var4 + var7 * var21, var5 + var8 * var22, var6 + var9 * var23);
            float var26 = var11 * (0.45F + var14.nextFloat() * 0.75F);
            float var27 = var12 * (0.5F + var14.nextFloat() * 0.7F);
            Vector3f var28 = new Vector3f(0.0F, -1.0F, 0.0F).sub(new Vector3f(var24).mul(-var24.y));
            if (var28.lengthSquared() < 0.001F) {
               var28.set(var21, 0.0F, var23);
            }

            if (var28.lengthSquared() < 0.001F) {
               var28.set(1.0F, 0.0F, 0.0F);
            }

            Vector3f var29 = new Vector3f(var24).mul(var26 * 0.4F).add(var28.normalize().mul(var26 * 0.8F));
            Vector3f var30 = new Vector3f(var24).cross(Math.abs(var24.y) > 0.9F ? new Vector3f(1.0F, 0.0F, 0.0F) : new Vector3f(0.0F, 1.0F, 0.0F)).normalize();
            float var31 = (float)(var17 / (Math.PI * 2));
            if (json.has(field_33_30)) {
               var31 += (float)Math.sin((double)(var31 * 2.0F) * Math.PI) * json.get(field_33_49).getAsFloat();
            }

            float var32 = var3.get(0).getAsFloat() + var31 * (var3.get(2).getAsFloat() - var3.get(0).getAsFloat());
            float var33 = var3.get(1).getAsFloat() + (float)(((Math.PI / 2) - var19) / Math.PI) * (var3.get(3).getAsFloat() - var3.get(1).getAsFloat());

            for (int var34 = 0; var34 < 2; var34++) {
               Vector3f var35 = var34 == 0 ? var30 : new Vector3f(var24).cross(var30).normalize();
               Vector3f var36 = new Vector3f(var25).add(var29);
               Vector3f var37 = new Vector3f(var35).mul(var27 * 0.5F);
               Vector3f[] var38 = new Vector3f[]{
                  new Vector3f(var25).sub(var37),
                  new Vector3f(var25).add(var37),
                  new Vector3f(var36).add(new Vector3f(var37).mul(0.05F)),
                  new Vector3f(var36).sub(new Vector3f(var37).mul(0.05F))
               };
               MeshVertex[] var39 = new MeshVertex[4];

               for (int var40 = 0; var40 < 4; var40++) {
                  var39[var40] = new MeshVertex(
                     -var38[var40].x / 16.0F,
                     var38[var40].y / 16.0F,
                     var38[var40].z / 16.0F,
                     var32 + (var40 != 0 && var40 != 3 ? 6.0E-4F : -6.0E-4F),
                     var33 + (var40 >= 2 ? -0.002F : 0.0F)
                  );
               }

               var15.add(new MeshFace(var39, -var24.x, var24.y, var24.z));
               var15.add(new MeshFace(new MeshVertex[]{var39[3], var39[2], var39[1], var39[0]}, -var24.x, var24.y, var24.z));
            }
         }
      }

      MeshGeometry var41 = new MeshGeometry(var7 * 2.0F, var8 * 2.0F, var9 * 2.0F);
      var41.faces = var15.toArray(MeshFace[]::new);
      return var41;
   }
}
