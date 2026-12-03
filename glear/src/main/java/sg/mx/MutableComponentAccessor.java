package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.locale.Language;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({MutableComponent.class})
public interface MutableComponentAccessor {
   @Accessor("visualOrderText")
   void setVisualOrderText(FormattedCharSequence var1);

   @Accessor("decomposedWith")
   Language decomposedWith();

   @Accessor("decomposedWith")
   void setDecomposedWith(Language var1);
}
