package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.textures.FilterMode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;
import org.lwjgl.glfw.GLFW;

public class MusicPlayerHud extends HudElement implements HudInteractionHandler {
   private static final float лЬ = 1.3235295F;
   private static final float лУ = 0.0F;
   private static final float лб = 0.0F;
   private static final float лС = 0.0F;
   private static final float лд = 0.0F;
   private static final float лИ = 0.0F;
   private static final float л9 = 0.0F;
   private static final float лк = 0.0F;
   private static final float л3 = 0.0F;
   private static final float л衣 = 0.0F;
   private static final float лХ = 0.0F;
   private static final float л1 = 0.0F;
   private static final float лн = 0.0F;
   private static final float л_ = 0.0F;
   private static final String Щьы = new String("MusicPlayer");
   private static final String ЩиД = new String("Название трека");
   private final EventListener<HudRenderEvent> hudRenderEventListener = this::衣;
   private final float[] 弟 = new float[3];
   private final float[] О = new float[3];
   private float л0;
   private float лу;
   private float лI;
   private float лы;
   private float лш;
   private float лц = Float.NaN;
   private float ДЕ;
   private float ДЗ = Float.NaN;
   private float ДН = 1.0F;
   private float ДЩ = 1.0F;
   private long аЗ = -1L;
   private String фс = "";
   private String фх = "";
   private int лъ;
   private final Map<String, Long> Зв = new LinkedHashMap<>();
   private long аН;
   private float Да;
   private double ЩО;
   private String ф必 = "";
   private float Дс;
   private boolean с1;
   private Identifier У;
   private Identifier б;
   private float Дх = 1.0F;
   private String фП = "";
   private float Д必;
   private float ДП = Float.NaN;
   private float Дф = Float.NaN;
   private String фф = "";
   private String фл = "";
   private String фД = "";
   private long аЩ;
   private long аа;
   private MusicLyricsService.LyricsDocument Щ = new MusicLyricsService.LyricsDocument(List.of());
   private static final String ЩиШ = new String("Track title");
   private static final float Щьш = 225.00002F;
   private static final float Щьц = 61.54412F;
   private static final long ЩиЕ = -1L;
   private static final float ЩиЗ = 0.5F;
   private static final float ЩиН = 0.016666668F;
   private static final float ЩиЩ = 1.0E9F;
   private static final float Щиа = 0.001F;
   private static final float Щис = 0.1F;
   private static final float Щих = 12.0F;
   private static final float Щи必 = 8.0F;
   private static final float ЩиП = 9.0F;
   private static final float Щиф = 14.0F;
   private static final float Щил = 0.005F;
   private static final String ЩиР = new String("Исполнитель");
   private static final String Щиз = new String("Artist");
   private static final String ЩеЙ = new String("...");
   private static final String ЩеЦ = new String("Без таймингов · листай в чате");
   private static final long Щир = 200000L;
   private static final long ЩиГ = 72000L;
   private static final float Щит = 10.0F;
   private static final float ЩиА = 10.0F;
   private static final float Щиг = 0.003F;
   private static final float ЩиЖ = 225.00002F;
   private static final float ЩиЭ = 61.54412F;
   private static final float ЩиЙ = 50.29412F;
   private static final float ЩиФ = 7.941177F;
   private static final float ЩиЮ = 29.11765F;
   private static final double Щиъ = 225.00002F;
   private static final float ЩиЛ = 7.941177F;
   private static final float ЩиO = 29.11765F;
   private static final float ЩиТ = 12.0F;
   private static final float ЩиЧ = 225.00002F;
   private static final float Щив = 13.235294F;
   private static final float Щиж = 11.580883F;
   private static final float Щищ = 38.382355F;
   private static final float Щи7 = 13.235294F;
   private static final float Щиl = 225.00002F;
   private static final float Щио = 11.580883F;
   private static final float ЩиЪ = 11.580883F;
   private static final float Щий = 7.941177F;
   private static final float ЩиЯ = 17.205883F;
   private static final float ЩиЦ = 7.941177F;
   private static final float Щи4 = 15.882354F;
   private static final float Щия = 10.588236F;
   private static final float Щи5 = 16.544119F;
   private static final double Щиэ = 33.088238F;
   private static final float Щи2 = 11.580883F;
   private static final float Щи6 = 38.382355F;
   private static final float Щи8 = 9.926471F;
   private static final float Щию = 13.235294F;
   private static final float Щим = 13.235294F;
   private static final float Щиь = 14.558825F;
   private static final float Щии = 10.588236F;
   private static final float Щие = 0.01F;
   private static final float ЩиМ = 61.54412F;
   private static final float Щич = 5.294118F;
   private static final float Щип = 226.91913F;
   private static final float ЩиЫ = 1.35F;
   private static final float Щи诶 = 1.3235295F;
   private static final float ЩиБ = 0.15F;
   private static final float Щи西 = 0.5F;
   private static final float ЩиК = 225.00002F;
   private static final float Щи弟 = 0.5F;
   private static final float ЩиО = 0.05F;
   private static final float ЩиВ = 225.00002F;
   private static final float ЩиЬ = 0.5F;
   private static final double ЩиУ = 1500.0;
   private static final float Щиб = 1000.0F;
   private static final float ЩиС = -12.0F;
   private static final long Щид = 80L;
   private static final long ЩиИ = 30L;
   private static final float Щи9 = 4.0F;
   private static final float Щик = 11.580883F;
   private static final float Щи3 = 11.580883F;
   private static final float Щи衣 = 38.382355F;
   private static final float ЩиХ = 38.382355F;
   private static final float Щи1 = 10.588236F;
   private static final float Щин = 8.444118F;
   private static final float Щи_ = 8.444118F;
   private static final float Щи0 = 21.49412F;
   private static final float Щиу = 38.382355F;
   private static final float ЩиI = 38.382355F;
   private static final float Щиы = 10.588236F;
   private static final float Щиш = 16.544119F;
   private static final float Щиц = 0.8F;
   private static final float ЩеЕ = 42.0F;
   private static final float ЩеЗ = 0.45F;
   private static final float ЩеН = 16.544119F;
   private static final float ЩеЩ = 0.12F;
   private static final float Щеа = 0.12F;
   private static final float Щес = 3.9705884F;
   private static final float Щех = 3.0F;
   private static final float Ще必 = 0.5F;
   private static final float ЩеП = 0.5F;
   private static final float Щеф = 0.5F;
   private static final float Щел = 5.9558825F;
   private static final float ЩеД = 0.9926471F;
   private static final long ЩеШ = 1500L;
   private static final float ЩеР = 0.24F;
   private static final float Щез = 20.0F;
   private static final float Щер = 61.54412F;
   private static final float ЩеГ = 225.00002F;
   private static final float Щет = 50.29412F;
   private static final float ЩеА = 50.29412F;
   private static final float Щег = 5.294118F;
   private static final float ЩеЖ = 0.01F;
   private static final float ЩеЭ = 15.882354F;
   private static final String Ще4 = new String("No timings · scroll in chat");
   private static final float ЩеФ = 201.83826F;
   private static final float ЩеЮ = 11.580883F;
   private static final float Щеъ = 17.205883F;
   private static final float ЩеЛ = 19.852942F;
   private static final float ЩеO = 6.0F;
   private static final long ЩеТ = -1L;
   private static final float ЩеЧ = 12.0F;
   private static final float Щев = 61.54412F;
   private static final float Щеж = 225.00002F;
   private static final float Щещ = 50.29412F;
   private static final float Ще7 = 1.5F;
   private static final float Щеl = 11.580883F;
   private static final float Щео = 11.911765F;
   private static final float ЩеЪ = 19.852942F;
   private static final float Щей = 15.882354F;
   private static final float ЩеЯ = 201.83826F;
   private static final String ЩеМ = new String("Shift + колесо: задержка ");
   private static final String Щеч = new String("Shift + scroll: delay ");
   private static final float Щея = 11.580883F;
   private static final float Ще5 = 43.67647F;
   private static final float Щеэ = 9.926471F;
   private static final float Ще2 = 0.01F;
   private static final float Ще6 = 7.941177F;
   private static final float Ще8 = 14.558825F;
   private static final float Щею = 4.0F;
   private static final float Щем = 1.3235295F;
   private static final float Щеь = 7.2794123F;
   private static final float Щеи = 7.941177F;
   private static final float Щее = 14.558825F;
   private static final String Щеп = new String("%+.2f s");
   private static final String ЩМр = new String("4");
   private static final String ЩМГ = new String("5");
   private static final double ЩеЫ = 1000.0;
   private static final float Ще诶 = 7.941177F;
   private static final float ЩеБ = 7.941177F;
   private static final float Ще西 = 29.11765F;
   private static final float ЩеК = 37.058826F;
   private static final float Ще弟 = 11.580883F;
   private static final float ЩеО = 9.926471F;
   private static final long ЩеВ = 6000L;
   private static final float ЩеЬ = 0.18F;
   private static final float ЩеУ = 900.0F;
   private static final float Щеб = 250.0F;
   private static final float ЩеС = 260.0F;
   private static final float Щед = 260.0F;
   private static final float ЩеИ = 260.0F;
   private static final float Ще9 = 260.0F;
   private static final float Щек = 60.882355F;
   private static final float Ще3 = 37.058826F;
   private static final float Ще衣 = 14.558825F;
   private static final float ЩеХ = 7.941177F;
   private static final float Ще1 = 29.11765F;
   private static final float Щен = 7.941177F;
   private static final float Ще_ = 14.558825F;
   private static final float Ще0 = 8.0F;
   private static final float Щеу = 1.3235295F;
   private static final float ЩеI = 1.5F;
   private static final float Щеы = 0.25F;
   private static final float Щеш = 0.003F;
   private static final float Щец = 0.01F;
   private static final double ЩМЕ = 14.558825F;
   private static final float ЩМЗ = 16.0F;
   private static final float ЩМН = -9.0F;
   private static final float ЩМЩ = 0.08F;
   private static final float ЩМа = 0.12F;
   private static final float ЩМс = 14.558825F;
   private static final float ЩМх = 10.0F;
   private static final float ЩМ必 = 10.0F;
   private static final float ЩМП = 1.35F;
   private static final float ЩМф = 1.3235295F;
   private static final float ЩМл = 10.0F;
   private static final float ЩМД = 0.01F;
   private static final float ЩМШ = 10.0F;
   private static final float ЩМР = 0.12F;
   private static final float ЩМз = 0.14F;
   private static final String ЩМт = new String("6");
   private static final String ЩМА = new String("7");
   private static final String ЩМК = new String("%02d");
   private static final String ЩМ9 = new String("Здесь будет текст песни");
   private static final float ЩМг = 13.394119F;
   private static final long ЩМЖ = -30000L;
   private static final long ЩМЭ = 30000L;
   private static final float ЩМЙ = 0.1F;
   private static final double ЩМФ = 14.558825F;
   private static final float ЩМЮ = 1.5F;
   private static final float ЩМъ = 0.5F;
   private static final float ЩМЛ = 18.529413F;
   private static final float ЩМO = 0.5F;
   private static final float ЩМТ = 0.55F;
   private static final float ЩМЧ = 0.5F;
   private static final float ЩМв = 0.085F;
   private static final float ЩМж = 0.3F;
   private static final float ЩМщ = 0.5F;
   private static final float ЩМ7 = 0.76F;
   private static final float ЩМl = 0.5F;
   private static final float ЩМо = 0.84F;
   private static final float ЩМЪ = 0.5F;
   private static final float ЩМй = 0.62F;
   private static final float ЩМЯ = 0.5F;
   private static final float ЩМЦ = 0.3F;
   private static final float ЩМ4 = 0.625F;
   private static final float ЩМя = 0.5F;
   private static final float ЩМ5 = 0.65F;
   private static final float ЩМэ = 0.385F;
   private static final float ЩМ2 = 0.32F;
   private static final float ЩМ6 = 0.16F;
   private static final float ЩМ8 = 0.54F;
   private static final float ЩМю = 0.51F;
   private static final float ЩМм = 0.385F;
   private static final float ЩМь = 0.32F;
   private static final float ЩМи = 0.16F;
   private static final float ЩМе = 0.2126F;
   private static final float ЩММ = 0.7152F;
   private static final float ЩМч = 0.0722F;
   private static final float ЩМп = 145.0F;
   private static final int ЩМЫ = -15724266;
   private static final int ЩМ诶 = -460550;
   private static final long ЩМБ = 1000L;
   private static final long ЩМ西 = 60L;
   private static final String ЩМ3 = new String("строки идут в такт треку");
   private static final long ЩМ弟 = 60L;
   private static final float ЩМО = 3.0F;
   private static final float ЩМВ = 0.5F;
   private static final float ЩМЬ = 4.0F;
   private static final float ЩМУ = -2.0F;
   private static final double ЩМб = 3.0;
   private static final float ЩМС = 0.5F;
   private static final float ЩМд = 2.6F;
   private static final float ЩМИ = 1.6F;
   private static final MusicLyricsService.LyricsDocument Н = new MusicLyricsService.LyricsDocument(
      List.of(new MusicLyricsService.LyricLine(0L, ЩМ9), new MusicLyricsService.LyricLine(100000L, ЩМ3))
   );
   private static final long ЩМк = 100000L;
   private static final float[] 西 = new float[]{7.3F, 9.1F, 6.2F};
   private static final float[] К = new float[]{0.0F, 1.7F, 3.4F};
   private static final float ЩМ衣 = 7.3F;
   private static final float ЩМХ = 9.1F;
   private static final float ЩМ1 = 6.2F;
   private static final float ЩМн = 1.7F;
   private static final float ЩМ_ = 3.4F;

