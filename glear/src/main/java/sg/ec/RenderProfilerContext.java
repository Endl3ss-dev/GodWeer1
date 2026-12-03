package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.util.profiling.ProfilerFiller;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class RenderProfilerContext {
   private static Thread ownerThread;
   private static ProfilerFiller profiler;

   public static void supply(CallbackInfoReturnable<ProfilerFiller> callback) {
      if (Thread.currentThread() == ownerThread) {
         ProfilerFiller current = profiler;
         if (current != null) {
            callback.setReturnValue(current);
         }
      }
   }

   public static void capture(ProfilerFiller capturedProfiler) {
      if (RenderSystem.isOnRenderThread()) {
         profiler = capturedProfiler;
         ownerThread = Thread.currentThread();
      }
   }

   private RenderProfilerContext() {
   }

   public static void clear() {
      if (Thread.currentThread() == ownerThread) {
         profiler = null;
      }
   }
}
