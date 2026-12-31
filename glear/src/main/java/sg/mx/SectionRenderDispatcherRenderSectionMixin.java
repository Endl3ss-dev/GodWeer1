package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.renderer.chunk.SectionRenderDispatcher.RenderSection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.render.BetterMinecraftModule;
import sg.ec.DimasikClient;
import sg.ec.MixinModConditions;

@MixinModConditions({"!sodium"})
@Mixin({RenderSection.class})
public class SectionRenderDispatcherRenderSectionMixin {
   @Inject(
      method = {"setSectionNode"},
      at = {@At("TAIL")}
   )
   private void movedSection(long var1, CallbackInfo var3) {
      DimasikClient var4 = DimasikClient.getInstance();
      if (var4 != null && var4.getManagers() != null && var4.getManagers().getModules() != null) {
         BetterMinecraftModule var5 = var4.getManagers().getModules().getBetterMinecraft();
         if (var5.isEnabled() && var5.chunkAnimationSetting.getValue()) {
            var5.field_417__aRPclqLaEPv3NXl9_4ido7n.method_32((RenderSection)(Object)this);
         }
      }
   }
}
