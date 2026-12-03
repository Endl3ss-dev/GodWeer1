package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class NeuroCommand extends ClientCommand {
   private static final String ЩЯй = new String("neuro");
   private static final String ЩЯЯ = new String("train");
   private static final String ЩЯЦ = new String("aimWeight");
   private static final double ЩЯ4 = 10.0;
   private static final String ЩЯя = new String("sac");
   private static final String ЩЯ5 = new String("kl");
   private static final double ЩЯэ = 0.005;
   private static final double ЩЯ2 = 5.0;
   private static final String ЩЯ6 = new String("setup");
   private static final String ЩЯ8 = new String("gpu");
   private static final String ЩЯю = new String("cpu");
   private static final String ЩЯм = new String("stop");
   private static final String ЩЯь = new String("reload");
   private static final String ЩЯи = new String("records");
   private static final String ЩЯе = new String("status");
   private static final String ЩЯМ = new String("cpu");
   private static final String ЩЯч = new String("gpu");
   private static final String ЩЯп = new String("kl");
   private static final String ЩЯЫ = new String("aimWeight");

   public NeuroCommand() {
      super(ЩЯй);
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.then(((LiteralArgumentBuilder)this.literal(ЩЯЯ).executes(var0 -> {
         NeuroTrainingEnvironment.оУ();
         return 1;
      })).then(this.argument(ЩЯЦ, DoubleArgumentType.doubleArg(0.0, 10.0)).executes(var0 -> {
         NeuroTrainingEnvironment.ц(DoubleArgumentType.getDouble(var0, ЩЯЫ));
         return 1;
      })));
      var1.then(((LiteralArgumentBuilder)this.literal(ЩЯя).executes(var0 -> {
         NeuroTrainingEnvironment.оЛ();
         return 1;
      })).then(this.argument(ЩЯ5, DoubleArgumentType.doubleArg(0.005, 5.0)).executes(var0 -> {
         NeuroTrainingEnvironment.Ъ(DoubleArgumentType.getDouble(var0, ЩЯп));
         return 1;
      })));
      var1.then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)this.literal(ЩЯ6).executes(var0 -> {
         NeuroTrainingEnvironment.оИ();
         return 1;
      })).then(this.literal(ЩЯ8).executes(var0 -> {
         NeuroTrainingEnvironment.Ма(ЩЯч);
         return 1;
      }))).then(this.literal(ЩЯю).executes(var0 -> {
         NeuroTrainingEnvironment.Ма(ЩЯМ);
         return 1;
      })));
      var1.then(this.literal(ЩЯм).executes(var0 -> {
         NeuroTrainingEnvironment.ок();
         return 1;
      }));
      var1.then(this.literal(ЩЯь).executes(var0 -> {
         ChatMessages.show(NeuroRotationStrategy.method_41d__String_10kvj7p());
         ChatMessages.show(NeuroRotationStrategy.у());
         ChatMessages.show(NeuroRotationStrategy.method_413__String_10kvj7p());
         return 1;
      }));
      var1.then(this.literal(ЩЯи).executes(var0 -> {
         ChatMessages.show(NeuroRotationStrategy.method_413__String_10kvj7p());
         return 1;
      }));
      var1.then(this.literal(ЩЯе).executes(var0 -> {
         ChatMessages.show(NeuroRotationStrategy.method_434__String_10kvj7p());
         ChatMessages.show(NeuroRotationStrategy.method_435__String_10kvj7p());
         ChatMessages.show(NeuroRotationStrategy.method_41c__String_10kvj7p());
         ChatMessages.show(NeuroTrainingEnvironment.юх());
         return 1;
      }));
   }
}
