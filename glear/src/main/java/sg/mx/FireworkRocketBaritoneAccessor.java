package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import baritone.utils.accessor.IFireworkRocketEntity;
import java.util.OptionalInt;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({FireworkRocketEntity.class})
public abstract class FireworkRocketBaritoneAccessor extends Entity implements IFireworkRocketEntity {
   @Shadow
   @Final
   private static EntityDataAccessor<OptionalInt> DATA_ATTACHED_TO_TARGET;
   @Shadow
   private LivingEntity attachedToEntity;

   @Shadow
   public abstract boolean isAttachedToEntity();

   private FireworkRocketBaritoneAccessor(Level level) {
      super(EntityTypes.FIREWORK_ROCKET, level);
   }

   @Override
   public LivingEntity getBoostedEntity() {
      if (this.isAttachedToEntity() && this.attachedToEntity == null) {
         Entity target = this.level().getEntity(((OptionalInt)(Object)this.entityData.get(DATA_ATTACHED_TO_TARGET)).getAsInt());
         if (target instanceof LivingEntity) {
            this.attachedToEntity = (LivingEntity)target;
         }
      }

      return this.attachedToEntity;
   }
}
