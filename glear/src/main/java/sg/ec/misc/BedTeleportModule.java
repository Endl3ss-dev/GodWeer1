package sg.ec.misc;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import java.util.Arrays;
import java.util.function.Predicate;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import sg.ec.BedRouteFinder;
import sg.ec.BlockDamageEvent;
import sg.ec.BooleanSetting;
import sg.ec.BotWorldContexts;
import sg.ec.ChatMessages;
import sg.ec.DimasikClient;
import sg.ec.EventListener;
import sg.ec.LocalPlayerMoveEvent;
import sg.ec.Module;
import sg.ec.ModuleCategory;
import sg.ec.PlayerPositionCorrectionEvent;
import sg.ec.PlayerSyncEvent;
import sg.ec.PlayerTickEvent;
import sg.ec.Setting;
import sg.ec.SilentPacketSender;
import sg.ec.SliderSetting;

/**
 * Teleports to enemy beds one after another and breaks them.
 *
 * <p>The vanilla server accepts a move when the squared distance from the position at the start of
 * the server tick is at most {@code 100 * packets} (up to 5 packets). With equal steps this holds for
 * every packet count when a step is at most {@code 10 / sqrt(5) = 4.47} blocks, hence the 4.4 default.
 */
public class BedTeleportModule extends Module {
   private static final String MODULE_NAME = "BedTeleport";
   private static final String MODULE_DESCRIPTION = "Телепортирует к чужим кроватям в BedWars и ломает их";
   private static final String BED_BROKEN_MESSAGE = "BedTeleport: кровать сломана";
   private static final String NO_ARMOR_COLOR_MESSAGE = "BedTeleport: нет окрашенной брони, цвет своей кровати неизвестен";
   private static final Predicate<BlockState> IS_BED = BedTeleportModule::isBedFoot;
   private static final EquipmentSlot[] ARMOR_SLOTS = {EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET, EquipmentSlot.HEAD};
   private static final int NO_COLOR = -1;
   private static final double REACH_MARGIN = 0.2;
   /** Every packet reports onGround, so falls of up to 3 blocks between packets deal no damage. */
   private static final double MAX_DESCENT = 2.9;
   private static final double MAX_START_FALL = 2.0;
   private static final int CHUNKS_PER_TICK = 48;
   private static final int EXPANSIONS_PER_TICK = 2500;
   private static final int SCAN_INTERVAL_TICKS = 20;
   private static final int ROLLBACK_PAUSE_TICKS = 2;
   private static final int LANDING_TIMEOUT_TICKS = 10;
   private static final int MINING_TIMEOUT_TICKS = 100;
   private static final int REFUSAL_TIMEOUT_TICKS = 15;
   private static final double MIN_ROLLBACK_PROGRESS = 4.0;
   private static final int MAX_FAILURES = 3;
   private static final int SKIP_TICKS = 200;
   private static final int COLOR_COUNT = 16;
   private static final int UNKNOWN_HEIGHT = Integer.MIN_VALUE;
   private static final int SAME_HEIGHT_TOLERANCE = 1;
   private static final int DECOR_HEIGHT_DIFFERENCE = 4;
   /** Bed defence rarely grows above this many blocks, anything higher is a building. */
   private static final int ROOF_MIN_OFFSET = 6;
   private static final int ROOF_MAX_OFFSET = 24;

   private enum State {
      IDLE,
      ROUTING,
      TRAVELLING,
      MINING,
      CONFIRMING
   }

