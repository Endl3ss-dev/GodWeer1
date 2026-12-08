package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public final class ModuleBrowserGroups {
   private static final String ORDER_ATTACK = new String("Attack");
   private static final String ORDER_WEAPONS = new String("Weapons");
   private static final String ORDER_TWEAKS = new String("Tweaks");
   private static final String ORDER_SUPPLIES = new String("Supplies");
   private static final String ORDER_SPEED = new String("Speed");
   private static final String ORDER_AIR = new String("Air");
   private static final String ORDER_ELYTRA = new String("Elytra");
   private static final String ORDER_TERRAIN = new String("Terrain");
   private static final String ORDER_ASSIST = new String("Assist");
   private static final String ORDER_PLAYERS = new String("Players");
   private static final String ORDER_HAND = new String("Hand");
   private static final String ORDER_ENVIRONMENT = new String("Environment");
   private static final String ORDER_HIGHLIGHTS = new String("Highlights");
   private static final String ORDER_CAMERA = new String("Camera");
   private static final String ORDER_HELPERS = new String("Helpers");
   private static final String ORDER_INTERACT = new String("Interact");
   private static final String ORDER_ITEMS = new String("Items");
   private static final String ORDER_INVENTORY = new String("Inventory");
   private static final String ORDER_SERVER = new String("Server");
   private static final String ORDER_SOCIAL = new String("Social");
   private static final String ORDER_CHAT = new String("Chat");
   private static final String ORDER_SAFETY = new String("Safety");
   private static final String ORDER_CLIENT = new String("Client");
   private static final String ORDER_SCRIPTS = new String("Scripts");
   private static final String COMBAT_MODULE_CLASS_ATTACK_AURA = new String("AttackAura");
   private static final String COMBAT_MODULE_CLASS_AIMBOT = new String("Aimbot");
   private static final String COMBAT_MODULE_CLASS_AIM_ASSIST = new String("AimAssist");
   private static final String COMBAT_MODULE_CLASS_AI_AIMBOT = new String("AiAimbot");
   private static final String COMBAT_MODULE_CLASS_AI_TESTER = new String("AiTester");
   private static final String COMBAT_MODULE_CLASS_TRIGGER_BOT = new String("TriggerBot");
   private static final String COMBAT_MODULE_CLASS_ELYTRA_TARGET = new String("ElytraTarget");
   private static final String COMBAT_MODULE_CLASS_ANCHOR_AURA = new String("AnchorAura");
   private static final String COMBAT_MODULE_CLASS_CRYSTAL_AURA = new String("CrystalAura");
   private static final String COMBAT_MODULE_CLASS_AUTO_EXPLOSION = new String("AutoExplosion");
   private static final String COMBAT_MODULE_CLASS_FAST_BOW = new String("FastBow");
   private static final String COMBAT_MODULE_CLASS_SPEAR_EXPLOIT = new String("SpearExploit");
   private static final String COMBAT_MODULE_CLASS_AUTO_WEB_TRAP = new String("AutoWebTrap");
   private static final String COMBAT_MODULE_CLASS_BLOCKER = new String("Blocker");
   private static final String COMBAT_MODULE_CLASS_AUTO_TOTEM = new String("AutoTotem");
   private static final String COMBAT_MODULE_CLASS_AUTO_POTION = new String("AutoPotion");
   private static final String COMBAT_MODULE_CLASS_AUTO_SWAP = new String("AutoSwap");
   private static final String COMBAT_MODULE_CLASS_ARROW_SWAP = new String("ArrowSwap");
   private static final String COMBAT_MODULE_CLASS_AUTO_THROW_MODULE = new String("AutoThrowModule");
   private static final String COMBAT_MODULE_CLASS_TARGET_PEARL = new String("TargetPearl");
   private static final String COMBAT_ATTACK_GROUP = new String("Attack");
   private static final String COMBAT_WEAPONS_GROUP = new String("Weapons");
   private static final String COMBAT_SUPPLIES_GROUP = new String("Supplies");
   private static final String COMBAT_TWEAKS_GROUP = new String("Tweaks");
   private static final String MOVEMENT_MODULE_CLASS_SPEED = new String("Speed");
   private static final String MOVEMENT_MODULE_CLASS_STRAFE = new String("Strafe");
   private static final String MOVEMENT_MODULE_CLASS_TARGET_STRAFE = new String("TargetStrafe");
   private static final String MOVEMENT_MODULE_CLASS_AUTO_SPRINT = new String("AutoSprint");
   private static final String MOVEMENT_MODULE_CLASS_TIMER = new String("Timer");
   private static final String MOVEMENT_MODULE_CLASS_WIND_HOP = new String("WindHop");
   private static final String MOVEMENT_MODULE_CLASS_WATER_SPEED = new String("WaterSpeed");
   private static final String MOVEMENT_MODULE_CLASS_FLIGHT = new String("Flight");
   private static final String MOVEMENT_MODULE_CLASS_AIR_JUMP = new String("AirJump");
   private static final String MOVEMENT_MODULE_CLASS_AIR_STUCK = new String("AirStuck");
   private static final String MOVEMENT_MODULE_CLASS_NO_FALL = new String("NoFall");
   private static final String MOVEMENT_MODULE_CLASS_ELYTRA_FLY = new String("ElytraFly");
   private static final String MOVEMENT_MODULE_CLASS_ELYTRA_BOOSTER = new String("ElytraBooster");
   private static final String MOVEMENT_MODULE_CLASS_ELYTRA_MOTION = new String("ElytraMotion");
   private static final String MOVEMENT_MODULE_CLASS_GRIM_GLIDE = new String("GrimGlide");
   private static final String MOVEMENT_MODULE_CLASS_SPIDER = new String("Spider");
   private static final String MOVEMENT_MODULE_CLASS_JESUS = new String("Jesus");
   private static final String MOVEMENT_MODULE_CLASS_NO_CLIP = new String("NoClip");
   private static final String MOVEMENT_MODULE_CLASS_NO_WEB = new String("NoWeb");
   private static final String MOVEMENT_MODULE_CLASS_NO_WEB_CONTROLLER = new String("NoWebController");
   private static final String MOVEMENT_SPEED_GROUP = new String("Speed");
   private static final String MOVEMENT_AIR_GROUP = new String("Air");
   private static final String MOVEMENT_ELYTRA_GROUP = new String("Elytra");
   private static final String MOVEMENT_TERRAIN_GROUP = new String("Terrain");
   private static final String MOVEMENT_ASSIST_GROUP = new String("Assist");
   private static final String RENDER_MODULE_CLASS_ESP = new String("ESP");
   private static final String RENDER_MODULE_CLASS_ENTITY_ESP1 = new String("EntityEsp1");
   private static final String RENDER_MODULE_CLASS_BOX_ESP = new String("BoxESP");
   private static final String RENDER_MODULE_CLASS_SKELETON_ESP = new String("SkeletonEsp");
   private static final String RENDER_MODULE_CLASS_CHAMS = new String("Chams");
   private static final String RENDER_MODULE_CLASS_SEE_INVISIBLE = new String("SeeInvisible");
   private static final String RENDER_MODULE_CLASS_CHINA_HAT = new String("ChinaHat");
   private static final String RENDER_MODULE_CLASS_CHINA_HAT_CYBER = new String("ChinaHatCyber");
   private static final String RENDER_MODULE_CLASS_FAKE_PLAYER = new String("FakePlayer");
   private static final String RENDER_MODULE_CLASS_ANTI_AIM = new String("AntiAim");
   private static final String RENDER_MODULE_CLASS_DEATH_ANIMATION = new String("DeathAnimation");
   private static final String RENDER_MODULE_CLASS_GHOST_HIT = new String("GhostHit");
   private static final String RENDER_MODULE_CLASS_HANDS = new String("Hands");
   private static final String RENDER_MODULE_CLASS_SWING_ANIMATIONS = new String("SwingAnimations");
   private static final String RENDER_MODULE_CLASS_VIEW_MODEL = new String("ViewModel");
   private static final String RENDER_MODULE_CLASS_BOW_CHARGE = new String("BowCharge");
   private static final String RENDER_MODULE_CLASS_AMBIENCE = new String("Ambience");
   private static final String RENDER_MODULE_CLASS_ATMOSPHERE = new String("Atmosphere");
   private static final String RENDER_MODULE_CLASS_FOG_ATMOSPHERE = new String("FogAtmosphere");
   private static final String RENDER_MODULE_CLASS_FULL_BRIGHT = new String("FullBright");
   private static final String RENDER_MODULE_CLASS_SATURATION = new String("Saturation");
   private static final String RENDER_MODULE_CLASS_SHADER_MIST = new String("ShaderMist");
   private static final String RENDER_MODULE_CLASS_HEAT_VEIL = new String("HeatVeil");
   private static final String RENDER_MODULE_CLASS_BEAUTIFUL = new String("Beautiful");
   private static final String RENDER_MODULE_CLASS_BEAUTIFICATION = new String("Beautification");
   private static final String RENDER_MODULE_CLASS_RAIN_EFFECT = new String("RainEffect");
   private static final String RENDER_MODULE_CLASS_WORLD_PARTICLES = new String("WorldParticles");
   private static final String RENDER_MODULE_CLASS_VOID_BUTTERFLIES = new String("VoidButterflies");
   private static final String RENDER_MODULE_CLASS_FIRE_FLY = new String("FireFly");
   private static final String RENDER_MODULE_CLASS_FREE_CAM = new String("FreeCam");
   private static final String RENDER_MODULE_CLASS_FREE_LOOK = new String("FreeLook");
   private static final String RENDER_MODULE_CLASS_ASPECT_RATIO = new String("AspectRatio");
   private static final String RENDER_MODULE_CLASS_MOTION_BLUR = new String("MotionBlur");
   private static final String RENDER_MODULE_CLASS_BLOCK_ESP = new String("BlockESP");
   private static final String RENDER_MODULE_CLASS_BLOCK_OVERLAY = new String("BlockOverlay");
   private static final String RENDER_MODULE_CLASS_WARDEN_ESP = new String("WardenESP");
   private static final String RENDER_MODULE_CLASS_HOLE_ESP = new String("HoleESP");
   private static final String RENDER_MODULE_CLASS_TRACERS = new String("Tracers");
   private static final String RENDER_MODULE_CLASS_ARROWS = new String("Arrows");
   private static final String RENDER_MODULE_CLASS_FIREWORK_ESP = new String("FireworkESP");
   private static final String RENDER_MODULE_CLASS_CUSTOM_CRYSTAL = new String("CustomCrystal");
   private static final String RENDER_MODULE_CLASS_TRAILS = new String("Trails");
   private static final String RENDER_MODULE_CLASS_JUMP_CIRCLE = new String("JumpCircle");
   private static final String RENDER_MODULE_CLASS_HIT_EFFECT = new String("HitEffect");
   private static final String RENDER_MODULE_CLASS_HIT_MARKERS = new String("HitMarkers");
   private static final String RENDER_MODULE_CLASS_HIT_SONNAR = new String("HitSonnar");
   private static final String RENDER_MODULE_CLASS_IMPACT_NOVA = new String("ImpactNova");
   private static final String RENDER_MODULE_CLASS_KILL_EFFECT = new String("KillEffect");
   private static final String RENDER_MODULE_CLASS_KILL_EFFECTS = new String("KillEffects");
   private static final String RENDER_MODULE_CLASS_KILL_SPRAY = new String("KillSpray");
   private static final String RENDER_MODULE_CLASS_PARTICLES = new String("Particles");
   private static final String RENDER_MODULE_CLASS_CUBES = new String("Cubes");
   private static final String RENDER_MODULE_CLASS_CUBE_FIELD = new String("CubeField");
   private static final String RENDER_MODULE_CLASS_TNTEFFECT = new String("TNTEffect");
   private static final String RENDER_PLAYERS_GROUP = new String("Players");
   private static final String RENDER_HAND_GROUP = new String("Hand");
   private static final String RENDER_ENVIRONMENT_GROUP = new String("Environment");
   private static final String RENDER_CAMERA_GROUP = new String("Camera");
   private static final String RENDER_HIGHLIGHTS_GROUP = new String("Highlights");
   private static final String RENDER_HELPERS_GROUP = new String("Helpers");
   private static final String MISC_MODULE_CLASS_AUTO_EXTINGUISH = new String("AutoExtinguish");
   private static final String MISC_MODULE_CLASS_FAST_BREAK = new String("FastBreak");
   private static final String MISC_MODULE_CLASS_AUTO_TOOL = new String("AutoTool");
   private static final String MISC_MODULE_CLASS_NO_INTERACT = new String("NoInteract");
   private static final String MISC_MODULE_CLASS_OPEN_WALLS = new String("OpenWalls");
   private static final String MISC_MODULE_CLASS_CLICK_PEARL = new String("ClickPearl");
   private static final String MISC_MODULE_CLASS_TAPE_MOUSE = new String("TapeMouse");
   private static final String MISC_MODULE_CLASS_ELYTRA_SWAP = new String("ElytraSwap");
   private static final String MISC_MODULE_CLASS_POTION_SWAP = new String("PotionSwap");
   private static final String MISC_MODULE_CLASS_AUTO_POTION_SWAP = new String("AutoPotionSwap");
   private static final String MISC_MODULE_CLASS_HEAD_SWAP = new String("HeadSwap");
   private static final String MISC_MODULE_CLASS_ITEM_HELPER = new String("ItemHelper");
   private static final String MISC_MODULE_CLASS_KIT_HELPER = new String("KitHelper");
   private static final String MISC_MODULE_CLASS_AIMMING_ITEMS = new String("AimmingItems");
   private static final String MISC_MODULE_CLASS_AUTO_FISH = new String("AutoFish");
   private static final String MISC_MODULE_CLASS_APPLE_FARMER = new String("AppleFarmer");
   private static final String MISC_MODULE_CLASS_AUTO_INVENTORY = new String("AutoInventory");
   private static final String MISC_MODULE_CLASS_INVENTORY_SORT = new String("InventorySort");
   private static final String MISC_MODULE_CLASS_ITEM_SCROLLER = new String("ItemScroller");
   private static final String MISC_MODULE_CLASS_CHEST_STEALER = new String("ChestStealer");
   private static final String MISC_MODULE_CLASS_LOCK_SLOT = new String("LockSlot");
   private static final String MISC_MODULE_CLASS_ITEM_FINDER = new String("ItemFinder");
   private static final String MISC_MODULE_CLASS_GROUND_LOOT = new String("GroundLoot");
   private static final String MISC_MODULE_CLASS_AUTO_VAULT = new String("AutoVault");
   private static final String MISC_MODULE_CLASS_PARTY = new String("Party");
   private static final String MISC_MODULE_CLASS_DISCORD_RPC = new String("DiscordRPC");
   private static final String MISC_MODULE_CLASS_CLICK_FRIEND = new String("ClickFriend");
   private static final String MISC_MODULE_CLASS_TELEGRAM_LINK = new String("TelegramLink");
   private static final String MISC_MODULE_CLASS_PLAYER_EMOTES = new String("PlayerEmotes");
   private static final String MISC_MODULE_CLASS_IRC = new String("IRC");
   private static final String MISC_MODULE_CLASS_AUTO_MESSAGE = new String("AutoMessage");
   private static final String MISC_MODULE_CLASS_KILL_MESSAGE = new String("KillMessage");
   private static final String MISC_MODULE_CLASS_AUTO_COMMANDS = new String("AutoCommands");
   private static final String MISC_MODULE_CLASS_NAME_PROTECT = new String("NameProtect");
   private static final String MISC_MODULE_CLASS_AUTO_LEAVE = new String("AutoLeave");
   private static final String MISC_MODULE_CLASS_PVP_SAFE = new String("PvpSafe");
   private static final String MISC_MODULE_CLASS_STAFF_SEARCHER = new String("StaffSearcher");
   private static final String MISC_MODULE_CLASS_ANTI_SERVER_SWAP = new String("AntiServerSwap");
   private static final String MISC_MODULE_CLASS_NO_PUSH = new String("NoPush");
   private static final String MISC_MODULE_CLASS_AUTO_RESPAWN = new String("AutoRespawn");
   private static final String MISC_MODULE_CLASS_FIX_HP = new String("FixHP");
   private static final String MISC_MODULE_CLASS_HP_HELPER = new String("HpHelper");
   private static final String MISC_MODULE_CLASS_LEAVE_TRACKER = new String("LeaveTracker");
   private static final String MISC_MODULE_CLASS_FREE_CAM = new String("FreeCam");
   private static final String MISC_MODULE_CLASS_FREE_LOOK = new String("FreeLook");
   private static final String MISC_MODULE_CLASS_CLIENT_SOUNDS = new String("ClientSounds");
   private static final String MISC_MODULE_CLASS_OPTIMIZER = new String("Optimizer");
   private static final String MISC_MODULE_CLASS_BETTER_F3 = new String("BetterF3");
   private static final String MISC_MODULE_CLASS_MUSIC_PLAYER = new String("MusicPlayer");
   private static final String MISC_MODULE_CLASS_MCP = new String("MCP");
   private static final String MISC_MODULE_CLASS_PACKET_DEBUG = new String("PacketDebug");
   private static final String MISC_MODULE_CLASS_BOTS = new String("Bots");
   private static final String MISC_INTERACT_GROUP = new String("Interact");
   private static final String MISC_ITEMS_GROUP = new String("Items");
   private static final String MISC_INVENTORY_GROUP = new String("Inventory");
   private static final String MISC_SOCIAL_GROUP = new String("Social");
   private static final String MISC_CHAT_GROUP = new String("Chat");
   private static final String MISC_SAFETY_GROUP = new String("Safety");
   private static final String MISC_CAMERA_GROUP = new String("Camera");
   private static final String MISC_CLIENT_GROUP = new String("Client");
   private static final String MISC_SERVER_GROUP = new String("Server");
   private static final String SCRIPTS_GROUP = new String("Scripts");

   private static String groupTitle(Module module) {
      String className = module.getClass().getSimpleName();
      ModuleCategory category = module.getCategory();

      return switch (category) {
         case COMBAT -> {
            switch (className) {
               case "AttackAura":
               case "Aimbot":
               case "AimAssist":
               case "AiAimbot":
               case "AiTester":
               case "TriggerBot":
               case "ElytraTarget":
                  yield COMBAT_ATTACK_GROUP;
               case "AnchorAura":
               case "CrystalAura":
               case "AutoExplosion":
               case "FastBow":
               case "SpearExploit":
               case "AutoWebTrap":
               case "Blocker":
                  yield COMBAT_WEAPONS_GROUP;
               case "AutoTotem":
               case "AutoPotion":
               case "AutoSwap":
               case "ArrowSwap":
               case "AutoThrowModule":
               case "TargetPearl":
                  yield COMBAT_SUPPLIES_GROUP;
               default:
                  yield COMBAT_TWEAKS_GROUP;
            }
         }
         case MOVEMENT -> {
            switch (className) {
               case "Speed":
               case "Strafe":
               case "TargetStrafe":
               case "AutoSprint":
               case "Timer":
               case "WindHop":
               case "WaterSpeed":
                  yield MOVEMENT_SPEED_GROUP;
               case "Flight":
               case "AirJump":
               case "AirStuck":
               case "NoFall":
                  yield MOVEMENT_AIR_GROUP;
               case "ElytraFly":
               case "ElytraPlus":
               case "ElytraBooster":
               case "ElytraMotion":
               case "GrimGlide":
                  yield MOVEMENT_ELYTRA_GROUP;
               case "Spider":
               case "Jesus":
               case "NoClip":
               case "NoWeb":
               case "NoWebController":
                  yield MOVEMENT_TERRAIN_GROUP;
               default:
                  yield MOVEMENT_ASSIST_GROUP;
            }
         }
         case RENDER -> {
            switch (className) {
               case "ESP":
               case "EntityEsp1":
               case "BoxESP":
               case "SkeletonEsp":
               case "Chams":
               case "SeeInvisible":
               case "ChinaHat":
               case "ChinaHatCyber":
               case "FakePlayer":
               case "AntiAim":
               case "DeathAnimation":
               case "GhostHit":
                  yield RENDER_PLAYERS_GROUP;
               case "Hands":
               case "SwingAnimations":
               case "ViewModel":
               case "BowCharge":
                  yield RENDER_HAND_GROUP;
               case "Ambience":
               case "Atmosphere":
               case "FogAtmosphere":
               case "FullBright":
               case "Saturation":
               case "ShaderMist":
               case "HeatVeil":
               case "Beautiful":
               case "Beautification":
               case "RainEffect":
               case "WorldParticles":
               case "VoidButterflies":
               case "FireFly":
                  yield RENDER_ENVIRONMENT_GROUP;
               case "FreeCam":
               case "FreeLook":
               case "AspectRatio":
               case "MotionBlur":
                  yield RENDER_CAMERA_GROUP;
               case "BlockESP":
               case "BlockOverlay":
               case "WardenESP":
               case "HoleESP":
               case "Tracers":
               case "Arrows":
               case "FireworkESP":
               case "CustomCrystal":
               case "Trails":
               case "JumpCircle":
               case "HitEffect":
               case "HitMarkers":
               case "HitSonnar":
               case "ImpactNova":
               case "KillEffect":
               case "KillEffects":
               case "KillSpray":
               case "Particles":
               case "Cubes":
               case "CubeField":
               case "TNTEffect":
                  yield RENDER_HIGHLIGHTS_GROUP;
               default:
                  yield RENDER_HELPERS_GROUP;
            }
         }
         case MISC -> {
            switch (className) {
               case "AutoExtinguish":
               case "FastBreak":
               case "AutoTool":
               case "NoInteract":
               case "OpenWalls":
               case "ClickPearl":
               case "TapeMouse":
                  yield MISC_INTERACT_GROUP;
               case "ElytraSwap":
               case "PotionSwap":
               case "AutoPotionSwap":
               case "HeadSwap":
               case "ItemHelper":
               case "KitHelper":
               case "AimmingItems":
               case "AutoFish":
               case "AppleFarmer":
                  yield MISC_ITEMS_GROUP;
               case "AutoInventory":
               case "InventorySort":
               case "ItemScroller":
               case "ChestStealer":
               case "LockSlot":
               case "ItemFinder":
               case "GroundLoot":
               case "AutoVault":
                  yield MISC_INVENTORY_GROUP;
               case "Party":
               case "DiscordRPC":
               case "ClickFriend":
               case "TelegramLink":
               case "PlayerEmotes":
                  yield MISC_SOCIAL_GROUP;
               case "IRC":
               case "AutoMessage":
               case "KillMessage":
               case "AutoCommands":
               case "NameProtect":
                  yield MISC_CHAT_GROUP;
               case "AutoLeave":
               case "PvpSafe":
               case "StaffSearcher":
               case "AntiServerSwap":
               case "NoPush":
               case "AutoRespawn":
               case "FixHP":
               case "HpHelper":
               case "LeaveTracker":
                  yield MISC_SAFETY_GROUP;
               case "FreeCam":
               case "FreeLook":
                  yield MISC_CAMERA_GROUP;
               case "ClientSounds":
               case "Optimizer":
               case "BetterF3":
               case "MusicPlayer":
               case "MCP":
               case "PacketDebug":
               case "Bots":
                  yield MISC_CLIENT_GROUP;
               default:
                  yield MISC_SERVER_GROUP;
            }
         }
         case SCRIPTS -> SCRIPTS_GROUP;
         default -> category.getDisplayName();
      };
   }

   private ModuleBrowserGroups() {
   }

   public static List<ModuleBrowserGroups.Group> groupCards(List<ModuleCard> cards) {
      LinkedHashMap<String, List<ModuleCard>> cardsByGroup = new LinkedHashMap<>();

      for (ModuleCard card : cards) {
         String groupTitle = groupTitle(card.getModule());
         cardsByGroup.computeIfAbsent(groupTitle, ignoredTitle -> new ArrayList<>()).add(card);
      }

      ArrayList<ModuleBrowserGroups.Group> groups = new ArrayList<>();

      for (String orderedTitle : List.of(
         ORDER_ATTACK,
         ORDER_WEAPONS,
         ORDER_TWEAKS,
         ORDER_SUPPLIES,
         ORDER_SPEED,
         ORDER_AIR,
         ORDER_ELYTRA,
         ORDER_TERRAIN,
         ORDER_ASSIST,
         ORDER_PLAYERS,
         ORDER_HAND,
         ORDER_ENVIRONMENT,
         ORDER_HIGHLIGHTS,
         ORDER_CAMERA,
         ORDER_HELPERS,
         ORDER_INTERACT,
         ORDER_ITEMS,
         ORDER_INVENTORY,
         ORDER_SERVER,
         ORDER_SOCIAL,
         ORDER_CHAT,
         ORDER_SAFETY,
         ORDER_CLIENT,
         ORDER_SCRIPTS
      )) {
         List orderedRows = cardsByGroup.remove(orderedTitle);
         if (orderedRows != null) {
            groups.add(new ModuleBrowserGroups.Group(orderedTitle, orderedRows));
         }
      }

      cardsByGroup.forEach((remainingTitle, remainingRows) -> groups.add(new ModuleBrowserGroups.Group(remainingTitle, (List<ModuleCard>)remainingRows)));
      return groups;
   }

   public static record Group(String title, List<ModuleCard> rows) {
   }
}
