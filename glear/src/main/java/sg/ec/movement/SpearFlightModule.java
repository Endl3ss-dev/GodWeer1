package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

public final class SpearFlightModule extends Module {
   private static SpearFlightModule field_41d__SpearFlightModule_l7lgfn;
   private int л9 = -1;
   private int лк;
   private Object е;
   private Object М;
   private long аъ;
   private Vec3 ЕЩ;
   private final ModeSetting modeSetting;
   private final SliderSetting speedBlocksPerTickSetting;
   private int л3;
   private final SliderSetting dashCountSetting;
   private final SliderSetting dashIntervalSetting;
   private final SliderSetting riseSetting;
   private final BooleanSetting autoSwapSetting;
   private final BooleanSetting takeTotemSetting;
   private final OffhandItemSession а;
   private boolean хЙ;
   private boolean хФ;
   private final BooleanSetting З4;
   private boolean хЮ;
   private long аЛ;
   private final BooleanSetting fastAccelerationSetting;
   private final BooleanSetting elytraPursuitSetting;
   private final BooleanSetting autoTakeoffSetting;
   private final BooleanSetting preserveHungerSetting;
   private final BooleanSetting preserveSpearSetting;
   private final SpearLungeController field_41d__ORZHaRpt0hBX1OVX_1wm30lm;
   private Object ч;
   private Object п;
   private LivingEntity Г;
   private long аO;
   private boolean хъ;
   private boolean хЛ;
   private double ал;
   private double аД;
   private int л衣;
   private int лХ;
   private int л1;
   private String фЭ;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<MovementInputEvent> movementInputEventListener;
   private static final String MODULE_NAME = new String("SpearFlight");
   private static final String MODULE_DESCRIPTION = new String("Полёт с копьём с Рывком");
   private static final String Ы9 = new String("Режим");
   private static final String Ык = new String("Мотион");
   private static final String Ы3 = new String("Элитры");
   private static final String Ы衣 = new String("Скорость (блок/тик)");
   private static final float ЫХ = 4.3F;
   private static final float Ы1 = 0.1F;
   private static final float Ын = 100.0F;
   private static final float Ы_ = 0.1F;
   private static final String Ы0 = new String("Рывков в серии");
   private static final float Ыу = 8.0F;
   private static final float ЫI = 8.0F;
   private static final String Ыы = new String("Интервал рывков");
   private static final float Ыш = 3.0F;
   private static final float Ыц = 0.6F;
   private static final float 诶Е = 5.0F;
   private static final float 诶З = 0.1F;
   private static final String 诶Н = new String("Подъём");
   private static final float 诶Щ = 0.05F;
   private static final float 诶а = 0.05F;
   private static final String 诶с = new String("Автоматически свапать");
   private static final String 诶х = new String("Брать тотем");
   private static final String 诶必 = new String("вайт сын шлюхи");
   private static final String 诶П = new String("Ускоренный набор скорости");
   private static final String 诶ф = new String("Догонять на элитрах");
   private static final String 诶л = new String("Автовзлёт");
   private static final String 诶Д = new String("Беречь голод");
   private static final String 诶Ш = new String("Беречь копьё");
   private static final double 诶Р = 8.0;
   private static final String 诶з = new String("Ожидание");
   private static final String 诶р = new String("Нужен тотем и свободный инвентарь для свапа");
   private static final String 诶Г = new String("Для повторного буста нужен свободный слот");
   private static final long 诶т = 150L;
   private static final long 诶А = 1000000L;
   private static final String 诶г = new String("Подготовка рывка");
   private static final double 诶Ж = 20.0;
   private static final double 诶Э = 20.0;
   private static final double 诶Й = 30.0;
   private static final long 诶Ф = 1200000000L;
   private static final String 诶Ю = new String("Разгон");
   private static final String 诶ъ = new String("Рывок отменён");
   private static final String 诶Л = new String("Нужно копьё с Рывком в хотбаре");
   private static final String 诶O = new String("Элитры");
   private static final String 诶Т = new String("Нужны элитры");
   private static final String 诶Ч = new String("Взлёт");
   private static final String 诶в = new String("Элитры");
   private static final String 诶ж = new String("Элитры");
   private static final String 诶щ = new String("Ожидание планирования");
   private static final double 诶7 = 0.15;
   private static final double 诶l = 1.0E9;
   private static final String 诶о = new String("Элитры");
   private static final String 诶Ъ = new String("Элитры");
   private static final String 诶й = new String("Нужно копьё с Рывком и еда");
   private static final String 诶Я = new String("Мотион");
   private static final String 诶Ц = new String("Заверши планирование");
   private static final double 诶4 = 20.0;
   private static final double 诶я = 20.0;
   private static final double 诶5 = 2000.0;
   private static final String 诶э = new String("Элитры");
   private static final float 诶2 = 512.0F;
   private static final String 诶6 = new String("Нет цели на элитрах");
   private static final double 诶8 = 0.3;
   private static final double 诶ю = 0.5;
   private static final double 诶м = 2000.0;
   private static final double 诶ь = 20.0;
   private static final double 诶и = 1.8;
   private static final double 诶е = 120.0;
   private static final double 诶М = 5.0;
   private static final double 诶ч = 20.0;
   private static final double 诶п = 20.0;
   private static final String 诶Ы = new String("Элитры");
   private static final String 诶诶 = new String("Скорость набрана");
   private static final String 诶Б = new String("Элитры");
   private static final String 诶西 = new String("Разгон");
   private static final long 诶К = 1200000000L;
   private static final long 诶弟 = 1000000000L;
   private static final double 诶О = 20.0;
   private static final double 诶В = 0.65;
   private static final double 诶Ь = 0.5;
   private static final double 诶У = 100.0;
   private static final double 诶б = 0.35;
   private static final String 诶С = new String("Мотион");
   private static final long 诶д = 1000000000L;
   private static final double 诶И = 0.05;
   private static final double 诶9 = 20.0;
   private static final double 诶к = 30.0;
   private static final double 诶3 = 30.0;
   private static final long 诶衣 = 2000000000L;
   private static final String 诶Х = new String("Ожидание");
   private static final String 诶1 = new String("Выключен");
   private static final String 诶н = new String("Элитры");
   private static final String 诶_ = new String("Откат сервера");
   private static final String 诶0 = new String("Элитры");
   private static final String 诶у = new String("Мотион");

