package sg.ec.compat;

/**
 * Порт 1.21.4: в 1.21.4 класса HappyGhast нет (появился позже).
 * Заглушка расширяет Chicken только ради instanceof-проверок в ElytraFlightController.
 */
public class HappyGhast extends net.minecraft.world.entity.animal.Chicken {
   public HappyGhast(net.minecraft.world.entity.EntityType<? extends HappyGhast> type, net.minecraft.world.level.Level level) {
      super(type, level);
   }
}
