package baritone.utils.accessor;

import sg.ec.compat.RenderPipeline;
import sg.ec.compat.RenderPipeline$Snippet;

public interface IRenderPipelines {
   Snippet getMatricesFogSnippet();

   RenderPipeline baritone$registerPipeline(RenderPipeline var1);

   Snippet getLinesSnippet();
}
