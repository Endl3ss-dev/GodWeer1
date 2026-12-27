package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.stream.Stream;

public final class AimMotionLibrary {
   private static final int Щт = 8;
   public static final int ЩА;
   private static final double Е西 = 0.0;
   private static final double ЕК = 0.0;
   private static final double Е弟 = 0.0;
   private static final double ЕО = 0.0;
   private static final double ЕВ = 0.0;
   private static final double ЕЬ = 0.0;
   private static final double ЕУ = 0.0;
   private static final int Щг = 0;
   private static final double Еб = 0.0;
   private static final double ЕС = 0.0;
   private static final double Ед = 0.0;
   private static final double ЕИ = 0.0;
   private static final double Е9 = 0.0;
   private static final double Ек = 0.0;
   private static final double Е3 = 0.0;
   private static final int ЩЖ = 0;
   private static final double Е衣 = 0.0;
   private static final double ЕХ = 0.0;
   private static final int ЩЭ = 0;
   private static final double х必Г = 2.0;
   public final int ЩЙ;
   public final int ЩФ;
   public final int ЩЮ;
   public final int Щъ;
   private final float[] Т;
   private final float[] Ч;
   private final float[] в;
   private final float[] ж;
   private final float[] щ;
   private final byte[] с;
   private final int[] Г;
   private final byte[] х;
   private final int[][] field_417__intArray2;
   private static final double х必т = 6.0;
   private static final String х必А = new String("#");
   private static final String х必г = new String(",");
   private static final String х必Ж = new String("step");
   private static final String х必Э = new String("step");
   private static final String х必Й = new String("tick");
   private static final String х必Ф = new String("step");
   private static final String х必Ю = new String("session");
   private static final String х必ъ = new String("episode");
   private static final String х必Л = new String("err_yaw");
   private static final String х必O = new String("err_pitch");
   private static final String х必Т = new String("dyaw");
   private static final String х必Ч = new String("dpitch");
   private static final String х必в = new String("game_tick");
   private static final String х必ж = new String("#");
   private static final String х必щ = new String(",");
   private static final String х必7 = new String("pre_dyaw");
   private static final String х必l = new String("pre_dpitch");
   private static final String х必о = new String("episode");
   private static final String х必Ъ = new String("episode");
   private static final String х必й = new String("session");
   private static final String х必Я = new String("session");
   private static final String х必Ц = new String("game_tick");
   private static final String х必4 = new String("game_tick");
   private static final String х必я = new String("tick");
   private static final String х必5 = new String("time_ms");
   private static final String х必э = new String("time_ms");
   private static final double х必2 = 100.0;
   private static final String х必6 = new String("err_yaw");
   private static final String х必8 = new String("err_pitch");
   private static final String х必ю = new String("dyaw");
   private static final String х必м = new String("dpitch");
   private static final String х必ь = new String("pre_dyaw");
   private static final String х必и = new String("pre_dpitch");
   private static final double х必е = 3.0;
   private static final double х必М = 0.5;
   private static final double х必ч = 3.0;
   private static final double х必п = 0.5;
   private static final double х必Ы = 1.5;
   private static final double х必诶 = 1.5;
   private static final double х必Б = 2.0;
   private static final double х必西 = 2.0;
   private static final String х必К = new String("pre_dyaw");
   private static final String х必弟 = new String("pre_dpitch");
   private static final String х必О = new String(".csv");
   private static final double х必В = 0.5;
   private static final double х必Ь = 0.2;
   private static final double х必У = 0.3;
   private static final double[][] field_417__doubleArray2 = new double[4][6];

   public AimMotionLibrary.ReplayCursor С() {
      return new AimMotionLibrary.ReplayCursor();
   }

