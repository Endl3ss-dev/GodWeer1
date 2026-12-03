package net.skycore.client.module.misc;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.skycore.client.SkycoreClient;
import net.skycore.client.event.ClientTickEvent;
import net.skycore.client.event.KeyEvent;
import net.skycore.client.event.MouseButtonEvent;
import net.skycore.client.event.Subscription;
import net.skycore.client.event.WorldChangeEvent;
import net.skycore.client.module.BindMode;
import net.skycore.client.module.ClientModule;
import net.skycore.client.module.KeyBinds;
import net.skycore.client.module.ModuleCategory;
import net.skycore.client.setting.BooleanSetting;
import net.skycore.client.setting.KeyBindSetting;
import net.skycore.client.setting.ModeSetting;
import net.skycore.client.util.SendDonationHelper;
import org.lwjgl.glfw.GLFW;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class ItemSaverModule extends ClientModule {
    public static final ItemSaverModule INSTANCE = new ItemSaverModule();

    private final BooleanSetting notifyOnClose = this.add(new BooleanSetting("Notify on Close", false));
    private final ModeSetting mode = this.add(new ModeSetting("Mode", "Hide", "Hide", "Keep"));
    private final BooleanSetting autoHide = this.add(new BooleanSetting("Auto hide", true));
    private final BooleanSetting keepInventory = this.add(new BooleanSetting("Keep inventory", true));
    private final KeyBindSetting key = this.add(new KeyBindSetting("Key", 82));
    private final BooleanSetting manualPlace = this.add(new BooleanSetting("Manual place", false));

    private Subscription tickSubscription;
    private Subscription worldSubscription;

    /** containerId -> сохранённый экран. */
    private final Map<Integer, AbstractContainerScreen> savedScreens = new HashMap<>();

    /**
     * Экран, который привязан к опции Key. В отличие от savedScreens он живёт до полного
     * выключения модуля, поэтому одна и та же кнопка всегда открывает один и тот же интерфейс.
     */
    private AbstractContainerScreen attachedScreen;

    /** Флаг для миксинов: разрешить attack/useItemOn, даже если открыт containerMenu. */
    private static volatile boolean bypassMenuCheck = false;

    /** Бин-луп в SkycoreClient#onEndTick не должен трогать модуль, пока есть сохранения. */
    private static volatile boolean blockBindLoop = false;

    private Screen autoSuppressedScreen;
    private Boolean pendingVisibility;
    private AbstractContainerScreen showCandidate;
    private boolean bindPending;

    // ===== API для миксинов и SkycoreClient =====

    public static boolean shouldSuppressContainerClose(Packet<?> packet) {
        if (!(packet instanceof ServerboundContainerClosePacket closePacket)) return false;
        return INSTANCE.savedScreens.containsKey(closePacket.getContainerId());
    }

    public static boolean shouldBypassMenuCheck() {
        return bypassMenuCheck;
    }

    public static boolean shouldBlockBindLoop() {
        return blockBindLoop;
    }

    /** Ручное размещение блоков через миксин (выключено по умолчанию, чтобы не ломать ванильный startUseItem). */
    public static boolean shouldManualPlace() {
        return bypassMenuCheck && INSTANCE.manualPlace.get();
    }

    /** Съесть нажатие Key, чтобы оно не сработало ещё и как ванильная кнопка (например, свап оффхенда). */
    public static boolean shouldConsumeKey(int keyCode) {
        ItemSaverModule module = INSTANCE;
        if (!module.isEnabled() || keyCode < 0 || keyCode != module.key.get()) return false;
        return module.canUseKeyNow();
    }

    /** То же самое для случая, когда Key привязан к кнопке мыши. */
    public static boolean shouldConsumeMouseButton(int button) {
        ItemSaverModule module = INSTANCE;
        if (!module.isEnabled() || module.key.get() != KeyBinds.MOUSE_BASE + button) return false;
        return module.canUseKeyNow();
    }

    private boolean canUseKeyNow() {
        Minecraft mc = Minecraft.getInstance();
        Screen screen = mc.gui.screen();
        if (screen instanceof AbstractContainerScreen) return true;
        if (screen != null) return false;
        if (this.attachedScreen != null) return true;
        LocalPlayer player = mc.player;
        return player != null && this.savedScreens.containsKey(player.containerMenu.containerId);
    }

    /**
     * В режиме Keep Esc не закрывает контейнер, а "выключает" уже привязанный интерфейс.
     * Так его можно снова открыть той же кнопкой Key и он остаётся полностью рабочим.
     */
    public static boolean shouldDetachOnEsc(int keyCode) {
        ItemSaverModule module = INSTANCE;
        if (!module.isEnabled() || !module.isKeepMode()) return false;
        if (keyCode != GLFW.GLFW_KEY_ESCAPE) return false;

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null) return false;
        if (module.attachedScreen == null || mc.gui.screen() != module.attachedScreen) return false;
        if (module.attachedScreen.getMenu() != player.containerMenu) return false;
        return module.detachAttached(mc, player);
    }

    /** Вызывается из миксина ClientPacketListener при получении ClientboundContainerClosePacket. */
    public static void onServerClosedContainer(int containerId) {
        INSTANCE.savedScreens.remove(containerId);
        if (INSTANCE.attachedScreen != null && INSTANCE.attachedScreen.getMenu().containerId == containerId) {
            INSTANCE.attachedScreen = null;
        }
        Minecraft mc = Minecraft.getInstance();
        if (mc.gui.screen() instanceof AbstractContainerScreen screen
                && screen.getMenu().containerId == containerId) {
            mc.gui.setScreen(null);
        }
    }

    // ===== Lifecycle =====

    @Override
    protected void onEnable() {
        if (this.tickSubscription != null) this.tickSubscription.close();
        if (this.worldSubscription != null) this.worldSubscription.close();
        this.tickSubscription = SkycoreClient.events().subscribe(ClientTickEvent.class, this::onClientTick);
        this.worldSubscription = SkycoreClient.events().subscribe(WorldChangeEvent.class, e -> this.clearAll());
    }

    @Override
    protected void onDisable() {
        this.pendingVisibility = null;
        this.showCandidate = null;
        this.bindPending = false;
        this.autoSuppressedScreen = null;
        this.attachedScreen = null;

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        for (AbstractContainerScreen screen : List.copyOf(this.savedScreens.values())) {
            this.reveal(mc, player, screen, true);
        }
        this.savedScreens.clear();
        bypassMenuCheck = false;
        blockBindLoop = false;

        if (this.tickSubscription != null) { this.tickSubscription.close(); this.tickSubscription = null; }
        if (this.worldSubscription != null) { this.worldSubscription.close(); this.worldSubscription = null; }
    }

    public boolean isScreenSaved() {
        return !this.savedScreens.isEmpty();
    }

    // ===== Tick =====

    private void onClientTick(ClientTickEvent event) {
        Minecraft mc = event.client();
        LocalPlayer player = mc.player;
        if (player == null || mc.level == null) { this.clearAll(); return; }

        this.validateSaved(player);
        this.updateFlags(mc, player);
        this.applyPending(mc, player);
        if (!this.isKeepMode()) {
            this.autoHideScreen(mc, player);
        }
    }

    private void validateSaved(LocalPlayer player) {
        Iterator<Map.Entry<Integer, AbstractContainerScreen>> it = this.savedScreens.entrySet().iterator();
        while (it.hasNext()) {
            var entry = it.next();
            if (entry.getValue().getMenu() != player.containerMenu) it.remove();
        }
        if (this.attachedScreen != null && this.attachedScreen.getMenu() != player.containerMenu) {
            this.attachedScreen = null;
        }
    }

    private void updateFlags(Minecraft mc, LocalPlayer player) {
        boolean hasSaved = !this.savedScreens.isEmpty();
        boolean guiHidden = mc.gui.screen() == null;
        boolean notInventory = player.containerMenu != player.inventoryMenu;

        bypassMenuCheck = hasSaved && guiHidden && notInventory;
        // В режиме Keep модульный бинд должен работать как обычный тумблер модуля.
        blockBindLoop = hasSaved && !this.isKeepMode();
    }

    private boolean isKeepMode() {
        return this.mode.is("Keep");
    }

    // ===== Pending / reveal =====

    private void applyPending(Minecraft mc, LocalPlayer player) {
        Boolean pending = this.pendingVisibility;
        if (pending == null) return;
        this.pendingVisibility = null;

        if (pending) {
            this.showCandidate = null;
            this.hideCurrent(mc, player);
        } else {
            AbstractContainerScreen candidate = this.showCandidate;
            this.showCandidate = null;
            this.reveal(mc, player, candidate);
        }
    }

    private void reveal(Minecraft mc, LocalPlayer player, AbstractContainerScreen candidate) {
        this.reveal(mc, player, candidate, false);
    }

    private void reveal(Minecraft mc, LocalPlayer player, AbstractContainerScreen candidate, boolean force) {
        if (candidate == null) return;
        if (player == null || candidate.getMenu() != player.containerMenu) return;
        if (!force && mc.gui.screen() != null) {
            this.savedScreens.putIfAbsent(candidate.getMenu().containerId, candidate);
            return;
        }
        this.autoSuppressedScreen = candidate;
        mc.gui.setScreen(candidate);
    }

    // ===== Auto hide =====

    private void autoHideScreen(Minecraft mc, LocalPlayer player) {
        if (!this.autoHide.get() || this.bindPending) return;
        if (!(mc.gui.screen() instanceof AbstractContainerScreen screen)) return;
        if (screen == this.autoSuppressedScreen) return;
        if (this.savedScreens.containsKey(screen.getMenu().containerId)) return;
        if (this.keepInventory.get() && player.containerMenu == player.inventoryMenu) return;
        // Не дёргаем предупреждение каждый тик, пока игрок держит предмет на курсоре.
        if (!player.containerMenu.getCarried().isEmpty()) return;
        this.hide(mc, player, screen);
    }

    // ===== Hide =====

    private void hideCurrent(Minecraft mc, LocalPlayer player) {
        if (mc.gui.screen() instanceof AbstractContainerScreen screen) this.hide(mc, player, screen);
    }

    private void hide(Minecraft mc, LocalPlayer player, AbstractContainerScreen screen) {
        AbstractContainerMenu menu = screen.getMenu();
        if (player == null || menu != player.containerMenu) return;
        if (!menu.getCarried().isEmpty()) {
            SendDonationHelper.displayWarning("Item Saver: отпусти предмет на курсоре, чтобы скрыть интерфейс");
            return;
        }
        this.savedScreens.put(menu.containerId, screen);
        mc.gui.setScreen(null);
        if (this.notifyOnClose.get()) {
            SendDonationHelper.displayInfo("Shop GUI saved (#" + menu.containerId + ")");
        }
    }

    // ===== Show =====

    private void showSaved(Minecraft mc) {
        LocalPlayer player = mc.player;
        if (player == null) return;
        int currentId = player.containerMenu.containerId;
        AbstractContainerScreen saved = this.savedScreens.get(currentId);
        if (saved == null) return;
        this.savedScreens.remove(currentId);
        this.showScreenLater(saved);
    }

    private void showScreenLater(AbstractContainerScreen saved) {
        if (this.pendingVisibility == null) {
            this.pendingVisibility = Boolean.FALSE;
            this.showCandidate = saved;
        }
    }

    // ===== Key: attach / detach one specific screen =====

    /**
     * Опция Key. Первое нажатие привязывает открытый контейнер и выключает его.
     * Следующие нажатия включают/выключают ровно этот же экран.
     * Сбросить привязку можно только полным выключением модуля.
     */
    private boolean handleAttachKey(int code, boolean pressed, boolean released) {
        if (!this.isEnabled()) return false;
        if (code < 0 || code != this.key.get()) return false;

        Minecraft mc = Minecraft.getInstance();
        Screen current = mc.gui.screen();

        if (!pressed) {
            return true;
        }

        // В чате/другом не-контейнерном экране ничего не делаем, но кнопку у модульного бинда забираем.
        if (current != null && !(current instanceof AbstractContainerScreen)) return true;

        LocalPlayer player = mc.player;
        if (player == null) return true;

        // Привязанный экран сейчас открыт -> выключаем его.
        if (this.attachedScreen != null && current == this.attachedScreen) {
            this.detachAttached(mc, player);
            return true;
        }

        // Привязанный экран выключен -> включаем его снова.
        if (this.attachedScreen != null && current == null) {
            if (this.attachedScreen.getMenu() == player.containerMenu) {
                this.showAttached(mc);
            } else {
                this.attachedScreen = null;
            }
            return true;
        }

        // Привязываем тот интерфейс, который открыт прямо сейчас.
        if (current instanceof AbstractContainerScreen screen
                && screen.getMenu() == player.containerMenu) {
            if (screen.getMenu() != player.inventoryMenu) {
                this.attach(screen, mc, player);
            }
            return true;
        }

        // Auto hide мог уже сохранить экран — привязываем и сразу показываем его.
        if (current == null) {
            AbstractContainerScreen saved = this.savedScreens.get(player.containerMenu.containerId);
            if (saved != null) {
                this.attachedScreen = saved;
                this.showAttached(mc);
            }
        }
        return true;
    }

    private void attach(AbstractContainerScreen screen, Minecraft mc, LocalPlayer player) {
        this.attachedScreen = screen;
        this.detachAttached(mc, player);
    }

    private boolean detachAttached(Minecraft mc, LocalPlayer player) {
        AbstractContainerScreen screen = this.attachedScreen;
        if (screen == null) return false;
        AbstractContainerMenu menu = screen.getMenu();
        if (player == null || menu != player.containerMenu) return false;
        if (!menu.getCarried().isEmpty()) {
            SendDonationHelper.displayWarning("Item Saver: отпусти предмет на курсоре, чтобы выключить интерфейс");
            return false;
        }
        this.savedScreens.put(menu.containerId, screen);
        mc.gui.setScreen(null);
        if (this.notifyOnClose.get()) {
            SendDonationHelper.displayInfo("Shop GUI saved (#" + menu.containerId + ")");
        }
        return true;
    }

    private void showAttached(Minecraft mc) {
        AbstractContainerScreen screen = this.attachedScreen;
        LocalPlayer player = mc.player;
        if (screen == null || player == null) return;
        if (screen.getMenu() != player.containerMenu) return;
        this.savedScreens.remove(screen.getMenu().containerId);
        this.showScreenLater(screen);
    }

    private void clearAll() {
        this.pendingVisibility = null;
        this.showCandidate = null;
        this.bindPending = false;
        this.autoSuppressedScreen = null;
        this.attachedScreen = null;
        this.savedScreens.clear();
        bypassMenuCheck = false;
        blockBindLoop = false;
    }

    // ===== Input =====

    private void onKey(KeyEvent event) {
        if (event.repeated()) return;
        int code = event.key().key();
        if (this.handleAttachKey(code, event.pressed(), event.released())) return;
        this.handleModuleBind(code, event.pressed(), event.released());
    }

    private void onMouse(MouseButtonEvent event) {
        int code = KeyBinds.MOUSE_BASE + event.button().button();
        if (this.handleAttachKey(code, event.pressed(), event.released())) return;
        this.handleModuleBind(code, event.pressed(), event.released());
    }

    private void handleModuleBind(int code, boolean pressed, boolean released) {
        // В режиме Keep бинд модуля остаётся обычным вкл/выкл, скрытием управляет Key.
        if (this.isKeepMode()) return;
        if (code < 0 || code != this.getKeyBind()) return;

        Minecraft mc = Minecraft.getInstance();
        boolean guiOpen = mc.gui.screen() instanceof AbstractContainerScreen;

        if (!this.isEnabled()) {
            // Когда экран не открыт, включением занимается обычный бин-луп SkycoreClient.
            // Здесь перехватываем только случай "модуль выключен, а контейнер уже открыт".
            if (!guiOpen || !pressed) return;
            this.setEnabled(true);
        }

        if (guiOpen) {
            if (this.getBindMode() == BindMode.HOLD) {
                if (pressed) {
                    this.bindPending = true;
                    this.hideCurrent(mc, mc.player);
                }
            } else {
                if (pressed) this.bindPending = true;
                else if (released) {
                    boolean wasPending = this.bindPending;
                    this.bindPending = false;
                    if (wasPending) this.hideCurrent(mc, mc.player);
                }
            }
        } else {
            if (this.getBindMode() == BindMode.HOLD) {
                // HOLD: отпускание возвращает сохранённый экран, не выключая модуль.
                if (released && this.bindPending) {
                    this.bindPending = false;
                    this.showSaved(mc);
                }
            } else if (pressed) {
                this.showSaved(mc);
            }
        }
    }

    private ItemSaverModule() {
        super("Item Saver",
              "Keeps shop/container GUIs saved: hide them, fight, place blocks, show them again",
              ModuleCategory.MISC);
        this.autoHide.visibleWhen(() -> this.mode.is("Hide"));
        SkycoreClient.events().subscribe(KeyEvent.class, this::onKey);
        SkycoreClient.events().subscribe(MouseButtonEvent.class, this::onMouse);
    }
}
