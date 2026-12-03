package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;

public final class ChatArithmeticSolver {
   private static final String ъй = "+-−–—*×xXхХ·/÷:";
   private static final String ъЯ = null;
   private static final String Щд衣 = new String("+-−–—*×xXхХ·/÷:");
   private static final String ЩдХ = new String("=?");
   private static final double Щд1 = 1.0E-9;
   private static final double Щдн = 100.0;
   private static final double Щд_ = 100.0;
   private static final int Щд0 = 65440;
   private static final int Щду = 65279;
   private static final int ЩдI = 65536;
   private static final int Щды = 65536;
   private static final String Щдш = new String("+-−–—*×xXхХ·/÷:");

   private static boolean т(char var0) {
      return Character.isWhitespace(var0)
         || Character.isSpaceChar(var0)
         || var0 == 12644
         || var0 == 4447
         || var0 == 4448
         || var0 == 'ﾠ'
         || var0 == 10240
         || var0 >= 8203 && var0 <= 8207
         || var0 == 8288
         || var0 == '\ufeff';
   }

   private static String ь(List<Long> var0, List<Character> var1) {
      ArrayList<Double> var2 = new ArrayList<>();
      ArrayList<Character> var3 = new ArrayList<>();
      double var4 = (double)var0.getFirst().longValue();

      for (int var6 = 0; var6 < var1.size(); var6++) {
         char var7 = var1.get(var6);
         double var8 = (double)var0.get(var6 + 1).longValue();
         if (var7 == '*') {
            var4 *= var8;
         } else if (var7 == '/') {
            if (var8 == 0.0) {
               return null;
            }

            var4 /= var8;
         } else {
            var2.add(var4);
            var3.add(var7);
            var4 = var8;
         }
      }

      var2.add(var4);
      double var10 = var2.getFirst();

      for (int var11 = 0; var11 < var3.size(); var11++) {
         var10 = var3.get(var11) == '+' ? var10 + var2.get(var11 + 1) : var10 - var2.get(var11 + 1);
      }

      long var12 = Math.round(var10);
      return Math.abs(var10 - (double)var12) < 1.0E-9 ? Long.toString(var12) : Double.toString((double)Math.round(var10 * 100.0) / 100.0);
   }

   public static String ь(List<Component> var0, ChatArithmeticSolver.GlyphWidth var1) {
      ArrayList<ChatArithmeticSolver.NumberToken> var2 = new ArrayList<>();

      for (Component var4 : var0) {
         ь(var4, var1, var2);
      }

      if (var2.isEmpty()) {
         return null;
      } else {
         var2.sort(Comparator.comparingDouble(ChatArithmeticSolver.NumberToken::x));
         ArrayList var8 = new ArrayList();
         ArrayList var9 = new ArrayList();
         boolean var5 = true;

         for (ChatArithmeticSolver.NumberToken var7 : var2) {
            if (var7.number) {
               if (!var5) {
                  return null;
               }

               var8.add(Long.parseLong(var7.value));
               var5 = false;
            } else {
               if (var5) {
                  return null;
               }

               var9.add(ь(var7.value.charAt(0)));
               var5 = true;
            }
         }

         return !var5 && !var8.isEmpty() ? ь(var8, var9) : null;
      }
   }

   private static char ь(char var0) {
      return switch (var0) {
         case '+' -> '+';
         case '-', '–', '—', '−' -> '-';
         case '/', ':', '÷' -> '/';
         default -> '*';
      };
   }

   private ChatArithmeticSolver() {
   }

   public static boolean нВ(String var0) {
      boolean var1 = false;

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         if (!Character.isDigit(var3) && Щд衣.indexOf(var3) < 0) {
            if (!т(var3) && ЩдХ.indexOf(var3) < 0) {
               return false;
            }
         } else {
            var1 = true;
         }
      }

      return var1;
   }

   private static void ь(StringBuilder var0, float var1, List<ChatArithmeticSolver.NumberToken> var2) {
      if (!var0.isEmpty()) {
         var2.add(new ChatArithmeticSolver.NumberToken(var0.toString(), true, var1));
         var0.setLength(0);
      }
   }

   private static void ь(Component var0, ChatArithmeticSolver.GlyphWidth var1, List<ChatArithmeticSolver.NumberToken> var2) {
      float[] var3 = new float[]{0.0F};
      StringBuilder var4 = new StringBuilder();
      float[] var5 = new float[]{0.0F};
      var0.getVisualOrderText().accept((var5xx, var6, var7) -> {
         float var8 = var1.И(var7, var6);
         boolean var9 = var6.isObfuscated();
         if (var7 == 10) {
            ь(var4, var5[0], var2);
            var3[0] = 0.0F;
            return true;
         } else {
            if (!var9 && var7 < 65536 && Character.isDigit((char)var7)) {
               if (var4.isEmpty()) {
                  var5[0] = var3[0];
               }

               var4.append((char)var7);
            } else {
               ь(var4, var5[0], var2);
               if (!var9 && var7 < 65536 && Щдш.indexOf((char)var7) >= 0) {
                  var2.add(new ChatArithmeticSolver.NumberToken(Character.toString((char)var7), false, var3[0]));
               }
            }

            var3[0] += var8;
            return true;
         }
      });
      ь(var4, var5[0], var2);
   }

   public interface GlyphWidth {
      float И(int var1, Style var2);
   }

   private static record NumberToken(String value, boolean number, float x) {
   }
}
