package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.SectionPos;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundClientTickEndPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.Vec3;

public final class ReallyWorldRouteController {
   private static final ReallyWorldRouteController field_417__tavcCdpXsDG21BjI_1m0enz9 = new ReallyWorldRouteController();
   private static final double ЩШ = 2.5;
   private static final double ЩР = Double.valueOf(0.0);
   private static final int фе = Integer.valueOf(0);
   private static final double Щз = Double.valueOf(0.0);
   private static final int фМ = Integer.valueOf(0);
   private static final int фч = Integer.valueOf(0);
   private double Щр = 2.5;
   private int фп = 1;
   private int фЫ;
   private int ф诶 = 2;
   private int фБ = 40;
   private int ф西 = 100;
   private ReallyWorldRouteController.RoutePhase field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz = ReallyWorldRouteController.RoutePhase.IDLE;
   private ReallyWorldRouteController.Result field_417__tavcCdpXsDG21BjI_QMKTbT4cVnNkmOQt_1aentmn = ReallyWorldRouteController.Result.NONE;
   private String Пу = "";
   private Vec3 衣;
   private Vec3 Х;
   private double ЩГ;
   private double Щт;
   private int фК;
   private int ф弟;
   private int фО;
   private long Щи = Long.MIN_VALUE;
   private boolean сЙ;
   private boolean сФ;
   private boolean сЮ;
   private static final double хЫВ = 2.5;
   private static final long хЫЬ = Long.MIN_VALUE;
   private static final double хЫУ = 0.1;
   private static final String хЫб = new String("нет игрока или мира");
   private static final String хЫС = new String("нужен /fly");
   private static final double хЫд = 0.05;
   private static final double хЫИ = 190.0;
   private static final double хЫ9 = 190.0;
   private static final String хЫк = new String("слишком высоко, клип под бедрок работает до Y=%.0f");
   private static final double хЫ3 = 190.0;
   private static final double хЫ衣 = 190.0;
   private static final String хЫХ = new String("нет игрока или мира");
   private static final double хЫ1 = 0.001;
   private static final String хЫн = new String("чанк не загрузился");
   private static final String хЫ_ = new String("место посадки занято");
   private static final String хЫ0 = new String("над целью нет свободного места");
   private static final double хЫу = 190.0;
   private static final String хЫI = new String("нужен /fly");
   private static final double хЫы = 9.5;

   public void п(int var1, int var2, int var3, int var4) {
      this.фп = Math.max(1, var1);
      this.ф诶 = Math.max(0, var2);
      this.фБ = Math.max(1, var3);
      this.ф西 = Math.max(1, var4);
   }

   private void г(LocalPlayer var1) {
      if (!var1.getAbilities().mayfly) {
         this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz = ReallyWorldRouteController.RoutePhase.IDLE;
         this.field_417__tavcCdpXsDG21BjI_QMKTbT4cVnNkmOQt_1aentmn = ReallyWorldRouteController.Result.FAILED;
         this.Пу = хЫI;
      } else {
         O(var1);
         this.衣 = var1.position();
         this.фК = г(this.衣.y - this.ЩГ) + this.ф诶;
         this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz = ReallyWorldRouteController.RoutePhase.DESCEND;
      }
   }

   public void г(double var1, double var3) {
      if (this.method_37_440()) {
         this.Х = new Vec3(var1, this.Щт, var3);
         this.фО = 0;
         if (this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz == ReallyWorldRouteController.RoutePhase.HOLD) {
            this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz = ReallyWorldRouteController.RoutePhase.TRAVEL;
         }
      }
   }

   public void ь(double var1) {
      this.Щр = Math.max(0.1, var1);
   }

   private ReallyWorldRouteController() {
   }

   private void Е(Vec3 var1, ReallyWorldRouteController.RoutePhase var2) {
      if (this.фК-- <= 0) {
         int var3 = г(Math.abs(var1.y - this.衣.y));

         for (int var4 = 1; var4 < var3; var4++) {
            Ч(this.衣);
         }

         Ч(var1);
         this.衣 = var1;
         this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz = var2;
      }
   }

