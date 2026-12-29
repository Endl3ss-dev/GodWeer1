package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Map;
import net.minecraft.resources.ResourceLocation;

public record CosmeticDefinition(
   String name,
   String displayName,
   CosmeticCategory category,
   float scale,
   float x,
   float y,
   float z,
   ResourceLocation texture,
   CosmeticModel model,
   CosmeticAnimationClip animation,
   CosmeticAttachment attach,
   Map<String, CosmeticAnimationClip> clips,
   Map<Integer, CosmeticModel> expressionModels
) {
   public CosmeticDefinition(
      String name,
      String displayName,
      CosmeticCategory category,
      float scale,
      float x,
      float y,
      float z,
      ResourceLocation texture,
      CosmeticModel model,
      CosmeticAnimationClip animation,
      CosmeticAttachment attach,
      Map<String, CosmeticAnimationClip> clips
   ) {
      this(name, displayName, category, scale, x, y, z, texture, model, animation, attach, clips, Map.of());
   }

   public HatDefinition preview() {
      return new HatDefinition(this.name, this.displayName, this.texture, this.model);
   }

   public CosmeticModel expressionModel(int expressionId) {
      return this.expressionModels == null ? this.model : this.expressionModels.getOrDefault(expressionId, this.model);
   }

   public CosmeticAnimationClip clip(String animationName) {
      if (this.clips != null && !this.clips.isEmpty()) {
         CosmeticAnimationClip var2 = this.clips.get(animationName);
         if (var2 == null && "fly".equals(animationName)) {
            var2 = this.clips.get("airborne");
         }

         return var2 != null ? var2 : this.animation;
      } else {
         return this.animation;
      }
   }
}
