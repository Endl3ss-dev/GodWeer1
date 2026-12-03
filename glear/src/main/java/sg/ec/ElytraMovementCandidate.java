package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.phys.Vec3;

public record ElytraMovementCandidate(Vec3 velocity, Vec3 movement, Vec3 centre, Vec3 min, Vec3 max, boolean aligned) {
}
