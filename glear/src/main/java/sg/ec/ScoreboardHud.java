package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.scores.DisplaySlot;

public final class ScoreboardHud extends HudElement implements HudInteractionHandler {
   private static ScoreboardHud Н;
   private boolean лН;
   private boolean лЩ;
   private boolean ла;
   private boolean лс;
   private boolean лх;
   private boolean л必;
   private boolean лП;
   private boolean лф;
   private float тщ;
   private float т7;
   private float тl;
   private float то;
   private float тЪ = Float.POSITIVE_INFINITY;
   private float тй = Float.POSITIVE_INFINITY;
   private float тЯ = Float.NEGATIVE_INFINITY;
   private float тЦ = Float.NEGATIVE_INFINITY;
   private float т4;
   private float тя;
   private final EventListener<HudRenderEvent> hudRenderEventListener = var1 -> this.method_34_436();
   private final EventListener<HudRenderEvent.AfterGui> afterGuiListener = var1 -> {
      if (!GuiIntermediatePass.isRendering() && !this.лх) {
         this.method_34_41b();
      }
   };
   private static final String с西а = new String("Scoreboard");
   private static final float с西с = -1.0F;
   private static final float с西х = -1.0F;
   private static final float с西必 = 0.01F;
   private static final float с西П = 0.01F;
   private static final float с西ф = 8.0F;
   private static final float с西л = 4.0F;
   private static final float с西Д = 3.0F;
   private static final float с西Ш = 3.0F;
   private static final float с西Р = 3.0F;
   private static final float с西з = 3.0F;

   public static boolean т9() {
      try {
         HudModule var0 = DimasikClient.getInstance().getManagers().getModules().getHud();
         return !UnhookState.诶Б() && var0.isEnabled() && var0.getCustomScoreboardSetting().getValue();
      } catch (Throwable var11) {
         return false;
      }
   }

   public static float lъ() {
      return Н == null ? 0.0F : Н.т4;
   }

   public void method_34_420() {
      this.лН = true;
   }

   public static float lт() {
      return Н != null && Н.ла ? Н.method_419__float() : 1.0F;
   }

   public static boolean т1() {
      Minecraft var0 = Minecraft.getInstance();
      if (var0.level == null) {
         return false;
      } else {
         try {
            return var0.level.getScoreboard().getDisplayObjective(DisplaySlot.SIDEBAR) != null;
         } catch (Throwable var2) {
            return false;
         }
      }
   }

   public void я(GuiGraphicsExtractor var1) {
      this.т4 = 0.0F;
      this.тя = 0.0F;
      this.лс = false;
      this.ла = false;
      this.лх = true;
      this.method_34_427();
      if (т9() && var1 != null && т1()) {
         this.ла = true;
         Minecraft var2 = Minecraft.getInstance();
         float var3 = Math.max(1.0F, (float)var2.getWindow().getGuiScale());
         if (this.л必 && this.Шг > 1.0F && this.ШЖ > 1.0F) {
            this.т4 = this.method_435__float() / var3 - this.тl;
            this.тя = this.method_49__float() / var3 - this.то;
            float var4 = this.method_419__float();
            if (Math.abs(this.т4) > 0.01F || Math.abs(this.тя) > 0.01F || var4 != 1.0F) {
               var1.pose().pushMatrix();
               var1.pose().translate(this.method_435__float() / var3, this.method_49__float() / var3);
               var1.pose().scale(var4, var4);
               var1.pose().translate(-this.тl, -this.то);
               this.лс = true;
            }
         }
      } else {
         this.method_34_42c();
      }
   }

   public static ScoreboardHud method_425__ScoreboardHud_h6vkhz() {
      return Н;
   }

   public void method_34_418() {
      this.лф = false;
      this.тщ = 0.0F;
      this.т7 = 0.0F;
   }

   public void method_34_41b() {
      if (!this.лх && !GuiIntermediatePass.isRendering() && (!т9() || !т1() || !this.лП || Minecraft.getInstance().gui.hud.isHidden())) {
         this.method_34_42c();
         this.method_34_418();
      }
   }

   public boolean к(float var1, float var2, int var3) {
      if (var3 == 0 && this.мБ()) {
         if (!ScreenProjection.containsPoint(
            (double)var1, (double)var2, (double)this.method_435__float(), (double)this.method_41c__float(), (double)this.уе(), (double)this.у诶()
         )) {
            return false;
         } else {
            this.лф = true;
            this.тщ = this.method_435__float() - var1;
            this.т7 = this.method_49__float() - var2;
            this.лН = true;
            return true;
         }
      } else {
         return false;
      }
   }

