package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Scoreboard;

public class BetterMinecraftModule extends Module {
   private final SettingLabel с;
   public final BooleanSetting smoothPearlTeleportSetting;
   public final MultiToggleSetting animatedElementsSetting;
   private final SliderSetting perspectiveTransitionDurationSetting;
   private final SettingLabel х;
   public final BooleanSetting chunkAnimationSetting;
   public final SliderSetting chunkAnimationDurationSetting;
   public final ModeSetting chunkDirectionSetting;
   public final ModeSetting chunkInterpolationSetting;
   public final ChunkAnimationController field_417__aRPclqLaEPv3NXl9_4ido7n;
   public final BlockChangeAnimationRenderer blockChangeAnimationRenderer;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final SettingLabel 必;
   public final BooleanSetting customCameraSetting;
   private final SliderSetting cameraDistanceSetting;
   public final SliderSetting cameraOffsetXSetting;
   public final BooleanSetting cameraThroughWallsSetting;
   private final BooleanSetting smoothCameraSetting;
   private final SliderSetting cameraSmoothingSpeedSetting;
   private Entity field_41f__Entity_vffyji;
   private long си;
   private float Шэ;
   private Vec2 Щ;
   private Vec3 Ез;
   private boolean 必O;
   public final MultiToggleSetting modifiedElementsSetting;
   private final SettingLabel field_41f__SettingLabel_1wbuqtv;
   private final BooleanSetting offsetFromPlayerListAndBossbarSetting;
   private final EventListener<HudRenderEvent.Hotbar> hotbarListener;
   private final EventListener<VisualAnimationEvents.Inventory> inventoryListener;
   private final EventListener<VisualAnimationEvents.PlayerList> playerListListener;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private final EventListener<VisualAnimationEvents.Perspective> perspectiveListener;
   private final EventListener<VisualAnimationEvents.HudOffsetQuery> hudOffsetQueryListener;
   private static final float Ш2 = -0.1F;
   private static final float Ш6 = 0.0F;
   private final TimedAnimation ЕЯ;
   private final TimedAnimation ЕЦ;
   private boolean 必Т;
   private boolean 必Ч;
   private static final String MODULE_NAME = new String("Better Minecraft");
   private static final String MODULE_DESCRIPTION = new String("Улучшает майнкрафт");
   private static final String ЕБШ = new String("Анимации");
   private static final String ЕБР = new String("Плавная телепортация пёрлом");
   private static final String ЕБз = new String("Что анимировать");
   private static final String ЕБр = new String("Список игроков");
   private static final String ЕБГ = new String("Инвентарь");
   private static final String ЕБт = new String("Изменение перспективы");
   private static final String ЕБА = new String("Поставка Блоков");
   private static final String ЕБг = new String("Ломание Блоков");
   private static final String ЕБЖ = new String("Длительность смены перспективы");
   private static final float ЕБЭ = 0.2F;
   private static final float ЕБЙ = 0.08F;
   private static final float ЕБФ = 0.45F;
   private static final float ЕБЮ = 0.01F;
   private static final String ЕБъ = new String("Элементы рендера");
   private static final String ЕБЛ = new String("Анимация чанков");
   private static final String ЕБO = new String("Длительность анимации чанков");
   private static final float ЕБТ = 1000.0F;
   private static final float ЕБЧ = 100.0F;
   private static final float ЕБв = 5000.0F;
   private static final float ЕБж = 100.0F;
   private static final String ЕБщ = new String("Направление чанков");
   private static final String ЕБ7 = new String("Снизу");
   private static final String ЕБl = new String("Сверху");
   private static final String ЕБо = new String("От горизонта");
   private static final String ЕБЪ = new String("От игрока");
   private static final String ЕБй = new String("По направлению");
   private static final String ЕБЯ = new String("Интерполяция чанков");
   private static final String ЕБЦ = new String("Linear");
   private static final String ЕБ4 = new String("Quad");
   private static final String ЕБя = new String("Cubic");
   private static final String ЕБ5 = new String("Quart");
   private static final String ЕБэ = new String("Quint");
   private static final String ЕБ2 = new String("Expo");
   private static final String ЕБ6 = new String("Sine");
   private static final String ЕБ8 = new String("Circ");
   private static final String ЕБю = new String("Back");
   private static final String ЕБм = new String("Bounce");
   private static final String ЕБь = new String("Elastic");
   private static final String ЕБи = new String("Камера");
   private static final String ЕБе = new String("Своя камера");
   private static final String ЕБМ = new String("Дистанция камеры");
   private static final float ЕБч = 3.0F;
   private static final float ЕБп = 10.0F;
   private static final float ЕБЫ = 0.5F;
   private static final String ЕБ诶 = new String("Смещение камеры по X");
   private static final float ЕББ = -2.0F;
   private static final float ЕБ西 = 0.05F;
   private static final String ЕБК = new String("Камера сквозь стены");
   private static final String ЕБ弟 = new String("Плавная камера");
   private static final String ЕБО = new String("Скорость плавности камеры");
   private static final float ЕБВ = 8.0F;
   private static final float ЕБЬ = 20.0F;
   private static final String ЕБУ = new String("Что изменять");
   private static final String ЕБб = new String("Хотбар");
   private static final String ЕБС = new String("HUD");
   private static final String ЕБд = new String("Сдвиг от таба и боссбара");
   private static final float ЕБИ = 5.0F;
   private static final float ЕБ9 = 12.0F;
   private static final double ЕБк = 1.0E9;
   private static final double ЕБ3 = 0.1;
   private static final double ЕБ衣 = 256.0;
   private static final float ЕБХ = 4.0F;
   private static final String ЕБ1 = new String("Инвентарь");
   private static final String ЕБн = new String("Список игроков");
   private static final float ЕБ_ = 0.001F;
   private static final float ЕБ0 = 0.001F;
   private static final float ЕБу = 1.1F;
   private static final String ЕБI = new String("Список игроков");
   private static final float ЕБы = 0.001F;
   private static final String ЕБш = new String("Изменение перспективы");
   private static final String ЕБц = new String("Хотбар");
   private static final float Е西Е = 182.0F;
   private static final float Е西З = 364.0F;
   private static final float Е西Н = 44.0F;
   private static final float Е西Щ = 12.0F;
   private static final float Е西а = 364.0F;
   private static final float Е西с = 44.0F;
   private static final float Е西х = 24.0F;
   private static final float Е西必 = 6.0F;
   private static final float Е西П = 182.0F;
   private static final float Е西ф = 3.0F;
   private static final float Е西л = 3.0F;
   private static final float Е西Д = 38.0F;
   private static final float Е西Ш = 38.0F;
   private static final float Е西Р = 5.0F;
   private static final double Е西з = 150.0;
   private static final float Е西р = 180.0F;
   private static final float Е西Г = 4.0F;
   private static final float Е西т = 6.0F;
   private static final float Е西А = 32.0F;
   private static final float Е西г = 32.0F;
   private static final float Е西Ж = 182.0F;
   private static final float Е西Э = 52.0F;
   private static final float Е西Й = 6.0F;
   private static final float Е西Ф = 32.0F;
   private static final float Е西Ю = 32.0F;
   private static final float Е西ъ = 182.0F;
   private static final float Е西Л = 20.0F;
   private static final float Е西O = 6.0F;
   private static final float Е西Т = 32.0F;
   private static final float Е西Ч = 32.0F;
   private static final float Е西в = 0.5F;
   private static final float Е西ж = -0.1F;
   private static final float Е西щ = 1.1F;
   private static final float Е西7 = 1.0E-4F;
   private static final float Е西l = 1.1F;
   private static final float Е西о = 1.0E-4F;
   private static final float Е西Ъ = 1.0E9F;
   private static final float Е西й = 3.0F;
   private static final String Е西Я = new String("Изменение перспективы");