   public boolean method_37_438() {
      return this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz != ReallyWorldRouteController.RoutePhase.IDLE;
   }

   private static int г(double var0) {
      return Math.max(1, (int)Math.ceil(var0 / 9.5));
   }

   public void ЖД() {
      if (this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz != ReallyWorldRouteController.RoutePhase.IDLE
         && this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz != ReallyWorldRouteController.RoutePhase.WAIT) {
         this.ф弟 = this.фБ;
         this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz = ReallyWorldRouteController.RoutePhase.WAIT;
      }
   }

   public void Ж弟() {
      this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz = ReallyWorldRouteController.RoutePhase.IDLE;
      this.field_417__tavcCdpXsDG21BjI_QMKTbT4cVnNkmOQt_1aentmn = ReallyWorldRouteController.Result.NONE;
      this.сФ = false;
      this.сЮ = false;
   }

   public boolean method_37_440() {
      return this.сФ && this.method_37_438();
   }

   private void ЖИ() {
      this.сЙ = true;
      this.сЮ = false;
      this.фО = 0;
      this.Х = new Vec3(this.衣.x, this.Щт, this.衣.z);
      this.фК = -1;
      this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz = ReallyWorldRouteController.RoutePhase.ASCEND;
   }

   public boolean O(Object var1) {
      return this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz != ReallyWorldRouteController.RoutePhase.IDLE
         && this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz != ReallyWorldRouteController.RoutePhase.WAIT
         && (var1 instanceof ServerboundMovePlayerPacket || var1 instanceof ServerboundClientTickEndPacket);
   }

   public boolean method_37_430() {
      return this.method_37_440() && this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz == ReallyWorldRouteController.RoutePhase.HOLD;
   }

   private static void O(LocalPlayer var0) {
      // Полёт включается только тогда, когда сервер уже разрешил его (mayfly). Иначе
      // клиентское abilities.flying расходится с серверным режимом и игрок «летает» там,
      // где сервер этого не разрешал.
      if (!var0.getAbilities().flying && var0.getAbilities().mayfly) {
         var0.getAbilities().flying = true;
         var0.onUpdateAbilities();
      }
   }

   public boolean г(LocalPlayer var1, ClientLevel var2, double var3, double var5, double var7) {
      Vec3 var9 = new Vec3(var3, var5, var7);
      if (!this.method_37_440() || var9.y - this.ЩГ > 190.0) {
         return false;
      } else if (!var2.noCollision(var1, var1.getDimensions(Pose.STANDING).makeBoundingBox(var9))) {
         return false;
      } else {
         this.Х = var9;
         this.сФ = false;
         this.сЮ = true;
         this.сЙ = false;
         this.фО = 0;
         if (this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz == ReallyWorldRouteController.RoutePhase.HOLD) {
            this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz = ReallyWorldRouteController.RoutePhase.TRAVEL;
         }

         return true;
      }
   }

   public boolean ъ(Object var1) {
      return var1 instanceof ClientboundPlayerPositionPacket;
   }

   public boolean Е(LocalPlayer var1, ClientLevel var2, double var3, double var5, double var7) {
      return this.Е(var1, var2, var3, var5, var7, false);
   }

   public double method_42b__double() {
      return this.Щт;
   }

   public void Жм() {
      if (this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz != ReallyWorldRouteController.RoutePhase.IDLE) {
         Minecraft var1 = Minecraft.getInstance();
         LocalPlayer var2 = var1.player;
         ClientLevel var3 = var1.level;
         if (var2 != null && var3 != null) {
            long var4 = var3.getGameTime();
            if (var4 != this.Щи) {
               this.Щи = var4;
               if (this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz == ReallyWorldRouteController.RoutePhase.WAIT) {
                  if (--this.ф弟 <= 0) {
                     this.г(var2);
                  }
               } else {
                  switch (this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz) {
                     case DESCEND:
                        this.Е(new Vec3(this.衣.x, this.ЩГ, this.衣.z), ReallyWorldRouteController.RoutePhase.TRAVEL);
                        break;
                     case TRAVEL:
                        this.Е(var3);
                        break;
                     case HOLD:
                        Ч(this.衣);
                        break;
                     case ASCEND:
                        this.method_415__void(var2, var3);
                  }

                  var2.setPos(this.衣);
                  var2.setDeltaMovement(Vec3.ZERO);
                  var2.fallDistance = 0.0;
               }
            }
         } else {
            this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz = ReallyWorldRouteController.RoutePhase.IDLE;
            this.field_417__tavcCdpXsDG21BjI_QMKTbT4cVnNkmOQt_1aentmn = ReallyWorldRouteController.Result.FAILED;
            this.Пу = хЫХ;
         }
      }
   }

