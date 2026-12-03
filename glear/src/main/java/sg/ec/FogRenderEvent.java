package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Camera;

public class FogRenderEvent extends CancellableEvent implements Event {
   private final Camera camera;
   private final float originalEnd;
   private float start;
   private float end;
   private int color;
   private boolean distanceOverride;
   private boolean colorOverride;

   public int getColor() {
      return this.color;
   }

   public void setColor(int color) {
      this.color = color;
      this.colorOverride = true;
      this.setCancelled(true);
   }

   public boolean hasColorOverride() {
      return this.colorOverride;
   }

   public FogRenderEvent(Camera camera, float var2) {
      this.camera = camera;
      this.originalEnd = var2;
      this.end = var2;
   }

   public Camera getCamera() {
      return this.camera;
   }

   public float getOriginalEnd() {
      return this.originalEnd;
   }

   public void setDistances(float start, float end) {
      this.start = start;
      this.end = end;
      this.distanceOverride = true;
      this.setCancelled(true);
   }

   public float getEnd() {
      return this.end;
   }

   public float getStart() {
      return this.start;
   }

   public boolean hasDistanceOverride() {
      return this.distanceOverride;
   }
}
