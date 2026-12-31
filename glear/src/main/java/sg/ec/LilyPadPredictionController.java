package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockChangedAckPacket;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class LilyPadPredictionController implements MinecraftAccess {
   private final Map<BlockPos, BlockState> й = new ConcurrentHashMap<>();
   private final Map<BlockPos, Integer> Я = new ConcurrentHashMap<>();
   private final Set<BlockPos> т = ConcurrentHashMap.newKeySet();
   private ClientLevel с;
   private BlockPos 必;
   private int НЬ = -1;
   private int НУ = -1;
   private boolean Еш;
   private float Нм;
   private float Нь;
   private volatile boolean Ец;
   private volatile boolean ЗЕ;
   private volatile int Нб;
   private int НС;
   private final LilyPadPredictionController.EventBridge З = new LilyPadPredictionController.EventBridge();
   private static final double Ети = 1.0E-4;
   private static final long Ете = 2L;
   private static final double ЕтМ = 0.65;
   private static final double Етч = 1.65;
   private static final double Етп = 0.09375;
   private static final double ЕтЫ = 1.0E-5;
   private static final double Ет诶 = 0.5;
   private static final double ЕтБ = 0.001;
   private static final double Ет西 = 0.5;
   private static final double ЕтК = 0.0625;
   private static final double Ет弟 = 0.0625;
   private static final double ЕтО = 0.9375;
   private static final double ЕтВ = 0.09375;
   private static final double ЕтЬ = 0.9375;
   private static final double ЕтУ = 0.02;
   private static final double Етб = 0.02;

   private void в(Set<BlockPos> var1) {
      for (Entry<BlockPos, BlockState> var3 : new ArrayList<>(this.й.entrySet())) {
         if (!var1.contains(var3.getKey())) {
            if (this.с != null && this.с == MC.level && this.с.hasChunkAt(var3.getKey()) && this.с.getBlockState(var3.getKey()).is(Blocks.LILY_PAD)) {
               this.с.setBlock(var3.getKey(), var3.getValue(), 2);
            }

            this.й.remove(var3.getKey());
            this.Я.remove(var3.getKey());
            this.т.remove(var3.getKey());
         }
      }
   }

   public int method_4f__int() {
      return this.й.size();
   }

   public boolean вЧ() {
      return this.Еш;
   }

   private static AABB в(BlockPos var0) {
      return new AABB(
         (double)var0.getX() + 0.0625,
         (double)var0.getY(),
         (double)var0.getZ() + 0.0625,
         (double)var0.getX() + 0.9375,
         (double)var0.getY() + 0.09375,
         (double)var0.getZ() + 0.9375
      );
   }

   public void method_30_42b() {
      if (!this.Ец) {
         this.必 = null;
         this.НУ = -1;
         if (this.с != null && this.с == MC.level && MC.player != null && MC.getConnection() != null && !this.й.isEmpty()) {
            this.Ец = true;
            this.ЗЕ = false;
            this.НС = 0;

            for (BlockPos var2 : new ArrayList<>(this.й.keySet())) {
               BlockStatePredictionHandler var3 = this.с.getBlockStatePredictionHandler().startPredicting();

               try {
                  this.Нб = var3.currentSequence();
                  MC.getConnection().send(new ServerboundPlayerActionPacket(Action.ABORT_DESTROY_BLOCK, var2, Direction.UP, this.Нб));
               } catch (Throwable var7) {
                  if (var3 != null) {
                     try {
                        var3.close();
                     } catch (Throwable var6) {
                        var7.addSuppressed(var6);
                     }
                  }

                  throw var7;
               }

               if (var3 != null) {
                  var3.close();
               }
            }

            DimasikClient.getInstance().getEventBus().register(this.З);
         } else {
            this.method_30_410();
         }
      }
   }

   public void method_30(PlayerMoveEvent var1) {
      this.Р(var1.getMovement());
   }

   public void Х(PlayerSyncEvent var1) {
      if (MC.player != null && this.НУ == MC.player.tickCount) {
         var1.setYaw(this.Нм);
         var1.setPitch(this.Нь);
      }
   }

   private BlockPos в(int var1, int var2) {
      int var3 = Mth.floor(MC.player.getY());

      for (int var4 = 0; var4 >= -2; var4--) {
         BlockPos var5 = new BlockPos(var1, var3 + var4, var2);
         BlockPos var6 = var5.above();
         if (this.с.getFluidState(var5).is(FluidTags.WATER)
            && this.с.getFluidState(var5).isSource()
            && (this.с.getBlockState(var6).isAir() || this.й.containsKey(var6))) {
            return var6;
         }
      }

      return null;
   }

   public void method_30(Packet<?> var1) {
      if (var1 instanceof ClientboundBlockUpdatePacket var2) {
         this.в(var2.getPos(), var2.getBlockState());
      }

      if (var1 instanceof ClientboundSectionBlocksUpdatePacket var3) {
         var3.runUpdates(this::в);
      }
   }

   private void method_30_410() {
      if (MC.player != null
         && this.с == MC.level
         && this.й.keySet().stream().anyMatch(var0 -> в(var0).intersects(MC.player.getBoundingBox().inflate(0.0, 0.02, 0.0)))) {
         MC.player.setOnGround(false);
      }

      this.в(Set.of());
      this.с = null;
      this.Я.clear();
      this.т.clear();
      this.必 = null;
      this.НУ = -1;
      if (this.Ец) {
         DimasikClient.getInstance().getEventBus().unregister(this.З);
      }

      this.Ец = false;
      this.ЗЕ = false;
   }

   private boolean вя() {
      return MC.player != null
         && this.с != null
         && MC.gameMode != null
         && MC.getConnection() != null
         && !MC.player.isPassenger()
         && !MC.player.isFallFlying()
         && !MC.player.getAbilities().flying
         && !MC.player.isShiftKeyDown()
         && !MC.player.isUnderWater();
   }

   private void method_30_37() {
      if (this.вя()) {
         for (BlockPos var2 : this.й.keySet()) {
            if (this.с.hasChunkAt(var2) && !this.с.getBlockState(var2).is(Blocks.LILY_PAD)) {
               this.с.setBlock(var2, Blocks.LILY_PAD.defaultBlockState(), 2);
            }
         }
      }
   }

   private void в(BlockPos var1, BlockState var2) {
      this.й.computeIfPresent(var1, (var1x, var2xx) -> var2);
      if (var2.is(Blocks.LILY_PAD)) {
         this.т.add(var1.immutable());
      } else {
         this.т.remove(var1);
      }
   }

   private void Р(Vec3 var1) {
      if (this.с != MC.level) {
         this.й.clear();
         this.Я.clear();
         this.т.clear();
         this.с = MC.level;
      }

      this.必 = null;
      if (!this.вя()) {
         this.в(Set.of());
      } else {
         int var2 = 0;
         this.НЬ = -1;

         for (int var3 = 0; var3 < MC.player.getInventory().getContainerSize(); var3++) {
            ItemStack var4 = MC.player.getInventory().getItem(var3);
            if (var4.is(Items.LILY_PAD)) {
               var2 += var4.getCount();
               if (var3 < 9 && this.НЬ < 0) {
                  this.НЬ = var3;
               }
            }
         }

         if (var2 < 2) {
            this.в(Set.of());
         } else {
            InteractionHand var26 = MC.player.getOffhandItem().is(Items.LILY_PAD) ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
            InteractionHand var27 = var26 == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
            if (!MC.player.getItemInHand(var27).isEmpty() && !MC.player.getItemInHand(var27).is(Items.TOTEM_OF_UNDYING)) {
               this.в(Set.of());
            } else {
               if (var26 == InteractionHand.MAIN_HAND && this.НЬ < 0) {
                  this.НЬ = InventoryInputHelpers.ъ(Items.LILY_PAD);
                  if (this.НЬ < 0) {
                     return;
                  }
               }

               if (MC.gui.screen() != null) {
                  this.method_30_37();
               } else {
                  double var5 = Math.toRadians((double)MC.player.getYRot());
                  Vec3 var7 = var1.horizontalDistanceSqr() > 1.0E-4
                     ? new Vec3(var1.x, 0.0, var1.z).normalize()
                     : new Vec3(-Math.sin(var5), 0.0, Math.cos(var5));
                  AABB var8 = MC.player.getBoundingBox();
                  LinkedHashSet<BlockPos> var9 = new LinkedHashSet<>();
                  this.й
                     .keySet()
                     .stream()
                     .filter(var1x -> в(var1x).intersects(var8.inflate(0.0, 0.02, 0.0)))
                     .sorted(Comparator.comparingDouble(var0 -> var0.distToCenterSqr(MC.player.position())))
                     .limit(2L)
                     .forEach(var9::add);

                  for (double var13 : new double[]{0.65, 1.65}) {
                     if (var9.size() == 2) {
                        break;
                     }

                     BlockPos var15 = this.в(Mth.floor(MC.player.getX() + var7.x * var13), Mth.floor(MC.player.getZ() + var7.z * var13));
                     if (var15 != null && (!в(var15).intersects(var8) || MC.player.getY() >= (double)var15.getY() + 0.09375 - 1.0E-5)) {
                        var9.add(var15);
                     }

                     if (var9.size() == 2) {
                        break;
                     }
                  }

                  for (BlockPos var29 : var9) {
                     if (this.НУ == MC.player.tickCount) {
                        break;
                     }

                     if (!this.й.containsKey(var29) && this.с.getBlockState(var29).isAir()) {
                        Vec3 var30 = new Vec3((double)var29.getX() + 0.5, (double)var29.getY() - 0.001, (double)var29.getZ() + 0.5)
                           .subtract(MC.player.getEyePosition());
                        if (!(var30.lengthSqr() > MC.player.blockInteractionRange() * MC.player.blockInteractionRange())) {
                           Vec3 var31 = MC.player.getEyePosition().add(var30.normalize().scale(MC.player.blockInteractionRange()));
                           BlockHitResult var14 = this.с.clip(new ClipContext(MC.player.getEyePosition(), var31, Block.OUTLINE, Fluid.SOURCE_ONLY, MC.player));
                           if (var14.getType() == Type.BLOCK && var14.getBlockPos().equals(var29.below())) {
                              this.Нм = (float)Math.toDegrees(Math.atan2(-var30.x, var30.z));
                              this.Нь = (float)(-Math.toDegrees(Math.atan2(var30.y, var30.horizontalDistance())));
                              this.必 = var29;
                              int var32 = MC.player.getInventory().getSelectedSlot();

                              try {
                                 if (var26 == InteractionHand.MAIN_HAND) {
                                    InventoryInputHelpers.пТ(this.НЬ);
                                 }

                                 this.Еш = true;
                                 BlockStatePredictionHandler var16 = this.с.getBlockStatePredictionHandler().startPredicting();

                                 try {
                                    MC.getConnection().send(new ServerboundUseItemPacket(var26, var16.currentSequence(), this.Нм, this.Нь));
                                 } catch (Throwable var24) {
                                    if (var16 != null) {
                                       try {
                                          var16.close();
                                       } catch (Throwable var23) {
                                          var24.addSuppressed(var23);
                                       }
                                    }

                                    throw var24;
                                 }

                                 if (var16 != null) {
                                    var16.close();
                                 }

                                 this.НУ = MC.player.tickCount;
                                 this.Я.put(var29, this.НУ);
                                 this.й.put(var29, this.с.getBlockState(var29));
                                 break;
                              } finally {
                                 this.Еш = false;
                                 if (var26 == InteractionHand.MAIN_HAND) {
                                    InventoryInputHelpers.пТ(var32);
                                 }
                              }
                           }
                        }
                     }
                  }

                  this.в(var9);
                  this.method_30_37();
               }
            }
         }
      }
   }

   public void method_30_34() {
      if (this.Ец) {
         this.method_30_410();
      }

      if (this.с != MC.level) {
         this.й.clear();
         this.Я.clear();
         this.т.clear();
         this.с = MC.level;
      }

      if (!this.вя()) {
         this.в(Set.of());
      }
   }

   private final class EventBridge {
      private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
      private final EventListener<PlayerTickEvent> playerTickEventListener;

      private EventBridge() {
         Objects.requireNonNull(LilyPadPredictionController.this);
         super();
         this.packetReceiveEventListener = var1x -> {
            if (LilyPadPredictionController.this.Ец) {
               if (var1x.getPacket() instanceof ClientboundBlockChangedAckPacket var2 && var2.sequence() >= LilyPadPredictionController.this.Нб) {
                  LilyPadPredictionController.this.ЗЕ = true;
               }

               LilyPadPredictionController.this.method_30(var1x.getPacket());
            }
         };
         this.playerTickEventListener = var1x -> {
            if (LilyPadPredictionController.this.Ец) {
               if (LilyPadPredictionController.this.с == MinecraftAccess.MC.level
                  && MinecraftAccess.MC.player != null
                  && !LilyPadPredictionController.this.ЗЕ
                  && ++LilyPadPredictionController.this.НС < 20) {
                  LilyPadPredictionController.this.method_30_37();
               } else {
                  LilyPadPredictionController.this.method_30_410();
               }
            }
         };
      }
   }
}
