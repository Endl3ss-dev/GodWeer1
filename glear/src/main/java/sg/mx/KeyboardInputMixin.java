package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.client.Options;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.ClientProtocolVersion;
import sg.ec.DirectionalInput;
import sg.ec.DimasikClient;
import sg.ec.FlightMovementHelper;
import sg.ec.MovementInputEvent;
import sg.ec.RotationStrategy;
import sg.ec.SprintStateEvent;

@Mixin({KeyboardInput.class})
public class KeyboardInputMixin {
   @Final
   @Shadow
   private Options options;

   @Inject(
      method = {"tick"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void tick(CallbackInfo var1) {
      var1.cancel();
      MovementInputEvent var2 = new MovementInputEvent(
         KeyboardInput.calculateImpulse(this.options.keyUp.isDown(), this.options.keyDown.isDown()),
         KeyboardInput.calculateImpulse(this.options.keyLeft.isDown(), this.options.keyRight.isDown()),
         this.options.keyUp.isDown(),
         this.options.keyDown.isDown(),
         this.options.keyLeft.isDown(),
         this.options.keyRight.isDown(),
         this.options.keyJump.isDown(),
         this.options.keyShift.isDown(),
         this.options.keySprint.isDown()
      );
      DimasikClient.getInstance().getEventBus().post(var2);
      if (var2.isCancelled()) {
         ((KeyboardInput)(Object)this).keyPresses = Input.EMPTY;
         ((KeyboardInput)(Object)this).moveVector = Vec2.ZERO;
      } else {
         RotationStrategy var3 = DimasikClient.getInstance().getServices().getRequestedRotationService().getStrategy();
         if (var3 != null && var3.shouldCaptureCameraOnActivation()) {
            FlightMovementHelper.Н(var2, DimasikClient.getInstance().getServices().getRequestedRotationService().getCameraRotation().x);
         }

         DimasikClient.getInstance().getEventBus().post(new MovementInputEvent.AfterCorrection(var2));

         // LiquidBounce MixinKeyboardInput.modifyInput: let listeners adjust the sprint
         // decision for this input tick before the Input record is built.
         SprintStateEvent sprintEvent = new SprintStateEvent(
            new DirectionalInput(
               var2.isForwardPressed(),
               var2.isBackwardPressed(),
               var2.isLeftPressed(),
               var2.isRightPressed()
            ),
            var2.isSprinting(),
            SprintStateEvent.Source.INPUT
         );
         DimasikClient.getInstance().getEventBus().post(sprintEvent);

         ((KeyboardInput)(Object)this).keyPresses = new Input(
            var2.isForwardPressed(),
            var2.isBackwardPressed(),
            var2.isLeftPressed(),
            var2.isRightPressed(),
            var2.isJumping(),
            var2.isSneaking(),
            sprintEvent.getSprint()
         );
         if (ClientProtocolVersion.getTargetVersion() != null && ClientProtocolVersion.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4)) {
            ((KeyboardInput)(Object)this).moveVector = new Vec2(var2.getLeftImpulse(), var2.getForwardImpulse());
         } else {
            ((KeyboardInput)(Object)this).moveVector = new Vec2(var2.getLeftImpulse(), var2.getForwardImpulse()).normalized();
         }
      }
   }
}
