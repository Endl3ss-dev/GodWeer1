package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class EatBobbingEvent extends CancellableEvent implements Event {
   public float amplitude;

   public void setAmplitude(float amplitude) {
      this.amplitude = amplitude;
   }

   public EatBobbingEvent(float amplitude) {
      this.amplitude = amplitude;
   }

   public float getAmplitude() {
      return this.amplitude;
   }
}
