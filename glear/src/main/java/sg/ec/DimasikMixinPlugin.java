package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import net.fabricmc.loader.api.FabricLoader;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.service.MixinService;

public final class DimasikMixinPlugin implements IMixinConfigPlugin {
   private static final String BARITONE_COMPAT_PACKAGE = new String(".compat.baritone.");
   private static final String NEGATION_PREFIX = new String("!");

   public void onLoad(String mixinPackage) {
      ViaFabricPlusPreset.applyIfLoaded();
   }

   public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
   }

   public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
   }

   public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
      if (mixinClassName.contains(BARITONE_COMPAT_PACKAGE)) {
         return true;
      } else {
         try {
            ClassNode mixinClass = MixinService.getService().getBytecodeProvider().getClassNode(mixinClassName, false);
            return matchesMods(mixinClass, FabricLoader.getInstance()::isModLoaded);
         } catch (ClassNotFoundException | IOException var4) {
            throw new IllegalStateException("Cannot read mixin conditions: " + mixinClassName, var4);
         }
      }
   }

   public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
   }

   public static boolean matchesMods(ClassNode mixinClass, Predicate<String> isModLoaded) {
      if (mixinClass.visibleAnnotations == null) {
         return true;
      } else {
         Iterator annotations = mixinClass.visibleAnnotations.iterator();

         while (true) {
            if (!annotations.hasNext()) {
               return true;
            }

            AnnotationNode annotation = (AnnotationNode)annotations.next();
            if (Type.getDescriptor(MixinModConditions.class).equals(annotation.desc)) {
               if (annotation.values == null || annotation.values.size() != 2) {
                  break;
               }

               Object conditions = annotation.values.get(1);
               if (!(conditions instanceof List)) {
                  break;
               }

               for (Object conditionValue : (List)conditions) {
                  String condition = (String)conditionValue;
                  boolean negated = condition.startsWith(NEGATION_PREFIX);
                  if (isModLoaded.test(negated ? condition.substring(1) : condition) == negated) {
                     return false;
                  }
               }
            }
         }

         throw new IllegalStateException("Invalid mixin conditions: " + mixinClass.name);
      }
   }

   public String getRefMapperConfig() {
      return null;
   }

   public List<String> getMixins() {
      return List.of();
   }
}
