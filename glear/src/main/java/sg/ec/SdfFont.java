package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Objects;

public class SdfFont implements MinecraftAccess, GuiRenderSupport {
   private final SdfFontRenderer renderer;

   @Override
   public boolean equals(Object other) {
      return other instanceof SdfFontRenderer var2 ? Objects.equals(var2, this.renderer) : super.equals(other);
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(this.renderer.getName());
   }

   public SdfFont(String textureName, String metadataName) {
      this.renderer = SdfFontRenderer.builder().name(metadataName).texture(textureName).metadata(metadataName).build();
   }

   public SdfFontRenderer getRenderer() {
      return this.renderer;
   }

   public SdfFont(String name) {
      this(name, name);
   }
}
