package net.skycore.client.module.combat;

import com.google.gson.JsonObject;
import java.util.List;
import net.skycore.client.config.AuraClickModeMigration;
import net.skycore.client.config.Translations;
import net.skycore.client.module.misc.BWHelperModule;
import net.skycore.client.setting.NumberSetting;
import net.skycore.client.setting.Setting;

/** Run via testAuraClicks. Synthetic elapsed times, not sleeps or a live server. */
public final class AuraClickEffectsTest {
   private static void check(boolean expected, String message) {
      if (!expected) throw new AssertionError(message);
   }

   private static void limits(NumberSetting setting, double min, double max, double step) {
      check(setting.getMin() == min && setting.getMax() == max && setting.getStep() == step,
         setting.getName() + " range/step");
   }

   private static void settings() {
      AuraClicks clicks = new AuraClicks();
      AuraBurst burst = new AuraBurst();
      AuraCameraJitter cameraJitter = new AuraCameraJitter();
      AuraAntiAim antiAim = new AuraAntiAim();

      check(clicks.mode.getModes().equals(List.of("1.12", "1.8")) && !clicks.usesBurst(), "click modes/default");
      check(clicks.settings.length == 1, "the removed CPS options are not registered");
      clicks.mode.set("1.8");
      check(clicks.usesBurst(), "1.8 selects the retained burst cadence");
      clicks.mode.set("1.12");
      check(!clicks.usesBurst(), "1.12 keeps its legacy cooldown cadence");
      limits(burst.attacksPerTick, 1, AuraBurst.MAX_ATTACKS_PER_TICK, 1);
      limits(burst.antiKickDelay, 10, 200, 10);
      check(burst.antiKick.get() && burst.antiKickDelay.isVisible(), "anti kick defaults");
      burst.antiKick.set(false);
      check(!burst.antiKickDelay.isVisible(), "delay hidden without anti kick");

      limits(cameraJitter.speed, 0, 20, 0.1);
      limits(cameraJitter.strength, 0, 5, 0.1);
      check(!cameraJitter.enabled.get() && !cameraJitter.whileAiming.isVisible() && !cameraJitter.onHit.isVisible()
         && !cameraJitter.speed.isVisible() && !cameraJitter.strength.isVisible(), "camera jitter off by default");

      check(!antiAim.enabled.get(), "AntiAim off by default");
      check(antiAim.yawMode.getModes().equals(List.of("Spin", "Jitter", "Static", "Sideways", "Backwards", "Fake Down",
         "Fake Up", "Spin Pitch", "Random", "Legit")), "AntiAim yaw modes");
      check(antiAim.pitchMode.getModes().equals(List.of("Default", "Down", "Up", "Zero", "Custom", "Jitter")), "AntiAim pitch modes");
      check(!antiAim.yawMode.isVisible() && !antiAim.pitchMode.isVisible() && !antiAim.spinSpeed.isVisible()
         && !antiAim.headOffset.isVisible() && !antiAim.bodyOnly.isVisible(), "AntiAim controls hidden while disabled");
      antiAim.enabled.set(true);
      check(antiAim.yawMode.isVisible() && antiAim.pitchMode.isVisible(), "AntiAim exposes modes when enabled");
      limits(antiAim.spinSpeed, 1, 100, 1);
      limits(antiAim.yawOffset, -180, 180, 1);
      check(antiAim.yawOffset.get() == 0.0, "AntiAim yaw offset defaults to neutral");
      limits(antiAim.pitchValue, -90, 90, 1);
      limits(antiAim.headOffset, -180, 180, 1);
      limits(antiAim.jitterRange, 5, 180, 1);
      limits(antiAim.changeInterval, 20, 500, 10);
      antiAim.yawMode.set("Jitter");
      check(antiAim.spinSpeed.isVisible() && antiAim.jitterRange.isVisible() && antiAim.changeInterval.isVisible(),
         "AntiAim jitter controls visible");
      antiAim.yawMode.set("Static");
      check(antiAim.yawOffset.isVisible() && antiAim.pitchValue.isVisible(), "AntiAim static controls visible");
      antiAim.pitchMode.set("Jitter");
      check(antiAim.jitterRange.isVisible() && antiAim.changeInterval.isVisible(), "AntiAim pitch jitter controls visible");
      antiAim.yawMode.set("Random");
      check(!antiAim.jitterRange.isVisible() && antiAim.changeInterval.isVisible(), "Random exposes only its interval, not jitter range");
      antiAim.yawMode.set("Static");
      antiAim.pitchMode.set("Default");

      for (Setting<?>[] group : List.of(clicks.settings, burst.settings, cameraJitter.settings, antiAim.settings)) {
         for (Setting<?> setting : group) {
            String russian = Translations.russian(setting.getName());
            check(!russian.equals(setting.getName()) && Translations.english(russian).equals(setting.getName()),
               "translation: " + setting.getName());
         }
      }
      for (String mode : antiAim.yawMode.getModes()) {
         check(Translations.english(Translations.russian(mode)).equals(mode), "AntiAim yaw translation: " + mode);
      }
      for (String mode : antiAim.pitchMode.getModes()) {
         check(Translations.english(Translations.russian(mode)).equals(mode), "AntiAim pitch translation: " + mode);
      }
   }

