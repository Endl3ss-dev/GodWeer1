/*
 * This file is part of LiquidBounce (https://github.com/CCBlueX/LiquidBounce)
 *
 * Copyright (c) 2015 - 2026 CCBlueX
 *
 * LiquidBounce is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * LiquidBounce is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with LiquidBounce. If not, see <https://www.gnu.org/licenses/>.
 */
// Ported from LiquidBounce PlacementRenderer.kt (207) + PlacementRenderHandler.kt (297)
// + BlockCuller.kt (150), Kotlin -> Java 1:1 in one file (plan item J1).
// - Drawing is glear-native (old ScaffoldEffects pattern from git HEAD: WorldGeometryRenderer
//   + XrayRenderTypes buffers, camera-relative coordinates); LB's per-vertex cull masks are
//   applied per face/edge — BlockCuller bits are uniform within a face (4 bits) and an edge
//   (2 bits), so face/edge level emission is exactly equivalent [!].
// - LB `WorldChangeEvent` handler -> `MC.level` reference comparison inside the tick
//   listener (plan section 3) [!].
// - Listener lifecycle (I2 contract): registerListeners() is called once on module enable
//   and unregisterListeners() is never called — LB
//   `running = module.running && enabled || !outAnimationsFinished` is reproduced by the
//   isRunning() guards, so out-animations keep playing after the module is disabled
//   (I2 calls clearSilently() on disable, plan item I2) [!].
// - LB `keep = false` ctor argument for scaffold (auto out-animation after InTime).
// - LB curves enum (Easing) -> old glear ease() switch (same 7 tags and formulas).
// - `doNotIncludeAlways()` config quirk of LB has no glear counterpart — skipped [!].
// - LB color("...") -> glear ColorSetting (ARGB int); defaults: GREEN.alpha(90) =
//   0x5A00FF00, outline = 0xFF00FF00 (verified against LB Color4b.GREEN).
package sg.ec.movement.scaffold;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import sg.ec.BooleanSetting;
import sg.ec.ColorSetting;
import sg.ec.DimasikClient;
import sg.ec.EventListener;
import sg.ec.ModeSetting;
import sg.ec.PlayerTickEvent;
import sg.ec.Setting;
import sg.ec.SettingOption;
import sg.ec.SliderSetting;
import sg.ec.SliderValueType;
import sg.ec.WorldGeometryRenderer;
import sg.ec.WorldRenderEvent;
import sg.ec.XrayRenderTypes;

import java.util.Iterator;

import static sg.ec.MinecraftAccess.MC;

/**
 * Renders the placed-block boxes with appear/disappear animations, size/fade easing
 * and neighbour culling (LB {@code PlacementRenderer} + {@code PlacementRenderHandler} +
 * {@code BlockCuller}).
 */
public class ScaffoldRenderer {

   public static final ScaffoldRenderer INSTANCE = new ScaffoldRenderer();

   public static final AABB EMPTY_BOX = new AABB(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
   public static final AABB FULL_BOX = new AABB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);

   public static final BooleanSetting RENDER = new BooleanSetting("Render", true);

   public static final BooleanSetting CLUMP = new BooleanSetting("Clump", true);

   private static final SliderSetting START_SIZE =
      new SliderSetting("StartSize", 1.0F, 0.0F, 2.0F).withStep(0.01F);

   private static final ModeSetting START_CURVE = curveSetting("StartCurve");

   private static final SliderSetting END_SIZE =
      new SliderSetting("EndSize", 0.8F, 0.0F, 2.0F).withStep(0.01F);

   private static final ModeSetting END_CURVE = curveSetting("EndCurve");

   private static final ModeSetting FADE_IN_CURVE = curveSetting("FadeInCurve");

   private static final ModeSetting FADE_OUT_CURVE = curveSetting("FadeOutCurve");

   private static final SliderSetting IN_TIME =
      new SliderSetting("InTime", 500.0F, 0.0F, 5000.0F)
         .withStep(1.0F)
         .withValueType(SliderValueType.INTEGER);

