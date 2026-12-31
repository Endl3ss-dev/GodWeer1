package baritone.utils.accessor;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;

public interface IRenderPipelines {
   Snippet getMatricesFogSnippet();

   RenderPipeline baritone$registerPipeline(RenderPipeline var1);

   Snippet getLinesSnippet();
}
