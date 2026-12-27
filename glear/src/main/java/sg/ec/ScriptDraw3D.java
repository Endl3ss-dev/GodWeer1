package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import dimasik.script.spi.Draw3D;
import net.minecraft.world.phys.Vec3;
public final class ScriptDraw3D implements Draw3D {
   private final WorldRenderEvent event;

   public void line(double startX, double startY, double startZ, double endX, double endY, double endZ, int color) {
      Vec3 camera = this.event.getCameraPosition();
      WorldGeometryRenderer.drawLine(
         this.event.getPoseStack().last(),
         this.event.getBuffers().getBuffer(XrayRenderTypes.LINES),
         (float)(startX - camera.x),
         (float)(startY - camera.y),
         (float)(startZ - camera.z),
         (float)(endX - camera.x),
         (float)(endY - camera.y),
         (float)(endZ - camera.z),
         color
      );
   }

   public void box(double minX, double minY, double minZ, double maxX, double maxY, double maxZ, int color, boolean filled) {
      WorldGeometryRenderer.drawBox(
         this.event.getPoseStack(),
         this.event.getBuffers().getBuffer(filled ? XrayRenderTypes.QUADS : XrayRenderTypes.LINES),
         this.event.getCameraPosition(),
         minX,
         minY,
         minZ,
         maxX,
         maxY,
         maxZ,
         color,
         filled
      );
   }

   ScriptDraw3D(WorldRenderEvent event) {
      this.event = event;
   }
}
