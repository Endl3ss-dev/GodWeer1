package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.render.BetterMinecraftModule;
import sg.ec.MixinModConditions;
import sg.ec.SodiumChunkOffsets;

@MixinModConditions({"sodium"})
@Pseudo
@Mixin(
   targets = {"net.caffeinemc.mods.sodium.client.render.chunk.RenderSection"},
   remap = false
)
public abstract class SodiumRenderSectionAnimationMixin implements SodiumChunkOffsets.SectionAccess {
   @Unique
   private BlockPos dimasik$blockOrigin;
   @Unique
   private SodiumChunkOffsets.RegionAccess dimasik$animationRegion;

   @Shadow
   public abstract int getSectionIndex();

   @Shadow
   public abstract boolean isBuilt();

   @Shadow
   public abstract boolean isDisposed();

   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void dimasik$trackSection(@Coerce Object region, int sectionX, int sectionY, int sectionZ, CallbackInfo callback) {
      this.dimasik$blockOrigin = new BlockPos(sectionX << 4, sectionY << 4, sectionZ << 4);
      this.dimasik$animationRegion = (SodiumChunkOffsets.RegionAccess)region;
      this.dimasik$animationRegion.dimasik$sections()[this.getSectionIndex()] = this;
      BetterMinecraftModule module = SodiumChunkOffsets.getModule();
      if (module != null && module.isEnabled() && module.chunkAnimationSetting.getValue()) {
         module.field_417__aRPclqLaEPv3NXl9_4ido7n.method_32(this, this.dimasik$blockOrigin);
      }
   }

   @Inject(
      method = {"delete"},
      at = {@At("TAIL")}
   )
   private void dimasik$forgetSection(CallbackInfo callback) {
      if (this.dimasik$animationRegion != null) {
         SodiumChunkOffsets.SectionAccess[] sections = this.dimasik$animationRegion.dimasik$sections();
         if (sections[this.getSectionIndex()] == this) {
            sections[this.getSectionIndex()] = null;
         }
      }
   }

   @Override
   public BlockPos dimasik$origin() {
      return this.dimasik$blockOrigin;
   }

   @Override
   public int dimasik$index() {
      return this.getSectionIndex();
   }

   @Override
   public boolean dimasik$hasMesh() {
      return this.isBuilt() && !this.isDisposed();
   }
}
