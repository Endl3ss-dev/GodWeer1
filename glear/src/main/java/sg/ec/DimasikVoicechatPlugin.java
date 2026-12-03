package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import de.maxhenkel.voicechat.api.VoicechatApi;
import de.maxhenkel.voicechat.api.VoicechatPlugin;
import de.maxhenkel.voicechat.api.events.ClientSoundEvent;
import de.maxhenkel.voicechat.api.events.ClientVoicechatConnectionEvent;
import de.maxhenkel.voicechat.api.events.EventRegistration;
import de.maxhenkel.voicechat.api.events.MergeClientSoundEvent;
import de.maxhenkel.voicechat.api.events.VoicechatDisableEvent;

public final class DimasikVoicechatPlugin implements VoicechatPlugin {
   private static final String сlИ = new String("dimasik");

   private static void onConnection(ClientVoicechatConnectionEvent var0) {
      VoicechatAvailability.setConnected(var0.isConnected());
      VoicechatAvailability.setDisabled(var0.isConnected() && var0.getVoicechat().isDisabled());
      if (!var0.isConnected()) {
         VoicechatAudioPlayback.stop();
      }
   }

   public void initialize(VoicechatApi var1) {
      VoicechatAvailability.setPluginInitialized(true);
   }

   private static void onDisabled(VoicechatDisableEvent var0) {
      VoicechatAvailability.setDisabled(var0.isDisabled());
      if (var0.isDisabled()) {
         VoicechatAudioPlayback.stop();
      }
   }

   private static void onMergeClientSound(MergeClientSoundEvent var0) {
      if (VoicechatAudioPlayback.isPlaying()) {
         if (var0.getVoicechat().isDisconnected()) {
            VoicechatAvailability.setConnected(false);
            VoicechatAudioPlayback.stop();
         } else if (var0.getVoicechat().isDisabled()) {
            VoicechatAvailability.setDisabled(true);
            VoicechatAudioPlayback.stop();
         } else {
            VoicechatAvailability.setConnected(true);
            VoicechatAvailability.setDisabled(false);
            short[] var1 = VoicechatAudioPlayback.readFrame(960);
            if (var1 != null) {
               var0.mergeAudio(var1);
            }
         }
      }
   }

   public void registerEvents(EventRegistration var1) {
      var1.registerEvent(MergeClientSoundEvent.class, DimasikVoicechatPlugin::onMergeClientSound);
      var1.registerEvent(ClientSoundEvent.class, DimasikVoicechatPlugin::onClientSound);
      var1.registerEvent(ClientVoicechatConnectionEvent.class, DimasikVoicechatPlugin::onConnection);
      var1.registerEvent(VoicechatDisableEvent.class, DimasikVoicechatPlugin::onDisabled);
   }

   private static void onClientSound(ClientSoundEvent var0) {
      short[] var1 = VoicechatAudioPlayback.pollLastFrame();
      if (var1 != null) {
         var0.setRawAudio(var1);
      }
   }

   public String getPluginId() {
      return сlИ;
   }
}