   public static boolean д必() {
      return field_41d__SpearFlightModule_l7lgfn != null && field_41d__SpearFlightModule_l7lgfn.isEnabled();
   }

   private void method_32_897f() {
      if (this.л9 >= 0) {
         if (this.е == MC.player
            && this.М == MC.level
            && MC.player != null
            && MC.gameMode != null
            && MC.player.containerMenu == MC.player.inventoryMenu
            && MC.player.inventoryMenu.getCarried().isEmpty()
            && MC.player.getItemBySlot(EquipmentSlot.CHEST).isEmpty()
            && MC.player.inventoryMenu.getSlot(this.л9).getItem().is(Items.ELYTRA)) {
            MC.gameMode.handleContainerInput(0, this.л9, 0, ContainerInput.QUICK_MOVE, MC.player);
         }

         this.л9 = -1;
         this.ЕЩ = null;
         this.е = this.М = null;
      }
   }

   private void method_32_426() {
      if (this.а.а9()) {
         if (this.takeTotemSetting.getValue() && MC.player != null && this.ч == MC.player && this.п == MC.level) {
            double var1 = MC.player.getDeltaMovement().horizontalDistance() * 20.0;
            if (this.хЙ && var1 >= 30.0) {
               this.хФ = true;
            }

            if (this.хЙ && (this.хФ && var1 < 30.0 || !this.хФ && System.nanoTime() - this.аO > 2000000000L)) {
               this.а.Рй();
               this.хЙ = this.хФ = false;
            }
         } else {
            this.а.Рй();
            this.хЙ = this.хФ = false;
         }
      }
   }

