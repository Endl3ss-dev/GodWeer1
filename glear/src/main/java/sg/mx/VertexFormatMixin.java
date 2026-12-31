package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.util.Map;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.VertexElementMaps;

@Mixin({VertexFormat.class})
public abstract class VertexFormatMixin {
   @Mutable
   @Shadow
   @Final
   private Map<String, VertexFormatElement> elements;

   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void fasterElementLookup(CallbackInfo var1) {
      this.elements = VertexElementMaps.asFastMap(this.elements);
   }
}
