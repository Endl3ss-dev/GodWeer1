package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class SpearMaskirovkaModule extends Module {
   private static SpearMaskirovkaModule field_41d__SpearMaskirovkaModule_1br4v9f;
   private static final String MODULE_NAME = new String("SpearMaskirovka");
   private static final String MODULE_DESCRIPTION = new String("Меняет вид и убирает звуки копья");
   private static final String авл = new String("golden_apple");
   private static final String авД = new String("minecraft");
   private static final String авШ = new String("item.spear.");
   private static final ItemStack[] field_41d__ItemStack_1batz4aArray1 = new ItemStack[100];
   private static final Map<ItemStack, SpearMaskirovkaModule.MaskedStack> ЕЦ = new WeakHashMap<>();

   public static ItemStack ч(ItemStack var0) {
      if (!ж(var0)) {
         return var0;
      } else {
         DataComponentPatch var1 = var0.getComponentsPatch();
         SpearMaskirovkaModule.MaskedStack sx = ЕЦ.get(var0);
         if (sx != null && sx.count == var0.getCount() && sx.patch.equals(var1)) {
            return sx.stack;
         } else {
            ItemStack sxx = var0.copy();
            sxx.set(DataComponents.ITEM_MODEL, Identifier.withDefaultNamespace(авл));
            sxx.set(DataComponents.ITEM_NAME, Items.GOLDEN_APPLE.getName(new ItemStack(Items.GOLDEN_APPLE)));
            sxx.remove(DataComponents.CUSTOM_NAME);
            ЕЦ.put(var0, new SpearMaskirovkaModule.MaskedStack(var0.getCount(), var1, sxx));
            return sxx;
         }
      }
   }

   public static boolean ж(ItemStack var0) {
      return сЫ() && var0 != null && !var0.isEmpty() && var0.is(ItemTags.SPEARS);
   }

   @Override
   public void onDisable() {
      ЕЦ.clear();
      super.onDisable();
   }

   public SpearMaskirovkaModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      field_41d__SpearMaskirovkaModule_1br4v9f = this;
   }

   public static boolean сЫ() {
      return field_41d__SpearMaskirovkaModule_1br4v9f != null && field_41d__SpearMaskirovkaModule_1br4v9f.isEnabled();
   }

   public static boolean ю(Identifier var0) {
      return сЫ() && var0 != null && var0.getNamespace().equals(авД) && var0.getPath().startsWith(авШ);
   }

   public static ItemStack Ы(ItemStack var0) {
      if (!ж(var0)) {
         return var0;
      } else {
         int var1 = Math.clamp((long)var0.getCount(), 1, 99);
         if (field_41d__ItemStack_1batz4aArray1[var1] == null) {
            field_41d__ItemStack_1batz4aArray1[var1] = new ItemStack(Items.GOLDEN_APPLE, var1);
         }

         return field_41d__ItemStack_1batz4aArray1[var1];
      }
   }

   private static record MaskedStack(int count, DataComponentPatch patch, ItemStack stack) {
   }
}
