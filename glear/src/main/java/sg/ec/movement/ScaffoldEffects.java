// Adapted from LiquidBounce Scaffold, Copyright (c) 2015-2026 CCBlueX, GPL-3.0-or-later.
package sg.ec.movement;

import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundChatPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandSignedPacket;
import net.minecraft.network.protocol.game.ServerboundChatAckPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundConfigurationAcknowledgedPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import sg.ec.*;

final class ScaffoldEffects implements MinecraftAccess {
   private final BooleanSetting render = new BooleanSetting("Render", true);
   private final ColorSetting color = new ColorSetting("Color", 0x5a00ff00).visibleWhen(render::getValue);
   private final ColorSetting outline = new ColorSetting("OutlineColor", 0xff00ff00).visibleWhen(render::getValue);
   private final SliderSetting start = new SliderSetting("StartSize", 1, 0, 2).withStep(.01f).visibleWhen(render::getValue);
   private final SliderSetting end = new SliderSetting("EndSize", .8f, 0, 2).withStep(.01f).visibleWhen(render::getValue);
   private final SliderSetting in = new SliderSetting("InTime", 500, 0, 5000).withStep(1).visibleWhen(render::getValue);
   private final SliderSetting out = new SliderSetting("OutTime", 500, 0, 5000).withStep(1).visibleWhen(render::getValue);
   private final ModeSetting startCurve = curve("StartCurve"), endCurve = curve("EndCurve");
   private final ModeSetting fadeIn = curve("FadeInCurve"), fadeOut = curve("FadeOutCurve");
   private final BooleanSetting clump = new BooleanSetting("Clump", true).visibleWhen(render::getValue);

   private ModeSetting curve(String name) {
      return ScaffoldModule.choice(name, "Linear", "QuadIn", "QuadOut", "QuadInOut", "ExponentialIn", "ExponentialOut", "None")
         .visibleWhen(render::getValue);
   }

   private static float ease(ModeSetting curve, float progress) {
      float x = Math.max(0, Math.min(1, progress));
      return switch (curve.getSelectedOption().getName()) {
         case "QuadIn" -> x*x;
         case "QuadOut" -> 1-(1-x)*(1-x);
         case "QuadInOut" -> 2*(1-x)*x*x+x*x;
         case "ExponentialIn" -> x == 0 ? 0 : (float)Math.pow(2, 10*x-10);
         case "ExponentialOut" -> x == 1 ? 1 : 1-(float)Math.pow(2, -10*x);
         case "None" -> 1;
         default -> x;
      };
   }

   private final BooleanSetting blink = new BooleanSetting("Blink", false);
   private final SliderSetting time = new SliderSetting("Time Min", 50, 0, 3000).withStep(1).visibleWhen(blink::getValue);
   private final SliderSetting timeMax = new SliderSetting("Time Max", 250, 0, 3000).withStep(1).minimumFrom(time).visibleWhen(blink::getValue);
   private final MultiToggleSetting flushOn = new MultiToggleSetting("FlushOn", new SettingOption("Place"), new SettingOption("Towering"),
      new SettingOption("Sneaking"), new SettingOption("NotSneaking"), new SettingOption("OnGround"), new SettingOption("InAir")).visibleWhen(blink::getValue);
   private final BlockPos[] positions = new BlockPos[256];
   private final long[] times = new long[positions.length];
   private final int[] hiddenFaces = new int[positions.length];
   private boolean dirty = true;
   private int cursor;
   private final Packet<?>[] pending = new Packet<?>[128];
   private int queued;
   private Object connection;
   private long deadline;

   void registerBlink(ScaffoldModule module) {
      module.addSettings(blink, new MinMaxSetting("Time", time, timeMax), flushOn);
   }

   void register(ScaffoldModule module) {
      module.addSettings(render, clump, start, startCurve, end, endCurve, fadeIn, fadeOut, in, out, color, outline);
   }

   void placed(BlockPos pos) {
      if (blink.getValue() && deadline == 0) {
         connection = MC.getConnection();
         deadline = System.nanoTime() + ScaffoldBridge.sample(time, timeMax) * 1000000L;
      }
      if (render.getValue()) {
         for (int i=0; i<positions.length; i++) {
            if (pos.equals(positions[i])) {
               times[i] = System.currentTimeMillis();
               return;
            }
         }
         dirty = true;
         positions[cursor] = pos;
         times[cursor] = System.currentTimeMillis();
         cursor = (cursor + 1) % positions.length;
      }

   }

   void tick() {
      if (deadline != 0 && (!blink.getValue() || System.nanoTime() >= deadline || connection != MC.getConnection())) flush();
   }

