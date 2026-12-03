package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class CrosshairModule extends Module {
   private final SliderSetting spaceKeySetting;
   private final SliderSetting lengthSetting;
   private final SliderSetting thicknessSetting;
   private final BooleanSetting dynamicSetting;
   private final SliderSetting expansionStrengthSetting;
   private final BooleanSetting changeColorOnHoverSetting;
   private final ColorSetting colorSetting;
   private final ColorSetting hoverColorSetting;
   private final EventListener<HudRenderEvent.Crosshair> crosshairRenderListener;
   private final EventListener<PlayerTickEvent> tickListener;
   private boolean hoveringLivingEntity;
   private final TimedAnimation hoverAnimation;
   private static final String MODULE_NAME = new String("Crosshair");
   private static final String MODULE_DESCRIPTION = new String("Кастомный прицел");
   private static final String GAP_LABEL = new String("Пробел");
   private static final float MAX_GAP = 5.0F;
   private static final float GAP_STEP = 0.1F;
   private static final String LENGTH_LABEL = new String("Длина");
   private static final float DEFAULT_LENGTH = 4.0F;
   private static final float MAX_LENGTH = 5.0F;
   private static final float LENGTH_STEP = 0.1F;
   private static final String THICKNESS_LABEL = new String("Толщина");
   private static final float MAX_THICKNESS = 5.0F;
   private static final float THICKNESS_STEP = 0.1F;
   private static final String DYNAMIC_LABEL = new String("Динамический");
   private static final String EXPANSION_LABEL = new String("Сила расширения");
   private static final float DEFAULT_EXPANSION = 10.0F;
   private static final float MIN_EXPANSION = 5.0F;
   private static final float MAX_EXPANSION = 15.0F;
   private static final String HOVER_COLOR_TOGGLE_LABEL = new String("Менять цвет при наведении");
   private static final String COLOR_LABEL = new String("Цвет");
   private static final String HOVER_COLOR_LABEL = new String("Цвет при наведении");
   private static final float HOVER_ANIMATION_SPEED = 10.0F;
   private static final float CENTER_X_OFFSET = 0.5F;
   private static final float CENTER_Y_OFFSET = 0.5F;
   private static final float OUTLINE_X_OFFSET = 0.5F;
   private static final float OUTLINE_Y_OFFSET = 0.5F;

   private void onPlayerTick(PlayerTickEvent event) {
      this.hoveringLivingEntity = false;
      if (this.changeColorOnHoverSetting.getValue() && MC.crosshairPickEntity != null && MC.crosshairPickEntity.asLivingEntity() != null) {
         this.hoveringLivingEntity = true;
      }
   }

   public void drawArmRect(float x, float y, float width, float height, int color) {
      GuiRenderContext.drawRoundedRect(x, y, width, height, 0.0F, color);
   }

   private void onCrosshairRender(HudRenderEvent.Crosshair event) {
      if (MC.player != null && MC.level != null && !MC.gui.hud.isHidden() && MC.options.getCameraType().isFirstPerson()) {
         this.hoverAnimation.update(this.hoveringLivingEntity ? 1.0F : 0.0F);
         int guiScale = Math.max(2, MC.getWindow().getGuiScale());
         float gap = this.spaceKeySetting.getValue() * (float)guiScale;
         float thickness = this.thicknessSetting.getValue() * (float)guiScale;
         float length = this.lengthSetting.getValue() * (float)guiScale;
         float centerX = (float)MC.getWindow().getScreenWidth() / 2.0F - 0.5F;
         float centerY = (float)MC.getWindow().getScreenHeight() / 2.0F - 0.5F;
         int color = ColorUtils.lerpRgba(this.colorSetting.getValue(), this.hoverColorSetting.getValue(), this.hoverAnimation.getValue());
         int outlineColor = ColorUtils.opaqueRgb(0, 0, 0);
         if (this.dynamicSetting.getValue()) {
            gap = expandedGap(
               gap, MC.player.getAttackStrengthScale(MC.getDeltaTracker().getGameTimeDeltaPartialTick(true)), this.expansionStrengthSetting.getValue()
            );
         }

         float halfThickness = thickness / 2.0F;
         this.drawOutlinedArm(centerX - gap - length, centerY - halfThickness, length, thickness, color, outlineColor);
         this.drawOutlinedArm(centerX + gap, centerY - halfThickness, length, thickness, color, outlineColor);
         this.drawOutlinedArm(centerX - halfThickness, centerY - gap - length, thickness, length, color, outlineColor);
         this.drawOutlinedArm(centerX - halfThickness, centerY + gap, thickness, length, color, outlineColor);
         event.setCancelled(true);
      }
   }

   private static float expandedGap(float baseGap, float attackStrength, float expansion) {
      return baseGap + (1.0F - attackStrength) * expansion;
   }

   public CrosshairModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.spaceKeySetting = new SliderSetting(GAP_LABEL, 1.0F, 0.0F, 5.0F).withStep(0.1F);
      this.lengthSetting = new SliderSetting(LENGTH_LABEL, 4.0F, 1.0F, 5.0F).withStep(0.1F);
      this.thicknessSetting = new SliderSetting(THICKNESS_LABEL, 1.0F, 1.0F, 5.0F).withStep(0.1F);
      this.dynamicSetting = new BooleanSetting(DYNAMIC_LABEL, true);
      this.expansionStrengthSetting = new SliderSetting(EXPANSION_LABEL, 10.0F, 5.0F, 15.0F).withStep(1.0F).visibleWhen(() -> this.dynamicSetting.getValue());
      this.changeColorOnHoverSetting = new BooleanSetting(HOVER_COLOR_TOGGLE_LABEL, false);
      this.colorSetting = new ColorSetting(COLOR_LABEL, true, -1);
      this.hoverColorSetting = new ColorSetting(HOVER_COLOR_LABEL, true, ColorUtils.opaqueRgb(255, 0, 0))
         .visibleWhen(() -> this.changeColorOnHoverSetting.getValue());
      this.crosshairRenderListener = this::onCrosshairRender;
      this.tickListener = this::onPlayerTick;
      this.hoveringLivingEntity = false;
      this.hoverAnimation = new TimedAnimation(0.0F, 10.0F);
      this.addSettings(
         new Setting[]{
            this.lengthSetting,
            this.spaceKeySetting,
            this.thicknessSetting,
            this.dynamicSetting,
            this.expansionStrengthSetting,
            this.changeColorOnHoverSetting,
            this.colorSetting,
            this.hoverColorSetting
         }
      );
   }

   private void drawOutlinedArm(float x, float y, float width, float height, int color, int outlineColor) {
      this.drawArmRect(x - 0.5F, y - 0.5F, width + 1.0F, height + 1.0F, outlineColor);
      this.drawArmRect(x, y, width, height, color);
   }
}