   private static MusicPlayerHud.PlaybackProgress б(List<MusicLyricsService.LyricLine> var0, int var1, long var2) {
      long var4 = var0.get(var1).timeMs();
      long sx = var1 + 1 < var0.size() ? var0.get(var1 + 1).timeMs() : var4 + 6000L;
      float sxx = (float)Math.max(1L, sx - var4);
      float sxxx = Math.min(sxx * 0.18F, 900.0F);
      float sxxxx = sxx - sxxx * 2.0F;
      if (sxxxx < 250.0F) {
         sxxx = 0.0F;
         sxxxx = sxx;
      }

      float sxxxxx = (float)var4 + sxxx;
      float sxxxxxx = sxxxxx + sxxxx;
      float sxxxxxxx = Math.min(sxxx, 260.0F);
      return new MusicPlayerHud.PlaybackProgress(
         ыт(((float)var2 - sxxxxx) / sxxxx),
         ык(((float)var2 - (sxxxxx - sxxxxxxx)) / 260.0F),
         1.0F - ык(((float)var2 - (sxxxxxx - (260.0F - sxxxxxxx))) / 260.0F)
      );
   }

   private float и(int var1) {
      return Math.clamp(this.лы * 1.5F - (float)var1 * 0.25F, 0.0F, 1.0F);
   }

