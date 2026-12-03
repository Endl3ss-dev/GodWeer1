package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.common.ServerboundPongPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class BacktrackModule extends Module {
   private static final int аШ = 20;
   private static final float аа = 0.0F;
   private static final boolean Нл = false;
   private static final boolean НД = false;
   private static final boolean НШ = false;
   private static final float ас = 0.0F;
   private static final String MODULE_NAME = new String("Backtrack");
   private final Map<Player, ArrayDeque<Vec3>> н = new HashMap<>();
   private final ArrayDeque<BacktrackModule.DelayedPacket> 必 = new ArrayDeque<>();
   private final ThreadLocal<Boolean> З = ThreadLocal.withInitial(() -> false);
   private Player с;
   private ClientLevel Д;
   private Player х;
   private final EventListener<PlayerTickEvent> playerTickEventListener = this::м;
   private final EventListener<WorldRenderEvent> worldRenderEventListener = this::д;
   private final EventListener<PacketSendEvent> packetSendEventListener = this::Ы;
   private final EventListener<ClientWorldTickEvent> clientWorldTickEventListener = var1 -> this.ЛИ();
   private final EventListener<Frame240HzEvent> frame240HzEventListener = var1 -> this.ю(false);
   private static final String MODULE_DESCRIPTION = new String("Сохраняет прошлые позиции игроков для BackTrack");
   public static final List<EntityPositionHistory> к = new ArrayList<>();
   private static final float аао = 0.1F;
   private static final long ааЪ = 1000000L;

   public static EntityPositionHistory method_440__C_9EXAYib0EUUDN8wJ_1nw2ttx(Entity var0) {
      if (var0 == null) {
         return null;
      } else {
         for (EntityPositionHistory var2 : к) {
            if (var2.л == var0) {
               return var2;
            }
         }

         return null;
      }
   }

   public BacktrackModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
   }

   @Override
   public void onEnable() {
      this.ЛГ();
      synchronized (this.必) {
         this.必.clear();
      }

      this.Д = MC.level;
      this.х = MC.player;
   }

   private void ЛИ() {
      if (this.Д != MC.level || this.х != MC.player) {
         this.ЛГ();
         this.Д = MC.level;
         this.х = MC.player;
      }

      this.ю(false);
   }

   private void Ы(PacketSendEvent var1) {
      if (!var1.isCancelled()
         && !this.З.get()
         && MC.player != null
         && MC.level != null
         && MC.getConnection() != null
         && !MC.isLocalServer()
         && var1.getPacket() instanceof ServerboundPongPacket var2) {
         synchronized (this.必) {
            if (this.isEnabled()) {
               long var4 = System.nanoTime();
               boolean var6 = ThreadLocalRandom.current().nextFloat() < 0.1F;
               if (var6 || !this.必.isEmpty()) {
                  long var7 = var4 + (var6 ? (long)ThreadLocalRandom.current().nextInt(30, 70) * 1000000L : 0L);
                  if (!this.必.isEmpty()) {
                     var7 = Math.max(var7, this.必.getLast().sendAt());
                  }

                  this.必.addLast(new BacktrackModule.DelayedPacket(var2, MC.getConnection(), var7));
                  var1.setCancelled(true);
               }
            } else {
               this.ю(true);
            }
         }
      }
   }

   private void м(PlayerTickEvent var1) {
      this.ЛИ();
      if (MC.level != null && MC.player != null) {
         this.Л4();
         AttackAuraModule var2 = DimasikClient.getInstance().getManagers().getModules().getAttackAura();
         this.с = var2 != null && var2.isEnabled() && var2.method_420__LivingEntity_2zo57r() instanceof Player var3 && this.к((Entity)var3) ? var3 : null;
         к.removeIf(var1x -> !this.к(var1x.л) || var1x.л != this.с);
         this.method_440__void(this.с);
         int var5 = this.Де();
         к.forEach(var1x -> var1x.method_33_434(var5));
      }
   }

   public static Vec3 method_440__Vec3_1tpvibv(EntityPositionHistory var0) {
      if (var0 != null && var0.л != null) {
         return MC.player != null && !var0.ЗИ.isEmpty()
            ? var0.ЗИ
               .stream()
               .min(Comparator.comparingDouble(var0x -> var0x.ж.distanceToSqr(MC.player.position())))
               .map(var0x -> var0x.ж)
               .orElse(var0.л.position())
            : var0.л.position();
      } else {
         return Vec3.ZERO;
      }
   }

   private void д(WorldRenderEvent var1) {
      if (MC.level != null && MC.player != null && this.Д == MC.level) {
         for (EntityPositionHistory var3 : к) {
            if (this.к(var3.л)) {
               var3.В(var1, 1.0F);
            }
         }
      }
   }

   private void method_440__void(Player var1) {
      if (this.к((Entity)var1) && method_440__C_9EXAYib0EUUDN8wJ_1nw2ttx(var1) == null) {
         к.add(new EntityPositionHistory(var1));
      }
   }

   private void Л4() {
      this.н.keySet().removeIf(var1x -> !this.к((Entity)var1x));
      int var1 = this.Де();

      for (Player var3 : MC.level.players()) {
         if (this.к((Entity)var3)) {
            ArrayDeque<Vec3> var4 = this.н.computeIfAbsent(var3, var0 -> new ArrayDeque<>());
            var4.addLast(var3.position());

            while (var4.size() > var1) {
               var4.removeFirst();
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.ю(true);
      this.ЛГ();
      this.Д = null;
      this.х = null;
   }

   public Vec3 method_440__Vec3_1tpvibv(Entity var1) {
      if (var1 == null) {
         return null;
      } else {
         EntityPositionHistory var2 = method_440__C_9EXAYib0EUUDN8wJ_1nw2ttx(var1);
         return this.isEnabled() && this.к(var1) && var2 != null ? method_440__Vec3_1tpvibv(var2) : var1.position();
      }
   }

   private void ЛГ() {
      к.clear();
      this.н.clear();
      this.с = null;
   }

   public int Де() {
      return 20;
   }

   private void ю(boolean var1) {
      synchronized (this.必) {
         while (!this.必.isEmpty()) {
            BacktrackModule.DelayedPacket var3 = this.必.getFirst();
            if (var3.connection() == MC.getConnection() && var3.connection().getConnection().isConnected()) {
               if (!var1 && System.nanoTime() < var3.sendAt()) {
                  break;
               }

               this.必.removeFirst();
               this.З.set(true);

               try {
                  var3.connection().send(var3.packet());
               } finally {
                  this.З.remove();
               }
            } else {
               this.必.removeFirst();
            }
         }
      }
   }

   public Vec3 р(Entity var1, int var2) {
      if (var1 == null) {
         return null;
      } else {
         ArrayDeque<Vec3> var3 = this.н.get(var1);
         if (this.isEnabled() && this.к(var1) && var3 != null && !var3.isEmpty()) {
            int var4 = var3.size() - 1 - Math.clamp((long)var2, 0, var3.size() - 1);
            return var3.stream().skip((long)var4).findFirst().orElse(var1.position());
         } else {
            return var1.position();
         }
      }
   }

   public EntityPositionHistory method_440__C_9EXAYib0EUUDN8wJ_1nw2ttx() {
      return method_440__C_9EXAYib0EUUDN8wJ_1nw2ttx(this.с);
   }

   private boolean к(Entity var1) {
      return MC.level != null && var1 instanceof Player && var1 != MC.player && var1.isAlive() && !var1.isRemoved() && MC.level.getEntity(var1.getId()) == var1;
   }

   public boolean к(Player var1) {
      if (this.isEnabled() && MC.player != null && MC.gameMode != null && this.к((Entity)var1)) {
         EntityPositionHistory var2 = method_440__C_9EXAYib0EUUDN8wJ_1nw2ttx(var1);
         return var2 != null && !var2.ЗИ.isEmpty() && var2.method_44e__boolean(var2.ЗИ.getFirst());
      } else {
         return false;
      }
   }

   private static record DelayedPacket(ServerboundPongPacket packet, ClientPacketListener connection, long sendAt) {
   }
}
