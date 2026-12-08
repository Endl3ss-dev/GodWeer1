package sg.ec;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import sg.ec.measure.ElytraSpeedMeter;
import sg.ec.movement.ElytraSpeedTestModule;

/**
 * {@code .speedtest} — drives {@link ElytraSpeedTestModule} from chat so a measurement can be taken
 * without opening a screen, which matters because the interesting runs start with a jump.
 *
 * <p>Subcommands: {@code start [метка]}, {@code stop}, {@code list}, {@code show}, {@code clear},
 * {@code auto}. {@code auto} toggles automatic capture: every time the module is switched on while
 * the player is airborne a window opens by itself, so a series of attempts needs no typing at all.
 */
public final class SpeedTestCommand extends ClientCommand {
   private static final String LABEL_START = new String("Старт замера, метка необязательна");
   private static final String LABEL_STOP = new String("Остановить замер и записать попытку");
   private static final String LABEL_LIST = new String("Показать все попытки");
   private static final String LABEL_SHOW = new String("Траектория последнего замера");
   private static final String LABEL_CLEAR = new String("Очистить историю попыток");
   private static final String LABEL_MARKER = new String("метка");

   public SpeedTestCommand() {
      super("speedtest", "st");
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> root) {
      root.executes(context -> this.usage())
         .then(
            this.literal("start")
               .executes(context -> this.start(""))
               .then(
                  this.argument(LABEL_MARKER, StringArgumentType.greedyString())
                     .executes(context -> this.start(context.getArgument(LABEL_MARKER, String.class)))
               )
         )
         .then(this.literal("stop").executes(context -> this.stop()))
         .then(this.literal("list").executes(context -> this.list()))
         .then(this.literal("show").executes(context -> this.show()))
         .then(this.literal("clear").executes(context -> this.clear()));
   }

   private ElytraSpeedTestModule module() {
      return DimasikClient.getInstance().getManagers().getModules().getElytraSpeedTest();
   }

   private int usage() {
      ChatMessages.show("Замер скорости элитры:");
      ChatMessages.show(".speedtest start [метка] — начать замер");
      ChatMessages.show(".speedtest stop — закончить и записать");
      ChatMessages.show(".speedtest list — таблица попыток");
      ChatMessages.show(".speedtest show — траектория последнего замера");
      ChatMessages.show(".speedtest clear — очистить");
      return 1;
   }

   private int start(String label) {
      ElytraSpeedTestModule module = this.module();
      if (module == null) {
         ChatMessages.show("Модуль ElytraSpeedTest не найден.");
         return 0;
      }
      module.start(label);
      ChatMessages.show("Замер запущен" + (label.isBlank() ? "" : " (" + label + ")") + " — окно начнётся, как только ты двинешься.");
      return 1;
   }

   private int stop() {
      ElytraSpeedTestModule module = this.module();
      if (module == null) {
         return 0;
      }
      ElytraSpeedMeter.Attempt attempt = module.stop();
      if (attempt == null) {
         ChatMessages.show("Замер не запущен.");
         return 0;
      }
      ChatMessages.show(
         String.format(
            "Готово: сред %.1f BPS, пик %.1f, 1с %.1f, 2с %.1f, +%.1fY за %.2fс",
            attempt.averageBps(),
            attempt.peakBps(),
            attempt.firstSecondBps(),
            attempt.secondSecondBps(),
            attempt.climbed(),
            attempt.durationMs() / 1000.0
         )
      );
      return 1;
   }

   private int list() {
      ElytraSpeedTestModule module = this.module();
      if (module == null) {
         return 0;
      }
      for (String line : module.report()) {
         ChatMessages.show(line);
      }
      return 1;
   }

   private int show() {
      ElytraSpeedTestModule module = this.module();
      if (module == null) {
         return 0;
      }
      for (String line : module.trajectory()) {
         ChatMessages.show(line);
      }
      return 1;
   }

   private int clear() {
      ElytraSpeedTestModule module = this.module();
      if (module == null) {
         return 0;
      }
      module.clear();
      ChatMessages.show("История попыток очищена.");
      return 1;
   }
}
