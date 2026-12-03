package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.serialization.DataResult;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import javax.swing.filechooser.FileSystemView;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.TypedDataComponent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.SnbtPrinterTagVisitor;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.RegistryOps;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.lwjgl.glfw.GLFW;

public class NBTTooltipsModule extends Module {
   private final SliderSetting lineLengthSetting;
   private static final String MODULE_NAME = new String("NBTTooltips");
   private static final String MODULE_DESCRIPTION = new String("Показывает данные предмета при наведении с Shift и F3+H");
   private static final String LINE_LENGTH_LABEL = new String("Длина строки");
   private static final float DEFAULT_LINE_LENGTH = 50.0F;
   private static final float MIN_LINE_LENGTH = 20.0F;
   private static final float MAX_LINE_LENGTH = 100.0F;
   private static final String READ_ERROR_MESSAGE = new String("Не удалось прочитать данные предмета");
   private static final String COMPONENT_COUNT_TRANSLATION = new String("item.components");
   private static final String COMPONENTS_HEADER = new String("NBT / компоненты:");
   private static final float PIXELS_PER_LINE_UNIT = 6.0F;
   private static final String LINE_BREAK_REGEX = new String("\\R");
   private static final String CHEST_TITLE_PREFIX = new String("Сундук: ");
   private static final String SLOT_PREFIX = new String("\nСлот ");
   private static final String ITEM_ID_PREFIX = new String("Предмет: ");
   private static final String ITEM_NAME_PREFIX = new String("Название: ");
   private static final String ITEM_COUNT_PREFIX = new String("Количество: ");
   private static final String ITEM_DATA_PREFIX = new String("Данные предмета: ");
   private static final String ALL_COMPONENTS_PREFIX = new String("Все компоненты: ");
   private static final String COMPONENT_INDENT = new String("  ");
   private static final String COMPONENT_SEPARATOR = new String(" = ");
   private static final String EXPORT_FILE_PREFIX = new String("NBTtooltips-");
   private static final String EXPORT_FILE_SUFFIX = new String(".txt");
   private static final String MISSING_COMPONENT_DATA = new String("нет данных");
   private static final String MISSING_ITEM_DATA = new String("нет данных");

   public void exportChest(Minecraft minecraft, ChestMenu menu, Component title) {
      if (this.isEnabled() && FabricLoader.getInstance().isDevelopmentEnvironment() && minecraft.level != null && minecraft.player != null) {
         try {
            RegistryOps<Tag> ops = minecraft.level.registryAccess().createSerializationContext(NbtOps.INSTANCE);
            StringBuilder report = new StringBuilder(CHEST_TITLE_PREFIX).append(title.getString()).append('\n');
            int slotCount = menu.getRowCount() * 9;

            for (int slotIndex = 0; slotIndex < slotCount && slotIndex < menu.slots.size(); slotIndex++) {
               ItemStack stack = ((Slot)menu.slots.get(slotIndex)).getItem();
               if (!stack.isEmpty()) {
                  report.append(SLOT_PREFIX)
                     .append(slotIndex + 1)
                     .append('\n')
                     .append(ITEM_ID_PREFIX)
                     .append(BuiltInRegistries.ITEM.getKey(stack.getItem()))
                     .append('\n')
                     .append(ITEM_NAME_PREFIX)
                     .append(stack.getHoverName().getString())
                     .append('\n')
                     .append(ITEM_COUNT_PREFIX)
                     .append(stack.getCount())
                     .append('\n');
                  DataResult<Tag> itemData = ItemStack.CODEC.encodeStart(ops, stack);
                  report.append(ITEM_DATA_PREFIX)
                     .append(
                        itemData.result()
                           .map(var0 -> new SnbtPrinterTagVisitor().visit(var0))
                           .orElseGet(() -> "Ошибка: " + itemData.error().map(var0x -> var0x.message()).orElse(MISSING_ITEM_DATA))
                     )
                     .append('\n');
                  DataResult<Tag> componentData = DataComponentMap.CODEC.encodeStart(ops, stack.getComponents());
                  report.append(ALL_COMPONENTS_PREFIX)
                     .append(
                        componentData.result()
                           .map(var0 -> new SnbtPrinterTagVisitor().visit(var0))
                           .orElseGet(() -> "Ошибка: " + componentData.error().map(var0x -> var0x.message()).orElse(MISSING_COMPONENT_DATA))
                     )
                     .append('\n');

                  for (TypedDataComponent component : stack.getComponents()) {
                     report.append(COMPONENT_INDENT).append(component.type()).append(COMPONENT_SEPARATOR).append(component.value()).append('\n');
                  }
               }
            }

            Path directory = FileSystemView.getFileSystemView().getHomeDirectory().toPath();
            Path exportFile = Files.createTempFile(directory, EXPORT_FILE_PREFIX, EXPORT_FILE_SUFFIX);
            Files.writeString(exportFile, report, StandardCharsets.UTF_8);
            ChatMessages.show("Сундук сохранён: " + exportFile);
         } catch (RuntimeException | IOException var13) {
            ChatMessages.show("Не удалось сохранить сундук: " + var13.getMessage());
         }
      }
   }