   private static void С(Map<String, Integer> var0, boolean var1, int var2, List<String[]> var3, List<AimMotionLibrary.MotionSample> var4) {
      int var5 = var3.size() / var2;
      if (var5 != 0) {
         double[][] var6 = new double[var5][];
         double[][] var7 = new double[var5][];
         boolean[] var8 = new boolean[var5];

         for (int var9 = 0; var9 < var5; var9++) {
            String[] var10 = var3.get(var9 * var2);
            var6[var9] = new double[]{method_421__double(var0, var10, х必6), method_421__double(var0, var10, х必8)};
            var7[var9] = new double[2];

            for (int var11 = 0; var11 < var2; var11++) {
               String[] var12 = var3.get(var9 * var2 + var11);
               var7[var9][0] = var7[var9][0] + method_421__double(var0, var12, х必ю);
               var7[var9][1] = var7[var9][1] + method_421__double(var0, var12, х必м);
            }

            var8[var9] = Double.isFinite(var6[var9][0]) && Double.isFinite(var6[var9][1]) && Double.isFinite(var7[var9][0]) && Double.isFinite(var7[var9][1]);
         }

         double[] var14 = null;
         if (var1) {
            double var15 = method_421__double(var0, var3.get(0), х必ь) * (double)var2;
            double var18 = method_421__double(var0, var3.get(0), х必и) * (double)var2;
            if (Double.isFinite(var15) && Double.isFinite(var18)) {
               var14 = new double[]{var15, var18};
            }
         }

         int var16 = 0;

         for (int var17 = 0; var17 <= var5; var17++) {
            if (var17 >= var5 || !var8[var17]) {
               if (var17 - var16 >= 8) {
                  var4.add(
                     new AimMotionLibrary.MotionSample(
                        Arrays.copyOfRange(var6, var16, var17), Arrays.copyOfRange(var7, var16, var17), var16 == 0 ? var14 : null
                     )
                  );
               }

               var16 = var17 + 1;
            }
         }
      }
   }

   private static boolean С(Map<String, Integer> var0, String var1, boolean var2, String[] var3, String[] var4) {
      if (!method_421__String_10kvj7p(var0, var3, х必о).equals(method_421__String_10kvj7p(var0, var4, х必Ъ))
         || !method_421__String_10kvj7p(var0, var3, х必й).equals(method_421__String_10kvj7p(var0, var4, х必Я))
         || method_421__double(var0, var4, var1) - method_421__double(var0, var3, var1) != 1.0) {
         return true;
      } else if (!var2) {
         return false;
      } else {
         double var5 = method_421__double(var0, var4, х必Ц) - method_421__double(var0, var3, х必4);
         return var1.equals(х必я) ? var5 != 1.0 : var5 < 0.0 || var5 > 1.0 || method_421__double(var0, var4, х必5) - method_421__double(var0, var3, х必э) > 100.0;
      }
   }

   private static double[][] С(AimMotionLibrary.MotionSample var0) {
      int var1 = var0.err.length;
      double[][] var2 = new double[var1][6];

      for (int var3 = 0; var3 < var1; var3++) {
         var2[var3][0] = var0.err[var3][0];
         var2[var3][1] = var0.err[var3][1];
         double[] var4 = var3 > 0 ? var0.d[var3 - 1] : var0.pre0;
         if (var4 != null) {
            var2[var3][2] = var4[0];
            var2[var3][3] = var4[1];
         }

         if (var3 > 0) {
            var2[var3][4] = AngleStatisticsMath.wrapDegrees(var0.err[var3][0] - var0.err[var3 - 1][0]) + var0.d[var3 - 1][0];
            var2[var3][5] = var0.err[var3][1] - var0.err[var3 - 1][1] + var0.d[var3 - 1][1];
         }
      }

      return var2;
   }

   private static double method_421__double(Map<String, Integer> var0, String[] var1, String var2) {
      try {
         return Double.parseDouble(method_421__String_10kvj7p(var0, var1, var2));
      } catch (NumberFormatException var4) {
         return Double.NaN;
      }
   }

