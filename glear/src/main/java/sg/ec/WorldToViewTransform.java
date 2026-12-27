package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Camera;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public final class WorldToViewTransform {
   public static Vector4f transform(Vec3 position, Vec3 origin, Matrix4f matrix) {
      return new Vector4f((float)(position.x - origin.x), (float)(position.y - origin.y), (float)(position.z - origin.z), 1.0F).mul(matrix);
   }

   private WorldToViewTransform() {
   }

   public static Matrix4f getViewRotation(Camera camera) {
      return camera.getViewRotationMatrix(new Matrix4f());
   }
}
