package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.util.Mth;
import org.joml.Matrix3x2fc;

public final class ScreenRectangleTransform {
   private ScreenRectangleTransform() {
   }

   public static ScreenRectangle transform(ScreenRectangle rectangle, Matrix3x2fc matrix) {
      float m00 = matrix.m00();
      float m01 = matrix.m01();
      float m10 = matrix.m10();
      float m11 = matrix.m11();
      float m20 = matrix.m20();
      float m21 = matrix.m21();
      int left = rectangle.left();
      int top = rectangle.top();
      int right = rectangle.right();
      int bottom = rectangle.bottom();
      float topLeftX = m00 * (float)left + m10 * (float)top + m20;
      float topLeftY = m01 * (float)left + m11 * (float)top + m21;
      float topRightX = m00 * (float)right + m10 * (float)top + m20;
      float topRightY = m01 * (float)right + m11 * (float)top + m21;
      float bottomLeftX = m00 * (float)left + m10 * (float)bottom + m20;
      float bottomLeftY = m01 * (float)left + m11 * (float)bottom + m21;
      float bottomRightX = m00 * (float)right + m10 * (float)bottom + m20;
      float bottomRightY = m01 * (float)right + m11 * (float)bottom + m21;
      float minX = Math.min(Math.min(topLeftX, bottomLeftX), Math.min(topRightX, bottomRightX));
      float maxX = Math.max(Math.max(topLeftX, bottomLeftX), Math.max(topRightX, bottomRightX));
      float minY = Math.min(Math.min(topLeftY, bottomLeftY), Math.min(topRightY, bottomRightY));
      float maxY = Math.max(Math.max(topLeftY, bottomLeftY), Math.max(topRightY, bottomRightY));
      return new ScreenRectangle(Mth.floor(minX), Mth.floor(minY), Mth.ceil(maxX - minX), Mth.ceil(maxY - minY));
   }
}