   private static void С(Path var0, List<AimMotionLibrary.MotionSample> var1) throws IOException {
      try (BufferedReader var2 = Files.newBufferedReader(var0, StandardCharsets.UTF_8)) {
         String var3 = var2.readLine();

         while (var3 != null && var3.startsWith(х必А)) {
            var3 = var2.readLine();
         }

         if (var3 == null) {
            return;
         }

         HashMap var4 = new HashMap();
         String[] var5 = var3.trim().split(х必г);

         for (int var6 = 0; var6 < var5.length; var6++) {
            var4.put(var5[var6].trim(), var6);
         }

         String var18 = var4.containsKey(х必Ж) ? х必Э : х必Й;
         int var7 = var18.equals(х必Ф) ? 2 : 1;

         for (String var9 : List.of(х必Ю, х必ъ, var18, х必Л, х必O, х必Т, х必Ч)) {
            if (!var4.containsKey(var9)) {
               return;
            }
         }

         boolean var19 = var4.containsKey(х必в);
         ArrayList<String[]> var20 = new ArrayList<>();

         while ((var3 = var2.readLine()) != null) {
            if (!var3.startsWith(х必ж) && !var3.isBlank()) {
               var20.add(var3.split(х必щ, -1));
            }
         }

         boolean var10 = var4.containsKey(х必7)
            && var4.containsKey(х必l)
            && var20.stream().anyMatch(var1x -> Math.abs(method_421__double(var4, var1x, х必К)) > 0.0 || Math.abs(method_421__double(var4, var1x, х必弟)) > 0.0);
         ArrayList var11 = new ArrayList();
         String[] var12 = null;

         for (String[] var14 : var20) {
            if (var12 != null && С(var4, var18, var19, var12, var14)) {
               С(var4, var10, var7, var11, var1);
               var11.clear();
            }

            var11.add(var14);
            var12 = var14;
         }

         С(var4, var10, var7, var11, var1);
      }
   }

   private static double[] ъ(double[] var0) {
      return new double[]{
         Math.signum(var0[0]) * Math.log1p(Math.abs(var0[0]) / 3.0) * 0.5,
         Math.signum(var0[1]) * Math.log1p(Math.abs(var0[1]) / 3.0) * 0.5,
         var0[2] / 1.5,
         var0[3] / 1.5,
         var0[4] / 2.0,
         var0[5] / 2.0
      };
   }

   private static String method_421__String_10kvj7p(Map<String, Integer> var0, String[] var1, String var2) {
      Integer var3 = var0.get(var2);
      return var3 != null && var3 < var1.length ? var1[var3].trim() : "";
   }

   public static AimMotionLibrary С(List<Path> var0) throws IOException {
      ArrayList<Path> var1 = new ArrayList<>();

      for (Path var3 : var0) {
         if (Files.isDirectory(var3)) {
            try (Stream<Path> var4 = Files.walk(var3)) {
               var1.addAll(var4.filter(var0x -> Files.isRegularFile(var0x) && var0x.getFileName().toString().endsWith(х必О)).sorted().toList());
            }
         }
      }

      ArrayList var11 = new ArrayList();
      int var12 = 0;

      for (Path var5 : var1) {
         int var6 = var11.size();

         try {
            С(var5, var11);
         } catch (RuntimeException | IOException var9) {
            System.out.println("[MotionLibrary] skip " + var5 + ": " + var9);
         }

         if (var11.size() > var6) {
            var12++;
         }
      }

      return new AimMotionLibrary(var11, var12);
   }

