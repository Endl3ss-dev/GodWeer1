package baritone.api.process;

public interface IBaritoneProcess {
   double DEFAULT_PRIORITY = -1.0;

   default double priority() {
      return -1.0;
   }

   String displayName0();

   boolean isActive();

   default String displayName() {
      return !this.isActive() ? "INACTIVE" : this.displayName0();
   }

   boolean isTemporary();

   PathingCommand onTick(boolean var1, boolean var2);

   void onLostControl();
}
