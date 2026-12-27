package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec2;

public final class FlightMovementHelper implements MinecraftAccess {
   private static final String ЕОд = new String("This is a utility class and cannot be instantiated");
   private static final FlightMovementHelper.PacketBridge З = new FlightMovementHelper.PacketBridge();
   private static final float ЕОж = -45.0F;
   private static final float ЕОщ = 45.0F;
   private static final float ЕО7 = 45.0F;
   private static final float ЕОl = -45.0F;
   private static final float ЕОо = -1.0F;
   private static final float ЕОЪ = 90.0F;
   private static final float ЕОй = 180.0F;
   private static final float ЕОЯ = -0.5F;
   private static final float ЕОЦ = 0.5F;
   private static final float ЕО4 = 90.0F;
   private static final float ЕОя = 90.0F;
   private static final float ЕО5 = Float.MAX_VALUE;
   private static final float ЕОэ = -1.0F;
   private static final float ЕО2 = -1.0F;
   private static final float ЕО6 = Float.MAX_VALUE;
   private static final float ЕО8 = -1.0F;
   private static final float ЕОю = -1.0F;
   private static final float ЕОм = 180.0F;
   private static final float ЕОь = -0.5F;
   private static final float ЕОи = 0.5F;
   private static final float ЕОе = 90.0F;
   private static final float ЕОМ = 90.0F;
   private static final double ЕОч = -1.0;
   private static final float ЕОп = 90.0F;
   private static final float ЕОЫ = 90.0F;
   private static final float ЕО诶 = 90.0F;
   private static final float ЕОБ = 90.0F;
   private static final float ЕО西 = -1.0F;
   private static final float ЕОК = 180.0F;
   private static final float ЕО弟 = 90.0F;
   private static final float ЕОО = 90.0F;
   private static final float ЕОВ = 45.0F;
   private static final float ЕОЬ = 45.0F;
   private static final float ЕОУ = 45.0F;
   private static final float ЕОб = 45.0F;
   private static final float ЕОС = -1.0F;
   private static boolean Зц = false;

   public static void method_37(double var0, double var2) {
      double var4 = (double)MC.player.input.getMoveVector().y;
      double sx = (double)MC.player.input.getMoveVector().x;
      float sxx = MC.player.getYRot();
      double sxxx = 0.0;
      if (MC.options.keyJump.isDown()) {
         sxxx = var2;
      } else if (MC.options.keyShift.isDown()) {
         sxxx = -var2;
      }

      if (var4 == 0.0 && sx == 0.0) {
         MC.player.setDeltaMovement(0.0, sxxx, 0.0);
      } else {
         if (var4 != 0.0) {
            if (sx > 0.0) {
               sxx += var4 > 0.0 ? -45.0F : 45.0F;
            } else if (sx < 0.0) {
               sxx += var4 > 0.0 ? 45.0F : -45.0F;
            }

            sx = 0.0;
            if (var4 > 0.0) {
               var4 = 1.0;
            } else if (var4 < 0.0) {
               var4 = -1.0;
            }
         }

         MC.player
            .setDeltaMovement(
               var4 * var0 * (double)Mth.cos((double)((float)Math.toRadians((double)(sxx + 90.0F))))
                  + sx * var0 * (double)Mth.sin((double)((float)Math.toRadians((double)(sxx + 90.0F)))),
               sxxx,
               var4 * var0 * (double)Mth.sin((double)((float)Math.toRadians((double)(sxx + 90.0F))))
                  - sx * var0 * (double)Mth.cos((double)((float)Math.toRadians((double)(sxx + 90.0F))))
            );
      }
   }

   public static void Н(MovementInputEvent var0, float var1) {
      float var2 = var0.getForwardImpulse();
      float var3 = var0.getLeftImpulse();
      double var4 = Mth.wrapDegrees(Math.toDegrees(Н(MC.player.isFallFlying() ? MC.player.getYRot() : var1, (double)var2, (double)var3)));
      if (var2 != 0.0F || var3 != 0.0F) {
         float var6 = 0.0F;
         float var7 = 0.0F;
         float var8 = Float.MAX_VALUE;

         for (float var9 = -1.0F; var9 <= 1.0F; var9++) {
            for (float var10 = -1.0F; var10 <= 1.0F; var10++) {
               if (var10 != 0.0F || var9 != 0.0F) {
                  double var11 = Mth.wrapDegrees(Math.toDegrees(Н(MC.player.getYRot(), (double)var9, (double)var10)));
                  double var13 = Math.abs(Mth.wrapDegrees(var4 - var11));
                  if (var13 < (double)var8) {
                     var8 = (float)var13;
                     var6 = var9;
                     var7 = var10;
                  }
               }
            }
         }

         var0.setForwardPressed(var6 > 0.0F);
         var0.setBackwardPressed(var6 < 0.0F);
         var0.setLeftPressed(var7 > 0.0F);
         var0.setRightPressed(var7 < 0.0F);
         var0.setForwardImpulse(var6);
         var0.setLeftImpulse(var7);
      }
   }

