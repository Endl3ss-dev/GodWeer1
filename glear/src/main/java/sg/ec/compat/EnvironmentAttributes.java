package sg.ec.compat;

/**
 * Порт 1.21.4: в 1.21.4 системы EnvironmentAttributes нет.
 * Константы сохранены для совместимости импортов (attributeProbe-вызовы заменены дефолтами по местам).
 */
public final class EnvironmentAttributes {
   public static final Object FOG_COLOR = new Object();
   public static final Object SKY_LIGHT_FACTOR = new Object();
   public static final Object SUN_ANGLE = new Object();
   public static final Object CLOUD_COLOR = new Object();
   public static final Object CLOUD_HEIGHT = new Object();

   private EnvironmentAttributes() {
   }
}
