package sg.ec.compat;

import com.mojang.blaze3d.vertex.VertexFormat;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 net.minecraft.client.renderer.rendertype.RenderType.
 * Не путать с настоящим net.minecraft.client.renderer.RenderType 1.21.4.
 */
public final class RenderType {
   private final String name;
   private final RenderSetup setup;

   private RenderType(String name, RenderSetup setup) {
      this.name = name;
      this.setup = setup;
   }

   public static RenderType create(String name, RenderSetup setup) {
      return new RenderType(name, setup);
   }

   public String name() {
      return this.name;
   }

   public RenderSetup setup() {
      return this.setup;
   }

   public RenderSetup getRenderSetup() {
      return this.setup;
   }

   public RenderPipeline pipeline() {
      return this.setup.pipeline();
   }

   public VertexFormat format() {
      return this.setup.pipeline().vertexFormat();
   }

   public PrimitiveTopology primitiveTopology() {
      return this.setup.pipeline().primitiveTopology();
   }

   public boolean sortOnUpload() {
      return this.setup.sortOnUpload();
   }

   public boolean canConsolidateConsecutiveGeometry() {
      return true;
   }

   public boolean isOutline() {
      return this.setup.outline() == RenderSetup.OutlineProperty.IS_OUTLINE;
   }

   public PreparedRenderType prepare() {
      return new PreparedRenderType(this);
   }

   @Override
   public String toString() {
      return "RenderType[" + this.name + "]";
   }
}
