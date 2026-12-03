package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.item.component.KineticWeapon;
import net.minecraft.world.item.component.KineticWeapon.Condition;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.glfw.GLFW;

public final class SpearTargetMarkController implements MinecraftAccess {
   private static final int Щс = 4;
   private static final int Щх = 0;
   private static final String Зэ = null;
   private static final double Е诶 = 0.0;
   private final SpearExploitModule field_417__SpearExploitModule_kpuec7;
   private final SliderSetting field_39;
   private final KeybindSetting Т;
   private final TargetMotionPredictor field_417__pIdskqSuKpOZfbxV_1dxl8c0;
   private final SpearApproachPlanner field_417__UDzW92TDPXywO0TD_ixws4i = new SpearApproachPlanner();
   private volatile SpearTargetMarkController.AttackAttempt field_417__a292p3Z9BMw7pBs2_M9PQIDFOAhNohZ4u_1n17d02;
   private LivingEntity с;
   private LocalPlayer Щ;
   private ClientLevel 必;
   private InteractionHand Н;
   private boolean Зг;
   private SpearTargetMarkController.AttackPhase field_417__a292p3Z9BMw7pBs2_C_4MOe5GPcFEmyjpgs_1obqugn = SpearTargetMarkController.AttackPhase.RETREAT;
   private int Щ必;
   private int ЩП;
   private int Щф;
   private int Щл;
   private int ЩД;
   private double ЕБ = -1.0;
   private Vec3 Э;
   private Vec3 Й;
   private Vec3 Ф;
   private static final double Нч5 = -1.0;
   private static final String Нчэ = new String("Mark removed: bind not set");
   private static final String Нч2 = new String("Mark removed: module disabled");
   private static final String Нч6 = new String("Mark removed: bind pressed again");
   private static final String Нч8 = new String("Works only while flying");
   private static final double Нчю = 32.0;
   private static final String Нчм = new String("Look at a player or mob within 32 blocks");
   private static final String Нчь = new String("Hold a spear");
   private static final String Нчи = new String("Mark: %s");
   private static final String Нче = new String("Hit confirmed by server: mark removed");
   private static final double НчМ = 9216.0;
   private static final String Нчч = new String("world changed or reconnected");
   private static final String Нчп = new String("screen opened");
   private static final String НчЫ = new String("player cannot attack");
   private static final String Нч诶 = new String("target unavailable");
   private static final double НчБ = 9216.0;
   private static final String Нч西 = new String("target is farther than 96 blocks");
   private static final String НчК = new String("spear removed from hand");
   private static final String Нч弟 = new String("This item has no charged attack");
   private static final double НчО = 2.5;
   private static final double НчВ = 8.0;
   private static final double НчЬ = 2.2;
   private static final double НчУ = 0.5;
   private static final double Нчб = 2.0;
   private static final double НчС = -1.0;
   private static final double Нчд = 20.0;
   private static final double НчИ = 20.0;
   private static final double Нч9 = 0.5;
   private static final double Нчк = 2.0;
   private static final String Нч3 = new String("Mark removed: strike done");
   private static final double Нч衣 = 20.0;
   private static final double НчХ = 20.0;
   private static final double Нч1 = 4.0;
   private static final double Нчн = 50.0;
   private static final double Нч_ = 3.0;
   private static final String Нч0 = new String("Mark removed: strike done");
   private static final double Нчу = 0.001;
   private static final String НчI = new String("looking for a way around");
   private static final String Нчы = new String("positioning");
   private static final String Нчш = new String("preparing");
   private static final String Нчц = new String("charging");
   private static final String НпЕ = new String("hit chance");
   private static final double НпЗ = 100.0;
   private static final String НпН = new String("Mark: %s");
   private static final double НпЩ = 1.0E-8;
   private static final double Нпа = -1.5;
   private static final double Нпс = -1.0;
   private static final String Нпх = new String("Mark removed: strike done");
   private static final String Нп必 = new String("Mark removed: ");
   private static final String НпП = new String("Mark removed");

   private void п(String var1) {
      if (MC.player != null) {
         MC.gui.hud.setOverlayMessage(Component.literal("Spear Exploit: " + var1), false);
      }
   }

   private void 必(EntityMovementPredictor.Prediction var1) {
      Vec3 var2 = var1.at(1).getCenter().subtract(this.Щ.getEyePosition());
      if (var2.lengthSqr() > 1.0E-8) {
         this.щ(var2.normalize());
      }
   }

