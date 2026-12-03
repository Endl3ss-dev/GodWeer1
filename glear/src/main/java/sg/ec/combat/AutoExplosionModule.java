package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundClientTickEndPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class AutoExplosionModule extends Module {
   private BlockPos field_35;
   private int Гт;
   private boolean фФ;
   private int ГА;
   private boolean фЮ;
   private int Гг = -1;
   private boolean фъ;
   private AABB с;
   RateLimitedRotationStrategy rateLimitedRotationStrategy = new RateLimitedRotationStrategy();
   private final BooleanSetting preventSelfExplosionSetting;
   private final BooleanSetting keepCrystalInHandSetting;
   private final EventListener<ObsidianPlacedEvent> obsidianPlacedEventListener;
   private final EventListener<PlayerTickEvent> сй;
   private final EventListener<PlayerTickEvent> сЯ;
   private final EventListener<UseItemOnBlockEvent> useItemOnBlockEventListener;
   private final EventListener<EntityAddedEvent> entityAddedEventListener;
   private final EventListener<PacketSendEvent> packetSendEventListener;
   private static final String MODULE_NAME = new String("AutoExplosion");
   private static final String MODULE_DESCRIPTION = new String("Автоматически устанавливает и взрывает кристал");
   private static final String сЩм = new String("Не взрывать себя");
   private static final String сЩь = new String("Оставлять кристал в руке");
   private static final double сЩи = 90.0;
   private static final double сЩе = 0.1;
   private static final double сЩМ = 0.1;
   private static final double сЩч = 0.1;

   private void щ3(PlayerTickEvent var1) {
      if (this.с != null) {
         for (Entity var3 : MC.level.entitiesForRendering()) {
            if (this.М(var3)) {
               return;
            }
         }
      }
   }

   public void щ(ObsidianPlacedEvent var1) {
      if (!MC.player.getCooldowns().isOnCooldown(Items.END_CRYSTAL.getDefaultInstance())) {
         int var2 = this.Б(Items.END_CRYSTAL, true);
         if (var2 != -1) {
            this.field_35 = var1.getPosition();
            this.Гт = var2;
            this.Гг = MC.player.tickCount;
            this.фъ = true;
         }
      }
   }

   public int Б(Item var1, boolean var2) {
      byte var3 = 0;
      int var4 = var2 ? 9 : 36;
      int var5 = -1;

      for (int var6 = var3; var6 < var4; var6++) {
         if (MC.player.getInventory().getItem(var6).getItem() == var1) {
            var5 = var6;
         }
      }

      return var5;
   }

   private void щ5(PlayerTickEvent var1) {
      if (this.фЮ) {
         this.фЮ = false;
         if (!this.keepCrystalInHandSetting.getValue()) {
            MC.player.getInventory().setSelectedSlot(this.ГА);
            MC.gameMode.ensureHasSentCarriedItem();
         }
      } else if (this.field_35 != null) {
         if (MC.level.getBlockState(this.field_35).isAir() || MC.player.tickCount - this.Гг > 8) {
            this.field_35 = null;
            return;
         }

         if (this.фъ) {
            return;
         }

         Vec3 var2 = MC.player.getEyePosition();
         BlockPlacementHit var3 = BlockInteractionResolver.findCrystalPlacement(this.field_35, var2, MC.player.blockInteractionRange());
         if (var3 == null || var3.side() != Direction.UP) {
            return;
         }

         Vec3 var4 = var3.hitVec().subtract(var2);
         float var5 = (float)Mth.wrapDegrees(Math.toDegrees(Math.atan2(var4.z, var4.x)) - 90.0);
         float var6 = (float)(-Math.toDegrees(Math.atan2(var4.y, Math.hypot(var4.x, var4.z))));
         this.rateLimitedRotationStrategy.setAngles(var5, var6);
         DimasikClient.getInstance().getManagers().getRotationRequests().request(this.rateLimitedRotationStrategy, 1, 100);
         this.ГА = MC.player.getInventory().getSelectedSlot();
         MC.player.getInventory().setSelectedSlot(this.Гт);
         MC.gameMode.ensureHasSentCarriedItem();
         MC.gameMode.useItemOn(MC.player, InteractionHand.MAIN_HAND, new BlockHitResult(var3.hitVec(), var3.side(), var3.neighbor(), var3.inside()));
         MC.player.swing(InteractionHand.MAIN_HAND);
         this.фЮ = true;
         if (this.фФ) {
            this.Гт = this.ГА;
            this.фФ = false;
         } else {
            this.field_35 = null;
         }
      }
   }

   private boolean М(Entity var1) {
      if (this.с != null && var1 instanceof EndCrystal && var1.isAlive() && this.с.contains(var1.position())) {
         this.с = null;
         if (this.preventSelfExplosionSetting.getValue() && Math.abs(MC.player.getY() - var1.getY()) < 1.0) {
            return true;
         } else {
            MC.gameMode.attack(MC.player, var1);
            MC.player.swing(InteractionHand.MAIN_HAND);
            return true;
         }
      } else {
         return false;
      }
   }

   private void щ(EntityAddedEvent var1) {
      if (MC.player != null && MC.gameMode != null) {
         this.М(var1.getEntity());
      }
   }

   public AutoExplosionModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.preventSelfExplosionSetting = new BooleanSetting(сЩм, true);
      this.keepCrystalInHandSetting = new BooleanSetting(сЩь, true);
      this.obsidianPlacedEventListener = this::щ;
      this.сй = this::щ5;
      this.сЯ = this::щ3;
      this.useItemOnBlockEventListener = this::method_35;
      this.entityAddedEventListener = this::щ;
      this.packetSendEventListener = this::М;
      this.addSettings(new Setting[]{this.preventSelfExplosionSetting, this.keepCrystalInHandSetting});
   }

   private void method_35(UseItemOnBlockEvent var1) {
      if (!MC.player.getCooldowns().isOnCooldown(Items.END_CRYSTAL.getDefaultInstance())) {
         Block var2 = MC.level.getBlockState(var1.getHitResult().getBlockPos()).getBlock();
         if (var2 == Blocks.OBSIDIAN || var2 == Blocks.BEDROCK) {
            this.с = new AABB(var1.getHitResult().getBlockPos().relative(Direction.UP)).expandTowards(0.1, 0.1, 0.1);
         }
      }
   }

   private void М(PacketSendEvent var1) {
      if (var1.getPacket() instanceof ServerboundClientTickEndPacket) {
         this.фъ = false;
      }
   }
}
