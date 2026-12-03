package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.util.Mth;
import org.joml.Matrix4f;

public class HpHelperModule extends Module {
   private static HpHelperModule instance;
   private static final String WARNING_TEXT = "У вас малое количество здоровья";
   private final SliderSetting healthSetting;
   private final TimedAnimation warningAnimation;
   private final EventListener<PlayerTickEvent> tickListener;
   private final EventListener<FogRenderEvent> fogListener;
   private final EventListener<HudRenderEvent> hudListener;
   private static final String MODULE_NAME = new String("HpHelper");
   private static final String MODULE_DESCRIPTION = new String("Красит мир в красный, когда мало здоровья");
   private static final String HEALTH_LABEL = new String("Здоровье");
   private static final float DEFAULT_HEALTH_THRESHOLD = 6.0F;
   private static final float MAX_HEALTH_THRESHOLD = 20.0F;
   private static final float ANIMATION_SPEED = 12.0F;
   private static final float BASE_SEVERITY = 0.45F;
   private static final float MISSING_HEALTH_SEVERITY_SCALE = 0.55F;
   private static final float MIN_SEVERITY = 0.45F;
   private static final float MIN_FOG_END = 6.0F;
   private static final float FOG_REDUCTION_SCALE = 0.75F;
   private static final float FOG_START_RATIO = 0.04F;
   private static final int OPAQUE_ALPHA = -16777216;
   private static final float MIN_VISIBLE_ANIMATION = 0.01F;
   private static final float PULSE_BASE = 0.82F;
   private static final float PULSE_AMPLITUDE = 0.18F;
   private static final float PULSE_PERIOD_MILLIS = 280.0F;
   private static final String WARNING_MEASURE_TEXT = new String("У вас малое количество здоровья");
   private static final float HORIZONTAL_PADDING = 18.0F;
   private static final float VERTICAL_PADDING = 11.0F;
   private static final float WARNING_Y_RATIO = 0.18F;
   private static final String WARNING_CENTER_TEXT = new String("У вас малое количество здоровья");
   private static final float BACKGROUND_ALPHA = 200.0F;
   private static final String WARNING_DRAW_TEXT = new String("У вас малое количество здоровья");
   private static final float TEXT_ALPHA = 255.0F;

   private void onHudRender(HudRenderEvent event) {
      this.warningAnimation.update(this.isHealthLow() ? 1.0F : 0.0F);
      float animation = this.warningAnimation.getValue();
      if (!(animation <= 0.01F)) {
         float pulse = 0.82F + 0.18F * Mth.sin((double)((float)System.currentTimeMillis() / 280.0F));
         float textOpacity = animation * pulse;
         float screenWidth = (float)MC.getWindow().getScreenWidth();
         float screenHeight = (float)MC.getWindow().getScreenHeight();
         int fontSize = 16;
         float textWidth = SdfFonts.medium().getRenderer().getWidth(WARNING_MEASURE_TEXT, (float)fontSize, 0.0F);
         float capHeight = GuiRenderContext.getCapHeight(SdfFonts.medium(), (float)fontSize);
         float horizontalPadding = 18.0F;
         float verticalPadding = 11.0F;
         float cardWidth = textWidth + horizontalPadding * 2.0F;
         float cardHeight = capHeight + verticalPadding * 2.0F;
         float cardX = (screenWidth - cardWidth) / 2.0F;
         float cardY = screenHeight * 0.18F;
         float textX = cardX + horizontalPadding;
         float textY = GuiRenderContext.getTextCenteredY(SdfFonts.medium(), WARNING_CENTER_TEXT, cardY + cardHeight / 2.0F, (float)fontSize);
         GuiRenderContext.setMatrix(new Matrix4f());
         GuiDrawing.beginBatch(SdfFonts.medium());

         try {
            GuiDrawing.drawRoundedRect(
               cardX, cardY, cardWidth, cardHeight, cardHeight / 2.0F, ColorUtils.packArgb(12, 4, 4, (double)((int)(200.0F * animation)))
            );
            GuiDrawing.drawText(
               SdfFonts.medium(), WARNING_DRAW_TEXT, textX, textY, fontSize, ColorUtils.packArgb(255, 92, 92, (double)((int)(255.0F * textOpacity)))
            );
         } finally {
            GuiDrawing.endBatch(SdfFonts.medium());
         }
      }
   }

   public static int getHealthTintRgb() {
      float severity = getSeverity();
      int red = Mth.lerpInt(severity, 110, 210);
      int green = Mth.lerpInt(severity, 16, 4);
      int blue = Mth.lerpInt(severity, 16, 4);
      return red << 16 | green << 8 | blue;
   }

   public HpHelperModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.healthSetting = new SliderSetting(HEALTH_LABEL, 6.0F, 1.0F, 20.0F).withStep(1.0F);
      this.warningAnimation = new TimedAnimation(0.0F, 12.0F, DoubleEasings.CUBIC_OUT);
      this.tickListener = this::onPlayerTick;
      this.fogListener = this::onFogRender;
      this.hudListener = this::onHudRender;
      instance = this;
      this.addSettings(new Setting[]{this.healthSetting});
   }

   private void onFogRender(FogRenderEvent event) {
      if (this.isHealthLow()) {
         float severity = getSeverity();
         float fogEnd = Math.max(6.0F, event.getOriginalEnd() * (1.0F - severity * 0.75F));
         event.setDistances(fogEnd * 0.04F, fogEnd);
         int red = Mth.lerpInt(severity, 130, 210);
         int green = Mth.lerpInt(severity, 8, 4);
         int blue = Mth.lerpInt(severity, 8, 4);
         event.setColor(0xFF000000 | red << 16 | green << 8 | blue);
      }
   }

   private boolean isHealthLow() {
      if (MC.player != null && MC.level != null) {
         return !MC.player.isCreative() && !MC.player.isSpectator() ? MC.player.getHealth() <= this.healthSetting.getValue() : false;
      } else {
         return false;
      }
   }

   @Override
   public void onDisable() {
      this.warningAnimation.reset(0.0F);
   }

   public static float getSeverity() {
      if (isWarningActive() && MC.player != null) {
         float threshold = instance.healthSetting.getValue();
         float health = MC.player.getHealth();
         float missingHealthRatio = 1.0F - Mth.clamp(health / Math.max(1.0F, threshold), 0.0F, 1.0F);
         return Mth.clamp(0.45F + missingHealthRatio * 0.55F, 0.45F, 1.0F);
      } else {
         return 0.0F;
      }
   }

   private void onPlayerTick(PlayerTickEvent event) {
      this.warningAnimation.update(this.isHealthLow() ? 1.0F : 0.0F);
   }

   public static boolean isWarningActive() {
      return instance != null && instance.isEnabled() && instance.isHealthLow();
   }
}
