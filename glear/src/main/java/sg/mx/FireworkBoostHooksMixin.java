package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import sg.ec.DimasikClient;
import sg.ec.FireworkBoostEvent;
import sg.ec.FireworkRotationEvent;

@Mixin({FireworkRocketEntity.class})
public abstract class FireworkBoostHooksMixin extends Projectile {
   @Unique
   private Vec3 rotation;
   @Shadow
   private LivingEntity attachedToEntity;
   private static final float сН必 = 1.5F;
   private static final float сНП = 1.5F;
   private static final float сНф = 1.5F;
   private static final double сНл = 0.1;
   private static final double сНД = 0.5;
   private static final double сНШ = 0.1;
   private static final double сНР = 0.5;
   private static final double сНз = 0.1;
   private static final double сНр = 0.5;

   public FireworkBoostHooksMixin(EntityType<? extends Projectile> entityType, Level level) {
      super(entityType, level);
   }

   @ModifyExpressionValue(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;getLookAngle()Lnet/minecraft/world/phys/Vec3;"
      )}
   )
   public Vec3 tick(Vec3 lookVector) {
      if (this.attachedToEntity == Minecraft.getInstance().player) {
         FireworkRotationEvent event = new FireworkRotationEvent(this.attachedToEntity.getYRot(), this.attachedToEntity.getXRot());
         DimasikClient.getInstance().getEventBus().post(event);
         this.rotation = this.calculateViewVector(event.getPitch(), event.getYaw());
      } else {
         this.rotation = lookVector;
      }

      return this.rotation;
   }

   @Redirect(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/phys/Vec3;add(DDD)Lnet/minecraft/world/phys/Vec3;",
         ordinal = 0
      )}
   )
   public Vec3 tick(Vec3 velocity, double deltaX, double deltaY, double deltaZ) {
      FireworkBoostEvent event = new FireworkBoostEvent(this.attachedToEntity, 1.5F, 1.5F, 1.5F);
      event.setLookVector(this.rotation);
      event.setCurrentVelocity(velocity);
      DimasikClient.getInstance().getEventBus().post(event);
      return event.getReplacementVelocity() != null
         ? event.getReplacementVelocity()
         : velocity.add(
            this.rotation.x * 0.1 + (this.rotation.x * (double)event.getBoostX() - velocity.x) * 0.5,
            this.rotation.y * 0.1 + (this.rotation.y * (double)event.getBoostY() - velocity.y) * 0.5,
            this.rotation.z * 0.1 + (this.rotation.z * (double)event.getBoostZ() - velocity.z) * 0.5
         );
   }
}
