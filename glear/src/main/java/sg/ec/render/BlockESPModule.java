package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.VertexConsumer;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Predicate;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.FrustumIntersection;
import org.joml.Matrix4f;

public final class BlockESPModule extends Module {
   private static final int АЩ = 65536;
   private static final int Аа = 0;
   private static final int Ас = 0;
   private static final int Ах = 0;
   private static final double х必 = 0.0;
   private final Map<Block, BlockESPModule.BlockRule> Н诶 = new IdentityHashMap<>();
   private final Map<EntityType<?>, Integer> НБ = new IdentityHashMap<>();
   private final Predicate<BlockState> field_41d__Predicate_z8g21s = var1 -> this.Н诶.containsKey(var1.getBlock());
   private final Long2ObjectOpenHashMap<BlockESPModule.ChunkScanState> field_41d__Long2ObjectOpenHashMap_19npvy4 = new Long2ObjectOpenHashMap();
   private final ArrayDeque<BlockESPModule.ChunkScanState> Ж = new ArrayDeque<>();
   private final List<BlockESPModule.ChunkScanState> Нl = new ArrayList<>();
   private final ConcurrentLinkedQueue<Long> З = new ConcurrentLinkedQueue<>();
   private final ConcurrentLinkedQueue<Long> field_41d__ConcurrentLinkedQueue_2jcw09 = new ConcurrentLinkedQueue<>();
   private final FrustumIntersection Щ = new FrustumIntersection();
   private final Matrix4f к = new Matrix4f();
   private final MutableBlockPos а = new MutableBlockPos();
   private final EventListener<PlayerTickEvent> playerTickEventListener = this::Ру;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener = this::йВ;
   private final EventListener<WorldRenderEvent> worldRenderEventListener = this::йl;
   private ClientLevel б;
   private int А必 = Integer.MIN_VALUE;
   private int АП = Integer.MIN_VALUE;
   private int Аф = Integer.MIN_VALUE;
   private int Ал;
   private static final String MODULE_NAME = new String("BlockESP");
   private static final String MODULE_DESCRIPTION = new String("Подсвечивает выбранные блоки и сущности");
   private static final int ЩбУ = Integer.MIN_VALUE;
   private static final int Щбб = Integer.MIN_VALUE;
   private static final int ЩбС = Integer.MIN_VALUE;
   private static final int Щбд = 16777215;
   private static final String ЩбИ = new String("!");
   private static final int Щб9 = 65536;
   private static final int Щбк = 100000;
   private static final double Щб3 = 16.0;
   private static final double Щб衣 = 16.0;
   private static final double ЩбХ = 0.002;
   private static final double Щб1 = 0.002;
   private static final double Щбн = 0.002;
   private static final double Щб_ = 0.004;
   private static final double Щб0 = 0.004;
   private static final double Щбу = 0.004;
   private static final int ЩбI = -16777216;
   private static final int Щбы = 100000;
   private static final double Щбш = 0.5;
   private static final double Щбц = 0.5;
   private static final double ЩСЕ = 0.5;
   private static final double ЩСЗ = 0.002;
   private static final int ЩСН = -16777216;
   private static final String ЩСЩ = new String("Добавьте блок/сущность через .blockesp add <block> <color> [<флаг> <значение>]; !значение — исключить");
   private static final int ЩСа = Integer.MIN_VALUE;
   private static final int ЩСс = Integer.MIN_VALUE;
   private static final int ЩСх = Integer.MIN_VALUE;
   private static final long ЩС必 = 4294967295L;

   public boolean м(Entity var1) {
      return this.isEnabled() && this.НБ.containsKey(var1.getType());
   }

   private boolean Т(double var1, double var3, double var5, double var7, double var9, double var11) {
      return this.Щ.testAab((float)var1, (float)var3, (float)var5, (float)var7, (float)var9, (float)var11);
   }

