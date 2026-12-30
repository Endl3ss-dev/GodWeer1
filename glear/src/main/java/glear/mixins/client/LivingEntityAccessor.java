package glear.mixins.client;

import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Exposes the jump cooldown ({@code noJumpDelay}) used by {@code NoDelay}. */
@Mixin(LivingEntity.class)
public interface LivingEntityAccessor {

    @Accessor("noJumpDelay")
    int glear$getNoJumpDelay();

    @Accessor("noJumpDelay")
    void glear$setNoJumpDelay(int ticks);
}
