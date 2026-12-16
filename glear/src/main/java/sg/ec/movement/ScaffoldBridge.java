// Adapted from LiquidBounce Scaffold, Copyright (c) 2015-2026 CCBlueX, GPL-3.0-or-later.
package sg.ec.movement;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.attributes.Attributes;
import org.joml.Vector2f;
import sg.ec.*;

final class ScaffoldBridge implements MinecraftAccess {
   private final BooleanSetting eagle = new BooleanSetting("Eagle", false);
   private final BooleanSetting ground = new BooleanSetting("Eagle OnlyOnGround", true);
   private final SliderSetting blocks = new SliderSetting("BlocksToEagle Min", 0, 0, 10).withStep(1);
   private final SliderSetting blocksMax = new SliderSetting("BlocksToEagle Max", 0, 0, 10).withStep(1).minimumFrom(blocks);
   private final SliderSetting edge = new SliderSetting("Eagle EdgeDistance Min", .01f, .01f, 1.3f).withStep(.01f);
   private final SliderSetting edgeMax = new SliderSetting("Eagle EdgeDistance Max", .05f, .01f, 1.3f).withStep(.01f).minimumFrom(edge);
   private final BooleanSetting telly = new BooleanSetting("Telly", false);
   private final BooleanSetting aimOnTower = new BooleanSetting("AimOnTower", true);
   private final ModeSetting resetMode = ScaffoldModule.choice("ResetMode", "Reset", "Reverse");
   private final SliderSetting straight = new SliderSetting("Straight", 0, 0, 5).withStep(1);
   private final SliderSetting jump = new SliderSetting("Jump Min", 0, 0, 10).withStep(1);
   private final SliderSetting jumpMax = new SliderSetting("Jump Max", 0, 0, 10).withStep(1).minimumFrom(jump);
   private final BooleanSetting head = new BooleanSetting("HeadHitter", false);
   private final SliderSetting headDelay = new SliderSetting("JumpDelay Min", 0, 0, 20).withStep(1);
   private final SliderSetting headMax = new SliderSetting("JumpDelay Max", 0, 0, 20).withStep(1).minimumFrom(headDelay);
   private final SliderSetting breeze = new SliderSetting("Breezily EdgeDistance Min", .45f, .25f, .5f).withStep(.01f);
   private final SliderSetting breezeMax = new SliderSetting("Breezily EdgeDistance Max", .5f, .25f, .5f).withStep(.01f).minimumFrom(breeze);
   final BooleanSetting ledge = new BooleanSetting("Ledge", true);
   private final SliderSetting force = new SliderSetting("ForceSneakBelowCount", 3, 0, 10).withStep(1);
   private final SliderSetting sneak = new SliderSetting("SneakTime Min", 1, 1, 10).withStep(1);
   private final SliderSetting sneakMax = new SliderSetting("SneakTime Max", 1, 1, 10).withStep(1).minimumFrom(sneak);
   private final MultiToggleSetting modes = new MultiToggleSetting("Modes", new SettingOption("Jump", true),
      new SettingOption("Sneak"), new SettingOption("StopInput"), new SettingOption("Backwards"));
   private final ModeSetting safe = new ModeSetting("SafeWalk", 1, new SettingOption("None"), new SettingOption("Safe"), new SettingOption("OnEdge"));
   private final ModeSetting edgeMode = ScaffoldModule.choice("OnEdge Mode", "Stop", "Invert", "Center").visibleWhen(this::onEdge);
   private final SliderSetting distanceMin = new SliderSetting("Distance Min", .1f, .05f, .5f).withStep(.01f).visibleWhen(this::onEdge);
   private final SliderSetting distanceMax = new SliderSetting("Distance Max", .15f, .05f, .5f).withStep(.01f).minimumFrom(distanceMin).visibleWhen(this::onEdge);
   private final SliderSetting keep = new SliderSetting("Keep Min", 1, 1, 20).withStep(1).visibleWhen(this::onEdge);
   private final SliderSetting keepMax = new SliderSetting("Keep Max", 2, 1, 20).withStep(1).minimumFrom(keep).visibleWhen(this::onEdge);
   private final SliderSetting edgeSneak = new SliderSetting("Sneak Min", 0, 0, 20).withStep(1).visibleWhen(this::onEdge);
   private final SliderSetting edgeSneakMax = new SliderSetting("Sneak Max", 0, 0, 20).withStep(1).minimumFrom(edgeSneak).visibleWhen(this::onEdge);
   private final BooleanSetting edgeJump = new BooleanSetting("OnEdge Jump", false).visibleWhen(this::onEdge);
   private int overwrite;
   private BlockPos lastSafe;
   boolean safeWalk() { return safe.is("Safe"); }
   private double safeDistance;
   private boolean onEdge() { return safe.is("OnEdge"); }

