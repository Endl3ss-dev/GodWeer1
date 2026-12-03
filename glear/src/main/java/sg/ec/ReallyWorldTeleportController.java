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
import net.minecraft.world.phys.Vec3;

public final class ReallyWorldTeleportController {
   private static final ReallyWorldTeleportController field_417__VFTyill376m0VGe7_1wos0e2 = new ReallyWorldTeleportController();
   private static final double ав = 2.5;
   private static final double аж = Double.valueOf(0.0);
   private static final int ДI = Integer.valueOf(0);
   private static final double ащ = Double.valueOf(0.0);
   private static final int Ды = Integer.valueOf(0);
   private static final int Дш = Integer.valueOf(0);
   private ReallyWorldTeleportController.RoutePhase field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd = ReallyWorldTeleportController.RoutePhase.IDLE;
   private ReallyWorldTeleportController.Result field_417__VFTyill376m0VGe7_XnRVDmZodUOi7OEQ_d5srwx = ReallyWorldTeleportController.Result.NONE;
   private Vec3 Ел;
   private Vec3 ЕД;
   private double а7;
   private double аl;
   private int Дц;
   private int ШЕ;
   private int ШЗ;
   private long с7 = Long.MIN_VALUE;
   private boolean 必Е;
   private boolean 必З;
   private boolean 必Н;
   private boolean 必Щ = true;
   private static final long хЮO = Long.MIN_VALUE;
   private static final String хЮТ = new String("Нужен /fly.");
   private static final double хЮЧ = 0.05;
   private static final double хЮв = 190.0;
   private static final double хЮж = 190.0;
   private static final String хЮщ = new String("Слишком высоко: клип под бедрок работает до Y=%.0f.");
   private static final double хЮ7 = 190.0;
   private static final double хЮl = 190.0;
   private static final String хЮо = new String("Стоп.");
   private static final double хЮЪ = 0.001;
   private static final double хЮй = 2.5;
   private static final String хЮЯ = new String("Чанк не загрузился, возвращаюсь.");
   private static final String хЮЦ = new String("Над целью нет свободного места, укажите другую Y.");
   private static final String хЮ4 = new String("Телепортирован на X=%.2f, Y=%.2f, Z=%.2f.");
   private static final double хЮя = 190.0;
   private static final String хЮ5 = new String("Нужен /fly.");
   private static final double хЮэ = 9.5;

   public void method_33(double var1, double var3) {
      if (this.Лд()) {
         this.ЕД = new Vec3(var1, this.аl, var3);
         this.ШЗ = 0;
         if (this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd == ReallyWorldTeleportController.RoutePhase.HOLD) {
            this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd = ReallyWorldTeleportController.RoutePhase.TRAVEL;
         }
      }
   }

   public double method_43d__double() {
      return this.аl;
   }

   private ReallyWorldTeleportController() {
   }

   private void ТР(String var1) {
      if (this.必Щ) {
         ChatMessages.show(var1);
      }
   }

   public void тЦ() {
      if (this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd != ReallyWorldTeleportController.RoutePhase.IDLE) {
         Minecraft var1 = Minecraft.getInstance();
         LocalPlayer var2 = var1.player;
         ClientLevel var3 = var1.level;
         if (var2 != null && var3 != null) {
            long var4 = var3.getGameTime();
            if (var4 != this.с7) {
               this.с7 = var4;
               if (this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd == ReallyWorldTeleportController.RoutePhase.WAIT) {
                  if (--this.ШЕ <= 0) {
                     this.Н(var2);
                  }
               } else {
                  switch (this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd) {
                     case DESCEND:
                        this.Т(new Vec3(this.Ел.x, this.а7, this.Ел.z), ReallyWorldTeleportController.RoutePhase.TRAVEL);
                        break;
                     case TRAVEL:
                        this.西(var3);
                        break;
                     case HOLD:
                        method_39(this.Ел);
                        break;
                     case ASCEND:
                        this.method_897f__void(var2, var3);
                  }

                  var2.setPos(this.Ел);
                  var2.setDeltaMovement(Vec3.ZERO);
                  var2.fallDistance = 0.0;
               }
            }
         } else {
            this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd = ReallyWorldTeleportController.RoutePhase.IDLE;
            this.field_417__VFTyill376m0VGe7_XnRVDmZodUOi7OEQ_d5srwx = ReallyWorldTeleportController.Result.FAILED;
         }
      }
   }

