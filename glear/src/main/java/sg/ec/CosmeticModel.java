package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class CosmeticModel {
   public int textureWidth = 64;
   public int textureHeight = 64;
   public boolean absolutePivots;
   public boolean javaUv;
   public float petHover;
   public float petFacing;
   public final List<CosmeticModel.TextureAnimation> textureAnimations = new ArrayList<>();
   public final List<CosmeticModel.Bone> rootBones = new ArrayList<>();
   private CosmeticModel.Bounds cachedBounds;
   private static final String Мо = new String("minecraft:geometry");
   private static final String МЪ = new String("minecraft:geometry");
   private static final String Мй = new String("bones");
   private static final String МЯ = new String("bones");
   private static final String МЦ = new String("name");
   private static final String М4 = new String("name");
   private static final String Мя = new String("bone");
   private static final String М5 = new String("pivot");
   private static final String Мэ = new String("rotation");
   private static final String М2 = new String("mirror");
   private static final String М6 = new String("mirror");
   private static final String М8 = new String("cubes");
   private static final String Мю = new String("cubes");
   private static final String Мм = new String("rotation");
   private static final String Мь = new String("pivot");
   private static final String Ми = new String("pivot");
   private static final String Ме = new String("rotation");
   private static final String ММ = new String("parent");
   private static final String Мч = new String("parent");
   private static final String Мп = new String("minecraft:geometry");
   private static final String МЫ = new String("minecraft:geometry");
   private static final String М诶 = new String("bones");
   private static final String МБ = new String("bones");
   private static final String М西 = new String("name");
   private static final String МК = new String("name");
   private static final String М弟 = new String("bone");
   private static final String МО = new String("pivot");
   private static final String МВ = new String("rotation");
   private static final String МЬ = new String("dimasik_tint");
   private static final String МУ = new String("dimasik_tint");
   private static final String Мб = new String("#");
   private static final String МС = new String("mirror");
   private static final String Мд = new String("mirror");
   private static final String МИ = new String("dimasik_imported_smooth");
   private static final String М9 = new String("dimasik_imported_smooth");
   private static final String Мк = new String("dimasik_imported_smooth");
   private static final String М3 = new String("cubes");
   private static final String М衣 = new String("cubes");
   private static final String МХ = new String("parent");
   private static final String М1 = new String("parent");
   private static final String Мн = new String("description");
   private static final String М_ = new String("description");
   private static final String М0 = new String("dimasik_texture_animation");
   private static final String Му = new String("dimasik_texture_animation");
   private static final String МI = new String("u_min");
   private static final String Мы = new String("u_max");
   private static final String Мш = new String("frames");
   private static final String Мц = new String("ticks");
   private static final String чЕ = new String("height");
   private static final String чЗ = new String("dimasik_pet_hover");
   private static final String чН = new String("dimasik_pet_hover");
   private static final String чЩ = new String("dimasik_pet_facing");
   private static final String ча = new String("dimasik_pet_facing");
   private static final String чс = new String("dimasik_java_uv");
   private static final String чх = new String("dimasik_java_uv");
   private static final String ч必 = new String("texture_width");
   private static final String чП = new String("texture_width");
   private static final String чф = new String("texture_height");
   private static final String чл = new String("texture_height");
   private static final String чД = new String("origin");
   private static final String чШ = new String("size");
   private static final String чР = new String("origin");
   private static final String чз = new String("size");
   private static final String чр = new String("pivot");
   private static final String чГ = new String("rotation");
   private static final String чт = new String("inflate");
   private static final String чА = new String("inflate");
   private static final String чг = new String("mirror");
   private static final String чЖ = new String("mirror");
   private static final String чЭ = new String("uv");
   private static final String чЙ = new String("uv");
   private static final String чФ = new String("uv");
   private static final String чЮ = new String("uv");
   private static final String чъ = new String("east");
   private static final String чЛ = new String("west");
   private static final String чO = new String("up");
   private static final String чТ = new String("down");
   private static final String чЧ = new String("uv_size");
   private static final String чв = new String("uv_size");
   private static final String чж = new String("uv_rotation");
   private static final String чщ = new String("uv_rotation");
   private static final float ч7 = -0.5F;
   private static final float чl = -0.5F;
   private static final float чо = -0.5F;
   private static final float чЪ = 0.5F;
   private static final float чй = 0.5F;
   private static final float чЯ = 0.5F;
   private static final float чЦ = 16.0F;
   private static final float ч4 = 16.0F;
   private static final float чя = 16.0F;
   private static final float ч5 = 16.0F;
   private static final float чэ = 16.0F;
   private static final float ч2 = 16.0F;
   private static final float ч6 = 16.0F;
   private static final float ч8 = 16.0F;
   private static final float чю = 16.0F;
   private static final float чм = 16.0F;
   private static final float чь = 16.0F;
   private static final float чи = 16.0F;
   private static final float че = 16.0F;
   private static final float чМ = 16.0F;
   private static final float чч = 16.0F;
   private static final float чп = 16.0F;
   private static final float чЫ = 16.0F;
   private static final float ч诶 = 16.0F;
   private static final float чБ = 16.0F;
   private static final float ч西 = 16.0F;
   private static final float чК = 16.0F;
   private static final float ч弟 = 16.0F;
   private static final float чО = 16.0F;
   private static final float чВ = 16.0F;
   private static final float чЬ = 16.0F;
   private static final float чУ = 16.0F;
   private static final float чб = 16.0F;

   public static CosmeticModel loadRelative(InputStream stream) {
      JsonObject var1 = JsonParser.parseReader(new InputStreamReader(stream, StandardCharsets.UTF_8)).getAsJsonObject();
      CosmeticModel sx = new CosmeticModel();
      if (!var1.has(Мо)) {
         return sx;
      } else {
         JsonArray sxx = var1.getAsJsonArray(МЪ);
         if (sxx.size() == 0) {
            return sx;
         } else {
            JsonObject sxxx = sxx.get(0).getAsJsonObject();
            readDescription(sx, sxxx);
            if (!sxxx.has(Мй)) {
               return sx;
            } else {
               Map<String, CosmeticModel.Bone> sxxxx = new LinkedHashMap<>();
               Map<String, float[]> sxxxxx = new LinkedHashMap<>();
               Map<String, String> sxxxxxx = new LinkedHashMap<>();

               for (JsonElement sxxxxxxx : sxxx.getAsJsonArray(МЯ)) {
                  JsonObject sxxxxxxxx = sxxxxxxx.getAsJsonObject();
                  CosmeticModel.Bone sxxxxxxxxx = new CosmeticModel.Bone();
                  sxxxxxxxxx.name = sxxxxxxxx.has(МЦ) ? sxxxxxxxx.get(М4).getAsString() : Мя;
                  float[] sxxxxxxxxxx = readVector(sxxxxxxxx, М5);
                  sxxxxx.put(sxxxxxxxxx.name, sxxxxxxxxxx);
                  float[] sxxxxxxxxxxx = readVector(sxxxxxxxx, Мэ);
                  sxxxxxxxxx.rotationX = sxxxxxxxxxxx[0];
                  sxxxxxxxxx.rotationY = sxxxxxxxxxxx[1];
                  sxxxxxxxxx.rotationZ = sxxxxxxxxxxx[2];
                  sxxxxxxxxx.mirror = sxxxxxxxx.has(М2) && sxxxxxxxx.get(М6).getAsBoolean();
                  if (sxxxxxxxx.has(М8)) {
                     for (JsonElement sxxxxxxxxxxxx : sxxxxxxxx.getAsJsonArray(Мю)) {
                        JsonObject sxxxxxxxxxxxxx = sxxxxxxxxxxxx.getAsJsonObject();
                        if (!sxxxxxxxxxxxxx.has(Мм) && !sxxxxxxxxxxxxx.has(Мь)) {
                           sxxxxxxxxx.cubes.add(readRelativeCube(sxxxxxxxxxxxxx, sxxxxxxxxxx));
                        } else {
                           float[] sxxxxxxxxxxxxxx = readVector(sxxxxxxxxxxxxx, Ми);
                           float[] sxxxxxxxxxxxxxxx = readVector(sxxxxxxxxxxxxx, Ме);
                           CosmeticModel.Bone sxxxxxxxxxxxxxxxx = new CosmeticModel.Bone();
                           sxxxxxxxxxxxxxxxx.name = sxxxxxxxxx.name + "_cube_" + sxxxxxxxxx.children.size();
                           sxxxxxxxxxxxxxxxx.pivotX = sxxxxxxxxxxxxxx[0] - sxxxxxxxxxx[0];
                           sxxxxxxxxxxxxxxxx.pivotY = sxxxxxxxxxxxxxx[1] - sxxxxxxxxxx[1];
                           sxxxxxxxxxxxxxxxx.pivotZ = sxxxxxxxxxxxxxx[2] - sxxxxxxxxxx[2];
                           sxxxxxxxxxxxxxxxx.rotationX = sxxxxxxxxxxxxxxx[0];
                           sxxxxxxxxxxxxxxxx.rotationY = sxxxxxxxxxxxxxxx[1];
                           sxxxxxxxxxxxxxxxx.rotationZ = sxxxxxxxxxxxxxxx[2];
                           sxxxxxxxxxxxxxxxx.cubes.add(readRelativeCube(sxxxxxxxxxxxxx, sxxxxxxxxxxxxxx));
                           sxxxxxxxxx.children.add(sxxxxxxxxxxxxxxxx);
                        }
                     }
                  }

                  if (sxxxxxxxx.has(ММ)) {
                     sxxxxxx.put(sxxxxxxxxx.name, sxxxxxxxx.get(Мч).getAsString());
                  }

                  sxxxx.put(sxxxxxxxxx.name, sxxxxxxxxx);
               }

               for (Entry<String, CosmeticModel.Bone> sxxxxxxx : sxxxx.entrySet()) {
                  CosmeticModel.Bone sxxxxxxxxxxxxx = sxxxxxxx.getValue();
                  String sxxxxxxxxxxxxxx = sxxxxxx.get(sxxxxxxx.getKey());
                  float[] sxxxxxxxxxxxxxxx = sxxxxx.getOrDefault(sxxxxxxx.getKey(), new float[]{0.0F, 0.0F, 0.0F});
                  if (sxxxxxxxxxxxxxx == null) {
                     sxxxxxxxxxxxxx.pivotX = sxxxxxxxxxxxxxxx[0];
                     sxxxxxxxxxxxxx.pivotY = sxxxxxxxxxxxxxxx[1];
                     sxxxxxxxxxxxxx.pivotZ = sxxxxxxxxxxxxxxx[2];
                     sx.rootBones.add(sxxxxxxxxxxxxx);
                  } else {
                     float[] sxxxxxxxxxxxxxxxx = sxxxxx.getOrDefault(sxxxxxxxxxxxxxx, new float[]{0.0F, 0.0F, 0.0F});
                     sxxxxxxxxxxxxx.pivotX = sxxxxxxxxxxxxxxx[0] - sxxxxxxxxxxxxxxxx[0];
                     sxxxxxxxxxxxxx.pivotY = sxxxxxxxxxxxxxxx[1] - sxxxxxxxxxxxxxxxx[1];
                     sxxxxxxxxxxxxx.pivotZ = sxxxxxxxxxxxxxxx[2] - sxxxxxxxxxxxxxxxx[2];
                     CosmeticModel.Bone sxxxxxxxxxxxxxxxxx = sxxxx.get(sxxxxxxxxxxxxxx);
                     if (sxxxxxxxxxxxxxxxxx == null) {
                        sx.rootBones.add(sxxxxxxxxxxxxx);
                     } else {
                        sxxxxxxxxxxxxxxxxx.children.add(sxxxxxxxxxxxxx);
                     }
                  }
               }

               return sx;
            }
         }
      }
   }

   private static void readCubeAppearance(CosmeticModel.Cube cube, JsonObject json) {
      float var2 = json.has(чт) ? json.get(чА).getAsFloat() : 0.0F;
      cube.inflateX = var2;
      cube.inflateY = var2;
      cube.inflateZ = var2;
      cube.mirror = json.has(чг) && json.get(чЖ).getAsBoolean();
      if (json.has(чЭ)) {
         JsonElement var3 = json.get(чЙ);
         if (var3.isJsonArray()) {
            JsonArray var4 = var3.getAsJsonArray();
            cube.textureU = var4.get(0).getAsFloat();
            cube.textureV = var4.get(1).getAsFloat();
         } else if (var3.isJsonObject()) {
            JsonObject var13 = var3.getAsJsonObject();

            for (Entry var6 : var13.entrySet()) {
               if (((JsonElement)var6.getValue()).isJsonObject()) {
                  JsonObject var7 = ((JsonElement)var6.getValue()).getAsJsonObject();
                  if (var7.has(чФ)) {
                     JsonArray var8 = var7.getAsJsonArray(чЮ);
                     String faceKey = (String)var6.getKey();

                     float var9 = switch (faceKey) {
                        case "east", "west" -> cube.sizeZ;
                        default -> cube.sizeX;
                     };
                     String var15 = (String)var6.getKey();

                     float var14 = switch (var15) {
                        case "up", "down" -> cube.sizeZ;
                        default -> cube.sizeY;
                     };
                     if (var7.has(чЧ)) {
                        JsonArray var16 = var7.getAsJsonArray(чв);
                        var9 = var16.get(0).getAsFloat();
                        var14 = var16.get(1).getAsFloat();
                     }

                     cube.faceUv
                        .put(
                           (String)var6.getKey(),
                           new CosmeticModel.FaceUv(var8.get(0).getAsFloat(), var8.get(1).getAsFloat(), var9, var14, var7.has(чж) ? var7.get(чщ).getAsInt() : 0)
                        );
                  }
               }
            }
         }
      }
   }

   private static void accumulateAbsoluteBoneBounds(CosmeticModel.Bone bone, Matrix4f parentTransform, float[] bounds) {
      Matrix4f var3 = new Matrix4f(parentTransform)
         .translate(bone.pivotX / 16.0F, bone.pivotY / 16.0F, bone.pivotZ / 16.0F)
         .rotateZ((float)Math.toRadians((double)bone.rotationZ))
         .rotateY((float)Math.toRadians((double)bone.rotationY))
         .rotateX((float)Math.toRadians((double)bone.rotationX))
         .translate(-bone.pivotX / 16.0F, -bone.pivotY / 16.0F, -bone.pivotZ / 16.0F);

      for (CosmeticModel.Cube var5 : bone.cubes) {
         Matrix4f var6 = new Matrix4f(var3)
            .translate(var5.pivotX / 16.0F, var5.pivotY / 16.0F, var5.pivotZ / 16.0F)
            .rotateZ((float)Math.toRadians((double)var5.rotationZ))
            .rotateY((float)Math.toRadians((double)var5.rotationY))
            .rotateX((float)Math.toRadians((double)var5.rotationX))
            .translate(-var5.pivotX / 16.0F, -var5.pivotY / 16.0F, -var5.pivotZ / 16.0F);
         accumulateAbsoluteCubeBounds(var5, var6, bounds);
      }

      for (MeshFace var13 : bone.meshFaces) {
         for (MeshVertex var9 : var13.vertices) {
            Vector3f var10 = var3.transformPosition(new Vector3f(var9.position.x, var9.position.y, var9.position.z));
            bounds[0] = Math.min(bounds[0], var10.x);
            bounds[1] = Math.min(bounds[1], var10.y);
            bounds[2] = Math.min(bounds[2], var10.z);
            bounds[3] = Math.max(bounds[3], var10.x);
            bounds[4] = Math.max(bounds[4], var10.y);
            bounds[5] = Math.max(bounds[5], var10.z);
         }
      }

      for (CosmeticModel.Bone var14 : bone.children) {
         accumulateAbsoluteBoneBounds(var14, var3, bounds);
      }
   }

   public CosmeticModel.Bounds getBounds() {
      if (this.cachedBounds != null) {
         return this.cachedBounds;
      } else {
         float[] var1 = new float[]{
            Float.POSITIVE_INFINITY,
            Float.POSITIVE_INFINITY,
            Float.POSITIVE_INFINITY,
            Float.NEGATIVE_INFINITY,
            Float.NEGATIVE_INFINITY,
            Float.NEGATIVE_INFINITY
         };
         Matrix4f var2 = new Matrix4f();

         for (CosmeticModel.Bone var4 : this.rootBones) {
            if (this.absolutePivots) {
               accumulateAbsoluteBoneBounds(var4, var2, var1);
            } else {
               accumulateRelativeBoneBounds(var4, var2, var1);
            }
         }

         if (!Float.isFinite(var1[0])) {
            this.cachedBounds = new CosmeticModel.Bounds(-0.5F, -0.5F, -0.5F, 0.5F, 0.5F, 0.5F);
         } else {
            this.cachedBounds = new CosmeticModel.Bounds(var1[0], var1[1], var1[2], var1[3], var1[4], var1[5]);
         }

         return this.cachedBounds;
      }
   }

   private static CosmeticModel.Cube readRelativeCube(JsonObject json, float[] bonePivot) {
      CosmeticModel.Cube var2 = new CosmeticModel.Cube();
      float[] var3 = readVector(json, чД);
      var2.originX = var3[0] - bonePivot[0];
      var2.originY = var3[1] - bonePivot[1];
      var2.originZ = var3[2] - bonePivot[2];
      float[] var4 = readVector(json, чШ);
      var2.sizeX = var4[0];
      var2.sizeY = var4[1];
      var2.sizeZ = var4[2];
      readCubeAppearance(var2, json);
      return var2;
   }

   private static void accumulateRelativeCubeBounds(CosmeticModel.Cube cube, Matrix4f transform, float[] bounds) {
      float var3 = (cube.originX - cube.inflateX) / 16.0F;
      float var4 = (-cube.originY - cube.sizeY - cube.inflateY) / 16.0F;
      float var5 = (cube.originZ - cube.inflateZ) / 16.0F;
      float var6 = (cube.originX + cube.sizeX + cube.inflateX) / 16.0F;
      float var7 = (-cube.originY + cube.inflateY) / 16.0F;
      float var8 = (cube.originZ + cube.sizeZ + cube.inflateZ) / 16.0F;
      includeTransformedBox(transform, bounds, var3, var4, var5, var6, var7, var8);
   }

   public static CosmeticModel loadAbsolute(InputStream stream) {
      JsonObject var1 = JsonParser.parseReader(new InputStreamReader(stream, StandardCharsets.UTF_8)).getAsJsonObject();
      CosmeticModel var2 = new CosmeticModel();
      var2.absolutePivots = true;
      if (!var1.has(Мп)) {
         return var2;
      } else {
         JsonArray var3 = var1.getAsJsonArray(МЫ);
         if (var3.size() == 0) {
            return var2;
         } else {
            JsonObject var4 = var3.get(0).getAsJsonObject();
            readDescription(var2, var4);
            if (!var4.has(М诶)) {
               return var2;
            } else {
               LinkedHashMap var5 = new LinkedHashMap();
               LinkedHashMap var6 = new LinkedHashMap();

               for (JsonElement var8 : var4.getAsJsonArray(МБ)) {
                  JsonObject var9 = var8.getAsJsonObject();
                  CosmeticModel.Bone var10 = new CosmeticModel.Bone();
                  var10.name = var9.has(М西) ? var9.get(МК).getAsString() : М弟;
                  float[] var11 = readVector(var9, МО);
                  var10.pivotX = -var11[0];
                  var10.pivotY = var11[1];
                  var10.pivotZ = var11[2];
                  float[] var12 = readVector(var9, МВ);
                  var10.rotationX = var2.javaUv ? var12[0] : -var12[0];
                  var10.rotationY = -var12[1];
                  var10.rotationZ = var2.javaUv ? -var12[2] : var12[2];
                  if (var9.has(МЬ)) {
                     var10.tint = (int)Long.parseLong(var9.get(МУ).getAsString().replace(Мб, ""), 16);
                  }

                  var10.mirror = var9.has(МС) && var9.get(Мд).getAsBoolean();
                  if (var9.has(МИ)) {
                     for (JsonElement var14 : var9.getAsJsonArray(М9)) {
                        MeshGeometry var15 = ProceduralMeshFactory.create(var14.getAsJsonObject());
                        Collections.addAll(var10.meshFaces, var15.faces);
                     }
                  }

                  if (!var9.has(Мк) && var9.has(М3)) {
                     for (JsonElement var23 : var9.getAsJsonArray(М衣)) {
                        JsonObject var24 = var23.getAsJsonObject();
                        var10.cubes.add(readAbsoluteCube(var24, var2.javaUv));
                     }
                  }

                  if (var9.has(МХ)) {
                     var6.put(var10.name, var9.get(М1).getAsString());
                  }

                  var5.put(var10.name, var10);
               }

               for (Entry var17 : (Set<Entry>)var5.entrySet()) {
                  String var18 = (String)var17.getKey();
                  CosmeticModel.Bone var19 = (CosmeticModel.Bone)var17.getValue();
                  String var20 = (String)var6.get(var18);
                  if (var20 == null) {
                     var2.rootBones.add(var19);
                  } else {
                     CosmeticModel.Bone var21 = (CosmeticModel.Bone)var5.get(var20);
                     if (var21 == null) {
                        var2.rootBones.add(var19);
                     } else {
                        var21.children.add(var19);
                     }
                  }
               }

               return var2;
            }
         }
      }
   }

   private static void includeTransformedBox(Matrix4f transform, float[] bounds, float minX, float minY, float minZ, float maxX, float maxY, float maxZ) {
      for (int var8 = 0; var8 < 2; var8++) {
         for (int var9 = 0; var9 < 2; var9++) {
            for (int var10 = 0; var10 < 2; var10++) {
               Vector3f var11 = transform.transformPosition(new Vector3f(var8 == 0 ? minX : maxX, var9 == 0 ? minY : maxY, var10 == 0 ? minZ : maxZ));
               bounds[0] = Math.min(bounds[0], var11.x);
               bounds[1] = Math.min(bounds[1], var11.y);
               bounds[2] = Math.min(bounds[2], var11.z);
               bounds[3] = Math.max(bounds[3], var11.x);
               bounds[4] = Math.max(bounds[4], var11.y);
               bounds[5] = Math.max(bounds[5], var11.z);
            }
         }
      }
   }

   private static void readDescription(CosmeticModel model, JsonObject json) {
      if (json.has(Мн)) {
         JsonObject var2 = json.getAsJsonObject(М_);
         if (var2.has(М0)) {
            for (JsonElement var4 : var2.getAsJsonArray(Му)) {
               JsonObject var5 = var4.getAsJsonObject();
               model.textureAnimations
                  .add(
                     new CosmeticModel.TextureAnimation(
                        var5.get(МI).getAsFloat(),
                        var5.get(Мы).getAsFloat(),
                        Math.max(1, var5.get(Мш).getAsInt()),
                        Math.max(1.0F, var5.get(Мц).getAsFloat()),
                        var5.get(чЕ).getAsFloat()
                     )
                  );
            }
         }

         model.petHover = var2.has(чЗ) ? var2.get(чН).getAsFloat() : 0.0F;
         model.petFacing = var2.has(чЩ) ? var2.get(ча).getAsFloat() : 0.0F;
         model.javaUv = var2.has(чс) && var2.get(чх).getAsBoolean();
         model.textureWidth = var2.has(ч必) ? var2.get(чП).getAsInt() : 64;
         model.textureHeight = var2.has(чф) ? var2.get(чл).getAsInt() : 64;
      }
   }

   private static void accumulateRelativeBoneBounds(CosmeticModel.Bone bone, Matrix4f parentTransform, float[] bounds) {
      Matrix4f var3 = new Matrix4f(parentTransform)
         .translate(bone.pivotX / 16.0F, -bone.pivotY / 16.0F, bone.pivotZ / 16.0F)
         .rotateZ((float)Math.toRadians((double)bone.rotationZ))
         .rotateY((float)Math.toRadians((double)bone.rotationY))
         .rotateX((float)Math.toRadians((double)bone.rotationX));

      for (CosmeticModel.Cube var5 : bone.cubes) {
         accumulateRelativeCubeBounds(var5, var3, bounds);
      }

      for (CosmeticModel.Bone var7 : bone.children) {
         accumulateRelativeBoneBounds(var7, var3, bounds);
      }
   }

   private static CosmeticModel.Cube readAbsoluteCube(JsonObject json, boolean javaUv) {
      CosmeticModel.Cube var2 = new CosmeticModel.Cube();
      float[] var3 = readVector(json, чР);
      float[] var4 = readVector(json, чз);
      var2.originX = -var3[0] - var4[0];
      var2.originY = var3[1];
      var2.originZ = var3[2];
      var2.sizeX = var4[0];
      var2.sizeY = var4[1];
      var2.sizeZ = var4[2];
      float[] var5 = readVector(json, чр);
      var2.pivotX = -var5[0];
      var2.pivotY = var5[1];
      var2.pivotZ = var5[2];
      float[] var6 = readVector(json, чГ);
      var2.rotationX = javaUv ? var6[0] : -var6[0];
      var2.rotationY = -var6[1];
      var2.rotationZ = javaUv ? -var6[2] : var6[2];
      readCubeAppearance(var2, json);
      return var2;
   }

   private static float[] readVector(JsonObject json, String key) {
      if (json.has(key) && json.get(key).isJsonArray()) {
         JsonArray var2 = json.getAsJsonArray(key);
         return new float[]{
            var2.size() > 0 ? var2.get(0).getAsFloat() : 0.0F,
            var2.size() > 1 ? var2.get(1).getAsFloat() : 0.0F,
            var2.size() > 2 ? var2.get(2).getAsFloat() : 0.0F
         };
      } else {
         return new float[]{0.0F, 0.0F, 0.0F};
      }
   }

   private static void accumulateAbsoluteCubeBounds(CosmeticModel.Cube cube, Matrix4f transform, float[] bounds) {
      float var3 = (cube.originX - cube.inflateX) / 16.0F;
      float var4 = (cube.originY - cube.inflateY) / 16.0F;
      float var5 = (cube.originZ - cube.inflateZ) / 16.0F;
      float var6 = (cube.originX + cube.sizeX + cube.inflateX) / 16.0F;
      float var7 = (cube.originY + cube.sizeY + cube.inflateY) / 16.0F;
      float var8 = (cube.originZ + cube.sizeZ + cube.inflateZ) / 16.0F;
      includeTransformedBox(transform, bounds, var3, var4, var5, var6, var7, var8);
   }

   public static final class Bone {
      public int tint = 16777215;
      public String name = "";
      public float pivotX;
      public float pivotY;
      public float pivotZ;
      public float rotationX;
      public float rotationY;
      public float rotationZ;
      public boolean mirror;
      public final List<MeshFace> meshFaces = new ArrayList<>();
      public final List<CosmeticModel.Cube> cubes = new ArrayList<>();
      public final List<CosmeticModel.Bone> children = new ArrayList<>();
      private static final int DEFAULT_TINT = 16777215;
   }

   public static record Bounds(float minX, float minY, float minZ, float maxX, float maxY, float maxZ) {
      public float centerY() {
         return (this.minY + this.maxY) * 0.5F;
      }

      public float centerX() {
         return (this.minX + this.maxX) * 0.5F;
      }

      public float largestSize() {
         return Math.max(this.maxX - this.minX, Math.max(this.maxY - this.minY, this.maxZ - this.minZ));
      }

      public float centerZ() {
         return (this.minZ + this.maxZ) * 0.5F;
      }
   }

   public static final class Cube {
      public float originX;
      public float originY;
      public float originZ;
      public float sizeX;
      public float sizeY;
      public float sizeZ;
      public float textureU;
      public float textureV;
      public float pivotX;
      public float pivotY;
      public float pivotZ;
      public float rotationX;
      public float rotationY;
      public float rotationZ;
      public float inflateX;
      public float inflateY;
      public float inflateZ;
      public boolean mirror;
      public final Map<String, CosmeticModel.FaceUv> faceUv = new LinkedHashMap<>();
   }

   public static record FaceUv(float u, float v, float width, float height, int rotation) {
      public FaceUv(float u, float v, float width, float height) {
         this(u, v, width, height, 0);
      }
   }

   public static record TextureAnimation(float uMin, float uMax, int frames, float ticks, float height) {
   }
}
