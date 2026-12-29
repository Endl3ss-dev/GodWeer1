package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.GpuBufferSlice;

public interface WorldEffectRenderer {
   void dimasik$renderWorldEffects();

   void dimasik$renderShaderSky(GpuBufferSlice var1);
}
