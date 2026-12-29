package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import dimasik.script.api.Block;
import dimasik.script.api.Entity;
import dimasik.script.api.EntityAttributes;
import dimasik.script.api.EntityDetails;
import dimasik.script.api.Equipment;
import dimasik.script.api.Item;
import dimasik.script.api.ItemCooldown;
import dimasik.script.api.PlayerStatus;
import dimasik.script.api.ScoreboardObjective;
import dimasik.script.api.ScoreboardScore;
import dimasik.script.api.ServerInfo;
import dimasik.script.api.StatusEffect;
import dimasik.script.api.World;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerScoreEntry;
import net.minecraft.world.scores.Scoreboard;
import sg.mx.ItemCooldownInstanceAccessor;
import sg.mx.ItemCooldownsAccessor;
public final class ScriptGameAccess {
   private static final String ITEM_REQUIRED_MESSAGE = new String("Item type is required");
   private static final String SINGLEPLAYER_ADDRESS = new String("Singleplayer");
   private static final float UNKNOWN_ENTITY_SCORE = -1.0F;
   private static final float SCORE_UNAVAILABLE = -1.0F;
   private static final float NO_OBJECTIVE_SCORE = -1.0F;
   private static final float NO_ENTRY_SCORE = -1.0F;
   private static final long MAX_ABSOLUTE_X = 30000000L;
   private static final long MAX_ABSOLUTE_Z = 30000000L;
   private static final String INVALID_HOTBAR_SLOT_MESSAGE = new String("Hotbar slot must be 0..8");
   private static final String INVALID_ANGLES_MESSAGE = new String("Angles must be finite");
   private static final float YAW_PERIOD = 360.0F;
   private static final float MIN_PITCH = -90.0F;
   private static final float MAX_PITCH = 90.0F;
   private static final double MAX_ATTACK_DISTANCE_SQUARED = 36.0;

   static EntityDetails entityDetails(int entityId) {
      Minecraft minecraft = Minecraft.getInstance();
      if (minecraft.level == null) {
         return missingEntityDetails(entityId);
      } else if (minecraft.level.getEntity(entityId) instanceof LivingEntity entity) {
         float belowNameValue = belowNameScore(entity);
         float health = entity.getHealth();
         Vec3 velocity = entity.getDeltaMovement();
         double distance = minecraft.player == null ? Double.NaN : (double)minecraft.player.distanceTo(entity);
         boolean visible = minecraft.player != null && minecraft.player.hasLineOfSight(entity);
         return new EntityDetails(
            true,
            entityId,
            health,
            belowNameValue,
            belowNameValue >= 0.0F ? belowNameValue : health,
            entity.getAbsorptionAmount(),
            distance,
            visible,
            entity.getYRot(),
            entity.getXRot(),
            velocity.x,
            velocity.y,
            velocity.z,
            equipment(entity),
            attributes(entity),
            statusEffects(entity),
            entity.isUsingItem(),
            entity.getTicksUsingItem(),
            entity.getUseItemRemainingTicks()
         );
      } else {
         return missingEntityDetails(entityId);
      }
   }

   static World worldView() {
      ClientLevel world = Minecraft.getInstance().level;
      return world == null
         ? new World(false, "", 0L, false, false)
         : new World(true, world.dimension().identifier().toString(), world.getGameTime(), world.isRaining(), world.isThundering());
   }

   static List<ScoreboardObjective> scoreboard() {
      ClientLevel world = Minecraft.getInstance().level;
      if (world == null) {
         return List.of();
      } else {
         Scoreboard scoreboard = world.getScoreboard();
         ArrayList objectives = new ArrayList();

         for (Objective objective : scoreboard.getObjectives()) {
            ArrayList displaySlots = new ArrayList();

            for (DisplaySlot displaySlot : DisplaySlot.values()) {
               if (scoreboard.getDisplayObjective(displaySlot) == objective) {
                  displaySlots.add(displaySlot.getSerializedName());
               }
            }

            ArrayList scores = new ArrayList();

            for (PlayerScoreEntry score : scoreboard.listPlayerScores(objective)) {
               String displayName = score.ownerName().getString();
               scores.add(new ScoreboardScore(score.owner(), displayName, score.value(), score.isHidden(), displayName + " " + score.value()));
            }

            objectives.add(
               new ScoreboardObjective(
                  objective.getName(), objective.getDisplayName().getString(), objective.getRenderType().name().toLowerCase(Locale.ROOT), displaySlots, scores
               )
            );
         }

         return List.copyOf(objectives);
      }
   }

   private static float belowNameScore(LivingEntity entity) {
      ClientLevel world = Minecraft.getInstance().level;
      if (world != null && entity instanceof Player) {
         Objective objective = world.getScoreboard().getDisplayObjective(DisplaySlot.BELOW_NAME);
         if (objective == null) {
            return -1.0F;
         } else {
            String ownerName = entity.getScoreboardName();

            for (PlayerScoreEntry score : world.getScoreboard().listPlayerScores(objective)) {
               if (score.owner().equals(ownerName)) {
                  return (float)score.value();
               }
            }

            return -1.0F;
         }
      } else {
         return -1.0F;
      }
   }

