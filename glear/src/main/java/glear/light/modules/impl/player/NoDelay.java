package glear.light.modules.impl.player;

import glear.light.client.events.impl.client.UpdateEvent;
import glear.light.client.utils.eventbus.EventHandler;
import glear.light.modules.api.Category;
import glear.light.modules.api.Function;
import glear.light.modules.api.FunctionAdd;
import glear.light.modules.api.settings.impl.BooleanSetting;
import glear.light.modules.api.settings.impl.SliderSetting;
import glear.mixins.client.LivingEntityAccessor;
import glear.mixins.client.MinecraftDelayAccessor;
import glear.mixins.client.MultiPlayerGameModeAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Removes action cooldowns. Each option has its own on/off switch and its own delay in
 * ticks; a delay of 0 removes the cooldown completely.
 *
 * <p>Ported from the {@code NoDelay} module of the Wild client. The original handled jump,
 * block breaking, left/right click, the experience-bottle use cooldown and a jump-speed
 * randomisation. Crystals (end crystal placement) get their own delay here, applied while
 * an end crystal is in hand, and right-click has a separate delay for everything else.</p>
 */
@FunctionAdd(name = "NoDelay", alias = "NoDelay", category = Category.Player,
        description = "Убирает задержку действий")
public class NoDelay extends Function {

    public final BooleanSetting jump = new BooleanSetting("Прыжки", true);
    public final SliderSetting jumpDelay = new SliderSetting("Задержка прыжка", 0f, 0f, 10f, 1f)
            .setVisible(jump::get);
    public final BooleanSetting jumpRandom = new BooleanSetting("Рандомизация", false)
            .setVisible(jump::get);

    public final BooleanSetting breaking = new BooleanSetting("Поломка блоков", false);
    public final SliderSetting breakingDelay = new SliderSetting("Задержка поломки", 0f, 0f, 5f, 1f)
            .setVisible(breaking::get);

    public final BooleanSetting leftClick = new BooleanSetting("ЛКМ", false);
    public final SliderSetting leftClickDelay = new SliderSetting("Задержка ЛКМ", 0f, 0f, 10f, 1f)
            .setVisible(leftClick::get);

    public final BooleanSetting rightClick = new BooleanSetting("ПКМ", false);
    public final SliderSetting rightClickDelay = new SliderSetting("Задержка ПКМ", 0f, 0f, 4f, 1f)
            .setVisible(rightClick::get);

    public final BooleanSetting xpBottles = new BooleanSetting("Пузырьки опыта", true);
    public final SliderSetting xpBottleDelay = new SliderSetting("Задержка пузырьков", 0f, 0f, 4f, 1f)
            .setVisible(xpBottles::get);

    public final BooleanSetting crystals = new BooleanSetting("Кристаллы", false);
    public final SliderSetting crystalDelay = new SliderSetting("Задержка кристаллов", 0f, 0f, 4f, 1f)
            .setVisible(crystals::get);

    public NoDelay() {
        super.addSettings(jump, jumpDelay, jumpRandom, breaking, breakingDelay, leftClick, leftClickDelay,
                rightClick, rightClickDelay, xpBottles, xpBottleDelay, crystals, crystalDelay);
    }

    @EventHandler
    public void onUpdate(UpdateEvent event) {
        if (nullCheck()) {
            return;
        }
        if (jump.get()) {
            int limit = jumpRandom.get()
                    ? ThreadLocalRandom.current().nextInt(0, jumpDelay.get().intValue() + 1)
                    : jumpDelay.get().intValue();
            LivingEntityAccessor player = (LivingEntityAccessor) mc.player;
            if (player.glear$getNoJumpDelay() > limit) {
                player.glear$setNoJumpDelay(limit);
            }
        }

        MinecraftDelayAccessor game = (MinecraftDelayAccessor) mc;

        if (breaking.get() && mc.gameMode != null) {
            MultiPlayerGameModeAccessor mode = (MultiPlayerGameModeAccessor) mc.gameMode;
            int limit = breakingDelay.get().intValue();
            if (mode.glear$getDestroyDelay() > limit) {
                mode.glear$setDestroyDelay(limit);
            }
        }

        if (leftClick.get()) {
            int limit = leftClickDelay.get().intValue();
            if (game.glear$getMissTime() > limit) {
                game.glear$setMissTime(limit);
            }
        }

        ItemStack main = mc.player.getMainHandItem();
        ItemStack off = mc.player.getOffhandItem();
        boolean holdingCrystal = main.is(Items.END_CRYSTAL) || off.is(Items.END_CRYSTAL);
        boolean holdingBottle = main.is(Items.EXPERIENCE_BOTTLE) || off.is(Items.EXPERIENCE_BOTTLE);

        int rightLimit = -1;
        if (crystals.get() && holdingCrystal) {
            rightLimit = crystalDelay.get().intValue();
        } else if (xpBottles.get() && holdingBottle) {
            rightLimit = xpBottleDelay.get().intValue();
        } else if (rightClick.get()) {
            rightLimit = rightClickDelay.get().intValue();
        }
        if (rightLimit >= 0 && game.glear$getRightClickDelay() > rightLimit) {
            game.glear$setRightClickDelay(rightLimit);
        }
    }
}
