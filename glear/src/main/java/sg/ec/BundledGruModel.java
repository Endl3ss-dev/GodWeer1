package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public final class BundledGruModel {
   public static final int о = 17;
   private static final float ЕЩ = 0.0F;
   private static boolean ь;
   private static BundledGruModel field_417__FAq7vRxu6gZ1QmYB_1h1rw9p;
   private final float[][] field_417__floatArray2;
   private final float[][] field_41d__floatArray2;
   private final float[] field_41d__floatArray1;
   private final float[] field_429__floatArray1;
   private final float[][] field_429__floatArray2;
   private final float[] а;
   private final float[] с;
   private final int Ъ;
   private final int й;
   private final int Я;
   private final float Еа;
   private final float Ес;
   private static final String Зыц = new String("assets/dimasik/neuro/ml.json");
   private static final String ЗшЕ = new String("Bundled ML weights missing");
   private static final String ЗшЗ = new String("features");
   private static final String ЗшН = new String("deg");
   private static final String ЗшЩ = new String("units");
   private static final String Зша = new String("Unsupported ML model format");
   private static final String Зшс = new String("hidden");
   private static final String Зшх = new String("mix");
   private static final String Зш必 = new String("freezeCut");
   private static final String ЗшП = new String("freezeCut");
   private static final String Зшф = new String("limits");
   private static final String Зшл = new String("error");
   private static final String ЗшД = new String("error");
   private static final String ЗшШ = new String("gru");
   private static final String ЗшР = new String("wi");
   private static final String Зшз = new String("wh");
   private static final String Зшр = new String("bi");
   private static final String ЗшГ = new String("bh");
   private static final String Зшт = new String("out");
   private static final String ЗшА = new String("w");
   private static final String Зшг = new String("b");
   private static final float ЗшЖ = -4.0F;
   private static final float ЗшЭ = 1.5F;
   private static final float ЗшЙ = -8.0F;
   private static final float ЗшФ = 8.0F;
   private static final float ЗшЮ = 0.95F;

   public int method_43b__int() {
      return this.Ъ;
   }

   public static float method_32(float var0) {
      return (float)Math.tanh((double)var0) * 0.95F;
   }

   private static float[][] method_438__floatArray2(JsonArray var0) {
      float[][] var1 = new float[var0.size()][];

      for (int var2 = 0; var2 < var0.size(); var2++) {
         var1[var2] = method_438__floatArray1(var0.get(var2).getAsJsonArray());
      }

      return var1;
   }

   public static float Ю(float var0) {
      return 1.0F / (1.0F + (float)Math.exp((double)(-var0)));
   }

   public static synchronized BundledGruModel method_438__FAq7vRxu6gZ1QmYB_1h1rw9p() {
      if (!ь) {
         ь = true;

         try (InputStream var0 = BundledGruModel.class.getClassLoader().getResourceAsStream(Зыц)) {
            if (var0 == null) {
               throw new IllegalStateException(ЗшЕ);
            }

            JsonObject var1 = JsonParser.parseReader(new InputStreamReader(var0, StandardCharsets.UTF_8)).getAsJsonObject();
            if (var1.get(ЗшЗ).getAsInt() != 17 || !ЗшН.equals(var1.get(ЗшЩ).getAsString())) {
               throw new IllegalArgumentException(Зша);
            }

            field_417__FAq7vRxu6gZ1QmYB_1h1rw9p = new BundledGruModel(var1);
         } catch (Exception var51) {
            System.err.println("[AttackAura ML] Model load failed: " + var51.getMessage());
         }
      }

      return field_417__FAq7vRxu6gZ1QmYB_1h1rw9p;
   }

   public float[] method_438__floatArray1() {
      return new float[this.Ъ];
   }

   public float[] и(float[] var1, float[] var2) {
      int var3 = this.Ъ;
      float[] var4 = new float[3 * var3];
      float[] var5 = new float[3 * var3];

      for (int var6 = 0; var6 < 3 * var3; var6++) {
         float var7 = this.field_41d__floatArray1[var6];
         float[] var8 = this.field_417__floatArray2[var6];

         for (int var9 = 0; var9 < var8.length; var9++) {
            var7 += var8[var9] * var1[var9];
         }

         var4[var6] = var7;
         float var18 = this.field_429__floatArray1[var6];
         float[] var10 = this.field_41d__floatArray2[var6];

         for (int var11 = 0; var11 < var10.length; var11++) {
            var18 += var10[var11] * var2[var11];
         }

         var5[var6] = var18;
      }

      for (int var12 = 0; var12 < var3; var12++) {
         float var14 = Ю(var4[var12] + var5[var12]);
         float var16 = Ю(var4[var3 + var12] + var5[var3 + var12]);
         float var19 = (float)Math.tanh((double)(var4[2 * var3 + var12] + var14 * var5[2 * var3 + var12]));
         var2[var12] = (1.0F - var16) * var19 + var16 * var2[var12];
      }

      float[] var13 = new float[this.field_429__floatArray2.length];

      for (int var15 = 0; var15 < this.field_429__floatArray2.length; var15++) {
         float var17 = this.а[var15];
         float[] var20 = this.field_429__floatArray2[var15];

         for (int var21 = 0; var21 < var20.length; var21++) {
            var17 += var20[var21] * var2[var21];
         }

         var13[var15] = var17;
      }

      return var13;
   }

   public int method_42f__int() {
      return this.Я;
   }

   public int и(float[] var1, float var2) {
      float var3 = var1[1];

      for (int var4 = 1; var4 < this.й; var4++) {
         var3 = Math.max(var3, var1[1 + 6 * var4]);
      }

      float var7 = 0.0F;

      for (int var5 = 0; var5 < this.й; var5++) {
         var7 += (float)Math.exp((double)(var1[1 + 6 * var5] - var3));
      }

      float var8 = var2 * var7;

      for (int var6 = 0; var6 < this.й; var6++) {
         var8 -= (float)Math.exp((double)(var1[1 + 6 * var6] - var3));
         if (var8 <= 0.0F) {
            return var6;
         }
      }

      return this.й - 1;
   }

   private static float[] method_438__floatArray1(JsonArray var0) {
      float[] var1 = new float[var0.size()];

      for (int var2 = 0; var2 < var0.size(); var2++) {
         var1[var2] = var0.get(var2).getAsFloat();
      }

      return var1;
   }

   public float у(float var1) {
      if (this.с.length == 0) {
         return 0.0F;
      } else {
         float var2 = Math.max(0.0F, Math.min(1.0F, var1)) * (float)(this.с.length - 1);
         int var3 = (int)var2;
         return var3 >= this.с.length - 1 ? this.с[this.с.length - 1] : this.с[var3] + (this.с[var3 + 1] - this.с[var3]) * (var2 - (float)var3);
      }
   }

   public int ц() {
      return this.й;
   }

   public float и(float var1, float var2, boolean var3, float var4, float var5) {
      float var6 = (float)Math.exp((double)Math.max(-4.0F, Math.min(1.5F, var2)));
      float var7 = Math.max(-8.0F, Math.min(8.0F, var1 + var5 * var6 * var4));
      float var8 = var3 ? this.Еа : this.Ес;
      return Math.max(-var8, Math.min(var8, (float)Math.sinh((double)var7)));
   }

   private BundledGruModel(JsonObject var1) {
      this.Ъ = var1.get(Зшс).getAsInt();
      this.й = var1.get(Зшх).getAsInt();
      this.Я = var1.has(Зш必) ? var1.get(ЗшП).getAsInt() : 12;
      JsonArray var2 = var1.getAsJsonArray(Зшф);
      this.Еа = var2.get(0).getAsFloat();
      this.Ес = var2.get(1).getAsFloat();
      this.с = var1.has(Зшл) ? method_438__floatArray1(var1.getAsJsonArray(ЗшД)) : new float[0];
      JsonObject var3 = var1.getAsJsonObject(ЗшШ);
      this.field_417__floatArray2 = method_438__floatArray2(var3.getAsJsonArray(ЗшР));
      this.field_41d__floatArray2 = method_438__floatArray2(var3.getAsJsonArray(Зшз));
      this.field_41d__floatArray1 = method_438__floatArray1(var3.getAsJsonArray(Зшр));
      this.field_429__floatArray1 = method_438__floatArray1(var3.getAsJsonArray(ЗшГ));
      JsonObject var4 = var1.getAsJsonObject(Зшт);
      this.field_429__floatArray2 = method_438__floatArray2(var4.getAsJsonArray(ЗшА));
      this.а = method_438__floatArray1(var4.getAsJsonArray(Зшг));
   }
}
