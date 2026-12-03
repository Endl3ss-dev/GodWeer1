package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public record CosmeticPreviewStyle(float pitch, float yaw, float zoom, CosmeticRenderOptions options, boolean mannequin, CosmeticDefinition attachment) {
   public static final CosmeticPreviewStyle DEFAULT = new CosmeticPreviewStyle(15.0F, 205.0F, 1.0F, new CosmeticRenderOptions());

   public CosmeticPreviewStyle(float pitch, float yaw, float zoom, CosmeticRenderOptions options) {
      this(pitch, yaw, zoom, options, false, null);
   }
}