   private final SliderSetting searchRadius = new SliderSetting("Радиус поиска", 192.0F, 16.0F, 320.0F).withStep(16.0F);
   private final SliderSetting stepDistance = new SliderSetting("Блоков за пакет", 4.4F, 1.0F, 9.9F).withStep(0.1F);
   private final SliderSetting packetsPerTick = new SliderSetting("Пакетов за тик", 2.0F, 1.0F, 5.0F).withStep(1.0F);
   private final SliderSetting breakDelay = new SliderSetting("Задержка после слома", 3.0F, 1.0F, 40.0F).withStep(1.0F);
   private final BooleanSetting useFastBreak = new BooleanSetting("Быстрое ломание", true);
   private final BooleanSetting ignoreDecor = new BooleanSetting("Игнорировать декор", true);
   private final BooleanSetting requireArmorColor = new BooleanSetting("Только с цветной бронёй", true);
   private final EventListener<PlayerTickEvent> tickListener = this::onPlayerTick;
   private final EventListener<LocalPlayerMoveEvent> moveListener = this::onLocalPlayerMove;
   private final EventListener<PlayerSyncEvent> syncListener = this::onPlayerSync;
   private final EventListener<PlayerPositionCorrectionEvent> correctionListener = this::onPositionCorrection;
   private final BedRouteFinder routeFinder = new BedRouteFinder();
   private final Long2IntOpenHashMap skippedUntil = new Long2IntOpenHashMap();
   private final Long2IntOpenHashMap failureCounts = new Long2IntOpenHashMap();
   private final long[] brokenBeds = new long[COLOR_COUNT];
   private final long[] teamBeds = new long[COLOR_COUNT];
   private final int[] teamBedScores = new int[COLOR_COUNT];
   private final BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
   private LongArrayList beds = new LongArrayList();
   private LongArrayList scannedBeds = new LongArrayList();
   private State state = State.IDLE;
   private ClientLevel currentLevel;
   private BlockPos target;
   private int targetColor;
   private long rolledBackBed;
   private double rollbackDistance;
   private int brokenColors;
   private int teamHeight = UNKNOWN_HEIGHT;
   private int teamHeightSupport;
   private int ticks;
   private int stateTicks;
   private int absentTicks;
   private int pauseUntil;
   private int routeIndex;
   private int scanCenterX;
   private int scanCenterZ;
   private int scanRadius;
   private int scanIndex = -1;
   private int nextScanTick;
   private int armorColor = NO_COLOR;
   private int seenBedColors;
   private boolean corrected;
   private boolean colorWarningShown;

