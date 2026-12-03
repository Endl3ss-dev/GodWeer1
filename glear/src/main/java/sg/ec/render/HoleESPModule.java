package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public final class HoleESPModule extends Module {
   private static final String MODULE_NAME = new String("HoleESP");
   private static final int 必西 = 5;
   private static final int 必К = 0;
   private static final int 必弟 = 0;
   private final SliderSetting holeCountSetting;
   private final SliderSetting radiusSetting;
   private final ColorSetting positiveSetting;
   private final ColorSetting negativeSetting;
   private final SliderSetting obsidianHoleCountSetting;
   private final List<HoleESPModule.PlacementCandidate> Е8;
   private int 必О;
   private final RenderPipeline ЕМ;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private static final String MODULE_DESCRIPTION = new String("Позиции под кристалл и обсидиан");
   private static final String а必Ж = new String("Кол-во лунок");
   private static final String а必Ф = new String("Радиус");
   private static final float а必Э = 20.0F;
   private static final float а必Й = 64.0F;
   private static final String а必O = new String("Благоприятный");
   private static final float а必Ю = 12.0F;
   private static final float а必ъ = 4.0F;
   private static final float а必Л = 24.0F;
   private static final String а必Ч = new String("Отрицательный");
   private static final int а必Т = -14090476;
   private static final String а必ж = new String("Кол-во Для обсидиана");
   private static final int а必в = -55256;
   private static final String а必7 = new String("dimasik/hole_esp");
   private static final float а必щ = 3.0F;
   private static final String а必l = new String("target_esp_crystal");
   private static final String а必о = new String("target_esp_crystal");
   private static final String а必3 = new String("holeEsp");
   private static final double а必Ъ = 0.5;
   private static final double а必й = 0.5;
   private static final float а必Я = 0.55F;
   private static final float а必Ц = 0.5F;
   private static final float а必4 = 0.75F;
   private static final float а必я = 0.05F;
   private static final float а必5 = 0.05F;
   private static final float а必э = 0.95F;
   private static final float а必2 = 0.95F;
   private static final float а必6 = 0.95F;
   private static final float а必8 = 0.08F;
   private static final float а必ю = 0.92F;
   private static final float а必м = 0.08F;
   private static final float а必ь = 0.92F;
   private static final float а必и = 1.12F;
   private static final float а必е = 0.92F;
   private static final float а必М = 0.5F;
   private static final float а必ч = 0.5F;
   private static final float а必п = 0.5F;
   private static final float а必Ы = 0.4F;
   private static final float а必诶 = 0.32F;
   private static final float а必Б = 0.08F;
   private static final float а必西 = 0.35F;
   private static final float а必К = 0.88F;
   private static final float а必弟 = 0.85F;
   private static final float а必О = 0.5F;
   private static final float а必В = 0.5F;
   private static final float а必Ь = 0.5F;
   private static final float а必У = 0.03F;
   private static final float а必б = 0.003F;
   private static final float а必С = 0.01F;
   private static final float а必д = 0.5F;
   private static final float а必И = 0.5F;
   private static final float а必9 = 0.5F;
   private static final float а必к = 255.0F;
   private static final String а必衣 = new String("holeEspVertices");
   private static final Direction[] З = Direction.values();

   private void Б(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, int var6) {
      Vector4f var7 = ColorUtils.normalizedArgb(var6);
      float sx = var3 * 0.5F;
      float sxx = var4 * 0.5F;
      float sxxx = var5 * 0.5F;
      this.М(var1, var2, -sx, -sxx, sxxx, -sx, sxx, sxxx, sx, sxx, sxxx, sx, -sxx, sxxx, var7);
      this.М(var1, var2, sx, -sxx, -sxxx, sx, sxx, -sxxx, -sx, sxx, -sxxx, -sx, -sxx, -sxxx, var7);
      this.М(var1, var2, -sx, sxx, sxxx, -sx, sxx, -sxxx, sx, sxx, -sxxx, sx, sxx, sxxx, var7);
      this.М(var1, var2, -sx, -sxx, -sxxx, -sx, -sxx, sxxx, sx, -sxx, sxxx, sx, -sxx, -sxxx, var7);
      this.М(var1, var2, sx, -sxx, sxxx, sx, sxx, sxxx, sx, sxx, -sxxx, sx, -sxx, -sxxx, var7);
      this.М(var1, var2, -sx, -sxx, -sxxx, -sx, sxx, -sxxx, -sx, sxx, sxxx, -sx, -sxx, sxxx, var7);
   }

   private boolean Б(MutableBlockPos var1) {
      int var2 = var1.getX();
      int var3 = var1.getY();
      int var4 = var1.getZ();

      for (Direction var8 : З) {
         BlockState var9 = MC.level.getBlockState(var1.set(var2 + var8.getStepX(), var3 + var8.getStepY(), var4 + var8.getStepZ()));
         if (!var9.canBeReplaced() && !var9.getCollisionShape(MC.level, var1).isEmpty()) {
            var1.set(var2, var3, var4);
            return true;
         }
      }

      var1.set(var2, var3, var4);
      return false;
   }

   private int т(int var1, float var2) {
      return this.М(
         Math.round((float)Mth.lerpInt(var2, ColorUtils.red(var1), 255)),
         Math.round((float)Mth.lerpInt(var2, ColorUtils.green(var1), 255)),
         Math.round((float)Mth.lerpInt(var2, ColorUtils.blue(var1), 255)),
         255
      );
   }

   private void М(List<HoleESPModule.ScoredPosition> var1, float var2) {
      if (!var1.isEmpty()) {
         float var3 = 0.0F;
         float var4 = Float.NEGATIVE_INFINITY;

         for (HoleESPModule.ScoredPosition var6 : var1) {
            if (!(var6.score.selfDamage() >= var2 - 1.0F)) {
               var3 = Math.max(var3, var6.score.enemyDamage());
               var4 = Math.max(var4, var6.score.value());
            }
         }

         for (int var13 = 0; var13 < var1.size(); var13++) {
            HoleESPModule.ScoredPosition var14 = var1.get(var13);
            HoleESPModule.DamageAssessment var7 = var14.score;
            boolean var8 = var7.selfDamage() >= var2 - 1.0F;
            boolean var9 = var7.enemyDamage() < 1.0F;
            boolean var10;
            if (!var8 && !var9 && !(var3 <= 0.0F)) {
               boolean var11 = var7.enemyDamage() >= var3 * 0.55F;
               boolean var12 = var7.value() >= var4 * 0.5F || var7.enemyDamage() >= var7.selfDamage() * 0.75F;
               var10 = var11 && var12;
            } else {
               var10 = false;
            }

            var1.set(
               var13,
               new HoleESPModule.ScoredPosition(
                  var14.pos, var14.type, new HoleESPModule.DamageAssessment(var10, var7.value(), var7.enemyDamage(), var7.selfDamage())
               )
            );
         }
      }
   }

   private boolean method_39_411() {
      return InventoryActions.findLastItemSlot(Items.OBSIDIAN) == -1 && InventoryActions.findLastItemSlot(Items.END_CRYSTAL) == -1
         ? MC.player.getOffhandItem().is(Items.OBSIDIAN) || MC.player.getOffhandItem().is(Items.END_CRYSTAL)
         : true;
   }

   private void а(WorldRenderEvent var1) {
      if (!this.Е8.isEmpty() && MC.player != null && MC.level != null && MC.gameRenderer != null) {
         PoseStack var2 = var1.getPoseStack();
         Vec3 var3 = MC.gameRenderer.mainCamera().position();
         BufferBuilder var4 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);

         for (HoleESPModule.PlacementCandidate var6 : this.Е8) {
            float var7;
            float var8;
            float var9;
            float var10;
            float var11;
            float var12;
            if (var6.type == HoleESPModule.CandidateKind.OBSIDIAN) {
               var7 = (float)var6.pos.getX() + 0.05F;
               var8 = (float)var6.pos.getY();
               var9 = (float)var6.pos.getZ() + 0.05F;
               var10 = (float)var6.pos.getX() + 0.95F;
               var11 = (float)var6.pos.getY() + 0.95F;
               var12 = (float)var6.pos.getZ() + 0.95F;
            } else {
               var7 = (float)var6.pos.getX() + 0.08F;
               var8 = (float)var6.pos.getY() + 0.92F;
               var9 = (float)var6.pos.getZ() + 0.08F;
               var10 = (float)var6.pos.getX() + 0.92F;
               var11 = (float)var6.pos.getY() + 1.12F;
               var12 = (float)var6.pos.getZ() + 0.92F;
            }

            float var13 = var10 - var7;
            float var14 = var11 - var8;
            float var15 = var12 - var9;
            float var16 = (var7 + var10) * 0.5F - (float)var3.x;
            float var17 = (var8 + var11) * 0.5F - (float)var3.y;
            float var18 = (var9 + var12) * 0.5F - (float)var3.z;
            int var19 = var6.favorable ? this.positiveSetting.getValue() : this.negativeSetting.getValue();
            float var20 = var6.type == HoleESPModule.CandidateKind.OBSIDIAN ? 0.4F : 0.32F;
            int var21 = this.Ю(this.т(var19, 0.08F), var20);
            int var22 = this.Ю(this.т(var19, 0.35F), 0.88F);
            var2.pushPose();
            var2.translate(var16, var17, var18);
            Matrix4f var23 = var2.last().pose();
            this.Б(var4, var23, var13, var14, var15, var21);
            this.М(var4, var23, var13, var14, var15, var22);
            var2.popPose();
         }

         this.Б(var4);
      }
   }

   private List<LivingEntity> method_37__List_1wvunsu() {
      ArrayList<LivingEntity> var1 = new ArrayList<>(4);
      ArrayList<LivingEntity> var2 = new ArrayList<>(2);
      float var3 = this.radiusSetting.getValue() + 2.0F;

      for (Player var5 : MC.level.players()) {
         if (var5 != MC.player
            && var5.isAlive()
            && !var5.isSpectator()
            && !DimasikClient.getInstance().getManagers().getModules().getAntiBot().Е2.contains(var5)
            && !(var5.distanceTo(MC.player) > var3)) {
            if (DimasikClient.getInstance().getManagers().getFriends().containsName(var5.getName().getString())) {
               var2.add(var5);
            } else {
               var1.add(var5);
            }
         }
      }

      List<LivingEntity> var6 = var1.isEmpty() ? var2 : var1;
      var6.sort(Comparator.comparingDouble(var0 -> var0.distanceToSqr(MC.player)));
      return var6.size() > 2 ? var6.subList(0, 2) : var6;
   }

   private boolean М(MutableBlockPos var1) {
      int var2 = var1.getX();
      int var3 = var1.getY();
      int var4 = var1.getZ();
      boolean var5 = this.method_36(MC.level.getBlockState(var1.set(var2 + 1, var3, var4)))
         || this.method_36(MC.level.getBlockState(var1.set(var2 - 1, var3, var4)))
         || this.method_36(MC.level.getBlockState(var1.set(var2, var3, var4 + 1)))
         || this.method_36(MC.level.getBlockState(var1.set(var2, var3, var4 - 1)))
         || this.method_36(MC.level.getBlockState(var1.set(var2, var3 - 1, var4)));
      var1.set(var2, var3, var4);
      return var5;
   }

   private void Б(BufferBuilder var1) {
      MeshData var2 = var1.build();
      if (var2 != null) {
         GpuBuffer var3 = null;

         try {
            DrawState var4 = var2.drawState();
            int var5 = var4.indexCount();
            if (var5 <= 0) {
               return;
            }

            AutoStorageIndexBuffer var6 = RenderSystem.getSequentialBuffer(var4.primitiveTopology());
            GpuBuffer var7 = var6.getBuffer(var5);
            IndexType var8 = var6.type();
            var3 = RenderSystem.getDevice().createBuffer(() -> а必衣, 32, var2.vertexBuffer());
            CommandEncoder var9 = RenderSystem.getDevice().createCommandEncoder();
            RenderTarget var10 = MC.gameRenderer.mainRenderTarget();
            RenderPass var11 = var9.createRenderPass(
               () -> а必3, var10.getColorTextureView(), Optional.empty(), var10.getDepthTextureView(), OptionalDouble.empty()
            );

            try {
               RenderSystem.bindDefaultUniforms(var11);
               var11.setPipeline(this.ЕМ);
               var11.setVertexBuffer(0, var3.slice());
               var11.setIndexBuffer(var7, var8);
               var11.drawIndexed(var5, 1, 0, 0, 0);
            } catch (Throwable var19) {
               if (var11 != null) {
                  try {
                     var11.close();
                  } catch (Throwable var18) {
                     var19.addSuppressed(var18);
                  }
               }

               throw var19;
            }

            if (var11 != null) {
               var11.close();
            }
         } finally {
            if (var3 != null) {
               var3.close();
            }

            var2.close();
         }
      }
   }

   private int М(int var1, int var2, int var3, int var4) {
      return var4 << 24 | var1 << 16 | var2 << 8 | var3;
   }

   private void М(
      BlockPos var1,
      int var2,
      int var3,
      Vec3 var4,
      double var5,
      Set<Long> var7,
      List<HoleESPModule.CrystalPosition> var8,
      List<HoleESPModule.CrystalPosition> var9,
      MutableBlockPos var10,
      MutableBlockPos var11
   ) {
      for (int var12 = -var2; var12 <= var2; var12++) {
         for (int var13 = -var3; var13 <= var3; var13++) {
            for (int var14 = -var2; var14 <= var2; var14++) {
               var10.set(var1.getX() + var12, var1.getY() + var13, var1.getZ() + var14);
               long var15 = BlockPos.asLong(var10.getX(), var10.getY(), var10.getZ());
               if (var7.add(var15)) {
                  double var17 = (double)var10.getX() + 0.5;
                  double var19 = (double)var10.getY() + 1.0;
                  double var21 = (double)var10.getZ() + 0.5;
                  if (!(var4.distanceToSqr(var17, var19, var21) > var5)) {
                     BlockState var23 = MC.level.getBlockState(var10);
                     var11.set(var10.getX(), var10.getY() + 1, var10.getZ());
                     if (this.method_36(var23)) {
                        if (MC.level.isEmptyBlock(var11)) {
                           var8.add(new HoleESPModule.CrystalPosition(var10.immutable(), new Vec3(var17, var19, var21)));
                        }
                     } else if (var23.canBeReplaced() && MC.level.isEmptyBlock(var11) && this.М(var10) && this.Б(var10)) {
                        var9.add(new HoleESPModule.CrystalPosition(var10.immutable(), new Vec3(var17, var19, var21)));
                     }
                  }
               }
            }
         }
      }
   }

   private List<HoleESPModule.ScoredPosition> М(List<HoleESPModule.CrystalPosition> var1, HoleESPModule.CandidateKind var2, List<LivingEntity> var3, int var4) {
      ArrayList var5 = new ArrayList(Math.min(var1.size(), var4));
      int var6 = Math.min(var1.size(), var4);

      for (int var7 = 0; var7 < var6; var7++) {
         HoleESPModule.CrystalPosition var8 = var1.get(var7);
         var5.add(new HoleESPModule.ScoredPosition(var8.pos, var2, this.М(var8.crystalCenter, var3)));
      }

      return var5;
   }

   private int Ю(int var1, float var2) {
      return this.М(ColorUtils.red(var1), ColorUtils.green(var1), ColorUtils.blue(var1), Math.round(255.0F * Mth.clamp(var2, 0.0F, 1.0F)));
   }

   private void 衣O(PlayerTickEvent var1) {
      if (MC.player == null || MC.level == null) {
         this.Е8.clear();
      } else if (!this.method_39_411()) {
         this.Е8.clear();
      } else if (++this.必О % 5 == 0) {
         List<LivingEntity> var2 = this.method_37__List_1wvunsu();
         LivingEntity var3 = var2.isEmpty() ? null : var2.getFirst();
         BlockPos var4 = MC.player.blockPosition();
         int var5 = Math.min(Math.round(this.radiusSetting.getValue()), 16);
         double var6 = (double)(this.radiusSetting.getValue() * this.radiusSetting.getValue());
         Vec3 var8 = MC.player.getEyePosition();
         float var9 = EntityHealthUtils.getHealth(MC.player);
         ArrayList<HoleESPModule.CrystalPosition> var10 = new ArrayList<>();
         ArrayList<HoleESPModule.CrystalPosition> var11 = new ArrayList<>();
         HashSet var12 = new HashSet();
         MutableBlockPos var13 = new MutableBlockPos();
         MutableBlockPos var14 = new MutableBlockPos();
         this.М(var4, var5, 3, var8, var6, var12, var10, var11, var13, var14);
         if (var3 != null) {
            this.М(var3.blockPosition(), 5, 2, var8, var6, var12, var10, var11, var13, var14);
         }

         Vec3 var15 = var3 != null ? var3.position() : MC.player.position();
         var10.sort(Comparator.comparingDouble(var1x -> var15.distanceToSqr(var1x.crystalCenter)));
         var11.sort(Comparator.comparingDouble(var1x -> var15.distanceToSqr(var1x.crystalCenter)));
         List<HoleESPModule.ScoredPosition> var16 = this.М(var10, HoleESPModule.CandidateKind.CRYSTAL, var2, 48);
         List<HoleESPModule.ScoredPosition> var17 = this.М(var11, HoleESPModule.CandidateKind.OBSIDIAN, var2, 24);
         this.М(var16, var9);
         this.М(var17, var9);
         var16.sort(
            Comparator.<HoleESPModule.ScoredPosition, Boolean>comparing(var0 -> !var0.score.favorable())
               .thenComparing(var0 -> -var0.score.enemyDamage())
               .thenComparing(var0 -> -var0.score.value())
         );
         var17.sort(Comparator.<HoleESPModule.ScoredPosition, Float>comparing(var0 -> -var0.score.enemyDamage()).thenComparing(var0 -> -var0.score.value()));
         ArrayList var18 = new ArrayList();
         HashSet var19 = new HashSet();
         int var20 = Math.round(this.holeCountSetting.getValue());

         for (HoleESPModule.ScoredPosition var22 : var16) {
            if (var18.size() >= var20) {
               break;
            }

            if (var19.add(var22.pos)) {
               var18.add(new HoleESPModule.PlacementCandidate(var22.pos, HoleESPModule.CandidateKind.CRYSTAL, var22.score.favorable()));
            }
         }

         int var25 = Math.round(this.obsidianHoleCountSetting.getValue());
         int var26 = 0;

         for (HoleESPModule.ScoredPosition var24 : var17) {
            if (var26 >= var25) {
               break;
            }

            if (var19.add(var24.pos)) {
               var18.add(new HoleESPModule.PlacementCandidate(var24.pos, HoleESPModule.CandidateKind.OBSIDIAN, var24.score.favorable()));
               var26++;
            }
         }

         this.Е8.clear();
         this.Е8.addAll(var18);
      }
   }

   private boolean method_36(BlockState var1) {
      return var1.is(Blocks.OBSIDIAN) || var1.is(Blocks.BEDROCK);
   }

   public HoleESPModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.holeCountSetting = new SliderSetting(а必Ж, 20.0F, 1.0F, 64.0F).withStep(1.0F);
      this.radiusSetting = new SliderSetting(а必Ф, 12.0F, 4.0F, 24.0F).withStep(1.0F);
      this.positiveSetting = new ColorSetting(а必O, false, -14090476);
      this.negativeSetting = new ColorSetting(а必Ч, false, -55256);
      this.obsidianHoleCountSetting = new SliderSetting(а必ж, 2.0F, 1.0F, 3.0F).withStep(1.0F);
      this.Е8 = new ArrayList<>();
      this.ЕМ = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(а必7)
         .withVertexShader(ResourceIdentifiers.core(а必l))
         .withFragmentShader(ResourceIdentifiers.core(а必о))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build();
      this.playerTickEventListener = this::衣O;
      this.worldRenderEventListener = this::а;
      this.addSettings(new Setting[]{this.holeCountSetting, this.radiusSetting, this.positiveSetting, this.negativeSetting, this.obsidianHoleCountSetting});
   }

   @Override
   public void onDisable() {
      this.Е8.clear();
      this.必О = 0;
   }

   private void М(
      BufferBuilder var1,
      Matrix4f var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      Vector4f var15
   ) {
      this.М(var1, var2, var3, var4, var5, var15);
      this.М(var1, var2, var6, var7, var8, var15);
      this.М(var1, var2, var9, var10, var11, var15);
      this.М(var1, var2, var12, var13, var14, var15);
   }

   private void Б(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      this.Б(var1, new Matrix4f(var2).translate(var3, var4, var5), var6, var7, var8, var9);
   }

   private HoleESPModule.DamageAssessment М(Vec3 var1, List<LivingEntity> var2) {
      float var3 = CrystalCombatMath.getExplosionDamage(var1, MC.player);
      float var4 = 0.0F;
      int var5 = Math.min(var2.size(), 2);

      for (int var6 = 0; var6 < var5; var6++) {
         var4 = Math.max(var4, CrystalCombatMath.getExplosionDamage(var1, (Entity)var2.get(var6)));
      }

      return new HoleESPModule.DamageAssessment(false, var4 - var3 * 0.85F, var4, var3);
   }

   private void М(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, int var6) {
      float var7 = var3 * 0.5F;
      float var8 = var4 * 0.5F;
      float var9 = var5 * 0.5F;
      float var10 = Mth.clamp(Math.min(var3, var5) * 0.03F, 0.003F, 0.01F);

      for (byte var11 = -1; var11 <= 1; var11 = (byte)(var11 + 2)) {
         for (byte var12 = -1; var12 <= 1; var12 = (byte)(var12 + 2)) {
            this.Б(var1, var2, 0.0F, (float)var11 * var8, (float)var12 * var9, var3 + var10, var10, var10, var6);
         }
      }

      for (byte var13 = -1; var13 <= 1; var13 = (byte)(var13 + 2)) {
         for (byte var15 = -1; var15 <= 1; var15 = (byte)(var15 + 2)) {
            this.Б(var1, var2, (float)var13 * var7, 0.0F, (float)var15 * var9, var10, var4 + var10, var10, var6);
         }
      }

      for (byte var14 = -1; var14 <= 1; var14 = (byte)(var14 + 2)) {
         for (byte var16 = -1; var16 <= 1; var16 = (byte)(var16 + 2)) {
            this.Б(var1, var2, (float)var14 * var7, (float)var16 * var8, 0.0F, var10, var10, var5 + var10, var6);
         }
      }
   }

   private void М(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, Vector4f var6) {
      var1.addVertex(var2, var3, var4, var5).setUv(0.0F, 0.0F).setColor(var6.x, var6.y, var6.z, var6.w);
   }

   private static enum CandidateKind {
      CRYSTAL,
      OBSIDIAN;
   }

   private static record CrystalPosition(BlockPos pos, Vec3 crystalCenter) {
   }

   private static record DamageAssessment(boolean favorable, float value, float enemyDamage, float selfDamage) {
   }

   private static record PlacementCandidate(BlockPos pos, HoleESPModule.CandidateKind type, boolean favorable) {
   }

   private static record ScoredPosition(BlockPos pos, HoleESPModule.CandidateKind type, HoleESPModule.DamageAssessment score) {
   }
}