   public SpearTargetMarkController(SpearExploitModule var1, SliderSetting var2, KeybindSetting var3, TargetMotionPredictor var4) {
      this.field_417__SpearExploitModule_kpuec7 = var1;
      this.field_39 = var2;
      this.Т = var3;
      this.field_417__pIdskqSuKpOZfbxV_1dxl8c0 = var4;
   }

   private void ъа() {
      this.field_417__UDzW92TDPXywO0TD_ixws4i.衣л();
      this.必(SpearTargetMarkController.AttackPhase.RETREAT);
   }

   private void ъы() {
      if (this.Зг) {
         if (MC.player == this.Щ && this.Щ.isUsingItem() && MC.gameMode != null) {
            MC.gameMode.releaseUsingItem(this.Щ);
         }

         MC.options.keyUse.setDown(false);
      }
   }

   public void 诶(InputKeyEvent var1) {
      if (MC.gui.screen() == null && MC.player != null && MC.level != null && var1.getAction() == 1 && var1.getKeyCode() == this.Т.getValue()) {
         if (this.с != null) {
            this.Х(Нч6);
         } else if (!MC.player.getAbilities().flying) {
            this.п(ю(Нч8));
         } else {
            EntityHitResult var2 = ExpandedEntityRaycast.trace(MC.player, 32.0, var1x -> {
               if (var1x instanceof LivingEntity var2x && this.ъ(var2x)) {
                  return true;
               }

               return false;
            });
            if (var2 == null) {
               this.п(ю(Нчм));
            } else {
               this.Н = this.必();
               if (this.Н == null && this.field_417__SpearExploitModule_kpuec7.О0() && SpearExploitModule.й(MC.player) >= 0) {
                  this.Н = InteractionHand.MAIN_HAND;
               }

               if (this.Н == null) {
                  this.п(ю(Нчь));
               } else {
                  this.с = (LivingEntity)var2.getEntity();
                  this.Щ = MC.player;
                  this.必 = MC.level;
                  this.Зг = true;
                  this.Щ必 = 0;
                  this.Щф = 0;
                  this.必(SpearTargetMarkController.AttackPhase.RETREAT);
                  this.必(this.Щ, this.с);
                  this.п(ю(Нчи).formatted(this.с.getName().getString()));
               }
            }
         }
      }
   }

   public void Т(PlayerMoveEvent var1) {
      if (this.Э != null && this.с != null && MC.player == this.Щ && MC.level == this.必) {
         if (this.field_417__SpearExploitModule_kpuec7.I(this.с)) {
            this.ъ9();
         }

         var1.setMovement(this.Э);
         this.Щ.setDeltaMovement(this.Э);
      }
   }

   private void Ы(Vec3 var1) {
      if (!SpearTrajectoryMath.г(this.必, this.Щ, this.Щ.getBoundingBox(), var1)) {
         if (this.Щ.getAbilities().flying && SpearExploitModule.д(this.必, this.Щ) && SpearExploitModule.й(this.必, this.Щ)) {
            this.Щф = 0;
            this.Э = new Vec3(0.0, -1.5, 0.0);
            this.Щ.setDeltaMovement(this.Э);
         } else {
            this.ъы();
            this.ъ9();
            if (++this.Щф >= 2) {
               this.field_417__UDzW92TDPXywO0TD_ixws4i.衣л();
               this.必(SpearTargetMarkController.AttackPhase.RETREAT);
               this.Щф = 0;
            }
         }
      } else {
         this.Щф = 0;
         this.Э = var1;
         this.Щ.setDeltaMovement(var1);
      }
   }

   public void ът() {
      this.Х(Нч2);
      this.field_417__a292p3Z9BMw7pBs2_M9PQIDFOAhNohZ4u_1n17d02 = null;
   }

   private boolean ъ(LivingEntity var1) {
      return var1 != MC.player
         && var1.isAlive()
         && !var1.isRemoved()
         && !var1.isSpectator()
         && var1.isPickable()
         && !DimasikClient.getInstance().getManagers().getFriends().containsName(var1.getName().getString());
   }

   private static String ф(String var0) {
      String var1 = Нп必;
      return !var0.startsWith(var1) ? ю(var0) : ю(НпП) + ": " + ю(var0.substring(var1.length()));
   }

