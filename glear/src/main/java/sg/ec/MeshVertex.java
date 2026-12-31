package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class MeshVertex {
   public MeshVector3 position;
   public float u;
   public float v;
   public MeshVector3 normal;

   public MeshVertex(float x, float y, float z, float u, float v) {
      this.position = new MeshVector3(x, y, z);
      this.u = u;
      this.v = v;
   }

   public MeshVertex(MeshVector3 position, float u, float v) {
      this.position = position;
      this.u = u;
      this.v = v;
   }
}