   private int skip, air, grounded, wait, side, headCooldown, sneakTicks;
   private boolean right;
   private double edgeDistance, sideDistance;
   private long lastAir;

   void register(ScaffoldModule module, BooleanSetting down, BooleanSetting stabilize, BooleanSetting ceiling) {
      eagle.visibleWhen(module::normal);
      ground.visibleWhen(() -> module.normal() && eagle.getValue());
      for (SliderSetting setting : new SliderSetting[]{blocks, blocksMax, edge, edgeMax}) {
         setting.visibleWhen(() -> module.normal() && eagle.getValue());
      }
      telly.visibleWhen(module::normal);
      aimOnTower.visibleWhen(() -> module.normal() && telly.getValue());
      resetMode.visibleWhen(() -> module.normal() && telly.getValue());
      for (SliderSetting setting : new SliderSetting[]{straight, jump, jumpMax}) {
         setting.visibleWhen(() -> module.normal() && telly.getValue());
      }
      head.visibleWhen(module::normal);
      headDelay.visibleWhen(() -> module.normal() && head.getValue());
      headMax.visibleWhen(() -> module.normal() && head.getValue());
      breeze.visibleWhen(module::breezily);
      breezeMax.visibleWhen(module::breezily);
      for (SliderSetting setting : new SliderSetting[]{force, sneak, sneakMax}) {
         setting.visibleWhen(() -> module.godBridge() && ledge.getValue());
      }
      modes.visibleWhen(() -> module.godBridge() && ledge.getValue());
      module.addSettings(eagle, new MinMaxSetting("BlocksToEagle", blocks, blocksMax),
         new MinMaxSetting("EdgeDistance", edge, edgeMax), ground,
         telly, resetMode, straight, new MinMaxSetting("Jump", jump, jumpMax), aimOnTower,
         down, stabilize, ceiling, head, new MinMaxSetting("JumpDelay", headDelay, headMax),
         modes, force, new MinMaxSetting("SneakTime", sneak, sneakMax),
         new MinMaxSetting("EdgeDistance", breeze, breezeMax));
   }

   void registerSafeWalk(ScaffoldModule module) {
      module.addSettings(safe, new MinMaxSetting("Distance", distanceMin, distanceMax),
         new MinMaxSetting("Keep", keep, keepMax), edgeMode, new MinMaxSetting("Sneak", edgeSneak, edgeSneakMax), edgeJump);
   }

   static int sample(SliderSetting low, SliderSetting high) {
      int min = low.getValue().intValue();
      int max = high.getValue().intValue();
      return max <= min ? min : ThreadLocalRandom.current().nextInt(min, max + 1);
   }

   static double distance(SliderSetting low, SliderSetting high) {
      double min = low.getValue(), max = high.getValue();
      return max <= min ? min : ThreadLocalRandom.current().nextDouble(min, max);
   }

   void reset() {
      skip = air = grounded = side = headCooldown = sneakTicks = 0;
      lastSafe = null;
      overwrite = 0;
      safeDistance = distance(distanceMin, distanceMax);
      lastAir = 0;
      right = false;
      wait = sample(jump, jumpMax);
      edgeDistance = distance(edge, edgeMax);
      sideDistance = .45;
   }

