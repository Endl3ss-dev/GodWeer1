package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemAttributeModifiers.Entry;
import net.minecraft.world.phys.Vec3;

public class SpeedModule extends Module {
   final Map<Entity, Vec3> field_417_416__Map_i9eozg = new HashMap<>();
   private final ModeSetting modeSetting;
   private final SpearLungeController З;
   private final SliderSetting Нз;
   private final SliderSetting dashCountSetting;
   private final SliderSetting dashIntervalSetting;
   private final BooleanSetting preserveHungerSetting;
   private final BooleanSetting preserveSpearSetting;
   private final BooleanSetting ЗЙ;
   private final BooleanSetting autoSwapSetting;
   private final BooleanSetting disableAfterBoostSetting;
   private final BooleanSetting infiniteBoostSetting;
   private long Щ弟;
   private volatile int ф_;
   private double Щъ;
   private double ЩЛ;
   private int ф0;
   private boolean с5;
   private final SliderSetting speedSetting;
   private final SliderSetting secondarySpeedSetting;
   private final SliderSetting holyWorldSpeedSetting;
   private final BooleanSetting autoJumpSetting;
   private final ModeSetting hvhModeSetting;
   private final SliderSetting hvhSpeedSetting;
   private final BooleanSetting hvhDamageBoostSetting;
   private final SliderSetting hvhBoostAmountSetting;
   private final SliderSetting hvhBoostDurationSetting;
   private final SliderSetting vanillaSpeedSetting;
   private int фу;
   private int фI;
   private long ЩО;
   private double ЩO;
   private double ЩТ;
   private boolean сэ;
   private int фы;
   private final EventListener<MovementInputEvent> movementInputEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<PlayerSyncEvent.Post> postListener;
   private final EventListener<LocalPlayerMoveRelativeEvent> localPlayerMoveRelativeEventListener;
   private final EventListener<PlayerMoveEvent> playerMoveEventListener;
   private static final String ЗЭА = new String("Grim73");
   private static final double ЗЭг = 0.01;
   private static final double ЗЭЖ = 0.65;
   private static final double ЗЭЭ = 0.35;
   private static final String MODULE_NAME = new String("Speed");
   private static final String MODULE_DESCRIPTION = new String("Ускоряет скорость передвижения");
   private static final String ЗЭЮ = new String("Мод");
   private static final String ЗЭъ = new String("Grim 72");
   private static final String ЗЭЛ = new String("Grim колиззия");
   private static final String ЗЭO = new String("MetaHvH");
   private static final String ЗЭТ = new String("HVH");
   private static final String ЗЭЧ = new String("Vanila");
   private static final String ЗЭв = new String("Grim73");
   private static final String ЗЭж = new String("Grim73 скорость (блок/тик)");
   private static final float ЗЭщ = 4.3F;
   private static final float ЗЭ7 = 0.1F;
   private static final float ЗЭl = 100.0F;
   private static final float ЗЭо = 0.1F;
   private static final String ЗЭЪ = new String("Рывков в серии");
   private static final float ЗЭй = 4.0F;
   private static final float ЗЭЯ = 8.0F;
   private static final String ЗЭЦ = new String("Интервал рывков");
   private static final float ЗЭ4 = 0.6F;
   private static final float ЗЭя = 3.0F;
   private static final float ЗЭ5 = 0.1F;
   private static final String ЗЭэ = new String("Беречь голод");
   private static final String ЗЭ2 = new String("Беречь копьё");
   private static final String ЗЭ6 = new String("Автопрыжок");
   private static final String ЗЭ8 = new String("Автоматически свапать");
   private static final String ЗЭю = new String("Автовыключение после буста");
   private static final String ЗЭм = new String("Бесконечный буст");
   private static final double ЗЭь = 0.4;
   private static final String ЗЭи = new String("Скорость");
   private static final float ЗЭе = 0.4F;
   private static final float ЗЭМ = 0.1F;
   private static final String ЗЭч = new String("Скорость 2");
   private static final float ЗЭп = 3.4F;
   private static final float ЗЭЫ = 5.0F;
   private static final float ЗЭ诶 = 0.1F;
   private static final String ЗЭБ = new String("HolyWorld скорость");
   private static final float ЗЭ西 = 1.6F;
   private static final float ЗЭК = 0.8F;
   private static final float ЗЭ弟 = 3.0F;
   private static final float ЗЭО = 0.05F;
   private static final String ЗЭВ = new String("Авто прыжок");
   private static final String ЗЭЬ = new String("HVH режим");
   private static final String ЗЭУ = new String("Default");
   private static final String ЗЭб = new String("Custom");
   private static final String ЗЭС = new String("HVH скорость");
   private static final float ЗЭд = 0.2F;
   private static final float ЗЭИ = 0.2F;
   private static final float ЗЭ9 = 1.05F;
   private static final float ЗЭк = 0.01F;
   private static final String ЗЭ3 = new String("HVH буст с дамагом");
   private static final String ЗЭ衣 = new String("HVH значение буста");
   private static final float ЗЭХ = 0.7F;
   private static final float ЗЭ1 = 0.1F;
   private static final float ЗЭн = 5.0F;
   private static final float ЗЭ_ = 0.1F;
   private static final String ЗЭ0 = new String("HVH длительность буста");
   private static final float ЗЭу = 700.0F;
   private static final float ЗЭI = 100.0F;
   private static final float ЗЭы = 2000.0F;
   private static final float ЗЭш = 100.0F;
   private static final String ЗЭц = new String("Vanila скорость");
   private static final float ЗЙЕ = 0.5F;
   private static final float ЗЙЗ = 0.3F;
   private static final float ЗЙН = 0.1F;
   private static final String ЗЙЩ = new String("Grim73");
   private static final String ЗЙа = new String("HVH");
   private static final String ЗЙс = new String("MetaHvH");
   private static final String ЗЙх = new String("Grim колиззия");
   private static final double ЗЙ必 = 0.35;
   private static final double ЗЙП = 0.067;
   private static final double ЗЙф = 5.0;
   private static final double ЗЙл = 0.067;
   private static final String ЗЙД = new String("Custom");
   private static final float ЗЙШ = 0.49665F;
   private static final float ЗЙР = 0.41598004F;
   private static final float ЗЙз = 0.43F;
   private static final float ЗЙр = 0.36F;
   private static final float ЗЙГ = 0.2924F;
   private static final float ЗЙт = 0.24480002F;
   private static final float ЗЙА = 0.835F;
   private static final float ЗЙг = 1.435F;
   private static final float ЗЙЖ = 10.0F;
   private static final float ЗЙЭ = 1.3F;
   private static final String ЗЙЙ = new String("Шар Геракла 2");
   private static final String ЗЙФ = new String("Шар CHAMPION");
   private static final String ЗЙЮ = new String("Шар GOD");
   private static final String ЗЙъ = new String("Талисман Венома");
   private static final String ЗЙЛ = new String("КУБИК-РУБИК");
   private static final double ЗЙO = 3.0;
   private static final double ЗЙТ = 3.5;
   private static final String ЗЙЧ = new String("AttributeModifiers");
   private static final String ЗЙв = new String("AttributeName");
   private static final String ЗЙж = new String("Amount");
   private static final double ЗЙщ = 3.0;
   private static final double ЗЙ7 = 3.5;
   private static final String ЗЙl = new String("minecraft:generic.armor");
   private static final String ЗЙо = new String("minecraft:armor");
   private static final String ЗЙЪ = new String("generic.armor");
   private static final String ЗЙй = new String(":armor");
   private static final String ЗЙЯ = new String(".armor");
   private static final float ЗЙЦ = 0.452154F;
   private static final float ЗЙ4 = 0.520174F;
   private static final float ЗЙя = 0.591416F;
   private static final float ЗЙ5 = 0.358F;
   private static final float ЗЙэ = 0.358F;
   private static final double ЗЙ2 = 20.0;
   private static final float ЗЙ6 = -45.0F;
   private static final float ЗЙ8 = 45.0F;
   private static final float ЗЙю = 45.0F;
   private static final float ЗЙм = -45.0F;
   private static final float ЗЙь = -1.0F;
   private static final float ЗЙи = 90.0F;
   private static final float ЗЙе = 90.0F;
   private static final String ЗЙМ = new String("Vanila");
   private static final double ЗЙч = 1.0E-4;
   private static final double ЗЙп = 0.97;
   private static final double ЗЙЫ = 0.7;
   private static final double ЗЙ诶 = 0.02;
   private static final double ЗЙБ = 0.08;
   private static final String ЗЙ西 = new String("Grim 72");
   private static final String ЗЙК = new String("HolyWorld");
   private static final String ЗЙ弟 = new String("Grim 72");
   private static final double ЗЙО = 0.03;
   private static final double ЗЙВ = 0.03;
   private static final double ЗЙЬ = 0.085;
   private static final double ЗЙУ = 0.03;
   private static final double ЗЙб = -0.08;
   private static final String ЗЙС = new String("Grim73");
   private static final String ЗЙд = new String("Grim73");
   private static final double ЗЙИ = 1.0E9;
   private static final double ЗЙ9 = 0.05;
   private static final String ЗЙк = new String("Grim 72");
   private static final String ЗЙ3 = new String("HolyWorld");
   private static final String ЗЙ衣 = new String("Grim 72");
   private static final String ЗЙХ = new String("Grim73");
   private static final String ЗЙ1 = new String("HVH");
   private static final String ЗЙн = new String("Grim 72");
   private static final String ЗЙ_ = new String("HolyWorld");
   private static final String ЗЙ0 = new String("Grim 72");
   private static final String ЗЙу = new String("HolyWorld");
   private static final String ЗЙI = new String("Vanila");
   private static final String ЗЙы = new String("HVH");
   private static final String ЗЙш = new String("HVH");
   private static final String ЗЙц = new String("HVH");
   private static final String ЗФЕ = new String("HVH");
   private static final String ЗФЗ = new String("Custom");
   private static final String ЗФН = new String("HVH");
   private static final String ЗФЩ = new String("MetaHvH");
   private static final String ЗФа = new String("HolyWorld");
   private static final String ЗФс = new String("Grim 72");
   private static final String ЗФх = new String("Grim 72");
   private static final String ЗФ必 = new String("Grim73");
   private static final String ЗФП = new String("Grim73");
   private static final String ЗФф = new String("Grim73");
   private static final String ЗФл = new String("Grim73");
   private static final String ЗФД = new String("Grim73");
   private static final String ЗФШ = new String("Grim73");
   private static final String ЗФР = new String("Grim73");
   private static final String ЗФз = new String("Grim73");
   private static final String ЗФр = new String("Grim73");

