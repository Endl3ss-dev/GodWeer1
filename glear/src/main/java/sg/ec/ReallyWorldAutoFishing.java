package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.phys.Vec3;
import sg.mx.FishingHookAccessor;
public final class ReallyWorldAutoFishing {
   private final FishingCycle fishingCycle = new FishingCycle();
   private final FishingWaterSearch.SearchBudget field_417__XPcEiANX0eVrBDHX_AkwaqzvvLtKlgRuF_15vwn3l = new FishingWaterSearch.SearchBudget();
   private BotClientWorld botClientWorld;
   private Object Ы;
   private FishingWorldAdapter field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o;
   private FishingWaterSearch.WaterScanQueue field_417__XPcEiANX0eVrBDHX_jzzXSWmK6HhYaHox_1b199ea;
   private FishingWaterSearch.WaterArea field_417__XPcEiANX0eVrBDHX_RGPfGa8YgQditi7B_m0h8v8;
   private FishingWaterSearch.WaterArea Н;
   private final Set<BlockPos> field_39 = new HashSet<>();
   private BlockPos Ч;
   private Vec3 Ех;
   private boolean х2;
   private boolean х6;
   private boolean х8;
   private FishingHook field_417__FishingHook_11pqplu;
   private long ан;
   private long а_;
   private long а0;
   private long ау;
   private long аI;
   private long аы;
   private static final String хВи = new String("сменился мир рыбалки");
   private static final String хВе = new String("запуск режима");
   private static final String хВМ = new String("бот отошёл от места рыбалки больше чем на 10 блоков");
   private static final String хВч = new String("ReallyWorld: нужна удочка в панели или второй руке.");
   private static final String хВп = new String("минута поиска/попыток без успешного заброса");
   private static final long хВЫ = 2500L;
   private static final long хВ诶 = 15000L;
   private static final long хВБ = 3000L;
   private static final double хВ西 = 0.12;
   private static final long хВК = 12000L;
   private static final double хВ弟 = 0.0025;
   private static final long хВО = 500L;
   private static final double хВВ = 0.0025;
   private static final long хВЬ = 2500L;
   private static final double хВУ = 2304.0;
   private static final long хВб = 12000L;
   private static final double хВС = 0.8;
   private static final long хВд = 15000L;
   private static final long хВИ = 500L;
   private static final double хВ9 = 2.25;
   private static final double хВк = 2304.0;
   private static final long хВ3 = 400L;
   private static final String хВ衣 = new String("/warp fish");
   private static final long хВХ = 5000L;
   private static final double хВ1 = Double.MAX_VALUE;
   private static final double хВн = Double.MAX_VALUE;

   void ж(long var1) {
      this.field_417__XPcEiANX0eVrBDHX_AkwaqzvvLtKlgRuF_15vwn3l.щ(var1, false);
      this.fishingCycle.reset();
   }

