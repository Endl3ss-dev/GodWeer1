package glear.light.client.utils.render.easy;

import glear.light.LightClient;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import org.joml.Vector4f;

import java.awt.Color;
public class TextureRenderer {
    public static void render(ResourceLocation identifier, float x, float y, float width, float height, Color color) {
        render(identifier, x, y, width, height, 0.85f, null, color);
    }

    public static void render(ResourceLocation identifier, float x, float y, float width, float height, Vector4f rounding, Color color) {
        render(identifier, x, y, width, height, 0.85f, rounding, color);
    }

    public static void render(ResourceLocation identifier, float x, float y, float width, float height, float smooth, Vector4f rounding, Color color) {
        var renderer = LightClient.getRenderer2D();
        if (renderer == null || identifier == null) {
            return;
        }
        float radius = rounding == null ? 0f : Math.max(Math.max(rounding.x, rounding.y), Math.max(rounding.z, rounding.w));
        if (smooth <= 0f) {
            // No smoothing requested: sample the texture with nearest filtering
            // so pixel art keeps its sharp edges.
            renderer.drawTextureRegionRoundedNearest(identifier, x, y, width, height,
                    0f, 0f, 1f, 1f, colorToRgba(color), radius, false);
            return;
        }
        renderer.drawTextureRounded(identifier, x, y, width, height, colorToRgba(color), radius);
    }

    public static void render(Item item, float x, float y, float width, float height, float smooth, Vector4f round, Color color) {
        ResourceLocation texture = getItemTextureId(new ItemStack(item));
        render(texture, x, y, width, height, smooth, round, color);
    }

    public static void render(ItemStack stack, float x, float y, float width, float height, float smooth, Vector4f round, Color color) {
        ResourceLocation texture = getItemTextureId(stack);
        render(texture, x, y, width, height, smooth, round, color);
    }

    public static void render(Item item, float x, float y, float width, float height, float smooth, Vector4f round, Color color1, Color color2, Color color3, Color color4) {
        render(item, x, y, width, height, smooth, round, color1);
    }

    public static ResourceLocation getItemTextureId(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return null;
        }
        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(stack.getItem());
        if (itemId == null) {
            return null;
        }
        String folder = stack.getItem() instanceof BlockItem ? "block" : "item";
        return ResourceLocation.fromNamespaceAndPath(itemId.getNamespace(), "textures/" + folder + "/" + itemId.getPath() + ".png");
    }

    private static int colorToRgba(Color color) {
        if (color == null) {
            return 0xFFFFFFFF;
        }
        return ((color.getAlpha() & 0xFF) << 24)
                | ((color.getRed() & 0xFF) << 16)
                | ((color.getGreen() & 0xFF) << 8)
                | (color.getBlue() & 0xFF);
    }

    private TextureRenderer() {
    }
}
