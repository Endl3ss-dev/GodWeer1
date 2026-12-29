package sg.ec.compat;

/**
 * Порт 1.21.4: в 1.21.4 компонента ATTACK_RANGE нет (появилась в 1.21.6+).
 * Рекорд повторяет форму 26.x; effective*Range игнорируют сущность (нет модификаторов атрибутов).
 */
public record AttackRange(float minReach, float maxReach, float hitboxMargin, float mobReach) {
   public float effectiveMinRange(net.minecraft.world.entity.LivingEntity entity) {
      return this.minReach;
   }

   public float effectiveMaxRange(net.minecraft.world.entity.LivingEntity entity) {
      return this.maxReach;
   }

   public static AttackRange defaultFor(net.minecraft.world.entity.LivingEntity entity) {
      return new AttackRange(0.0F, 3.0F, 0.0F, 3.0F);
   }
}
