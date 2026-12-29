package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.network.chat.Component;
import sg.mx.BossHealthOverlayAccessor;
import sg.mx.HudAccessor;
public final class HudStateSnapshot {
   private final Map<UUID, LerpingBossEvent> bossBars = new LinkedHashMap<>();
   private Component title;
   private Component subtitle;
   private int titleTime;
   private int titleFadeInTime = 10;
   private int titleStayTime = 70;
   private int titleFadeOutTime = 20;
   private Component overlayMessage;
   private int overlayMessageTime;
   private boolean animateOverlayMessageColor;

   void restore() {
      Map events = getBossBars();
      events.clear();
      events.putAll(this.bossBars);
      HudAccessor hud = getHud();
      hud.bot$settitle(this.title);
      hud.bot$setsubtitle(this.subtitle);
      hud.bot$settitleTime(this.titleTime);
      hud.bot$settitleFadeInTime(this.titleFadeInTime);
      hud.bot$settitleStayTime(this.titleStayTime);
      hud.bot$settitleFadeOutTime(this.titleFadeOutTime);
      hud.bot$setoverlayMessageString(this.overlayMessage);
      hud.bot$setoverlayMessageTime(this.overlayMessageTime);
      hud.bot$setanimateOverlayMessageColor(this.animateOverlayMessageColor);
   }

   private static HudAccessor getHud() {
      return (HudAccessor)Minecraft.getInstance().gui.hudRenderState;
   }

   void capture() {
      this.bossBars.clear();
      this.bossBars.putAll(getBossBars());
      HudAccessor hud = getHud();
      this.title = hud.bot$gettitle();
      this.subtitle = hud.bot$getsubtitle();
      this.titleTime = hud.bot$gettitleTime();
      this.titleFadeInTime = hud.bot$gettitleFadeInTime();
      this.titleStayTime = hud.bot$gettitleStayTime();
      this.titleFadeOutTime = hud.bot$gettitleFadeOutTime();
      this.overlayMessage = hud.bot$getoverlayMessageString();
      this.overlayMessageTime = hud.bot$getoverlayMessageTime();
      this.animateOverlayMessageColor = hud.bot$getanimateOverlayMessageColor();
   }

   static HudStateSnapshot captureCurrent() {
      HudStateSnapshot snapshot = new HudStateSnapshot();
      snapshot.capture();
      return snapshot;
   }

   private static Map<UUID, LerpingBossEvent> getBossBars() {
      return ((BossHealthOverlayAccessor)Minecraft.getInstance().gui.hud.getBossOverlay()).getBossBars();
   }

   void tick() {
      if (this.titleTime > 0 && --this.titleTime == 0) {
         this.title = null;
         this.subtitle = null;
      }

      if (this.overlayMessageTime > 0) {
         this.overlayMessageTime--;
      }
   }
}
