package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class ItemIndicatorHud extends HudElement implements HudInteractionHandler {
   private static final float ГА = 28.0F;
   private static final float Гг = 0.0F;
   private static final float field_413_416__float = 0.0F;
   private static final int field_413_416__int = 0;
   private final Matrix4f б = new Matrix4f();
   private final Vector4f г = new Vector4f();
   private final Vector4i а = new Vector4i(-1);
   private final List<BatchedItemAtlas.Handle> Н必 = new ArrayList<>();
   private final EventListener<HudRenderEvent> hudRenderEventListener = this::I_;
   private static final String З诶Ю = new String("ItemIndicator");
   private static final float З诶ъ = 1226.0F;
   private static final float З诶Л = 1029.0F;
   private static final float З诶O = 1.9F;
   private static final String З诶Т = new String("Индикатор предметов");
   private static final float З诶Ч = 28.0F;
   private static final float З诶в = 4.0F;
   private static final float З诶ж = 8.0F;
   private static final float З诶щ = 7.0F;
   private static final float З诶7 = 16.0F;
   private static final float З诶l = 0.5F;
   private static final float З诶о = 0.5F;
   private static final float З诶Ъ = 0.5F;
   private static final String З诶й = new String("SHIFT");
   private static final String З诶Я = new String("CTRL");
   private static final String З诶Ц = new String("ALT");
   private static final String З诶4 = new String("SPACE");
   private static final String З诶я = new String("TAB");
   private static final String З诶5 = new String("CAPS");
   private static final String З诶э = new String("KEY");

   private void л(List<BoundItemEntry> var1, List<BoundItemEntry> var2) {
      if (var2 != null) {
         for (BoundItemEntry var4 : var2) {
            if (var4.key() >= 0) {
               var1.add(var4);
            }
         }
      }
   }

   @Override
   public boolean mouseClicked(float var1, float var2, int var3) {
      if (!(this.уе() <= 0.0F) && !(this.у诶() <= 0.0F)) {
         if (var3 == 1
            && ScreenProjection.containsPoint(
               (double)var1, (double)var2, (double)this.method_435__float(), (double)this.method_41c__float(), (double)this.уе(), (double)this.у诶()
            )) {
            this.getSettingsPopup().toggleAt(var1, var2);
            return true;
         } else {
            return this.getSettingsPopup().mouseClicked(var1, var2, var3);
         }
      } else {
         return false;
      }
   }

   @Override
   public void closeInteractions() {
      this.getSettingsPopup().close();
   }

   public ItemIndicatorHud() {
      super(З诶Ю, 1226.0F, 1029.0F, 0.0F, 0.0F, 1.9F);
   }

   private String method_33(int var1) {
      String var2 = KeyNames.NAMES_BY_CODE.get(var1);
      if (var2 != null) {
         return var2.toUpperCase(Locale.ROOT);
      } else {
         String var3 = KeyDisplayNames.getLabel(var1);
         if (!var3.isBlank()) {
            return var3.toUpperCase(Locale.ROOT);
         } else {
            return switch (var1) {
               case 32 -> З诶4;
               case 258 -> З诶я;
               case 280 -> З诶5;
               case 340, 344 -> З诶й;
               case 341, 345 -> З诶Я;
               case 342, 346 -> З诶Ц;
               default -> З诶э;
            };
         }
      }
   }

   private List<BoundItemEntry> IП() {
      FuntimeHelperModule var1 = DimasikClient.getInstance().getManagers().getModules().getFuntimeHelper();
      HolyWorldHelperModule var2 = DimasikClient.getInstance().getManagers().getModules().getHolyWorldHelper();
      RwHelperModule var3 = DimasikClient.getInstance().getManagers().getModules().getRwHelper();
      ArrayList var4 = new ArrayList();
      this.л(var4, var1 != null && var1.isEnabled() ? var1.method_43d__List_1wvunsu() : null);
      this.л(var4, var2 != null && var2.isEnabled() ? var2.method_5f__List_1wvunsu() : null);
      this.л(var4, var3 != null && var3.isEnabled() ? var3.кЯ() : null);
      return var4;
   }

   private void I_(HudRenderEvent var1) {
      if (MC.player != null
         && var1.getGraphics() != null
         && DimasikClient.getInstance().getManagers().getModules().getHud().getElementsSetting().isSelected(З诶Т)) {
         List var2 = this.IП();
         if (var2.isEmpty()) {
            this.п(0.0F);
            this.О(0.0F);
            this.getSettingsPopup().close();
         } else {
            float var3 = 1.0F;
            float var4 = 28.0F * var3;
            float var5 = 4.0F * var3;
            float var6 = 8.0F * var3;
            int var7 = Math.max(6, Math.round(7.0F * var3));
            float var8 = 16.0F * var3;
            GuiRenderContext.setMatrix(this.б.identity());

            while (this.Н必.size() < var2.size()) {
               this.Н必.add(new BatchedItemAtlas.Handle());
            }

            float var9 = (float)var2.size() * var4 + (float)Math.max(0, var2.size() - 1) * var5;
            this.п(var9);
            this.О(var4);
            float var11 = (float)Math.round(this.method_435__float());
            float var12 = (float)Math.round(this.method_41c__float());
            this.зШ();
            GuiDrawing.beginBatch(SdfFonts.medium(), SdfFonts.icons());

            try {
               for (int var13 = 0; var13 < var2.size(); var13++) {
                  float var14 = var11 + (float)var13 * (var4 + var5);
                  GuiDrawing.drawThemedPanel(var14, var12, var4, var4, var6);
               }

               for (int var25 = 0; var25 < var2.size(); var25++) {
                  BoundItemEntry var27 = (BoundItemEntry)var2.get(var25);
                  float var15 = var11 + (float)var25 * (var4 + var5);
                  float var16 = (var4 - var8) * 0.5F;
                  float var17 = (float)Math.round(var15 + var16);
                  float var18 = (float)Math.round(var12 + var16);
                  if (var27.hasCustomIcon()) {
                     GuiDrawing.drawTexture(var17, var18, var8, var8, this.г, this.а, var27.icon());
                  } else {
                     GuiDrawing.drawItem(var17, var18, var8, var8, var27.stack(), false, this.Н必.get(var25));
                  }
               }

               for (int var26 = 0; var26 < var2.size(); var26++) {
                  BoundItemEntry var28 = (BoundItemEntry)var2.get(var26);
                  float var29 = var11 + (float)var26 * (var4 + var5);
                  String var30 = this.method_33(var28.key());
                  float var31 = SdfFonts.medium().getRenderer().getWidth(var30, (float)var7, 0.0F);
                  int var32 = ThemePanels.getAccentColor(var26 * 5 + 2);
                  float var19 = var29 + (var4 - var31) * 0.5F;
                  float var20 = var12 + var4 - (float)var7 * 0.5F + 2.0F * var3;
                  float var21 = GuiRenderContext.getTextCenteredY(SdfFonts.medium(), var30, var20, (float)var7);
                  GuiDrawing.drawText(SdfFonts.medium(), var30, var19, var21, var7, var32);
               }
            } finally {
               GuiDrawing.endBatch(SdfFonts.medium(), SdfFonts.icons());
               this.зЯ();
            }
         }
      } else {
         this.п(0.0F);
         this.О(0.0F);
         this.getSettingsPopup().close();
      }
   }

   @Override
   public void releaseMouse() {
      this.getSettingsPopup().releaseMouse();
   }
}
