package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import net.minecraft.client.gui.font.providers.TrueTypeGlyphProviderDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import sg.ec.LocalFontResources;

@Mixin({TrueTypeGlyphProviderDefinition.class})
public abstract class TrueTypeGlyphProviderDefinitionMixin {
   private static final String а1э = new String("CFF");
   private static final String а12 = new String("dimasik");
   private static final String а16 = new String("custom/fonts/rogalik/sf_medium.ttf");
   private static final String а18 = new String("custom/fonts/rogalik/sf_semibold.ttf");
   private static final String а1ю = new String("custom/fonts/rogalik/sf_bold.ttf");
   private static final String а1м = new String("custom/user/");
   private static final String а1ь = new String("TrueType");
   private static final String а1и = new String("font/custom/fonts/");
   private static final String а1е = new String("dimasik");
   private static final String а1М = new String("dimasik");

   @Shadow
   public abstract ResourceLocation location();

   @ModifyExpressionValue(
      method = {"load"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/util/freetype/FreeType;FT_Get_Font_Format(Lorg/lwjgl/util/freetype/FT_Face;)Ljava/lang/String;"
      )}
   )
   private String dimasik$allowSfOpenType(String format) {
      ResourceLocation var2 = this.location();
      return а1э.equals(format)
            && а12.equals(var2.getNamespace())
            && (а16.equals(var2.getPath()) || а18.equals(var2.getPath()) || а1ю.equals(var2.getPath()) || var2.getPath().startsWith(а1м))
         ? а1ь
         : format;
   }

   @WrapOperation(
      method = {"load"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/server/packs/resources/ResourceManager;open(Lnet/minecraft/resources/ResourceLocation;)Ljava/io/InputStream;"
      )}
   )
   private InputStream dimasik$openLocalFont(ResourceManager resourceManager, ResourceLocation resourceId, Operation<InputStream> original) throws IOException {
      Path var4 = LocalFontResources.findFontFile(resourceId);
      return var4 != null ? Files.newInputStream(var4) : (InputStream)original.call(new Object[]{resourceManager, resourceId});
   }

   @ModifyArg(
      method = {"load"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/server/packs/resources/ResourceManager;open(Lnet/minecraft/resources/ResourceLocation;)Ljava/io/InputStream;"
      )},
      index = 0
   )
   private ResourceLocation dimasik$clientFontAsset(ResourceLocation resourceId) {
      String var2 = а1и;
      return а1е.equals(resourceId.getNamespace()) && resourceId.getPath().startsWith(var2)
         ? ResourceLocation.fromNamespaceAndPath(а1М, "fonts/" + resourceId.getPath().substring(var2.length()))
         : resourceId;
   }
}
