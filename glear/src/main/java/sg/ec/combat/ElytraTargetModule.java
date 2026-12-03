package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public class ElytraTargetModule extends Module {
   private final ModeSetting rotationSetting;
   private final MultiToggleSetting optionsSetting;
   private final ModeSetting overtakeModeSetting;
   private final SliderSetting distanceSetting;
   private final SliderSetting attackDistanceSetting;
   private final SliderSetting predictionTicksSetting;
   private final SliderSetting overtakeAmountSetting;
   private AABB Щ;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private static final String MODULE_NAME = new String("ElytraTarget");
   private static final String MODULE_DESCRIPTION = new String("Наведение и перегон цели на элитрах");
   private static final String йН = new String("Ротация");
   private static final String йЩ = new String("Быстрая");
   private static final String йа = new String("Текущая");
   private static final String йс = new String("Настройки");
   private static final String йх = new String("Перегон");
   private static final String й必 = new String("Проверять наводку перегона");
   private static final String йП = new String("Бить после перегона");
   private static final String йф = new String("Отображать хитбокс");
   private static final String йл = new String("Мод перегона");
   private static final String йД = new String("Обычный");
   private static final String йШ = new String("Умный");
   private static final String йР = new String("Дистанция");
   private static final float йз = 3.0F;
   private static final float йр = 5.0F;
   private static final float йГ = 0.1F;
   private static final String йт = new String("Дистанция перед аттакой");
   private static final float йА = 30.0F;
   private static final float йг = 60.0F;
   private static final String йЖ = new String("Тики предикта");
   private static final float йЭ = 3.0F;
   private static final float йЙ = 20.0F;
   private static final String йФ = new String("Значение перегона");
   private static final float йЮ = 3.7F;
   private static final float йъ = 6.0F;
   private static final float йЛ = 0.1F;
   private static final String йO = new String("Отображать хитбокс");
   private static final double йТ = 255.0;
   private static final String йЧ = new String("Обычный");
   private static final String йв = new String("Отображать хитбокс");
   private static final String йж = new String("Отображать хитбокс");
   private static final String йщ = new String("Перегон");
   private static final String й7 = new String("Проверять наводку перегона");
   private static final String йl = new String("Перегон");
   private static final String йо = new String("Бить после перегона");
   private static final String йЪ = new String("Перегон");
   private static final String йй = new String("Быстрая");
   private static final String йЯ = new String("Перегон");
   private static final String йЦ = new String("Обычный");
   private static final String й4 = new String("Перегон");
   private static final String йя = new String("Умный");
   private static final String й5 = new String("Перегон");
   private static final String йэ = new String("Перегон");
   private static final String й2 = new String("Перегон");

   public boolean Х(LivingEntity var1) {
      Vec3 var2 = this.Ь(var1);
      if (var2 == null) {
         return false;
      } else {
         AABB sx = new AABB(
            var2.x - (double)(var1.getBbWidth() / 2.0F),
            var2.y,
            var2.z - (double)(var1.getBbWidth() / 2.0F),
            var2.x + (double)(var1.getBbWidth() / 2.0F),
            var2.y + (double)var1.getBbHeight(),
            var2.z + (double)(var1.getBbWidth() / 2.0F)
         );
         boolean sxx = !this.optionsSetting.isSelected(йщ)
            || !this.optionsSetting.isSelected(й7)
            || RaycastHelper.Л(sx, new Vector2f(MC.player.getYRot(), MC.player.getXRot()), this.distanceSetting.getValue() * 2.0F);
         boolean sxxx = !this.optionsSetting.isSelected(йl)
            || !this.optionsSetting.isSelected(йо)
            || MC.player.distanceToSqr(var2) <= (double)(this.distanceSetting.getValue() * this.distanceSetting.getValue());
         return sxx && sxxx;
      }
   }

   public MultiToggleSetting getOptionsSetting() {
      return this.optionsSetting;
   }

   public boolean т8() {
      return this.isEnabled() && MC.player != null && MC.player.isFallFlying() && MC.player.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA;
   }

   public void method_30(WorldRenderEvent var1) {
      if (this.Щ != null && this.optionsSetting.isSelected(йO)) {
         WorldGeometryRenderer.drawBox(
            var1.getPoseStack(),
            var1.getBuffers().getBuffer(XrayRenderTypes.LINES),
            var1.getCameraPosition(),
            this.Щ.minX,
            this.Щ.minY,
            this.Щ.minZ,
            this.Щ.maxX,
            this.Щ.maxY,
            this.Щ.maxZ,
            ColorUtils.packArgb(255, 255, 255, 255.0),
            false
         );
      }
   }

   public ElytraTargetModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.rotationSetting = new ModeSetting(йН, new SettingOption(йЩ), new SettingOption(йа));
      this.optionsSetting = new MultiToggleSetting(
         йс,
         new SettingOption(йх, true),
         new SettingOption(й必, true).visibleWhen(this::тИ),
         new SettingOption(йП, false).visibleWhen(this::тЧ),
         new SettingOption(йф, false)
      );
      this.overtakeModeSetting = new ModeSetting(йл, new SettingOption(йД), new SettingOption(йШ)).visibleWhen(() -> this.optionsSetting.isSelected(й5));
      this.distanceSetting = new SliderSetting(йР, 3.0F, 1.0F, 5.0F).withStep(0.1F);
      this.attackDistanceSetting = new SliderSetting(йт, 30.0F, 1.0F, 60.0F).withStep(1.0F);
      this.predictionTicksSetting = new SliderSetting(йЖ, 3.0F, 1.0F, 20.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.optionsSetting.isSelected(й4) && this.overtakeModeSetting.is(йя));
      this.overtakeAmountSetting = new SliderSetting(йФ, 3.7F, 1.0F, 6.0F)
         .withStep(0.1F)
         .visibleWhen(() -> this.optionsSetting.isSelected(йЯ) && this.overtakeModeSetting.is(йЦ));
      this.Щ = null;
      this.playerTickEventListener = this::б诶;
      this.worldRenderEventListener = this::method_30;
      this.addSettings(
         new Setting[]{
            this.rotationSetting, this.optionsSetting, this.overtakeModeSetting, this.distanceSetting, this.attackDistanceSetting, this.predictionTicksSetting
         }
      );
   }

   public boolean тУ() {
      return this.isEnabled()
         && MC.player != null
         && this.rotationSetting.is(йй)
         && MC.player.isFallFlying()
         && MC.player.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA;
   }

   public void б诶(PlayerTickEvent var1) {
      if (DimasikClient.getInstance().getManagers().getModules().getAttackAura().method_420__LivingEntity_2zo57r() == null) {
         this.Щ = null;
      }
   }

   public SliderSetting getAttackDistanceSetting() {
      return this.attackDistanceSetting;
   }

   public Vec3 Ь(LivingEntity var1) {
      LivingEntitySnapshot.MotionState var2 = LivingEntitySnapshot.б(var1, this.predictionTicksSetting.getValue().intValue());
      if (this.overtakeModeSetting.is(йЧ)) {
         Vec3 var3 = LivingEntitySnapshot.Г(var1, this.overtakeAmountSetting.getValue());
         if (this.optionsSetting.isSelected(йв)) {
            this.Щ = this.Д(var1, var3);
         }

         return var3;
      } else if (var2 != null) {
         if (this.optionsSetting.isSelected(йж)) {
            this.Щ = this.Д(var1, var2.method_417__Vec3_1tpvibv());
         }

         return var2.method_417__Vec3_1tpvibv();
      } else {
         return null;
      }
   }

   public SliderSetting getDistanceSetting() {
      return this.distanceSetting;
   }

   private AABB Д(LivingEntity var1, Vec3 var2) {
      return new AABB(
         var2.add((double)(-var1.getBbWidth() / 2.0F), 0.0, (double)(-var1.getBbWidth() / 2.0F)),
         var2.add((double)(var1.getBbWidth() / 2.0F), (double)var1.getBbHeight(), (double)(var1.getBbWidth() / 2.0F))
      );
   }

   public boolean method_416__boolean(LivingEntity var1) {
      return this.isEnabled()
         && MC.player != null
         && var1 != null
         && this.optionsSetting.isSelected(йЪ)
         && MC.player.isFallFlying()
         && MC.player.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA
         && var1.isFallFlying()
         && var1.getItemBySlot(EquipmentSlot.CHEST).getItem() == Items.ELYTRA;
   }

   private boolean тИ() {
      return this.optionsSetting.isSelected(й2);
   }

   private boolean тЧ() {
      return this.optionsSetting.isSelected(йэ);
   }
}
