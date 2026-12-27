package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import dimasik.script.api.ClientEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
public final class ScriptClientEventBridge implements AutoCloseable {
   private static final String POSITION_X = new String("x");
   private final ScriptManager manager;
   private static final String POSITION_Y = new String("y");
   private static final String POSITION_Z = new String("z");
   private static final String ROTATION_YAW_KEY = new String("yaw");
   private final EventListener<ClientWorldTickEvent> worldTickListener = lowPriorityListener(var1x -> this.dispatchReadOnly(HOOK_TICK_PRE, Map::of));
   private final EventListener<PlayerTickEvent> playerTickListener = lowPriorityListener(var1x -> this.dispatchReadOnly(HOOK_UPDATE, Map::of));
   private final EventListener<PlayerTickEvent.Post> postPlayerTickListener = lowPriorityListener(var1x -> this.dispatchReadOnly(HOOK_UPDATE_POST, Map::of));
   private final EventListener<LocalPlayerMoveEvent> localPlayerMoveListener = lowPriorityListener(
      var1x -> this.dispatchCancellable(HOOK_MOTION, var1x, Map::of)
   );
   private final EventListener<ItemUseSlowdownEvent> itemUseSlowdownListener = lowPriorityListener(
      var1x -> this.dispatchCancellable(HOOK_NO_SLOW, var1x, Map::of)
   );
   private final EventListener<PlayerJumpEvent> jumpListener = lowPriorityListener(var1x -> this.dispatchReadOnly(HOOK_JUMP, Map::of));
   private final EventListener<PlayerPositionCorrectionEvent> positionCorrectionListener = lowPriorityListener(
      var1x -> this.dispatchReadOnly(HOOK_TELEPORTATION, Map::of)
   );
   private final EventListener<PlayerMoveEvent> playerMoveListener = lowPriorityListener(
      var1x -> this.dispatchMutable(
            MOVE_HOOK,
            () -> createEvent(
                  MOVE_EVENT_NAME,
                  positionPayload(var1x.getMovement()),
                  MOVEMENT_FIELDS,
                  Map.of(MOVE_X_LIMIT_KEY, 64.0, MOVE_Y_LIMIT_KEY, 64.0, MOVE_Z_LIMIT_KEY, 64.0),
                  true,
                  var1x.isCancelled()
               ),
            var1xxx -> {
               var1x.setMovement(
                  var1xxx.cancelled() ? Vec3.ZERO : new Vec3(var1xxx.number(MOVE_READ_X), var1xxx.number(MOVE_READ_Y), var1xxx.number(MOVE_READ_Z))
               );
               var1x.setCancelled(var1xxx.cancelled());
            }
         )
   );
   private final EventListener<MovementInputEvent> movementInputListener = lowPriorityListener(
      var1x -> this.dispatchMutable(
            MOVE_INPUT_HOOK,
            () -> {
               Map var1xx = Map.of(
                  MOVE_INPUT_FORWARD,
                  var1x.getForwardImpulse(),
                  MOVE_INPUT_STRAFE,
                  var1x.getLeftImpulse(),
                  MOVE_INPUT_UP,
                  var1x.isForwardPressed(),
                  MOVE_INPUT_DOWN,
                  var1x.isBackwardPressed(),
                  MOVE_INPUT_LEFT,
                  var1x.isLeftPressed(),
                  MOVE_INPUT_RIGHT,
                  var1x.isRightPressed(),
                  MOVE_INPUT_JUMP,
                  var1x.isJumping(),
                  MOVE_INPUT_SNEAK,
                  var1x.isSneaking(),
                  MOVE_INPUT_SPRINT,
                  var1x.isSprinting()
               );
               return createEvent(
                  MOVE_INPUT_EVENT_NAME,
                  var1xx,
                  var1xx.keySet(),
                  Map.of(MOVE_INPUT_FORWARD_LIMIT_KEY, 1.0, MOVE_INPUT_STRAFE_LIMIT_KEY, 1.0),
                  true,
                  var1x.isCancelled()
               );
            },
            var1xxx -> {
               var1x.setForwardImpulse((float)var1xxx.number(MOVE_INPUT_READ_FORWARD));
               var1x.setLeftImpulse((float)var1xxx.number(MOVE_INPUT_READ_STRAFE));
               var1x.setForwardPressed(var1xxx.bool(MOVE_INPUT_READ_UP));
               var1x.setBackwardPressed(var1xxx.bool(MOVE_INPUT_READ_DOWN));
               var1x.setLeftPressed(var1xxx.bool(MOVE_INPUT_READ_LEFT));
               var1x.setRightPressed(var1xxx.bool(MOVE_INPUT_READ_RIGHT));
               var1x.setJumping(var1xxx.bool(MOVE_INPUT_READ_JUMP));
               var1x.setSneaking(var1xxx.bool(MOVE_INPUT_READ_SNEAK));
               var1x.setSprinting(var1xxx.bool(MOVE_INPUT_READ_SPRINT));
               var1x.setCancelled(var1xxx.cancelled());
            }
         )
   );
   private final EventListener<PlayerSyncEvent> playerSyncListener = lowPriorityListener(
      var1x -> this.dispatchMutable(
            SYNC_HOOK,
            () -> createEvent(
                  SYNC_EVENT_NAME,
                  syncPayload(var1x),
                  Set.of(SYNC_WRITABLE_X, SYNC_WRITABLE_Y, SYNC_WRITABLE_Z, SYNC_WRITABLE_YAW, SYNC_WRITABLE_PITCH),
                  ROTATION_LIMITS,
                  true,
                  var1x.isCancelled()
               ),
            var1xxx -> {
               var1x.setPosition(new Vec3(var1xxx.number(SYNC_READ_X), var1xxx.number(SYNC_READ_Y), var1xxx.number(SYNC_READ_Z)));
               var1x.setYaw(readYaw(var1xxx));
               var1x.setPitch(readPitch(var1xxx));
               var1x.setCancelled(var1xxx.cancelled());
            }
         )
   );
   private final EventListener<PlayerSyncEvent.Post> postPlayerSyncListener = lowPriorityListener(
      var1x -> this.dispatchReadOnly(SYNC_POST_HOOK, () -> syncPayload(var1x))
   );
   private final EventListener<MouseTurnEvent> mouseTurnListener = lowPriorityListener(
      var1x -> this.dispatchMutable(
            MOUSE_MOVE_HOOK,
            () -> createEvent(
                  MOUSE_MOVE_EVENT_NAME,
                  rotationPayload(var1x.getDeltaX(), var1x.getDeltaY()),
                  ROTATION_FIELDS,
                  Map.of(MOUSE_MOVE_YAW, 3600.0, MOUSE_MOVE_PITCH, 3600.0),
                  true,
                  var1x.isCancelled()
               ),
            var1xxx -> {
               var1x.setDeltaX((float)var1xxx.number(MOUSE_MOVE_READ_YAW));
               var1x.setDeltaY((float)var1xxx.number(MOUSE_MOVE_READ_PITCH));
               var1x.setCancelled(var1xxx.cancelled());
            }
         )
   );
   private final EventListener<HudMouseClickEvent> hudMouseClickListener = lowPriorityListener(
      var1x -> this.dispatchCancellable(
            MOUSE_CLICK_HOOK, var1x, () -> Map.of(MOUSE_CLICK_X, var1x.getMouseX(), MOUSE_CLICK_Y, var1x.getMouseY(), MOUSE_CLICK_BUTTON, var1x.getButton())
         )
   );
   private final EventListener<InputKeyEvent> inputKeyListener = lowPriorityListener(
      var1x -> this.dispatchReadOnly(
            INPUT_HOOK,
            () -> Map.of(INPUT_KEY, var1x.getKeyCode(), INPUT_ACTION, var1x.getAction(), INPUT_SCREEN_OPEN, Minecraft.getInstance().gui.screen() != null)
         )
   );
   private final EventListener<CameraRotationEvent> cameraRotationListener = lowPriorityListener(
      var1x -> this.dispatchMutable(
            CAMERA_ROTATION_HOOK,
            () -> createEvent(CAMERA_ROTATION_EVENT_NAME, rotationPayload(var1x.getYaw(), var1x.getPitch()), ROTATION_FIELDS, ROTATION_LIMITS, false, false),
            var1xxx -> {
               var1x.setYaw(readYaw(var1xxx));
               var1x.setPitch(readPitch(var1xxx));
            }
         )
   );
   private final EventListener<FireworkRotationEvent> fireworkRotationListener = lowPriorityListener(
      var1x -> this.dispatchMutable(
            FIREWORK_TRAVEL_HOOK,
            () -> createEvent(FIREWORK_TRAVEL_EVENT_NAME, rotationPayload(var1x.getYaw(), var1x.getPitch()), ROTATION_FIELDS, ROTATION_LIMITS, false, false),
            var1xxx -> {
               var1x.setYaw(readYaw(var1xxx));
               var1x.setPitch(readPitch(var1xxx));
            }
         )
   );
   private final EventListener<LivingEntityTravelEvent> livingTravelListener = lowPriorityListener(
      var1x -> this.dispatchCancellable(TRAVELING_HOOK, var1x, () -> {
            LinkedHashMap var1xxx = new LinkedHashMap<>(entityPayload(var1x.getEntity()));
            var1xxx.put(TRAVELING_LOCAL_PLAYER, Boolean.valueOf(var1x.getEntity() == Minecraft.getInstance().player));
            return var1xxx;
         })
   );
   private final EventListener<PlayerAttackEvent> playerAttackListener = lowPriorityListener(
      var1x -> this.dispatchCancellable(ATTACK_ENTITY_HOOK, var1x, () -> entityPayload(var1x.getTarget()))
   );
   private final EventListener<AttackEntityEvent> attackEntityListener = lowPriorityListener(var1x -> this.dispatchReadOnly(ATTACK_HOOK, () -> {
         LinkedHashMap var1xx = new LinkedHashMap<>(entityPayload(var1x.getTarget()));
         var1xx.put(ATTACK_PHASE, var1x.getStage().name());
         return var1xx;
      }));
   private final EventListener<UseItemOnBlockEvent> useItemOnBlockListener = lowPriorityListener(
      var1x -> this.dispatchCancellable(
            RIGHT_CLICK_BLOCK_HOOK,
            var1x,
            () -> {
               BlockHitResult var1xx = var1x.getHitResult();
               BlockPos var2 = var1xx.getBlockPos();
               return Map.of(
                  RIGHT_CLICK_BLOCK_X,
                  var2.getX(),
                  RIGHT_CLICK_BLOCK_Y,
                  var2.getY(),
                  RIGHT_CLICK_BLOCK_Z,
                  var2.getZ(),
                  RIGHT_CLICK_BLOCK_FACE,
                  var1xx.getDirection().getName(),
                  RIGHT_CLICK_BLOCK_HAND,
                  var1x.getHand().name()
               );
            }
         )
   );
   private final EventListener<BlockDamageEvent> blockDamageListener = lowPriorityListener(
      var1x -> this.dispatchMutable(
            BLOCK_DAMAGE_HOOK,
            () -> {
               BlockPos var1xx = var1x.getPosition();
               return createEvent(
                  BLOCK_DAMAGE_EVENT_NAME,
                  Map.of(
                     BLOCK_DAMAGE_X,
                     var1xx.getX(),
                     BLOCK_DAMAGE_Y,
                     var1xx.getY(),
                     BLOCK_DAMAGE_Z,
                     var1xx.getZ(),
                     BLOCK_DAMAGE_TYPE,
                     BuiltInRegistries.BLOCK.getKey(var1x.getBlockState().getBlock()).toString(),
                     BLOCK_DAMAGE_FACE,
                     var1x.getFace().getName(),
                     BLOCK_DAMAGE_PHASE,
                     var1x.getPhase().name()
                  ),
                  Set.of(),
                  Map.of(),
                  var1x.getPhase() == BlockDamageEvent.Phase.START,
                  var1x.isCancelled()
               );
            },
            var1xxx -> {
               if (var1x.getPhase() == BlockDamageEvent.Phase.START) {
                  var1x.setCancelled(var1xxx.cancelled());
               }
            }
         )
   );
   private final EventListener<BlockDestroyDelayEvent> blockDestroyDelayListener = lowPriorityListener(
      var1x -> this.dispatchMutable(
            BREAK_DELAY_HOOK,
            () -> createEvent(
                  BREAK_DELAY_EVENT_NAME,
                  Map.of(BREAK_DELAY_DELAY, var1x.getDelay(), BREAK_DELAY_CLEAR, var1x.shouldClearDelay()),
                  Set.of(BREAK_DELAY_WRITABLE_CLEAR),
                  Map.of(),
                  false,
                  false
               ),
            var1xxx -> var1x.setClearDelay(var1x.shouldClearDelay() || var1xxx.bool(BREAK_DELAY_READ_CLEAR))
         )
   );
   private final EventListener<HoveredSlotEvent> hoveredSlotListener = lowPriorityListener(
      var1x -> this.dispatchReadOnly(
            SLOT_HOOK,
            () -> {
               Slot var1xx = var1x.getSlot();
               ItemStack var2 = var1xx == null ? ItemStack.EMPTY : var1xx.getItem();
               return Map.of(
                  SLOT_CONTAINER_ID,
                  var1x.getScreen().getMenu().containerId,
                  SLOT_SLOT,
                  var1xx == null ? -1 : var1xx.index,
                  SLOT_TYPE,
                  BuiltInRegistries.ITEM.getKey(var2.getItem()).toString(),
                  SLOT_COUNT,
                  var2.getCount(),
                  SLOT_TITLE,
                  var1x.getScreen().getTitle().getString()
               );
            }
         )
   );
   private static final String ROTATION_PITCH_KEY = new String("pitch");
   private static final String ROTATION_READ_YAW_KEY = new String("yaw");
   private static final String ROTATION_READ_PITCH_KEY = new String("pitch");
   private static final String ENTITY_ID = new String("id");
   private static final String ENTITY_NAME = new String("name");
   private static final String ENTITY_X = new String("x");
   private static final String ENTITY_Y = new String("y");
   private static final String ENTITY_Z = new String("z");
   private static final String SYNC_ON_GROUND = new String("onGround");
   private static final String SLOT_HOOK = new String("EventSlot");
   private static final String SLOT_CONTAINER_ID = new String("containerId");
   private static final String SLOT_SLOT = new String("slot");
   private static final String SLOT_TYPE = new String("type");
   private static final String SLOT_COUNT = new String("count");
   private static final String SLOT_TITLE = new String("title");
   private static final String BREAK_DELAY_HOOK = new String("EventBreakDelay");
   private static final String BREAK_DELAY_READ_CLEAR = new String("clear");
   private static final String BREAK_DELAY_EVENT_NAME = new String("EventBreakDelay");
   private static final String BREAK_DELAY_DELAY = new String("delay");
   private static final String BREAK_DELAY_CLEAR = new String("clear");
   private static final String BREAK_DELAY_WRITABLE_CLEAR = new String("clear");
   private static final String BLOCK_DAMAGE_HOOK = new String("EventBlockDamage");
   private static final String BLOCK_DAMAGE_EVENT_NAME = new String("EventBlockDamage");
   private static final String BLOCK_DAMAGE_X = new String("x");
   private static final String BLOCK_DAMAGE_Y = new String("y");
   private static final String BLOCK_DAMAGE_Z = new String("z");
   private static final String BLOCK_DAMAGE_TYPE = new String("type");
   private static final String BLOCK_DAMAGE_FACE = new String("face");
   private static final String BLOCK_DAMAGE_PHASE = new String("phase");
   private static final String RIGHT_CLICK_BLOCK_HOOK = new String("EventRightClickBlock");
   private static final String RIGHT_CLICK_BLOCK_X = new String("x");
   private static final String RIGHT_CLICK_BLOCK_Y = new String("y");
   private static final String RIGHT_CLICK_BLOCK_Z = new String("z");
   private static final String RIGHT_CLICK_BLOCK_FACE = new String("face");
   private static final String RIGHT_CLICK_BLOCK_HAND = new String("hand");
   private static final String ATTACK_HOOK = new String("EventAttack");
   private static final String ATTACK_PHASE = new String("phase");
   private static final String ATTACK_ENTITY_HOOK = new String("EventAttackEntity");
   private static final String TRAVELING_HOOK = new String("EventTraveling");
   private static final String TRAVELING_LOCAL_PLAYER = new String("localPlayer");
   private static final String FIREWORK_TRAVEL_HOOK = new String("EventTravel");
   private static final String FIREWORK_TRAVEL_EVENT_NAME = new String("EventTravel");
   private static final String CAMERA_ROTATION_HOOK = new String("EventCameraRotation");
   private static final String CAMERA_ROTATION_EVENT_NAME = new String("EventCameraRotation");
   private static final String INPUT_HOOK = new String("EventInput");
   private static final String INPUT_KEY = new String("key");
   private static final String INPUT_ACTION = new String("action");
   private static final String INPUT_SCREEN_OPEN = new String("screenOpen");
   private static final String MOUSE_CLICK_HOOK = new String("EventMouseClick");
   private static final String MOUSE_CLICK_X = new String("x");
   private static final String MOUSE_CLICK_Y = new String("y");
   private static final String MOUSE_CLICK_BUTTON = new String("button");
   private static final String MOUSE_MOVE_HOOK = new String("EventMouseMove");
   private static final String MOUSE_MOVE_READ_YAW = new String("yaw");
   private static final String MOUSE_MOVE_READ_PITCH = new String("pitch");
   private static final String MOUSE_MOVE_EVENT_NAME = new String("EventMouseMove");
   private static final String MOUSE_MOVE_YAW = new String("yaw");
   private static final String MOUSE_MOVE_PITCH = new String("pitch");
   private static final String SYNC_POST_HOOK = new String("EventSync.Post");
   private static final String SYNC_HOOK = new String("EventSync");
   private static final String SYNC_READ_X = new String("x");
   private static final double MOUSE_MOVE_YAW_LIMIT = 3600.0;
   private static final String SYNC_READ_Y = new String("y");
   private static final double MOUSE_MOVE_PITCH_LIMIT = 3600.0;
   private static final String SYNC_READ_Z = new String("z");
   private static final String SYNC_EVENT_NAME = new String("EventSync");
   private static final String SYNC_WRITABLE_X = new String("x");
   private static final String SYNC_WRITABLE_Y = new String("y");
   private static final String SYNC_WRITABLE_Z = new String("z");
   private static final String SYNC_WRITABLE_YAW = new String("yaw");
   private static final String SYNC_WRITABLE_PITCH = new String("pitch");
   private static final String MOVE_INPUT_HOOK = new String("EventMoveInput");
   private static final String MOVE_INPUT_READ_FORWARD = new String("forward");
   private static final String MOVE_INPUT_READ_STRAFE = new String("strafe");
   private static final String MOVE_INPUT_READ_UP = new String("up");
   private static final String MOVE_INPUT_READ_DOWN = new String("down");
   private static final String MOVE_INPUT_READ_LEFT = new String("left");
   private static final String MOVE_INPUT_READ_RIGHT = new String("right");
   private static final String MOVE_INPUT_READ_JUMP = new String("jump");
   private static final String MOVE_INPUT_READ_SNEAK = new String("sneak");
   private static final String MOVE_INPUT_READ_SPRINT = new String("sprint");
   private static final String MOVE_INPUT_FORWARD = new String("forward");
   private static final String MOVE_INPUT_STRAFE = new String("strafe");
   private static final String MOVE_INPUT_UP = new String("up");
   private static final String MOVE_INPUT_DOWN = new String("down");
   private static final String MOVE_INPUT_LEFT = new String("left");
   private static final String MOVE_INPUT_RIGHT = new String("right");
   private static final String MOVE_INPUT_JUMP = new String("jump");
   private static final String MOVE_INPUT_SNEAK = new String("sneak");
   private static final String MOVE_INPUT_SPRINT = new String("sprint");
   private static final String MOVE_INPUT_EVENT_NAME = new String("EventMoveInput");
   private static final String MOVE_INPUT_FORWARD_LIMIT_KEY = new String("forward");
   private static final String MOVE_INPUT_STRAFE_LIMIT_KEY = new String("strafe");
   private static final String MOVE_HOOK = new String("EventMove");
   private static final String MOVE_READ_X = new String("x");
   private static final String MOVE_READ_Y = new String("y");
   private static final String MOVE_READ_Z = new String("z");
   private static final String MOVE_EVENT_NAME = new String("EventMove");
   private static final String MOVE_X_LIMIT_KEY = new String("x");
   private static final String MOVE_Y_LIMIT_KEY = new String("y");
   private static final String MOVE_Z_LIMIT_KEY = new String("z");
   private static final String HOOK_TELEPORTATION = new String("EventTeleportation");
   private static final String HOOK_JUMP = new String("EventJump");
   private static final double MOVE_X_LIMIT = 64.0;
   private static final String HOOK_NO_SLOW = new String("EventNoSlow");
   private static final double MOVE_Y_LIMIT = 64.0;
   private static final String HOOK_MOTION = new String("EventMotion");
   private static final double MOVE_Z_LIMIT = 64.0;
   private static final String HOOK_UPDATE_POST = new String("EventUpdate.Post");
   private static final String HOOK_UPDATE = new String("EventUpdate");
   private static final String HOOK_TICK_PRE = new String("EventTickPre");
   private static final String KNOWN_TICK_PRE = new String("EventTickPre");
   private static final String KNOWN_UPDATE = new String("EventUpdate");
   private static final String KNOWN_UPDATE_POST = new String("EventUpdate.Post");
   private static final String KNOWN_MOTION = new String("EventMotion");
   private static final String KNOWN_MOVE = new String("EventMove");
   private static final String KNOWN_MOVE_INPUT = new String("EventMoveInput");
   private static final String KNOWN_SYNC = new String("EventSync");
   private static final String KNOWN_SYNC_POST = new String("EventSync.Post");
   private static final String KNOWN_MOUSE_MOVE = new String("EventMouseMove");
   private static final String KNOWN_MOUSE_CLICK = new String("EventMouseClick");
   private static final String KNOWN_INPUT = new String("EventInput");
   private static final String KNOWN_CAMERA_ROTATION = new String("EventCameraRotation");
   private static final String KNOWN_TRAVEL = new String("EventTravel");
   private static final String KNOWN_TRAVELING = new String("EventTraveling");
   private static final String KNOWN_JUMP = new String("EventJump");
   private static final String KNOWN_NO_SLOW = new String("EventNoSlow");
   private static final String KNOWN_ATTACK_ENTITY = new String("EventAttackEntity");
   private static final String KNOWN_ATTACK = new String("EventAttack");
   private static final String KNOWN_RIGHT_CLICK_BLOCK = new String("EventRightClickBlock");
   private static final String KNOWN_BLOCK_DAMAGE = new String("EventBlockDamage");
   private static final String KNOWN_BREAK_DELAY = new String("EventBreakDelay");
   private static final String KNOWN_SLOT = new String("EventSlot");
   private static final String KNOWN_TELEPORTATION = new String("EventTeleportation");
   private static final String WRITABLE_X = new String("x");
   private static final String WRITABLE_Y = new String("y");
   private static final String WRITABLE_Z = new String("z");
   private static final String WRITABLE_YAW = new String("yaw");
   private static final String WRITABLE_PITCH = new String("pitch");
   private static final String WRITABLE_YAW_LIMIT_KEY = new String("yaw");
   private static final String WRITABLE_PITCH_LIMIT_KEY = new String("pitch");
   static final Set<String> KNOWN_HOOKS = Set.of(
      KNOWN_TICK_PRE,
      KNOWN_UPDATE,
      KNOWN_UPDATE_POST,
      KNOWN_MOTION,
      KNOWN_MOVE,
      KNOWN_MOVE_INPUT,
      KNOWN_SYNC,
      KNOWN_SYNC_POST,
      KNOWN_MOUSE_MOVE,
      KNOWN_MOUSE_CLICK,
      KNOWN_INPUT,
      KNOWN_CAMERA_ROTATION,
      KNOWN_TRAVEL,
      KNOWN_TRAVELING,
      KNOWN_JUMP,
      KNOWN_NO_SLOW,
      KNOWN_ATTACK_ENTITY,
      KNOWN_ATTACK,
      KNOWN_RIGHT_CLICK_BLOCK,
      KNOWN_BLOCK_DAMAGE,
      KNOWN_BREAK_DELAY,
      KNOWN_SLOT,
      KNOWN_TELEPORTATION
   );
   private static final Set<String> MOVEMENT_FIELDS = Set.of(WRITABLE_X, WRITABLE_Y, WRITABLE_Z);
   private static final Set<String> ROTATION_FIELDS = Set.of(WRITABLE_YAW, WRITABLE_PITCH);
   private static final double WRITABLE_YAW_LIMIT = 1000000.0;
   private static final Map<String, Double> ROTATION_LIMITS = Map.of(WRITABLE_YAW_LIMIT_KEY, 1000000.0, WRITABLE_PITCH_LIMIT_KEY, 90.0);
   private static final double WRITABLE_PITCH_LIMIT = 90.0;

