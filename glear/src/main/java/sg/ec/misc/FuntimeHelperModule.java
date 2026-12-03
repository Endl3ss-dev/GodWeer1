package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.InputConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.KeyMapping;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import org.joml.Vector2f;

public class FuntimeHelperModule extends Module {
   private final ActionSetting menuKeybindSetting;
   private final KeybindSetting revealingDustKeybindSetting;
   private final KeybindSetting disorientationKeybindSetting;
   private final KeybindSetting freezingSnowballKeybindSetting;
   private final KeybindSetting platformKeybindSetting;
   private final KeybindSetting trapKeybindSetting;
   private final KeybindSetting fireTornadoKeybindSetting;
   private final KeybindSetting divineAuraKeybindSetting;
   private final KeybindSetting firecrackerKeybindSetting;
   private final KeybindSetting holyWaterKeybindSetting;
   private final KeybindSetting ragePotionKeybindSetting;
   private final KeybindSetting paladinPotionKeybindSetting;
   private final KeybindSetting assassinPotionKeybindSetting;
   private final KeybindSetting radiationPotionKeybindSetting;
   private final KeybindSetting sleepingPotionKeybindSetting;
   private final BooleanSetting structureTimerSetting;
   private final BooleanSetting platformAndTrapTimersSetting;
   private final Queue<Map<BlockPos, BlockState>> field_417__Queue_4kz73l;
   private final Queue<FuntimeItemCatalog.SoundMarker> Н;
   private final Map<BlockPos, FuntimeHelperModule.TimedState> field_413__Map_i9eozg;
   private final List<TimedItemMarker> blockMarkers;
   private final List<TimedItemMarker> incomingMarkers;
   private final Map<String, ItemStack> field_442__Map_i9eozg;
   private final Object field_41f__Object_yenjub;
   private FuntimeHelperModule.BoundProduct field_417__FuntimeHelperModule_EmdGHYFU7rTxTtN5_eigab3;
   private FuntimeHelperModule.UsePhase field_417__FuntimeHelperModule_C_85EptBQzY9R50mOf_1l127v8;
   private int ЕO;
   private int ЕТ;
   private int ЕЧ;
   private boolean field_31;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<InputKeyEvent> inputKeyEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private static final String MODULE_NAME = new String("Funtime Helper");
   private static final String MODULE_DESCRIPTION = new String("Помощник для сервера Funtime");
   private static final String аРЯ = new String("Бинд меню");
   private static final String аРЦ = new String("Кнопка явной пыли");
   private static final String аР4 = new String("Кнопка дезориентация");
   private static final String аРя = new String("Кнопка снежка заморозки");
   private static final String аР5 = new String("Кнопка пласта");
   private static final String аРэ = new String("Кнопка трапки");
   private static final String аР2 = new String("Кнопка огненного смерча");
   private static final String аР6 = new String("Кнопка божьей ауры");
   private static final String аР8 = new String("Кнопка хлопушки");
   private static final String аРю = new String("Кнопка святой воды");
   private static final String аРм = new String("Кнопка зелья гнева");
   private static final String аРь = new String("Кнопка зелья палладина");
   private static final String аРи = new String("Кнопка зелья ассасина");
   private static final String аРе = new String("Кнопка зелья радиации");
   private static final String аРМ = new String("Кнопка снотворного");
   private static final String аРч = new String("Таймер структур");
   private static final String аРп = new String("Таймеры пласта и трапки");
   private static final String аРЫ = new String("Funtime");
   private static final String аР诶 = new String("Дезориентация");
   private static final String аРБ = new String("Явная пыль");
   private static final String аР西 = new String("Трапка");
   private static final String аРК = new String("Пласт");
   private static final String аР弟 = new String("Божья аура");
   private static final String аРО = new String("Снежок заморозки");
   private static final String аРВ = new String("Огненный смерч");
   private static final String аРЬ = new String("Святая вода");
   private static final String аРУ = new String("[★] Святая вода");
   private static final String аРб = new String("Снотворное");
   private static final String аРС = new String("[★] Снотворное");
   private static final String аРд = new String("Зелье Палладина");
   private static final String аРИ = new String("[★] Зелье Палладина");
   private static final String аР9 = new String("Зелье Ассасина");
   private static final String аРк = new String("[★] Зелье Ассасина");
   private static final String аР3 = new String("Зелье Гнева");
   private static final String аР衣 = new String("[★] Зелье Гнева");
   private static final String аРХ = new String("Зелье Радиации");
   private static final String аР1 = new String("[★] Зелье Радиации");
   private static final String аРн = new String("Хлопушка");
   private static final String аР_ = new String("[★] Хлопушка");
   private static final String аР0 = new String("[★] Хлопушка");
   private static final String аРу = new String("[★] Святая вода");
   private static final String аРI = new String("[★] Зелье Гнева");
   private static final String аРы = new String("[★] Зелье Палладина");
   private static final String аРш = new String("[★] Зелье Ассасина");
   private static final String аРц = new String("[★] Зелье Радиации");
   private static final String азЕ = new String("[★] Снотворное");
   private static final double азЗ = 15000.0;
   private static final double азН = 30000.0;
   private static final double азЩ = 1000.0;
   private static final String аза = new String("%.1fs");
   private static final double азс = 10.0;
   private static final double азх = 10.0;
   private static final float аз必 = 34.0F;
   private static final float азП = 24.0F;
   private static final float азф = 0.5F;
   private static final float азл = 0.5F;
   private static final float азД = 9.0F;
   private static final double азШ = 205.0;
   private static final float азР = 7.0F;
   private static final double азз = 140.0;
   private static final float азр = 7.0F;
   private static final double азГ = 38.0;
   private static final float азт = 6.0F;
   private static final float азА = 4.0F;
   private static final float азг = 27.0F;
   private static final float азЖ = 4.0F;
   private static final double азЭ = 255.0;
   private static final double азЙ = 2.0;
   private static final String азФ = new String("null");
   private static final String азЮ = new String("(?:-|#)(\\d+)");
   private static final String азъ = new String("Явная Пыль");
   private static final String азЛ = new String("Дезориентация");
   private static final String азO = new String("Трапка");
   private static final String азТ = new String("Снежок заморозки");
   private static final String азЧ = new String("Пласт");
   private static final String азв = new String("Огненный смерч");
   private static final String азж = new String("Божья аура");
   private static final String азщ = new String("[★] Хлопушка");
   private static final String аз7 = new String("[★] Святая вода");
   private static final String азl = new String("[★] Зелье Гнева");
   private static final String азо = new String("[★] Зелье Палладина");
   private static final String азЪ = new String("[★] Зелье Ассасина");
   private static final String азй = new String("[★] Зелье Радиации");
   private static final String азЯ = new String("[★] Снотворное");
   private static final String азЦ = new String("[★] ");
   private static final long аз4 = 2500L;

