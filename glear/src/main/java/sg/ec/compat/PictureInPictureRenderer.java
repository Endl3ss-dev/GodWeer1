package sg.ec.compat;

/**
 * Порт 1.21.4: в 1.21.4 PictureInPictureRenderer отсутствует (превью идут через свои рендереры).
 * Конкретный класс с no-op методами, которые дёргает CachedPreviewRenderer (super.prepare/close).
 */
public class PictureInPictureRenderer<T extends PictureInPictureRenderState> {
   public void prepare(T state, GuiRenderState guiState, FeatureRenderDispatcher features, int flags) {
   }

   public void renderToTexture(T state, GuiRenderState guiState) {
   }

   public void close() {
   }
}
