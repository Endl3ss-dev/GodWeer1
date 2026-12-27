package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.world.inventory.ContainerInput;

public class ActionScheduler implements MinecraftAccess {
   private final CopyOnWriteArrayList<ActionScheduler.ScheduledAction> Н = new CopyOnWriteArrayList<>();
   private static final CopyOnWriteArrayList<ActionScheduler.ActionProgress> Щ = new CopyOnWriteArrayList<>();
   private final EventListener<PlayerTickEvent> playerTickEventListener = this::Щ;
   private final EventListener<MovementInputEvent> movementInputEventListener = this::э;

   private void method_36(ActionScheduler.ScheduledAction var1) {
      if (!FlightMovementHelper.method_37_420()) {
         if (var1.method_439__Runnable_1c18r9tArray1().length > 1) {
            if (var1.method_428__YvQ8YAKwP8VnKbHr_56h1e7().hasElapsed(var1.зу())) {
               var1.method_439__Runnable_1c18r9tArray1()[var1.з诶()].run();
               var1.б必(var1.з诶() + 1);
               var1.method_428__YvQ8YAKwP8VnKbHr_56h1e7().reset();
            }
         } else {
            var1.method_439__Runnable_1c18r9tArray1()[var1.з诶()].run();
            this.Н.remove(var1);
         }

         if (var1.з诶() >= var1.method_439__Runnable_1c18r9tArray1().length) {
            this.Н.remove(var1);
         }
      }
   }

   public EventListener<MovementInputEvent> method_34__EventListener_1gvw892() {
      return this.movementInputEventListener;
   }

   public void З(String var1, Runnable var2, Runnable var3) {
      for (ActionScheduler.ScheduledAction var5 : this.Н) {
         if (var5.ОO().equals(var1)) {
            return;
         }
      }

      this.Н.add(new ActionScheduler.ScheduledAction(var1, var2, var3, ActionScheduler.ExecutionMode.LEGIT));
   }

   public void З(String var1, int var2, Runnable var3, Runnable... var4) {
      for (ActionScheduler.ScheduledAction var6 : this.Н) {
         if (var6.ОO().equals(var1)) {
            return;
         }
      }

      ActionScheduler.ScheduledAction var7 = new ActionScheduler.ScheduledAction(var1, var4, var3, ActionScheduler.ExecutionMode.LEGIT);
      var7.бы(var2);
      this.Н.add(var7);
   }

   public void method_36(String var1, int var2, Runnable... var3) {
      for (ActionScheduler.ScheduledAction var5 : this.Н) {
         if (var5.ОO().equals(var1)) {
            return;
         }
      }

      ActionScheduler.ScheduledAction var6 = new ActionScheduler.ScheduledAction(var1, var3, null, ActionScheduler.ExecutionMode.LEGIT);
      var6.бы(var2);
      this.Н.add(var6);
   }

   private void З(ActionScheduler.ScheduledAction var1) {
      if (var1.method_439__Runnable_1c18r9tArray1().length > 1) {
         if (var1.method_428__YvQ8YAKwP8VnKbHr_56h1e7().hasElapsed(var1.зу())) {
            var1.method_439__Runnable_1c18r9tArray1()[var1.з诶()].run();
            var1.б必(var1.з诶() + 1);
            var1.method_428__YvQ8YAKwP8VnKbHr_56h1e7().reset();
         }
      } else {
         var1.method_439__Runnable_1c18r9tArray1()[var1.з诶()].run();
         this.Н.remove(var1);
      }

      if (var1.з诶() >= var1.method_439__Runnable_1c18r9tArray1().length) {
         this.Н.remove(var1);
      }
   }

   public void е1() {
      if (MC.gui.screen() == null) {
         MC.player.connection.send(new ServerboundContainerClosePacket(0));
      }
   }

   public void В(String var1, int var2, Runnable... var3) {
      for (ActionScheduler.ScheduledAction var5 : this.Н) {
         if (var5.ОO().equals(var1)) {
            return;
         }
      }

      ActionScheduler.ScheduledAction var6 = new ActionScheduler.ScheduledAction(var1, var3, null, ActionScheduler.ExecutionMode.MATRIX);
      var6.бы(var2);
      this.Н.add(var6);
   }

