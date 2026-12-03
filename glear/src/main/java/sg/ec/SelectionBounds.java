package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.Consumer;

public record SelectionBounds(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
   public SelectionBounds(double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
      if (coordinate(minX)
         && coordinate(minY)
         && coordinate(minZ)
         && coordinate(maxX)
         && coordinate(maxY)
         && coordinate(maxZ)
         && !(minX > maxX)
         && !(minY > maxY)
         && !(minZ > maxZ)) {
         this.minX = minX;
         this.minY = minY;
         this.minZ = minZ;
         this.maxX = maxX;
         this.maxY = maxY;
         this.maxZ = maxZ;
      } else {
         throw new IllegalArgumentException("Координаты выделения выходят за допустимый диапазон.");
      }
   }

   public static SelectionBounds read(String[] coordinates) {
      if (coordinates != null && coordinates.length >= 6) {
         return new SelectionBounds(
            Double.parseDouble(coordinates[0]),
            Double.parseDouble(coordinates[1]),
            Double.parseDouble(coordinates[2]),
            Double.parseDouble(coordinates[3]),
            Double.parseDouble(coordinates[4]),
            Double.parseDouble(coordinates[5])
         );
      } else {
         throw new IllegalArgumentException("Нет координат выделения.");
      }
   }

   public void sendX(Consumer<String> sendCommand) {
      sendCommand.accept(this.xPositionCommand(1));
      sendCommand.accept(this.xPositionCommand(2));
   }

   private String coordinates(boolean maximumCorner, String separator) {
      return (int)(maximumCorner ? this.maxX : this.minX)
         + separator
         + (int)(maximumCorner ? this.maxY : this.minY)
         + separator
         + (int)(maximumCorner ? this.maxZ : this.minZ);
   }

   private static boolean coordinate(double coordinate) {
      return Double.isFinite(coordinate) && coordinate >= -2.1474836E9F && coordinate <= 2.147483647E9;
   }

   public String partyPositionCommand(int corner) {
      if (corner != 1 && corner != 2) {
         throw new IllegalArgumentException("Неверный угол выделения.");
      } else {
         return "//pos" + corner + " " + this.coordinates(corner == 1, ",");
      }
   }

   public String xPositionCommand(int corner) {
      if (corner != 1 && corner != 2) {
         throw new IllegalArgumentException("Неверный угол выделения.");
      } else {
         return "//pos" + corner + " " + (int)(corner == 1 ? this.maxX : this.minX);
      }
   }

   public void send(Consumer<String> sendCommand) {
      sendCommand.accept(this.positionCommand(1, false));
      sendCommand.accept(this.positionCommand(2, false));
   }

   public String serialize() {
      return this.minX + ":" + this.minY + ":" + this.minZ + ":" + this.maxX + ":" + this.maxY + ":" + this.maxZ;
   }

   public static SelectionBounds centered(double centerX, double centerY, double centerZ, double horizontalRadius, double verticalRadius) {
      if (Double.isFinite(horizontalRadius) && Double.isFinite(verticalRadius) && !(horizontalRadius < 0.0) && !(verticalRadius < 0.0)) {
         return new SelectionBounds(
            centerX - horizontalRadius,
            centerY - verticalRadius,
            centerZ - horizontalRadius,
            centerX + horizontalRadius,
            centerY + verticalRadius,
            centerZ + horizontalRadius
         );
      } else {
         throw new IllegalArgumentException("Радиус должен быть положительным числом.");
      }
   }

   public String positionCommand(int corner, boolean shortSyntax) {
      if (corner != 1 && corner != 2) {
         throw new IllegalArgumentException("Неверный угол выделения.");
      } else {
         return (shortSyntax ? "//" : "//pos") + corner + " " + this.coordinates(corner == 2, shortSyntax ? "," : " ");
      }
   }
}
