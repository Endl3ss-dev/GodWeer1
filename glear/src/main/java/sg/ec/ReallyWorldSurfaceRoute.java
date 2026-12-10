package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Pose;

public final class ReallyWorldSurfaceRoute {
   private static final int а6 = 100;
   private static final String съl = new String("TP RW: сейчас маршрут недоступен");
   private final Minecraft с;
   private final TeleportSurfaceProbe field_417__gDxYuZV9yzDJJW86_9ayuku;
   private final TeleportConfirmationTracker field_417__p7tU8BuhRGM0OpKY_1uzw4si;
   private ReallyWorldSurfaceRoute.RouteState field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j;
   private ReallyWorldSurfaceRoute.RoutePhase Н;
   private static final String съо = new String("мир или состояние игрока изменились");
   private static final String съЪ = new String("TP RW: маршрут остановлен");
   private static final String съй = new String("TP RW: активного маршрута нет");
   private static final String съЯ = new String("над следующей колонкой нет твёрдой поверхности");
   private static final String съЦ = new String("следующий участок не загрузился или на нём нет поверхности");
   private static final String съ4 = new String("целевой чанк не загрузился");
   private static final String съя = new String("над целевой колонкой нет твёрдой поверхности");
   private static final String съ5 = new String("TP RW: сухого выхода нет, выхожу под водой");
   private static final Runnable ф = () -> {
   };

   private void method_38_426() {
      if (this.field_417__gDxYuZV9yzDJJW86_9ayuku
         .я(
            this.с.player.getX(),
            this.с.player.getZ(),
            this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.жЧ(),
            this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.жЮ()
         )) {
         this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.р(ReallyWorldSurfaceRoute.RoutePhase.WAIT_TARGET_CHUNK);
      } else {
         TeleportSurfaceProbe.SurfaceColumn var1 = this.field_417__gDxYuZV9yzDJJW86_9ayuku
            .я(
               this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.method_30__ClientLevel_1pssm9g(),
               this.с.player,
               this.с.player.getX(),
               this.с.player.getZ(),
               this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.жЧ(),
               this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.жЮ()
            );
         if (var1 == null) {
            if (this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.ж6() >= 100) {
               this.Эц(съЦ);
            }
         } else {
            this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.зе();
            this.т(var1.x(), (double)var1.surface().y(), var1.z(), ф);
         }
      }
   }

   public void method_38_425() {
      if (this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j != null) {
         if (!this.ых()) {
            this.Эц(съо);
         } else if (!this.field_417__p7tU8BuhRGM0OpKY_1uzw4si.method_31()) {
            switch (this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.method_440__pwtTPQecPr5M3nP3_dNtcWGXO03RcU5KN_1pzqsxz()) {
               case ALIGN_SURFACE:
                  this.method_38_419();
                  break;
               case MOVE_HORIZONTAL:
                  this.method_38_426();
                  break;
               case WAIT_TARGET_CHUNK:
                  this.method_38_443();
                  break;
               case ASCEND:
                  this.method_38_5f1f();
                  break;
               case FINAL_CONFIRM:
                  this.method_38_897f();
            }
         }
      }
   }

   private boolean ыя() {
      // FreeCam удалён из клиента: маршрут больше не считается «осмотром со свободной камеры».
      return false;
   }

   public void method_38_41b() {
      this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j = null;
      this.Н = null;
      this.field_417__p7tU8BuhRGM0OpKY_1uzw4si.йl();
   }

   private void Эц(String var1) {
      this.method_38_41b();
      ChatMessages.show("TP RW остановлен: " + var1);
   }

   private void method_38_5f1f() {
      this.т(
         this.field_417__gDxYuZV9yzDJJW86_9ayuku.method_5f(this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.жЧ()),
         (double)this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.жГ(),
         this.field_417__gDxYuZV9yzDJJW86_9ayuku.method_5f(this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.жЮ()),
         () -> this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.р(ReallyWorldSurfaceRoute.RoutePhase.FINAL_CONFIRM)
      );
   }

   private boolean ых() {
      return this.с.player != null
         && this.с.level != null
         && this.с.level == this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.method_30__ClientLevel_1pssm9g()
         && this.с.getConnection() != null
         && this.с.player.isAlive()
         && !this.с.player.isPassenger()
         && this.с.player.getPose() == Pose.STANDING
         && !this.ыя();
   }

   private void method_38_897f() {
      if (this.field_417__p7tU8BuhRGM0OpKY_1uzw4si.method_39__boolean()) {
         if (!this.field_417__p7tU8BuhRGM0OpKY_1uzw4si.method_419__boolean()) {
            this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.р(ReallyWorldSurfaceRoute.RoutePhase.ASCEND);
         } else {
            int var1 = this.с.player.getBlockX();
            int var2 = this.с.player.getBlockY();
            int var3 = this.с.player.getBlockZ();
            this.method_38_41b();
            ChatMessages.show("TP RW: готово, X=" + var1 + " Y=" + var2 + " Z=" + var3);
         }
      }
   }

