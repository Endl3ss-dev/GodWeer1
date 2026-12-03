package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.game.ClientboundLevelParticlesPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import org.joml.Vector2f;

public class HolyWorldHelperModule extends Module {
   private final ActionSetting menuKeybindSetting;
   private final KeybindSetting Ж;
   private final KeybindSetting stunKeybindSetting;
   private final KeybindSetting explosiveTrapKeybindSetting;
   private final KeybindSetting chorusTrapKeybindSetting;
   private final KeybindSetting snowballSetting;
   private final KeybindSetting shulkerBackpackSetting;
   private final BooleanSetting fullStopSetting;
   private final BooleanSetting effectTimersSetting;
   private final Queue<HolyWorldHelperModule.DetectedItem> pendingItemDetections;
   private final List<TimedWorldItemMarker> itemMarkers;
   private final HolyWorldStunRenderer field_417__o8BfHD0tZDWM7g5A_15q7jz3;
   private ClientLevel а;
   private HolyWorldHelperModule.UseState useState;
   private Item Н;
   private int НЛ;
   private int НO;
   private long Еъ;
   private final EventListener<InputKeyEvent> inputKeyEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<MovementInputEvent> movementInputEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private static final String MODULE_NAME = new String("HolyWorld Helper");
   private static final String MODULE_DESCRIPTION = new String("Помощник для сервера HolyWorld");
   private static final String ЗЬп = new String("Бинд меню");
   private static final String ЗЬЫ = new String("Штучка");
   private static final String ЗЬ诶 = new String("Стан");
   private static final String ЗЬБ = new String("Взрывная трапка");
   private static final String ЗЬ西 = new String("Трапка (Хорус)");
   private static final String ЗЬК = new String("Снежок");
   private static final String ЗЬ弟 = new String("Рюкзак (Шалкер)");
   private static final String ЗЬО = new String("Полная остановка");
   private static final String ЗЬВ = new String("Таймеры эффектов");
   private static final String ЗЬЬ = new String("HolyWorld");
   private static final String ЗЬУ = new String("Штучка");
   private static final String ЗЬб = new String("Стан");
   private static final String ЗЬС = new String("Взрывная трапка");
   private static final String ЗЬд = new String("Трапка (Хорус)");
   private static final String ЗЬИ = new String("Снежок");
   private static final String ЗЬ9 = new String("Рюкзак (Шалкер)");
   private static final String ЗЬк = new String("minecraft:entity.generic.explode");
   private static final long ЗЬ3 = 15000L;
   private static final long ЗЬ衣 = 11000L;
   private static final String ЗЬХ = new String("minecraft:block.beacon.deactivate");
   private static final float ЗЬ1 = 1.5F;
   private static final long ЗЬн = 15000L;
   private static final long ЗЬ_ = 11000L;
   private static final double ЗЬ0 = 1000.0;
   private static final String ЗЬу = new String("%.1fs");
   private static final double ЗЬI = 10.0;
   private static final double ЗЬы = 10.0;
   private static final float ЗЬш = 34.0F;
   private static final float ЗЬц = 24.0F;
   private static final float ЗУЕ = 0.5F;
   private static final float ЗУЗ = 0.5F;
   private static final float ЗУН = 9.0F;
   private static final double ЗУЩ = 205.0;
   private static final float ЗУа = 7.0F;
   private static final double ЗУс = 140.0;
   private static final float ЗУх = 7.0F;
   private static final double ЗУ必 = 38.0;
   private static final float ЗУП = 6.0F;
   private static final float ЗУф = 4.0F;
   private static final float ЗУл = 27.0F;
   private static final float ЗУД = 4.0F;
   private static final double ЗУШ = 255.0;
   private static final String ЗУР = new String("null");
   private static final String ЗУз = new String("(?:-|#)(\\d+)");
   private static final long ЗУр = 100L;
   private static final double ЗУГ = 2.25;

