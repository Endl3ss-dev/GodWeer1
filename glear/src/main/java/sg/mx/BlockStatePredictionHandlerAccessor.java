package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({BlockStatePredictionHandler.class})
public interface BlockStatePredictionHandlerAccessor {
   @Accessor("serverVerifiedStates")
   Long2ObjectOpenHashMap<?> dimasik$getPendingBlockStates();
}
