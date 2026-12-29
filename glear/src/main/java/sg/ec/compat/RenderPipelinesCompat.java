package sg.ec.compat;

/**
 * Порт 1.21.4: в 1.21.4 RenderPipelines отсутствует.
 * Держит сниппеты для RenderPipelinesAccessor (миксин-аксессор).
 */
public final class RenderPipelinesCompat {
   public static final RenderPipeline.Snippet DEBUG_FILLED_SNIPPET = RenderPipeline.builder().buildSnippet();
   public static final RenderPipeline.Snippet OUTLINE_SNIPPET = RenderPipeline.builder().withBlend(BlendFunction.TRANSLUCENT).buildSnippet();

   private RenderPipelinesCompat() {
   }

   public static RenderPipeline register(RenderPipeline pipeline) {
      return pipeline;
   }
}
