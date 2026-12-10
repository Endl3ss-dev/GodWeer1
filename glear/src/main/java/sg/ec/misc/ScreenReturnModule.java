package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.AbstractContainerMenu;

/**
 * ScreenReturn открывает последнюю использованную панель повторно, в любом месте карты.
 *
 * <p><b>1. Панели клиента.</b> AutoBuild, AutoInventory и InventorySort открываются через свой модуль и
 * работают с содержимым инвентаря и контейнеров, поэтому после телепорта, респавна или перехода их
 * приходится открывать заново вручную. Модуль запоминает, какая панель клиента ушла с экрана последней,
 * и открывает её по своей горячей клавише. {@link #toggle()} открывает запомненную панель вместо
 * включения модуля, как это делают {@code BotsModule} и {@code ClickGuiModule}: отдельная кнопка не
 * нужна, клавиша модуля и есть «кнопка». Тот же метод вызывают клик по карточке модуля и кнопка в его
 * настройках. Режим привязки {@code Hold} тоже работает: нажатие включает модуль, а {@link #onEnable()}
 * делает то же открытие.
 *
 * <p><b>2. Контейнеры сервера (сундуки, магазины).</b> Экран контейнера возвращается тем же способом:
 * запоминается сам {@code AbstractContainerScreen} вместе с его {@code AbstractContainerMenu}, а
 * {@code Minecraft.setScreen} не закрывает меню — он не отправляет {@code ServerboundContainerClosePacket}
 * и не сбрасывает {@code player.containerMenu}. Пока экран закрыт только визуально, содержимое остаётся
 * серверным, и клики по нему уходят обычным {@code ServerboundContainerClickPacket}.
 *
 * <p>Здесь важно не обещать лишнего. Покупка подтверждается сервером, а сервер проверяет
 * {@code containerMenu.stillValid(player)} в {@code handleContainerClick} и в собственном тике. Для
 * торговли это {@code AbstractVillager.stillValid} ({@code getTradingPlayer() == player} и
 * {@code player.canInteractWithEntity(...)}), для сундука — {@code Container.stillValidBlockEntity},
 * то есть расстояние до торговца или блока. Поэтому:
 * <ul>
 *   <li>рядом с торговцем или сундуком возвращённый экран полностью рабочий: клики исполняет сервер;</li>
 *   <li>вдали от них экран открывается и показывает серверное содержимое, но клики сервер отклонит —
 *       обойти это клиентом нельзя, проверка выполняется в процессе сервера. Модуль говорит об этом
 *       сообщением, а не делает вид, что покупка прошла;</li>
 *   <li>как только сервер сам закрывает меню (игрок отошёл), экран снимается: возвращать уже нечего.</li>
 * </ul>
 *
 * <p>Остальные решения:
 * <ul>
 *   <li>запоминание панелей делает статический {@link #rememberScreen}: его вызывает хук на
 *       {@code Gui.setScreen} до подмены экрана, поэтому в памяти остаётся та панель, которую игрок
 *       только что закрыл. Состояние статическое, потому что запоминать нужно и при выключенном
 *       модуле — иначе клавиша работала бы только после предварительного включения модуля;</li>
 *   <li>панели клиента создаются заново, а не переиспользуются: у закрытого экрана остаётся внутреннее
 *       состояние закрытия, поэтому повторное открытие того же объекта рисовало бы уже закрывающуюся
 *       панель;</li>
 *   <li>экран контейнера, наоборот, ставится обратно тем же объектом, как это уже делает
 *       {@code EcExploitModule} с эндер-сундуком: у {@code AbstractContainerScreen} нет состояния
 *       закрытия, а {@code setScreen} заново вызывает {@code added()} и {@code init()};</li>
 *   <li>экран контейнера снимается с экрана без закрытия меню, поэтому {@code player.containerMenu}
 *       продолжает указывать на серверное меню и остаётся источником истины для содержимого;</li>
 *   <li>в памяти не оказываются колёса свапов (ArrowSwap, AutoSwap, PotionSwap, эмоции) и мессенджер:
 *       колёса живут, пока зажата их клавиша, и мессенджер в текущей сборке клиента нигде не открывает
 *       экран сам.</li>
 * </ul>
 */
