package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class ArmorTotemHud extends HudElement {
   private static final String ARMOR_ID = new String("Armor");
   private final boolean armorMode;
   private final BatchedItemAtlas.Handle[] itemHandles;
   private ItemStack totemStack;
   private final EventListener<HudRenderEvent> hudRenderListener = this::onHudRender;
   private static final String TOTEM_ID = new String("TotemCount");
   private static final float INITIAL_X = -1.0F;
   private static final float INITIAL_Y = -1.0F;
   private static final String ARMOR_ELEMENT_LABEL = new String("Броня");
   private static final String TOTEM_ELEMENT_LABEL = new String("Кол-во тотемов");
   private static final float HUD_HEIGHT = 18.0F;
   private static final float COUNT_FONT_SIZE = 9.0F;
   private static final float COUNT_ANCHOR_X = 17.0F;
   private static final float COUNT_ANCHOR_Y = 17.0F;
   private static final EquipmentSlot[] ARMOR_SLOTS = new EquipmentSlot[]{EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD};

   public ArmorTotemHud(boolean armorMode) {
      super(armorMode ? ARMOR_ID : TOTEM_ID, -1.0F, -1.0F, 0.0F, 0.0F);
      this.armorMode = armorMode;
      this.itemHandles = new BatchedItemAtlas.Handle[armorMode ? 4 : 1];

      for (int index = 0; index < this.itemHandles.length; index++) {
         this.itemHandles[index] = new BatchedItemAtlas.Handle();
      }
   }

   private void onHudRender(HudRenderEvent event) {
      boolean chatOpen = MC.gui.screen() instanceof ChatScreen;
      MultiToggleSetting elements = DimasikClient.getInstance().getManagers().getModules().getHud().getElementsSetting();
      if (MC.player != null
         && MC.level != null
         && elements.isSelected(this.armorMode ? ARMOR_ELEMENT_LABEL : TOTEM_ELEMENT_LABEL)
         && (this.armorMode || chatOpen || !MC.player.isCreative() && InventoryActions.countItems(Items.TOTEM_OF_UNDYING) != 0)) {
         float guiScale = (float)MC.getWindow().getGuiScale();
         this.п((float)(this.armorMode ? 73 : 18) * guiScale);
         this.О(18.0F * guiScale);
         if (this.Шт < 0.0F || this.ША < 0.0F) {
            this.Шт = ((float)MC.getWindow().getGuiScaledWidth() / 2.0F + (float)(this.armorMode ? 17 : -8)) * guiScale;
            this.ША = (float)(MC.getWindow().getGuiScaledHeight() - (this.armorMode ? 56 : 58)) * guiScale;
         }

         this.зШ();
         GuiDrawing.beginBatch(SdfFonts.medium());

         try {
            if (this.armorMode) {
               for (int index = 0; index < ARMOR_SLOTS.length; index++) {
                  ItemStack stack = MC.player.getItemBySlot(ARMOR_SLOTS[index]);
                  if (!stack.isEmpty()) {
                     GuiDrawing.drawInventoryItem(
                        stack, this.method_435__float() + (float)(index * 19) * guiScale, this.method_41c__float(), guiScale, true, this.itemHandles[index]
                     );
                  }
               }
            } else {
               if (this.totemStack == null) {
                  this.totemStack = Items.TOTEM_OF_UNDYING.getDefaultInstance();
               }

               GuiDrawing.drawInventoryItem(this.totemStack, this.method_435__float(), this.method_41c__float(), guiScale, false, this.itemHandles[0]);
               String countText = Integer.toString(InventoryActions.countItems(Items.TOTEM_OF_UNDYING));
               int fontSize = Math.max(7, Math.round(9.0F * guiScale));
               float textWidth = GuiRenderContext.getTextWidth(SdfFonts.medium(), countText, fontSize);
               GuiDrawing.drawText(
                  SdfFonts.medium(),
                  countText,
                  this.method_435__float() + 17.0F * guiScale - textWidth,
                  this.method_41c__float() + 17.0F * guiScale - (float)fontSize,
                  fontSize,
                  -1
               );
            }
         } finally {
            GuiDrawing.endBatch(SdfFonts.medium());
            this.зЯ();
         }
      } else {
         this.п(0.0F);
         this.О(0.0F);
         this.getSettingsPopup().close();
      }
   }
}
