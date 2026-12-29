package sg.ec.compat;
// compat: 1.21.4 uses HoverEvent(ActionSHOW_TEXT, Component). Эта заглушка нужна только как тип для импортов;
public final class ShowText {
   public static net.minecraft.network.chat.HoverEvent of(net.minecraft.network.chat.Component c) {
      return new net.minecraft.network.chat.HoverEvent(net.minecraft.network.chat.HoverEvent.Action.SHOW_TEXT, c);
   }
}
