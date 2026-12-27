package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.Pose;

public class PlayerPoseEvent implements Event {
   private Pose pose;

   public PlayerPoseEvent(Pose pose) {
      this.pose = pose;
   }

   public void setPose(Pose pose) {
      this.pose = pose;
   }

   public Pose getPose() {
      return this.pose;
   }
}
