package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.textures.FilterMode;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector4f;

public final class ShulkerViewModule extends Module {
   private static final String MODULE_NAME = new String("ShulkerView");
   private static final String MODULE_DESCRIPTION = new String("Показывает содержимое шалкеров в инвентаре, в руке и на земле");
   private static final int Щц = 175;
   private static final int аЕ = 0;
   private static final int аЗ = 0;
   private static final float ЩО = 0.0F;
   private static final float ЩВ = 0.0F;
   private static final float ЩЬ = 0.0F;
   private static final float ЩУ = 0.0F;
   private static final String Щг = null;
   private static final String ЩЖ = null;
   private static final String ЩЭ = null;
   private final MultiToggleSetting displaySetting;
   private static ShulkerViewModule З;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private static final String Нод = new String("Отображать");
   private static final String НоИ = new String("В инвентаре");
   private static final String Но9 = new String("На земле");
   private static final String Нок = new String("В руке игроков");
   private static final String Но3 = new String("В инвентаре");
   private static final String Ноы = new String("На земле");
   private static final String НЪН = new String("В руке игроков");
   private static final float Но衣 = 8.0F;
   private static final float НоХ = 16.0F;
   private static final float Но1 = 175.0F;
   private static final float Нон = 8.0F;
   private static final float Но_ = 175.0F;
   private static final float Но0 = 70.0F;
   private static final float Ноу = 0.5F;
   private static final float НоI = 64.0F;
   private static final String НЪщ = new String("shulker/3x9");
   private static final double Нош = 0.5;
   private static final float Ноц = 175.0F;
   private static final float НЪЕ = 0.5F;
   private static final float НЪЗ = 70.0F;
   private static final Identifier Э = ResourceIdentifiers.image(НЪщ);
   private static final float НЪЩ = 0.5F;
   private static final float НЪа = 1.05F;
   private static final float НЪс = 0.55F;
   private static final float НЪх = 0.8F;
   private static final double НЪ必 = 0.33F;
   private static final double НЪП = -0.33F;
   private static final double НЪф = -0.33F;
   private static final double НЪл = 0.33F;
   private static final float НЪД = -1.0F;
   private static final float НЪШ = -1.0F;
   private static final float НЪР = 0.5F;
   private static final float НЪз = 175.0F;
   private static final float НЪр = 70.0F;
   private static final float НЪГ = 6.0F;
   private static final float НЪт = 0.5F;
   private static final float НЪА = 175.0F;
   private static final float НЪг = 70.0F;
   private static final float НЪЖ = 10.0F;
   private static final float НЪЭ = 18.0F;
   private static final float НЪЙ = 10.0F;
   private static final float НЪФ = 18.0F;
   private static final float НЪЮ = 0.75F;
   private static final float НЪъ = 10.0F;
   private static final float НЪЛ = 18.0F;
   private static final float НЪO = 10.0F;
   private static final float НЪТ = 18.0F;
   private static final float НЪЧ = 0.75F;
   private static final float НЪв = 0.75F;
   private static final double НЪж = 255.0;
   private static final Vector4f Щ = new Vector4f(0.0F, 0.0F, 0.68359375F, 0.2734375F);
   private static final float НЪ7 = 0.68359375F;
   private static final float НЪl = 0.2734375F;

