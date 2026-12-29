package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Vector2f;
import org.joml.Vector4i;
import sg.mx.FireworkRocketEntityAccessor;

public final class AimbotModule extends Module {
   private final EntityMotionEstimator entityMotionEstimator = new EntityMotionEstimator();
   private final BallisticInterceptSolver field_417__C_0zzPf98yVQfZ15cU_p33mwf = new BallisticInterceptSolver();
   private final AimbotModule.TrackingRotation field_417__AimbotModule_lnnt4VjY12QPmeLt_10zsr8d = new AimbotModule.TrackingRotation();
   private BallisticInterceptSolver.AimSolution field_417__C_0zzPf98yVQfZ15cU_C_7hs48RPfdeLysXhq_h8q8z7;
   private AimbotModule.ShotContext field_417__AimbotModule_q9XFadeVG6SHOtaV_1latuh8;
   private ClientLevel Ь;
   private Player Э;
   private int тд = -1;
   private int тИ = -1;
   private boolean лА;
   private boolean лг;
   private Player Й;
   private final EventListener<PlayerTickEvent> playerTickEventListener = this::гА;
   private final EventListener<PlayerSyncEvent.Post> postListener = new EventListener<PlayerSyncEvent.Post>() {
      {
         Objects.requireNonNull(AimbotModule.this);
      }

      @Override
      public int getPriority() {
         return 100;
      }

      public void onEvent(PlayerSyncEvent.Post event) {
         this.handleEvent(event);
      }

      public void handleEvent(PlayerSyncEvent.Post event) {
         if (AimbotModule.this.лА) {
            AimbotModule.this.пп();
         }
      }
   };
   private final EventListener<HudRenderEvent> hudRenderEventListener = this::УА;
   private static final String MODULE_NAME = new String("Aimbot");
   private static final String MODULE_DESCRIPTION = new String("Автоматически наводится на энтити при спуске стрелы");
   private static final double field_30_43d = -0.1;
   private static final double field_30_5f = -0.1;
   private static final double field_30_30 = -0.1;
   private static final double field_30_443 = 0.3;
   private static final double field_30_49 = 256.0;
   private static final double field_30_44b = 0.91F;
   private static final double field_30_448 = 0.98F;
   private static final double field_30_446 = 50.0;
   private static final double уЕ = 6.0;
   private static final double уЗ = 4.0;
   private static final double уН = 1024.0;
   private static final double уЩ = 1024.0;
   private static final float уа = 0.1F;
   private static final float ус = 3.0F;
   private static final float ух = 16.0F;
   private static final float у必 = 16.0F;
   private static final float уП = 32.0F;
   private static final float уф = 32.0F;
   private static final String ул = new String("dimasik");
   private static final String уД = new String("textures/world/cube.png");

   private boolean ИП() {
      return this.field_417__AimbotModule_q9XFadeVG6SHOtaV_1latuh8 != null
         && this.field_417__AimbotModule_q9XFadeVG6SHOtaV_1latuh8.world() == MC.level
         && this.field_417__AimbotModule_q9XFadeVG6SHOtaV_1latuh8.shooter() == MC.player
         && MC.getConnection() != null;
   }

   private void гА(PlayerTickEvent var1) {
      this.пб();
      if (MC.player != null && MC.level != null) {
         this.тд = MC.player.tickCount;
         if (this.field_417__AimbotModule_q9XFadeVG6SHOtaV_1latuh8 == null) {
            if (!this.И6() && this.ИВ()) {
               this.Й = this.г(this.Й);
               this.г(this.Й, Ф(MC.player.getTicksUsingItem()), MC.player.getEyePosition().add(0.0, -0.1, 0.0), MC.player.onGround());
            } else {
               this.п4();
            }
         } else if (!this.лА && !this.И6() && this.И3() && MC.player.tickCount - this.field_417__AimbotModule_q9XFadeVG6SHOtaV_1latuh8.tick() <= 2) {
            this.п弟();
         } else {
            this.пп();
         }
      }
   }

   public boolean Ив() {
      return this.isEnabled()
         && MC.player != null
         && this.Ь == MC.level
         && this.Э == MC.player
         && (this.field_417__AimbotModule_q9XFadeVG6SHOtaV_1latuh8 != null || this.тИ == MC.player.tickCount);
   }

   private boolean ИВ() {
      return MC.player != null && MC.level != null && MC.player.isUsingItem() && MC.player.getUseItem().is(Items.BOW);
   }

