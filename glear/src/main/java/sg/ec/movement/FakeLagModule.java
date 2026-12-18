package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundMoveEntityPacket;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.VecDeltaCodec;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class FakeLagModule extends Module {
   private final ModeSetting modeSetting;
   private final MultiToggleSetting resetConditionsSetting;
   private final SliderSetting delaySetting;
   private final CopyOnWriteArrayList<FakeLagModule.DelayedPacket> а;
   private final ElapsedTimer elapsedTimer;
   private AABB З;
   private final EventListener<PacketSendEvent> packetSendEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private static final String MODULE_NAME = new String("FakeLag");
   private static final String MODULE_DESCRIPTION = new String("Добавляет лаги для игрока");
   private static final String field_33_42a = new String("Режим");
   private static final String field_33_439 = new String("Задержка");
   private static final String field_33_42f = new String("Лаги");
   private static final String field_33_426 = new String("Сбарсывать при");
   private static final String field_33_34 = new String("Ударе");
   private static final String field_33_44f = new String("Задержка");
   private static final float field_33_35 = 100.0F;
   private static final float field_33_44d = 1000.0F;
   private static final float field_33_32 = 50.0F;
   private static final String field_33_36 = new String("Задержка");
   private static final String field_33_38 = new String("Лаги");
   private static final String field_33_44e = new String("Ударе");

   public void Ц(PacketSendEvent var1) {
      // LiquidBounce BlinkManager.fireEvent: let listeners (Scaffold's Blink feature,
      // future NoFallBlink/Backtrack-style handlers) vote on FLUSH/PASS/QUEUE first.
      BlinkPacketEvent blinkEvent = new BlinkPacketEvent(var1.getPacket(), BlinkPacketEvent.Origin.OUTGOING);
      DimasikClient.getInstance().getEventBus().post(blinkEvent);
      if (this.Ы(var1.getPacket())) {
         // FakeLag's own vote — the module wants this packet queued (LB ModuleFakeLag's
         // listener sets Action.QUEUE; the priority setter keeps the highest vote).
         blinkEvent.setAction(BlinkPacketEvent.Action.QUEUE);
      }

      if (blinkEvent.getAction() == BlinkPacketEvent.Action.PASS) {
         return;
      }

      this.诶(var1.getPacket());
      if (this.modeSetting.is(field_33_36)) {
         this.ГЭ();
      } else if (this.modeSetting.is(field_33_38)) {
         this.и(var1.getPacket());
      }

      var1.setCancelled(true);
   }

   private void ГЭ() {
      if (!this.а.isEmpty()) {
         for (FakeLagModule.DelayedPacket var2 : this.а) {
            if (var2.delay <= System.currentTimeMillis()) {
               SilentPacketSender.sendSilently(var2.packet);
               this.а.remove(var2);
            }
         }
      }
   }

   public FakeLagModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.modeSetting = new ModeSetting(field_33_42a, new SettingOption(field_33_439), new SettingOption(field_33_42f));
      this.resetConditionsSetting = new MultiToggleSetting(field_33_426, new SettingOption(field_33_34, true));
      this.delaySetting = new SliderSetting(field_33_44f, 100.0F, 0.0F, 1000.0F).withStep(50.0F);
      this.а = new CopyOnWriteArrayList<>();
      this.elapsedTimer = new ElapsedTimer();
      this.З = null;
      this.packetSendEventListener = this::Ц;
      this.packetReceiveEventListener = this::М;
      this.worldRenderEventListener = this::Й;
      this.addSettings(new Setting[]{this.modeSetting, this.resetConditionsSetting, this.delaySetting});
   }

   private void 诶(Packet<?> var1) {
      if (this.Ы(var1)) {
         this.а.add(new FakeLagModule.DelayedPacket(var1, System.currentTimeMillis() + this.delaySetting.getValue().longValue()));
      }
   }

   public void Й(WorldRenderEvent var1) {
      if (this.З != null) {
         WorldGeometryRenderer.drawBox(
            var1.getPoseStack(),
            var1.getBuffers().getBuffer(XrayRenderTypes.LINES),
            var1.getCameraPosition(),
            this.З.minX,
            this.З.minY,
            this.З.minZ,
            this.З.maxX,
            this.З.maxY,
            this.З.maxZ,
            -1,
            false
         );
      }
   }

   public void М(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundMoveEntityPacket var2 && var2.hasPosition() && var2.getEntity(MC.level) instanceof LocalPlayer var6) {
         VecDeltaCodec var7 = var6.getPositionCodec();
         Vec3 var5 = var7.decode((long)var2.getXa(), (long)var2.getYa(), (long)var2.getZa());
         this.З = new AABB(
            var5.x - (double)(MC.player.getBbWidth() / 2.0F),
            var5.y,
            var5.z - (double)(MC.player.getBbWidth() / 2.0F),
            var5.x + (double)(MC.player.getBbWidth() / 2.0F),
            var5.y + (double)MC.player.getBbHeight(),
            var5.z + (double)(MC.player.getBbWidth() / 2.0F)
         );
      }
   }

   private void и(Packet<?> var1) {
      if (!this.а.isEmpty() && (this.elapsedTimer.hasElapsed(this.delaySetting.getValue().longValue()) || !this.Ы(var1))) {
         if (!this.Ы(var1)) {
            SilentPacketSender.sendSilently(var1);
         }

         for (FakeLagModule.DelayedPacket var3 : this.а) {
            SilentPacketSender.sendSilently(var3.packet);
            this.а.remove(var3);
            Packet var5 = var3.packet;
            if (var5 instanceof ServerboundMovePlayerPacket) {
               ServerboundMovePlayerPacket var4 = (ServerboundMovePlayerPacket)var5;
               if (var4.hasPosition()) {
                  this.З = new AABB(
                     var4.getX(0.0) - (double)(MC.player.getBbWidth() / 2.0F),
                     var4.getY(0.0),
                     var4.getZ(0.0) - (double)(MC.player.getBbWidth() / 2.0F),
                     var4.getX(0.0) + (double)(MC.player.getBbWidth() / 2.0F),
                     var4.getY(0.0) + (double)MC.player.getBbHeight(),
                     var4.getZ(0.0) + (double)(MC.player.getBbWidth() / 2.0F)
                  );
               }
            }
         }

         this.elapsedTimer.reset();
      }
   }

   @Override
   public void onDisable() {
      if (!this.а.isEmpty()) {
         for (FakeLagModule.DelayedPacket var2 : this.а) {
            SilentPacketSender.sendSilently(var2.packet);
            this.а.remove(var2);
         }
      }
   }

   private boolean Ы(Packet<?> var1) {
      return !(var1 instanceof ServerboundAttackPacket) && this.resetConditionsSetting.isSelected(field_33_44e);
   }

   public static record DelayedPacket(Packet<?> packet, long delay) {
   }
}
