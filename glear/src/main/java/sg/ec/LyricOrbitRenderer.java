package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.textures.FilterMode;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D.Double;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;
import org.joml.Vector4f;
public final class LyricOrbitRenderer {
   private static int ДС;
   private final LyricKeywordSelector lyricKeywordSelector = new LyricKeywordSelector();
   private final CubicEaseOutAnimation cubicEaseOutAnimation = new CubicEaseOutAnimation(360L);
   private List<String> ЗЮ = List.of();
   private String фи = "";
   private String фе = "";
   private String фМ = "";
   private boolean хд;
   private static final long аБД = 360L;
   private static final float аБШ = 5.0F;
   private static final float аБР = 16.0F;
   private static final float аБз = 8.0F;
   private static final int аБр = 671088640;
   private static final float аБГ = 16.0F;
   private static final int аБт = -250209244;
   private static final int аБА = -250801123;
   private static final float аБг = 90.0F;
   private static final float аБЖ = 16.0F;
   private static final int аБЭ = -2139058533;
   private static final String аБЙ = new String("%02d");
   private static final float аБФ = 15.0F;
   private static final float аБЮ = 25.0F;
   private static final float аБъ = 12.0F;
   private static final int аБЛ = -6116167;
   private static final float аБO = 0.5F;
   private static final String аБТ = new String("ОТРАЖЕНИЕ");
   private static final float аБЧ = 49.0F;
   private static final float аБв = 25.0F;
   private static final float аБж = 9.0F;
   private static final int аБщ = -10587773;
   private static final float аБ7 = 0.5F;
   private static final double аБl = 1.0E9;
   private static final double аБо = 0.12;
   private static final double аБЪ = 0.7;
   private static final float аБй = 0.337F;
   private static final double аБЯ = Math.PI;
   private static final float аБЦ = 4.0F;
   private static final float аБ4 = 4.0F;
   private static final float аБя = 8.0F;
   private static final float аБ5 = 8.0F;
   private static final float аБэ = 4.0F;
   private static final int аБ2 = 407867307;
   private static final float аБ6 = 1.6F;
   private static final float аБ8 = 1.6F;
   private static final float аБю = 3.2F;
   private static final float аБм = 3.2F;
   private static final float аБь = 1.6F;
   private static final int аБи = -3020813;
   private static final float аБе = 20.0F;
   private static final float аБМ = 55.0F;
   private static final float аБч = 40.0F;
   private static final float аБп = 110.0F;
   private static final float аБЫ = 66.0F;
   private static final float аБ诶 = 33.0F;
   private static final int аББ = 625632376;
   private static final float аБ西 = 16.0F;
   private static final float аБК = 16.0F;
   private static final float аБ弟 = 33.0F;
   private static final float аБО = 16.0F;
   private static final float аБВ = 16.0F;
   private static final int аБЬ = -6637110;
   private static final float аБУ = 40.0F;
   private static final float аБб = 40.0F;
   private static final float аБС = 40.0F;
   private static final float аБд = 54.0F;
   private static final float аБИ = 0.28F;
   private static final float аБ9 = 255.0F;
   private static final int аБк = 15069431;
   private static final float аБ3 = 0.5F;
   private static final double аБ衣 = 350.0;
   private static final double аБХ = 350.0;
   private static final float аБ1 = 0.8F;
   private static final double аБн = 57.0;
   private static final double аБ_ = 57.0;
   private static final double аБ0 = 236.0;
   private static final double аБу = 236.0;
   private static final double аБI = 70.0;
   private static final double аБы = 70.0;
   private static final double аБш = 210.0;
   private static final double аБц = 210.0;
   private static final double а西Е = 57.0;
   private static final double а西З = 57.0;
   private static final double а西Н = 236.0;
   private static final double а西Щ = 236.0;
   private static final double а西а = 29.0;
   private static final double а西с = 92.0;
   private static final double а西х = 57.0;
   private static final double а西必 = 57.0;
   private static final double а西П = 236.0;
   private static final double а西ф = 236.0;
   private static final double а西л = 209.0;
   private static final double а西Д = 46.0;
   private static final double а西Ш = Math.PI;
   private static final double а西Р = 24.0;
   private static final double а西з = 104.0;
   private static final double а西р = 108.0;
   private static final double а西Г = 175.0;
   private static final double а西т = 175.0;
   private static final double а西А = 175.0;
   private static final double а西г = 111.0;
   private static final double а西Ж = 175.0;
   private static final double а西Э = 111.0;
   private static final String а西Й = new String("png");
   private static final String а西Ф = new String("Unable to render lyric orbits");
   private static final String а西Ю = new String("lyric-orbits");
   private static final float а西ъ = 12.0F;
   private static final float а西Л = 12.0F;
   private static final String а西O = new String("· · ·");
   private static final float а西Т = 20.0F;
   private static final float а西Ч = 7.0F;
   private static final float а西в = 22.0F;
   private static final int а西ж = -8219226;
   private static final float а西щ = 0.5F;
   private static final String а西7 = new String("dimasik");
   private static final String а西l = new String("music/lyric_orbits");
   private static final Identifier И = Identifier.fromNamespaceAndPath(а西7, а西l);

