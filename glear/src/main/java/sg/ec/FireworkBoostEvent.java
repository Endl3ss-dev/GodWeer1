package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public class FireworkBoostEvent implements Event {
   private LivingEntity entity;
   private float boostX;
   private float boostY;
   private float boostZ;
   private Vec3 lookVector;
   private Vec3 currentVelocity;
   private Vec3 replacementVelocity;

   public void setLookVector(Vec3 lookVector) {
      this.lookVector = lookVector;
   }

   public FireworkBoostEvent(LivingEntity entity, float boostX, float boostY, float boostZ) {
      this.entity = entity;
      this.boostX = boostX;
      this.boostY = boostY;
      this.boostZ = boostZ;
   }

   public void setBoostX(float boostX) {
      this.boostX = boostX;
   }

   public void setReplacementVelocity(Vec3 replacementVelocity) {
      this.replacementVelocity = replacementVelocity;
   }

   public float getBoostY() {
      return this.boostY;
   }

   public float getBoostX() {
      return this.boostX;
   }

   public FireworkBoostEvent(float boostX, float boostY, float boostZ) {
      this(null, boostX, boostY, boostZ);
   }

   public Vec3 getReplacementVelocity() {
      return this.replacementVelocity;
   }

   public LivingEntity getEntity() {
      return this.entity;
   }

   public float getBoostZ() {
      return this.boostZ;
   }

   public void setEntity(LivingEntity entity) {
      this.entity = entity;
   }

   public Vec3 getCurrentVelocity() {
      return this.currentVelocity;
   }

   public Vec3 getLookVector() {
      return this.lookVector;
   }

   public void setBoostY(float boostY) {
      this.boostY = boostY;
   }

   public void setBoostZ(float boostZ) {
      this.boostZ = boostZ;
   }

   public void setCurrentVelocity(Vec3 currentVelocity) {
      this.currentVelocity = currentVelocity;
   }
}