   private AimMotionLibrary(List<AimMotionLibrary.MotionSample> var1, int var2) {
      this.ЩЙ = var2;
      this.ЩФ = var1.size();
      int var3 = 0;

      for (AimMotionLibrary.MotionSample var5 : var1) {
         var3 += var5.err.length;
      }

      this.ЩЮ = var3;
      this.Т = new float[var3 * 4 * 6];
      this.Ч = new float[var3];
      this.в = new float[var3];
      this.ж = new float[var3 * 5 * 2];
      this.щ = new float[var3 * 5 * 2];
      this.с = new byte[var3];
      this.Г = new int[var3];
      this.х = new byte[var3];
      int var22 = 0;
      int[] var23 = new int[var3];
      int[] var6 = new int[5];
      int var7 = 0;

      for (AimMotionLibrary.MotionSample var9 : var1) {
         int var10 = var9.err.length;
         double[][] var11 = С(var9);
         double[][] var12 = new double[var10][];

         for (int var13 = 0; var13 < var10; var13++) {
            var12[var13] = ъ(var11[var13]);
         }

         double[][] var27 = new double[var10][];

         for (int var14 = 0; var14 + 1 < var10; var14++) {
            var27[var14] = var9.err[var14 + 1];
         }

         var27[var10 - 1] = new double[]{
            AngleStatisticsMath.wrapDegrees(var9.err[var10 - 1][0] + var11[var10 - 1][4] - var9.d[var10 - 1][0]),
            var9.err[var10 - 1][1] + var11[var10 - 1][5] - var9.d[var10 - 1][1]
         };

         for (int var28 = 0; var28 < var10; var28++) {
            int var15 = var7 + var28;

            for (int var16 = 0; var16 < 4 && var28 - var16 >= 0; var16++) {
               for (int var17 = 0; var17 < 6; var17++) {
                  this.Т[(var15 * 4 + var16) * 6 + var17] = (float)(var12[var28 - var16][var17] * field_417__doubleArray2[var16][var17]);
               }
            }

            this.Ч[var15] = (float)var9.d[var28][0];
            this.в[var15] = (float)var9.d[var28][1];
            double var29 = 0.0;
            double var18 = 0.0;

            int var20;
            for (var20 = 0; var20 < 5 && var28 + var20 < var10; var20++) {
               var29 += var9.d[var28 + var20][0];
               var18 += var9.d[var28 + var20][1];
               int var21 = (var15 * 5 + var20) * 2;
               this.ж[var21] = (float)var29;
               this.ж[var21 + 1] = (float)var18;
               this.щ[var21] = (float)Math.max(Math.abs(var27[var28 + var20][0]), 2.0);
               this.щ[var21 + 1] = (float)Math.max(Math.abs(var27[var28 + var20][1]), 6.0);
            }

            this.с[var15] = (byte)var20;
            this.Г[var15] = var28 + 1 < var10 ? var15 + 1 : -1;
            this.х[var15] = (byte)(var9.pre0 == null && var28 < 4 ? var28 : -1);
            var23[var15] = Math.min(var28 + 1, 4);
            var6[var23[var15]]++;
         }

         var7 += var10;
         if (var9.pre0 == null) {
            var22 += var10;
         }
      }

      this.Щъ = var22;
      this.field_417__intArray2 = new int[5][];

      for (int var24 = 1; var24 <= 4; var24++) {
         this.field_417__intArray2[var24] = new int[var6[var24]];
      }

      int[] var25 = new int[5];
      int var26 = 0;

      while (var26 < var3) {
         this.field_417__intArray2[var23[var26]][var25[var23[var26]]++] = var26++;
      }
   }

   static {
      for (int var0 = 0; var0 < 4; var0++) {
         double[] var1 = new double[]{0.5, 0.2, 0.3};

         for (int var2 = 0; var2 < 6; var2++) {
            field_417__doubleArray2[var0][var2] = Math.sqrt(Math.pow(var1[var2 / 2], (double)var0));
         }
      }

      ЩА = 0;
   }

   private static record MotionSample(double[][] err, double[][] d, double[] pre0) {
   }

   public final class ReplayCursor {
      private final Random field_41d__Random_6a59f;
      private final float[] х;
      private final double[] field_41d__doubleArray1;
      private final double[] Щ;
      private int ЕН;
      private double[] а;
      private int ЕЩ;
      public int Еа;
      private static final double ЕУО = 0.1;
      private static final double ЕУВ = 0.35;
      private static final double ЕУЬ = 0.35;
      private static final double ЕУУ = 0.5;
      private static final double ЕУб = 0.5;
      private static final double ЕУС = 3.0;
      private static final double ЕУд = 3.0;
      private static final double ЕУИ = 10.0;

      public ReplayCursor() {
         Objects.requireNonNull(AimMotionLibrary.this);
         super();
         this.field_41d__Random_6a59f = new Random();
         this.х = new float[24];
         this.field_41d__doubleArray1 = new double[5];
         this.Щ = new double[5];
         this.ЕН = -1;
      }

      private double[] О(int var1, boolean var2) {
         boolean var3 = this.ЕН < 0 || var1 != AimMotionLibrary.this.Г[this.ЕН];
         this.Еа = var2 ? this.Еа + 1 : 1;
         this.ЕН = var1;
         double sx = (double)AimMotionLibrary.this.Ч[var1];
         double sxx = (double)AimMotionLibrary.this.в[var1];
         if (var3 && this.а != null && (sx != 0.0 || sxx != 0.0)) {
            sx += 0.35 * (this.а[0] - sx);
            sxx += 0.35 * (this.а[1] - sxx);
         }

         this.а = new double[]{sx, sxx};
         return new double[]{sx, sxx};
      }

      public AimMotionLibrary method_33__CP3CK7jYHw4W751Q_19ff90e() {
         return AimMotionLibrary.this;
      }

