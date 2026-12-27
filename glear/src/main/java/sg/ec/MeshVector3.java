package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class MeshVector3 {
   public static final MeshVector3 ZERO = new MeshVector3(0.0F, 0.0F, 0.0F);
   public float x;
   public float y;
   public float z;

   public void setY(float y) {
      this.y = y;
   }

   public void setX(float x) {
      this.x = x;
   }

   public float getY() {
      return this.y;
   }

   public float getZ() {
      return this.z;
   }

   public MeshVector3(float x, float y, float z) {
      this.x = x;
      this.y = y;
      this.z = z;
   }

   public void set(float x, float y, float z) {
      this.x = x;
      this.y = y;
      this.z = z;
   }

   public MeshVector3 cross(MeshVector3 other) {
      return new MeshVector3(this.y * other.z - this.z * other.y, this.z * other.x - this.x * other.z, this.x * other.y - this.y * other.x);
   }

   public float getX() {
      return this.x;
   }

   public void setZ(float z) {
      this.z = z;
   }

   @Override
   public String toString() {
      return this.x + "," + this.y + "," + this.z;
   }
}
