package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundContainerClosePacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.BarrelBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Matrix4f;
import org.joml.Vector2f;

public final class ItemFinderModule extends Module {
   private static final int Дс = 36;
   private static final double аз = 0.0;
   private final Map<BlockPos, Map<Identifier, Integer>> Зl = new LinkedHashMap<>();
   private final Map<BlockPos, AABB> Зо = new HashMap<>();
   private final Map<Integer, ItemFinderModule.ContainerContents> ЗЪ = new HashMap<>();
   private Identifier д;
   private BatchedItemAtlas.Handle handle = new BatchedItemAtlas.Handle();
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener = this::Ч;
   private final EventListener<WorldRenderEvent> worldRenderEventListener = this::西;
   private final EventListener<HudRenderEvent> hudRenderEventListener = this::Ы;
   private static final String MODULE_NAME = new String("ItemFinder");
   private static final String MODULE_DESCRIPTION = new String("Запоминает предметы после закрытия сундука и подсвечивает их в мире");
   private static final int ЗНв = 16777215;
   private static final float ЗНж = 0.5F;
   private static final float ЗНщ = 0.5F;
   private static final double ЗН7 = 300.0;
   private static final float ЗНl = 144.0F;
   private static final float ЗНо = 111.0F;
   private static final int ЗНЪ = 637534208;
   private static final int ЗНй = 1610612736;
   private static final double ЗНЯ = 0.01;
   private static final double ЗНЦ = 0.01;
   private static final double ЗН4 = 14.0;
   private static final double ЗНя = 0.6;
   private static final double ЗН5 = 1.15;
   private static final float ЗНэ = 12.0F;
   private static final float ЗН2 = 18.0F;
   private static final float ЗН6 = 10.0F;
   private static final float ЗН8 = 14.0F;
   private static final float ЗНю = 28.0F;
   private static final float ЗНм = 0.5F;
   private static final float ЗНь = 0.5F;
   private static final float ЗНи = 10.0F;
   private static final float ЗНе = 6.0F;
   private static final float ЗНМ = 0.5F;
   private static final float ЗНч = 11.0F;
   private static final float ЗНп = 0.5F;

   private void у7() {
      for (ItemFinderModule.ContainerContents var2 : this.ЗЪ.values()) {
         if (var2.ЩХ) {
            this.method_30(var2);
         }
      }

      this.ЗЪ.clear();
   }

   @Override
   public void onDisable() {
      this.ЗЪ.clear();
      this.Ф(null);
      super.onDisable();
   }

   private void method_30(ItemFinderModule.ContainerContents var1) {
      Map<Identifier, Integer> var2 = new LinkedHashMap<>();

      for (ItemStack var4 : var1.Ео) {
         if (!var4.isEmpty()) {
            Identifier var5 = BuiltInRegistries.ITEM.getKey(var4.getItem());
            var2.merge(var5, var4.getCount(), Integer::sum);
         }
      }

      BlockPos var6 = var1.З.position();
      AABB var7 = new AABB(var6);
      if (var1.Ео.size() == 54 && var1.З.partner() != null) {
         BlockPos var8 = var1.З.partner();
         var7 = var7.minmax(new AABB(var8));
         this.Зl.remove(var6);
         this.Зl.remove(var8);
         this.Зо.remove(var6);
         this.Зо.remove(var8);
         if (var8.compareTo(var6) < 0) {
            var6 = var8;
         }
      }

      this.Зl.put(var6, var2);
      this.Зо.put(var6, var7);
   }

   private void ЭГ(int var1) {
      ItemFinderModule.ContainerContents var2 = this.ЗЪ.remove(var1);
      if (var2 != null && var2.ЩХ) {
         this.method_30(var2);
      }
   }

   public void Ф(Identifier var1) {
      this.д = var1;
      this.handle = new BatchedItemAtlas.Handle();
   }

