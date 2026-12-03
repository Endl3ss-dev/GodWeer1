package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.world.phys.Vec3;
import sg.mx.BossHealthOverlayAccessor;

public final class AutoAcceptModule extends Module {
   private final BooleanSetting friendsOnlySetting;
   private final BooleanSetting teleportAllFriendsSetting;
   private final BooleanSetting checkCombatTagSetting;
   private final SliderSetting delaySetting;
   private final SliderSetting acceptDelaySetting;
   private final Map<String, AutoAcceptModule.PendingRequest> pendingRequests;
   private Object connectionIdentity;
   private final TeleportAcceptTiming acceptTiming;
   private final EventListener<PlayerTickEvent> tickListener;
   private final EventListener<PacketReceiveEvent> packetListener;
   private final EventListener<PlayerMoveEvent> moveListener;
   private final EventListener<MovementInputEvent.AfterCorrection> inputListener;
   private static final String MODULE_NAME = new String("AutoAccept");
   private static final String MODULE_DESCRIPTION = new String("Принимает запросы после мини-стопа и окончания КТ");
   private static final String FRIENDS_ONLY_LABEL = new String("Только друзья");
   private static final String ALL_FRIENDS_LABEL = new String("Тепать всех друзей");
   private static final String COMBAT_TAG_LABEL = new String("Проверка на кт");
   private static final String DELAY_LABEL = new String("Задержка");
   private static final float DEFAULT_DELAY_TICKS = 20.0F;
   private static final float MAX_DELAY_TICKS = 100.0F;
   private static final String REQUEST_LIFETIME_LABEL = new String("Время принятия");
   private static final float DEFAULT_REQUEST_LIFETIME_SECONDS = 120.0F;
   private static final float MAX_REQUEST_LIFETIME_SECONDS = 120.0F;
   private static final float MILLIS_PER_TICK = 50.0F;
   private static final float MILLIS_PER_SECOND = 1000.0F;

   private int getCombatTagSeconds() {
      if (MC.gui.hud == null) {
         return 0;
      } else {
         int seconds = 0;

         for (LerpingBossEvent bossBar : ((BossHealthOverlayAccessor)MC.gui.hud.getBossOverlay()).getBossBars().values()) {
            seconds = Math.max(seconds, TeleportRequestParser.pvpSeconds(bossBar.getName().getString()));
         }

         return seconds;
      }
   }

   private boolean isFriend(String name) {
      return DimasikClient.getInstance().getManagers().getFriends().containsName(name);
   }

   public void onPlayerTick(PlayerTickEvent event) {
      if (MC.player != null && MC.level != null && MC.getConnection() == this.connectionIdentity) {
         long nowMillis = System.currentTimeMillis();
         this.pendingRequests
            .values()
            .removeIf(
               request -> (float)(nowMillis - request.receivedAt()) >= this.acceptDelaySetting.getValue() * 1000.0F
                     || this.friendsOnlySetting.getValue() && !this.isFriend(request.name())
            );
         if (this.pendingRequests.isEmpty()) {
            this.acceptTiming.clearWait();
         } else {
            AutoAcceptModule.PendingRequest nextRequest = this.pendingRequests.values().iterator().next();
            int combatSeconds = this.checkCombatTagSetting.getValue() ? this.getCombatTagSeconds() : 0;
            boolean ready = this.acceptTiming
               .isReady(nowMillis, (float)nowMillis >= (float)nextRequest.receivedAt() + this.delaySetting.getValue() * 50.0F, combatSeconds);
            if (this.acceptTiming.isWaiting()) {
               MC.player.setSprinting(false);
               MC.player.setDeltaMovement(Vec3.ZERO);
               if (ready) {
                  ChatMessages.sendText("/tpaccept " + nextRequest.name());
                  this.pendingRequests.remove(nextRequest.name().toLowerCase(Locale.ROOT));
                  if (!this.teleportAllFriendsSetting.getValue()) {
                     this.pendingRequests.clear();
                  }

                  this.acceptTiming.markAccepted(nowMillis, !this.pendingRequests.isEmpty());
               }
            }
         }
      } else {
         this.resetPendingRequests();
         this.connectionIdentity = MC.getConnection();
      }
   }

   public void onPacketReceive(PacketReceiveEvent event) {
      if (!event.isCancelled() && event.getPacket() instanceof ClientboundSystemChatPacket packet) {
         String requester = TeleportRequestParser.requester(ClientTextFormatting.plainComponent(packet.content()));
         if (requester != null) {
            ClientPacketListener connection = MC.getConnection();
            MC.execute(
               () -> {
                  if (this.isEnabled() && connection != null && MC.getConnection() == connection) {
                     if (this.connectionIdentity != connection) {
                        this.resetPendingRequests();
                        this.connectionIdentity = connection;
                     }

                     if ((!this.friendsOnlySetting.getValue() || this.isFriend(requester))
                        && (this.pendingRequests.isEmpty() || this.teleportAllFriendsSetting.getValue() && this.isFriend(requester))) {
                        this.pendingRequests
                           .putIfAbsent(requester.toLowerCase(Locale.ROOT), new AutoAcceptModule.PendingRequest(requester, System.currentTimeMillis()));
                     }
                  }
               }
            );
         }
      }
   }

   public AutoAcceptModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.friendsOnlySetting = new BooleanSetting(FRIENDS_ONLY_LABEL, false);
      this.teleportAllFriendsSetting = new BooleanSetting(ALL_FRIENDS_LABEL, false);
      this.checkCombatTagSetting = new BooleanSetting(COMBAT_TAG_LABEL, true);
      this.delaySetting = new SliderSetting(DELAY_LABEL, 20.0F, 1.0F, 100.0F).withStep(1.0F);
      this.acceptDelaySetting = new SliderSetting(REQUEST_LIFETIME_LABEL, 120.0F, 1.0F, 120.0F).withStep(1.0F);
      this.pendingRequests = new LinkedHashMap<>();
      this.acceptTiming = new TeleportAcceptTiming();
      this.tickListener = this::onPlayerTick;
      this.packetListener = this::onPacketReceive;
      this.moveListener = var1 -> {
         if (this.acceptTiming.isWaiting()) {
            var1.setMovement(Vec3.ZERO);
         }
      };
      this.inputListener = var1 -> {
         if (this.acceptTiming.isWaiting()) {
            MovementInputEvent var2 = var1.getInput();
            var2.setForwardImpulse(0.0F);
            var2.setLeftImpulse(0.0F);
            var2.setForwardPressed(false);
            var2.setBackwardPressed(false);
            var2.setLeftPressed(false);
            var2.setRightPressed(false);
            var2.setJumping(false);
            var2.setSprinting(false);
         }
      };
      this.addSettings(
         new Setting[]{this.friendsOnlySetting, this.teleportAllFriendsSetting, this.checkCombatTagSetting, this.delaySetting, this.acceptDelaySetting}
      );
   }

   private void resetPendingRequests() {
      this.pendingRequests.clear();
      this.acceptTiming.reset();
   }

   @Override
   public void onDisable() {
      this.resetPendingRequests();
      this.connectionIdentity = null;
   }

   @Override
   public void onEnable() {
      this.resetPendingRequests();
      this.connectionIdentity = MC.getConnection();
   }

   private static record PendingRequest(String name, long receivedAt) {
   }
}
