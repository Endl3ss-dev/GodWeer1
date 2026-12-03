package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.gui.screens.ChatScreen;
import org.joml.Vector4f;
import org.joml.Vector4i;

public abstract class AnimatedHudList<T> extends HudElement implements HudInteractionHandler {
   private static final String Ер = "Двойной клик — настроить заголовок";
   private static final long н = 0L;
   protected static final float З必 = 0.0F;
   protected final TimedAnimation field_37 = new TimedAnimation(0.0F, 15.0F);
   protected final TimedAnimation l = new TimedAnimation(0.0F, 15.0F);
   protected final TimedAnimation о = new TimedAnimation(0.0F, 10.0F);
   private final TimedAnimation Ъ = new TimedAnimation(0.0F, 12.0F);
   private final TimedAnimation й = new TimedAnimation(0.0F, 10.0F);
   private final TimedAnimation Я = new TimedAnimation(0.0F, 10.0F);
   private final TimedAnimation Ц = new TimedAnimation(0.0F, 10.0F);
   private final TimedAnimation field_34 = new TimedAnimation(0.0F, 15.0F);
   private final ThemePanelPlacementEditor З = new ThemePanelPlacementEditor();
   private final Map<T, TimedAnimation[]> Э = new HashMap<>();
   private boolean Ел;
   private boolean ЕД;
   private boolean ЕШ;
   private float ЗП = Float.NaN;
   private int Еы;
   private long field_5f;
   private static final float ЕЕO = 15.0F;
   private static final float ЕЕТ = 15.0F;
   private static final float ЕЕЧ = 10.0F;
   private static final float ЕЕв = 12.0F;
   private static final float ЕЕж = 10.0F;
   private static final float ЕЕщ = 10.0F;
   private static final float ЕЕ7 = 10.0F;
   private static final float ЕЕl = 15.0F;
   private static final float ЕЕо = 15.0F;
   private static final float ЕЕЪ = 10.0F;
   private static final float ЕЕй = -10.0F;
   private static final float ЕЕЯ = 15.0F;
   private static final float ЕЕЦ = 20.0F;
   private static final float ЕЕ4 = 15.0F;
   private static final float ЕЕя = 20.0F;
   private static final float ЕЕ5 = 10.0F;
   private static final float ЕЕэ = -10.0F;
   private static final float ЕЕ2 = 0.5F;
   private static final float ЕЕ6 = 255.0F;
   private static final float ЕЕ8 = 12.0F;
   private static final float ЕЕю = 9.0F;
   private static final float ЕЕм = 33.0F;
   private static final float ЕЕь = 10.0F;
   private static final float ЕЕи = 0.01F;
   private static final float ЕЕе = 0.5F;
   private static final float ЕЕМ = 0.5F;
   private static final double ЕЕч = 700.0;
   private static final float ЕЕп = 0.55F;
   private static final float ЕЕЫ = 10.0F;
   private static final float ЕЕ诶 = 20.0F;
   private static final float ЕЕБ = 1.4F;
   private static final float ЕЕ西 = 10.0F;
   private static final float ЕЕК = 32.0F;
   private static final float ЕЕ弟 = 255.0F;
   private static final double ЕЕО = 300.0;
   private static final float ЕЕВ = 1.2F;
   private static final float ЕЕЬ = 1.9F;
   private static final float ЕЕУ = 9.0F;
   private static final float ЕЕб = 14.0F;
   private static final float ЕЕС = 9.0F;
   private static final float ЕЕд = 20.0F;
   private static final float ЕЕИ = 33.0F;
   private static final float ЕЕ9 = 19.0F;
   private static final float ЕЕк = 36.0F;
   private static final float ЕЕ3 = -26.0F;
   private static final float ЕЕ衣 = 13.0F;
   private static final float ЕЕХ = 20.0F;
   private static final float ЕЕ1 = 34.0F;
   private static final long ЕЕн = 450L;
   private static final long ЕЕ_ = 450L;
   private static final float ЕЕ0 = 0.01F;
   private static final String ЕЕу = new String("Двойной клик — настроить заголовок");
   private static final float ЕЕI = 12.0F;
   private static final float ЕЕы = 20.0F;
   private static final float ЕЕш = 0.5F;
   private static final float ЕЕц = 0.5F;
   private static final float ЕЗЕ = 6.0F;
   private static final float ЕЗЗ = 6.0F;
   private static final float ЕЗН = 255.0F;
   private static final float ЕЗЩ = 5.0F;
   private static final float ЕЗа = 0.55F;
   private static final float ЕЗс = 4.0F;
   private static final int ЕЗх = 16777215;
   private static final float ЕЗ必 = 0.95F;