   private static final SliderSetting OUT_TIME =
      new SliderSetting("OutTime", 500.0F, 0.0F, 5000.0F)
         .withStep(1.0F)
         .withValueType(SliderValueType.INTEGER);

   public static final ColorSetting COLOR = new ColorSetting("Color", 0x5A00FF00);

   public static final ColorSetting OUTLINE_COLOR = new ColorSetting("OutlineColor", 0xFF00FF00);

   /**
    * LB constructor argument {@code keep = false} for the scaffold renderer: finished
    * in-animations go straight to the out-animation instead of staying forever.
    */
   private final boolean keep = false;

   private final Int2ObjectOpenHashMap<PlacementRenderHandler> placementRenderHandlers =
      new Int2ObjectOpenHashMap<>();

   // Static: read by the static isRunning() guard (INSTANCE-only renderer, matching
   // LB's single PlacementRenderer instance).
   private static boolean outAnimationsFinished = true;

   private Level lastLevel = null;

   private boolean registered = false;

   /**
    * LB {@code handler<WorldRenderEvent>} (default priority); see the lifecycle note in
    * the file header.
    */
   private final EventListener<WorldRenderEvent> renderHandler = new EventListener<>() {

      @Override
      public void onEvent(WorldRenderEvent event) {
         if (!isRunning()) {
            return;
         }

         final long time = System.currentTimeMillis();

         for (PlacementRenderHandler handler : placementRenderHandlers.values()) {
            handler.render(event, time);
         }
      }
   };

   /**
    * LB {@code handler<GameTickEvent>} — finishes the out-animation flag; the world-change
    * comparison of LB's {@code WorldChangeEvent} handler lives here too (plan section 3).
    */
   private final EventListener<PlayerTickEvent> repeatable = new EventListener<>() {

      @Override
      public void onEvent(PlayerTickEvent event) {
         if (!isRunning()) {
            return;
         }

         if (MC.level != lastLevel) {
            lastLevel = MC.level;

            for (PlacementRenderHandler handler : placementRenderHandlers.values()) {
               handler.clear();
            }
         }

         if (!outAnimationsFinished) {
            boolean allFinished = true;

            for (PlacementRenderHandler handler : placementRenderHandlers.values()) {
               if (!handler.isFinished()) {
                  allFinished = false;
                  break;
               }
            }

            if (allFinished) {
               outAnimationsFinished = true;
            }
         }
      }
   };

   private ScaffoldRenderer() {
      placementRenderHandlers.put(0, new PlacementRenderHandler(0));
   }

   /**
    * Settings of this renderer; registered by the scaffold module (plan item I1).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{RENDER, CLUMP, START_SIZE, START_CURVE, END_SIZE, END_CURVE,
         FADE_IN_CURVE, FADE_OUT_CURVE, IN_TIME, OUT_TIME, COLOR, OUTLINE_COLOR};
   }

   /**
    * I2 contract: called once on module enable; do NOT unregister (file header) [!].
    */
   public void registerListeners() {
      if (registered) {
         return;
      }

      registered = true;
      DimasikClient.getInstance().getEventBus().register(this);
   }

   public void unregisterListeners() {
      if (!registered) {
         return;
      }

      registered = false;
      DimasikClient.getInstance().getEventBus().unregister(this);
   }

   /**
    * Adds a block to be rendered. First it will make an appear-animation, then it will
    * continue to get rendered until it's removed or the world changes.
    */
   public void addBlock(BlockPos pos) {
      addBlock(pos, true, outlineBox(pos), 0);
   }

   public void addBlock(BlockPos pos, boolean update, AABB box, int handlerId) {
      // return if the renderer is deactivated or the box is empty, as there wouldn't be
      // anything to render
      if (!RENDER.getValue() || EMPTY_BOX.equals(box)) {
         return;
      }

      final PlacementRenderHandler handler = placementRenderHandlers.get(handlerId);

      if (handler == null) {
         return;
      }

      handler.addBlock(pos, update, box);
   }