   private static void bwHelperStub() {
      BWHelperModule module = BWHelperModule.INSTANCE;
      List<String> expected = List.of("Room selection", "Stats", "Hub by bind", "Auto team color", "Auto resource selection");
      check(!module.isEnabled(), "BWHelper stub starts disabled");
      check(module.getSettings().stream().map(Setting::getName).toList().equals(expected), "BWHelper exposes all requested placeholder options");
      for (Setting<?> setting : module.getSettings()) {
         check(Boolean.FALSE.equals(setting.get()), "BWHelper option is off by default: " + setting.getName());
         String russian = Translations.russian(setting.getName());
         check(!russian.equals(setting.getName()) && Translations.english(russian).equals(setting.getName()),
            "BWHelper translation: " + setting.getName());
      }
      check(Translations.russian(module.getDescription()).contains("заглушки"), "BWHelper description states that it is a stub");
   }

   private static void profileModeMigration() {
      JsonObject oldCps = new JsonObject();
      oldCps.addProperty("Режим кликов", "1.8");
      AuraClickModeMigration.migrate(oldCps);
      check("1.12".equals(oldCps.get("Click mode").getAsString()), "legacy CPS 1.8 falls back to 1.12");
      check(oldCps.get(AuraClickModeMigration.SCHEMA_KEY).getAsInt() == AuraClickModeMigration.CURRENT_SCHEMA,
         "legacy profile is marked after migration");
      AuraClickModeMigration.migrate(oldCps);
      check("1.12".equals(oldCps.get("Click mode").getAsString()), "migration is idempotent");

      JsonObject oldBurst = new JsonObject();
      oldBurst.addProperty("Click mode", "1.8 NoDelay");
      AuraClickModeMigration.migrate(oldBurst);
      check("1.8".equals(oldBurst.get("Click mode").getAsString()), "legacy NoDelay is renamed to 1.8");

      JsonObject current = new JsonObject();
      current.addProperty("Click mode", "1.8");
      current.addProperty(AuraClickModeMigration.SCHEMA_KEY, AuraClickModeMigration.CURRENT_SCHEMA);
      AuraClickModeMigration.migrate(current);
      check("1.8".equals(current.get("Click mode").getAsString()), "new-schema 1.8 remains the burst mode");
   }

   private static void burst() {
      AuraBurst burst = new AuraBurst();
      burst.attacksPerTick.set(7.0);
      check(burst.attacks() == 7, "attacks per tick");

      long now = 0;
      burst.antiKick.set(false);
      burst.reset();
      check(burst.ready(now, 10), "first burst ready");
      burst.recordBurst(now, 10);
      check(!burst.ready(now, 10) && !burst.ready(now + 1_000_000, 10), "one burst per game tick");
      check(burst.ready(now, 11), "no delay without anti kick");

      burst.antiKick.set(true);
      burst.antiKickDelay.set(50.0);
      burst.reset();
      burst.recordBurst(now, 20);
      check(!burst.ready(now, 21) && !burst.ready(now + 49_999_999, 21), "anti-kick window is open");
      check(burst.ready(now + 50_000_000, 21), "anti-kick window closes after 50 ms");
      burst.recordBurst(now + 50_000_000, 21);
      check(!burst.ready(now + 50_000_000, 21) && !burst.ready(now + 50_000_000, 22), "same-tick callback cannot re-burst");
      burst.reset();
      check(burst.ready(now, 22), "reset clears the anti-kick window");
   }

