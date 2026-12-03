package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.util.ArrayList;

public final class FramePosePool {
   public static final FramePosePool INSTANCE = new FramePosePool();
   private final ArrayList<Pose> poses = new ArrayList<>(256);
   private int cursor;

   public void reset() {
      this.cursor = 0;
   }

   public Pose copy(Pose source) {
      Pose pose;
      if (this.cursor < this.poses.size()) {
         pose = this.poses.get(this.cursor);
      } else {
         pose = new Pose();
         this.poses.add(pose);
      }

      this.cursor++;
      pose.set(source);
      return pose;
   }

   private FramePosePool() {
   }
}