   private double[] method_37(double var1) {
      float var3 = MC.player.zza;
      float sx = MC.player.xxa;
      float sxx = MC.player.getYRot();
      if (var3 != 0.0F) {
         if (sx > 0.0F) {
            sxx += var3 > 0.0F ? -45.0F : 45.0F;
         } else if (sx < 0.0F) {
            sxx += var3 > 0.0F ? 45.0F : -45.0F;
         }

         sx = 0.0F;
         if (var3 > 0.0F) {
            var3 = 1.0F;
         } else if (var3 < 0.0F) {
            var3 = -1.0F;
         }
      }

      double sxxx = Math.sin(Math.toRadians((double)(sxx + 90.0F)));
      double sxxxx = Math.cos(Math.toRadians((double)(sxx + 90.0F)));
      double sxxxxx = (double)var3 * var1 * sxxxx + (double)sx * var1 * sxxx;
      double sxxxxxx = (double)var3 * var1 * sxxx - (double)sx * var1 * sxxxx;
      return new double[]{sxxxxx, sxxxxxx};
   }

   private boolean ЗМ() {
      return MC.player == null
         || !this.modeSetting.is(ЗЙ0) && !this.modeSetting.is(ЗЙу)
         || MC.level == null
         || MC.getConnection() == null
         || !FlightMovementHelper.method_37_42d()
         || MC.player.isPassenger()
         || MC.player.getAbilities().flying;
   }

