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
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class CosmeticAnimationClip {
   private final float length;
   private final boolean loop;
   private final Map<String, CosmeticAnimationClip.BoneTracks> boneTracks;
   private final CosmeticAnimationClip targetClip;
   private final CosmeticAnimationClip sourceClip;
   private final float sourceTime;
   private final float blendWeight;
   private boolean overlayMode;
   private boolean quaternionBlend;
   private static final float MIN_LENGTH_SECONDS = 0.001F;
   private static final String Зыг = new String("animations");
   private static final String ЗыЖ = new String("animations");
   private static final String ЗыЭ = new String("animation_length");
   private static final String ЗыЙ = new String("animation_length");
   private static final String ЗыФ = new String("loop");
   private static final String ЗыЮ = new String("loop");
   private static final String Зыъ = new String("loop");
   private static final String ЗыЛ = new String("loop");
   private static final String ЗыO = new String("loop");
   private static final String ЗыТ = new String("loop");
   private static final String ЗыЧ = new String("bones");
   private static final String Зыв = new String("bones");
   private static final String Зыж = new String("rotation");
   private static final String Зыщ = new String("position");
   private static final String Зы7 = new String("scale");
   private static final String Зыl = new String("vector");
   private static final String Зыо = new String("post");
   private static final String ЗыЪ = new String("pre");
   private static final String Зый = new String("lerp_mode");
   private static final String ЗыЯ = new String("catmullrom");
   private static final String ЗыЦ = new String("lerp_mode");
   private static final String Зы4 = new String("pre");
   private static final String Зыя = new String("pre");
   private static final String Зы5 = new String("post");
   private static final String Зыэ = new String("post");
   private static final String Зы2 = new String("vector");
   private static final String Зы6 = new String("vector");
   private static final String Зы8 = new String("pre");
   private static final String Зыю = new String("pre");
   private static final float KEYFRAME_EPSILON = 1.0E-4F;
   private static final float Зыь = 0.5F;
   private static final float Зыи = 5.0F;
   private static final float Зые = 4.0F;
   private static final float ЗыМ = 3.0F;
   private static final float Зыч = 3.0F;

   private CosmeticAnimationClip(float length, boolean loop, Map<String, CosmeticAnimationClip.BoneTracks> boneTracks) {
      this.length = Math.max(0.001F, length);
      this.loop = loop;
      this.boneTracks = boneTracks;
      this.targetClip = null;
      this.sourceClip = null;
      this.sourceTime = 0.0F;
      this.blendWeight = 1.0F;
   }

   public CosmeticAnimationClip getTargetClip() {
      return this.targetClip == null ? this : this.targetClip.getTargetClip();
   }

   public CosmeticAnimationClip.BoneTransform sampleBone(String boneName, float time) {
      if (this.targetClip != null) {
         if (this.overlayMode) {
            CosmeticAnimationClip.BoneTransform var12 = this.sourceClip.sampleBone(boneName, time);
            CosmeticAnimationClip.BoneTransform var14 = this.targetClip.sampleBone(boneName, time);
            return new CosmeticAnimationClip.BoneTransform(
               var14.rotation() == null ? var12.rotation() : var14.rotation(),
               var14.position() == null ? var12.position() : var14.position(),
               var14.scale() == null ? var12.scale() : var14.scale()
            );
         } else {
            CosmeticAnimationClip.BoneTransform var11 = this.sourceClip.sampleBone(boneName, this.sourceTime);
            CosmeticAnimationClip.BoneTransform var13 = this.targetClip.sampleBone(boneName, time);
            float[] var5 = this.blendVectors(var11.rotation(), var13.rotation(), 0.0F);
            if (this.quaternionBlend && var5 != null) {
               float[] var6 = var11.rotation() == null ? new float[3] : var11.rotation();
               float[] var7 = var13.rotation() == null ? new float[3] : var13.rotation();
               Quaternionf var8 = new Quaternionf()
                  .rotationZYX((float)Math.toRadians((double)var6[2]), (float)Math.toRadians((double)(-var6[1])), (float)Math.toRadians((double)(-var6[0])));
               Quaternionf var9 = new Quaternionf()
                  .rotationZYX((float)Math.toRadians((double)var7[2]), (float)Math.toRadians((double)(-var7[1])), (float)Math.toRadians((double)(-var7[0])));
               Vector3f var10 = var8.slerp(var9, this.blendWeight).normalize().getEulerAnglesZYX(new Vector3f());
               var5 = new float[]{(float)Math.toDegrees((double)(-var10.x)), (float)Math.toDegrees((double)(-var10.y)), (float)Math.toDegrees((double)var10.z)};
            }

            return new CosmeticAnimationClip.BoneTransform(
               var5, this.blendVectors(var11.position(), var13.position(), 0.0F), this.blendVectors(var11.scale(), var13.scale(), 1.0F)
            );
         }
      } else {
         CosmeticAnimationClip.BoneTracks var3 = this.boneTracks.get(boneName);
         if (var3 == null) {
            return CosmeticAnimationClip.BoneTransform.EMPTY;
         } else {
            float var4 = this.loop ? time % this.length : Math.min(time, this.length);
            return new CosmeticAnimationClip.BoneTransform(sampleTrack(var3.rotation, var4), sampleTrack(var3.position, var4), sampleTrack(var3.scale, var4));
         }
      }
   }

   private CosmeticAnimationClip(CosmeticAnimationClip targetClip, CosmeticAnimationClip sourceClip, float sourceTime, float weight) {
      this.length = targetClip.length;
      this.loop = targetClip.loop;
      this.boneTracks = Map.of();
      this.targetClip = targetClip;
      this.sourceClip = sourceClip;
      this.sourceTime = sourceTime;
      this.blendWeight = Math.clamp(weight, 0.0F, 1.0F);
   }

   public CosmeticAnimationClip snapshot(float time) {
      HashSet<String> var2 = new HashSet<>();
      this.collectBoneNames(var2);
      HashMap var3 = new HashMap();

      for (String var5 : var2) {
         CosmeticAnimationClip.BoneTransform var6 = this.sampleBone(var5, time);
         var3.put(var5, new CosmeticAnimationClip.BoneTracks(constantTrack(var6.rotation()), constantTrack(var6.position()), constantTrack(var6.scale())));
      }

      return new CosmeticAnimationClip(1.0F, true, var3);
   }

   public static Map<String, CosmeticAnimationClip> loadAll(InputStream stream) {
      JsonObject var1 = JsonParser.parseReader(new InputStreamReader(stream, StandardCharsets.UTF_8)).getAsJsonObject();
      LinkedHashMap var2 = new LinkedHashMap();
      if (!var1.has(Зыг)) {
         return var2;
      } else {
         JsonObject var3 = var1.getAsJsonObject(ЗыЖ);

         for (Entry var5 : var3.entrySet()) {
            if (((JsonElement)var5.getValue()).isJsonObject()) {
               CosmeticAnimationClip var6 = readClip(((JsonElement)var5.getValue()).getAsJsonObject());
               if (var6 != null) {
                  var2.put((String)var5.getKey(), var6);
               }
            }
         }

         return var2;
      }
   }

   public static CosmeticAnimationClip blendRotations(CosmeticAnimationClip source, CosmeticAnimationClip target, float weight) {
      CosmeticAnimationClip var3 = blend(source, 0.0F, target, weight);
      if (var3 != null && var3 != target) {
         var3.quaternionBlend = true;
      }

      return var3;
   }

   private static List<CosmeticAnimationClip.VectorKeyframe> readKeyframes(JsonElement element) {
      if (element == null || element.isJsonNull()) {
         return List.of();
      } else if (element.isJsonArray()) {
         return List.of(new CosmeticAnimationClip.VectorKeyframe(0.0F, readVector(element), false));
      } else {
         JsonObject var1 = element.getAsJsonObject();
         if (!var1.has(Зыl) && !var1.has(Зыо) && !var1.has(ЗыЪ)) {
            ArrayList var2 = new ArrayList();

            for (Entry var4 : var1.entrySet()) {
               try {
                  JsonElement var5 = (JsonElement)var4.getValue();
                  boolean var6 = var5.isJsonObject() && var5.getAsJsonObject().has(Зый) && ЗыЯ.equals(var5.getAsJsonObject().get(ЗыЦ).getAsString());
                  float[] var7 = readVector(var5);
                  float[] var8 = var5.isJsonObject() && var5.getAsJsonObject().has(Зы4) ? readVector(var5.getAsJsonObject().get(Зыя)) : var7;
                  var2.add(new CosmeticAnimationClip.VectorKeyframe(Float.parseFloat((String)var4.getKey()), var8, var7, var6));
               } catch (NumberFormatException var9) {
               }
            }

            var2.sort(Comparator.comparingDouble(CosmeticAnimationClip.VectorKeyframe::time));
            return var2;
         } else {
            return List.of(new CosmeticAnimationClip.VectorKeyframe(0.0F, readVector(var1), false));
         }
      }
   }

   public static CosmeticAnimationClip overlay(CosmeticAnimationClip source, CosmeticAnimationClip target) {
      if (target == null) {
         return source;
      } else if (source == null) {
         return target;
      } else {
         CosmeticAnimationClip var2 = new CosmeticAnimationClip(target, source, 0.0F, 1.0F);
         var2.overlayMode = true;
         return var2;
      }
   }

   public static CosmeticAnimationClip loadFirst(InputStream stream) {
      Map<String, CosmeticAnimationClip> var1 = loadAll(stream);
      return var1.isEmpty() ? null : var1.values().iterator().next();
   }

   private static float[] readVector(JsonElement element) {
      if (element == null || element.isJsonNull()) {
         return new float[]{0.0F, 0.0F, 0.0F};
      } else if (element.isJsonArray()) {
         JsonArray var2 = element.getAsJsonArray();
         return new float[]{
            var2.size() > 0 ? readNumber(var2.get(0)) : 0.0F,
            var2.size() > 1 ? readNumber(var2.get(1)) : 0.0F,
            var2.size() > 2 ? readNumber(var2.get(2)) : 0.0F
         };
      } else {
         JsonObject var1 = element.getAsJsonObject();
         if (var1.has(Зы5)) {
            return readVector(var1.get(Зыэ));
         } else if (var1.has(Зы2)) {
            return readVector(var1.get(Зы6));
         } else {
            return var1.has(Зы8) ? readVector(var1.get(Зыю)) : new float[]{0.0F, 0.0F, 0.0F};
         }
      }
   }

   private float[] blendVectors(float[] source, float[] target, float defaultValue) {
      if (source == null && target == null) {
         return null;
      } else {
         float[] var4 = new float[3];

         for (int var5 = 0; var5 < 3; var5++) {
            float var6 = source == null ? defaultValue : source[var5];
            float var7 = target == null ? defaultValue : target[var5];
            var4[var5] = var6 + (var7 - var6) * this.blendWeight;
         }

         return var4;
      }
   }

   private static float[] sampleTrack(List<CosmeticAnimationClip.VectorKeyframe> frames, float time) {
      if (frames.isEmpty()) {
         return null;
      } else if (frames.size() != 1 && !(time <= frames.getFirst().time)) {
         if (time >= frames.getLast().time) {
            return (float[])frames.getLast().value.clone();
         } else {
            for (int var2 = 0; var2 < frames.size() - 1; var2++) {
               CosmeticAnimationClip.VectorKeyframe var3 = frames.get(var2);
               CosmeticAnimationClip.VectorKeyframe var4 = frames.get(var2 + 1);
               if (!(time < var3.time) && !(time > var4.time)) {
                  float var5 = (time - var3.time) / Math.max(1.0E-4F, var4.time - var3.time);
                  if (!var3.spline) {
                     return new float[]{
                        var3.value[0] + (var4.pre[0] - var3.value[0]) * var5,
                        var3.value[1] + (var4.pre[1] - var3.value[1]) * var5,
                        var3.value[2] + (var4.pre[2] - var3.value[2]) * var5
                     };
                  }

                  float[] var6 = frames.get(Math.max(0, var2 - 1)).value;
                  float[] var7 = frames.get(Math.min(frames.size() - 1, var2 + 2)).pre;
                  float[] var8 = new float[3];
                  float var9 = var5 * var5;
                  float var10 = var9 * var5;

                  for (int var11 = 0; var11 < 3; var11++) {
                     float var12 = var6[var11];
                     float var13 = var3.value[var11];
                     float var14 = var4.pre[var11];
                     float var15 = var7[var11];
                     var8[var11] = 0.5F
                        * (
                           2.0F * var13
                              + (-var12 + var14) * var5
                              + (2.0F * var12 - 5.0F * var13 + 4.0F * var14 - var15) * var9
                              + (-var12 + 3.0F * var13 - 3.0F * var14 + var15) * var10
                        );
                  }

                  return var8;
               }
            }

            return (float[])frames.getLast().value.clone();
         }
      } else {
         return (float[])frames.getFirst().pre.clone();
      }
   }

   public static CosmeticAnimationClip blend(CosmeticAnimationClip source, float sourceTime, CosmeticAnimationClip target, float weight) {
      return source != null && target != null && !(weight >= 1.0F) ? new CosmeticAnimationClip(target, source, sourceTime, weight) : target;
   }

   private void collectBoneNames(Set<String> names) {
      names.addAll(this.boneTracks.keySet());
      if (this.targetClip != null) {
         this.targetClip.collectBoneNames(names);
      }

      if (this.sourceClip != null) {
         this.sourceClip.collectBoneNames(names);
      }
   }

   private static float readNumber(JsonElement element) {
      if (element != null && element.isJsonPrimitive()) {
         try {
            return element.getAsFloat();
         } catch (Exception var2) {
            return 0.0F;
         }
      } else {
         return 0.0F;
      }
   }

   private static List<CosmeticAnimationClip.VectorKeyframe> constantTrack(float[] value) {
      return value == null ? List.of() : List.of(new CosmeticAnimationClip.VectorKeyframe(0.0F, (float[])value.clone(), false));
   }

   private static CosmeticAnimationClip readClip(JsonObject object) {
      float var1 = object.has(ЗыЭ) ? object.get(ЗыЙ).getAsFloat() : 1.0F;
      boolean var2 = object.has(ЗыФ)
         && object.get(ЗыЮ).isJsonPrimitive()
         && (object.get(Зыъ).getAsJsonPrimitive().isBoolean() ? object.get(ЗыЛ).getAsBoolean() : ЗыO.equalsIgnoreCase(object.get(ЗыТ).getAsString()));
      HashMap var3 = new HashMap();
      if (object.has(ЗыЧ)) {
         for (Entry var5 : object.getAsJsonObject(Зыв).entrySet()) {
            JsonObject var6 = ((JsonElement)var5.getValue()).getAsJsonObject();
            var3.put(
               (String)var5.getKey(),
               new CosmeticAnimationClip.BoneTracks(readKeyframes(var6.get(Зыж)), readKeyframes(var6.get(Зыщ)), readKeyframes(var6.get(Зы7)))
            );
         }
      }

      return new CosmeticAnimationClip(var1, var2, var3);
   }

   public float getLength() {
      return this.length;
   }

   private static record BoneTracks(
      List<CosmeticAnimationClip.VectorKeyframe> rotation,
      List<CosmeticAnimationClip.VectorKeyframe> position,
      List<CosmeticAnimationClip.VectorKeyframe> scale
   ) {
   }

   public static record BoneTransform(float[] rotation, float[] position, float[] scale) {
      private static final CosmeticAnimationClip.BoneTransform EMPTY = new CosmeticAnimationClip.BoneTransform(null, null, null);
   }

   private static record VectorKeyframe(float time, float[] pre, float[] value, boolean spline) {
      VectorKeyframe(float time, float[] value, boolean spline) {
         this(time, value, value, spline);
      }
   }
}
