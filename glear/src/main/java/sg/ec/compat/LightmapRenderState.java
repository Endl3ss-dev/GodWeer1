package sg.ec.compat;

import org.joml.Vector3f;

/** Порт 1.21.4: в 1.21.4 LightmapRenderState отсутствует. */
public class LightmapRenderState {
   public boolean needsUpdate;
   public Vector3f ambientColor = new Vector3f(1.0F, 1.0F, 1.0F);
}
