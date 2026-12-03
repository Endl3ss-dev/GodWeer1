package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public class NeuroRotationStrategy extends RotationStrategy {
   private static GruOnnxModel field_417__wCFvTCXP1hbaYD4K_1ssytqp;
   private static boolean field_428__boolean;
   private static GruOnnxModel field_41d__wCFvTCXP1hbaYD4K_1ssytqp;
   private static boolean field_420__boolean;
   private static int а;
   private static AimMotionLibrary field_417__CP3CK7jYHw4W751Q_19ff90e;
   private static boolean field_437__boolean;
   private double field_441__double = 1.0;
   private double field_445__double;
   private double field_5fc5__double;
   public static final int field_441__int = 40;
   private static final int field_445__int = 0;
   private static final double field_41f__double = 0.0;
   private static final double ф = 0.0;
   private static final double л = 0.0;
   private static final double Д = 0.0;
   private static final double field_428__double = 0.0;
   private static final double field_420__double = 0.0;
   private final ArrayDeque<float[]> field_417__ArrayDeque_tt8jl3 = new ArrayDeque<>();
   private final Random field_417__Random_6a59f = new Random();
   private int field_5fc5__int = -1;
   private double field_437__double;
   private double field_440__double;
   private double Г = Double.NaN;
   private double т;
   private double А = Double.NaN;
   private double г = Double.NaN;
   private Vec3 field_417__Vec3_1tpvibv;
   private boolean field_440__boolean;
   private NeuroRotationStrategy.InferenceMode field_417__GtjIEIqySKo2NuMa_wAtmuo711cdkDRnv_tko952 = NeuroRotationStrategy.InferenceMode.GRU;
   private NeuroRotationStrategy.InferenceMode field_41d__GtjIEIqySKo2NuMa_wAtmuo711cdkDRnv_tko952;
   private AimMotionLibrary.ReplayCursor field_417__CP3CK7jYHw4W751Q_VuuPhMclqRmvqU4B_1g792ju;
   private int field_41f__int;
   private double Ж;
   private double Э;
   private double Й;
   private double Ф;
   private double Ю = Double.NaN;
   private double ъ;
   private double Л;
   private double O;
   private double Т;
   private double Ч;
   private double в;
   private double ж;
   private static final double щ = 0.0;
   private static final double field_37 = 0.0;
   private static final double l = 0.0;
   private static final double о = 0.0;
   private Entity field_417__Entity_vffyji;
   private static final String свк = new String("models");
   private static final String св3 = new String("aim_gru.onnx");
   private static final String св衣 = new String("models");
   private static final String свХ = new String("aim_sac.onnx");
   private static final String св1 = new String("dimasik");
   private static final String свн = new String("aim_gru40");
   private static final String св_ = new String("dimasik");
   private static final String св0 = new String("aim_gru");
   private static final String сву = new String("aim_gru_old");
   private static final String свI = new String(" (осталась прежняя модель)");
   private static final String свы = new String(" (осталась прежняя SAC-модель)");
   private static final String свш = new String(" (остались прежние)");
   private static final String свц = new String("%.1f/%.1f");
   private static final double сжЕ = 9.0;
   private static final double сжЗ = 40.0;
   private static final double сжН = 40.0;
   private static final double сжЩ = 0.08;
   private static final double сжа = 0.08;
   private static final double сжс = -90.0;
   private static final double сжх = 90.0;
   private static final double сж必 = -3.0;
   private static final double сжП = 3.0;
   private static final double сжф = -3.0;
   private static final double сжл = 3.0;
   private static final double сжД = -3.0;
   private static final double сжШ = 3.0;
   private static final double сжР = 3.0;
   private static final double сжз = 0.05;
   private static final double сжр = 0.3;
   private static final double сжГ = 0.9;
   private static final double сжт = 90.0;
   private static final double сжА = 0.05;
   private static final double сжг = 2.0;
   private static final double сжЖ = 90.0;
   private static final double сжЭ = 1.5;
   private static final double сжЙ = 1.5;
   private static final double сжФ = 5.0;
   private static final double сжЮ = 5.0;
   private static final double сжъ = 0.4;
   private static final double сжЛ = -0.8;
   private static final double сжO = 0.8;
   private static final double сжТ = -0.8;
   private static final double сжЧ = 0.8;
   private static final double сжв = 0.025;
   private static final double сжж = 6.0;
   private static final double сжщ = 6.0;
   private static final double сж7 = 6.0;
   private static final double сжl = 2.0;
   private static final double сжо = 2.0;
   private static final double сжЪ = 2.0;
   private static final double сжй = 2.0;

   private double[] В(AimMotionLibrary var1, double var2, double var4) {
      if (this.field_41f__int > 0) {
         int var15 = 2 - this.field_41f__int;
         this.field_41f__int = (this.field_41f__int + 1) % 2;
         return this.з(new double[]{this.Ж / (double)var15, this.Э / (double)var15});
      } else {
         double var6;
         double sx;
         if (this.field_417__ArrayDeque_tt8jl3.isEmpty()) {
            double[] sxx = method_412__doubleArray1();
            var6 = sxx[0];
            sx = sxx[1];
         } else {
            var6 = this.Й;
            sx = this.Ф;
         }

         double sxx = 0.0;
         double sxxx = 0.0;
         if (!Double.isNaN(this.Ю)) {
            sxx = AngleStatisticsMath.wrapDegrees(var2 - this.Ю) + var6;
            sxxx = var4 - this.ъ + sx;
         }

         this.field_417__ArrayDeque_tt8jl3
            .addLast(new float[]{(float)var2, (float)var4, (float)var6, (float)sx, (float)sxx, (float)sxxx, (float)Math.log1p(Math.hypot(var2, var4))});

         while (this.field_417__ArrayDeque_tt8jl3.size() > 4) {
            this.field_417__ArrayDeque_tt8jl3.removeFirst();
         }

         this.Ю = var2;
         this.ъ = var4;
         this.Й = 0.0;
         this.Ф = 0.0;
         double[] sxxxx = this.field_417__CP3CK7jYHw4W751Q_VuuPhMclqRmvqU4B_1g792ju
            .method_41e__doubleArray1(this.field_417__ArrayDeque_tt8jl3.toArray(new float[0][]));
         if (sxxxx == null) {
            return null;
         } else {
            this.Ж = sxxxx[0];
            this.Э = sxxxx[1];
            this.field_41f__int = 1;
            return this.з(new double[]{sxxxx[0] / 2.0, sxxxx[1] / 2.0});
         }
      }
   }

   private double В(double var1, double var3) {
      double var5 = Math.exp(-var3 * 0.025);
      return var5 * var1 + Math.sqrt(1.0 - var5 * var5) * this.field_417__Random_6a59f.nextGaussian();
   }

   @Override
   public Vector2f step(Vector2f var1, Vector2f var2) {
      boolean var3 = this.field_417__GtjIEIqySKo2NuMa_wAtmuo711cdkDRnv_tko952 == NeuroRotationStrategy.InferenceMode.REPLAY;
      GruOnnxModel var4 = var3
         ? null
         : (
            this.field_417__GtjIEIqySKo2NuMa_wAtmuo711cdkDRnv_tko952 == NeuroRotationStrategy.InferenceMode.SAC
               ? method_437__wCFvTCXP1hbaYD4K_1ssytqp()
               : method_412__wCFvTCXP1hbaYD4K_1ssytqp()
         );
      AimMotionLibrary var5 = var3 ? method_412__CP3CK7jYHw4W751Q_19ff90e() : null;
      if (var3 ? var5 != null && var5.ЩЮ != 0 : var4 != null) {
         if (this.field_5fc5__int != а || this.field_41d__GtjIEIqySKo2NuMa_wAtmuo711cdkDRnv_tko952 != this.field_417__GtjIEIqySKo2NuMa_wAtmuo711cdkDRnv_tko952) {
            this.onDeactivate();
            this.field_5fc5__int = а;
            this.field_41d__GtjIEIqySKo2NuMa_wAtmuo711cdkDRnv_tko952 = this.field_417__GtjIEIqySKo2NuMa_wAtmuo711cdkDRnv_tko952;
         }

         if (var3
            && (
               this.field_417__CP3CK7jYHw4W751Q_VuuPhMclqRmvqU4B_1g792ju == null
                  || this.field_417__CP3CK7jYHw4W751Q_VuuPhMclqRmvqU4B_1g792ju.method_33__CP3CK7jYHw4W751Q_19ff90e() != var5
            )) {
            this.field_417__CP3CK7jYHw4W751Q_VuuPhMclqRmvqU4B_1g792ju = var5.С();
         }

         if (this.returningToCamera != this.field_440__boolean) {
            this.method_438__void();
            this.field_440__boolean = this.returningToCamera;
         }

         if (this.targetPosition != null) {
            if (this.field_417__Vec3_1tpvibv != null && this.field_417__Vec3_1tpvibv.distanceToSqr(this.targetPosition) > 9.0) {
               this.method_438__void();
            }

            this.field_417__Vec3_1tpvibv = this.targetPosition;
         }

         Entity var6 = this.method_412__Entity_vffyji();
         double[] var7 = В(MC.player, var6, this.targetPosition);
         double[] var8 = this.В(var7);
         double var9 = (double)var2.x + var8[0];
         double var11 = (double)var2.y + var8[1];
         this.А = var9;
         this.г = var11;
         double var13 = AngleStatisticsMath.wrapDegrees(var9 - (double)var1.x);
         double var15 = var11 - (double)var1.y;
         double[] var17 = var3 ? this.В(var5, var13, var15) : this.В(var4, var13, var15, (double)var2.x, var6, var7);
         if (var17 == null) {
            return new Vector2f(var1);
         } else {
            double var18 = this.в;
            double var20 = this.ж;
            this.в = this.В(this.в, 40.0);
            this.ж = this.В(this.ж, 40.0);
            double var22 = var17[0] + (this.в - var18) * this.field_5fc5__double * 0.08 + this.Л;
            double var24 = var17[1] + (this.ж - var20) * this.field_5fc5__double * 0.08 + this.O;
            double var26 = (double)MouseSensitivityMath.quantizeCurrent((float)var22);
            double var28 = (double)MouseSensitivityMath.quantizeCurrent((float)var24);
            this.Л = var22 - var26;
            double var30 = AngleStatisticsMath.clamp((double)var1.y + var28, -90.0, 90.0);
            this.O = var30 == (double)var1.y + var28 ? var24 - var28 : 0.0;
            this.field_437__double = var26;
            this.field_440__double = var30 - (double)var1.y;
            this.Г = var13;
            this.т = var15;
            this.Й = this.Й + this.field_437__double;
            this.Ф = this.Ф + this.field_440__double;
            return new Vector2f((float)((double)var1.x + var26), (float)var30);
         }
      } else {
         return new Vector2f(var1);
      }
   }

   public static synchronized String method_41c__String_10kvj7p() {
      AimMotionLibrary var0 = method_412__CP3CK7jYHw4W751Q_19ff90e();
      if (var0 == null) {
         return "Записи не загружены (" + method_35__Path_cmjjww() + ")";
      } else {
         return var0.ЩЮ == 0
            ? "Повтор записей: нет записей в " + method_35__Path_cmjjww() + " — запиши через AiTester, затем .neuro records"
            : "Повтор записей: "
               + var0.ЩЮ
               + " тиков (~"
               + var0.ЩЮ / 20 / 60
               + " мин), "
               + var0.ЩФ
               + " кусков из "
               + var0.ЩЙ
               + " файлов (aim_gru40, aim_gru и aim_gru_old)"
               + (var0.Щъ > 0 ? ", из них " + var0.Щъ + " тиков старого формата" : "");
      }
   }

   public static synchronized String method_413__String_10kvj7p() {
      try {
         field_417__CP3CK7jYHw4W751Q_19ff90e = AimMotionLibrary.С(method_440__List_1wvunsu());
         field_437__boolean = false;
         а++;
         return method_41c__String_10kvj7p();
      } catch (Exception var1) {
         return "Не удалось прочитать записи " + method_35__Path_cmjjww() + ": " + var1.getMessage() + (field_417__CP3CK7jYHw4W751Q_19ff90e != null ? свш : "");
      }
   }

   private static synchronized GruOnnxModel method_412__wCFvTCXP1hbaYD4K_1ssytqp() {
      if (field_417__wCFvTCXP1hbaYD4K_1ssytqp == null && !field_428__boolean) {
         try {
            field_417__wCFvTCXP1hbaYD4K_1ssytqp = GruOnnxModel.弟(method_437__Path_cmjjww());
            а++;
         } catch (Exception var1) {
            field_428__boolean = true;
            System.out.println("[NeuroRotation] failed to load " + method_437__Path_cmjjww() + ": " + var1);
         }
      }

      return field_417__wCFvTCXP1hbaYD4K_1ssytqp;
   }

   private Entity method_412__Entity_vffyji() {
      if (this.targetPosition != null && MC.level != null && MC.player != null) {
         if (this.field_417__Entity_vffyji != null
            && this.field_417__Entity_vffyji.isAlive()
            && !this.field_417__Entity_vffyji.isRemoved()
            && this.method_412__double(this.field_417__Entity_vffyji) <= 1.0) {
            return this.field_417__Entity_vffyji;
         } else {
            Entity var1 = null;
            double var2 = 1.0;

            for (Entity var5 : MC.level
               .getEntities(MC.player, AABB.ofSize(this.targetPosition, 6.0, 6.0, 6.0), var0 -> var0 instanceof LivingEntity && var0.isAlive())) {
               double var6 = this.method_412__double(var5);
               if (var6 <= var2) {
                  var2 = var6;
                  var1 = var5;
               }
            }

            return this.field_417__Entity_vffyji = var1;
         }
      } else {
         return this.field_417__Entity_vffyji = null;
      }
   }

   private double[] В(double[] var1) {
      this.Т = this.В(this.Т, 1.5);
      this.Ч = this.В(this.Ч, 1.5);
      double var2 = Math.min(var1[1], 5.0);
      double var4 = Math.min(var1[2], 5.0);
      double var6 = this.field_445__double * 0.4;
      return new double[]{
         AngleStatisticsMath.clamp(this.Т * var6 * var2, -0.8 * var2, 0.8 * var2), AngleStatisticsMath.clamp(this.Ч * var6 * var4, -0.8 * var4, 0.8 * var4)
      };
   }

   private double[] В(GruOnnxModel var1, double var2, double var4, double var6, Entity var8, double[] var9) {
      if (this.field_417__ArrayDeque_tt8jl3.isEmpty()) {
         double[] var10 = method_412__doubleArray1();
         this.field_437__double = var10[0] / 2.0;
         this.field_440__double = var10[1] / 2.0;
      }

      double var15 = 0.0;
      double var12 = 0.0;
      if (!Double.isNaN(this.Г)) {
         var15 = AngleStatisticsMath.wrapDegrees(var2 - this.Г) + this.field_437__double;
         var12 = var4 - this.т + this.field_440__double;
      }

      double[] var14 = В(MC.player, var8, var6);
      this.field_417__ArrayDeque_tt8jl3
         .addLast(
            new float[]{
               (float)var2,
               (float)var4,
               (float)this.field_437__double,
               (float)this.field_440__double,
               (float)var15,
               (float)var12,
               (float)Math.log1p(Math.hypot(var2, var4)),
               (float)var14[0],
               (float)var14[1],
               (float)var14[2],
               (float)var14[3],
               (float)var14[4],
               (float)var14[5],
               (float)var9[0],
               (float)var9[1],
               (float)var9[2],
               (float)var9[3]
            }
         );

      while (this.field_417__ArrayDeque_tt8jl3.size() > var1.Нь) {
         this.field_417__ArrayDeque_tt8jl3.removeFirst();
      }

      return this.В(var1);
   }

   public void р(double var1, double var3, double var5) {
      this.field_441__double = var1;
      this.field_445__double = var3;
      this.field_5fc5__double = var5;
   }

   private double method_412__double(Entity var1) {
      AABB var2 = var1.getBoundingBox();
      return Math.sqrt(
         this.targetPosition
            .distanceToSqr(
               Mth.clamp(this.targetPosition.x, var2.minX, var2.maxX),
               Mth.clamp(this.targetPosition.y, var2.minY, var2.maxY),
               Mth.clamp(this.targetPosition.z, var2.minZ, var2.maxZ)
            )
      );
   }

   public NeuroRotationStrategy(Vec3 var1) {
      super(var1, RotationStrategy.UpdateRate.SLOW);
   }

   private void method_438__void() {
      this.field_417__ArrayDeque_tt8jl3.clear();
      if (this.field_417__CP3CK7jYHw4W751Q_VuuPhMclqRmvqU4B_1g792ju != null) {
         this.field_417__CP3CK7jYHw4W751Q_VuuPhMclqRmvqU4B_1g792ju.ПФ();
      }

      this.field_437__double = 0.0;
      this.field_440__double = 0.0;
      this.Г = Double.NaN;
      this.field_41f__int = 0;
      this.Ж = 0.0;
      this.Э = 0.0;
      this.Й = 0.0;
      this.Ф = 0.0;
      this.Ю = Double.NaN;
      this.Т = this.field_417__Random_6a59f.nextGaussian();
      this.Ч = this.field_417__Random_6a59f.nextGaussian();
   }

   private static synchronized AimMotionLibrary method_412__CP3CK7jYHw4W751Q_19ff90e() {
      if (field_417__CP3CK7jYHw4W751Q_19ff90e == null && !field_437__boolean) {
         try {
            field_417__CP3CK7jYHw4W751Q_19ff90e = AimMotionLibrary.С(method_440__List_1wvunsu());
            а++;
         } catch (Exception var1) {
            field_437__boolean = true;
            System.out.println("[NeuroRotation] failed to load records " + method_35__Path_cmjjww() + ": " + var1);
         }
      }

      return field_417__CP3CK7jYHw4W751Q_19ff90e;
   }

   private double[] В(GruOnnxModel var1) {
      GruOnnxModel.MixtureOutput var2;
      try {
         var2 = var1.弟(this.field_417__ArrayDeque_tt8jl3.toArray(new float[0][]));
      } catch (Exception var16) {
         System.out.println("[NeuroRotation] inference failed: " + var16);
         return null;
      }

      double var3 = 0.0;
      double var5 = 0.0;
      if (this.field_417__Random_6a59f.nextDouble() >= 1.0 / (1.0 + Math.exp((double)(-var2.pauseLogit())))) {
         int var7 = this.В(var2.logits());
         double var8 = var1.Е2 * this.field_441__double;
         double var10 = (double)var2.rho()[var7];
         double var12 = this.field_417__Random_6a59f.nextGaussian();
         double var14 = var10 * var12 + Math.sqrt(1.0 - var10 * var10) * this.field_417__Random_6a59f.nextGaussian();
         var3 = (double)var2.means()[var7][0] + Math.exp((double)var2.logStd()[var7][0]) * var12 * var8;
         var5 = (double)var2.means()[var7][1] + Math.exp((double)var2.logStd()[var7][1]) * var14 * var8;
      }

      return new double[]{AngleStatisticsMath.clamp(var3, -var1.Е5, var1.Е5), AngleStatisticsMath.clamp(var5, -var1.Еэ, var1.Еэ)};
   }

   public NeuroRotationStrategy.InferenceMode method_412__GtjIEIqySKo2NuMa_wAtmuo711cdkDRnv_tko952() {
      return this.field_417__GtjIEIqySKo2NuMa_wAtmuo711cdkDRnv_tko952;
   }

   private int В(float[] var1) {
      double var2 = Double.NEGATIVE_INFINITY;

      for (float var7 : var1) {
         var2 = Math.max(var2, (double)var7);
      }

      double[] var10 = new double[var1.length];
      double var11 = 0.0;

      for (int var12 = 0; var12 < var10.length; var12++) {
         var10[var12] = Math.exp((double)var1[var12] - var2);
         var11 += var10[var12];
      }

      double var13 = this.field_417__Random_6a59f.nextDouble() * var11;

      for (int var9 = 0; var9 < var10.length; var9++) {
         var13 -= var10[var9];
         if (var13 <= 0.0) {
            return var9;
         }
      }

      return var10.length - 1;
   }

   public static Path method_440__Path_cmjjww() {
      return MC.gameDirectory.toPath().resolve(св衣).resolve(свХ);
   }

   private static List<Path> method_440__List_1wvunsu() {
      Path var0 = MC.gameDirectory.toPath().resolve(св_);
      return List.of(method_35__Path_cmjjww(), var0.resolve(св0), var0.resolve(сву));
   }

   public static synchronized String method_41d__String_10kvj7p() {
      if (!Files.exists(method_437__Path_cmjjww())) {
         return "Нет файла модели " + method_437__Path_cmjjww() + " — сначала .neuro train";
      } else {
         try {
            GruOnnxModel var0 = GruOnnxModel.弟(method_437__Path_cmjjww());
            GruOnnxModel var1 = field_417__wCFvTCXP1hbaYD4K_1ssytqp;
            field_417__wCFvTCXP1hbaYD4K_1ssytqp = var0;
            field_428__boolean = false;
            а++;
            if (var1 != null) {
               try {
                  var1.close();
               } catch (Exception var3) {
               }
            }

            return "Модель загружена: обучена " + var0.ЕИ + " на " + var0.Ещ + " шагах (" + var0.Ни + "/с)";
         } catch (Exception var41) {
            return "Не удалось загрузить " + method_437__Path_cmjjww() + ": " + var41.getMessage() + (field_417__wCFvTCXP1hbaYD4K_1ssytqp != null ? свI : "");
         }
      }
   }

   private static double[] method_412__doubleArray1() {
      if (MC.player == null) {
         return new double[2];
      } else {
         PlayerStateHistory var0 = DimasikClient.getInstance().getServices().getPlayerStateHistory();
         return new double[]{
            AngleStatisticsMath.wrapDegrees((double)(var0.getYaw() - var0.getPreviousYaw())), (double)(var0.getPitch() - var0.getPreviousPitch())
         };
      }
   }

   @Override
   public void onDeactivate() {
      this.method_438__void();
      this.field_417__Entity_vffyji = null;
      this.Л = 0.0;
      this.O = 0.0;
      this.в = 0.0;
      this.ж = 0.0;
      this.field_417__Vec3_1tpvibv = null;
      this.field_440__boolean = this.returningToCamera;
      this.А = Double.NaN;
      this.г = Double.NaN;
   }

   public static Path method_437__Path_cmjjww() {
      return MC.gameDirectory.toPath().resolve(свк).resolve(св3);
   }

   public void В(NeuroRotationStrategy.InferenceMode var1) {
      this.field_417__GtjIEIqySKo2NuMa_wAtmuo711cdkDRnv_tko952 = var1;
   }

   public static Path method_35__Path_cmjjww() {
      return MC.gameDirectory.toPath().resolve(св1).resolve(свн);
   }

   private static synchronized GruOnnxModel method_437__wCFvTCXP1hbaYD4K_1ssytqp() {
      if (field_41d__wCFvTCXP1hbaYD4K_1ssytqp == null && !field_420__boolean) {
         try {
            field_41d__wCFvTCXP1hbaYD4K_1ssytqp = GruOnnxModel.弟(method_440__Path_cmjjww());
            а++;
         } catch (Exception var1) {
            field_420__boolean = true;
            System.out.println("[NeuroRotation] failed to load " + method_440__Path_cmjjww() + ": " + var1);
         }
      }

      return field_41d__wCFvTCXP1hbaYD4K_1ssytqp;
   }

   public static double[] В(Entity var0, Entity var1, Vec3 var2) {
      Vec3 var3 = var0.getEyePosition();
      double var4 = var0 instanceof Player var6 ? (double)var6.getAttackStrengthScale(0.0F) : 1.0;
      if (var1 == null) {
         double var27 = var2 == null ? 3.0 : var3.distanceTo(var2);
         double var28 = Math.max(var27, 0.05);
         return new double[]{var27, Math.toDegrees(Math.atan(0.3 / var28)), Math.toDegrees(Math.atan(0.9 / var28)), var4};
      } else {
         AABB var26 = var1.getBoundingBox();
         Vec3 var7 = var26.getCenter();
         double var8 = var7.x - var3.x;
         double var10 = var7.z - var3.z;
         double var12 = Math.toDegrees(Math.atan2(-var8, var10));
         double var14 = 0.0;
         if (var3.x > var26.minX && var3.x < var26.maxX && var3.z > var26.minZ && var3.z < var26.maxZ) {
            var14 = 90.0;
         } else {
            for (double var19 : new double[]{var26.minX, var26.maxX}) {
               for (double var24 : new double[]{var26.minZ, var26.maxZ}) {
                  var14 = Math.max(var14, Math.abs(AngleStatisticsMath.wrapDegrees(Math.toDegrees(Math.atan2(-(var19 - var3.x), var24 - var3.z)) - var12)));
               }
            }
         }

         double var29 = Math.max(Math.hypot(var8, var10), 0.05);
         double var30 = (Math.toDegrees(Math.atan2(var26.maxY - var3.y, var29)) - Math.toDegrees(Math.atan2(var26.minY - var3.y, var29))) / 2.0;
         return new double[]{var3.distanceTo(var7), Math.min(var14, 90.0), var30, var4};
      }
   }

   public static synchronized String method_435__String_10kvj7p() {
      GruOnnxModel var0 = method_437__wCFvTCXP1hbaYD4K_1ssytqp();
      return var0 == null ? "SAC-модель не загружена (" + method_440__Path_cmjjww() + ")" : "SAC-модель: дообучена " + var0.ЕИ + ", " + var0.Ни + " шагов/с";
   }

   public static double[] В(Entity var0, Entity var1, double var2) {
      double var4 = Math.toRadians(var2);
      double var6 = Math.sin(var4);
      double var8 = Math.cos(var4);
      double[] var10 = new double[6];

      for (int var11 = 0; var11 < 2; var11++) {
         Entity var12 = var11 == 0 ? var0 : var1;
         if (var12 != null) {
            double var13 = var12.getX() - var12.xo;
            double var15 = var12.getY() - var12.yo;
            double var17 = var12.getZ() - var12.zo;
            var10[3 * var11] = AngleStatisticsMath.clamp(-var13 * var8 - var17 * var6, -3.0, 3.0);
            var10[3 * var11 + 1] = AngleStatisticsMath.clamp(var15, -3.0, 3.0);
            var10[3 * var11 + 2] = AngleStatisticsMath.clamp(-var13 * var6 + var17 * var8, -3.0, 3.0);
         }
      }

      return var10;
   }

   private double[] з(double[] var1) {
      this.Ж = this.Ж - var1[0];
      this.Э = this.Э - var1[1];
      return var1;
   }

   public static synchronized String у() {
      if (!Files.exists(method_440__Path_cmjjww())) {
         return "Нет SAC-модели " + method_440__Path_cmjjww() + " — сначала .neuro sac";
      } else {
         try {
            GruOnnxModel var0 = GruOnnxModel.弟(method_440__Path_cmjjww());
            GruOnnxModel var1 = field_41d__wCFvTCXP1hbaYD4K_1ssytqp;
            field_41d__wCFvTCXP1hbaYD4K_1ssytqp = var0;
            field_420__boolean = false;
            а++;
            if (var1 != null) {
               try {
                  var1.close();
               } catch (Exception var3) {
               }
            }

            return "SAC-модель загружена: дообучена " + var0.ЕИ;
         } catch (Exception var41) {
            return "Не удалось загрузить " + method_440__Path_cmjjww() + ": " + var41.getMessage() + (field_41d__wCFvTCXP1hbaYD4K_1ssytqp != null ? свы : "");
         }
      }
   }

   public static synchronized String method_434__String_10kvj7p() {
      GruOnnxModel var0 = method_412__wCFvTCXP1hbaYD4K_1ssytqp();
      return var0 == null
         ? "Модель не загружена (" + method_437__Path_cmjjww() + ")"
         : "Модель: обучена "
            + var0.ЕИ
            + ", "
            + var0.Ещ
            + " шагов, смесей "
            + var0.Не
            + ", шум "
            + var0.Е2
            + ", "
            + var0.Ни
            + " шагов/с, лимит поворота "
            + String.format(свц, var0.Е5, var0.Еэ)
            + "°/шаг";
   }

   public static enum InferenceMode {
      GRU,
      REPLAY,
      SAC;
   }
}
