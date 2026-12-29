package sg.ec.compat;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.pipeline.BlendFunction.
 */
public final class BlendFunction {
   public static final BlendFunction TRANSLUCENT = new BlendFunction(
       BlendFactor.SRC_ALPHA, BlendFactor.ONE_MINUS_SRC_ALPHA, BlendFactor.ONE, BlendFactor.ONE_MINUS_SRC_ALPHA);
   public static final BlendFunction TRANSLUCENT_PREMULTIPLIED_ALPHA = new BlendFunction(
       BlendFactor.ONE, BlendFactor.ONE_MINUS_SRC_ALPHA, BlendFactor.ONE, BlendFactor.ONE_MINUS_SRC_ALPHA);
   public static final BlendFunction ADDITIVE = new BlendFunction(
       BlendFactor.SRC_ALPHA, BlendFactor.ONE, BlendFactor.ONE, BlendFactor.ONE);
   public static final BlendFunction LIGHTNING = new BlendFunction(
       BlendFactor.SRC_ALPHA, BlendFactor.ONE_MINUS_SRC_ALPHA, BlendFactor.ONE, BlendFactor.ONE);
   public static final BlendFunction OVERLAY = new BlendFunction(
       BlendFactor.ONE_MINUS_DST_COLOR, BlendFactor.ONE, BlendFactor.SRC_ALPHA, BlendFactor.ONE_MINUS_SRC_ALPHA);

   private final BlendFactor srcRgb;
   private final BlendFactor dstRgb;
   private final BlendFactor srcAlpha;
   private final BlendFactor dstAlpha;

   public BlendFunction(BlendFactor srcRgb, BlendFactor dstRgb) {
      this.srcRgb = srcRgb;
      this.dstRgb = dstRgb;
      this.srcAlpha = srcRgb;
      this.dstAlpha = dstRgb;
   }

   public BlendFunction(BlendFactor srcRgb, BlendFactor dstRgb, BlendFactor srcAlpha, BlendFactor dstAlpha) {
      this.srcRgb = srcRgb;
      this.dstRgb = dstRgb;
      this.srcAlpha = srcAlpha;
      this.dstAlpha = dstAlpha;
   }

   public BlendFactor srcRgb() {
      return this.srcRgb;
   }

   public BlendFactor dstRgb() {
      return this.dstRgb;
   }

   public BlendFactor srcAlpha() {
      return this.srcAlpha;
   }

   public BlendFactor dstAlpha() {
      return this.dstAlpha;
   }

   public boolean separate() {
      return this.srcRgb != this.srcAlpha || this.dstRgb != this.dstAlpha;
   }
}
