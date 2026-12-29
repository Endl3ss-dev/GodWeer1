package sg.ec.compat;

/** Порт 1.21.4: алиасы на настоящие EntityType 1.21.4 (в 26.x переехали в handlers). */
public final class EntityTypes {
   public static final net.minecraft.world.entity.EntityType<net.minecraft.world.entity.monster.Zombie> ZOMBIE = net.minecraft.world.entity.EntityType.ZOMBIE;
   public static final net.minecraft.world.entity.EntityType<net.minecraft.world.entity.npc.Villager> VILLAGER = net.minecraft.world.entity.EntityType.VILLAGER;
   public static final net.minecraft.world.entity.EntityType<net.minecraft.world.entity.boss.enderdragon.EndCrystal> END_CRYSTAL = net.minecraft.world.entity.EntityType.END_CRYSTAL;
   public static final net.minecraft.world.entity.EntityType<net.minecraft.world.entity.projectile.ThrownEnderpearl> ENDER_PEARL = net.minecraft.world.entity.EntityType.ENDER_PEARL;
   public static final net.minecraft.world.entity.EntityType<net.minecraft.world.entity.projectile.FireworkRocketEntity> FIREWORK_ROCKET = net.minecraft.world.entity.EntityType.FIREWORK_ROCKET;

   private EntityTypes() {
   }
}
