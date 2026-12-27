package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class AspectRatioEvent implements Event {
   private float aspectRatio;

   public void setAspectRatio(float aspectRatio) {
      this.aspectRatio = aspectRatio;
   }

   public AspectRatioEvent(float aspectRatio) {
      this.aspectRatio = aspectRatio;
   }

   public float getAspectRatio() {
      return this.aspectRatio;
   }
}