   private boolean И3() {
      return this.ИП()
         && MC.player.isAlive()
         && this.ИВ()
         && MC.player.getUsedItemHand() == this.field_417__AimbotModule_q9XFadeVG6SHOtaV_1latuh8.hand()
         && MC.player.getUseItem() == this.field_417__AimbotModule_q9XFadeVG6SHOtaV_1latuh8.bow()
         && MC.player.getItemInHand(this.field_417__AimbotModule_q9XFadeVG6SHOtaV_1latuh8.hand())
            == this.field_417__AimbotModule_q9XFadeVG6SHOtaV_1latuh8.bow();
   }

   private void пу() {
      DimasikClient.getInstance().getManagers().getRotationRequests().cancel(this.field_417__AimbotModule_lnnt4VjY12QPmeLt_10zsr8d);
      DimasikClient.getInstance().getServices().getRequestedRotationService().releaseStrategy(this.field_417__AimbotModule_lnnt4VjY12QPmeLt_10zsr8d);
   }

   private boolean И6() {
      return DimasikClient.getInstance().getManagers().getModules().getAirStuck().isEnabled();
   }

   @Override
   public void onDisable() {
      this.пп();
      this.п4();
   }

   private boolean Я(Player var1) {
      if (!var1.isFallFlying()) {
         return false;
      } else {
         for (FireworkRocketEntity var3 : MC.level.getEntitiesOfClass(FireworkRocketEntity.class, var1.getBoundingBox().inflate(4.0), Entity::isAlive)) {
            if (((FireworkRocketEntityAccessor)var3).dimasik$getAttachedEntity() == var1) {
               return true;
            }
         }

         return false;
      }
   }

   private void УА(HudRenderEvent var1) {
      if (!this.И6()
         && this.field_417__C_0zzPf98yVQfZ15cU_C_7hs48RPfdeLysXhq_h8q8z7 != null
         && this.Й != null
         && (this.ИВ() || this.field_417__AimbotModule_q9XFadeVG6SHOtaV_1latuh8 != null)) {
         Vector2f var2 = ScreenProjection.projectToScreen(this.field_417__C_0zzPf98yVQfZ15cU_C_7hs48RPfdeLysXhq_h8q8z7.targetPosition());
         if (var2 != null) {
            GuiRenderContext.drawTexture(
               var2.x - 16.0F,
               var2.y - 16.0F,
               32.0F,
               32.0F,
               0.0F,
               new Vector4i(
                  ThemeEditor.Я(ThemeColorRole.MAIN),
                  ThemeEditor.Я(ThemeColorRole.MAIN),
                  ThemeEditor.Я(ThemeColorRole.MAIN_TWO),
                  ThemeEditor.Я(ThemeColorRole.MAIN_TWO)
               ),
               ResourceLocation.fromNamespaceAndPath(ул, уД)
            );
         }
      }
   }

   private void пп() {
      boolean var1 = this.И3() && MC.gameMode != null;
      this.field_417__AimbotModule_q9XFadeVG6SHOtaV_1latuh8 = null;
      this.лА = false;

      try {
         if (var1) {
            this.тИ = MC.player.tickCount;
            this.лг = true;
            MC.gameMode.releaseUsingItem(MC.player);
         }
      } finally {
         this.лг = false;
         this.пу();
      }
   }

