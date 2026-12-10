package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderTarget;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.block.AbstractFurnaceBlock;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.FrustumIntersection;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

public final class HeatVeilModule extends Module {
   private static final int MAX_HEAT_VOLUMES = 24;
   private static final int АЯ = 0;
   private static final int АЦ = 0;
   private static final int А4 = 0;
   private final BooleanSetting lavaSetting;
   private final BooleanSetting fireAndCampfiresSetting;
   private final BooleanSetting magmaAndFurnacesSetting;
   private final SliderSetting distortionStrengthSetting;
   private final SliderSetting heatHazeHeightSetting;
   private final SliderSetting vortexSpeedSetting;
   private final SliderSetting searchRadiusSetting;
   private final SliderSetting volumeLimitSetting;
   private final SurfacePostEffectRenderer surfaceEffect;
   private final Matrix4f inverseViewProjection;
   private final FrustumIntersection frustum;
   private final Map<BlockPos, HeatVeilModule.HeatSource> heatSources;
   private final List<BlockPos> scanOffsets;
   private ClientLevel level;
   private BlockPos scanOrigin;
   private int scanCursor;
   private int cachedSearchRadius;
   private int animationTicks;
   private final EventListener<ClientWorldTickEvent> clientWorldTickEventListener;
   private final EventListener<WorldSceneEffectsEvent> worldSceneEffectsEventListener;
   private static final String MODULE_NAME = new String("HeatVeil");
   private static final String MODULE_DESCRIPTION = new String("Локальное дрожание горячего воздуха над лавой, огнём и печами");
   private static final String LAVA_LABEL = new String("Лава");
   private static final String FIRE_AND_CAMPFIRES_LABEL = new String("Огонь и костры");
   private static final String MAGMA_AND_FURNACES_LABEL = new String("Магма и печи");
   private static final String DISTORTION_STRENGTH_LABEL = new String("Сила искажения");
   private static final float DISTORTION_STRENGTH_DEFAULT = 4.0F;
   private static final float DISTORTION_STRENGTH_MIN = 0.5F;
   private static final float DISTORTION_STRENGTH_MAX = 10.0F;
   private static final float DISTORTION_STRENGTH_STEP = 0.25F;
   private static final String HEAT_HAZE_HEIGHT_LABEL = new String("Высота марева");
   private static final float HEAT_HAZE_HEIGHT_DEFAULT = 2.2F;
   private static final float HEAT_HAZE_HEIGHT_MIN = 0.5F;
   private static final float HEAT_HAZE_HEIGHT_MAX = 4.0F;
   private static final float HEAT_HAZE_HEIGHT_STEP = 0.1F;
   private static final String VORTEX_SPEED_LABEL = new String("Скорость вихрей");
   private static final float VORTEX_SPEED_MIN = 0.2F;
   private static final float VORTEX_SPEED_MAX = 2.5F;
   private static final float VORTEX_SPEED_STEP = 0.1F;
   private static final String SEARCH_RADIUS_LABEL = new String("Радиус поиска");
   private static final float SEARCH_RADIUS_DEFAULT = 12.0F;
   private static final float SEARCH_RADIUS_MIN = 4.0F;
   private static final float SEARCH_RADIUS_MAX = 16.0F;
   private static final String VOLUME_LIMIT_LABEL = new String("Лимит объёмов");
   private static final float VOLUME_LIMIT_DEFAULT = 16.0F;
   private static final float VOLUME_LIMIT_MIN = 4.0F;
   private static final float VOLUME_LIMIT_MAX = 24.0F;
   private static final String HEAT_VEIL_SHADER = new String("heat_veil");
   private static final double SCAN_ORIGIN_RESET_DISTANCE_SQUARED = 16.0;
   private static final float FIRE_BASE_HEIGHT = 0.12F;
   private static final float FIRE_POWER = 0.85F;
   private static final float CAMPFIRE_BASE_HEIGHT = 0.45F;
   private static final float CAMPFIRE_POWER = 0.85F;
   private static final float MAGMA_FURNACE_POWER = 0.5F;
   private static final double HEIGHT_BASE_FACTOR = 0.65;
   private static final double HEIGHT_POWER_FACTOR = 0.35;
   private static final double MIN_VOLUME_HEIGHT = 0.01;
   private static final double EAST_HEIGHT_MERGE_EPSILON = 0.01;
   private static final double SOUTH_HEIGHT_MERGE_EPSILON = 0.01;
   private static final double DIAGONAL_HEIGHT_MERGE_EPSILON = 0.01;
   private static final float TICKS_PER_SECOND = 20.0F;
   private static final float ANIMATION_WRAP_SECONDS = 3600.0F;
   private static final double SOURCE_BASE_MERGE_EPSILON = 0.01;

