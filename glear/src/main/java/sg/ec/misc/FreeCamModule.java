package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.CameraType;
import net.minecraft.network.protocol.common.ClientboundDisconnectPacket;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public class FreeCamModule extends Module {
   private final SliderSetting horizontalSpeedSetting;
   private final SliderSetting verticalSpeedSetting;
   private final BooleanSetting 诶;
   private final BooleanSetting freezePositionSetting;
   private Vec3 Т;
   private Vec3 Ч;
   private Vec2 field_41d__Vec2_1tpvibu;
   private CameraType field_41d__CameraType_9smsun;
   private static float ЩК;
   private static float Щ弟;
   private final EventListener<CameraPositionEvent> cameraPositionEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PlayerSyncEvent> playerSyncEventListener;
   private final EventListener<CameraRotationEvent> cameraRotationEventListener;
   private final EventListener<MouseTurnEvent> mouseTurnEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<MovementInputEvent> movementInputEventListener;
   private static final String MODULE_NAME = new String("FreeCam");
   private static final String MODULE_DESCRIPTION = new String("Свободная камера");
   private static final String хТк = new String("Скорость XZ");
   private static final float хТ3 = 0.5F;
   private static final float хТ衣 = 0.1F;
   private static final float хТХ = 1.5F;
   private static final float хТ1 = 0.05F;
   private static final String хТн = new String("Скорость Y");
   private static final float хТ_ = 0.5F;
   private static final float хТ0 = 0.1F;
   private static final float хТу = 1.5F;
   private static final float хТI = 0.05F;
   private static final String хТы = new String("Подменять пакет установки и ломания блоков");
   private static final String хТш = new String("Замораживать позицию");
   private static final float хТц = 0.15F;
   private static final float хЧЕ = 0.15F;
   private static final float хЧЗ = -90.0F;
   private static final float хЧН = 90.0F;
   private static final float хЧЩ = -45.0F;
   private static final float хЧа = 45.0F;
   private static final float хЧс = 45.0F;
   private static final float хЧх = -45.0F;
   private static final double хЧ必 = -1.0;
   private static final float хЧП = 90.0F;
   private static final float хЧф = 90.0F;
   private static final float хЧл = 90.0F;
   private static final float хЧД = 90.0F;

   public static float гЙ() {
      return Щ弟;
   }

   private void щ(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundLoginPacket
         || var1.getPacket() instanceof ClientboundRespawnPacket
         || var1.getPacket() instanceof ClientboundDisconnectPacket) {
         this.disable();
      }
   }

   @Override
   public void onDisable() {
      if (this.field_41d__Vec2_1tpvibu != null && MC.player != null) {
         MC.player.setYRot(this.field_41d__Vec2_1tpvibu.x);
         MC.player.setXRot(this.field_41d__Vec2_1tpvibu.y);
      }

      this.Зп();
      this.field_41d__Vec2_1tpvibu = null;
   }

   public FreeCamModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.horizontalSpeedSetting = new SliderSetting(хТк, 0.5F, 0.1F, 1.5F).withStep(0.05F);
      this.verticalSpeedSetting = new SliderSetting(хТн, 0.5F, 0.1F, 1.5F).withStep(0.05F);
      this.诶 = new BooleanSetting(хТы, false);
      this.freezePositionSetting = new BooleanSetting(хТш, true);
      this.cameraPositionEventListener = this::Ю;
      this.playerTickEventListener = this::т;
      this.playerSyncEventListener = this::ю;
      this.cameraRotationEventListener = this::З;
      this.mouseTurnEventListener = this::З;
      this.packetReceiveEventListener = this::щ;
      this.movementInputEventListener = this::O;
      this.addSettings(new Setting[]{this.horizontalSpeedSetting, this.verticalSpeedSetting, this.诶, this.freezePositionSetting});
   }

   private void ю(PlayerSyncEvent var1) {
      if (this.field_41d__Vec2_1tpvibu == null) {
         this.field_41d__Vec2_1tpvibu = new Vec2(var1.getYaw(), var1.getPitch());
      }

      MC.player.setYRot(this.field_41d__Vec2_1tpvibu.x);
      MC.player.setXRot(this.field_41d__Vec2_1tpvibu.y);
      if (this.freezePositionSetting.getValue()) {
         var1.setCancelled(true);
      }
   }

   public HitResult Ю(float var1) {
      Vec3 var2 = this.Ч.lerp(this.Т, (double)var1);
      Vec3 var3 = var2.add(Vec3.directionFromRotation(Щ弟, ЩК).scale(MC.player.blockInteractionRange()));
      return MC.level.clip(new ClipContext(var2, var3, Block.OUTLINE, Fluid.NONE, MC.player));
   }

   public void З(CameraRotationEvent var1) {
      var1.setYaw(ЩК);
      var1.setPitch(Щ弟);
   }

   public boolean ый() {
      return this.isEnabled() && this.freezePositionSetting.getValue();
   }

   private void Ю(CameraPositionEvent var1) {
      if (this.Т != null && this.Ч != null) {
         Vec3 var2 = this.Ч.lerp(this.Т, (double)var1.getPartialTick());
         var1.setPosition(var2);
      }
   }

   @Override
   public void onEnable() {
      this.field_41d__CameraType_9smsun = MC.options.getCameraType();
      if (MC.player != null) {
         this.field_41d__Vec2_1tpvibu = new Vec2(MC.player.getYRot(), MC.player.getXRot());
         ЩК = MC.gameRenderer.mainCamera().yRot();
         Щ弟 = MC.gameRenderer.mainCamera().xRot();
      }
   }

   public static void I(float var0) {
      ЩК = var0;
   }

   public boolean ыЗ() {
      return this.isEnabled() && this.诶.getValue() && this.Т != null && MC.player != null && MC.level != null;
   }

   private void т(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null) {
         if (this.Т == null) {
            Vec3 var2 = MC.gameRenderer.mainCamera().position();
            this.Т = var2;
            this.Ч = var2;
         }

         if (MC.options.getCameraType() != CameraType.FIRST_PERSON) {
            MC.options.setCameraType(CameraType.FIRST_PERSON);
         }

         this.Ч = this.Т;
         float var13 = this.horizontalSpeedSetting.getValue();
         float var3 = this.verticalSpeedSetting.getValue();
         float var4 = ЩК;
         double var5 = 0.0;
         double var7 = 0.0;
         if (MC.options.keyUp.isDown()) {
            var5++;
         }

         if (MC.options.keyDown.isDown()) {
            var5--;
         }

         if (MC.options.keyLeft.isDown()) {
            var7++;
         }

         if (MC.options.keyRight.isDown()) {
            var7--;
         }

         double var9 = 0.0;
         double var11 = 0.0;
         if (var5 != 0.0 || var7 != 0.0) {
            if (var5 != 0.0) {
               if (var7 > 0.0) {
                  var4 += var5 > 0.0 ? -45.0F : 45.0F;
               } else if (var7 < 0.0) {
                  var4 += var5 > 0.0 ? 45.0F : -45.0F;
               }

               var7 = 0.0;
               if (var5 > 0.0) {
                  var5 = 1.0;
               } else {
                  var5 = -1.0;
               }
            }

            var9 = var5 * (double)var13 * (double)Mth.cos((double)((float)Math.toRadians((double)(var4 + 90.0F))))
               + var7 * (double)var13 * (double)Mth.sin(Math.toRadians((double)(var4 + 90.0F)));
            var11 = var5 * (double)var13 * (double)Mth.sin((double)((float)Math.toRadians((double)(var4 + 90.0F))))
               - var7 * (double)var13 * (double)Mth.cos(Math.toRadians((double)(var4 + 90.0F)));
         }

         this.Т = this.Т.add(var9, 0.0, var11);
         if (MC.options.keyJump.isDown()) {
            this.Т = this.Т.add(0.0, (double)var3, 0.0);
         }

         if (MC.options.keyShift.isDown()) {
            this.Т = this.Т.add(0.0, (double)(-var3), 0.0);
         }
      }
   }

   private void O(MovementInputEvent var1) {
      if (this.freezePositionSetting.getValue()) {
         var1.setCancelled(true);
      } else {
         boolean var2 = MC.gui.screen() == null && InputConstants.isKeyDown(MC.getWindow(), 265);
         boolean var3 = MC.gui.screen() == null && InputConstants.isKeyDown(MC.getWindow(), 264);
         boolean var4 = MC.gui.screen() == null && InputConstants.isKeyDown(MC.getWindow(), 263);
         boolean var5 = MC.gui.screen() == null && InputConstants.isKeyDown(MC.getWindow(), 262);
         var1.setForwardImpulse((var2 ? 1.0F : 0.0F) - (var3 ? 1.0F : 0.0F));
         var1.setLeftImpulse((var4 ? 1.0F : 0.0F) - (var5 ? 1.0F : 0.0F));
         var1.setForwardPressed(var2);
         var1.setBackwardPressed(var3);
         var1.setLeftPressed(var4);
         var1.setRightPressed(var5);
         var1.setJumping(false);
         var1.setSneaking(false);
         var1.setSprinting(false);
      }
   }

   private void З(MouseTurnEvent var1) {
      ЩК = ЩК + var1.getDeltaX() * 0.15F;
      Щ弟 = Math.clamp(Щ弟 + var1.getDeltaY() * 0.15F, -90.0F, 90.0F);
      var1.setCancelled(true);
   }

   public static void method_32(float var0) {
      Щ弟 = var0;
   }

   private void Зп() {
      this.Т = null;
      this.Ч = null;
      if (this.field_41d__CameraType_9smsun != null && MC.options != null) {
         MC.options.setCameraType(this.field_41d__CameraType_9smsun);
         this.field_41d__CameraType_9smsun = null;
      }
   }

   public static float гШ() {
      return ЩК;
   }
}
