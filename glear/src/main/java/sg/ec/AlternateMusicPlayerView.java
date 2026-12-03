package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class AlternateMusicPlayerView {
   private final Runnable Г;
   private final List<AlternateMusicPlayerView.ButtonHitbox> Е0 = new ArrayList<>();
   private final Map<String, Float> ЗА = new HashMap<>();
   private final Map<Integer, Float> Зг = new HashMap<>();
   private final LyricOrbitRenderer lyricOrbitRenderer = new LyricOrbitRenderer();
   private final CubicEaseOutAnimation cubicEaseOutAnimation = new CubicEaseOutAnimation(310L);
   private List<String> Еу = List.of();
   private List<LyricWrapping.WrappedLine> ЕI = List.of();
   private String Пы = "";
   private int фВ = -1;
   private float фИ;
   private float ф9;
   private float фк;
   private float ф3;
   private float ф衣;
   private float фХ;
   private float ф1;
   private float фн;
   private float ф_;
   private float ф0;
   private float фу;
   private float фI;
   private boolean сЛ;
   private static final long хГ诶 = 310L;
   private static final float хГБ = 1280.0F;
   private static final float хГ西 = 720.0F;
   private static final float хГК = 760.0F;
   private static final float хГ弟 = 612.0F;
   private static final float хГО = 14.0F;
   private static final int хГВ = -9734525;
   private static final int хГЬ = -13616571;
   private static final float хГУ = 90.0F;
   private static final float хГб = 0.22F;
   private static final int хГС = 861825401;
   private static final int хГд = -1541922261;
   private static final float хГИ = 90.0F;
   private static final float хГ9 = 9.0F;
   private static final float хГк = 760.0F;
   private static final float хГ3 = 612.0F;
   private static final float хГ衣 = 28.0F;
   private static final float хГХ = 18.0F;
   private static final int хГ1 = 570425344;
   private static final float хГн = 760.0F;
   private static final float хГ_ = 612.0F;
   private static final float хГ0 = 28.0F;
   private static final int хГу = -802541511;
   private static final int хГI = -451272664;
   private static final float хГы = 90.0F;
   private static final float хГш = 760.0F;
   private static final float хГц = 612.0F;
   private static final float хтЕ = 28.0F;
   private static final int хтЗ = 612338584;
   private static final float хтН = 20.0F;
   private static final float хтЩ = 24.0F;
   private static final float хта = 180.0F;
   private static final float хтс = 15.0F;
   private static final float хтх = 180.0F;
   private static final float хт必 = 180.0F;
   private static final float хтП = 15.0F;
   private static final int хтф = -10062461;
   private static final int хтл = -13616055;
   private static final float хтД = 90.0F;
   private static final String хтШ = new String("♪");
   private static final float хтР = 66.0F;
   private static final float хтз = 110.0F;
   private static final float хтр = 54.0F;
   private static final int хтГ = -3879210;
   private static final float хтт = 0.5F;
   private static final float хтА = 180.0F;
   private static final float хтг = 180.0F;
   private static final float хтЖ = 15.0F;
   private static final int хтЭ = 550886627;
   private static final float хтЙ = 222.0F;
   private static final String хтФ = new String("Музыка не играет");
   private static final float хтЮ = 53.0F;
   private static final float хтъ = 153.0F;
   private static final float хтЛ = 23.0F;
   private static final int хтO = -591878;
   private static final String хтТ = new String("Твой текущий трек");
   private static final float хтЧ = 83.0F;
   private static final float хтв = 153.0F;
   private static final float хтж = 17.0F;
   private static final int хтщ = -4866359;
   private static final float хт7 = 131.0F;
   private static final float хтl = 147.0F;
   private static final float хто = 4.0F;
   private static final int хтЪ = 1165722768;
   private static final float хтй = 3.0F;
   private static final float хтЯ = 4.0F;
   private static final int хтЦ = -1117190;
   private static final float хт4 = 22.0F;
   private static final float хтя = 11.0F;
   private static final int хт5 = -4865844;
   private static final float хтэ = 0.5F;
   private static final float хт2 = 11.0F;
   private static final float хт6 = 22.0F;
   private static final float хт8 = 11.0F;
   private static final int хтю = -4865844;
   private static final float хтм = 0.5F;
   private static final String хть = new String("previous");
   private static final float хти = 18.0F;
   private static final float хте = 182.0F;
   private static final float хтМ = 37.0F;
   private static final String хтч = new String("pause");
   private static final String хтп = new String("play");
   private static final float хтЫ = 73.0F;
   private static final float хт诶 = 182.0F;
   private static final float хтБ = 37.0F;
   private static final String хт西 = new String("next");
   private static final float хтК = 128.0F;
   private static final float хт弟 = 182.0F;
   private static final float хтО = 37.0F;
   private static final String хтВ = new String("close");
   private static final float хтЬ = 733.0F;
   private static final float хтУ = 24.0F;
   private static final float хтб = 26.0F;
   private static final float хтС = 405.0F;
   private static final float хтд = 35.0F;
   private static final float хтИ = 324.0F;
   private static final float хт9 = 542.0F;
   private static final String хтк = new String("Здесь появится");
   private static final float хт3 = 228.0F;
   private static final float хт衣 = 24.0F;
   private static final int хтХ = -6576461;
   private static final float хт1 = 0.5F;
   private static final String хтн = new String("текст твоего трека");
   private static final float хт_ = 264.0F;
   private static final float хт0 = 24.0F;
   private static final int хту = -9667960;
   private static final float хтI = 0.5F;
   private static final float хты = 20.0F;
   private static final float хтш = 228.0F;
   private static final float хтц = 350.0F;
   private static final float хАЕ = 0.1F;
   private static final float хАЗ = 29.0F;
   private static final float хАН = 43.0F;
   private static final float хАЩ = 12.0F;
   private static final float хАа = 3.0F;
   private static final float хАс = 6.0F;
   private static final float хАх = 20.0F;
   private static final float хА必 = 228.0F;
   private static final float хАП = 350.0F;
   private static final float хАф = 0.001F;
   private static final float хАл = 9.0F;
   private static final float хАД = 22.0F;
   private static final int хАШ = 16777215;
   private static final String хАР = new String("close");
   private static final double хАз = 1.0E9;
   private static final double хАр = 0.55;
   private static final double хАГ = 0.5;
   private static final float хАт = 1.8F;
   private static final float хАА = 10.0F;
   private static final String хАг = new String("AgЙру0123456789");
   private static final float хАЖ = 0.5F;
   private static final float хАЭ = 18.0F;
   private static final float хАЙ = 192.0F;
   private static final float хАФ = 44.0F;
   private static final float хАЮ = 44.0F;
   private static final float хАъ = 78.0F;
   private static final float хАЛ = 206.0F;
   private static final float хАO = 255.0F;
   private static final float хАТ = 0.62F;
   private static final float хАЧ = 0.12F;
   private static final float хАв = 0.45F;
   private static final float хАж = 620.0F;
   private static final float хАщ = 32.0F;
   private static final int хА7 = 11647941;
   private static final float хАl = 0.5F;
   private static final float хАо = 2.3F;
   private static final float хАЪ = 0.01F;
   private static final float хАй = 32.0F;
   private static final float хАЯ = 255.0F;
   private static final int хАЦ = 16185595;
   private static final float хА4 = 0.5F;
   private static final float хАя = 2.3F;
   private static final String хА5 = new String("\\s+");
   private static final String хАэ = new String(" ");
   private static final float хА2 = 32.0F;
   private static final String хА6 = new String(" ");
   private static final float хА8 = 32.0F;
   private static final float хАю = 255.0F;
   private static final int хАм = 16185595;
   private static final float хАь = 32.0F;
   private static final float хАи = 0.5F;
   private static final float хАе = 4.0F;
   private static final float хАМ = 32.0F;
   private static final float хАч = 0.5F;
   private static final float хАп = 32.0F;

   private void Ы(MusicPlaybackController var1, float var2, float var3, float var4, float var5) {
      LyricsLookup var6 = LyricsLookup.getInstance();
      if (var1.Др()) {
         var6.method_441__void(var1.Дь(), var1.Д5(), var1.method_43d__long());
      }

      LyricsLookup.PlaybackFrame var7 = var1.Др() ? var6.ъ(var1.method_43b__long(), var1.method_43d__long()) : null;
      if (var7 != null && var7.ok()) {
         String var8 = var1.Дь() + "\n" + var1.Д5();
         if (!var8.equals(this.Пы) || !var7.lines().equals(this.Еу) || Math.abs(this.ф_ - var4) > 0.1F) {
            this.ф_ = var4;
            this.Пы = var8;
            this.Еу = List.copyOf(var7.lines());
            this.Зг.clear();
            this.ЕI = LyricWrapping.wrap(this.Еу, var4, var1x -> (double)MusicGuiDrawing.textWidth(var1x, 32.0F * this.фк, true));
            this.фВ = -1;
         }

         float[] var9 = new float[this.ЕI.size()];
         float var10 = 0.0F;
         int var11 = 0;

         for (int var12 = 0; var12 < this.ЕI.size(); var12++) {
            if (var12 > 0 && this.ЕI.get(var12).line() != this.ЕI.get(var12 - 1).line()) {
               var10 += 29.0F * this.фк;
            }

            var9[var12] = var10;
            var10 += 43.0F * this.фк;
            if (this.ЕI.get(var12).line() < var7.line()) {
               var11 = var12 + 1;
            }
         }

         var11 = Math.min(var11, Math.max(0, this.ЕI.size() - 1));
         float var21 = this.ЕI.isEmpty() ? 0.0F : var9[var11];
         this.cubicEaseOutAnimation.update();
         float var13 = this.фИ + (this.ф9 - this.фИ) * (float)this.cubicEaseOutAnimation.value();
         if (this.фВ != var11) {
            this.фИ = this.фВ < 0 ? var21 : var13;
            this.ф9 = var21;
            this.cubicEaseOutAnimation.snapTo(0.0);
            this.cubicEaseOutAnimation.animateTo(1.0);
            this.фВ = var11;
         }

         float var14 = this.фИ + (this.ф9 - this.фИ) * (float)this.cubicEaseOutAnimation.value();
         float var15 = 1.0F - (float)Math.exp((double)(-this.фI * 12.0F));
         boolean var16 = this.Зг.isEmpty();

         for (int var17 = 0; var17 < this.Еу.size(); var17++) {
            float var18 = var17 == var7.line() ? 1.0F : 0.0F;
            float var19 = this.Зг.getOrDefault(var17, var16 ? var18 : 0.0F);
            this.Зг.put(var17, var19 + (var18 - var19) * var15);
         }

         MusicGuiDrawing.withScissor(
            var2 - 3.0F * this.фк,
            var3,
            var4 + 6.0F * this.фк,
            var5,
            () -> {
               for (int var7x = 0; var7x < this.ЕI.size(); var7x++) {
                  LyricWrapping.WrappedLine var8x = this.ЕI.get(var7x);
                  float var9x = var3 + 192.0F * this.фк + var9[var7x] - var14;
                  if (!(var9x < var3 - 44.0F * this.фк) && !(var9x > var3 + var5 + 44.0F * this.фк)) {
                     boolean var10x = var8x.line() == var7.line();
                     float var11x = this.Зг.getOrDefault(var8x.line(), 0.0F);
                     float var12x = Math.clamp(Math.min(var9x - var3, var3 + var5 - var9x) / (78.0F * this.фк), 0.0F, 1.0F);
                     float var13x = Math.abs(var9x - (var3 + 206.0F * this.фк));
                     int var14x = Math.round(255.0F * var12x * (0.62F * var11x + (1.0F - var11x) * Math.max(0.12F, 0.45F - var13x / (620.0F * this.фк))));
                     Ы(var8x.text(), var2, var9x, 32.0F * this.фк, var14x << 24 | 11647941, true, 0.5F + (1.0F - var11x) * 2.3F);
                     if (!var10x) {
                        if (var11x > 0.01F && var8x.line() < var7.line()) {
                           Ы(
                              var8x.text(),
                              var2,
                              var9x,
                              32.0F * this.фк,
                              Math.round(255.0F * var12x * var11x) << 24 | 16185595,
                              true,
                              0.5F + (1.0F - var11x) * 2.3F
                           );
                        }
                     } else {
                        String[] var15x = var8x.text().split(хА5);
                        int var16x = var7.word() < 0 ? var15x.length : Math.clamp((long)(var7.word() - var8x.wordOffset()), 0, var15x.length);
                        String var17x = String.join(хАэ, Arrays.copyOf(var15x, var16x));
                        float var18x = MusicGuiDrawing.textWidth(var17x, 32.0F * this.фк, true);
                        if (var16x < var15x.length && var7.word() >= var8x.wordOffset()) {
                           String var19x = var17x + (var17x.isEmpty() ? "" : хА6) + var15x[var16x];
                           var18x += (MusicGuiDrawing.textWidth(var19x, 32.0F * this.фк, true) - var18x) * var7.wordProgress();
                        }

                        int var21x = Math.round(255.0F * var12x * var11x) << 24 | 16185595;
                        if (var16x == var15x.length) {
                           Ы(var8x.text(), var2, var9x, 32.0F * this.фк, var21x, true, 0.5F);
                        } else if (var18x > 0.0F) {
                           MusicGuiDrawing.withScissor(
                              var2 - 2.0F * this.фк,
                              var3,
                              var18x + 4.0F * this.фк,
                              var5,
                              () -> Ы(var8x.text(), var2, var9x, 32.0F * this.фк, var21x, true, 0.5F)
                           );
                        }
                     }
                  }
               }
            }
         );
         String var22 = this.Еу.get(Math.clamp((long)var7.line(), 0, this.Еу.size() - 1));
         this.lyricOrbitRenderer
            .у(var22, this.Еу, var7.line(), var7.wordProgress(), var1.Ди(), this.ф3 + 20.0F * this.фк, this.ф衣 + 228.0F * this.фк, 350.0F * this.фк, this.фк);
      } else {
         this.Пы = "";
         this.фВ = -1;
         this.Зг.clear();
         Ы(var1.Др() ? var6.method_35_43d() : хтк, var2, var3 + 228.0F * this.фк, 24.0F * this.фк, -6576461, true, 0.5F);
         if (!var1.Др()) {
            Ы(хтн, var2, var3 + 264.0F * this.фк, 24.0F * this.фк, -9667960, true, 0.5F);
         }

         this.lyricOrbitRenderer.у("", List.of(), 0, 0.0F, false, this.ф3 + 20.0F * this.фк, this.ф衣 + 228.0F * this.фк, 350.0F * this.фк, this.фк);
      }
   }

   private void Й(double var1) {
      MusicPlaybackController var3 = MusicPlaybackController.Д();
      if (var3.method_43d__long() > 0L) {
         var3.method_32((long)(Math.clamp((var1 - (double)this.фХ) / (double)this.фн, 0.0, 1.0) * (double)var3.method_43d__long()));
      }
   }

   void Ы(MusicPlaybackController var1, int var2, int var3, float var4, float var5, float var6, float var7) {
      this.фк = Math.min((float)var2 / 1280.0F, (float)var3 / 720.0F);
      this.ф3 = ((float)var2 - 760.0F * this.фк) / 2.0F;
      this.ф衣 = ((float)var3 - 612.0F * this.фк) / 2.0F + (1.0F - var7) * 14.0F * this.фк;
      this.ф0 = var4;
      this.фу = var5;
      this.фI = var6;
      String var8 = var1.ДЮ();
      MusicGuiDrawing.drawGradient(0.0F, 0.0F, (float)var2, (float)var3, -9734525, -13616571, 90.0F);
      MediaArtworkTextures.Ю(var8, (float)var2, (float)var3, 0.22F);
      MusicGuiDrawing.drawGradient(0.0F, 0.0F, (float)var2, (float)var3, 861825401, -1541922261, 90.0F);
      MusicGuiDrawing.drawShadow(this.ф3, this.ф衣 + 9.0F * this.фк, 760.0F * this.фк, 612.0F * this.фк, 28.0F * this.фк, 18.0F * this.фк, 0.0F, 570425344);
      MusicGuiDrawing.drawGradient(this.ф3, this.ф衣, 760.0F * this.фк, 612.0F * this.фк, 28.0F * this.фк, -802541511, -451272664, 90.0F);
      MusicGuiDrawing.drawOutline(this.ф3, this.ф衣, 760.0F * this.фк, 612.0F * this.фк, 28.0F * this.фк, this.фк, 612338584);
      this.Е0.clear();
      float var9 = this.ф3 + 20.0F * this.фк;
      float var10 = this.ф衣 + 24.0F * this.фк;
      if (!MediaArtworkTextures.М(var8, var9, var10, 180.0F * this.фк, 15.0F * this.фк, 1.0F)) {
         MusicGuiDrawing.drawGradient(var9, var10, 180.0F * this.фк, 180.0F * this.фк, 15.0F * this.фк, -10062461, -13616055, 90.0F);
         Ы(хтШ, var9 + 66.0F * this.фк, var10 + 110.0F * this.фк, 54.0F * this.фк, -3879210, false, 0.5F);
      }

      MusicGuiDrawing.drawOutline(var9, var10, 180.0F * this.фк, 180.0F * this.фк, 15.0F * this.фк, this.фк, 550886627);
      float var11 = this.ф3 + 222.0F * this.фк;
      this.Ы(var1.Др() ? var1.Д5() : хтФ, var11, this.ф衣 + 53.0F * this.фк, 153.0F * this.фк, 23.0F * this.фк, -591878, true);
      this.Ы(var1.Дь().isBlank() ? хтТ : var1.Дь(), var11, this.ф衣 + 83.0F * this.фк, 153.0F * this.фк, 17.0F * this.фк, -4866359, false);
      this.фХ = var11;
      this.ф1 = this.ф衣 + 131.0F * this.фк;
      this.фн = 147.0F * this.фк;
      MusicGuiDrawing.drawRoundedRect(this.фХ, this.ф1, this.фн, 4.0F * this.фк, 2.0F * this.фк, 1165722768);
      float var12 = this.фн * var1.РБ();
      MusicGuiDrawing.drawRoundedRect(this.фХ, this.ф1, Math.max(3.0F * this.фк, var12), 4.0F * this.фк, 2.0F * this.фк, -1117190);
      Ы(var1.ДМ(), this.фХ, this.ф1 + 22.0F * this.фк, 11.0F * this.фк, -4865844, false, 0.5F);
      String var13 = "−" + var1.ДЗ();
      Ы(var13, this.фХ + this.фн - MusicGuiDrawing.textWidth(var13, 11.0F * this.фк), this.ф1 + 22.0F * this.фк, 11.0F * this.фк, -4865844, false, 0.5F);
      this.Ы(хть, var11 + 18.0F * this.фк, this.ф衣 + 182.0F * this.фк, 37.0F * this.фк, var1::ьз);
      this.Ы(var1.Ди() ? хтч : хтп, var11 + 73.0F * this.фк, this.ф衣 + 182.0F * this.фк, 37.0F * this.фк, var1::ьт);
      this.Ы(хт西, var11 + 128.0F * this.фк, this.ф衣 + 182.0F * this.фк, 37.0F * this.фк, var1::ь2);
      this.Ы(хтВ, this.ф3 + 733.0F * this.фк, this.ф衣 + 24.0F * this.фк, 26.0F * this.фк, this.Г);
      this.Ы(var1, this.ф3 + 405.0F * this.фк, this.ф衣 + 35.0F * this.фк, 324.0F * this.фк, 542.0F * this.фк);
   }

   static void Ы(String var0, float var1, float var2, float var3, int var4, boolean var5, float var6) {
      SdfFont var7 = MusicGuiDrawing.font(var5);
      GuiRenderContext.drawStyledText(var7, var0, var1, GuiRenderContext.getTextCenteredY(var7, хАг, var2, var3), var3, var4, 0.0F, var6, 1.0F);
   }

   AlternateMusicPlayerView(Runnable var1) {
      this.Г = var1;
   }

   void 弟(double var1, double var3) {
      if (var1 >= (double)this.фХ && var1 <= (double)(this.фХ + this.фн) && Math.abs(var3 - (double)this.ф1) < (double)(10.0F * this.фк)) {
         this.сЛ = true;
         this.Й(var1);
      } else {
         for (AlternateMusicPlayerView.ButtonHitbox var6 : this.Е0) {
            if (var6.contains(var1, var3)) {
               var6.action.run();
               return;
            }
         }
      }
   }

   private void Ы(String var1, float var2, float var3, float var4, Runnable var5) {
      AlternateMusicPlayerView.ButtonHitbox var6 = new AlternateMusicPlayerView.ButtonHitbox(var2, var3, var4, var5);
      boolean var7 = var6.contains((double)this.ф0, (double)this.фу);
      float var8 = this.ЗА
         .compute(var1, (var2x, var3x) -> var3x == null ? 0.0F : var3x + ((float)(var7 ? 1 : 0) - var3x) * (1.0F - (float)Math.exp((double)(-this.фI * 18.0F))));
      if (var8 > 0.001F) {
         MusicGuiDrawing.drawRoundedRect(var2 - var4 / 2.0F, var3 - var4 / 2.0F, var4, var4, 9.0F * this.фк, Math.round(22.0F * var8) << 24 | 16777215);
      }

      MusicControlIcons.draw(var1, var2, var3, (float)(var1.equals(хАР) ? 12 : 27) * this.фк);
      this.Е0.add(var6);
   }

   private void Ы(String var1, float var2, float var3, float var4, float var5, int var6, boolean var7) {
      float var8 = Math.max(0.0F, MusicGuiDrawing.textWidth(var1, var5, var7) - var4);
      float var9 = var8 == 0.0F ? 0.0F : (float)((1.0 - Math.cos((double)System.nanoTime() / 1.0E9 * 0.55)) * 0.5) * var8;
      MusicGuiDrawing.withScissor(var2, var3 - var5, var4, var5 * 1.8F, () -> Ы(var1, var2 - var9, var3, var5, var6, var7, 0.5F));
   }

   void а_() {
      this.фВ = -1;
      this.Зг.clear();
      this.lyricOrbitRenderer.ФВ();
   }

   void method_38(double var1) {
      if (this.сЛ) {
         this.Й(var1);
      }
   }

   void аК() {
      this.сЛ = false;
   }

   private static record ButtonHitbox(float x, float y, float size, Runnable action) {
      boolean contains(double var1, double var3) {
         return Math.abs(var1 - (double)this.x) <= (double)(this.size / 2.0F) && Math.abs(var3 - (double)this.y) <= (double)(this.size / 2.0F);
      }
   }
}