   private static void д(float var0, float var1, float var2, float var3, float var4) {
      int var5 = б6();
      int var6 = ThemeEditor.Я(ThemeColorRole.MAIN_TWO);
      GuiRenderContext.drawRoundedRect(var0, var1, var2, var3, var4, new Vector4i(var5, var5, var6, var6));
   }

   private static float ы6(float var0) {
      float var1 = 1.0F - Math.clamp(var0, 0.0F, 1.0F);
      return 1.0F - var1 * var1 * var1;
   }

   private static int б6() {
      return ThemeEditor.Я(ThemeColorRole.MAIN);
   }

   @Override
   public boolean mouseScrolled(float var1, float var2, double var3) {
      if (this.Фк()
         && MC.gui.screen() instanceof ChatScreen
         && var3 != 0.0
         && ScreenProjection.containsPoint(
            (double)var1, (double)var2, (double)this.method_435__float(), (double)this.method_41c__float(), (double)this.уе(), (double)this.у诶()
         )
         && !this.Щ.lines().isEmpty()) {
         boolean var5 = GLFW.glfwGetKey(MC.getWindow().handle(), 340) == 1 || GLFW.glfwGetKey(MC.getWindow().handle(), 344) == 1;
         if (!this.Щ.estimatedLines() && var5) {
            if (this.Зв.size() >= 128 && !this.Зв.containsKey(this.фД)) {
               this.Зв.remove(this.Зв.keySet().iterator().next());
            }

            long var6 = this.Зв.getOrDefault(this.фД, 0L) + (long)(var3 > 0.0 ? 250 : -250);
            this.Зв.put(this.фД, Math.clamp(var6, -30000L, 30000L));
            return true;
         } else if (this.Щ.estimatedLines()) {
            if (!this.фД.equals(this.фх)) {
               this.фх = this.фД;
               this.лъ = 0;
            }

            this.лъ = Math.clamp((long)(this.лъ + (var3 > 0.0 ? -1 : 1)), 0, Math.max(0, this.Щ.lines().size() - 2));
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean Фк() {
      BrowserMusicPlayerModule var1 = method_44e__BrowserMusicPlayerModule_1w3lfs4();
      return var1 != null && var1.isEnabled();
   }

   private void Цж() {
      if (!Float.isFinite(this.ДП)) {
         this.ДП = Float.isFinite(this.Шт) && !(this.Шт <= 1.0F)
            ? this.Шт + 225.00002F * this.method_419__float() * 0.5F
            : (float)MC.getWindow().getScreenWidth() * 0.5F;
      } else if (Float.isFinite(this.Дф) && Math.abs(this.Шт - this.Дф) > 0.05F) {
         this.ДП = this.Шт + 225.00002F * this.method_419__float() * 0.5F;
      }

      this.Дф = this.Шт;
   }

   private float O(int var1) {
      float var2 = this.method_41c__float() - 7.941177F - 29.11765F;
      boolean var3 = var2 < 2.0F;
      float var4 = var3 ? this.method_41c__float() + this.method_418__float() + 7.941177F : var2;
      float var5 = ы6(this.и(var1));
      return var4 + 14.558825F - (1.0F - var5) * 8.0F * 1.3235295F * (float)(var3 ? 1 : -1);
   }

   private static float ыК(float var0) {
      float var1 = Math.clamp(var0, 0.0F, 1.0F) - 1.0F;
      return 1.0F + 2.6F * var1 * var1 * var1 + 1.6F * var1 * var1;
   }

   private static void б(String var0, float var1, float var2, float var3, int var4, float var5, float var6, float var7, float var8) {
      if (!(var5 <= 0.0F)) {
         float var9 = Math.min(18.529413F, var5 * 0.5F);
         boolean var10 = с(var0, var3) > var5;
         GuiRenderContext.drawScrolledText(
            SdfFonts.medium(),
            var0,
            var1,
            GuiRenderContext.getTextCenteredY(SdfFonts.medium(), var0, var2, var3),
            var3,
            var4,
            var5,
            var6,
            var10 ? var9 * var7 : 0.0F,
            var10 ? var9 * var8 : 0.0F
         );
      }
   }

   private static int с(int var0, int var1, float var2) {
      int var3 = 0;

      for (byte var4 = 0; var4 <= 24; var4 = (byte)(var4 + 8)) {
         int var5 = var0 >>> var4 & 0xFF;
         int var6 = var1 >>> var4 & 0xFF;
         var3 |= Math.round((float)var5 + (float)(var6 - var5) * var2) << var4;
      }

      return var3;
   }

   @Override
   public float уЖ() {
      return Float.isFinite(this.ДП) && this.Шт == this.Дф ? this.衣(this.ДП - this.уе() * 0.5F) : super.уЖ();
   }

   private static float method_30(float var0, float var1, float var2, float var3) {
      return var0 + (var1 - var0) * (1.0F - (float)Math.exp((double)(-var2 * var3)));
   }

   private static void method_30(String var0, float var1, float var2, float var3, int var4) {
      GuiRenderContext.drawStyledText(
         SdfFonts.medium(), var0, var1, GuiRenderContext.getTextCenteredY(SdfFonts.medium(), var0, var2, var3), var3, var4, 0.0F, 0.5F, 1.0F
      );
   }

   private float method_426__float(int var1) {
      return this.method_435__float() + 60.882355F + (float)var1 * 37.058826F + 14.558825F;
   }

   private static float ыт(float var0) {
      var0 = Math.clamp(var0, 0.0F, 1.0F);
      return var0 < 0.5F ? 4.0F * var0 * var0 * var0 : 1.0F - (float)Math.pow((double)(-2.0F * var0 + 2.0F), 3.0) * 0.5F;
   }

   private static int бк() {
      return ThemeEditor.Я(ThemeColorRole.WINDOW_SUR_TEXT);
   }

   private void б(float var1, float var2, float var3, boolean var4, float var5) {
      String var6 = this.фД + this.фф;
      if (!var6.equals(this.фП)) {
         this.фП = var6;
         this.Д必 = 0.0F;
      }

      float var7 = Math.max(0.0F, с(this.фф, 16.544119F) - var3);
      this.Д必 = var4 && var7 > 0.0F ? Math.min(1.0F, this.Д必 + var5 / Math.max(0.8F, var7 / 42.0F)) : Math.max(0.0F, this.Д必 - var5 / 0.45F);
      б(
         this.фф,
         var1,
         var2,
         16.544119F,
         б_(),
         var3,
         var7 * ыт(this.Д必),
         var7 > 0.0F ? ык(this.Д必 / 0.12F) : 0.0F,
         var7 > 0.0F ? ык((1.0F - this.Д必) / 0.12F) : 0.0F
      );
   }

   private void ЦЩ() {
      if (!(this.лш < 0.01F)) {
         float var1 = GuiRenderContext.getOpacity();

         try {
            GuiRenderContext.setOpacity(var1 * ык(this.лш));
            float var2 = this.method_41c__float() - 7.941177F - 14.558825F + (1.0F - this.лш) * 4.0F * 1.3235295F;
            if (var2 < 7.2794123F) {
               var2 = this.method_41c__float() + this.method_418__float() + 7.941177F + 14.558825F;
            }

            if (!this.Щ.estimatedLines() && !this.Щ.lines().isEmpty()) {
               String var3 = Localization.choose(ЩеМ, Щеч) + String.format(Locale.ROOT, Щеп, (double)this.Зв.getOrDefault(this.фД, 0L).longValue() / 1000.0);
               float var4 = this.method_41c__float() + this.method_418__float() + 7.941177F;
               if (this.method_41c__float() - 7.941177F - 29.11765F < 2.0F) {
                  var4 += 37.058826F;
               }

               method_30(var3, this.method_435__float() + 11.580883F, var4, 9.926471F, бк());
            }
         } finally {
            GuiRenderContext.setOpacity(var1);
         }
      }
   }

   @Override
   public boolean mouseClicked(float var1, float var2, int var3) {
      if (this.Фк() && var3 == 0 && MC.gui.screen() instanceof ChatScreen && MediaSessionController.getInstance().method_39_49()) {
         var1 = this.П(var1);
         var2 = this.м(var2);

         for (int var4 = 0; var4 < 3; var4++) {
            if (!(this.и(var4) < 0.1F) && !(Math.hypot((double)(var1 - this.method_426__float(var4)), (double)(var2 - this.O(var4))) > 14.558825F)) {
               BrowserMusicPlayerModule var5 = method_44e__BrowserMusicPlayerModule_1w3lfs4();
               if (var5 == null) {
                  return false;
               }

               this.О[var4] = 1.0F;
               switch (var4) {
                  case 0:
                     var5.previousTrack();
                     break;
                  case 1:
                     boolean var6 = this.Ф(MediaSessionController.getInstance().method_39_444());
                     var5.togglePlayback();
                     this.с1 = !var6;
                     this.Дс = this.Да + 1.5F;
                     break;
                  default:
                     var5.nextTrack();
               }

               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private void о(float var1, float var2, float var3, float var4) {
      float var5 = 3.9705884F;
      float var6 = (var3 - var5 * 3.0F) * 0.5F;

      for (int var7 = 0; var7 < 3; var7++) {
         float var8 = 0.5F + 0.5F * (float)Math.sin((double)(this.Да * 西[var7] + К[var7]));
         float var9 = 5.9558825F;
         float var10 = var9 + (var4 - var9) * var8 * this.лI;
         д(var1 + (float)var7 * (var5 + var6), var2 - var10, var5, var10, 0.9926471F);
      }
   }

   private static BrowserMusicPlayerModule method_44e__BrowserMusicPlayerModule_1w3lfs4() {
      return DimasikClient.getInstance() != null
            && DimasikClient.getInstance().getManagers() != null
            && DimasikClient.getInstance().getManagers().getModules() != null
         ? DimasikClient.getInstance().getManagers().getModules().getBrowserMusicPlayer()
         : null;
   }

   private long б(String var1, long var2, boolean var4, float var5) {
      if (var1.equals(this.ф必) && !(Math.abs((double)var2 - this.ЩО) > 1500.0)) {
         double var6 = this.ЩО + (double)(var4 ? var5 * 1000.0F : 0.0F);
         this.ЩО = Math.clamp(var6 + ((double)var2 - var6) * (1.0 - Math.exp((double)(-12.0F * var5))), (double)Math.max(0L, var2 - 80L), (double)(var2 + 30L));
      } else {
         this.ф必 = var1;
         this.ЩО = (double)var2;
      }

      return Math.max(0L, Math.round(this.ЩО));
   }

   private void ын(float var1) {
      if (this.Щ.estimatedLines()) {
         this.ый(var1);
      } else {
         List var2 = this.Щ.lines();
         long var3 = Math.max(0L, this.аЩ - this.Зв.getOrDefault(this.фД, 0L));
         int var5 = this.Щ.lineAt(var3);
         boolean var6 = !this.фД.equals(this.фс)
            || !Float.isFinite(this.ДЗ)
            || Math.abs((float)var5 - this.ДЗ) > 1.0F
            || this.аЗ >= 0L && Math.abs(var3 - this.аЗ) > 1500L;
         if (var6) {
            this.фс = this.фД;
            this.ДЕ = this.ДЗ = this.лц = (float)var5;
            this.ДН = 1.0F;
            this.ДЩ = 0.0F;
         } else if ((float)var5 != this.ДЗ) {
            this.ДЕ = this.лц;
            this.ДЗ = (float)var5;
            this.ДН = 0.0F;
         }

         this.аЗ = var3;
         this.ДН = Math.min(1.0F, this.ДН + var1 / 0.24F);
         this.лц = this.ДЕ + (this.ДЗ - this.ДЕ) * ыт(this.ДН);
         this.ДЩ = method_30(this.ДЩ, 1.0F, 20.0F, var1);
         float var7 = this.method_41c__float() + 61.54412F;
         float var8 = GuiRenderContext.getOpacity();
         GuiRenderContext.pushScissor(this.method_435__float(), var7, 225.00002F, 50.29412F * ы6(this.лу));
         GuiRenderContext.pushVerticalFade(var7, var7 + 50.29412F * ы6(this.лу), 5.294118F);

         try {
            GuiRenderContext.setOpacity(var8 * this.лу * this.ДЩ);
            int var9 = Math.max(0, (int)Math.floor((double)this.лц) - 1);
            int var10 = Math.min(var2.size() - 1, (int)Math.floor((double)this.лц) + 3);

            for (int var11 = var9; var11 <= var10; var11++) {
               float var12 = (float)var11 - this.лц;
               float var13 = var12 < 0.0F ? 1.0F - ык(-var12) : 1.0F - ык(var12 - 1.0F);
               if (!(var13 <= 0.01F)) {
                  float var14 = 15.882354F;
                  String var15 = ((MusicLyricsService.LyricLine)var2.get(var11)).text().isBlank()
                     ? ЩеЙ
                     : ((MusicLyricsService.LyricLine)var2.get(var11)).text();
                  float var16 = 201.83826F;
                  float var17 = Math.max(0.0F, с(var15, var14) - var16);
                  MusicPlayerHud.PlaybackProgress var18 = var11 < var5
                     ? new MusicPlayerHud.PlaybackProgress(1.0F, 1.0F, 0.0F)
                     : (var11 > var5 ? new MusicPlayerHud.PlaybackProgress(0.0F, 0.0F, 1.0F) : б(var2, var11, var3));
                  float var19 = this.method_435__float() + 11.580883F;
                  float var20 = var7 + 17.205883F + var12 * 19.852942F - 6.0F;
                  float var21 = var17 * var18.progress();
                  float var22 = var17 > 0.0F ? var18.left() : 0.0F;
                  float var23 = var17 > 0.0F ? var18.right() : 0.0F;
                  int var24 = var11 <= var5 ? б_() : бк();
                  б(var15, var19, var20, var14, ColorUtils.withOpacity(var24, var13), var16, var21, var22, var23);
               }
            }
         } finally {
            GuiRenderContext.setOpacity(var8);
            GuiRenderContext.popVerticalFade();
            GuiRenderContext.popScissor();
         }
      }
   }

   public MusicPlayerHud() {
      super(Щьы, 0.0F, 0.0F, 225.00002F, 61.54412F);
   }

   private static float ык(float var0) {
      var0 = Math.clamp(var0, 0.0F, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   public void 衣(HudRenderEvent var1) {
      if (!this.Фк()) {
         this.л0 = this.лы = this.лу = this.лш = 0.0F;
         this.аН = 0L;
         this.п(0.0F);
         this.О(0.0F);
      } else {
         long var2 = System.nanoTime();
         float var4 = this.аН == 0L ? 0.016666668F : Math.clamp((float)(var2 - this.аН) / 1.0E9F, 0.001F, 0.1F);
         this.аН = var2;
         this.Да += var4;
         MediaSessionController var5 = MediaSessionController.getInstance();
         boolean var6 = var5.method_39_49();
         boolean var7 = MC.gui.screen() instanceof ChatScreen;
         boolean var8 = !var6 && var7;
         float var9 = !var6 && !var8 ? 0.0F : 1.0F;
         this.л0 = method_30(this.л0, var9, var9 > 0.0F ? 12.0F : 8.0F, var4);
         this.лы = method_30(this.лы, var7 && var6 ? 1.0F : 0.0F, var7 && var6 ? 9.0F : 14.0F, var4);
         this.б(var5, var4);
         if (this.л0 < 0.005F) {
            this.л0 = 0.0F;
            this.п(0.0F);
            this.О(0.0F);
         } else {
            boolean var10 = false;
            if (var6) {
               this.фф = var5.иЖ();
               this.фл = var5.иж();
               this.фД = this.фф + "\u0000" + this.фл;
               var10 = this.Ф(var5.method_39_444());
               this.аа = var5.method_420__long();
               this.аЩ = this.б(this.фД, var5.method_44a__long(), var10, var4);
               if (this.аа > 0L) {
                  this.аЩ = Math.min(this.аЩ, this.аа);
               }

               this.Щ = MusicLyricsService.l(this.фД, this.фф, this.фл, this.аа);
            } else if (var8) {
               this.фД = "";
               this.фф = Localization.choose(ЩиД, ЩиШ);
               this.фл = Localization.choose(ЩиР, Щиз);
               this.аа = 200000L;
               this.аЩ = 72000L;
               var10 = true;
               this.Щ = Н;
            }

            this.лI = method_30(this.лI, var10 ? 1.0F : 0.0F, 10.0F, var4);
            boolean var11 = !this.Щ.lines().isEmpty();
            this.лу = method_30(this.лу, var11 ? 1.0F : 0.0F, 10.0F, var4);
            if (this.лу < 0.003F) {
               this.лу = 0.0F;
            }

            this.Цж();
            this.п(225.00002F);
            this.О(61.54412F + 50.29412F * ы6(this.лу));
            float var12 = this.П(var1.getMouseX());
            float var13 = this.м(var1.getMouseY());
            boolean var14 = var7
               && ScreenProjection.containsPoint(
                  (double)var12,
                  (double)var13,
                  (double)this.method_435__float(),
                  (double)(this.method_41c__float() - 7.941177F - 29.11765F),
                  225.00002F,
                  (double)(this.method_418__float() + 7.941177F + 29.11765F)
               );
            this.лш = method_30(this.лш, var14 ? 1.0F : 0.0F, 12.0F, var4);
            this.зШ();
            float var15 = GuiRenderContext.getOpacity();

            try {
               GuiRenderContext.setMatrix(new Matrix4f());
               GuiRenderContext.setOpacity(var15 * ык(this.л0));
               GuiRenderContext.drawPanel(this.method_435__float(), this.method_41c__float(), 225.00002F, this.method_418__float(), 13.235294F);
               this.б(var5, var6);
               float var16 = this.method_435__float() + 11.580883F + 38.382355F + 13.235294F;
               float var17 = this.method_435__float() + 225.00002F - 11.580883F;
               float var18 = this.method_41c__float() + 11.580883F + 7.941177F;
               float var19 = 17.205883F;
               this.о(var17 - var19, var18 + 7.941177F, var19, 15.882354F);
               float var20 = var17 - var19 - 10.588236F - var16;
               boolean var21 = var7
                  && ScreenProjection.containsPoint((double)var12, (double)var13, (double)var16, (double)(var18 - 16.544119F), (double)var20, 33.088238F);
               this.б(var16, var18, var20, var21, var4);
               float var22 = this.method_41c__float() + 11.580883F + 38.382355F - 9.926471F;
               String var23 = this.аа > 0L ? Ь(this.аЩ) + " / " + Ь(this.аа) : Ь(this.аЩ);
               float var24 = с(var23, 13.235294F);
               method_30(var23, var17 - var24, var22, 13.235294F, бк());
               б(this.фл, var16, var22, 14.558825F, бк(), var17 - var24 - 10.588236F - var16, 0.0F, 0.0F, 1.0F);
               if (this.лу > 0.01F && var11) {
                  float var25 = ы6(this.лу);
                  GuiRenderContext.drawRoundedRect(
                     this.method_435__float(),
                     this.method_41c__float() + 61.54412F - 5.294118F,
                     226.91913F * var25,
                     Math.max(1.35F, 1.3235295F),
                     0.0F,
                     ColorUtils.withOpacity(бк(), 0.15F * var25)
                  );
                  this.ын(var4);
               }

               this.б(var12, var13, var7 && var6, var10, var4);
               this.ЦЩ();
            } finally {
               GuiRenderContext.setOpacity(var15);
               this.зЯ();
            }
         }
      }
   }

   private void б(MediaSessionController var1, float var2) {
      Identifier var3 = var1.method_429__Identifier_1cexznr();
      if (!Objects.equals(var3, this.У)) {
         this.б = this.У;
         this.У = var3;
         this.Дх = 0.0F;
      }

      this.Дх = Math.min(1.0F, this.Дх + var2 * 4.0F);
      if (this.Дх >= 1.0F) {
         this.б = null;
      }
   }

   private static void З(float var0, float var1, float var2) {
      int var3 = бк();
      float var4 = var2 * 0.085F;
      GuiRenderContext.drawRoundedRect(var0 + var2 * 0.3F, var1 + var4 * 0.5F, var4, var2 * 0.76F, var4 * 0.5F, var3);
      GuiRenderContext.drawRoundedRect(var0 + var2 * 0.84F, var1 + var4 * 0.5F, var4, var2 * 0.62F, var4 * 0.5F, var3);
      GuiRenderContext.drawRoundedRect(var0 + var2 * 0.3F, var1, var2 * 0.625F, var4, var4 * 0.5F, var3);
      GuiRenderContext.drawOutline(var0, var1 + var2 * 0.65F, var2 * 0.385F, var2 * 0.32F, var4, var2 * 0.16F, var3);
      GuiRenderContext.drawOutline(var0 + var2 * 0.54F, var1 + var2 * 0.51F, var2 * 0.385F, var2 * 0.32F, var4, var2 * 0.16F, var3);
   }

   private static int б_() {
      return ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT);
   }

   private void б(MediaSessionController var1, boolean var2) {
      float var3 = this.method_435__float() + 11.580883F;
      float var4 = this.method_41c__float() + 11.580883F;
      if (var2 && this.У != null) {
         if (this.б != null && this.б.equals(var1.method_412__Identifier_1cexznr()) && this.Дх < 1.0F) {
            this.б(this.б, var3, var4, 1.0F);
         }

         this.б(this.У, var3, var4, ы6(this.Дх));
      } else {
         GuiRenderContext.drawRoundedRect(var3, var4, 38.382355F, 38.382355F, 10.588236F, ThemeEditor.Я(ThemeColorRole.WINDOW_BACKGROUND_TWO));
         З(var3 + 8.444118F, var4 + 8.444118F, 21.49412F);
      }
   }

   private void б(float var1, float var2, boolean var3, boolean var4, float var5) {
      if (!(this.лы < 0.003F)) {
         float var6 = GuiRenderContext.getOpacity();

         try {
            for (int var7 = 0; var7 < 3; var7++) {
               float var8 = this.и(var7);
               float var9 = ы6(var8);
               if (!(var9 < 0.01F)) {
                  float var10 = this.method_426__float(var7);
                  float var11 = this.O(var7);
                  boolean var12 = var3 && Math.hypot((double)(var1 - var10), (double)(var2 - var11)) <= 14.558825F;
                  this.弟[var7] = method_30(this.弟[var7], var12 ? 1.0F : 0.0F, 16.0F, var5);
                  this.О[var7] = this.О[var7] * (float)Math.exp((double)(-9.0F * var5));
                  float var13 = ыК(var8) * (1.0F + 0.08F * this.弟[var7] - 0.12F * this.О[var7]);
                  float var14 = 14.558825F * var13;
                  GuiRenderContext.setOpacity(var6 * var9);
                  if (var7 == 1) {
                     д(var10 - var14, var11 - var14, var14 * 2.0F, var14 * 2.0F, 10.0F);
                  } else {
                     GuiRenderContext.drawPanel(var10 - var14, var11 - var14, var14 * 2.0F, var14 * 2.0F, 10.0F);
                     GuiRenderContext.drawOutline(
                        var10 - var14, var11 - var14, var14 * 2.0F, var14 * 2.0F, Math.max(1.35F, 1.3235295F), 10.0F, ThemeEditor.Я(ThemeColorRole.OUTLINE)
                     );
                  }

                  if (this.弟[var7] > 0.01F) {
                     GuiRenderContext.drawRoundedRect(
                        var10 - var14,
                        var11 - var14,
                        var14 * 2.0F,
                        var14 * 2.0F,
                        10.0F,
                        ColorUtils.withOpacity(var7 == 1 ? -1 : б6(), (var7 == 1 ? 0.12F : 0.14F) * this.弟[var7])
                     );
                  }

                  String var15 = var7 == 0 ? ЩМр : (var7 == 2 ? ЩМГ : (var4 ? ЩМт : ЩМА));
                  int var16 = var7 == 1 ? 诶(б6()) : с(б_(), б6(), this.弟[var7]);
                  Ф(var15, var10, var11, 13.394119F * var13, var16);
               }
            }
         } finally {
            GuiRenderContext.setOpacity(var6);
         }
      }
   }

   private boolean Ф(boolean var1) {
      if (this.Да < this.Дс && var1 != this.с1) {
         return this.с1;
      } else {
         this.Дс = 0.0F;
         return var1;
      }
   }

   private void ый(float var1) {
      this.ДЗ = Float.NaN;
      this.аЗ = -1L;
      if (!this.фД.equals(this.фх)) {
         this.фх = this.фД;
         this.лъ = 0;
         this.лц = 0.0F;
      }

      this.лъ = Math.clamp((long)this.лъ, 0, Math.max(0, this.Щ.lines().size() - 2));
      this.лц = Float.isFinite(this.лц) ? method_30(this.лц, (float)this.лъ, 12.0F, var1) : (float)this.лъ;
      float var2 = this.method_41c__float() + 61.54412F;
      float var3 = GuiRenderContext.getOpacity();
      GuiRenderContext.pushScissor(this.method_435__float(), var2, 225.00002F, 50.29412F * ы6(this.лу));

      try {
         GuiRenderContext.setOpacity(var3 * this.лу);

         for (int var4 = Math.max(0, (int)Math.floor((double)this.лц)); var4 < Math.min(this.Щ.lines().size(), (int)Math.floor((double)this.лц) + 3); var4++) {
            float var5 = (float)var4 - this.лц;
            if (!(var5 > 1.5F)) {
               String var6 = this.Щ.lines().get(var4).text();
               б(
                  var6,
                  this.method_435__float() + 11.580883F,
                  var2 + 11.911765F + var5 * 19.852942F,
                  15.882354F,
                  ColorUtils.withOpacity(бк(), 1.0F - Math.max(0.0F, var5 - 1.0F)),
                  201.83826F,
                  0.0F,
                  0.0F,
                  1.0F
               );
            }
         }

         String var10 = Localization.choose(ЩеЦ, Ще4);
         method_30(var10, this.method_435__float() + 11.580883F, var2 + 43.67647F, 9.926471F, бк());
      } finally {
         GuiRenderContext.setOpacity(var3);
         GuiRenderContext.popScissor();
      }
   }

   private static int 诶(int var0) {
      float var1 = (float)(var0 >>> 16 & 0xFF) * 0.2126F + (float)(var0 >>> 8 & 0xFF) * 0.7152F + (float)(var0 & 0xFF) * 0.0722F;
      return var1 > 145.0F ? -15724266 : -460550;
   }

   private static float с(String var0, float var1) {
      return SdfFonts.medium().getRenderer().getWidth(var0, var1, 0.0F, 1.0F);
   }

   private void б(Identifier var1, float var2, float var3, float var4) {
      GuiRenderContext.drawTexture(
         var2, var3, 38.382355F, 38.382355F, 10.588236F, new Vector4f(0.0F, 0.0F, 1.0F, 1.0F), ColorUtils.withOpacity(-1, var4), var1, FilterMode.LINEAR
      );
   }

   private static String Ь(long var0) {
      long var2 = Math.max(0L, var0 / 1000L);
      return var2 / 60L + ":" + String.format(ЩМК, var2 % 60L);
   }

   private static void Ф(String var0, float var1, float var2, float var3, int var4) {
      float var5 = SdfFonts.icons().getRenderer().getWidth(var0, var3, 0.0F, 1.0F);
      GuiRenderContext.drawStyledText(
         SdfFonts.icons(), var0, var1 - var5 * 0.55F, GuiRenderContext.getTextCenteredY(SdfFonts.icons(), var0, var2, var3), var3, var4, 0.0F, 0.5F, 1.0F
      );
   }

   private static record PlaybackProgress(float progress, float left, float right) {
   }
}