   public static void й(ClientPacketListener var0, int var1) {
      SpearFlightModule var2 = field_41d__SpearFlightModule_l7lgfn;
      if (var2 != null && var2.isEnabled() && MC.player != null && var0 == MC.getConnection() && var1 == MC.player.getId()) {
         if (var2.хЛ && System.nanoTime() - var2.аO < 1000000000L) {
            double var3 = (MC.player.getDeltaMovement().length() * 20.0 - var2.аД) / (double)Math.max(1, var2.л衣);
            if (var3 > 0.0 && Double.isFinite(var3)) {
               var2.ал = var2.ал * 0.65 + Mth.clamp(var3, 0.5, 100.0) * 0.35;
            }

            var2.хЛ = false;
         }

         if (var2.modeSetting.is(诶С) && var2.хъ) {
            var2.хъ = false;
            if (System.nanoTime() - var2.аO <= 1000000000L) {
               Vec3 var6 = MC.player.getDeltaMovement();
               double var4 = var6.horizontalDistance() * (double)var2.riseSetting.getValue().floatValue();
               if (var4 > 0.05) {
                  MC.player.setDeltaMovement(var6.x, Math.max(var6.y, var4), var6.z);
               }

               if (var2.хЮ) {
                  var2.disable();
               }
            }
         } else if (var2.хЮ) {
            var2.disable();
         }
      }
   }

   @Override
   public void onDisable() {
      this.а.Рй();
      this.хЙ = this.хФ = false;
      this.method_32_897f();
      if (MC.player != null && MC.level != null && this.дг()) {
         this.method_32_447();
      }

      this.хЮ = false;
      this.field_41d__ORZHaRpt0hBX1OVX_1wm30lm.жЯ();
      this.Г = null;
      this.ч = this.п = null;
      this.хЛ = this.хъ = false;
      this.фЭ = 诶1;
   }

   private boolean дг() {
      return MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
   }

   private boolean дх() {
      if (this.л9 < 0) {
         return false;
      } else if (this.е == MC.player && this.М == MC.level && MC.player != null) {
         if (System.nanoTime() < this.аъ) {
            return true;
         } else if (MC.player.containerMenu != MC.player.inventoryMenu || !MC.player.inventoryMenu.getCarried().isEmpty()) {
            return true;
         } else if (!MC.player.getItemBySlot(EquipmentSlot.CHEST).isEmpty()) {
            this.method_32_897f();
            return true;
         } else {
            int var1 = this.field_41d__ORZHaRpt0hBX1OVX_1wm30lm.Щ(this.лк, true, true);
            boolean var2 = var1 > 0 && this.Ф(this.field_41d__ORZHaRpt0hBX1OVX_1wm30lm.method_33__int(), var1, this.ЕЩ, false, System.nanoTime());
            this.хъ = false;
            this.method_32_897f();
            this.method_32_30();
            if (var2 && this.хЮ) {
               this.аЛ = System.nanoTime() + 1200000000L;
            }

            this.фЭ = var2 ? 诶Ю : 诶ъ;
            return true;
         }
      } else {
         this.л9 = -1;
         this.ЕЩ = null;
         return false;
      }
   }

