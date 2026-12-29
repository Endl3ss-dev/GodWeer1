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
import java.io.BufferedReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.util.Mth;
import org.joml.Vector3f;

public final class EmoteAnimationClip {
   private final Map<String, EmoteAnimationClip.BoneTracks> boneTracks;
   private final float length;
   private final float loopStart;
   private final float loopEnd;
   private final boolean easingBefore;
   private static final float MIN_LENGTH_SECONDS = 0.05F;
   private static final String Т1 = new String("dimasik");
   private static final String Тн = new String("animations");
   private static final String Т_ = new String("_bends");
   private static final String Т0 = new String("_overrides");
   private static final String Ту = new String("animation_length");
   private static final String ТI = new String("animation_length");
   private static final String Ты = new String("loop_start");
   private static final String Тш = new String("loop_start");
   private static final String Тц = new String("loop_end");
   private static final String ЧЕ = new String("loop_end");
   private static final String ЧЗ = new String("loop_end");
   private static final String ЧН = new String("loop_end");
   private static final String ЧЩ = new String("easing_before");
   private static final String Ча = new String("easing_before");
   private static final String Чс = new String("easing_before");
   private static final String Чх = new String("easing_before");
   private static final String Ч必 = new String("bones");
   private static final String ЧП = new String("bones");
   private static final String Чф = new String("bones");
   private static final String Чл = new String("rotation");
   private static final String ЧД = new String("rotation");
   private static final String ЧШ = new String("rotation");
   private static final String ЧР = new String("position");
   private static final String Чз = new String("position");
   private static final String Чр = new String("position");
   private static final String ЧГ = new String("bend_direction");
   private static final String Чт = new String("bendDirection");
   private static final String ЧА = new String("bend");
   private static final float Чг = 0.05F;
   private static final float ЧЖ = 0.05F;
   private static final String ЧЭ = new String("dimasik");
   private static final String ЧЙ = new String("animations");
   private static final float LOOP_EPSILON = 1.0E-4F;
   private static final String ЧЮ = new String("linear");
   private static final String Чъ = new String("vector");
   private static final String ЧЛ = new String("easing");
   private static final String ЧO = new String("easing");
   private static final String ЧТ = new String("linear");
   private static final String ЧЧ = new String("vector");
   private static final String Чв = new String("easing");
   private static final String Чж = new String("linear");
   private static final String Чщ = new String("vector");
   private static final String Ч7 = new String("easing");
   private static final String Чl = new String("easing");
   private static final String Чо = new String("linear");
   private static final String ЧЪ = new String("value");
   private static final String Чй = new String("easing");
   private static final String ЧЯ = new String("easing");
   private static final String ЧЦ = new String("linear");
   private static final String Ч4 = new String("value");
   private static final String Чя = new String("easing");
   private static final String Ч5 = new String("linear");
   private static final String Чэ = new String("value");
   private static final String Ч2 = new String("easing");
   private static final String Ч6 = new String("easing");

   private static JsonObject readOverlay(EmoteDefinition definition, String animationName, String suffix) {
      ResourceLocation var3 = ResourceLocation.fromNamespaceAndPath(ЧЭ, "player_animation/" + definition.file() + suffix + ".json");

      try {
         Reader sx = ((Resource)Minecraft.getInstance().getResourceManager().getResource(var3).orElseThrow()).openAsReader();
         Object var5 = sx;

         JsonObject var7;
         try {
            JsonObject sxx = JsonParser.parseReader(sx).getAsJsonObject();
            var7 = sxx.getAsJsonObject(ЧЙ).getAsJsonObject(animationName);
         } catch (Throwable var9) {
            if (sx != null) {
               try {
                  sx.close();
               } catch (Throwable var8) {
                  var9.addSuppressed(var8);
               }
            }

            throw var9;
         }

         if (sx != null) {
            sx.close();
         }

         return var7;
      } catch (Exception var10) {
         return null;
      }
   }

