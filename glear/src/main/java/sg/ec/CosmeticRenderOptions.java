package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public final class CosmeticRenderOptions {
   private static final String аСЭ = new String("auto");
   public float x;
   public float y;
   public float z;
   public float pitch;
   public float yaw;
   public float roll;
   public float scale = 1.0F;
   public float speed = 1.0F;
   public int tint = 16777215;
   public boolean glow;
   public String playback = аСЭ;
   public final Map<String, String> stateAnimations = new HashMap<>();
   private static final int аСЖ = 16777215;
   private static final String аСФ = new String("auto");
   private static final int аСЙ = 16777215;
   private static final String аСж = new String("auto");
   private static final float аСЮ = 16.0F;
   private static final float аСъ = 16.0F;
   private static final float аСЛ = 16.0F;
   private static final int аСO = 15728880;
   private static final float аСТ = 255.0F;
   private static final float аСЧ = 255.0F;
   private static final float аСв = 255.0F;
   private static final String аСщ = new String("auto");
   private static final String аС7 = new String("auto");
   private static final String аСl = new String("x");
   private static final String аСй = new String("y");
   private static final float аСо = -64.0F;
   private static final float аСЪ = 64.0F;
   private static final String аС4 = new String("z");
   private static final float аСЯ = -64.0F;
   private static final float аСЦ = 64.0F;
   private static final String аСэ = new String("pitch");
   private static final float аСя = -64.0F;
   private static final float аС5 = 64.0F;
   private static final String аС8 = new String("yaw");
   private static final float аС2 = -180.0F;
   private static final float аС6 = 180.0F;
   private static final String аСь = new String("roll");
   private static final float аСю = -180.0F;
   private static final float аСм = 180.0F;
   private static final String аСМ = new String("scale");
   private static final float аСи = -180.0F;
   private static final float аСе = 180.0F;
   private static final String аСЫ = new String("speed");
   private static final float аСч = 0.2F;
   private static final float аСп = 3.0F;
   private static final String аС西 = new String("tint");
   private static final float аС诶 = 0.1F;
   private static final float аСБ = 3.0F;
   private static final String аСК = new String("tint");
   private static final String аСО = new String("glow");
   private static final int аС弟 = 16777215;
   private static final String аСВ = new String("glow");
   private static final String аСЬ = new String("playback");
   private static final String аСУ = new String("playback");
   private static final String аСб = new String("states");
   private static final String аСС = new String("states");
   private static final String аСд = new String("states");
   private static final String аСИ = new String("x");
   private static final String аС9 = new String("y");
   private static final String аСк = new String("z");
   private static final String аС3 = new String("pitch");
   private static final String аС衣 = new String("yaw");
   private static final String аСХ = new String("roll");
   private static final String аС1 = new String("scale");
   private static final String аСн = new String("speed");
   private static final String аС_ = new String("tint");
   private static final String аС0 = new String("glow");
   private static final String аСу = new String("playback");
   private static final String аСI = new String("states");
   private static final Map<String, CosmeticRenderOptions> byCosmetic = new HashMap<>();

   private static float readClampedFloat(JsonObject json, String key, float defaultValue, float minimum, float maximum) {
      float var5 = json.has(key) ? json.get(key).getAsFloat() : defaultValue;
      return Float.isFinite(var5) ? Math.clamp(var5, minimum, maximum) : defaultValue;
   }

   public CosmeticAnimationClip resolveAnimation(CosmeticDefinition definition, String state, CosmeticAnimationClip defaultClip) {
      String var4 = this.playback.equals(аСж) ? this.stateAnimations.getOrDefault(state, аСщ) : this.playback;
      return var4.equals(аС7) ? defaultClip : definition.clip(var4);
   }

   public float getRed() {
      return (float)(this.tint >> 16 & 0xFF) / 255.0F;
   }

   public float getGreen() {
      return (float)(this.tint >> 8 & 0xFF) / 255.0F;
   }

   public void applyTransform(PoseStack pose) {
      pose.translate(this.x / 16.0F, this.y / 16.0F, this.z / 16.0F);
      pose.mulPose(Axis.YP.rotationDegrees(this.yaw));
      pose.mulPose(Axis.XP.rotationDegrees(this.pitch));
      pose.mulPose(Axis.ZP.rotationDegrees(this.roll));
      pose.scale(this.scale, this.scale, this.scale);
   }

   public static CosmeticRenderOptions forCosmetic(CosmeticDefinition definition) {
      return forKey(definition.category().getId() + "/" + definition.name());
   }

   public static void readAll(JsonObject json) {
      byCosmetic.clear();

      for (Entry var2 : json.entrySet()) {
         if (((JsonElement)var2.getValue()).isJsonObject() && ((String)var2.getKey()).length() <= 128) {
            JsonObject var3 = ((JsonElement)var2.getValue()).getAsJsonObject();
            CosmeticRenderOptions var4 = forKey((String)var2.getKey());

            try {
               var4.x = readClampedFloat(var3, аСl, 0.0F, -64.0F, 64.0F);
               var4.y = readClampedFloat(var3, аСй, 0.0F, -64.0F, 64.0F);
               var4.z = readClampedFloat(var3, аС4, 0.0F, -64.0F, 64.0F);
               var4.pitch = readClampedFloat(var3, аСэ, 0.0F, -180.0F, 180.0F);
               var4.yaw = readClampedFloat(var3, аС8, 0.0F, -180.0F, 180.0F);
               var4.roll = readClampedFloat(var3, аСь, 0.0F, -180.0F, 180.0F);
               var4.scale = readClampedFloat(var3, аСМ, 1.0F, 0.2F, 3.0F);
               var4.speed = readClampedFloat(var3, аСЫ, 1.0F, 0.1F, 3.0F);
               if (var3.has(аС西)) {
                  var4.tint = var3.get(аСК).getAsInt() & 16777215;
               }

               if (var3.has(аСО)) {
                  var4.glow = var3.get(аСВ).getAsBoolean();
               }

               if (var3.has(аСЬ)) {
                  var4.playback = var3.get(аСУ).getAsString();
               }

               if (var3.has(аСб) && var3.get(аСС).isJsonObject()) {
                  for (Entry var6 : var3.getAsJsonObject(аСд).entrySet()) {
                     if (((JsonElement)var6.getValue()).isJsonPrimitive()) {
                        var4.stateAnimations.put((String)var6.getKey(), ((JsonElement)var6.getValue()).getAsString());
                     }
                  }
               }
            } catch (RuntimeException var7) {
               var4.reset();
            }
         }
      }
   }

   public CosmeticRenderOptions copyAppearance() {
      CosmeticRenderOptions var1 = new CosmeticRenderOptions();
      var1.tint = this.tint;
      var1.glow = this.glow;
      return var1;
   }

   public int getLight(int light) {
      return this.glow ? 15728880 : light;
   }

   public void reset() {
      this.x = this.y = this.z = this.pitch = this.yaw = this.roll = 0.0F;
      this.scale = this.speed = 1.0F;
      this.tint = 16777215;
      this.glow = false;
      this.playback = аСФ;
      this.stateAnimations.clear();
   }

   public float getBlue() {
      return (float)(this.tint & 0xFF) / 255.0F;
   }

   public static CosmeticRenderOptions forKey(String key) {
      return byCosmetic.computeIfAbsent(key, var0x -> new CosmeticRenderOptions());
   }

   public static JsonObject writeAll() {
      JsonObject var0 = new JsonObject();
      byCosmetic.forEach((var1, var2) -> {
         JsonObject var3 = new JsonObject();
         var3.addProperty(аСИ, var2.x);
         var3.addProperty(аС9, var2.y);
         var3.addProperty(аСк, var2.z);
         var3.addProperty(аС3, var2.pitch);
         var3.addProperty(аС衣, var2.yaw);
         var3.addProperty(аСХ, var2.roll);
         var3.addProperty(аС1, var2.scale);
         var3.addProperty(аСн, var2.speed);
         var3.addProperty(аС_, var2.tint);
         var3.addProperty(аС0, var2.glow);
         var3.addProperty(аСу, var2.playback);
         JsonObject var4 = new JsonObject();
         var2.stateAnimations.forEach(var4::addProperty);
         var3.add(аСI, var4);
         var0.add(var1, var3);
      });
      return var0;
   }
}
