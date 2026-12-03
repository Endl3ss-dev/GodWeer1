package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.ChatFormatting;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandSignedPacket;

public final class RGESPModule extends Module {
   private static final String MODULE_NAME = new String("RG ESP");
   private static final String MODULE_DESCRIPTION = new String("Показывает контур региона из ответа на /rg i");
   private static final int DEFAULT_OUTLINE_COLOR = -11468946;
   private static final int ZERO = 0;
   private final EventListener<PacketSendObservedEvent> commandListener = this::onCommandObserved;
   private final EventListener<PacketReceiveEvent> chatListener = this::onChatReceive;
   private final EventListener<WorldRenderEvent> renderListener = this::onWorldRender;
   private ClientLevel queryLevel;
   private long queryStartedNanos;
   private RGESPModule.RegionBounds regionBounds;
   private static final int FILL_COLOR = 1079050094;
   private static final int OUTLINE_COLOR = -11468946;
   private static final String REGION_INFO_COMMAND_REGEX = new String("(?:rg|region)\\s+(?:i|info)(?:\\s+.*)?");
   private static final long RESPONSE_WINDOW_SECONDS = 10L;
   private static final Pattern REGION_INFO_COMMAND_PATTERN = Pattern.compile(REGION_INFO_COMMAND_REGEX, 2);
   private static final long RESPONSE_WINDOW_NANOS = TimeUnit.SECONDS.toNanos(10L);

   public RGESPModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
   }

   private void onCommandObserved(PacketSendObservedEvent event) {
      String command = switch (event.packet()) {
         case ServerboundChatCommandPacket unsignedPacket -> unsignedPacket.command();
         case ServerboundChatCommandSignedPacket signedPacket -> signedPacket.command();
         default -> null;
      };
      if (command != null && REGION_INFO_COMMAND_PATTERN.matcher(command.strip()).matches()) {
         MC.execute(() -> {
            if (this.isEnabled()) {
               this.queryLevel = MC.level;
               this.queryStartedNanos = System.nanoTime();
               this.regionBounds = null;
            }
         });
      }
   }

   private void onChatReceive(PacketReceiveEvent event) {
      if (event.getPacket() instanceof ClientboundSystemChatPacket packet && !packet.overlay()) {
         RGESPModule.RegionBounds bounds = RGESPModule.RegionBounds.parse(ChatFormatting.stripFormatting(packet.content().getString()));
         if (bounds != null) {
            MC.execute(
               () -> {
                  if (this.isEnabled()
                     && this.queryLevel != null
                     && this.queryLevel == MC.level
                     && this.regionBounds == null
                     && System.nanoTime() - this.queryStartedNanos <= RESPONSE_WINDOW_NANOS) {
                     this.regionBounds = bounds;
                  }
               }
            );
         }
      }
   }

   private void onWorldRender(WorldRenderEvent event) {
      if (this.queryLevel != MC.level) {
         this.queryLevel = null;
         this.regionBounds = null;
      }

      if (this.regionBounds != null) {
         WorldGeometryRenderer.drawBox(
            event.getPoseStack(),
            event.getBuffers().getBuffer(XrayRenderTypes.QUADS),
            event.getCameraPosition(),
            (double)this.regionBounds.minX(),
            (double)this.regionBounds.minY(),
            (double)this.regionBounds.minZ(),
            this.regionBounds.maxX(),
            this.regionBounds.maxY(),
            this.regionBounds.maxZ(),
            1079050094,
            true
         );
         WorldGeometryRenderer.drawBox(
            event.getPoseStack(),
            event.getBuffers().getBuffer(XrayRenderTypes.LINES),
            event.getCameraPosition(),
            (double)this.regionBounds.minX(),
            (double)this.regionBounds.minY(),
            (double)this.regionBounds.minZ(),
            this.regionBounds.maxX(),
            this.regionBounds.maxY(),
            this.regionBounds.maxZ(),
            -11468946,
            false
         );
      }
   }

   @Override
   public void onDisable() {
      this.queryLevel = null;
      this.regionBounds = null;
   }

   private static record RegionBounds(int minX, int minY, int minZ, double maxX, double maxY, double maxZ) {
      private static final String POINT = "\\(\\h*(-?\\d+)\\h*,\\h*(-?\\d+)\\h*,\\h*(-?\\d+)\\h*\\)";
      private static final Pattern BOUNDS = Pattern.compile(
         "\\bBounds\\h*:\\h*\\(\\h*(-?\\d+)\\h*,\\h*(-?\\d+)\\h*,\\h*(-?\\d+)\\h*\\)\\h*->\\h*\\(\\h*(-?\\d+)\\h*,\\h*(-?\\d+)\\h*,\\h*(-?\\d+)\\h*\\)", 2
      );

      private static RGESPModule.RegionBounds parse(String message) {
         if (message == null) {
            return null;
         } else {
            Matcher matcher = BOUNDS.matcher(message);
            if (!matcher.find()) {
               return null;
            } else {
               try {
                  int firstX = Integer.parseInt(matcher.group(1));
                  int firstY = Integer.parseInt(matcher.group(2));
                  int firstZ = Integer.parseInt(matcher.group(3));
                  int secondX = Integer.parseInt(matcher.group(4));
                  int secondY = Integer.parseInt(matcher.group(5));
                  int secondZ = Integer.parseInt(matcher.group(6));
                  return new RGESPModule.RegionBounds(
                     Math.min(firstX, secondX),
                     Math.min(firstY, secondY),
                     Math.min(firstZ, secondZ),
                     (double)Math.max(firstX, secondX) + 1.0,
                     (double)Math.max(firstY, secondY) + 1.0,
                     (double)Math.max(firstZ, secondZ) + 1.0
                  );
               } catch (NumberFormatException var8) {
                  return null;
               }
            }
         }
      }
   }
}
