package baritone.process;


import baritone.Baritone;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.pathing.goals.GoalComposite;
import baritone.api.pathing.goals.GoalNear;
import baritone.api.pathing.goals.GoalXZ;
import baritone.api.process.IFollowProcess;
import baritone.api.process.PathingCommand;
import baritone.api.process.PathingCommandType;
import baritone.api.utils.BetterBlockPos;
import baritone.utils.BaritoneProcessHelper;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;

public final class FollowProcess extends BaritoneProcessHelper implements IFollowProcess {
   private Predicate<Entity> filter;
   private List<Entity> cache;
   private boolean into;

   @Override
   public void onLostControl() {
      this.filter = null;
      this.cache = null;
   }

   private boolean followable(Entity var1) {
      if (var1 == null) {
         return false;
      } else if (!var1.isAlive()) {
         return false;
      } else if (var1.equals(this.ctx.player())) {
         return false;
      } else {
         int var2 = Baritone.settings().followTargetMaxDistance.value;
         return var2 != 0 && var1.distanceToSqr(this.ctx.player()) > (double)(var2 * var2) ? false : this.ctx.entitiesStream().anyMatch(var1::equals);
      }
   }

   public FollowProcess(baritone.Baritone var1) {
      super(var1);
   }

   @Override
   public boolean isActive() {
      if (this.filter == null) {
         return false;
      } else {
         this.scanWorld();
         return !this.cache.isEmpty();
      }
   }

   @Override
   public List<Entity> following() {
      return this.cache;
   }

   @Override
   public PathingCommand onTick(boolean var1, boolean var2) {
      this.scanWorld();
      Goal var3 = new GoalComposite(this.cache.stream().map(this::towards).toArray(Goal[]::new));
      return new PathingCommand(var3, PathingCommandType.REVALIDATE_GOAL_AND_PATH);
   }

   @Override
   public String displayName0() {
      return "Following " + this.cache;
   }

   @Override
   public void pickup(Predicate<ItemStack> var1) {
      this.filter = var1xx -> var1xx instanceof ItemEntity && var1.test(((ItemEntity)var1xx).getItem());
      this.into = true;
   }

   @Override
   public void follow(Predicate<Entity> var1) {
      this.filter = var1;
      this.into = false;
   }

   private Goal towards(Entity var1) {
      BlockPos var2;
      if (Baritone.settings().followOffsetDistance.value != 0.0 && !this.into) {
         GoalXZ sx = GoalXZ.fromDirection(
            var1.position(), Baritone.settings().followOffsetDirection.value, Baritone.settings().followOffsetDistance.value
         );
         var2 = new BetterBlockPos((double)sx.getX(), var1.position().y, (double)sx.getZ());
      } else {
         var2 = var1.blockPosition();
      }

      return (Goal)(this.into ? new GoalBlock(var2) : new GoalNear(var2, Baritone.settings().followRadius.value));
   }

   private void scanWorld() {
      this.cache = this.ctx.entitiesStream().filter(this::followable).filter(this.filter).distinct().collect(Collectors.toList());
   }

   @Override
   public Predicate<Entity> currentFilter() {
      return this.filter;
   }
}
