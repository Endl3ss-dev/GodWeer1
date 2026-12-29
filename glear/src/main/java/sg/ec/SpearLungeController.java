package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.phys.Vec3;
import sg.mx.MultiPlayerGameModeAccessor;

public final class SpearLungeController implements MinecraftAccess {
   private static final String Е2н = new String("lunge");
   private Inventory З;
   private Object с;
   private int Еф = -1;
   private Runnable field_445__Runnable_1c18r9t;
   private Object field_445__Object_yenjub;
   private Object 必;
   private long Б;
   private boolean Х;
   private static final double Е23 = 0.458;
   private static final long Е2衣 = 100000000L;
   private static final double Е2Х = 1.0E-8;
   private static final float Е21 = 90.0F;
   private static final List<SpearLungeController> з = new CopyOnWriteArrayList<>();

   public boolean Щ(int var1, int var2, Vec3 var3) {
      if (MC.player != null
         && MC.level != null
         && MC.gameMode != null
         && MC.getConnection() != null
         && var1 >= 0
         && var1 < 36
         && var2 > 0
         && MC.player.containerMenu == MC.player.inventoryMenu
         && MC.player.containerMenu.getCarried().isEmpty()
         && this.Ь(MC.player.getInventory().getItem(var1)) > 0) {
         int var4 = MC.player.getInventory().getSelectedSlot();
         boolean var5 = false;
         float var6 = MC.player.getYRot();
         float var7 = MC.player.getXRot();
         float var8 = var6;
         float var9 = var7;

         boolean var15;
         try {
            ((MultiPlayerGameModeAccessor)MC.gameMode).syncSelectedSlot$drug();
            if (var1 >= 9) {
               MC.gameMode.handleInventoryMouseClick(0, var1, var4, ClickType.SWAP, MC.player);
               var5 = true;
            } else if (var1 != var4) {
               MC.getConnection().send(new ServerboundSetCarriedItemPacket(var1));
            }

            if (var3 != null) {
               Vec3 var10 = var3.subtract(MC.player.getEyePosition());
               if (var10.lengthSqr() > 1.0E-8) {
                  var6 = (float)Math.toDegrees(Math.atan2(var10.z, var10.x)) - 90.0F;
                  var7 = (float)(-Math.toDegrees(Math.atan2(var10.y, var10.horizontalDistance())));
               }
            }

            MC.getConnection().send(new Rot(var6, var7, MC.player.onGround(), MC.player.horizontalCollision));

            for (int var14 = 0; var14 < var2; var14++) {
               MC.getConnection().send(new ServerboundPlayerActionPacket(Action.STAB, BlockPos.ZERO, Direction.DOWN));
            }

            var15 = true;
         } finally {
            if (var6 != var8 || var7 != var9) {
               MC.getConnection().send(new Rot(var8, var9, MC.player.onGround(), MC.player.horizontalCollision));
            }

            if (var5) {
               MC.gameMode.handleInventoryMouseClick(0, var1, var4, ClickType.SWAP, MC.player);
            } else if (var1 != var4) {
               MC.getConnection().send(new ServerboundSetCarriedItemPacket(var4));
            }
         }

         return var15;
      } else {
         return false;
      }
   }

   public void жЯ() {
      this.З = null;
      this.с = null;
      this.Еф = -1;
      this.field_445__Runnable_1c18r9t = null;
      this.field_445__Object_yenjub = this.必 = null;
      this.Х = false;
   }

   public double method_5f__double() {
      int var1 = this.method_33__int();
      return var1 < 0 ? 0.0 : 0.458 * (double)this.Ь(MC.player.getInventory().getItem(var1));
   }

   public int method_432__int() {
      if (MC.player == null) {
         return -1;
      } else {
         int var1 = MC.player.getInventory().getSelectedSlot();
         if (this.Ь(MC.player.getInventory().getItem(var1)) > 0) {
            return var1;
         } else {
            for (int var2 = 0; var2 < 9; var2++) {
               if (this.Ь(MC.player.getInventory().getItem(var2)) > 0) {
                  return var2;
               }
            }

            return -1;
         }
      }
   }

   public static int Щ(Inventory var0, int var1) {
      if (!BotWorldContexts.isBackgroundContext() && MC.player != null && var0 == MC.player.getInventory()) {
         for (SpearLungeController var3 : з) {
            if (var3.З == var0 && var3.с == MC.level && var3.Еф >= 0 && var3.Ь(var0.getItem(var3.Еф)) > 0) {
               return var3.Еф;
            }
         }

         return var1;
      } else {
         return var1;
      }
   }