   private void В(ActionScheduler.ScheduledAction var1) {
      if (!FlightMovementHelper.method_37_42d()) {
         if (var1.method_439__Runnable_1c18r9tArray1().length > 1) {
            if (var1.method_439__ActionScheduler_rIBDHd5hoETLWqW5_11zg5i0() == ActionScheduler.TickPhase.START
               && var1.method_428__YvQ8YAKwP8VnKbHr_56h1e7().hasElapsed(var1.зу())) {
               var1.method_439__Runnable_1c18r9tArray1()[var1.з诶()].run();
               var1.method_428__YvQ8YAKwP8VnKbHr_56h1e7().reset();
               var1.method_415__YvQ8YAKwP8VnKbHr_56h1e7().reset();
               var1.б必(var1.з诶() + 1);
               if (var1.з诶() >= var1.method_439__Runnable_1c18r9tArray1().length) {
                  var1.й(ActionScheduler.TickPhase.END);
               }
            }
         } else if (var1.method_439__ActionScheduler_rIBDHd5hoETLWqW5_11zg5i0() == ActionScheduler.TickPhase.START) {
            var1.method_439__Runnable_1c18r9tArray1()[var1.з诶()].run();
            var1.й(ActionScheduler.TickPhase.END);
            var1.method_415__YvQ8YAKwP8VnKbHr_56h1e7().reset();
         }

         if (var1.method_439__ActionScheduler_rIBDHd5hoETLWqW5_11zg5i0() == ActionScheduler.TickPhase.END
            && var1.method_415__YvQ8YAKwP8VnKbHr_56h1e7()
               .hasElapsed(DimasikClient.getInstance().getManagers().getModules().getGuiMove().getStopTicksSetting().getValue().intValue())) {
            if (var1.method_415__Runnable_1c18r9t() != null) {
               var1.method_415__Runnable_1c18r9t().run();
            }

            this.Н.remove(var1);
         }
      }
   }

   public EventListener<PlayerTickEvent> method_44e__EventListener_1gvw892() {
      return this.playerTickEventListener;
   }

   public void Е(int var1, int var2) {
      boolean var3 = false;
      int var4 = var1;
      if (var1 < 9) {
         var4 = var1 + 36;
      } else if (var1 == 40) {
         var4 = 45;
      }

      for (ActionScheduler.ActionProgress var6 : method_412__CopyOnWriteArrayList_giui9w()) {
         if (var6.method_425__int() == var4 && var6.method_415__int() == var2) {
            var3 = true;
            break;
         }
      }

      if (!var3) {
         ActionScheduler.ActionProgress var7 = new ActionScheduler.ActionProgress(var4, var2);
         var7.method_426__YvQ8YAKwP8VnKbHr_56h1e7().reset();
         method_412__CopyOnWriteArrayList_giui9w().add(var7);
      }

      MC.gameMode.handleContainerInput(0, var2, var1, ContainerInput.SWAP, MC.player);
   }

   public CopyOnWriteArrayList<ActionScheduler.ScheduledAction> method_417__CopyOnWriteArrayList_giui9w() {
      return this.Н;
   }

   public void З(String var1, int var2, Runnable... var3) {
      for (ActionScheduler.ScheduledAction var5 : this.Н) {
         if (var5.ОO().equals(var1)) {
            return;
         }
      }

      ActionScheduler.ScheduledAction var6 = new ActionScheduler.ScheduledAction(var1, var3, null, ActionScheduler.ExecutionMode.RAGE);
      var6.бы(var2);
      this.Н.add(var6);
   }

   public static CopyOnWriteArrayList<ActionScheduler.ActionProgress> method_412__CopyOnWriteArrayList_giui9w() {
      return Щ;
   }

   public void ь(int var1, int var2) {
      MC.gameMode.handleContainerInput(0, var2, var1, ContainerInput.SWAP, MC.player);
   }

   public void В(String var1, Runnable var2) {
      this.З(var1, var2, null);
   }

   public void З(String var1, Runnable var2) {
      for (ActionScheduler.ScheduledAction var4 : this.Н) {
         if (var4.ОO().equals(var1)) {
            return;
         }
      }

      this.Н.add(new ActionScheduler.ScheduledAction(var1, var2, null, ActionScheduler.ExecutionMode.MATRIX));
   }

   public ActionScheduler() {
      DimasikClient.getInstance().getEventBus().register(this);
   }

   public int Яе() {
      return MC.player.getInventory().selected + 1 > 8 ? MC.player.getInventory().selected - 1 : MC.player.getInventory().selected + 1;
   }

   public void э(MovementInputEvent var1) {
      boolean var2 = true;
      boolean var3 = true;

      for (ActionScheduler.ScheduledAction var5 : this.Н) {
         if (var5.method_439__ActionScheduler_HssiH5rdjrX69veV_1mdxzha().equals(ActionScheduler.ExecutionMode.LEGIT)) {
            var2 = false;
            var3 = false;
            break;
         }

         if (var5.method_439__ActionScheduler_HssiH5rdjrX69veV_1mdxzha().equals(ActionScheduler.ExecutionMode.MATRIX)) {
            var3 = false;
         }
      }

      if (!var2) {
         var1.setForwardPressed(false);
         var1.setBackwardPressed(false);
         var1.setLeftPressed(false);
         var1.setRightPressed(false);
         var1.setJumping(false);
         var1.setSneaking(false);
         var1.setForwardImpulse(KeyboardInput.calculateImpulse(var1.isForwardPressed(), var1.isBackwardPressed()));
         var1.setLeftImpulse(KeyboardInput.calculateImpulse(var1.isLeftPressed(), var1.isRightPressed()));
      }

      if (!var3) {
         var1.setSprinting(false);
      }
   }