   @Override
   public void о(float var1) {
      super.о(var1);
      if (!this.лЩ && var1 >= 0.0F) {
         this.лН = true;
      }
   }

   @Override
   public float method_41c__float() {
      return this.method_49__float();
   }

   public void я(int var1, int var2, int var3, int var4) {
      if (this.ла) {
         float var5 = (float)Math.min(var1, var3);
         float var6 = (float)ScoreboardPanelRenderer.insetRightEdge(var1, var3);
         float var7 = (float)Math.min(var2, var4);
         float var8 = (float)Math.max(var2, var4);
         if (!(var6 - var5 < 8.0F) && !(var8 - var7 < 4.0F)) {
            this.тЪ = Math.min(this.тЪ, var5 - 3.0F);
            this.тй = Math.min(this.тй, var7 - 3.0F);
            this.тЯ = Math.max(this.тЯ, var6 + 3.0F);
            this.тЦ = Math.max(this.тЦ, var8 + 3.0F);
         }
      }
   }

   public static float 必I(float var0) {
      return Н == null ? var0 : Н.то + Н.тя + (var0 - Н.то) * lт();
   }

   private void method_34_427() {
      this.тЪ = Float.POSITIVE_INFINITY;
      this.тй = Float.POSITIVE_INFINITY;
      this.тЯ = Float.NEGATIVE_INFINITY;
      this.тЦ = Float.NEGATIVE_INFINITY;
   }

   public void method_34_436() {
      if (!т9() || !т1() || Minecraft.getInstance().gui.hud.isHidden()) {
         this.method_34_42c();
         this.method_34_418();
      }
   }

   public static float lI() {
      return Н == null ? 0.0F : Н.тя;
   }

   public void l(GuiGraphicsExtractor var1) {
      if (this.лх) {
         this.лх = false;
         if (this.лс && var1 != null) {
            var1.pose().popMatrix();
         }

         this.лс = false;
         this.ла = false;
         if (!т9() || !т1()) {
            this.method_34_42c();
            this.т4 = 0.0F;
            this.тя = 0.0F;
         } else if (this.тЯ > this.тЪ && this.тЦ > this.тй) {
            Minecraft var2 = Minecraft.getInstance();
            float var3 = Math.max(1.0F, (float)var2.getWindow().getGuiScale());
            this.тl = this.тЪ;
            this.то = this.тй;
            this.л必 = true;
            this.лП = true;
            this.лЩ = true;
            this.п((this.тЯ - this.тЪ) * var3);
            this.О((this.тЦ - this.тй) * var3);
            if (!this.лН) {
               this.method_39_35(this.тl * var3);
               this.о(this.то * var3);
            }

            this.лЩ = false;
         } else {
            this.method_34_42c();
         }
      }
   }

   public void ээ(float var1, float var2) {
      if (this.лф) {
         Minecraft var3 = Minecraft.getInstance();
         float var4 = Math.max(0.0F, (float)var3.getWindow().getScreenWidth() - this.уе());
         float var5 = Math.max(0.0F, (float)var3.getWindow().getScreenHeight() - this.у诶());
         this.method_39_35(Math.clamp(var1 + this.тщ, 0.0F, var4));
         this.о(Math.clamp(var2 + this.т7, 0.0F, var5));
      }
   }

   @Override
   public boolean мБ() {
      return т9() && т1() && super.мБ();
   }

   public ScoreboardHud() {
      super(с西а, -1.0F, -1.0F, 0.0F, 0.0F);
      Н = this;
   }

   public boolean та() {
      return this.лН;
   }

   @Override
   public void method_39_35(float var1) {
      super.method_39_35(var1);
      if (!this.лЩ && var1 >= 0.0F) {
         this.лН = true;
      }
   }

   public static float 必ъ(float var0) {
      return Н == null ? var0 : Н.тl + Н.т4 + (var0 - Н.тl) * lт();
   }

   public void method_34_42c() {
      this.лП = false;
      this.лх = false;
      this.лЩ = true;
      this.п(0.0F);
      this.О(0.0F);
      this.лЩ = false;
   }

   @Override
   public boolean mouseClicked(float var1, float var2, int var3) {
      return false;
   }
}