   void tick(LocalPlayer player) {
      if (player.onGround()) {
         grounded++;
         air = 0;
      } else {
         lastAir = System.currentTimeMillis();
         air++;
      }
      if (headCooldown > 0) headCooldown--;
      if (sneakTicks > 0) sneakTicks--;
   }

   void jumped() {
      grounded = 0;
      wait = sample(jump, jumpMax);
   }

   boolean pauseAim(boolean towering) {
      return telly.getValue() && air <= straight.getValue() && grounded >= wait && !(towering && aimOnTower.getValue());
   }

   boolean reverse() { return resetMode.is("Reverse"); }

   private boolean canJumpTwoBlocks(LocalPlayer p) {
      double factor = MC.level.getBlockState(p.blockPosition()).getBlock().getJumpFactor();
      if (factor == 1) {
         BlockPos support = BlockPos.containing(p.getX(), p.getY()-.500001, p.getZ());
         factor = MC.level.getBlockState(support).getBlock().getJumpFactor();
      }
      double velocity = p.getAttributeValue(Attributes.JUMP_STRENGTH)*factor + p.getJumpBoostPower();
      double height = 0;
      while (velocity > 0 && height < 2) {
         height += velocity;
         velocity = (velocity-.08)*.98;
      }
      return height >= 2;
   }

   void placed() {
      if (!eagle.getValue()) return;
      if (skip == 0) {
         skip = sample(blocks, blocksMax);
         edgeDistance = distance(edge, edgeMax);
      } else skip--;
   }

   private boolean open(double x, double z) {
      return MC.level.getBlockState(BlockPos.containing(x, MC.player.getY() - 1, z)).canBeReplaced();
   }