   private static Map<String, Object> rotationPayload(float yaw, float pitch) {
      return Map.of(ROTATION_YAW_KEY, yaw, ROTATION_PITCH_KEY, pitch);
   }

   private static float readYaw(ClientEvent event) {
      return (float)event.number(ROTATION_READ_YAW_KEY);
   }

   @Override
   public void close() {
      DimasikClient.getInstance().getEventBus().unregister(this);
   }

   private static ClientEvent createEvent(
      String name, Map<String, Object> values, Set<String> writableFields, Map<String, Double> limits, boolean cancellable, boolean cancelled
   ) {
      return new ClientEvent(name, values, writableFields, limits, cancellable, cancelled);
   }

   private static <T extends Event> EventListener<T> lowPriorityListener(final Consumer<T> consumer) {
      return new EventListener<T>() {
         private static final int ЕЖк = Integer.MIN_VALUE;

         @Override
         public int getPriority() {
            return Integer.MIN_VALUE;
         }

         @Override
         public void onEvent(T event) {
            consumer.accept(event);
         }
      };
   }

   ScriptClientEventBridge(ScriptManager manager) {
      this.manager = manager;
   }

   private static Map<String, Object> entityPayload(Entity entity) {
      return Map.of(
         ENTITY_ID, entity.getId(), ENTITY_NAME, entity.getName().getString(), ENTITY_X, entity.getX(), ENTITY_Y, entity.getY(), ENTITY_Z, entity.getZ()
      );
   }

