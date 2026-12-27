package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import sg.ec.MixinModConditions;
import sg.ec.SodiumChunkOffsets;

@MixinModConditions({"sodium"})
@Pseudo
@Mixin(
   targets = {"net.caffeinemc.mods.sodium.client.render.chunk.region.RenderRegion"},
   remap = false
)
public class SodiumRenderRegionAnimationMixin implements SodiumChunkOffsets.RegionAccess {
   @Unique
   private final SodiumChunkOffsets.SectionAccess[] dimasik$animatedSections = new SodiumChunkOffsets.SectionAccess[256];

   @Override
   public SodiumChunkOffsets.SectionAccess[] dimasik$sections() {
      return this.dimasik$animatedSections;
   }
}