   public ItemFinderModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
   }

   public Map<BlockPos, Map<Identifier, Integer>> method_439__Map_i9eozg() {
      return Collections.unmodifiableMap(this.Зl);
   }

   private void 西(WorldRenderEvent var1) {
      if (this.isEnabled()) {
         this.уЖ();
         if (this.д != null && MC.level != null && !this.Зl.isEmpty()) {
            Vec3 var2 = var1.getCameraPosition();
            ArrayList<BlockPos> var3 = new ArrayList<>();

            for (Entry<BlockPos, Map<Identifier, Integer>> var5 : this.Зl.entrySet()) {
               if (var5.getValue().getOrDefault(this.д, 0) > 0) {
                  var3.add(var5.getKey());
               }
            }

            if (!var3.isEmpty()) {
               int var15 = method_30_5fc5() & 16777215;
               float var16 = 0.5F + 0.5F * (float)Math.sin((double)System.currentTimeMillis() / 300.0);
               int var6 = (int)(144.0F + 111.0F * var16) << 24 | var15;
               int var7 = 637534208 | var15;
               int var8 = 1610612736 | var15;
               VertexConsumer var9 = var1.getBuffers().getBuffer(XrayRenderTypes.QUADS);

               for (BlockPos var11 : var3) {
                  AABB var12 = this.Зо.get(var11).inflate(0.01);
                  WorldGeometryRenderer.drawBox(
                     var1.getPoseStack(), var9, var2, var12.minX, var12.minY, var12.minZ, var12.maxX, var12.maxY, var12.maxZ, var7, true
                  );
               }

               VertexConsumer var17 = var1.getBuffers().getBuffer(XrayRenderTypes.LINES);

               for (BlockPos var19 : var3) {
                  AABB var13 = this.Зо.get(var19).inflate(0.01);
                  Vec3 var14 = var13.getCenter();
                  WorldGeometryRenderer.drawBox(
                     var1.getPoseStack(), var17, var2, var13.minX, var13.minY, var13.minZ, var13.maxX, var13.maxY, var13.maxZ, var6, false
                  );
                  WorldGeometryRenderer.drawLine(
                     var1.getPoseStack().last(), var17, 0.0F, 0.0F, 0.0F, (float)(var14.x - var2.x), (float)(var14.y - var2.y), (float)(var14.z - var2.z), var8
                  );
               }
            }
         }
      }
   }

   private void Ч(PacketReceiveEvent var1) {
      if (this.isEnabled()) {
         if (var1.getPacket() instanceof ClientboundOpenScreenPacket var2) {
            this.у7();
            ItemFinderModule.ContainerPair var10 = this.method_30__ItemFinderModule_NNk8XRl3N7SGnIDu_byutt9();
            if (var10 != null) {
               this.ЗЪ.put(var2.getContainerId(), new ItemFinderModule.ContainerContents(var10));
            }
         } else if (var1.getPacket() instanceof ClientboundContainerSetContentPacket var3) {
            ItemFinderModule.ContainerContents var12 = this.ЗЪ.get(var3.containerId());
            if (var12 == null) {
               return;
            }

            List<ItemStack> var7 = var3.items();
            int var8 = var7.size() - 36;
            if (var8 <= 0) {
               return;
            }

            var12.Ео.clear();

            for (int var9 = 0; var9 < var8; var9++) {
               var12.Ео.add(var7.get(var9).copy());
            }

            var12.ЩХ = true;
         } else if (var1.getPacket() instanceof ClientboundContainerSetSlotPacket var4) {
            ItemFinderModule.ContainerContents var14 = this.ЗЪ.get(var4.getContainerId());
            if (var14 == null || !var14.ЩХ) {
               return;
            }

            int var16 = var4.getSlot();
            if (var16 >= 0 && var16 < var14.Ео.size()) {
               var14.Ео.set(var16, var4.getItem().copy());
            }
         } else if (var1.getPacket() instanceof ClientboundContainerClosePacket var5) {
            this.ЭГ(var5.getContainerId());
         }
      }
   }

   private static int method_30_5fc5() {
      return ThemeEditor.Я(ThemeColorRole.MAIN);
   }

   public Identifier method_433__Identifier_1cexznr() {
      return this.д;
   }

   public void у1() {
      this.Зl.clear();
      this.Зо.clear();
      this.ЗЪ.clear();
      this.Ф(null);
   }

   private void Ы(HudRenderEvent var1) {
      if (this.isEnabled()) {
         this.уЖ();
         if (this.д != null && var1.getGraphics() != null && MC.level != null && MC.player != null) {
            GuiRenderContext.setMatrix(new Matrix4f());
            ItemStack var2 = ((Item)BuiltInRegistries.ITEM.getValue(this.д)).getDefaultInstance();
            int var3 = method_30_5fc5();
            GuiDrawing.beginBatch(SdfFonts.medium());

            try {
               for (Entry<BlockPos, Map<Identifier, Integer>> var5 : this.Зl.entrySet()) {
                  int var6 = var5.getValue().getOrDefault(this.д, 0);
                  if (var6 > 0) {
                     BlockPos var7 = var5.getKey();
                     Vec3 var8 = this.Зо.get(var7).getCenter();
                     Vector2f var9 = ScreenProjection.projectToScreen(var8);
                     if (var9 != null) {
                        double var10 = Math.max(1.0, Math.sqrt(MC.player.distanceToSqr(var8)));
                        float var12 = (float)Math.clamp(14.0 / var10, 0.6, 1.15);
                        String var13 = var6 + " шт.";
                        float var14 = 12.0F * var12;
                        float var15 = SdfFonts.medium().getRenderer().getWidth(var13, (float)((int)var14), 0.0F);
                        float var16 = 18.0F * var12;
                        float var17 = var16 + 10.0F * var12 + var15 + 14.0F * var12;
                        float var18 = 28.0F * var12;
                        float var19 = var9.x - var17 * 0.5F;
                        float var20 = var9.y - var18 * 0.5F;
                        GuiDrawing.drawThemedPanel(var19, var20, var17, var18, 10.0F * var12);
                        GuiDrawing.drawItem(var19 + 6.0F * var12, var20 + (var18 - var16) * 0.5F, var16, var16, var2, false, this.handle);
                        float var21 = var19 + var16 + 11.0F * var12;
                        GuiDrawing.drawText(SdfFonts.medium(), var13, var21, var20 + (var18 - var14) * 0.5F - 1.0F * var12, (int)var14, var3);
                     }
                  }
               }
            } finally {
               GuiDrawing.endBatch(SdfFonts.medium());
            }
         }
      }
   }

   private void уЖ() {
      if (MC.player != null) {
         int var1 = MC.player.containerMenu.containerId;
         Iterator<Entry<Integer, ItemFinderModule.ContainerContents>> var2 = this.ЗЪ.entrySet().iterator();

         while (var2.hasNext()) {
            Entry var3 = var2.next();
            ItemFinderModule.ContainerContents var4 = (ItemFinderModule.ContainerContents)var3.getValue();
            if (var4.ЩХ && (Integer)var3.getKey() != var1) {
               this.method_30(var4);
               var2.remove();
            }
         }
      }
   }

   private ItemFinderModule.ContainerPair method_30__ItemFinderModule_NNk8XRl3N7SGnIDu_byutt9() {
      if (MC.level != null && MC.hitResult instanceof BlockHitResult var1 && var1.getType() == Type.BLOCK) {
         BlockPos var7 = var1.getBlockPos();
         BlockState var3 = MC.level.getBlockState(var7);
         Block var4 = var3.getBlock();
         if (var4 instanceof ChestBlock && var3.getValue(ChestBlock.TYPE) != ChestType.SINGLE) {
            BlockPos var5 = ChestBlock.getConnectedBlockPos(var7, var3);
            BlockState var6 = MC.level.getBlockState(var5);
            if (var6.getBlock() == var4
               && var6.getValue(ChestBlock.TYPE) == ((ChestType)var3.getValue(ChestBlock.TYPE)).getOpposite()
               && var6.getValue(ChestBlock.FACING) == var3.getValue(ChestBlock.FACING)) {
               return new ItemFinderModule.ContainerPair(var7.immutable(), var5.immutable());
            }
         }

         return !(var4 instanceof ChestBlock) && !(var4 instanceof BarrelBlock) && !(var4 instanceof ShulkerBoxBlock)
            ? null
            : new ItemFinderModule.ContainerPair(var7.immutable(), null);
      } else {
         return null;
      }
   }

   private static final class ContainerContents {
      final ItemFinderModule.ContainerPair З;
      final List<ItemStack> Ео = new ArrayList<>();
      boolean ЩХ;

      ContainerContents(ItemFinderModule.ContainerPair var1) {
         this.З = var1;
      }
   }

   private static record ContainerPair(BlockPos position, BlockPos partner) {
   }
}
