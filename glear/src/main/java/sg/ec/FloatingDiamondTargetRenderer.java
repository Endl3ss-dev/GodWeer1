package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public final class FloatingDiamondTargetRenderer implements MinecraftAccess {
   private static final double ЕщС = 1000.0;
   private static final double Ещд = 0.87;
   private static final double ЕщИ = 2.4;
   private static final double Ещ9 = 0.07;
   private static final double Ещк = 0.32;
   private static final double Ещ3 = 0.32;
   private static final double Ещ衣 = Math.PI;
   private static final double ЕщХ = 0.9;
   private static final double Ещ1 = Math.PI;
   private static final double Ещн = 2.0;
   private static final double Ещ_ = 0.17;
   private static final double Ещ0 = 0.17;
   private static final int Ещу = -1354306721;
   private static final int ЕщI = -1356289476;
   private static final int Ещы = -341114956;

   public static void render(WorldRenderEvent event, LivingEntity target) {
      if (target != null && MC.level != null && target.level() == MC.level) {
         double var2 = (double)System.currentTimeMillis() / 1000.0;
         Vec3 sx = target.getPosition(event.getPartialTick()).subtract(event.getCameraPosition());
         double sxx = sx.y + (double)target.getBbHeight() + 0.87 + Math.sin(var2 * 2.4) * 0.07;
         Vec3 sxxx = new Vec3(sx.x, sxx + 0.32, sx.z);
         Vec3 sxxxx = new Vec3(sx.x, sxx - 0.32, sx.z);
         Vec3[] sxxxxx = new Vec3[4];

         for (int sxxxxxx = 0; sxxxxxx < sxxxxx.length; sxxxxxx++) {
            double sxxxxxxx = var2 * Math.PI * 0.9 + (double)sxxxxxx * Math.PI / 2.0;
            sxxxxx[sxxxxxx] = new Vec3(sx.x + Math.cos(sxxxxxxx) * 0.17, sxx, sx.z + Math.sin(sxxxxxxx) * 0.17);
         }

         Pose sxxxxxx = event.getPoseStack().last();
         VertexConsumer sxxxxxxx = event.getBuffers().getBuffer(XrayRenderTypes.QUADS);

         for (int sxxxxxxxx = 0; sxxxxxxxx < sxxxxx.length; sxxxxxxxx++) {
            Vec3 sxxxxxxxxx = sxxxxx[sxxxxxxxx];
            Vec3 sxxxxxxxxxx = sxxxxx[(sxxxxxxxx + 1) % sxxxxx.length];
            drawTriangle(sxxxxxx, sxxxxxxx, sxxx, sxxxxxxxxx, sxxxxxxxxxx, -1354306721);
            drawTriangle(sxxxxxx, sxxxxxxx, sxxxx, sxxxxxxxxxx, sxxxxxxxxx, -1356289476);
         }

         VertexConsumer sxxxxxxxx = event.getBuffers().getBuffer(XrayRenderTypes.LINES);

         for (int sxxxxxxxxx = 0; sxxxxxxxxx < sxxxxx.length; sxxxxxxxxx++) {
            drawEdge(sxxxxxx, sxxxxxxxx, sxxx, sxxxxx[sxxxxxxxxx]);
            drawEdge(sxxxxxx, sxxxxxxxx, sxxxx, sxxxxx[sxxxxxxxxx]);
            drawEdge(sxxxxxx, sxxxxxxxx, sxxxxx[sxxxxxxxxx], sxxxxx[(sxxxxxxxxx + 1) % sxxxxx.length]);
         }
      }
   }

   private FloatingDiamondTargetRenderer() {
   }

   private static void drawEdge(Pose pose, VertexConsumer vertices, Vec3 from, Vec3 to) {
      WorldGeometryRenderer.drawLine(pose, vertices, (float)from.x, (float)from.y, (float)from.z, (float)to.x, (float)to.y, (float)to.z, -341114956);
   }

   private static void drawTriangle(Pose pose, VertexConsumer vertices, Vec3 first, Vec3 second, Vec3 third, int color) {
      vertices.addVertex(pose, (float)first.x, (float)first.y, (float)first.z).setColor(color);
      vertices.addVertex(pose, (float)second.x, (float)second.y, (float)second.z).setColor(color);
      vertices.addVertex(pose, (float)third.x, (float)third.y, (float)third.z).setColor(color);
      vertices.addVertex(pose, (float)third.x, (float)third.y, (float)third.z).setColor(color);
   }
}
