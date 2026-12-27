package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class EntityPositionHistory implements MinecraftAccess {
   private static final int зК = 8;
   public final Entity л;
   public final List<EntityPositionHistory.HistoryPoint> ЗИ = new ArrayList<>();
   private Vec3 Е7;
   private int з弟 = 5;
   private static final double хцХ = 0.001;
   private static final double хц1 = 0.001;
   private static final double хцн = 0.001;
   private static final double хц_ = 20.0;
   private static final double хц0 = 0.5;
   private static final double хцу = 0.5;
   private static final double хцI = 1.8;
   private static final double хцы = 0.0016;
   private static final float хцш = 3.0F;
   private static final float хцц = -1.0F;
   private static final double 必ЕЕ = 3.1;

   public void method_33_434(int var1) {
      if (!this.Жл()) {
         this.ЗИ.clear();
      } else {
         this.з弟 = Math.clamp((long)var1, 1, 20);
         this.ЗИ.forEach(EntityPositionHistory.HistoryPoint::З衣);
         Vec3 var2 = this.л.position();
         Vec3 sx = var2.subtract(this.Е7);
         if (Math.abs(sx.x) > 0.001 || Math.abs(sx.y) > 0.001 || Math.abs(sx.z) > 0.001) {
            EntityPositionHistory.HistoryPoint sxx = new EntityPositionHistory.HistoryPoint(var2);
            sxx.аф = (int)this.л.getYRot();
            this.ЗИ.add(sxx);
         }

         this.Е7 = var2;

         while (this.ЗИ.size() > this.з弟) {
            this.ЗИ.removeFirst();
         }

         this.ЗИ.removeIf(var1x -> var1x.аП > this.з弟 * 2);
      }
   }

   public boolean method_44e__boolean(EntityPositionHistory.HistoryPoint var1) {
      if (var1 != null && this.Жл() && MC.player != null && MC.gameMode != null) {
         Vec3 var2 = this.л.position();
         AABB var3 = this.л.getBoundingBox();

         boolean var4;
         try {
            this.л.setPos(var1.ж);
            MC.gameMode.attack(MC.player, this.л);
            var4 = true;
         } finally {
            this.л.setPos(var2);
            this.л.setBoundingBox(var3);
         }

         return var4;
      } else {
         return false;
      }
   }

   private boolean Жл() {
      return this.л != null
         && this.л != MC.player
         && this.л.isAlive()
         && !this.л.isRemoved()
         && MC.level != null
         && MC.level.getEntity(this.л.getId()) == this.л;
   }

   private AABB method_44e__AABB_1tphc4s(EntityPositionHistory.HistoryPoint var1) {
      return this.л.getBoundingBox().move(var1.ж.subtract(this.л.position()));
   }

   public void мх() {
      this.method_33_434(DimasikClient.getInstance().getManagers().getModules().getBacktrack().Де());
   }

   public void В(WorldRenderEvent var1, float var2) {
      if (this.Жл() && !this.ЗИ.isEmpty()) {
         int var3 = ThemeEditor.Я(ThemeColorRole.MAIN);
         int var4 = ThemeEditor.Я(ThemeColorRole.MAIN_TWO);
         VertexConsumer var5 = var1.getBuffers().getBuffer(XrayRenderTypes.QUADS);
         double var6 = (double)((float)MC.level.getGameTime() + var1.getPartialTick()) / 20.0;
         float var8 = (float)(0.5 - 0.5 * Math.cos(var6 * 1.8));
         int var9 = Math.min(8, this.ЗИ.size());
         Vec3 var10 = null;

         for (int var11 = 0; var11 < var9; var11++) {
            int var12 = var9 == 1 ? 0 : var11 * (this.ЗИ.size() - 1) / (var9 - 1);
            EntityPositionHistory.HistoryPoint var13 = this.ЗИ.get(var12);
            boolean var14 = var12 == this.ЗИ.size() - 1;
            if (var14 || var10 == null || !(var10.distanceToSqr(var13.ж) < 0.0016)) {
               float var15 = 1.0F - Math.clamp(((float)var13.аП + var1.getPartialTick()) / ((float)this.з弟 * 2.0F), 0.0F, 1.0F);
               float var16 = var15 * var15 * (3.0F - 2.0F * var15);
               float var17 = ((float)var12 + 1.0F) / (float)this.ЗИ.size();
               float var18 = Math.clamp(var2, 0.0F, 1.0F) * var16 * var17 * var17;
               GradientBoxRenderer.render(
                  var1.getPoseStack(), var5, var1.getCameraPosition(), this.method_44e__AABB_1tphc4s(var13), var3, var4, var18, var14 ? var8 : -1.0F
               );
               var10 = var13.ж;
            }
         }
      }
   }

   public EntityPositionHistory(Entity var1) {
      this.л = var1;
      this.Е7 = new Vec3(var1.xo, var1.yo, var1.zo);
   }

   public void м0() {
      BacktrackModule var1 = DimasikClient.getInstance().getManagers().getModules().getBacktrack();
      if (var1.isEnabled() && this.Жл() && MC.player != null && !this.ЗИ.isEmpty()) {
         EntityPositionHistory.HistoryPoint var2 = this.ЗИ.getFirst();
         Vec3 var3 = MC.player.getEyePosition();
         Vec3 var4 = var3.add(MC.player.getLookAngle().scale(3.1));
         AABB var5 = this.method_44e__AABB_1tphc4s(var2);
         if (var5.contains(var3) || var5.clip(var3, var4).isPresent()) {
            this.method_44e__boolean(var2);
         }
      }
   }

   public static class HistoryPoint {
      public final Vec3 ж;
      public int аП;
      public int аф;

      public void З衣() {
         this.аП++;
      }

      public HistoryPoint(Vec3 var1) {
         this.ж = var1;
      }
   }
}
