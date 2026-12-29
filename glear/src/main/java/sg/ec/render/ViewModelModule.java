package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import sg.ec.compat.MouseButtonEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.lwjgl.glfw.GLFW;

public final class ViewModelModule extends Module {
   private static final float Аз = 0.65F;
   public static volatile boolean лэ;
   public static RenderTarget з;
   private static final String MODULE_NAME = new String("ViewModel");
   private final ActionSetting configurePositionSetting;
   private final SliderSetting mainHandXSetting;
   private final SliderSetting mainHandYSetting;
   private final SliderSetting mainHandZSetting;
   private final SliderSetting mainHandScaleSetting;
   private final SliderSetting leftHandXSetting;
   private final SliderSetting leftHandYSetting;
   private final SliderSetting leftHandZSetting;
   private final SliderSetting leftHandScaleSetting;
   private final SliderSetting mainHandSeparateXSetting;
   private final SliderSetting mainHandSeparateYSetting;
   private final SliderSetting mainHandItemXSetting;
   private final SliderSetting mainHandItemYSetting;
   private final SliderSetting leftHandSeparateXSetting;
   private final SliderSetting leftHandSeparateYSetting;
   private final SliderSetting leftHandItemXSetting;
   private final SliderSetting leftHandItemYSetting;
   private final EventListener<FirstPersonItemRenderEvent> firstPersonItemRenderEventListener;
   private boolean л2;
   private float Ар;
   private float АГ;
   private float Ат;
   private float АА;
   private float Аг;
   private float АЖ;
   private volatile boolean л6;
   private volatile boolean л8;
   private static final String MODULE_DESCRIPTION = new String("Положение предметов в руках");
   private static final String field_38_41b = new String("Настроить положение");
   private static final String field_38_4f = new String("Основная рука X");
   private static final String field_38_436 = new String("Основная рука Y");
   private static final float field_38_422 = -2.5F;
   private static final float field_38_427 = 2.5F;
   private static final float field_38_432 = 0.05F;
   private static final String field_38_43e = new String("Основная рука Z");
   private static final float field_38_449 = -2.5F;
   private static final float field_38_37 = 2.5F;
   private static final float field_38_6c = 0.05F;
   private static final String field_38_426 = new String("Основная рука масштаб");
   private static final float field_38_42a = -2.5F;
   private static final float field_38_439 = 2.5F;
   private static final float field_38_42f = 0.05F;
   private static final String field_38_35 = new String("Левая рука X");
   private static final float field_38_34 = 0.35F;
   private static final float field_38_44f = 0.05F;
   private static final String field_38_38 = new String("Левая рука Y");
   private static final float field_38_44d = -2.5F;
   private static final float field_38_32 = 2.5F;
   private static final float field_38_36 = 0.05F;
   private static final String field_38_438 = new String("Левая рука Z");
   private static final float field_38_44e = -2.5F;
   private static final float field_38_43c = 2.5F;
   private static final float field_38_44c = 0.05F;
   private static final String field_38_43f = new String("Левая рука масштаб");
   private static final float field_38_435 = -2.5F;
   private static final float field_38_41c = 2.5F;
   private static final float field_38_447 = 0.05F;
   private static final String field_38_411 = new String("Основная рука отдельно X");
   private static final float field_38_42b = 0.35F;
   private static final float field_38_8bf6 = 0.05F;
   private static final String field_38_5f1f = new String("Основная рука отдельно Y");
   private static final float field_38_897f = -2.5F;
   private static final float field_38_41a = 2.5F;
   private static final String field_38_42c = new String("Предмет основной руки X");
   private static final float field_38_41e = -2.5F;
   private static final float field_38_412 = 2.5F;
   private static final String field_38_421 = new String("Предмет основной руки Y");
   private static final float field_38_423 = -2.5F;
   private static final float field_38_431 = 2.5F;
   private static final String field_38_39 = new String("Левая рука отдельно X");
   private static final float field_38_434 = -2.5F;
   private static final float field_38_418 = 2.5F;
   private static final String field_38_8863 = new String("Левая рука отдельно Y");
   private static final float field_38_43a = -2.5F;
   private static final float field_38_33 = 2.5F;
   private static final String field_38_43d = new String("Предмет левой руки X");
   private static final float field_38_425 = -2.5F;
   private static final float field_38_31 = 2.5F;
   private static final String field_38_443 = new String("Предмет левой руки Y");
   private static final float field_38_5f = -2.5F;
   private static final float field_38_30 = 2.5F;
   private static volatile ViewModelModule.EditorPart З = ViewModelModule.EditorPart.ITEM;
   private static final float field_38_49 = -2.5F;
   private static final float field_38_44b = 2.5F;
   private static final double field_38_448 = 2.0;
   private static final double field_38_446 = 0.5;
   private static final float юЕ = 0.72F;
   private static final float юЗ = 0.28F;
   private static final float юН = 0.74F;