   public static EmoteAnimationClip load(EmoteDefinition definition, String animationName) {
      ResourceLocation var2 = ResourceLocation.fromNamespaceAndPath(Т1, "player_animation/" + definition.file() + ".json");

      try {
         BufferedReader var3 = ((Resource)Minecraft.getInstance().getResourceManager().getResource(var2).orElseThrow()).openAsReader();
         BufferedReader var4 = var3;

         EmoteAnimationClip var29;
         try {
            JsonObject var5 = JsonParser.parseReader(var3).getAsJsonObject();
            JsonObject var6 = var5.getAsJsonObject(Тн).getAsJsonObject(animationName);
            JsonObject var7 = readOverlay(definition, animationName, Т_);
            JsonObject var8 = readOverlay(definition, animationName, Т0);
            HashMap var9 = new HashMap();
            float var10 = var6.has(Ту) ? var6.get(ТI).getAsFloat() : 0.0F;
            float var11 = var6.has(Ты) ? var6.get(Тш).getAsFloat() : 0.0F;
            float var12 = var6.has(Тц) ? var6.get(ЧЕ).getAsFloat() : (var7 != null && var7.has(ЧЗ) ? var7.get(ЧН).getAsFloat() : var10);
            boolean var13 = var6.has(ЧЩ) ? var6.get(Ча).getAsBoolean() : var7 == null || !var7.has(Чс) || var7.get(Чх).getAsBoolean();
            JsonObject var14 = var6.getAsJsonObject(Ч必);
            JsonObject var15 = var7 == null ? null : var7.getAsJsonObject(ЧП);
            JsonObject var16 = var8 == null ? null : var8.getAsJsonObject(Чф);

            for (Entry var18 : var14.entrySet()) {
               JsonObject var19 = ((JsonElement)var18.getValue()).getAsJsonObject();
               JsonObject var20 = var15 != null && var15.has((String)var18.getKey()) ? var15.getAsJsonObject((String)var18.getKey()) : var19;
               JsonObject var21 = var16 != null && var16.has((String)var18.getKey()) ? var16.getAsJsonObject((String)var18.getKey()) : null;
               EmoteAnimationClip.VectorTrack var22 = readVectorTrack(var21 != null && var21.has(Чл) ? var21.get(ЧД) : var19.get(ЧШ));
               EmoteAnimationClip.VectorTrack var23 = readVectorTrack(var21 != null && var21.has(ЧР) ? var21.get(Чз) : var19.get(Чр));
               EmoteAnimationClip.ScalarTrack var24 = readScalarTrack(getAliasedProperty(var20, ЧГ, Чт));
               EmoteAnimationClip.ScalarTrack var25 = readScalarTrack(var20.get(ЧА));
               var9.put((String)var18.getKey(), new EmoteAnimationClip.BoneTracks(var22, var23, var24, var25));
               var10 = Math.max(var10, Math.max(var22.end(), var23.end()));
            }

            var29 = new EmoteAnimationClip(var9, var10, var11, var12, var13);
         } catch (Throwable var27) {
            if (var3 != null) {
               try {
                  var4.close();
               } catch (Throwable var26) {
                  var27.addSuppressed(var26);
               }
            }

            throw var27;
         }

         if (var3 != null) {
            var3.close();
         }

         return var29;
      } catch (Exception var281) {
         return new EmoteAnimationClip(Map.of(), 0.05F, 0.0F, 0.05F, true);
      }
   }

   public float resolveTime(float time, boolean loop) {
      if (!loop) {
         return Math.min(time, this.length);
      } else if (time < this.loopEnd) {
         return time;
      } else {
         float var3 = this.loopEnd - this.loopStart;
         return var3 <= 1.0E-4F ? this.length : this.loopStart + (time - this.loopStart) % var3;
      }
   }

   public float getLength() {
      return this.length;
   }

   private static Vector3f readVector(JsonElement element) {
      if (element != null && element.isJsonArray()) {
         JsonArray var1 = element.getAsJsonArray();
         return new Vector3f(var1.get(0).getAsFloat(), var1.get(1).getAsFloat(), var1.get(2).getAsFloat());
      } else {
         return new Vector3f();
      }
   }

   private EmoteAnimationClip(Map<String, EmoteAnimationClip.BoneTracks> boneTracks, float length, float loopStart, float loopEnd, boolean easingBefore) {
      this.boneTracks = boneTracks;
      this.length = Math.max(0.05F, length);
      this.loopStart = Math.clamp(loopStart, 0.0F, this.length);
      this.loopEnd = Math.max(this.length, loopEnd);
      this.easingBefore = easingBefore;
   }

   private static EmoteAnimationClip.VectorTrack readVectorTrack(JsonElement element) {
      if (element != null && !element.isJsonNull()) {
         if (element.isJsonArray()) {
            return new EmoteAnimationClip.VectorTrack(List.of(new EmoteAnimationClip.VectorKeyframe(0.0F, readVector(element), ЧЮ)));
         } else {
            JsonObject var1 = element.getAsJsonObject();
            if (var1.has(Чъ)) {
               String var9 = var1.has(ЧЛ) ? var1.get(ЧO).getAsString() : ЧТ;
               return new EmoteAnimationClip.VectorTrack(List.of(new EmoteAnimationClip.VectorKeyframe(0.0F, readVector(var1.get(ЧЧ)), var9)));
            } else {
               ArrayList var2 = new ArrayList();

               for (Entry var4 : var1.entrySet()) {
                  if (!((String)var4.getKey()).equals(Чв)) {
                     JsonElement var5 = (JsonElement)var4.getValue();
                     String var7 = Чж;
                     Vector3f var6;
                     if (var5.isJsonObject()) {
                        JsonObject var8 = var5.getAsJsonObject();
                        var6 = readVector(var8.get(Чщ));
                        if (var8.has(Ч7)) {
                           var7 = var8.get(Чl).getAsString();
                        }
                     } else {
                        var6 = readVector(var5);
                     }

                     var2.add(new EmoteAnimationClip.VectorKeyframe(Float.parseFloat((String)var4.getKey()), var6, var7));
                  }
               }

               var2.sort(Comparator.comparingDouble(EmoteAnimationClip.VectorKeyframe::time));
               return new EmoteAnimationClip.VectorTrack(var2);
            }
         }
      } else {
         return EmoteAnimationClip.VectorTrack.EMPTY;
      }
   }

