package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.item.Item;
import net.minecraft.world.phys.Vec3;

public record TimedWorldItemMarker(Item item, Vec3 position, String world, int anarchy, long expiresAt) {
}
