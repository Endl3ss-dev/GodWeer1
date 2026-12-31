package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundPingPacket;
import net.minecraft.network.protocol.common.ServerboundPongPacket;
import net.minecraft.network.protocol.game.ClientboundBlockChangedAckPacket;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NoWebModule extends Module {
   private static final String MODULE_NAME = new String("NoWeb");
   private static final double НТ = 1.0E-5F;
   private final ModeSetting modeSetting;
   private final SliderSetting speedSetting;
   private final SliderSetting verticalSpeedSetting;
   private final SliderSetting horizontalSpeedSetting;
   private final SliderSetting ascentSpeedSetting;
   private final SliderSetting descentSpeedSetting;
   private final BooleanSetting Еа;
   private final BooleanSetting Ес;
   private boolean Щ8;
   private boolean Щю;
   private boolean Щм;
   private boolean Щь;
   private LocalPlayer 必;
   private ClientLevel Э;
   private BlockPos з;
   private ServerboundPlayerActionPacket З;
   private int хг;
   private int хЖ;
   private final Set<BlockPos> field_37;
   private int хЭ;
   private final Object Л;
   private int хЙ;
   private int хФ;
   private final LinkedHashMap<Integer, Integer> с;
   private final Set<BlockPos> l;
   private final Map<BlockPos, NoWebModule.PositionState> ЕЪ;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<StuckInBlockEvent> stuckInBlockEventListener;
   private final EventListener<MovementInputEvent> movementInputEventListener;
   private final EventListener<PlayerMoveEvent> playerMoveEventListener;
   private final EventListener<PacketSendObservedEvent> packetSendObservedEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private static final String MODULE_DESCRIPTION = new String("Свободное перемещение в паутине");
   private static final String Ны8 = new String("Мод");
   private static final String Ныю = new String("ReallyWorld");
   private static final String Ным = new String("Break");
   private static final String Ныь = new String("Grim 75");
   private static final String Ныи = new String("GrimLast");
   private static final String Ные = new String("Custom");
   private static final String НыМ = new String("Lony Grief");
   private static final String Ныч = new String("Скорость");
   private static final String НыБ = new String("Скорость по Y");
   private static final float Нып = 0.21F;
   private static final float НыЫ = 0.1F;
   private static final float Ны诶 = 0.01F;
   private static final String НыО = new String("Горизонтальная скорость");
   private static final float Ны西 = 0.9F;
   private static final float НыК = 0.1F;
   private static final float Ны弟 = 0.01F;
   private static final String НыС = new String("Скорость подъёма");
   private static final float НыВ = 0.11F;
   private static final float НыЬ = 0.005F;
   private static final float НыУ = 0.5F;
   private static final float Ныб = 0.005F;
   private static final String Ны3 = new String("Скорость спуска");
   private static final float Ныд = 0.01F;
   private static final float НыИ = 0.005F;
   private static final float Ны9 = 0.5F;
   private static final float Нык = 0.005F;
   private static final String Ны_ = new String("Jump bypass");
   private static final float Ны衣 = 0.125F;
   private static final float НыХ = 0.005F;
   private static final float Ны1 = 0.5F;
   private static final float Нын = 0.005F;
   private static final String Ны0 = new String("Диагностика GrimLast");
   private static final String Ныш = new String("GrimLast");
   private static final int Ныу = Integer.MIN_VALUE;
   private static final int НыI = Integer.MIN_VALUE;
   private static final int Ныы = Integer.MIN_VALUE;
   private static final String Ныц = new String("Lony Grief");
   private static final String НшЕ = new String("Lony Grief");
   private static final String НшЗ = new String("ReallyWorld");
   private static final String Ншс = new String("Custom");
   private static final double НшН = 0.9F;
   private static final double НшЩ = -0.9F;
   private static final double Нша = 0.21F;
   private static final String Ншх = new String("Break");
   private static final String Нш必 = new String("GrimLast");
   private static final String Ншф = new String("GrimLast");
   private static final double НшП = 0.35;
   private static final String НшШ = new String("correction accepted tick={} contacts={}");
   private static final double Ншл = 0.42;
   private static final double НшД = 1.0E-5F;
   private static final String НшР = new String("GrimLast");
   private static final String Ншз = new String("position correction received tick={}");
   private static final String Ншр = new String("web restored tick={} pos={}");
   private static final String НшГ = new String("GrimLast");
   private static final String НшА = new String("GrimLast");
   private static final double Ншт = 1.0E-5F;
   private static final String Ншг = new String("GrimLast");
   private static final String НшЖ = new String("GrimLast");
   private static final String НшФ = new String("Grim 75");
   private static final double НшЭ = 0.35;
   private static final double НшЙ = 0.42;
   private static final String НшЮ = new String("GrimLast");
   private static final String Ншl = new String("vanilla slowdown tick={} pos={} sequence={} synchronized={}");
   private static final double Ншъ = 2.0;
   private static final double НшЛ = 0.5;
   private static final double НшO = 0.5;
   private static final double НшТ = 0.5;
   private static final int НшЧ = Integer.MIN_VALUE;
   private static final int Ншв = Integer.MIN_VALUE;
   private static final int Ншж = Integer.MIN_VALUE;
   private static final int Ншщ = Integer.MIN_VALUE;
   private static final double Нш7 = 1.0E-5F;
   private static final String Ншо = new String("GrimLast");
   private static final String НшЪ = new String("web restored tick={} pos={} sequence={} synchronized={}");
   private static final String Ншй = new String("Grim 75");
   private static final String НшЯ = new String("GrimLast");
   private static final String НшЦ = new String("GrimLast");
   private static final String Нш4 = new String("finish sent tick={} pos={} sequence={}");
   private static final String Ншя = new String("GrimLast");
   private static final String Нш5 = new String("Shard");
   private static final String Ншэ = new String("GrimLast");
   private static final String Нш2 = new String("Settings");
   private static final String Нш6 = new String("Settings");
   private static final String Нш8 = new String("Settings");
   private static final String Ншю = new String("Диагностика Shard");
   private static final String Ншм = new String("Диагностика GrimLast");
   private static final String Ншь = new String("Диагностика GrimLast");
   private static final String Нши = new String("Диагностика Shard");
   private static final String Нше = new String("GrimLast");
   private static final String НшМ = new String("Lony Grief");
   private static final String Ншч = new String("Lony Grief");
   private static final String Ншп = new String("Lony Grief");
   private static final String НшЫ = new String("Custom");
   private static final String Нш诶 = new String("Custom");
   private static final String НшБ = new String("Dimasik/NoWebGrimLast");
   private static final Logger х = LoggerFactory.getLogger(НшБ);

   private void ю(PacketSendObservedEvent var1) {
      if (var1.packet() instanceof ServerboundPongPacket var7) {
         synchronized (this.Л) {
            if (this.必 == MC.player && this.Э == MC.level) {
               Integer var4 = this.с.remove(Integer.valueOf(var7.getId()));
               if (var4 != null) {
                  this.хФ = Math.max(this.хФ, var4);
                  this.с.values().removeIf(var1x -> var1x <= this.хФ);
               }
            }
         }
      } else if (MC.player != null && MC.player == this.必 && MC.level == this.Э) {
         if (var1.packet() instanceof ServerboundAcceptTeleportationPacket) {
            this.е(НшШ, MC.player.tickCount, this.ЕЪ.size());
            if (this.modeSetting.is(НшР)) {
               this.弟р();
            } else {
               this.ЕЪ.clear();
               this.хЖ = MC.player.tickCount;
            }
         } else if (var1.packet() instanceof ServerboundPlayerActionPacket var2) {
            if (var2.getAction() == Action.START_DESTROY_BLOCK) {
               this.з = null;
            } else if (var2.getAction() == Action.ABORT_DESTROY_BLOCK) {
               this.з = var2.getPos().immutable();
            } else if (var2 == this.З) {
               this.хг = var2.getSequence();
            }
         }
      }
   }

   private void у(PacketReceiveEvent var1) {
      Packet var2 = var1.getPacket();
      if (var2 instanceof ClientboundPlayerPositionPacket) {
         this.е(Ншз, MC.player == null ? -1 : MC.player.tickCount);
      }

      if (!var1.isCancelled()
         && (var2 instanceof ClientboundBlockChangedAckPacket || var2 instanceof ClientboundPingPacket || var2 instanceof ClientboundBlockUpdatePacket)) {
         synchronized (this.Л) {
            if (this.必 != null && this.必 == MC.player && this.Э == MC.level) {
               if (var2 instanceof ClientboundBlockChangedAckPacket var4) {
                  this.хЙ = Math.max(this.хЙ, var4.sequence());
               } else {
                  if (var2 instanceof ClientboundBlockUpdatePacket var5 && var5.getBlockState().is(Blocks.COBWEB)) {
                     this.е(Ншр, MC.player.tickCount, var5.getPos());
                     this.l.add(var5.getPos().immutable());
                     return;
                  }

                  if (var2 instanceof ClientboundPingPacket var6 && var6.getId() <= 0 && var6.getId() >= -32767 && this.хЙ > this.хФ) {
                     this.с.put(Integer.valueOf(var6.getId()), Integer.valueOf(this.хЙ));
                     if (this.с.size() > 8) {
                        this.с.pollFirstEntry();
                     }
                  }
               }
            }
         }
      }
   }

   private boolean Е衣() {
      return this.modeSetting.is(НшФ) || this.modeSetting.is(НшЮ);
   }

   private double[] method_435__doubleArray1(double var1) {
      double var3 = (MC.options.keyUp.isDown() ? 1.0 : 0.0) - (MC.options.keyDown.isDown() ? 1.0 : 0.0);
      double var5 = (MC.options.keyLeft.isDown() ? 1.0 : 0.0) - (MC.options.keyRight.isDown() ? 1.0 : 0.0);
      double var7 = Math.hypot(var3, var5);
      if (var7 == 0.0) {
         return new double[]{0.0, 0.0};
      } else {
         var3 /= var7;
         var5 /= var7;
         double var9 = Math.toRadians((double)MC.player.getYRot());
         return new double[]{(var5 * Math.cos(var9) - var3 * Math.sin(var9)) * var1, (var3 * Math.cos(var9) + var5 * Math.sin(var9)) * var1};
      }
   }

   private void 弟р() {
      synchronized (this.Л) {
         this.必 = null;
         this.Э = null;
         this.хЙ = -1;
         this.хФ = -1;
         this.с.clear();
         this.l.clear();
      }

      this.ЕЪ.clear();
      this.field_37.clear();
      this.з = null;
      this.З = null;
      this.хг = -1;
      this.хЖ = Integer.MIN_VALUE;
      this.хЭ = Integer.MIN_VALUE;
      this.Щь = false;
   }

   public void 弟(PlayerMoveEvent var1) {
      boolean var2 = this.Щм;
      this.Щм = false;
      if (MC.player != null && this.Е衣() && this.Еа()) {
         ((WebSlowdownState)MC.player).dimas$clearWebSlowdown();
      }

      if (this.modeSetting.is(НшЕ) && var2 && MC.player != null) {
         double[] var3 = this.method_435__doubleArray1((double)this.horizontalSpeedSetting.getValue().floatValue());
         double var4 = this.Щ8 ? (double)this.ascentSpeedSetting.getValue().floatValue() : (this.Щю ? (double)(-this.descentSpeedSetting.getValue()) : 0.0);
         var1.setMovement(new Vec3(var3[0], var4, var3[1]));
      }
   }

   private void е(String var1, Object... var2) {
      if (this.modeSetting.is(Ншя) && this.Ес.getValue()) {
         х.info(var1, var2);
      }
   }

   @Override
   public void onDisable() {
      this.ЕЪ.clear();
      this.field_37.clear();
      this.必 = null;
      this.Э = null;
      this.з = null;
      this.хЖ = Integer.MIN_VALUE;
      this.Щь = false;
      super.onDisable();
   }

   private void е(AABB var1, int var2) {
      double[] var3 = this.method_435__doubleArray1(0.35);
      Vec3 var4 = MC.player.getDeltaMovement();
      double var5 = MC.options.keyJump.isDown() ? Math.max(var4.y, 0.42) : var4.y;
      AABB var7 = var1.expandTowards(var4).minmax(var1.expandTowards(var3[0], var5, var3[1]));
      BlockPos var8 = BlockPos.containing(var7.minX, var7.minY, var7.minZ);
      BlockPos var9 = BlockPos.containing(var7.maxX, var7.maxY, var7.maxZ);

      for (BlockPos var11 : BlockPos.betweenClosed(var8, var9)) {
         if (var7.intersects(new AABB(var11)) && !var1.intersects(new AABB(var11)) && MC.level.getBlockState(var11).is(Blocks.COBWEB)) {
            BlockPos var12 = var11.immutable();
            NoWebModule.PositionState var13 = this.ЕЪ.computeIfAbsent(var12, var0 -> new NoWebModule.PositionState());
            var13.хЕ = var2;
            if (var13.хН <= this.хФ) {
               this.е(var12, var13, var2);
            }
         }
      }
   }

   private void е(AABB var1, int var2, int var3) {
      BlockPos var4 = BlockPos.containing(var1.minX, var1.minY, var1.minZ);
      BlockPos var5 = BlockPos.containing(var1.maxX, var1.maxY, var1.maxZ);
      ArrayList<BlockPos> var6 = new ArrayList<>();

      for (BlockPos var8 : BlockPos.betweenClosed(var4, var5)) {
         if (var1.intersects(new AABB(var8)) && MC.level.getBlockState(var8).is(Blocks.COBWEB)) {
            NoWebModule.PositionState var9 = this.ЕЪ.computeIfAbsent(var8.immutable(), var0 -> new NoWebModule.PositionState());
            var9.хЕ = var2;
            if (var9.хН <= var3) {
               var6.add(var8.immutable());
            }
         }
      }

      var6.sort(Comparator.comparingInt(var1x -> this.ЕЪ.get(var1x).хЗ));

      for (BlockPos var11 : var6) {
         this.е(var11, this.ЕЪ.get(var11), var2);
      }
   }

   private Direction method_44e__Direction_fbmv2b(BlockPos var1) {
      LocalPlayer var2 = MC.player;
      ObservedMovementPackets.Snapshot var3 = ObservedMovementPackets.ш(
         var2.connection.getConnection(), var2.getX(), var2.getY(), var2.getZ(), var2.getYRot(), var2.getXRot(), var2.onGround(), var2.horizontalCollision
      );
      if (var3.positionKnown() && var3.rotationKnown()) {
         double var4 = (double)var2.getDimensions(Pose.STANDING).eyeHeight();
         double var6 = (double)var2.getDimensions(Pose.CROUCHING).eyeHeight();
         double var8 = (double)var2.getDimensions(Pose.SWIMMING).eyeHeight();
         AABB var10 = new AABB(var1);
         Vec3 var11 = Vec3.directionFromRotation(var3.pitch(), var3.yaw());
         if (var3.x() > var10.minX
            && var3.x() < var10.maxX
            && var3.z() > var10.minZ
            && var3.z() < var10.maxZ
            && var3.y() + var8 < var10.maxY
            && var3.y() + var4 > var10.minY) {
            return Direction.getApproximateNearest(var11).getOpposite();
         } else {
            double var12 = var2.blockInteractionRange();
            VoxelShape var14 = Shapes.block();
            Vec3 var15 = var11.scale(var12);

            for (double var19 : new double[]{var4, var6, var8}) {
               Vec3 var21 = new Vec3(var3.x(), var3.y() + var19, var3.z());
               BlockHitResult var22 = var14.clip(var21, var21.add(var15), var1);
               if (var22 != null) {
                  return var22.getDirection();
               }
            }

            return null;
         }
      } else {
         return null;
      }
   }

   private void 弟1() {
      if (this.必 != MC.player || this.Э != MC.level) {
         synchronized (this.Л) {
            this.必 = MC.player;
            this.Э = MC.level;
            this.хЙ = -1;
            this.хФ = -1;
            this.с.clear();
            this.l.clear();
         }

         this.з = null;
         this.хЖ = Integer.MIN_VALUE;
         this.хЭ = Integer.MIN_VALUE;
         this.ЕЪ.clear();
         this.field_37.clear();
      }
   }

   private boolean Еа() {
      if (MC.player != null && MC.level != null && MC.player == this.必 && MC.level == this.Э) {
         int var1 = this.У(MC.player.tickCount);
         AABB var2 = MC.player.getBoundingBox().deflate(1.0E-5F);
         BlockPos var3 = BlockPos.containing(var2.minX, var2.minY, var2.minZ);
         BlockPos var4 = BlockPos.containing(var2.maxX, var2.maxY, var2.maxZ);
         boolean var5 = false;

         for (BlockPos var7 : BlockPos.betweenClosed(var3, var4)) {
            if (var2.intersects(new AABB(var7)) && MC.level.getBlockState(var7).is(Blocks.COBWEB)) {
               NoWebModule.PositionState var8 = this.ЕЪ.get(var7);
               if (var8 == null || var8.хН <= var1) {
                  if (MC.player.tickCount % 5 == 0) {
                     this.е(Ншl, MC.player.tickCount, var7, var8 == null ? -1 : var8.хН, var1);
                  }

                  return false;
               }

               var5 = true;
            }
         }

         return var5;
      } else {
         return false;
      }
   }

   private void 弟ь() {
      boolean var1 = this.Е衣() && this.Еа.getValue() && this.method_435__boolean(2.0);
      if (var1 && MC.options.keyJump.isDown()) {
         if (MC.player.isSprinting()) {
            MC.player.setSprinting(false);
            this.Щь = true;
         }
      } else if (this.Щь && MC.player.onGround()) {
         MC.player.setSprinting(true);
         this.Щь = false;
      }
   }

   private boolean Е0() {
      if (MC.player != null && MC.level != null) {
         double var1 = MC.player.getDeltaMovement().y;
         if (var1 > 0.0 && MC.player == this.必 && MC.level == this.Э && this.хЭ == MC.player.tickCount - 1) {
            return true;
         } else {
            double[] var3 = this.modeSetting.is(Нш必) ? this.method_435__doubleArray1(0.35) : new double[]{0.0, 0.0};
            double var4 = this.modeSetting.is(Ншф) && MC.options.keyJump.isDown() ? Math.max(var1, 0.42) : Math.min(0.0, var1);
            AABB var6 = MC.player.getBoundingBox().deflate(1.0E-5F).expandTowards(var3[0], var4, var3[1]);
            BlockPos var7 = BlockPos.containing(var6.minX, var6.minY, var6.minZ);
            BlockPos var8 = BlockPos.containing(var6.maxX, var6.maxY, var6.maxZ);

            for (BlockPos var10 : BlockPos.betweenClosed(var7, var8)) {
               if (var6.intersects(new AABB(var10)) && MC.level.getBlockState(var10).is(Blocks.COBWEB)) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   public void й(MovementInputEvent var1) {
      this.Щ8 = var1.isJumping();
      this.Щю = var1.isSneaking();
      if (!this.Е衣() || !this.Е0() || !this.modeSetting.is(Ныш) && MC.player.tickCount % 2 != 0) {
         if (this.modeSetting.is(Ныц) && this.Щм) {
            var1.setSneaking(false);
         }
      } else {
         var1.setSneaking(true);
      }
   }

   private int У(int var1) {
      synchronized (this.Л) {
         for (BlockPos var4 : this.l) {
            NoWebModule.PositionState var5 = this.ЕЪ.remove(var4);
            if (this.modeSetting.is(Ншо) && var5 != null && var5.хН >= 0) {
               this.е(НшЪ, var1, var4, var5.хН, this.хФ);
            }

            if (this.modeSetting.is(Ншй) && var5 != null && var5.хН > this.хФ) {
               this.хЖ = var1;
            }
         }

         this.l.clear();
         return this.хФ;
      }
   }

   public void Бю(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null) {
         this.弟ь();
         if (this.Е衣()) {
            this.弟з();
         } else if (((WebSlowdownState)MC.player).dimas$isInWeb()) {
            if (this.modeSetting.is(НшЗ)) {
               MC.player.setDeltaMovement(MC.player.getDeltaMovement().x, 0.0, MC.player.getDeltaMovement().z);
               if (MC.options.keyJump.isDown()) {
                  MC.player.setDeltaMovement(MC.player.getDeltaMovement().x, 0.9F, MC.player.getDeltaMovement().z);
               }

               if (MC.options.keyShift.isDown()) {
                  MC.player.setDeltaMovement(MC.player.getDeltaMovement().x, -0.9F, MC.player.getDeltaMovement().z);
               }

               FlightMovementHelper.Э(0.21F);
            } else if (this.modeSetting.is(Ншс)) {
               MC.player.setDeltaMovement(MC.player.getDeltaMovement().x, 0.0, MC.player.getDeltaMovement().z);
               if (MC.options.keyJump.isDown()) {
                  MC.player
                     .setDeltaMovement(
                        MC.player.getDeltaMovement().x, (double)this.verticalSpeedSetting.getValue().floatValue(), MC.player.getDeltaMovement().z
                     );
               }

               if (MC.options.keyShift.isDown()) {
                  MC.player.setDeltaMovement(MC.player.getDeltaMovement().x, (double)(-this.verticalSpeedSetting.getValue()), MC.player.getDeltaMovement().z);
               }

               FlightMovementHelper.Э((double)this.speedSetting.getValue().floatValue());
            }
         }
      } else {
         this.Щ8 = false;
         this.Щю = false;
         this.Щм = false;
         this.Щь = false;
      }
   }

   @Override
   public void loadSettings(JsonObject var1) {
      JsonObject var2 = SettingOptionMigration.migrate(var1, this.modeSetting.getName(), Нш5, Ншэ);
      if (var2 != null && var2.has(Нш2) && var2.get(Нш6).isJsonObject()) {
         JsonObject var3 = var2.getAsJsonObject(Нш8);
         if (var3.has(Ншю) && !var3.has(Ншм)) {
            var3.add(Ншь, var3.remove(Нши));
         }
      }

      super.loadSettings(var2);
   }

   private void 弟з() {
      if (this.modeSetting.is(НшГ) && MC.player != null && MC.level != null) {
         this.弟1();
      }

      if (MC.player == this.必 && MC.level == this.Э && MC.gameMode != null && MC.player.connection != null) {
         int var1 = MC.player.tickCount;
         int var2 = this.У(var1);
         AABB var3 = MC.player.getBoundingBox().deflate(1.0E-5F);
         if (this.modeSetting.is(НшА)) {
            this.е(var3, var1, var2);
            this.е(var3, var1);
         }

         for (Entry var5 : this.ЕЪ.entrySet()) {
            BlockPos var6 = (BlockPos)var5.getKey();
            NoWebModule.PositionState var7 = (NoWebModule.PositionState)var5.getValue();
            if (var7.хЕ == var1 - 1
               && var7.хН <= var2
               && (!this.modeSetting.is(Ншг) || var3.intersects(new AABB(var6)))
               && MC.level.getBlockState(var6).is(Blocks.COBWEB)
               && this.е(var6, var7, var1)
               && !this.modeSetting.is(НшЖ)) {
               return;
            }
         }
      }
   }

   private boolean е(BlockPos var1, NoWebModule.PositionState var2, int var3) {
      if (MC.gameMode.isDestroying()) {
         return false;
      } else {
         if (this.modeSetting.is(НшЯ)) {
            if (this.хЖ != var3) {
               this.field_37.clear();
            }

            if (this.field_37.contains(var1)) {
               return false;
            }
         } else if (this.хЖ == var3) {
            return false;
         }

         Direction var4 = this.method_44e__Direction_fbmv2b(var1);
         if (var4 == null) {
            return false;
         } else {
            this.хЖ = var3;
            if (this.modeSetting.is(НшЦ)) {
               this.field_37.add(var1.immutable());
            }

            if (!var1.equals(this.з)) {
               MC.player.connection.send(new ServerboundPlayerActionPacket(Action.ABORT_DESTROY_BLOCK, var1, Direction.DOWN, 0));
               if (!var1.equals(this.з)) {
                  return false;
               }
            }

            this.хг = -1;

            try {
               MC.gameMode.startPrediction(MC.level, var3x -> {
                  this.З = new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, var1, var4, var3x);
                  return this.З;
               });
            } finally {
               this.З = null;
            }

            if (this.хг < 0) {
               return false;
            } else {
               var2.хН = this.хг;
               var2.хЗ = var3;
               this.е(Нш4, var3, var1, this.хг);
               return true;
            }
         }
      }
   }

   private boolean method_435__boolean(double var1) {
      double var3 = var1 * var1;
      BlockPos var5 = MC.player.blockPosition();

      for (BlockPos var7 : BlockPos.betweenClosed(var5.offset(-2, -2, -2), var5.offset(2, 2, 2))) {
         if (MC.level.getBlockState(var7).is(Blocks.COBWEB)) {
            double var8 = MC.player.getX() - ((double)var7.getX() + 0.5);
            double var10 = MC.player.getY() - ((double)var7.getY() + 0.5);
            double var12 = MC.player.getZ() - ((double)var7.getZ() + 0.5);
            if (var8 * var8 + var10 * var10 + var12 * var12 <= var3) {
               return true;
            }
         }
      }

      return false;
   }

   private void ю(StuckInBlockEvent var1) {
      if (!var1.isCancelled() && MC.gameMode != null && MC.player.connection != null) {
         this.弟1();
         int var2 = MC.player.tickCount;
         int var3 = this.У(var2);
         if (this.хЭ != var2) {
            this.ЕЪ.values().removeIf(var2xx -> var2xx.хЕ < var2 - 1 && (var2xx.хН <= var3 || var2xx.хЕ < var2 - 200));
            this.хЭ = var2;
         }

         BlockPos var4 = var1.getPosition().immutable();
         NoWebModule.PositionState var5 = this.ЕЪ.computeIfAbsent(var4, var0 -> new NoWebModule.PositionState());
         var5.хЕ = var2;
         if (var5.хН > var3 || this.е(var4, var5, var2)) {
            var1.setCancelled(true);
         }
      }
   }

   public void е(StuckInBlockEvent var1) {
      if (MC.player != null && MC.level != null) {
         this.Щм = true;
         if (this.Е衣()) {
            this.ю(var1);
         } else if (this.modeSetting.is(Ншх) && MC.gameMode != null) {
            MC.gameMode
               .startPrediction(MC.level, var1xx -> new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, var1.getPosition(), Direction.UP, var1xx));
            var1.setCancelled(true);
         }
      }
   }

   public NoWebModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.modeSetting = new ModeSetting(
         Ны8, new SettingOption(Ныю), new SettingOption(Ным), new SettingOption(Ныь), new SettingOption(Ныи), new SettingOption(Ные), new SettingOption(НыМ)
      );
      this.speedSetting = new SliderSetting(Ныч, 0.21F, 0.1F, 1.0F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(Нш诶));
      this.verticalSpeedSetting = new SliderSetting(НыБ, 0.9F, 0.1F, 2.0F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(НшЫ));
      this.horizontalSpeedSetting = new SliderSetting(НыО, 0.11F, 0.005F, 0.5F).withStep(0.005F).visibleWhen(() -> this.modeSetting.is(Ншп));
      this.ascentSpeedSetting = new SliderSetting(НыС, 0.01F, 0.005F, 0.5F).withStep(0.005F).visibleWhen(() -> this.modeSetting.is(Ншч));
      this.descentSpeedSetting = new SliderSetting(Ны3, 0.125F, 0.005F, 0.5F).withStep(0.005F).visibleWhen(() -> this.modeSetting.is(НшМ));
      this.Еа = new BooleanSetting(Ны_, false).visibleWhen(this::Е衣);
      this.Ес = new BooleanSetting(Ны0, false).visibleWhen(() -> this.modeSetting.is(Нше));
      this.хг = -1;
      this.хЖ = Integer.MIN_VALUE;
      this.field_37 = new HashSet<>();
      this.хЭ = Integer.MIN_VALUE;
      this.Л = new Object();
      this.хЙ = -1;
      this.хФ = -1;
      this.с = new LinkedHashMap<>();
      this.l = new HashSet<>();
      this.ЕЪ = new HashMap<>();
      this.playerTickEventListener = this::Бю;
      this.stuckInBlockEventListener = this::е;
      this.movementInputEventListener = this::й;
      this.playerMoveEventListener = this::弟;
      this.packetSendObservedEventListener = this::ю;
      this.packetReceiveEventListener = this::у;
      this.addSettings(
         new Setting[]{
            this.modeSetting,
            this.speedSetting,
            this.verticalSpeedSetting,
            this.horizontalSpeedSetting,
            this.ascentSpeedSetting,
            this.descentSpeedSetting,
            this.Еа,
            this.Ес
         }
      );
   }

   private static final class PositionState {
      private int хЕ;
      private int хЗ = Integer.MIN_VALUE;
      private int хН = -1;
      private static final int ещ = Integer.MIN_VALUE;
   }
}