   private void method_32_429() {
      this.method_32_426();
      if (this.ч != MC.player || this.п != MC.level) {
         this.field_41d__ORZHaRpt0hBX1OVX_1wm30lm.жЯ();
         this.Г = null;
         this.аO = 0L;
         this.хЛ = this.хъ = false;
         this.ч = MC.player;
         this.п = MC.level;
         this.л3 = -100;
      }

      this.field_41d__ORZHaRpt0hBX1OVX_1wm30lm.жь();
      if (!this.дх()) {
         if (!this.field_41d__ORZHaRpt0hBX1OVX_1wm30lm.Щ(this.autoSwapSetting.getValue())) {
            this.фЭ = 诶Л;
         } else if (this.хЮ) {
            if (System.nanoTime() >= this.аЛ) {
               this.disable();
            }
         } else if (this.дз()) {
            if (this.modeSetting.is(诶O) && !this.дг()) {
               this.фЭ = 诶Т;
            } else if (MC.player.onGround()) {
               this.фЭ = 诶Ч;
            } else if (this.лХ > 0) {
               this.лХ--;
               if (this.modeSetting.is(诶в) && this.autoTakeoffSetting.getValue()) {
                  this.method_32_447();
               }
            } else if (this.modeSetting.is(诶ж) && !MC.player.isFallFlying() && !this.autoTakeoffSetting.getValue()) {
               this.фЭ = 诶щ;
            } else {
               long var1 = System.nanoTime();
               double var3 = this.fastAccelerationSetting.getValue()
                  ? Math.min((double)this.dashIntervalSetting.getValue().floatValue(), 0.15)
                  : (double)this.dashIntervalSetting.getValue().floatValue();
               if (this.аO == 0L || var1 - this.аO >= (long)(var3 * 1.0E9)) {
                  int var5 = this.йГ();
                  if (var5 <= 0) {
                     if (this.modeSetting.is(诶Ъ) && this.autoTakeoffSetting.getValue()) {
                        this.method_32_447();
                     }

                     this.фЭ = 诶й;
                  } else if (this.modeSetting.is(诶Я) && MC.player.isFallFlying()) {
                     this.фЭ = 诶Ц;
                  } else {
                     double var6 = MC.player.getDeltaMovement().length() * 20.0;
                     double var8 = Math.min(
                        (double)this.speedBlocksPerTickSetting.getValue().floatValue() * 20.0,
                        this.fastAccelerationSetting.getValue() ? 2000.0 : Double.POSITIVE_INFINITY
                     );
                     Vec3 var10 = null;
                     if (this.elytraPursuitSetting.getValue() && this.modeSetting.is(诶э)) {
                        AttackAuraModule var11 = DimasikClient.getInstance().getManagers().getModules().getAttackAura();
                        LivingEntity var12 = var11.method_420__LivingEntity_2zo57r();
                        if (var12 != null && var12.isFallFlying()) {
                           this.Г = var12;
                        }

                        if (this.Г != null && (!this.Г.isAlive() || this.Г.isRemoved() || this.Г.level() != MC.level || MC.player.distanceTo(this.Г) > 512.0F)) {
                           this.Г = null;
                        }

                        if (this.Г == null) {
                           this.фЭ = 诶6;
                           return;
                        }

                        Vec3 var13 = this.Г.getDeltaMovement();
                        PlayerInfo var14 = MC.getConnection().getPlayerInfo(MC.player.getUUID());
                        double var15 = 0.3 + (var14 == null ? 0.0 : Math.min(0.5, (double)var14.getLatency() / 2000.0));
                        double var17 = MC.player.getEyePosition().distanceTo(this.Г.getEyePosition());
                        var8 = Math.min(var8, var13.length() * 20.0 + Mth.clamp((var17 - 1.8) / var15, 0.0, 120.0));
                        var10 = this.Г.getEyePosition().add(var13.scale(Math.min(5.0, var15 * 20.0)));
                     }

                     if (Double.isFinite(var8)) {
                        double var19 = Math.max(this.ал, this.field_41d__ORZHaRpt0hBX1OVX_1wm30lm.method_5f__double() * 20.0);
                        double var21 = var8 - var6;
                        if (var21 < Math.max(1.0, var19)) {
                           if (this.modeSetting.is(诶Ы) && this.autoTakeoffSetting.getValue()) {
                              this.method_32_447();
                           }

                           this.фЭ = 诶诶;
                           return;
                        }

                        var5 = Math.min(var5, Math.max(1, (int)Math.floor(var21 / Math.max(1.0, var19))));
                     }

                     int var20 = this.field_41d__ORZHaRpt0hBX1OVX_1wm30lm.method_33__int();
                     if (!this.field_41d__ORZHaRpt0hBX1OVX_1wm30lm.Щ(var20, () -> {
                        if (this.isEnabled()) {
                           this.method_32_429();
                        }
                     })) {
                        if (!this.й(var20, var5, var10, this.modeSetting.is(诶Б), var1)) {
                           if (!this.хЙ) {
                              this.а.Рй();
                           }
                        } else {
                           this.фЭ = 诶西;
                           if (this.З4.getValue()) {
                              this.хЮ = true;
                              this.аЛ = System.nanoTime() + 1200000000L;
                           }
                        }
                     }
                  }
               } else if (this.modeSetting.is(诶о) && this.autoTakeoffSetting.getValue()) {
                  this.method_32_447();
               }
            }
         }
      }
   }