   private float я(boolean var1) {
      if (this.必Ч != var1) {
         float var2 = this.ЕЯ.getValue();
         float sx = Mth.clamp(var2, -0.1F, 1.1F);
         if (Math.abs(var2 - sx) > 1.0E-4F) {
            this.ЕЯ.reset(sx);
         }

         this.必Ч = var1;
      }

      this.ЕЯ.update(var1 ? 1.0F : 0.0F);
      return Mth.clamp(this.ЕЯ.getValue(), 0.0F, 1.1F);
   }

   private long method_8bf6__long() {
      return (long)(this.perspectiveTransitionDurationSetting.getValue() * 1.0E9F);
   }

   private float яМ() {
      return Ф(this.ЕЦ, 1.0F);
   }

   private void Ф(VisualAnimationEvents.Perspective var1) {
      if (this.animatedElementsSetting.isSelected(ЕБш)) {
         var1.setEnabled(true);
         var1.setDurationMillis(this.method_8bf6__long());
         var1.setProgress(this.мь(var1.getInputProgress()));
      }
   }

   private static float Ф(TimedAnimation var0, float var1) {
      if (Math.abs(var0.getValue() - var1) > 1.0E-4F) {
         var0.update(var1);
      }

      return var0.getValue();
   }

   private void Ф(VisualAnimationEvents.HudOffsetQuery var1) {
      var1.setEnabled(this.offsetFromPlayerListAndBossbarSetting.getValue());
   }

