package sg.ec.combat;

import java.util.Random;
import sg.ec.ModeSetting;
import sg.ec.Setting;
import sg.ec.SettingOption;
import sg.ec.SliderSetting;

/**
 * "Режим кликов": human-click imitation for the 1.8 burst mode ({@link AuraClicks}).
 *
 * <p>Only the click mechanics of the real techniques are taken; the CPS source always stays the
 * module's "Атак за тик" ({@link AuraBurst#attacks()}) together with the Anti-kick delay, so the
 * average clicks-per-second of every profile is the value the user configured. A human never
 * clicks at a perfectly constant CPS, so a non-Normal profile never repeats the configured burst:
 * the number of clicks per burst and the interval between bursts vary around the configured
 * values, with occasional double clicks and occasional pauses (a skipped burst).
 *
 * <p>Why a budget and not "jitter the numbers": the burst clock can only fire on a client tick,
 * so an interval is a whole number of ticks (50 ms each), and a profile that merely randomises
 * burst sizes loses clicks the moment an interval rounds up. The class therefore keeps a click
 * budget:
 * <ul>
 *   <li>every interval adds the clicks that interval was worth ({@link #expectedClicks}) times the
 *       profile shape, so the <em>shape</em> decides where clicks cluster, not how many exist in
 *       total;</li>
 *   <li>the burst receives the budget not sent yet, capped per burst, so rounding, pauses and
 *       long recharge intervals are repaid over the next bursts instead of lowering the measured
 *       CPS — the way a human catches up after missing clicks;</li>
 *   <li>the fractional part of a humanized interval is carried into the next interval
 *       ({@link #delayRemainder}); without it every short interval would round up to the same
 *       tick count and the jitter would vanish.</li>
 * </ul>
 * The mean of every profile shape is exactly 1.0 and double clicks are paid back in the following
 * burst, so none of them shifts the configured CPS either up or down.
 *
 * <p>Profiles:
 * <ul>
 *   <li>{@code Normal Click} — static CPS: exact burst size, exact Anti-kick delay, every jitter
 *       slider ignored (meant for HvH servers).</li>
 *   <li>{@code Butterfly Click} — two alternating fingers: moderate Gaussian spread, rare short
 *       pauses.</li>
 *   <li>{@code Drag Click} — finger dragged across the buttons: bursty clusters. Roughly a third of
 *       the bursts are much larger and land closer together, the rest are troughs, and a long
 *       recharge interval follows a run of fast bursts; double clicks are more likely.</li>
 *   <li>{@code Jitter Click} — vibrating hand/arm: the widest spread (uniform + Gaussian) and the
 *       most frequent pauses.</li>
 * </ul>
 *
 * <p>A slow random walk ("Дрейф темпа") lets the tempo wander up and down like fatigue and
 * recovery, with a gentle pull back to 1.0 so it cannot drift away from the configured CPS.
 *
 * <p>One honest limit of the 1.8 clock: vanilla sends attack packets from the game-tick loop, so
 * the clicks of one burst always arrive inside the same server tick. What a server-side CPS
 * counter measures over time is clicks per second — burst size divided by the inter-burst
 * interval — and that is exactly what is humanized here. Spreading single clicks inside one tick
 * would require blocking the client thread, so it is deliberately not done.
 *
 * <p>All sliders are shown only while the click mode is {@code 1.8} (and, except for the mode
 * itself, only while a non-Normal profile is selected) by AttackAuraModule.
 */
final class AuraHumanClicks {
   static final String NORMAL = "Normal Click";
   static final String BUTTERFLY = "Butterfly Click";
   static final String DRAG = "Drag Click";
   static final String JITTER = "Jitter Click";

   private static final double MIN_TEMPO = 0.75;
   private static final double MAX_TEMPO = 1.25;
   /** Catch-up is spread over several bursts instead of one huge one. */
   private static final double MAX_CATCH_UP_FACTOR = 1.8;
   /** Pause debt stops growing past this many expected bursts (a pause streak is not repaid forever). */
   private static final double MAX_DEBT_BURSTS = 3.0;