   private static void cameraJitter() {
      AuraCameraJitter jitter = new AuraCameraJitter();
      var none = AuraCameraJitter.Offset.NONE;
      jitter.recordHit(0);
      check(jitter.sample(0, true).equals(none), "disabled has no effect");
      jitter.enabled.set(true);
      jitter.speed.set(10.0);
      jitter.strength.set(2.0);
      jitter.sample(0, true);
      var peak = jitter.sample(25_000_000, true);
      check(Math.abs(peak.yaw() - 2) < 1e-5, "10 Hz quarter cycle, two degrees");
      jitter.recordHit(30_000_000);
      check(jitter.sample(30_000_000, false).equals(none), "aim-only stops without a target; hit switch off");
      jitter.whileAiming.set(false);
      jitter.onHit.set(true);
      check(jitter.sample(40_000_000, true).equals(none), "no pulse on merely aiming or enabling hits");
      jitter.recordHit(40_000_000);
      check(jitter.sample(40_000_000, false).pitch() == -2, "hit-only impulse even without active aim");
      check(jitter.sample(100_000_000, false).pitch() != 0, "pulse decays over several frames");
      check(jitter.sample(160_000_000, false).equals(none), "pulse expires");
      jitter.whileAiming.set(true);
      jitter.recordHit(200_000_000);
      for (int i = 0; i < 150; i++) {
         var offset = jitter.sample(200_000_000L + i * 1_000_000L, true);
         check(Math.abs(offset.yaw()) <= 2 && Math.abs(offset.pitch()) <= 2, "combined bound");
      }
      jitter.reset();
      check(jitter.sample(360_000_000, false).equals(none), "lifecycle clears visual state");
      for (NumberSetting zero : List.of(jitter.speed, jitter.strength)) {
         zero.set(0.0);
         jitter.recordHit(400_000_000);
         check(jitter.sample(401_000_000, true).equals(none), "zero " + zero.getName());
         zero.reset();
      }
   }

   private static void antiAimRotation() {
      AuraAntiAim antiAim = new AuraAntiAim();
      check(!antiAim.sample(10_000L, 30.0F, 10.0F).apply(), "AntiAim off does not change render state");
      antiAim.enabled.set(true);

      AuraAntiAim.RenderRotation rotation = antiAim.sample(10_000L, 30.0F, 10.0F);
      check(rotation.apply() && rotation.bodyYaw() == 48.0F, "Spin starts from player yaw and advances by the configured step");
      check(rotation.headYaw() == 0.0F && rotation.headPitch() == 89.0F, "default AntiAim head values");
      check(antiAim.sample(10_001L, 30.0F, 10.0F).bodyYaw() == 66.0F, "Spin advances on every render sample");

      antiAim.yawMode.set("Static");
      antiAim.yawOffset.set(90.0);
      rotation = antiAim.sample(10_002L, 30.0F, 10.0F);
      check(rotation.bodyYaw() == 120.0F && rotation.headYaw() == 0.0F && rotation.headPitch() == 89.0F,
         "Static yaw and default static pitch");
      antiAim.bodyOnly.set(true);
      check(!antiAim.headOffset.isVisible(), "head offset is hidden when rotating only the body");
      rotation = antiAim.sample(10_003L, 30.0F, 10.0F, 40.0F, 15.0F, 22.0F);
      check(rotation.bodyYaw() == 120.0F && rotation.headYaw() == -65.0F && rotation.headPitch() == 22.0F,
         "Body only preserves the original world-space head orientation");

      antiAim.bodyOnly.set(false);
      antiAim.yawMode.set("Sideways");
      check(antiAim.sample(10_004L, 30.0F, 10.0F).bodyYaw() == 120.0F, "Sideways uses the positive side when offset is nonnegative");
      antiAim.yawOffset.set(-1.0);
      check(antiAim.sample(10_005L, 30.0F, 10.0F).bodyYaw() == -60.0F, "Sideways uses the negative side for negative offset");
      antiAim.yawMode.set("Backwards");
      antiAim.yawOffset.set(0.0);
      check(antiAim.sample(10_006L, 30.0F, 10.0F).bodyYaw() == -150.0F, "Backwards yaw");

      antiAim.yawMode.set("Fake Down");
      check(antiAim.sample(10_007L, 30.0F, 10.0F).headPitch() == 89.0F, "Fake Down pitch");
      antiAim.yawMode.set("Fake Up");
      antiAim.pitchValue.set(10.0);
      check(antiAim.sample(10_008L, 30.0F, 10.0F).headPitch() == -89.0F, "Fake Up clamps positive custom values upward");
      antiAim.yawMode.set("Spin Pitch");
      check(antiAim.sample(10_009L, 30.0F, 10.0F).bodyYaw() == 48.0F, "Spin Pitch uses the spin yaw");

      antiAim.yawMode.set("Jitter");
      antiAim.jitterRange.set(20.0);
      rotation = antiAim.sample(10_010L, 0.0F, 0.0F);
      check(Math.abs(rotation.bodyYaw()) <= 26.0F && Math.abs(rotation.headPitch()) <= 10.0F, "Jitter stays within configured range");
      antiAim.yawMode.set("Random");
      rotation = antiAim.sample(10_011L, 0.0F, 0.0F);
      check(Math.abs(rotation.bodyYaw()) <= 180.0F && Math.abs(rotation.headPitch()) <= 89.0F, "Random stays within yaw and pitch bounds");
      antiAim.yawMode.set("Legit");
      antiAim.yawOffset.set(0.0);
      rotation = antiAim.sample(10_012L, 0.0F, 0.0F);
      check(Math.abs(rotation.bodyYaw()) <= 47.0F && Math.abs(rotation.headPitch()) <= 45.0F, "Legit stays in its soft bounds");

      antiAim.yawMode.set("Static");
      antiAim.pitchMode.set("Up");
      check(antiAim.sample(10_013L, 30.0F, 10.0F).headPitch() == -89.0F, "Pitch Up");
      antiAim.pitchMode.set("Down");
      check(antiAim.sample(10_014L, 30.0F, 10.0F).headPitch() == 89.0F, "Pitch Down");
      antiAim.pitchMode.set("Zero");
      check(antiAim.sample(10_015L, 30.0F, 10.0F).headPitch() == 0.0F, "Pitch Zero");
      antiAim.pitchMode.set("Custom");
      antiAim.pitchValue.set(30.0);
      check(antiAim.sample(10_016L, 30.0F, 10.0F).headPitch() == 30.0F, "Custom pitch");
      antiAim.enabled.set(false);
      check(!antiAim.sample(10_017L, 30.0F, 10.0F).apply(), "Disabling AntiAim restores vanilla render state");
   }

