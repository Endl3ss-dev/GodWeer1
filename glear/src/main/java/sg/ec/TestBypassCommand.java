package sg.ec;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.List;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import sg.ec.measure.BypassSessionStore;
import sg.ec.movement.TestBypassModule;

/**
 * {@code .testbypass} — drives {@link TestBypassModule} and the session store on disk.
 *
 * <p>Sessions exist so a series of runs lands in one file instead of becoming scattered notes. Every
 * attempt inside a session is numbered, so it can be pointed at afterwards with {@code view}.
 */
public final class TestBypassCommand extends ClientCommand {
   private static final String LABEL_NAME = new String("название");
   private static final String LABEL_NUMBER = new String("номер");

   public TestBypassCommand() {
      super("testbypass", "tb");
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> root) {
      root.executes(context -> this.usage())
         .then(
            this.literal("create")
               .executes(context -> this.create("default"))
               .then(
                  this.argument(LABEL_NAME, StringArgumentType.greedyString())
                     .executes(context -> this.create(context.getArgument(LABEL_NAME, String.class)))
               )
         )
         .then(
            this.literal("del")
               .then(
                  this.argument(LABEL_NAME, StringArgumentType.greedyString())
                     .executes(context -> this.delete(context.getArgument(LABEL_NAME, String.class)))
               )
         )
         .then(this.literal("list").executes(context -> this.list()))
         .then(
            this.literal("view")
               .then(
                  this.argument(LABEL_NUMBER, IntegerArgumentType.integer(1))
                     .executes(context -> this.view(IntegerArgumentType.getInteger(context, LABEL_NUMBER)))
               )
         )
         .then(this.literal("folder").executes(context -> this.folder()))
         .then(this.literal("path").executes(context -> this.path()))
         .then(this.literal("copy").executes(context -> this.copy()))
         .then(
            this.literal("use")
               .then(
                  this.argument(LABEL_NAME, StringArgumentType.greedyString())
                     .executes(context -> this.use(context.getArgument(LABEL_NAME, String.class)))
               )
         )
         .then(this.literal("start").executes(context -> this.start("")))
         .then(this.literal("stop").executes(context -> this.stop()));
   }

   private TestBypassModule module() {
      return DimasikClient.getInstance().getManagers().getModules().getTestBypass();
   }

   private int usage() {
      ChatMessages.show("Тест байпаса:");
      ChatMessages.show(".testbypass create <название> — создать сессию");
      ChatMessages.show(".testbypass del <название> — удалить сессию");
      ChatMessages.show(".testbypass list — сессии и попытки");
      ChatMessages.show(".testbypass view <номер> — содержимое попытки");
      ChatMessages.show(".testbypass folder — открыть папку сессий");
      ChatMessages.show(".testbypass path — показать пути и их состояние");
      ChatMessages.show(".testbypass copy — скопировать весь лог в буфер обмена");
      ChatMessages.show(".testbypass use <название> — выбрать сессию без создания");
      ChatMessages.show(".testbypass start | stop — начать или закончить попытку");
      return 1;
   }

   private int create(String name) {
      TestBypassModule module = this.module();
      if (module == null) {
         ChatMessages.show("Модуль TestBypass не найден.");
         return 0;
      }
      module.createSession(name);
      return 1;
   }

   private int delete(String name) {
      TestBypassModule module = this.module();
      if (module == null) {
         return 0;
      }
      module.deleteSession(name);
      return 1;
   }

   private int list() {
      TestBypassModule module = this.module();
      if (module == null) {
         return 0;
      }

      List<String> sessions = module.sessions();
      if (sessions.isEmpty()) {
         ChatMessages.show("Сессий нет. Создай: .testbypass create <название>");
         return 1;
      }

      String active = module.session();
      for (String session : sessions) {
         boolean isActive = session.equals(active);
         ChatMessages.show((isActive ? "> " : "  ") + session + (isActive ? " (выбрана)" : ""));
         for (String header : BypassSessionStore.attemptHeaders(session)) {
            ChatMessages.show("    " + header.replace("=== ATTEMPT ", "").replace(" ===", "").trim());
         }
      }
      ChatMessages.show("Всего сессий: " + sessions.size());
      return 1;
   }