   /**
    * Removes a block from the rendering, it will get an out animation though.
    */
   public void removeBlock(BlockPos pos) {
      removeBlock(pos, 0);
   }

   public void removeBlock(BlockPos pos, int handlerId) {
      if (!RENDER.getValue()) {
         return;
      }

      final PlacementRenderHandler handler = placementRenderHandlers.get(handlerId);

      if (handler == null) {
         return;
      }

      handler.removeBlock(pos);
   }

   /**
    * Updates all culling data — reduces overhead when adding a bunch of positions.
    */
   public void updateAll() {
      updateAll(0);
   }

   public void updateAll(int handlerId) {
      if (!CLUMP.getValue()) {
         return;
      }

      final PlacementRenderHandler handler = placementRenderHandlers.get(handlerId);

      if (handler == null) {
         return;
      }

      handler.updateAll();
   }

   /**
    * Updates the box of {@code pos} to {@code box}. Won't affect positions that are in
    * the state of fading out.
    */
   public void updateBox(BlockPos pos, AABB box) {
      updateBox(pos, box, 0);
   }

   public void updateBox(BlockPos pos, AABB box, int handlerId) {
      if (!RENDER.getValue()) {
         return;
      }

      final PlacementRenderHandler handler = placementRenderHandlers.get(handlerId);

      if (handler == null) {
         return;
      }

      handler.updateBox(pos, box);
   }

   /**
    * Puts all currently rendered positions in the out-animation state and keeps it being
    * rendered until all animations have been finished even though the module might be
    * already disabled. Performed on all handlers in this renderer.
    */
   public void clearSilently() {
      if (!RENDER.getValue()) {
         onDisabled();
      }

      for (PlacementRenderHandler handler : placementRenderHandlers.values()) {
         handler.clearSilently();
      }

      outAnimationsFinished = false;
   }

   /**
    * LB {@code override fun onDisabled()} — only clears when the group toggle itself is
    * off (kept verbatim, including the quirk).
    */
   private void onDisabled() {
      if (!RENDER.getValue()) {
         for (PlacementRenderHandler handler : placementRenderHandlers.values()) {
            handler.clear();
         }
      }
   }

   /**
    * LB {@code override val running = module.running && enabled || !outAnimationsFinished}.
    */
   private static boolean isRunning() {
      return (ScaffoldModule.INSTANCE.isEnabled() && RENDER.getValue()) || !outAnimationsFinished;
   }

   /**
    * Returns the box color ({@code open fun getColor(id)} — overridable, as in LB).
    */
   public int getColor(int id) {
      return COLOR.getValue();
   }

   /**
    * Returns the outline color ({@code open fun getOutlineColor(id)}).
    */
   public int getOutlineColor(int id) {
      return OUTLINE_COLOR.getValue();
   }

   /**
    * LB {@code BlockPos.outlineBox}: the outline shape bounds, {@code FULL_BOX} when the
    * block is air or the shape is empty (BlockExtensions.kt:169).
    */
   public static AABB outlineBox(BlockPos pos) {
      if (MC.level == null) {
         return FULL_BOX;
      }

      final BlockState state = MC.level.getBlockState(pos);

      if (state.isAir()) {
         return FULL_BOX;
      }

      final VoxelShape shape = state.getShape(MC.level, pos);
      return shape.isEmpty() ? FULL_BOX : shape.bounds();
   }

   private static ModeSetting curveSetting(String name) {
      // LB enumChoice(Easing) — default = LINEAR (index 0); tags from Easing.kt.
      return new ModeSetting(name, 0,
         new SettingOption("Linear"), new SettingOption("QuadIn"), new SettingOption("QuadOut"),
         new SettingOption("QuadInOut"), new SettingOption("ExponentialIn"),
         new SettingOption("ExponentialOut"), new SettingOption("None"));
   }

