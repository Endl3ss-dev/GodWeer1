package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class MeshGeometry {
   public MeshFace[] faces = new MeshFace[6];
   public MeshVector3 dimensions;
   public MeshVector3 а;
   public MeshVector3 с;
   public float ЗI;
   public boolean ЕК;

   public MeshGeometry(float width, float height, float depth) {
      this.dimensions = new MeshVector3(width, height, depth);
      this.а = new MeshVector3(0.0F, 0.0F, 0.0F);
      this.с = new MeshVector3(0.0F, 0.0F, 0.0F);
      this.ЗI = 0.0F;
      this.ЕК = false;
   }
}
