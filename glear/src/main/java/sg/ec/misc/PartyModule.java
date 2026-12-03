package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class PartyModule extends Module {
   private final BooleanSetting showCosmeticsSetting;
   private final KeybindSetting placeMarkerSetting;
   private final KeybindSetting removeOwnMarkerSetting;
   private final TextSetting markerNameSetting;
   private final SliderSetting markerDurationSecondsSetting;
   private final PartyMarkerRenderer markerOverlay;
   private final EventListener<InputKeyEvent> keyListener;
   private final EventListener<WorldRenderEvent> worldRenderListener;
   private final EventListener<HudRenderEvent> hudRenderListener;
   private static final String MODULE_NAME = new String("Party");
   private static final String MODULE_DESCRIPTION = new String("Общие светящиеся метки для участников IRC-группы");
   private static final String SHOW_COSMETICS_LABEL = new String("Отображать косметику");
   private static final String PLACE_MARKER_LABEL = new String("Поставить метку");
   private static final String REMOVE_OWN_MARKER_LABEL = new String("Убрать свою метку");
   private static final String MARKER_NAME_LABEL = new String("Название метки");
   private static final String DEFAULT_MARKER_NAME = new String("Метка");
   private static final String MARKER_DURATION_LABEL = new String("Время метки (сек)");
   private static final float DEFAULT_DURATION_SECONDS = 60.0F;
   private static final float MIN_DURATION_SECONDS = 15.0F;
   private static final float MAX_DURATION_SECONDS = 180.0F;
   private static final float DURATION_STEP_SECONDS = 5.0F;
   private static final String NOT_IN_PARTY_MESSAGE = new String("Метка не отправлена: вы не состоите в .party.");
   private static final double BLOCK_PICK_RANGE = 256.0;
   private static final double ENTITY_PICK_RANGE = 256.0;
   private static final double MAX_PICK_DISTANCE_SQUARED = 65536.0;
   private static final double FALLBACK_MARKER_Y_OFFSET = 0.035;
   private static final double FACE_MARKER_OFFSET_X = 0.035;
   private static final double FACE_MARKER_OFFSET_Y = 0.035;
   private static final double FACE_MARKER_OFFSET_Z = 0.035;
   private static final long MAX_MARKER_CODEPOINTS = 32L;
   private static final String EMPTY_MARKER_NAME = new String("Метка");
   private static final float MILLIS_PER_SECOND = 1000.0F;
   private static final String MARKER_NOT_READY_MESSAGE = new String("Метка не отправлена: данные игрока или группы ещё не готовы.");

   public void setShowCosmetics(boolean show) {
      this.showCosmeticsSetting.setValue(Boolean.valueOf(show));
   }

   @Override
   public void onDisable() {
      this.markerOverlay.С1();
   }

   private void onInputKey(InputKeyEvent event) {
      if (MC.gui.screen() == null && MC.player != null && MC.level != null && event.getAction() == 1) {
         if (this.removeOwnMarkerSetting.getValue() >= 0 && event.getKeyCode() == this.removeOwnMarkerSetting.getValue()) {
            PartyController.method_418__lPc430LIkyo22MjR_waxm6x().Мк();
         } else if (this.placeMarkerSetting.getValue() >= 0 && event.getKeyCode() == this.placeMarkerSetting.getValue()) {
            PartyController party = PartyController.method_418__lPc430LIkyo22MjR_waxm6x();
            if (!party.И5()) {
               ChatMessages.show(NOT_IN_PARTY_MESSAGE);
            } else {
               long cooldownMillis = party.method_424__long();
               if (cooldownMillis > 0L) {
                  ChatMessages.show("Метка не отправлена: подождите " + cooldownMillis + " мс. перед следующей меткой.");
               } else {
                  HitResult blockHit = MC.player.pick(256.0, 1.0F, false);
                  Vec3 eye = MC.player.getEyePosition();
                  Vec3 lookDelta = MC.player.getViewVector(1.0F).scale(256.0);
                  double pickDistanceSquared = blockHit.getType() == Type.BLOCK ? eye.distanceToSqr(blockHit.getLocation()) : 65536.0;
                  EntityHitResult entityHit = ProjectileUtil.getEntityHitResult(
                     MC.player, eye, eye.add(lookDelta), MC.player.getBoundingBox().expandTowards(lookDelta).inflate(1.0), var0 -> {
                        if (var0 instanceof LivingEntity var1x && var1x.isAlive() && !var0.isSpectator()) {
                           return true;
                        }

                        return false;
                     }, pickDistanceSquared
                  );
                  Vec3 markerPosition = MC.player.position().add(0.0, 0.035, 0.0);
                  if (blockHit instanceof BlockHitResult blockResult && blockHit.getType() == Type.BLOCK) {
                     markerPosition = blockResult.getLocation()
                        .add(
                           (double)blockResult.getDirection().getStepX() * 0.035,
                           (double)blockResult.getDirection().getStepY() * 0.035,
                           (double)blockResult.getDirection().getStepZ() * 0.035
                        );
                  }

                  StringBuilder markerName = new StringBuilder();
                  this.markerNameSetting
                     .getValue()
                     .strip()
                     .codePoints()
                     .filter(var0 -> !Character.isISOControl(var0) && var0 != 167)
                     .limit(32L)
                     .forEach(var1x -> {
                        if (markerName.length() + Character.charCount(var1x) <= 32) {
                           markerName.appendCodePoint(var1x);
                        }
                     });
                  if (markerName.isEmpty()) {
                     markerName.append(EMPTY_MARKER_NAME);
                  }

                  int durationMillis = Math.round(this.markerDurationSecondsSetting.getValue() * 1000.0F);
                  boolean sent = entityHit != null && entityHit.getEntity() instanceof LivingEntity target
                     ? party.И(markerName.toString(), target, durationMillis)
                     : party.И(markerName.toString(), markerPosition.x, markerPosition.y, markerPosition.z, durationMillis);
                  if (!sent) {
                     ChatMessages.show(MARKER_NOT_READY_MESSAGE);
                  }
               }
            }
         }
      }
   }

   public boolean shouldShowCosmetics() {
      return this.showCosmeticsSetting.getValue();
   }

   public void clearMarkers() {
      this.markerOverlay.С1();
   }

   public PartyModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.showCosmeticsSetting = new BooleanSetting(SHOW_COSMETICS_LABEL, true);
      this.placeMarkerSetting = new KeybindSetting(PLACE_MARKER_LABEL);
      this.removeOwnMarkerSetting = new KeybindSetting(REMOVE_OWN_MARKER_LABEL);
      this.markerNameSetting = new TextSetting(MARKER_NAME_LABEL, DEFAULT_MARKER_NAME);
      this.markerDurationSecondsSetting = new SliderSetting(MARKER_DURATION_LABEL, 60.0F, 15.0F, 180.0F).withStep(5.0F);
      this.markerOverlay = new PartyMarkerRenderer();
      this.keyListener = this::onInputKey;
      this.worldRenderListener = var1 -> this.markerOverlay.в(var1, ThemeEditor.Я(ThemeColorRole.MAIN));
      this.hudRenderListener = var1 -> this.markerOverlay.в(ThemeEditor.Я(ThemeColorRole.MAIN), var1.getGraphics());
      this.addSettings(
         new Setting[]{
            this.showCosmeticsSetting, this.placeMarkerSetting, this.removeOwnMarkerSetting, this.markerNameSetting, this.markerDurationSecondsSetting
         }
      );
   }
}
