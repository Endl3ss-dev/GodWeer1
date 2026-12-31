package sg.ec;

/** A disclosure header, not a feature switch. Folding never changes saved values. */
public final class SettingGroup extends ActionSetting {
   private final String closed, open;

   public SettingGroup(String name) {
      super(name);
      closed = "+  " + name;
      open = "−  " + name;
      method_418__ActionSetting_1k40qf3(); // inline action, not a separate module page
      onAction(() -> setValue(!getValue()));
   }

   @Override public String getName() { return getValue() ? open : closed; }

   public void include(Setting<?> child) {
      var original = child.getVisibility();
      child.setVisibility(() -> getValue() && getVisibility().getAsBoolean() && original.getAsBoolean());
   }
}
