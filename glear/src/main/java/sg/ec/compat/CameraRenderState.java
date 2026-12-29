package sg.ec.compat;

import org.joml.Matrix4f;

/**
 * Порт 1.21.4: в 1.21.4 CameraRenderState отсутствует (камера — живой объект Camera).
 * Контейнер полей, используемых RainModule/GhostHitModule/миксинами.
 */
public class CameraRenderState {
   public double x;
   public double y;
   public double z;
   public float partialTick;
   public net.minecraft.world.phys.Vec3 pos = net.minecraft.world.phys.Vec3.ZERO;
   public final Matrix4f viewRotationMatrix = new Matrix4f();
   public final Matrix4f projectionMatrix = new Matrix4f();
}
