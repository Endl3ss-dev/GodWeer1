package sg.ec.combat;

import sg.ec.BooleanSetting;
import sg.ec.Setting;
import sg.ec.SliderSetting;

/**
 * Retained 1.8 burst clock, ported from sk 26.2 Aura
 * (sk 26.2/src/main/java/net/skycore/client/module/combat/AuraBurst.java, itself ported from
 * MotherHack Aura). A burst is handed to the module once per game tick and the vanilla attack
 * cooldown is never consulted; Anti kick spaces bursts out in time.
 *
 * <p>Timing domain: skycore measures the Anti-kick window in wall-clock nanoseconds, but its
 * attack entry point also runs from the client tick, so the effective spacing there is the
 * ceiling of the delay in whole ticks. This port makes that explicit: the delay is quantised to
 * client ticks ({@link #baseDelayTicks()}, {@link #ticksFor}) and the clock counts ticks
 * ({@link #ready(int)} / {@link #recordBurst(int, int)}). Behaviourally identical to skycore,
 * without a sub-tick timer that the module could never observe.
 *
 * <p>Adaptation: the delay is passed into {@link #recordBurst(int, int)} instead of being read
 * from the setting here, so {@link AuraHumanClicks} can humanize it per burst. With Anti kick
 * off the delay is ignored, exactly as in skycore. Setting names are Russian; ranges and
 * defaults are the skycore ones verbatim.
 */
final class AuraBurst {
   /** MotherHack allows 500; higher values are kicked by most servers and stall the client. */
   static final int MAX_ATTACKS_PER_TICK = 50;
   /** A delay always waits at least one tick: the next burst cannot happen in the same tick. */
   private static final int MIN_DELAY_TICKS = 1;
   /** Client tick length; the clock the module can act on, independent of server lag. */
   private static final float MILLIS_PER_TICK = 50.0F;

   final SliderSetting attacksPerTick = new SliderSetting("Атак за тик", 5.0F, 1.0F, MAX_ATTACKS_PER_TICK).withStep(1.0F);
   final BooleanSetting antiKick = new BooleanSetting("Анти-кик", true);
   final SliderSetting antiKickDelay = new SliderSetting("Задержка анти-кика", 50.0F, 10.0F, 200.0F).withStep(10.0F);
   final Setting<?>[] settings = {attacksPerTick, antiKick, antiKickDelay};

   private int nextBurstTick = Integer.MIN_VALUE;

   /**
    * One burst per tick, and never before the (Anti-kick) tick window has elapsed. Compared with
    * {@code >=} rather than a subtraction on purpose: the "not scheduled yet" sentinel is
    * {@code Integer.MIN_VALUE} and {@code tick - Integer.MIN_VALUE} overflows into a negative
    * value, which would block the very first burst forever after a reset.
    */
   boolean ready(int tick) {
      return tick >= this.nextBurstTick;
   }

   int attacks() {
      return this.attacksPerTick.getValue().intValue();
   }

   /** Base inter-burst delay in ticks, before humanization; 0 while Anti kick is off. */
   int baseDelayTicks() {
      return this.antiKick.getValue() ? this.ticksFor(this.antiKickDelay.getValue()) : 0;
   }

   /**
    * Milliseconds to whole client ticks. The client tick is the clock this module can act on and
    * it stays at 50 ms regardless of server lag, while the server measures CPS in wall-clock
    * seconds — so the conversion deliberately does not follow the server tick-rate estimate (that
    * would stretch a 50 ms Anti-kick delay into 80+ ms on a lagging server and quietly lower the
    * configured CPS).
    */
   int ticksFor(float millis) {
      if (millis <= 0.0F) {
         return MIN_DELAY_TICKS;
      }

      int ticks = Math.round(millis / MILLIS_PER_TICK);
      return Math.clamp(ticks, MIN_DELAY_TICKS, MAX_ATTACKS_PER_TICK);
   }

   /** Records a burst that just went out; {@code delayTicks} is the humanized interval. */
   void recordBurst(int tick, int delayTicks) {
      this.nextBurstTick = tick + Math.max(MIN_DELAY_TICKS, delayTicks);
   }

   void reset() {
      this.nextBurstTick = Integer.MIN_VALUE;
   }
}
