package sg.ec.compat;

import java.util.Optional;

/**
 * Порт 1.21.4: в 1.21.4 компонента KINETIC_WEAPON нет (появилась в 26.x).
 * Рекорд повторяет форму 26.x.
 */
public record KineticWeapon(int delayTicks, Optional<Condition> dismountConditions, Optional<Condition> knockbackConditions, Optional<Condition> damageConditions) {
   public int computeDamageUseDuration() {
      return 20;
   }

   public interface Condition {
      int maxDurationTicks();

      boolean test(int usedTicks, double velocityToward, double relativeSpeed, double scale);
   }
}