   private void п(int var1, int var2) {
      int var3 = Math.max(MC.options.getEffectiveRenderDistance(), (Integer)MC.options.renderDistance().get()) + 3;
      this.field_41d__Long2ObjectOpenHashMap_19npvy4.values().removeIf(var3xx -> {
         boolean var4x = Math.abs(var3xx.ГФ - var1) > var3 || Math.abs(var3xx.ГЮ - var2) > var3 || !MC.level.hasChunk(var3xx.ГФ, var3xx.ГЮ);
         if (var4x) {
            var3xx.фO = true;
         }

         return var4x;
      });
      this.Ж.removeIf(var0 -> var0.фO);
      ArrayList<BlockESPModule.ChunkScanState> var4 = new ArrayList<>();

      for (int var5 = var1 - var3; var5 <= var1 + var3; var5++) {
         for (int var6 = var2 - var3; var6 <= var2 + var3; var6++) {
            long var7 = Т(var5, var6);
            if (!this.field_41d__Long2ObjectOpenHashMap_19npvy4.containsKey(var7) && MC.level.hasChunk(var5, var6)) {
               LevelChunk var9 = this.Р(var5, var6);
               if (var9 != null) {
                  BlockESPModule.ChunkScanState var10 = new BlockESPModule.ChunkScanState(var5, var6, var9);
                  this.field_41d__Long2ObjectOpenHashMap_19npvy4.put(var7, var10);
                  var4.add(var10);
               }
            }
         }
      }

      Comparator<BlockESPModule.ChunkScanState> var11 = Comparator.comparingInt(var2xx -> var2xx.method_38(var1, var2));
      var4.sort(var11);

      for (BlockESPModule.ChunkScanState var13 : var4) {
         this.method_420__void(var13);
      }

      this.Нl.clear();
      this.Нl.addAll(this.field_41d__Long2ObjectOpenHashMap_19npvy4.values());
      this.Нl.sort(var11);
   }