   public List<BoundItemEntry> method_5f__List_1wvunsu() {
      return List.of(
         new BoundItemEntry(Items.FIRE_CHARGE, this.Ж.getValue()),
         new BoundItemEntry(Items.NETHER_STAR, this.stunKeybindSetting.getValue()),
         new BoundItemEntry(Items.PRISMARINE_SHARD, this.explosiveTrapKeybindSetting.getValue()),
         new BoundItemEntry(Items.POPPED_CHORUS_FRUIT, this.chorusTrapKeybindSetting.getValue()),
         new BoundItemEntry(Items.SNOWBALL, this.snowballSetting.getValue()),
         new BoundItemEntry(Items.SHULKER_BOX, this.shulkerBackpackSetting.getValue())
      );
   }

   private void аИ() {
      if (this.НЛ != -1 && this.НO != -1) {
         MC.gameMode.handleContainerInput(MC.player.containerMenu.containerId, this.НЛ, this.НO, ContainerInput.SWAP, MC.player);
         if (MC.gui.screen() == null) {
            MC.player.connection.send(new ServerboundContainerClosePacket(MC.player.containerMenu.containerId));
         }
      }

      this.аГ();
   }

   private void г(HolyWorldHelperModule.DetectedItem detection) {
      if (!this.itemMarkers.stream().anyMatch(var1x -> var1x.item() == detection.item() && var1x.position().distanceToSqr(detection.position()) < 2.25)) {
         this.itemMarkers
            .add(new TimedWorldItemMarker(detection.item(), detection.position(), this.кж(), this.l(), System.currentTimeMillis() + detection.duration()));
      }
   }

   @Override
   public void onDisable() {
      this.pendingItemDetections.clear();
      this.itemMarkers.clear();
      this.field_417__o8BfHD0tZDWM7g5A_15q7jz3.method_37_44f();
      this.а = null;
      if (this.useState == HolyWorldHelperModule.UseState.RESTORE && this.гЭ()) {
         this.аИ();
      } else {
         this.аГ();
      }
   }

   private int м(int var1) {
      return var1 < 9 ? var1 + 36 : var1;
   }

   private void аЕ() {
      MC.gui
         .setScreen(
            new ItemBindScreen(
               MC.gui.screen(),
               ЗЬЬ,
               List.of(
                  new ItemBindScreen.BindEntry(ЗЬУ, ItemBindScreen.BindCategory.ITEMS, Items.FIRE_CHARGE.getDefaultInstance(), this.Ж),
                  new ItemBindScreen.BindEntry(ЗЬб, ItemBindScreen.BindCategory.ITEMS, Items.NETHER_STAR.getDefaultInstance(), this.stunKeybindSetting),
                  new ItemBindScreen.BindEntry(
                     ЗЬС, ItemBindScreen.BindCategory.ITEMS, Items.PRISMARINE_SHARD.getDefaultInstance(), this.explosiveTrapKeybindSetting
                  ),
                  new ItemBindScreen.BindEntry(
                     ЗЬд, ItemBindScreen.BindCategory.ITEMS, Items.POPPED_CHORUS_FRUIT.getDefaultInstance(), this.chorusTrapKeybindSetting
                  ),
                  new ItemBindScreen.BindEntry(ЗЬИ, ItemBindScreen.BindCategory.ITEMS, Items.SNOWBALL.getDefaultInstance(), this.snowballSetting),
                  new ItemBindScreen.BindEntry(ЗЬ9, ItemBindScreen.BindCategory.OTHER, Items.SHULKER_BOX.getDefaultInstance(), this.shulkerBackpackSetting)
               )
            )
         );
   }

   private boolean г(KeybindSetting var1, int var2) {
      return var1.getValue() >= 0 && var1.getValue() == var2;
   }

   private void аГ() {
      this.useState = HolyWorldHelperModule.UseState.IDLE;
      this.Н = null;
      this.НЛ = -1;
      this.НO = -1;
      this.Еъ = 0L;
   }

   private String кж() {
      return MC.level == null ? ЗУР : MC.level.dimension().identifier().getPath();
   }

