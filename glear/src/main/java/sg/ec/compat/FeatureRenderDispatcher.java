package sg.ec.compat;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 FeatureRenderDispatcher.
 * renderAllFeatures сбрасывает SubmitNodeStorage (см. SubmitNodeStorage.flushInternal).
 */
public class FeatureRenderDispatcher {
   public static class PreparedFrame {
   }

   public static void renderAllFeatures(SubmitNodeStorage storage) {
      if (storage != null) {
         storage.flushInternal();
      }
   }
}