   public static void method_37(MovementInputEvent var0, float var1) {
      float var2 = var0.getForwardImpulse();
      float var3 = var0.getLeftImpulse();
      double var4 = Mth.wrapDegrees(Math.toDegrees(Н(MC.player.isFallFlying() ? MC.player.getYRot() : var1, (double)var2, (double)var3)));
      if (var2 != 0.0F || var3 != 0.0F) {
         float var6 = 0.0F;
         float var7 = 0.0F;
         float var8 = Float.MAX_VALUE;

         for (float var9 = -1.0F; var9 <= 1.0F; var9++) {
            for (float var10 = -1.0F; var10 <= 1.0F; var10++) {
               if (var10 != 0.0F || var9 != 0.0F) {
                  double var11 = Mth.wrapDegrees(Math.toDegrees(Н(MC.player.getYRot(), (double)var9, (double)var10)));
                  double var13 = Math.abs(Mth.wrapDegrees(var4 - var11));
                  if (var13 < (double)var8) {
                     var8 = (float)var13;
                     var6 = var9;
                     var7 = var10;
                  }
               }
            }
         }

         var0.setForwardPressed(var6 > 0.0F);
         var0.setBackwardPressed(var6 < 0.0F);
         var0.setLeftPressed(var7 > 0.0F);
         var0.setRightPressed(var7 < 0.0F);
         var0.setForwardImpulse(var6);
         var0.setLeftImpulse(var7);
      }
   }

   public static double Н(boolean var0) {
      Vec2 var1 = MC.player.input.getMoveVector();
      float var2 = var1.y;
      float var3 = var1.x;
      float var4 = MC.player.getYRot();
      if (var2 < 0.0F) {
         var4 += 180.0F;
      }

      float var5 = 1.0F;
      if (var2 < 0.0F) {
         var5 = -0.5F;
      } else if (var2 > 0.0F) {
         var5 = 0.5F;
      }

      if (var3 > 0.0F) {
         var4 -= 90.0F * var5;
      }

      if (var3 < 0.0F) {
         var4 += 90.0F * var5;
      }

      return var0 ? Math.toRadians((double)var4) : (double)var4;
   }

   private FlightMovementHelper() {
      throw new UnsupportedOperationException(ЕОд);
   }

   public static double[] method_37__doubleArray1() {
      float var0 = шЪ();
      if (var0 == -1.0F) {
         return new double[]{0.0, 0.0};
      } else {
         double var1 = Math.toRadians((double)var0);
         return new double[]{-Math.sin(var1), Math.cos(var1)};
      }
   }

   public static float шЪ() {
      boolean var0 = MC.options.keyRight.isDown();
      boolean var1 = MC.options.keyLeft.isDown();
      boolean var2 = MC.options.keyUp.isDown();
      boolean var3 = MC.options.keyDown.isDown();
      float var4 = MC.player.getYRot();
      if (!var0 && !var3 && !var1 && !var2) {
         return -1.0F;
      } else {
         if (var3) {
            var4 -= 180.0F;
         }

         boolean var5 = (var3 || var2) && (!var3 || !var2);
         if (!var5) {
            if (var1) {
               var4 -= 90.0F;
            }

            if (var0) {
               var4 += 90.0F;
            }
         } else if (var4 == MC.player.getYRot()) {
            if (var1) {
               var4 -= 45.0F;
            }

            if (var0) {
               var4 += 45.0F;
            }
         } else {
            if (var1) {
               var4 += 45.0F;
            }

            if (var0) {
               var4 -= 45.0F;
            }
         }

         return Mth.wrapDegrees(var4);
      }
   }

   private static void Ч(PacketSendEvent var0) {
      if (var0.getPacket() instanceof ServerboundPlayerCommandPacket var1) {
         if (var1.getAction().equals(Action.STOP_SPRINTING)) {
            Зц = false;
         } else if (var1.getAction().equals(Action.START_SPRINTING)) {
            Зц = true;
         }
      }
   }

   public static void Э(double var0) {
      if (method_37_42d()) {
         double var2 = Н(true);
         MC.player.setDeltaMovement(-Math.sin(var2) * var0, MC.player.getDeltaMovement().y, Math.cos(var2) * var0);
      }
   }

   public static void Р(double var0) {
      float var2 = MC.player.input.getMoveVector().y;
      float var3 = MC.player.input.getMoveVector().x;
      float var4 = MC.player.getYRot();
      if (var2 == 0.0F && var3 == 0.0F) {
         MC.player.setDeltaMovement(0.0, MC.player.getDeltaMovement().y, 0.0);
      } else {
         if (var2 != 0.0F) {
            if (var3 > 0.0F) {
               var4 += var2 > 0.0F ? -45.0F : 45.0F;
            } else if (var3 < 0.0F) {
               var4 += var2 > 0.0F ? 45.0F : -45.0F;
            }

            var3 = 0.0F;
            var2 = var2 > 0.0F ? 1.0F : -1.0F;
         }

         double var5 = Math.toRadians((double)(var4 + 90.0F));
         double var7 = (double)var2 * var0 * Math.cos(var5) + (double)var3 * var0 * Math.sin(var5);
         double var9 = (double)var2 * var0 * Math.sin(var5) - (double)var3 * var0 * Math.cos(var5);
         MC.player.setDeltaMovement(var7, MC.player.getDeltaMovement().y, var9);
      }
   }

   public static double Н(float var0, double var1, double var3) {
      if (var1 < 0.0) {
         var0 += 180.0F;
      }

      float var5 = 1.0F;
      if (var1 < 0.0) {
         var5 = -0.5F;
      } else if (var1 > 0.0) {
         var5 = 0.5F;
      }

      if (var3 > 0.0) {
         var0 -= 90.0F * var5;
      }

      if (var3 < 0.0) {
         var0 += 90.0F * var5;
      }

      return Math.toRadians((double)var0);
   }

   public static boolean method_37_420() {
      return Зц;
   }

   public static boolean method_37_42d() {
      Vec2 var0 = MC.player.input.getMoveVector();
      return var0.y != 0.0F || var0.x != 0.0F;
   }

   static {
      DimasikClient.getInstance().getEventBus().register(З);
   }

   public static class PacketBridge {
      private final EventListener<PacketSendEvent> packetSendEventListener = FlightMovementHelper::Ч;
   }
}
