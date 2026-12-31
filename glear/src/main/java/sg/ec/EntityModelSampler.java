package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelPart.Cube;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.spider.Spider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class EntityModelSampler {
   private static final long 必Л = 1500L;
   private static final double сЫ = 0.0;
   private static final double с诶 = 0.0;
   private static final double сБ = 0.0;
   private static final double с西 = 0.0;
   private static final Map<Integer, EntityModelSampler.ModelSample> НЯ = new HashMap<>();
   private static final Map<UUID, EntityModelSampler.ModelSample> НЦ = new HashMap<>();
   private static final Map<Integer, Long> Н4 = new HashMap<>();
   private static final Map<UUID, Long> Ня = new HashMap<>();
   private static final Map<LivingEntityRenderState, EntityModelSampler.EntityIdentity> Н5 = new WeakHashMap<>();
   private static final Map<LivingEntityRenderState, Object> Нэ = new WeakHashMap<>();
   private static final double ЩРС = 0.9375;
   private static final long ЩРд = 31L;
   private static final long ЩРИ = 1500L;
   private static final long ЩР9 = 1500L;
   private static final double ЩРк = 0.2;
   private static final double ЩР3 = 0.32;
   private static final double ЩР衣 = 0.12;
   private static final double ЩРХ = 0.12;
   private static final double ЩР1 = 0.12;
   private static final double ЩРн = 0.12;
   private static final double ЩР_ = 0.16;
   private static final double ЩР0 = 0.73;
   private static final double ЩРу = 0.27;
   private static final double ЩРI = 0.5;
   private static final double ЩРы = 0.8;
   private static final double ЩРш = 0.5;
   private static final double ЩРц = 0.36;
   private static final double ЩзЕ = 0.39;
   private static final double ЩзЗ = 0.5;
   private static final double ЩзН = 0.7;
   private static final double ЩзЩ = 0.35;
   private static final double Щза = 0.4;
   private static final double Щзс = -1.0;
   private static final double Щзх = 0.48;
   private static final double Щз必 = 0.42;
   private static final double ЩзП = 0.02;
   private static final double Щзф = 0.36;
   private static final double Щзл = -1.0;
   private static final double ЩзД = 0.12;
   private static final double ЩзШ = 0.2;
   private static final double ЩзР = 0.5;
   private static final double Щзз = 0.5;
   private static final double Щзр = 0.72;
   private static final double ЩзГ = 0.28;
   private static final double Щзт = 0.68;
   private static final double ЩзА = 0.32;
   private static final double Щзг = 0.5;
   private static final double ЩзЖ = 0.5;
   private static final double ЩзЭ = 0.62;
   private static final double ЩзЙ = 0.34;
   private static final double ЩзФ = 0.34;
   private static final double ЩзЮ = 0.5;
   private static final double Щзъ = 0.78;
   private static final double ЩзЛ = 0.5;
   private static final double ЩзO = 0.78;
   private static final double ЩзТ = 0.02;
   private static final double ЩзЧ = 0.32;
   private static final double Щзв = -1.0;
   private static final double Щзж = 0.18;
   private static final double Щзщ = 0.18;
   private static final double Щз7 = -1.0;
   private static final double Щзl = 0.18;
   private static final double Щзо = 0.18;
   private static final double ЩзЪ = 0.5;
   private static final double Щзй = 0.24;
   private static final double ЩзЯ = 0.5;
   private static final double ЩзЦ = 0.58;
   private static final double Щз4 = 0.24;
   private static final double Щзя = 0.3;
   private static final double Щз5 = 0.22;
   private static final double Щзэ = 0.3;
   private static final double Щз2 = 0.53;
   private static final double Щз6 = 0.5;
   private static final double Щз8 = 0.88;
   private static final double Щзю = 0.25;
   private static final double Щзм = 0.35;
   private static final double Щзь = 0.03;
   private static final double Щзи = 0.38;
   private static final double Щзе = -1.0;
   private static final double ЩзМ = 0.42;
   private static final double Щзч = 0.16;
   private static final double Щзп = 0.22;
   private static final double ЩзЫ = 0.08;
   private static final double Щз诶 = 0.22;
   private static final double ЩзБ = 1.5;
   private static final double Щз西 = 0.3;
   private static final double ЩзК = 0.5;
   private static final double Щз弟 = 0.18;
   private static final double ЩзО = 0.5;
   private static final double ЩзВ = 0.5;
   private static final double ЩзЬ = 0.5;
   private static final double ЩзУ = 1.45;
   private static final double Щзб = 0.4;
   private static final double ЩзС = 0.3;
   private static final double Щзд = 0.5;
   private static final double ЩзИ = 0.72;
   private static final double Щз9 = 0.68;
   private static final double Щзк = 0.55;
   private static final double Щз3 = 0.3;
   private static final double Щз衣 = 0.48;
   private static final double ЩзХ = 0.3;
   private static final double Щз1 = 0.5;
   private static final double Щзн = 0.66;
   private static final double Щз_ = -1.0;
   private static final double Щз0 = 0.38;
   private static final double Щзу = 0.33;
   private static final double ЩзI = 0.02;
   private static final double Щзы = 0.4;
   private static final double Щзш = -1.0;
   private static final double Щзц = 0.2;
   private static final double ЩрЕ = 0.18;
   private static final double ЩрЗ = 0.5;
   private static final long ЩрН = 1500L;
   private static final long ЩрЩ = 1500L;

   public static void Д(LivingEntityRenderState var0, Object var1) {
      if (Е1() && var0 != null && var1 instanceof Model var2 && Нэ.get(var0) == var1) {
         Нэ.remove(var0);
         EntityModelSampler.EntityIdentity sx = Н5.remove(var0);
         if (sx != null) {
            EntityModelSampler.ModelSample sxx = р(var0, var2, sx.scale);
            if (sxx != null) {
               if (sx.player) {
                  НЯ.put(sx.id, sxx);
               } else {
                  НЦ.put(sx.uuid, sxx);
               }
            }
         }
      }
   }

   private static Vec3 Д(Random var0, double var1, double var3) {
      double var5 = var0.nextDouble();
      double var7;
      double var9;
      double var11;
      if (var5 < 0.28) {
         var9 = var3 * (0.68 + var0.nextDouble() * 0.32);
         var7 = (var0.nextDouble() - 0.5) * var1;
         var11 = (var0.nextDouble() - 0.5) * var1;
      } else if (var5 < 0.62) {
         var9 = var3 * (0.34 + var0.nextDouble() * 0.34);
         var7 = (var0.nextDouble() - 0.5) * var1 * 0.78;
         var11 = (var0.nextDouble() - 0.5) * var1 * 0.78;
      } else {
         var9 = var3 * (0.02 + var0.nextDouble() * 0.32);
         var7 = (var0.nextBoolean() ? 1.0 : -1.0) * var1 * (0.18 + var0.nextDouble() * 0.18);
         var11 = (var0.nextBoolean() ? 1.0 : -1.0) * var1 * (0.18 + var0.nextDouble() * 0.18);
      }

      return new Vec3(var7, var9 - var3 * 0.5, var11);
   }

   private static Vec3 р(Random var0, double var1, double var3) {
      double var5 = var0.nextDouble();
      double var7;
      double var9;
      if (var5 < 0.16) {
         var7 = var3 * (0.73 + var0.nextDouble() * 0.27);
         var9 = (var0.nextDouble() - 0.5) * var1 * 0.8;
      } else if (var5 < 0.5) {
         var7 = var3 * (0.36 + var0.nextDouble() * 0.39);
         var9 = (var0.nextDouble() - 0.5) * var1;
      } else if (var5 < 0.7) {
         var7 = var3 * (0.35 + var0.nextDouble() * 0.4);
         var9 = (var0.nextBoolean() ? 1.0 : -1.0) * var1 * (0.48 + var0.nextDouble() * 0.42);
      } else {
         var7 = var3 * (0.02 + var0.nextDouble() * 0.36);
         var9 = (var0.nextBoolean() ? 1.0 : -1.0) * var1 * (0.12 + var0.nextDouble() * 0.2);
      }

      return new Vec3(var9, var7 - var3 * 0.5, (var0.nextDouble() - 0.5) * var1 * 0.72);
   }

   private static Vec3 ь(Random var0, double var1, double var3) {
      double var5 = var0.nextDouble();
      double var7;
      double var9;
      double var11;
      if (var5 < 0.24) {
         var7 = (var0.nextDouble() - 0.5) * var1 * 0.58;
         var9 = var3 * (0.24 + var0.nextDouble() * 0.3);
         var11 = -var1 * (0.22 + var0.nextDouble() * 0.3);
      } else if (var5 < 0.53) {
         var7 = (var0.nextDouble() - 0.5) * var1 * 0.88;
         var9 = var3 * (0.25 + var0.nextDouble() * 0.35);
         var11 = var1 * (0.03 + var0.nextDouble() * 0.38);
      } else {
         int var13 = var0.nextInt(8);
         int var14 = var13 / 2;
         double var15 = (var13 & 1) == 0 ? -1.0 : 1.0;
         var7 = var15 * var1 * (0.42 + (double)var14 * 0.16 + var0.nextDouble() * 0.22);
         var9 = var3 * (0.08 + var0.nextDouble() * 0.22);
         var11 = ((double)var14 - 1.5) * var1 * 0.3 + (var0.nextDouble() - 0.5) * var1 * 0.18;
      }

      return new Vec3(var7, var9 - var3 * 0.5, var11);
   }

   private static boolean Р(UUID var0) {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.level == null) {
         return false;
      } else {
         long var2 = var1.level.getGameTime();
         Long var4 = Ня.put(var0, var2);
         return var4 == null || var4 != var2;
      }
   }

   public static void чЯ() {
      НЯ.clear();
      НЦ.clear();
      Н4.clear();
      Ня.clear();
      Н5.clear();
      Нэ.clear();
   }

   private static EntityModelSampler.ModelSample р(LivingEntityRenderState var0, Model var1, double var2) {
      if (var1 instanceof HumanoidModel var4 && var0 instanceof HumanoidRenderState var5) {
         return р(var5, var4, var2);
      }

      return Д(var0, var1, var2);
   }

   private static Vec3 Р(Random var0, double var1, double var3) {
      double var5 = var0.nextDouble();
      double var7;
      double var9;
      double var11;
      if (var5 < 0.5) {
         var7 = (var0.nextDouble() - 0.5) * var1 * 1.45;
         var9 = var3 * (0.4 + var0.nextDouble() * 0.3);
         var11 = (var0.nextDouble() - 0.5) * var1 * 0.72;
      } else if (var5 < 0.68) {
         var7 = var1 * (0.55 + var0.nextDouble() * 0.3);
         var9 = var3 * (0.48 + var0.nextDouble() * 0.3);
         var11 = (var0.nextDouble() - 0.5) * var1 * 0.66;
      } else {
         var7 = (var0.nextBoolean() ? 1.0 : -1.0) * var1 * (0.38 + var0.nextDouble() * 0.33);
         var9 = var3 * (0.02 + var0.nextDouble() * 0.4);
         var11 = (var0.nextBoolean() ? 1.0 : -1.0) * var1 * (0.2 + var0.nextDouble() * 0.18);
      }

      return new Vec3(var7, var9 - var3 * 0.5, var11);
   }

   private static EntityModelSampler.ModelSample р(List<EntityModelSampler.WeightedCuboid> var0, LivingEntityRenderState var1, double var2) {
      if (var0.isEmpty()) {
         return null;
      } else {
         double var4 = 0.0;

         for (EntityModelSampler.WeightedCuboid var7 : var0) {
            var4 += var7.weight;
         }

         return var4 <= 0.0
            ? null
            : new EntityModelSampler.ModelSample(List.copyOf(var0), var4, new Vec3(var1.x, var1.y, var1.z), var1.bodyRot, var2, System.currentTimeMillis());
      }
   }

   private static void р(ModelPart var0, PoseStack var1, List<EntityModelSampler.WeightedCuboid> var2, double var3) {
      if (var0 != null && var0.visible && !var0.skipDraw) {
         ArrayList<EntityModelSampler.WeightedCuboid> var5 = new ArrayList<>();
         var0.visit(var1, (var1x, var2x, var3x, var4) -> var5.add(EntityModelSampler.WeightedCuboid.from(var1x.pose(), var4)));
         double var6 = 0.0;

         for (EntityModelSampler.WeightedCuboid var9 : var5) {
            var6 += var9.weight;
         }

         if (!(var6 <= 0.0)) {
            double var12 = var3 / var6;

            for (EntityModelSampler.WeightedCuboid var11 : var5) {
               var2.add(var11.withWeight(var11.weight * var12));
            }
         }
      }
   }

   public static void ь(LivingEntity var0, LivingEntityRenderState var1) {
      if (Е1() && var0 != null && var1 != null && !(var0 instanceof ArmorStand)) {
         Minecraft var2 = Minecraft.getInstance();
         if (var0 != var2.player && !(var0 instanceof Player) && Р(var0.getUUID())) {
            Н5.put(var1, new EntityModelSampler.EntityIdentity(var0.getUUID(), var0.getId(), false, (double)var1.scale));
         }
      }
   }

   static boolean Е1() {
      try {
         if (DimasikClient.getInstance() != null
            && DimasikClient.getInstance().getManagers() != null
            && DimasikClient.getInstance().getManagers().getModules() != null) {
            ParticlesModule var0 = DimasikClient.getInstance().getManagers().getModules().getParticles();
            return var0 != null && var0.isEnabled() && var0.щO();
         } else {
            return false;
         }
      } catch (Throwable var11) {
         return false;
      }
   }

   public static void р(LivingEntityRenderState var0, Object var1) {
      if (Е1() && var0 != null && var1 instanceof Model && Н5.containsKey(var0)) {
         Нэ.putIfAbsent(var0, var1);
      }
   }

   private static EntityModelSampler.ModelSample р(HumanoidRenderState var0, HumanoidModel<?> var1, double var2) {
      ArrayList var4 = new ArrayList();
      р(var1.head, var4, 0.2);
      р(var1.body, var4, 0.32);
      р(var1.rightArm, var4, 0.12);
      р(var1.leftArm, var4, 0.12);
      р(var1.rightLeg, var4, 0.12);
      р(var1.leftLeg, var4, 0.12);
      return р(var4, var0, var2);
   }

   private static EntityModelSampler.BodyKind method_440__NmxkexqlTaWTeZry_D3aulS0bBjEclfMp_1e7huiv(LivingEntity var0) {
      if (var0 instanceof Creeper) {
         return EntityModelSampler.BodyKind.CREEPER;
      } else if (var0 instanceof Spider) {
         return EntityModelSampler.BodyKind.SPIDER;
      } else {
         return var0 instanceof Animal ? EntityModelSampler.BodyKind.QUADRUPED : EntityModelSampler.BodyKind.HUMANOID;
      }
   }

   private static Vec3 р(Random var0, double var1, double var3, EntityModelSampler.BodyKind var5) {
      return switch (var5) {
         case HUMANOID -> р(var0, var1, var3);
         case CREEPER -> Д(var0, var1, var3);
         case SPIDER -> ь(var0, var1, var3);
         case QUADRUPED -> Р(var0, var1, var3);
      };
   }

   private EntityModelSampler() {
   }

   public static void чы() {
      long var0 = System.currentTimeMillis();
      НЯ.entrySet().removeIf(var2 -> var0 - var2.getValue().capturedAt > 1500L);
      НЦ.entrySet().removeIf(var2 -> var0 - var2.getValue().capturedAt > 1500L);
      Н4.keySet().retainAll(НЯ.keySet());
      Ня.keySet().retainAll(НЦ.keySet());
   }

   private static EntityModelSampler.ModelSample Д(LivingEntityRenderState var0, Model var1, double var2) {
      ArrayList var4 = new ArrayList();
      р(var1.root(), new PoseStack(), var4, 1.0);
      return р(var4, var0, var2);
   }

   private static boolean Ф(int var0) {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.level == null) {
         return false;
      } else {
         long var2 = var1.level.getGameTime();
         Long var4 = Н4.put(var0, var2);
         return var4 == null || var4 != var2;
      }
   }

   private static EntityModelSampler.ModelSample method_440__NmxkexqlTaWTeZry_RsFM0bWQZEye0ght_ail1ue(LivingEntity var0) {
      long var1 = System.currentTimeMillis();
      if (var0 instanceof Player) {
         EntityModelSampler.ModelSample var3 = НЯ.get(var0.getId());
         if (var3 != null && var1 - var3.capturedAt <= 1500L) {
            return var3;
         }
      }

      EntityModelSampler.ModelSample var4 = НЦ.get(var0.getUUID());
      return var4 != null && var1 - var4.capturedAt <= 1500L ? var4 : null;
   }

   private static AABB р(LivingEntity var0, float var1) {
      double var2 = Mth.lerp((double)var1, var0.xOld, var0.getX());
      double var4 = Mth.lerp((double)var1, var0.yOld, var0.getY());
      double var6 = Mth.lerp((double)var1, var0.zOld, var0.getZ());
      return var0.getBoundingBox().move(var2 - var0.getX(), var4 - var0.getY(), var6 - var0.getZ());
   }

   private static void р(ModelPart var0, List<EntityModelSampler.WeightedCuboid> var1, double var2) {
      р(var0, new PoseStack(), var1, var2);
   }

   public static void р(AvatarRenderState var0, HumanoidModel<?> var1) {
      if (Е1() && var0 != null && var1 != null && !GhostHitModule.З(var0)) {
         Minecraft var2 = Minecraft.getInstance();
         if ((var2.player == null || var0.id != var2.player.getId()) && Ф(var0.id)) {
            EntityModelSampler.ModelSample var3 = р(var0, var1, 0.9375);
            if (var3 != null) {
               НЯ.put(var0.id, var3);
            }
         }
      }
   }

   public static List<Vec3> Д(LivingEntity var0, int var1) {
      ArrayList var2 = new ArrayList(var1);
      if (var0 != null && var1 > 0) {
         EntityModelSampler.ModelSample var3 = method_440__NmxkexqlTaWTeZry_RsFM0bWQZEye0ght_ail1ue(var0);
         Random var4 = new Random((long)var0.getId() * 31L ^ System.nanoTime());
         if (var3 != null) {
            for (int var16 = 0; var16 < var1; var16++) {
               var2.add(var3.sample(var4));
            }

            return var2;
         } else {
            float var5 = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(true);
            AABB var6 = р(var0, var5);
            Vec3 var7 = var6.getCenter();
            double var8 = var6.getXsize();
            double var10 = var6.getYsize();
            EntityModelSampler.BodyKind var12 = method_440__NmxkexqlTaWTeZry_D3aulS0bBjEclfMp_1e7huiv(var0);
            float var13 = var0.getViewYRot(var5);

            for (int var14 = 0; var14 < var1; var14++) {
               Vec3 var15 = р(var4, var8, var10, var12).yRot((float)Math.toRadians((double)(-var13)));
               var2.add(var7.add(var15));
            }

            return var2;
         }
      } else {
         return var2;
      }
   }

   private static enum BodyKind {
      HUMANOID,
      CREEPER,
      SPIDER,
      QUADRUPED;
   }

   private static record EntityIdentity(UUID uuid, int id, boolean player, double scale) {
   }

   private static record ModelSample(
      List<EntityModelSampler.WeightedCuboid> cuboids, double totalWeight, Vec3 entityPosition, float bodyYaw, double modelScale, long capturedAt
   ) {
      private Vec3 sample(Random var1) {
         double var2 = var1.nextDouble() * this.totalWeight;

         for (EntityModelSampler.WeightedCuboid var5 : this.cuboids) {
            var2 -= var5.weight;
            if (var2 <= 0.0) {
               return this.toWorld(var5.sample(var1));
            }
         }

         return this.toWorld(this.cuboids.getLast().sample(var1));
      }

      private Vec3 toWorld(Vec3 var1) {
         Vec3 var2 = new Vec3(-var1.x * this.modelScale, (1.501 - var1.y) * this.modelScale, var1.z * this.modelScale);
         return this.entityPosition.add(var2.yRot((float)Math.toRadians((double)(180.0F - this.bodyYaw))));
      }
   }

   private static record WeightedCuboid(Matrix4f transform, float minX, float minY, float minZ, float maxX, float maxY, float maxZ, double weight) {
      private Vec3 sample(Random var1) {
         Vector3f var2 = new Vector3f(
            Mth.lerp(var1.nextFloat(), this.minX, this.maxX) / 16.0F,
            Mth.lerp(var1.nextFloat(), this.minY, this.maxY) / 16.0F,
            Mth.lerp(var1.nextFloat(), this.minZ, this.maxZ) / 16.0F
         );
         this.transform.transformPosition(var2);
         return new Vec3((double)var2.x, (double)var2.y, (double)var2.z);
      }

      private EntityModelSampler.WeightedCuboid withWeight(double var1) {
         return new EntityModelSampler.WeightedCuboid(this.transform, this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ, var1);
      }

      private static EntityModelSampler.WeightedCuboid from(Matrix4f var0, Cube var1) {
         double var2 = Math.max(1.0, (double)((var1.maxX - var1.minX) * (var1.maxY - var1.minY) * (var1.maxZ - var1.minZ)));
         return new EntityModelSampler.WeightedCuboid(new Matrix4f(var0), var1.minX, var1.minY, var1.minZ, var1.maxX, var1.maxY, var1.maxZ, var2);
      }
   }
}