   final ModeSetting mode = new ModeSetting("Режим кликов", 1,
      new SettingOption(NORMAL), new SettingOption(BUTTERFLY), new SettingOption(DRAG), new SettingOption(JITTER));
   final SliderSetting variance = new SliderSetting("Разброс CPS", 20.0F, 0.0F, 50.0F).withStep(1.0F);
   final SliderSetting doubleClickChance = new SliderSetting("Шанс двойного клика", 10.0F, 0.0F, 50.0F).withStep(1.0F);
   final SliderSetting pauseChance = new SliderSetting("Шанс паузы", 5.0F, 0.0F, 30.0F).withStep(1.0F);
   final SliderSetting drift = new SliderSetting("Дрейф темпа", 10.0F, 0.0F, 30.0F).withStep(1.0F);
   final Setting<?>[] settings = {mode, variance, doubleClickChance, pauseChance, drift};

   private final Random random = new Random();
   private double tempo = 1.0;
   private boolean dragCluster;
   private int dragPhaseBursts;
   /** Sub-tick part of the humanized interval, carried into the next interval. */
   private double delayRemainder;
   /** Clicks elapsed time was worth but that were not sent yet (repayment budget). */
   private double owedClicks;
   /** One click borrowed by a double click, subtracted from the following burst. */
   private double doubleClickPayback;
   /** Interval recorded for the burst that just went out, used to size the next burst. */
   private int lastDelayTicks = 1;

   boolean isNormal() {
      return this.mode.is(NORMAL);
   }

   /**
    * Clicks for the burst that is about to happen. {@code baseDelayTicks} is the configured
    * Anti-kick interval expressed in client ticks (1 while Anti kick is off).
    *
    * <p>Returns 0 when nothing should be sent this tick: either a human pause, or the budget is
    * smaller than one click. The caller must still record the burst clock in that case, so a pause
    * costs exactly one interval and is repaid afterwards.
    */
   int nextBurstSize(int base, int baseDelayTicks) {
      if (base <= 0) {
         return 0;
      }
      if (this.isNormal()) {
         // Static CPS: no budget, no carry, no variance.
         this.owedClicks = 0.0;
         this.doubleClickPayback = 0.0;
         return base;
      }

      int interval = Math.max(1, baseDelayTicks);
      double expected = this.expectedClicks(base, interval);
      double spread = this.variance.getValue() / 100.0;
      double doubleChance = this.doubleClickChance.getValue() / 100.0;
      double pauseChance = this.pauseChance.getValue() / 100.0;
      this.updateTempo();

      double shape;
      double pauseScale;
      if (this.mode.is(DRAG)) {
         // Cluster vs trough: 0.3 * 1.7 + 0.7 * 0.7 = 1.0, so the average stays on target while
         // the spread widens with "Разброс CPS".
         this.dragCluster = this.random.nextDouble() < 0.3;
         double mean = this.dragCluster ? 1.7 : 0.7;
         double range = 0.6 * (1.0 + spread);
         shape = mean + (this.random.nextDouble() - 0.5) * range;
         pauseScale = 1.0;
      } else if (this.mode.is(JITTER)) {
         shape = 1.0 + (this.random.nextDouble() * 2.0 - 1.0) * spread * 1.5
            + this.random.nextGaussian() * spread * 0.5;
         pauseScale = 1.5;
      } else {
         // Butterfly Click (also the fallback for any unknown selected name).
         shape = 1.0 + this.random.nextGaussian() * spread * 0.75;
         pauseScale = 0.5;
      }

      // Demand of this interval, shaped by the profile and the tempo drift.
      this.owedClicks += expected * this.tempo * shape;

      // A double click merges one extra click into this burst and takes it back on the next one,
      // so the long-run click count is unaffected.
      if (this.doubleClickPayback > 0.0) {
         this.owedClicks -= this.doubleClickPayback;
         this.doubleClickPayback = 0.0;
      } else if (this.random.nextDouble() < doubleChance) {
         this.doubleClickPayback = 1.0;
         this.owedClicks += 1.0;
      }

      double debtLimit = expected * MAX_DEBT_BURSTS;
      this.owedClicks = Math.clamp(this.owedClicks, 0.0, debtLimit);

      if (this.random.nextDouble() < pauseChance * pauseScale) {
         return 0;
      }

      int maxPerBurst = Math.clamp((int)Math.round(expected * MAX_CATCH_UP_FACTOR), 1, AuraBurst.MAX_ATTACKS_PER_TICK);
      int clicks = Math.clamp((int)Math.round(this.owedClicks), 0, maxPerBurst);
      if (clicks <= 0) {
         return 0;
      }

      this.owedClicks -= clicks;
      return clicks;
   }

