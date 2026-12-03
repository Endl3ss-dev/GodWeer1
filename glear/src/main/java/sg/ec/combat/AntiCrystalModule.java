package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResult.Success;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class AntiCrystalModule extends Module {
   private static final double ао = 5.0;
   private static final float Дц = 0.0F;
   private static final long сЪ = 0L;
   private final PlacementRotationCoordinator placementRotationCoordinator = PlacementRotationCoordinator.getInstance();
   private final HotbarSlotLease hotbarSlotLease = HotbarSlotLease.getInstance();
   private final Map<BlockPos, Integer> З8 = new HashMap<>();
   private final Map<BlockPos, Long> Зю = new HashMap<>();
   private final Map<BlockPos, Long> Зм = new HashMap<>();
   private ClientLevel ю;
   private Object О;
   private int ШЦ = -1;
   private int Ш4 = -1;
   private BlockPos Ъ;
   private BlockPlacementHit blockPlacementHit;
   private boolean 必Д;
   private final EventListener<PlayerTickEvent> playerTickEventListener = new EventListener<PlayerTickEvent>() {
      {
         Objects.requireNonNull(AntiCrystalModule.this);
      }

      public void onEvent(PlayerTickEvent event) {
         this.handleEvent(event);
      }

      public void handleEvent(PlayerTickEvent event) {
         AntiCrystalModule.this.я_(event);
      }

      @Override
      public int getPriority() {
         return 100;
      }
   };
   private final EventListener<WorldRenderEvent> worldRenderEventListener = this::е;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener = this::яя;
   private final EventListener<PlayerSyncEvent> playerSyncEventListener = new EventListener<PlayerSyncEvent>() {
      {
         Objects.requireNonNull(AntiCrystalModule.this);
      }

      @Override
      public int getPriority() {
         return -100;
      }

      public void onEvent(PlayerSyncEvent event) {
         this.handleEvent(event);
      }

      public void handleEvent(PlayerSyncEvent event) {
         AntiCrystalModule.this.Ж(event);
      }
   };
   private final EventListener<PlayerSyncEvent.Post> postListener = this::ю;
   private static final String MODULE_NAME = new String("AntiCrystal");
   private static final String MODULE_DESCRIPTION = new String("Закрывает опасный обсидиан от установки кристаллов");
   private static final double аВД = 5.0;
   private static final double аВШ = 6.25;
   private static final float аВР = 6.0F;
   private static final double аВз = 36.0;
   private static final double аВр = -Double.MAX_VALUE;
   private static final double аВГ = 36.0;
   private static final double аВт = 36.0;
   private static final double аВА = 1.0E-10;
   private static final double аВг = 1.0E-10;
   private static final double аВЖ = 1.0E-10;
   private static final double аВЭ = 5.0;
   private static final float аВЙ = 1000000.0F;
   private static final float аВФ = 80.0F;
   private static final float аВЮ = 150.0F;
   private static final float аВъ = 200.0F;
   private static final double аВЛ = 0.5;
   private static final double аВO = 0.5;
   private static final double аВТ = 0.5;
   private static final double аВЧ = 0.5;
   private static final double аВв = 0.5;
   private static final double аВж = 0.5;
   private static final float аВщ = 0.42F;
   private static final long аВ7 = 350000000L;
   private static final long аВl = 500000000L;
   private static final long аВо = 500000000L;
   private static final double аВЪ = 64.0;

   private void е(WorldRenderEvent var1) {
      if (MC.level != null && MC.level == this.ю && MC.player == this.О) {
         long var2 = System.nanoTime();
         this.Зю.entrySet().removeIf(var2xx -> var2 - var2xx.getValue() >= 350000000L);
         this.Зю
            .forEach(
               (var3, var4) -> {
                  float var5 = (float)(var2 - var4) / 1000000.0F;
                  float var6 = Math.min(1.0F, var5 / 80.0F);
                  float var7 = 1.0F - (1.0F - var6) * (1.0F - var6) * (1.0F - var6);
                  float var8 = 1.0F - Math.max(0.0F, Math.min(1.0F, (var5 - 150.0F) / 200.0F));
                  double var9 = (0.5 + 0.5 * (double)var7) * 0.5;
                  double var11 = (double)var3.getX() + 0.5;
                  double var13 = (double)var3.getY() + 0.5;
                  double var15 = (double)var3.getZ() + 0.5;
                  WorldGeometryRenderer.drawBox(
                     var1.getPoseStack(),
                     var1.getBuffers().getBuffer(XrayRenderTypes.QUADS),
                     var1.getCameraPosition(),
                     var11 - var9,
                     var13 - var9,
                     var15 - var9,
                     var11 + var9,
                     var13 + var9,
                     var15 + var9,
                     ColorUtils.withOpacity(ColorUtils.opaqueRgb(65, 255, 100), 0.42F * var7 * var8),
                     true
                  );
               }
            );
      }
   }

   private void яя(PacketReceiveEvent var1) {
      if (!var1.isCancelled() && (var1.getPacket() instanceof ClientboundBlockUpdatePacket || var1.getPacket() instanceof ClientboundSectionBlocksUpdatePacket)
         )
       {
         ClientLevel var2 = MC.level;
         if (var2 != null) {
            long var3 = System.nanoTime();
            MC.execute(() -> {
               if (this.isEnabled() && !var1.isCancelled() && var2 == MC.level && System.nanoTime() - var3 < 500000000L) {
                  this.ц必();
                  if (var1.getPacket() instanceof ClientboundBlockUpdatePacket var5) {
                     this.method_37(var2, var5.getPos(), var5.getBlockState(), var3);
                  } else if (var1.getPacket() instanceof ClientboundSectionBlocksUpdatePacket var6) {
                     var6.runUpdates((var4, var5x) -> this.method_37(var2, var4, var5x, var3));
                  }
               }
            });
         }
      }
   }

   private BlockHitResult method_37(PlayerSyncEvent.Post var1) {
      if (this.blockPlacementHit != null && MC.getConnection() != null) {
         ObservedMovementPackets.Snapshot var2 = ObservedMovementPackets.ш(
            MC.player.connection.getConnection(),
            var1.getPosition().x,
            var1.getPosition().y,
            var1.getPosition().z,
            var1.getYaw(),
            var1.getPitch(),
            var1.isOnGround(),
            MC.player.horizontalCollision
         );
         if (var2.positionKnown() && var2.rotationKnown()) {
            Vec3 var3 = new Vec3(var2.x(), var2.y(), var2.z());
            if (var3.distanceToSqr(var1.getPosition()) > 1.0E-10) {
               return null;
            } else {
               PlayerSyncEvent var4 = new PlayerSyncEvent(var3, var2.yaw(), var2.pitch(), var2.onGround());
               return BlockInteractionResolver.raycastFromSync(this.blockPlacementHit, 5.0, var4);
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public void ш(ClientLevel var1, BlockPos var2, BlockState var3) {
      if (this.isEnabled() && !this.必Д && var1 == MC.level && MC.isSameThread() && MC.player != null && MC.getConnection() != null) {
         BlockPos var4 = var3.is(Blocks.OBSIDIAN) ? var2 : (var3.isAir() ? var2.below() : null);
         if (var4 != null && !(MC.player.getEyePosition().distanceToSqr(Vec3.atCenterOf(var4.above())) > 36.0)) {
            this.ц必();
            if (var3.is(Blocks.OBSIDIAN)) {
               this.Зм.put(var4.immutable(), System.nanoTime());
            }

            this.З8.remove(var4);
            if (!this.х6() && this.method_37_43c() >= 0 && this.и(var4) && !(this.ш(var4, PlayerMotionPredictor.predictBox(MC.player, 2)) <= 0.0F)) {
               BlockPlacementHit var5 = this.ш(var4, MC.player.getEyePosition());
               if (var5 != null) {
                  this.必Д = true;

                  try {
                     this.цЪ();
                     this.цБ();
                     this.Ъ = var4.immutable();
                     this.blockPlacementHit = var5;
                     if (!this.placementRotationCoordinator.requestImmediate(this, this.blockPlacementHit.hitVec())) {
                        return;
                     }

                     Connection var6 = MC.player.connection.getConnection();
                     ObservedMovementPackets.Snapshot var7 = ObservedMovementPackets.ш(
                        var6,
                        MC.player.getX(),
                        MC.player.getY(),
                        MC.player.getZ(),
                        MC.player.getYRot(),
                        MC.player.getXRot(),
                        MC.player.onGround(),
                        MC.player.horizontalCollision
                     );
                     Vec3 var8 = new Vec3(var7.x(), var7.y(), var7.z());
                     if (!var7.positionKnown() || var8.distanceToSqr(MC.player.position()) > 1.0E-10) {
                        return;
                     }

                     PlayerSyncEvent.Post var9 = new PlayerSyncEvent.Post(var8, var7.yaw(), var7.pitch(), MC.player.onGround());
                     if (!this.placementRotationCoordinator.applyToSync(this, this.blockPlacementHit.hitVec(), var9)) {
                        return;
                     }

                     MC.player.connection.send(new Rot(var9.getYaw(), var9.getPitch(), var9.isOnGround(), MC.player.horizontalCollision));
                     ObservedMovementPackets.Observation var10 = ObservedMovementPackets.ш(var7);
                     if (!var10.lookObserved() || !var10.rotationKnown()) {
                        return;
                     }

                     var9.setConnectionOpen(var10.connectionOpen());
                     var9.setPositionMatched(var10.positionKnown() && var8.distanceToSqr(new Vec3(var10.x(), var10.y(), var10.z())) <= 1.0E-10);
                     this.Ш4 = MC.player.tickCount;
                     this.ю(var9);
                  } finally {
                     this.цЪ();
                     this.必Д = false;
                  }

                  return;
               }
            }
         }
      }
   }

   private float ш(BlockPos var1, AABB var2) {
      if (new AABB(var1.above()).intersects(var2)) {
         return 0.0F;
      } else {
         Vec3 var3 = Vec3.atBottomCenterOf(var1.above());
         double var4 = Math.min(CrystalTargetSelector.distanceToBoxSqr(var3, MC.player.getBoundingBox()), CrystalTargetSelector.distanceToBoxSqr(var3, var2));
         if (!(var4 > 6.25) && !((double)var1.getY() > MC.player.getY())) {
            float var6 = Math.max(CrystalCombatMath.getExplosionDamage(var3, MC.player), CrystalCombatMath.getExplosionDamage(var3, MC.player, var2));
            float var7 = MC.player.getHealth() + MC.player.getAbsorptionAmount();
            return var6 > 0.0F && (var6 >= 6.0F || var6 >= var7 - 1.0F) ? var6 : 0.0F;
         } else {
            return 0.0F;
         }
      }
   }

   private boolean х6() {
      return MC.player == null
         || MC.level == null
         || MC.gameMode == null
         || !MC.player.isAlive()
         || MC.player.isSpectator()
         || MC.player.isUsingItem()
         || !this.хр();
   }

   private boolean и(BlockPos var1) {
      BlockPos var2 = var1.above();
      return (MC.level.getBlockState(var1).is(Blocks.OBSIDIAN) || MC.level.getBlockState(var1).is(Blocks.BEDROCK))
         && !BlockInteractionResolver.hasPendingPrediction(var1)
         && !BlockInteractionResolver.hasPendingPrediction(var2)
         && MC.level.getBlockState(var2).isAir()
         && !CrystalTargetSelector.isObsidianPlacementBlocked(var2);
   }

   private boolean хр() {
      return MC.level.players().stream().anyMatch(var0 -> var0 != MC.player && var0.isAlive() && !var0.isSpectator() && MC.player.distanceToSqr(var0) <= 64.0);
   }

   public AntiCrystalModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
   }

   private int method_37_43c() {
      for (int var1 = 0; var1 < 9; var1++) {
         if (MC.player.getInventory().getItem(var1).is(Items.OBSIDIAN)) {
            return var1;
         }
      }

      return -1;
   }

   private void я_(PlayerTickEvent var1) {
      this.цЪ();
      this.ц必();
      long var2 = System.nanoTime();
      this.Зм.values().removeIf(var2xx -> var2 - var2xx >= 500000000L);
      if (!this.х6() && this.method_37_43c() >= 0) {
         this.ШЦ = MC.player.tickCount;
         this.З8.values().removeIf(var1x -> var1x <= this.ШЦ);
         Vec3 var4 = MC.player.getEyePosition();
         AABB var5 = PlayerMotionPredictor.predictBox(MC.player, 2);
         double var6 = -Double.MAX_VALUE;
         BlockPos var8 = MC.player.blockPosition();

         for (BlockPos var10 : BlockPos.betweenClosed(var8.offset(-5, -3, -5), var8.offset(5, 2, 5))) {
            if (!this.З8.containsKey(var10) && !(var4.distanceToSqr(Vec3.atCenterOf(var10.above())) > 36.0) && this.и(var10)) {
               float var11 = this.ш(var10, var5);
               if (!(var11 <= 0.0F)) {
                  double var12 = (double)(var11 + (float)(this.Зм.containsKey(var10) ? 1000 : 0));
                  if (!(var12 <= var6)) {
                     BlockPlacementHit var14 = this.ш(var10, var4);
                     if (var14 != null) {
                        var6 = var12;
                        this.Ъ = var10.immutable();
                        this.blockPlacementHit = var14;
                     }
                  }
               }
            }
         }

         if (this.blockPlacementHit != null) {
            this.цБ();
            this.placementRotationCoordinator.requestImmediate(this, this.blockPlacementHit.hitVec());
         }
      }
   }

   private void method_37(ClientLevel var1, BlockPos var2, BlockState var3, long var4) {
      if (!var3.is(Blocks.OBSIDIAN)) {
         this.Зм.remove(var2);
      } else if (MC.player != null
         && MC.player.getEyePosition().distanceToSqr(Vec3.atCenterOf(var2.above())) <= 36.0
         && !var1.getBlockState(var2).is(Blocks.OBSIDIAN)) {
         this.Зм.put(var2.immutable(), var4);
         this.З8.remove(var2);
      }
   }

   private void ю(PlayerSyncEvent.Post var1) {
      if (!this.х6()
         && this.Ъ != null
         && this.Ш4 == MC.player.tickCount
         && !var1.isCancelled()
         && var1.isConnectionOpen()
         && var1.isPositionMatched()
         && this.placementRotationCoordinator.isActiveOwner(this)) {
         try {
            if (!this.и(this.Ъ) || this.ш(this.Ъ, PlayerMotionPredictor.predictBox(MC.player, 2)) <= 0.0F) {
               return;
            }

            int var2 = this.method_37_43c();
            if (var2 < 0) {
               return;
            }

            BlockHitResult var3 = this.method_37(var1);
            if (var3 == null || !BlockInteractionResolver.canPlaceAt(this.Ъ.above(), var3, Items.OBSIDIAN.getDefaultInstance())) {
               return;
            }

            this.цБ();
            if (MC.gameMode.isDestroying()) {
               MC.gameMode.stopDestroyBlock();
            }

            if (this.hotbarSlotLease.acquire(this, var2, false)) {
               InteractionResult var4 = MC.gameMode.useItemOn(MC.player, InteractionHand.MAIN_HAND, var3);
               boolean var5 = MC.level.getBlockState(this.Ъ.above()).is(Blocks.OBSIDIAN);
               if (var5) {
                  this.З8.put(this.Ъ, MC.player.tickCount + BlockInteractionResolver.getPredictionTimeoutTicks());
               }

               if (var4 instanceof Success var6 && var6.wasItemInteraction()) {
                  MC.player.swing(InteractionHand.MAIN_HAND);
                  this.Зю.put(this.Ъ.above(), System.nanoTime());
               }

               return;
            }
         } finally {
            this.цЪ();
         }
      }
   }

   private void Ж(PlayerSyncEvent var1) {
      if (!var1.isCancelled() && !this.х6() && (this.Ъ == null || this.Зм.keySet().stream().anyMatch(var1x -> !var1x.equals(this.Ъ) && this.и(var1x)))) {
         this.я_(null);
      }

      if (!this.х6() && this.Ъ != null && !var1.isCancelled() && this.placementRotationCoordinator.isActiveOwner(this) && this.и(this.Ъ)) {
         Vec3 var2 = var1.getPosition().add(0.0, (double)MC.player.getEyeHeight(), 0.0);
         this.blockPlacementHit = this.ш(this.Ъ, var2);
         if (this.blockPlacementHit != null && this.placementRotationCoordinator.applyToSync(this, this.blockPlacementHit.hitVec(), var1)) {
            this.Ш4 = MC.player.tickCount;
         }
      }
   }

   private void цБ() {
      CrystalAuraModule var1 = DimasikClient.getInstance().getManagers().getModules().getCrystalAura();
      if (var1 != null && var1.isEnabled()) {
         var1.УУ();
      }
   }

   @Override
   public void onDisable() {
      this.цЪ();
      this.З8.clear();
      this.Зю.clear();
      this.Зм.clear();
      this.placementRotationCoordinator.unregister(this);
      this.ю = null;
      this.О = null;
      this.ШЦ = -1;
      super.onDisable();
   }

   private BlockPlacementHit ш(BlockPos var1, Vec3 var2) {
      return BlockInteractionResolver.findPlacement(var1.above(), var2, 5.0, Items.OBSIDIAN.getDefaultInstance(), false);
   }

   private void ц必() {
      if (this.ю != MC.level || this.О != MC.player || MC.player != null && MC.player.tickCount < this.ШЦ) {
         this.З8.clear();
         this.Зю.clear();
         this.Зм.clear();
         this.ю = MC.level;
         this.О = MC.player;
         this.ШЦ = MC.player == null ? -1 : MC.player.tickCount;
      }
   }

   private void цЪ() {
      this.Ъ = null;
      this.blockPlacementHit = null;
      this.Ш4 = -1;
      this.hotbarSlotLease.release(this);
      this.placementRotationCoordinator.cancel(this);
   }
}