   void р(BotClientWorld botClientWorld, long var2) {
      this.botClientWorld = botClientWorld;
      if (this.Ы != this.botClientWorld.level) {
         boolean var4 = this.Ы != null && this.Ех != null;
         if (this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o != null) {
            this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o.弟ц();
         }

         this.Ы = this.botClientWorld.level;
         this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o = new FishingWorldAdapter(this.botClientWorld);
         this.field_417__XPcEiANX0eVrBDHX_jzzXSWmK6HhYaHox_1b199ea = null;
         this.field_417__XPcEiANX0eVrBDHX_RGPfGa8YgQditi7B_m0h8v8 = null;
         this.Н = null;
         this.Ч = null;
         this.Ех = null;
         this.field_39.clear();
         this.fishingCycle.reset();
         this.х8 = false;
         if (var4) {
            this.ф(var2, хВи);
            return;
         }
      }

      if (!this.х2) {
         this.х2 = true;
         this.ф(var2, хВе);
      } else if (FishingWaterSearch.Н(this.Ех, this.botClientWorld.player.position())) {
         this.ф(var2, хВМ);
      } else if (var2 < this.ан) {
         this.ж(var2);
      } else if (this.botClientWorld.player.containerMenu != this.botClientWorld.player.inventoryMenu) {
         this.ж(var2);
      } else {
         InteractionHand var11 = BotAutoFishing.П(this.botClientWorld);
         if (var11 == null) {
            this.ж(var2);
            if (!this.х6) {
               this.botClientWorld.session.message(хВч);
            }

            this.х6 = true;
         } else {
            this.х6 = false;
            FishingHook var5 = this.botClientWorld.player.fishing;
            if (var5 != null && (var5.isRemoved() || var5.getPlayerOwner() != this.botClientWorld.player)) {
               var5 = null;
            }

            if (var5 == null) {
               this.field_417__FishingHook_11pqplu = null;
            }

            boolean var6 = var5 != null && var5 != this.field_417__FishingHook_11pqplu && !this.х8 && this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o.З(var5);
            if (var6) {
               this.аы = 0L;
               if (this.Ех == null) {
                  this.Ех = this.botClientWorld.player.position();
                  this.botClientWorld.session.debug("AUTOFISH RW confirmed water landing; anchor=" + this.Ех);
               }

               this.field_417__XPcEiANX0eVrBDHX_AkwaqzvvLtKlgRuF_15vwn3l.В(var2);
               this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o.п(var5.position());
               boolean var14 = ((FishingHookAccessor)var5).dimasik$isBiting();
               if (this.fishingCycle.update(var2, var5, var14, true) == FishingCycle.Action.REEL) {
                  this.ш(var11, var2);
               }
            } else if (this.field_417__XPcEiANX0eVrBDHX_AkwaqzvvLtKlgRuF_15vwn3l.щ(var2, true)) {
               this.ф(var2, хВп);
            } else if (var5 != null) {
               if (this.аы == 0L) {
                  this.аы = var2;
               }

               if (var2 - this.аы >= 2500L) {
                  this.ш(var11, var2);
                  if (this.Ч != null) {
                     this.field_39.add(this.Ч);
                  }

                  this.Ч = null;
               }
            } else {
               this.аы = 0L;
               if (this.х8) {
                  this.х8 = false;
                  this.fishingCycle.reset();
                  this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o.弟ц();
               }

               if (var2 >= this.а_) {
                  if (this.field_417__XPcEiANX0eVrBDHX_jzzXSWmK6HhYaHox_1b199ea == null) {
                     this.field_417__XPcEiANX0eVrBDHX_jzzXSWmK6HhYaHox_1b199ea = new FishingWaterSearch.WaterScanQueue(
                        this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o, this.botClientWorld.player.blockPosition(), 32
                     );
                  }

                  this.field_417__XPcEiANX0eVrBDHX_jzzXSWmK6HhYaHox_1b199ea.Х7(128);
                  if (this.field_417__XPcEiANX0eVrBDHX_RGPfGa8YgQditi7B_m0h8v8 == null
                     && !this.field_417__XPcEiANX0eVrBDHX_jzzXSWmK6HhYaHox_1b199ea.Хй().isEmpty()) {
                     this.field_417__XPcEiANX0eVrBDHX_RGPfGa8YgQditi7B_m0h8v8 = this.field_417__XPcEiANX0eVrBDHX_jzzXSWmK6HhYaHox_1b199ea
                        .Хй()
                        .stream()
                        .min(
                           Comparator.comparingDouble(
                              var1x -> var1x.cells()
                                    .stream()
                                    .mapToDouble(var1xx -> var1xx.distSqr(this.botClientWorld.player.blockPosition()))
                                    .min()
                                    .orElse(Double.MAX_VALUE)
                           )
                        )
                        .orElseThrow();
                     this.Н = null;
                     this.Ч = null;
                     this.field_39.clear();
                     this.botClientWorld.input.stop();
                     this.botClientWorld
                        .session
                        .message(
                           "ReallyWorld: водоём "
                              + this.field_417__XPcEiANX0eVrBDHX_RGPfGa8YgQditi7B_m0h8v8.cells().size()
                              + " клеток ("
                              + this.field_417__XPcEiANX0eVrBDHX_RGPfGa8YgQditi7B_m0h8v8.width()
                              + "×"
                              + this.field_417__XPcEiANX0eVrBDHX_RGPfGa8YgQditi7B_m0h8v8.length()
                              + "), глубина точки заброса ≥2. Ищу место на берегу."
                        );
                     this.аI = var2 + 15000L;
                  }

                  if (this.field_417__XPcEiANX0eVrBDHX_RGPfGa8YgQditi7B_m0h8v8 == null) {
                     if (!this.е(var2) && this.field_417__XPcEiANX0eVrBDHX_jzzXSWmK6HhYaHox_1b199ea.е_() && var2 >= this.аI) {
                        this.аI = var2 + 3000L;
                        this.Н = null;
                        this.field_417__XPcEiANX0eVrBDHX_jzzXSWmK6HhYaHox_1b199ea = new FishingWaterSearch.WaterScanQueue(
                           this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o, this.botClientWorld.player.blockPosition(), 48
                        );
                     }
                  } else {
                     if (this.Ч != null) {
                        Vec3 var7 = FishingWaterSearch.Н(
                           this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o, this.field_417__XPcEiANX0eVrBDHX_RGPfGa8YgQditi7B_m0h8v8, this.Ч
                        );
                        boolean var8 = var7 != null && SupportSurfaceGeometry.isNear(this.botClientWorld.player.position(), var7, 0.12);
                        if (var7 != null && (var8 || var2 - this.ау <= 12000L)) {
                           if (!var8) {
                              return;
                           }

                           this.ау = var2;
                           this.botClientWorld.input.stop();
                        } else {
                           this.field_39.add(this.Ч);
                           this.Ч = null;
                           this.botClientWorld.input.stop();
                        }
                     }

                     if ((
                           this.Ч == null
                              || this.botClientWorld.player.onGround() && !(this.botClientWorld.player.getDeltaMovement().horizontalDistanceSqr() >= 0.0025)
                        )
                        && var2 >= this.а0) {
                        this.а0 = var2 + 500L;
                        if (this.Ч != null
                           && this.botClientWorld.player.onGround()
                           && this.botClientWorld.player.getDeltaMovement().horizontalDistanceSqr() < 0.0025) {
                           FishingWaterSearch.CastSolution var12 = FishingWaterSearch.Н(
                              this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o,
                              this.botClientWorld.player.position(),
                              (double)this.botClientWorld.player.getEyeHeight(),
                              this.field_417__XPcEiANX0eVrBDHX_RGPfGa8YgQditi7B_m0h8v8
                           );
                           if (var12 != null) {
                              this.botClientWorld.input.stop();
                              this.botClientWorld.player.setYRot(var12.yaw());
                              this.botClientWorld.player.setXRot(var12.pitch());
                              this.botClientWorld
                                 .session
                                 .sendGamePacket(
                                    new Rot(var12.yaw(), var12.pitch(), this.botClientWorld.player.onGround(), this.botClientWorld.player.horizontalCollision)
                                 );
                              this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o.п(var12.landing());
                              this.botClientWorld.gameMode.useItem(this.botClientWorld.player, var11);
                              this.а_ = var2 + 2500L;
                              this.fishingCycle.reset();
                              this.botClientWorld
                                 .session
                                 .debug("AUTOFISH RW cast yaw=" + var12.yaw() + " pitch=" + var12.pitch() + " predicted=" + var12.landing());
                              return;
                           }
                        }

                        if (this.Ч != null) {
                           this.field_39.add(this.Ч);
                           this.Ч = null;
                        }

                        int var13 = 0;

                        for (BlockPos var9 : this.field_417__XPcEiANX0eVrBDHX_RGPfGa8YgQditi7B_m0h8v8
                           .banks()
                           .stream()
                           .sorted(Comparator.comparingDouble(var1x -> var1x.distSqr(this.botClientWorld.player.blockPosition())))
                           .toList()) {
                           if (!this.field_39.contains(var9) && this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o.п(var9)) {
                              if (++var13 > 4) {
                                 break;
                              }

                              this.field_39.add(var9);
                              if (!(var9.distSqr(this.botClientWorld.player.blockPosition()) > 2304.0) && this.botClientWorld.input.canReach(var9)) {
                                 Vec3 var10 = FishingWaterSearch.Н(
                                    this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o, this.field_417__XPcEiANX0eVrBDHX_RGPfGa8YgQditi7B_m0h8v8, var9
                                 );
                                 if (var10 != null) {
                                    this.Ч = var9;
                                    this.ау = var2;
                                    this.botClientWorld.input.comeFishing(var10);
                                    this.botClientWorld.session.debug("AUTOFISH RW walking shoreline to " + this.Ч + " feet=" + var10);
                                    return;
                                 }
                              }
                           }
                        }

                        if (var2 >= this.аI) {
                           this.field_417__XPcEiANX0eVrBDHX_jzzXSWmK6HhYaHox_1b199ea = new FishingWaterSearch.WaterScanQueue(
                              this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o, this.botClientWorld.player.blockPosition(), 48
                           );
                           this.field_417__XPcEiANX0eVrBDHX_RGPfGa8YgQditi7B_m0h8v8 = null;
                           this.field_39.clear();
                           this.botClientWorld.input.stop();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void ф(long var1, String var3) {
      this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o.弟ц();
      this.botClientWorld.input.stop();
      this.botClientWorld.actions.stopBreaking();
      this.botClientWorld.baritone.cancel();
      this.field_417__FishingHook_11pqplu = this.botClientWorld.player.fishing;
      if (this.field_417__FishingHook_11pqplu != null && this.field_417__FishingHook_11pqplu.getPlayerOwner() == this.botClientWorld.player) {
         InteractionHand var4 = BotAutoFishing.П(this.botClientWorld);
         if (var4 != null) {
            this.botClientWorld.gameMode.useItem(this.botClientWorld.player, var4);
         }
      }

      this.botClientWorld.session.chat(хВ衣);
      this.botClientWorld.session.message("ReallyWorld: /warp fish — " + var3);
      this.Ех = null;
      this.Ч = null;
      this.field_417__XPcEiANX0eVrBDHX_RGPfGa8YgQditi7B_m0h8v8 = null;
      this.Н = null;
      this.field_417__XPcEiANX0eVrBDHX_jzzXSWmK6HhYaHox_1b199ea = null;
      this.field_39.clear();
      this.х8 = false;
      this.аы = 0L;
      this.fishingCycle.reset();
      this.field_417__XPcEiANX0eVrBDHX_AkwaqzvvLtKlgRuF_15vwn3l.Ж诶();
      this.ан = var1 + 5000L;
      this.а_ = this.ан;
      this.а0 = 0L;
   }

   void еЬ() {
      if (this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o != null) {
         this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o.弟ц();
      }

      if (this.botClientWorld != null) {
         this.botClientWorld.input.stop();
      }

      this.fishingCycle.reset();
      this.field_417__XPcEiANX0eVrBDHX_AkwaqzvvLtKlgRuF_15vwn3l.Ж诶();
      this.х2 = false;
      this.botClientWorld = null;
      this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o = null;
      this.Ы = null;
      this.field_417__XPcEiANX0eVrBDHX_jzzXSWmK6HhYaHox_1b199ea = null;
      this.field_417__XPcEiANX0eVrBDHX_RGPfGa8YgQditi7B_m0h8v8 = null;
      this.Н = null;
      this.Ч = null;
      this.Ех = null;
      this.field_39.clear();
      this.х8 = false;
   }

   private void ш(InteractionHand var1, long var2) {
      this.botClientWorld.gameMode.useItem(this.botClientWorld.player, var1);
      this.х8 = true;
      this.аы = var2;
      this.а_ = var2 + 400L;
      this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o.弟ц();
      this.fishingCycle.reset();
   }

   private boolean е(long var1) {
      if (this.Ч != null) {
         if (this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o.п(this.Ч)
            && var1 - this.ау <= 12000L
            && !SupportSurfaceGeometry.isNear(
               this.botClientWorld.player.position(), this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o.А(Vec3.atBottomCenterOf(this.Ч)), 0.8
            )) {
            return true;
         } else {
            this.botClientWorld.input.stop();
            this.Ч = null;
            this.Н = null;
            this.field_417__XPcEiANX0eVrBDHX_jzzXSWmK6HhYaHox_1b199ea = new FishingWaterSearch.WaterScanQueue(
               this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o, this.botClientWorld.player.blockPosition(), 48
            );
            return true;
         }
      } else if (var1 < this.а0) {
         return true;
      } else {
         if (this.Н == null) {
            this.Н = this.field_417__XPcEiANX0eVrBDHX_jzzXSWmK6HhYaHox_1b199ea
               .Х1()
               .stream()
               .filter(var0 -> !var0.banks().isEmpty())
               .min(
                  Comparator.comparingDouble(
                     var1x -> var1x.cells()
                           .stream()
                           .mapToDouble(var1xx -> var1xx.distSqr(this.botClientWorld.player.blockPosition()))
                           .min()
                           .orElse(Double.MAX_VALUE)
                  )
               )
               .orElse(null);
            if (this.Н == null) {
               return false;
            }

            this.аI = var1 + 15000L;
            this.botClientWorld
               .session
               .debug("AUTOFISH RW surveying shoreline: measured=" + this.Н.cells().size() + " extent=" + this.Н.width() + "x" + this.Н.length());
         }

         this.а0 = var1 + 500L;
         int var3 = 0;

         for (BlockPos var5 : this.Н.banks()) {
            if (!this.field_39.contains(var5)
               && this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o.п(var5)
               && !(Vec3.atBottomCenterOf(var5).distanceToSqr(this.botClientWorld.player.position()) < 2.25)) {
               if (++var3 > 4) {
                  break;
               }

               this.field_39.add(var5);
               if (!(var5.distSqr(this.botClientWorld.player.blockPosition()) > 2304.0) && this.botClientWorld.input.canReach(var5)) {
                  this.Ч = var5;
                  this.ау = var1;
                  this.botClientWorld.input.comeFishing(this.field_417__C_4iXh3NmcXkaBdlkK_1ubjr0o.А(Vec3.atBottomCenterOf(this.Ч)));
                  return true;
               }
            }
         }

         return false;
      }
   }
}