   private boolean Ф(int var1, int var2, Vec3 var3, boolean var4, long var5) {
      this.аO = var5;
      this.хъ = !var4;
      this.аД = MC.player.getDeltaMovement().length() * 20.0;
      this.л衣 = var2;
      this.хЛ = true;
      boolean var7 = this.field_41d__ORZHaRpt0hBX1OVX_1wm30lm.Щ(var1, var2, var3);
      if (var7 && this.а.а9()) {
         this.хЙ = true;
         this.хФ = MC.player.getDeltaMovement().horizontalDistance() * 20.0 >= 30.0;
      }

      if (var4) {
         this.method_32_30();
      }

      if (!var7) {
         this.аO = 0L;
         this.хъ = false;
      }

      return var7;
   }

   public int йК() {
      return this.л1;
   }

   public String ф_() {
      return this.фЭ;
   }

   private boolean й(int var1, int var2, Vec3 var3, boolean var4, long var5) {
      if (this.takeTotemSetting.getValue() && !this.а.Р(var0 -> var0.is(Items.TOTEM_OF_UNDYING))) {
         this.фЭ = 诶р;
         return false;
      } else if (!var4 || !MC.player.isFallFlying()) {
         return this.Ф(var1, var2, var3, var4, var5);
      } else if (MC.player.containerMenu == MC.player.inventoryMenu && MC.player.inventoryMenu.getCarried().isEmpty()) {
         boolean[] var7 = new boolean[36];

         for (int var8 = 0; var8 < 36; var8++) {
            var7[var8] = MC.player.getInventory().getItem(var8).isEmpty();
         }

         MC.gameMode.handleContainerInput(0, 6, 0, ContainerInput.QUICK_MOVE, MC.player);
         if (this.дг()) {
            this.фЭ = 诶Г;
            return false;
         } else {
            byte var10 = -1;

            for (int var9 = 0; var9 < 36; var9++) {
               if (var7[var9] && MC.player.getInventory().getItem(var9).is(Items.ELYTRA)) {
                  var10 = (byte)(var9 < 9 ? var9 + 36 : var9);
                  break;
               }
            }

            if (var10 < 0) {
               return false;
            } else {
               this.е = MC.player;
               this.М = MC.level;
               this.л9 = var10;
               this.лк = var2;
               this.ЕЩ = var3;
               MC.player.stopFallFlying();
               PlayerInfo var11 = MC.getConnection().getPlayerInfo(MC.player.getUUID());
               this.аъ = var5 + (150L + (long)(var11 == null ? 0 : Math.min(1000, var11.getLatency()))) * 1000000L;
               this.фЭ = 诶г;
               return true;
            }
         }
      } else {
         return false;
      }
   }

   @Override
   public void onEnable() {
      this.а.Рй();
      this.хЙ = this.хФ = false;
      this.хЮ = false;
      this.field_41d__ORZHaRpt0hBX1OVX_1wm30lm.жЯ();
      this.аO = 0L;
      this.л3 = -100;
      this.хъ = false;
      this.лХ = this.л1 = 0;
      this.фЭ = 诶Х;
   }

   private void method_32_30() {
      if (this.дг()
         && !MC.player.onGround()
         && !MC.player.isInWater()
         && this.л3 != MC.player.tickCount
         && !MC.player.isFallFlying()
         && MC.player.tryToStartFallFlying()) {
         this.л3 = MC.player.tickCount;
         MC.getConnection().send(new ServerboundPlayerCommandPacket(MC.player, Action.START_FALL_FLYING));
      }
   }