   private static String г(ClientboundSoundPacket var0) {
      Identifier var1 = ((SoundEvent)var0.getSound().value()).location();
      return var1 == null ? "" : var1.toString();
   }

   public HolyWorldHelperModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.menuKeybindSetting = new ActionSetting(ЗЬп).onAction(this::аЕ).method_418__ActionSetting_1k40qf3();
      this.Ж = new KeybindSetting(ЗЬЫ);
      this.stunKeybindSetting = new KeybindSetting(ЗЬ诶);
      this.explosiveTrapKeybindSetting = new KeybindSetting(ЗЬБ);
      this.chorusTrapKeybindSetting = new KeybindSetting(ЗЬ西);
      this.snowballSetting = new KeybindSetting(ЗЬК);
      this.shulkerBackpackSetting = new KeybindSetting(ЗЬ弟);
      this.fullStopSetting = new BooleanSetting(ЗЬО, false);
      this.effectTimersSetting = new BooleanSetting(ЗЬВ, true);
      this.pendingItemDetections = new ConcurrentLinkedQueue<>();
      this.itemMarkers = new ArrayList<>();
      this.field_417__o8BfHD0tZDWM7g5A_15q7jz3 = new HolyWorldStunRenderer();
      this.useState = HolyWorldHelperModule.UseState.IDLE;
      this.НЛ = -1;
      this.НO = -1;
      this.inputKeyEventListener = this::ш;
      this.playerTickEventListener = this::method_5f;
      this.movementInputEventListener = this::т;
      this.packetReceiveEventListener = this::м;
      this.hudRenderEventListener = this::ш;
      this.worldRenderEventListener = this::с;
      this.addSettings(
         new Setting[]{
            this.menuKeybindSetting,
            this.Ж,
            this.stunKeybindSetting,
            this.explosiveTrapKeybindSetting,
            this.chorusTrapKeybindSetting,
            this.snowballSetting,
            this.shulkerBackpackSetting,
            this.fullStopSetting,
            this.effectTimersSetting
         }
      );
      List.of(
            this.Ж, this.stunKeybindSetting, this.explosiveTrapKeybindSetting, this.chorusTrapKeybindSetting, this.snowballSetting, this.shulkerBackpackSetting
         )
         .forEach(var0 -> var0.visibleWhen(() -> false));
   }

   private Item г(int var1) {
      if (this.г(this.Ж, var1)) {
         return Items.FIRE_CHARGE;
      } else if (this.г(this.stunKeybindSetting, var1)) {
         return Items.NETHER_STAR;
      } else if (this.г(this.explosiveTrapKeybindSetting, var1)) {
         return Items.PRISMARINE_SHARD;
      } else if (this.г(this.chorusTrapKeybindSetting, var1)) {
         return Items.POPPED_CHORUS_FRUIT;
      } else if (this.г(this.snowballSetting, var1)) {
         return Items.SNOWBALL;
      } else {
         return this.г(this.shulkerBackpackSetting, var1) ? Items.SHULKER_BOX : null;
      }
   }

   private void м(PacketReceiveEvent var1) {
      if (this.effectTimersSetting.getValue()) {
         if (var1.getPacket() instanceof ClientboundSoundPacket var2) {
            String var7 = г(var2);
            float var4 = var2.getVolume();
            float var5 = var2.getPitch();
            BlockPos var6 = BlockPos.containing(var2.getX(), var2.getY(), var2.getZ());
            if (var7.contains(ЗЬк) && (var4 == 1.0F || var5 == 1.0F)) {
               this.pendingItemDetections.add(new HolyWorldHelperModule.DetectedItem(Items.NETHER_STAR, Vec3.atCenterOf(var6), 15000L));
               this.pendingItemDetections.add(new HolyWorldHelperModule.DetectedItem(Items.PRISMARINE_SHARD, Vec3.atCenterOf(var6.above()), 11000L));
            }

            if (var7.contains(ЗЬХ) && (var4 == 1.5F || var5 == 1.0F)) {
               this.pendingItemDetections.add(new HolyWorldHelperModule.DetectedItem(Items.NETHER_STAR, Vec3.atCenterOf(var6), 15000L));
            }
         } else if (var1.getPacket() instanceof ClientboundLevelParticlesPacket var7x && this.г(var7x)) {
            this.pendingItemDetections
               .add(new HolyWorldHelperModule.DetectedItem(Items.PRISMARINE_SHARD, new Vec3(var7x.getX(), var7x.getY(), var7x.getZ()), 11000L));
         }
      }
   }

   public boolean г西() {
      if (this.гЭ() && this.useState == HolyWorldHelperModule.UseState.IDLE && this.method_32(Items.POPPED_CHORUS_FRUIT) != -1) {
         this.Н = Items.POPPED_CHORUS_FRUIT;
         this.useState = HolyWorldHelperModule.UseState.USE;
         return true;
      } else {
         return false;
      }
   }

   private void ав() {
      int var1 = this.method_32(this.Н);
      if (var1 == -1) {
         this.аГ();
      } else {
         int var2 = MC.player.getInventory().selected;
         MC.player.setSprinting(false);
         this.НЛ = this.м(var1);
         this.НO = var2;
         MC.gameMode.handleContainerInput(MC.player.containerMenu.containerId, this.НЛ, this.НO, ContainerInput.SWAP, MC.player);
         MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
         MC.player.swing(InteractionHand.MAIN_HAND);
         if (MC.gui.screen() == null) {
            MC.player.connection.send(new ServerboundContainerClosePacket(MC.player.containerMenu.containerId));
         }

         this.Еъ = System.currentTimeMillis() + 100L;
         this.useState = HolyWorldHelperModule.UseState.RESTORE;
      }
   }

   private void method_5f(PlayerTickEvent var1) {
      if (!this.гЭ()) {
         this.аГ();
         this.pendingItemDetections.clear();
         this.itemMarkers.clear();
         this.field_417__o8BfHD0tZDWM7g5A_15q7jz3.method_37_44f();
         this.а = null;
      } else {
         if (this.а != MC.level) {
            this.pendingItemDetections.clear();
            this.itemMarkers.clear();
            this.field_417__o8BfHD0tZDWM7g5A_15q7jz3.method_37_44f();
            this.а = MC.level;
         }

         HolyWorldHelperModule.DetectedItem var2;
         while ((var2 = this.pendingItemDetections.poll()) != null) {
            this.г(var2);
         }

         long var3 = System.currentTimeMillis();
         Iterator var5 = this.itemMarkers.iterator();

         while (var5.hasNext()) {
            TimedWorldItemMarker var6 = (TimedWorldItemMarker)var5.next();
            if (var6.expiresAt() <= var3) {
               if (var6.item() == Items.NETHER_STAR) {
                  this.field_417__o8BfHD0tZDWM7g5A_15q7jz3.Д(var6.position());
               }

               var5.remove();
            }
         }

         if (this.useState == HolyWorldHelperModule.UseState.USE) {
            this.ав();
         } else if (this.useState == HolyWorldHelperModule.UseState.RESTORE && System.currentTimeMillis() >= this.Еъ) {
            this.аИ();
         }
      }
   }

   private int method_32(Item var1) {
      if (MC.player != null && var1 != null) {
         for (int var2 = 0; var2 < 36; var2++) {
            if (MC.player.getInventory().getItem(var2).is(var1)) {
               return var2;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   private void ш(InputKeyEvent var1) {
      if (var1.getAction() == 1 && var1.getKeyCode() >= 0 && MC.gui.screen() == null && this.гЭ() && this.useState == HolyWorldHelperModule.UseState.IDLE) {
         Item var2 = this.г(var1.getKeyCode());
         if (var2 != null && this.method_32(var2) != -1) {
            this.Н = var2;
            this.useState = HolyWorldHelperModule.UseState.USE;
         }
      }
   }

   private boolean г(ClientboundLevelParticlesPacket var1) {
      return var1.getParticle().getType() == ParticleTypes.POOF
         || var1.getParticle().getType() == ParticleTypes.EXPLOSION
         || var1.getParticle().getType() == ParticleTypes.EXPLOSION_EMITTER;
   }

   private void ш(HudRenderEvent var1) {
      if (this.effectTimersSetting.getValue() && var1.getGraphics() != null && MC.level != null) {
         String var2 = this.кж();
         int var3 = this.l();

         for (TimedWorldItemMarker var5 : this.itemMarkers) {
            if (var5.world().equals(var2) && (var5.anarchy() < 0 || var3 < 0 || var5.anarchy() == var3)) {
               Vector2f var6 = ScreenProjection.projectToScreen(var5.position());
               if (var6 != null) {
                  double var7 = Math.max(0.0, (double)(var5.expiresAt() - System.currentTimeMillis()) / 1000.0);
                  String var9 = String.format(Locale.US, ЗЬу, (double)Math.round(var7 * 10.0) / 10.0);
                  float var10 = 34.0F + GuiRenderContext.getTextWidth(SdfFonts.medium(), var9, 12);
                  float var11 = 24.0F;
                  float var12 = var6.x - var10 * 0.5F;
                  float var13 = var6.y - var11 * 0.5F;
                  GuiRenderContext.drawShadow(var12, var13, var10, var11, 9.0F, ColorUtils.packArgb(0, 0, 0, 205.0));
                  GuiRenderContext.drawRoundedRect(var12, var13, var10, var11, 7.0F, ColorUtils.packArgb(9, 14, 22, 140.0));
                  GuiRenderContext.drawOutline(var12, var13, var10, var11, 1.0F, 7.0F, ColorUtils.packArgb(93, 184, 255, 38.0));
                  GuiRenderContext.drawItem(var5.item().getDefaultInstance(), var12 + 6.0F, var13 + 4.0F, 1.0F, false);
                  GuiRenderContext.drawText(SdfFonts.medium(), var9, var12 + 27.0F, var13 + 4.0F, 12, ColorUtils.packArgb(232, 246, 255, 255.0));
               }
            }
         }
      }
   }

   private int l() {
      if (MC.level == null) {
         return -1;
      } else {
         Objective var1 = MC.level.getScoreboard().getDisplayObjective(DisplaySlot.SIDEBAR);
         if (var1 == null) {
            return -1;
         } else {
            Matcher var2 = Pattern.compile(ЗУз).matcher(var1.getDisplayName().getString());
            return var2.find() ? Integer.parseInt(var2.group(1)) : -1;
         }
      }
   }

   private void т(MovementInputEvent var1) {
      if (this.useState != HolyWorldHelperModule.UseState.IDLE && this.fullStopSetting.getValue()) {
         var1.setForwardImpulse(0.0F);
         var1.setLeftImpulse(0.0F);
         var1.setForwardPressed(false);
         var1.setBackwardPressed(false);
         var1.setLeftPressed(false);
         var1.setRightPressed(false);
      }
   }

   private boolean гЭ() {
      return MC.player != null && MC.level != null && MC.gameMode != null && MC.getConnection() != null;
   }

   private void с(WorldRenderEvent var1) {
      if (this.effectTimersSetting.getValue() && MC.level != null) {
         ArrayList var2 = new ArrayList();
         String var3 = this.кж();
         int var4 = this.l();

         for (TimedWorldItemMarker var6 : this.itemMarkers) {
            if (var6.item() == Items.NETHER_STAR && var6.world().equals(var3) && (var6.anarchy() < 0 || var4 < 0 || var6.anarchy() == var4)) {
               var2.add(var6.position());
            }
         }

         this.field_417__o8BfHD0tZDWM7g5A_15q7jz3.б(var1, var2);
      }
   }

   private static record DetectedItem(Item item, Vec3 position, long duration) {
   }

   private static enum UseState {
      IDLE,
      USE,
      RESTORE;
   }
}
