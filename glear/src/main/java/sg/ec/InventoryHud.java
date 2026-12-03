package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Arrays;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;

public final class InventoryHud extends HudElement implements HudInteractionHandler {
   private final Matrix4f Ы = new Matrix4f();
   private final TimedAnimation[] Н = new TimedAnimation[27];
   private final TimedAnimation[] field_429__TimedAnimation_1vb7k8nArray1 = new TimedAnimation[27];
   private final int[] 西 = new int[27];
   private final BatchedItemAtlas.Handle[] field_429__r2feMWjJ3D0BMAxG_dsq6DGIZ0tmlnUqJ_ghgfzeArray1 = new BatchedItemAtlas.Handle[27];
   private final BooleanSetting showCountSetting;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private static final String ЕвГ = new String("Inventory");
   private static final float Евт = 28.0F;
   private static final float ЕвА = 190.0F;
   private static final float Евг = 290.0F;
   private static final float ЕвЖ = 104.0F;
   private static final String ЕвЭ = new String("Показывать количество");
   private static final float ЕвЙ = 12.0F;
   private static final float ЕвФ = 16.0F;
   private static final float ЕвЮ = 290.0F;
   private static final float Евъ = 104.0F;
   private static final float ЕвЛ = 7.0F;
   private static final float ЕвO = 28.0F;
   private static final float ЕвТ = 3.0F;
   private static final float ЕвЧ = 14.0F;
   private static final float Евв = 0.01F;
   private static final float Евж = 1.25F;
   private static final float Евщ = 0.72F;
   private static final float Ев7 = 0.28F;
   private static final float Евl = 0.1F;
   private static final float Ево = 16.0F;
   private static final float ЕвЪ = 0.5F;
   private static final float Евй = 0.5F;
   private static final float ЕвЯ = 10.0F;
   private static final String ЕвЦ = new String("Инвентарь");

   @Override
   public void closeInteractions() {
      this.getSettingsPopup().close();
   }

   private boolean l必() {
      try {
         if (MC.player != null && MC.level != null) {
            ClientManagers var1 = DimasikClient.getInstance().getManagers();
            if (var1 != null && var1.getHudLayout().Б4()) {
               HudModule var2 = var1.getModules().getHud();
               return var2 != null && var2.isEnabled() && var2.getElementsSetting().isSelected(ЕвЦ);
            } else {
               return false;
            }
         } else {
            return false;
         }
      } catch (Throwable var31) {
         return false;
      }
   }

   @Override
   public void releaseMouse() {
      this.getSettingsPopup().releaseMouse();
   }

   @Override
   public boolean mouseClicked(float var1, float var2, int var3) {
      if (!this.l必()) {
         return false;
      } else if (var3 == 1
         && this.уе() > 0.0F
         && this.у诶() > 0.0F
         && ScreenProjection.containsPoint(
            (double)var1, (double)var2, (double)this.method_435__float(), (double)this.method_41c__float(), (double)this.уе(), (double)this.у诶()
         )) {
         this.getSettingsPopup().toggleAt(var1, var2);
         return true;
      } else {
         return this.getSettingsPopup().mouseClicked(var1, var2, var3);
      }
   }

   public InventoryHud() {
      super(ЕвГ, 28.0F, 190.0F, 290.0F, 104.0F);
      this.showCountSetting = new BooleanSetting(ЕвЭ, true);
      this.hudRenderEventListener = this::ек;
      this.у(new Setting[]{this.showCountSetting});
      Arrays.fill(this.西, -1);

      for (int var1 = 0; var1 < this.Н.length; var1++) {
         this.Н[var1] = new TimedAnimation(0.0F, 12.0F, DoubleEasings.CUBIC_OUT);
         this.field_429__TimedAnimation_1vb7k8nArray1[var1] = new TimedAnimation(0.0F, 16.0F, DoubleEasings.CUBIC_OUT);
         this.field_429__r2feMWjJ3D0BMAxG_dsq6DGIZ0tmlnUqJ_ghgfzeArray1[var1] = new BatchedItemAtlas.Handle();
      }
   }

   private void ек(HudRenderEvent var1) {
      if (!this.l必()) {
         this.п(0.0F);
         this.О(0.0F);
      } else if (MC.gui.hud.isHidden() && !(MC.gui.screen() instanceof ChatScreen)) {
         this.п(0.0F);
         this.О(0.0F);
      } else {
         float var2 = 290.0F;
         float var3 = 104.0F;
         this.п(var2);
         this.О(var3);
         float var4 = (float)Math.round(this.method_435__float());
         float var5 = (float)Math.round(this.method_41c__float());
         float var6 = 7.0F;
         float var7 = 28.0F;
         float var8 = 3.0F;
         GuiRenderContext.setMatrix(this.Ы.identity());
         this.зШ();
         GuiDrawing.beginBatch(SdfFonts.medium());

         try {
            GuiDrawing.drawThemedPanel(var4, var5, var2, var3, 14.0F);
            Inventory var9 = MC.player.getInventory();

            for (int var10 = 0; var10 < this.Н.length; var10++) {
               int var11 = var10 % 9;
               int var12 = var10 / 9;
               float var13 = var4 + var6 + (float)var11 * (var7 + var8);
               float var14 = var5 + var6 + (float)var12 * (var7 + var8);
               ItemStack var15 = var9.getItem(9 + var10);
               boolean var16 = var15 != null && !var15.isEmpty();
               this.Н[var10].update(var16 ? 1.0F : 0.0F);
               float var17 = Math.clamp(this.Н[var10].getValue(), 0.0F, 1.0F);
               int var18 = var16 ? var15.getCount() : 0;
               if (this.西[var10] != var18) {
                  this.西[var10] = var18;
                  this.field_429__TimedAnimation_1vb7k8nArray1[var10].reset(1.0F);
               }

               this.field_429__TimedAnimation_1vb7k8nArray1[var10].update(0.0F);
               float var19 = Math.clamp(this.field_429__TimedAnimation_1vb7k8nArray1[var10].getValue(), 0.0F, 1.0F);
               if (var16 && !(var17 <= 0.01F)) {
                  float var20 = 1.25F * (0.72F + var17 * 0.28F + var19 * 0.1F);
                  float var21 = 16.0F * var20;
                  GuiDrawing.drawItem(
                     var13 + (var7 - var21) * 0.5F,
                     var14 + (var7 - var21) * 0.5F,
                     var21,
                     var21,
                     var15,
                     false,
                     this.field_429__r2feMWjJ3D0BMAxG_dsq6DGIZ0tmlnUqJ_ghgfzeArray1[var10]
                  );
                  if (this.showCountSetting.getValue() && var15.getCount() > 1) {
                     String var22 = Integer.toString(var15.getCount());
                     float var23 = 10.0F;
                     float var24 = SdfFonts.medium().getRenderer().getWidth(var22, (float)((int)var23), 0.0F);
                     GuiDrawing.drawText(SdfFonts.medium(), var22, var13 + var7 - var24 - 2.0F, var14 + var7 - var23 - 1.0F, (int)var23, -1);
                  }
               }
            }
         } finally {
            GuiDrawing.endBatch(SdfFonts.medium());
            this.зЯ();
         }
      }
   }
}
