package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class ItemCooldownsHud extends AnimatedHudList<ItemCooldownRow> {
   private final Set<Item> ЕЭ = new HashSet<>();
   private final Map<Integer, String> Нг = new HashMap<>();
   private final EventListener<PlayerTickEvent> playerTickEventListener = var0 -> ReallyWorldSpecialItems.必().э_();
   private final EventListener<StartItemUseEvent> startItemUseEventListener = var0 -> ReallyWorldSpecialItems.必().эк();
   private final EventListener<HudRenderEvent> hudRenderEventListener = this::хы;
   private static final String ахС = new String("Cooldowns");
   private static final float ахд = 192.0F;
   private static final float ахИ = 425.0F;
   private static final float ах9 = 120.0F;
   private static final float ахк = 35.0F;
   private static final String ах3 = new String("O");
   private static final String ах衣 = new String("Cooldowns");
   private static final String ахХ = new String("Задержки");
   private static final float ах1 = 0.001F;
   private static final float ахн = 36.0F;
   private static final float ах_ = 36.0F;
   private static final float ах0 = 20.0F;
   private static final float аху = 7.0F;
   private static final float ахI = 13.0F;
   private static final float ахы = 13.0F;
   private static final float ахш = 120.0F;
   private static final float ахц = 50.0F;
   private static final String а必Е = new String("enchanted_golden_apple");
   private static final String а必З = new String("crossbow");
   private static final String а必Н = new String("golden_apple");
   private static final String а必Щ = new String("crossbow_arrow");
   private static final float а必а = 10.0F;
   private static final float а必с = 2.5F;
   private static final float а必х = 16.0F;
   private static final float а必必 = 16.0F;
   private static final float а必П = 10.0F;
   private static final float а必ф = 2.5F;
   private static final float а必л = 16.0F;
   private static final float а必Д = 16.0F;
   private static final float а必Ш = 30.0F;
   private static final float а必Р = 2.5F;
   private static final float а必з = 13.0F;
   private static final float а必р = 10.0F;
   private static final float а必Г = 2.5F;
   private static final String а必т = new String("%d:%02d");

   public void хы(HudRenderEvent var1) {
      if (!DimasikClient.getInstance().getManagers().getModules().getHud().getElementsSetting().isSelected(ахХ)) {
         this.п(0.0F);
         this.О(0.0F);
      } else {
         List var2 = this.х西();
         boolean sx = MC.gui.screen() instanceof ChatScreen || !var2.isEmpty();
         this.о.update(sx ? 1.0F : 0.0F);
         if (!sx && this.о.getValue() <= 0.001F) {
            this.method_31_41c();
            this.п(0.0F);
            this.О(0.0F);
         } else {
            this.field_37.update(this.к(var2));
            this.l.update(var2.isEmpty() ? 36.0F : 36.0F + (float)var2.size() * 20.0F + 7.0F);
            this.п(this.field_37.getValue());
            this.О(this.l.getValue());
            float sxx = this.method_435__float();
            float sxxx = this.method_41c__float();
            this.method_31(var1, var2.size());
            this.method_31(var2);
            this.method_35__void(sxx, sxxx);
         }
      }
   }

   @Override
   protected String method_31_42d() {
      return ах衣;
   }

   private String ы(float var1) {
      return this.Нг.computeIfAbsent((int)Math.ceil((double)var1), var0 -> {
         int var1x = var0 / 60;
         int var2 = var0 % 60;
         return String.format(а必т, var1x, var2);
      });
   }

   @Override
   protected float к(List<ItemCooldownRow> var1) {
      float var2 = 0.0F;
      float var3 = 0.0F;

      for (ItemCooldownRow var5 : var1) {
         var2 = Math.max(var2, SdfFonts.medium().getRenderer().getWidth(var5.method_43c__Component_di5yuz().getString(), 13.0F, 0.0F));
         var3 = Math.max(var3, SdfFonts.medium().getRenderer().getWidth(var5.м9(), 13.0F, 0.0F));
      }

      return Math.max(120.0F, var2 + var3 + 50.0F);
   }

   public ItemCooldownsHud() {
      super(ахС, 192.0F, 425.0F, 120.0F, 35.0F);
   }

   private List<ItemCooldownRow> х西() {
      ArrayList var1 = new ArrayList();
      if (MC.player == null) {
         return var1;
      } else {
         ReallyWorldSpecialItems var2 = ReallyWorldSpecialItems.必();
         float var3 = MC.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         this.ЕЭ.clear();

         for (ReallyWorldSpecialItems.CooldownEntry var5 : var2.method_439__List_1wvunsu()) {
            ItemStack var6 = var5.icon().getDefaultInstance();
            var6.set(DataComponents.CUSTOM_NAME, var5.name());
            if (this.ЕЭ.add(var6.getItem())) {
               var1.add(new ItemCooldownRow("rw:" + var5.item().name(), var6, this.ы(var5.remaining())));
            }
         }

         for (int var8 = 0; var8 < MC.player.getInventory().getContainerSize(); var8++) {
            ItemStack var9 = MC.player.getInventory().getItem(var8);
            if (!var9.isEmpty()) {
               Item var10 = var9.getItem();
               if (this.ЕЭ.add(var10) && !var2.method_32(var10)) {
                  float var7 = ItemCooldownSeconds.getRemaining(var9, var3);
                  if (!(var7 <= 0.0F)) {
                     var1.add(new ItemCooldownRow(var10.getDescriptionId(), var9.copy(), this.ы(var7)));
                  }
               }
            }
         }

         return var1;
      }
   }

   protected void renderRow(ItemCooldownRow row, float x, float y, float offset, float width) {
      this.Ъ(row, x, y, offset, width);
   }

   protected void Ъ(ItemCooldownRow var1, float var2, float var3, float var4, float var5) {
      String var6 = var1.м9();

      ChatFormatting var7 = switch (var1.method_39__ItemStack_1batz4a().getRarity()) {
         case UNCOMMON -> ChatFormatting.YELLOW;
         case RARE -> ChatFormatting.AQUA;
         case EPIC -> ChatFormatting.LIGHT_PURPLE;
         default -> null;
      };
      Component var8 = (Component)(var7 == null
         ? var1.method_43c__Component_di5yuz()
         : var1.method_43c__Component_di5yuz().copy().setStyle(Style.EMPTY.withColor(var7)));
      Identifier var9 = BuiltInRegistries.ITEM.getKey(var1.method_39__ItemStack_1batz4a().getItem());
      String var10 = var9.getPath();

      String var11 = switch (var10) {
         case "enchanted_golden_apple" -> а必Н;
         case "crossbow" -> а必Щ;
         default -> var10;
      };
      Identifier var14 = Identifier.fromNamespaceAndPath(var9.getNamespace(), "textures/item/" + var11 + ".png");
      if (var1.method_39__ItemStack_1batz4a().is(Items.PLAYER_HEAD)) {
         GuiDrawing.drawItem(var2 + 10.0F, var3 + 2.5F + var4, 16.0F, 16.0F, var1.method_39__ItemStack_1batz4a(), false);
      } else {
         GuiDrawing.drawTexture(
            var2 + 10.0F, var3 + 2.5F + var4, 16.0F, 16.0F, new Vector4f(0.0F), new Vector4f(0.0F, 0.0F, 1.0F, 1.0F), new Vector4i(-1), var14
         );
      }

      GuiDrawing.drawText(SdfFonts.medium(), var8, var2 + 30.0F, var3 + 2.5F + var4, 13, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT));
      float var15 = SdfFonts.medium().getRenderer().getWidth(var6, 13.0F, 0.0F);
      GuiDrawing.drawText(SdfFonts.medium(), var6, var2 + var5 - 10.0F - var15, var3 + 2.5F + var4, 13, ThemeEditor.Я(ThemeColorRole.WINDOW_SUR_TEXT));
   }

   @Override
   protected String method_31_423() {
      return ах3;
   }
}