   /**
    * LB {@code Easing.getFactor(start, now, duration)}: clamped progress through the
    * selected curve (same 7 formulas as old glear ScaffoldEffects.ease).
    */
   private static float ease(ModeSetting curve, float progress) {
      final SettingOption selected = curve.getSelectedOption();
      final String name = selected != null ? selected.getName() : "Linear";
      final float x = Math.max(0.0F, Math.min(1.0F, progress));

      return switch (name) {
         case "QuadIn" -> x * x;
         case "QuadOut" -> 1 - (1 - x) * (1 - x);
         case "QuadInOut" -> 2 * (1 - x) * x * x + x * x;
         case "ExponentialIn" -> x == 0 ? 0 : (float) Math.pow(2, 10 * x - 10);
         case "ExponentialOut" -> x == 1 ? 1 : 1 - (float) Math.pow(2, -10 * x);
         case "None" -> 1;
         default -> x;
      };
   }

   /**
    * LB {@code Color4b.fade(fade)} — scales the alpha channel.
    */
   private static int fade(int value, float opacity) {
      if (opacity >= 1.0F) {
         return value;
      }

      return (value & 0xFFFFFF) | ((int) ((value >>> 24) * opacity) << 24);
   }

   /**
    * LB handler-side {@code getBox(expand, box)} — shrinks the box towards its center.
    */
   private static AABB getBox(float expand, AABB box) {
      if (expand == 1.0F) {
         return box;
      }

      if (expand == 0.0F) {
         return EMPTY_BOX;
      }

      final double f = expand < 1.0F ? -0.5 * expand : (expand - 1.0F) * 0.5;
      return box.inflate(box.getXsize() * f, box.getYsize() * f, box.getZsize() * f);
   }

   private static float progress(long time, long startTime, float duration) {
      return (float) ((time - startTime) / (double) duration);
   }

   /**
    * A renderer instance that contains the core logic (LB {@code PlacementRenderHandler});
    * culling is handled per box individually. Not thread-safe — render thread only.
    */
   private final class PlacementRenderHandler implements BlockCuller.Owner {

      /**
       * LB face vertex order of BlockCuller masks: DOWN, UP, NORTH, EAST, SOUTH, WEST;
       * corners: bit0 = +X, bit1 = +Y, bit2 = +Z.
       */
      private static final int[][] FACE_QUADS = {
         {0, 1, 5, 4}, // DOWN  (y-)
         {2, 3, 7, 6}, // UP    (y+)
         {0, 1, 3, 2}, // NORTH (z-)
         {1, 3, 7, 5}, // EAST  (x+)
         {4, 5, 7, 6}, // SOUTH (z+)
         {0, 2, 6, 4}, // WEST  (x-)
      };

      /**
       * LB EDGE_* vertex order of BlockCuller masks.
       */
      private static final int[][] EDGE_VERTICES = {
         {0, 1}, {1, 5}, {4, 5}, {0, 4}, {0, 2}, {1, 3},
         {5, 7}, {4, 6}, {2, 3}, {3, 7}, {6, 7}, {2, 6},
      };

      private final int id;

      private final Long2ObjectOpenHashMap<InOutBlockData> inList = new Long2ObjectOpenHashMap<>();
      private final Long2ObjectOpenHashMap<CurrentBlockData> currentList =
         new Long2ObjectOpenHashMap<>();
      private final Long2ObjectOpenHashMap<InOutBlockData> outList = new Long2ObjectOpenHashMap<>();

      private final BlockCuller culler = new BlockCuller(this);

      private final float[] vx = new float[8];
      private final float[] vy = new float[8];
      private final float[] vz = new float[8];

      private PlacementRenderHandler(int id) {
         this.id = id;
      }