   public void шУ() {
      if (this.isEnabled() && this.modeSetting.is(ЗЭА) && this.с5 && MC.player != null) {
         double var1 = (MC.player.getDeltaMovement().horizontalDistance() - this.ЩЛ) / (double)Math.max(1, this.ф0);
         if (var1 > 0.01 && Double.isFinite(var1)) {
            this.Щъ = this.Щъ * 0.65 + var1 * 0.35;
         }

         this.с5 = false;
      }
   }

   private boolean ЖЬ(String var1) {
      return var1.contains(ЗЙЙ) || var1.contains(ЗЙФ) || var1.contains(ЗЙЮ) || var1.contains(ЗЙъ) || var1.contains(ЗЙЛ);
   }

   public void Ц(MovementInputEvent var1) {
      if (this.modeSetting.is(ЗЙС)) {
         if (this.ф_ == 0 && this.ЗЮ() && var1.getForwardImpulse() > 0.0F && !var1.isSneaking()) {
            var1.setSprinting(true);
            if (this.ЗЙ.getValue()) {
               var1.setJumping(true);
            }
         }

         this.З.Ъ(var1);
      }
   }

   private boolean ЗС() {
      ItemStack var1 = MC.player.getItemBySlot(EquipmentSlot.HEAD);
      if (!var1.isEmpty() && var1.is(Items.PLAYER_HEAD)) {
         ItemAttributeModifiers var2 = (ItemAttributeModifiers)var1.get(DataComponents.ATTRIBUTE_MODIFIERS);
         if (var2 != null) {
            for (Entry var4 : var2.modifiers()) {
               if (this.ЖВ(var4.attribute().unwrapKey().map(var0 -> var0.identifier().toString()).orElse(""))) {
                  double var5 = var4.modifier().amount();
                  if (var5 == 3.0 || var5 == 3.5) {
                     return true;
                  }
               }
            }
         }

         CustomData var11 = (CustomData)var1.get(DataComponents.CUSTOM_DATA);
         if (var11 == null) {
            return false;
         } else {
            Optional<ListTag> var12 = var11.copyTag().getList(ЗЙЧ);
            if (var12.isEmpty()) {
               return false;
            } else {
               for (Tag var6 : var12.get()) {
                  if (var6 instanceof CompoundTag var7) {
                     String var8 = var7.getString(ЗЙв).orElse("");
                     double var9 = var7.getDouble(ЗЙж).orElse(0.0);
                     if (this.ЖВ(var8) && (var9 == 3.0 || var9 == 3.5)) {
                        return true;
                     }
                  }
               }

               return false;
            }
         }
      } else {
         return false;
      }
   }

