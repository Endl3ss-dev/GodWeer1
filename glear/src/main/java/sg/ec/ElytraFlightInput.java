package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.phys.Vec3;

public record ElytraFlightInput(
   Vec3 start,
   Vec3 look,
   Vec3 lastLook,
   float pitch,
   double gravity,
   boolean slowFalling,
   int rockets,
   double residualCap,
   double horizontalExtra,
   double verticalExtra,
   double movementThreshold,
   boolean legacyTrig,
   boolean legacySlowGravity,
   boolean modernClamp,
   boolean hardEntity
) {
}