   private boolean г(Player var1, double var2, Vec3 var4, boolean var5) {
      this.field_417__C_0zzPf98yVQfZ15cU_C_7hs48RPfdeLysXhq_h8q8z7 = null;
      if (this.Ь(var1) && !(var2 < 0.3)) {
         Vec3 var6 = var1.getPositionCodec().getBase();
         if (var6.distanceToSqr(var1.position()) > 256.0) {
            var6 = var1.position();
         }

         float var7 = var1.getInterpolation().yRot();
         float var8 = var1.getInterpolation().xRot();
         EntityMotionEstimator.Snapshot var9 = this.entityMotionEstimator.update(var1.getId(), MC.player.tickCount, var6, var1.getKnownMovement(), var7, var8);
         double var10 = this.method_435__double() + (double)var9.age();
         AABB var12 = var1.getBoundingBox().move(var9.position().subtract(var1.position()));
         MobEffectInstance var13 = var1.getEffect(MobEffects.LEVITATION);
         MotionProjection.Physics var14 = new MotionProjection.Physics(
            var1.onGround(),
            var1.isFallFlying(),
            var1.getAbilities().flying,
            var1.isInWater() || var1.isInLava(),
            var1.onClimbable(),
            var1.hasEffect(MobEffects.SLOW_FALLING),
            var13 == null ? -1 : var13.getAmplifier(),
            this.Я(var1),
            var1.isNoGravity() ? 0.0 : var1.getGravity(),
            0.91F,
            0.98F,
            (double)var1.maxUpStep(),
            var7,
            var8
         );
         List<AABB> var15 = MotionProjection.projectBounds(
            var12,
            var9,
            var14,
            64 + (int)Math.ceil(var10) + 1,
            (var1xx, var2x) -> Entity.collideBoundingBox(var1, var2x, var1xx, MC.level, List.of()),
            PlayerMotionPredictor::intersectsCobweb
         );
         Vec3 var16 = MC.player.getKnownMovement();
         Vec3 var17 = new Vec3(var16.x, var5 ? 0.0 : var16.y, var16.z);
         final HashMap<BlockPos, Boolean> var18 = new HashMap<>();
         BallisticInterceptSolver.CollisionWorld var19 = new BallisticInterceptSolver.CollisionWorld() {
            {
               Objects.requireNonNull(AimbotModule.this);
            }

            @Override
            public boolean т(Vec3 var1) {
               BlockPos var2x = BlockPos.containing(var1);
               return var18.computeIfAbsent(var2x, var0 -> MinecraftAccess.MC.level.getFluidState(var0).is(FluidTags.WATER));
            }

            @Override
            public double с(Vec3 var1, Vec3 var2x) {
               BlockHitResult var3 = MinecraftAccess.MC
                  .level
                  .clipIncludingBorder(new ClipContext(var1, var2x, Block.COLLIDER, Fluid.NONE, MinecraftAccess.MC.player));
               return var3.getType() == Type.MISS ? Double.POSITIVE_INFINITY : var1.distanceTo(var3.getLocation());
            }
         };
         this.field_417__C_0zzPf98yVQfZ15cU_C_7hs48RPfdeLysXhq_h8q8z7 = this.field_417__C_0zzPf98yVQfZ15cU_p33mwf
            .В(var4, var17, var2, var3 -> MotionProjection.interpolateBounds(var15, var10 + var3), var19);
         return this.field_417__C_0zzPf98yVQfZ15cU_C_7hs48RPfdeLysXhq_h8q8z7 != null;
      } else {
         return false;
      }
   }

   private double method_435__double() {
      if (MC.getConnection() == null) {
         return 0.0;
      } else {
         PlayerInfo var1 = MC.getConnection().getPlayerInfo(MC.player.getUUID());
         return var1 == null ? 0.0 : Math.clamp((double)var1.getLatency() / 50.0, 0.0, 6.0);
      }
   }

   private void п4() {
      this.Й = null;
      this.field_417__C_0zzPf98yVQfZ15cU_C_7hs48RPfdeLysXhq_h8q8z7 = null;
      this.entityMotionEstimator.reset();
   }

   private void п弟() {
      this.Й = this.г(this.Й);
      if (!this.г(this.Й, Ф(MC.player.getTicksUsingItem() + 1), MC.player.getEyePosition().add(0.0, -0.1, 0.0), MC.player.onGround())) {
         this.пп();
      } else {
         this.field_417__AimbotModule_lnnt4VjY12QPmeLt_10zsr8d.弟(this.field_417__C_0zzPf98yVQfZ15cU_C_7hs48RPfdeLysXhq_h8q8z7);
         RequestedRotationService var1 = DimasikClient.getInstance().getServices().getRequestedRotationService();
         boolean var2 = var1.getStrategy() != null;
         if (!DimasikClient.getInstance().getManagers().getRotationRequests().request(this.field_417__AimbotModule_lnnt4VjY12QPmeLt_10zsr8d, 1, 45)) {
            this.пп();
         } else {
            if (!var2) {
               var1.getAppliedRotation().set(MC.player.getYRot(), MC.player.getXRot());
            }

            this.лА = true;
         }
      }
   }