   public void Ф(PlayerSyncEvent.Post var1) {
      if (this.ЗМ() && this.modeSetting.is(ЗЙк)) {
         this.шч();
      } else if (this.modeSetting.is(ЗЙ3)) {
         this.шЛ();
      } else if (this.modeSetting.is(ЗЙ衣) && this.фу % 2 == 0) {
         Жа(this.speedSetting.getValue());
         MC.getConnection().send(new ServerboundPlayerCommandPacket(MC.player, Action.START_FALL_FLYING));
         MC.getConnection().send(new ServerboundPlayerCommandPacket(MC.player, Action.START_FALL_FLYING));
      }
   }

   public void method_37(LocalPlayerMoveRelativeEvent var1) {
      if (this.ЗМ() && this.modeSetting.is(ЗЙ西)) {
         this.шч();
      } else if (this.modeSetting.is(ЗЙК)) {
         this.шР();
      } else if (this.modeSetting.is(ЗЙ弟)) {
         Жа(this.secondarySpeedSetting.getValue());
         if (this.фу > 3) {
            double var2 = 0.03;
            if (this.фу % 2 == 0) {
               MC.player.setDeltaMovement(MC.player.getDeltaMovement().add(0.0, 0.03, 0.0));
               var2 = MC.player.onGround() ? 0.085 : 0.03;
            }

            double var4 = Math.toRadians(FlightMovementHelper.Н(false));
            double var6 = FlightMovementHelper.method_37__doubleArray1()[0];
            double var8 = FlightMovementHelper.method_37__doubleArray1()[1];
            MC.player.setDeltaMovement(MC.player.getDeltaMovement().add(var6 * var2, 0.0, var8 * var2));
         }

         this.фу++;
      }
   }

   private int OГ() {
      for (int var1 = 0; var1 < 9; var1++) {
         if (MC.player.getInventory().getItem(var1).is(Items.ELYTRA)) {
            return var1;
         }
      }

      return -1;
   }

   @Override
   public void onEnable() {
      this.З.жЯ();
      this.Щ弟 = 0L;
      this.ф_ = 0;
      this.шч();
   }

