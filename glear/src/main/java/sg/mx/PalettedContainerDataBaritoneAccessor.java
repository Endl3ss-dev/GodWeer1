package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import baritone.utils.accessor.IPalettedContainer;
import net.minecraft.util.BitStorage;
import net.minecraft.world.level.chunk.Palette;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(
   targets = {"net/minecraft/world/level/chunk/PalettedContainer$Data"}
)
public abstract class PalettedContainerDataBaritoneAccessor<T> implements IPalettedContainer.IData<T> {
   @Accessor
   @Override
   public abstract Palette<T> getPalette();

   @Accessor
   @Override
   public abstract BitStorage getStorage();
}
