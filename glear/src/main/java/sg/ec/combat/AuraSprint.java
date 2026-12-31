package sg.ec.combat;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import sg.ec.ModeSetting;
import sg.ec.Setting;
import sg.ec.SettingOption;

/**
 * Sprint reset, ported from sk 26.2 Aura
 * (sk 26.2/src/main/java/net/skycore/client/module/combat/AuraSprint.java).
 *
 * <p>Packet mode re-sends START_SPRINTING before every attack. Vanilla clears the sprint flag on a
 * sprint-knockback hit, so refreshing it keeps the server classifying the next hit as a
 * sprint-knockback attack (entity.player.attack.knockback) even while the player stands still.
 * Legit only stops sprinting while airborne, exactly like the source module.
 *
 * <p>Adaptation note: only the setting type changed (skycore ModeSetting -> glear ModeSetting).
 * Option names are Russian to match the rest of the glear AttackAura settings:
 * {@code None -> "Нет"}, {@code Legit -> "Легитный"}, {@code Packet -> "Пакетный"}.
 * The packet logic in {@link #beforeAttack} is verbatim.
 */
final class AuraSprint {
   static final String NONE = "Нет";
   static final String LEGIT = "Легитный";
   static final String PACKET = "Пакетный";

   final ModeSetting mode = new ModeSetting("Сброс спринта",
      new SettingOption(NONE), new SettingOption(LEGIT), new SettingOption(PACKET));
   final Setting<?>[] settings = {mode};

   /** Called immediately before every attack the aura sends. */
   void beforeAttack(LocalPlayer player) {
      if (player == null || player.connection == null) {
         return;
      }
      if (this.mode.is(PACKET)) {
         player.connection.send(new ServerboundPlayerCommandPacket(player, Action.STOP_SPRINTING));
         player.connection.send(new ServerboundPlayerCommandPacket(player, Action.START_SPRINTING));
         player.setSprinting(true);
      } else if (this.mode.is(LEGIT) && player.isSprinting() && !player.onGround()) {
         player.setSprinting(false);
         player.connection.send(new ServerboundPlayerCommandPacket(player, Action.STOP_SPRINTING));
      }
   }
}