   public ReallyWorldRouteController.Result method_415__tavcCdpXsDG21BjI_QMKTbT4cVnNkmOQt_1aentmn() {
      return this.field_417__tavcCdpXsDG21BjI_QMKTbT4cVnNkmOQt_1aentmn;
   }

   public boolean п(LocalPlayer var1, ClientLevel var2, double var3, double var5, double var7) {
      boolean var9 = this.Е(var1, var2, var3, var5, var7, false);
      if (var9) {
         this.сЮ = true;
      }

      return var9;
   }

   public boolean п(LocalPlayer var1, ClientLevel var2, double var3, double var5) {
      return this.Е(var1, var2, var3, Double.NaN, var5, false);
   }

   private void method_415__void(LocalPlayer var1, ClientLevel var2) {
      if (this.сЮ && !var2.noCollision(var1, var1.getDimensions(Pose.STANDING).makeBoundingBox(this.Х))) {
         this.сФ = true;
         this.сЮ = false;
         this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz = ReallyWorldRouteController.RoutePhase.HOLD;
         this.фК = -1;
         this.Пу = хЫ_;
      } else {
         if (this.фК < 0) {
            if (Double.isNaN(this.Х.y)) {
               this.Х = new Vec3(this.Х.x, (double)var2.getHeight(Types.MOTION_BLOCKING, (int)Math.floor(this.Х.x), (int)Math.floor(this.Х.z)), this.Х.z);
            }

            Double var3 = this.method_415__Double_tei01x(var1, var2);
            if (var3 == null) {
               this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz = ReallyWorldRouteController.RoutePhase.IDLE;
               this.field_417__tavcCdpXsDG21BjI_QMKTbT4cVnNkmOQt_1aentmn = ReallyWorldRouteController.Result.FAILED;
               this.Пу = хЫ0;
               return;
            }

            this.Х = new Vec3(this.Х.x, var3, this.Х.z);
            this.фК = г(var3 - this.ЩГ) + this.ф诶;
         }

         this.Е(this.Х, ReallyWorldRouteController.RoutePhase.IDLE);
         if (this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz == ReallyWorldRouteController.RoutePhase.IDLE) {
            this.field_417__tavcCdpXsDG21BjI_QMKTbT4cVnNkmOQt_1aentmn = this.сЙ
               ? ReallyWorldRouteController.Result.FAILED
               : ReallyWorldRouteController.Result.ARRIVED;
         }
      }
   }

   private Double method_415__Double_tei01x(LocalPlayer var1, ClientLevel var2) {
      if (this.сЮ) {
         return this.Х.y;
      } else {
         for (double var3 = this.Х.y; var3 <= this.ЩГ + 190.0; var3 = Math.floor(var3) + 1.0) {
            Vec3 var5 = new Vec3(this.Х.x, var3, this.Х.z);
            if (var2.noCollision(var1, var1.getDimensions(Pose.STANDING).makeBoundingBox(var5))) {
               return var3;
            }
         }

         return null;
      }
   }

   private boolean method_33_427(String var1) {
      this.Пу = var1;
      this.field_417__tavcCdpXsDG21BjI_QMKTbT4cVnNkmOQt_1aentmn = ReallyWorldRouteController.Result.FAILED;
      return false;
   }

   public boolean Е(LocalPlayer var1, ClientLevel var2, double var3, double var5) {
      return this.Е(var1, var2, var3, var1.getY(), var5, true);
   }