   void у(String var1, List<String> var2, int var3, float var4, boolean var5, float var6, float var7, float var8, float var9) {
      if (!var1.equals(this.фи) || !this.ЗЮ.equals(var2)) {
         this.фи = var1;
         this.ЗЮ = List.copyOf(var2);
         this.lyricKeywordSelector.setLyrics(var2);
         List var10 = this.lyricKeywordSelector.selectKeywords(var1);
         String var11 = var10.isEmpty() ? "" : (String)var10.getFirst();
         if (!var11.equals(this.фе)) {
            this.фМ = this.фе;
            this.фе = var11;
            this.cubicEaseOutAnimation.snapTo(0.0);
            this.cubicEaseOutAnimation.animateTo(1.0);
         }
      }

      if (this.хд) {
         this.фМ = this.фе;
         this.cubicEaseOutAnimation.snapTo(1.0);
         this.хд = false;
      }

      this.cubicEaseOutAnimation.update();
      float var21 = (float)this.cubicEaseOutAnimation.value();
      MusicGuiDrawing.drawShadow(var6, var7 + 5.0F * var9, var8, var8, 16.0F * var9, 8.0F * var9, 0.0F, 671088640);
      MusicGuiDrawing.drawGradient(var6, var7, var8, var8, 16.0F * var9, -250209244, -250801123, 90.0F);
      MusicGuiDrawing.drawOutline(var6, var7, var8, var8, 16.0F * var9, var9, -2139058533);
      String var22 = String.format(Locale.ROOT, аБЙ, var3 + 1);
      AlternateMusicPlayerView.Ы(var22, var6 + 15.0F * var9, var7 + 25.0F * var9, 12.0F * var9, -6116167, false, 0.5F);
      AlternateMusicPlayerView.Ы(аБТ, var6 + 49.0F * var9, var7 + 25.0F * var9, 9.0F * var9, -10587773, false, 0.5F);
      int var12 = Math.max(64, Math.round(var8));
      if (ДС != var12) {
         Ги(var12);
      }

      GuiRenderContext.drawTexture(var6, var7, var8, var8, 0.0F, new Vector4f(0.0F, 0.0F, 1.0F, 1.0F), -1, И, FilterMode.LINEAR);
      float var13 = var6 + var8 / 2.0F;
      float var14 = var7 + var8 / 2.0F;
      float var15 = (float)((double)System.nanoTime() / 1.0E9 * 0.12 + (double)var3 * 0.7);
      float var16 = var8 * 0.337F;
      float var17 = var13 + (float)Math.cos((double)var15) * var16;
      float var18 = var14 + (float)Math.sin((double)var15) * var16;
      float var19 = var5 ? (float)Math.sin(Math.PI * (double)Math.clamp(var4, 0.0F, 1.0F)) : 0.0F;
      MusicGuiDrawing.drawRoundedRect(var17 - 4.0F * var9, var18 - 4.0F * var9, 8.0F * var9, 8.0F * var9, 4.0F * var9, 407867307);
      MusicGuiDrawing.drawRoundedRect(var17 - 1.6F * var9, var18 - 1.6F * var9, 3.2F * var9, 3.2F * var9, 1.6F * var9, -3020813);
      MusicGuiDrawing.withScissor(var6 + 20.0F * var9, var7 + 55.0F * var9, var8 - 40.0F * var9, var8 - 110.0F * var9, () -> {
         if (var21 < 1.0F) {
            а(this.фМ, var6, var14 - 12.0F * var9 * var21, var8, var9, 1.0F - var21);
         }

         if (!this.фе.isBlank()) {
            а(this.фе, var6, var14 + 12.0F * var9 * (1.0F - var21), var8, var9, var21);
         } else {
            AlternateMusicPlayerView.Ы(а西O, var13 - 20.0F * var9, var14 + 7.0F * var9, 22.0F * var9, -8219226, false, 0.5F);
         }
      });
      float var20 = 66.0F * var9;
      MusicGuiDrawing.drawRoundedRect(var13 - var20 / 2.0F, var7 + var8 - 33.0F * var9, var20, 2.0F * var9, var9, 625632376);
      MusicGuiDrawing.drawRoundedRect(
         var13 - (16.0F + 16.0F * var19) * var9 / 2.0F, var7 + var8 - 33.0F * var9, (16.0F + 16.0F * var19) * var9, 2.0F * var9, var9, -6637110
      );
   }

