package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Vector2f;

public final class AttackReadiness implements MinecraftAccess {
   private static final String НЕ8 = new String("This is a utility class and cannot be instantiated");
   private static final float НЕ4 = 1.5F;
   private static final float НЕя = 0.92F;
   private static final float НЕ5 = 1.5F;
   private static final float НЕэ = 0.92F;
   private static final float НЕ2 = 1.5F;
   private static final float НЕ6 = 0.92F;
   /**
    * Partial tick passed to {@code getAttackStrengthScale} when "Синхронизация с тпс" is on.
    *
    * <p>This used to be {@code ServerTickRateEstimator.getTickRateDelta()}, which returns
    * {@code clampedTps - 20.0} — a delta around zero, not a multiplier. Below 20 TPS it went
    * negative, and at full 20 TPS it was exactly {@code 0.0}, so the attack strength reported by
    * vanilla was 0 and the gate blocked every attack until the 10-tick timer expired. Whenever it
    * did pass, it passed on a nearly uncharged cooldown, which is why hits landed for a fraction of
    * a heart. sk 26.2 uses a plain {@code 1.0F} here (see AttackAuraModule.canAttack), so this
    * mirrors sk and the module's own {@code canAttack} consistently.
    */
   private static final float TPS_SYNC_PARTIAL_TICK = 1.0F;
   private static final PlayerTickTimer с = new PlayerTickTimer();

   public static boolean 衣(LivingEntity var0, AttackReadiness.Settings var1) {
      boolean var2 = MC.player.distanceTo(var0) <= var1.Щв;
      boolean sx = MC.player.getAttackStrengthScale(var1.Зь ? TPS_SYNC_PARTIAL_TICK : 1.5F) > 0.92F;
      boolean sxx = с.hasElapsed(10);
      boolean sxxx = !var1.З8 || MC.player.fallDistance > 0.0 && !MC.player.onGround() || var1.Зю && MC.player.onGround() && !MC.options.keyJump.isDown();
      boolean sxxxx = MC.player.isInWater() && !MC.options.keyJump.isDown()
         || MC.player.isSwimming()
         || MC.level.getBlockState(BlockPos.containing(MC.player.getEyePosition())).getBlock() == Blocks.WATER;
      boolean sxxxxx = MC.player.isInLava() || MC.player.onClimbable() || MC.player.getAbilities().flying || ((WebSlowdownState)MC.player).dimas$isInWeb();
      boolean sxxxxxx = !var1.ЗМ || !MC.player.isUsingItem();
      boolean sxxxxxxx = !var1.Зи || RaycastHelper.Л(new Vector2f(MC.player.getYRot(), MC.player.getXRot()), (double)var1.Щв).getType() != Type.BLOCK;
      boolean sxxxxxxxx = var1.Зч && var2 && sxx && sx && sxxxxxxx && sxxxxxx && (sxxx || sxxxxx || sxxxx);
      if (sxxxxxxxx && var1.Зе) {
         с.reset();
      }

      return sxxxxxxxx;
   }

   public static boolean т(LivingEntitySnapshot.MotionState var0, LivingEntitySnapshot.MotionState var1, AttackReadiness.Settings var2) {
      ModuleRegistry var3 = DimasikClient.getInstance().getManagers().getModules();
      if (var0 == null) {
         return false;
      } else {
         boolean var4 = var0.method_417__Vec3_1tpvibv().distanceTo(var1.method_417__Vec3_1tpvibv()) <= (double)var2.Щв;
         boolean var5 = var0.с(var2.Зь ? TPS_SYNC_PARTIAL_TICK : 1.5F) > 0.92F;
         boolean var6 = с.hasElapsed(10 - var0.method_32_441());
         boolean var7 = !var2.З8 || var0.method_41d__double() > 0.0 && !var0.I5() || var2.Зю && var0.I5() && !MC.options.keyJump.isDown();
         boolean var8 = MC.level.getBlockState(BlockPos.containing(var0.method_417__Vec3_1tpvibv())).getBlock() == Blocks.WATER && !MC.options.keyJump.isDown()
            || MC.player.isSwimming()
            || MC.level.getBlockState(BlockPos.containing(var0.method_417__Vec3_1tpvibv().add(0.0, (double)MC.player.getEyeHeight(), 0.0))).getBlock()
               == Blocks.WATER;
         boolean var9 = MC.level.getBlockState(BlockPos.containing(var0.method_417__Vec3_1tpvibv())).getBlock() == Blocks.LAVA
            || MC.level.getBlockState(BlockPos.containing(var0.method_417__Vec3_1tpvibv())).is(BlockTags.CLIMBABLE)
            || MC.player.getAbilities().flying
            || ((WebSlowdownState)MC.player).dimas$isInWeb();
         boolean var10 = !var2.Зм || RaycastHelper.И(new Vector2f(MC.player.getYRot(), MC.player.getXRot()), (double)var2.Щв).getType() == Type.ENTITY;
         boolean var11 = !var2.ЗМ || !MC.player.isUsingItem();
         boolean var12 = !var2.Зи || RaycastHelper.Л(new Vector2f(MC.player.getYRot(), MC.player.getXRot()), (double)var2.Щв).getType() != Type.BLOCK;
         boolean var13 = var3.getAirStuck().isEnabled() || var3.getFreeCam().isEnabled();
         return var2.Зч && var4 && var6 && var5 && var10 && var12 && var11 && (var7 || var9 || var8 || var13);
      }
   }

