package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(
   targets = {"net.minecraft.world.item.ItemCooldowns$CooldownInstance"}
)
public interface ItemCooldownInstanceAccessor {
   @Accessor("startTime")
   int getStartTick();

   @Accessor("endTime")
   int getEndTick();
}