   private void 必(LocalPlayer var1, LivingEntity var2) {
      SpearTargetMarkController.AttackAttempt var3 = this.field_417__a292p3Z9BMw7pBs2_M9PQIDFOAhNohZ4u_1n17d02;
      if (var3 == null || var3.field_428__LocalPlayer_w4tbgu != var1 || var3.field_428__LivingEntity_2zo57r != var2) {
         this.field_417__a292p3Z9BMw7pBs2_M9PQIDFOAhNohZ4u_1n17d02 = var1 != null && var2 != null
            ? new SpearTargetMarkController.AttackAttempt(var1, var2)
            : null;
      }
   }

   public void ъМ() {
      if (this.с != null) {
         this.必(this.Щ, this.с);
         SpearTargetMarkController.AttackAttempt var1 = this.field_417__a292p3Z9BMw7pBs2_M9PQIDFOAhNohZ4u_1n17d02;
         if (var1 != null && var1.аъ) {
            this.Х(Нче);
         } else {
            boolean var2 = MC.player == this.Щ
               && this.Н == InteractionHand.MAIN_HAND
               && this.field_417__SpearExploitModule_kpuec7.О0()
               && !this.Щ.getMainHandItem().has(DataComponents.KINETIC_WEAPON)
               && SpearExploitModule.й(this.Щ) >= 0;
            if (MC.player == this.Щ
               && MC.level == this.必
               && MC.gameMode != null
               && MC.gui.screen() == null
               && this.Щ.isAlive()
               && !this.Щ.isSpectator()
               && !this.Щ.isPassenger()
               && this.ъ(this.с)
               && this.с.level() == this.必
               && !(this.Щ.distanceToSqr(this.с) > 9216.0)
               && (var2 || this.Щ.getItemInHand(this.Н).has(DataComponents.KINETIC_WEAPON))) {
               if (!this.Щ.getAbilities().flying) {
                  this.ъы();
                  this.Э = null;
               } else if (var2) {
                  this.ъы();
                  this.ъ9();
               } else if (this.field_417__SpearExploitModule_kpuec7.I(this.с)) {
                  this.ъы();
                  this.ъ9();
                  this.field_417__UDzW92TDPXywO0TD_ixws4i.衣л();
                  this.必(SpearTargetMarkController.AttackPhase.RETREAT);
                  this.field_417__SpearExploitModule_kpuec7.method_33__JCRC2IquZRdFMZEP_d3qgtp().method_419__void();
               } else {
                  if (++this.Щ必 > 240) {
                     this.Щ必 = 0;
                     this.field_417__UDzW92TDPXywO0TD_ixws4i.衣л();
                     this.ъы();
                     this.必(SpearTargetMarkController.AttackPhase.RETREAT);
                  }

                  this.ЩП++;
                  KineticWeapon var3 = (KineticWeapon)this.Щ.getItemInHand(this.Н).get(DataComponents.KINETIC_WEAPON);
                  if (var3.damageConditions().isEmpty()) {
                     this.Х(Нч弟);
                  } else {
                     Condition var4 = (Condition)var3.damageConditions().get();
                     EntityMovementPredictor.Prediction var5 = this.field_417__pIdskqSuKpOZfbxV_1dxl8c0.з(this.с, this.Щ);
                     Vec3 var6 = var5.box().getCenter().subtract(this.Щ.getEyePosition());
                     Vec3 var7 = var5.velocity();
                     AttackRange var8 = SpearApproachPlanner.К(this.Щ, this.Щ.getItemInHand(this.Н));
                     double var9 = (double)this.field_39.getValue().floatValue() * 2.5;
                     this.щ(var6.normalize());
                     double var11 = SpearTrajectoryMath.Н(var9, var7.length(), (double)var8.effectiveMinRange(this.Щ), (double)var8.effectiveMaxRange(this.Щ));
                     switch (this.field_417__a292p3Z9BMw7pBs2_C_4MOe5GPcFEmyjpgs_1obqugn) {
                        case RETREAT:
                           SpearApproachPlanner.ApproachResult var25 = this.field_417__UDzW92TDPXywO0TD_ixws4i
                              .К(
                                 this.Щ,
                                 this.с,
                                 var5,
                                 var8,
                                 var9,
                                 var11,
                                 var3,
                                 this.Щ.getEyePosition().distanceTo(var5.box().getCenter()) > var11 + 8.0
                                    ? this.field_417__SpearExploitModule_kpuec7.method_8863__double()
                                    : 2.2
                              );
                           boolean var27 = SpearTrajectoryMath.Н(
                              this.Щ.getEyePosition(),
                              var5.box(),
                              var7,
                              (double)var8.effectiveMaxRange(this.Щ),
                              Math.max(var25.motion().length(), this.Щ.getKnownMovement().length())
                           );
                           if (var27) {
                              MC.options.keyUse.setDown(true);
                              this.Зг = true;
                              if (!this.Щ.isUsingItem()) {
                                 MC.gameMode.useItem(this.Щ, this.Н);
                              }

                              if (this.Щ.getTicksUsingItem() >= var3.computeDamageUseDuration() - 3) {
                                 this.ъы();
                              }
                           } else {
                              this.ъы();
                           }

                           if (var25.ready()) {
                              this.ъ9();
                              this.必(SpearTargetMarkController.AttackPhase.PREPARE);
                           } else if (var25.moving()) {
                              this.Ы(var25.motion());
                           } else {
                              this.ъ9();
                           }
                           break;
                        case PREPARE:
                           SpearInterceptSolver.InterceptMotion var23 = SpearApproachPlanner.К(this.Щ, var5, var8, var9, var3, 0);
                           if (var23 == null && ++this.Щл > 4) {
                              this.ъ9();
                              this.ъа();
                              return;
                           }

                           if (var23 != null) {
                              this.Щл = 0;
                           }

                           if (this.Щ.getEyePosition().distanceToSqr(var5.box().getCenter()) <= Math.pow((double)var8.effectiveMaxRange(this.Щ) + 0.5, 2.0)) {
                              this.ъ9();
                           } else {
                              this.Ы(var7);
                           }

                           if (this.Щф > 0) {
                              this.ъа();
                              return;
                           }

                           if (!this.Г(var5.box().getCenter())) {
                              this.ъ9();
                              this.ъа();
                              return;
                           }

                           if (!SpearTrajectoryMath.Н(
                              this.Щ.getEyePosition(),
                              var5.box(),
                              var7,
                              (double)var8.effectiveMaxRange(this.Щ),
                              Math.max(var7.length(), this.Щ.getKnownMovement().length())
                           )) {
                              this.щ(var6.normalize().scale(-1.0));
                           }

                           MC.options.keyUse.setDown(true);
                           this.Зг = true;
                           if (!this.Щ.isUsingItem()) {
                              MC.gameMode.useItem(this.Щ, this.Н);
                           }

                           if (!this.Щ.isUsingItem() || this.Щ.getUsedItemHand() != this.Н) {
                              return;
                           }

                           int var14 = this.Щ.getTicksUsingItem();
                           if (var14 >= var3.computeDamageUseDuration() - 3) {
                              this.ъы();
                              return;
                           }

                           int var15 = Math.min(var3.delayTicks() + 3, var3.computeDamageUseDuration() - 4);
                           if (var14 < Math.max(var3.delayTicks() + 1, var15) || this.с.hurtTime > 0) {
                              return;
                           }

                           var23 = SpearApproachPlanner.К(this.Щ, var5, var8, var9, var3, var14 - var3.delayTicks());
                           if (var23 == null) {
                              if (++this.Щл > 4) {
                                 this.ъа();
                              }

                              return;
                           }

                           double var16 = var23.motion().dot(var23.look()) * 20.0;
                           double var18 = Math.max(0.0, var16 - var7.dot(var23.look()) * 20.0);
                           Vec3 var20 = this.Щ.getEyePosition();
                           Vec3 var21 = var5.at(1).getCenter();
                           if (SpearExploitModule.method_33(
                              this.必, this.Щ, var20, var20.add(var23.look().scale(var20.distanceTo(var21) + 1.0)), var20.distanceToSqr(var21)
                           )) {
                              return;
                           }

                           this.ЕБ = SpearTrajectoryMath.Н(
                              var5,
                              var20,
                              var23.motion(),
                              var23.motion(),
                              var23.look(),
                              (double)var8.effectiveMinRange(this.Щ),
                              (double)var8.effectiveMaxRange(this.Щ)
                           );
                           if (this.ЕБ < 0.5) {
                              if (++this.ЩД > 4) {
                                 this.ъа();
                              }

                              return;
                           }

                           if (!var4.test(var14 - var3.delayTicks(), var16, var18, 1.0)) {
                              if (this.ЩП > 10) {
                                 this.field_417__UDzW92TDPXywO0TD_ixws4i.衣л();
                                 this.必(SpearTargetMarkController.AttackPhase.RETREAT);
                              }

                              return;
                           }

                           this.Й = var23.motion();
                           this.Ф = var23.look();
                           this.必(SpearTargetMarkController.AttackPhase.CHARGE);
                           if (var5.bps() > 2.0) {
                              this.field_417__SpearExploitModule_kpuec7.method_33__JCRC2IquZRdFMZEP_d3qgtp().method_413__void();
                           } else {
                              this.field_417__SpearExploitModule_kpuec7.method_33__JCRC2IquZRdFMZEP_d3qgtp().method_419__void();
                           }

                           this.щ(this.Ф);
                           this.Ы(this.Й);
                           break;
                        case CHARGE:
                           MC.options.keyUse.setDown(true);
                           this.Зг = true;
                           if (this.с.hurtTime > 0
                              || !this.Щ.isUsingItem()
                              || this.Щ.getUsedItemHand() != this.Н
                              || this.Щ.getTicksUsingItem() >= var3.computeDamageUseDuration() - 1) {
                              this.Х(Нч3);
                              return;
                           }

                           if (this.ЩП == 1) {
                              SpearInterceptSolver.InterceptMotion var13 = SpearApproachPlanner.К(
                                 this.Щ, var5, var8, var9, var3, this.Щ.getTicksUsingItem() - var3.delayTicks()
                              );
                              if (var13 != null
                                 && var4.test(
                                    this.Щ.getTicksUsingItem() - var3.delayTicks(),
                                    var13.motion().dot(var13.look()) * 20.0,
                                    Math.max(0.0, var13.motion().subtract(var7).dot(var13.look()) * 20.0),
                                    1.0
                                 )) {
                                 this.Й = var13.motion();
                                 this.Ф = var13.look();
                                 this.щ(this.Ф);
                                 this.Ы(this.Й);
                              } else {
                                 this.ъ9();
                                 this.必(var5);
                              }
                           } else {
                              this.ъ9();
                              this.必(var5);
                           }

                           if ((double)this.ЩП >= Math.max(4.0, Math.ceil((double)this.field_417__SpearExploitModule_kpuec7.дl() / 50.0) + 3.0)) {
                              this.Х(Нч0);
                           }
                     }

                     if (this.с != null && this.Щ.tickCount % 5 == 0) {
                        String var26 = switch (this.field_417__a292p3Z9BMw7pBs2_C_4MOe5GPcFEmyjpgs_1obqugn) {
                           case RETREAT -> this.Э != null && !(this.Э.lengthSqr() < 0.001) ? Нчы : НчI;
                           case PREPARE -> Нчш;
                           case CHARGE -> Нчц;
                        };
                        String var28 = this.ЕБ >= 0.0 ? " · " + ю(НпЕ) + " " + Math.round(this.ЕБ * 100.0) + "%" : "";
                        this.п(ю(НпН).formatted(this.с.getName().getString()) + " · " + ю(var26) + var28);
                     }
                  }
               }
            } else {
               String var22;
               if (MC.player != this.Щ || MC.level != this.必 || MC.gameMode == null) {
                  var22 = Нчч;
               } else if (MC.gui.screen() != null) {
                  var22 = Нчп;
               } else if (this.Щ.isAlive() && !this.Щ.isSpectator() && !this.Щ.isPassenger()) {
                  if (!this.ъ(this.с) || this.с.level() != this.必) {
                     var22 = Нч诶;
                  } else if (this.Щ.distanceToSqr(this.с) > 9216.0) {
                     var22 = Нч西;
                  } else {
                     var22 = НчК;
                  }
               } else {
                  var22 = НчЫ;
               }

               this.Х("Mark removed: " + var22);
            }
         }
      }
   }

