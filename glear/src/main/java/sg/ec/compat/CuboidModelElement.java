package sg.ec.compat;

import java.util.Map;
import net.minecraft.core.Direction;
import org.joml.Vector3fc;

/** Порт 1.21.4: в 1.21.4 CuboidModelElement отсутствует (кубоиды живут в UnbakedModel). */
public record CuboidModelElement(Vector3fc from, Vector3fc to, Map<Direction, Object> faces, Object rotation, boolean shade, float lightEmission) {
}