   private void Ч(HudRenderEvent var1) {
      if (this.animatedElementsSetting.isSelected(ЕБI)
         && this.必Т
         && MC.player != null
         && MC.level != null
         && MC.options != null
         && MC.gui.hud != null
         && !MC.options.keyPlayerList.isDown()) {
         float var2 = this.я(false);
         if (var2 <= 0.001F && this.ЕЯ.isFinished()) {
            this.必Т = false;
         } else {
            Scoreboard var3 = MC.level.getScoreboard();
            Objective var4 = var3.getDisplayObjective(DisplaySlot.LIST);
            MC.gui.hud.getTabList().extractRenderState(var1.getGraphics(), MC.getWindow().getGuiScaledWidth(), var3, var4);
         }
      }
   }

   private void Ф(VisualAnimationEvents.PlayerList var1) {
      if (this.animatedElementsSetting.isSelected(ЕБн)) {
         if (var1.isKeyDown() && !this.必Т) {
            this.必Т = true;
         }

         float var2 = this.я(var1.isKeyDown());
         if (!var1.isKeyDown() && var2 <= 0.001F && this.ЕЯ.isFinished()) {
            this.必Т = false;
         }

         var1.setEnabled(true);
         var1.setScale(Mth.clamp(var2, 0.001F, 1.1F));
      }
   }

   public float м衣(float var1) {
      return !this.必O ? var1 : var1 * this.cameraDistanceSetting.getValue() / 4.0F;
   }

   public Vec3 т(Vec3 var1) {
      if (!this.必O) {
         return var1;
      } else {
         if (this.Ез != null && this.smoothCameraSetting.getValue() && !PearlTeleportCameraSmoother.isActive() && !(this.Ез.distanceToSqr(var1) > 256.0)) {
            this.Ез = this.Ез.lerp(var1, (double)this.Шэ);
         } else {
            this.Ез = var1;
         }

         return this.Ез;
      }
   }

   public Vec2 Ф(float var1, float var2) {
      if (!this.必O) {
         return new Vec2(var1, var2);
      } else {
         if (this.Щ != null && this.smoothCameraSetting.getValue()) {
            this.Щ = new Vec2(this.Щ.x + Mth.wrapDegrees(var1 - this.Щ.x) * this.Шэ, Mth.lerp(this.Шэ, this.Щ.y, var2));
         } else {
            this.Щ = new Vec2(var1, var2);
         }

         return this.Щ;
      }
   }

   private void Ф(VisualAnimationEvents.Inventory var1) {
      if (this.animatedElementsSetting.isSelected(ЕБ1)) {
         var1.setEnabled(true);
         if (var1.getPhase() == VisualAnimationEvents$InventoryPhase.START) {
            this.гБ();
            var1.setScale(this.ЕЦ.getValue());
         } else {
            var1.setScale(this.яМ());
         }
      }
   }

   @Override
   public void onDisable() {
      PearlTeleportCameraSmoother.reset();
      this.гЫ();
      this.field_417__aRPclqLaEPv3NXl9_4ido7n.РС();
      this.blockChangeAnimationRenderer.clear();
      this.ЕЯ.reset(0.0F);
      this.ЕЦ.reset(1.0F);
      this.必Т = false;
      this.必Ч = false;
   }

   private void гБ() {
      this.ЕЦ.reset(0.5F);
      this.ЕЦ.update(1.0F);
   }

   private void гЫ() {
      this.必O = false;
      this.field_41f__Entity_vffyji = null;
      this.Щ = null;
      this.Ез = null;
      this.си = 0L;
   }

