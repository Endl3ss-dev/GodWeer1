package sg.ec.combat;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ambient.AmbientCreature;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.fish.WaterAnimal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import sg.ec.DimasikClient;
import sg.ec.ModeSetting;
import sg.ec.MultiToggleSetting;
import sg.ec.SettingOption;

/**
 * Target profiles from sk 26.2 Aura
 * (sk 26.2/src/main/java/net/skycore/client/module/combat/AuraTargets.java).
 *
 * <p>The active profile is shared by acquisition, target locking and the final pre-hit check.
 * In glear this class is an additional predicate ANDed with the existing FOV predicate inside
 * {@code EntityTargetQuery.TargetFilter} (see AttackAuraModule), so the category switches of both
 * clients apply together.
 *
 * <p>Adaptations forced by the glear target type ({@code LivingEntity}, see
 * {@code AttackAuraModule.method_420__LivingEntity_2zo57r()}):
 * <ul>
 *   <li>The sk {@code Projectiles} branch is unreachable here: glear targets are always
 *       {@code LivingEntity}, projectiles are not. The option is kept in the BedWars list for
 *       parity with sk and currently has no effect in glear. Likewise {@code EntityTargetQuery}
 *       only returns {@code Player}/{@code Mob} instances, so the {@code Armor stands} option
 *       cannot take effect until that query is widened; {@code allows()} already handles both
 *       cases correctly if it ever receives them.</li>
 *   <li>Friends use glear {@code FriendRegistry.containsName} instead of sk
 *       {@code FriendManager.INSTANCE.isFriend}; bots use the glear AntiBot list
 *       ({@code AntiBotModule.Е2}) instead of sk {@code AntiBotModule.isBot}, which has the same
 *       "module enabled && player in bot list" semantics.</li>
 *   <li>Setting names are Russian to match the rest of the glear AttackAura settings; the option
 *       lists and defaults are the sk ones verbatim.</li>
 * </ul>
 */
final class AuraTargets {
   private static final String BEDWARS = "BedWars";
   private static final String STANDARD = "Обычный сервер";
   private static final String PLAYERS = "Игроки";
   private static final String PROJECTILES = "Снаряды";
   private static final String ANIMALS = "Животные";
   private static final String MONSTERS = "Монстры";
   private static final String STANDS = "Стойки брони";
   private static final String IGNORE_TEAM = "Игнорировать команду";
   private static final String IGNORE_INVISIBLE = "Игнорировать невидимых";
   private static final String IGNORE_VILLAGERS = "Игнорировать жителей";
   private static final String IGNORE_FRIENDS = "Игнорировать друзей";
   private static final String IGNORE_UNARMORED = "Игнорировать голых";
   private static final String IGNORE_CREATIVE = "Игнорировать креатив";
   private static final String IGNORE_BOTS = "Игнорировать ботов";

   final ModeSetting profile = new ModeSetting("Профиль целей",
      new SettingOption(STANDARD), new SettingOption(BEDWARS));
   final MultiToggleSetting bedWars = new MultiToggleSetting("Цели BedWars",
      new SettingOption(PLAYERS, true),
      new SettingOption(PROJECTILES, true),
      new SettingOption(MONSTERS, false),
      new SettingOption(IGNORE_TEAM, true),
      new SettingOption(IGNORE_INVISIBLE, false),
      new SettingOption(IGNORE_VILLAGERS, true),
      new SettingOption(IGNORE_FRIENDS, true),
      new SettingOption(IGNORE_BOTS, true));
   final MultiToggleSetting standard = new MultiToggleSetting("Цели обычного сервера",
      new SettingOption(PLAYERS, true),
      new SettingOption(ANIMALS, false),
      new SettingOption(MONSTERS, false),
      new SettingOption(STANDS, false),
      new SettingOption(IGNORE_FRIENDS, true),
      new SettingOption(IGNORE_INVISIBLE, false),
      new SettingOption(IGNORE_UNARMORED, false),
      new SettingOption(IGNORE_CREATIVE, true),
      new SettingOption(IGNORE_BOTS, true));

   AuraTargets() {
      bedWars.visibleWhen(() -> profile.is(BEDWARS));
      standard.visibleWhen(() -> profile.is(STANDARD));
   }

   boolean allows(Player self, Entity entity) {
      boolean inBedWars = profile.is(BEDWARS);
      // sk used a Set<String> from MultiSelectSetting.get(); glear MultiToggleSetting answers
      // isSelected(name) directly, which avoids rebuilding the set for every entity check.
      MultiToggleSetting selected = inBedWars ? bedWars : standard;
      if (entity == self || !entity.isAlive() || entity.level() != self.level() || entity.isSpectator()) {
         return false;
      }
      if (selected.isSelected(IGNORE_INVISIBLE) && entity.isInvisible()) {
         return false;
      }
      if (entity.isInvulnerable() && !(entity instanceof Player player && player.isCreative())) {
         return false;
      }

      if (entity instanceof Player player) {
         String name = player.getGameProfile().name();
         AntiBotModule antiBot = DimasikClient.getInstance().getManagers().getModules().getAntiBot();
         boolean isBot = antiBot != null && antiBot.isEnabled() && antiBot.Е2.contains(player);
         return selected.isSelected(PLAYERS) && !name.equalsIgnoreCase(self.getGameProfile().name())
            && !(selected.isSelected(IGNORE_CREATIVE) && player.isCreative())
            && !(selected.isSelected(IGNORE_TEAM) && sameHelmet(self, player))
            && !(selected.isSelected(IGNORE_UNARMORED) && isUnarmored(player))
            && !(selected.isSelected(IGNORE_FRIENDS)
               && DimasikClient.getInstance().getManagers().getFriends().containsName(name))
            && !(selected.isSelected(IGNORE_BOTS) && isBot);
      }
      if (entity instanceof ArmorStand stand) {
         return selected.isSelected(STANDS) && !stand.isMarker();
      }
      if (entity instanceof AbstractVillager) {
         // Shop NPCs share the BedWars mob switch; turning off all target types must leave no targets.
         return inBedWars && selected.isSelected(MONSTERS) && !selected.isSelected(IGNORE_VILLAGERS);
      }
      if (entity.getType().getCategory() == MobCategory.MONSTER) {
         return selected.isSelected(MONSTERS);
      }
      return selected.isSelected(ANIMALS) && (entity instanceof Animal || entity instanceof AmbientCreature || entity instanceof WaterAnimal);
   }

   private static boolean sameHelmet(Player self, Player other) {
      ItemStack mine = self.getItemBySlot(EquipmentSlot.HEAD);
      ItemStack theirs = other.getItemBySlot(EquipmentSlot.HEAD);
      return !mine.isEmpty() && !theirs.isEmpty() && ItemStack.isSameItemSameComponents(mine, theirs);
   }

   // Armor-slot check adapted from Phobia/src/main/java/ruhack/phobia/system/modulesystem/impl/rage/killaura/target/TargetSelector.java.
   private static boolean isUnarmored(Player player) {
      return player.getItemBySlot(EquipmentSlot.HEAD).isEmpty() && player.getItemBySlot(EquipmentSlot.CHEST).isEmpty()
         && player.getItemBySlot(EquipmentSlot.LEGS).isEmpty() && player.getItemBySlot(EquipmentSlot.FEET).isEmpty();
   }
}
