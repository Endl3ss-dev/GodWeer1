package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemAttributeModifiers.Entry;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

public class JesusModule extends Module {
   private final ModeSetting modeSetting;
   private final LilyPadPredictionController З;
   private final EventListener<PacketSendEvent> packetSendEventListener;
   private final EventListener<MovementInputEvent> movementInputEventListener;
   private final MultiToggleSetting extrasSetting;
   private final SliderSetting boostIntervalSetting;
   private final SliderSetting autoBoostStrengthSetting;
   private final SliderSetting boostDurationSetting;
   private final SliderSetting ЕЕ;
   private long Зо;
   private long ЗЪ;
   private float аА;
   private long Зй;
   private boolean НЮ;
   private Boolean Н;
   private long ЗЯ;
   private float аг;
   private float аЖ;
   private int а4;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PlayerMoveEvent> playerMoveEventListener;
   private final EventListener<PlayerSyncEvent> playerSyncEventListener;
   private static final String MODULE_NAME = new String("Jesus");
   private static final String MODULE_DESCRIPTION = new String("Ходьба по воде");
   private static final String ЕгГ = new String("Mode");
   private static final String Егт = new String("MetaHvH");
   private static final String ЕгА = new String("ReallyWorld");
   private static final String Егг = new String("Дополнения");
   private static final String ЕгЖ = new String("Авто буст");
   private static final String ЕгЭ = new String("Интервал бустов");
   private static final float ЕгЙ = 1200.0F;
   private static final float ЕгФ = 800.0F;
   private static final float ЕгЮ = 2000.0F;
   private static final float Егъ = 50.0F;
   private static final String ЕгЛ = new String("Сила авто буста");
   private static final float ЕгO = 0.1F;
   private static final float ЕгТ = 0.05F;
   private static final float ЕгЧ = 1.5F;
   private static final float Егв = 0.01F;
   private static final String Егж = new String("Длительность буста");
   private static final float Егщ = 300.0F;
   private static final float Ег7 = 200.0F;
   private static final float Егl = 1000.0F;
   private static final float Его = 50.0F;
   private static final String ЕгЪ = new String("Антифлаг");
   private static final float Егй = 4000.0F;
   private static final float ЕгЯ = 2000.0F;
   private static final float ЕгЦ = 15000.0F;
   private static final float Ег4 = 500.0F;
   private static final String Егя = new String("minecraft:generic.armor");
   private static final String Ег5 = new String("minecraft:armor");
   private static final String Егэ = new String("generic.armor");
   private static final double Ег2 = 3.5;
   private static final String Ег6 = new String("minecraft:generic.armor_toughness");
   private static final String Ег8 = new String("minecraft:armor_toughness");
   private static final String Егю = new String("generic.armor_toughness");
   private static final double Егм = 3.0;
   private static final String Егь = new String("minecraft:generic.attack_damage");
   private static final String Еги = new String("minecraft:attack_damage");
   private static final String Еге = new String("generic.attack_damage");
   private static final double ЕгМ = 3.0;
   private static final String Егч = new String("minecraft:generic.movement_speed");
   private static final String Егп = new String("minecraft:movement_speed");
   private static final String ЕгЫ = new String("generic.movement_speed");
   private static final double Ег诶 = 0.1;
   private static final String ЕгБ = new String("minecraft:generic.movement_speed");
   private static final String Ег西 = new String("minecraft:movement_speed");
   private static final String ЕгК = new String("generic.movement_speed");
   private static final float Ег弟 = 2.1F;
   private static final long ЕгО = 30L;
   private static final float ЕгВ = 0.36F;
   private static final float ЕгЬ = 0.2F;
   private static final float ЕгУ = 0.15F;
   private static final float Егб = 1.25F;
   private static final float ЕгС = 0.8F;
   private static final String Егд = new String("Авто буст");
   private static final long ЕгИ = 1500L;
   private static final double Ег9 = 0.25;
   private static final long Егк = 30L;
   private static final float Ег3 = 0.25F;
   private static final float Ег衣 = 0.9445F;
   private static final float ЕгХ = 1.012F;
   private static final float Ег1 = 0.595F;
   private static final float Егн = 0.2F;
   private static final float Ег_ = 0.15F;
   private static final float Ег0 = 1.25F;
   private static final String Егу = new String("ReallyWorld");
   private static final String ЕгI = new String("ReallyWorld");
   private static final String Егы = new String("MetaHvH");
   private static final double Егш = -0.01;
   private static final String Егц = new String("ReallyWorld");
   private static final String ЕЖЕ = new String("MetaHvH");
   private static final double ЕЖЗ = 0.3F;
   private static final String ЕЖН = new String("ReallyWorld");
   private static final String ЕЖЩ = new String("MetaHvH");
   private static final double ЕЖа = -0.01;
   private static final String ЕЖс = new String("AttributeModifiers");
   private static final String ЕЖх = new String("AttributeName");
   private static final String ЕЖ必 = new String("Amount");
   private static final String ЕЖП = new String("Operation");
   private static final String ЕЖф = new String("MetaHvH");
   private static final String ЕЖл = new String("Авто буст");
   private static final String ЕЖД = new String("MetaHvH");
   private static final String ЕЖШ = new String("Авто буст");
   private static final String ЕЖР = new String("MetaHvH");
   private static final String ЕЖз = new String("Авто буст");
   private static final String ЕЖр = new String("MetaHvH");
   private static final String ЕЖГ = new String("Авто буст");
   private static final String ЕЖт = new String("MetaHvH");
   private static final String ЕЖА = new String("ReallyWorld");
   private static final String ЕЖг = new String("ReallyWorld");