      void render(WorldRenderEvent event, long time) {
         final Vec3 camera = event.getCameraPosition();
         final PoseStack.Pose pose = event.getPoseStack().last();
         final VertexConsumer quads = event.getBuffers().getBuffer(XrayRenderTypes.QUADS);
         final VertexConsumer lines = event.getBuffers().getBuffer(XrayRenderTypes.LINES);

         final float inTimeValue = IN_TIME.getValue();
         final float outTimeValue = OUT_TIME.getValue();

         // --- in-list: appear animation -------------------------------------
         final Iterator<Long2ObjectMap.Entry<InOutBlockData>> inIterator =
            inList.long2ObjectEntrySet().iterator();

         while (inIterator.hasNext()) {
            final Long2ObjectMap.Entry<InOutBlockData> entry = inIterator.next();
            final long pos = entry.getLongKey();
            final InOutBlockData value = entry.getValue();

            final float inProgress = progress(time, value.startTime(), inTimeValue);
            final float sizeFactor = ease(START_CURVE, inProgress);
            final float expand = Mth.lerp(sizeFactor, START_SIZE.getValue(), 1.0F);
            final AABB box = getBox(expand < 1.0F ? 1.0F - expand : expand, value.box());
            final float colorFactor = ease(FADE_IN_CURVE, inProgress);

            drawEntryBox(event, pose, quads, lines, camera, box, value.cullData(), colorFactor);

            if (time - value.startTime() >= inTimeValue) {
               if (keep) {
                  currentList.put(pos, value.toCurrent());
               } else {
                  outList.put(pos, value.withStartTime(time));
               }

               inIterator.remove();
            }
         }

         // --- current list: fully visible ------------------------------------
         for (final Long2ObjectMap.Entry<CurrentBlockData> entry : currentList.long2ObjectEntrySet()) {
            final CurrentBlockData value = entry.getValue();
            drawEntryBox(event, pose, quads, lines, camera, value.box(), value.cullData(), 1.0F);
         }

         // --- out-list: disappear animation ----------------------------------
         final LongArrayList finished = new LongArrayList();
         final Iterator<Long2ObjectMap.Entry<InOutBlockData>> outIterator =
            outList.long2ObjectEntrySet().iterator();

         while (outIterator.hasNext()) {
            final Long2ObjectMap.Entry<InOutBlockData> entry = outIterator.next();
            final long pos = entry.getLongKey();
            final InOutBlockData value = entry.getValue();

            final float outProgress = progress(time, value.startTime(), outTimeValue);
            final float sizeFactor = ease(END_CURVE, outProgress);
            final float expand = 1.0F - Mth.lerp(sizeFactor, 1.0F, END_SIZE.getValue());
            final AABB box = getBox(expand, value.box());
            final float colorFactor = 1.0F - ease(FADE_OUT_CURVE, outProgress);

            drawEntryBox(event, pose, quads, lines, camera, box, value.cullData(), colorFactor);

            if (time - value.startTime() >= outTimeValue) {
               finished.add(pos);
               outIterator.remove();
            }
         }

         for (int i = 0; i < finished.size(); i++) {
            updateNeighbors(finished.getLong(i));
         }
      }

