package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({MultiPlayerGameMode.class})
public interface MultiPlayerGameModeAccessor {
   @Invoker("ensureHasSentCarriedItem")
   void syncSelectedSlot$drug();

   @Accessor("destroyProgress")
   float getCurrentBreakingProgress();

   @Accessor("destroyBlockPos")
   BlockPos getDestroyBlockPos();

   @Accessor("destroyProgress")
   void setCurrentBreakingProgress(float var1);

   @Accessor("destroyDelay")
   int getBlockBreakingCooldown();

   @Accessor("destroyDelay")
   void setBlockBreakingCooldown(int var1);
}