   private static String ю(String var0) {
      return Localization.translate(var0);
   }

   public boolean 必_() {
      return this.с != null;
   }

   private void Х(String var1) {
      SpearTargetMarkController.AttackAttempt var2 = this.field_417__a292p3Z9BMw7pBs2_M9PQIDFOAhNohZ4u_1n17d02;
      boolean var3 = var2 != null && var2.аъ;
      if (this.с != null && (var3 || var1.equals(Нпх))) {
         this.field_417__SpearExploitModule_kpuec7.method_33__JCRC2IquZRdFMZEP_d3qgtp().С(var3 || this.с.hurtTime > 0);
      } else {
         this.field_417__SpearExploitModule_kpuec7.method_33__JCRC2IquZRdFMZEP_d3qgtp().method_419__void();
      }

      this.field_417__a292p3Z9BMw7pBs2_M9PQIDFOAhNohZ4u_1n17d02 = null;
      if (this.с != null) {
         this.field_417__UDzW92TDPXywO0TD_ixws4i.衣л();
         this.field_417__pIdskqSuKpOZfbxV_1dxl8c0.method_5f(this.с);
         if (!var3 && MC.player == this.Щ && MC.level == this.必) {
            this.ъ9();
         }

         this.ъы();
         if (this.Зг) {
            Key var4 = InputConstants.getKey(MC.options.keyUse.saveString());
            boolean var5 = MC.gui.screen() == null
               && (
                  var4.getType() == Type.MOUSE
                     ? GLFW.glfwGetMouseButton(MC.getWindow().handle(), var4.getValue()) == 1
                     : var4.getValue() >= 0 && InputConstants.isKeyDown(MC.getWindow(), var4.getValue())
               );
            MC.options.keyUse.setDown(var5);
            this.Зг = false;
         }

         this.с = null;
         this.Щ = null;
         this.必 = null;
         this.Э = null;
         this.Й = null;
         this.Ф = null;
         this.п(ф(var1));
      }
   }

