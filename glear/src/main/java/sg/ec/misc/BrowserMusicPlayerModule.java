package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class BrowserMusicPlayerModule extends Module {
   private final KeybindSetting playPauseKeybindSetting;
   private final KeybindSetting nextTrackKeybindSetting;
   private final KeybindSetting previousTrackKeybindSetting;
   private final BooleanSetting notificationsSetting;
   private final EventListener<InputKeyEvent> keyListener;
   private static final String MODULE_NAME = new String("MusicPlayer");
   private static final String MODULE_DESCRIPTION = new String("Плеер того, что играет в браузере");
   private static final String PLAY_PAUSE_LABEL = new String("Кнопка плей/пауза");
   private static final String NEXT_TRACK_LABEL = new String("Кнопка следующего трека");
   private static final String PREVIOUS_TRACK_LABEL = new String("Кнопка предыдущего трека");
   private static final String NOTIFICATIONS_LABEL = new String("Уведомления");
   private static final String PAUSED_NOTIFICATION = new String("Пауза");
   private static final String NEXT_TRACK_NOTIFICATION = new String("Следующий трек");
   private static final String PREVIOUS_TRACK_NOTIFICATION = new String("Предыдущий трек");
   private static final String PLAYBACK_NOTIFICATION = new String("Воспроизведение");
   private static final String NOTIFICATION_ICON = new String("M");
   private static final String NOTIFICATION_TITLE = new String("Музыка");

   private void notifyPlayback(String message) {
      if (this.notificationsSetting.getValue()) {
         NotificationOverlay.З(NOTIFICATION_ICON, message, NOTIFICATION_TITLE, -1);
      }
   }

   @Override
   public void onEnable() {
      MediaSessionController.getInstance().эЦ();
   }

   public void setVolume(int volumePercent) {
      MediaSessionController.getInstance().хТ(volumePercent);
   }

   public BrowserMusicPlayerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.playPauseKeybindSetting = new KeybindSetting(PLAY_PAUSE_LABEL, -1);
      this.nextTrackKeybindSetting = new KeybindSetting(NEXT_TRACK_LABEL, -1);
      this.previousTrackKeybindSetting = new KeybindSetting(PREVIOUS_TRACK_LABEL, -1);
      this.notificationsSetting = new BooleanSetting(NOTIFICATIONS_LABEL, true);
      this.keyListener = this::onInputKey;
      this.addSettings(new Setting[]{this.playPauseKeybindSetting, this.nextTrackKeybindSetting, this.previousTrackKeybindSetting, this.notificationsSetting});
   }

   public void previousTrack() {
      MediaSessionController.getInstance().эI();
      this.notifyPlayback(PREVIOUS_TRACK_NOTIFICATION);
   }

   @Override
   public void onDisable() {
      MediaSessionController.getInstance().эя();
   }

   private String getPlaybackNotification(MediaSessionController controller) {
      return controller.method_39_49() ? controller.иЖ() : PLAYBACK_NOTIFICATION;
   }

   public void togglePlayback() {
      MediaSessionController controller = MediaSessionController.getInstance();
      boolean wasPlaying = controller.method_39_444();
      controller.эл();
      this.notifyPlayback(wasPlaying ? PAUSED_NOTIFICATION : this.getPlaybackNotification(controller));
   }

   private void onInputKey(InputKeyEvent event) {
      if (MC.gui.screen() == null && event.getAction() == 1) {
         int keyCode = event.getKeyCode();
         if (keyCode != -1) {
            if (keyCode == this.playPauseKeybindSetting.getValue()) {
               this.togglePlayback();
            } else if (keyCode == this.nextTrackKeybindSetting.getValue()) {
               this.nextTrack();
            } else if (keyCode == this.previousTrackKeybindSetting.getValue()) {
               this.previousTrack();
            }
         }
      }
   }

   public void nextTrack() {
      MediaSessionController.getInstance().эД();
      this.notifyPlayback(NEXT_TRACK_NOTIFICATION);
   }
}
