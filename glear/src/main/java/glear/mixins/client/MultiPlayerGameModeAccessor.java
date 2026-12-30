package glear.mixins.client;

import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Exposes the block-breaking cooldown used by {@code NoDelay}. */
@Mixin(MultiPlayerGameMode.class)
public interface MultiPlayerGameModeAccessor {

    @Accessor("destroyDelay")
    int glear$getDestroyDelay();

    @Accessor("destroyDelay")
    void glear$setDestroyDelay(int ticks);
}
