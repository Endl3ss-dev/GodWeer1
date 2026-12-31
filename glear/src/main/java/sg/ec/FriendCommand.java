package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class FriendCommand extends ClientCommand {
   private final StringChoiceArgument stringChoiceArgument = new StringChoiceArgument();
   private final EventListener<ChatScreenInitEvent> chatScreenInitEventListener = this::х;
   private static final String аO_ = new String("friend");
   private static final String аO0 = new String("add");
   private static final String аOу = new String("name");
   private static final String аOI = new String("fakeName");
   private static final String аOы = new String("remove");
   private static final String аOш = new String("name");
   private static final String аOц = new String("list");
   private static final String аТЕ = new String("clear");
   private static final String аТЗ = new String("name");
   private static final String аТН = new String("Очистил список друзей.");
   private static final String аТЩ = new String(" -> ");
   private static final String аТа = new String("Protected");
   private static final String аТс = new String(", ");
   private static final String аТх = new String("Список друзей пуст.");
   private static final String аТ必 = new String("name");
   private static final String аТП = new String("fakeName");

   private void АЮ() {
      DimasikClient.getInstance().getManagers().getConfigs().getFriends().save();
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)var1.then(
            this.literal(аO0)
               .then(
                  ((RequiredArgumentBuilder)this.argument(аOу, PlayerNameArgument.players(PlayerNameArgument.Scope.ALL)).executes(var1x -> this.诶(var1x, null)))
                     .then(this.argument(аOI, StringArgumentType.greedyString()).executes(var1x -> this.诶(var1x, StringArgumentType.getString(var1x, аТП))))
               )
         ))
         .then(this.literal(аOы).then(this.argument(аOш, this.stringChoiceArgument).executes(var1x -> {
            String var2 = (String)var1x.getArgument(аТ必, String.class);
            DimasikClient.getInstance().getManagers().getFriends().removeIf(var1xx -> var1xx.getName().equalsIgnoreCase(var2));
            this.АЮ();
            ChatMessages.show("Удалил из списка друзей игрока с ником: " + var2);
            return 1;
         })))
         .then(this.literal(аOц).executes(var0 -> {
            StringBuilder var1x = new StringBuilder();

            for (FriendEntry var3 : DimasikClient.getInstance().getManagers().getFriends()) {
               var1x.append(var3.getName()).append(аТЩ).append(var3.hasAlias() ? var3.getAlias() : аТа);
               if (var3 != DimasikClient.getInstance().getManagers().getFriends().getLast()) {
                  var1x.append(аТс);
               }
            }

            if (var1x.isEmpty()) {
               ChatMessages.show(аТх);
            } else {
               ChatMessages.show(var1x.toString());
            }

            return 1;
         }))
         .then(this.literal(аТЕ).executes(var1x -> {
            DimasikClient.getInstance().getManagers().getFriends().clear();
            this.АЮ();
            ChatMessages.show(аТН);
            return 1;
         }));
   }

   private int 诶(CommandContext<ClientSuggestionProvider> var1, String var2) {
      String var3 = (String)var1.getArgument(аТЗ, String.class);
      DimasikClient.getInstance().getManagers().getFriends().put(var3, var2);
      this.АЮ();
      if (var2 != null && !var2.isBlank()) {
         ChatMessages.show("Добавил друга: " + var3 + " -> " + var2);
      } else {
         ChatMessages.show("Добавил друга: " + var3 + " -> Protected");
      }

      return 1;
   }

   public void х(ChatScreenInitEvent var1) {
      this.stringChoiceArgument.setList(DimasikClient.getInstance().getManagers().getFriends().copyNames());
   }

   public FriendCommand() {
      super(аO_);
   }
}
