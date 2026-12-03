package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;

public class ClientServiceRegistry extends ArrayList<ClientService> {
   private final KeybindInputHandler keybindInput = new KeybindInputHandler();
   private final IncomingPacketSanityFilter packetSanityFilter = new IncomingPacketSanityFilter();
   private final RequestedRotationService requestedRotationService = new RequestedRotationService();
   private final PlayerStateHistory playerStateHistory = new PlayerStateHistory();
   private final PlayerLatencyTracker playerLatency = new PlayerLatencyTracker();
   private final DeathCoordinateNotifier deathNotifier = new DeathCoordinateNotifier();
   private final OutgoingPlayerStateTracker outgoingPlayerState = new OutgoingPlayerStateTracker();
   private final NotificationOverlay notificationOverlay = new NotificationOverlay();
   private final ServerTickRateEstimator serverTickRate = new ServerTickRateEstimator();
   private final GpsArrowHudRenderer gpsArrowHudRenderer = new GpsArrowHudRenderer();
   private final SelectedRotationService selectedRotationService = new SelectedRotationService();
   private final SmoothedMouseRotationTracker smoothedMouseRotation = new SmoothedMouseRotationTracker();

   public GpsArrowHudRenderer getGpsArrowHudRenderer() {
      return this.gpsArrowHudRenderer;
   }

   public ClientServiceRegistry() {
      this.add(this.keybindInput);
      this.add(this.packetSanityFilter);
      this.add(this.requestedRotationService);
      this.add(this.selectedRotationService);
      this.add(this.playerStateHistory);
      this.add(this.deathNotifier);
      this.add(this.outgoingPlayerState);
      this.add(this.notificationOverlay);
      this.add(this.playerLatency);
      this.add(this.serverTickRate);
      this.add(this.gpsArrowHudRenderer);
      this.add(this.smoothedMouseRotation);
      this.add(new WorldCosmeticPetService());
      this.add(new ClawdPetService());
      this.add(FrameTimingService.method_449__s8YpgJe8Tuu3xZqN_1olpydi());
      this.add(new ServerBookmarkTracker());
      this.forEach(var0 -> DimasikClient.getInstance().getEventBus().register(var0));
   }

   public PlayerStateHistory getPlayerStateHistory() {
      return this.playerStateHistory;
   }

   public IncomingPacketSanityFilter getPacketSanityFilter() {
      return this.packetSanityFilter;
   }

   public RequestedRotationService getRequestedRotationService() {
      return this.requestedRotationService;
   }

   public KeybindInputHandler getKeybindInput() {
      return this.keybindInput;
   }

   public SmoothedMouseRotationTracker getSmoothedMouseRotation() {
      return this.smoothedMouseRotation;
   }

   public ServerTickRateEstimator getServerTickRate() {
      return this.serverTickRate;
   }

   public DeathCoordinateNotifier getDeathNotifier() {
      return this.deathNotifier;
   }

   public NotificationOverlay getNotificationOverlay() {
      return this.notificationOverlay;
   }

   public PlayerLatencyTracker getPlayerLatency() {
      return this.playerLatency;
   }

   public OutgoingPlayerStateTracker getOutgoingPlayerState() {
      return this.outgoingPlayerState;
   }

   public SelectedRotationService getSelectedRotationService() {
      return this.selectedRotationService;
   }
}
