package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
public final class LyricKeywordCards {
   private final LyricKeywordSelector lyricKeywordSelector = new LyricKeywordSelector();
   private final CubicEaseOutAnimation cubicEaseOutAnimation = new CubicEaseOutAnimation(320L);
   private List<String> Ъ = List.of();
   private List<String> й = List.of();
   private boolean Е弟;
   private String Еэ;
   private List<String> Я = List.of();
   private static final long х_ш = 320L;
   private static final float х_ц = 12.0F;
   private static final float х0Е = 12.0F;
   private static final float х0З = 20.0F;
   private static final int х0Н = -1807656857;
   private static final int х0Щ = -1943651770;
   private static final float х0а = 90.0F;
   private static final float х0с = 20.0F;
   private static final float х0х = 1.2F;
   private static final int х0必 = 1081907114;
   private static final String х0П = new String("ОБРАЗ");
   private static final float х0ф = 13.0F;
   private static final float х0л = 21.0F;
   private static final float х0Д = 9.0F;
   private static final int х0Ш = -7886147;
   private static final float х0Р = 10.0F;
   private static final float х0з = 32.0F;
   private static final float х0р = 20.0F;
   private static final float х0Г = 44.0F;
   private static final float х0т = 28.0F;
   private static final float х0А = 30.0F;
   private static final float х0г = 30.0F;
   private static final float х0Ж = 30.0F;
   private static final float х0Э = 0.56F;
   private static final float х0Й = 255.0F;
   private static final int х0Ф = 13232895;
   private static final String х0Ю = new String("AgЙру");
   private static final float х0ъ = 0.5F;
   private static final float х0Л = 9.0F;
   private static final float х0O = 9.0F;

   void render(String var1, List<String> var2, float var3, float var4, float var5, float var6) {
      if (!var1.equals(this.Еэ) || !this.Я.equals(var2)) {
         this.Еэ = var1;
         this.Я = List.copyOf(var2);
         this.lyricKeywordSelector.setLyrics(var2);
         List var7 = this.lyricKeywordSelector.selectKeywords(var1);
         if (!this.Ъ.equals(var7)) {
            this.й = this.Ъ;
            this.Ъ = var7;
            this.cubicEaseOutAnimation.snapTo(0.0);
            this.cubicEaseOutAnimation.animateTo(1.0);
         }
      }

      if (this.Е弟) {
         this.й = this.Ъ;
         this.cubicEaseOutAnimation.snapTo(1.0);
         this.Е弟 = false;
      }

      this.cubicEaseOutAnimation.update();
      float var12 = (float)this.cubicEaseOutAnimation.value();
      float var8 = (var5 - 12.0F * var6) / 2.0F;

      for (int var9 = 0; var9 < 2; var9++) {
         float var10 = var3 + (float)var9 * (var8 + 12.0F * var6);
         MusicGuiDrawing.drawGradient(var10, var4, var8, var8, 20.0F * var6, -1807656857, -1943651770, 90.0F);
         MusicGuiDrawing.drawOutline(var10, var4, var8, var8, 20.0F * var6, 1.2F * var6, 1081907114);
         в(х0П, var10 + 13.0F * var6, var4 + 21.0F * var6, 9.0F * var6, -7886147);
         int var11 = var9;
         MusicGuiDrawing.withScissor(var10 + 10.0F * var6, var4 + 32.0F * var6, var8 - 20.0F * var6, var8 - 44.0F * var6, () -> {
            if (var12 < 1.0F && var11 < this.й.size()) {
               method_39(this.й.get(var11), var10, var4 - 9.0F * var6 * var12, var8, var6, 1.0F - var12);
            }

            if (var11 < this.Ъ.size()) {
               method_39(this.Ъ.get(var11), var10, var4 + 9.0F * var6 * (1.0F - var12), var8, var6, var12);
            }
         });
      }
   }

   private static void в(String var0, float var1, float var2, float var3, int var4) {
      SdfFont var5 = MusicGuiDrawing.font(true);
      GuiRenderContext.drawStyledText(var5, var0, var1, GuiRenderContext.getTextCenteredY(var5, х0Ю, var2, var3), var3, var4, 0.0F, 0.5F, 1.0F);
   }

   void skipTransition() {
      this.Е弟 = true;
   }

   private static void method_39(String var0, float var1, float var2, float var3, float var4, float var5) {
      float var6 = var3 - 28.0F * var4;
      float var7 = MusicGuiDrawing.textWidth(var0, 30.0F * var4, true);
      float var8 = Math.min(30.0F * var4, 30.0F * var4 * var6 / Math.max(1.0F, var7));
      float var9 = MusicGuiDrawing.textWidth(var0, var8, true);
      в(var0, var1 + (var3 - var9) / 2.0F, var2 + var3 * 0.56F, var8, Math.round(255.0F * var5) << 24 | 13232895);
   }
}