   private AABB getHeatVolumeBounds(HeatVeilModule.HeatSource source) {
      double bottom = (double)((float)source.block.getY() + source.base);
      double top = bottom + (double)this.heatHazeHeightSetting.getValue().floatValue() * (0.65 + (double)source.power * 0.35);

      for (int y = source.block.getY() + 1; (double)y < Math.ceil(top); y++) {
         BlockPos occlusionPosition = new BlockPos(source.block.getX(), y, source.block.getZ());
         if (this.level.getBlockState(occlusionPosition).isSolidRender()) {
            top = Math.min(top, (double)y);
            break;
         }
      }

      return new AABB(
         (double)source.block.getX(),
         bottom,
         (double)source.block.getZ(),
         (double)(source.block.getX() + 1),
         Math.max(bottom + 0.01, top),
         (double)(source.block.getZ() + 1)
      );
   }

   private HeatVeilModule.HeatSource findHeatSource(BlockPos position) {
      if (this.level != null && this.level.hasChunkAt(position)) {
         BlockState state = this.level.getBlockState(position);
         float baseHeight;
         float power;
         if (this.lavaSetting.getValue() && state.getFluidState().is(FluidTags.LAVA)) {
            if (this.level.getFluidState(position.above()).is(FluidTags.LAVA)) {
               return null;
            }

            baseHeight = state.getFluidState().getHeight(this.level, position);
            power = 1.0F;
         } else if (this.fireAndCampfiresSetting.getValue() && state.getBlock() instanceof BaseFireBlock) {
            baseHeight = 0.12F;
            power = 0.85F;
         } else if (this.fireAndCampfiresSetting.getValue() && state.getBlock() instanceof CampfireBlock && isLit(state)) {
            baseHeight = 0.45F;
            power = 0.85F;
         } else {
            if (!this.magmaAndFurnacesSetting.getValue()
               || !state.is(Blocks.MAGMA_BLOCK) && (!(state.getBlock() instanceof AbstractFurnaceBlock) || !isLit(state))) {
               return null;
            }

            baseHeight = 1.0F;
            power = 0.5F;
         }

         return this.level.getBlockState(position.above()).isSolidRender() ? null : new HeatVeilModule.HeatSource(position, baseHeight, power);
      } else {
         return null;
      }
   }

   public void releaseResources() {
      this.surfaceEffect.close();
      this.heatSources.clear();
      this.scanOffsets.clear();
      this.level = null;
      this.scanOrigin = null;
      this.scanCursor = this.cachedSearchRadius = this.animationTicks = 0;
   }

   @Override
   public void onDisable() {
      this.releaseResources();
   }

