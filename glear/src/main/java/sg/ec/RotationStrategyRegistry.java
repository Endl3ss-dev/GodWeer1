package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;

public class RotationStrategyRegistry extends ArrayList<RotationStrategy> {
   private final SmoothRotationStrategy smoothStrategy = new SmoothRotationStrategy(null);
   private final NeuroRotationStrategy field_417__GtjIEIqySKo2NuMa_cg0tno = new NeuroRotationStrategy(null);
   private final SnapReturnRotationStrategy field_417__oefEc8dl7feww1dn_ab5w6l = new SnapReturnRotationStrategy(
      null,
      () -> DimasikClient.getInstance().getManagers().getModules().getAttackAura().method_420__LivingEntity_2zo57r(),
      () -> DimasikClient.getInstance().getServices().getSelectedRotationService().getCameraRotation()
   );
   private RotationStrategy selectedStrategy = null;

   public NeuroRotationStrategy method_41c__GtjIEIqySKo2NuMa_cg0tno() {
      return this.field_417__GtjIEIqySKo2NuMa_cg0tno;
   }

   public RotationStrategyRegistry() {
      this.add(this.smoothStrategy);
      this.add(this.field_417__GtjIEIqySKo2NuMa_cg0tno);
   }

   public void setSelectedStrategy(RotationStrategy strategy) {
      this.selectedStrategy = strategy;
   }

   public SnapReturnRotationStrategy method_41c__oefEc8dl7feww1dn_ab5w6l() {
      return this.field_417__oefEc8dl7feww1dn_ab5w6l;
   }

   public RotationStrategy getSelectedStrategy() {
      return this.selectedStrategy;
   }

   public SmoothRotationStrategy getSmoothStrategy() {
      return this.smoothStrategy;
   }
}
