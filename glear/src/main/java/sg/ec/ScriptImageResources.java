package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.NativeImage;
import sg.ec.compat.FilterMode;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.joml.Vector4f;
import org.joml.Vector4i;
public final class ScriptImageResources implements AutoCloseable {
   private static long nextTextureId;
   private final Map<String, byte[]> resources;
   private final Map<String, ResourceLocation> textures = new HashMap<>();
   private static final String HUD_WIDTH_PREFIX = new String("builtin:hud-width:");
   private static final int MAX_TEXT_BYTES = 65536;
   private static final String TEXT_LIMIT_MESSAGE = new String("Text resource exceeds 64 KiB");
   private static final int MAX_PNG_BYTES = 4194304;
   private static final long PNG_SIGNATURE = -8552249625308161526L;
   private static final int IHDR_TYPE = 1229472850;
   private static final String PNG_HEADER_MESSAGE = new String("Expected PNG with IHDR");
   private static final String PNG_DIMENSION_MESSAGE = new String("PNG dimensions must be 1..1024");
   private static final String HUD_TEXT_PREFIX = new String("builtin:hud-text:");
   private static final String HUD_GRADIENT_PREFIX = new String("builtin:hud-gradient:");
   private static final String HUD_GRADIENT_VALUE_PREFIX = new String("builtin:hud-gradient:");
   private static final String HUD_LOGO_TOKEN = new String("builtin:rogalik-logo");
   private static final String HUD_TARGET_TOKEN = new String("builtin:rogalik-target");
   private static final String BUILTIN_NAMESPACE = new String("dimasik");
   private static final String LOGO_SUFFIX = new String("logo");
   private static final String LOGO_IMAGE = new String("ragalek.png");
   private static final String TARGET_IMAGE = new String("target.png");
   private static final String HUD_GLOW_TOKEN = new String("builtin:hud-glow");
   private static final String HUD_EFFECT_PREFIX = new String("builtin:hud-effect:");
   private static final String HUD_EFFECT_ID_PREFIX = new String("builtin:hud-effect:");
   private static final String HUD_SLOT_PREFIX = new String("builtin:hud-slot:");
   private static final String HUD_SLOT_INDEX_PREFIX = new String("builtin:hud-slot:");
   private static final float SLOT_ITEM_UNITS = 16.0F;
   private static final String HUD_TOTEM_TOKEN = new String("builtin:hud-totem");
   private static final float TOTEM_ITEM_UNITS = 16.0F;
   private static final String HUD_HEAD_PREFIX = new String("builtin:hud-head:");
   private static final float HEAD_UV_SIZE = 0.125F;
   private static final float HEAD_OVERLAY_U = 0.625F;
   private static final float HEAD_OVERLAY_V = 0.125F;
   private static final float HEAD_OVERLAY_U_SIZE = 0.125F;
   private static final float HEAD_OVERLAY_V_SIZE = 0.125F;
   private static final String GUI_BLUR_TOKEN = new String("builtin:gui-blur");
   private static final String GUI_STRONG_BLUR_TOKEN = new String("builtin:gui-blur-strong");
   private static final String STRONG_BLUR_SUFFIX = new String("-strong");
   private static final float STRONG_BLUR_RADIUS = 38.0F;
   private static final float BLUR_RADIUS = 22.0F;
   private static final String TEXTURE_LIMIT_MESSAGE = new String("At most 8 images per script");
   private static final String TEXTURE_NAMESPACE = new String("dimasik");
   private static final String TEXTURE_LABEL = new String("Dimasik script image");

   ScriptImageResources(Map<String, byte[]> resources) {
      this.resources = resources;
   }

   String readText(String name) {
      if (name.startsWith(HUD_WIDTH_PREFIX)) {
         return ScriptHudText.measure(name);
      } else {
         byte[] bytes = this.readResource(name);
         if (bytes.length > 65536) {
            throw new IllegalArgumentException(TEXT_LIMIT_MESSAGE);
         } else {
            return new String(bytes, StandardCharsets.UTF_8);
         }
      }
   }

   @Override
   public void close() {
      this.textures.values().forEach(texture -> Minecraft.getInstance().getTextureManager().release(texture));
      this.textures.clear();
   }

   static void validatePngHeader(byte[] bytes) {
      if (bytes.length >= 33
         && bytes.length <= 4194304
         && ByteBuffer.wrap(bytes).getLong() == -8552249625308161526L
         && ByteBuffer.wrap(bytes, 8, 4).getInt() == 13
         && ByteBuffer.wrap(bytes, 12, 4).getInt() == 1229472850) {
         int width = ByteBuffer.wrap(bytes, 16, 4).getInt();
         int height = ByteBuffer.wrap(bytes, 20, 4).getInt();
         if (width < 1 || height < 1 || width > 1024 || height > 1024) {
            throw new IllegalArgumentException(PNG_DIMENSION_MESSAGE);
         }
      } else {
         throw new IllegalArgumentException(PNG_HEADER_MESSAGE);
      }
   }