   private void Ф(HudRenderEvent.Hotbar var1) {
      if (this.modifiedElementsSetting.isSelected(ЕБц)) {
         float var2 = (float)MC.getWindow().getGuiScale();
         float var3 = (float)(MC.getWindow().getScreenWidth() / 2);
         float var4 = (float)(MC.getWindow().getScreenHeight() - 44);
         float var5 = var3 - 182.0F;
         ItemStack var6 = MC.player.getOffhandItem();
         HumanoidArm var7 = MC.player.getMainArm().getOpposite();
         GuiDrawing.beginBatch(SdfFonts.medium());
         GuiDrawing.drawLayeredShadow(var5, var4, 364.0F, 44.0F, 12.0F, ColorUtils.opaqueRgb(0, 0, 0));
         GuiDrawing.drawBlur(var5, var4, 364.0F, 44.0F, 24.0F, 6.0F, -1);
         DisplayedItemQueryEvent var8 = DisplayedItemQueryEvent.INSTANCE.querySelectedSlot(MC.player.getInventory().getSelectedSlot());
         DimasikClient.getInstance().getEventBus().post(var8);
         GuiDrawing.drawRoundedRect(
            var3 - 182.0F + (float)(var8.getSlot() * 40) + 3.0F, var4 + 3.0F, 38.0F, 38.0F, 5.0F, ColorUtils.packArgb(20, 20, 20, 150.0)
         );

         for (int var9 = 0; var9 < 9; var9++) {
            float var10 = var3 - 180.0F + (float)(var9 * 40) + 4.0F;
            GuiDrawing.drawItemWithCountShadow(var10, var4 + 6.0F, 32.0F, 32.0F, MC.player.getInventory().getItem(var9), true);
         }

         if (!var6.isEmpty()) {
            if (var7 == HumanoidArm.LEFT) {
               GuiDrawing.drawItemWithCountShadow(var3 - 182.0F - 52.0F, var4 + 6.0F, 32.0F, 32.0F, var6, true);
            } else {
               GuiDrawing.drawItemWithCountShadow(var3 + 182.0F + 20.0F, var4 + 6.0F, 32.0F, 32.0F, var6, true);
            }
         }

         GuiDrawing.endBatch(SdfFonts.medium());
         var1.setCancelled(true);
      }
   }

   private float мь(float var1) {
      float var2 = Mth.clamp(var1, 0.0F, 1.0F);
      return var2 * var2 * (3.0F - 2.0F * var2);
   }

   public boolean уГ() {
      return this.必O;
   }

   public void ы(Entity var1) {
      boolean var2 = this.isEnabled()
         && this.customCameraSetting.getValue()
         && MC.level != null
         && var1 != null
         && !MC.options.getCameraType().isFirstPerson()
         && !DimasikClient.getInstance().getManagers().getModules().getFreeCam().isEnabled();
      if (!var2) {
         this.гЫ();
      } else {
         long var3 = System.nanoTime();
         if (!this.必O || this.field_41f__Entity_vffyji != var1) {
            this.гЫ();
            this.field_41f__Entity_vffyji = var1;
         }

         this.必O = true;
         double var5 = this.си == 0L ? 0.0 : Math.min((double)(var3 - this.си) / 1.0E9, 0.1);
         this.Шэ = (float)(1.0 - Math.exp((double)(-this.cameraSmoothingSpeedSetting.getValue()) * var5));
         this.си = var3;
      }
   }

