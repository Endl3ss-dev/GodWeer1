package sg.ec.compat;
public final class TextureSetup {
   private TextureSetup() {}
   public static TextureSetup of(net.minecraft.resources.ResourceLocation texture) { return new TextureSetup(); }
}
