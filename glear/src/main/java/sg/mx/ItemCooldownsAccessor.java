package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({ItemCooldowns.class})
public interface ItemCooldownsAccessor {
   @Accessor("cooldowns")
   Map<ResourceLocation, Object> getCooldownEntries();

   @Accessor("tickCount")
   int getCooldownTick();

   @Invoker("getCooldownGroup")
   ResourceLocation invokeGetCooldownGroup(ItemStack var1);
}
