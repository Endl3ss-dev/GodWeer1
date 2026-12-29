package baritone.api.command.helpers;

import baritone.api.BaritoneAPI;
import baritone.api.Settings;
import baritone.api.command.manager.ICommandManager;
import baritone.api.utils.SettingsUtil;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.resources.ResourceLocation;

public class TabCompleteHelper {
   private Stream<String> stream;

   public TabCompleteHelper append(String... var1) {
      return this.append(Stream.of(var1));
   }

   public TabCompleteHelper() {
      this.stream = Stream.empty();
   }

   public TabCompleteHelper prepend(Class<? extends Enum<?>> var1) {
      return this.prepend(Stream.of(var1.getEnumConstants()).map(Enum::name).map(String::toLowerCase));
   }

   public TabCompleteHelper(List<String> var1) {
      this.stream = var1.stream();
   }

   public TabCompleteHelper append(Class<? extends Enum<?>> var1) {
      return this.append(Stream.of(var1.getEnumConstants()).map(Enum::name).map(String::toLowerCase));
   }

   public TabCompleteHelper addSettings() {
      return this.append(
         BaritoneAPI.getSettings().allSettings.stream().filter(var0 -> !var0.isJavaOnly()).map(Settings.Setting::getName).sorted(String.CASE_INSENSITIVE_ORDER)
      );
   }

   public TabCompleteHelper filterPrefix(String var1) {
      return this.filter(var1xx -> var1xx.toLowerCase(Locale.US).startsWith(var1.toLowerCase(Locale.US)));
   }

   public TabCompleteHelper filterPrefixNamespaced(String var1) {
      ResourceLocation var2 = ResourceLocation.tryParse(var1);
      if (var2 == null) {
         this.stream = Stream.empty();
         return this;
      } else {
         return this.filterPrefix(var2.toString());
      }
   }

   public TabCompleteHelper filter(Predicate<String> var1) {
      this.stream = this.stream.filter(var1);
      return this;
   }

   public TabCompleteHelper prepend(Stream<String> var1) {
      this.stream = Stream.concat(var1, this.stream);
      return this;
   }

   public TabCompleteHelper addCommands(ICommandManager var1) {
      return this.append(var1.getRegistry().descendingStream().flatMap(var0 -> var0.getNames().stream()).distinct());
   }

   public TabCompleteHelper sort(Comparator<String> var1) {
      this.stream = this.stream.sorted(var1);
      return this;
   }

   public TabCompleteHelper append(Stream<String> var1) {
      this.stream = Stream.concat(this.stream, var1);
      return this;
   }

   public TabCompleteHelper addToggleableSettings() {
      return this.append(
         BaritoneAPI.getSettings().getAllValuesByType(Boolean.class).stream().map(Settings.Setting::getName).sorted(String.CASE_INSENSITIVE_ORDER)
      );
   }

   public TabCompleteHelper sortAlphabetically() {
      return this.sort(String.CASE_INSENSITIVE_ORDER);
   }

   public TabCompleteHelper addModifiedSettings() {
      return this.append(SettingsUtil.modifiedSettings(BaritoneAPI.getSettings()).stream().map(Settings.Setting::getName).sorted(String.CASE_INSENSITIVE_ORDER));
   }

   public TabCompleteHelper map(Function<String, String> var1) {
      this.stream = this.stream.map(var1);
      return this;
   }

   public String[] build() {
      return this.stream.toArray(String[]::new);
   }

   public TabCompleteHelper(String[] var1) {
      this.stream = Stream.of(var1);
   }

   public TabCompleteHelper prepend(String... var1) {
      return this.prepend(Stream.of(var1));
   }

   public Stream<String> stream() {
      return this.stream;
   }
}