   void input(ScaffoldModule module, MovementInputEvent input, int count, double[] direction) {
      LocalPlayer p = MC.player;
      double x = p.getX(), z = p.getZ();
      boolean moving = direction != null && (direction[0] != 0 || direction[1] != 0);
      if (module.normal()) {
         if (eagle.getValue() && skip == 0 && !p.getAbilities().flying && (!ground.getValue() || p.onGround())) {
            double scale = moving ? edgeDistance / Math.hypot(direction[0], direction[1]) : 0;
            if (open(x, z) || moving && open(x + direction[0] * scale, z + direction[1] * scale)) input.setSneaking(true);
         }
         if (moving && p.onGround()) {
            if (telly.getValue() && count > 0 && (reverse() || grounded >= wait && (!module.hasRotation() || straight.getValue() == 0))) input.setJumping(true);
            if (head.getValue() && headCooldown == 0) {
               BlockPos above = p.blockPosition().above(2);
               if (!MC.level.getBlockState(above).getCollisionShape(MC.level, above).isEmpty()) {
                  input.setJumping(true);
                  headCooldown = sample(headDelay, headMax) + 1;
               }
            }
         }
      } else if (module.breezily() && moving && (open(x, z) || System.currentTimeMillis() - lastAir <= 500)) {
         int facing = Math.floorMod(Math.round(p.getYRot() / 90f), 4);
         double offset = facing % 2 == 0 ? x - Math.floor(x) : z - Math.floor(z);
         int next = offset > 1 - sideDistance ? 1 : offset < sideDistance ? -1 : 0;
         if (facing >= 2) next = -next;
         if (next != 0 && side != next) {
            side = next;
            sideDistance = distance(breeze, breezeMax);
         }
         input.setLeftPressed(side == -1);
         input.setRightPressed(side == 1);
         input.setLeftImpulse(-side);
      }
      if (onEdge()) {
         double speed = Math.hypot(p.getDeltaMovement().x, p.getDeltaMovement().z);
         if (moving && p.onGround() && !input.isSneaking()) {
            double scale = Math.min(speed, safeDistance) / Math.hypot(direction[0], direction[1]);
            boolean danger = open(x + direction[0]*scale, z + direction[1]*scale);
            if (danger && lastSafe != null) {
               var next = InputPredictor.simulateLocalPlayer(1).pos;
               double cx = lastSafe.getX()+.5, cz = lastSafe.getZ()+.5;
               if (Math.hypot(next.x-cx, next.z-cz) <= Math.hypot(x-cx, z-cz)) return;
            }
            if (danger && overwrite == 0) {
               overwrite = sample(keep, keepMax);
               safeDistance = distance(distanceMin, distanceMax);
            }
            if (danger && sneakTicks == 0) sneakTicks = sample(edgeSneak, edgeSneakMax);
         }
         if (p.onGround() && !open(x,z)) lastSafe = p.blockPosition();
         if (overwrite > 0) {
            overwrite--;
            float forward = 0, left = 0;
            if (edgeMode.is("Invert")) {
               forward = -input.getForwardImpulse();
               left = -input.getLeftImpulse();
            } else if (edgeMode.is("Center") || Math.hypot(p.getDeltaMovement().x, p.getDeltaMovement().z) > .05) {
               double yaw = Math.toRadians(p.getYRot());
               double cx = (lastSafe == null ? Math.floor(x) : lastSafe.getX()) + .5 - x;
               double cz = (lastSafe == null ? Math.floor(z) : lastSafe.getZ()) + .5 - z;
               forward = (float)Math.signum(cz * Math.cos(yaw) - cx * Math.sin(yaw));
               left = (float)Math.signum(cx * Math.cos(yaw) + cz * Math.sin(yaw));
            }
            setDirection(input, forward, left);
            input.setJumping(edgeJump.getValue());
         }
      }
      if (ledge.getValue() && p.onGround() && moving && open(x + p.getDeltaMovement().x, z + p.getDeltaMovement().z)) {
         if (module.godBridge() && module.needsLedgeAction()) {
            String mode = "Sneak";
            if (count >= force.getValue()) {
               boolean avoidJump = canJumpTwoBlocks(p);
               int choices = 0;
               for (int i = 0; i < modes.getValue().size(); i++) {
                  SettingOption option = modes.getValue().get(i);
                  if (avoidJump && option.getName().equals("Jump")) continue;
                  if (option.isSelected() && ThreadLocalRandom.current().nextInt(++choices) == 0) mode = option.getName();
               }
            }
            switch (mode) {
               case "Jump" -> input.setJumping(true);
               case "StopInput" -> setDirection(input, 0, 0);
               case "Backwards" -> setDirection(input, -1, input.getLeftImpulse());
               default -> sneakTicks = sample(sneak, sneakMax);
            }
         } else if (count == 0) sneakTicks = 1;
      }
      if (sneakTicks > 0) input.setSneaking(true);
   }

   private static void setDirection(MovementInputEvent event, float forward, float left) {
      event.setForwardImpulse(forward);
      event.setLeftImpulse(left);
      event.setForwardPressed(forward > 0);
      event.setBackwardPressed(forward < 0);
      event.setLeftPressed(left > 0);
      event.setRightPressed(left < 0);
   }

   void rotate(Vector2f look, double[] direction, boolean god) {
      if (direction == null) {
         look.set((float)Math.floor(look.x / 90) * 90 + 45, 75);
         return;
      }
      float yaw = (float)Math.rint((Math.toDegrees(Math.atan2(-direction[0], direction[1])) + 180) / 45) * 45;
      if (yaw % 90 != 0) {
         look.set(yaw, 75.6f);
      } else if (!god) {
         look.set(yaw, 80);
      } else {
         if (MC.player.onGround()) {
            double x = MC.player.getX(), z = MC.player.getZ();
            double cos = Math.cos(Math.toRadians(yaw)), sin = Math.sin(Math.toRadians(yaw));
            right = Math.floor(x + cos * .5) != Math.floor(x) || Math.floor(z + sin * .5) != Math.floor(z);
            if (open(x, z) && open(x - sin * .6, z + cos * .6)) right = !right;
         }
         look.set(yaw + (right ? 45 : -45), 75.7f);
      }
   }
}
