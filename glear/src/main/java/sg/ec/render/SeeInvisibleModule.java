package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.LivingEntity;

public class SeeInvisibleModule extends Module {
   private final ModeSetting modeSetting;
   private final EventListener<EntityRenderStateEvent> renderStateListener;
   private static final String MODULE_NAME = new String("SeeInvisible");
   private static final String MODULE_DESCRIPTION = new String("Показывает невидимых сущностей");
   private static final String MODE_LABEL = new String("Режим");
   private static final String TRANSLUCENT_OPTION = new String("Прозрачный");
   private static final String OPAQUE_OPTION = new String("Непрозрачный");
   private static final String OPAQUE_MODE = new String("Непрозрачный");

   public SeeInvisibleModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.modeSetting = new ModeSetting(MODE_LABEL, new SettingOption(TRANSLUCENT_OPTION), new SettingOption(OPAQUE_OPTION));
      this.renderStateListener = this::onEntityRenderState;
      this.addSettings(new Setting[]{this.modeSetting});
   }

   private void onEntityRenderState(EntityRenderStateEvent event) {
      if (this.isEnabled()
         && MC.player != null
         && MC.level != null
         && event.getEntity() instanceof LivingEntity entity
         && entity != MC.player
         && entity.isInvisible()
         && event.getRenderState() instanceof LivingEntityRenderState renderState) {
         if (this.modeSetting.is(OPAQUE_MODE)) {
            renderState.isInvisible = false;
            renderState.isInvisibleToPlayer = false;
         } else {
            renderState.isInvisible = true;
            renderState.isInvisibleToPlayer = false;
         }
      }
   }
}
