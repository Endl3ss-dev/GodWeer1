package sg.ec.compat;

/** Порт 1.21.4: в 1.21.4 шрифт задаётся ResourceLocation (Style.withFont(ResourceLocation)). */
public class FontDescription {
   public record Resource(net.minecraft.resources.ResourceLocation id) {
   }
}