   private int view(int number) {
      TestBypassModule module = this.module();
      if (module == null) {
         return 0;
      }
      if (module.session().isBlank()) {
         ChatMessages.show("Сессия не выбрана. .testbypass use <название> или list");
         return 0;
      }
      List<String> lines = module.viewAttempt(number);
      if (lines.isEmpty()) {
         ChatMessages.show("Попытки #" + number + " в сессии \"" + module.session() + "\" нет.");
         return 0;
      }
      for (String line : lines) {
         ChatMessages.show(line);
      }
      return 1;
   }

   /**
    * Opens the sessions folder. {@code Desktop} is looked up reflectively: this is a Minecraft client,
    * where {@code java.desktop} is present but a hard reference would fail to load on a stripped
    * runtime, and the only cost of the lookup failing is printing the path instead.
    */
   private int folder() {
      java.nio.file.Path path = BypassSessionStore.root();
      try {
         java.nio.file.Files.createDirectories(path);
         Class<?> desktopClass = Class.forName("java.awt.Desktop");
         Object desktop = desktopClass.getMethod("getDesktop").invoke(null);
         if (desktop != null && (Boolean)desktopClass.getMethod("isSupported", Class.forName("java.awt.Desktop$Action"))
               .invoke(null, Enum.valueOf((Class)Class.forName("java.awt.Desktop$Action"), "OPEN"))) {
            desktopClass.getMethod("open", java.io.File.class).invoke(desktop, path.toFile());
            ChatMessages.show("Открыл: " + path);
            return 1;
         }
      } catch (Throwable ignored) {
         // Fall through to printing the path; opening a folder is a convenience, not a requirement.
      }
      ChatMessages.show("Папка сессий: " + path);
      return 1;
   }

   /**
    * Prints every path involved and whether it exists. This exists because "the folder is empty" is
    * ambiguous: the game directory may not be the one the user is looking at, the folder may not be
    * writable, or the session may have been created under a name that got sanitized.
    */
   private int path() {
      java.nio.file.Path gameDir = BypassSessionStore.gameDir();
      java.nio.file.Path root = BypassSessionStore.root();
      ChatMessages.show("Игровая папка: " + gameDir);
      ChatMessages.show("Сессии: " + root);
      ChatMessages.show("Корень существует: " + java.nio.file.Files.isDirectory(root)
         + ", доступен для записи: " + (java.nio.file.Files.isDirectory(root) && java.nio.file.Files.isWritable(root)));

      String problem = BypassSessionStore.ensureRoot();
      if (problem != null) {
         ChatMessages.show("Ошибка создания корня: " + problem);
      } else {
         ChatMessages.show("Корень в порядке, сессий найдено: " + BypassSessionStore.listSessions().size());
      }

      TestBypassModule module = this.module();
      if (module != null && !module.session().isBlank()) {
         java.nio.file.Path log = BypassSessionStore.sessionDir(module.session()).resolve("session.log");
         ChatMessages.show("Текущая сессия: " + module.session() + ", лог существует: " + java.nio.file.Files.exists(log));
      } else {
         ChatMessages.show("Текущая сессия не выбрана.");
      }
      return 1;
   }

   /** Copies the whole log to the clipboard, so a run can be pasted without touching the disk. */
   private int copy() {
      TestBypassModule module = this.module();
      if (module == null) {
         ChatMessages.show("Модуль TestBypass не найден.");
         return 0;
      }
      if (module.copyAll() == 0) {
         return 0;
      }
      ChatMessages.show("Лог в буфере обмена — вставь через Ctrl+V.");
      return 1;
   }

   private int use(String name) {
      TestBypassModule module = this.module();
      if (module == null) {
         return 0;
      }
      module.selectSession(name);
      ChatMessages.show("Выбрана сессия \"" + name + "\".");
      return 1;
   }

   private int start(String label) {
      TestBypassModule module = this.module();
      if (module == null) {
         return 0;
      }
      module.beginAttempt(label);
      return 1;
   }

   private int stop() {
      TestBypassModule module = this.module();
      if (module == null) {
         return 0;
      }
      module.stopAttempt();
      return 1;
   }
}