   static boolean useItem(boolean offHand) {
      Minecraft minecraft = Minecraft.getInstance();
      if (minecraft.player != null && minecraft.gameMode != null && minecraft.screen == null) {
         minecraft.gameMode.useItem(minecraft.player, offHand ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND);
         return true;
      } else {
         return false;
      }
   }

   static List<Entity> entities() {
      ClientLevel world = Minecraft.getInstance().level;
      if (world == null) {
         return List.of();
      } else {
         ArrayList entities = new ArrayList();

         for (net.minecraft.world.entity.Entity entity : world.entitiesForRendering()) {
            if (entities.size() == 512) {
               break;
            }

            entities.add(entityView(entity));
         }

         return List.copyOf(entities);
      }
   }

   static ServerInfo serverInfo() {
      Minecraft minecraft = Minecraft.getInstance();
      ClientPacketListener connection = minecraft.getConnection();
      boolean connected = connection != null && minecraft.player != null;
      boolean singleplayer = minecraft.hasSingleplayerServer();
      String address = singleplayer ? SINGLEPLAYER_ADDRESS : (minecraft.getCurrentServer() == null ? "" : minecraft.getCurrentServer().ip);
      int latency = -1;
      if (connected) {
         PlayerInfo playerInfo = connection.getPlayerInfo(minecraft.player.getUUID());
         if (playerInfo != null) {
            latency = playerInfo.getLatency();
         }
      }

      String dimension = minecraft.level == null ? "" : minecraft.level.dimension().identifier().toString();
      return new ServerInfo(connected, singleplayer, address, latency, ServerTickRateEstimator.getTicksPerSecond(), dimension);
   }

   private static List<StatusEffect> statusEffects(LivingEntity entity) {
      ArrayList effects = new ArrayList();

      for (MobEffectInstance effect : entity.getActiveEffects()) {
         effects.add(
            new StatusEffect(
               BuiltInRegistries.MOB_EFFECT.getKey((MobEffect)effect.getEffect().value()).toString(),
               effect.getAmplifier(),
               effect.getDuration(),
               effect.isInfiniteDuration(),
               effect.isAmbient(),
               effect.isVisible(),
               effect.showIcon()
            )
         );
      }

      return List.copyOf(effects);
   }

   static PlayerStatus playerStatus() {
      LocalPlayer player = Minecraft.getInstance().player;
      return player == null
         ? new PlayerStatus(missingEntityDetails(-1), 0, 0.0F, 0.0F)
         : new PlayerStatus(
            entityDetails(player.getId()), player.getFoodData().getFoodLevel(), player.getFoodData().getSaturationLevel(), player.getAttackStrengthScale(0.0F)
         );
   }

