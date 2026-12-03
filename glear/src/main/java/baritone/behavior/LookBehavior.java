package baritone.behavior;


import baritone.Baritone;
import baritone.api.Settings;
import baritone.api.behavior.ILookBehavior;
import baritone.api.behavior.look.IAimProcessor;
import baritone.api.behavior.look.ITickableAimProcessor;
import baritone.api.event.events.PacketEvent;
import baritone.api.event.events.PlayerUpdateEvent;
import baritone.api.event.events.RotationMoveEvent;
import baritone.api.event.events.TickEvent;
import baritone.api.event.events.WorldEvent;
import baritone.api.event.events.type.EventState;
import baritone.api.utils.IPlayerContext;
import baritone.api.utils.Rotation;
import baritone.behavior.look.ForkableRandom;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;
import java.util.Optional;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import sg.ec.BaritoneRotationStrategy;

public final class LookBehavior extends Behavior implements ILookBehavior {
   private LookBehavior.Target target;
   private Rotation serverRotation;
   private Rotation prevRotation;
   private final LookBehavior.AimProcessor processor;
   private final BaritoneRotationStrategy clientRotation;
   private final Deque<Float> smoothYawBuffer;
   private final Deque<Float> smoothPitchBuffer;

   @Override
   public void onTick(TickEvent var1) {
      if (var1.getType() == TickEvent.Type.OUT) {
         this.clientRotation.release();
      }

      if (var1.getType() == TickEvent.Type.IN) {
         this.processor.tick();
      }
   }

   public void pig() {
      if (this.clientRotation.isPrimaryContext()) {
         if (this.target != null) {
            this.clientRotation.updateTarget(this.processor.peekRotation(this.target.rotation), true);
         } else {
            this.clientRotation.release();
         }
      } else if (this.target != null) {
         Rotation var1 = this.processor.peekRotation(this.target.rotation);
         this.ctx.player().setYRot(var1.getYaw());
      }
   }

   @Override
   public void onPlayerRotationMove(RotationMoveEvent var1) {
      if (this.clientRotation.isPrimaryContext()) {
         if (this.target != null) {
            var1.setYaw(this.ctx.player().getYRot());
            var1.setPitch(this.ctx.player().getXRot());
         }
      } else if (this.target != null) {
         Rotation var2 = this.processor.peekRotation(this.target.rotation);
         var1.setYaw(var2.getYaw());
         var1.setPitch(var2.getPitch());
      }
   }

   @Override
   public void updateTarget(Rotation var1, boolean var2) {
      this.target = new LookBehavior.Target(var1, LookBehavior.Target.Mode.resolve(this.ctx, var2));
      if (this.clientRotation.isPrimaryContext()) {
         this.clientRotation.updateTarget(this.processor.peekRotation(var1), false);
      }
   }

   @Override
   public void onWorldEvent(WorldEvent var1) {
      this.clearRotation();
      this.serverRotation = null;
   }

   public void clearRotation() {
      this.clientRotation.release();
      this.target = null;
      this.prevRotation = null;
   }

   public LookBehavior(baritone.Baritone var1) {
      super(var1);
      this.processor = new LookBehavior.AimProcessor(var1.getPlayerContext());
      this.clientRotation = new BaritoneRotationStrategy(this.ctx);
      this.smoothYawBuffer = new ArrayDeque<>();
      this.smoothPitchBuffer = new ArrayDeque<>();
   }

   public Optional<Rotation> getEffectiveRotation() {
      return Baritone.settings().freeLook.value ? Optional.ofNullable(this.serverRotation) : Optional.empty();
   }

   @Override
   public void onSendPacket(PacketEvent var1) {
      if (var1.getPacket() instanceof ServerboundMovePlayerPacket) {
         ServerboundMovePlayerPacket var2 = (ServerboundMovePlayerPacket)var1.getPacket();
         if (var2 instanceof Rot || var2 instanceof PosRot) {
            this.serverRotation = new Rotation(var2.getYRot(0.0F), var2.getXRot(0.0F));
         }
      }
   }

   @Override
   public IAimProcessor getAimProcessor() {
      return this.processor;
   }

   @Override
   public void onPlayerUpdate(PlayerUpdateEvent var1) {
      if (this.clientRotation.isPrimaryContext()) {
         if (this.target == null) {
            this.clientRotation.release();
         } else if (var1.getState() == EventState.PRE) {
            this.clientRotation.updateTarget(this.processor.peekRotation(this.target.rotation), true);
         } else {
            this.target = null;
         }
      } else if (this.target != null) {
         switch (var1.getState()) {
            case PRE:
               if (this.target.mode == LookBehavior.Target.Mode.NONE) {
                  return;
               }

               this.prevRotation = new Rotation(this.ctx.player().getYRot(), this.ctx.player().getXRot());
               Rotation var2 = this.processor.peekRotation(this.target.rotation);
               this.ctx.player().setYRot(var2.getYaw());
               this.ctx.player().setXRot(var2.getPitch());
               break;
            case POST:
               if (this.prevRotation != null) {
                  this.smoothYawBuffer.addLast(this.target.rotation.getYaw());

                  while (this.smoothYawBuffer.size() > Baritone.settings().smoothLookTicks.value) {
                     this.smoothYawBuffer.removeFirst();
                  }

                  this.smoothPitchBuffer.addLast(this.target.rotation.getPitch());

                  while (this.smoothPitchBuffer.size() > Baritone.settings().smoothLookTicks.value) {
                     this.smoothPitchBuffer.removeFirst();
                  }

                  if (this.target.mode == LookBehavior.Target.Mode.SERVER) {
                     this.ctx.player().setYRot(this.prevRotation.getYaw());
                     this.ctx.player().setXRot(this.prevRotation.getPitch());
                  } else if (this.ctx.player().isFallFlying()
                     ? Baritone.settings().elytraSmoothLook.value
                     : Baritone.settings().smoothLook.value) {
                     this.ctx
                        .player()
                        .setYRot(
                           (float)this.smoothYawBuffer
                              .stream()
                              .mapToDouble(var0 -> (double)var0.floatValue())
                              .average()
                              .orElse((double)this.prevRotation.getYaw())
                        );
                     if (this.ctx.player().isFallFlying()) {
                        this.ctx
                           .player()
                           .setXRot(
                              (float)this.smoothPitchBuffer
                                 .stream()
                                 .mapToDouble(var0 -> (double)var0.floatValue())
                                 .average()
                                 .orElse((double)this.prevRotation.getPitch())
                           );
                     }
                  }

                  this.prevRotation = null;
               }

               this.target = null;
         }
      }
   }

