package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import ai.onnxruntime.OnnxTensor;
import ai.onnxruntime.OrtEnvironment;
import ai.onnxruntime.OrtException;
import ai.onnxruntime.OrtSession;
import ai.onnxruntime.OrtSession.Result;
import ai.onnxruntime.OrtSession.SessionOptions;
import ai.onnxruntime.OrtSession.SessionOptions.OptLevel;
import java.nio.file.Path;
import java.util.Map;

public final class GruOnnxModel implements AutoCloseable {
   public static final String ЕС = "dimasik.gru.v4";
   private static final String НуН = new String("dimasik.gru.v4");
   private final OrtEnvironment field_417__OrtEnvironment_fz0he1 = OrtEnvironment.getEnvironment();
   private final OrtSession field_417__OrtSession_1cnz3bg;
   private final String Ед;
   public final int Нь;
   public final int Ни;
   public final int Не;
   public final double Е5;
   public final double Еэ;
   public final double Е2;
   public final String ЕИ;
   public final long Ещ;
   private static final String НуЩ = new String("schema");
   private static final String Нуа = new String("schema");
   private static final String Нус = new String("steps_per_second");
   private static final String Нух = new String("features");
   private static final String Ну必 = new String(",");
   private static final String НуП = new String("sequence_length");
   private static final String Нуф = new String("mixtures");
   private static final String Нул = new String("turn_cap_yaw");
   private static final String НуД = new String("turn_cap_pitch");
   private static final String НуШ = new String("noise_scale");
   private static final String НуР = new String("1.0");
   private static final String Нуз = new String("trained_at");
   private static final String Нур = new String("?");
   private static final String НуГ = new String("trained_ticks");
   private static final String Нут = new String("0");
   private static final String НуА = new String("err_yaw");
   private static final String Нуг = new String("err_pitch");
   private static final String НуЖ = new String("prev_dyaw");
   private static final String НуЭ = new String("prev_dpitch");
   private static final String НуЙ = new String("target_vyaw");
   private static final String НуФ = new String("target_vpitch");
   private static final String НуЮ = new String("err_log");
   private static final String Нуъ = new String("player_vside");
   private static final String НуЛ = new String("player_vup");
   private static final String НуO = new String("player_vfwd");
   private static final String НуТ = new String("target_vside");
   private static final String НуЧ = new String("target_vup");
   private static final String Нув = new String("target_vfwd");
   private static final String Нуж = new String("target_distance");
   private static final String Нущ = new String("target_size_yaw");
   private static final String Ну7 = new String("target_size_pitch");
   private static final String Нуl = new String("attack_cooldown");
   public static final String[] П = new String[]{НуА, Нуг, НуЖ, НуЭ, НуЙ, НуФ, НуЮ, Нуъ, НуЛ, НуO, НуТ, НуЧ, Нув, Нуж, Нущ, Ну7, Нуl};

   private GruOnnxModel(Path var1) throws OrtException {
      SessionOptions var2 = new SessionOptions();

      try {
         var2.setIntraOpNumThreads(1);
         var2.setInterOpNumThreads(1);
         var2.setOptimizationLevel(OptLevel.ALL_OPT);
         this.field_417__OrtSession_1cnz3bg = this.field_417__OrtEnvironment_fz0he1.createSession(var1.toString(), var2);
      } catch (Throwable var7) {
         try {
            var2.close();
         } catch (Throwable var5) {
            var7.addSuppressed(var5);
         }

         throw var7;
      }

      var2.close();

      try {
         this.Ед = (String)this.field_417__OrtSession_1cnz3bg.getInputNames().iterator().next();
         Map<String, String> sx = this.field_417__OrtSession_1cnz3bg.getMetadata().getCustomMetadata();
         if (!НуН.equals(sx.get(НуЩ))) {
            throw new IllegalStateException("модель старого формата (" + sx.get(Нуа) + "), нужна dimasik.gru.v4 — переобучи: .neuro train");
         } else {
            this.Ни = Integer.parseInt(弟(sx, Нус));
            if (this.Ни != 40) {
               throw new IllegalStateException("модель обучена на " + this.Ни + " шагов/с, а NeuroRotation работает на 40");
            } else {
               弟(sx, Нух, String.join(Ну必, П));
               this.Нь = Integer.parseInt(弟(sx, НуП));
               this.Не = Integer.parseInt(弟(sx, Нуф));
               this.Е5 = Double.parseDouble(弟(sx, Нул));
               this.Еэ = Double.parseDouble(弟(sx, НуД));
               this.Е2 = Double.parseDouble(sx.getOrDefault(НуШ, НуР));
               this.ЕИ = sx.getOrDefault(Нуз, Нур);
               this.Ещ = Long.parseLong(sx.getOrDefault(НуГ, Нут));
            }
         }
      } catch (RuntimeException | OrtException var6) {
         this.field_417__OrtSession_1cnz3bg.close();
         throw var6;
      }
   }

   private static String 弟(Map<String, String> var0, String var1) {
      String var2 = var0.get(var1);
      if (var2 == null) {
         throw new IllegalStateException("model metadata has no '" + var1 + "'");
      } else {
         return var2;
      }
   }

   private static void 弟(Map<String, String> var0, String var1, String var2) {
      String var3 = 弟(var0, var1);
      if (!var2.equals(var3)) {
         throw new IllegalStateException("model metadata '" + var1 + "' mismatch: model '" + var3 + "', java '" + var2 + "'");
      }
   }

   public static GruOnnxModel 弟(Path var0) throws OrtException {
      return new GruOnnxModel(var0);
   }

   public GruOnnxModel.MixtureOutput 弟(float[][] var1) throws OrtException {
      OnnxTensor var2 = OnnxTensor.createTensor(this.field_417__OrtEnvironment_fz0he1, new float[][][]{var1});

      GruOnnxModel.MixtureOutput var9;
      try {
         Result var3 = this.field_417__OrtSession_1cnz3bg.run(Map.of(this.Ед, var2));

         try {
            float[][] var4 = (float[][])var3.get(0).getValue();
            float[][][] var5 = (float[][][])var3.get(1).getValue();
            float[][][] var6 = (float[][][])var3.get(2).getValue();
            float var7 = Float.NEGATIVE_INFINITY;
            if (var3.size() > 3) {
               var7 = ((float[][])var3.get(3).getValue())[0][0];
            }

            float[] var8 = var3.size() > 4 ? ((float[][])var3.get(4).getValue())[0] : new float[var4[0].length];
            var9 = new GruOnnxModel.MixtureOutput(var4[0], var5[0], var6[0], var7, var8);
         } catch (Throwable var12) {
            if (var3 != null) {
               try {
                  var3.close();
               } catch (Throwable var111) {
                  var12.addSuppressed(var111);
               }
            }

            throw var12;
         }

         if (var3 != null) {
            var3.close();
         }
      } catch (Throwable var131) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var101) {
               var131.addSuppressed(var101);
            }
         }

         throw var131;
      }

      if (var2 != null) {
         var2.close();
      }

      return var9;
   }

   @Override
   public void close() throws OrtException {
      this.field_417__OrtSession_1cnz3bg.close();
   }

   public static record MixtureOutput(float[] logits, float[][] means, float[][] logStd, float pauseLogit, float[] rho) {
   }
}
