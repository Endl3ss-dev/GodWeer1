package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.Hud;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({Hud.class})
public interface HudAccessor {
   @Accessor("title")
   Component bot$gettitle();

   @Accessor("title")
   void bot$settitle(Component var1);

   @Accessor("subtitle")
   Component bot$getsubtitle();

   @Accessor("subtitle")
   void bot$setsubtitle(Component var1);

   @Accessor("titleTime")
   int bot$gettitleTime();

   @Accessor("titleTime")
   void bot$settitleTime(int var1);

   @Accessor("titleFadeInTime")
   int bot$gettitleFadeInTime();

   @Accessor("titleFadeInTime")
   void bot$settitleFadeInTime(int var1);

   @Accessor("titleStayTime")
   int bot$gettitleStayTime();

   @Accessor("titleStayTime")
   void bot$settitleStayTime(int var1);

   @Accessor("titleFadeOutTime")
   int bot$gettitleFadeOutTime();

   @Accessor("titleFadeOutTime")
   void bot$settitleFadeOutTime(int var1);

   @Accessor("overlayMessageString")
   Component bot$getoverlayMessageString();

   @Accessor("overlayMessageString")
   void bot$setoverlayMessageString(Component var1);

   @Accessor("overlayMessageTime")
   int bot$getoverlayMessageTime();

   @Accessor("overlayMessageTime")
   void bot$setoverlayMessageTime(int var1);

   @Accessor("animateOverlayMessageColor")
   boolean bot$getanimateOverlayMessageColor();

   @Accessor("animateOverlayMessageColor")
   void bot$setanimateOverlayMessageColor(boolean var1);
}
