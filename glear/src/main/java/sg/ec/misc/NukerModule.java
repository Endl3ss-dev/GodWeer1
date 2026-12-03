package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Objects;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Vector2f;
import sg.mx.MultiPlayerGameModeAccessor;

public final class NukerModule extends Module {
   private final SliderSetting speedSetting;
   private final SliderSetting maxHeightSetting;
   private final BooleanSetting breakAllBlocksSetting;
   private final RotationStrategy rotationStrategy;
   private final TickCooldown tickCooldown;
   private BlockPos л;
   private BlockPos Д;
   private Block field_417__Block_1j1uo5r;
   private ClientLevel з;
   private ClientLevel р;
   private boolean Но;
   private final EventListener<ClientWorldTickEvent> clientWorldTickEventListener;
   private final EventListener<PlayerSyncEvent.Post> postListener;
   private static final String MODULE_NAME = new String("Nuker");
   private static final String MODULE_DESCRIPTION = new String("Наводится на выбранные блоки и ломает их");
   private static final String х1И = new String("Скорость");
   private static final float х19 = 3.0F;
   private static final float х1к = 10.0F;
   private static final String х13 = new String("Максимальная высота");
   private static final float х1衣 = 3.0F;
   private static final float х1Х = 5.0F;
   private static final String х11 = new String("Ломать все блоки");
   private static final double х1н = 0.49;
   private static final double х1_ = 0.49;
   private static final double х10 = 0.49;
   private static final double х1у = 1.0E-10;

   private BlockHitResult Ц(BlockPos var1, Vec3 var2) {
      if (!this.method_435__boolean(var1)) {
         return null;
      } else {
         Vec3 var3 = Vec3.atCenterOf(var1);
         BlockHitResult sx = this.Ц(var2, var3, var1);
         if (sx != null) {
            return sx;
         } else {
            for (Direction sxx : Direction.values()) {
               sx = this.Ц(var2, var3.add((double)sxx.getStepX() * 0.49, (double)sxx.getStepY() * 0.49, (double)sxx.getStepZ() * 0.49), var1);
               if (sx != null) {
                  return sx;
               }
            }

            return null;
         }
      }
   }

   public boolean ЗН() {
      return this.isEnabled()
         && this.л != null
         && this.з == MC.level
         && this.ЗЛ()
         && DimasikClient.getInstance().getManagers().getRotationRequests().getActiveStrategy() == this.rotationStrategy;
   }

   private void шЗ() {
      if (this.Но) {
         DimasikClient.getInstance().getManagers().getModules().getAutoTool().endExternalControl();
         this.Но = false;
      }
   }

   private void ш诶() {
      this.шМ();
      this.шЗ();
      this.л = null;
      this.з = null;
      DimasikClient.getInstance().getManagers().getRotationRequests().complete(this.rotationStrategy);
   }