   private static JsonElement getAliasedProperty(JsonObject object, String primaryKey, String fallbackKey) {
      return object.has(primaryKey) ? object.get(primaryKey) : object.get(fallbackKey);
   }

   private static EmoteAnimationClip.ScalarTrack readScalarTrack(JsonElement element) {
      if (element != null && !element.isJsonNull()) {
         if (element.isJsonPrimitive()) {
            return new EmoteAnimationClip.ScalarTrack(List.of(new EmoteAnimationClip.ScalarKeyframe(0.0F, element.getAsFloat(), Чо)));
         } else {
            JsonObject var1 = element.getAsJsonObject();
            if (var1.has(ЧЪ)) {
               String var9 = var1.has(Чй) ? var1.get(ЧЯ).getAsString() : ЧЦ;
               return new EmoteAnimationClip.ScalarTrack(List.of(new EmoteAnimationClip.ScalarKeyframe(0.0F, var1.get(Ч4).getAsFloat(), var9)));
            } else {
               ArrayList var2 = new ArrayList();

               for (Entry var4 : var1.entrySet()) {
                  if (!((String)var4.getKey()).equals(Чя)) {
                     JsonElement var5 = (JsonElement)var4.getValue();
                     String var7 = Ч5;
                     float var6;
                     if (var5.isJsonObject()) {
                        JsonObject var8 = var5.getAsJsonObject();
                        var6 = var8.get(Чэ).getAsFloat();
                        if (var8.has(Ч2)) {
                           var7 = var8.get(Ч6).getAsString();
                        }
                     } else {
                        var6 = var5.getAsFloat();
                     }

                     var2.add(new EmoteAnimationClip.ScalarKeyframe(Float.parseFloat((String)var4.getKey()), var6, var7));
                  }
               }

               var2.sort(Comparator.comparingDouble(EmoteAnimationClip.ScalarKeyframe::time));
               return new EmoteAnimationClip.ScalarTrack(var2);
            }
         }
      } else {
         return EmoteAnimationClip.ScalarTrack.EMPTY;
      }
   }

   public EmoteAnimationClip.BonePose sampleBone(String boneName, float time) {
      EmoteAnimationClip.BoneTracks var3 = this.boneTracks.get(boneName);
      return var3 == null
         ? EmoteAnimationClip.BonePose.ZERO
         : new EmoteAnimationClip.BonePose(
            var3.rotation.sample(time, this.loopStart, this.loopEnd, this.easingBefore),
            var3.position.sample(time, this.loopStart, this.loopEnd, this.easingBefore),
            var3.bendDirection.sample(time, this.loopStart, this.loopEnd, this.easingBefore),
            var3.bend.sample(time, this.loopStart, this.loopEnd, this.easingBefore),
            !var3.rotation.frames().isEmpty(),
            !var3.position.frames().isEmpty(),
            !var3.bend.frames().isEmpty()
         );
   }

   public static record BonePose(
      Vector3f rotation, Vector3f position, float bendDirection, float bend, boolean hasRotation, boolean hasPosition, boolean hasBend
   ) {
      private static final EmoteAnimationClip.BonePose ZERO = new EmoteAnimationClip.BonePose(new Vector3f(), new Vector3f(), 0.0F, 0.0F, false, false, false);
   }

   private static record BoneTracks(
      EmoteAnimationClip.VectorTrack rotation,
      EmoteAnimationClip.VectorTrack position,
      EmoteAnimationClip.ScalarTrack bendDirection,
      EmoteAnimationClip.ScalarTrack bend
   ) {
   }

   private static record ScalarKeyframe(float time, float value, String easing) {
   }

   private static record ScalarTrack(List<EmoteAnimationClip.ScalarKeyframe> frames) {
      private static final EmoteAnimationClip.ScalarTrack EMPTY = new EmoteAnimationClip.ScalarTrack(List.of());

