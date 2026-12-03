package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import net.minecraft.client.gui.screens.ChatScreen;

public class StaffListHud extends AnimatedHudList<StaffListTracker.StaffEntry> {
   private final StaffListTracker З = new StaffListTracker();
   private final EventListener<PlayerTickEvent> playerTickEventListener = var1 -> this.З.method_30_41e();
   private final EventListener<HudRenderEvent> hudRenderEventListener = this::б;
   private static final String х3Ш = new String("StaffList");
   private static final float х3Р = 1720.0F;
   private static final float х3з = 645.0F;
   private static final float х3р = 120.0F;
   private static final float х3Г = 35.0F;
   private static final String х3т = new String("O");
   private static final String х3А = new String("StaffList");
   private static final String х3г = new String("Персонал");
   private static final float х3Ж = 0.001F;
   private static final float х3Э = 36.0F;
   private static final float х3Й = 36.0F;
   private static final float х3Ф = 20.0F;
   private static final float х3Ю = 7.0F;
   private static final float х3ъ = 13.0F;
   private static final float х3Л = 13.0F;
   private static final float х3O = 13.0F;
   private static final float х3Т = 100.0F;
   private static final float х3Ч = 50.0F;
   private static final float х3в = 10.0F;
   private static final float х3ж = 2.5F;
   private static final float х3щ = 10.0F;
   private static final float х37 = 13.0F;
   private static final float х3l = 2.5F;
   private static final float х3о = 10.0F;
   private static final float х3Ъ = 13.0F;
   private static final float х3й = 2.5F;

   @Override
   protected float к(List<StaffListTracker.StaffEntry> var1) {
      float var2 = 0.0F;
      float sx = 0.0F;
      float sxx = 0.0F;

      for (StaffListTracker.StaffEntry sxxx : var1) {
         var2 = Math.max(var2, SdfFonts.medium().getRenderer().getWidth(sxxx.эу(), 13.0F, 0.0F));
         sx = Math.max(sx, SdfFonts.medium().getRenderer().getWidth(sxxx.method_44d__Component_di5yuz().getString(), 13.0F, 0.0F));
         sxx = Math.max(sxx, SdfFonts.medium().getRenderer().getWidth(sxxx.method_445__StaffListHud_tjZ5NjSZu7biFQhp_n37089().Г1(), 13.0F, 0.0F));
      }

      return Math.max(100.0F, var2 + sx + sxx + 50.0F);
   }

   public void б(HudRenderEvent var1) {
      if (!DimasikClient.getInstance().getManagers().getModules().getHud().getElementsSetting().isSelected(х3г)) {
         this.п(0.0F);
         this.О(0.0F);
      } else {
         List var2 = this.п();
         boolean var3 = MC.gui.screen() instanceof ChatScreen || !var2.isEmpty();
         this.о.update(var3 ? 1.0F : 0.0F);
         if (!var3 && this.о.getValue() <= 0.001F) {
            this.method_31_41c();
            this.п(0.0F);
            this.О(0.0F);
         } else {
            this.field_37.update(this.к(var2));
            this.l.update(var2.isEmpty() ? 36.0F : 36.0F + (float)var2.size() * 20.0F + 7.0F);
            this.п(this.field_37.getValue());
            this.О(this.l.getValue());
            float var4 = this.method_435__float();
            float var5 = this.method_41c__float();
            this.method_31(var1, var2.size());
            this.method_31(var2);
            this.method_35__void(var4, var5);
         }
      }
   }

   @Override
   protected String method_31_42d() {
      return х3А;
   }

   private List<StaffListTracker.StaffEntry> п() {
      return this.З.method_422__ArrayList_3992yf();
   }

   protected void renderRow(StaffListTracker.StaffEntry row, float x, float y, float offset, float width) {
      this.I(row, x, y, offset, width);
   }

   protected void I(StaffListTracker.StaffEntry var1, float var2, float var3, float var4, float var5) {
      GuiDrawing.drawText(
         SdfFonts.medium(), var1.method_44d__Component_di5yuz(), var2 + 10.0F, var3 + 2.5F + var4, 13, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT)
      );
      GuiDrawing.drawText(
         SdfFonts.medium(),
         var1.эу(),
         var2 + 10.0F + SdfFonts.medium().getRenderer().getWidth(var1.method_44d__Component_di5yuz().getString() + " ", 13.0F, 0.0F),
         var3 + 2.5F + var4,
         13,
         ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT)
      );
      GuiDrawing.drawText(
         SdfFonts.medium(),
         var1.method_445__StaffListHud_tjZ5NjSZu7biFQhp_n37089().Г1(),
         var2 + var5 - 10.0F - SdfFonts.medium().getRenderer().getWidth(var1.method_445__StaffListHud_tjZ5NjSZu7biFQhp_n37089().Г1(), 13.0F, 0.0F),
         var3 + 2.5F + var4,
         13,
         var1.method_445__StaffListHud_tjZ5NjSZu7biFQhp_n37089().з9
      );
   }

   @Override
   protected String method_31_423() {
      return х3т;
   }

   public StaffListHud() {
      super(х3Ш, 1720.0F, 645.0F, 120.0F, 35.0F);
   }

   public static enum StaffState {
      NONE("Active", "W", 195, 195, 195),
      VANISH("Spec", "i", 255, 95, 95),
      SPECTATOR("GM3", "d", 255, 190, 80);

      private final String лч;
      private final String лп;
      private final int зС;
      private final int зд;
      private final int зИ;
      private final int з9;

      private StaffState(String var3, String var4, int var5, int var6, int var7) {
         this.лч = var3;
         this.лп = var4;
         this.зС = var5;
         this.зд = var6;
         this.зИ = var7;
         this.з9 = ColorUtils.opaqueRgb(var5, var6, var7);
      }

      public String Г1() {
         return this.лч;
      }

      public String Гм() {
         return this.лп;
      }

      public int ъж() {
         return this.з9;
      }

      public int ъЛ() {
         return this.зС;
      }

      public int ъп() {
         return this.зд;
      }

      public int ъз() {
         return this.зИ;
      }
   }
}