   private static void jumpPeak() {
      AuraJumpPeak peak = new AuraJumpPeak();
      peak.observe(1, 0.42, false, 0.0F, true);
      peak.observe(2, 0.33, false, 0.0F, true);
      peak.observe(3, 0.24, false, 0.0F, true);
      peak.observe(4, 0.15, false, 0.0F, true);
      peak.observe(5, 0.06, false, 0.0F, true);
      check(peak.isJumpArcActive() && !peak.isAtPeak(), "ascending jump is not attack-ready");
      peak.observe(6, -0.03, false, 0.0F, true);
      check(peak.isJumpArcActive() && peak.isAtPeak(), "first descending sample with no fall distance is the apex window");
      peak.consumePeak();
      check(!peak.isAtPeak() && peak.isJumpArcActive(), "the apex can be consumed only once");
      peak.observe(6, -0.03, false, 0.0F, true);
      check(!peak.isAtPeak(), "duplicate update in the same player tick cannot reopen the apex");
      peak.observe(7, -0.12, false, 0.08F, true);
      check(!peak.isAtPeak() && peak.isJumpArcActive(), "landing approach is outside the apex window");
      peak.observe(8, 0.0, true, 0.0F, true);
      check(!peak.isAtPeak() && !peak.isJumpArcActive(), "ground contact ends the jump arc");

      AuraJumpPeak falling = new AuraJumpPeak();
      falling.observe(1, -0.08, false, 0.0F, true);
      falling.observe(2, -0.16, false, 0.08F, true);
      check(!falling.isJumpArcActive() && !falling.isAtPeak(), "walking off a ledge is not a jump peak");
   }

   public static void main(String[] args) {
      settings();
      bwHelperStub();
      profileModeMigration();
      burst();
      cameraJitter();
      antiAimRotation();
      jumpPeak();
      System.out.println("Aura effects: click-mode migration, 1.8 bursts, camera jitter, AntiAim, BWHelper stub and 1.12 jump apex passed.");
   }
}
