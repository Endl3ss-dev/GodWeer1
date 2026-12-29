package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.RenderPipeline;
import sg.ec.compat.RenderPipeline$Snippet;
import sg.ec.compat.RenderPipelinesCompat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({RenderPipelinesCompat.class})
public interface RenderPipelinesAccessor {
   @Accessor("DEBUG_FILLED_SNIPPET")
   static Snippet getPositionColorSnippet() {
      throw new AssertionError();
   }

   @Accessor("OUTLINE_SNIPPET")
   static Snippet getOutlineSnippet() {
      throw new AssertionError();
   }

   @Invoker("register")
   static RenderPipeline register(RenderPipeline var0) {
      throw new AssertionError();
   }
}