   public void Щ(PlayerTickEvent var1) {
      if (!this.ЗД()) {
         this.Н.clear();
      } else {
         for (ActionScheduler.ScheduledAction var3 : this.Н) {
            if (var3.method_439__ActionScheduler_HssiH5rdjrX69veV_1mdxzha().equals(ActionScheduler.ExecutionMode.LEGIT)) {
               this.В(var3);
            } else if (var3.method_439__ActionScheduler_HssiH5rdjrX69veV_1mdxzha().equals(ActionScheduler.ExecutionMode.MATRIX)) {
               this.method_36(var3);
            } else if (var3.method_439__ActionScheduler_HssiH5rdjrX69veV_1mdxzha().equals(ActionScheduler.ExecutionMode.RAGE)) {
               this.З(var3);
            }
         }
      }
   }

   private boolean ЗД() {
      return MC.player != null && MC.level != null && MC.player.isAlive();
   }

   public void еГ() {
      SilentPacketSender.sendSilently(new ServerboundPlayerActionPacket(Action.SWAP_ITEM_WITH_OFFHAND, new BlockPos(0, 0, 0), Direction.DOWN));
   }

   public static class ActionProgress {
      private final int З1;
      private final int Зн;
      private final PlayerTickTimer playerTickTimer = new PlayerTickTimer();

      public int method_415__int() {
         return this.Зн;
      }

      public PlayerTickTimer method_426__YvQ8YAKwP8VnKbHr_56h1e7() {
         return this.playerTickTimer;
      }

      public int method_425__int() {
         return this.З1;
      }

      public ActionProgress(int var1, int var2) {
         this.З1 = var1;
         this.Зн = var2;
      }
   }

   public static enum ExecutionMode {
      LEGIT,
      MATRIX,
      RAGE;
   }

   public static class ScheduledAction {
      private final String ън;
      private final Runnable[] field_417__Runnable_1c18r9tArray1;
      private final Runnable ж;
      private final ActionScheduler.ExecutionMode field_417__ActionScheduler_HssiH5rdjrX69veV_1mdxzha;
      private ActionScheduler.TickPhase field_417__ActionScheduler_rIBDHd5hoETLWqW5_11zg5i0 = ActionScheduler.TickPhase.START;
      private int Аи;
      private int Ае = 0;
      private final PlayerTickTimer Ш = new PlayerTickTimer();
      private final PlayerTickTimer Р = new PlayerTickTimer();

      public String ОO() {
         return this.ън;
      }

      public ActionScheduler.ExecutionMode method_439__ActionScheduler_HssiH5rdjrX69veV_1mdxzha() {
         return this.field_417__ActionScheduler_HssiH5rdjrX69veV_1mdxzha;
      }

      public PlayerTickTimer method_428__YvQ8YAKwP8VnKbHr_56h1e7() {
         return this.Р;
      }

      public void б必(int var1) {
         this.Ае = var1;
      }

      public ScheduledAction(String var1, Runnable var2, Runnable var3, ActionScheduler.ExecutionMode var4) {
         this.ън = var1;
         this.field_417__Runnable_1c18r9tArray1 = new Runnable[]{var2};
         this.ж = var3;
         this.field_417__ActionScheduler_HssiH5rdjrX69veV_1mdxzha = var4;
      }

      public Runnable[] method_439__Runnable_1c18r9tArray1() {
         return this.field_417__Runnable_1c18r9tArray1;
      }

      public int зу() {
         return this.Аи;
      }

      public ScheduledAction(String var1, Runnable[] var2, Runnable var3, ActionScheduler.ExecutionMode var4) {
         this.ън = var1;
         this.field_417__Runnable_1c18r9tArray1 = var2;
         this.ж = var3;
         this.field_417__ActionScheduler_HssiH5rdjrX69veV_1mdxzha = var4;
      }

      public void й(ActionScheduler.TickPhase var1) {
         this.field_417__ActionScheduler_rIBDHd5hoETLWqW5_11zg5i0 = var1;
      }

      public void бы(int var1) {
         this.Аи = var1;
      }

      public ActionScheduler.TickPhase method_439__ActionScheduler_rIBDHd5hoETLWqW5_11zg5i0() {
         return this.field_417__ActionScheduler_rIBDHd5hoETLWqW5_11zg5i0;
      }

      public int з诶() {
         return this.Ае;
      }

      public Runnable method_415__Runnable_1c18r9t() {
         return this.ж;
      }

      public PlayerTickTimer method_415__YvQ8YAKwP8VnKbHr_56h1e7() {
         return this.Ш;
      }
   }

   public static enum TickPhase {
      START,
      END;
   }
}