   private void 诶(PlayerSyncEvent.Post var1) {
      this.ш3();
      if (!this.ЗЛ() || !this.ЗН() || !this.method_435__boolean(this.л)) {
         this.ш诶();
      } else if (var1.isConnectionOpen() && var1.isPositionMatched()) {
         ObservedMovementPackets.Snapshot var2 = ObservedMovementPackets.ш(
            MC.player.connection.getConnection(),
            var1.getPosition().x,
            var1.getPosition().y,
            var1.getPosition().z,
            var1.getYaw(),
            var1.getPitch(),
            var1.isOnGround(),
            MC.player.horizontalCollision
         );
         if (var2.rotationKnown() && var2.positionKnown()) {
            Vec3 var3 = new Vec3(var2.x(), var2.y(), var2.z());
            if (!(var3.distanceToSqr(var1.getPosition()) > 1.0E-10)) {
               Vec3 var4 = var3.add(0.0, (double)MC.player.getEyeHeight(), 0.0);
               Vec3 var5 = var4.add(Vec3.directionFromRotation(var2.pitch(), var2.yaw()).scale(MC.player.blockInteractionRange()));
               BlockHitResult var6 = this.Ц(var4, var5, this.л);
               if (var6 != null && (this.Д != null || this.tickCooldown.hasElapsed(MC.player.tickCount, this.speedSetting.getValue().intValue())) && this.Зя()) {
                  if (this.Д != null && !this.Д.equals(this.л)) {
                     this.шМ();
                  }

                  BlockState var7 = MC.level.getBlockState(this.л);
                  EventBus var8 = DimasikClient.getInstance().getEventBus();
                  BlockDamageEvent var9 = new BlockDamageEvent(var7, this.л, BlockDamageEvent.Phase.START, var6.getDirection());
                  var8.post(var9);
                  if (!var9.isCancelled() && this.ЗН()) {
                     if (this.Д == null || MC.player.getAbilities().instabuild) {
                        ((MultiPlayerGameModeAccessor)MC.gameMode).setBlockBreakingCooldown(0);
                     }

                     BlockPos var10 = this.л;

                     try {
                        if (MC.gameMode.continueDestroyBlock(var10, var6.getDirection())) {
                           this.Д = var10;
                           this.field_417__Block_1j1uo5r = var7.getBlock();
                           MC.player.swing(InteractionHand.MAIN_HAND);
                        }
                     } finally {
                        var8.post(new BlockDamageEvent(var7, var10, BlockDamageEvent.Phase.STOP, var6.getDirection()));
                     }

                     this.ш3();
                  } else {
                     this.шМ();
                     this.шЗ();
                  }
               }
            }
         }
      }
   }

   private void ш3() {
      if (this.Д != null && this.з == MC.level && MC.player != null && !MC.level.getBlockState(this.Д).is(this.field_417__Block_1j1uo5r)) {
         this.tickCooldown.mark(MC.player.tickCount);
         if (this.Д.equals(this.л)) {
            this.л = null;
         }

         this.Д = null;
         this.field_417__Block_1j1uo5r = null;
      }
   }

   private void й(ClientWorldTickEvent var1) {
      ClientManagers var2 = DimasikClient.getInstance().getManagers();
      RotationRequestManager var3 = var2.getRotationRequests();
      if (this.р != MC.level) {
         this.tickCooldown.reset();
         this.р = MC.level;
      }

      if (this.ЗЛ()
         && var2.getRotationStrategies().getSelectedStrategy() == null
         && !var2.getModules().getCrystalAura().у西()
         && (var3.getActiveStrategy() == null || var3.getActiveStrategy() == this.rotationStrategy)) {
         if (this.з != MC.level) {
            this.ш诶();
         }

         this.з = MC.level;
         this.ш3();
         BlockHitResult var4 = this.л == null ? null : this.Ц(this.л);
         if (var4 == null) {
            this.шМ();
            this.л = null;
            Vec3 var5 = MC.player.getEyePosition();
            double var6 = Double.POSITIVE_INFINITY;
            BlockPos var8 = MC.player.blockPosition();
            int var9 = (int)Math.ceil(MC.player.blockInteractionRange());

            for (BlockPos var11 : BlockPos.betweenClosed(var8.offset(-var9, 0, -var9), var8.offset(var9, this.maxHeightSetting.getValue().intValue() - 1, var9))) {
               if (this.method_435__boolean(var11)) {
                  double var12 = var5.distanceToSqr(Vec3.atCenterOf(var11));
                  if (!(var12 >= var6)) {
                     BlockHitResult var14 = this.Ц(var11);
                     if (var14 != null) {
                        var6 = var12;
                        this.л = var11.immutable();
                        var4 = var14;
                     }
                  }
               }
            }
         }

         if (var4 == null) {
            this.ш诶();
         } else {
            this.rotationStrategy.setTargetPosition(var4.getLocation());
            if (!var3.request(this.rotationStrategy, 1, 5)) {
               this.ш诶();
            }
         }
      } else {
         this.ш诶();
      }
   }

