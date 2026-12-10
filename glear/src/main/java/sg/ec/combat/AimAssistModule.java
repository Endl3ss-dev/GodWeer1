package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.Objects;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public final class AimAssistModule extends Module {
   private final SliderSetting distanceSetting;
   private final SliderSetting captureFovSetting;
   private final SliderSetting aimStrengthSetting;
   private final ModeSetting aimPointSetting;
   private final BooleanSetting onlyWhileAttackingSetting;
   private final BooleanSetting ignoreFriendsSetting;
   private final BooleanSetting ignoreBotsSetting;
   private final BooleanSetting throughWallsSetting;
   private final BooleanSetting targetBoxSetting;
   private final BooleanSetting targetLineSetting;
   private final BooleanSetting markerSetting;
   private final BooleanSetting clientLookSetting;
   private final ColorSetting colorSetting;
   private final AimAssistModule.AssistRotation field_417__AimAssistModule_fGWkJdPnDQ353MpD_dal6mh;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private final EventListener<CameraRotationEvent> cameraRotationEventListener;
   private final EventListener<MouseTurnEvent> mouseTurnEventListener;
   private Player field_417__Player_z1vgfo;
   private Vec3 field_41d__Vec3_1tpvibv;
   private boolean п;
   private long l;
   private float Ещ;
   private float Е7;
   private static final String MODULE_NAME = new String("AimAssist");
   private static final String MODULE_DESCRIPTION = new String("Агрессивно наводит прицел на ближайшего игрока в зоне захвата");
   private static final String Щйь = new String("Дистанция");
   private static final float Щйи = 8.0F;
   private static final float Щйе = 16.0F;
   private static final float ЩйМ = 0.5F;
   private static final String Щйч = new String("FOV захвата");
   private static final float Щйп = 90.0F;
   private static final float ЩйЫ = 5.0F;
   private static final float Щй诶 = 180.0F;
   private static final String ЩйБ = new String("Сила наводки");
   private static final float Щй西 = 60.0F;
   private static final float ЩйК = 5.0F;
   private static final float Щй弟 = 180.0F;
   private static final String ЩйО = new String("Точка прицела");
   private static final String ЩйВ = new String("Голова");
   private static final String ЩйЬ = new String("Тело");
   private static final String ЩйУ = new String("Ноги");
   private static final String Щйб = new String("Только при ЛКМ");
   private static final String ЩйС = new String("Игнорировать друзей");
   private static final String Щйд = new String("Игнорировать ботов");
   private static final String ЩйИ = new String("Сквозь стены");
   private static final String Щй9 = new String("Бокс цели");
   private static final String Щйк = new String("Линия к цели");
   private static final String Щй3 = new String("Маркер");
   private static final String Щй衣 = new String("ClientLook (камера)");
   private static final String ЩйХ = new String("Цвет");
   private static final int Щй1 = -11486721;
   private static final double Щйн = 1.0E-6;
   private static final float Щй_ = -90.0F;
   private static final float Щй0 = 90.0F;
   private static final double Щйу = Double.MAX_VALUE;
   private static final double ЩйI = 1.0E-6;
   private static final String Щйы = new String("Голова");
   private static final double Щйш = 0.5;
   private static final double Щйц = 0.5;
   private static final double ЩЯЕ = 0.15;
   private static final String ЩЯЗ = new String("Ноги");
   private static final double ЩЯН = 0.5;
   private static final double ЩЯЩ = 0.5;
   private static final double ЩЯа = 0.1;
   private static final double ЩЯс = 0.1;
   private static final double ЩЯх = 1.0E-6;
   private static final float ЩЯ必 = -90.0F;
   private static final float ЩЯП = 90.0F;
   private static final float ЩЯф = 1.0E-9F;
   private static final float ЩЯл = 0.05F;
   private static final float ЩЯД = 12.0F;
   private static final float ЩЯШ = -12.0F;
   private static final float ЩЯР = -90.0F;
   private static final float ЩЯз = 90.0F;

   public EventListener<PlayerTickEvent> method_41a__EventListener_1gvw892() {
      return this.playerTickEventListener;
   }

   public boolean method_432__boolean() {
      return this.п;
   }

   public BooleanSetting getOnlyWhileAttackingSetting() {
      return this.onlyWhileAttackingSetting;
   }

   public BooleanSetting getClientLookSetting() {
      return this.clientLookSetting;
   }

   public BooleanSetting getTargetBoxSetting() {
      return this.targetBoxSetting;
   }

   public Player method_429__Player_z1vgfo() {
      return this.field_417__Player_z1vgfo;
   }

   public Vec3 method_429__Vec3_1tpvibv() {
      return this.field_41d__Vec3_1tpvibv;
   }

   public EventListener<CameraRotationEvent> method_415__EventListener_1gvw892() {
      return this.cameraRotationEventListener;
   }

   public ModeSetting getAimPointSetting() {
      return this.aimPointSetting;
   }

   public EventListener<WorldRenderEvent> method_429__EventListener_1gvw892() {
      return this.worldRenderEventListener;
   }

   public SliderSetting getDistanceSetting() {
      return this.distanceSetting;
   }

   private void К(CameraRotationEvent var1) {
      if (!this.method_428__boolean()) {
         this.п = false;
         this.l = 0L;
      } else {
         float var2 = MC.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Vec3 var3 = MC.player.getEyePosition(var2);
         Vec3 var4 = this.field_41d__Vec3_1tpvibv.subtract(var3);
         double var5 = Math.sqrt(var4.x * var4.x + var4.z * var4.z);
         float var7 = (float)Math.toDegrees(Math.atan2(-var4.x, var4.z));
         float var8 = (float)Math.toDegrees(-Math.atan2(var4.y, Math.max(var5, 1.0E-6)));
         var8 = Mth.clamp(var8, -90.0F, 90.0F);
         long var9 = System.nanoTime();
         RequestedRotationService var11 = DimasikClient.getInstance().getServices().getRequestedRotationService();
         if (!this.п) {
            this.Ещ = MC.player.getYRot();
            this.Е7 = MC.player.getXRot();
            this.п = true;
            this.l = var9;
         }

         float var12 = (float)(var9 - this.l) * 1.0E-9F;
         this.l = var9;
         var12 = Mth.clamp(var12, 0.0F, 0.05F);
         float var13 = 12.0F;
         float var14 = 1.0F - (float)Math.exp((double)(-12.0F * var12));
         this.Ещ = this.Ещ + Mth.wrapDegrees(var7 - this.Ещ) * var14;
         this.Е7 = this.Е7 + (var8 - this.Е7) * var14;
         this.Е7 = Mth.clamp(this.Е7, -90.0F, 90.0F);
         var11.getCameraRotation().set(this.Ещ, this.Е7);
         var1.setYaw(this.Ещ);
         var1.setPitch(this.Е7);
      }
   }

   private boolean method_41a__boolean(Player var1) {
      if (var1 != null && var1 != MC.player && var1.isAlive() && !var1.isSpectator()) {
         if (MC.player.distanceTo(var1) > this.distanceSetting.getValue()) {
            return false;
         } else if (!this.throughWallsSetting.getValue() && !MC.player.hasLineOfSight(var1)) {
            return false;
         } else {
            DimasikClient var2 = DimasikClient.getInstance();
            return this.ignoreFriendsSetting.getValue() && var2.getManagers().getFriends().containsName(var1.getGameProfile().name())
               ? false
               : !this.ignoreBotsSetting.getValue() || !var2.getManagers().getModules().getAntiBot().Е2.contains(var1);
         }
      } else {
         return false;
      }
   }

   private void К(WorldRenderEvent var1) {
      if (this.isEnabled() && this.field_417__Player_z1vgfo != null && this.field_41d__Vec3_1tpvibv != null) {
         int var2 = this.colorSetting.getValue();
         VertexConsumer var3 = var1.getBuffers().getBuffer(XrayRenderTypes.LINES);
         if (this.targetBoxSetting.getValue()) {
            AABB var4 = this.field_417__Player_z1vgfo.getBoundingBox().inflate(0.1);
            WorldGeometryRenderer.drawBoxOutlineWithNormals(
               var1.getPoseStack(), var3, var1.getCameraPosition(), var4.minX, var4.minY, var4.minZ, var4.maxX, var4.maxY, var4.maxZ, var2
            );
         }

         if (this.targetLineSetting.getValue()) {
            Vec3 var5 = var1.getCameraPosition();
            WorldGeometryRenderer.drawLineWithNormal(
               var1.getPoseStack().last(),
               var3,
               (float)(var5.x - var5.x),
               (float)(var5.y - var5.y),
               (float)(var5.z - var5.z),
               (float)(this.field_41d__Vec3_1tpvibv.x - var5.x),
               (float)(this.field_41d__Vec3_1tpvibv.y - var5.y),
               (float)(this.field_41d__Vec3_1tpvibv.z - var5.z),
               var2
            );
         }
      }
   }

   private boolean method_428__boolean() {
      return this.isEnabled() && this.clientLookSetting.getValue() && this.field_417__Player_z1vgfo != null && this.field_41d__Vec3_1tpvibv != null
         ? !DimasikClient.getInstance().getManagers().getModules().getFreeCam().isEnabled()
         : false;
   }

   private void д(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null) {
         if (this.onlyWhileAttackingSetting.getValue() && !MC.options.keyAttack.isDown()) {
            this.field_417__Player_z1vgfo = null;
            this.method_42d__void();
         } else {
            Player var2 = this.method_41a__Player_z1vgfo();
            this.field_417__Player_z1vgfo = var2;
            if (var2 == null) {
               this.method_42d__void();
               this.field_41d__Vec3_1tpvibv = null;
            } else {
               Vec3 var3 = this.method_41a__Vec3_1tpvibv(var2);
               this.field_41d__Vec3_1tpvibv = var3;
               Vec3 var4 = MC.player.getEyePosition();
               Vec3 var5 = var3.subtract(var4);
               double var6 = Math.hypot(var5.x, var5.z);
               float var8 = (float)Math.toDegrees(Math.atan2(-var5.x, var5.z));
               float var9 = (float)(-Math.toDegrees(Math.atan2(var5.y, Math.max(var6, 1.0E-6))));
               var9 = Mth.clamp(var9, -90.0F, 90.0F);
               this.field_417__AimAssistModule_fGWkJdPnDQ353MpD_dal6mh.к(var8, var9);
               this.field_417__AimAssistModule_fGWkJdPnDQ353MpD_dal6mh.setTargetPosition(var3);
               DimasikClient.getInstance().getManagers().getRotationRequests().request(this.field_417__AimAssistModule_fGWkJdPnDQ353MpD_dal6mh, 1, 5);
            }
         }
      }
   }

   public EventListener<HudRenderEvent> method_434__EventListener_1gvw892() {
      return this.hudRenderEventListener;
   }

   public BooleanSetting getMarkerSetting() {
      return this.markerSetting;
   }

   public float method_8863__float() {
      return this.Ещ;
   }

   public EventListener<MouseTurnEvent> method_42b__EventListener_1gvw892() {
      return this.mouseTurnEventListener;
   }

   private Player method_41a__Player_z1vgfo() {
      float var1 = MC.player.getYRot();
      float var2 = MC.player.getXRot();
      Player var3 = null;
      double var4 = Double.MAX_VALUE;

      for (Player var7 : MC.level.players()) {
         if (this.method_41a__boolean(var7)) {
            Vec3 var8 = this.method_41a__Vec3_1tpvibv(var7);
            Vec3 var9 = var8.subtract(MC.player.getEyePosition());
            double var10 = Math.hypot(var9.x, var9.z);
            float var12 = (float)Math.toDegrees(Math.atan2(-var9.x, var9.z));
            float var13 = (float)(-Math.toDegrees(Math.atan2(var9.y, Math.max(var10, 1.0E-6))));
            float var14 = Mth.wrapDegrees(var12 - var1);
            float var15 = Mth.wrapDegrees(var13 - var2);
            double var16 = Math.hypot((double)var14, (double)var15);
            if (!(var16 > (double)this.captureFovSetting.getValue().floatValue()) && var16 < var4) {
               var4 = var16;
               var3 = var7;
            }
         }
      }

      return var3;
   }

   private void К(MouseTurnEvent var1) {
      if (this.method_428__boolean()) {
         var1.setCancelled(true);
      }
   }

   public BooleanSetting getThroughWallsSetting() {
      return this.throughWallsSetting;
   }

   public BooleanSetting getTargetLineSetting() {
      return this.targetLineSetting;
   }

   public long method_429__long() {
      return this.l;
   }

   public AimAssistModule.AssistRotation method_41a__AimAssistModule_fGWkJdPnDQ353MpD_dal6mh() {
      return this.field_417__AimAssistModule_fGWkJdPnDQ353MpD_dal6mh;
   }

   public BooleanSetting getIgnoreBotsSetting() {
      return this.ignoreBotsSetting;
   }

   public BooleanSetting getIgnoreFriendsSetting() {
      return this.ignoreFriendsSetting;
   }

   private void method_42d__void() {
      DimasikClient.getInstance().getManagers().getRotationRequests().cancel(this.field_417__AimAssistModule_fGWkJdPnDQ353MpD_dal6mh);
   }

   private Vec3 method_41a__Vec3_1tpvibv(Player var1) {
      AABB var2 = var1.getBoundingBox();
      if (this.aimPointSetting.is(Щйы)) {
         double var9 = (var2.minX + var2.maxX) * 0.5;
         double var10 = (var2.minZ + var2.maxZ) * 0.5;
         double var7 = var2.maxY - (double)var1.getEyeHeight(var1.getPose()) * 0.15;
         return new Vec3(var9, var7, var10);
      } else if (this.aimPointSetting.is(ЩЯЗ)) {
         double var3 = (var2.minX + var2.maxX) * 0.5;
         double var5 = (var2.minZ + var2.maxZ) * 0.5;
         return new Vec3(var3, var2.minY + 0.1, var5);
      } else {
         return var2.getCenter();
      }
   }

   public ColorSetting getColorSetting() {
      return this.colorSetting;
   }

   private void К(HudRenderEvent var1) {
      if (this.isEnabled() && this.field_417__Player_z1vgfo != null && this.field_41d__Vec3_1tpvibv != null && this.markerSetting.getValue()) {
         Vector2f var2 = ScreenProjection.projectToScreen(this.field_41d__Vec3_1tpvibv);
         if (var2 != null) {
            int var3 = this.colorSetting.getValue();
            int var4 = (int)var2.x;
            int var5 = (int)var2.y;
            var1.getGraphics().fill(var4 - 3, var5 - 3, var4 + 3, var5 + 3, var3);
         }
      }
   }

   public SliderSetting getAimStrengthSetting() {
      return this.aimStrengthSetting;
   }

   public float method_438__float() {
      return this.Е7;
   }

   public SliderSetting getCaptureFovSetting() {
      return this.captureFovSetting;
   }

   @Override
   public void onDisable() {
      this.field_417__Player_z1vgfo = null;
      this.field_41d__Vec3_1tpvibv = null;
      this.п = false;
      this.l = 0L;
      this.method_42d__void();
   }

   public AimAssistModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.distanceSetting = new SliderSetting(Щйь, 8.0F, 1.0F, 16.0F).withStep(0.5F);
      this.captureFovSetting = new SliderSetting(Щйч, 90.0F, 5.0F, 180.0F).withStep(1.0F);
      this.aimStrengthSetting = new SliderSetting(ЩйБ, 60.0F, 5.0F, 180.0F).withStep(1.0F);
      this.aimPointSetting = new ModeSetting(ЩйО, new SettingOption(ЩйВ), new SettingOption(ЩйЬ), new SettingOption(ЩйУ));
      this.onlyWhileAttackingSetting = new BooleanSetting(Щйб, false);
      this.ignoreFriendsSetting = new BooleanSetting(ЩйС, true);
      this.ignoreBotsSetting = new BooleanSetting(Щйд, true);
      this.throughWallsSetting = new BooleanSetting(ЩйИ, true);
      this.targetBoxSetting = new BooleanSetting(Щй9, true);
      this.targetLineSetting = new BooleanSetting(Щйк, true);
      this.markerSetting = new BooleanSetting(Щй3, true);
      this.clientLookSetting = new BooleanSetting(Щй衣, true);
      this.colorSetting = new ColorSetting(ЩйХ, false, -11486721);
      this.field_417__AimAssistModule_fGWkJdPnDQ353MpD_dal6mh = new AimAssistModule.AssistRotation();
      this.playerTickEventListener = this::д;
      this.worldRenderEventListener = this::К;
      this.hudRenderEventListener = this::К;
      this.cameraRotationEventListener = this::К;
      this.mouseTurnEventListener = this::К;
      this.addSettings(
         new Setting[]{
            this.distanceSetting,
            this.captureFovSetting,
            this.aimStrengthSetting,
            this.aimPointSetting,
            this.onlyWhileAttackingSetting,
            this.ignoreFriendsSetting,
            this.ignoreBotsSetting,
            this.throughWallsSetting,
            this.targetBoxSetting,
            this.targetLineSetting,
            this.markerSetting,
            this.clientLookSetting,
            this.colorSetting
         }
      );
   }

   private final class AssistRotation extends RotationStrategy {
      private final Vector2f Л;
      private static final float Из = -90.0F;
      private static final float Ир = 90.0F;
      private static final float ИГ = -90.0F;
      private static final float Ит = 90.0F;

      @Override
      public Vector2f getDesiredRotation() {
         return new Vector2f(this.Л);
      }

      @Override
      public Vector2f step(Vector2f var1, Vector2f var2) {
         return this.method_30(var1, var2, AimAssistModule.this.aimStrengthSetting.getValue());
      }

      private Vector2f method_30(Vector2f var1, Vector2f var2, float var3) {
         float var4 = Mth.wrapDegrees(var2.x - var1.x);
         float var5 = var2.y - var1.y;
         double var6 = Math.hypot((double)var4, (double)var5);
         if (!(var6 <= (double)var3) && var6 != 0.0) {
            float var8 = var3 / (float)var6;
            return new Vector2f(var1.x + var4 * var8, Mth.clamp(var1.y + var5 * var8, -90.0F, 90.0F));
         } else {
            return new Vector2f(var2.x, Mth.clamp(var2.y, -90.0F, 90.0F));
         }
      }

      private AssistRotation() {
         Objects.requireNonNull(AimAssistModule.this);
         super(Vec3.ZERO);
         this.Л = new Vector2f();
      }

      private void к(float var1, float var2) {
         this.Л.set(var1, var2);
      }
   }
}