      public double[] method_41e__doubleArray1(float[][] var1) {
         if (AimMotionLibrary.this.ЩЮ != 0 && var1.length != 0) {
            this.method_41e__void(var1);
            int var2 = this.ЕН >= 0 ? AimMotionLibrary.this.Г[this.ЕН] : -1;
            double var3 = Double.POSITIVE_INFINITY;
            if (var2 >= 0) {
               var3 = this.О(var2);
               if (var3 <= 1.0) {
                  return this.О(var2, true);
               }
            }

            int[] var5 = AimMotionLibrary.this.field_417__intArray2[this.ЕЩ];
            if (var5.length == 0) {
               var5 = AimMotionLibrary.this.field_417__intArray2[4];
            }

            int[] var6 = new int[6];
            double[] var7 = new double[6];
            Arrays.fill(var6, -1);
            Arrays.fill(var7, Double.POSITIVE_INFINITY);

            for (int var11 : var5) {
               double var12 = this.О(var11);
               if (!(var12 >= var7[5])) {
                  int var14;
                  for (var14 = 5; var14 > 0 && var7[var14 - 1] > var12; var14--) {
                     var7[var14] = var7[var14 - 1];
                     var6[var14] = var6[var14 - 1];
                  }

                  var7[var14] = var12;
                  var6[var14] = var11;
               }
            }

            if (var6[0] < 0) {
               return var2 >= 0 ? this.О(var2, true) : null;
            } else if (var2 >= 0 && var3 <= var7[0] + 1.0) {
               return this.О(var2, true);
            } else {
               int var15 = 1;

               while (var15 < 6 && var6[var15] >= 0 && var7[var15] <= var7[0] + 0.1) {
                  var15++;
               }

               return this.О(var6[this.field_41d__Random_6a59f.nextInt(var15)], false);
            }
         } else {
            return null;
         }
      }

      private void method_41e__void(float[][] var1) {
         int var2 = var1.length;
         this.ЕЩ = Math.min(var2, 4);
         Arrays.fill(this.х, 0.0F);

         for (int var3 = 0; var3 < this.ЕЩ; var3++) {
            float[] var4 = var1[var2 - 1 - var3];
            double[] var5 = AimMotionLibrary.ъ(
               new double[]{(double)var4[0], (double)var4[1], (double)var4[2], (double)var4[3], (double)var4[4], (double)var4[5]}
            );

            for (int var6 = 0; var6 < 6; var6++) {
               this.х[var3 * 6 + var6] = (float)(var5[var6] * AimMotionLibrary.field_417__doubleArray2[var3][var6]);
            }
         }

         float[] var7 = var1[var2 - 1];

         for (int var8 = 0; var8 < 5; var8++) {
            this.field_41d__doubleArray1[var8] = (double)var7[0] + (double)var7[4] * 0.5 * (double)(var8 + 1);
            this.Щ[var8] = (double)var7[1] + (double)var7[5] * 0.5 * (double)(var8 + 1);
         }
      }

      public void ПФ() {
         this.ЕН = -1;
         this.а = null;
         this.Еа = 0;
      }

      private double О(int var1) {
         double var2 = 0.0;
         int var4 = var1 * 4 * 6;
         byte var5 = AimMotionLibrary.this.х[var1];
         int var6 = 0;

         for (int var7 = this.ЕЩ * 6; var6 < var7; var6++) {
            if (var6 / 6 != var5 || var6 % 6 != 2 && var6 % 6 != 3) {
               double var8 = (double)(AimMotionLibrary.this.Т[var4 + var6] - this.х[var6]);
               var2 += var8 * var8;
            }
         }

         byte var15 = AimMotionLibrary.this.с[var1];
         double var16 = 0.0;

         for (int var9 = 0; var9 < var15; var9++) {
            int var10 = (var1 * 5 + var9) * 2;
            double var11 = Math.max(
                  Math.abs(this.field_41d__doubleArray1[var9] - (double)AimMotionLibrary.this.ж[var10]) - (double)AimMotionLibrary.this.щ[var10], 0.0
               )
               / 3.0;
            double var13 = Math.max(Math.abs(this.Щ[var9] - (double)AimMotionLibrary.this.ж[var10 + 1]) - (double)AimMotionLibrary.this.щ[var10 + 1], 0.0)
               / 3.0;
            var16 += var11 * var11 + var13 * var13;
         }

         return var2 + 10.0 * var16 / (double)Math.max(1, var15);
      }
   }
}
