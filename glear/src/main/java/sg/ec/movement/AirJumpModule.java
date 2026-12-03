package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ServerboundPongPacket;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.world.phys.Vec3;

public class AirJumpModule extends Module {
   private final ModeSetting field_38;
   private final CopyOnWriteArrayList<Packet<?>> с;
   private final CopyOnWriteArrayList<Vec3> х;
   private boolean ат;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PacketSendEvent> packetSendEventListener;
   private final EventListener<PlayerSyncEvent> playerSyncEventListener;
   private static final String MODULE_NAME = new String("AirJump");
   private static final String MODULE_DESCRIPTION = new String("Прыжок в воздухе");
   private static final String хВу = new String("Обход");
   private static final String хВI = new String("Matrix");
   private static final String хВы = new String("Default");
   private static final String хВш = new String("WindCharge");
   private static final String хВц = new String("WindCharge");
   private static final String хЬЕ = new String("WindCharge");
   private static final String хЬЗ = new String("Default");
   private static final String хЬН = new String("Matrix");
   private static final String хЬЩ = new String("Matrix");
   private static final double хЬа = 0.5;
   private static final double хЬс = 0.5;
   private static final double хЬх = -1.0;

   private boolean НМ() {
      return MC.level.getBlockCollisions(MC.player, MC.player.getBoundingBox().inflate(0.5, 0.0, 0.5).move(0.0, -1.0, 0.0)).iterator().hasNext()
         && MC.player.tickCount % 2 == 0;
   }

   public AirJumpModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.field_38 = new ModeSetting(хВу, new SettingOption(хВI), new SettingOption(хВы), new SettingOption(хВш));
      this.с = new CopyOnWriteArrayList<>();
      this.х = new CopyOnWriteArrayList<>();
      this.packetReceiveEventListener = this::O;
      this.playerTickEventListener = this::жИ;
      this.packetSendEventListener = this::е;
      this.playerSyncEventListener = this::method_33;
      this.addSettings(new Setting[]{this.field_38});
   }

   @Override
   public void onDisable() {
      this.въ();
   }

   public void е(PacketSendEvent var1) {
      if (this.field_38.is(хЬЕ) && var1.getPacket() instanceof ServerboundPongPacket var2 && this.ат) {
         this.с.add(var1.getPacket());
         var1.setCancelled(true);
      }
   }

   public void O(PacketReceiveEvent var1) {
      if (this.field_38.is(хВц)) {
         if (var1.getPacket() instanceof ClientboundExplodePacket var2) {
            if (var2.playerKnockback().isPresent()) {
               this.х.add((Vec3)var2.playerKnockback().get());
               this.ат = true;
               var1.setCancelled(true);
            }
         } else if (var1.getPacket() instanceof ClientboundSetEntityMotionPacket) {
            var1.setCancelled(true);
         }
      }
   }

   private void method_33(PlayerSyncEvent var1) {
      if (MC.player != null && MC.level != null && this.field_38.is(хЬЩ) && this.НМ()) {
         var1.setOnGround(true);
      }
   }

   private void въ() {
      this.с.forEach(SilentPacketSender::sendSilently);
      this.х.forEach(MC.player::addDeltaMovement);
      this.х.clear();
      this.с.clear();
   }

   private void жИ(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null) {
         if (this.field_38.is(хЬЗ)) {
            MC.player.setOnGround(true);
         }

         if (this.field_38.is(хЬН) && this.НМ()) {
            MC.player.fallDistance = 0.0;
            MC.player.noJumpDelay = 0;
            MC.player.setOnGround(true);
         }
      }
   }
}