   public BlockESPModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
   }

   private List<BlockESPModule.PropertyFilter> Р(Block var1, Map<String, String> var2) {
      ArrayList var3 = new ArrayList();

      for (Entry var5 : var2.entrySet()) {
         Property var6 = var1.getStateDefinition().getProperty((String)var5.getKey());
         if (var6 == null) {
            return null;
         }

         String var7 = (String)var5.getValue();
         boolean var8 = var7.startsWith(ЩбИ);
         if (var8) {
            var7 = var7.substring(1);
         }

         Object var9 = Р(var6, var7);
         if (var9 == null) {
            return null;
         }

         var3.add(new BlockESPModule.PropertyFilter(var6, var9, var8));
      }

      return var3;
   }

   public void Р(WorldRenderEvent var1, VertexConsumer var2, Vec3 var3, int var4) {
      if (this.isEnabled() && MC.level == this.б) {
         Vec3 var5 = var1.getCameraPosition();
         int var6 = 0;

         for (BlockESPModule.ChunkScanState var8 : this.Нl) {
            if (!var8.фO) {
               LongIterator var9 = var8.Н.keySet().iterator();

               while (var9.hasNext()) {
                  long var10 = (Long)var9.next();
                  if (var6++ >= 100000) {
                     return;
                  }

                  WorldGeometryRenderer.drawLine(
                     var1.getPoseStack().last(),
                     var2,
                     (float)var3.x,
                     (float)var3.y,
                     (float)var3.z,
                     (float)((double)BlockPos.getX(var10) + 0.5 - var5.x),
                     (float)((double)BlockPos.getY(var10) + 0.5 - var5.y),
                     (float)((double)BlockPos.getZ(var10) + 0.5 - var5.z),
                     var4
                  );
               }
            }
         }
      }
   }

   private LevelChunk Р(int var1, int var2) {
      return MC.level.getChunk(var1, var2, ChunkStatus.FULL, false) instanceof LevelChunk var3 ? var3 : null;
   }

   @Override
   public void onEnable() {
      this.з1();
      ChatMessages.show(ЩСЩ);
      super.onEnable();
   }

   private void l(List<EspTargetRegistry.TargetRule> var1) {
      this.Н诶.clear();
      this.НБ.clear();

      for (EspTargetRegistry.TargetRule var3 : var1) {
         Identifier var4 = Identifier.tryParse(var3.target());
         if (var4 != null) {
            int var5 = var3.color() & 16777215;
            Block var6 = (Block)BuiltInRegistries.BLOCK.getOptional(var4).orElse(null);
            if (var6 != null) {
               if (var3.hasProperties()) {
                  List<BlockESPModule.PropertyFilter> var7 = this.Р(var6, var3.properties());
                  if (var7 != null && !var7.isEmpty()) {
                     this.Р(var6).Нэ.add(new BlockESPModule.FilterGroup(var5, var7));
                  }
               } else {
                  this.Р(var6).Щ = var5;
               }
            }

            EntityType var8 = (EntityType)BuiltInRegistries.ENTITY_TYPE.getOptional(var4).orElse(null);
            if (var8 != null) {
               this.НБ.put(var8, var5);
            }
         }
      }
   }

   private void з7() {
      int var1 = 65536;

      while (var1 > 0 && !this.Ж.isEmpty()) {
         BlockESPModule.ChunkScanState var2 = this.Ж.peekFirst();
         if (var2.фO) {
            this.Ж.pollFirst();
            var2.фЛ = false;
         } else {
            LevelChunkSection[] var3 = var2.З.getSections();
            if (var2.Гъ >= var3.length) {
               this.Ж.pollFirst();
               var2.фЛ = false;
            } else {
               LevelChunkSection var4 = var3[var2.Гъ];
               if (var4 != null && !var4.hasOnlyAir() && var4.maybeHas(this.field_41d__Predicate_z8g21s)) {
                  int var5 = var2.ГФ << 4;
                  int var6 = MC.level.getSectionYFromSectionIndex(var2.Гъ) << 4;
                  int var7 = var2.ГЮ << 4;

                  while (var1 > 0 && var2.ГЛ < 4096) {
                     int var8 = var2.ГЛ++;
                     var1--;
                     int var9 = var8 & 15;
                     int var10 = var8 >> 4 & 15;
                     int var11 = var8 >> 8;
                     Integer var12 = this.Р(var4.getBlockState(var9, var11, var10));
                     if (var12 != null) {
                        int var13 = var6 + var11;
                        var2.method_31(BlockPos.asLong(var5 + var9, var13, var7 + var10), var13, var12);
                     }
                  }

                  if (var2.ГЛ >= 4096) {
                     var2.Гъ++;
                     var2.ГЛ = 0;
                  }
               } else {
                  var2.Гъ++;
                  var2.ГЛ = 0;
                  var1 -= 32;
               }
            }
         }
      }
   }

   private void зл() {
      ObjectIterator var1 = this.field_41d__Long2ObjectOpenHashMap_19npvy4.values().iterator();

      while (var1.hasNext()) {
         BlockESPModule.ChunkScanState var2 = (BlockESPModule.ChunkScanState)var1.next();
         var2.фO = true;
      }

      this.field_41d__Long2ObjectOpenHashMap_19npvy4.clear();
      this.Ж.clear();
      this.Нl.clear();
      this.З.clear();
      this.field_41d__ConcurrentLinkedQueue_2jcw09.clear();
      this.АП = Integer.MIN_VALUE;
      this.Аф = Integer.MIN_VALUE;
      this.Ал = 0;
   }

   private BlockESPModule.BlockRule Р(Block var1) {
      return this.Н诶.computeIfAbsent(var1, var0 -> new BlockESPModule.BlockRule());
   }

   private static long Т(int var0, int var1) {
      return (long)var0 << 32 | (long)var1 & 4294967295L;
   }

   private void зЙ() {
      Long var1;
      while ((var1 = this.field_41d__ConcurrentLinkedQueue_2jcw09.poll()) != null) {
         BlockESPModule.ChunkScanState var2 = (BlockESPModule.ChunkScanState)this.field_41d__Long2ObjectOpenHashMap_19npvy4.get(var1);
         if (var2 != null) {
            LevelChunk var3 = this.Р(var2.ГФ, var2.ГЮ);
            if (var3 != null) {
               var2.З = var3;
               var2.НЦ();
               this.method_420__void(var2);
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.з1();
      super.onDisable();
   }

   private void йl(WorldRenderEvent var1) {
      if (MC.player != null && MC.level != null && (!this.Нl.isEmpty() || !this.НБ.isEmpty())) {
         VertexConsumer var2 = var1.getBuffers().getBuffer(XrayRenderTypes.LINES);
         Vec3 var3 = var1.getCameraPosition();
         this.Щ.set(this.к.set(var1.getProjectionMatrix()).mul(var1.getViewRotationMatrix()));
         this.Р(var1, var2, var3);
         this.д(var1, var2, var3);
      }
   }

   private void зЩ() {
      int var2 = 0;

      Long var1;
      while (var2++ < 8192 && (var1 = this.З.poll()) != null) {
         long var3 = var1;
         int var5 = BlockPos.getX(var3);
         int var6 = BlockPos.getY(var3);
         int var7 = BlockPos.getZ(var3);
         BlockESPModule.ChunkScanState var8 = (BlockESPModule.ChunkScanState)this.field_41d__Long2ObjectOpenHashMap_19npvy4.get(Т(var5 >> 4, var7 >> 4));
         if (var8 != null) {
            Integer var9 = this.Р(MC.level.getBlockState(this.а.set(var5, var6, var7)));
            if (var9 == null) {
               var8.Н.remove(var3);
            } else {
               var8.method_31(var3, var6, var9);
            }
         }
      }
   }

   private void Р(WorldRenderEvent var1, VertexConsumer var2, Vec3 var3) {
      int var4 = 100000;
      int var5 = 0;

      for (BlockESPModule.ChunkScanState var7 : this.Нl) {
         if (var5 >= var4) {
            return;
         }

         if (!var7.фO && !var7.Н.isEmpty()) {
            double var8 = (double)(var7.ГФ << 4) - var3.x;
            double var10 = (double)(var7.ГЮ << 4) - var3.z;
            if (this.Т(var8, (double)var7.ГO - var3.y, var10, var8 + 16.0, (double)var7.ГТ + 1.0 - var3.y, var10 + 16.0)) {
               ObjectIterator var12 = var7.Н.long2IntEntrySet().iterator();

               while (var12.hasNext()) {
                  it.unimi.dsi.fastutil.longs.Long2IntMap.Entry var13 = (it.unimi.dsi.fastutil.longs.Long2IntMap.Entry)var12.next();
                  if (var5 >= var4) {
                     return;
                  }

                  long var14 = var13.getLongKey();
                  double var16 = (double)BlockPos.getX(var14) - 0.002;
                  double var18 = (double)BlockPos.getY(var14) - 0.002;
                  double var20 = (double)BlockPos.getZ(var14) - 0.002;
                  double var22 = var16 + 1.0 + 0.004;
                  double var24 = var18 + 1.0 + 0.004;
                  double var26 = var20 + 1.0 + 0.004;
                  if (this.Т(var16 - var3.x, var18 - var3.y, var20 - var3.z, var22 - var3.x, var24 - var3.y, var26 - var3.z)) {
                     WorldGeometryRenderer.drawBox(
                        var1.getPoseStack(), var2, var3, var16, var18, var20, var22, var24, var26, 0xFF000000 | var13.getIntValue(), false
                     );
                     var5++;
                  }
               }
            }
         }
      }
   }

   private void йВ(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundBlockUpdatePacket var2) {
         this.З.add(var2.getPos().asLong());
      } else if (var1.getPacket() instanceof ClientboundSectionBlocksUpdatePacket var3) {
         var3.runUpdates((var1x, var2x) -> this.З.add(var1x.asLong()));
      } else if (var1.getPacket() instanceof ClientboundLevelChunkWithLightPacket var4) {
         this.field_41d__ConcurrentLinkedQueue_2jcw09.add(Т(var4.getX(), var4.getZ()));
      }
   }

   private void д(WorldRenderEvent var1, VertexConsumer var2, Vec3 var3) {
      if (!this.НБ.isEmpty()) {
         float var4 = var1.getPartialTick();

         for (Entity var6 : MC.level.entitiesForRendering()) {
            if (var6 != MC.player && !var6.isRemoved()) {
               Integer var7 = this.НБ.get(var6.getType());
               if (var7 != null) {
                  AABB var8 = var6.getBoundingBox()
                     .move(
                        Mth.lerp((double)var4, var6.xo, var6.getX()) - var6.getX(),
                        Mth.lerp((double)var4, var6.yo, var6.getY()) - var6.getY(),
                        Mth.lerp((double)var4, var6.zo, var6.getZ()) - var6.getZ()
                     )
                     .inflate(0.002);
                  if (this.Т(var8.minX - var3.x, var8.minY - var3.y, var8.minZ - var3.z, var8.maxX - var3.x, var8.maxY - var3.y, var8.maxZ - var3.z)) {
                     WorldGeometryRenderer.drawBox(
                        var1.getPoseStack(), var2, var3, var8.minX, var8.minY, var8.minZ, var8.maxX, var8.maxY, var8.maxZ, 0xFF000000 | var7, false
                     );
                  }
               }
            }
         }
      }
   }

   private EspTargetRegistry method_422__P94KIcua7PAy95tz_azttjj() {
      return DimasikClient.getInstance().getManagers().getEspTargets();
   }

   private void з1() {
      this.зл();
      this.Н诶.clear();
      this.НБ.clear();
      this.А必 = Integer.MIN_VALUE;
      this.б = null;
   }

   private void Ру(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null) {
         if (MC.level != this.б) {
            this.зл();
            this.б = MC.level;
         }

         EspTargetRegistry var2 = this.method_422__P94KIcua7PAy95tz_azttjj();
         if (var2.getRevision() != this.А必) {
            this.А必 = var2.getRevision();
            this.l(var2.copyRules());
            this.зл();
         }

         if (this.Н诶.isEmpty()) {
            this.З.clear();
            this.field_41d__ConcurrentLinkedQueue_2jcw09.clear();
         } else {
            int var3 = MC.player.getBlockX() >> 4;
            int var4 = MC.player.getBlockZ() >> 4;
            boolean var5 = var3 != this.АП || var4 != this.Аф;
            if (var5 || --this.Ал <= 0) {
               this.АП = var3;
               this.Аф = var4;
               this.Ал = 10;
               this.п(var3, var4);
            }

            this.зЙ();
            this.зЩ();
            this.з7();
         }
      } else {
         this.з1();
      }
   }

   private static <T extends Comparable<T>> Object Р(Property<T> var0, String var1) {
      return var0.getValue(var1).orElse(null);
   }

   private Integer Р(BlockState var1) {
      BlockESPModule.BlockRule var2 = this.Н诶.get(var1.getBlock());
      if (var2 == null) {
         return null;
      } else {
         List<BlockESPModule.FilterGroup> var3 = var2.Нэ;

         for (int var4 = var3.size() - 1; var4 >= 0; var4--) {
            BlockESPModule.FilterGroup var5 = var3.get(var4);
            if (var5.matches(var1)) {
               return var5.color();
            }
         }

         return var2.Щ;
      }
   }

   private void method_420__void(BlockESPModule.ChunkScanState var1) {
      if (!var1.фЛ) {
         var1.фЛ = true;
         this.Ж.addLast(var1);
      }
   }

   private static final class BlockRule {
      private Integer Щ;
      private final List<BlockESPModule.FilterGroup> Нэ = new ArrayList<>();
   }

   private static final class ChunkScanState {
      private final int ГФ;
      private final int ГЮ;
      private final Long2IntOpenHashMap Н = new Long2IntOpenHashMap();
      private LevelChunk З;
      private int Гъ;
      private int ГЛ;
      private int ГO = Integer.MAX_VALUE;
      private int ГТ = Integer.MIN_VALUE;
      private boolean фЛ;
      private boolean фO;
      private static final int Щшй = Integer.MAX_VALUE;
      private static final int ЩшЯ = Integer.MIN_VALUE;
      private static final int ЩшЦ = Integer.MAX_VALUE;
      private static final int Щш4 = Integer.MIN_VALUE;

      private int method_38(int var1, int var2) {
         int var3 = this.ГФ - var1;
         int sx = this.ГЮ - var2;
         return var3 * var3 + sx * sx;
      }

      private ChunkScanState(int var1, int var2, LevelChunk var3) {
         this.ГФ = var1;
         this.ГЮ = var2;
         this.З = var3;
      }

      private void method_31(long var1, int var3, int var4) {
         this.Н.put(var1, var4);
         if (var3 < this.ГO) {
            this.ГO = var3;
         }

         if (var3 > this.ГТ) {
            this.ГТ = var3;
         }
      }

      private void НЦ() {
         this.Н.clear();
         this.Гъ = 0;
         this.ГЛ = 0;
         this.ГO = Integer.MAX_VALUE;
         this.ГТ = Integer.MIN_VALUE;
      }
   }

   private static record FilterGroup(int color, List<BlockESPModule.PropertyFilter> filters) {
      private boolean matches(BlockState var1) {
         for (BlockESPModule.PropertyFilter var3 : this.filters) {
            if (!var3.matches(var1)) {
               return false;
            }
         }

         return true;
      }
   }

   private static record PropertyFilter(Property<?> property, Object value, boolean negated) {
      private boolean matches(BlockState var1) {
         if (!var1.hasProperty(this.property)) {
            return this.negated;
         } else {
            boolean var2 = this.value.equals(var1.getValue(this.property));
            return this.negated != var2;
         }
      }
   }
}