      float sample(float time, float loopStart, float loopEnd, boolean easingBefore) {
         if (this.frames.isEmpty()) {
            return 0.0F;
         } else if (this.frames.size() != 1 && !(time <= this.frames.getFirst().time)) {
            for (int var5 = 1; var5 < this.frames.size(); var5++) {
               EmoteAnimationClip.ScalarKeyframe sx = this.frames.get(var5);
               if (time <= sx.time) {
                  EmoteAnimationClip.ScalarKeyframe sxx = this.frames.get(var5 - 1);
                  float sxxx = (time - sxx.time) / Math.max(1.0E-4F, sx.time - sxx.time);
                  sxxx = EmoteAnimationClip.VectorTrack.ease(easingBefore ? sx.easing : sxx.easing, Math.clamp(sxxx, 0.0F, 1.0F));
                  return Mth.lerp(sxxx, sxx.value, sx.value);
               }
            }

            if (loopEnd > this.frames.getLast().time) {
               EmoteAnimationClip.ScalarKeyframe var9 = this.frames.stream().filter(var1x -> var1x.time >= loopStart).findFirst().orElse(null);
               if (var9 != null) {
                  EmoteAnimationClip.ScalarKeyframe sx = this.frames.getLast();
                  float sxx = var9.time + loopEnd - loopStart;
                  float sxxx = (time - sx.time) / Math.max(1.0E-4F, sxx - sx.time);
                  sxxx = EmoteAnimationClip.VectorTrack.ease(easingBefore ? var9.easing : sx.easing, Math.clamp(sxxx, 0.0F, 1.0F));
                  return Mth.lerp(sxxx, sx.value, var9.value);
               }
            }

            return this.frames.getLast().value;
         } else {
            return this.frames.getFirst().value;
         }
      }
   }

   private static record VectorKeyframe(float time, Vector3f value, String easing) {
   }

   private static record VectorTrack(List<EmoteAnimationClip.VectorKeyframe> frames) {
      private static final EmoteAnimationClip.VectorTrack EMPTY = new EmoteAnimationClip.VectorTrack(List.of());

      Vector3f sample(float time, float loopStart, float loopEnd, boolean easingBefore) {
         if (this.frames.isEmpty()) {
            return new Vector3f();
         } else if (this.frames.size() != 1 && !(time <= this.frames.getFirst().time)) {
            for (int var5 = 1; var5 < this.frames.size(); var5++) {
               EmoteAnimationClip.VectorKeyframe sx = this.frames.get(var5);
               if (time <= sx.time) {
                  EmoteAnimationClip.VectorKeyframe sxx = this.frames.get(var5 - 1);
                  float sxxx = (time - sxx.time) / Math.max(1.0E-4F, sx.time - sxx.time);
                  sxxx = ease(easingBefore ? sx.easing : sxx.easing, Math.clamp(sxxx, 0.0F, 1.0F));
                  return new Vector3f(sxx.value).lerp(sx.value, sxxx);
               }
            }

            if (loopEnd > this.frames.getLast().time) {
               EmoteAnimationClip.VectorKeyframe var9 = this.frames.stream().filter(var1x -> var1x.time >= loopStart).findFirst().orElse(null);
               if (var9 != null) {
                  EmoteAnimationClip.VectorKeyframe sx = this.frames.getLast();
                  float sxx = var9.time + loopEnd - loopStart;
                  float sxxx = (time - sx.time) / Math.max(1.0E-4F, sxx - sx.time);
                  sxxx = ease(easingBefore ? var9.easing : sx.easing, Math.clamp(sxxx, 0.0F, 1.0F));
                  return new Vector3f(sx.value).lerp(var9.value, sxxx);
               }
            }

            return new Vector3f(this.frames.getLast().value);
         } else {
            return new Vector3f(this.frames.getFirst().value);
         }
      }

      private static float ease(String easing, float progress) {
         return switch (easing) {
            case "easeInQuad" -> progress * progress;
            case "easeOutQuad" -> 1.0F - (1.0F - progress) * (1.0F - progress);
            case "easeInOutQuad" -> progress < 0.5F ? 2.0F * progress * progress : 1.0F - (float)Math.pow((double)(-2.0F * progress + 2.0F), 2.0) * 0.5F;
            case "easeInCubic" -> progress * progress * progress;
            case "easeOutCubic" -> 1.0F - (float)Math.pow((double)(1.0F - progress), 3.0);
            case "easeInOutCubic" -> progress < 0.5F
            ? 4.0F * progress * progress * progress
            : 1.0F - (float)Math.pow((double)(-2.0F * progress + 2.0F), 3.0) * 0.5F;
            case "easeInSine" -> 1.0F - (float)Math.cos((double)progress * Math.PI * 0.5);
            case "easeInOutSine" -> -((float)Math.cos(Math.PI * (double)progress) - 1.0F) * 0.5F;
            case "step" -> 0.0F;
            default -> progress;
         };
      }

      float end() {
         return this.frames.isEmpty() ? 0.0F : this.frames.getLast().time;
      }
   }
}