   public LivingEntity method_422__LivingEntity_2zo57r() {
      return this.с;
   }

   private boolean Г(Vec3 var1) {
      return this.必.clip(new ClipContext(this.Щ.getEyePosition(), var1, Block.COLLIDER, Fluid.NONE, this.Щ)).getType()
         == net.minecraft.world.phys.HitResult.Type.MISS;
   }

   private void щ(Vec3 var1) {
      this.Щ.setYRot((float)Math.toDegrees(Math.atan2(-var1.x, var1.z)));
      this.Щ.setXRot((float)(-Math.toDegrees(Math.atan2(var1.y, var1.horizontalDistance()))));
      this.Щ.setYHeadRot(this.Щ.getYRot());
   }

   public boolean 必я() {
      if (this.Т.getValue() == -1) {
         this.Х(Нчэ);
         return false;
      } else {
         return this.с != null;
      }
   }

   private void ъ9() {
      this.Э = Vec3.ZERO;
      this.Щ.setDeltaMovement(Vec3.ZERO);
   }

   private void 必(SpearTargetMarkController.AttackPhase var1) {
      this.field_417__a292p3Z9BMw7pBs2_C_4MOe5GPcFEmyjpgs_1obqugn = var1;
      this.ЩП = 0;
      this.Щл = 0;
      this.ЩД = 0;
      this.ЕБ = -1.0;
   }