   public boolean т(Player var1) {
      if (this.isEnabled() && !this.лг && var1 == MC.player) {
         this.пб();
         if (this.field_417__AimbotModule_q9XFadeVG6SHOtaV_1latuh8 != null) {
            if (this.И3()) {
               return true;
            }

            this.пп();
         }

         if (this.ИВ() && !this.И6() && !MC.player.isPassenger() && MC.player.isAlive()) {
            this.Й = this.г(this.Й);
            if (!this.г(this.Й, Ф(MC.player.getTicksUsingItem()), MC.player.getEyePosition().add(0.0, -0.1, 0.0), MC.player.onGround())) {
               return false;
            } else {
               this.field_417__AimbotModule_q9XFadeVG6SHOtaV_1latuh8 = new AimbotModule.ShotContext(
                  MC.level, MC.player, MC.player.getUsedItemHand(), MC.player.getUseItem(), MC.player.tickCount
               );
               this.лА = false;
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void пб() {
      if (this.Ь != MC.level || this.Э != MC.player || MC.player != null && MC.player.tickCount < this.тд) {
         this.field_417__AimbotModule_q9XFadeVG6SHOtaV_1latuh8 = null;
         this.лА = false;
         this.тИ = -1;
         this.п4();
         this.пу();
         this.Ь = MC.level;
         this.Э = MC.player;
         this.тд = MC.player == null ? -1 : MC.player.tickCount;
      }
   }

   public Player method_37__Player_z1vgfo() {
      return this.Й;
   }

   @Override
   public void onEnable() {
      this.Ь = MC.level;
      this.Э = MC.player;
      this.тд = MC.player == null ? -1 : MC.player.tickCount;
      this.field_417__AimbotModule_q9XFadeVG6SHOtaV_1latuh8 = null;
      this.лА = false;
      this.тИ = -1;
      this.п4();
   }

   public AimbotModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
   }

   private static double Ф(int var0) {
      float var1 = BowItem.getPowerForTime(var0);
      return var1 < 0.1F ? 0.0 : (double)(var1 * 3.0F);
   }

   private Player г(Player var1) {
      if (this.Ь(var1)) {
         return var1;
      } else {
         Player var2 = null;
         double var3 = 1024.0;

         for (Player var6 : MC.level.players()) {
            if (this.Ь(var6)) {
               double var7 = MC.player.distanceToSqr(var6);
               if (var7 < var3 || var7 == var3 && (var2 == null || var6.getId() < var2.getId())) {
                  var2 = var6;
                  var3 = var7;
               }
            }
         }

         if (var2 != var1) {
            this.entityMotionEstimator.reset();
         }

         return var2;
      }
   }

   private boolean Ь(Player var1) {
      if (MC.player != null
         && MC.level != null
         && var1 != null
         && var1 != MC.player
         && var1.level() == MC.level
         && var1.isAlive()
         && !var1.isRemoved()
         && !var1.isSpectator()
         && !(MC.player.distanceToSqr(var1) > 1024.0)) {
         ClientManagers var2 = DimasikClient.getInstance().getManagers();
         return !var2.getFriends().containsName(var1.getGameProfile().name()) && !var2.getModules().getAntiBot().Е2.contains(var1);
      } else {
         return false;
      }
   }

   private static record ShotContext(ClientLevel world, Player shooter, InteractionHand hand, ItemStack bow, int tick) {
   }

   private static final class TrackingRotation extends RotationStrategy {
      private final Vector2f O = new Vector2f();
      private static final float х诶с = -90.0F;
      private static final float х诶х = 90.0F;
      private static final float х诶必 = -90.0F;
      private static final float х诶П = 90.0F;

      @Override
      public Vector2f getDesiredRotation() {
         return this.O;
      }

      private TrackingRotation() {
         super(Vec3.ZERO);
         this.setCaptureCameraOnActivation(true);
      }

      @Override
      public Vector2f step(Vector2f var1, Vector2f var2) {
         double var3 = MouseSensitivityMath.getCurrentGain();
         float var5 = var1.x + MouseSensitivityMath.quantize(Mth.wrapDegrees(var2.x - var1.x), var3);
         float var6 = var1.y + MouseSensitivityMath.quantize(Mth.clamp(var2.y, -90.0F, 90.0F) - var1.y, var3);
         return new Vector2f(var5, Mth.clamp(var6, -90.0F, 90.0F));
      }

      private void 弟(BallisticInterceptSolver.AimSolution var1) {
         this.O.set(var1.yaw(), var1.pitch());
         this.setTargetPosition(var1.targetPosition());
      }
   }
}
