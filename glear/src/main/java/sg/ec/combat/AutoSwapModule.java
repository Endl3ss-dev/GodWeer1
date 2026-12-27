package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Locale;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.SnbtPrinterTagVisitor;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.StringUtil;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class AutoSwapModule extends Module {
   private static final String Зй = "minecraft:player_head@count=1#746f5fd026d01d8bf903146741d073afd590a109d4e459a9019a1d5f76571356";
   private final ModeSetting mode;
   private final ModeSetting firstItem;
   private final ModeSetting secondItem;
   private final TextSetting sphereItemSignature;
   private final TextSetting sphereDataSignature;
   private final BooleanSetting ignoreNormalTotems;
   private final BooleanSetting axeAttackSpeed;
   private final BooleanSetting maximumDamage;
   private final DamageHeadSwapHelper damageSwapHelper;
   private final EventListener<AttackEntityEvent> attackListener;
   private final KeybindSetting activationKey;
   private final KeybindSetting sphereKey;
   private AutoSwapModule.SwapSide swapSide;
   private boolean swapRequested;
   private AutoSwapWheelScreen closingWheel;
   private final ActionScheduler scheduler;
   private final InventoryActionPause field_417__eYvdMTnTPHFgdfN5_8oo8vb;
   private int pendingSlot;
   private final ItemStack[] entries;
   private final String[] entryNames;
   private final EventListener<PlayerTickEvent> tickListener;
   private final EventListener<InputKeyEvent> keyListener;
   private final EventListener<HudRenderEvent> renderListener;
   private static final String MODULE_NAME = new String("AutoSwap");
   private static final String MODULE_DESCRIPTION = new String("Автоматически перемещает предметы между главной и второй руками");
   private static final String сЕЭ = new String("Режим");
   private static final String сЕЙ = new String("Обычный");
   private static final String сЕФ = new String("Тройной");
   private static final String сЕЮ = new String("Первый предмет");
   private static final String сЕъ = new String("Сфера, Шар");
   private static final String сЕЛ = new String("Талисман");
   private static final String сЕO = new String("Щит");
   private static final String сЕТ = new String("Золотое яблоко");
   private static final String сЕЧ = new String("Второй предмет");
   private static final String сЕв = new String("Сфера, Шар");
   private static final String сЕж = new String("Талисман");
   private static final String сЕщ = new String("Щит");
   private static final String сЕ7 = new String("Золотое яблоко");
   private static final String сЕl = new String("Cerberus Item Signature");
   private static final String сЕо = new String("minecraft:player_head@count=1#746f5fd026d01d8bf903146741d073afd590a109d4e459a9019a1d5f76571356");
   private static final String сЕЪ = new String("Cerberus Item Data Signature");
   private static final String сЕй = new String("Игнорировать обычные тотемы");
   private static final String сЕЯ = new String("Топор под скорость атаки");
   private static final String сЕЦ = new String("Макс.урон");
   private static final String сЕ4 = new String("Клавиша свапа");
   private static final String сЕя = new String("Свап Сферы Цербера");
   private static final String сЕ5 = new String("Тройной");
   private static final String сЕэ = new String("Легитный");
   private static final String сЕ2 = new String("Рейджовый");
   private static final String сЕ6 = new String("swap");
   private static final String сЕ8 = new String("M");
   private static final String сЕю = new String("В левой руке");
   private static final String сЕм = new String("Сфера, Шар");
   private static final String сЕь = new String("Талисман");
   private static final String сЕи = new String("Щит");
   private static final String сЕе = new String("Любая еда");
   private static final String сЕМ = new String("Золотое яблоко");
   private static final String сЕч = new String("Сфера, Шар");
   private static final String сЕп = new String("Талисман");
   private static final String сЕЫ = new String("Щит");
   private static final String сЕ诶 = new String("Любая еда");
   private static final String сЕБ = new String("Золотое яблоко");
   private static final String сЕ西 = new String("Тройной");
   private static final String сЕК = new String("Легитный");
   private static final String сЕ弟 = new String("wheel-swap");
   private static final String сЕО = new String("\\s+");
   private static final String сЕВ = new String(" ");
   private static final String сЕЬ = new String("сфера цербера");
   private static final String сЕУ = new String("cerberus sphere");
   private static final String сЕб = new String("SHA-256");
   private static final String сЕС = new String("wheel-swap");
   private static final String сЕд = new String("Тройной");
   private static final String сЕИ = new String("Обычный");
   private static final String сЕ9 = new String("Талисман");
   private static final String сЕк = new String("Талисман");
   private static final String сЕ3 = new String("Обычный");
   private static final String сЕ衣 = new String("Обычный");

   private boolean canSwap() {
      return MC.player != null
         && MC.level != null
         && MC.gameMode != null
         && MC.gui.screen() == null
         && MC.player.isAlive()
         && !MC.player.isRemoved()
         && !MC.player.isSpectator()
         && MC.player.containerMenu == MC.player.inventoryMenu
         && MC.player.inventoryMenu.getCarried().isEmpty();
   }

   public AutoSwapModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.mode = new ModeSetting(сЕЭ, new SettingOption(сЕЙ), new SettingOption(сЕФ));
      this.firstItem = new ModeSetting(сЕЮ, new SettingOption(сЕъ), new SettingOption(сЕЛ), new SettingOption(сЕO), new SettingOption(сЕТ))
         .visibleWhen(() -> this.mode.is(сЕ衣));
      this.secondItem = new ModeSetting(сЕЧ, new SettingOption(сЕв), new SettingOption(сЕж), new SettingOption(сЕщ), new SettingOption(сЕ7))
         .visibleWhen(() -> this.mode.is(сЕ3));
      this.sphereItemSignature = new TextSetting(сЕl, сЕо).visibleWhen(() -> false);
      this.sphereDataSignature = new TextSetting(сЕЪ, "").visibleWhen(() -> false);
      this.ignoreNormalTotems = new BooleanSetting(сЕй, true).visibleWhen(() -> this.mode.is(сЕИ) && (this.firstItem.is(сЕ9) || this.secondItem.is(сЕк)));
      this.axeAttackSpeed = new BooleanSetting(сЕЯ, false);
      this.maximumDamage = new BooleanSetting(сЕЦ, false);
      this.damageSwapHelper = new DamageHeadSwapHelper();
      this.attackListener = var1 -> {
         if (this.maximumDamage.getValue() && var1.getPlayer() == MC.player && var1.getStage() == AttackEntityEvent.Stage.PRE) {
            this.damageSwapHelper.onAttack();
         }
      };
      this.activationKey = new KeybindSetting(сЕ4, -1);
      this.sphereKey = new KeybindSetting(сЕя, 71);
      this.swapSide = AutoSwapModule.SwapSide.FIRST;
      this.swapRequested = false;
      this.scheduler = new ActionScheduler();
      this.field_417__eYvdMTnTPHFgdfN5_8oo8vb = new InventoryActionPause();
      this.pendingSlot = -1;
      this.entries = new ItemStack[]{ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY};
      this.entryNames = new String[]{"", "", ""};
      this.tickListener = this::onTick;
      this.keyListener = this::onKey;
      this.renderListener = this::onHudRender;
      this.addSettings(
         new Setting[]{
            this.mode,
            this.firstItem,
            this.secondItem,
            this.ignoreNormalTotems,
            this.axeAttackSpeed,
            this.maximumDamage,
            this.activationKey,
            this.sphereKey,
            this.sphereItemSignature,
            this.sphereDataSignature
         }
      );
   }

   private boolean isSpecialTotem(ItemStack stack) {
      return stack != null && !stack.isEmpty() && stack.is(Items.TOTEM_OF_UNDYING) && !this.isNormalTotem(stack);
   }

   @Override
   public void onDisable() {
      this.damageSwapHelper.restore();
      if (MC.gui.screen() instanceof AutoSwapWheelScreen wheel) {
         wheel.finish(false);
      }

      this.closingWheel = null;
      this.scheduler.method_417__CopyOnWriteArrayList_giui9w().clear();
      this.swapRequested = false;
      this.pendingSlot = -1;
   }

   private int findItemSlot(Item item) {
      if (item == Items.TOTEM_OF_UNDYING && this.ignoreNormalTotems.getValue()) {
         return this.findSpecialTotemSlot();
      } else {
         return item == null ? this.findBestFoodSlot() : this.findExactItemSlot(item);
      }
   }

   public ItemStack getEntry(int index) {
      return index >= 0 && index < this.entries.length ? this.entries[index] : ItemStack.EMPTY;
   }

   private int findExactItemSlot(Item item) {
      for (int index = 0; index < 36; index++) {
         ItemStack stack = MC.player.getInventory().getItem(index);
         if (!this.isReservedSphere(stack) && stack.getItem() == item) {
            return this.toMenuSlot(index);
         }
      }

      return -1;
   }

   public void setClosingWheel(AutoSwapWheelScreen wheel) {
      this.closingWheel = wheel;
   }

   private String itemSignature(ItemStack stack) {
      if (stack != null && !stack.isEmpty() && MC.level != null) {
         ItemStack copy = stack.copy();
         copy.setCount(1);
         Tag tag = (Tag)ItemStack.CODEC.encodeStart(MC.level.registryAccess().createSerializationContext(NbtOps.INSTANCE), copy).result().orElse(null);
         if (tag == null) {
            return "";
         } else {
            String snbt = new SnbtPrinterTagVisitor().visit(tag);
            String itemId = BuiltInRegistries.ITEM.getKey(copy.getItem()).toString();

            try {
               byte[] digest = MessageDigest.getInstance(сЕб).digest(snbt.getBytes(StandardCharsets.UTF_8));
               return itemId + "@count=1#" + HexFormat.of().formatHex(digest);
            } catch (NoSuchAlgorithmException var7) {
               return "";
            }
         }
      } else {
         return "";
      }
   }

   private boolean isAlreadySelected(ItemStack template, String name) {
      return MC.player != null && this.matches(MC.player.getOffhandItem(), template, name);
   }

   private int findMatchingSlot(ItemStack template, String name) {
      if (template != null && !template.isEmpty() && MC.player != null) {
         NonNullList inventory = MC.player.getInventory().getNonEquipmentItems();

         for (int exactIndex = 0; exactIndex < inventory.size(); exactIndex++) {
            if (ItemStack.isSameItemSameComponents((ItemStack)inventory.get(exactIndex), template)) {
               return this.toMenuSlot(exactIndex);
            }
         }

         for (int fallbackIndex = 0; fallbackIndex < inventory.size(); fallbackIndex++) {
            if (this.matches((ItemStack)inventory.get(fallbackIndex), template, name)) {
               return this.toMenuSlot(fallbackIndex);
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   private void onHudRender(HudRenderEvent event) {
      if (this.closingWheel != null && event.getGraphics() != null && this.closingWheel.renderClosing(event.getGraphics())) {
         this.closingWheel = null;
      }
   }

   public void onTick(PlayerTickEvent event) {
      this.damageSwapHelper.update(this.maximumDamage.getValue());
      if (MC.player != null && MC.level != null && this.sphereDataSignature.getValue().isBlank()) {
         for (ItemStack stack : MC.player.getInventory().getNonEquipmentItems()) {
            if (this.isNamedCerberusSphere(stack)) {
               this.rememberSphereSignature(stack);
               if (!this.sphereDataSignature.getValue().isBlank()) {
                  break;
               }
            }
         }

         if (this.isNamedCerberusSphere(MC.player.getOffhandItem())) {
            this.rememberSphereSignature(MC.player.getOffhandItem());
         }
      }

      if (MC.gui.screen() == null) {
         this.updateWeapon();
         if (this.swapRequested) {
            this.updateRequestedSwap();
         }

         if (this.pendingSlot != -1) {
            if (DimasikClient.getInstance().getManagers().getModules().getGuiMove().getSwapModeSetting().is(сЕэ)) {
               this.runManagedSwap();
            } else if (DimasikClient.getInstance().getManagers().getModules().getGuiMove().getSwapModeSetting().is(сЕ2)) {
               this.runImmediateSwap();
            }
         }
      }
   }

   private void rememberSphereSignature(ItemStack stack) {
      String signature = this.sphereDataSignature(stack);
      if (!signature.isEmpty()) {
         this.sphereDataSignature.setValue(signature);
      }
   }

   private boolean isReservedSphere(ItemStack stack) {
      return this.hasSphereKey() && this.isCerberusSphere(stack);
   }

   private Item secondItemType() {
      String var1 = this.secondItem.getSelectedOption().getName();

      return switch (var1) {
         case "Сфера, Шар" -> Items.PLAYER_HEAD;
         case "Талисман" -> Items.TOTEM_OF_UNDYING;
         case "Щит" -> Items.SHIELD;
         case "Любая еда" -> null;
         case "Золотое яблоко" -> Items.GOLDEN_APPLE;
         default -> Items.AIR;
      };
   }

   private int findSpecialTotemSlot() {
      for (int index = 0; index < 36; index++) {
         ItemStack stack = MC.player.getInventory().getItem(index);
         if (!this.isReservedSphere(stack) && this.isSpecialTotem(stack)) {
            return this.toMenuSlot(index);
         }
      }

      return -1;
   }

   private void runManagedSwap() {
      int slot = this.pendingSlot;
      this.scheduler.З(сЕ6, () -> this.scheduler.Е(40, slot), this.scheduler::е1);
      this.pendingSlot = -1;
   }

   private boolean isNormalTotem(ItemStack stack) {
      if (stack != null && !stack.isEmpty() && stack.is(Items.TOTEM_OF_UNDYING)) {
         String name = StringUtil.stripColor(stack.getHoverName().getString()).trim();
         String normalName = StringUtil.stripColor(Component.translatable(Items.TOTEM_OF_UNDYING.getDescriptionId()).getString()).trim();
         return name.equalsIgnoreCase(normalName);
      } else {
         return false;
      }
   }

   private boolean matches(ItemStack candidate, ItemStack template, String name) {
      return candidate != null
         && template != null
         && !candidate.isEmpty()
         && !template.isEmpty()
         && candidate.getItem() == template.getItem()
         && (ItemStack.isSameItemSameComponents(candidate, template) || !name.isBlank() && candidate.getHoverName().getString().equalsIgnoreCase(name));
   }

   public AutoSwapWheelScreen getClosingWheel() {
      return this.closingWheel;
   }

   private boolean isNamedCerberusSphere(ItemStack stack) {
      if (stack != null && !stack.isEmpty() && stack.is(Items.PLAYER_HEAD)) {
         String name = StringUtil.stripColor(stack.getHoverName().getString())
            .toLowerCase(Locale.ROOT)
            .replace('ё', 'е')
            .replace(' ', ' ')
            .trim()
            .replaceAll(сЕО, сЕВ);
         return name.contains(сЕЬ) || name.contains(сЕУ);
      } else {
         return false;
      }
   }

   private int findBestFoodSlot() {
      int bestSlot = -1;
      int bestNutrition = -1;

      for (int index = 0; index < 36; index++) {
         ItemStack stack = MC.player.getInventory().getItem(index);
         if (!this.isReservedSphere(stack)) {
            FoodProperties food = (FoodProperties)stack.get(DataComponents.FOOD);
            if (food != null && food.nutrition() > bestNutrition) {
               bestNutrition = food.nutrition();
               bestSlot = this.toMenuSlot(index);
            }
         }
      }

      return bestSlot;
   }

   private void updateWeapon() {
      if (this.axeAttackSpeed.getValue()
         && MC.player != null
         && MC.level != null
         && MC.gameMode != null
         && !MC.player.isUsingItem()
         && !MC.gameMode.isDestroying()) {
         ItemStack mainHand = MC.player.getMainHandItem();
         if (mainHand.is(ItemTags.SWORDS) || mainHand.is(ItemTags.AXES)) {
            TagKey desiredTag = AttackSpeedHeadDetector.hasAttackSpeedBonus(MC.player.getOffhandItem()) ? ItemTags.AXES : ItemTags.SWORDS;
            if (!mainHand.is(desiredTag)) {
               for (int slot = 0; slot < 9; slot++) {
                  if (MC.player.getInventory().getItem(slot).is(desiredTag)) {
                     MC.player.getInventory().setSelectedSlot(slot);
                     MC.gameMode.ensureHasSentCarriedItem();
                     return;
                  }
               }
            }
         }
      }
   }

   private Item firstItemType() {
      String var1 = this.firstItem.getSelectedOption().getName();

      return switch (var1) {
         case "Сфера, Шар" -> Items.PLAYER_HEAD;
         case "Талисман" -> Items.TOTEM_OF_UNDYING;
         case "Щит" -> Items.SHIELD;
         case "Любая еда" -> null;
         case "Золотое яблоко" -> Items.GOLDEN_APPLE;
         default -> Items.AIR;
      };
   }

   private void runImmediateSwap() {
      this.scheduler.Е(40, this.pendingSlot);
      this.scheduler.е1();
      this.pendingSlot = -1;
   }

   private void notifySwap() {
      ItemStack stack = MC.player.getOffhandItem();
      NotificationOverlay.З(сЕ8, stack.getHoverName(), сЕю, -1, stack);
   }

   private void updateRequestedSwap() {
      if (this.swapRequested) {
         if (this.swapSide == AutoSwapModule.SwapSide.FIRST) {
            int firstSlot = this.findItemSlot(this.firstItemType());
            if (firstSlot != -1) {
               this.pendingSlot = firstSlot;
            }

            this.swapSide = AutoSwapModule.SwapSide.SECOND;
         } else if (this.swapSide == AutoSwapModule.SwapSide.SECOND) {
            int secondSlot = this.findItemSlot(this.secondItemType());
            if (secondSlot != -1) {
               this.pendingSlot = secondSlot;
            }

            this.swapSide = AutoSwapModule.SwapSide.FIRST;
         }

         this.swapRequested = false;
      }
   }

   private int toMenuSlot(int inventoryIndex) {
      return inventoryIndex < 9 ? inventoryIndex + 36 : inventoryIndex;
   }

   private boolean hasSphereKey() {
      return this.sphereKey.getValue() >= 0;
   }

   private int findSphereSlot() {
      if (MC.player == null) {
         return -1;
      } else {
         for (int namedIndex = 0; namedIndex < 36; namedIndex++) {
            ItemStack namedStack = MC.player.getInventory().getItem(namedIndex);
            if (this.isNamedCerberusSphere(namedStack)) {
               this.rememberSphereSignature(namedStack);
               return this.toMenuSlot(namedIndex);
            }
         }

         for (int signatureIndex = 0; signatureIndex < 36; signatureIndex++) {
            ItemStack signatureStack = MC.player.getInventory().getItem(signatureIndex);
            if (this.isCerberusSphere(signatureStack)) {
               return this.toMenuSlot(signatureIndex);
            }
         }

         return -1;
      }
   }

   private String sphereDataSignature(ItemStack stack) {
      ItemStack copy = stack.copy();
      copy.setCount(1);
      copy.remove(DataComponents.CUSTOM_NAME);
      copy.remove(DataComponents.ITEM_NAME);
      copy.remove(DataComponents.REPAIR_COST);
      ItemStack plainHead = new ItemStack(Items.PLAYER_HEAD);
      plainHead.remove(DataComponents.ITEM_NAME);
      return ItemStack.isSameItemSameComponents(copy, plainHead) ? "" : this.itemSignature(copy);
   }

   public void onKey(InputKeyEvent event) {
      if (event.getKeyCode() == this.sphereKey.getValue() && this.sphereKey.getValue() >= 0) {
         if (event.getAction() == 1 && MC.gui.screen() == null) {
            int sphereSlot = this.findSphereSlot();
            if (sphereSlot != -1) {
               this.pendingSlot = sphereSlot;
            }
         }
      } else if (event.getKeyCode() == this.activationKey.getValue() && this.activationKey.getValue() >= 0) {
         if (!this.mode.is(сЕ5)) {
            if (MC.gui.screen() == null && event.getAction() == 1) {
               this.swapRequested = true;
            }
         } else if (event.getAction() == 1 && MC.gui.screen() == null) {
            MC.gui.setScreen(new AutoSwapWheelScreen(this, this.activationKey.getValue()));
         } else if (event.getAction() == 0 && MC.gui.screen() instanceof AutoSwapWheelScreen wheel) {
            wheel.finish(true);
         }
      }
   }

   public void selectEntry(int index) {
      if (this.isEnabled()
         && this.mode.is(сЕ西)
         && index >= 0
         && index < this.entries.length
         && !this.entries[index].isEmpty()
         && MC.player != null
         && MC.level != null
         && MC.gameMode != null) {
         ItemStack template = this.entries[index].copy();
         String name = this.entryNames[index];
         if (!this.isAlreadySelected(template, name) && this.findMatchingSlot(template, name) != -1) {
            LocalPlayer player = MC.player;
            ClientLevel level = MC.level;
            ClientPacketListener connection = MC.getConnection();
            boolean[] swapped = new boolean[]{false};
            Runnable swap = () -> {
               if (this.isEnabled()
                  && this.mode.is(сЕд)
                  && MC.player == player
                  && MC.level == level
                  && MC.getConnection() == connection
                  && this.canSwap()
                  && !this.isAlreadySelected(template, name)) {
                  int slot = this.findMatchingSlot(template, name);
                  if (slot != -1) {
                     this.scheduler.Е(40, slot);
                     swapped[0] = true;
                  }
               }
            };
            Runnable complete = () -> {
               if (swapped[0] && MC.player == player && MC.level == level && MC.getConnection() == connection && this.canSwap()) {
                  this.scheduler.е1();
                  this.notifySwap();
               }
            };
            this.scheduler.method_417__CopyOnWriteArrayList_giui9w().removeIf(var0 -> var0.ОO().equals(сЕС));
            if (DimasikClient.getInstance().getManagers().getModules().getGuiMove().getSwapModeSetting().is(сЕК)) {
               this.scheduler.З(сЕ弟, swap, complete);
            } else {
               swap.run();
               complete.run();
            }
         }
      }
   }

   public boolean setEntry(int index, ItemStack stack) {
      if (index >= 0 && index < this.entries.length && stack != null && !stack.isEmpty()) {
         ItemStack copy = stack.copy();
         copy.setCount(1);
         this.entries[index] = copy;
         this.entryNames[index] = stack.getHoverName().getString();
         return true;
      } else {
         return false;
      }
   }

   private boolean isCerberusSphere(ItemStack stack) {
      if (stack == null || stack.isEmpty() || !stack.is(Items.PLAYER_HEAD)) {
         return false;
      } else if (this.isNamedCerberusSphere(stack)) {
         this.rememberSphereSignature(stack);
         return true;
      } else {
         String dataSignature = this.sphereDataSignature.getValue();
         if (dataSignature != null && !dataSignature.isBlank() && dataSignature.equals(this.sphereDataSignature(stack))) {
            return true;
         } else {
            String signature = this.sphereItemSignature.getValue();
            if (signature != null && !signature.isBlank() && signature.equals(this.itemSignature(stack))) {
               this.rememberSphereSignature(stack);
               return true;
            } else {
               return false;
            }
         }
      }
   }

   public boolean isAvailable(int index) {
      return index >= 0
         && index < this.entries.length
         && !this.entries[index].isEmpty()
         && (this.isAlreadySelected(this.entries[index], this.entryNames[index]) || this.findMatchingSlot(this.entries[index], this.entryNames[index]) != -1);
   }

   public static enum SwapSide {
      FIRST,
      SECOND;
   }
}