   private void шП() {
      if (MC.player != null && MC.level != null && !MC.player.getAbilities().flying && !MC.player.isFallFlying()) {
         MobEffectInstance var2 = MC.player.getEffect(MobEffects.SPEED);
         MobEffectInstance var3 = MC.player.getEffect(MobEffects.SLOWNESS);
         String var4 = MC.player.getOffhandItem().getHoverName().getString();
         boolean var5 = this.ЖЬ(var4);
         float var1;
         if (this.hvhModeSetting.is(ЗЙД)) {
            var1 = this.hvhSpeedSetting.getValue();
         } else if (var2 != null && var2.getAmplifier() == 2) {
            var1 = var5 ? 0.49665F : 0.41598004F;
         } else if (var2 != null && var2.getAmplifier() == 1) {
            var1 = var5 ? 0.43F : 0.36F;
         } else {
            var1 = var5 ? 0.2924F : 0.24480002F;
         }

         if (var3 != null) {
            var1 *= 0.835F;
         }

         if (!MC.player.onGround()) {
            var1 *= 1.435F;
         }

         if (this.hvhDamageBoostSetting.getValue() && System.currentTimeMillis() - this.ЩО <= this.hvhBoostDurationSetting.getValue().longValue()) {
            var1 += this.hvhBoostAmountSetting.getValue() / 10.0F;
         }

         if (this.ЗС()) {
            var1 /= 1.3F;
         }

         FlightMovementHelper.Э((double)var1);
      }
   }

   public static void Жа(float var0) {
      TickRateScale.setBaseScale(var0);
   }

   private void шч() {
      this.ши();
      this.фу = 0;
      this.фы = 0;
      this.сэ = false;
      Жа(1.0F);
   }

   public void ЖУ(PlayerTickEvent var1) {
      if (this.modeSetting.is(ЗЙЩ)) {
         Жа(1.0F);
         this.З.жь();
         if (this.З.Щ(this.autoSwapSetting.getValue())) {
            if (this.ф_ > 0) {
               this.ф_--;
            } else {
               this.ш4();
            }
         }
      } else {
         this.З.жЯ();
         if (this.modeSetting.is(ЗЙа)) {
            this.шП();
         } else if (this.modeSetting.is(ЗЙс)) {
            this.ш必();
         } else if (this.modeSetting.is(ЗЙх) && MC.player != null && MC.level != null && FlightMovementHelper.method_37_42d()) {
            double var2 = 0.35;
            List<Entity> var4 = MC.level
               .getEntities(MC.player, MC.player.getBoundingBox().inflate(var2), var0 -> var0.isAlive() && (var0 instanceof Player || var0 instanceof Boat));
            if (!var4.isEmpty()) {
               double var5 = 0.067;

               for (Entity var8 : var4) {
                  if (var8 instanceof Player) {
                     double var9 = this.Ы(var8);
                     if (var9 >= 5.0) {
                        var5 = 0.067;
                        break;
                     }
                  }
               }

               double[] var11 = this.method_37(var5);
               MC.player.push(var11[0], 0.0, var11[1]);
            }
         }
      }
   }

   private boolean ЗЮ() {
      return MC.player != null
         && MC.level != null
         && MC.getConnection() != null
         && MC.gui.screen() == null
         && MC.player.isAlive()
         && !MC.player.isInWater()
         && !MC.player.isInLava()
         && !MC.player.isFallFlying()
         && !MC.player.isPassenger()
         && !MC.player.getAbilities().flying
         && !MC.player.isUsingItem();
   }