   private boolean method_35__boolean(float var1, float var2) {
      float var3 = this.м(var1);
      return this.ЕШ && this.Еы > 0 ? var3 >= var2 + 13.0F + (float)this.Еы * 20.0F : var3 <= var2 + 34.0F;
   }

   protected final void method_35__void(float var1, float var2) {
      GuiRenderContext.setOpacity(255.0F * this.о.getValue());
      this.зШ();
      GuiDrawing.beginBatch(SdfFonts.medium(), SdfFonts.icons());

      try {
         GuiDrawing.drawThemedPanel(var1, var2, this.field_37.getValue(), this.l.getValue(), 12.0F);
         ThemePanelPlacementEditor.и(var1, this.method_432__float() - 9.0F, this.field_37.getValue(), this.Ъ.getValue(), this.Ц.getValue(), this.ЕД);
         float var3 = Math.clamp((this.l.getValue() - 33.0F) / 10.0F, 0.0F, 1.0F);
         if (var3 > 0.01F) {
            int var4 = ColorUtils.withOpacity(
               ColorUtils.lerpRgba(
                  ThemeEditor.Я(ThemeColorRole.MAIN),
                  ThemeEditor.Я(ThemeColorRole.MAIN_TWO),
                  0.5F + 0.5F * (float)Math.sin((double)System.currentTimeMillis() / 700.0)
               ),
               0.55F * var3
            );
            int var5 = ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), 0.0F);
            GuiDrawing.drawRoundedRect(var1 + 10.0F, this.l(), this.field_37.getValue() - 20.0F, 1.4F, new Vector4f(0.0F), new Vector4i(var5, var4, var4, var5));
         }

