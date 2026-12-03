package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.piston.PistonBaseBlock;
import net.minecraft.world.level.block.piston.PistonHeadBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public final class TrapIndicatorModule extends Module {
   private static final String MODULE_NAME = new String("TrapIndicator");
   private static final int НИ = 3;
   private static final int Н9 = 0;
   private static final int Нк = 0;
   private static final int Н3 = 0;
   private final ModeSetting areaSetting;
   private final SliderSetting radiusSetting;
   private final SliderSetting thresholdSetting;
   private final MultiToggleSetting searchSetting;
   private final BooleanSetting markerSetting;
   private final BooleanSetting gpsPointerSetting;
   private final SliderSetting pointerSizeSetting;
   private final BooleanSetting ignoreHologramsSetting;
   private final Map<Long, TrapIndicatorModule.ScanCell> я;
   private final List<TrapIndicatorModule.ScoredTrap> М;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private ClientLevel х;
   private TrapIndicatorModule.ChunkScanner З;
   private int Н衣;
   private int НХ;
   private int Н1;
   private int Нн;
   private static final String MODULE_DESCRIPTION = new String("Указывает направление на трапки рядом");
   private static final String а9O = new String("Область");
   private static final String а9Т = new String("Радиус");
   private static final String а9Ч = new String("Чанк");
   private static final String а9в = new String("Радиус");
   private static final String а9l = new String("Порог");
   private static final float а9ж = 50.0F;
   private static final float а9щ = 16.0F;
   private static final float а97 = 80.0F;
   private static final String а9Я = new String("Искать");
   private static final float а9о = 20.0F;
   private static final float а9Ъ = 8.0F;
   private static final float а9й = 80.0F;
   private static final String а9Ц = new String("Стойки");
   private static final String а94 = new String("Поршни");
   private static final String а9я = new String("Верстаки");
   private static final String а95 = new String("Ворота");
   private static final String а9э = new String("Метка");
   private static final String а92 = new String("GPS-указатель");
   private static final String а96 = new String("Размер указателя");
   private static final String а9м = new String("Игнор. голограммы");
   private static final float а98 = 5.0F;
   private static final float а9ю = 0.1F;
   private static final String а9е = new String("TRAP");
   private static final int а9ь = Integer.MIN_VALUE;
   private static final int а9и = Integer.MIN_VALUE;
   private static final String а9М = new String("Трапка");
   private static final String а9I = new String("Трапка");
   private static final float а9ч = 16.0F;
   private static final float а9п = 12.0F;
   private static final float а9Ы = 12.0F;
   private static final float а9诶 = 16.0F;
   private static final float а9Б = 32.0F;
   private static final float а9西 = 0.5F;
   private static final float а9К = 0.5F;
   private static final float а9弟 = 10.0F;
   private static final float а9О = 16.0F;
   private static final float а9В = 11.0F;
   private static final float а9Ь = 13.0F;
   private static final float а9У = 9.0F;
   private static final double а9б = 255.0;
   private static final float а9С = 12.0F;
   private static final float а9д = 11.0F;
   private static final float а9И = 0.5F;
   private static final float а99 = 90.0F;
   private static final float а9к = 0.5F;
   private static final float а93 = 0.5F;
   private static final float а9衣 = 60.0F;
   private static final float а9Х = 60.0F;
   private static final float а91 = 30.0F;
   private static final float а9н = -1.0F;
   private static final float а9_ = 0.5F;
   private static final float а90 = 0.5F;
   private static final float а9у = 6.0F;
   private static final String акЗ = new String("Чанк");
   private static final float а9ы = 0.5F;
   private static final float а9ш = 14.0F;
   private static final float а9ц = 0.5F;
   private static final float акЕ = 6.0F;
   private static final String акН = new String("Поршни");
   private static final String акЩ = new String("Верстаки");
   private static final String ака = new String("Ворота");
   private static final String акл = new String("Стойки");
   private static final int акс = 70000;
   private static final int акх = 70000;
   private static final double ак必 = 0.5;
   private static final double акП = 0.5;
   private static final double акф = 0.5;
   private static final String акД = new String("Чанк");
   private static final String акШ = new String("Чанк");
   private static final String акР = new String("Чанк");
   private static final String акт = new String("Радиус");
   private static final long акз = 4294967295L;
   private static final int акр = Integer.MIN_VALUE;
   private static final int акГ = Integer.MIN_VALUE;
   private static final String акА = new String("hud/arrow");
   private static final Identifier р = ResourceIdentifiers.image(акА);

   private void н(BlockPos var1, int var2) {
      if (MC.level != null) {
         int var3;
         int sx;
         int sxx;
         int sxxx;
         if (this.areaSetting.is(акЗ)) {
            var3 = var1.getX() >> 4 << 4;
            sxx = var1.getZ() >> 4 << 4;
            sx = var3 + 15;
            sxxx = sxx + 15;
         } else {
            var3 = var1.getX() - var2;
            sx = var1.getX() + var2;
            sxx = var1.getZ() - var2;
            sxxx = var1.getZ() + var2;
         }

         int sxxxx = Math.max(MC.level.getMinY(), var1.getY() - var2);
         int sxxxxx = Math.min(MC.level.getMaxY(), var1.getY() + var2);
         List sxxxxxx = new ArrayList();

         for (int sxxxxxxx = var3 >> 4; sxxxxxxx <= sx >> 4; sxxxxxxx++) {
            for (int sxxxxxxxx = sxx >> 4; sxxxxxxxx <= sxxx >> 4; sxxxxxxxx++) {
               sxxxxxx.add(new ChunkPos(sxxxxxxx, sxxxxxxxx));
            }
         }

         this.З = new TrapIndicatorModule.ChunkScanner(sxxxxxx, var3, sxxxx, sxx, sx, sxxxxx, sxxx);
         this.Нн = 0;
      }
   }

   private static boolean O(Block var0) {
      return var0 instanceof PistonBaseBlock || var0 instanceof PistonHeadBlock || var0 == Blocks.MOVING_PISTON;
   }

   private void ц(HudRenderEvent var1) {
      if (var1.getGraphics() != null && MC.player != null && MC.level != null && !this.М.isEmpty()) {
         float var2 = MC.gameRenderer.mainCamera().yRot();
         float var3 = MC.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Vec3 var4 = new Vec3(
            Mth.lerp((double)var3, MC.player.xOld, MC.player.getX()),
            Mth.lerp((double)var3, MC.player.yOld, MC.player.getY()),
            Mth.lerp((double)var3, MC.player.zOld, MC.player.getZ())
         );
         GuiRenderContext.setMatrix(new Matrix4f());

         for (TrapIndicatorModule.ScoredTrap var6 : this.М) {
            if (this.gpsPointerSetting.getValue()) {
               this.н(var6, var4, var2);
            }

            Vector2f var7 = ScreenProjection.projectToScreen(var6.pos);
            if (var7 != null && this.markerSetting.getValue()) {
               this.н(var7, var6, var4);
            }
         }
      }
   }

   private int method_417__int() {
      return this.areaSetting.is(акР) ? 16 : Math.round(this.radiusSetting.getValue());
   }

   private void н(TrapIndicatorModule.ScoredTrap var1, Vec3 var2, float var3) {
      double var4 = var1.pos.x - var2.x;
      double var6 = var1.pos.z - var2.z;
      int var8 = (int)Math.round(Math.sqrt(var4 * var4 + var6 * var6));
      float var9 = Mth.wrapDegrees((float)Math.toDegrees(Math.atan2(var6, var4)) - var3 - 90.0F);
      float var10 = this.pointerSizeSetting.getValue();
      float var11 = (float)MC.getWindow().getScreenWidth() * 0.5F;
      float var12 = (float)MC.getWindow().getScreenHeight() * 0.5F;
      float var13 = var11 + 60.0F * var10 * (float)Math.sin(Math.toRadians((double)var9));
      float var14 = var12 - 60.0F * var10 * (float)Math.cos(Math.toRadians((double)var9));
      float var15 = 30.0F * var10;
      int var16 = ThemeEditor.Я(ThemeColorRole.MAIN);
      Matrix4f var17 = GuiRenderContext.getMatrix();
      float var18 = -1.0F + var13 * 2.0F / (float)MC.getWindow().getScreenWidth();
      float var19 = 1.0F - var14 * 2.0F / (float)MC.getWindow().getScreenHeight();
      float var20 = (float)MC.getWindow().getScreenWidth() / (float)MC.getWindow().getScreenHeight();
      var17.translate(var18, var19, 0.0F)
         .scale(1.0F, var20, 1.0F)
         .rotateZ((float)(-Math.toRadians((double)var9)))
         .scale(1.0F, 1.0F / var20, 1.0F)
         .translate(-var18, -var19, 0.0F);
      GuiRenderContext.drawTexture(var13 - var15 * 0.5F, var14 - var15 * 0.5F, var15 + 1.0F, var15 + 1.0F, new Vector4f(0.0F), new Vector4i(var16), р);
      GuiRenderContext.setMatrix(new Matrix4f());
      int var21 = Math.max(1, Math.round(6.0F * var10));
      String var22 = а9I;
      String var23 = var8 + "m";
      float var24 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var22, var21);
      float var25 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var23, var21);
      GuiRenderContext.drawText(SdfFonts.medium(), var22, var13 - var24 * 0.5F, var14 - 14.0F * var10, var21, -1);
      GuiRenderContext.drawText(SdfFonts.medium(), var23, var13 - var25 * 0.5F, var14 + 6.0F * var10, var21, -1);
   }

   private void н(Vector2f var1, TrapIndicatorModule.ScoredTrap var2, Vec3 var3) {
      String var4 = а9е;
      String var5 = а9М;
      String var6 = Math.round(var3.distanceTo(var2.pos)) + "m";
      float var7 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var4, 10);
      float var8 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var5, 13);
      float var9 = GuiRenderContext.getTextWidth(SdfFonts.regular(), var6, 11);
      float var10 = 16.0F + var7 + 12.0F + var8 + 12.0F + var9 + 16.0F;
      float var11 = 32.0F;
      float var12 = var1.x - var10 * 0.5F;
      float var13 = var1.y - var11 * 0.5F;
      GuiRenderContext.drawPanel(var12, var13, var10, var11, 10.0F);
      float var14 = var12 + 16.0F;
      int var15 = ThemeEditor.Я(ThemeColorRole.MAIN);
      GuiRenderContext.drawText(SdfFonts.medium(), var4, var14, var13 + 11.0F, 11, var15);
      float var16 = var14 + var7 + 13.0F;
      GuiRenderContext.drawText(SdfFonts.medium(), var5, var16, var13 + 9.0F, 13, ColorUtils.packArgb(235, 239, 247, 255.0));
      GuiRenderContext.drawText(SdfFonts.regular(), var6, var16 + var8 + 12.0F, var13 + 11.0F, 11, ColorUtils.withOpacity(var15, 0.5F));
   }

   private static long н(Map<Long, Long> var0, long var1) {
      long var3 = var0.getOrDefault(var1, var1);
      if (var3 != var1) {
         var3 = н(var0, var3);
         var0.put(var1, var3);
      }

      return var3;
   }

   private void е(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null) {
         if (this.х != MC.level) {
            this.Мл();
            this.х = MC.level;
         }

         int var2 = this.method_417__int();
         BlockPos var3 = MC.player.blockPosition();
         int var4 = var3.getX() >> 4;
         int var5 = var3.getZ() >> 4;
         boolean var6 = var4 != this.Н衣 || var5 != this.НХ || var2 != this.Н1;
         if (var6) {
            this.Н衣 = var4;
            this.НХ = var5;
            this.Н1 = var2;
            this.н(var3, var2);
         }

         this.МВ();
         if (this.З == null && ++this.Нн >= 40) {
            this.н(var3, var2);
         }

         this.O(var3, var2);
      } else {
         this.Мл();
      }
   }

   public TrapIndicatorModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.areaSetting = new ModeSetting(а9O, new SettingOption(а9Т), new SettingOption(а9Ч));
      this.radiusSetting = new SliderSetting(а9в, 50.0F, 16.0F, 80.0F).withStep(1.0F).visibleWhen(() -> this.areaSetting.is(акт));
      this.thresholdSetting = new SliderSetting(а9l, 20.0F, 8.0F, 80.0F).withStep(1.0F);
      this.searchSetting = new MultiToggleSetting(
         а9Я, new SettingOption(а9Ц, true), new SettingOption(а94, true), new SettingOption(а9я, true), new SettingOption(а95, true)
      );
      this.markerSetting = new BooleanSetting(а9э, true);
      this.gpsPointerSetting = new BooleanSetting(а92, true);
      this.pointerSizeSetting = new SliderSetting(а96, 2.0F, 1.0F, 5.0F).withStep(0.1F).visibleWhen(this.gpsPointerSetting::getValue);
      this.ignoreHologramsSetting = new BooleanSetting(а9м, true);
      this.я = new HashMap<>();
      this.М = new ArrayList<>();
      this.playerTickEventListener = this::е;
      this.hudRenderEventListener = this::ц;
      this.Н衣 = Integer.MIN_VALUE;
      this.НХ = Integer.MIN_VALUE;
      this.Н1 = -1;
      this.addSettings(
         new Setting[]{
            this.areaSetting,
            this.radiusSetting,
            this.thresholdSetting,
            this.searchSetting,
            this.markerSetting,
            this.gpsPointerSetting,
            this.pointerSizeSetting,
            this.ignoreHologramsSetting
         }
      );
   }

   @Override
   public void onEnable() {
      this.Мл();
   }

   private void МВ() {
      if (this.З != null && MC.level != null) {
         boolean var1 = this.searchSetting.isSelected(акН);
         boolean var2 = this.searchSetting.isSelected(акЩ);
         boolean var3 = this.searchSetting.isSelected(ака);
         int var4 = 0;

         while (var4 < 70000 && this.З.сщ < this.З.ЕП.size()) {
            ChunkPos var5 = this.З.ЕП.get(this.З.сщ);
            if (!MC.level.hasChunk(var5.x(), var5.z())) {
               this.З.сщ++;
               this.З.с7 = 0;
               this.З.сl = 0;
            } else {
               LevelChunk var6 = (LevelChunk)MC.level.getChunk(var5.x(), var5.z(), ChunkStatus.FULL, false);
               if (var6 == null) {
                  this.З.сщ++;
                  this.З.с7 = 0;
                  this.З.сl = 0;
               } else {
                  LevelChunkSection[] var7 = var6.getSections();
                  if (this.З.с7 >= var7.length) {
                     this.З.сщ++;
                     this.З.с7 = 0;
                     this.З.сl = 0;
                  } else {
                     LevelChunkSection var8 = var7[this.З.с7];
                     int var9 = MC.level.getSectionYFromSectionIndex(this.З.с7) << 4;
                     if (var8 != null && !var8.hasOnlyAir() && var9 <= this.З.св && var9 + 15 >= this.З.сO) {
                        int var10 = var5.x() << 4;
                        int var11 = var5.z() << 4;

                        while (var4 < 70000 && this.З.сl < 4096) {
                           int var12 = this.З.сl++;
                           var4++;
                           int var13 = var12 & 15;
                           int var14 = var12 >> 4 & 15;
                           int var15 = var12 >> 8;
                           int var16 = var10 + var13;
                           int var17 = var9 + var15;
                           int var18 = var11 + var14;
                           if (var16 >= this.З.сЛ && var16 <= this.З.сЧ && var17 >= this.З.сO && var17 <= this.З.св && var18 >= this.З.сТ && var18 <= this.З.сж
                              )
                            {
                              BlockState var19 = var8.getBlockState(var13, var15, var14);
                              if (!var19.isAir()) {
                                 TrapIndicatorModule.TrapKind var20 = н(var19.getBlock(), var1, var2, var3);
                                 if (var20 != null) {
                                    this.З
                                       .ЕЙ
                                       .computeIfAbsent(н(var16, var18), var0 -> new TrapIndicatorModule.ScanCell())
                                       .Т((double)var16 + 0.5, (double)var17 + 0.5, (double)var18 + 0.5, var20);
                                 }
                              }
                           }
                        }

                        if (this.З.сl >= 4096) {
                           this.З.с7++;
                           this.З.сl = 0;
                        }
                     } else {
                        this.З.с7++;
                        this.З.сl = 0;
                     }
                  }
               }
            }
         }

         if (this.З.сщ >= this.З.ЕП.size()) {
            this.я.clear();
            this.я.putAll(this.З.ЕЙ);
            this.З = null;
            this.Нн = 0;
         }
      }
   }

   private void н(Map<Long, TrapIndicatorModule.ScanCell> var1, BlockPos var2, int var3) {
      if (this.searchSetting.isSelected(акл) && MC.level != null && MC.player != null) {
         int var4 = Math.max(MC.level.getMinY(), var2.getY() - var3);
         int var5 = Math.min(MC.level.getMaxY(), var2.getY() + var3);
         AABB var6;
         if (this.areaSetting.is(акД)) {
            int var7 = var2.getX() >> 4 << 4;
            int var8 = var2.getZ() >> 4 << 4;
            var6 = new AABB((double)var7, (double)var4, (double)var8, (double)(var7 + 16), (double)(var5 + 1), (double)(var8 + 16));
         } else {
            var6 = MC.player.getBoundingBox().inflate((double)var3);
         }

         boolean var13 = this.ignoreHologramsSetting.getValue();
         double var14 = (double)var3 * (double)var3;

         for (ArmorStand var11 : MC.level.getEntitiesOfClass(ArmorStand.class, var6, var0 -> true)) {
            if (var11.isAlive()
               && (!var13 || var11.getCustomName() == null)
               && (
                  this.areaSetting.is(акШ)
                     ? var11.getBlockX() >> 4 == var2.getX() >> 4 && var11.getBlockZ() >> 4 == var2.getZ() >> 4
                     : !(var11.distanceToSqr(MC.player) > var14)
               )) {
               Vec3 var12 = var11.position();
               var1.computeIfAbsent(н(var11.getBlockX(), var11.getBlockZ()), var0 -> new TrapIndicatorModule.ScanCell())
                  .Т(var12.x, var12.y, var12.z, TrapIndicatorModule.TrapKind.STAND);
            }
         }
      }
   }

   private static void н(Map<Long, Long> var0, long var1, long var3) {
      if (var0.containsKey(var3)) {
         long var5 = н(var0, var1);
         long var7 = н(var0, var3);
         if (var5 != var7) {
            var0.put(var5, var7);
         }
      }
   }

   private void Мл() {
      this.я.clear();
      this.М.clear();
      this.З = null;
      this.х = null;
      this.Н衣 = Integer.MIN_VALUE;
      this.НХ = Integer.MIN_VALUE;
      this.Н1 = -1;
      this.Нн = 0;
   }

   private void O(BlockPos var1, int var2) {
      this.М.clear();
      HashMap<Long, TrapIndicatorModule.ScanCell> var3 = new HashMap<>(this.я.size() + 8);

      for (Entry var5 : this.я.entrySet()) {
         var3.put((Long)var5.getKey(), ((TrapIndicatorModule.ScanCell)var5.getValue()).method_422__TrapIndicatorModule_YAh7hq9qlmTPeyjX_1212z6z());
      }

      this.н(var3, var1, var2);
      int var13 = Math.round(this.thresholdSetting.getValue());
      ArrayList<Long> var14 = new ArrayList<>();

      for (Entry<Long, TrapIndicatorModule.ScanCell> var7 : var3.entrySet()) {
         if (var7.getValue().Р(var13)) {
            var14.add(var7.getKey());
         }
      }

      if (!var14.isEmpty()) {
         HashMap<Long, Long> var15 = new HashMap<>();

         for (long var8 : var14) {
            var15.put(var8, var8);
         }

         for (long var19 : var14) {
            int var10 = (int)(var19 >> 32);
            int var11 = (int)var19;
            н(var15, var19, н(var10 + 1 << 3, var11 << 3));
            н(var15, var19, н(var10 - 1 << 3, var11 << 3));
            н(var15, var19, н(var10 << 3, var11 + 1 << 3));
            н(var15, var19, н(var10 << 3, var11 - 1 << 3));
         }

         HashMap<Long, TrapIndicatorModule.ScanCell> var18 = new HashMap<>();

         for (long var9 : var14) {
            long var25 = н(var15, var9);
            var18.computeIfAbsent(var25, var0 -> new TrapIndicatorModule.ScanCell()).Т(var3.get(var9));
         }

         Vec3 var21 = MC.player.position();
         ArrayList<TrapIndicatorModule.ScoredTrap> var22 = new ArrayList<>(var18.size());

         for (TrapIndicatorModule.ScanCell var26 : var18.values()) {
            var22.add(var26.method_422__TrapIndicatorModule_OUzY2dI5SuHyugnr_59l6zk());
         }

         var22.sort(Comparator.comparingDouble(var1x -> var1x.pos.distanceToSqr(var21)));
         int var24 = Math.min(4, var22.size());

         for (int var27 = 0; var27 < var24; var27++) {
            this.М.add(var22.get(var27));
         }
      }
   }

   private static long н(int var0, int var1) {
      return (long)(var0 >> 3) << 32 | (long)(var1 >> 3) & 4294967295L;
   }

   @Override
   public void onDisable() {
      this.Мл();
   }

   private static TrapIndicatorModule.TrapKind н(Block var0, boolean var1, boolean var2, boolean var3) {
      if (var1 && O(var0)) {
         return TrapIndicatorModule.TrapKind.PISTON;
      } else if (var2 && var0 == Blocks.CRAFTING_TABLE) {
         return TrapIndicatorModule.TrapKind.TABLE;
      } else {
         return var3 && var0 instanceof FenceGateBlock ? TrapIndicatorModule.TrapKind.GATE : null;
      }
   }

   private static final class ChunkScanner {
      private final List<ChunkPos> ЕП;
      private final Map<Long, TrapIndicatorModule.ScanCell> ЕЙ = new HashMap<>();
      private final int сЛ;
      private final int сO;
      private final int сТ;
      private final int сЧ;
      private final int св;
      private final int сж;
      private int сщ;
      private int с7;
      private int сl;

      private ChunkScanner(List<ChunkPos> var1, int var2, int var3, int var4, int var5, int var6, int var7) {
         this.ЕП = var1;
         this.сЛ = var2;
         this.сO = var3;
         this.сТ = var4;
         this.сЧ = var5;
         this.св = var6;
         this.сж = var7;
      }
   }

   private static final class ScanCell {
      private int лЩ;
      private int ла;
      private int лс;
      private int лх;
      private double Щl;
      private double Що;
      private double ЩЪ;
      private int л必;

      private void Т(double var1, double var3, double var5, TrapIndicatorModule.TrapKind var7) {
         switch (var7) {
            case STAND:
               this.лЩ++;
               break;
            case PISTON:
               this.ла++;
               break;
            case TABLE:
               this.лс++;
               break;
            case GATE:
               this.лх++;
         }

         this.Щl += var1;
         this.Що += var3;
         this.ЩЪ += var5;
         this.л必++;
      }

      private int Тц() {
         return this.лЩ * 3 + this.ла * 2 + this.лс * 2 + this.лх;
      }

      private boolean Р(int var1) {
         return this.л必 > 0 && this.Тц() >= var1 ? this.ла > 0 || this.лс > 0 || this.лЩ >= 4 : false;
      }

      private TrapIndicatorModule.ScanCell method_422__TrapIndicatorModule_YAh7hq9qlmTPeyjX_1212z6z() {
         TrapIndicatorModule.ScanCell var1 = new TrapIndicatorModule.ScanCell();
         var1.Т(this);
         return var1;
      }

      private void Т(TrapIndicatorModule.ScanCell var1) {
         if (var1 != null) {
            this.лЩ = this.лЩ + var1.лЩ;
            this.ла = this.ла + var1.ла;
            this.лс = this.лс + var1.лс;
            this.лх = this.лх + var1.лх;
            this.Щl = this.Щl + var1.Щl;
            this.Що = this.Що + var1.Що;
            this.ЩЪ = this.ЩЪ + var1.ЩЪ;
            this.л必 = this.л必 + var1.л必;
         }
      }

      private TrapIndicatorModule.ScoredTrap method_422__TrapIndicatorModule_OUzY2dI5SuHyugnr_59l6zk() {
         double var1 = this.л必 == 0 ? 1.0 : 1.0 / (double)this.л必;
         return new TrapIndicatorModule.ScoredTrap(new Vec3(this.Щl * var1, this.Що * var1, this.ЩЪ * var1), this.Тц());
      }
   }

   private static record ScoredTrap(Vec3 pos, int score) {
   }

   private static enum TrapKind {
      STAND,
      PISTON,
      TABLE,
      GATE;
   }
}