   private void method_897f__void(LocalPlayer var1, ClientLevel var2) {
      if (this.必Н && !var2.noCollision(var1, var1.getDimensions(Pose.STANDING).makeBoundingBox(this.ЕД))) {
         this.必З = true;
         this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd = ReallyWorldTeleportController.RoutePhase.HOLD;
         this.Дц = -1;
      } else {
         if (this.Дц < 0) {
            Double var3 = this.method_897f__Double_tei01x(var1, var2);
            if (var3 == null) {
               this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd = ReallyWorldTeleportController.RoutePhase.IDLE;
               this.field_417__VFTyill376m0VGe7_XnRVDmZodUOi7OEQ_d5srwx = ReallyWorldTeleportController.Result.FAILED;
               this.ТР(хЮЦ);
               return;
            }

            this.ЕД = new Vec3(this.ЕД.x, var3, this.ЕД.z);
            this.Дц = б(var3 - this.а7) + 2;
         }

         this.Т(this.ЕД, ReallyWorldTeleportController.RoutePhase.IDLE);
         if (this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd == ReallyWorldTeleportController.RoutePhase.IDLE) {
            this.field_417__VFTyill376m0VGe7_XnRVDmZodUOi7OEQ_d5srwx = this.必Е
               ? ReallyWorldTeleportController.Result.FAILED
               : ReallyWorldTeleportController.Result.ARRIVED;
            this.ТР(String.format(Locale.ROOT, хЮ4, this.ЕД.x, this.ЕД.y, this.ЕД.z));
         }
      }
   }

   public boolean 西(LocalPlayer var1, ClientLevel var2, double var3, double var5, double var7, boolean var9) {
      return this.Т(var1, var2, var3, var5, var7, var9, false);
   }

   public void та() {
      if (this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd != ReallyWorldTeleportController.RoutePhase.IDLE
         && this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd != ReallyWorldTeleportController.RoutePhase.WAIT) {
         this.ТР(хЮо);
         this.ШЕ = 40;
         this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd = ReallyWorldTeleportController.RoutePhase.WAIT;
      }
   }

   public ReallyWorldTeleportController.Result method_422__VFTyill376m0VGe7_XnRVDmZodUOi7OEQ_d5srwx() {
      return this.field_417__VFTyill376m0VGe7_XnRVDmZodUOi7OEQ_d5srwx;
   }

   public boolean и(LocalPlayer var1, ClientLevel var2, double var3, double var5) {
      return this.Т(var1, var2, var3, var1.getY(), var5, false, true);
   }

   public boolean б(LocalPlayer var1, ClientLevel var2, double var3, double var5, double var7) {
      return this.西(var1, var2, var3, var5, var7, true);
   }

   public boolean Л(Object var1) {
      return var1 instanceof ClientboundPlayerPositionPacket;
   }

   public boolean Н(Object var1) {
      return this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd != ReallyWorldTeleportController.RoutePhase.IDLE
         && this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd != ReallyWorldTeleportController.RoutePhase.WAIT
         && (var1 instanceof ServerboundMovePlayerPacket || var1 instanceof ServerboundClientTickEndPacket);
   }

   public boolean Лс() {
      return this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd != ReallyWorldTeleportController.RoutePhase.IDLE;
   }

   private void Т(Vec3 var1, ReallyWorldTeleportController.RoutePhase var2) {
      if (this.Дц-- <= 0) {
         int var3 = б(Math.abs(var1.y - this.Ел.y));

         for (int var4 = 1; var4 < var3; var4++) {
            method_39(this.Ел);
         }

         method_39(var1);
         this.Ел = var1;
         this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd = var2;
      }
   }