   private void dispatchMutable(String name, Supplier<ClientEvent> event, Consumer<ClientEvent> applyChanges) {
      this.manager.dispatchClientEvent(name, event, applyChanges);
   }

   private void dispatchReadOnly(String name, Supplier<Map<String, Object>> values) {
      this.manager.dispatchClientEvent(name, () -> createEvent(name, values.get(), Set.of(), Map.of(), false, false), var0 -> {
      });
   }

   private void dispatchCancellable(String name, CancellableEvent event, Supplier<Map<String, Object>> values) {
      this.manager
         .dispatchClientEvent(
            name, () -> createEvent(name, values.get(), Set.of(), Map.of(), true, event.isCancelled()), var1x -> event.setCancelled(var1x.cancelled())
         );
   }

   private static float readPitch(ClientEvent event) {
      return (float)event.number(ROTATION_READ_PITCH_KEY);
   }

   private static Map<String, Object> syncPayload(PlayerSyncEvent event) {
      LinkedHashMap values = new LinkedHashMap<>(positionPayload(event.getPosition()));
      values.putAll(rotationPayload(event.getYaw(), event.getPitch()));
      values.put(SYNC_ON_GROUND, Boolean.valueOf(event.isOnGround()));
      return values;
   }

   void register() {
      DimasikClient.getInstance().getEventBus().register(this);
   }

   private static Map<String, Object> positionPayload(Vec3 position) {
      return Map.of(POSITION_X, position.x, POSITION_Y, position.y, POSITION_Z, position.z);
   }
}
