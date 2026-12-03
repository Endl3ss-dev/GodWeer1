package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.ChatFormatting;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;

public class TestModule extends Module {
   private final ActionScheduler actionScheduler = new ActionScheduler();
   private final ElapsedTimer elapsedTimer = new ElapsedTimer();
   private boolean З诶 = false;
   private int Щ6 = -1;
   private int Щ8 = -1;
   private final EventListener<PlayerTickEvent> playerTickEventListener = this::Я;
   private final EventListener<MovementInputEvent> movementInputEventListener = this::method_32;
   private static final String MODULE_NAME = new String("Test");
   private static final String хЛ5 = new String("Шар Крови");
   private static final String хЛэ = new String("ball");
   private static final String хЛ2 = new String("Шар Крови");
   private static final float хЛ6 = 15.0F;
   private static final long хЛ8 = 1000L;

   private void method_33_44b() {
      int var1 = this.Щ6;
      Runnable var2 = () -> this.actionScheduler.Е(40, var1);
      this.actionScheduler.З(хЛэ, var2, this.actionScheduler::е1);
      this.Щ6 = -1;
   }

   public void method_32(MovementInputEvent var1) {
      if (this.сТ() && ChatFormatting.stripFormatting(MC.player.getOffhandItem().getHoverName().getString()).equalsIgnoreCase(хЛ2)) {
         this.З诶 = true;
         var1.setSneaking(true);
         this.elapsedTimer.reset();
      }
   }

   public TestModule() {
      super(MODULE_NAME, "", ModuleCategory.MISC);
   }

   public void Я(PlayerTickEvent var1) {
      if (this.см()) {
         this.method_33_44b();
      }
   }

   private boolean см() {
      if (this.сТ()) {
         this.Щ6 = TrackedInventoryActions.findNamedMenuSlot(хЛ5);
         if (this.Щ6 >= 0) {
            this.Щ8 = this.Щ6;
         }
      } else if (this.З诶 && this.Щ8 != -1) {
         this.Щ6 = this.Щ8;
         this.Щ8 = -1;
         this.З诶 = false;
      }

      return this.Щ6 >= 0;
   }

   private boolean сТ() {
      for (Player var2 : MC.level.players()) {
         if (!DimasikClient.getInstance().getManagers().getFriends().containsName(var2.getGameProfile().name())) {
            return MC.player.distanceTo(var2) < 15.0F
               && var2.getHealth() <= 2.0F
               && !var2.getOffhandItem().getItem().equals(Items.TOTEM_OF_UNDYING)
               && this.elapsedTimer.hasElapsed(1000L);
         }
      }

      return false;
   }
}
