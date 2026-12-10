package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.screens.Screen;

/**
 * ScreenReturn открывает последнюю использованную панель клиента повторно, в любом месте карты.
 *
 * <p>Зачем это нужно: панели AutoBuild, AutoInventory и InventorySort открываются через свой модуль
 * и работают с содержимым инвентаря и контейнеров, поэтому после телепорта, респавна или перехода
 * их приходится открывать заново вручную. Модуль запоминает, какая панель клиента ушла с экрана
 * последней, и открывает её по своей горячей клавише.
 *
 * <p>{@link #toggle()} открывает запомненную панель вместо включения модуля, как это делают
 * {@code BotsModule} и {@code ClickGuiModule}: отдельная кнопка не нужна, клавиша модуля и есть
 * «кнопка». Тот же метод вызывают клик по карточке модуля и кнопка в его настройках, поэтому панель
 * открывается одинаково из любого места интерфейса. Режим привязки {@code Hold} тоже работает:
 * нажатие включает модуль, а {@link #onEnable()} делает то же открытие, потому что в этом режиме
 * {@code toggle()} не вызывается.
 *
 * <p>Остальные решения:
 * <ul>
 *   <li>запоминание делает статический {@link #rememberScreen}: его вызывает хук на {@code Gui.setScreen}
 *       до подмены экрана, поэтому в памяти остаётся та панель, которую игрок только что закрыл.
 *       Состояние статическое, потому что запоминать нужно и при выключенном модуле — иначе клавиша
 *       работала бы только после предварительного включения модуля;</li>
 *   <li>панели создаются заново, а не переиспользуются: у закрытого экрана остаётся внутреннее
 *       состояние закрытия (анимации, флаги {@code closing}), поэтому повторное открытие того же
 *       объекта рисовало бы уже закрывающуюся панель;</li>
 *   <li>в памяти не оказываются колёса свапов (ArrowSwap, AutoSwap, PotionSwap, эмоции) и мессенджер.
 *       Колёса живут, пока зажата их клавиша, и дорисовывают закрытие через свой модуль, поэтому
 *       восстановление без удержания клавиши сломало бы их анимацию. Мессенджер в текущей сборке
 *       клиента нигде не открывает экран сам, поэтому у него нет штатного пути открытия, который
 *       можно было бы повторить, не придумывая новый.</li>
 * </ul>
 */
public final class ScreenReturnModule extends Module {
   private static final String MODULE_NAME = new String("ScreenReturn");
   private static final String MODULE_DESCRIPTION = new String("Открывает последнюю открытую панель клиента по горячей клавише");
   private static final String OPEN_ACTION_LABEL = new String("Открыть последний интерфейс");
   private static final String NOTHING_TO_OPEN = new String("ScreenReturn: ни один интерфейс ещё не открывался");
   private static final String NO_WORLD_MESSAGE = new String("ScreenReturn: панели недоступны без мира");
   private static volatile RememberedUi rememberedUi = RememberedUi.NONE;
   private final ActionSetting openLastUiSetting = new ActionSetting(OPEN_ACTION_LABEL).onAction(this::openRememberedUi);

   private static enum RememberedUi {
      NONE,
      MODULE_BROWSER,
      DROPDOWN_GUI,
      AUTO_BUILD,
      AUTO_INVENTORY,
      INVENTORY_SORT,
      MUSIC_PLAYER,
      BOTS
   }

   /**
    * Запоминает панель клиента, которая уходит с экрана.
    *
    * <p>Вызывается из {@code Gui.setScreen} до подмены экрана. Посторонние и служебные экраны
    * (чат, смерть, загрузка мира, экраны контейнеров) не запоминаются и не сбрасывают память:
    * они либо не принадлежат клиенту, либо бесполезны после повторного входа.
    */
   public static void rememberScreen(Screen screen) {
      RememberedUi ui = classify(screen);
      if (ui != RememberedUi.NONE) {
         rememberedUi = ui;
      }
   }