   private boolean method_33(long var1) {
      long var3 = this.ЕЕ.getValue().longValue();
      return var3 > 0L && var1 - this.Зй < var3;
   }

   private float method_39(Holder<MobEffect> var1, float var2) {
      MobEffectInstance var3 = MC.player.getEffect(var1);
      return var3 != null ? var2 * (float)(var3.getAmplifier() + 1) : 0.0F;
   }

   private void Ж(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null) {
         if (this.modeSetting.is(ЕгI)) {
            this.诶(false);
            this.ят();
         } else {
            this.З.method_30_42b();
            if (this.юа()) {
               boolean var2 = this.юш() && this.modeSetting.is(Егы) && this.юУ() && !MC.player.isSwimming();
               if (var2) {
                  this.яи();
                  this.с(-0.01);
               }

               this.诶(var2);
            }
         }
      }
   }

   private void я(PlayerMoveEvent var1) {
      if (this.modeSetting.is(Егц)) {
         this.З.method_30(var1);
      } else if (MC.player != null && MC.level != null && this.юш() && this.modeSetting.is(ЕЖЕ) && this.юУ() && !MC.player.isSwimming()) {
         double var2 = this.method_412__double();
         if (var2 == 0.3F && !this.юЦ()) {
            this.method_39(var1, 0.0, 0.0);
         }

         this.method_39(var1, var2);
      }
   }

   private void Щ(PlayerSyncEvent var1) {
      if (this.modeSetting.is(ЕЖН)) {
         this.З.Х(var1);
      } else if (MC.player != null && MC.level != null) {
         boolean var2 = this.юш() && this.modeSetting.is(ЕЖЩ) && this.юУ() && !MC.player.isSwimming();
         if (var2) {
            this.яи();
            this.с(-0.01);
         }

         this.诶(var2);
      }
   }

   private void method_39(CompoundTag var1, List<JesusModule.AttributeModifier> var2) {
      Optional var3 = var1.getList(ЕЖс);
      if (!var3.isEmpty()) {
         for (Tag var5 : (ListTag)var3.get()) {
            if (var5 instanceof CompoundTag var6) {
               String var7 = var6.getString(ЕЖх).orElse("");
               double var8 = var6.getDouble(ЕЖ必).orElse(0.0);
               int var10 = var6.getInt(ЕЖП).orElse(0);
               var2.add(new JesusModule.AttributeModifier(var7, var8, var10));
            }
         }
      }
   }

   private void Е(PacketReceiveEvent var1) {
      if (this.modeSetting.is(Егу)) {
         this.З.method_30(var1.getPacket());
      }

      if (MC.player != null && var1.getPacket() instanceof ClientboundPlayerPositionPacket) {
         this.Зй = System.currentTimeMillis();
         this.аА = 0.0F;
         this.а4 = 5;
         this.НЮ = true;
      }
   }

   private boolean юУ() {
      MobEffectInstance var1 = MC.player.getEffect(MobEffects.SLOWNESS);
      int var2 = var1 != null ? var1.getAmplifier() + 1 : 0;
      return var2 < 4;
   }

   private List<JesusModule.AttributeModifier> method_39(ItemStack var1) {
      ArrayList var2 = new ArrayList();
      if (var1 != null && !var1.isEmpty()) {
         ItemAttributeModifiers var3 = (ItemAttributeModifiers)var1.get(DataComponents.ATTRIBUTE_MODIFIERS);
         if (var3 != null) {
            for (Entry var5 : var3.modifiers()) {
               String var6 = var5.attribute().unwrapKey().map(var0 -> var0.identifier().toString()).orElse("");
               var2.add(new JesusModule.AttributeModifier(var6, var5.modifier().amount(), this.method_39(var5.modifier().operation())));
            }
         }

         CustomData var7 = (CustomData)var1.get(DataComponents.CUSTOM_DATA);
         if (var7 != null) {
            this.method_39(var7.copyTag(), var2);
         }

         return var2;
      } else {
         return var2;
      }
   }

   private void method_39(PlayerMoveEvent var1, double var2) {
      if (!FlightMovementHelper.method_37_42d()) {
         this.method_39(var1, 0.0, 0.0);
      } else {
         FlightMovementHelper.Э(var2);
         Vec3 var4 = MC.player.getDeltaMovement();
         this.method_39(var1, var4.x, var4.z);
      }
   }

   private float КO() {
      ItemStack var1 = MC.player.getItemBySlot(EquipmentSlot.HEAD);
      if (var1 != null && !var1.isEmpty()) {
         for (JesusModule.AttributeModifier var3 : this.method_39(var1)) {
            if (var3.is(ЕгБ, Ег西, ЕгК) && var3.amount() < 0.0) {
               return (float)Math.abs(var3.amount());
            }
         }

         return 0.0F;
      } else {
         return 0.0F;
      }
   }

   private boolean юш() {
      BlockPos var1 = MC.player.blockPosition();
      return MC.level.getBlockState(var1).is(Blocks.WATER);
   }

   private boolean юЦ() {
      return MC.player.hasEffect(MobEffects.DOLPHINS_GRACE);
   }

   private boolean юа() {
      ItemStack var1 = MC.player.getItemBySlot(EquipmentSlot.FEET);
      return var1 != null && !var1.isEmpty();
   }

   private int method_39(Operation var1) {
      return switch (var1) {
         case ADD_VALUE -> 0;
         case ADD_MULTIPLIED_BASE -> 1;
         case ADD_MULTIPLIED_TOTAL -> 2;
         default -> throw new MatchException(null, null);
      };
   }

   private void яи() {
      if (!this.extrasSetting.isSelected(Егд) || this.юЦ()) {
         this.аА = 0.0F;
      } else if (this.а4 <= 0) {
         long var1 = System.currentTimeMillis();
         if (this.method_33(var1)) {
            this.аА = 0.0F;
         } else {
            long var3 = this.НЮ ? 1500L : this.boostIntervalSetting.getValue().longValue();
            if (var1 - this.Зо >= var3) {
               this.Зо = var1;
               this.ЗЪ = var1 + this.boostDurationSetting.getValue().longValue();
               this.аА = this.autoBoostStrengthSetting.getValue();
               this.НЮ = false;
            }

            if (this.ЗЪ > 0L && var1 >= this.ЗЪ) {
               this.аА = 0.0F;
            }
         }
      }
   }

   public JesusModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.modeSetting = new ModeSetting(ЕгГ, new SettingOption(Егт), new SettingOption(ЕгА));
      this.З = new LilyPadPredictionController();
      this.packetSendEventListener = var1 -> {
         if (this.modeSetting.is(ЕЖг) && this.З.вЧ()) {
            OffhandUsePacketRepeater.С(var1);
         }
      };
      this.movementInputEventListener = var1 -> {
         if (this.modeSetting.is(ЕЖА) && MC.player != null && MC.gui.screen() == null && var1.getForwardImpulse() > 0.0F && !var1.isSneaking()) {
            var1.setSprinting(true);
         }
      };
      this.extrasSetting = new MultiToggleSetting(Егг, new SettingOption(ЕгЖ, false)).visibleWhen(() -> this.modeSetting.is(ЕЖт));
      this.boostIntervalSetting = new SliderSetting(ЕгЭ, 1200.0F, 800.0F, 2000.0F)
         .withStep(50.0F)
         .visibleWhen(() -> this.modeSetting.is(ЕЖр) && this.extrasSetting.isSelected(ЕЖГ));
      this.autoBoostStrengthSetting = new SliderSetting(ЕгЛ, 0.1F, 0.05F, 1.5F)
         .withStep(0.01F)
         .visibleWhen(() -> this.modeSetting.is(ЕЖР) && this.extrasSetting.isSelected(ЕЖз));
      this.boostDurationSetting = new SliderSetting(Егж, 300.0F, 200.0F, 1000.0F)
         .withStep(50.0F)
         .visibleWhen(() -> this.modeSetting.is(ЕЖД) && this.extrasSetting.isSelected(ЕЖШ));
      this.ЕЕ = new SliderSetting(ЕгЪ, 4000.0F, 2000.0F, 15000.0F)
         .withStep(500.0F)
         .visibleWhen(() -> this.modeSetting.is(ЕЖф) && this.extrasSetting.isSelected(ЕЖл));
      this.packetReceiveEventListener = this::Е;
      this.playerTickEventListener = this::Ж;
      this.playerMoveEventListener = this::я;
      this.playerSyncEventListener = this::Щ;
      this.addSettings(
         new Setting[]{this.modeSetting, this.extrasSetting, this.autoBoostStrengthSetting, this.boostDurationSetting, this.boostIntervalSetting, this.ЕЕ}
      );
   }

   private double method_412__double() {
      long var1 = System.currentTimeMillis();
      if (this.method_33(var1)) {
         return (double)this.Кх();
      } else if (this.а4 > 0) {
         this.а4--;
         return 0.25;
      } else {
         this.яи();
         if (this.юЦ()) {
            return (double)this.Кх();
         } else {
            if (var1 - this.ЗЯ >= 30L) {
               this.аг = this.К诶();
               this.аЖ = this.КO();
               this.ЗЯ = var1;
            }

            float var3 = 0.25F;
            if (var1 < this.ЗЪ) {
               float var4 = this.аА;
               MobEffectInstance var5 = MC.player.getEffect(MobEffects.SPEED);
               if (var5 != null && var5.getAmplifier() >= 2) {
                  var4 *= 0.9445F;
               }

               var4 *= 1.012F + this.аг * 0.595F;
               var4 += var4 * this.method_39(MobEffects.SPEED, 0.2F);
               var4 -= var4 * this.method_39(MobEffects.SLOWNESS, 0.15F);
               var4 -= var4 * this.аЖ * 1.25F;
               return (double)(var3 + var4);
            } else {
               return (double)var3;
            }
         }
      }
   }

   private void method_39(PlayerMoveEvent var1, double var2, double var4) {
      Vec3 var6 = MC.player.getDeltaMovement();
      MC.player.setDeltaMovement(var2, var6.y, var4);
      Vec3 var7 = var1.getMovement();
      var1.setMovement(new Vec3(var2, var7.y, var4));
   }

   private float К诶() {
      ItemStack var1 = MC.player.getOffhandItem();
      if (var1.isEmpty()) {
         return 0.0F;
      } else {
         for (JesusModule.AttributeModifier var3 : this.method_39(var1)) {
            if (var3.is(Егч, Егп, ЕгЫ)) {
               return switch (var3.operation()) {
                  case 0 -> (float)(var3.amount() / 0.1);
                  case 1, 2 -> (float)var3.amount();
                  default -> 0.0F;
               };
            }
         }

         return 0.0F;
      }
   }

   private boolean Т(ItemStack var1) {
      if (var1 != null && !var1.isEmpty() && var1.is(Items.PLAYER_HEAD)) {
         boolean var2 = false;
         boolean var3 = false;
         boolean var4 = false;

         for (JesusModule.AttributeModifier var6 : this.method_39(var1)) {
            if (var6.is(Егя, Ег5, Егэ) && var6.amount() == 3.5) {
               var2 = true;
            }

            if (var6.is(Ег6, Ег8, Егю) && var6.amount() == 3.0) {
               var3 = true;
            }

            if (var6.is(Егь, Еги, Еге) && var6.amount() == 3.0) {
               var4 = true;
            }
         }

         return var2 && var3 && var4;
      } else {
         return false;
      }
   }

   private void с(double var1) {
      Vec3 var3 = MC.player.getDeltaMovement();
      MC.player.setDeltaMovement(var3.x, var1, var3.z);
   }

   private float Кх() {
      if (this.юЦ()) {
         return 2.1F;
      } else {
         long var1 = System.currentTimeMillis();
         if (var1 - this.ЗЯ >= 30L) {
            this.аг = this.К诶();
            this.аЖ = this.КO();
            this.ЗЯ = var1;
         }

         float var3 = 0.36F;
         var3 *= 1.0F + this.аг;
         var3 += var3 * this.method_39(MobEffects.SPEED, 0.2F);
         var3 -= var3 * this.method_39(MobEffects.SLOWNESS, 0.15F);
         var3 -= var3 * this.аЖ * 1.25F;
         if (this.аА == 0.0F) {
            ItemStack var4 = MC.player.getItemBySlot(EquipmentSlot.HEAD);
            if (this.Т(var4)) {
               var3 *= 0.8F;
            }
         }

         return var3;
      }
   }

   @Override
   public void onDisable() {
      this.З.method_30_42b();
      this.诶(false);
      this.аА = 0.0F;
      this.ЗЯ = 0L;
      this.аг = 0.0F;
      this.аЖ = 0.0F;
      super.onDisable();
   }

   public int КМ() {
      return this.З.method_4f__int();
   }

   private void 诶(boolean var1) {
      if (MC.options == null) {
         this.Н = null;
      } else if (var1) {
         if (this.Н == null) {
            this.Н = MC.options.keyJump.isDown();
         }

         MC.options.keyJump.setDown(true);
      } else if (this.Н != null) {
         MC.options.keyJump.setDown(this.Н);
         this.Н = null;
      }
   }

   private void ят() {
      this.З.method_30_34();
   }

   private static record AttributeModifier(String name, double amount, int operation) {
      boolean is(String... var1) {
         String var2 = this.name == null ? "" : this.name.toLowerCase(Locale.ROOT);

         for (String sx : var1) {
            String sxx = sx.toLowerCase(Locale.ROOT);
            if (var2.equals(sxx) || var2.endsWith(":" + sxx) || var2.endsWith("." + sxx)) {
               return true;
            }
         }

         return false;
      }
   }
}
