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
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public final class MusicPlayerScreen extends Screen implements MinecraftAccess {
   private final MusicPlayerHudModule musicPlayerHudModule;
   private final AlternateMusicPlayerView alternateView = new AlternateMusicPlayerView(this::close);
   private int field_417__int;
   private int field_41d__int;
   private final CubicEaseOutAnimation field_417__CubicEaseOutAnimation_czd44p = new CubicEaseOutAnimation(280L);
   private final CubicEaseOutAnimation field_41d__CubicEaseOutAnimation_czd44p = new CubicEaseOutAnimation(260L);
   private final List<MusicPlayerScreen.ButtonHitbox> field_41d__List_1wvunsu = new ArrayList<>();
   private final Map<String, Float> field_41d__Map_i9eozg = new HashMap<>();
   private final LyricKeywordCards lyricKeywordCards = new LyricKeywordCards();
   private boolean field_429__boolean;
   private boolean field_430__boolean;
   private boolean field_441__boolean;
   private boolean field_445__boolean = true;
   private float field_417__float;
   private float field_41d__float;
   private float field_429__float;
   private float field_430__float;
   private float field_441__float;
   private float field_445__float;
   private float 必;
   private float П;
   private float ф;
   private long field_417__long;
   private String field_417__String_10kvj7p = "";
   private List<String> field_429__List_1wvunsu = List.of();
   private List<LyricWrapping.WrappedLine> field_430__List_1wvunsu = List.of();
   private int field_429__int = -1;
   private float л;
   private float Д;
   private float Ш;
   private static final String ЕЯЩ = new String("Музыка");
   private static final long ЕЯа = 280L;
   private static final long ЕЯс = 260L;
   private static final long ЕЯх = 350000000L;
   private static final float ЕЯ必 = 0.016666668F;
   private static final float ЕЯП = 0.05F;
   private static final float ЕЯф = 1.0E9F;
   private static final float ЕЯл = 1280.0F;
   private static final float ЕЯД = 720.0F;
   private static final float ЕЯШ = 370.0F;
   private static final float ЕЯР = 1280.0F;
   private static final float ЕЯз = 80.0F;
   private static final float ЕЯр = 720.0F;
   private static final float ЕЯГ = 40.0F;
   private static final float ЕЯт = 376.0F;
   private static final float ЕЯА = 0.002F;
   private static final float ЕЯг = 255.0F;
   private static final int ЕЯЖ = -16183015;
   private static final float ЕЯЭ = 0.48F;
   private static final int ЕЯЙ = -2078263736;
   private static final int ЕЯФ = -435943154;
   private static final float ЕЯЮ = 90.0F;
   private static final float ЕЯъ = 18.0F;
   private static final float ЕЯЛ = -2.0F;
   private static final float ЕЯO = 278.0F;
   private static final float ЕЯТ = 22.0F;
   private static final float ЕЯЧ = 22.0F;
   private static final int ЕЯв = -13350828;
   private static final int ЕЯж = -15457491;
   private static final float ЕЯщ = 90.0F;
   private static final float ЕЯ7 = 22.0F;
   private static final int ЕЯl = 594200;
   private static final int ЕЯо = -1341583080;
   private static final float ЕЯЪ = 90.0F;
   private static final float ЕЯй = 14.0F;
   private static final float ЕЯЯ = 13.0F;
   private static final float ЕЯЦ = 126.0F;
   private static final float ЕЯ4 = 27.0F;
   private static final float ЕЯя = 14.0F;
   private static final int ЕЯ5 = -1053145006;
   private static final float ЕЯэ = 23.0F;
   private static final float ЕЯ2 = 23.0F;
   private static final float ЕЯ6 = 7.0F;
   private static final float ЕЯ8 = 7.0F;
   private static final float ЕЯю = 4.0F;
   private static final int ЕЯм = -6955777;
   private static final String ЕЯь = new String("Сейчас играет");
   private static final String ЕЯи = new String("На паузе");
   private static final float ЕЯе = 37.0F;
   private static final float ЕЯМ = 26.0F;
   private static final float ЕЯч = 12.0F;
   private static final int ЕЯп = -1707529;
   private static final String ЕЯЫ = new String("Музыка не играет");
   private static final float ЕЯ诶 = 18.0F;
   private static final float ЕЯБ = 31.0F;
   private static final float ЕЯ西 = 36.0F;
   private static final float ЕЯК = 16.0F;
   private static final int ЕЯ弟 = -591108;
   private static final float ЕЯО = 18.0F;
   private static final float ЕЯВ = 13.0F;
   private static final float ЕЯЬ = 36.0F;
   private static final float ЕЯУ = 11.0F;
   private static final int ЕЯб = -4600101;
   private static final float ЕЯС = 296.0F;
   private static final float ЕЯд = 140.0F;
   private static final float ЕЯИ = 22.0F;
   private static final float ЕЯ9 = 325.0F;
   private static final float ЕЯк = 44.0F;
   private static final float ЕЯ3 = 23.0F;
   private static final int ЕЯ衣 = -1181957;
   private static final String ЕЯХ = new String("Запусти трек в своём плеере");
   private static final float ЕЯ1 = 22.0F;
   private static final float ЕЯн = 350.0F;
   private static final float ЕЯ_ = 44.0F;
   private static final float ЕЯ0 = 16.0F;
   private static final int ЕЯу = -6572344;
   private static final float ЕЯI = 44.0F;
   private static final float ЕЯы = 22.0F;
   private static final float ЕЯш = 4.0F;
   private static final int ЕЯц = 1305403627;
   private static final float ЕЦЕ = 4.0F;
   private static final int ЕЦЗ = -918529;
   private static final float ЕЦН = 5.0F;
   private static final float ЕЦЩ = 3.0F;
   private static final float ЕЦа = 10.0F;
   private static final float ЕЦс = 10.0F;
   private static final float ЕЦх = 5.0F;
   private static final int ЕЦ必 = -918529;
   private static final float ЕЦП = 19.0F;
   private static final float ЕЦф = 11.0F;
   private static final int ЕЦл = -5257515;
   private static final float ЕЦД = 22.0F;
   private static final float ЕЦШ = 11.0F;
   private static final float ЕЦР = 19.0F;
   private static final float ЕЦз = 11.0F;
   private static final int ЕЦр = -5257515;
   private static final float ЕЦГ = 414.0F;
   private static final String ЕЦт = new String("previous");
   private static final float ЕЦА = 0.3F;
   private static final float ЕЦг = 35.0F;
   private static final String ЕЦЖ = new String("previous");
   private static final String ЕЦЭ = new String("toggle");
   private static final float ЕЦЙ = 0.5F;
   private static final float ЕЦФ = 35.0F;
   private static final String ЕЦЮ = new String("pause");
   private static final String ЕЦъ = new String("play");
   private static final String ЕЦЛ = new String("next");
   private static final float ЕЦO = 0.7F;
   private static final float ЕЦТ = 35.0F;
   private static final String ЕЦЧ = new String("next");
   private static final float ЕЦв = 448.0F;
   private static final String ЕЦж = new String("ТЕКСТ ПЕСНИ");
   private static final float ЕЦщ = 48.0F;
   private static final float ЕЦ7 = 13.0F;
   private static final int ЕЦl = -8413517;
   private static final float ЕЦо = 82.0F;
   private static final float ЕЦЪ = 680.0F;
   private static final float ЕЦй = 540.0F;
   private static final String ЕЦЯ = new String("close");
   private static final float ЕЦЦ = 37.0F;
   private static final float ЕЦ4 = 32.0F;
   private static final float ЕЦя = 28.0F;
   private static final String ЕЦ5 = new String("close");
   private static final float ЕЦэ = 11.0F;
   private static final float ЕЦ2 = 27.0F;
   private static final float ЕЦ6 = 25.0F;
   private static final float ЕЦ8 = 11.0F;
   private static final int ЕЦю = -9211783;
   private static final float ЕЦм = 454.0F;
   private static final String ЕЦь = new String("Здесь появится текст трека");
   private static final float ЕЦи = 0.44F;
   private static final float ЕЦе = 26.0F;
   private static final int ЕЦМ = -7370092;
   private static final String ЕЦч = new String("Здесь появится текст трека");
   private static final float ЕЦп = 0.44F;
   private static final float ЕЦЫ = 26.0F;
   private static final int ЕЦ诶 = -7370092;
   private static final float ЕЦБ = 454.0F;
   private static final float ЕЦ西 = 0.1F;
   private static final float ЕЦК = 8.0F;
   private static final float ЕЦ弟 = 28.0F;
   private static final float ЕЦО = 62.0F;
   private static final float ЕЦВ = 4.0F;
   private static final float ЕЦЬ = 8.0F;
   private static final float ЕЦУ = 454.0F;
   private static final float ЕЦб = 22.0F;
   private static final int ЕЦС = -1807656857;
   private static final int ЕЦд = -1943651770;
   private static final float ЕЦИ = 90.0F;
   private static final float ЕЦ9 = 22.0F;
   private static final float ЕЦк = 1.2F;
   private static final int ЕЦ3 = 1081907114;
   private static final float ЕЦ衣 = 0.025F;
   private static final float ЕЦХ = 7.0F;
   private static final int ЕЦ1 = 805306368;
   private static final int ЕЦн = -10856353;
   private static final int ЕЦ_ = -12238006;
   private static final float ЕЦ0 = 90.0F;
   private static final float ЕЦу = 0.8F;
   private static final int ЕЦI = 620756991;
   private static final double ЕЦы = 0.001;
   private static final float ЕЦш = 18.0F;
   private static final int ЕЦц = 16777215;
   private static final String Е4Е = new String("close");
   private static final String Е4З = new String("AgЙру0123456789");
   private static final float Е4Н = 0.5F;
   private static final float Е4Щ = 22.0F;
   private static final float Е4а = 44.0F;
   private static final float Е4с = 22.0F;
   private static final float Е4х = 22.0F;
   private static final float Е4必 = 10.0F;
   private static final long Е4П = 5000L;
   private static final long Е4ф = 5000L;
   private static final long Е4л = 220L;
   private static final double Е4Д = 1.0E9;
   private static final double Е4Ш = 0.65;
   private static final double Е4Р = 0.5;
   private static final float Е4з = 20.0F;
   private static final float Е4р = 192.0F;
   private static final float Е4Г = 60.0F;
   private static final float Е4т = 60.0F;
   private static final float Е4А = 60.0F;
   private static final float Е4г = 255.0F;
   private static final float Е4Ж = 48.0F;
   private static final int Е4Э = 6717072;
   private static final String Е4Й = new String("\\s+");
   private static final String Е4Ф = new String(" ");
   private static final float Е4Ю = 48.0F;
   private static final String Е4ъ = new String(" ");
   private static final float Е4Л = 48.0F;
   private static final float Е4O = 48.0F;
   private static final int Е4Т = 15989503;
   private static final float Е4Ч = 4.0F;
   private static final float Е4в = 48.0F;
   private static final int Е4ж = 15989503;
   private static final float Е4щ = 48.0F;

   public MusicPlayerScreen(MusicPlayerHudModule musicPlayerHudModule) {
      super(Component.literal(ЕЯЩ));
      this.musicPlayerHudModule = musicPlayerHudModule;
   }

   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      double var6 = var1.x() * (double)MC.getWindow().getGuiScale();
      if (this.musicPlayerHudModule.usesSecondAppearance()) {
         this.alternateView.method_38(var6);
      } else if (this.field_441__boolean) {
         this.seek(var6);
      }

      return true;
   }

   public void onClose() {
      this.close();
   }

   private void panel(float var1, float var2, float var3, float var4) {
      MusicGuiDrawing.drawGradient(var1, var2, var3, var4, 22.0F * this.field_41d__float, -1807656857, -1943651770, 90.0F);
      MusicGuiDrawing.drawOutline(var1, var2, var3, var4, 22.0F * this.field_41d__float, 1.2F * this.field_41d__float, 1081907114);
   }

   public void close() {
      if (!this.field_429__boolean) {
         this.field_429__boolean = true;
         this.field_441__boolean = false;
         this.field_417__CubicEaseOutAnimation_czd44p.setDurationMs(220L);
         this.field_417__CubicEaseOutAnimation_czd44p.animateTo(0.0);
      }
   }

   private void controlGlyph(String var1, String var2, float var3, float var4) {
      MusicControlIcons.draw(var2, var3, var4, (float)(var1.equals(Е4Е) ? 18 : 25) * this.field_41d__float);
   }

   public boolean isPauseScreen() {
      return false;
   }

   public boolean mouseReleased(MouseButtonEvent var1) {
      this.field_441__boolean = false;
      this.alternateView.аК();
      return true;
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      this.field_417__int = MC.getWindow().getScreenWidth();
      this.field_41d__int = MC.getWindow().getScreenHeight();
      var2 *= MC.getWindow().getGuiScale();
      var3 *= MC.getWindow().getGuiScale();
      this.必 = (float)var2;
      this.П = (float)var3;
      this.field_430__boolean = true;
      long var5 = System.nanoTime();
      if (this.field_417__long != 0L && var5 - this.field_417__long > 350000000L) {
         this.field_429__int = -1;
         this.lyricKeywordCards.skipTransition();
         this.alternateView.а_();
      }

      this.ф = this.field_417__long == 0L ? 0.016666668F : Math.min(0.05F, (float)(var5 - this.field_417__long) / 1.0E9F);
      this.field_417__long = var5;
      this.field_417__CubicEaseOutAnimation_czd44p.animateTo(this.field_429__boolean ? 0.0 : 1.0);
      this.field_417__CubicEaseOutAnimation_czd44p.update();
      this.field_417__float = (float)this.field_417__CubicEaseOutAnimation_czd44p.value();
      this.field_41d__float = Math.min((float)this.field_417__int / 1280.0F, (float)this.field_41d__int / 720.0F);
      this.field_441__float = 370.0F * this.field_41d__float;
      this.field_429__float = ((float)this.field_417__int - 1280.0F * this.field_41d__float) / 2.0F + 80.0F * this.field_41d__float;
      this.field_430__float = ((float)this.field_41d__int - 720.0F * this.field_41d__float) / 2.0F + 40.0F * this.field_41d__float;
      this.field_445__float = this.field_430__float + 376.0F * this.field_41d__float;
      if (this.field_429__boolean && this.field_417__float < 0.002F) {
         MC.gui.setScreen(null);
      }
   }

   public void renderAfterGui() {
      if (this.field_430__boolean) {
         this.field_430__boolean = false;
         if (MusicGuiDrawing.beginScreenDrawing()) {
            try {
               GuiRenderContext.setOpacity(255.0F * this.field_417__float);
               MusicPlaybackController var1 = MusicPlaybackController.Д();
               if (this.musicPlayerHudModule.usesSecondAppearance()) {
                  this.field_41d__List_1wvunsu.clear();
                  this.alternateView.Ы(var1, this.field_417__int, this.field_41d__int, this.必, this.П, this.ф, this.field_417__float);
                  return;
               }

               MusicGuiDrawing.drawRoundedRect(0.0F, 0.0F, (float)this.field_417__int, (float)this.field_41d__int, 0.0F, -16183015);
               MediaArtworkTextures.Ю(var1.ДЮ(), (float)this.field_417__int, (float)this.field_41d__int, 0.48F);
               MusicGuiDrawing.drawGradient(0.0F, 0.0F, (float)this.field_417__int, (float)this.field_41d__int, -2078263736, -435943154, 90.0F);
               float var2 = (1.0F - this.field_417__float) * 18.0F * this.field_41d__float;
               GuiRenderContext.getMatrix().translate(0.0F, -2.0F * var2 / (float)this.field_41d__int, 0.0F);
               this.field_41d__List_1wvunsu.clear();
               float var3 = 278.0F * this.field_41d__float;
               if (!MediaArtworkTextures.М(
                  var1.ДЮ(), this.field_429__float, this.field_430__float, this.field_441__float, var3, 22.0F * this.field_41d__float, 1.0F
               )) {
                  MusicGuiDrawing.drawGradient(
                     this.field_429__float, this.field_430__float, this.field_441__float, var3, 22.0F * this.field_41d__float, -13350828, -15457491, 90.0F
                  );
               }

               MusicGuiDrawing.drawGradient(
                  this.field_429__float, this.field_430__float, this.field_441__float, var3, 22.0F * this.field_41d__float, 594200, -1341583080, 90.0F
               );
               MusicGuiDrawing.drawRoundedRect(
                  this.field_429__float + 14.0F * this.field_41d__float,
                  this.field_430__float + 13.0F * this.field_41d__float,
                  126.0F * this.field_41d__float,
                  27.0F * this.field_41d__float,
                  14.0F * this.field_41d__float,
                  -1053145006
               );
               MusicGuiDrawing.drawRoundedRect(
                  this.field_429__float + 23.0F * this.field_41d__float,
                  this.field_430__float + 23.0F * this.field_41d__float,
                  7.0F * this.field_41d__float,
                  7.0F * this.field_41d__float,
                  4.0F * this.field_41d__float,
                  -6955777
               );
               this.text(
                  var1.Ди() ? ЕЯь : ЕЯи,
                  this.field_429__float + 37.0F * this.field_41d__float,
                  this.field_430__float + 26.0F * this.field_41d__float,
                  12.0F * this.field_41d__float,
                  -1707529,
                  false
               );
               String var4 = var1.Др() ? var1.Д5() : ЕЯЫ;
               this.line(
                  var4.toUpperCase(Locale.ROOT),
                  this.field_429__float + 18.0F * this.field_41d__float,
                  this.field_430__float + var3 - 31.0F * this.field_41d__float,
                  this.field_441__float - 36.0F * this.field_41d__float,
                  16.0F * this.field_41d__float,
                  -591108,
                  true
               );
               this.line(
                  var1.Дь().toUpperCase(Locale.ROOT),
                  this.field_429__float + 18.0F * this.field_41d__float,
                  this.field_430__float + var3 - 13.0F * this.field_41d__float,
                  this.field_441__float - 36.0F * this.field_41d__float,
                  11.0F * this.field_41d__float,
                  -4600101,
                  false
               );
               this.panel(this.field_429__float, this.field_430__float + 296.0F * this.field_41d__float, this.field_441__float, 140.0F * this.field_41d__float);
               this.line(
                  var4,
                  this.field_429__float + 22.0F * this.field_41d__float,
                  this.field_430__float + 325.0F * this.field_41d__float,
                  this.field_441__float - 44.0F * this.field_41d__float,
                  23.0F * this.field_41d__float,
                  -1181957,
                  true
               );
               this.line(
                  var1.Дь().isBlank() ? ЕЯХ : var1.Дь(),
                  this.field_429__float + 22.0F * this.field_41d__float,
                  this.field_430__float + 350.0F * this.field_41d__float,
                  this.field_441__float - 44.0F * this.field_41d__float,
                  16.0F * this.field_41d__float,
                  -6572344,
                  false
               );
               float var5 = this.field_441__float - 44.0F * this.field_41d__float;
               float var6 = this.field_429__float + 22.0F * this.field_41d__float;
               MusicGuiDrawing.drawRoundedRect(var6, this.field_445__float, var5, 4.0F * this.field_41d__float, 2.0F * this.field_41d__float, 1305403627);
               MusicGuiDrawing.drawRoundedRect(
                  var6,
                  this.field_445__float,
                  Math.max(2.0F * this.field_41d__float, var5 * var1.РБ()),
                  4.0F * this.field_41d__float,
                  2.0F * this.field_41d__float,
                  -918529
               );
               MusicGuiDrawing.drawRoundedRect(
                  var6 + var5 * var1.РБ() - 5.0F * this.field_41d__float,
                  this.field_445__float - 3.0F * this.field_41d__float,
                  10.0F * this.field_41d__float,
                  10.0F * this.field_41d__float,
                  5.0F * this.field_41d__float,
                  -918529
               );
               this.text(var1.ДМ(), var6, this.field_445__float + 19.0F * this.field_41d__float, 11.0F * this.field_41d__float, -5257515, false);
               String var7 = "−" + var1.ДЗ();
               this.text(
                  var7,
                  this.field_429__float
                     + this.field_441__float
                     - 22.0F * this.field_41d__float
                     - MusicGuiDrawing.textWidth(var7, 11.0F * this.field_41d__float),
                  this.field_445__float + 19.0F * this.field_41d__float,
                  11.0F * this.field_41d__float,
                  -5257515,
                  false
               );
               float var8 = this.field_430__float + 414.0F * this.field_41d__float;
               this.control(ЕЦт, this.field_429__float + this.field_441__float * 0.3F, var8, 35.0F * this.field_41d__float, ЕЦЖ, var1::ьз, false);
               this.control(
                  ЕЦЭ, this.field_429__float + this.field_441__float * 0.5F, var8, 35.0F * this.field_41d__float, var1.Ди() ? ЕЦЮ : ЕЦъ, var1::ьт, false
               );
               this.control(ЕЦЛ, this.field_429__float + this.field_441__float * 0.7F, var8, 35.0F * this.field_41d__float, ЕЦЧ, var1::ь2, false);
               float var9 = this.field_429__float + 448.0F * this.field_41d__float;
               this.text(ЕЦж, var9, this.field_430__float + 48.0F * this.field_41d__float, 13.0F * this.field_41d__float, -8413517, true);
               this.lyrics(var1, var9, this.field_430__float + 82.0F * this.field_41d__float, 680.0F * this.field_41d__float, 540.0F * this.field_41d__float);
               this.control(
                  ЕЦЯ,
                  (float)this.field_417__int - 37.0F * this.field_41d__float,
                  32.0F * this.field_41d__float,
                  28.0F * this.field_41d__float,
                  ЕЦ5,
                  this::close,
                  false
               );
               String var10 = this.musicPlayerHudModule.getOpenKeyName() + " · свернуть";
               this.text(
                  var10,
                  (float)this.field_417__int - MusicGuiDrawing.textWidth(var10, 11.0F * this.field_41d__float) - 27.0F * this.field_41d__float,
                  (float)this.field_41d__int - 25.0F * this.field_41d__float,
                  11.0F * this.field_41d__float,
                  -9211783,
                  false
               );
            } finally {
               MusicGuiDrawing.endScreenDrawing(true);
            }

            return;
         }
      }
   }

   private void line(String var1, float var2, float var3, float var4, float var5, int var6, boolean var7) {
      float var8 = MusicGuiDrawing.textWidth(var1, var5, var7);
      MusicGuiDrawing.withScissor(var2, var3 - var5, var4, var5 * 2.0F, () -> {
         float var9 = Math.max(0.0F, var8 - var4);
         float var10 = var9 == 0.0F ? 0.0F : (float)((1.0 - Math.cos((double)System.nanoTime() / 1.0E9 * 0.65)) * 0.5) * var9;
         this.text(var1, var2 - var10, var3, var5, var6, var7);
      });
   }

   private void lyrics(MusicPlaybackController var1, float var2, float var3, float var4, float var5) {
      if (!var1.Др()) {
         this.field_417__String_10kvj7p = "";
         this.field_429__int = -1;
         this.lyricKeywordCards.skipTransition();
         this.lyricKeywordCards
            .render("", List.of(), this.field_429__float, this.field_430__float + 454.0F * this.field_41d__float, this.field_441__float, this.field_41d__float);
         this.text(ЕЦь, var2, var3 + var5 * 0.44F, 26.0F * this.field_41d__float, -7370092, false);
      } else {
         LyricsLookup var6 = LyricsLookup.getInstance();
         var6.method_441__void(var1.Дь(), var1.Д5(), var1.method_43d__long());
         LyricsLookup.PlaybackFrame var7 = var6.ъ(var1.method_43b__long(), var1.method_43d__long());
         if (!var7.ok()) {
            this.text(var1.Др() ? var6.method_35_43d() : ЕЦч, var2, var3 + var5 * 0.44F, 26.0F * this.field_41d__float, -7370092, false);
            this.lyricKeywordCards
               .render(
                  "", List.of(), this.field_429__float, this.field_430__float + 454.0F * this.field_41d__float, this.field_441__float, this.field_41d__float
               );
         } else {
            String var8 = var1.Дь() + "\n" + var1.Д5();
            if (!var8.equals(this.field_417__String_10kvj7p) || !var7.lines().equals(this.field_429__List_1wvunsu) || Math.abs(this.Ш - var4) > 0.1F) {
               this.field_417__String_10kvj7p = var8;
               this.field_429__List_1wvunsu = List.copyOf(var7.lines());
               this.Ш = var4;
               this.field_430__List_1wvunsu = LyricWrapping.wrap(
                  this.field_429__List_1wvunsu,
                  var4 - 8.0F * this.field_41d__float,
                  var1x -> (double)MusicGuiDrawing.textWidth(var1x, 48.0F * this.field_41d__float, true)
               );
               this.field_429__int = -1;
            }

            int var9 = 0;
            float[] var10 = new float[this.field_430__List_1wvunsu.size()];
            float var11 = 0.0F;

            for (int var12 = 0; var12 < this.field_430__List_1wvunsu.size(); var12++) {
               if (var12 > 0 && this.field_430__List_1wvunsu.get(var12).line() != this.field_430__List_1wvunsu.get(var12 - 1).line()) {
                  var11 += 28.0F * this.field_41d__float;
               }

               var10[var12] = var11;
               var11 += 62.0F * this.field_41d__float;
               if (this.field_430__List_1wvunsu.get(var12).line() < var7.line()) {
                  var9 = var12 + 1;
               }
            }

            var9 = Math.min(var9, Math.max(0, this.field_430__List_1wvunsu.size() - 1));
            float var17 = this.field_430__List_1wvunsu.isEmpty() ? 0.0F : var10[var9];
            this.field_41d__CubicEaseOutAnimation_czd44p.update();
            float var13 = this.л + (this.Д - this.л) * (float)this.field_41d__CubicEaseOutAnimation_czd44p.value();
            if (this.field_429__int != var9) {
               this.л = this.field_429__int < 0 ? var17 : var13;
               this.Д = var17;
               this.field_41d__CubicEaseOutAnimation_czd44p.snapTo(0.0);
               this.field_41d__CubicEaseOutAnimation_czd44p.animateTo(1.0);
               this.field_429__int = var9;
            }

            float var14 = this.л + (this.Д - this.л) * (float)this.field_41d__CubicEaseOutAnimation_czd44p.value();
            MusicGuiDrawing.withScissor(
               var2 - 4.0F * this.field_41d__float,
               var3,
               var4 + 8.0F * this.field_41d__float,
               var5,
               () -> {
                  for (int var7x = 0; var7x < this.field_430__List_1wvunsu.size(); var7x++) {
                     LyricWrapping.WrappedLine var8x = this.field_430__List_1wvunsu.get(var7x);
                     float var9x = var3 + 192.0F * this.field_41d__float + var10[var7x] - var14;
                     if (!(var9x < var3 - 60.0F * this.field_41d__float) && !(var9x > var3 + var5 + 60.0F * this.field_41d__float)) {
                        float var10x = Math.clamp(Math.min(var9x - var3, var3 + var5 - var9x) / (60.0F * this.field_41d__float), 0.0F, 1.0F);
                        int var11x = Math.round(255.0F * var10x);
                        this.text(var8x.text(), var2, var9x, 48.0F * this.field_41d__float, var11x << 24 | 6717072, true);
                        if (var8x.line() == var7.line()) {
                           String[] var12x = var8x.text().split(Е4Й);
                           int var13x = var7.word() < 0 ? var12x.length : Math.clamp((long)(var7.word() - var8x.wordOffset()), 0, var12x.length);
                           String var14x = String.join(Е4Ф, Arrays.copyOf(var12x, var13x));
                           float var15x = MusicGuiDrawing.textWidth(var14x, 48.0F * this.field_41d__float, true);
                           if (var13x < var12x.length && var7.word() >= var8x.wordOffset()) {
                              String var16x = var14x + (var14x.isEmpty() ? "" : Е4ъ) + var12x[var13x];
                              var15x += (MusicGuiDrawing.textWidth(var16x, 48.0F * this.field_41d__float, true) - var15x) * var7.wordProgress();
                           }

                           if (var13x == var12x.length) {
                              this.text(var8x.text(), var2, var9x, 48.0F * this.field_41d__float, var11x << 24 | 15989503, true);
                           } else if (var15x > 0.0F) {
                              MusicGuiDrawing.withScissor(
                                 var2 - 2.0F * this.field_41d__float,
                                 var3,
                                 var15x + 4.0F * this.field_41d__float,
                                 var5,
                                 () -> this.text(var8x.text(), var2, var9x, 48.0F * this.field_41d__float, var11x << 24 | 15989503, true)
                              );
                           }
                        }
                     }
                  }
               }
            );
            String var15 = var7.lines().get(Math.clamp((long)var7.line(), 0, var7.lines().size() - 1));
            this.lyricKeywordCards
               .render(
                  var15,
                  var7.lines(),
                  this.field_429__float,
                  this.field_430__float + 454.0F * this.field_41d__float,
                  this.field_441__float,
                  this.field_41d__float
               );
         }
      }
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      double var3 = var1.x() * (double)MC.getWindow().getGuiScale();
      double var5 = var1.y() * (double)MC.getWindow().getGuiScale();
      int var7 = var1.button();
      if (!this.field_429__boolean && var7 == 0) {
         if (this.musicPlayerHudModule.usesSecondAppearance()) {
            this.alternateView.弟(var3, var5);
            return true;
         } else if (var3 >= (double)(this.field_429__float + 22.0F * this.field_41d__float)
            && var3 <= (double)(this.field_429__float + this.field_441__float - 22.0F * this.field_41d__float)
            && Math.abs(var5 - (double)this.field_445__float) < (double)(10.0F * this.field_41d__float)) {
            this.field_441__boolean = true;
            this.seek(var3);
            return true;
         } else {
            for (MusicPlayerScreen.ButtonHitbox var9 : this.field_41d__List_1wvunsu) {
               if (var9.contains(var3, var5)) {
                  var9.action.run();
                  return true;
               }
            }

            return true;
         }
      } else {
         return true;
      }
   }

   private void text(String var1, float var2, float var3, float var4, int var5, boolean var6) {
      SdfFont var7 = MusicGuiDrawing.font(var6);
      GuiRenderContext.drawStyledText(var7, var1, var2, GuiRenderContext.getTextCenteredY(var7, Е4З, var3, var4), var4, var5, 0.0F, 0.5F, 1.0F);
   }

   public boolean keyReleased(KeyEvent var1) {
      if (var1.key() == this.musicPlayerHudModule.getOpenKey()) {
         this.field_445__boolean = false;
         return true;
      } else {
         return super.keyReleased(var1);
      }
   }

   protected void init() {
      if (this.field_417__long == 0L) {
         this.field_417__CubicEaseOutAnimation_czd44p.snapTo(0.0);
         this.field_417__CubicEaseOutAnimation_czd44p.animateTo(1.0);
      }
   }

   public boolean keyPressed(KeyEvent var1) {
      int var2 = var1.key();
      if (var2 == this.musicPlayerHudModule.getOpenKey() && this.field_445__boolean) {
         return true;
      } else if (var2 == this.musicPlayerHudModule.getOpenKey() || var2 == 256) {
         this.close();
         return true;
      } else if (var2 == 32) {
         MusicPlaybackController.Д().ьт();
         return true;
      } else if (var2 == 262) {
         MusicPlaybackController.Д().method_32(MusicPlaybackController.Д().method_43b__long() + 5000L);
         return true;
      } else if (var2 == 263) {
         MusicPlaybackController.Д().method_32(MusicPlaybackController.Д().method_43b__long() - 5000L);
         return true;
      } else {
         return super.keyPressed(var1);
      }
   }

   private void seek(double var1) {
      MusicPlaybackController var3 = MusicPlaybackController.Д();
      if (var3.method_43d__long() > 0L) {
         var3.method_32(
            (long)(
               Math.clamp(
                     (var1 - (double)this.field_429__float - (double)(22.0F * this.field_41d__float))
                        / (double)(this.field_441__float - 44.0F * this.field_41d__float),
                     0.0,
                     1.0
                  )
                  * (double)var3.method_43d__long()
            )
         );
      }
   }

   private void control(String var1, float var2, float var3, float var4, String var5, Runnable var6, boolean var7) {
      boolean var8 = this.必 >= var2 - var4 / 2.0F && this.必 <= var2 + var4 / 2.0F && this.П >= var3 - var4 / 2.0F && this.П <= var3 + var4 / 2.0F;
      float var9 = this.field_41d__Map_i9eozg
         .compute(var1, (var2x, var3x) -> var3x == null ? 0.0F : var3x + ((float)(var8 ? 1 : 0) - var3x) * (1.0F - (float)Math.exp((double)(-this.ф * 20.0F))));
      float var10 = var4 * (1.0F + var9 * 0.025F);
      if (var7) {
         MusicGuiDrawing.drawShadow(var2 - var10 / 2.0F, var3 - var10 / 2.0F, var10, var10, var10 / 2.0F, 7.0F * this.field_41d__float, 0.0F, 805306368);
         MusicGuiDrawing.drawGradient(var2 - var10 / 2.0F, var3 - var10 / 2.0F, var10, var10, var10 / 2.0F, -10856353, -12238006, 90.0F);
         MusicGuiDrawing.drawOutline(var2 - var10 / 2.0F, var3 - var10 / 2.0F, var10, var10, var10 / 2.0F, 0.8F * this.field_41d__float, 620756991);
      } else if ((double)var9 > 0.001) {
         MusicGuiDrawing.drawRoundedRect(var2 - var10 / 2.0F, var3 - var10 / 2.0F, var10, var10, var10 / 2.0F, Math.round(var9 * 18.0F) << 24 | 16777215);
      }

      this.controlGlyph(var1, var5, var2, var3);
      this.field_41d__List_1wvunsu.add(new MusicPlayerScreen.ButtonHitbox(var2 - var4 / 2.0F, var3 - var4 / 2.0F, var4, var4, var6));
   }

   protected void extractBlurredBackground(GuiGraphicsExtractor var1) {
   }

   private static record ButtonHitbox(float x, float y, float w, float h, Runnable action) {
      boolean contains(double var1, double var3) {
         return var1 >= (double)this.x && var1 <= (double)(this.x + this.w) && var3 >= (double)this.y && var3 <= (double)(this.y + this.h);
      }
   }
}