         GuiDrawing.drawText(SdfFonts.icons(), this.method_31_423(), var1 + 10.0F, this.method_5f1f__float(), 16, ThemeEditor.Я(ThemeColorRole.MAIN));
         GuiDrawing.drawText(SdfFonts.medium(), this.method_31_42d(), var1 + 32.0F, this.method_432__float(), 14, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT));
         this.ъ(var1, this.method_432__float(), this.field_37.getValue());
         float var13 = this.method_42f__float();

         for (Entry var6 : this.Э.entrySet()) {
            TimedAnimation[] var7 = (TimedAnimation[])var6.getValue();
            float var8 = var7[0].getValue();
            if (!(var8 <= 0.0F) || !var7[0].isFinished()) {
               float var9 = var13 + var7[2].getValue();
               GuiRenderContext.setOpacity(var8 * 255.0F);
               this.renderRow((T)var6.getKey(), var1, var9, var7[1].getValue(), this.field_37.getValue());
               GuiRenderContext.resetOpacity();
            }
         }

         this.method_35(var1, var2, this.field_37.getValue(), this.l.getValue());
      } finally {
         GuiDrawing.endBatch(SdfFonts.medium(), SdfFonts.icons());
         GuiRenderContext.resetOpacity();
         this.зЯ();
      }
   }

   private float method_43b__float() {
      return this.Еы > 0 ? this.Я.getValue() : 0.0F;
   }

   private float method_432__float() {
      float var1 = this.l.getValue() - 1.9F * (9.0F + SdfFonts.medium().getRenderer().getTextVerticalCenter(this.method_31_42d(), 14.0F));
      return this.method_41c__float() + 9.0F + this.method_43b__float() * var1;
   }

   protected final TimedAnimation[] method_31(T var1, int var2) {
      TimedAnimation[] var3 = this.Э.remove(var1);
      if (var3 == null) {
         var3 = new TimedAnimation[]{
            new TimedAnimation(0.0F, 15.0F), new TimedAnimation(this.ЕШ ? 10.0F : -10.0F, 15.0F), new TimedAnimation((float)var2 * 20.0F, 15.0F)
         };
      }

      this.Э.put(var1, var3);
      return var3;
   }

   private void ф(boolean var1) {
      if (this.ЕШ != var1) {
         if (var1) {
            this.ЗП = this.method_49__float() + this.у诶();
         } else {
            super.о(this.method_49__float());
            this.ЗП = Float.NaN;
         }

         this.ЕШ = var1;
      }
   }

   protected final void method_31_41c() {
      this.Э.clear();
   }

   public final boolean Жю() {
      return this.ЕШ;
   }

   @Override
   public void closeInteractions() {
      this.method_31_49();
   }

   protected final void method_31(HudRenderEvent var1, int var2) {
      this.Еы = var2;
      boolean var3 = MC.gui.screen() == null || MC.gui.screen() instanceof ChatScreen;
      boolean var4 = var3
         && ScreenProjection.containsPoint(
            (double)var1.getMouseX(),
            (double)var1.getMouseY(),
            (double)this.method_435__float(),
            (double)this.method_41c__float(),
            (double)this.уе(),
            (double)this.у诶()
         );
      if (this.ЕД && var3) {
         float var5 = this.method_41c__float() + this.у诶() * 0.5F + (float)(this.ЕШ ? -4 : 4) * this.method_419__float();
         boolean var6 = var1.getMouseY() > var5;
         if (var6 != this.ЕШ) {
            this.ф(var6);
         }
      }

      HudLayout var7 = DimasikClient.getInstance().getManagers().getHudLayout();
      boolean var8 = var7 != null && var7.method_49__boolean(this);
      this.Я.update(this.Еы > 0 && this.ЕШ ? 1.0F : 0.0F);
      this.field_34.update((float)this.Еы);
      this.Ц.update(var4 && this.Ел && this.method_35__boolean(var1.getMouseY(), this.method_41c__float()) ? 1.0F : 0.0F);
      this.Ъ.update(this.Ел ? 1.0F : 0.0F);
      this.й.update(var4 && !this.Ел && !var8 && !this.ЕД ? 1.0F : 0.0F);
   }

   private float l() {
      float var1 = this.field_34.getValue() * 20.0F;
      return this.method_41c__float() + 33.0F + this.method_43b__float() * (var1 - 19.0F);
   }

   protected abstract void renderRow(T var1, float var2, float var3, float var4, float var5);

   public final boolean Жр() {
      return this.Ел;
   }

   protected final void method_31(List<T> var1) {
      ArrayList var2 = new ArrayList();

      for (int var3 = 0; var3 < var1.size(); var3++) {
         Object var4 = var1.get(var3);
         TimedAnimation[] var5 = this.method_31((T)var4, var3);
         var5[0].update(1.0F);
         var5[1].update(0.0F);
         var5[2].update((float)var3 * 20.0F);
      }

      for (Entry var7 : this.Э.entrySet()) {
         if (!var1.contains(var7.getKey())) {
            TimedAnimation[] var8 = (TimedAnimation[])var7.getValue();
            var8[0].update(0.0F);
            var8[1].update(this.ЕШ ? 10.0F : -10.0F);
            if (var8[0].isFinished() && var8[1].isFinished()) {
               var2.add(var7.getKey());
            }
         }
      }

      var2.forEach(this.Э::remove);
   }

   @Override
   public void о(float var1) {
      if (this.ЕШ && !Float.isNaN(this.ЗП)) {
         this.ЗП = var1 + this.у诶();
      }

      super.о(var1);
   }

   private float method_42f__float() {
      return this.method_41c__float() + 36.0F + this.method_43b__float() * -26.0F;
   }

   private void method_35(float var1, float var2, float var3, float var4) {
      float var5 = this.й.getValue();
      if (!(var5 <= 0.01F) && !this.Ел) {
         String var6 = ЕЕу;
         float var7 = 12.0F;
         float var8 = SdfFonts.medium().getRenderer().getWidth(var6, var7, 0.0F);
         float var9 = 20.0F;
         float var10 = (float)MC.getWindow().getScreenWidth();
         float var11 = (float)MC.getWindow().getScreenHeight();
         float var12 = Math.clamp(var1 + var3 * 0.5F - var8 * 0.5F, 2.0F, Math.max(2.0F, var10 - var8 - 2.0F));
         float var13 = var2 + var4 + 6.0F;
         if (var13 + var9 > var11) {
            var13 = var2 - var9 - 6.0F;
         }

         var13 = Math.clamp(var13, 2.0F, Math.max(2.0F, var11 - var9 - 2.0F));
         GuiRenderContext.setOpacity(var5 * 255.0F * this.о.getValue());
         GuiDrawing.drawText(SdfFonts.medium(), var6, var12 + 1.0F, var13 + 5.0F, (int)var7, ColorUtils.withOpacity(0, 0.55F));
         GuiDrawing.drawText(SdfFonts.medium(), var6, var12, var13 + 4.0F, (int)var7, ColorUtils.withOpacity(16777215, 0.95F));
         GuiRenderContext.resetOpacity();
      }
   }

   protected void ъ(float var1, float var2, float var3) {
   }

   protected final void method_31_49() {
      this.Ел = false;
      this.ЕД = false;
      this.field_5f = 0L;
      this.З.ГI();
   }

   @Override
   public void releaseMouse() {
      this.ЕД = false;
   }

   protected abstract String method_31_423();

   @Override
   public boolean mouseClicked(float var1, float var2, int var3) {
      if (var3 == 0 && this.мБ()) {
         float var4 = this.method_435__float();
         float var5 = this.method_41c__float();
         if (!ScreenProjection.containsPoint((double)var1, (double)var2, (double)var4, (double)var5, (double)this.уе(), (double)this.у诶())) {
            return false;
         } else {
            long var6 = System.currentTimeMillis();
            if (this.Ел) {
               if (var6 - this.field_5f <= 450L) {
                  this.method_31_49();
                  return true;
               } else if (this.method_35__boolean(var2, var5)) {
                  this.ЕД = true;
                  this.field_5f = var6;
                  return true;
               } else {
                  this.field_5f = var6;
                  return false;
               }
            } else if (var6 - this.field_5f <= 450L) {
               DimasikClient.getInstance().getManagers().getHudLayout().method_49__void(this);
               this.Ел = true;
               this.field_5f = 0L;
               return true;
            } else {
               this.field_5f = var6;
               return false;
            }
         }
      } else {
         return false;
      }
   }

   @Override
   public float method_49__float() {
      return this.ЕШ && !Float.isNaN(this.ЗП) ? this.必(this.ЗП - this.у诶()) : super.method_49__float();
   }

   protected abstract float к(List<T> var1);

   protected abstract String method_31_42d();

   protected AnimatedHudList(String var1, float var2, float var3, float var4, float var5) {
      super(var1, var2, var3, var4, var5);
   }

   public final void method_34(HudRenderEvent var1) {
      HudLayout var2 = DimasikClient.getInstance().getManagers().getHudLayout();
      this.З.必(var1, this, this.method_31_42d(), this.Ел, this.ЕД, this.ЕШ, var2 != null && var2.method_49__boolean(this));
   }

   private float method_5f1f__float() {
      float var1 = (float)Math.sin((double)System.currentTimeMillis() / 300.0) * 1.2F * this.Ц.getValue();
      return this.method_432__float() - 1.0F + var1;
   }

   public final boolean method_34(float var1, float var2, int var3) {
      if (this.Ел && this.мБ()) {
         ThemePanelPlacementEditor.PlacementMode var4 = this.З.必(var1, var2, var3);
         if (var4 == ThemePanelPlacementEditor.PlacementMode.NONE) {
            return false;
         } else {
            if (var4 == ThemePanelPlacementEditor.PlacementMode.TOP || var4 == ThemePanelPlacementEditor.PlacementMode.BOTTOM) {
               this.ф(var4 == ThemePanelPlacementEditor.PlacementMode.BOTTOM);
               this.ЕД = false;
               this.field_5f = 0L;
            } else if (var4 == ThemePanelPlacementEditor.PlacementMode.DONE) {
               this.method_31_49();
            }

            return true;
         }
      } else {
         return false;
      }
   }

   @Override
   public float method_41c__float() {
      return this.ЕШ && !Float.isNaN(this.ЗП) ? this.必(this.必(this.ЗП - this.у诶()) + HudObstacleAvoidance.getElementYOffset(this)) : super.method_41c__float();
   }
}