   private static void Ги(int var0) {
      BufferedImage var1 = new BufferedImage(var0, var0, 2);
      Graphics2D var2 = var1.createGraphics();

      try {
         var2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         var2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
         var2.scale((double)var0 / 350.0, (double)var0 / 350.0);
         var2.setColor(new Color(120, 161, 187, 26));
         var2.setStroke(new BasicStroke(0.8F));
         var2.draw(new Double(57.0, 57.0, 236.0, 236.0));
         var2.draw(new Double(70.0, 70.0, 210.0, 210.0));
         var2.setColor(new Color(173, 198, 215, 85));
         var2.setStroke(new BasicStroke(1.0F, 1, 1));
         var2.draw(new java.awt.geom.Arc2D.Double(57.0, 57.0, 236.0, 236.0, 29.0, 92.0, 0));
         var2.draw(new java.awt.geom.Arc2D.Double(57.0, 57.0, 236.0, 236.0, 209.0, 46.0, 0));
         var2.setColor(new Color(134, 170, 193, 35));

         for (int var3 = 0; var3 < 48; var3++) {
            double var4 = (double)var3 * Math.PI / 24.0;
            double var6 = var3 % 4 == 0 ? 104.0 : 108.0;
            var2.draw(
               new java.awt.geom.Line2D.Double(
                  175.0 + Math.cos(var4) * var6, 175.0 + Math.sin(var4) * var6, 175.0 + Math.cos(var4) * 111.0, 175.0 + Math.sin(var4) * 111.0
               )
            );
         }

         var2.setColor(new Color(150, 183, 203, 40));
         var2.drawLine(38, 175, 49, 175);
         var2.drawLine(301, 175, 312, 175);
         var2.drawLine(175, 38, 175, 49);
         var2.drawLine(175, 301, 175, 312);
      } finally {
         var2.dispose();
      }

      try {
         ByteArrayOutputStream var13 = new ByteArrayOutputStream();
         ImageIO.write(var1, а西Й, var13);
         NativeImage var14 = NativeImage.read(var13.toByteArray());
         Minecraft.getInstance().getTextureManager().register(И, new DynamicTexture(() -> а西Ю, var14));
         ДС = var0;
      } catch (IOException var111) {
         throw new IllegalStateException(а西Ф, var111);
      }
   }

   private static void а(String var0, float var1, float var2, float var3, float var4, float var5) {
      if (!var0.isBlank() && !(var5 <= 0.0F)) {
         float var6 = MusicGuiDrawing.textWidth(var0, 40.0F * var4, true);
         float var7 = Math.min(40.0F * var4, 40.0F * var4 * (var3 - 54.0F * var4) / Math.max(1.0F, var6));
         float var8 = MusicGuiDrawing.textWidth(var0, var7, true);
         AlternateMusicPlayerView.Ы(var0, var1 + (var3 - var8) / 2.0F, var2 + var7 * 0.28F, var7, Math.round(255.0F * var5) << 24 | 15069431, true, 0.5F);
      }
   }

   void ФВ() {
      this.хд = true;
   }
}