   public BedTeleportModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.addSettings(
         new Setting[]{this.searchRadius, this.stepDistance, this.packetsPerTick, this.breakDelay, this.useFastBreak, this.ignoreDecor, this.requireArmorColor}
      );
   }

   @Override
   public void onEnable() {
      this.resetWorldState();
      super.onEnable();
   }

   @Override
   public void onDisable() {
      this.stopMining();
      this.resetWorldState();
      super.onDisable();
   }

   /** Vanilla resets block breaking every tick while the attack key is up; the mixin asks this first. */
   public boolean isMining() {
      return this.isEnabled() && this.state == State.MINING;
   }

   private void onPlayerTick(PlayerTickEvent event) {
      if (MC.player == null || MC.level == null || MC.gameMode == null || MC.getConnection() == null || BotWorldContexts.isBackgroundContext()) {
         return;
      }

      if (this.currentLevel != MC.level) {
         this.resetWorldState();
         this.currentLevel = MC.level;
      }

      this.ticks++;
      if (this.corrected) {
         this.corrected = false;
         this.handleCorrection();
      }

      if (!this.canAct()) {
         this.stopMining();
         this.enter(State.IDLE);
         return;
      }

      this.updateArmorColor();
      this.scanChunks();
      this.stateTicks++;
      switch (this.state) {
         case IDLE:
            this.tickIdle();
            break;
         case ROUTING:
            this.tickRouting();
            break;
         case MINING:
            this.tickMining();
            break;
         case CONFIRMING:
            this.tickConfirming();
            break;
         default:
            break;
      }
   }

   private void onLocalPlayerMove(LocalPlayerMoveEvent event) {
      if (this.state == State.TRAVELLING) {
         event.setCancelled(true);
      }
   }

   private void onPositionCorrection(PlayerPositionCorrectionEvent event) {
      this.corrected = true;
   }

   private void onPlayerSync(PlayerSyncEvent event) {
      if (this.state != State.TRAVELLING || event.isCancelled() || MC.player == null || MC.level == null || MC.getConnection() == null) {
         return;
      }

      event.setCancelled(true);
      MC.player.setDeltaMovement(Vec3.ZERO);
      int packets = this.packetsPerTick.getValue().intValue();

      for (int packet = 0; packet < packets; packet++) {
         int next = this.findFarthestStep();
         if (next == this.routeIndex) {
            this.registerFailure();
            this.enter(State.IDLE);
            return;
         }

         this.routeIndex = next;
         double x = this.routeFinder.getRouteX(next);
         double y = this.routeFinder.getRouteY(next);
         double z = this.routeFinder.getRouteZ(next);
         SilentPacketSender.sendSilently(new Pos(x, y, z, true, false));
         MC.player.setPos(x, y, z);
         if (next == this.routeFinder.getRouteLength() - 1) {
            MC.player.setOnGround(true);
            this.enter(State.MINING);
            return;
         }
      }
   }

   private boolean canAct() {
      return MC.player.isAlive()
         && !MC.player.isSpectator()
         && !MC.player.isPassenger()
         && !MC.player.isFallFlying()
         && MC.gameMode.getPlayerMode() == GameType.SURVIVAL;
   }

   private void tickIdle() {
      if (this.ticks < this.pauseUntil) {
         return;
      }

      if (this.armorColor == NO_COLOR && this.requireArmorColor.getValue()) {
         if (!this.colorWarningShown && !this.beds.isEmpty()) {
            this.colorWarningShown = true;
            ChatMessages.show(NO_ARMOR_COLOR_MESSAGE);
         }

         return;
      }

      // The first packet reports onGround and applies the accumulated fall, so a long fall must end first. A short one
      // must not wait: a rollback can leave the player over the void. Sneaking makes the server clamp moves at edges.
      if (!MC.player.onGround() && MC.player.fallDistance > MAX_START_FALL || MC.player.isShiftKeyDown()) {
         return;
      }

      BlockPos nearest = this.findNearestBed(this.ticks);
      if (nearest == null && !MC.player.onGround()) {
         // Possibly over the void: a postponed bed is better than falling, abandoned ones stay excluded.
         nearest = this.findNearestBed(Integer.MAX_VALUE - 1);
      }

      if (nearest != null) {
         this.target = nearest;
         this.targetColor = getBedColor(MC.level.getBlockState(nearest));
         if (this.isTargetWithinReach()) {
            this.enter(State.MINING);
         } else if (this.routeFinder.begin(nearest, this.getReach())) {
            this.enter(State.ROUTING);
         } else {
            this.registerFailure();
            this.postponeTarget();
         }
      }
   }

   private void tickRouting() {
      switch (this.routeFinder.advance(EXPANSIONS_PER_TICK)) {
         case FOUND:
            this.routeIndex = -1;
            this.enter(State.TRAVELLING);
            break;
         case FAILED:
            this.registerFailure();
            this.postponeTarget();
            this.enter(State.IDLE);
            break;
         default:
            break;
      }
   }

   private void tickMining() {
      BlockState bedState = MC.level.getBlockState(this.target);
      if (!isBedFoot(bedState)) {
         this.enter(State.CONFIRMING);
         return;
      }

      if (this.isOwnBed(bedState) || !this.isTargetWithinReach()) {
         this.stopMining();
         this.enter(State.IDLE);
         return;
      }

      // Breaking is five times slower in the air, so let the player land first.
      if (!MC.player.onGround() && this.stateTicks <= LANDING_TIMEOUT_TICKS) {
         return;
      }

      if (this.stateTicks > MINING_TIMEOUT_TICKS) {
         this.stopMining();
         this.abandonTarget();
         this.enter(State.IDLE);
         return;
      }

      BlockDamageEvent start = new BlockDamageEvent(bedState, this.target, BlockDamageEvent.Phase.START, Direction.UP);
      DimasikClient.getInstance().getEventBus().post(start);
      if (start.isCancelled()) {
         return;
      }

      FastBreakModule fastBreak = DimasikClient.getInstance().getManagers().getModules().getFastBreak();
      if (this.useFastBreak.getValue() && !fastBreak.isEnabled()) {
         fastBreak.accelerateBreaking();
      }

      if (MC.gameMode.continueDestroyBlock(this.target, Direction.UP)) {
         MC.player.swing(InteractionHand.MAIN_HAND);
      }

      DimasikClient.getInstance().getEventBus().post(new BlockDamageEvent(bedState, this.target, BlockDamageEvent.Phase.STOP, Direction.UP));
      if (!isBedFoot(MC.level.getBlockState(this.target))) {
         this.enter(State.CONFIRMING);
      }
   }

   /** The client removes the block before the server agrees, so the bed must stay absent for a while. */
   private void tickConfirming() {
      if (isBedFoot(MC.level.getBlockState(this.target))) {
         this.absentTicks = 0;
         if (this.stateTicks > REFUSAL_TIMEOUT_TICKS) {
            this.abandonTarget();
            this.enter(State.IDLE);
         }
      } else if (++this.absentTicks >= this.breakDelay.getValue().intValue()) {
         this.brokenBeds[this.targetColor] = this.target.asLong();
         this.brokenColors |= 1 << this.targetColor;
         ChatMessages.show(BED_BROKEN_MESSAGE);
         this.enter(State.IDLE);
      }
   }

   private void handleCorrection() {
      // With latency the rollback of the last packets arrives when mining has already started.
      if (this.state == State.TRAVELLING || this.state == State.MINING) {
         this.stopMining();
         this.registerRollback();
         this.pauseUntil = this.ticks + ROLLBACK_PAUSE_TICKS;
      }

      if (this.state != State.CONFIRMING) {
         this.enter(State.IDLE);
      }
   }

   private void enter(State next) {
      this.state = next;
      this.stateTicks = 0;
      this.absentTicks = 0;
   }

   /** A lag rollback on the way is not the fault of the bed as long as the player keeps getting closer. */
   private void registerRollback() {
      long key = this.target.asLong();
      double dx = this.target.getX() + 0.5 - MC.player.getX();
      double dy = this.target.getY() - MC.player.getY();
      double dz = this.target.getZ() + 0.5 - MC.player.getZ();
      double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
      if (key != this.rolledBackBed || distance > this.rollbackDistance - MIN_ROLLBACK_PROGRESS) {
         this.registerFailure();
      }

      this.rolledBackBed = key;
      this.rollbackDistance = distance;
   }

   /** The first rollback is retried at once, the second postpones the bed, the third drops it for good. */
   private void registerFailure() {
      int count = this.failureCounts.addTo(this.target.asLong(), 1) + 1;
      if (count >= MAX_FAILURES) {
         this.abandonTarget();
      } else if (count == MAX_FAILURES - 1) {
         this.postponeTarget();
      }
   }

   private void postponeTarget() {
      long key = this.target.asLong();
      this.skippedUntil.put(key, Math.max(this.skippedUntil.get(key), this.ticks + SKIP_TICKS));
   }

   /** Until the module is re-enabled or the world changes. */
   private void abandonTarget() {
      this.skippedUntil.put(this.target.asLong(), Integer.MAX_VALUE);
   }

   private void stopMining() {
      if (this.state == State.MINING && MC.gameMode != null && MC.gameMode.isDestroying()) {
         MC.gameMode.stopDestroyBlock();
      }
   }

   private void resetWorldState() {
      this.enter(State.IDLE);
      this.currentLevel = null;
      this.target = null;
      this.beds.clear();
      this.scannedBeds.clear();
      this.skippedUntil.clear();
      this.failureCounts.clear();
      this.rolledBackBed = 0L;
      this.rollbackDistance = 0.0;
      this.brokenColors = 0;
      this.teamHeight = UNKNOWN_HEIGHT;
      this.teamHeightSupport = 0;
      this.ticks = 0;
      this.pauseUntil = 0;
      this.scanIndex = -1;
      this.nextScanTick = 0;
      this.armorColor = NO_COLOR;
      this.seenBedColors = 0;
      this.corrected = false;
      this.colorWarningShown = false;
   }

   private double getReach() {
      return MC.player.blockInteractionRange() - REACH_MARGIN;
   }

   private boolean isTargetWithinReach() {
      return BedRouteFinder.isWithinReach(
         MC.player.getX(),
         MC.player.getY() + MC.player.getEyeHeight(),
         MC.player.getZ(),
         this.target.getX(),
         this.target.getY(),
         this.target.getZ(),
         MC.player.blockInteractionRange()
      );
   }

   /** Any axis order of the server-side collision stays inside the swept box, so a free box is never "moved wrongly". */
   private int findFarthestStep() {
      double x = MC.player.getX();
      double y = MC.player.getY();
      double z = MC.player.getZ();
      double maxDistance = this.stepDistance.getValue();
      AABB current = BedRouteFinder.boxAt(x, y, z);
      int farthest = this.routeIndex;

      for (int index = this.routeIndex + 1; index < this.routeFinder.getRouteLength(); index++) {
         double nextX = this.routeFinder.getRouteX(index);
         double nextY = this.routeFinder.getRouteY(index);
         double nextZ = this.routeFinder.getRouteZ(index);
         double dx = nextX - x;
         double dy = nextY - y;
         double dz = nextZ - z;
         if (dx * dx + dy * dy + dz * dz > maxDistance * maxDistance
            || dy < -MAX_DESCENT
            || !MC.level.noCollision(MC.player, current.minmax(BedRouteFinder.boxAt(nextX, nextY, nextZ)))) {
            break;
         }

         farthest = index;
      }

      return farthest;
   }

   private BlockPos findNearestBed(int skipDeadline) {
      this.checkRefusedBeds();
      boolean filterDecor = this.ignoreDecor.getValue();
      if (filterDecor) {
         this.selectTeamBeds();
      }

      double limit = this.searchRadius.getValue();
      double nearestDistance = limit * limit;
      long nearest = 0L;
      boolean found = false;

      for (int index = 0; index < this.beds.size(); index++) {
         long key = this.beds.getLong(index);
         if (this.skippedUntil.get(key) <= skipDeadline) {
            double dx = BlockPos.getX(key) + 0.5 - MC.player.getX();
            double dy = BlockPos.getY(key) - MC.player.getY();
            double dz = BlockPos.getZ(key) + 0.5 - MC.player.getZ();
            double distance = dx * dx + dy * dy + dz * dz;
            if (distance <= nearestDistance) {
               BlockState bedState = this.getStateAt(key);
               if (isBedFoot(bedState) && !this.isOwnBed(bedState) && (!filterDecor || this.isTeamBed(key, getBedColor(bedState)))) {
                  nearestDistance = distance;
                  nearest = key;
                  found = true;
               }
            }
         }
      }

      return found ? BlockPos.of(nearest) : null;
   }

   /** With high ping the server may return a "broken" bed after the module has left: that is a refusal, not a new bed. */
   private void checkRefusedBeds() {
      for (int color = 0; color < COLOR_COUNT; color++) {
         if ((this.brokenColors & 1 << color) != 0 && isBedFoot(this.getStateAt(this.brokenBeds[color]))) {
            this.brokenColors &= ~(1 << color);
            this.skippedUntil.put(this.brokenBeds[color], Integer.MAX_VALUE);
         }
      }
   }

   private boolean isTeamBed(long key, int color) {
      return (this.brokenColors & 1 << color) == 0 && this.teamBedScores[color] != Integer.MAX_VALUE && this.teamBeds[color] == key;
   }

   /**
    * A team has exactly one bed, so every colour gets one candidate: at the common height of team beds
    * and preferably without a building above. Everything else is decoration.
    */
   private void selectTeamBeds() {
      Arrays.fill(this.teamBedScores, Integer.MAX_VALUE);

      for (int index = 0; index < this.beds.size(); index++) {
         long key = this.beds.getLong(index);
         BlockState bedState = this.getStateAt(key);
         if (isBedFoot(bedState) && this.skippedUntil.get(key) != Integer.MAX_VALUE) {
            int heightDifference = this.teamHeight == UNKNOWN_HEIGHT ? 0 : Math.abs(BlockPos.getY(key) - this.teamHeight);
            if (heightDifference <= DECOR_HEIGHT_DIFFERENCE) {
               int color = getBedColor(bedState);
               int score = heightDifference * 2 + (this.hasRoof(key) ? 1 : 0);
               if (score < this.teamBedScores[color]) {
                  this.teamBedScores[color] = score;
                  this.teamBeds[color] = key;
               }
            }
         }
      }
   }

   private boolean hasRoof(long key) {
      int x = BlockPos.getX(key);
      int y = BlockPos.getY(key);
      int z = BlockPos.getZ(key);

      for (int offset = ROOF_MIN_OFFSET; offset <= ROOF_MAX_OFFSET; offset++) {
         if (!MC.level.getBlockState(this.cursor.set(x, y + offset, z)).isAir()) {
            return true;
         }
      }

      return false;
   }

   /**
    * BedWars maps are symmetric, so team beds share one height. It is trusted only when most colours agree on it
    * and no other height has the same support; the best result is kept because beds disappear during the game.
    */
   private void updateTeamHeight() {
      int allColors = 0;
      int bestHeight = UNKNOWN_HEIGHT;
      int bestSupport = 0;
      boolean ambiguous = false;

      for (int index = 0; index < this.beds.size(); index++) {
         int height = BlockPos.getY(this.beds.getLong(index));
         int colors = 0;

         for (int other = 0; other < this.beds.size(); other++) {
            long key = this.beds.getLong(other);
            BlockState bedState = this.getStateAt(key);
            if (isBedFoot(bedState)) {
               int bit = 1 << getBedColor(bedState);
               allColors |= bit;
               if (Math.abs(BlockPos.getY(key) - height) <= SAME_HEIGHT_TOLERANCE) {
                  colors |= bit;
               }
            }
         }

         int support = Integer.bitCount(colors);
         if (support > bestSupport) {
            bestSupport = support;
            bestHeight = height;
            ambiguous = false;
         } else if (support == bestSupport && Math.abs(height - bestHeight) > SAME_HEIGHT_TOLERANCE * 2) {
            ambiguous = true;
         }
      }

      if (bestSupport >= this.teamHeightSupport && bestSupport >= 2) {
         this.teamHeightSupport = bestSupport;
         this.teamHeight = !ambiguous && bestSupport * 2 > Integer.bitCount(allColors) ? bestHeight : UNKNOWN_HEIGHT;
      }
   }

   private BlockState getStateAt(long key) {
      return MC.level.getBlockState(this.cursor.set(BlockPos.getX(key), BlockPos.getY(key), BlockPos.getZ(key)));
   }

   private static int getBedColor(BlockState blockState) {
      return ((BedBlock)blockState.getBlock()).getColor().getId();
   }

   private void scanChunks() {
      if (this.scanIndex < 0) {
         if (this.ticks < this.nextScanTick) {
            return;
         }

         this.scanCenterX = MC.player.blockPosition().getX() >> 4;
         this.scanCenterZ = MC.player.blockPosition().getZ() >> 4;
         this.scanRadius = (this.searchRadius.getValue().intValue() + 15) / 16;
         this.scannedBeds.clear();
         this.scanIndex = 0;
      }

      int width = this.scanRadius * 2 + 1;
      int end = Math.min(this.scanIndex + CHUNKS_PER_TICK, width * width);

      while (this.scanIndex < end) {
         this.scanChunk(this.scanCenterX - this.scanRadius + this.scanIndex % width, this.scanCenterZ - this.scanRadius + this.scanIndex / width);
         this.scanIndex++;
      }

      if (end == width * width) {
         LongArrayList previous = this.beds;
         this.beds = this.scannedBeds;
         this.scannedBeds = previous;
         this.scanIndex = -1;
         this.nextScanTick = this.ticks + SCAN_INTERVAL_TICKS;
         this.updateTeamHeight();
      }
   }

   private void scanChunk(int chunkX, int chunkZ) {
      if (!MC.level.hasChunk(chunkX, chunkZ)) {
         return;
      }

      LevelChunk chunk = (LevelChunk)MC.level.getChunk(chunkX, chunkZ, ChunkStatus.FULL, false);
      if (chunk == null) {
         return;
      }

      LevelChunkSection[] sections = chunk.getSections();

      for (int sectionIndex = 0; sectionIndex < sections.length; sectionIndex++) {
         LevelChunkSection section = sections[sectionIndex];
         if (section != null && !section.hasOnlyAir() && section.getStates().maybeHas(IS_BED)) {
            int baseY = chunk.getSectionYFromSectionIndex(sectionIndex) << 4;

            for (int index = 0; index < 4096; index++) {
               int x = index & 15;
               int z = index >> 4 & 15;
               int y = index >> 8;
               BlockState blockState = section.getBlockState(x, y, z);
               if (isBedFoot(blockState)) {
                  this.scannedBeds.add(BlockPos.asLong((chunkX << 4) + x, baseY + y, (chunkZ << 4) + z));
                  this.seenBedColors |= 1 << getBedColor(blockState);
               }
            }
         }
      }
   }

   private static boolean isBedFoot(BlockState blockState) {
      return blockState.getBlock() instanceof BedBlock && blockState.getValue(BedBlock.PART) == BedPart.FOOT;
   }

   /** The last known colour is kept, so replacing leather with iron armour does not lose the team. */
   private void updateArmorColor() {
      for (int index = 0; index < ARMOR_SLOTS.length; index++) {
         DyedItemColor dyed = (DyedItemColor)MC.player.getItemBySlot(ARMOR_SLOTS[index]).get(DataComponents.DYED_COLOR);
         if (dyed != null) {
            this.armorColor = dyed.rgb() & 16777215;
            return;
         }
      }
   }

   private boolean isOwnBed(BlockState blockState) {
      return this.armorColor != NO_COLOR && getBedColor(blockState) == findTeamColor(this.armorColor, this.seenBedColors);
   }

   /**
    * Servers rarely dye armour with the exact dye value (gray is often 0x808080, closer to light gray), so
    * the nearest colour is taken among beds present on the map, if it is not much farther than the nearest dye.
    *
    * @return dye id or -1 when no bed on the map fits the armour
    */
   static int findTeamColor(int rgb, int seenColors) {
      int nearestDistance = Integer.MAX_VALUE;
      int nearestSeenDistance = Integer.MAX_VALUE;
      int nearestSeen = NO_COLOR;

      for (int id = 0; id < COLOR_COUNT; id++) {
         int distance = squaredDistance(rgb, DyeColor.byId(id).getTextureDiffuseColor());
         nearestDistance = Math.min(nearestDistance, distance);
         if ((seenColors & 1 << id) != 0 && distance < nearestSeenDistance) {
            nearestSeenDistance = distance;
            nearestSeen = id;
         }
      }

      return nearestSeen != NO_COLOR && nearestSeenDistance <= nearestDistance * 4L ? nearestSeen : NO_COLOR;
   }

   private static int squaredDistance(int first, int second) {
      int red = (first >> 16 & 255) - (second >> 16 & 255);
      int green = (first >> 8 & 255) - (second >> 8 & 255);
      int blue = (first & 255) - (second & 255);
      return red * red + green * green + blue * blue;
   }
}