   /**
    * Humanized interval around the configured Anti-kick delay, in whole client ticks. The
    * fraction is carried into the next call (see {@link #delayRemainder}); a base of 0 (Anti kick
    * off) always stays 0 and normalises the carry.
    */
   int nextDelayTicks(int baseTicks) {
      if (baseTicks <= 0) {
         this.delayRemainder = 0.0;
         this.lastDelayTicks = 1;
         return 0;
      }
      if (this.isNormal()) {
         this.delayRemainder = 0.0;
         this.lastDelayTicks = baseTicks;
         return baseTicks;
      }

      double spread = this.variance.getValue() / 100.0;
      double mult;
      if (this.mode.is(DRAG)) {
         this.dragPhaseBursts++;
         if (this.dragPhaseBursts >= 6) {
            // Recharge gap after a run of fast drag bursts; the next burst is sized from this
            // longer interval, which is what keeps the CPS on target.
            this.dragPhaseBursts = 0;
            this.dragCluster = false;
            mult = 1.5 + this.random.nextDouble() * 1.0;
         } else {
            mult = this.dragCluster
               ? 0.5 + this.random.nextDouble() * 0.35
               : 0.7 + this.random.nextDouble() * 0.5;
         }
      } else if (this.mode.is(JITTER)) {
         mult = 1.0 + (this.random.nextDouble() * 2.0 - 1.0) * spread * 1.2;
      } else {
         mult = 1.0 + this.random.nextGaussian() * spread * 0.4;
      }

      mult = Math.clamp(mult, 0.3, 4.0);
      double ticks = baseTicks * mult + this.delayRemainder;
      int whole = (int)Math.floor(ticks);
      this.delayRemainder = ticks - whole;
      int delay = Math.clamp(whole, 1, AuraBurst.MAX_ATTACKS_PER_TICK);
      this.lastDelayTicks = delay;
      return delay;
   }

   void reset() {
      this.tempo = 1.0;
      this.dragCluster = false;
      this.dragPhaseBursts = 0;
      this.delayRemainder = 0.0;
      this.owedClicks = 0.0;
      this.doubleClickPayback = 0.0;
      this.lastDelayTicks = 1;
   }

   /** Clicks the elapsed interval was worth at the configured CPS. */
   private double expectedClicks(int base, int intervalTicks) {
      return (double)base * this.lastDelayTicks / intervalTicks;
   }

   private void updateTempo() {
      double driftAmount = this.drift.getValue() / 100.0;
      if (driftAmount <= 0.0) {
         this.tempo = 1.0;
         return;
      }
      // Random walk with a gentle pull back to 1.0, so the tempo wanders like fatigue and
      // recovery do but the long-run average CPS stays at the configured value.
      this.tempo = Math.clamp(
         this.tempo + (1.0 - this.tempo) * 0.03 + (this.random.nextDouble() * 2.0 - 1.0) * driftAmount * 0.04,
         MIN_TEMPO,
         MAX_TEMPO
      );
   }
}