   public boolean й(LocalPlayer var1, ClientLevel var2, double var3, double var5, double var7) {
      if (this.Лд() && !(var5 - this.а7 > 190.0)) {
         Vec3 var9 = new Vec3(var3, var5, var7);
         if (!var2.noCollision(var1, var1.getDimensions(Pose.STANDING).makeBoundingBox(var9))) {
            return false;
         } else {
            this.ЕД = var9;
            this.必З = false;
            this.必Н = true;
            this.必Е = false;
            this.ШЗ = 0;
            if (this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd == ReallyWorldTeleportController.RoutePhase.HOLD
               || this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd == ReallyWorldTeleportController.RoutePhase.TRAVEL) {
               this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd = ReallyWorldTeleportController.RoutePhase.TRAVEL;
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public static ReallyWorldTeleportController method_422__VFTyill376m0VGe7_1wos0e2() {
      return field_417__VFTyill376m0VGe7_1wos0e2;
   }

   private void Н(LocalPlayer var1) {
      if (!var1.getAbilities().mayfly) {
         this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd = ReallyWorldTeleportController.RoutePhase.IDLE;
         this.field_417__VFTyill376m0VGe7_XnRVDmZodUOi7OEQ_d5srwx = ReallyWorldTeleportController.Result.FAILED;
         this.ТР(хЮ5);
      } else {
         if (!var1.getAbilities().flying) {
            var1.getAbilities().flying = true;
            var1.onUpdateAbilities();
         }

         this.Ел = var1.position();
         this.Дц = б(this.Ел.y - this.а7) + 2;
         this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd = ReallyWorldTeleportController.RoutePhase.DESCEND;
      }
   }

   public void т诶() {
      if (this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd == ReallyWorldTeleportController.RoutePhase.IDLE) {
         this.field_417__VFTyill376m0VGe7_XnRVDmZodUOi7OEQ_d5srwx = ReallyWorldTeleportController.Result.NONE;
      }
   }

   private Double method_897f__Double_tei01x(LocalPlayer var1, ClientLevel var2) {
      if (this.必Н) {
         return this.ЕД.y;
      } else {
         for (double var3 = this.ЕД.y; var3 <= this.а7 + 190.0; var3 = Math.floor(var3) + 1.0) {
            Vec3 var5 = new Vec3(this.ЕД.x, var3, this.ЕД.z);
            if (var2.noCollision(var1, var1.getDimensions(Pose.STANDING).makeBoundingBox(var5))) {
               return var3;
            }
         }

         return null;
      }
   }

   public boolean Лд() {
      return this.必З && this.Лс();
   }

   private static void method_39(Vec3 var0) {
      SilentPacketSender.sendSilently(new Pos(var0.x, var0.y, var0.z, false, false));
      SilentPacketSender.sendSilently(ServerboundClientTickEndPacket.INSTANCE);
   }

   public boolean Лн() {
      return this.Лд() && this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd == ReallyWorldTeleportController.RoutePhase.HOLD;
   }

   public boolean method_33(LocalPlayer var1, ClientLevel var2, double var3, double var5, double var7) {
      boolean var9 = this.西(var1, var2, var3, var5, var7, false);
      if (var9) {
         this.必Н = true;
      }

      return var9;
   }

   private void тэ() {
      this.必Е = true;
      this.必Н = false;
      this.ШЗ = 0;
      this.ЕД = new Vec3(this.Ел.x, this.аl, this.Ел.z);
      this.Дц = -1;
      this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd = ReallyWorldTeleportController.RoutePhase.ASCEND;
   }

   private boolean Т(LocalPlayer var1, ClientLevel var2, double var3, double var5, double var7, boolean var9, boolean var10) {
      this.必Щ = var9;
      this.field_417__VFTyill376m0VGe7_XnRVDmZodUOi7OEQ_d5srwx = ReallyWorldTeleportController.Result.NONE;
      if (!var1.getAbilities().mayfly) {
         this.ТР(хЮТ);
         this.field_417__VFTyill376m0VGe7_XnRVDmZodUOi7OEQ_d5srwx = ReallyWorldTeleportController.Result.FAILED;
         return false;
      } else {
         double var11 = (double)((float)var2.getMinY() - var1.getDimensions(Pose.STANDING).height()) - 0.05;
         if (!(var1.getY() - var11 > 190.0) && !(var5 - var11 > 190.0)) {
            if (!var1.getAbilities().flying) {
               var1.getAbilities().flying = true;
               var1.onUpdateAbilities();
            }

            this.Ел = var1.position();
            this.аl = this.Ел.y;
            this.ЕД = new Vec3(var3, var5, var7);
            this.а7 = var11;
            this.ШЕ = 0;
            this.ШЗ = 0;
            this.必Е = false;
            this.必З = var10;
            this.必Н = false;
            this.Дц = б(this.Ел.y - this.а7) + 2;
            this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd = ReallyWorldTeleportController.RoutePhase.DESCEND;
            this.field_417__VFTyill376m0VGe7_XnRVDmZodUOi7OEQ_d5srwx = ReallyWorldTeleportController.Result.RUNNING;
            return true;
         } else {
            this.ТР(String.format(Locale.ROOT, хЮщ, var11 + 190.0));
            this.field_417__VFTyill376m0VGe7_XnRVDmZodUOi7OEQ_d5srwx = ReallyWorldTeleportController.Result.FAILED;
            return false;
         }
      }
   }

   private void 西(ClientLevel var1) {
      double var2 = this.ЕД.x - this.Ел.x;
      double var4 = this.ЕД.z - this.Ел.z;
      double var6 = Math.sqrt(var2 * var2 + var4 * var4);
      if (var6 < 0.001) {
         this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd = this.必З
            ? ReallyWorldTeleportController.RoutePhase.HOLD
            : ReallyWorldTeleportController.RoutePhase.ASCEND;
         this.Дц = -1;
      } else {
         double var8 = Math.min(2.5, var6) / var6;
         Vec3 var10 = new Vec3(this.Ел.x + var2 * var8, this.а7, this.Ел.z + var4 * var8);
         if (!var1.hasChunk(SectionPos.blockToSectionCoord(var10.x), SectionPos.blockToSectionCoord(var10.z))) {
            if (++this.ШЗ >= 100) {
               if (this.必З) {
                  this.ШЗ = 0;
                  this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd = ReallyWorldTeleportController.RoutePhase.HOLD;
                  return;
               }

               this.ТР(хЮЯ);
               this.тэ();
            }
         } else {
            this.ШЗ = 0;
            method_39(var10);
            this.Ел = var10;
         }
      }
   }

   private static int б(double var0) {
      return Math.max(1, (int)Math.ceil(var0 / 9.5));
   }

   public void тА() {
      this.field_417__VFTyill376m0VGe7_Eiy1KlfZrt9Ximvs_y2cdwd = ReallyWorldTeleportController.RoutePhase.IDLE;
      this.field_417__VFTyill376m0VGe7_XnRVDmZodUOi7OEQ_d5srwx = ReallyWorldTeleportController.Result.NONE;
      this.必З = false;
      this.必Н = false;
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