   static boolean attack(int entityId) {
      Minecraft minecraft = Minecraft.getInstance();
      if (minecraft.player != null && minecraft.level != null && minecraft.gameMode != null && minecraft.screen == null) {
         net.minecraft.world.entity.Entity target = minecraft.level.getEntity(entityId);
         if (target != null && target != minecraft.player && target.isAlive() && !(minecraft.player.distanceToSqr(target) > 36.0)) {
            minecraft.gameMode.attack(minecraft.player, target);
            minecraft.player.swing(InteractionHand.MAIN_HAND);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   static Block blockView(int x, int y, int z) {
      ClientLevel world = Minecraft.getInstance().level;
      BlockPos position = new BlockPos(x, y, z);
      if (world != null
         && Math.abs((long)x) <= 30000000L
         && Math.abs((long)z) <= 30000000L
         && y >= world.getMinY()
         && y <= world.getMaxY()
         && world.hasChunkAt(position)) {
         BlockState state = world.getBlockState(position);
         return new Block(true, x, y, z, BuiltInRegistries.BLOCK.getKey(state.getBlock()).toString(), state.isAir(), state.isSolidRender());
      } else {
         return new Block(false, x, y, z, "", false, false);
      }
   }

   private static Item itemView(ItemStack stack) {
      return stack != null && !stack.isEmpty()
         ? new Item(
            -1,
            BuiltInRegistries.ITEM.getKey(stack.getItem()).toString(),
            stack.getHoverName().getString(),
            stack.getCount(),
            stack.getDamageValue(),
            stack.getMaxDamage()
         )
         : emptyItem();
   }

   private static Equipment equipment(LivingEntity entity) {
      return new Equipment(
         itemView(entity.getMainHandItem()),
         itemView(entity.getOffhandItem()),
         itemView(entity.getItemBySlot(EquipmentSlot.HEAD)),
         itemView(entity.getItemBySlot(EquipmentSlot.CHEST)),
         itemView(entity.getItemBySlot(EquipmentSlot.LEGS)),
         itemView(entity.getItemBySlot(EquipmentSlot.FEET))
      );
   }

   static List<Item> inventory() {
      LocalPlayer player = Minecraft.getInstance().player;
      if (player == null) {
         return List.of();
      } else {
         ArrayList items = new ArrayList();

         for (int slot = 0; slot < player.getInventory().getContainerSize(); slot++) {
            ItemStack stack = player.getInventory().getItem(slot);
            items.add(
               new Item(
                  slot,
                  BuiltInRegistries.ITEM.getKey(stack.getItem()).toString(),
                  stack.getHoverName().getString(),
                  stack.getCount(),
                  stack.getDamageValue(),
                  stack.getMaxDamage()
               )
            );
         }

         return List.copyOf(items);
      }
   }

   static boolean look(float yaw, float pitch) {
      if (Float.isFinite(yaw) && Float.isFinite(pitch)) {
         LocalPlayer player = Minecraft.getInstance().player;
         if (player == null) {
            return false;
         } else {
            player.setYRot(yaw % 360.0F);
            player.setXRot(Math.clamp(pitch, -90.0F, 90.0F));
            return true;
         }
      } else {
         throw new IllegalArgumentException(INVALID_ANGLES_MESSAGE);
      }
   }

   private static Item emptyItem() {
      return new Item(-1, "", "", 0, 0, 0);
   }

   private static EntityAttributes attributes(LivingEntity entity) {
      return new EntityAttributes(
         entity.getAttributeValue(Attributes.MAX_HEALTH),
         entity.getAttributeValue(Attributes.ARMOR),
         entity.getAttributeValue(Attributes.ARMOR_TOUGHNESS),
         entity.getAttributeValue(Attributes.ATTACK_DAMAGE),
         entity.getAttributeValue(Attributes.ATTACK_SPEED),
         entity.getAttributeValue(Attributes.MOVEMENT_SPEED),
         entity.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE)
      );
   }

   static ItemCooldown itemCooldown(String itemType) {
      if (itemType != null && !itemType.isBlank()) {
         String namespacedId = itemType.indexOf(58) < 0 ? "minecraft:" + itemType : itemType;
         ResourceLocation identifier = ResourceLocation.tryParse(namespacedId.toLowerCase(Locale.ROOT));
         if (identifier != null && BuiltInRegistries.ITEM.containsKey(identifier)) {
            LocalPlayer player = Minecraft.getInstance().player;
            if (player == null) {
               return new ItemCooldown(false, 0, 0, 0.0F);
            } else {
               ItemStack stack = new ItemStack((ItemLike)BuiltInRegistries.ITEM.getValue(identifier));
               ItemCooldowns cooldowns = player.getCooldowns();
               ItemCooldownsAccessor cooldownsAccessor = (ItemCooldownsAccessor)cooldowns;
               Object entry = cooldownsAccessor.getCooldownEntries().get(cooldownsAccessor.invokeGetCooldownGroup(stack));
               if (entry == null) {
                  return new ItemCooldown(false, 0, 0, 0.0F);
               } else {
                  ItemCooldownInstanceAccessor entryAccessor = (ItemCooldownInstanceAccessor)entry;
                  int durationTicks = Math.max(0, entryAccessor.getEndTick() - entryAccessor.getStartTick());
                  int remainingTicks = Math.max(0, entryAccessor.getEndTick() - cooldownsAccessor.getCooldownTick());
                  float percent = cooldowns.getCooldownPercent(stack, 0.0F);
                  return new ItemCooldown(remainingTicks > 0, remainingTicks, durationTicks, Math.clamp(percent, 0.0F, 1.0F));
               }
            }
         } else {
            throw new IllegalArgumentException("Unknown item: " + itemType);
         }
      } else {
         throw new IllegalArgumentException(ITEM_REQUIRED_MESSAGE);
      }
   }

   static Entity entityView(net.minecraft.world.entity.Entity entity) {
      return new Entity(
         entity.getId(),
         BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()).toString(),
         entity.getName().getString(),
         entity.getX(),
         entity.getY(),
         entity.getZ(),
         entity.getBbWidth(),
         entity.getBbHeight(),
         entity instanceof LivingEntity livingEntity ? livingEntity.getHealth() : 0.0F,
         entity.isAlive(),
         entity instanceof Player
      );
   }

   static boolean selectSlot(int slot) {
      if (slot >= 0 && slot <= 8) {
         LocalPlayer player = Minecraft.getInstance().player;
         if (player == null) {
            return false;
         } else {
            player.getInventory().setSelectedSlot(slot);
            return true;
         }
      } else {
         throw new IllegalArgumentException(INVALID_HOTBAR_SLOT_MESSAGE);
      }
   }

   private static EntityDetails missingEntityDetails(int entityId) {
      Item emptyItem = emptyItem();
      return new EntityDetails(
         false,
         entityId,
         0.0F,
         -1.0F,
         0.0F,
         0.0F,
         Double.NaN,
         false,
         0.0F,
         0.0F,
         0.0,
         0.0,
         0.0,
         new Equipment(emptyItem, emptyItem, emptyItem, emptyItem, emptyItem, emptyItem),
         new EntityAttributes(0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0),
         List.of(),
         false,
         0,
         0
      );
   }
}
