package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

/**
 * ElytraPlusV2 — порт ElytraFlyModule под 26.2.
 *
 * Три метода обхода:
 * 1. SIMULATION (Grim): обход через множители трения и имитацию физики движка.
 * 2. OSCILLATOR (Vulcan): ломает эвристику "Constant Speed" сложными волновыми векторами.
 * 3. PACKET-CLUSTER (Hybrid): группировка пакетов движения для обхода чеков Speed/Dist/Time.
 */
public final class ElytraPlusV2Module extends Module {
   // ==================== [ Настройки Полёта ] ====================
   private final SliderSetting factor = new SliderSetting("Скорость (Factor)", 2.8F, 0.1F, 10.0F);
   private final SliderSetting yMotion = new SliderSetting("Вертикаль (Y)", 0.005F, 0.0F, 0.05F).withStep(0.001F);

   // ==================== [ Методы Обхода ] ====================
   private final ModeSetting bypassMethod = new ModeSetting("Метод Обхода",
      new SettingOption("Simulation"), new SettingOption("Oscillator"), new SettingOption("Cluster"));

   private final BooleanSetting antiPose = new BooleanSetting("Pose-Lock (Vulcan Fix)", true);
   private final SliderSetting distReset = new SliderSetting("Сброс Дистанции (м)", 16.0F, 5.0F, 35.0F);
   private final BooleanSetting frictionFix = new BooleanSetting("Grim Friction", true);
   private final SliderSetting packetDelay = new SliderSetting("Cluster Delay (ticks)", 1.0F, 1.0F, 5.0F)
      .withStep(1.0F)
      .visibleWhen(() -> this.bypassMethod.is("Cluster"));
   private final SliderSetting momentumKill = new SliderSetting("Momentum Kill (Disable)", 0.01F, 0.01F, 0.5F);

   // ==================== [ Состояние ] ====================
   private int ticks = 0;
   private Vec3 lastPos = Vec3.ZERO;
   private double traveled = 0.0D;
   private boolean shouldReset = false;

   private final EventListener<PlayerTickEvent> playerTickEventListener = this::onPlayerTick;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener = this::onPacketReceive;

   public ElytraPlusV2Module() {
      super("ElytraPlusV2", "OMEGA BYPASS BUILD", ModuleCategory.MOVEMENT);
      this.addSettings(this.factor, this.yMotion, this.bypassMethod, this.antiPose, this.distReset,
         this.frictionFix, this.packetDelay, this.momentumKill);
   }

   @Override
   public void onEnable() {
      this.ticks = 0;
      this.traveled = 0.0D;
      this.shouldReset = false;
      if (MC.player != null) {
         this.lastPos = MC.player.position();
      }
   }

   @Override
   public void onDisable() {
      if (MC.player != null) {
         // Grim Momentum Kill: полное гашение инерции при выключении.
         double kill = this.momentumKill.getValue();
         Vec3 motion = MC.player.getDeltaMovement();
         MC.player.setDeltaMovement(motion.x * kill, 0.0D, motion.z * kill);
      }

      this.ticks = 0;
      this.traveled = 0.0D;
      this.shouldReset = false;
   }

   private void onPlayerTick(PlayerTickEvent event) {
      if (MC.player == null || MC.level == null) {
         return;
      }

      if (!MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
         return;
      }

      this.ticks++;

      // Vulcan Pose Lock: если сервер пытается сбросить флаг полёта.
      if (this.antiPose.getValue() && !MC.player.isFallFlying() && !MC.player.onGround()
         && MC.player.getDeltaMovement().y < 0.0D) {
         this.startFallFlying();
      }

      if (MC.player.isFallFlying()) {
         this.applyBypassMovement();
      }
   }

   private void applyBypassMovement() {
      // Vulcan Distance Tracking.
      Vec3 position = MC.player.position();
      this.traveled += position.distanceTo(this.lastPos);
      this.lastPos = position;

      if (this.traveled >= this.distReset.getValue()) {
         this.traveled = 0.0D;
         this.startFallFlying();
         this.shouldReset = true; // триггер микро-паузы
      }

      Vec3 motion = MC.player.getDeltaMovement();
      double yaw = Math.toRadians(MC.player.getYRot());
      double f = this.factor.getValue();
      double x = 0.0D;
      double z = 0.0D;
      double y = motion.y;

      // ==================== [ СПОСОБ 1: SIMULATION (Grim) ] ====================
      if (this.bypassMethod.is("Simulation")) {
         x = -Math.sin(yaw) * (f / 11.5D);
         z = Math.cos(yaw) * (f / 11.5D);
         if (this.frictionFix.getValue()) {
            x = (motion.x + x) * 0.991D; // имитация трения воздуха
            z = (motion.z + z) * 0.991D;
         }
      }
      // ==================== [ СПОСОБ 2: OSCILLATOR (Vulcan) ] ====================
      else if (this.bypassMethod.is("Oscillator")) {
         // Сложная волна: комбинация Sin и Cos для X/Z.
         double wave = Math.sin(this.ticks * 0.5D) * 0.08D;
         double waveFactor = f + wave;
         x = -Math.sin(yaw) * (waveFactor / 10.0D);
         z = Math.cos(yaw) * (waveFactor / 10.0D);
         x += motion.x;
         z += motion.z;
      }
      // ==================== [ СПОСОБ 3: CLUSTER (Hybrid) ] ====================
      else if (this.bypassMethod.is("Cluster")) {
         int delay = Math.max(1, this.packetDelay.getValue().intValue());
         if (this.ticks % delay == 0) {
            x = -Math.sin(yaw) * (f / 8.0D);
            z = Math.cos(yaw) * (f / 8.0D);
            x += motion.x;
            z += motion.z;
         } else {
            // В тики паузы почти не двигаемся, чтобы средняя скорость была легитной.
            x = motion.x * 0.5D;
            z = motion.z * 0.5D;
         }
      }

      // Обход чека Motion.Y (вертикальное дыхание).
      double yStep = this.yMotion.getValue();
      y += (this.ticks % 2 == 0) ? yStep : -yStep;

      // Микро-пауза для сброса Vulcan (Anti-Rollback).
      if (this.shouldReset) {
         x *= 0.05D;
         z *= 0.05D;
         this.shouldReset = false;
      }

      MC.player.setDeltaMovement(x, y, z);
   }

   private void startFallFlying() {
      if (!this.enabled || MC.player == null) {
         return;
      }

      if (!MC.player.isFallFlying()) {
         MC.player.startFallFlying();
      }

      if (MC.getConnection() != null) {
         MC.getConnection().send(new ServerboundPlayerCommandPacket(MC.player, Action.START_FALL_FLYING));
      }
   }

   private void onPacketReceive(PacketReceiveEvent event) {
      if (!this.enabled || MC.player == null || MC.level == null) {
         return;
      }

      var packet = event.getPacket();
      if (packet instanceof ClientboundPlayerPositionPacket) {
         // Телепорт/флаг сервера сбрасывает накопленную дистанцию.
         this.traveled = 0.0D;
         this.shouldReset = false;
         return;
      }

      // Vulcan Metadata Protection.
      if (packet instanceof ClientboundSetEntityDataPacket data && this.antiPose.getValue()
         && data.id() == MC.player.getId() && !data.packedItems().isEmpty()) {
         for (var item : data.packedItems()) {
            if (item.id() == 6 && MC.player.isFallFlying()) {
               event.setCancelled(true);
               // PacketReceiveEvent приходит из netty-потока — перекладываем отправку на клиентский поток.
               MC.execute(this::startFallFlying);
               break;
            }
         }
      }
   }
}
