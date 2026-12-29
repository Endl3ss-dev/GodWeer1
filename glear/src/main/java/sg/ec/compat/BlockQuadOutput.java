package sg.ec.compat;

/** Порт 1.21.4: заглушка (в 1.21.4 отсутствует). */
public interface BlockQuadOutput {
   void putQuad(net.minecraft.client.renderer.block.model.BakedQuad quad, float r, float g, float b, float a, int light, int overlay);
}
