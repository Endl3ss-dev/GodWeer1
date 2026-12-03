package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Comparator;
import java.util.Optional;
import java.util.function.Function;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.world.entity.player.Player;

public final class SelectedPlayerHighlight {
   public static final int HIGHLIGHT_COLOR = 16733525;
   private static volatile String selectedName;
   private static final int TEXT_COLOR = 16733525;

   public static String getSelectedName() {
      return selectedName;
   }

   public static Component colorComponent(Component component) {
      if (component == null) {
         return null;
      } else {
         MutableComponent result = Component.empty();
         component.visit((var1x, var2) -> {
            if (!var2.isEmpty()) {
               result.append(Component.literal(var2).setStyle(var1x.withColor(16733525)));
            }

            return Optional.empty();
         }, Style.EMPTY);
         return result;
      }
   }

   public static void clear() {
      selectedName = null;
   }

   private SelectedPlayerHighlight() {
   }

   public static <T> Comparator<T> prioritizeSelected(Comparator<T> base, Function<T, String> nameOf) {
      String selected = selectedName;
      return Comparator.<T, Boolean>comparing(var2x -> selected == null || !selected.equalsIgnoreCase(nameOf.apply((T)var2x))).thenComparing(base);
   }

   public static boolean isSelected(Player player) {
      return player != null && isSelected(player.getGameProfile().name());
   }

   public static boolean isSelected(String name) {
      return hasSelection() && name != null && name.equalsIgnoreCase(selectedName);
   }

   public static void setSelectedName(String name) {
      selectedName = name != null && !name.isBlank() ? name : null;
   }

   public static boolean hasSelection() {
      return selectedName != null && !selectedName.isBlank();
   }
}