   private void Е(ClientLevel var1) {
      double var2 = this.Х.x - this.衣.x;
      double var4 = this.Х.z - this.衣.z;
      double var6 = Math.sqrt(var2 * var2 + var4 * var4);
      if (var6 < 0.001) {
         this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz = this.сФ
            ? ReallyWorldRouteController.RoutePhase.HOLD
            : ReallyWorldRouteController.RoutePhase.ASCEND;
         this.фК = -1;
      } else {
         double var8 = Math.min(this.Щр, var6) / var6;
         Vec3 var10 = new Vec3(this.衣.x + var2 * var8, this.ЩГ, this.衣.z + var4 * var8);
         if (!var1.hasChunk(SectionPos.blockToSectionCoord(var10.x), SectionPos.blockToSectionCoord(var10.z))) {
            if (++this.фО >= this.ф西) {
               if (this.сФ) {
                  this.фО = 0;
                  this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz = ReallyWorldRouteController.RoutePhase.HOLD;
                  return;
               }

               this.Пу = хЫн;
               this.ЖИ();
            }
         } else {
            this.фО = 0;
            if (++this.фЫ < this.фп) {
               Ч(this.衣);
            } else {
               this.фЫ = 0;
               Ч(var10);
               this.衣 = var10;
            }
         }
      }
   }

   public String г弟() {
      return this.Пу;
   }

   public Vec3 method_412__Vec3_1tpvibv() {
      return this.Х;
   }

   public static ReallyWorldRouteController method_415__tavcCdpXsDG21BjI_1m0enz9() {
      return field_417__tavcCdpXsDG21BjI_1m0enz9;
   }

   private static void Ч(Vec3 var0) {
      SilentPacketSender.sendSilently(new Pos(var0.x, var0.y, var0.z, false, false));
      SilentPacketSender.sendSilently(ServerboundClientTickEndPacket.INSTANCE);
   }

   public void ЖЖ() {
      if (this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz == ReallyWorldRouteController.RoutePhase.IDLE) {
         this.field_417__tavcCdpXsDG21BjI_QMKTbT4cVnNkmOQt_1aentmn = ReallyWorldRouteController.Result.NONE;
      }
   }

   private boolean Е(LocalPlayer var1, ClientLevel var2, double var3, double var5, double var7, boolean var9) {
      this.field_417__tavcCdpXsDG21BjI_QMKTbT4cVnNkmOQt_1aentmn = ReallyWorldRouteController.Result.NONE;
      this.Пу = "";
      if (var1 == null || var2 == null) {
         return this.method_33_427(хЫб);
      } else if (!var1.getAbilities().mayfly) {
         return this.method_33_427(хЫС);
      } else {
         double var10 = (double)((float)var2.getMinY() - var1.getDimensions(Pose.STANDING).height()) - 0.05;
         if (!(var1.getY() - var10 > 190.0) && !(var5 - var10 > 190.0)) {
            O(var1);
            this.衣 = var1.position();
            this.Щт = this.衣.y;
            this.Х = new Vec3(var3, var5, var7);
            this.ЩГ = var10;
            this.ф弟 = 0;
            this.фО = 0;
            this.фЫ = 0;
            this.сЙ = false;
            this.сФ = var9;
            this.сЮ = false;
            this.фК = г(this.衣.y - this.ЩГ) + this.ф诶;
            this.field_417__tavcCdpXsDG21BjI_C_8nZRnLnXNxV9RSFV_8v61gz = ReallyWorldRouteController.RoutePhase.DESCEND;
            this.field_417__tavcCdpXsDG21BjI_QMKTbT4cVnNkmOQt_1aentmn = ReallyWorldRouteController.Result.RUNNING;
            return true;
         } else {
            return this.method_33_427(String.format(Locale.ROOT, хЫк, var10 + 190.0));
         }
      }
   }

   public static enum Result {
      NONE,
      RUNNING,
      ARRIVED,
      FAILED;
   }

   private static enum RoutePhase {
      IDLE,
      WAIT,
      DESCEND,
      TRAVEL,
      HOLD,
      ASCEND;
   }
}