public final class ScreenReturnModule extends Module {
   private static final String MODULE_NAME = new String("ScreenReturn");
   private static final String MODULE_DESCRIPTION = new String("Открывает последнюю открытую панель клиента по горячей клавише");
   private static final String OPEN_ACTION_LABEL = new String("Открыть последний интерфейс");
   private static final String HOLD_CONTAINERS_LABEL = new String("Экран контейнера вместо ClickGUI");
   private static final String HOLD_CONTAINERS_DESCRIPTION = new String(
      "Закрытый сундук или магазин не отправляет пакет закрытия, поэтому его экран можно вернуть по клавише модуля в любой точке карты"
   );
   private static final String NOTHING_TO_OPEN = new String("ScreenReturn: ни один интерфейс ещё не открывался");
   private static final String NO_WORLD_MESSAGE = new String("ScreenReturn: панели недоступны без мира");
   private static final String CONTAINER_GONE = new String("ScreenReturn: меню сервера уже закрыто");
   private static final String CONTAINER_OUT_OF_RANGE = new String(
      "ScreenReturn: экран возвращён, но сервер принимает клики только рядом с торговцем или сундуком"
   );
   private static volatile RememberedUi rememberedUi = RememberedUi.NONE;
   private final ActionSetting openLastUiSetting = new ActionSetting(OPEN_ACTION_LABEL).onAction(this::openRememberedUi);
   private final BooleanSetting holdContainersSetting = new BooleanSetting(HOLD_CONTAINERS_LABEL, true);
   // Запоминание контейнера статическое по той же причине, что и панелей: экран закрывают при
   // выключенном модуле, а клавиша должна работать сразу после включения.
   private static volatile AbstractContainerScreen<?> rememberedContainerScreen = null;
   private static volatile AbstractContainerMenu rememberedContainerMenu = null;
   // Меню, которое модуль удерживает сейчас: нужно, чтобы закрыть меню по-настоящему при выключении
   // модуля и чтобы не путать его с чужим меню, открытым позже.
   private volatile AbstractContainerMenu heldMenu = null;
   private volatile boolean warnedAboutRange = false;
   private final EventListener<PlayerTickEvent> tickListener = this::onPlayerTick;

   private static enum RememberedUi {
      NONE,
      MODULE_BROWSER,
      DROPDOWN_GUI,
      AUTO_BUILD,
      AUTO_INVENTORY,
      INVENTORY_SORT,
      MUSIC_PLAYER,
      BOTS,
      CONTAINER
   }

   /**
    * Запоминает панель клиента или контейнер сервера, который уходит с экрана.
    *
    * <p>Вызывается из {@code Gui.setScreen} до подмены экрана. Посторонние и служебные экраны
    * (чат, смерть, загрузка мира) не запоминаются и не сбрасывают память: они либо не принадлежат
    * клиенту, либо бесполезны после повторного входа.
    */
   public static void rememberScreen(Screen screen) {
      if (screen instanceof AbstractContainerScreen<?> containerScreen) {
         rememberContainer(containerScreen);
         return;
      }

      RememberedUi ui = classify(screen);
      if (ui != RememberedUi.NONE) {
         rememberedUi = ui;
      }
   }

   /**
    * Запоминает контейнер, у которого есть серверное меню.
    *
    * <p>Инвентарь игрока пропускается: {@code InventoryMenu} с {@code containerId = 0} — это не
    * контейнер сервера, и возвращать его незачем. Экран без меню тоже пропускается, иначе горячая
    * клавиша открывала бы пустую панель.
    */
   private static void rememberContainer(AbstractContainerScreen<?> screen) {
      AbstractContainerMenu menu = screen.getMenu();
      if (menu == null || menu.containerId == 0) {
         return;
      }

      rememberedContainerScreen = screen;
      rememberedContainerMenu = menu;
      // Последним закрытым был контейнер — значит и клавиша должна открывать его, а не панель клиента.
      rememberedUi = RememberedUi.CONTAINER;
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
      if (MC.player == null || MC.level == null) {
         ChatMessages.show(NO_WORLD_MESSAGE);
         return;
      }

      // Контейнер уже на экране: горячая клавиша работает как переключатель и закрывает его
      // по-настоящему. Иначе удерживаемое меню нельзя было бы закрыть, не выключая модуль.
      if (this.isContainerOnScreen()) {
         this.closeContainerForReal();
         return;
      }

      RememberedUi ui = rememberedUi;
      if (ui == RememberedUi.CONTAINER) {
         this.reopenContainer();
      } else if (ui == RememberedUi.NONE) {
         ChatMessages.show(NOTHING_TO_OPEN);
      } else if (!isOpen(ui)) {
         this.open(ui);
      }
   }

   /**
    * Возвращает экран запомненного контейнера.
    *
    * <p>Меню сверяется с {@code player.containerMenu}: если сервер успел закрыть контейнер, в игроке
    * уже лежит инвентарь, и возвращать нечего. Пока меню в памяти всё ещё текущее, тот же экран
    * ставится обратно — {@code containerId} не меняется, поэтому клики уходят на сервер с тем же
    * номером меню, что он ждёт.
    */
   private void reopenContainer() {
      AbstractContainerMenu menu = rememberedContainerMenu;
      AbstractContainerScreen<?> screen = rememberedContainerScreen;
      if (menu == null || screen == null) {
         return;
      }

      if (MC.player.containerMenu != menu) {
         this.releaseContainer();
         ChatMessages.show(CONTAINER_GONE);
         return;
      }

      this.heldMenu = menu;
      MC.gui.setScreen(screen);
      this.warnIfOutOfRange(menu);
   }

