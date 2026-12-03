package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import net.minecraft.client.resources.model.cuboid.CuboidModelElement;
import net.minecraft.core.Direction;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public final class ItemModelFaceOffsets {
   private static final float 必Ц = 0.001F;
   private static final float 必4 = 0.0F;
   private static final float field_35_420 = 0.001F;
   private static final float field_35_437 = 1.0E-4F;
   private static final float field_35_440 = 0.001F;
   private static final float field_35_413 = 0.001F;
   private static final float field_35_442 = 1.0E-4F;
   private static final float field_35_410 = 0.001F;
   private static final float field_35_433 = 0.001F;
   private static final float field_35_416 = 1.0E-4F;
   private static final float field_35_42d = 0.001F;
   private static final float field_35_419 = 0.001F;
   private static final float field_35_424 = 1.0E-4F;
   private static final float field_35_42e = 0.001F;
   private static final float field_35_44a = 1.0E-4F;
   private static final float field_35_41b = 0.001F;
   private static final float field_35_4f = 0.001F;
   private static final float field_35_422 = 1.0E-4F;
   private static final float field_35_427 = 0.001F;
   private static final float field_35_432 = 0.001F;
   private static final float field_35_436 = 1.0E-4F;
   private static final float field_35_449 = 0.001F;
   private static final float field_35_37 = 0.001F;
   private static final float field_35_6c = 1.0E-4F;
   private static final float field_35_43e = 0.001F;
   private static final float field_35_42a = 0.001F;

   private ItemModelFaceOffsets() {
   }

   public static void adjustElements(List<CuboidModelElement> elements) {
      ListIterator iterator = elements.listIterator();

      while (iterator.hasNext()) {
         CuboidModelElement element = (CuboidModelElement)iterator.next();
         Set faces = element.faces().keySet();
         if (faces.size() == 1) {
            Direction face = (Direction)faces.iterator().next();
            if (face == Direction.DOWN || face == Direction.UP || face == Direction.NORTH || face == Direction.SOUTH) {
               Vector3fc from = element.from();
               Vector3fc to = element.to();
               Vector3f adjustedFrom = new Vector3f(from);
               Vector3f adjustedTo = new Vector3f(to);
               offsetFace(adjustedFrom, adjustedTo, face);
               iterator.set(new CuboidModelElement(adjustedFrom, adjustedTo, element.faces(), element.rotation(), element.shade(), element.lightEmission()));
            }
         }
      }
   }

   public static void offsetFace(Vector3f from, Vector3f to, Direction face) {
      switch (face) {
         case DOWN:
            from.set(from.x() - 0.001F, from.y() - 1.0E-4F, from.z() - 0.001F);
            to.set(to.x() + 0.001F, to.y() - 1.0E-4F, to.z() + 0.001F);
            break;
         case UP:
            from.set(from.x() - 0.001F, from.y() + 1.0E-4F, from.z() - 0.001F);
            to.set(to.x() + 0.001F, to.y() + 1.0E-4F, to.z() + 0.001F);
            break;
         case NORTH:
            from.set(from.x() - 1.0E-4F, from.y() + 0.001F, from.z() - 0.001F);
            to.set(to.x() - 1.0E-4F, to.y() - 0.001F, to.z() + 0.001F);
            break;
         case SOUTH:
            from.set(from.x() + 1.0E-4F, from.y() + 0.001F, from.z() - 0.001F);
            to.set(to.x() + 1.0E-4F, to.y() - 0.001F, to.z() + 0.001F);
      }
   }
}