   @Override
   public void onDisable() {
      лэ = false;
      з = null;
      this.л2 = false;
      this.л6 = false;
      this.л8 = false;
      ViewModelEditorRenderer.З.method_36_412();
   }

   public void Ч(InteractionHand var1, boolean var2, PoseStack var3) {
      boolean var4 = var1 == InteractionHand.MAIN_HAND;
      float var5 = (var2
            ? (var4 ? this.mainHandItemXSetting : this.leftHandItemXSetting)
            : (var4 ? this.mainHandSeparateXSetting : this.leftHandSeparateXSetting))
         .getValue();
      float var6 = (var2
            ? (var4 ? this.mainHandItemYSetting : this.leftHandItemYSetting)
            : (var4 ? this.mainHandSeparateYSetting : this.leftHandSeparateYSetting))
         .getValue();
      var3.translate(var5, var6, 0.0F);
   }

   public ViewModelModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.configurePositionSetting = new ActionSetting(field_38_41b).onAction(this::Ан).method_418__ActionSetting_1k40qf3();
      this.mainHandXSetting = new SliderSetting(field_38_4f, 0.0F, -2.5F, 2.5F).withStep(0.05F);
      this.mainHandYSetting = new SliderSetting(field_38_436, 0.0F, -2.5F, 2.5F).withStep(0.05F);
      this.mainHandZSetting = new SliderSetting(field_38_43e, 0.0F, -2.5F, 2.5F).withStep(0.05F);
      this.mainHandScaleSetting = new SliderSetting(field_38_426, 1.0F, 0.35F, 2.0F).withStep(0.05F);
      this.leftHandXSetting = new SliderSetting(field_38_35, 0.0F, -2.5F, 2.5F).withStep(0.05F);
      this.leftHandYSetting = new SliderSetting(field_38_38, 0.0F, -2.5F, 2.5F).withStep(0.05F);
      this.leftHandZSetting = new SliderSetting(field_38_438, 0.0F, -2.5F, 2.5F).withStep(0.05F);
      this.leftHandScaleSetting = new SliderSetting(field_38_43f, 1.0F, 0.35F, 2.0F).withStep(0.05F);
      this.mainHandSeparateXSetting = new SliderSetting(field_38_411, 0.0F, -2.5F, 2.5F).visibleWhen(() -> false);
      this.mainHandSeparateYSetting = new SliderSetting(field_38_5f1f, 0.0F, -2.5F, 2.5F).visibleWhen(() -> false);
      this.mainHandItemXSetting = new SliderSetting(field_38_42c, 0.0F, -2.5F, 2.5F).visibleWhen(() -> false);
      this.mainHandItemYSetting = new SliderSetting(field_38_421, 0.0F, -2.5F, 2.5F).visibleWhen(() -> false);
      this.leftHandSeparateXSetting = new SliderSetting(field_38_39, 0.0F, -2.5F, 2.5F).visibleWhen(() -> false);
      this.leftHandSeparateYSetting = new SliderSetting(field_38_8863, 0.0F, -2.5F, 2.5F).visibleWhen(() -> false);
      this.leftHandItemXSetting = new SliderSetting(field_38_43d, 0.0F, -2.5F, 2.5F).visibleWhen(() -> false);
      this.leftHandItemYSetting = new SliderSetting(field_38_443, 0.0F, -2.5F, 2.5F).visibleWhen(() -> false);
      this.firstPersonItemRenderEventListener = this::е;
      this.addSettings(
         new Setting[]{
            this.configurePositionSetting,
            this.mainHandXSetting,
            this.mainHandYSetting,
            this.mainHandZSetting,
            this.mainHandScaleSetting,
            this.leftHandXSetting,
            this.leftHandYSetting,
            this.leftHandZSetting,
            this.leftHandScaleSetting,
            this.mainHandSeparateXSetting,
            this.mainHandSeparateYSetting,
            this.mainHandItemXSetting,
            this.mainHandItemYSetting,
            this.leftHandSeparateXSetting,
            this.leftHandSeparateYSetting,
            this.leftHandItemXSetting,
            this.leftHandItemYSetting
         }
      );
   }

   public static boolean УП() {
      return лэ && З == ViewModelModule.EditorPart.ITEM;
   }

   private Vector2f е(InteractionHand var1) {
      boolean var2 = var1 == InteractionHand.MAIN_HAND;
      SliderSetting var3 = var2 ? this.mainHandXSetting : this.leftHandXSetting;
      SliderSetting var4 = var2 ? this.mainHandYSetting : this.leftHandYSetting;
      float var5 = (float)Math.max(1, MC.getWindow().getScreenWidth());
      float var6 = (float)Math.max(1, MC.getWindow().getScreenHeight());
      float var7 = (float)((Integer)MC.options.fov().get()).intValue();
      float var8 = (float)((double)var6 / (2.0 * Math.tan(Math.toRadians((double)var7) * 0.5)));
      float var9 = (var2 ? 0.72F : 0.28F) + var3.getValue() * var8 / var5;
      float var10 = 0.74F - var4.getValue() * var8 / var6;
      return new Vector2f(var9, 1.0F - var10);
   }

   public void АУ() {
      if (this.л2) {
         лэ = false;
         з = null;
         this.л2 = false;
         if (MC.screen instanceof ViewModelModule.EditorState && MC.gameRenderer.mainRenderTarget() != null) {
            ViewModelEditorRenderer.З
               .method_32(Math.round(this.Аг), Math.round((float)MC.gameRenderer.mainRenderTarget().height - this.АЖ - 1.0F), var1 -> this.л6 = var1);
            ViewModelEditorRenderer.З
               .к(Math.round(this.Аг), Math.round((float)MC.gameRenderer.mainRenderTarget().height - this.АЖ - 1.0F), var1 -> this.л8 = var1);
            ViewModelEditorRenderer.З
               .method_32(
                  MC.gameRenderer.mainRenderTarget(),
                  this.Ар,
                  this.АГ,
                  this.Ат,
                  this.АА,
                  this.е(InteractionHand.MAIN_HAND),
                  this.е(InteractionHand.OFF_HAND),
                  ThemeEditor.Я(ThemeColorRole.MAIN)
               );
         }
      }
   }

   public void е(InteractionHand var1, PoseStack var2) {
      float var3 = var1 == InteractionHand.MAIN_HAND ? this.mainHandScaleSetting.getValue() : this.leftHandScaleSetting.getValue();
      var2.scale(var3, var3, var3);
   }

   public boolean Уч() {
      if (MC.screen instanceof ViewModelModule.EditorState && !this.л2 && MC.gameRenderer.mainRenderTarget() != null) {
         RenderTarget var1 = MC.gameRenderer.mainRenderTarget();
         ViewModelEditorRenderer.З.в(Math.max(1, var1.width), Math.max(1, var1.height));
         З = З == ViewModelModule.EditorPart.HAND ? ViewModelModule.EditorPart.ITEM : ViewModelModule.EditorPart.HAND;
         з = З == ViewModelModule.EditorPart.HAND
            ? ViewModelEditorRenderer.З.method_41a__RenderTarget_rwzmmh()
            : ViewModelEditorRenderer.З.method_8bf6__RenderTarget_rwzmmh();
         лэ = з != null;
         this.л2 = лэ;
         return лэ;
      } else {
         return false;
      }
   }

   private void Ч(InteractionHand var1, ItemStack var2, PoseStack var3) {
      if (var1 != InteractionHand.MAIN_HAND || !(var2.getItem() instanceof CrossbowItem)) {
         boolean var4 = var1 == InteractionHand.MAIN_HAND;
         float var5 = (var4 ? this.mainHandXSetting : this.leftHandXSetting).getValue();
         float var6 = (var4 ? this.mainHandYSetting : this.leftHandYSetting).getValue();
         float var7 = (var4 ? this.mainHandZSetting : this.leftHandZSetting).getValue();
         var3.translate(var5, var6, var7);
      }
   }

   private void Ан() {
      if (MC.player != null && MC.level != null) {
         if (!this.isEnabled()) {
            this.enable();
         }

         MC.setScreen(new ViewModelModule.EditorState(this));
      }
   }

   public static boolean УЪ() {
      return лэ && З == ViewModelModule.EditorPart.HAND;
   }

   public void е(InteractionHand var1, ItemStack var2, PoseStack var3) {
      if (var1 != InteractionHand.MAIN_HAND || !(var2.getItem() instanceof CrossbowItem)) {
         if (var1 == InteractionHand.MAIN_HAND) {
            var3.translate(this.mainHandXSetting.getValue(), this.mainHandYSetting.getValue(), this.mainHandZSetting.getValue());
         } else {
            var3.translate(this.leftHandXSetting.getValue(), this.leftHandYSetting.getValue(), this.leftHandZSetting.getValue());
         }
      }
   }

   private void е(FirstPersonItemRenderEvent var1) {
      if (HoldMyItemsIntegration.isEnabled()) {
         this.е(var1.hand(), var1.stack(), var1.matrices());
      } else {
         this.Ч(var1.hand(), var1.stack(), var1.matrices());
      }
   }

   public void е(InteractionHand var1, boolean var2, PoseStack var3) {
      boolean var4 = var1 == InteractionHand.MAIN_HAND;
      float var5 = (var2
            ? (var4 ? this.mainHandItemXSetting : this.leftHandItemXSetting)
            : (var4 ? this.mainHandSeparateXSetting : this.leftHandSeparateXSetting))
         .getValue();
      float var6 = (var2
            ? (var4 ? this.mainHandItemYSetting : this.leftHandItemYSetting)
            : (var4 ? this.mainHandSeparateYSetting : this.leftHandSeparateYSetting))
         .getValue();
      Vector3f var7 = MC.gameRenderer.mainCamera().rotation().transform(new Vector3f(var5, var6, 0.0F));
      Matrix4f var8 = var3.last().pose();
      var8.m30(var8.m30() + var7.x);
      var8.m31(var8.m31() + var7.y);
      var8.m32(var8.m32() + var7.z);
   }

   private static enum EditorPart {
      HAND,
      ITEM;
   }

   private static final class EditorState extends ChatScreen {
      private final ViewModelModule viewModelModule;
      private final TimedAnimation Ег = new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT);
      private final TimedAnimation ЕЖ = new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT);
      private final TimedAnimation ЕЭ = new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT);
      private final TimedAnimation ЕЙ = new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT);
      private InteractionHand Д;
      private ViewModelModule.SelectionKind З;
      private float Дя;
      private float Д5;
      private float Дэ;
      private float Д2;
      private float Д6;
      private float Д8;
      private long а5;
      private static final float Щйг = 10.0F;
      private static final float ЩйЖ = 10.0F;
      private static final float ЩйЭ = 10.0F;
      private static final float ЩйЙ = 10.0F;
      private static final float ЩйФ = 600.0F;
      private static final float ЩйЮ = 0.5F;
      private static final float Щйъ = 24.0F;
      private static final String ЩйЛ = new String("Редактор ViewModel");
      private static final String ЩйO = new String("Тяни руку или предмет отдельно • Ctrl + наведение — выбрать и двигать вместе • колесо — масштаб");
      private static final float ЩйТ = 0.5F;
      private static final float ЩйЧ = 11.0F;
      private static final double Щйв = 255.0;
      private static final float Щйж = 0.5F;
      private static final float Щйщ = 34.0F;
      private static final double Щй7 = 255.0;
      private static final double Щйl = 2.0;
      private static final double Щйо = 0.5;
      private static final float ЩйЪ = 0.65F;
      private static final float Щйй = 0.1F;
      private static final float ЩйЯ = 0.1F;
      private static final float ЩйЦ = 310.0F;
      private static final float Щй4 = 370.0F;
      private static final float Щйя = 0.5F;
      private static final float Щй5 = 0.5F;
      private static final float Щйэ = 0.016666668F;
      private static final float Щй2 = 1.0E9F;
      private static final float Щй6 = 0.05F;
      private static final float Щй8 = -15.0F;

      private ViewModelModule.HandBounds bounds(InteractionHand var1) {
         boolean var2 = var1 == InteractionHand.MAIN_HAND;
         SliderSetting sx = var2 ? this.viewModelModule.mainHandScaleSetting : this.viewModelModule.leftHandScaleSetting;
         float sxx = (float)this.minecraft.getWindow().getScreenWidth();
         float sxxx = (float)this.minecraft.getWindow().getScreenHeight();
         float sxxxx = sx.getValue();
         Vector2f sxxxxx = this.viewModelModule.е(var1);
         float sxxxxxx = sxxxxx.x * sxx;
         float sxxxxxxx = (1.0F - sxxxxx.y) * sxxx;
         float sxxxxxxxx = 310.0F * sxxxx;
         float sxxxxxxxxx = 370.0F * sxxxx;
         return new ViewModelModule.HandBounds(var1, sxxxxxx - sxxxxxxxx * 0.5F, sxxxxxxx - sxxxxxxxxx * 0.5F, sxxxxxxxx, sxxxxxxxxx);
      }

      public void render(GuiGraphics var1, int var2, int var3, float var4) {
         super.render(var1, var2, var3, var4);
         GuiRenderContext.setMatrix(new Matrix4f());
         GuiRenderContext.disableScissor();
         this.updateScaleAnimation();
         Vector2f var5 = ScreenProjection.transformPixelPosition((float)var2, (float)var3);
         this.viewModelModule.Аг = var5.x;
         this.viewModelModule.АЖ = var5.y;
         ViewModelModule.HandPart var6 = this.hoveredSelection(var5.x, var5.y);
         boolean var7 = var6 != null && var6.hand == InteractionHand.MAIN_HAND;
         boolean var8 = var6 != null && var6.hand == InteractionHand.OFF_HAND;
         boolean var9 = var6 != null && var6.part == ViewModelModule.SelectionKind.GROUP;
         this.Ег
            .update(
               var7 && (var9 || var6.part == ViewModelModule.SelectionKind.HAND)
                     || this.Д == InteractionHand.MAIN_HAND && (this.З == ViewModelModule.SelectionKind.GROUP || this.З == ViewModelModule.SelectionKind.HAND)
                  ? 1.0F
                  : 0.0F
            );
         this.ЕЖ
            .update(
               var7 && (var9 || var6.part == ViewModelModule.SelectionKind.ITEM)
                     || this.Д == InteractionHand.MAIN_HAND && (this.З == ViewModelModule.SelectionKind.GROUP || this.З == ViewModelModule.SelectionKind.ITEM)
                  ? 1.0F
                  : 0.0F
            );
         this.ЕЭ
            .update(
               var8 && (var9 || var6.part == ViewModelModule.SelectionKind.HAND)
                     || this.Д == InteractionHand.OFF_HAND && (this.З == ViewModelModule.SelectionKind.GROUP || this.З == ViewModelModule.SelectionKind.HAND)
                  ? 1.0F
                  : 0.0F
            );
         this.ЕЙ
            .update(
               var8 && (var9 || var6.part == ViewModelModule.SelectionKind.ITEM)
                     || this.Д == InteractionHand.OFF_HAND && (this.З == ViewModelModule.SelectionKind.GROUP || this.З == ViewModelModule.SelectionKind.ITEM)
                  ? 1.0F
                  : 0.0F
            );
         this.viewModelModule.Ар = this.Ег.getValue();
         this.viewModelModule.АГ = this.ЕЖ.getValue();
         this.viewModelModule.Ат = this.ЕЭ.getValue();
         this.viewModelModule.АА = this.ЕЙ.getValue();
         this.drawHelp();
      }

      @Override
      public boolean mouseClicked(double mouseX, double mouseY, int button) {
         return this.mouseClickedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 1, 0), false);
      }

      public boolean mouseClickedOriginalCompat(MouseButtonEvent var1, boolean var2) {
         if (var1.button() == 0) {
            Vector2f var3 = ScreenProjection.guiToPixels(var1.x(), var1.y());
            ViewModelModule.HandPart var4 = this.hoveredSelection(var3.x, var3.y);
            if (var4 != null) {
               this.Д = var4.hand;
               this.З = var4.part;
               this.Дя = var3.x;
               this.Д5 = var3.y;
               this.Дэ = this.xSetting(var4.hand, var4.part).getValue();
               this.Д2 = this.ySetting(var4.hand, var4.part).getValue();
               return true;
            }
         }

         return super.mouseClicked(var1.x(), var1.y(), var1.button());
      }

      private ViewModelModule.HandPart hoveredSelection(float var1, float var2) {
         ViewModelModule.SelectionKind var3 = this.viewModelModule.л8
            ? ViewModelModule.SelectionKind.ITEM
            : (this.viewModelModule.л6 ? ViewModelModule.SelectionKind.HAND : null);
         if (var3 == null) {
            return null;
         } else {
            if (this.controlDown()) {
               var3 = ViewModelModule.SelectionKind.GROUP;
            }

            return new ViewModelModule.HandPart(this.ownerHand(var1, var2), var3);
         }
      }

      private InteractionHand ownerHand(float var1, float var2) {
         ViewModelModule.HandBounds var3 = this.bounds(InteractionHand.MAIN_HAND);
         ViewModelModule.HandBounds var4 = this.bounds(InteractionHand.OFF_HAND);
         return var3.distanceSquared(var1, var2) <= var4.distanceSquared(var1, var2) ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
      }

      private void updateScaleAnimation() {
         long var1 = System.nanoTime();
         float var3 = this.а5 == 0L ? 0.016666668F : Math.clamp((float)(var1 - this.а5) / 1.0E9F, 0.0F, 0.05F);
         this.а5 = var1;
         float var4 = 1.0F - (float)Math.exp((double)(-15.0F * var3));
         this.viewModelModule
            .mainHandScaleSetting
            .setClampedValue(this.viewModelModule.mainHandScaleSetting.getValue() + (this.Д6 - this.viewModelModule.mainHandScaleSetting.getValue()) * var4);
         this.viewModelModule
            .leftHandScaleSetting
            .setClampedValue(this.viewModelModule.leftHandScaleSetting.getValue() + (this.Д8 - this.viewModelModule.leftHandScaleSetting.getValue()) * var4);
      }

      private SliderSetting xSetting(InteractionHand var1, ViewModelModule.SelectionKind var2) {
         if (var2 == ViewModelModule.SelectionKind.GROUP) {
            return var1 == InteractionHand.MAIN_HAND ? this.viewModelModule.mainHandXSetting : this.viewModelModule.leftHandXSetting;
         } else if (var2 == ViewModelModule.SelectionKind.ITEM) {
            return var1 == InteractionHand.MAIN_HAND ? this.viewModelModule.mainHandItemXSetting : this.viewModelModule.leftHandItemXSetting;
         } else {
            return var1 == InteractionHand.MAIN_HAND ? this.viewModelModule.mainHandSeparateXSetting : this.viewModelModule.leftHandSeparateXSetting;
         }
      }

      private boolean controlDown() {
         long var1 = this.minecraft.getWindow().handle();
         return GLFW.glfwGetKey(var1, 341) == 1 || GLFW.glfwGetKey(var1, 345) == 1;
      }

      private void drawHelp() {
         float var1 = (float)this.minecraft.getWindow().getScreenWidth();
         float var2 = 600.0F;
         float var3 = (var1 - var2) * 0.5F;
         float var4 = 24.0F;
         String var5 = Localization.translate(ЩйЛ);
         String var6 = Localization.translate(ЩйO);
         GuiRenderContext.drawText(
            SdfFonts.medium(),
            var5,
            var3 + (var2 - GuiRenderContext.getTextWidth(SdfFonts.medium(), var5, 15)) * 0.5F,
            var4 + 11.0F,
            15,
            ColorUtils.packArgb(245, 247, 252, 255.0)
         );
         GuiRenderContext.drawText(
            SdfFonts.regular(),
            var6,
            var3 + (var2 - GuiRenderContext.getTextWidth(SdfFonts.regular(), var6, 12)) * 0.5F,
            var4 + 34.0F,
            12,
            ColorUtils.packArgb(172, 181, 198, 255.0)
         );
      }

      public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
         Vector2f var9 = ScreenProjection.guiToPixels(var1, var3);
         ViewModelModule.HandPart var10 = this.hoveredSelection(var9.x, var9.y);
         if (var10 != null) {
            if (var10.hand == InteractionHand.MAIN_HAND) {
               this.Д6 = Math.clamp(
                  this.Д6 + (float)var7 * 0.1F, this.viewModelModule.mainHandScaleSetting.getMinimum(), this.viewModelModule.mainHandScaleSetting.getMaximum()
               );
            } else {
               this.Д8 = Math.clamp(
                  this.Д8 + (float)var7 * 0.1F, this.viewModelModule.leftHandScaleSetting.getMinimum(), this.viewModelModule.leftHandScaleSetting.getMaximum()
               );
            }

            return true;
         } else {
            return super.mouseScrolled(var1, var3, var5, var7);
         }
      }

      @Override
      public boolean mouseReleased(double mouseX, double mouseY, int button) {
         return this.mouseReleasedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 0, 0));
      }

      public boolean mouseReleasedOriginalCompat(MouseButtonEvent var1) {
         if (var1.button() == 0 && this.Д != null) {
            this.Д = null;
            this.З = null;
            return true;
         } else {
            return super.mouseReleased(var1.x(), var1.y(), var1.button());
         }
      }

      private SliderSetting ySetting(InteractionHand var1, ViewModelModule.SelectionKind var2) {
         if (var2 == ViewModelModule.SelectionKind.GROUP) {
            return var1 == InteractionHand.MAIN_HAND ? this.viewModelModule.mainHandYSetting : this.viewModelModule.leftHandYSetting;
         } else if (var2 == ViewModelModule.SelectionKind.ITEM) {
            return var1 == InteractionHand.MAIN_HAND ? this.viewModelModule.mainHandItemYSetting : this.viewModelModule.leftHandItemYSetting;
         } else {
            return var1 == InteractionHand.MAIN_HAND ? this.viewModelModule.mainHandSeparateYSetting : this.viewModelModule.leftHandSeparateYSetting;
         }
      }

      private EditorState(ViewModelModule viewModelModule) {
         super("", false);
         this.viewModelModule = viewModelModule;
         this.Д6 = viewModelModule.mainHandScaleSetting.getValue();
         this.Д8 = viewModelModule.leftHandScaleSetting.getValue();
      }

      public boolean isPauseScreen() {
         return false;
      }

      @Override
      public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
         return this.mouseDraggedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 1, 0), dragX, dragY);
      }

      public boolean mouseDraggedOriginalCompat(MouseButtonEvent var1, double var2, double var4) {
         if (this.Д == null) {
            return super.mouseDragged(var1.x(), var1.y(), var1.button(), var2, var4);
         } else {
            Vector2f var6 = ScreenProjection.guiToPixels(var1.x(), var1.y());
            float var7 = var6.x - this.Дя;
            float var8 = var6.y - this.Д5;
            SliderSetting var9 = this.xSetting(this.Д, this.З);
            SliderSetting var10 = this.ySetting(this.Д, this.З);
            float var11 = (float)Math.max(1, this.minecraft.getWindow().getScreenHeight());
            float var12 = (float)((Integer)this.minecraft.options.fov().get()).intValue();
            float var13 = (float)((double)var11 / (2.0 * Math.tan(Math.toRadians((double)var12) * 0.5)));
            float var14 = 0.65F / Math.max(1.0F, var13);
            var9.setClampedValue(this.Дэ + var7 * var14);
            var10.setClampedValue(this.Д2 - var8 * var14);
            return true;
         }
      }

      public void removed() {
         this.viewModelModule.Ар = 0.0F;
         this.viewModelModule.АГ = 0.0F;
         this.viewModelModule.Ат = 0.0F;
         this.viewModelModule.АА = 0.0F;
         this.viewModelModule.л6 = false;
         this.viewModelModule.л8 = false;
         super.removed();
      }
   }

   private static record HandBounds(InteractionHand hand, float x, float y, float width, float height) {
      private float distanceSquared(float var1, float var2) {
         float var3 = this.x + this.width * 0.5F;
         float var4 = this.y + this.height * 0.5F;
         float var5 = var1 - var3;
         float var6 = var2 - var4;
         return var5 * var5 + var6 * var6;
      }
   }

   private static record HandPart(InteractionHand hand, ViewModelModule.SelectionKind part) {
   }

   private static enum SelectionKind {
      HAND,
      ITEM,
      GROUP;
   }
}
