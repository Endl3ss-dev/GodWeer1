package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.buffers.GpuBufferSlice;

public interface WorldEffectRenderer {
   void dimasik$renderWorldEffects();

   void dimasik$renderShaderSky(GpuBufferSlice var1);
}