   public BetterMinecraftModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.с = new SettingLabel(ЕБШ);
      this.smoothPearlTeleportSetting = new BooleanSetting(ЕБР, false);
      this.animatedElementsSetting = new MultiToggleSetting(
         ЕБз,
         new SettingOption(ЕБр, false),
         new SettingOption(ЕБГ, false),
         new SettingOption(ЕБт, false),
         new SettingOption(ЕБА, false),
         new SettingOption(ЕБг, false)
      );
      this.perspectiveTransitionDurationSetting = new SliderSetting(ЕБЖ, 0.2F, 0.08F, 0.45F)
         .withStep(0.01F)
         .visibleWhen(() -> this.animatedElementsSetting.isSelected(Е西Я));
      this.х = new SettingLabel(ЕБъ);
      this.chunkAnimationSetting = new BooleanSetting(ЕБЛ, false);
      this.chunkAnimationDurationSetting = new SliderSetting(ЕБO, 1000.0F, 100.0F, 5000.0F).withStep(100.0F).visibleWhen(this.chunkAnimationSetting::getValue);
      this.chunkDirectionSetting = new ModeSetting(
            ЕБщ, new SettingOption(ЕБ7), new SettingOption(ЕБl), new SettingOption(ЕБо), new SettingOption(ЕБЪ), new SettingOption(ЕБй)
         )
         .visibleWhen(this.chunkAnimationSetting::getValue);
      this.chunkInterpolationSetting = new ModeSetting(
            ЕБЯ,
            6,
            new SettingOption(ЕБЦ),
            new SettingOption(ЕБ4),
            new SettingOption(ЕБя),
            new SettingOption(ЕБ5),
            new SettingOption(ЕБэ),
            new SettingOption(ЕБ2),
            new SettingOption(ЕБ6),
            new SettingOption(ЕБ8),
            new SettingOption(ЕБю),
            new SettingOption(ЕБм),
            new SettingOption(ЕБь)
         )
         .visibleWhen(this.chunkAnimationSetting::getValue);
      this.field_417__aRPclqLaEPv3NXl9_4ido7n = new ChunkAnimationController();
      this.blockChangeAnimationRenderer = new BlockChangeAnimationRenderer();
      this.worldRenderEventListener = var1 -> this.blockChangeAnimationRenderer.method_32(var1, this);
      this.playerTickEventListener = var1 -> this.blockChangeAnimationRenderer.method_32(this);
      this.必 = new SettingLabel(ЕБи);
      this.customCameraSetting = new BooleanSetting(ЕБе, false);
      this.cameraDistanceSetting = new SliderSetting(ЕБМ, 3.0F, 1.0F, 10.0F).withStep(0.5F).visibleWhen(this.customCameraSetting::getValue);
      this.cameraOffsetXSetting = new SliderSetting(ЕБ诶, 0.0F, -2.0F, 2.0F).withStep(0.05F).visibleWhen(this.customCameraSetting::getValue);
      this.cameraThroughWallsSetting = new BooleanSetting(ЕБК, true).visibleWhen(this.customCameraSetting::getValue);
      this.smoothCameraSetting = new BooleanSetting(ЕБ弟, true).visibleWhen(this.customCameraSetting::getValue);
      this.cameraSmoothingSpeedSetting = new SliderSetting(ЕБО, 8.0F, 1.0F, 20.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.customCameraSetting.getValue() && this.smoothCameraSetting.getValue());
      this.Шэ = 1.0F;
      this.modifiedElementsSetting = new MultiToggleSetting(ЕБУ, new SettingOption(ЕБб, false));
      this.field_41f__SettingLabel_1wbuqtv = new SettingLabel(ЕБС);
      this.offsetFromPlayerListAndBossbarSetting = new BooleanSetting(ЕБд, true);
      this.hotbarListener = this::Ф;
      this.inventoryListener = this::Ф;
      this.playerListListener = this::Ф;
      this.hudRenderEventListener = this::Ч;
      this.perspectiveListener = this::Ф;
      this.hudOffsetQueryListener = this::Ф;
      this.ЕЯ = new TimedAnimation(0.0F, 5.0F, DoubleEasings.BACK_IN_OUT);
      this.ЕЦ = new TimedAnimation(1.0F, 12.0F, DoubleEasings.CUBIC_OUT);
      this.addSettings(
         new Setting[]{
            this.с,
            this.animatedElementsSetting,
            this.perspectiveTransitionDurationSetting,
            this.smoothPearlTeleportSetting,
            this.chunkAnimationSetting,
            this.chunkAnimationDurationSetting,
            this.chunkDirectionSetting,
            this.chunkInterpolationSetting,
            this.必,
            this.customCameraSetting,
            this.cameraDistanceSetting,
            this.cameraOffsetXSetting,
            this.cameraThroughWallsSetting,
            this.smoothCameraSetting,
            this.cameraSmoothingSpeedSetting,
            this.х,
            this.modifiedElementsSetting,
            this.field_41f__SettingLabel_1wbuqtv,
            this.offsetFromPlayerListAndBossbarSetting
         }
      );
   }
}