   private InteractionHand 必() {
      if (MC.player.getMainHandItem().has(DataComponents.KINETIC_WEAPON)) {
         return InteractionHand.MAIN_HAND;
      } else {
         return MC.player.getOffhandItem().has(DataComponents.KINETIC_WEAPON) ? InteractionHand.OFF_HAND : null;
      }
   }

   public void Ы(PacketReceiveEvent var1) {
      SpearTargetMarkController.AttackAttempt var2 = this.field_417__a292p3Z9BMw7pBs2_M9PQIDFOAhNohZ4u_1n17d02;
      if (var2 != null
         && var1.getPacket() instanceof ClientboundDamageEventPacket var3
         && var3.entityId() == var2.必У
         && var3.sourceCauseId() == var2.必Ь
         && var3.sourceDirectId() == var2.必Ь
         && !var3.sourceType().is(DamageTypes.THORNS)) {
         MC.execute(
            () -> {
               if (this.field_417__a292p3Z9BMw7pBs2_M9PQIDFOAhNohZ4u_1n17d02 == var2
                  && !var2.аъ
                  && this.field_417__SpearExploitModule_kpuec7.isEnabled()
                  && MC.player == var2.field_428__LocalPlayer_w4tbgu
                  && MC.level == var2.field_428__LivingEntity_2zo57r.level()) {
                  var2.аъ = true;
                  this.ъМ();
               }
            }
         );
      }
   }

   private static final class AttackAttempt {
      final LocalPlayer field_428__LocalPlayer_w4tbgu;
      final LivingEntity field_428__LivingEntity_2zo57r;
      final int 必Ь;
      final int 必У;
      boolean аъ;

      AttackAttempt(LocalPlayer var1, LivingEntity var2) {
         this.field_428__LocalPlayer_w4tbgu = var1;
         this.field_428__LivingEntity_2zo57r = var2;
         this.必Ь = var1.getId();
         this.必У = var2.getId();
      }
   }

   private static enum AttackPhase {
      RETREAT,
      PREPARE,
      CHARGE;
   }
}
