package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import it.unimi.dsi.fastutil.objects.Object2DoubleArrayMap;
import it.unimi.dsi.fastutil.objects.Object2DoubleMap;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.PowderSnowBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class SimulatedPlayer implements MinecraftAccess {
   public static final double НЫ = 50.0;
   public final Player Р;
   public final SimulatedPlayer.InputState field_417__Q3NxbctGx0yEhrJI_wpawx1B7XwLqLAw1_1szsi9;
   public Vec3 п;
   public Vec3 Ы;
   public Vec3 诶;
   public AABB field_41d__AABB_1tphc4s;
   public float 必й;
   public float 必Я;
   public boolean Щц;
   public double Н诶;
   public int х衣;
   public boolean аЕ;
   public boolean аЗ;
   public boolean аН;
   public boolean аЩ;
   public boolean аа;
   public boolean ас;
   public boolean ах;
   public boolean а必;
   private final Object2DoubleMap<TagKey<Fluid>> field_417__Object2DoubleMap_133v96w;
   private final HashSet<TagKey<Fluid>> field_41d__HashSet_rsqvo;
   private int хХ = 0;
   private boolean аП = false;
   private Vec3 Б;
   private Vec3 西;
   private double НБ = 0.0;
   private static final double Н西 = 0.0;
   private static final double ьр = 50.0;
   private static final double ьГ = 1.0E-4;
   private static final double ьт = -70.0;
   private static final double ьА = 0.003;
   private static final double ьг = 0.003;
   private static final double ьЖ = 0.003;
   private static final float ьЭ = 0.98F;
   private static final float ьЙ = 0.98F;
   private static final double ьФ = -0.2;
   private static final double ьЮ = 0.085;
   private static final double ьъ = 0.06;
   private static final double ьЛ = 0.1;
   private static final double ьO = 0.08;
   private static final double ьТ = 0.01;
   private static final float ьЧ = 0.9F;
   private static final float ьв = 0.8F;
   private static final float ьж = 0.02F;
   private static final float ьщ = 0.5F;
   private static final float ь7 = 0.54600006F;
   private static final float ьl = 3.0F;
   private static final float ьо = 3.0F;
   private static final float ьЪ = 0.96F;
   private static final double ьй = 0.2;
   private static final double ьЯ = 0.8;
   private static final double ьЦ = 0.6;
   private static final double ь4 = 0.3;
   private static final float ья = 0.02F;
   private static final double ь5 = 0.5;
   private static final double ьэ = 0.8;
   private static final double ь2 = 0.5;
   private static final double ь6 = 0.5;
   private static final double ь8 = 4.0;
   private static final double ью = 0.6;
   private static final double ьм = 0.3;
   private static final double ьь = -0.5;
   private static final float ьи = (float) (Math.PI / 180.0);
   private static final double ье = 0.4;
   private static final double ьМ = -1.0;
   private static final double ьч = 0.75;
   private static final double ьп = -0.1;
   private static final double ьЫ = 0.04;
   private static final double ь诶 = 3.2;
   private static final double ьБ = 0.1;
   private static final double ь西 = 0.1;
   private static final double ьК = 0.99;
   private static final double ь弟 = 0.98;
   private static final double ьО = 0.99;
   private static final float ьВ = 0.91F;
   private static final float ьЬ = 0.91F;
   private static final double ьУ = 0.05;
   private static final double ьб = 0.2;
   private static final double ьС = -0.1;
   private static final double ьд = 0.98F;
   private static final double ьИ = 0.6;
   private static final double ь9 = 0.2;
   private static final double ьк = 1.0E-7;
   private static final float ь3 = (float) (Math.PI / 180.0);
   private static final float ь衣 = (float) (Math.PI / 180.0);
   private static final double ьХ = 16.0;
   private static final double ь1 = 32.0;
   private static final float ьн = 0.21600002F;
   private static final float ь_ = 0.02F;
   private static final float ь0 = 0.006F;
   private static final float ьу = 0.1F;
   private static final double ьI = 1.0E-7;
   private static final double ьы = 0.2;
   private static final double ьш = 0.2;
   private static final double ьц = -0.15F;
   private static final double иЕ = 0.15F;
   private static final double иЗ = -0.15F;
   private static final double иН = 0.15F;
   private static final double иЩ = -0.15F;
   private static final double иа = 0.05;
   private static final double ис = -0.5;
   private static final double их = -0.5;
   private static final double и必 = -0.5;
   private static final double иП = 0.5;
   private static final double иф = 0.5;
   private static final float ил = 0.42F;
   private static final float иД = 0.1F;
   private static final double иШ = 0.04F;
   private static final double иР = 0.5000001;
   private static final double из = 0.4;
   private static final double ир = 0.4;
   private static final double иГ = 0.014;
   private static final double ит = 0.11111111F;
   private static final double иА = 0.001;
   private static final double иг = 0.4;
   private static final double иЖ = 0.003;
   private static final double иЭ = 0.003;
   private static final double иЙ = 0.0045;
   private static final double иФ = 0.0045;
   private static final double иЮ = Math.PI;
   private static final double иъ = 180.0;
   private static final double иЛ = Math.PI;
   private static final double иO = 180.0;

   public int ЫЦ() {
      return this.хХ;
   }

   private static Vec3 В(Vec3 var0, Vec3 var1, double var2) {
      return new Vec3(var0.x + (var1.x - var0.x) * var2, var0.y + (var1.y - var0.y) * var2, var0.z + (var1.z - var0.z) * var2);
   }

   private Vec3 В(double var1, boolean var3, Vec3 var4) {
      return this.Р.isNoGravity() ? var4 : var4.add(0.0, -var1 / (var3 ? 16.0 : 32.0), 0.0);
   }

   private float ВЙ() {
      float var1 = 0.0F;
      Block var2 = this.В(this.Ч(this.п)).getBlock();
      if (var2 != null) {
         var1 = var2.getJumpFactor();
      }

      float var3 = 0.0F;
      Block var4 = this.В(this.method_441__BlockPos_8chxhf()).getBlock();
      if (var4 != null) {
         var3 = var4.getJumpFactor();
      }

      return var1 == 1.0F ? var3 : var1;
   }

   private Vec3 ч() {
      return this.Ч(this.必Я, this.必й);
   }

   private static Vec3 Ч(Vec3 var0, float var1, float var2) {
      double var3 = var0.lengthSqr();
      if (var3 < 1.0E-7) {
         return Vec3.ZERO;
      } else {
         Vec3 var5 = (var3 > 1.0 ? var0.normalize() : var0).scale((double)var1);
         float var6 = Mth.sin((double)(var2 * (float) (Math.PI / 180.0)));
         float var7 = Mth.cos((double)(var2 * (float) (Math.PI / 180.0)));
         return new Vec3(var5.x * (double)var7 - var5.z * (double)var6, var5.y, var5.z * (double)var7 + var5.x * (double)var6);
      }
   }

   private void method_412__void(TagKey<Fluid> var1) {
      this.诶 = this.诶.add(0.0, 0.04F, 0.0);
   }

   private void яО() {
      if (this.Р.getVehicle() instanceof Boat) {
         Boat var1 = (Boat)this.Р.getVehicle();
         if (!var1.isUnderWater()) {
            this.ас = false;
            return;
         }
      }

      if (this.В(FluidTags.WATER, 0.014)) {
         this.яю();
         this.ас = true;
      } else {
         this.ас = false;
      }
   }

   protected boolean с衣() {
      return this.field_417__Q3NxbctGx0yEhrJI_wpawx1B7XwLqLAw1_1szsi9.З.shift() || this.field_417__Q3NxbctGx0yEhrJI_wpawx1B7XwLqLAw1_1szsi9.Пш;
   }

   private MobEffectInstance method_412__MobEffectInstance_8ejp4p(Holder<MobEffect> var1) {
      MobEffectInstance var2 = this.Р.getEffect(var1);
      return var2 != null && var2.getDuration() >= this.хХ ? var2 : null;
   }

   public static SimulatedPlayer В(Player var0, Vec3 var1, long var2) {
      SimulatedPlayer var4 = В(var0, SimulatedPlayer.InputState.guessInput(var0), var1);
      var4.Д(var2);
      return var4;
   }

   private boolean В(TagKey<Fluid> var1, double var2) {
      if (this.с7()) {
         return false;
      } else {
         AABB var4 = this.field_41d__AABB_1tphc4s.deflate(0.001);
         int var5 = Mth.floor(var4.minX);
         int var6 = Mth.ceil(var4.maxX);
         int var7 = Mth.floor(var4.minY);
         int var8 = Mth.ceil(var4.maxY);
         int var9 = Mth.floor(var4.minZ);
         int var10 = Mth.ceil(var4.maxZ);
         double var11 = 0.0;
         boolean var13 = true;
         boolean var14 = false;
         Vec3 var15 = Vec3.ZERO;
         int var16 = 0;
         MutableBlockPos var17 = new MutableBlockPos();

         for (int var18 = var5; var18 < var6; var18++) {
            for (int var19 = var7; var19 < var8; var19++) {
               for (int var20 = var9; var20 < var10; var20++) {
                  var17.set(var18, var19, var20);
                  FluidState var21 = this.Р.level().getFluidState(var17);
                  if (var21.is(var1)) {
                     double var22 = (double)((float)var19 + var21.getHeight(this.Р.level(), var17));
                     if (var22 >= var4.minY) {
                        var14 = true;
                        var11 = Math.max(var22 - var4.minY, var11);
                        if (var13) {
                           Vec3 var24 = var21.getFlow(this.Р.level(), var17);
                           if (var11 < 0.4) {
                              var24 = var24.scale(var11);
                           }

                           var15 = var15.add(var24);
                           var16++;
                        }
                     }
                  }
               }
            }
         }

         if (var15.length() > 0.0) {
            if (var16 > 0) {
               var15 = var15.scale(1.0 / (double)var16);
            }

            var15 = var15.scale(var2);
            if (Math.abs(this.诶.x) < 0.003 && Math.abs(this.诶.z) < 0.003 && var15.length() < 0.0045) {
               var15 = var15.normalize().scale(0.0045);
            }

            this.诶 = this.诶.add(var15);
         }

         this.field_417__Object2DoubleMap_133v96w.put(var1, var11);
         return var14;
      }
   }

   private boolean с必() {
      return this.ас;
   }

   private float Вы() {
      float var1 = 0.02F;
      return this.field_417__Q3NxbctGx0yEhrJI_wpawx1B7XwLqLAw1_1szsi9.З.sprint() ? var1 + 0.006F : var1;
   }

   private boolean ж(double var1, double var3, double var5) {
      return this.Л(this.field_41d__AABB_1tphc4s.move(var1, var3, var5));
   }

   public void Д(long var1) {
      double var3 = (double)var1 / 50.0;
      int var5 = (int)Math.floor(var3);
      double var6 = var3 - (double)var5;

      for (int var8 = 0; var8 < var5; var8++) {
         this.яФ();
      }

      if (var6 > 1.0E-4) {
         Vec3 var26 = this.п;
         Vec3 var9 = this.Ы;
         Vec3 var10 = this.诶;
         boolean var11 = this.аН;
         boolean var12 = this.аЩ;
         boolean var13 = this.аа;
         double var14 = this.Н诶;
         int var16 = this.х衣;
         boolean var17 = this.ас;
         boolean var18 = this.ах;
         boolean var19 = this.а必;
         boolean var20 = this.аЗ;
         Object2DoubleArrayMap var21 = new Object2DoubleArrayMap(this.field_417__Object2DoubleMap_133v96w);
         HashSet var22 = new HashSet<>(this.field_41d__HashSet_rsqvo);
         this.яФ();
         Vec3 var23 = this.п;
         Vec3 var24 = this.Ы;
         Vec3 var25 = this.诶;
         this.п = В(var26, var23, var6);
         this.Ы = В(var9, var24, var6);
         this.诶 = В(var10, var25, var6);
         this.field_41d__AABB_1tphc4s = this.Р.getDimensions(this.Р.getPose()).makeBoundingBox(this.п);
         this.аН = var11;
         this.аЩ = var12;
         this.аа = var13;
         this.Н诶 = var14;
         this.х衣 = var16;
         this.ас = var17;
         this.ах = var18;
         this.а必 = var19;
         this.аЗ = var20;
         this.field_417__Object2DoubleMap_133v96w.clear();
         this.field_417__Object2DoubleMap_133v96w.putAll(var21);
         this.field_41d__HashSet_rsqvo.clear();
         this.field_41d__HashSet_rsqvo.addAll(var22);
         this.НБ = var6;
      } else {
         this.НБ = 0.0;
      }
   }

   public boolean съ() {
      return this.field_417__Object2DoubleMap_133v96w.getDouble(FluidTags.LAVA) > 0.0;
   }

   public SimulatedPlayer(
      Player var1,
      SimulatedPlayer.InputState var2,
      Vec3 var3,
      Vec3 var4,
      Vec3 var5,
      AABB var6,
      float var7,
      float var8,
      boolean var9,
      double var10,
      int var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16,
      boolean var17,
      boolean var18,
      boolean var19,
      boolean var20,
      Object2DoubleMap<TagKey<Fluid>> var21,
      HashSet<TagKey<Fluid>> var22
   ) {
      this.Р = var1;
      this.field_417__Q3NxbctGx0yEhrJI_wpawx1B7XwLqLAw1_1szsi9 = var2;
      this.п = var3;
      this.Ы = var4;
      this.诶 = var5;
      this.field_41d__AABB_1tphc4s = var6;
      this.必й = var7;
      this.必Я = var8;
      this.Щц = var9;
      this.Н诶 = var10;
      this.х衣 = var12;
      this.аЕ = var13;
      this.аЗ = var14;
      this.аН = var15;
      this.аЩ = var16;
      this.аа = var17;
      this.ас = var18;
      this.ах = var19;
      this.а必 = var20;
      this.field_417__Object2DoubleMap_133v96w = var21;
      this.field_41d__HashSet_rsqvo = var22;
      this.Б = var3;
      this.西 = var5;
   }

   private void яК() {
      this.а必 = this.field_41d__HashSet_rsqvo.contains(FluidTags.WATER);
      this.field_41d__HashSet_rsqvo.clear();
      double var1 = this.П() - 0.11111111F;
      if (this.Р.getVehicle() instanceof Boat var4 && !var4.isUnderWater() && var4.getBoundingBox().maxY >= var1 && var4.getBoundingBox().minY <= var1) {
         return;
      }

      BlockPos var8 = BlockPos.containing(this.п.x, var1, this.п.z);
      FluidState var5 = this.Р.level().getFluidState(var8);
      double var6 = (double)((float)var8.getY() + var5.getHeight(this.Р.level(), var8));
      if (var6 > var1) {
         this.field_41d__HashSet_rsqvo.addAll(var5.tags().toList());
      }
   }

   public static SimulatedPlayer В(Player var0, SimulatedPlayer.InputState var1) {
      return new SimulatedPlayer(
         var0,
         var1,
         var0.position(),
         var0.getPositionCodec().getBase(),
         var0.position().subtract(new Vec3(var0.xo, var0.yo, var0.zo)),
         var0.getBoundingBox(),
         var0.getYRot(),
         var0.getXRot(),
         var0.isSprinting(),
         var0.fallDistance,
         0,
         var1.З.jump(),
         var0.isFallFlying(),
         var0.onGround(),
         var0.horizontalCollision,
         var0.verticalCollision,
         var0.isInWater(),
         var0.isSwimming(),
         var0.isUnderWater(),
         method_412__Object2DoubleMap_133v96w(var0),
         method_412__HashSet_rsqvo(var0)
      );
   }

   public static SimulatedPlayer В(int var0) {
      SimulatedPlayer var1 = В(SimulatedPlayer.InputState.fromClientPlayer(MC.player.getLastSentInput()));

      for (int var2 = 0; var2 < var0; var2++) {
         var1.яФ();
      }

      return var1;
   }

   public double method_412__double(Holder<Attribute> var1) {
      return this.Р.getAttributeValue(var1);
   }

   private boolean В(BlockPos var1, BlockState var2) {
      if (!(Boolean)var2.getValue(TrapDoorBlock.OPEN)) {
         return false;
      } else {
         BlockState var3 = this.Р.level().getBlockState(var1.below());
         return var3.is(Blocks.LADDER) && ((Direction)var3.getValue(LadderBlock.FACING)).equals(var2.getValue(TrapDoorBlock.FACING));
      }
   }

   public static SimulatedPlayer В(SimulatedPlayer.InputState var0) {
      LocalPlayer var1 = MC.player;
      return new SimulatedPlayer(
         var1,
         var0,
         var1.position(),
         var1.getPositionCodec().getBase(),
         var1.getDeltaMovement(),
         var1.getBoundingBox(),
         var1.getYRot(),
         var1.getXRot(),
         var1.isSprinting(),
         var1.fallDistance,
         0,
         var0.З.jump(),
         var1.isFallFlying(),
         var1.onGround(),
         var1.horizontalCollision,
         var1.verticalCollision,
         var1.isInWater(),
         var1.isSwimming(),
         var1.isUnderWater(),
         method_412__Object2DoubleMap_133v96w(var1),
         method_412__HashSet_rsqvo(var1)
      );
   }

   private boolean с7() {
      AABB var1 = this.field_41d__AABB_1tphc4s.inflate(1.0);
      int var2 = Mth.floor(var1.minX);
      int var3 = Mth.ceil(var1.maxX);
      int var4 = Mth.floor(var1.minZ);
      int var5 = Mth.ceil(var1.maxZ);
      return !this.Р.level().hasChunksAt(var2, var4, var3, var5);
   }

   private Vec3 Ч(float var1, float var2) {
      float var3 = (float)((double)var1 * Math.PI / 180.0);
      float var4 = (float)((double)(-var2) * Math.PI / 180.0);
      float var5 = Mth.cos((double)var4);
      float var6 = Mth.sin((double)var4);
      float var7 = Mth.cos((double)var3);
      float var8 = Mth.sin((double)var3);
      return new Vec3((double)(var6 * var7), (double)(-var8), (double)(var5 * var7));
   }

   private double method_36() {
      return (double)this.Р.getEyeHeight() < 0.4 ? 0.0 : 0.4;
   }

   private float ВМ() {
      return 0.42F * this.ВЙ() + this.ВЭ();
   }

   private Vec3 с(Vec3 var1) {
      AABB var2 = this.field_41d__AABB_1tphc4s;
      List var3 = Collections.emptyList();
      Vec3 var4;
      if (var1.lengthSqr() == 0.0) {
         var4 = var1;
      } else {
         var4 = Entity.collideBoundingBox(this.Р, var1, var2, this.Р.level(), var3);
      }

      boolean var5 = var1.x != var4.x;
      boolean var6 = var1.y != var4.y;
      boolean var7 = var1.z != var4.z;
      boolean var8 = this.аН || var6 && var1.y < 0.0;
      if (this.Р.maxUpStep() > 0.0F && var8 && (var5 || var7)) {
         Vec3 var9 = Entity.collideBoundingBox(this.Р, new Vec3(var1.x, (double)this.Р.maxUpStep(), var1.z), var2, this.Р.level(), var3);
         Vec3 var10 = Entity.collideBoundingBox(
            this.Р, new Vec3(0.0, (double)this.Р.maxUpStep(), 0.0), var2.expandTowards(var1.x, 0.0, var1.z), this.Р.level(), var3
         );
         Vec3 var11 = Entity.collideBoundingBox(this.Р, new Vec3(var1.x, 0.0, var1.z), var2.move(var10), this.Р.level(), var3).add(var10);
         if (var10.y < (double)this.Р.maxUpStep() && var11.horizontalDistanceSqr() > var9.horizontalDistanceSqr()) {
            var9 = var11;
         }

         if (var9.horizontalDistanceSqr() > var4.horizontalDistanceSqr()) {
            return var9.add(Entity.collideBoundingBox(this.Р, new Vec3(0.0, -var9.y + var1.y, 0.0), var2.move(var9), this.Р.level(), var3));
         }
      }

      return var4;
   }

   public BlockState В(BlockPos var1) {
      return this.Р.level().getBlockState(var1);
   }

   public void яФ() {
      this.хХ++;
      this.аП = false;
      if (!(this.п.y <= -70.0)) {
         this.field_417__Q3NxbctGx0yEhrJI_wpawx1B7XwLqLAw1_1szsi9.update();
         this.яО();
         this.яК();
         this.яэ();
         if (this.х衣 > 0) {
            this.х衣--;
         }

         this.аЕ = this.field_417__Q3NxbctGx0yEhrJI_wpawx1B7XwLqLAw1_1szsi9.З.jump();
         double var1 = this.诶.x;
         double var3 = this.诶.y;
         double var5 = this.诶.z;
         if (Math.abs(this.诶.x) < 0.003) {
            var1 = 0.0;
         }

         if (Math.abs(this.诶.y) < 0.003) {
            var3 = 0.0;
         }

         if (Math.abs(this.诶.z) < 0.003) {
            var5 = 0.0;
         }

         if (this.аН) {
            this.аЗ = false;
         }

         this.诶 = new Vec3(var1, var3, var5);
         if (this.аЕ) {
            double var7 = this.съ() ? this.method_412__double(FluidTags.LAVA) : this.method_412__double(FluidTags.WATER);
            boolean var9 = this.с必() && var7 > 0.0;
            double var10 = this.method_36();
            if (!var9 || this.аН && !(var7 > var10)) {
               if (!this.съ() || this.аН && !(var7 > var10)) {
                  if ((this.аН || var9 && var7 <= var10) && this.х衣 == 0) {
                     this.яШ();
                     this.х衣 = 10;
                  }
               } else {
                  this.method_412__void(FluidTags.LAVA);
               }
            } else {
               this.method_412__void(FluidTags.WATER);
            }
         }

         float var12 = this.field_417__Q3NxbctGx0yEhrJI_wpawx1B7XwLqLAw1_1szsi9.рФ * 0.98F;
         float var8 = this.field_417__Q3NxbctGx0yEhrJI_wpawx1B7XwLqLAw1_1szsi9.рЙ * 0.98F;
         float var13 = 0.0F;
         if (this.Ч(MobEffects.SLOW_FALLING) || this.Ч(MobEffects.LEVITATION)) {
            this.яю();
         }

         this.Б = this.п;
         this.西 = this.诶;
         this.з(new Vec3((double)var12, (double)var13, (double)var8));
         this.Ы = this.Ы != null ? this.Ы : this.п;
      }
   }

   private float ВЭ() {
      if (this.Ч(MobEffects.JUMP_BOOST)) {
         MobEffectInstance var1 = this.method_412__MobEffectInstance_8ejp4p(MobEffects.JUMP_BOOST);
         return 0.1F * (float)(var1.getAmplifier() + 1);
      } else {
         return 0.0F;
      }
   }

   private Vec3 ж(Vec3 var1) {
      if (var1.y <= 0.0 && this.сд()) {
         double var2 = var1.x;
         double var4 = var1.z;

         double var6;
         for (var6 = 0.05;
            var2 != 0.0 && this.Р.level().noCollision(this.Р, this.field_41d__AABB_1tphc4s.move(var2, -0.5, 0.0));
            var2 += var2 > 0.0 ? -var6 : var6
         ) {
            if (var2 < var6 && var2 >= -var6) {
               var2 = 0.0;
               break;
            }
         }

         while (var4 != 0.0 && this.Р.level().noCollision(this.Р, this.field_41d__AABB_1tphc4s.move(0.0, -0.5, var4))) {
            if (var4 < var6 && var4 >= -var6) {
               var4 = 0.0;
               break;
            }

            var4 += var4 > 0.0 ? -var6 : var6;
         }

         while (var2 != 0.0 && var4 != 0.0 && this.Р.level().noCollision(this.Р, this.field_41d__AABB_1tphc4s.move(var2, -0.5, var4))) {
            var2 = var2 < var6 && var2 >= -var6 ? 0.0 : (var2 > 0.0 ? var2 - var6 : var2 + var6);
            if (var4 < var6 && var4 >= -var6) {
               var4 = 0.0;
               break;
            }

            var4 += var4 > 0.0 ? -var6 : var6;
         }

         if (var1.x != var2 || var1.z != var4) {
            this.аП = true;
         }

         if (this.с衣()) {
            var1 = new Vec3(var2, var1.y, var4);
         }
      }

      return var1;
   }

   private Vec3 р(Vec3 var1) {
      if (!this.сп()) {
         return var1;
      } else {
         this.яю();
         double var2 = Mth.clamp(var1.x, -0.15F, 0.15F);
         double var4 = Mth.clamp(var1.z, -0.15F, 0.15F);
         double var6 = Math.max(var1.y, -0.15F);
         if (var6 < 0.0 && !this.В(this.Ч(this.п)).is(Blocks.SCAFFOLDING) && this.Р.isSuppressingSlidingDownLadder()) {
            var6 = 0.0;
         }

         return new Vec3(var2, var6, var4);
      }
   }

   public static SimulatedPlayer В(long var0) {
      SimulatedPlayer var2 = В(SimulatedPlayer.InputState.fromClientPlayer(MC.player.getLastSentInput()));
      var2.Д(var0);
      return var2;
   }

   public Vec3 method_4f__Vec3_1tpvibv() {
      return this.п;
   }

   private void яэ() {
      if (this.ах) {
         this.ах = this.сБ() && this.с必() && !this.Р.isPassenger();
      } else {
         this.ах = this.сБ() && this.сЬ() && !this.Р.isPassenger() && this.Р.level().getFluidState(this.Ч(this.п)).is(FluidTags.WATER);
      }
   }

   public static SimulatedPlayer В(Player var0, int var1) {
      SimulatedPlayer var2 = В(var0, SimulatedPlayer.InputState.guessInput(var0));

      for (int var3 = 0; var3 < var1; var3++) {
         var2.яФ();
      }

      return var2;
   }

   private boolean сд() {
      return this.аН || this.Н诶 < 0.5 && !this.Р.level().noCollision(this.Р, this.field_41d__AABB_1tphc4s.move(0.0, this.Н诶 - 0.5, 0.0));
   }

   private void В(float var1, Vec3 var2) {
      Vec3 var3 = Ч(var2, var1, this.必й);
      this.诶 = this.诶.add(var3);
   }

   public static SimulatedPlayer В(Player var0, SimulatedPlayer.InputState var1, Vec3 var2) {
      return new SimulatedPlayer(
         var0,
         var1,
         var0.position(),
         var0.getPositionCodec().getBase(),
         var2,
         var0.getBoundingBox(),
         var0.getYRot(),
         var0.getXRot(),
         var0.isSprinting(),
         var0.fallDistance,
         0,
         var1.З.jump(),
         var0.isFallFlying(),
         var0.onGround(),
         var0.horizontalCollision,
         var0.verticalCollision,
         var0.isInWater(),
         var0.isSwimming(),
         var0.isUnderWater(),
         method_412__Object2DoubleMap_133v96w(var0),
         method_412__HashSet_rsqvo(var0)
      );
   }

   public SimulatedPlayer method_412__Q3NxbctGx0yEhrJI_1av456r() {
      return new SimulatedPlayer(
         this.Р,
         this.field_417__Q3NxbctGx0yEhrJI_wpawx1B7XwLqLAw1_1szsi9,
         this.п,
         this.Ы,
         this.诶,
         this.field_41d__AABB_1tphc4s,
         this.必й,
         this.必Я,
         this.Щц,
         this.Н诶,
         this.х衣,
         this.аЕ,
         this.аЗ,
         this.аН,
         this.аЩ,
         this.аа,
         this.ас,
         this.ах,
         this.а必,
         new Object2DoubleArrayMap(this.field_417__Object2DoubleMap_133v96w),
         new HashSet<>(this.field_41d__HashSet_rsqvo)
      );
   }

   public BlockPos Ч(Vec3 var1) {
      return new BlockPos(Mth.floor(var1.x), Mth.floor(var1.y), Mth.floor(var1.z));
   }

   public double method_422__double() {
      return this.НБ;
   }

   private float Ыl(float var1) {
      return this.аН ? this.Вц() * (0.21600002F / (var1 * var1 * var1)) : this.Вы();
   }

   private void з(Vec3 var1) {
      if (this.ах && !this.Р.isPassenger()) {
         double var2 = this.ч().y;
         double var4 = var2 < -0.2 ? 0.085 : 0.06;
         BlockPos var6 = new BlockPos(Mth.floor(this.п.x), Mth.floor(this.п.y + 1.0 - 0.1), Mth.floor(this.п.z));
         if (var2 <= 0.0 || this.field_417__Q3NxbctGx0yEhrJI_wpawx1B7XwLqLAw1_1szsi9.З.jump() || !this.Р.level().getBlockState(var6).getFluidState().isEmpty()) {
            this.诶 = this.诶.add(0.0, (var2 - this.诶.y) * var4, 0.0);
         }
      }

      double var19 = this.诶.y;
      double var20 = 0.08;
      boolean var21 = this.诶.y <= 0.0;
      if (this.诶.y <= 0.0 && this.Ч(MobEffects.SLOW_FALLING)) {
         var20 = 0.01;
         this.яю();
      }

      if (this.с必() && this.Р.isAffectedByFluids()) {
         double var25 = this.п.y;
         float var28 = this.сБ() ? 0.9F : 0.8F;
         float var30 = 0.02F;
         float var32 = (float)this.method_412__double(Attributes.WATER_MOVEMENT_EFFICIENCY);
         if (!this.аН) {
            var32 *= 0.5F;
         }

         if (var32 > 0.0F) {
            var28 += (0.54600006F - var28) * var32 / 3.0F;
            var30 += (this.Вц() - var30) * var32 / 3.0F;
         }

         if (this.Ч(MobEffects.DOLPHINS_GRACE)) {
            var28 = 0.96F;
         }

         this.В(var30, var1);
         this.method_36(this.诶);
         Vec3 var33 = this.诶;
         if (this.аЩ && this.сп()) {
            var33 = new Vec3(var33.x, 0.2, var33.z);
         }

         this.诶 = var33.multiply((double)var28, 0.8, (double)var28);
         Vec3 var34 = this.В(var20, var21, this.诶);
         this.诶 = var34;
         if (this.аЩ && this.ж(var34.x, var34.y + 0.6 - this.п.y + var25, var34.z)) {
            this.诶 = new Vec3(var34.x, 0.3, var34.z);
         }
      } else if (this.съ() && this.Р.isAffectedByFluids()) {
         double var24 = this.п.y;
         this.В(0.02F, var1);
         this.method_36(this.诶);
         if (this.method_412__double(FluidTags.LAVA) <= this.method_36()) {
            this.诶 = this.诶.multiply(0.5, 0.8, 0.5);
            this.诶 = this.В(var20, var21, this.诶);
         } else {
            this.诶 = this.诶.scale(0.5);
         }

         if (!this.Р.isNoGravity()) {
            this.诶 = this.诶.add(0.0, -var20 / 4.0, 0.0);
         }

         if (this.аЩ && this.ж(this.诶.x, this.诶.y + 0.6 - this.п.y + var24, this.诶.z)) {
            this.诶 = new Vec3(this.诶.x, 0.3, this.诶.z);
         }
      } else if (this.аЗ) {
         Vec3 var9 = this.诶;
         if (var9.y > -0.5) {
            this.Н诶 = 1.0;
         }

         Vec3 var10 = this.ч();
         float var11 = this.必Я * (float) (Math.PI / 180.0);
         double var12 = Math.sqrt(var10.x * var10.x + var10.z * var10.z);
         double var14 = this.诶.horizontalDistance();
         double var16 = var10.length();
         float var18 = Mth.cos((double)var11);
         var18 = (float)((double)var18 * (double)var18 * Math.min(1.0, var16 / 0.4));
         var9 = this.诶.add(0.0, var20 * (-1.0 + (double)var18 * 0.75), 0.0);
         if (var9.y < 0.0 && var12 > 0.0) {
            double var7 = var9.y * -0.1 * (double)var18;
            var9 = var9.add(var10.x * var7 / var12, var7, var10.z * var7 / var12);
         }

         if (var11 < 0.0F && var12 > 0.0) {
            double var22 = var14 * (double)(-Mth.sin((double)var11)) * 0.04;
            var9 = var9.add(-var10.x * var22 / var12, var22 * 3.2, -var10.z * var22 / var12);
         }

         if (var12 > 0.0) {
            var9 = var9.add((var10.x / var12 * var14 - var9.x) * 0.1, 0.0, (var10.z / var12 * var14 - var9.z) * 0.1);
         }

         this.诶 = var9.multiply(0.99, 0.98, 0.99);
         this.method_36(this.诶);
      } else {
         BlockPos var23 = this.method_441__BlockPos_8chxhf();
         float var8 = this.Р.level().getBlockState(var23).getBlock().getFriction();
         float var27 = this.аН ? var8 * 0.91F : 0.91F;
         Vec3 var29 = this.В(var1, var8);
         double var31 = var29.y;
         if (this.Ч(MobEffects.LEVITATION)) {
            MobEffectInstance var13 = this.method_412__MobEffectInstance_8ejp4p(MobEffects.LEVITATION);
            if (var13 != null) {
               var31 += (0.05 * (double)(var13.getAmplifier() + 1) - var29.y) * 0.2;
            }
         } else if (this.Р.level().isClientSide() && !this.Р.level().hasChunkAt(var23)) {
            var31 = this.п.y > (double)this.Р.level().getMinY() ? -0.1 : 0.0;
         } else if (!this.Р.isNoGravity()) {
            var31 -= var20;
         }

         this.诶 = new Vec3(var29.x * (double)var27, var31 * 0.98F, var29.z * (double)var27);
      }

      if (this.Р.getAbilities().flying && !this.Р.isPassenger()) {
         this.诶 = new Vec3(this.诶.x, var19 * 0.6, this.诶.z);
         this.яю();
      }
   }

   public void яШ() {
      this.诶 = this.诶.add(0.0, (double)this.ВМ() - this.诶.y, 0.0);
      if (this.сБ()) {
         float var1 = (float)Math.toRadians((double)this.必й);
         this.诶 = this.诶.add((double)(-Mth.sin((double)var1)) * 0.2, 0.0, (double)Mth.cos((double)var1) * 0.2);
      }
   }

   private static Object2DoubleMap<TagKey<Fluid>> method_412__Object2DoubleMap_133v96w(Player var0) {
      Object2DoubleArrayMap var1 = new Object2DoubleArrayMap();
      var1.put(FluidTags.WATER, var0.getFluidHeight(FluidTags.WATER));
      var1.put(FluidTags.LAVA, var0.getFluidHeight(FluidTags.LAVA));
      return var1;
   }

   private void яю() {
      this.Н诶 = 0.0;
   }

   public boolean сп() {
      BlockPos var1 = this.Ч(this.п);
      BlockState var2 = this.В(var1);
      return var2.is(BlockTags.CLIMBABLE) ? true : var2.getBlock() instanceof TrapDoorBlock && this.В(var1, var2);
   }

   public static SimulatedPlayer В(Player var0, long var1) {
      SimulatedPlayer var3 = В(var0, SimulatedPlayer.InputState.guessInput(var0));
      var3.Д(var1);
      return var3;
   }

   private BlockPos method_441__BlockPos_8chxhf() {
      return BlockPos.containing(this.п.x, this.field_41d__AABB_1tphc4s.minY - 0.5000001, this.п.z);
   }

   private boolean Л(AABB var1) {
      return this.Р.level().noCollision(this.Р, var1) && !this.Р.level().containsAnyLiquid(var1);
   }

   private void method_36(Vec3 var1) {
      Vec3 var2 = this.ж(var1);
      Vec3 var3 = this.с(var2);
      if (var3.lengthSqr() > 1.0E-7) {
         this.п = this.п.add(var3);
         this.field_41d__AABB_1tphc4s = this.Р.getDimensions(this.Р.getPose()).makeBoundingBox(this.п);
      }

      boolean var4 = !Mth.equal(var1.x, var3.x);
      boolean var5 = !Mth.equal(var1.z, var3.z);
      this.аЩ = var4 || var5;
      this.аа = var1.y != var3.y;
      this.аН = this.аа && var1.y < 0.0;
      if (!this.с必()) {
         this.яО();
      }

      if (this.аН) {
         this.яю();
      } else if (var1.y < 0.0) {
         this.Н诶 = this.Н诶 - (double)((float)var1.y);
      }

      Vec3 var6 = this.诶;
      if (this.аЩ || this.аа) {
         this.诶 = new Vec3(var4 ? 0.0 : var6.x, this.аН ? 0.0 : var6.y, var5 ? 0.0 : var6.z);
      }
   }

   private Vec3 В(Vec3 var1, float var2) {
      this.В(this.Ыl(var2), var1);
      this.诶 = this.р(this.诶);
      this.method_36(this.诶);
      Vec3 var3 = this.诶;
      BlockPos var4 = this.Ч(this.п);
      BlockState var5 = this.В(var4);
      if ((this.аЩ || this.аЕ) && (this.сп() || var5 != null && var5.is(Blocks.POWDER_SNOW) && PowderSnowBlock.canEntityWalkOnPowderSnow(this.Р))) {
         var3 = new Vec3(var3.x, 0.2, var3.z);
      }

      return var3;
   }

   public boolean Ч(Holder<MobEffect> var1) {
      MobEffectInstance var2 = this.Р.getEffect(var1);
      return var2 != null && var2.getDuration() >= this.хХ;
   }

   public boolean сЬ() {
      return this.а必 && this.с必();
   }

   private boolean сБ() {
      return this.Щц;
   }

   private static HashSet<TagKey<Fluid>> method_412__HashSet_rsqvo(Player var0) {
      HashSet var1 = new HashSet();
      if (var0.isEyeInFluid(FluidTags.WATER)) {
         var1.add(FluidTags.WATER);
      }

      if (var0.isEyeInFluid(FluidTags.LAVA)) {
         var1.add(FluidTags.LAVA);
      }

      return var1;
   }

   private double П() {
      return this.п.y + (double)this.Р.getEyeHeight();
   }

   private double method_412__double(TagKey<Fluid> var1) {
      return this.field_417__Object2DoubleMap_133v96w.getDouble(var1);
   }

   private float Вц() {
      return 0.1F;
   }

   public static class InputState extends ClientInput {
      public boolean Пш = false;
      public float рЙ;
      public float рФ;
      public Input З;
      public static final double сД = 0.121;
      private static final float НШГ = -1.0F;
      private static final float НШт = -1.0F;
      private static final float НША = 0.3F;
      private static final float НШг = 0.3F;
      private static final float НШЖ = (float) (Math.PI / 180.0);
      private static final double НШЭ = 0.001;

      public String toString() {
         return "SimulatedPlayerInput(forwards={"
            + this.З.forward()
            + "}, backwards={"
            + this.З.backward()
            + "}, left={"
            + this.З.left()
            + "}, right={"
            + this.З.right()
            + "}, jumping={"
            + this.З.jump()
            + "}, sprinting="
            + this.З.sprint()
            + ", slowDown="
            + this.З.shift()
            + ")";
      }

      public InputState(Input var1) {
         this.З = var1;
      }

      public void update() {
         if (this.З.forward() != this.З.backward()) {
            this.рЙ = this.З.forward() ? 1.0F : -1.0F;
         } else {
            this.рЙ = 0.0F;
         }

         if (this.З.left() == this.З.right()) {
            this.рФ = 0.0F;
         } else {
            this.рФ = this.З.left() ? 1.0F : -1.0F;
         }

         if (this.З.shift()) {
            this.рФ *= 0.3F;
            this.рЙ *= 0.3F;
         }
      }

      public static SimulatedPlayer.InputState fromClientPlayer(Input var0) {
         return new SimulatedPlayer.InputState(var0);
      }

      public static SimulatedPlayer.InputState guessInput(Player var0) {
         Vec3 var1 = var0.getDeltaMovement();
         float var2 = var0.getYRot() * (float) (Math.PI / 180.0);
         double var3 = (double)(-Mth.sin((double)var2)) * var1.x + (double)Mth.cos((double)var2) * var1.z;
         double var5 = (double)Mth.cos((double)var2) * var1.x + (double)Mth.sin((double)var2) * var1.z;
         double var7 = 0.001;
         return new SimulatedPlayer.InputState(
            new Input(var3 > var7, var3 < -var7, var5 > var7, var5 < -var7, false, var0.isShiftKeyDown(), var0.isSprinting())
         );
      }
   }
}
