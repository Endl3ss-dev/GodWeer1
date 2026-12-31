package sg.ec;

/**
 * Posted at the RETURN of {@code LivingEntity.jumpFromGround} for the local player
 * (glear seam of LiquidBounce's PlayerAfterJumpEvent — the LB mixin posts on the same
 * method; glear already has PlayerJumpEvent on HEAD, so the after-jump moment needs its
 * own event, plan §7 phase 4).
 */
public final class PlayerAfterJumpEvent implements Event {
}