   public ShulkerViewModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.displaySetting = new MultiToggleSetting(Нод, new SettingOption(НоИ, true), new SettingOption(Но9, true), new SettingOption(Нок, true));
      this.hudRenderEventListener = this::Х;
      this.addSettings(new Setting[]{this.displaySetting});
      З = this;
   }

   private static int 必(ItemStack var0) {
      if (var0.getItem() instanceof BlockItem var1) {
         int var3 = var1.getBlock().defaultMapColor().col;
         return ColorUtils.packArgb(var3 >> 16 & 0xFF, var3 >> 8 & 0xFF, var3 & 0xFF, 255.0);
      } else {
         return ColorUtils.opaqueRgb(152, 106, 155);
      }
   }

   private void м(GuiGraphicsExtractor var1, Slot var2, int var3, int var4) {
      ItemStack var5 = this.O(var2);
      if (в(var5)) {
         ItemContainerContents var6 = (ItemContainerContents)var5.get(DataComponents.CONTAINER);
         if (var6 != null) {
            float var7 = (float)var3 + 8.0F;
            float var8 = (float)(var4 - 70) - 16.0F;
            float var9 = (float)MC.getWindow().getGuiScaledWidth();
            float var10 = (float)MC.getWindow().getGuiScaledHeight();
            if (var7 + 175.0F > var9) {
               var7 = (float)(var3 - 175) - 8.0F;
            }

            var7 = Math.clamp(var7, 0.0F, Math.max(0.0F, var9 - 175.0F));
            var8 = Math.clamp(var8, 0.0F, Math.max(0.0F, var10 - 70.0F));
            this.O(var1, var5, var6.allItemsCopyStream().toList(), var7, var8);
         }
      }
   }

   private static float O(Vector2f var0, Vector2f var1, float var2) {
      if (var0 != null && var1 != null) {
         float var3 = var1.x - var0.x;
         return Math.abs(var3) < 0.5F ? var2 : Math.signum(var3);
      } else {
         return var2;
      }
   }

   private ItemStack O(Slot var1) {
      if (var1 != null && var1.hasItem()) {
         return var1.getItem();
      } else if (MC.player == null) {
         return ItemStack.EMPTY;
      } else {
         ItemStack var2 = MC.player.containerMenu.getCarried();
         return var2.isEmpty() ? ItemStack.EMPTY : var2;
      }
   }

   private void Х(HudRenderEvent var1) {
      if (var1.getGraphics() != null && MC.level != null && MC.player != null && MC.gui.screen() == null) {
         float var2 = MC.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         float var3 = 0.5F * (float)MC.getWindow().getGuiScale();
         float var4 = 64.0F;
         if (this.displaySetting.isSelected(Ноы)) {
            for (ItemEntity var6 : MC.level.getEntitiesOfClass(ItemEntity.class, MC.player.getBoundingBox().inflate((double)var4), var0 -> true)) {
               ItemStack var7 = var6.getItem();
               if (в(var7)) {
                  ItemContainerContents var8 = (ItemContainerContents)var7.get(DataComponents.CONTAINER);
                  if (var8 != null) {
                     List var9 = var8.allItemsCopyStream().toList();
                     if (!var9.isEmpty()) {
                        Vec3 var10 = new Vec3(var6.xo, var6.yo, var6.zo).lerp(var6.position(), (double)var2).add(0.0, 0.5, 0.0);
                        Vector2f var11 = ScreenProjection.projectToScreen(var10);
                        if (var11 != null) {
                           float var12 = var11.x - 175.0F * var3 * 0.5F;
                           float var13 = var11.y - 70.0F * var3;
                           this.O(var1.getGraphics(), var7, var9, var12, var13, var3, false);
                        }
                     }
                  }
               }
            }
         }

         if (this.displaySetting.isSelected(НЪН)) {
            for (Player var22 : MC.level.players()) {
               if (var22.isAlive() && !var22.isSpectator() && !(var22.distanceToSqr(MC.player) > (double)(var4 * var4))) {
                  Vec3 var23 = new Vec3(var22.xo, var22.yo, var22.zo).lerp(var22.position(), (double)var2);
                  float var24 = Mth.rotLerp(var2, var22.yBodyRotO, var22.yBodyRot);
                  double var25 = Math.toRadians((double)var24);
                  Vec3 var26 = new Vec3(-Math.cos(var25), 0.0, -Math.sin(var25));
                  float var27 = var22.isBaby() ? 0.5F : 1.05F;
                  double var28 = (double)((var22.isCrouching() ? 0.55F : 0.8F) * var27);
                  boolean var15 = var22.getMainArm() == HumanoidArm.RIGHT;
                  Vec3 var16 = var23.add(var26.scale(var15 ? 0.33F : -0.33F)).add(0.0, var28, 0.0);
                  Vec3 var17 = var23.add(var26.scale(var15 ? -0.33F : 0.33F)).add(0.0, var28, 0.0);
                  Vector2f var18 = ScreenProjection.projectToScreen(var23.add(0.0, var28, 0.0));
                  Vector2f var19 = ScreenProjection.projectToScreen(var16);
                  Vector2f var20 = ScreenProjection.projectToScreen(var17);
                  this.O(var1.getGraphics(), var22.getMainHandItem(), var19, O(var18, var19, var15 ? 1.0F : -1.0F), var3);
                  this.O(var1.getGraphics(), var22.getOffhandItem(), var20, O(var18, var20, var15 ? -1.0F : 1.0F), var3);
               }
            }
         }
      }
   }

   private void O(GuiGraphicsExtractor var1, ItemStack var2, Vector2f var3, float var4, float var5) {
      if (var3 != null && в(var2)) {
         ItemContainerContents var6 = (ItemContainerContents)var2.get(DataComponents.CONTAINER);
         if (var6 != null) {
            List var7 = var6.allItemsCopyStream().toList();
            if (!var7.isEmpty()) {
               float var8 = 175.0F * var5;
               float var9 = 70.0F * var5;
               float var10 = 6.0F * var5;
               float var11 = var4 > 0.0F ? var3.x + var10 : var3.x - var8 - var10;
               float var12 = var3.y - var9 * 0.5F;
               float var13 = (float)MC.getWindow().getScreenWidth();
               float var14 = (float)MC.getWindow().getScreenHeight();
               var11 = Math.clamp(var11, 0.0F, Math.max(0.0F, var13 - var8));
               var12 = Math.clamp(var12, 0.0F, Math.max(0.0F, var14 - var9));
               this.O(var1, var2, var7, var11, var12, var5, false);
            }
         }
      }
   }

   private void O(GuiGraphicsExtractor var1, ItemStack var2, List<ItemStack> var3, float var4, float var5) {
      var1.nextStratum();
      var1.pose().pushMatrix();
      var1.pose().translate(var4, var5);
      var1.blit(RenderPipelines.GUI_TEXTURED, Э, 0, 0, 0.0F, 0.0F, 175, 70, 256, 256, 必(var2));

      for (int var6 = 0; var6 < Math.min(var3.size(), 27); var6++) {
         ItemStack var7 = var3.get(var6);
         if (var7 != null && !var7.isEmpty()) {
            float var8 = 10.0F + (float)(var6 % 9) * 18.0F;
            float var9 = 10.0F + (float)(var6 / 9) * 18.0F;
            var1.pose().pushMatrix();
            var1.pose().translate(var8, var9);
            var1.pose().scale(0.75F, 0.75F);
            var1.item(var7, 0, 0);
            var1.itemDecorations(MC.font, var7, 0, 0);
            var1.pose().popMatrix();
         }
      }

      var1.pose().popMatrix();
   }

   private static boolean в(ItemStack var0) {
      return var0 != null && !var0.isEmpty() && var0.getItem() instanceof BlockItem var1 && var1.getBlock() instanceof ShulkerBoxBlock;
   }

   public static void O(GuiGraphicsExtractor var0, Slot var1, int var2, int var3) {
      if (З != null && З.isEnabled() && З.displaySetting.isSelected(Но3)) {
         З.м(var0, var1, var2, var3);
      }
   }

   private void O(GuiGraphicsExtractor var1, ItemStack var2, List<ItemStack> var3, float var4, float var5, float var6, boolean var7) {
      GuiRenderContext.setMatrix(new Matrix4f());
      GuiRenderContext.drawTexture(var4, var5, 175.0F * var6, 70.0F * var6, 0.0F, Щ, 必(var2), Э, FilterMode.NEAREST);

      for (int var8 = 0; var8 < Math.min(var3.size(), 27); var8++) {
         ItemStack var9 = var3.get(var8);
         if (var9 != null && !var9.isEmpty()) {
            float var10 = var4 + (10.0F + (float)(var8 % 9) * 18.0F) * var6;
            float var11 = var5 + (10.0F + (float)(var8 / 9) * 18.0F) * var6;
            GuiRenderContext.drawItem(var1, var9, var10, var11, 0.75F * var6, var7);
         }
      }
   }
}
