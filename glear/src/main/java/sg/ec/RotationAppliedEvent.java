package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import org.joml.Vector2f;

public class RotationAppliedEvent implements Event {
   private final Vector2f rotation;

   public RotationAppliedEvent(Vector2f rotation) {
      this.rotation = rotation;
   }

   public Vector2f getRotation() {
      return this.rotation;
   }
}