   private boolean З弟() {
      return MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA) || this.OГ() != -1;
   }

   private void ше() {
      this.фы = 0;
      this.ши();
   }

   public SpeedModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.modeSetting = new ModeSetting(
         ЗЭЮ, new SettingOption(ЗЭъ), new SettingOption(ЗЭЛ), new SettingOption(ЗЭO), new SettingOption(ЗЭТ), new SettingOption(ЗЭЧ), new SettingOption(ЗЭв)
      );
      this.З = new SpearLungeController();
      this.Нз = new SliderSetting(ЗЭж, 4.3F, 0.1F, 100.0F).withStep(0.1F).visibleWhen(() -> this.modeSetting.is(ЗФр));
      this.dashCountSetting = new SliderSetting(ЗЭЪ, 4.0F, 1.0F, 8.0F).withStep(1.0F).visibleWhen(() -> this.modeSetting.is(ЗФз));
      this.dashIntervalSetting = new SliderSetting(ЗЭЦ, 2.0F, 0.6F, 3.0F).withStep(0.1F).visibleWhen(() -> this.modeSetting.is(ЗФР));
      this.preserveHungerSetting = new BooleanSetting(ЗЭэ, true).visibleWhen(() -> this.modeSetting.is(ЗФШ));
      this.preserveSpearSetting = new BooleanSetting(ЗЭ2, true).visibleWhen(() -> this.modeSetting.is(ЗФД));
      this.ЗЙ = new BooleanSetting(ЗЭ6, true).visibleWhen(() -> this.modeSetting.is(ЗФл));
      this.autoSwapSetting = new BooleanSetting(ЗЭ8, false).visibleWhen(() -> this.modeSetting.is(ЗФф));
      this.disableAfterBoostSetting = new BooleanSetting(ЗЭю, false).visibleWhen(() -> this.modeSetting.is(ЗФП));
      this.infiniteBoostSetting = new BooleanSetting(ЗЭм, false).visibleWhen(() -> this.modeSetting.is(ЗФ必));
      this.Щъ = 0.4;
      this.speedSetting = new SliderSetting(ЗЭи, 0.4F, 0.0F, 2.0F).withStep(0.1F).visibleWhen(() -> this.modeSetting.is(ЗФх));
      this.secondarySpeedSetting = new SliderSetting(ЗЭч, 3.4F, 1.0F, 5.0F).withStep(0.1F).visibleWhen(() -> this.modeSetting.is(ЗФс));
      this.holyWorldSpeedSetting = new SliderSetting(ЗЭБ, 1.6F, 0.8F, 3.0F).withStep(0.05F).visibleWhen(() -> this.modeSetting.is(ЗФа));
      this.autoJumpSetting = new BooleanSetting(ЗЭВ, true).visibleWhen(() -> this.modeSetting.is(ЗФЩ));
      this.hvhModeSetting = new ModeSetting(ЗЭЬ, new SettingOption(ЗЭУ), new SettingOption(ЗЭб)).visibleWhen(() -> this.modeSetting.is(ЗФН));
      this.hvhSpeedSetting = new SliderSetting(ЗЭС, 0.2F, 0.2F, 1.05F)
         .withStep(0.01F)
         .visibleWhen(() -> this.modeSetting.is(ЗФЕ) && this.hvhModeSetting.is(ЗФЗ));
      this.hvhDamageBoostSetting = new BooleanSetting(ЗЭ3, false).visibleWhen(() -> this.modeSetting.is(ЗЙц));
      this.hvhBoostAmountSetting = new SliderSetting(ЗЭ衣, 0.7F, 0.1F, 5.0F)
         .withStep(0.1F)
         .visibleWhen(() -> this.modeSetting.is(ЗЙш) && this.hvhDamageBoostSetting.getValue());
      this.hvhBoostDurationSetting = new SliderSetting(ЗЭ0, 700.0F, 100.0F, 2000.0F)
         .withStep(100.0F)
         .visibleWhen(() -> this.modeSetting.is(ЗЙы) && this.hvhDamageBoostSetting.getValue());
      this.vanillaSpeedSetting = new SliderSetting(ЗЭц, 0.5F, 0.3F, 2.0F).withStep(0.1F).visibleWhen(() -> this.modeSetting.is(ЗЙI));
      this.фI = -1;
      this.movementInputEventListener = this::Ц;
      this.playerTickEventListener = this::ЖУ;
      this.packetReceiveEventListener = this::И;
      this.postListener = this::Ф;
      this.localPlayerMoveRelativeEventListener = this::method_37;
      this.playerMoveEventListener = this::ш;
      this.addSettings(
         new Setting[]{
            this.modeSetting,
            this.speedSetting,
            this.secondarySpeedSetting,
            this.holyWorldSpeedSetting,
            this.autoJumpSetting,
            this.hvhModeSetting,
            this.hvhSpeedSetting,
            this.hvhDamageBoostSetting,
            this.hvhBoostAmountSetting,
            this.hvhBoostDurationSetting,
            this.vanillaSpeedSetting
         }
      );
      this.addSettings(
         new Setting[]{
            this.autoSwapSetting,
            this.disableAfterBoostSetting,
            this.Нз,
            this.dashCountSetting,
            this.dashIntervalSetting,
            this.preserveHungerSetting,
            this.preserveSpearSetting,
            this.ЗЙ,
            this.infiniteBoostSetting
         }
      );
   }

   private boolean ЖВ(String var1) {
      String var2 = var1 == null ? "" : var1.toLowerCase(Locale.ROOT);
      return var2.equals(ЗЙl) || var2.equals(ЗЙо) || var2.equals(ЗЙЪ) || var2.endsWith(ЗЙй) || var2.endsWith(ЗЙЯ);
   }

   @Override
   public void onDisable() {
      this.З.жЯ();
      this.Щ弟 = 0L;
      this.ф_ = 0;
      this.шч();
   }

   private void ш必() {
      if (MC.player != null && MC.level != null && !MC.player.getAbilities().flying) {
         MobEffectInstance var2 = MC.player.getEffect(MobEffects.SPEED);
         float var1;
         if (var2 != null) {
            if (var2.getAmplifier() == 0) {
               var1 = 0.452154F;
            } else if (var2.getAmplifier() == 1) {
               var1 = 0.520174F;
            } else if (var2.getAmplifier() >= 2) {
               var1 = 0.591416F;
            } else {
               var1 = 0.358F;
            }
         } else {
            var1 = 0.358F;
         }

         if (!MC.player.isFallFlying() && !MC.player.isInWater() && !MC.player.isEyeInFluid(FluidTags.WATER) && !MC.player.onGround()) {
            FlightMovementHelper.Р((double)var1);
         }

         if (this.autoJumpSetting.getValue() && FlightMovementHelper.method_37_42d() && MC.player.onGround() && !MC.options.keyJump.isDown()) {
            MC.player.jumpFromGround();
         }
      }
   }

   private void ш4() {
      if (this.isEnabled()
         && this.modeSetting.is(ЗЙд)
         && !SpearFlightModule.д必()
         && this.ф_ <= 0
         && this.ЗЮ()
         && this.З.method_43a__boolean()
         && !(MC.player.getDeltaMovement().horizontalDistance() >= (double)this.Нз.getValue().floatValue())) {
         int var1 = this.З.Щ(Math.round(this.dashCountSetting.getValue()), this.preserveHungerSetting.getValue(), this.preserveSpearSetting.getValue());
         if (var1 > 0) {
            long var2 = System.nanoTime();
            if (this.infiniteBoostSetting.getValue()
               || this.Щ弟 == 0L
               || var2 - this.Щ弟 >= (long)((double)this.dashIntervalSetting.getValue().floatValue() * 1.0E9)) {
               double var4 = Math.max(this.З.method_5f__double(), this.Щъ);
               double var6 = (double)this.Нз.getValue().floatValue() - MC.player.getDeltaMovement().horizontalDistance();
               if (!(var6 < var4)) {
                  var1 = Math.min(var1, Math.max(1, (int)Math.floor(var6 / Math.max(0.05, var4))));
                  int var8 = this.З.method_33__int();
                  if (!this.З.Щ(var8, this::ш4)) {
                     this.ЩЛ = MC.player.getDeltaMovement().horizontalDistance();
                     this.ф0 = var1;
                     if (this.З.Щ(var8, var1, null)) {
                        this.Щ弟 = var2;
                        this.с5 = true;
                        if (this.disableAfterBoostSetting.getValue()) {
                           this.disable();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void шЛ() {
      if (this.Зм() && !MC.player.isFallFlying() && !MC.player.onGround() && !(MC.player.getDeltaMovement().y >= 0.0) && this.фы <= 0) {
         int var1 = this.OГ();
         if (MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
            MC.getConnection().send(new ServerboundPlayerCommandPacket(MC.player, Action.START_FALL_FLYING));
            this.фы = 4;
         } else if (var1 != -1) {
            if (this.фI == -1) {
               this.фI = MC.player.getInventory().getSelectedSlot();
            }

            if (MC.player.getInventory().getSelectedSlot() != var1) {
               MC.player.getInventory().setSelectedSlot(var1);
            } else {
               MC.getConnection()
                  .send(
                     new ServerboundPlayerActionPacket(
                        net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ZERO, Direction.DOWN
                     )
                  );
               MC.getConnection().send(new ServerboundPlayerCommandPacket(MC.player, Action.START_FALL_FLYING));
               MC.getConnection()
                  .send(
                     new ServerboundPlayerActionPacket(
                        net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ZERO, Direction.DOWN
                     )
                  );
               this.ши();
               this.фы = 4;
            }
         }
      }
   }

   public void И(PacketReceiveEvent var1) {
      if (this.modeSetting.is(ЗЙХ) && var1.getPacket() instanceof ClientboundPlayerPositionPacket) {
         this.ф_ = 6;
      }

      if (this.modeSetting.is(ЗЙ1)
         && this.hvhDamageBoostSetting.getValue()
         && var1.getPacket() instanceof ClientboundSetEntityMotionPacket var2
         && MC.player != null
         && var2.id() == MC.player.getId()) {
         this.ЩО = System.currentTimeMillis();
      }

      if (!this.ЗМ() && var1.getPacket() instanceof ClientboundPlayerPositionPacket) {
         if (this.modeSetting.is(ЗЙн)) {
            if (this.фу % 2 == 1) {
               this.фу++;
            }

            Жа(1.0F);
         } else if (this.modeSetting.is(ЗЙ_)) {
            this.фы = 5;
            this.ши();
         }
      }
   }

   private boolean Зм() {
      return MC.player != null
         && MC.level != null
         && MC.getConnection() != null
         && FlightMovementHelper.method_37_42d()
         && !MC.player.isPassenger()
         && !MC.player.getAbilities().flying
         && this.З弟();
   }

   private void шР() {
      if (!this.Зм()) {
         this.ше();
      } else {
         if (this.фы > 0) {
            this.фы--;
         }

         if (MC.player.isFallFlying()) {
            Vec3 var1 = MC.player.getViewVector(1.0F);
            double var2 = (double)this.holyWorldSpeedSetting.getValue().floatValue();
            MC.player.setDeltaMovement(var1.x * var2, Math.min(var1.y * var2, -0.08), var1.z * var2);
         }
      }
   }

   private void ши() {
      if (this.фI != -1 && MC.player != null) {
         MC.player.getInventory().setSelectedSlot(this.фI);
      }

      this.фI = -1;
   }

   private void ш(PlayerMoveEvent var1) {
      if (this.modeSetting.is(ЗЙМ) && MC.player != null && MC.level != null) {
         if (!MC.player.getAbilities().flying && !MC.player.isFallFlying() && !MC.player.isPassenger()) {
            Vec3 var2 = var1.getMovement();
            if (!FlightMovementHelper.method_37_42d()) {
               this.сэ = false;
               if (MC.player.onGround()) {
                  var1.setMovement(new Vec3(0.0, var2.y, 0.0));
               }
            } else {
               double var3 = FlightMovementHelper.Н(true);
               double var5 = (double)this.vanillaSpeedSetting.getValue().floatValue();
               double var7 = -Math.sin(var3);
               double var9 = Math.cos(var3);
               double var11 = var7 * var5;
               double var13 = var9 * var5;
               boolean var15 = MC.player.isInWater() || MC.player.isInLava();
               if (!MC.player.onGround() || var15) {
                  double var16 = this.сэ ? this.ЩO : var2.x;
                  double var18 = this.сэ ? this.ЩТ : var2.z;
                  double var20 = Math.hypot(var16, var18);
                  double var22 = var20 < 1.0E-4 ? 1.0 : (var16 * var7 + var18 * var9) / var20;
                  double var24 = var15 ? 0.97 : 0.7;
                  double var26 = var15 ? 0.02 : 0.08;
                  if (var22 < var24) {
                     double var28 = var11 - var16;
                     double var30 = var13 - var18;
                     double var32 = Math.hypot(var28, var30);
                     if (var32 > var26) {
                        var11 = var16 + var28 / var32 * var26;
                        var13 = var18 + var30 / var32 * var26;
                     }
                  }
               }

               this.сэ = true;
               this.ЩO = var11;
               this.ЩТ = var13;
               MC.player.setDeltaMovement(var11, MC.player.getDeltaMovement().y, var13);
               var1.setMovement(new Vec3(var11, var2.y, var13));
            }
         } else {
            this.сэ = false;
         }
      }
   }

   private double Ы(Entity var1) {
      Vec3 var2 = var1.position();
      Vec3 var3 = this.field_417_416__Map_i9eozg.put(var1, var2);
      if (var3 == null) {
         return 0.0;
      } else {
         double var4 = var2.x - var3.x;
         double var6 = var2.z - var3.z;
         return Math.sqrt(var4 * var4 + var6 * var6) * 20.0;
      }
   }
}