   private abstract static class AbstractAimProcessor implements ITickableAimProcessor {
      protected final IPlayerContext ctx;
      private final ForkableRandom rand;
      private double randomYawOffset;
      private double randomPitchOffset;

      private float nudgeToLevel(float var1) {
         if (var1 < -20.0F) {
            return var1 + 1.0F;
         } else {
            return var1 > 10.0F ? var1 - 1.0F : var1;
         }
      }

      protected abstract Rotation getPrevRotation();

      @Override
      public final ITickableAimProcessor fork() {
         return new LookBehavior.AbstractAimProcessor(this) {
            private Rotation prev;

            {
               Objects.requireNonNull(AbstractAimProcessor.this);
               this.prev = AbstractAimProcessor.this.getPrevRotation();
            }

            @Override
            protected Rotation getPrevRotation() {
               return this.prev;
            }

            @Override
            public Rotation nextRotation(Rotation var1) {
               return this.prev = super.nextRotation(var1);
            }
         };
      }

      private AbstractAimProcessor(LookBehavior.AbstractAimProcessor var1) {
         this.ctx = var1.ctx;
         this.rand = var1.rand.fork();
         this.randomYawOffset = var1.randomYawOffset;
         this.randomPitchOffset = var1.randomPitchOffset;
      }

      @Override
      public final Rotation peekRotation(Rotation var1) {
         Rotation var2 = this.getPrevRotation();
         float sx = var1.getYaw();
         float sxx = var1.getPitch();
         if (sxx == var2.getPitch()) {
            sxx = this.nudgeToLevel(sxx);
         }

         sx = (float)((double)sx + this.randomYawOffset);
         sxx = (float)((double)sxx + this.randomPitchOffset);
         return new Rotation(this.calculateMouseMove(var2.getYaw(), sx), this.calculateMouseMove(var2.getPitch(), sxx)).clamp();
      }

      @Override
      public final void tick() {
         this.randomYawOffset = (this.rand.nextDouble() - 0.5) * Baritone.settings().randomLooking.value;
         this.randomPitchOffset = (this.rand.nextDouble() - 0.5) * Baritone.settings().randomLooking.value;
         double var1 = this.rand.nextDouble() - 0.5;
         if (Math.abs(var1) < 0.1) {
            var1 *= 4.0;
         }

         this.randomYawOffset = this.randomYawOffset + var1 * Baritone.settings().randomLooking113.value;
      }

      private float mouseToAngle(double var1) {
         double var3 = (Double)this.ctx.minecraft().options.sensitivity().get() * 0.6F + 0.2F;
         return (float)(var1 * var3 * var3 * var3 * 8.0) * 0.15F;
      }

      public AbstractAimProcessor(IPlayerContext var1) {
         this.ctx = var1;
         this.rand = new ForkableRandom();
      }

      @Override
      public Rotation nextRotation(Rotation var1) {
         Rotation var2 = this.peekRotation(var1);
         this.tick();
         return var2;
      }

      private double angleToMouse(float var1) {
         float var2 = this.mouseToAngle(1.0);
         return (double)Math.round(var1 / var2);
      }

      private float calculateMouseMove(float var1, float var2) {
         float var3 = var2 - var1;
         double sx = this.angleToMouse(var3);
         return var1 + this.mouseToAngle(sx);
      }

      @Override
      public final void advance(int var1) {
         for (int var2 = 0; var2 < var1; var2++) {
            this.tick();
         }
      }
   }

   private static final class AimProcessor extends LookBehavior.AbstractAimProcessor {
      @Override
      protected Rotation getPrevRotation() {
         return this.ctx.playerRotations();
      }

      public AimProcessor(IPlayerContext var1) {
         super(var1);
      }
   }

   private static class Target {
      public final Rotation rotation;
      public final LookBehavior.Target.Mode mode;

      public Target(Rotation var1, LookBehavior.Target.Mode var2) {
         this.rotation = var1;
         this.mode = var2;
      }

      static enum Mode {
         CLIENT,
         SERVER,
         NONE;

         static LookBehavior.Target.Mode resolve(IPlayerContext var0, boolean var1) {
            Settings var2 = Baritone.settings();
            boolean sx = var2.antiCheatCompatibility.value;
            boolean sxx = var2.blockFreeLook.value;
            if (var0.player().isFallFlying()) {
               return var2.elytraFreeLook.value ? SERVER : CLIENT;
            } else if (var2.freeLook.value) {
               if (var1) {
                  return sxx ? SERVER : CLIENT;
               } else {
                  return sx ? SERVER : NONE;
               }
            } else {
               return CLIENT;
            }
         }
      }
   }
}
