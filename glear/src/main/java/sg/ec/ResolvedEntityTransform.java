package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.phys.Vec3;

public interface ResolvedEntityTransform {
   float getResolvedYaw();

   Vec3 getResolvedPos();

   void setResolvedYaw(float var1);

   Vec3 getResolvedForward();

   void setResolvedPos(Vec3 var1);

   void setResolvedPitch(float var1);

   float getResolvedPitch();
}