   private BlockHitResult Ц(Vec3 var1, Vec3 var2, BlockPos var3) {
      BlockHitResult var4 = MC.level.clip(new ClipContext(var1, var2, net.minecraft.world.level.ClipContext.Block.OUTLINE, Fluid.NONE, MC.player));
      double var5 = MC.player.blockInteractionRange();
      return var4.getType() == Type.BLOCK && var4.getBlockPos().equals(var3) && var1.distanceToSqr(var4.getLocation()) <= var5 * var5 ? var4 : null;
   }

   private boolean method_435__boolean(BlockPos var1) {
      if (!MC.level.hasChunkAt(var1)) {
         return false;
      } else {
         int var2 = var1.getY() - MC.player.blockPosition().getY();
         if (var2 >= 0 && var2 < this.maxHeightSetting.getValue().intValue()) {
            BlockState var3 = MC.level.getBlockState(var1);
            return !var3.isAir()
               && var3.getDestroySpeed(MC.level, var1) >= 0.0F
               && (
                  this.breakAllBlocksSetting.getValue()
                     || DimasikClient.getInstance().getManagers().getNukerBlocks().contains(BuiltInRegistries.BLOCK.getKey(var3.getBlock()).toString())
               );
         } else {
            return false;
         }
      }
   }

   public NukerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.speedSetting = new SliderSetting(х1И, 3.0F, 1.0F, 10.0F).withStep(1.0F);
      this.maxHeightSetting = new SliderSetting(х13, 3.0F, 2.0F, 5.0F).withStep(1.0F);
      this.breakAllBlocksSetting = new BooleanSetting(х11, false);
      this.rotationStrategy = new RotationStrategy(null) {
         private static final float ЕшП = -90.0F;
         private static final float Ешф = 90.0F;

         {
            Objects.requireNonNull(NukerModule.this);
         }

         @Override
         public Vector2f step(Vector2f var1, Vector2f var2) {
            double var3 = MouseSensitivityMath.getCurrentGain();
            return new Vector2f(
               var1.x + MouseSensitivityMath.quantize(Mth.wrapDegrees(var2.x - var1.x), var3),
               Mth.clamp(var1.y + MouseSensitivityMath.quantize(var2.y - var1.y, var3), -90.0F, 90.0F)
            );
         }
      };
      this.tickCooldown = new TickCooldown();
      this.clientWorldTickEventListener = this::й;
      this.postListener = this::诶;
      this.rotationStrategy.setCaptureCameraOnActivation(true);
      this.addSettings(new Setting[]{this.speedSetting, this.maxHeightSetting, this.breakAllBlocksSetting});
   }

   @Override
   public void onDisable() {
      this.ш诶();
      this.tickCooldown.reset();
      DimasikClient.getInstance().getManagers().getRotationRequests().cancel(this.rotationStrategy);
      DimasikClient.getInstance().getServices().getRequestedRotationService().releaseStrategy(this.rotationStrategy);
   }

   private boolean ЗЛ() {
      return MC.level != null
         && MC.player != null
         && MC.gameMode != null
         && !MC.player.isSpectator()
         && MC.player.isAlive()
         && !MC.player.isUsingItem()
         && !DimasikClient.getInstance().getManagers().getModules().getFreeCam().ый();
   }

   private void шМ() {
      if (this.Д != null
         && this.з == MC.level
         && MC.gameMode != null
         && MC.gameMode.isDestroying()
         && this.Д.equals(((MultiPlayerGameModeAccessor)MC.gameMode).getDestroyBlockPos())) {
         MC.gameMode.stopDestroyBlock();
      }

      this.Д = null;
      this.field_417__Block_1j1uo5r = null;
   }

   private BlockHitResult Ц(BlockPos var1) {
      return this.Ц(var1, MC.player.getEyePosition());
   }

   private boolean Зя() {
      AutoToolModule var1 = DimasikClient.getInstance().getManagers().getModules().getAutoTool();
      if (this.Но && !var1.isExternallyControlled()) {
         this.Но = false;
      }

      if (!this.Но) {
         if (var1.isExternallyControlled()) {
            return false;
         }

         this.Но = var1.beginExternalControl();
      }

      return true;
   }
}