   public NBTTooltipsModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.lineLengthSetting = new SliderSetting(LINE_LENGTH_LABEL, 50.0F, 20.0F, 100.0F).withStep(1.0F);
      this.addSettings(new Setting[]{this.lineLengthSetting});
   }

   public List<Component> appendComponentTooltip(Minecraft minecraft, ItemStack stack, List<Component> tooltip) {
      if (this.isEnabled() && minecraft.level != null && minecraft.options.advancedItemTooltips && !stack.isEmpty() && !stack.getComponentsPatch().isEmpty()) {
         long window = minecraft.getWindow().handle();
         if (GLFW.glfwGetKey(window, 340) != 1 && GLFW.glfwGetKey(window, 344) != 1) {
            return tooltip;
         } else {
            DataResult encoded = DataComponentPatch.CODEC
               .encodeStart(minecraft.level.registryAccess().createSerializationContext(NbtOps.INSTANCE), stack.getComponentsPatch());
            Tag tag = (Tag)encoded.result().orElse(null);
            ArrayList result = new ArrayList<>(tooltip);
            if (tag == null) {
               result.add(Component.literal(READ_ERROR_MESSAGE).withStyle(ChatFormatting.RED));
               return result;
            } else {
               MutableComponent countLine = Component.translatable(COMPONENT_COUNT_TRANSLATION, new Object[]{stack.getComponents().size()})
                  .withStyle(ChatFormatting.DARK_GRAY);
               int insertIndex = result.indexOf(countLine);
               if (insertIndex < 0) {
                  insertIndex = result.size();
               } else {
                  result.remove(insertIndex);
               }

               result.add(insertIndex++, Component.literal(COMPONENTS_HEADER).withStyle(ChatFormatting.DARK_GRAY));
               String snbt = new SnbtPrinterTagVisitor().visit(tag);
               int maxWidth = Math.max(40, Math.min(Math.round(this.lineLengthSetting.getValue() * 6.0F), minecraft.getWindow().getGuiScaledWidth() - 80));

               for (String line : snbt.split(LINE_BREAK_REGEX, -1)) {
                  do {
                     String fragment = minecraft.font.plainSubstrByWidth(line, maxWidth);
                     if (fragment.isEmpty() && !line.isEmpty()) {
                        fragment = line.substring(0, 1);
                     }

                     result.add(insertIndex++, Component.literal(fragment).withStyle(ChatFormatting.GRAY));
                     line = line.substring(fragment.length());
                  } while (line.isEmpty());
               }

               return result;
            }
         }
      } else {
         return tooltip;
      }
   }
}