   private AttackReadiness() {
      throw new UnsupportedOperationException(НЕ8);
   }

   /**
    * Gate for the 1.8 burst clock (see AuraBurst): distance, aim ray, block ray (the
    * "Не бить через стены" bypass) and don't-attack-while-using from the same Settings,
    * but deliberately without the attack-strength scale, the crit conditions and the
    * 10-tick timer reset that {@link #т(LivingEntity, Settings)} enforces — the burst
    * clock owns the cadence in that mode.
    */
   public static boolean burstReady(LivingEntity var0, AttackReadiness.Settings var1) {
      boolean var2 = MC.player.distanceTo(var0) <= var1.Щв;
      boolean var3 = !var1.Зм || RaycastHelper.И(new Vector2f(MC.player.getYRot(), MC.player.getXRot()), (double)var1.Щв).getType() == Type.ENTITY;
      boolean var4 = !var1.Зи || RaycastHelper.Л(new Vector2f(MC.player.getYRot(), MC.player.getXRot()), (double)var1.Щв).getType() != Type.BLOCK;
      boolean var5 = !var1.ЗМ || !MC.player.isUsingItem();
      return var1.Зч && var2 && var3 && var4 && var5;
   }

   public static boolean т(LivingEntity var0, AttackReadiness.Settings var1) {
      boolean var2 = MC.player.distanceTo(var0) <= var1.Щв;
      boolean var3 = MC.player.getAttackStrengthScale(var1.Зь ? TPS_SYNC_PARTIAL_TICK : 1.5F) > 0.92F;
      boolean var4 = с.hasElapsed(10);
      boolean var5 = !var1.З8 || MC.player.fallDistance > 0.0 && !MC.player.onGround() || var1.Зю && MC.player.onGround() && !MC.options.keyJump.isDown();
      boolean var6 = MC.player.isInWater() && !MC.options.keyJump.isDown()
         || MC.player.isSwimming()
         || MC.level.getBlockState(BlockPos.containing(MC.player.getEyePosition())).getBlock() == Blocks.WATER;
      boolean var7 = MC.player.isInLava() || MC.player.onClimbable() || MC.player.getAbilities().flying || ((WebSlowdownState)MC.player).dimas$isInWeb();
      boolean var8 = !var1.Зм || RaycastHelper.И(new Vector2f(MC.player.getYRot(), MC.player.getXRot()), (double)var1.Щв).getType() == Type.ENTITY;
      boolean var9 = !var1.ЗМ || !MC.player.isUsingItem();
      boolean var10 = !var1.Зи || RaycastHelper.Л(new Vector2f(MC.player.getYRot(), MC.player.getXRot()), (double)var1.Щв).getType() != Type.BLOCK;
      boolean var11 = var1.Зч && var2 && var4 && var3 && var8 && var10 && var9 && (var5 || var7 || var6);
      if (var11 && var1.Зе) {
         с.reset();
      }

      return var11;
   }

   public static class Settings {
      private float Щв = 3.0F;
      private boolean З8 = false;
      private boolean Зю = false;
      private boolean Зм = false;
      private boolean Зь = false;
      private boolean Зи = false;
      private boolean Зе = false;
      private boolean ЗМ = false;
      private boolean Зч = true;
      private static final float а9Ю = 3.0F;

      public void Ю(boolean var1) {
         this.Зь = var1;
      }

      public void а(boolean var1) {
         this.Зм = var1;
      }

      public void method_34(boolean var1) {
         this.Зю = var1;
      }

      public void method_30(boolean var1) {
         this.Зе = var1;
      }

      public void Л(boolean var1) {
         this.З8 = var1;
      }

      public void э(float var1) {
         this.Щв = var1;
      }

      public void Ж(boolean var1) {
         this.Зи = var1;
      }

      public void э(boolean var1) {
         this.ЗМ = var1;
      }

      public void ж(boolean var1) {
         this.Зч = var1;
      }
   }
}
