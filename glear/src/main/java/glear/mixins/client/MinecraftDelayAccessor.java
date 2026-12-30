package glear.mixins.client;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Exposes the action cooldown counters that {@code NoDelay} shortens. */
@Mixin(Minecraft.class)
public interface MinecraftDelayAccessor {

    /** Right-click (use / place) cooldown, in ticks. */
    @Accessor("rightClickDelay")
    int glear$getRightClickDelay();

    @Accessor("rightClickDelay")
    void glear$setRightClickDelay(int ticks);

    /** Left-click (attack / miss) cooldown, in ticks. */
    @Accessor("missTime")
    int glear$getMissTime();

    @Accessor("missTime")
    void glear$setMissTime(int ticks);
}
