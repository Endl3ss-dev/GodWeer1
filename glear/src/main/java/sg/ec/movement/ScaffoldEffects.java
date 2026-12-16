// Adapted from LiquidBounce Scaffold, Copyright (c) 2015-2026 CCBlueX, GPL-3.0-or-later.
package sg.ec.movement;

import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import sg.ec.*;

final class ScaffoldEffects implements MinecraftAccess {
   private final BooleanSetting render = new BooleanSetting("Render", true);
   private final ColorSetting color = new ColorSetting("Color", 0x4842aaff).visibleWhen(render::getValue);
   private final ColorSetting outline = new ColorSetting("OutlineColor", 0xff42aaff).visibleWhen(render::getValue);
   private final SliderSetting start = new SliderSetting("StartSize", 1, 0, 2).withStep(.01f).visibleWhen(render::getValue);
   private final SliderSetting end = new SliderSetting("EndSize", .8f, 0, 2).withStep(.01f).visibleWhen(render::getValue);
   private final SliderSetting in = new SliderSetting("InTime", 500, 0, 5000).withStep(1).visibleWhen(render::getValue);
   private final SliderSetting out = new SliderSetting("OutTime", 500, 0, 5000).withStep(1).visibleWhen(render::getValue);
   private final BooleanSetting blink = new BooleanSetting("Blink", false);
   private final SliderSetting time = new SliderSetting("Time Min", 50, 0, 3000).withStep(1).visibleWhen(blink::getValue);
   private final SliderSetting timeMax = new SliderSetting("Time Max", 250, 0, 3000).withStep(1).minimumFrom(time).visibleWhen(blink::getValue);
   private final MultiToggleSetting flushOn = new MultiToggleSetting("FlushOn", new SettingOption("Place"), new SettingOption("Towering"),
      new SettingOption("Sneaking"), new SettingOption("NotSneaking"), new SettingOption("OnGround"), new SettingOption("InAir")).visibleWhen(blink::getValue);
   private final BlockPos[] positions = new BlockPos[64];
   private final long[] times = new long[64];
   private int cursor;
   private final Packet<?>[] pending = new Packet<?>[128];
   private int queued;
   private Object connection;
   private long deadline;

   void register(ScaffoldModule module) {
      module.addSettings(render, color, outline, start, end, in, out, blink, time, timeMax, flushOn);
   }

   void placed(BlockPos pos) {
      if (render.getValue()) {
         positions[cursor] = pos;
         times[cursor] = System.currentTimeMillis();
         cursor = (cursor + 1) % positions.length;
      }
      if (blink.getValue() && deadline == 0) {
         connection = MC.getConnection();
         deadline = System.nanoTime() + ScaffoldBridge.sample(time, timeMax) * 1000000L;
      }
   }

   void tick() {
      if (deadline != 0 && (!blink.getValue() || System.nanoTime() >= deadline || connection != MC.getConnection())) flush();
   }

   void packet(PacketSendEvent event, boolean towering) {
      if (deadline == 0 || event.isCancelled() || MC.player == null || BotWorldContexts.isBackgroundContext()) return;
      tick();
      if (deadline == 0) return;
      Packet<?> packet = event.getPacket();
      if (queued == pending.length || towering && flushOn.isSelected("Towering")
         || packet instanceof ServerboundUseItemOnPacket && flushOn.isSelected("Place")
         || flushOn.isSelected(MC.player.onGround() ? "OnGround" : "InAir")
         || flushOn.isSelected(MC.player.isShiftKeyDown() ? "Sneaking" : "NotSneaking")) {
         flush();
      } else if (packet instanceof ServerboundMovePlayerPacket) {
         pending[queued++] = packet;
         event.setCancelled(true);
      }
   }

   private void flush() {
      deadline = 0;
      boolean send = connection != null && MC.getConnection() == connection;
      for (int i = 0; i < queued; i++) {
         if (send) SilentPacketSender.sendSilently(pending[i]);
         pending[i] = null;
      }
      queued = 0;
      connection = null;
   }

   void reset(boolean sameWorld) {
      if (!sameWorld) connection = null;
      flush();
      java.util.Arrays.fill(positions, null);
   }

   void draw(WorldRenderEvent event) {
      if (!render.getValue() || BotWorldContexts.isBackgroundContext()) return;
      long now = System.currentTimeMillis();
      float enter = in.getValue(), exit = out.getValue();
      for (int i = 0; i < positions.length; i++) {
         BlockPos pos = positions[i];
         if (pos == null) continue;
         long age = now - times[i];
         if (age >= enter + exit) {
            positions[i] = null;
            continue;
         }
         float alpha = age < enter ? age / enter : 1 - (age - enter) / exit;
         double initial = age < enter ? start.getValue() : end.getValue();
         double r = (initial + (1 - initial) * alpha) * .5;
         double x = pos.getX() + .5, y = pos.getY() + .5, z = pos.getZ() + .5;
         WorldGeometryRenderer.drawBox(event.getPoseStack(), event.getBuffers().getBuffer(XrayRenderTypes.QUADS), event.getCameraPosition(),
            x-r, y-r, z-r, x+r, y+r, z+r, fade(color.getValue(), alpha), true);
         WorldGeometryRenderer.drawBox(event.getPoseStack(), event.getBuffers().getBuffer(XrayRenderTypes.LINES), event.getCameraPosition(),
            x-r, y-r, z-r, x+r, y+r, z+r, fade(outline.getValue(), alpha), false);
      }
   }

   private static int fade(int value, float opacity) {
      return (value & 0xffffff) | ((int)((value >>> 24) * opacity) << 24);
   }
}