   void draw(String name, float x, float y, float width, float height, float radius, int color) {
      if (name.startsWith(HUD_TEXT_PREFIX)) {
         ScriptHudText.draw(name, x, y, width, color);
      } else if (name.startsWith(HUD_GRADIENT_PREFIX)) {
         int gradientColor;
         try {
            gradientColor = Integer.parseInt(name.substring(HUD_GRADIENT_VALUE_PREFIX.length()));
         } catch (NumberFormatException var18) {
            return;
         }

         GuiRenderContext.drawRoundedRect(x, y, width, height, new Vector4f(radius), new Vector4i(color, gradientColor, gradientColor, color));
      } else if (HUD_LOGO_TOKEN.equals(name) || HUD_TARGET_TOKEN.equals(name)) {
         GuiRenderContext.drawTexture(
            x,
            y,
            width,
            height,
            radius,
            color,
            ResourceLocation.fromNamespaceAndPath(BUILTIN_NAMESPACE, "images/rogalik/" + (name.endsWith(LOGO_SUFFIX) ? LOGO_IMAGE : TARGET_IMAGE))
         );
      } else if (HUD_GLOW_TOKEN.equals(name)) {
         GuiRenderContext.drawShadow(x, y, width, height, radius, color);
      } else if (name.startsWith(HUD_EFFECT_PREFIX)) {
         ResourceLocation effect = ResourceLocation.tryParse(name.substring(HUD_EFFECT_ID_PREFIX.length()));
         if (effect != null && ScriptImageResources.EffectRegistry.contains(effect)) {
            GuiRenderContext.drawTexture(
               x, y, width, height, radius, color, ResourceLocation.fromNamespaceAndPath(effect.getNamespace(), "textures/mob_effect/" + effect.getPath() + ".png")
            );
         }
      } else if (name.startsWith(HUD_SLOT_PREFIX)) {
         Minecraft slotClient = Minecraft.getInstance();
         if (slotClient.player != null) {
            int slotIndex;
            try {
               slotIndex = Integer.parseInt(name.substring(HUD_SLOT_INDEX_PREFIX.length()));
            } catch (NumberFormatException var17) {
               return;
            }

            if (slotIndex >= 0 && slotIndex < slotClient.player.getInventory().getContainerSize()) {
               GuiRenderContext.drawItem(slotClient.player.getInventory().getItem(slotIndex), x, y, Math.min(width, height) / 16.0F, true);
            }
         }
      } else if (HUD_TOTEM_TOKEN.equals(name)) {
         Minecraft totemClient = Minecraft.getInstance();
         if (totemClient.player != null) {
            int totems = 0;

            for (int inventorySlot = 0; inventorySlot < totemClient.player.getInventory().getContainerSize(); inventorySlot++) {
               if (totemClient.player.getInventory().getItem(inventorySlot).is(Items.TOTEM_OF_UNDYING)) {
                  totems++;
               }
            }

            GuiRenderContext.drawItem(new ItemStack(Items.TOTEM_OF_UNDYING, totems), x, y, Math.min(width, height) / 16.0F, true);
         }
      } else if (name.startsWith(HUD_HEAD_PREFIX)) {
         Minecraft headClient = Minecraft.getInstance();
         if (headClient.level != null) {
            int entityId;
            try {
               entityId = Integer.parseInt(name.substring(17));
            } catch (NumberFormatException var16) {
               return;
            }

            if (headClient.level.getEntity(entityId) instanceof AbstractClientPlayer player) {
               ResourceLocation skin = player.getSkin().body().texturePath();
               Vector4f radii = new Vector4f(radius);
               Vector4i colors = new Vector4i(color);
               GuiRenderContext.drawTexture(x, y, width, height, radii, new Vector4f(0.125F), colors, skin, FilterMode.NEAREST);
               GuiRenderContext.drawTexture(x, y, width, height, radii, new Vector4f(0.625F, 0.125F, 0.125F, 0.125F), colors, skin, FilterMode.NEAREST);
            }
         }
      } else if (!GUI_BLUR_TOKEN.equals(name) && !GUI_STRONG_BLUR_TOKEN.equals(name)) {
         ResourceLocation texture = this.textures.get(name);
         if (texture != null) {
            GuiRenderContext.drawTexture(x, y, width, height, radius, color, texture);
         } else {
            if (this.textures.size() >= 8) {
               throw new IllegalArgumentException(TEXTURE_LIMIT_MESSAGE);
            }

            byte[] bytes = this.readResource(name);
            validatePngHeader(bytes);

            try {
               NativeImage image = NativeImage.read(bytes);
               texture = ResourceLocation.fromNamespaceAndPath(TEXTURE_NAMESPACE, "script/" + ++nextTextureId);
               DynamicTexture dynamicTexture = new DynamicTexture(() -> TEXTURE_LABEL, image);

               try {
                  Minecraft.getInstance().getTextureManager().register(texture, dynamicTexture);
               } catch (Throwable var14) {
                  dynamicTexture.close();
                  throw var14;
               }

               this.textures.put(name, texture);
            } catch (IOException var15) {
               throw new IllegalArgumentException("Invalid PNG: " + name, var15);
            }
         }
      } else if (width > 0.0F && height > 0.0F && color >>> 24 != 0) {
         GuiRenderContext.drawBlur(x, y, width, height, name.endsWith(STRONG_BLUR_SUFFIX) ? 38.0F : 22.0F, radius, color);
      }
   }

   private byte[] readResource(String name) {
      ScriptArchive.validatePath("resources/" + name);
      byte[] bytes = this.resources.get("resources/" + name);
      if (bytes == null) {
         throw new IllegalArgumentException("Missing resource: " + name);
      } else {
         return bytes;
      }
   }

   private static final class EffectRegistry {
      static boolean contains(ResourceLocation id) {
         return BuiltInRegistries.MOB_EFFECT.containsKey(id);
      }
   }
}
