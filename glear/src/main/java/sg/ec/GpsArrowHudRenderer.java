package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.screens.ChatScreen;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class GpsArrowHudRenderer extends ClientService {
   private static final float 必Е = 114.0F;
   private static final float 必З = 0.0F;
   private final EventListener<HudRenderEvent> hudRenderEventListener = this::render;
   private static final String Нт必 = new String("GPS");
   private static final double НтП = 90.0;
   private static final float Нтф = 114.0F;
   private static final float Нтл = 12.0F;
   private static final float НтД = 114.0F;
   private static final float НтШ = 220.0F;
   private static final float НтР = 57.0F;
   private static final float Нтз = -1.0F;
   private static final float Нтр = 40.0F;
   private static final float НтГ = 40.0F;
   private static final float Нтт = 80.0F;
   private static final float НтА = 80.0F;
   private static final String Нтг = new String("hud/arrow");
   private static final float НтЖ = 20.0F;

   public void render(HudRenderEvent var1) {
      HudElement var2 = DimasikClient.getInstance().getManagers().getHudLayout().method_49__HudElement_fq76zy();
      if (MC.player != null && (GpsCommand.enabled || MC.gui.screen() instanceof ChatScreen)) {
         double var3 = GpsCommand.targetX - MC.player.getX();
         double var5 = GpsCommand.targetZ - MC.player.getZ();
         String var7 = GpsCommand.enabled ? Math.round(Math.hypot(var3, var5)) + "m" : Нт必;
         float var8 = GpsCommand.enabled ? (float)(Math.toDegrees(Math.atan2(var5, var3)) - (double)MC.gameRenderer.mainCamera().yRot() - 90.0) : 0.0F;
         float var9 = (float)MC.getWindow().getScreenWidth();
         float var10 = (float)MC.getWindow().getScreenHeight();
         float var11 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var7, 14);
         var2.п(Math.max(114.0F, var11 + 12.0F));
         var2.О(114.0F);
         if (var2.method_445__float() < 0.0F) {
            var2.method_39_35((var9 - var2.уе()) / 2.0F);
         }

         if (var2.IЮ() < 0.0F) {
            var2.о((var10 - var2.у诶()) / 2.0F - 220.0F);
         }

         float var12 = var2.method_435__float() + var2.method_431__float() / 2.0F;
         float var13 = var2.method_41c__float() + 57.0F;
         float var14 = -1.0F + var12 * 2.0F / var9;
         float var15 = 1.0F - var13 * 2.0F / var10;
         float var16 = var9 / var10;
         var2.зШ();

         try {
            GuiRenderContext.getMatrix()
               .translate(var14, var15, 0.0F)
               .scale(1.0F, var16, 1.0F)
               .rotateZ((float)(-Math.toRadians((double)var8)))
               .scale(1.0F, 1.0F / var16, 1.0F)
               .translate(-var14, -var15, 0.0F);
            GuiDrawing.setLightningBlend(true);
            GuiRenderContext.drawTexture(var12 - 40.0F, var13 - 40.0F - 1.0F, 80.0F, 80.0F, new Vector4f(0.0F), -1, ResourceIdentifiers.image(Нтг));
            GuiDrawing.setLightningBlend(false);
            GuiRenderContext.setMatrix(new Matrix4f());
            GuiRenderContext.drawText(SdfFonts.medium(), var7, var12 - var11 / 2.0F, var13 + 20.0F, 14, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT));
         } finally {
            GuiDrawing.setLightningBlend(false);
            var2.зЯ();
         }
      } else {
         var2.п(0.0F);
         var2.О(0.0F);
      }
   }
}
