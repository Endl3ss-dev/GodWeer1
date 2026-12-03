package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.FormattedCharSink;
import net.minecraft.world.entity.player.PlayerSkin;
import sg.mx.ChatComponentAccessor;

public final class FakeRekText {
   private static final Set<Component> transformedComponents = Collections.newSetFromMap(new IdentityHashMap<>());
   private static final Set<String> transformedStrings = Collections.newSetFromMap(new IdentityHashMap<>());
   private static final ThreadLocal<Boolean> transforming = ThreadLocal.withInitial(() -> false);

   public static boolean isEnabled() {
      return FakeRekModule.instance != null && FakeRekModule.instance.isEnabled();
   }

   private FakeRekText() {
   }

   public static FormattedCharSequence transformSequence(FormattedCharSequence sequence) {
      if (sequence != null && !(sequence instanceof FakeRekText.TransformedSequence) && isEnabled() && !transforming.get()) {
         MutableComponent component = Component.empty();
         sequence.accept((var1x, var2x, var3x) -> {
            component.append(Component.literal(new String(Character.toChars(var3x))).setStyle(var2x));
            return true;
         });
         Component transformed = transformComponent(component);
         if (transformed == component) {
            return sequence;
         } else {
            transforming.set(true);

            FakeRekText.TransformedSequence var3;
            try {
               var3 = new FakeRekText.TransformedSequence(transformed.getVisualOrderText());
            } finally {
               transforming.remove();
            }

            return var3;
         }
      } else {
         return sequence;
      }
   }

   public static Component transformComponent(Component component) {
      if (component != null && isEnabled() && !transforming.get() && !transformedComponents.contains(component)) {
         transforming.set(true);

         Component transformed;
         try {
            StyledTextReplacements.StyledText text = StyledTextReplacements.flatten(component);
            List replacements = getReplacements(text.text());
            if (!replacements.isEmpty()) {
               transformed = StyledTextReplacements.apply(text, replacements);
               if (transformedComponents.size() > 2048) {
                  transformedComponents.clear();
               }

               transformedComponents.add(transformed);
               if (transformedStrings.size() > 8192) {
                  transformedStrings.clear();
               }

               transformed.visit((var0x, var1x) -> {
                  transformedStrings.add(var1x);
                  return Optional.empty();
               }, Style.EMPTY);
               return transformed;
            }

            transformed = component;
         } finally {
            transforming.remove();
         }

         return transformed;
      } else {
         return component;
      }
   }

   public static PlayerSkin getPlayerSkin(String playerName, PlayerSkin fallback) {
      FakeRekModule module = FakeRekModule.instance;
      return isEnabled() && module.sourceName.getValue().equalsIgnoreCase(playerName) && module.getSkin() != null ? module.getSkin() : fallback;
   }

   private static List<TextReplacementRules.Replacement> getReplacements(String text) {
      FakeRekModule module = FakeRekModule.instance;
      if (!isEnabled()) {
         return List.of();
      } else {
         String localName = Minecraft.getInstance().player == null ? "" : Minecraft.getInstance().player.getGameProfile().name();
         boolean fieldLabel = !TextReplacementRules.findFieldLabel(text).isEmpty();
         if (TextReplacementRules.containsName(text, module.sourceName.getValue())
            || fieldLabel && !localName.isEmpty() && module.sourceName.getValue().equalsIgnoreCase(localName)) {
            ArrayList replacements = new ArrayList();
            if (!module.sourceClan.getValue().isBlank()) {
               TextReplacementRules.addNameReplacements(replacements, text, module.sourceClan.getValue(), module.replacementClan.getValue());
            }

            TextReplacementRules.addRankReplacements(replacements, text, module.replacementRank.getSelectedOption().getName(), fieldLabel);
            if (!module.replacementName.getValue().isBlank()) {
               TextReplacementRules.addNameReplacements(replacements, text, module.sourceName.getValue(), module.replacementName.getValue());
            }

            return TextReplacementRules.selectNonOverlapping(replacements, text.length());
         } else {
            return List.of();
         }
      }
   }

   public static String transformText(String text) {
      if (text != null && isEnabled() && !transforming.get() && !transformedStrings.contains(text)) {
         List replacements = getReplacements(text);
         if (replacements.isEmpty()) {
            return text;
         } else {
            String transformed = TextReplacementRules.apply(text, replacements);
            if (transformedStrings.size() > 8192) {
               transformedStrings.clear();
            }

            transformedStrings.add(transformed);
            return transformed;
         }
      } else {
         return text;
      }
   }

   public static void invalidateCaches() {
      transformedComponents.clear();
      transformedStrings.clear();
      NameProtectText.invalidateReplacementTable();
      Minecraft client = Minecraft.getInstance();
      if (client.gui != null && client.gui.hud != null) {
         ((ChatComponentAccessor)client.gui.hud.getChat()).invokeRefreshTrimmedMessages();
      }
   }

   private static record TransformedSequence(FormattedCharSequence value) implements FormattedCharSequence {
      public boolean accept(FormattedCharSink sink) {
         return this.value.accept(sink);
      }
   }
}