   private static RememberedUi classify(Screen screen) {
      if (screen instanceof ModuleBrowserScreen) {
         return RememberedUi.MODULE_BROWSER;
      } else if (screen instanceof DropdownGuiScreen) {
         return RememberedUi.DROPDOWN_GUI;
      } else if (screen instanceof AutoBuildScreen) {
         return RememberedUi.AUTO_BUILD;
      } else if (screen instanceof AutoInventoryScreen) {
         return RememberedUi.AUTO_INVENTORY;
      } else if (screen instanceof InventorySortScreen) {
         return RememberedUi.INVENTORY_SORT;
      } else if (screen instanceof MusicPlayerScreen) {
         return RememberedUi.MUSIC_PLAYER;
      } else if (screen instanceof BotManagerScreen) {
         return RememberedUi.BOTS;
      } else {
         return RememberedUi.NONE;
      }
   }

   /** Открывает запомненную панель: вызывается горячей клавишей модуля и кнопкой в его настройках. */
   public void openRememberedUi() {
      RememberedUi ui = rememberedUi;
      if (ui == RememberedUi.NONE) {
         ChatMessages.show(NOTHING_TO_OPEN);
      } else if (MC.player == null || MC.level == null) {
         ChatMessages.show(NO_WORLD_MESSAGE);
      } else if (!isOpen(ui)) {
         this.open(ui);
      }
   }

   /**
    * Проверяет, что эта панель уже на экране: повторная установка того же экрана заново вызывает его
    * {@code removed()} и {@code init()}, а панелям клиента это не нужно — они живут одним объектом.
    */
   private static boolean isOpen(RememberedUi ui) {
      Screen current = MC.gui.screen();

      return switch (ui) {
         case MODULE_BROWSER -> current instanceof ModuleBrowserScreen;
         case DROPDOWN_GUI -> current instanceof DropdownGuiScreen;
         case AUTO_BUILD -> current instanceof AutoBuildScreen;
         case AUTO_INVENTORY -> current instanceof AutoInventoryScreen;
         case INVENTORY_SORT -> current instanceof InventorySortScreen;
         case MUSIC_PLAYER -> current instanceof MusicPlayerScreen;
         case BOTS -> current instanceof BotManagerScreen;
         case NONE -> true;
      };
   }

   /**
    * Открывает панель тем же путём, что и её собственный модуль.
    *
    * <p>У AutoBuild, AutoInventory и InventorySort открытие панели уже встроено в {@code enable()}:
    * {@code onEnable} вызывает ту же ветку, что и кнопка в настройках. Поэтому для выключенного модуля
    * достаточно его включить, а для включённого — создать экран напрямую. Включать модуль силой нужно
    * и для музыки: панель музыки рисует состояние только работающего модуля.
    */
   private void open(RememberedUi ui) {
      ModuleRegistry modules = DimasikClient.getInstance().getManagers().getModules();

      switch (ui) {
         case MODULE_BROWSER:
            MC.gui.setScreen(DimasikClient.getInstance().getGuiScreens().getModuleBrowser());
            break;
         case DROPDOWN_GUI:
            MC.gui.setScreen(DimasikClient.getInstance().getGuiScreens().getDropdown());
            break;
         case AUTO_BUILD: {
            AutoBuildModule autoBuild = modules.getAutoBuild();
            if (autoBuild.isEnabled()) {
               MC.gui.setScreen(new AutoBuildScreen(autoBuild));
            } else {
               autoBuild.enable();
            }
            break;
         }
         case AUTO_INVENTORY: {
            AutoInventoryModule autoInventory = modules.getAutoInventory();
            if (autoInventory.isEnabled()) {
               MC.gui.setScreen(new AutoInventoryScreen(autoInventory));
            } else {
               autoInventory.enable();
            }
            break;
         }
         case INVENTORY_SORT: {
            InventorySortModule inventorySort = modules.getInventorySort();
            if (inventorySort.isEnabled()) {
               MC.gui.setScreen(new InventorySortScreen(inventorySort));
            } else {
               inventorySort.enable();
            }
            break;
         }
         case MUSIC_PLAYER: {
            MusicPlayerHudModule musicPlayer = modules.getMusicPlayerHud();
            if (!musicPlayer.isEnabled()) {
               musicPlayer.enable();
            }

            MC.gui.setScreen(new MusicPlayerScreen(musicPlayer));
            break;
         }
         case BOTS:
            modules.getBots().toggle();
            break;
         case NONE:
            break;
      }
   }

   @Override
   public void toggle() {
      this.openRememberedUi();
   }

   @Override
   public void onEnable() {
      this.openRememberedUi();
   }

   public ScreenReturnModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.addSettings(new Setting[]{this.openLastUiSetting});
   }
}