   /**
    * Предупреждает, если до торговца или сундука уже далеко.
    *
    * <p>Проверка повторяет серверную: {@code stillValid} для торговли требует
    * {@code player.canInteractWithEntity}, для блока-контейнера — {@code canInteractWithBlock}.
    * На клиенте те же методы доступны, поэтому предупреждение честное: экран откроется, но сервер
    * отклонит клики.
    */
   private void warnIfOutOfRange(AbstractContainerMenu menu) {
      if (this.warnedAboutRange || MC.player == null) {
         return;
      }

      if (!menu.stillValid(MC.player)) {
         this.warnedAboutRange = true;
         ChatMessages.show(CONTAINER_OUT_OF_RANGE);
      }
   }

   /**
    * Закрытие экрана контейнера перехватывается, когда экран нужно сохранить.
    *
    * <p>Вызывается из {@code AbstractContainerScreen.onClose} до того, как экран успел отправить
    * {@code ServerboundContainerClosePacket}. Возврат {@code true} означает, что закрытие отменено:
    * экран снимается, а {@code player.containerMenu} и {@code containerId} остаются живыми. Сервер
    * какое-то время продолжает считать меню открытым; когда он всё же закроет его сам, экран
    * возвращать будет нечего и модуль скажет об этом.
    *
    * <p>Проверка {@code isEnabled()} здесь намеренно отсутствует: запоминание должно работать до
    * включения модуля, иначе первая же клавиша после включения не нашла бы контейнер.
    *
    * <p>Удержание ставится только при включённом модуле: выключенный модуль обязан вести себя как
    * ванильный клиент и закрывать меню обычным пакетом.
    */
   public boolean captureContainerClose(AbstractContainerScreen<?> screen) {
      if (!this.isEnabled() || !this.holdContainersSetting.getValue()) {
         return false;
      }

      AbstractContainerMenu menu = screen.getMenu();
      if (menu == null || menu.containerId == 0) {
         return false;
      }

      rememberedContainerScreen = screen;
      rememberedContainerMenu = menu;
      rememberedUi = RememberedUi.CONTAINER;
      this.heldMenu = menu;
      return true;
   }

   /**
    * Проверяет, что запомненное меню ещё живо.
    *
    * <p>Меню умирает по двум причинам: игрок закрыл его по-настоящему (тогда в {@code player.containerMenu}
    * лежит инвентарь) или сервер заменил меню новым при следующем открытии. В обоих случаях возвращать
    * старый экран нельзя — его {@code containerId} уже никто не ждёт.
    *
    * <p>Этот метод вызывается с тика модуля, а не из хука {@code Gui.setScreen}: в самом хуке
    * {@code player.containerMenu} ещё не обновлён, и проверка сработала бы ложно.
    */
   public void validateRememberedContainer() {
      AbstractContainerMenu menu = rememberedContainerMenu;
      if (menu != null && (MC.player == null || MC.player.containerMenu != menu)) {
         this.releaseContainer();
      }
   }

   /** Проверяет, что сейчас на экране именно удерживаемый контейнер. */
   private boolean isContainerOnScreen() {
      return this.heldMenu != null
         && MC.player != null
         && MC.player.containerMenu == this.heldMenu
         && MC.gui.screen() instanceof AbstractContainerScreen<?> containerScreen
         && containerScreen.getMenu() == this.heldMenu;
   }

   /**
    * Закрывает контейнер по-настоящему: отправляет {@code ServerboundContainerClosePacket} и снимает
    * экран. Это способ выйти из удерживаемого меню, не выключая модуль.
    */
   private void closeContainerForReal() {
      this.heldMenu = null;
      if (MC.player != null) {
         MC.player.closeContainer();
      }

      this.releaseContainer();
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
         case CONTAINER -> current instanceof AbstractContainerScreen<?>;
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
         case CONTAINER:
            this.reopenContainer();
            break;
         case NONE:
            break;
      }
   }

   /** Сбрасывает запомненный контейнер: меню уже закрыто или заменено сервером. */
   private void releaseContainer() {
      this.heldMenu = null;
      rememberedContainerScreen = null;
      rememberedContainerMenu = null;
      if (rememberedUi == RememberedUi.CONTAINER) {
         rememberedUi = RememberedUi.NONE;
      }
   }

   @Override
   public void toggle() {
      this.openRememberedUi();
   }

   /**
    * Каждый тик проверяет, живо ли запомненное меню.
    *
    * <p>Сервер закрывает меню сам, когда игрок отходит, и меняет меню при следующем открытии. Узнать об
    * этом можно только по {@code player.containerMenu}, поэтому проверка идёт здесь, а не в хуке
    * {@code Gui.setScreen}, где поле ещё не обновлено.
    */
   private void onPlayerTick(PlayerTickEvent event) {
      this.validateRememberedContainer();
   }

   @Override
   public void onEnable() {
      this.openRememberedUi();
   }

   @Override
   public void onDisable() {
      // Выключение модуля снимает удержание: сервер снова начнёт проверять stillValid и закроет меню
      // сам, как только игрок отойдёт. Клиентское меню при этом не обрывается принудительно.
      this.heldMenu = null;
   }

   public ScreenReturnModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.addSettings(new Setting[]{this.openLastUiSetting, this.holdContainersSetting});
   }
}