   public boolean method_43a__boolean() {
      return MC.player != null
         && (MC.player.input.getMoveVector().y > 0.0F || this.Х && MC.screen == null && InventoryInputHelpers.method_427__boolean(MC.options.keyUp));
   }

   public void жь() {
      if (this.field_445__Object_yenjub == null || this.field_445__Object_yenjub == MC.player && this.必 == MC.level) {
         if (this.field_445__Runnable_1c18r9t != null && System.nanoTime() >= this.Б) {
            Runnable var1 = this.field_445__Runnable_1c18r9t;
            this.field_445__Runnable_1c18r9t = null;
            this.Х = true;

            try {
               var1.run();
            } finally {
               this.Х = false;
            }
         }
      } else {
         this.жЯ();
      }
   }

   public boolean Щ(int var1, Runnable var2) {
      if (this.Х) {
         return false;
      } else if (this.field_445__Runnable_1c18r9t != null) {
         return true;
      } else if (var1 < 9) {
         return false;
      } else {
         this.field_445__Object_yenjub = MC.player;
         this.必 = MC.level;
         this.field_445__Runnable_1c18r9t = var2;
         this.Б = System.nanoTime() + 100000000L;
         return true;
      }
   }

   public void Ъ(MovementInputEvent var1) {
      if (this.field_445__Runnable_1c18r9t != null) {
         var1.setForwardImpulse(0.0F);
         var1.setLeftImpulse(0.0F);
         var1.setForwardPressed(false);
         var1.setBackwardPressed(false);
         var1.setLeftPressed(false);
         var1.setRightPressed(false);
         var1.setJumping(false);
         var1.setSprinting(false);
      }
   }

   public boolean Щ(boolean var1) {
      if (var1 && MC.player != null && MC.level != null) {
         if (this.З != MC.player.getInventory() || this.с != MC.level || this.Еф < 0 || this.Ь(MC.player.getInventory().getItem(this.Еф)) <= 0) {
            this.Еф = this.method_432__int();
         }

         this.З = MC.player.getInventory();
         this.с = MC.level;
         if (this.Еф < 0) {
            return false;
         } else {
            MC.player.getInventory().setSelectedSlot(this.Еф);
            if (MC.gameMode != null) {
               MC.gameMode.ensureHasSentCarriedItem();
            }

            return true;
         }
      } else {
         this.З = null;
         this.с = null;
         this.Еф = -1;
         return true;
      }
   }

   public SpearLungeController() {
      з.add(this);
   }

   public int method_33__int() {
      if (MC.player != null && MC.level != null) {
         int var1 = MC.player.getInventory().getSelectedSlot();
         if (this.Ь(MC.player.getInventory().getItem(var1)) > 0) {
            return var1;
         } else {
            for (int var2 = 0; var2 < 36; var2++) {
               if (this.Ь(MC.player.getInventory().getItem(var2)) > 0) {
                  return var2;
               }
            }

            return -1;
         }
      } else {
         return -1;
      }
   }

   public int Щ(int var1, boolean var2, boolean var3) {
      int var4 = this.method_33__int();
      if (var4 >= 0 && MC.player.getFoodData().getFoodLevel() > 6) {
         ItemStack var5 = MC.player.getInventory().getItem(var4);
         int var6 = this.Ь(var5);
         int var7 = var1;
         if (var2) {
            int var8 = Math.max(0, MC.player.getFoodData().getFoodLevel() - 7);
            if (Math.min(10, var1 * var6) > var8) {
               var7 = Math.min(var1, var8 / var6);
            }
         }

         if (var3 && var5.isDamageableItem()) {
            var7 = Math.clamp((long)(var5.getMaxDamage() - var5.getDamageValue() - 5), 0, var7);
         }

         return var7;
      } else {
         return 0;
      }
   }

   public int Ь(ItemStack var1) {
      return MC.level != null && var1.has(DataComponents.PIERCING_WEAPON)
         ? MC.level
            .registryAccess()
            .lookup(Registries.ENCHANTMENT)
            .flatMap(var0 -> var0.get(ResourceKey.create(Registries.ENCHANTMENT, ResourceLocation.withDefaultNamespace(Е2н))))
            .map(var1xx -> EnchantmentHelper.getItemEnchantmentLevel(var1xx, var1))
            .orElse(0)
         : 0;
   }
}
