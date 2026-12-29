package baritone.api.command.helpers;

import baritone.api.command.argument.IArgConsumer;
import baritone.api.command.exception.CommandException;
import baritone.api.command.exception.CommandInvalidTypeException;
import baritone.api.utils.Helper;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public class Paginator<E> implements Helper {
   public final List<E> entries;
   public int pageSize = 8;
   public int page = 1;

   public int getMaxPage() {
      return (this.entries.size() - 1) / this.pageSize + 1;
   }

   public static <T> void paginate(IArgConsumer var0, List<T> var1, Function<T, Component> var2, String var3) throws CommandException {
      paginate(var0, new Paginator<>(var1), null, var2, var3);
   }

   public void display(Function<E, Component> var1, String var2) {
      int var3 = (this.page - 1) * this.pageSize;

      for (int sx = var3; sx < var3 + this.pageSize; sx++) {
         if (sx < this.entries.size()) {
            this.logDirect(new Component[]{var1.apply(this.entries.get(sx))});
         } else {
            this.logDirect("--", ChatFormatting.DARK_GRAY);
         }
      }

      boolean sxx = var2 != null && this.validPage(this.page - 1);
      boolean sxxx = var2 != null && this.validPage(this.page + 1);
      MutableComponent sxxxx = Component.literal("<<");
      if (sxx) {
         sxxxx.setStyle(
            sxxxx.getStyle()
               .withClickEvent(new net.minecraft.network.chat.ClickEvent(net.minecraft.network.chat.ClickEvent.Action.RUN_COMMAND, String.format("%s %d", var2, this.page - 1)))
               .withHoverEvent(new net.minecraft.network.chat.HoverEvent(net.minecraft.network.chat.HoverEvent.Action.SHOW_TEXT, Component.literal("Click to view previous page")))
         );
      } else {
         sxxxx.setStyle(sxxxx.getStyle().withColor(ChatFormatting.DARK_GRAY));
      }

      MutableComponent sxxxxx = Component.literal(">>");
      if (sxxx) {
         sxxxxx.setStyle(
            sxxxxx.getStyle()
               .withClickEvent(new net.minecraft.network.chat.ClickEvent(net.minecraft.network.chat.ClickEvent.Action.RUN_COMMAND, String.format("%s %d", var2, this.page + 1)))
               .withHoverEvent(new net.minecraft.network.chat.HoverEvent(net.minecraft.network.chat.HoverEvent.Action.SHOW_TEXT, Component.literal("Click to view next page")))
         );
      } else {
         sxxxxx.setStyle(sxxxxx.getStyle().withColor(ChatFormatting.DARK_GRAY));
      }

      MutableComponent sxxxxxx = Component.literal("");
      sxxxxxx.setStyle(sxxxxxx.getStyle().withColor(ChatFormatting.GRAY));
      sxxxxxx.append(sxxxx);
      sxxxxxx.append(" | ");
      sxxxxxx.append(sxxxxx);
      sxxxxxx.append(String.format(" %d/%d", this.page, this.getMaxPage()));
      this.logDirect(new Component[]{sxxxxxx});
   }

   public static <T> void paginate(IArgConsumer var0, List<T> var1, Runnable var2, Function<T, Component> var3, String var4) throws CommandException {
      paginate(var0, new Paginator<>(var1), var2, var3, var4);
   }

   public static <T> void paginate(IArgConsumer var0, Paginator<T> var1, Runnable var2, Function<T, Component> var3, String var4) throws CommandException {
      int var5 = 1;
      var0.requireMax(1);
      if (var0.hasAny()) {
         var5 = var0.getAs(Integer.class);
         if (!var1.validPage(var5)) {
            throw new CommandInvalidTypeException(var0.consumed(), String.format("a valid page (1-%d)", var1.getMaxPage()), var0.consumed().getValue());
         }
      }

      var1.skipPages(var5 - var1.page);
      if (var2 != null) {
         var2.run();
      }

      var1.display(var3, var4);
   }

   public static <T> void paginate(IArgConsumer var0, List<T> var1, Function<T, Component> var2) throws CommandException {
      paginate(var0, new Paginator<>(var1), null, var2, null);
   }

   public void display(Function<E, Component> var1) {
      this.display(var1, null);
   }

   public static <T> void paginate(IArgConsumer var0, Paginator<T> var1, Function<T, Component> var2) throws CommandException {
      paginate(var0, var1, null, var2, null);
   }

   public static <T> void paginate(IArgConsumer var0, Paginator<T> var1, Runnable var2, Function<T, Component> var3) throws CommandException {
      paginate(var0, var1, var2, var3, null);
   }

   public static <T> void paginate(IArgConsumer var0, T[] var1, Runnable var2, Function<T, Component> var3) throws CommandException {
      paginate(var0, Arrays.asList(var1), var2, var3, null);
   }

   public static <T> void paginate(IArgConsumer var0, Paginator<T> var1, Function<T, Component> var2, String var3) throws CommandException {
      paginate(var0, var1, null, var2, var3);
   }

   public Paginator<E> setPageSize(int var1) {
      this.pageSize = var1;
      return this;
   }

   public Paginator<E> skipPages(int var1) {
      this.page += var1;
      return this;
   }

   public static <T> void paginate(IArgConsumer var0, T[] var1, Function<T, Component> var2, String var3) throws CommandException {
      paginate(var0, Arrays.asList(var1), null, var2, var3);
   }

   public Paginator(E... var1) {
      this.entries = Arrays.asList(var1);
   }

   public static <T> void paginate(IArgConsumer var0, T[] var1, Runnable var2, Function<T, Component> var3, String var4) throws CommandException {
      paginate(var0, Arrays.asList(var1), var2, var3, var4);
   }

   public static <T> void paginate(IArgConsumer var0, List<T> var1, Runnable var2, Function<T, Component> var3) throws CommandException {
      paginate(var0, new Paginator<>(var1), var2, var3, null);
   }

   public boolean validPage(int var1) {
      return var1 > 0 && var1 <= this.getMaxPage();
   }

   public static <T> void paginate(IArgConsumer var0, T[] var1, Function<T, Component> var2) throws CommandException {
      paginate(var0, Arrays.asList(var1), null, var2, null);
   }

   public Paginator(List<E> var1) {
      this.entries = var1;
   }
}