   private boolean дз() {
      return MC.player != null
         && MC.level != null
         && MC.getConnection() != null
         && MC.gui.screen() == null
         && MC.player.isAlive()
         && !MC.player.isPassenger()
         && !MC.player.getAbilities().flying
         && !MC.player.isInWater()
         && !MC.player.isInLava()
         && !MC.player.isUsingItem();
   }

   public SpearFlightModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.modeSetting = new ModeSetting(Ы9, new SettingOption(Ык), new SettingOption(Ы3));
      this.speedBlocksPerTickSetting = new SliderSetting(Ы衣, 4.3F, 0.1F, 100.0F).withStep(0.1F);
      this.л3 = -100;
      this.dashCountSetting = new SliderSetting(Ы0, 8.0F, 1.0F, 8.0F).withStep(1.0F);
      this.dashIntervalSetting = new SliderSetting(Ыы, 3.0F, 0.6F, 5.0F).withStep(0.1F);
      this.riseSetting = new SliderSetting(诶Н, 1.0F, 0.05F, 1.0F).withStep(0.05F).visibleWhen(() -> this.modeSetting.is(诶у));
      this.autoSwapSetting = new BooleanSetting(诶с, false);
      this.takeTotemSetting = new BooleanSetting(诶х, false);
      this.а = new OffhandItemSession();
      this.З4 = new BooleanSetting(诶必, false);
      this.fastAccelerationSetting = new BooleanSetting(诶П, false);
      this.elytraPursuitSetting = new BooleanSetting(诶ф, false).visibleWhen(() -> this.modeSetting.is(诶0));
      this.autoTakeoffSetting = new BooleanSetting(诶л, true);
      this.preserveHungerSetting = new BooleanSetting(诶Д, true);
      this.preserveSpearSetting = new BooleanSetting(诶Ш, true);
      this.field_41d__ORZHaRpt0hBX1OVX_1wm30lm = new SpearLungeController();
      this.ал = 8.0;
      this.фЭ = 诶з;
      this.playerTickEventListener = var1 -> this.method_32_429();
      this.packetReceiveEventListener = var1 -> {
         if (var1.getPacket() instanceof ClientboundPlayerPositionPacket) {
            this.лХ = 6;
            this.л1++;
            this.хъ = false;
            this.фЭ = 诶_;
         }
      };
      this.movementInputEventListener = var1 -> {
         if (this.дз() && !this.хЮ && this.autoTakeoffSetting.getValue() && MC.player.onGround() && this.йГ() > 0 && (!this.modeSetting.is(诶н) || this.дг())) {
            var1.setJumping(true);
         }

         this.field_41d__ORZHaRpt0hBX1OVX_1wm30lm.Ъ(var1);
      };
      field_41d__SpearFlightModule_l7lgfn = this;
      this.addSettings(
         new Setting[]{
            this.modeSetting,
            this.autoSwapSetting,
            this.takeTotemSetting,
            this.З4,
            this.speedBlocksPerTickSetting,
            this.dashCountSetting,
            this.dashIntervalSetting,
            this.riseSetting,
            this.fastAccelerationSetting,
            this.elytraPursuitSetting,
            this.autoTakeoffSetting,
            this.preserveHungerSetting,
            this.preserveSpearSetting
         }
      );
   }

   private void method_32_447() {
      if (!MC.player.isFallFlying() && !MC.player.onGround() && MC.player.tickCount - this.л3 >= 5 && MC.player.tryToStartFallFlying()) {
         this.л3 = MC.player.tickCount;
         MC.getConnection().send(new ServerboundPlayerCommandPacket(MC.player, Action.START_FALL_FLYING));
      }
   }

   private int йГ() {
      return this.autoSwapSetting.getValue() && this.field_41d__ORZHaRpt0hBX1OVX_1wm30lm.method_432__int() < 0
         ? 0
         : this.field_41d__ORZHaRpt0hBX1OVX_1wm30lm
            .Щ(Math.round(this.dashCountSetting.getValue()), this.preserveHungerSetting.getValue(), this.preserveSpearSetting.getValue());
   }
}