      private void drawEntryBox(WorldRenderEvent event, PoseStack.Pose pose, VertexConsumer quads,
                                VertexConsumer lines, Vec3 camera, AABB box, long cullData,
                                float colorFactor) {
         final int fill = fade(ScaffoldRenderer.this.getColor(id), colorFactor);
         final int stroke = fade(ScaffoldRenderer.this.getOutlineColor(id), colorFactor);
         final int faces = (int) (cullData >>> 32);
         final int edges = (int) cullData;

         if ((faces & 0xFFFFFF) == 0xFFFFFF && (edges & 0xFFFFFF) == 0xFFFFFF) {
            // Nothing culled (also the cullData = -1 state while clump is off): the
            // battle-tested full-box path of the old ScaffoldEffects.
            WorldGeometryRenderer.drawBox(event.getPoseStack(), quads, camera,
               box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ, fill, true);
            WorldGeometryRenderer.drawBox(event.getPoseStack(), lines, camera,
               box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ, stroke, false);
            return;
         }

         // Masked path: LB per-vertex masks are uniform per face/edge (BlockCuller).
         for (int v = 0; v < 8; v++) {
            vx[v] = (float) (((v & 1) != 0 ? box.maxX : box.minX) - camera.x);
            vy[v] = (float) (((v & 2) != 0 ? box.maxY : box.minY) - camera.y);
            vz[v] = (float) (((v & 4) != 0 ? box.maxZ : box.minZ) - camera.z);
         }

         for (int face = 0; face < 6; face++) {
            if (((faces >>> (face * 4)) & 1) == 0) {
               continue;
            }

            final int[] quad = FACE_QUADS[face];
            quads.addVertex(pose, vx[quad[0]], vy[quad[0]], vz[quad[0]]).setColor(fill);
            quads.addVertex(pose, vx[quad[1]], vy[quad[1]], vz[quad[1]]).setColor(fill);
            quads.addVertex(pose, vx[quad[2]], vy[quad[2]], vz[quad[2]]).setColor(fill);
            quads.addVertex(pose, vx[quad[3]], vy[quad[3]], vz[quad[3]]).setColor(fill);
         }

         for (int edge = 0; edge < 12; edge++) {
            if (((edges >>> (edge * 2)) & 1) == 0) {
               continue;
            }

            final int a = EDGE_VERTICES[edge][0];
            final int b = EDGE_VERTICES[edge][1];
            WorldGeometryRenderer.drawLineWithNormal(pose, lines,
               vx[a], vy[a], vz[a], vx[b], vy[b], vz[b], stroke);
         }
      }