   public HeatVeilModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.lavaSetting = new BooleanSetting(LAVA_LABEL, true);
      this.fireAndCampfiresSetting = new BooleanSetting(FIRE_AND_CAMPFIRES_LABEL, true);
      this.magmaAndFurnacesSetting = new BooleanSetting(MAGMA_AND_FURNACES_LABEL, true);
      this.distortionStrengthSetting = new SliderSetting(DISTORTION_STRENGTH_LABEL, 4.0F, 0.5F, 10.0F).withStep(0.25F);
      this.heatHazeHeightSetting = new SliderSetting(HEAT_HAZE_HEIGHT_LABEL, 2.2F, 0.5F, 4.0F).withStep(0.1F);
      this.vortexSpeedSetting = new SliderSetting(VORTEX_SPEED_LABEL, 1.0F, 0.2F, 2.5F).withStep(0.1F);
      this.searchRadiusSetting = new SliderSetting(SEARCH_RADIUS_LABEL, 12.0F, 4.0F, 16.0F).withStep(1.0F);
      this.volumeLimitSetting = new SliderSetting(VOLUME_LIMIT_LABEL, 16.0F, 4.0F, 24.0F).withStep(1.0F);
      this.surfaceEffect = new SurfacePostEffectRenderer(HEAT_VEIL_SHADER);
      this.inverseViewProjection = new Matrix4f();
      this.frustum = new FrustumIntersection();
      this.heatSources = new HashMap<>();
      this.scanOffsets = new ArrayList<>();
      this.clientWorldTickEventListener = var1 -> this.updateHeatSources();
      this.worldSceneEffectsEventListener = new EventListener<WorldSceneEffectsEvent>() {
         {
            Objects.requireNonNull(HeatVeilModule.this);
         }

         public void onEvent(WorldSceneEffectsEvent event) {
            this.handleEvent(event);
         }

         public void handleEvent(WorldSceneEffectsEvent event) {
            HeatVeilModule.this.renderHeatVeil(event);
         }

         @Override
         public int getPriority() {
            return -20;
         }
      };
      this.addSettings(
         new Setting[]{
            this.lavaSetting,
            this.fireAndCampfiresSetting,
            this.magmaAndFurnacesSetting,
            this.distortionStrengthSetting,
            this.heatHazeHeightSetting,
            this.vortexSpeedSetting,
            this.searchRadiusSetting,
            this.volumeLimitSetting
         }
      );
   }

   private static boolean canMergeSource(HeatVeilModule.HeatSource source, HeatVeilModule.HeatSource neighbor, Set<BlockPos> usedBlocks) {
      return neighbor != null && !usedBlocks.contains(neighbor.block) && (double)Math.abs(source.base - neighbor.base) < 0.01 && source.power == neighbor.power;
   }

   private void updateHeatSources() {
      // Вызывается каждый игровой тик через ClientWorldTickEvent. Без проверки модуля
      // выключенный HeatVeil всё равно сортировал смещения, обходил map источников и
      // сканировал до 512 блоков за тик на сервере/клиенте.
      if (!this.isEnabled()) {
         return;
      }

      if (this.level != MC.level) {
         this.releaseResources();
         this.level = MC.level;
      }

      if (this.level != null && MC.player != null && !MC.isPaused()) {
         this.animationTicks++;
         BlockPos playerPosition = MC.player.blockPosition();
         int radius = Math.round(this.searchRadiusSetting.getValue());
         if (radius != this.cachedSearchRadius) {
            this.scanOffsets.clear();

            for (int offsetY = -Math.min(radius, 7); offsetY <= Math.min(radius, 5); offsetY++) {
               for (int offsetZ = -radius; offsetZ <= radius; offsetZ++) {
                  for (int offsetX = -radius; offsetX <= radius; offsetX++) {
                     if (offsetX * offsetX + offsetY * offsetY + offsetZ * offsetZ <= radius * radius) {
                        this.scanOffsets.add(new BlockPos(offsetX, offsetY, offsetZ));
                     }
                  }
               }
            }

            this.scanOffsets
               .sort(
                  Comparator.comparingDouble(offset -> (double)(offset.getX() * offset.getX() + offset.getY() * offset.getY() + offset.getZ() * offset.getZ()))
               );
            this.cachedSearchRadius = radius;
            this.scanCursor = 0;
            this.heatSources.clear();
            this.scanOrigin = playerPosition;
         }

         if (this.scanOrigin == null || this.scanOrigin.distSqr(playerPosition) > 16.0) {
            this.heatSources.clear();
            this.scanOrigin = playerPosition;
            this.scanCursor = 0;
         }

         Iterator<Entry<BlockPos, HeatVeilModule.HeatSource>> iterator = this.heatSources.entrySet().iterator();

         while (iterator.hasNext()) {
            Entry entry = iterator.next();
            HeatVeilModule.HeatSource refreshedSource = ((BlockPos)entry.getKey()).distSqr(playerPosition) <= (double)(radius * radius)
               ? this.findHeatSource((BlockPos)entry.getKey())
               : null;
            if (refreshedSource == null) {
               iterator.remove();
            } else {
               entry.setValue(refreshedSource);
            }
         }

         for (int scanBudgetIndex = 0; scanBudgetIndex < 512 && !this.scanOffsets.isEmpty(); scanBudgetIndex++) {
            if (this.scanCursor >= this.scanOffsets.size()) {
               this.scanCursor = 0;
               this.scanOrigin = playerPosition;
               break;
            }

            BlockPos position = this.scanOrigin.offset((Vec3i)this.scanOffsets.get(this.scanCursor++));
            if (!(position.distSqr(playerPosition) > (double)(radius * radius))) {
               HeatVeilModule.HeatSource source = this.findHeatSource(position);
               if (source != null && (this.heatSources.size() < 1024 || this.heatSources.containsKey(position))) {
                  this.heatSources.put(position, source);
               }
            }
         }
      }
   }

   private static boolean isLit(BlockState state) {
      return state.hasProperty(BlockStateProperties.LIT) && (Boolean)state.getValue(BlockStateProperties.LIT);
   }

   private void renderHeatVeil(WorldSceneEffectsEvent event) {
      if (!RainModule.г5()
         && MC.level != null
         && MC.level == this.level
         && MC.player != null
         && !this.heatSources.isEmpty()
         && event.getProjectionMatrix() != null
         && event.getViewRotationMatrix() != null
         && MC.gameRenderer.mainCamera().getFluidInCamera() == FogType.NONE) {
         RenderTarget target = MC.gameRenderer.mainRenderTarget();
         if (SurfacePostEffectRenderer.isTargetReady(target)) {
            Vec3 cameraPosition = event.getCameraPosition();
            this.inverseViewProjection.set(event.getProjectionMatrix()).mul(event.getViewRotationMatrix());
            this.frustum.set(this.inverseViewProjection);
            this.inverseViewProjection.invert();
            ArrayList<HeatVeilModule.HeatSource> nearestSources = new ArrayList<>(this.heatSources.values());
            nearestSources.sort(Comparator.comparingDouble(sourceForDistance -> sourceForDistance.block.distToCenterSqr(cameraPosition)));
            int volumeLimit = OptimizationModule.limitEffectCount(Math.round(this.volumeLimitSetting.getValue()));
            ArrayList visibleVolumes = new ArrayList();
            HashSet usedBlocks = new HashSet();

            for (HeatVeilModule.HeatSource source : nearestSources) {
               if (!usedBlocks.contains(source.block)) {
                  AABB bounds = this.getHeatVolumeBounds(source);
                  HeatVeilModule.HeatSource east = this.heatSources.get(source.block.east());
                  HeatVeilModule.HeatSource south = this.heatSources.get(source.block.south());
                  HeatVeilModule.HeatSource diagonal = this.heatSources.get(source.block.east().south());
                  if (canMergeSource(source, east, usedBlocks)
                     && canMergeSource(source, south, usedBlocks)
                     && canMergeSource(source, diagonal, usedBlocks)
                     && Math.abs(this.getHeatVolumeBounds(east).maxY - bounds.maxY) < 0.01
                     && Math.abs(this.getHeatVolumeBounds(south).maxY - bounds.maxY) < 0.01
                     && Math.abs(this.getHeatVolumeBounds(diagonal).maxY - bounds.maxY) < 0.01) {
                     bounds = new AABB(bounds.minX, bounds.minY, bounds.minZ, bounds.maxX + 1.0, bounds.maxY, bounds.maxZ + 1.0);
                     usedBlocks.add(east.block);
                     usedBlocks.add(south.block);
                     usedBlocks.add(diagonal.block);
                  }

                  usedBlocks.add(source.block);
                  AABB cameraBounds = bounds.move(-cameraPosition.x, -cameraPosition.y, -cameraPosition.z);
                  if (this.frustum
                     .testAab(
                        (float)cameraBounds.minX,
                        (float)cameraBounds.minY,
                        (float)cameraBounds.minZ,
                        (float)cameraBounds.maxX,
                        (float)cameraBounds.maxY,
                        (float)cameraBounds.maxZ
                     )) {
                     visibleVolumes.add(new HeatVeilModule.HeatVolume(cameraBounds, source.power));
                     if (visibleVolumes.size() >= volumeLimit) {
                        break;
                     }
                  }
               }
            }

            if (!visibleVolumes.isEmpty()) {
               float timeSeconds = ((float)this.animationTicks + (MC.isPaused() ? 0.0F : event.getPartialTick())) / 20.0F;
               MemoryStack stack = MemoryStack.stackPush();

               try {
                  Std140Builder uniforms = Std140Builder.onStack(stack, 864)
                     .putMat4f(this.inverseViewProjection)
                     .putVec4(
                        timeSeconds % 3600.0F, (float)visibleVolumes.size(), this.distortionStrengthSetting.getValue(), this.vortexSpeedSetting.getValue()
                     )
                     .putVec4((float)target.width, (float)target.height, 0.0F, 0.0F);

                  for (int volumeIndex = 0; volumeIndex < 24; volumeIndex++) {
                     if (volumeIndex >= visibleVolumes.size()) {
                        uniforms.putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F);
                     } else {
                        HeatVeilModule.HeatVolume volume = (HeatVeilModule.HeatVolume)visibleVolumes.get(volumeIndex);
                        AABB box = volume.box;
                        uniforms.putVec4((float)box.minX, (float)box.minY, (float)box.minZ, volume.power)
                           .putVec4((float)box.maxX, (float)box.maxY, (float)box.maxZ, 0.0F);
                     }
                  }

                  this.surfaceEffect.render(target, uniforms.get());
               } catch (Throwable var16) {
                  if (stack != null) {
                     try {
                        stack.close();
                     } catch (Throwable var15) {
                        var16.addSuppressed(var15);
                     }
                  }

                  throw var16;
               }

               if (stack != null) {
                  stack.close();
               }
            }
         }
      }
   }

   private static record HeatSource(BlockPos block, float base, float power) {
   }

   private static record HeatVolume(AABB box, float power) {
   }
}