   private void т(double var1, double var3, double var5, Runnable var7) {
      ReallyWorldSurfaceRoute.RouteState var8 = this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j;
      ReallyWorldSurfaceRoute.RoutePhase var9 = var8.method_440__pwtTPQecPr5M3nP3_dNtcWGXO03RcU5KN_1pzqsxz();
      boolean var10 = this.field_417__p7tU8BuhRGM0OpKY_1uzw4si.method_32(var1, var3, var5, () -> {
         if (this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j == var8) {
            var7.run();
         }
      });
      if (var10) {
         this.Н = var9;
      }
   }

   private void method_38_443() {
      if (!this.field_417__gDxYuZV9yzDJJW86_9ayuku
         .method_44f__boolean(
            this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.method_30__ClientLevel_1pssm9g(),
            this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.жЧ(),
            this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.жЮ()
         )) {
         if (this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.ж6() >= 100) {
            this.Эц(съ4);
         }
      } else {
         this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.зе();
         TeleportSurfaceProbe.SurfaceSample var1 = this.field_417__gDxYuZV9yzDJJW86_9ayuku
            .method_44f__gDxYuZV9yzDJJW86_VJK9MpHRtRumwiwv_1kopah8(
               this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.method_30__ClientLevel_1pssm9g(),
               this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.жЧ(),
               this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.жЮ()
            );
         if (var1 == null) {
            this.Эц(съя);
         } else {
            this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.Ы(var1.y());
            if (var1.underwater()) {
               ChatMessages.show(съ5);
            }

            this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.р(ReallyWorldSurfaceRoute.RoutePhase.ASCEND);
         }
      }
   }

   public ReallyWorldSurfaceRoute(Minecraft var1) {
      this.с = var1;
      this.field_417__gDxYuZV9yzDJJW86_9ayuku = new TeleportSurfaceProbe();
      this.field_417__p7tU8BuhRGM0OpKY_1uzw4si = new TeleportConfirmationTracker(var1);
   }

   public void method_38_414() {
      boolean var1 = this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j != null || this.field_417__p7tU8BuhRGM0OpKY_1uzw4si.method_31();
      this.method_38_41b();
      ChatMessages.show(var1 ? съЪ : съй);
   }

   private void method_38_419() {
      TeleportSurfaceProbe.SurfaceSample var1 = this.field_417__gDxYuZV9yzDJJW86_9ayuku
         .method_44f__gDxYuZV9yzDJJW86_VJK9MpHRtRumwiwv_1kopah8(
            this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.method_30__ClientLevel_1pssm9g(),
            (int)Math.floor(this.с.player.getX()),
            (int)Math.floor(this.с.player.getZ())
         );
      if (var1 == null) {
         this.Эц(съЯ);
      } else {
         this.т(
            this.с.player.getX(),
            (double)var1.y(),
            this.с.player.getZ(),
            () -> this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.р(ReallyWorldSurfaceRoute.RoutePhase.MOVE_HORIZONTAL)
         );
      }
   }

   public void з(int var1, int var2) {
      if (!this.ыг()) {
         ChatMessages.show(съl);
      } else {
         this.method_38_41b();
         this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j = new ReallyWorldSurfaceRoute.RouteState(this.с.level, var1, var2);
         ChatMessages.show("TP RW: маршрут к X=" + var1 + " Z=" + var2);
      }
   }

   private boolean ыг() {
      return this.с.player != null
         && this.с.level != null
         && this.с.getConnection() != null
         && this.с.player.isAlive()
         && !this.с.player.isPassenger()
         && this.с.player.getPose() == Pose.STANDING
         && !this.ыя();
   }

   public void method_38_35() {
      if (this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j != null) {
         this.field_417__p7tU8BuhRGM0OpKY_1uzw4si.йэ();
         if (this.Н != null) {
            this.field_417__pwtTPQecPr5M3nP3_WTScurPcwD4tLkJT_s43v0j.р(this.Н);
         }
      }
   }

   private static enum RoutePhase {
      ALIGN_SURFACE,
      MOVE_HORIZONTAL,
      WAIT_TARGET_CHUNK,
      ASCEND,
      FINAL_CONFIRM;
   }

   private static final class RouteState {
      private final ClientLevel Ш;
      private final int аъ;
      private final int аЛ;
      private ReallyWorldSurfaceRoute.RoutePhase З = ReallyWorldSurfaceRoute.RoutePhase.ALIGN_SURFACE;
      private int аO;
      private int аТ;

      private RouteState(ClientLevel var1, int var2, int var3) {
         this.Ш = var1;
         this.аъ = var2;
         this.аЛ = var3;
      }

      private void р(ReallyWorldSurfaceRoute.RoutePhase var1) {
         this.З = var1;
      }

      private int ж6() {
         return ++this.аТ;
      }

      private int жГ() {
         return this.аO;
      }

      private int жЮ() {
         return this.аЛ;
      }

      private void Ы(int var1) {
         this.аO = var1;
      }

      private void зе() {
         this.аТ = 0;
      }

      private int жЧ() {
         return this.аъ;
      }

      private ClientLevel method_30__ClientLevel_1pssm9g() {
         return this.Ш;
      }

      private ReallyWorldSurfaceRoute.RoutePhase method_440__pwtTPQecPr5M3nP3_dNtcWGXO03RcU5KN_1pzqsxz() {
         return this.З;
      }
   }
}
