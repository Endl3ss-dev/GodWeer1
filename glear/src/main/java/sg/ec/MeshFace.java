package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class MeshFace {
   public MeshVertex[] vertices;
   public MeshVector3 normal;

   public MeshFace(MeshVertex[] vertices, MeshVector3 normal) {
      this.vertices = vertices;
      this.normal = normal;
   }

   public MeshFace(MeshVertex[] vertices, float normalX, float normalY, float normalZ) {
      this.vertices = vertices;
      this.normal = new MeshVector3(normalX, normalY, normalZ);
   }
}