   void packet(PacketSendEvent event, Packet<?> packet, boolean towering) {
      if (deadline == 0 || event.isCancelled() || MC.player == null || BotWorldContexts.isBackgroundContext()) return;
      tick();
      if (deadline == 0) return;

      if (packet instanceof ServerboundAcceptTeleportationPacket || packet instanceof ServerboundConfigurationAcknowledgedPacket) {
         flush();
         return;
      }
      if (queued == pending.length || towering && flushOn.isSelected("Towering")
         || packet instanceof ServerboundUseItemOnPacket && flushOn.isSelected("Place")
         || flushOn.isSelected(MC.player.onGround() ? "OnGround" : "InAir")
         || flushOn.isSelected(MC.player.isShiftKeyDown() ? "Sneaking" : "NotSneaking")) {
         flush();
      } else if (packet.getClass().getPackageName().equals("net.minecraft.network.protocol.game")
         && !(packet instanceof ServerboundChatPacket || packet instanceof ServerboundChatCommandPacket
            || packet instanceof ServerboundChatCommandSignedPacket || packet instanceof ServerboundChatAckPacket)) {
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
      dirty = true;
      java.util.Arrays.fill(positions, null);
   }

   void draw(WorldRenderEvent event) {
      if (!render.getValue() || BotWorldContexts.isBackgroundContext()) return;
      long now = System.currentTimeMillis();
      float enter = in.getValue(), exit = out.getValue();
      for (int i=0; i<positions.length; i++) {
         if (positions[i] != null && now-times[i] >= enter+exit) {
            positions[i] = null;
            dirty = true;
         }
      }
      if (dirty && clump.getValue()) updateNeighbors();
      for (int i = 0; i < positions.length; i++) {
         BlockPos pos = positions[i];
         if (pos == null) continue;
         long age = now - times[i];
         boolean entering = age < enter;
         float progress = entering ? age / enter : (age-enter) / exit;
         float alpha = entering ? ease(fadeIn, progress) : 1-ease(fadeOut, progress);
         float size = entering ? start.getValue() + (1-start.getValue())*ease(startCurve, progress)
            : 1+(end.getValue()-1)*ease(endCurve, progress);
         double r = size * .5;
         double x = pos.getX() + .5, y = pos.getY() + .5, z = pos.getZ() + .5;
         if (clump.getValue() && hiddenFaces[i] != 0) {
            drawClump(event, x, y, z, r, hiddenFaces[i], fade(color.getValue(), alpha), fade(outline.getValue(), alpha));
            continue;
         }
         WorldGeometryRenderer.drawBox(event.getPoseStack(), event.getBuffers().getBuffer(XrayRenderTypes.QUADS), event.getCameraPosition(),
            x-r, y-r, z-r, x+r, y+r, z+r, fade(color.getValue(), alpha), true);
         WorldGeometryRenderer.drawBox(event.getPoseStack(), event.getBuffers().getBuffer(XrayRenderTypes.LINES), event.getCameraPosition(),
            x-r, y-r, z-r, x+r, y+r, z+r, fade(outline.getValue(), alpha), false);
      }
   }

   // Each pair of bits represents the negative and positive faces of an axis.
   private void updateNeighbors() {
      java.util.Arrays.fill(hiddenFaces, 0);
      for (int i=0; i<positions.length; i++) {
         BlockPos a = positions[i];
         if (a == null) continue;
         for (int j=i+1; j<positions.length; j++) {
            BlockPos b = positions[j];
            if (b == null) continue;
            int x=b.getX()-a.getX(), y=b.getY()-a.getY(), z=b.getZ()-a.getZ();
            if (Math.abs(x)+Math.abs(y)+Math.abs(z) != 1) continue;
            int face = x != 0 ? 0 : y != 0 ? 2 : 4;
            if (x+y+z > 0) face++;
            hiddenFaces[i] |= 1 << face;
            hiddenFaces[j] |= 1 << (face^1);
         }
      }
      dirty = false;
   }

   private static final int[][] QUADS = {{0,4,6,2},{1,3,7,5},{0,1,5,4},{2,6,7,3},{0,2,3,1},{4,5,7,6}};
   private final float[] vx = new float[8], vy = new float[8], vz = new float[8];

   private void drawClump(WorldRenderEvent event, double x, double y, double z, double r, int mask, int fill, int stroke) {
      var camera = event.getCameraPosition();
      var pose = event.getPoseStack().last();
      for (int v=0; v<8; v++) {
         vx[v]=(float)(x-camera.x+((v&1)==0 ? -r:r));
         vy[v]=(float)(y-camera.y+((v&2)==0 ? -r:r));
         vz[v]=(float)(z-camera.z+((v&4)==0 ? -r:r));
      }
      var quads = event.getBuffers().getBuffer(XrayRenderTypes.QUADS);
      for (int f=0; f<6; f++) {
         if ((mask & (1<<f)) != 0) continue;
         for (int v : QUADS[f]) quads.addVertex(pose, vx[v], vy[v], vz[v]).setColor(fill);
      }
      var lines = event.getBuffers().getBuffer(XrayRenderTypes.LINES);
      for (int axis=0; axis<3; axis++) for (int v=0; v<8; v++) {
         if ((v & (1<<axis)) != 0) continue;
         int a=(axis+1)%3, b=(axis+2)%3;
         int faces=(1<<(2*a+((v>>a)&1))) | (1<<(2*b+((v>>b)&1)));
         if ((mask & faces) != 0) continue;
         int w=v | (1<<axis);
         WorldGeometryRenderer.drawLineWithNormal(pose, lines, vx[v], vy[v], vz[v], vx[w], vy[w], vz[w], stroke);
      }
   }

   private static int fade(int value, float opacity) {
      return (value & 0xffffff) | ((int)((value >>> 24) * opacity) << 24);
   }
}