   private ItemStack Я(String var1) {
      return this.field_442__Map_i9eozg
         .computeIfAbsent(
            var1,
            var0 -> SpecialItemCatalog.З0
                  .stream()
                  .filter(var1x -> var1x.name().equals(var0) && var1x.item() == Items.SPLASH_POTION)
                  .findFirst()
                  .map(SpecialItemCatalog.CatalogItem::stack)
                  .orElseGet(Items.SPLASH_POTION::getDefaultInstance)
         );
   }

   private void н(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null) {
         HashMap<BlockPos, BlockState> var2 = new HashMap<>();

         Map<BlockPos, BlockState> var3;
         while ((var3 = this.field_417__Queue_4kz73l.poll()) != null) {
            var2.putAll(var3);
         }

         long var4 = System.currentTimeMillis();
         this.field_413__Map_i9eozg.entrySet().removeIf(var2x -> var4 - var2x.getValue().time() > 2500L);
         var2.forEach((var3x, var4xx) -> this.field_413__Map_i9eozg.put(var3x, new FuntimeHelperModule.TimedState(var4xx, var4)));
         if (!var2.isEmpty() && this.field_413__Map_i9eozg.size() > 35 && this.field_413__Map_i9eozg.size() < 1600) {
            HashMap<BlockPos, BlockState> var6 = new HashMap<>();
            this.field_413__Map_i9eozg.forEach((var1x, var2x) -> var6.put(var1x, var2x.state()));
            this.Я(var6);
         }

         FuntimeItemCatalog.SoundMarker var7;
         while ((var7 = this.Н.poll()) != null) {
            this.addIncomingMarker(var7);
         }

         this.incomingMarkers.removeIf(var0 -> var0.getExpiresAtMillis() <= (double)System.currentTimeMillis());
         this.blockMarkers.removeIf(var0 -> var0.getExpiresAtMillis() <= (double)System.currentTimeMillis());
         this.ац();
      }
   }

   private void Я(Item var1, String var2) {
      this.method_42f__void(new FuntimeHelperModule.BoundProduct(var1, null, var2));
   }

   private void addIncomingMarker(FuntimeItemCatalog.SoundMarker marker) {
      this.incomingMarkers.removeIf(var1x -> var1x.getPosition().distanceToSqr(marker.position()) < 1.0);
      this.incomingMarkers
         .add(
            new TimedItemMarker(
               marker.item(), marker.position(), this.getWorldPath(), this.getCurrentAnarchy(), (double)(System.currentTimeMillis() + marker.durationMs())
            )
         );
   }

   private String getWorldPath() {
      return MC.level == null ? азФ : MC.level.dimension().identifier().getPath();
   }

   private boolean Ю(BlockPos var1, Map<BlockPos, BlockState> var2) {
      int var3 = 0;

      for (BlockPos var5 : this.Я(var1, 3)) {
         if (Math.abs(var5.getX() - var1.getX()) <= 2 && Math.abs(var5.getY() - var1.getY()) <= 2 && Math.abs(var5.getZ() - var1.getZ()) <= 2) {
            BlockState var7 = var2.get(var5);
            if (var7 != null && !var7.isAir()) {
               var3++;
            }
         } else if (!var5.equals(var1.above(3))) {
            BlockState var6 = var2.get(var5);
            if (var6 == null || var6.isAir()) {
               var3++;
            }
         }

         if (var3 > 5) {
            return false;
         }
      }

      return true;
   }

   public FuntimeHelperModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.menuKeybindSetting = new ActionSetting(аРЯ).onAction(this::аЦ).method_418__ActionSetting_1k40qf3();
      this.revealingDustKeybindSetting = new KeybindSetting(аРЦ);
      this.disorientationKeybindSetting = new KeybindSetting(аР4);
      this.freezingSnowballKeybindSetting = new KeybindSetting(аРя);
      this.platformKeybindSetting = new KeybindSetting(аР5);
      this.trapKeybindSetting = new KeybindSetting(аРэ);
      this.fireTornadoKeybindSetting = new KeybindSetting(аР2);
      this.divineAuraKeybindSetting = new KeybindSetting(аР6);
      this.firecrackerKeybindSetting = new KeybindSetting(аР8);
      this.holyWaterKeybindSetting = new KeybindSetting(аРю);
      this.ragePotionKeybindSetting = new KeybindSetting(аРм);
      this.paladinPotionKeybindSetting = new KeybindSetting(аРь);
      this.assassinPotionKeybindSetting = new KeybindSetting(аРи);
      this.radiationPotionKeybindSetting = new KeybindSetting(аРе);
      this.sleepingPotionKeybindSetting = new KeybindSetting(аРМ);
      this.structureTimerSetting = new BooleanSetting(аРч, true);
      this.platformAndTrapTimersSetting = new BooleanSetting(аРп, true);
      this.field_417__Queue_4kz73l = new ConcurrentLinkedQueue<>();
      this.Н = new ConcurrentLinkedQueue<>();
      this.field_413__Map_i9eozg = new HashMap<>();
      this.blockMarkers = new ArrayList<>();
      this.incomingMarkers = new ArrayList<>();
      this.field_442__Map_i9eozg = new HashMap<>();
      this.field_41f__Object_yenjub = new Object();
      this.field_417__FuntimeHelperModule_C_85EptBQzY9R50mOf_1l127v8 = FuntimeHelperModule.UsePhase.IDLE;
      this.ЕТ = -1;
      this.ЕЧ = -1;
      this.playerTickEventListener = this::н;
      this.inputKeyEventListener = this::т;
      this.packetReceiveEventListener = this::т;
      this.hudRenderEventListener = this::ы;
      this.addSettings(
         new Setting[]{
            this.menuKeybindSetting,
            this.revealingDustKeybindSetting,
            this.disorientationKeybindSetting,
            this.freezingSnowballKeybindSetting,
            this.platformKeybindSetting,
            this.trapKeybindSetting,
            this.fireTornadoKeybindSetting,
            this.divineAuraKeybindSetting,
            this.firecrackerKeybindSetting,
            this.holyWaterKeybindSetting,
            this.ragePotionKeybindSetting,
            this.paladinPotionKeybindSetting,
            this.assassinPotionKeybindSetting,
            this.radiationPotionKeybindSetting,
            this.sleepingPotionKeybindSetting,
            this.structureTimerSetting,
            this.platformAndTrapTimersSetting
         }
      );
      List.of(
            this.revealingDustKeybindSetting,
            this.disorientationKeybindSetting,
            this.freezingSnowballKeybindSetting,
            this.platformKeybindSetting,
            this.trapKeybindSetting,
            this.fireTornadoKeybindSetting,
            this.divineAuraKeybindSetting,
            this.firecrackerKeybindSetting,
            this.holyWaterKeybindSetting,
            this.ragePotionKeybindSetting,
            this.paladinPotionKeybindSetting,
            this.assassinPotionKeybindSetting,
            this.radiationPotionKeybindSetting,
            this.sleepingPotionKeybindSetting
         )
         .forEach(var0 -> var0.visibleWhen(() -> false));
   }

   public List<BoundItemEntry> method_43d__List_1wvunsu() {
      return List.of(
         new BoundItemEntry(Items.SUGAR, this.revealingDustKeybindSetting.getValue()),
         new BoundItemEntry(Items.ENDER_EYE, this.disorientationKeybindSetting.getValue()),
         new BoundItemEntry(Items.SNOWBALL, this.freezingSnowballKeybindSetting.getValue()),
         new BoundItemEntry(Items.DRIED_KELP, this.platformKeybindSetting.getValue()),
         new BoundItemEntry(Items.NETHERITE_SCRAP, this.trapKeybindSetting.getValue()),
         new BoundItemEntry(Items.FIRE_CHARGE, this.fireTornadoKeybindSetting.getValue()),
         new BoundItemEntry(Items.PHANTOM_MEMBRANE, this.divineAuraKeybindSetting.getValue()),
         new BoundItemEntry(this.Я(аР0), this.firecrackerKeybindSetting.getValue()),
         new BoundItemEntry(this.Я(аРу), this.holyWaterKeybindSetting.getValue()),
         new BoundItemEntry(this.Я(аРI), this.ragePotionKeybindSetting.getValue()),
         new BoundItemEntry(this.Я(аРы), this.paladinPotionKeybindSetting.getValue()),
         new BoundItemEntry(this.Я(аРш), this.assassinPotionKeybindSetting.getValue()),
         new BoundItemEntry(this.Я(аРц), this.radiationPotionKeybindSetting.getValue()),
         new BoundItemEntry(this.Я(азЕ), this.sleepingPotionKeybindSetting.getValue())
      );
   }

   private void аЦ() {
      MC.gui
         .setScreen(
            new ItemBindScreen(
               MC.gui.screen(),
               аРЫ,
               List.of(
                  new ItemBindScreen.BindEntry(аР诶, ItemBindScreen.BindCategory.ITEMS, Items.ENDER_EYE.getDefaultInstance(), this.disorientationKeybindSetting),
                  new ItemBindScreen.BindEntry(аРБ, ItemBindScreen.BindCategory.ITEMS, Items.SUGAR.getDefaultInstance(), this.revealingDustKeybindSetting),
                  new ItemBindScreen.BindEntry(аР西, ItemBindScreen.BindCategory.ITEMS, Items.NETHERITE_SCRAP.getDefaultInstance(), this.trapKeybindSetting),
                  new ItemBindScreen.BindEntry(аРК, ItemBindScreen.BindCategory.ITEMS, Items.DRIED_KELP.getDefaultInstance(), this.platformKeybindSetting),
                  new ItemBindScreen.BindEntry(
                     аР弟, ItemBindScreen.BindCategory.ITEMS, Items.PHANTOM_MEMBRANE.getDefaultInstance(), this.divineAuraKeybindSetting
                  ),
                  new ItemBindScreen.BindEntry(аРО, ItemBindScreen.BindCategory.ITEMS, Items.SNOWBALL.getDefaultInstance(), this.freezingSnowballKeybindSetting),
                  new ItemBindScreen.BindEntry(аРВ, ItemBindScreen.BindCategory.ITEMS, Items.FIRE_CHARGE.getDefaultInstance(), this.fireTornadoKeybindSetting),
                  new ItemBindScreen.BindEntry(аРЬ, ItemBindScreen.BindCategory.POTIONS, this.Я(аРУ), this.holyWaterKeybindSetting),
                  new ItemBindScreen.BindEntry(аРб, ItemBindScreen.BindCategory.POTIONS, this.Я(аРС), this.sleepingPotionKeybindSetting),
                  new ItemBindScreen.BindEntry(аРд, ItemBindScreen.BindCategory.POTIONS, this.Я(аРИ), this.paladinPotionKeybindSetting),
                  new ItemBindScreen.BindEntry(аР9, ItemBindScreen.BindCategory.POTIONS, this.Я(аРк), this.assassinPotionKeybindSetting),
                  new ItemBindScreen.BindEntry(аР3, ItemBindScreen.BindCategory.POTIONS, this.Я(аР衣), this.ragePotionKeybindSetting),
                  new ItemBindScreen.BindEntry(аРХ, ItemBindScreen.BindCategory.POTIONS, this.Я(аР1), this.radiationPotionKeybindSetting),
                  new ItemBindScreen.BindEntry(аРн, ItemBindScreen.BindCategory.OTHER, this.Я(аР_), this.firecrackerKeybindSetting)
               )
            )
         );
   }

   public List<TimedItemMarker> getBlockMarkers() {
      return this.blockMarkers;
   }

   private List<BlockPos> Я(BlockPos var1, int var2) {
      ArrayList var3 = new ArrayList();

      for (int var4 = var1.getX() - var2; var4 <= var1.getX() + var2; var4++) {
         for (int var5 = var1.getZ() - var2; var5 <= var1.getZ() + var2; var5++) {
            for (int var6 = var1.getY() - var2; var6 < var1.getY() + var2; var6++) {
               var3.add(new BlockPos(var4, var6, var5));
            }
         }
      }

      return var3;
   }

   private void т(InputKeyEvent var1) {
      boolean var2 = var1.getAction() == 1;
      if (MC.gui.screen() == null) {
         if (var2 && var1.getKeyCode() == this.revealingDustKeybindSetting.getValue()) {
            this.Я(Items.SUGAR, азъ);
         }

         if (var2 && var1.getKeyCode() == this.disorientationKeybindSetting.getValue()) {
            this.Я(Items.ENDER_EYE, азЛ);
         }

         if (var2 && var1.getKeyCode() == this.trapKeybindSetting.getValue()) {
            this.Я(Items.NETHERITE_SCRAP, азO);
         }

         if (var2 && var1.getKeyCode() == this.freezingSnowballKeybindSetting.getValue()) {
            this.Я(Items.SNOWBALL, азТ);
         }

         if (var2 && var1.getKeyCode() == this.platformKeybindSetting.getValue()) {
            this.Я(Items.DRIED_KELP, азЧ);
         }

         if (var2 && var1.getKeyCode() == this.fireTornadoKeybindSetting.getValue()) {
            this.Я(Items.FIRE_CHARGE, азв);
         }

         if (var2 && var1.getKeyCode() == this.divineAuraKeybindSetting.getValue()) {
            this.Я(Items.PHANTOM_MEMBRANE, азж);
         }

         if (var2 && var1.getKeyCode() == this.firecrackerKeybindSetting.getValue()) {
            this.method_41a__void(азщ);
         }

         if (var2 && var1.getKeyCode() == this.holyWaterKeybindSetting.getValue()) {
            this.method_41a__void(аз7);
         }

         if (var2 && var1.getKeyCode() == this.ragePotionKeybindSetting.getValue()) {
            this.method_41a__void(азl);
         }

         if (var2 && var1.getKeyCode() == this.paladinPotionKeybindSetting.getValue()) {
            this.method_41a__void(азо);
         }

         if (var2 && var1.getKeyCode() == this.assassinPotionKeybindSetting.getValue()) {
            this.method_41a__void(азЪ);
         }

         if (var2 && var1.getKeyCode() == this.radiationPotionKeybindSetting.getValue()) {
            this.method_41a__void(азй);
         }

         if (var2 && var1.getKeyCode() == this.sleepingPotionKeybindSetting.getValue()) {
            this.method_41a__void(азЯ);
         }
      }
   }

   private void аТ() {
      this.с(false);
      InventoryActionPause.Н(this.field_41f__Object_yenjub);
      this.ам();
      this.field_417__FuntimeHelperModule_EmdGHYFU7rTxTtN5_eigab3 = null;
      this.field_417__FuntimeHelperModule_C_85EptBQzY9R50mOf_1l127v8 = FuntimeHelperModule.UsePhase.IDLE;
      this.ЕO = 0;
      this.ЕТ = -1;
      this.ЕЧ = -1;
      this.field_31 = false;
   }

   private void method_42f__void(FuntimeHelperModule.BoundProduct var1) {
      if (MC.player != null
         && this.field_417__FuntimeHelperModule_EmdGHYFU7rTxTtN5_eigab3 == null
         && this.field_417__FuntimeHelperModule_C_85EptBQzY9R50mOf_1l127v8 == FuntimeHelperModule.UsePhase.IDLE) {
         int var2 = this.method_42f__int(var1);
         if (var2 == -1) {
            ChatMessages.show(var1.name() + " не найдена");
         } else {
            this.field_417__FuntimeHelperModule_EmdGHYFU7rTxTtN5_eigab3 = var1;
            this.ЕЧ = var2;
            this.ЕТ = MC.player.getInventory().selected;
            this.field_417__FuntimeHelperModule_C_85EptBQzY9R50mOf_1l127v8 = FuntimeHelperModule.UsePhase.ACQUIRE;
         }
      }
   }

   private void аз() {
      KeyMapping[] var1 = new KeyMapping[]{
         MC.options.keyUp, MC.options.keyDown, MC.options.keyLeft, MC.options.keyRight, MC.options.keyJump, MC.options.keySprint
      };

      for (KeyMapping var5 : var1) {
         var5.setDown(false);
      }
   }

   private void ы(HudRenderEvent var1) {
      if (var1.getGraphics() != null && MC.level != null) {
         if (this.structureTimerSetting.getValue()) {
            for (TimedItemMarker var3 : this.blockMarkers) {
               this.renderMarker(var3);
            }
         }

         if (this.platformAndTrapTimersSetting.getValue()) {
            for (TimedItemMarker var5 : this.incomingMarkers) {
               this.renderMarker(var5);
            }
         }
      }
   }

   private int method_412__int() {
      return DimasikClient.getInstance().getManagers().getModules().getGuiMove().getStopTicksSetting().getValue().intValue();
   }

   private void Я(Map<BlockPos, BlockState> var1) {
      for (BlockPos var3 : var1.keySet()) {
         Vec3 var4 = Vec3.atCenterOf(var3);
         if (this.Я(var3.above(2), var1)) {
            this.addBlockMarker(Items.NETHERITE_SCRAP, var4, (double)System.currentTimeMillis() + 15000.0);
         } else if (this.Ю(var3.above(3), var1)) {
            this.addBlockMarker(Items.NETHERITE_SCRAP, var4, (double)System.currentTimeMillis() + 30000.0);
         }
      }
   }

   private void ац() {
      if (this.field_417__FuntimeHelperModule_C_85EptBQzY9R50mOf_1l127v8 != FuntimeHelperModule.UsePhase.IDLE
         && MC.player != null
         && MC.gameMode != null
         && MC.gui.screen() == null) {
         if (this.field_417__FuntimeHelperModule_C_85EptBQzY9R50mOf_1l127v8 == FuntimeHelperModule.UsePhase.ACQUIRE) {
            if (!InventoryActionPause.Ц(this.field_41f__Object_yenjub)) {
               return;
            }

            this.с(true);
            this.field_417__FuntimeHelperModule_C_85EptBQzY9R50mOf_1l127v8 = FuntimeHelperModule.UsePhase.WAIT_MOVEMENT;
            this.ЕO = this.method_412__int();
         }

         this.аз();
         if (this.ЕO > 0) {
            this.ЕO--;
         } else {
            switch (this.field_417__FuntimeHelperModule_C_85EptBQzY9R50mOf_1l127v8) {
               case WAIT_MOVEMENT:
                  this.ЕЧ = this.method_42f__int(this.field_417__FuntimeHelperModule_EmdGHYFU7rTxTtN5_eigab3);
                  if (this.ЕЧ == -1) {
                     ChatMessages.show(this.field_417__FuntimeHelperModule_EmdGHYFU7rTxTtN5_eigab3.name() + " не найдена");
                     this.аТ();
                     return;
                  }

                  if (this.ЕЧ < 9) {
                     this.П(this.ЕЧ);
                  } else {
                     TrackedInventoryActions.swapWithHotbar(this.ЕТ, this.ЕЧ);
                     this.field_31 = true;
                  }

                  this.field_417__FuntimeHelperModule_C_85EptBQzY9R50mOf_1l127v8 = FuntimeHelperModule.UsePhase.USE;
                  this.ЕO = this.method_412__int();
                  break;
               case USE:
                  MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
                  this.field_417__FuntimeHelperModule_C_85EptBQzY9R50mOf_1l127v8 = FuntimeHelperModule.UsePhase.RESTORE;
                  this.ЕO = this.method_412__int();
                  break;
               case RESTORE:
                  if (this.field_31) {
                     TrackedInventoryActions.swapWithHotbar(this.ЕТ, this.ЕЧ);
                  }

                  this.П(this.ЕТ);
                  this.field_417__FuntimeHelperModule_C_85EptBQzY9R50mOf_1l127v8 = FuntimeHelperModule.UsePhase.FINISH;
                  this.ЕO = this.method_412__int();
                  break;
               case FINISH:
                  this.аТ();
            }
         }
      }
   }

   private void renderMarker(TimedItemMarker marker) {
      String worldPath = this.getWorldPath();
      int anarchy = this.getCurrentAnarchy();
      if (marker.getWorldPath().equals(worldPath) && (marker.getAnarchy() < 0 || anarchy < 0 || marker.getAnarchy() == anarchy)) {
         Vector2f screenPosition = ScreenProjection.projectToScreen(marker.getPosition());
         if (screenPosition != null) {
            double remainingSeconds = Math.max(0.0, (marker.getExpiresAtMillis() - (double)System.currentTimeMillis()) / 1000.0);
            String timeText = String.format(Locale.US, аза, (double)Math.round(remainingSeconds * 10.0) / 10.0);
            float width = 34.0F + GuiRenderContext.getTextWidth(SdfFonts.medium(), timeText, 12);
            float height = 24.0F;
            float x = screenPosition.x - width * 0.5F;
            float y = screenPosition.y - height * 0.5F;
            GuiRenderContext.drawShadow(x, y, width, height, 9.0F, ColorUtils.packArgb(0, 0, 0, 205.0));
            GuiRenderContext.drawRoundedRect(x, y, width, height, 7.0F, ColorUtils.packArgb(9, 14, 22, 140.0));
            GuiRenderContext.drawOutline(x, y, width, height, 1.0F, 7.0F, ColorUtils.packArgb(93, 184, 255, 38.0));
            GuiRenderContext.drawItem(marker.getItem().getDefaultInstance(), x + 6.0F, y + 4.0F, 1.0F, false);
            GuiRenderContext.drawText(SdfFonts.medium(), timeText, x + 27.0F, y + 4.0F, 12, ColorUtils.packArgb(232, 246, 255, 255.0));
         }
      }
   }

   private int method_42f__int(FuntimeHelperModule.BoundProduct var1) {
      if (MC.player != null && var1 != null) {
         NonNullList var2 = MC.player.getInventory().getNonEquipmentItems();

         for (int var3 = var2.size() - 1; var3 >= 0; var3--) {
            ItemStack var4 = (ItemStack)var2.get(var3);
            if (!var4.isEmpty() && var4.is(var1.item()) && (var1.catalogEntry() == null || var1.catalogEntry().matches(var4))) {
               return var3;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   private void ам() {
      if (MC.gui.screen() == null) {
         KeyMapping[] var1 = new KeyMapping[]{
            MC.options.keyUp, MC.options.keyDown, MC.options.keyLeft, MC.options.keyRight, MC.options.keyJump, MC.options.keySprint
         };

         for (KeyMapping var5 : var1) {
            var5.setDown(InputConstants.isKeyDown(MC.getWindow(), var5.key.getValue()));
         }
      }
   }

   private void с(boolean var1) {
      if (var1) {
         DimasikClient.getInstance().getManagers().getModules().getGuiMove().в(this.field_41f__Object_yenjub);
      } else {
         DimasikClient.getInstance().getManagers().getModules().getGuiMove().method_32(this.field_41f__Object_yenjub);
      }
   }

   private void П(int var1) {
      if (var1 >= 0 && var1 <= 8) {
         MC.player.getInventory().selected = var1;
         TrackedInventoryActions.sendSelectedSlot(var1);
      }
   }

   private int getCurrentAnarchy() {
      if (MC.level == null) {
         return -1;
      } else {
         Objective objective = MC.level.getScoreboard().getDisplayObjective(DisplaySlot.SIDEBAR);
         if (objective == null) {
            return -1;
         } else {
            Matcher matcher = Pattern.compile(азЮ).matcher(objective.getDisplayName().getString());
            return matcher.find() ? Integer.parseInt(matcher.group(1)) : -1;
         }
      }
   }

   private void ао() {
      if (MC.player != null && MC.gameMode != null && this.ЕТ >= 0) {
         if (this.field_31 && this.ЕЧ >= 9) {
            TrackedInventoryActions.swapWithHotbar(this.ЕТ, this.ЕЧ);
         }

         this.П(this.ЕТ);
      }
   }

   @Override
   public void onDisable() {
      this.blockMarkers.clear();
      this.incomingMarkers.clear();
      this.field_417__Queue_4kz73l.clear();
      this.Н.clear();
      this.field_413__Map_i9eozg.clear();
      this.ао();
      this.аТ();
   }

   private boolean Я(BlockPos var1, Map<BlockPos, BlockState> var2) {
      int var3 = 0;

      for (BlockPos var5 : this.Я(var1, 2)) {
         if (Vec3.atCenterOf(var5).distanceTo(Vec3.atCenterOf(var1)) < 2.0) {
            BlockState var6 = var2.get(var5);
            if (var6 != null && !var6.isAir()) {
               var3++;
            }
         } else if (!var5.equals(var1.above(2).north().east())
            && !var5.equals(var1.above(2).north().west())
            && !var5.equals(var1.above(2).south().east())
            && !var5.equals(var1.above(2).south().west())) {
            BlockState var7 = var2.get(var5);
            if (var7 == null || var7.isAir()) {
               var3++;
            }
         }

         if (var3 > 5) {
            return false;
         }
      }

      return true;
   }

   private void т(PacketReceiveEvent var1) {
      if (this.platformAndTrapTimersSetting.getValue() && var1.getPacket() instanceof ClientboundSoundPacket var2) {
         this.Н.addAll(FuntimeItemCatalog.getSoundMarkers(var2));
      }

      if (this.structureTimerSetting.getValue()) {
         HashMap var6 = new HashMap();
         if (var1.getPacket() instanceof ClientboundSectionBlocksUpdatePacket var4) {
            var4.runUpdates((var1x, var2x) -> var6.put(var1x.immutable(), var2x));
         } else {
            if (!(var1.getPacket() instanceof ClientboundBlockUpdatePacket var7)) {
               return;
            }

            var6.put(var7.getPos().immutable(), var7.getBlockState());
         }

         if (!var6.isEmpty()) {
            this.field_417__Queue_4kz73l.add(var6);
         }
      }
   }

   private void method_41a__void(String var1) {
      SpecialItemCatalog.CatalogItem var2 = SpecialItemCatalog.З0.stream().filter(var1xx -> var1xx.name().equals(var1)).findFirst().orElse(null);
      this.method_42f__void(new FuntimeHelperModule.BoundProduct(Items.SPLASH_POTION, var2, var1.replace(азЦ, "")));
   }

   private void addBlockMarker(Item item, Vec3 position, double expiresAtMillis) {
      if (this.blockMarkers.stream().noneMatch(var1x -> var1x.getPosition().equals(position))) {
         this.blockMarkers.add(new TimedItemMarker(item, position, this.getWorldPath(), this.getCurrentAnarchy(), expiresAtMillis));
      }
   }

   private static record BoundProduct(Item item, SpecialItemCatalog.CatalogItem catalogEntry, String name) {
   }

   private static record TimedState(BlockState state, long time) {
   }

   private static enum UsePhase {
      IDLE,
      ACQUIRE,
      WAIT_MOVEMENT,
      USE,
      RESTORE,
      FINISH;
   }
}
