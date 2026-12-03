package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.RenderProfilerContext;

@Mixin({Profiler.class})
public abstract class ProfilerMixin {
   @Shadow
   @Final
   private static ThreadLocal<ProfilerFiller> ACTIVE;

   @Inject(
      method = {"get"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void fastGet(CallbackInfoReturnable<ProfilerFiller> var0) {
      RenderProfilerContext.supply(var0);
   }

   @Inject(
      method = {"startUsing"},
      at = {@At("TAIL")}
   )
   private static void cacheOnStart(ProfilerFiller var0, CallbackInfo var1) {
      RenderProfilerContext.capture(ACTIVE.get());
   }

   @Inject(
      method = {"stopUsing"},
      at = {@At("TAIL")}
   )
   private static void clearOnStop(CallbackInfo var0) {
      RenderProfilerContext.clear();
   }
}