      /**
       * Updates the culling of all blocks around a position that has been removed or added.
       */
      private void updateNeighbors(long posLong) {
         if (!CLUMP.getValue()) {
            return;
         }

         final int x = BlockPos.getX(posLong);
         final int y = BlockPos.getY(posLong);
         final int z = BlockPos.getZ(posLong);

         for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
               for (int dz = -1; dz <= 1; dz++) {
                  final long key = BlockPos.asLong(x + dx, y + dy, z + dz);

                  final InOutBlockData inValue = inList.get(key);

                  if (inValue != null) {
                     inList.put(key, inValue.withCullData(culler.getCullData(key)));
                     continue;
                  }

                  final CurrentBlockData currentValue = currentList.get(key);

                  if (currentValue != null) {
                     currentList.put(key, currentValue.withCullData(culler.getCullData(key)));
                  }
               }
            }
         }
      }

      /**
       * Whether the position (in long value) is rendered.
       */
      @Override
      public boolean contains(long pos) {
         return inList.containsKey(pos) || currentList.containsKey(pos) || outList.containsKey(pos);
      }

      /**
       * Adds a block to be rendered. First it will make an appear-animation, then it will
       * continue to get rendered until it's removed or the world changes.
       */
      void addBlock(BlockPos pos, boolean update, AABB box) {
         final long key = pos.asLong();

         if (!currentList.containsKey(key) && !inList.containsKey(key)) {
            inList.put(key, new InOutBlockData(System.currentTimeMillis(), -1L, box));

            if (update) {
               updateNeighbors(key);
            }
         }

         outList.remove(key);
      }

      /**
       * Removes a block from the rendering, it will get an out animation though.
       */
      void removeBlock(BlockPos pos) {
         final long key = pos.asLong();
         long cullData = 0L;
         AABB box = null;

         final CurrentBlockData current = currentList.remove(key);

         if (current != null) {
            cullData = current.cullData();
            box = current.box();
         } else {
            final InOutBlockData inValue = inList.remove(key);

            if (inValue == null) {
               return;
            }

            cullData = inValue.cullData();
            box = inValue.box();
         }

         outList.put(key, new InOutBlockData(System.currentTimeMillis(), cullData, box));
      }

      /**
       * Updates all culling data — useful when adding a bunch of positions at once.
       */
      void updateAll() {
         for (final Long2ObjectMap.Entry<InOutBlockData> entry : inList.long2ObjectEntrySet()) {
            entry.setValue(entry.getValue()
               .withCullData(culler.getCullData(entry.getLongKey())));
         }

         for (final Long2ObjectMap.Entry<CurrentBlockData> entry : currentList.long2ObjectEntrySet()) {
            entry.setValue(entry.getValue()
               .withCullData(culler.getCullData(entry.getLongKey())));
         }
      }

      /**
       * Updates the box of {@code pos} to {@code box}. Won't affect positions that are in
       * the state of fading out.
       */
      void updateBox(BlockPos pos, AABB box) {
         final long key = pos.asLong();

         final InOutBlockData inValue = inList.get(key);

         if (inValue != null) {
            inList.put(key, inValue.withBox(box));
         }

         final CurrentBlockData currentValue = currentList.get(key);

         if (currentValue != null) {
            currentList.put(key, currentValue.withBox(box));
         }
      }

      /**
       * Puts all currently rendered positions in the out-animation state.
       */
      void clearSilently() {
         final long startTime = System.currentTimeMillis();

         for (final Long2ObjectMap.Entry<InOutBlockData> entry : inList.long2ObjectEntrySet()) {
            outList.put(entry.getLongKey(), entry.getValue().withStartTime(startTime));
         }

         inList.clear();

         for (final Long2ObjectMap.Entry<CurrentBlockData> entry : currentList.long2ObjectEntrySet()) {
            outList.put(entry.getLongKey(), entry.getValue().toInOut(startTime));
         }

         currentList.clear();
      }

      /**
       * Removes all stored positions.
       */
      void clear() {
         inList.clear();
         currentList.clear();
         outList.clear();
      }

      boolean isFinished() {
         return outList.isEmpty();
      }
   }

   /**
    * LB {@code BlockCuller}: returns a long whose first 32 bits say which face vertices
    * are rendered and whose low 32 bits say which outline edge vertices are rendered
    * (1 = render). Uniform per face (4 bits) / edge (2 bits).
    */
   private static final class BlockCuller {

      interface Owner {
         boolean contains(long pos);
      }

      private static final int FACE_DOWN = 0xF;
      private static final int FACE_UP = 0xF << 4;
      private static final int FACE_NORTH = 0xF << 8;
      private static final int FACE_EAST = 0xF << 12;
      private static final int FACE_SOUTH = 0xF << 16;
      private static final int FACE_WEST = 0xF << 20;

      private static final int EDGE_NORTH_DOWN = 0x3;
      private static final int EDGE_EAST_DOWN = 0x3 << 2;
      private static final int EDGE_SOUTH_DOWN = 0x3 << 4;
      private static final int EDGE_WEST_DOWN = 0x3 << 6;
      private static final int EDGE_NORTH_WEST = 0x3 << 8;
      private static final int EDGE_NORTH_EAST = 0x3 << 10;
      private static final int EDGE_SOUTH_EAST = 0x3 << 12;
      private static final int EDGE_SOUTH_WEST = 0x3 << 14;
      private static final int EDGE_NORTH_UP = 0x3 << 16;
      private static final int EDGE_EAST_UP = 0x3 << 18;
      private static final int EDGE_SOUTH_UP = 0x3 << 20;
      private static final int EDGE_WEST_UP = 0x3 << 22;

      private final Owner owner;

      private BlockCuller(Owner owner) {
         this.owner = owner;
      }

      private boolean contains(long pos, int dx, int dy, int dz) {
         return owner.contains(BlockPos.asLong(
            BlockPos.getX(pos) + dx, BlockPos.getY(pos) + dy, BlockPos.getZ(pos) + dz));
      }

      /**
       * @return the packed face (high 32) + edge (low 32) render masks.
       */
      long getCullData(long pos) {
         int faces = 0;
         int edges = 0;

         final boolean east = contains(pos, 1, 0, 0);
         final boolean west = contains(pos, -1, 0, 0);
         final boolean up = contains(pos, 0, 1, 0);
         final boolean down = contains(pos, 0, -1, 0);
         final boolean south = contains(pos, 0, 0, 1);
         final boolean north = contains(pos, 0, 0, -1);

         faces = cullSide(faces, east, FACE_EAST);
         faces = cullSide(faces, west, FACE_WEST);
         faces = cullSide(faces, up, FACE_UP);
         faces = cullSide(faces, down, FACE_DOWN);
         faces = cullSide(faces, south, FACE_SOUTH);
         faces = cullSide(faces, north, FACE_NORTH);

         edges = cullEdge(edges, north, down, contains(pos, 0, -1, -1), EDGE_NORTH_DOWN);
         edges = cullEdge(edges, east, down, contains(pos, 1, -1, 0), EDGE_EAST_DOWN);
         edges = cullEdge(edges, south, down, contains(pos, 0, -1, 1), EDGE_SOUTH_DOWN);
         edges = cullEdge(edges, west, down, contains(pos, -1, -1, 0), EDGE_WEST_DOWN);
         edges = cullEdge(edges, north, west, contains(pos, -1, 0, -1), EDGE_NORTH_WEST);
         edges = cullEdge(edges, north, east, contains(pos, 1, 0, -1), EDGE_NORTH_EAST);
         edges = cullEdge(edges, south, east, contains(pos, 1, 0, 1), EDGE_SOUTH_EAST);
         edges = cullEdge(edges, south, west, contains(pos, -1, 0, 1), EDGE_SOUTH_WEST);
         edges = cullEdge(edges, north, up, contains(pos, 0, 1, -1), EDGE_NORTH_UP);
         edges = cullEdge(edges, east, up, contains(pos, 1, 1, 0), EDGE_EAST_UP);
         edges = cullEdge(edges, south, up, contains(pos, 0, 1, 1), EDGE_SOUTH_UP);
         edges = cullEdge(edges, west, up, contains(pos, -1, 1, 0), EDGE_WEST_UP);

         return ((long) faces << 32) | (edges & 0xFFFFFFFFL);
      }

      /**
       * The face is rendered only when the neighbour in that direction is absent.
       */
      private static int cullSide(int currentData, boolean directionPresent, int mask) {
         return !directionPresent ? currentData | mask : currentData;
      }

      /**
       * The edge is rendered when neither adjacent side has a block, or when both sides
       * have blocks but the diagonal does not (an actual outline edge of the group).
       */
      private static int cullEdge(int currentData, boolean direction1Present,
                                  boolean direction2Present, boolean diagonalPresent, int mask) {
         final boolean neither1Nor2 = !direction1Present && !direction2Present;
         final boolean both1And2 = direction1Present && direction2Present;

         return neither1Nor2 || (both1And2 && !diagonalPresent)
            ? currentData | mask
            : currentData;
      }
   }

   /**
    * LB {@code InOutBlockData} record.
    */
   private record InOutBlockData(long startTime, long cullData, AABB box) {

      CurrentBlockData toCurrent() {
         return new CurrentBlockData(cullData, box);
      }

      InOutBlockData withStartTime(long newStartTime) {
         return new InOutBlockData(newStartTime, cullData, box);
      }

      InOutBlockData withCullData(long newCullData) {
         return new InOutBlockData(startTime, newCullData, box);
      }

      InOutBlockData withBox(AABB newBox) {
         return new InOutBlockData(startTime, cullData, newBox);
      }
   }

   /**
    * LB {@code CurrentBlockData} record.
    */
   private record CurrentBlockData(long cullData, AABB box) {

      InOutBlockData toInOut(long startTime) {
         return new InOutBlockData(startTime, cullData, box);
      }

      CurrentBlockData withCullData(long newCullData) {
         return new CurrentBlockData(newCullData, box);
      }

      CurrentBlockData withBox(AABB newBox) {
         return new CurrentBlockData(cullData, newBox);
      }
   }
}
