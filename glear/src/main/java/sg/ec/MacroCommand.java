package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class MacroCommand extends ClientCommand {
   private final StringChoiceArgument З = new StringChoiceArgument();
   private final StringChoiceArgument Н = new StringChoiceArgument();
   private final EventListener<ChatScreenInitEvent> chatScreenInitEventListener = this::в;
   private static final String Бд = new String("macro");
   private static final String БИ = new String("add");
   private static final String Б9 = new String("key");
   private static final String Бк = new String("command");
   private static final String Б3 = new String("remove");
   private static final String Б衣 = new String("key");
   private static final String БХ = new String("clear");
   private static final String Б1 = new String("Очистил список макросов.");
   private static final String Бн = new String("key");
   private static final String Б_ = new String("key");
   private static final String Б0 = new String("command");

   public MacroCommand() {
      super(Бд);
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.then(
               this.literal(БИ).then(this.argument(Б9, this.З).then(this.argument(Бк, StringArgumentType.greedyString()).executes(var0 -> {
                  String keyName = (String)var0.getArgument(Б_, String.class);
                  String sx = (String)var0.getArgument(Б0, String.class);
                  int sxx = KeyNames.CODES_BY_NAME.get(keyName);
                  DimasikClient.getInstance().getManagers().getMacros().add(new KeybindMacro(sx, sxx));
                  ChatMessages.show("Добавил в список макросов новый макро с клавишей: " + keyName + " и командой: " + sx);
                  return 1;
               })))
            ))
            .then(this.literal(Б3).then(this.argument(Б衣, this.Н).executes(var0 -> {
               String var1x = (String)var0.getArgument(Бн, String.class);
               int var2 = KeyNames.CODES_BY_NAME.get(var1x);
               DimasikClient.getInstance().getManagers().getMacros().removeIf(var1xx -> var1xx.getKeyCode() == var2);
               ChatMessages.show("Удалил из списка макросов макро с клавишей: " + var1x);
               return 1;
            }))))
         .then(this.literal(БХ).executes(var0 -> {
            DimasikClient.getInstance().getManagers().getMacros().clear();
            ChatMessages.show(Б1);
            return 1;
         }));
   }

   public void в(ChatScreenInitEvent var1) {
      this.З.setList(KeyNames.CODES_BY_NAME.keySet().stream().toList());
      this.Н.setList(DimasikClient.getInstance().getManagers().getMacros().copyKeyNames());
   }
}
