package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public final class AutoExtinguishModule extends Module {
   private final BooleanSetting autoExtinguishSetting;
   private final KeybindSetting extinguishKeybindSetting;
   private final SliderSetting searchRadiusSetting;
   private final SliderSetting extinguishIntervalTicksSetting;
   private final BooleanSetting aimAtFireSetting;
   private final BooleanSetting prioritizeFireAtFeetSetting;
   private final BooleanSetting pauseWhileUsingItemSetting;
   private final RateLimitedRotationStrategy rateLimitedRotationStrategy;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<InputKeyEvent> inputKeyEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private int Гю;
   private int Гм;
   private boolean фЪ;
   private BlockPos э;
   private static final String MODULE_NAME = new String("AutoExtinguish");
   private static final String MODULE_DESCRIPTION = new String("Автоматически сбивает рукой обычный и синий огонь рядом");
   private static final String а0ю = new String("Автотушение");
   private static final String а0м = new String("Клавиша тушения");
   private static final String а0ь = new String("Радиус поиска");
   private static final float а0и = 4.0F;
   private static final float а0е = 5.0F;
   private static final float а0М = 0.1F;
   private static final String а0ч = new String("Интервал тушения (тики)");
   private static final float а0п = 10.0F;
   private static final String а0Ы = new String("Наводиться на огонь");
   private static final String а0诶 = new String("Сначала огонь у ног");
   private static final String а0Б = new String("Пауза при использовании предмета");
   private static final float а0西 = 5.0F;
   private static final float а0К = 5.0F;
   private static final float а0弟 = 0.7F;
   private static final double а0О = 0.6;
   private static final int а0В = 16733440;
   private static final double а0Ь = 0.6;
   private static final int а0У = 16733440;

   private void 衣ы(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null && MC.gameMode != null) {
         if (this.Гм > 0 && --this.Гм == 0) {
            this.э = null;
         }

         this.Гю = Math.min(this.Гю + 1, 11);
         if (MC.gui.screen() == null
            && (!this.pauseWhileUsingItemSetting.getValue() || !MC.player.isUsingItem())
            && (this.autoExtinguishSetting.getValue() || this.фЪ)) {
            if (this.фЪ || !((float)this.Гю < this.extinguishIntervalTicksSetting.getValue())) {
               BlockPos var2 = this.method_412__BlockPos_8chxhf();
               if (var2 == null) {
                  this.фЪ = false;
                  this.ъ4();
               } else {
                  if (this.aimAtFireSetting.getValue()) {
                     Vec3 sx = Vec3.atCenterOf(var2).subtract(MC.player.getEyePosition());
                     float sxx = (float)Math.toDegrees(Math.atan2(-sx.x, sx.z));
                     float sxxx = (float)(-Math.toDegrees(Math.atan2(sx.y, Math.hypot(sx.x, sx.z))));
                     this.rateLimitedRotationStrategy.setAngles(sxx, sxxx);
                     if (!DimasikClient.getInstance().getManagers().getRotationRequests().request(this.rateLimitedRotationStrategy, 2, 1)) {
                        return;
                     }

                     if (Math.abs(Mth.wrapDegrees(MC.player.getYRot() - sxx)) > 5.0F || Math.abs(MC.player.getXRot() - sxxx) > 5.0F) {
                        return;
                     }
                  } else {
                     this.ъ4();
                  }

                  MC.gameMode.ensureHasSentCarriedItem();
                  if (MC.gameMode.startDestroyBlock(var2, Direction.UP)) {
                     this.э = var2;
                     this.Гм = 5;
                     MC.player.swing(InteractionHand.MAIN_HAND);
                     MC.player.playSound(SoundEvents.FIRE_EXTINGUISH, 0.7F, 1.0F);
                  }

                  this.Гю = 0;
                  this.фЪ = false;
               }
            }
         } else {
            this.ъ4();
         }
      } else {
         this.ъВ();
      }
   }

   private BlockPos method_412__BlockPos_8chxhf() {
      BlockPos var1 = MC.player.blockPosition();
      double var2 = (double)(this.searchRadiusSetting.getValue() * this.searchRadiusSetting.getValue());
      Vec3 var4 = MC.player.getEyePosition();
      if (this.prioritizeFireAtFeetSetting.getValue()) {
         for (BlockPos var8 : new BlockPos[]{var1, var1.above()}) {
            if (this.弟(var8) && var4.distanceToSqr(Vec3.atCenterOf(var8)) <= var2) {
               return var8;
            }
         }
      }

      BlockPos var11 = null;
      int var12 = (int)Math.ceil((double)this.searchRadiusSetting.getValue().floatValue());

      for (BlockPos var14 : BlockPos.betweenClosed(var1.offset(-var12, -var12, -var12), var1.offset(var12, var12, var12))) {
         if (this.弟(var14)) {
            double var9 = var4.distanceToSqr(Vec3.atCenterOf(var14));
            if (var9 <= var2) {
               var2 = var9;
               var11 = var14.immutable();
            }
         }
      }

      return var11;
   }

   public AutoExtinguishModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.autoExtinguishSetting = new BooleanSetting(а0ю, true);
      this.extinguishKeybindSetting = new KeybindSetting(а0м);
      this.searchRadiusSetting = new SliderSetting(а0ь, 4.0F, 1.0F, 5.0F).withStep(0.1F);
      this.extinguishIntervalTicksSetting = new SliderSetting(а0ч, 1.0F, 0.0F, 10.0F).withStep(1.0F);
      this.aimAtFireSetting = new BooleanSetting(а0Ы, true);
      this.prioritizeFireAtFeetSetting = new BooleanSetting(а0诶, true);
      this.pauseWhileUsingItemSetting = new BooleanSetting(а0Б, true);
      this.rateLimitedRotationStrategy = new RateLimitedRotationStrategy();
      this.playerTickEventListener = this::衣ы;
      this.inputKeyEventListener = this::г;
      this.worldRenderEventListener = this::Жр;
      this.addSettings(
         new Setting[]{
            this.autoExtinguishSetting,
            this.extinguishKeybindSetting,
            this.searchRadiusSetting,
            this.extinguishIntervalTicksSetting,
            this.aimAtFireSetting,
            this.prioritizeFireAtFeetSetting,
            this.pauseWhileUsingItemSetting
         }
      );
   }

   private boolean 弟(BlockPos var1) {
      if (!MC.level.hasChunkAt(var1)) {
         return false;
      } else {
         BlockState var2 = MC.level.getBlockState(var1);
         return var2.is(Blocks.FIRE) || var2.is(Blocks.SOUL_FIRE);
      }
   }

   private void ъ4() {
      DimasikClient.getInstance().getManagers().getRotationRequests().complete(this.rateLimitedRotationStrategy);
   }

   private void Жр(WorldRenderEvent var1) {
      if (MC.level != null && MC.player != null && this.э != null && this.Гм > 0) {
         double var2 = (double)this.э.getX();
         double var4 = (double)this.э.getY();
         double var6 = (double)this.э.getZ();
         int var8 = 255 * this.Гм / 5;
         WorldGeometryRenderer.drawBoxOutlineWithNormals(
            var1.getPoseStack(),
            var1.getBuffers().getBuffer(XrayRenderTypes.LINES),
            var1.getCameraPosition(),
            var2,
            var4,
            var6,
            var2 + 1.0,
            var4 + 0.6,
            var6 + 1.0,
            var8 << 24 | 16733440
         );
         WorldGeometryRenderer.drawBox(
            var1.getPoseStack(),
            var1.getBuffers().getBuffer(XrayRenderTypes.QUADS),
            var1.getCameraPosition(),
            var2,
            var4,
            var6,
            var2 + 1.0,
            var4 + 0.6,
            var6 + 1.0,
            var8 / 5 << 24 | 16733440,
            true
         );
      }
   }

   @Override
   public void onDisable() {
      this.ъВ();
   }

   private void г(InputKeyEvent var1) {
      if (MC.gui.screen() == null
         && var1.getAction() == 1
         && this.extinguishKeybindSetting.getValue() != -1
         && var1.getKeyCode() == this.extinguishKeybindSetting.getValue()) {
         this.фЪ = true;
      }
   }

   @Override
   public void onEnable() {
      this.ъВ();
   }

   private void ъВ() {
      this.Гю = this.Гм = 0;
      this.фЪ = false;
      this.э = null;
      this.ъ4();
   }
}
