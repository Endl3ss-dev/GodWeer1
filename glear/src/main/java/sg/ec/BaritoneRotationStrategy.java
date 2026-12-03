package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import baritone.api.BaritoneAPI;
import baritone.api.utils.IPlayerContext;
import baritone.api.utils.Rotation;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public final class BaritoneRotationStrategy extends RotationStrategy {
   private final IPlayerContext context;
   private final Vector2f rotation = new Vector2f();
   private LocalPlayer requestedPlayer;
   private static final float MIN_TARGET_PITCH = -90.0F;
   private static final float MAX_TARGET_PITCH = 90.0F;
   private static final float MIN_OUTPUT_PITCH = -90.0F;
   private static final float MAX_OUTPUT_PITCH = 90.0F;

   @Override
   public Vector2f step(Vector2f current, Vector2f desired) {
      return new Vector2f(current.x + Mth.wrapDegrees(desired.x - current.x), Math.clamp(desired.y, -90.0F, 90.0F));
   }

   public boolean isPrimaryContext() {
      return this.context == BaritoneAPI.getProvider().getPrimaryBaritone().getPlayerContext();
   }

   public void release() {
      DimasikClient client = DimasikClient.getInstance();
      if (this.isPrimaryContext() && client != null && client.getManagers() != null && client.getServices() != null) {
         RotationRequestManager requests = client.getManagers().getRotationRequests();
         if (requests.getActiveStrategy() == this || requests.getActiveStrategy() == null && requests.isCompletedFor(this)) {
            requests.cancel(this);
         }

         boolean restorePlayer = this.requestedPlayer != null
            && this.requestedPlayer == MC.player
            && this.context.player() == MC.player
            && !BotWorldContexts.isBackgroundContext()
            && !BotWorldContexts.hasVisibleWorld();
         client.getServices().getRequestedRotationService().releaseStrategy(this, restorePlayer);
         this.requestedPlayer = null;
      }
   }

   public void updateTarget(Rotation rotation, boolean immediate) {
      DimasikClient client = DimasikClient.getInstance();
      if (this.isPrimaryContext() && client != null && client.getManagers() != null && client.getServices() != null) {
         if (!UnhookState.诶Б()
            && MC.player != null
            && this.context.player() == MC.player
            && !BotWorldContexts.isBackgroundContext()
            && !BotWorldContexts.hasVisibleWorld()) {
            if (this.requestedPlayer != null && this.requestedPlayer != MC.player) {
               this.release();
            }

            RotationRequestManager requests = client.getManagers().getRotationRequests();
            if (requests.getActiveStrategy() == null || requests.getActiveStrategy() == this) {
               this.rotation.set(rotation.getYaw(), Math.clamp(rotation.getPitch(), -90.0F, 90.0F));
               RequestedRotationService rotationService = client.getServices().getRequestedRotationService();
               this.setCameraUnlocked(false);
               this.setCaptureCameraOnActivation(false);
               this.setReturningToCamera(false);
               if (requests.request(this, 1, 0)) {
                  this.requestedPlayer = MC.player;
                  if (immediate) {
                     rotationService.applyImmediately(this);
                  } else {
                     rotationService.cacheStrategy(this);
                  }
               }
            }
         } else {
            this.release();
         }
      }
   }

   @Override
   public Vector2f getDesiredRotation() {
      return new Vector2f(this.rotation);
   }

   public BaritoneRotationStrategy(IPlayerContext context) {
      super(Vec3.ZERO);
      this.context = context;
   }
}
