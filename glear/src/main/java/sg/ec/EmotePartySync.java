package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import io.netty.channel.Channel;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.function.BooleanSupplier;
import java.util.stream.Collectors;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.world.entity.player.Player;

public final class EmotePartySync {
   private static final String МГ = new String(":25565");
   private static final String МА = new String("Эмоция видна только вам: нет подтверждённой IRC-пати.");
   private final EmoteSessionCache sessionCache = new EmoteSessionCache();
   private final UUID ф = UUID.randomUUID();
   private BooleanSupplier с = () -> false;
   private BooleanSupplier field_445__BooleanSupplier_rfnif1 = () -> false;
   private BooleanSupplier 必 = () -> false;
   private boolean аР;
   private boolean аз;
   private Channel field_445__Channel_13hedfl;
   private EmotePartySync.PresenceContext field_417__C_781G7imWXPfUQrzq_xM5PFzpUpiOE5hb0_ehex05;
   private EmoteSyncMessage emoteSyncMessage;
   private long Нп;
   private long НЫ;
   private long Н诶;
   private static final long Мр = 1000000000L;
   private static final String Мг = new String("Эмоция видна только вам: IRC не подключён или ещё проходит авторизацию.");
   private static final long Мт = 1000000000L;
   private static final String МЙ = new String("encrypt");
   private static final String МФ = new String("decrypt");
   private static final long МЖ = 1000000L;
   private static final long МЭ = 1000000L;
   private static final String Мъ = new String("Не удалось отправить эмоцию в IRC; синхронизация временно недоступна.");
   private static final EmotePartySync field_417__C_781G7imWXPfUQrzq_13ehp0o = new EmotePartySync();
   private static final long МЮ = 3500L;
   private static final Map<String, EmoteDefinition> Еп = EmoteDefinition.ALL
      .stream()
      .collect(Collectors.toUnmodifiableMap(EmoteDefinition::id, var0 -> (EmoteDefinition)var0));

   public void к2() {
      EmoteSyncMessage var1 = this.emoteSyncMessage;
      this.emoteSyncMessage = null;
      this.НЫ = 0L;
      if (var1 != null
         && this.И(this.field_445__Channel_13hedfl)
         && (
            var1.scope() != EmoteSyncMessage.Scope.PARTY
               || var1.party().equalsIgnoreCase(PartyController.method_418__lPc430LIkyo22MjR_waxm6x().ИЕ())
                  && Objects.equals(var1.partySession(), PartyController.method_418__lPc430LIkyo22MjR_waxm6x().method_418__UUID_1wvzyt7())
         )) {
         this.И(
            this.field_445__Channel_13hedfl,
            new EmoteSyncMessage(
               1,
               this.ф,
               ++this.Нп,
               var1.id(),
               var1.player(),
               var1.name(),
               var1.member(),
               var1.server(),
               var1.dimension(),
               var1.party(),
               var1.partySession(),
               var1.scope(),
               var1.emote(),
               var1.variant(),
               EmoteSyncMessage.State.CLEAR,
               var1.elapsedMillis(),
               var1.stopAgeMillis(),
               System.currentTimeMillis()
            )
         );
      }
   }

   private EmoteSyncMessage.Scope п() {
      return this.field_445__BooleanSupplier_rfnif1.getAsBoolean() ? EmoteSyncMessage.Scope.PARTY : EmoteSyncMessage.Scope.ALL;
   }

   private void И(Channel var1, EmoteSyncMessage var2) {
      var1.writeAndFlush(new EmoteMessageHandler(var2.encode(), var2.scope(), null)).addListener(var2x -> Minecraft.getInstance().execute(() -> {
            if (this.field_445__Channel_13hedfl == var1) {
               if (var2x.isSuccess()) {
                  this.аз = false;
               } else {
                  this.Па(Мъ);
               }
            }
         }));
   }

   public void кЦ() {
      this.к2();
      EmotePoseAnimator.Еэ();
      this.sessionCache.clear();
      this.аз = false;
   }

   private boolean И(Channel var1) {
      return var1 != null && var1.isActive() && var1.isWritable() && var1.pipeline().get(МЙ) != null && var1.pipeline().get(МФ) != null;
   }

   private void у(Minecraft var1) {
      this.ке();
      if (this.Вд() && this.field_417__C_781G7imWXPfUQrzq_xM5PFzpUpiOE5hb0_ehex05 != null) {
         EmotePoseAnimator.弟(this.必.getAsBoolean());
         this.Пй(false);
         this.sessionCache.prune(System.nanoTime());
      }
   }

   private boolean И(EmotePartySync.PresenceContext var1) {
      PartyController var2 = PartyController.method_418__lPc430LIkyo22MjR_waxm6x();
      return !var1.party.isEmpty() && var1.party.equalsIgnoreCase(var2.ИЕ()) && Objects.equals(var1.partySession, var2.method_418__UUID_1wvzyt7());
   }

   public boolean Вд() {
      return this.с.getAsBoolean();
   }

   private void п(IrcConnection var1, Channel var2, Minecraft var3) {
      var2.eventLoop().execute(() -> {
         if (var1.method_34__C_48J1Sm55bqn1XY3x_ups3mb().getChannel() == var2 && var2.isActive()) {
            CustomIrcPacketList var4 = var1.method_34__qlmoHdirG78xlsAM_cmpk9n().getCustomPackets();
            boolean var5 = var4.stream().anyMatch(var0 -> {
               if (var0 instanceof EmoteMessageHandler var1xx && var1xx.getScope() == EmoteSyncMessage.Scope.ALL) {
                  return true;
               }

               return false;
            });
            boolean var6 = var4.stream().anyMatch(var0 -> {
               if (var0 instanceof EmoteMessageHandler var1xx && var1xx.getScope() == EmoteSyncMessage.Scope.PARTY) {
                  return true;
               }

               return false;
            });
            if (!var5 || !var6) {
               var4.removeIf(var0 -> var0 instanceof EmoteMessageHandler);

               for (EmoteSyncMessage.Scope var10 : EmoteSyncMessage.Scope.values()) {
                  var4.add(new EmoteMessageHandler("", var10, var3xxx -> {
                     long var4x = System.currentTimeMillis();
                     var3.execute(() -> {
                        if (this.field_445__Channel_13hedfl == var2 && var2.isActive()) {
                           this.И(var3xxx, var4x);
                        }
                     });
                  }));
               }
            }
         }
      });
   }

   private void Па(String var1) {
      if (!this.аз) {
         this.аз = true;
         ChatMessages.show(var1);
      }
   }

   private UUID И(EmoteSyncMessage var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (this.Вд()
         && this.field_417__C_781G7imWXPfUQrzq_xM5PFzpUpiOE5hb0_ehex05 != null
         && this.field_417__C_781G7imWXPfUQrzq_xM5PFzpUpiOE5hb0_ehex05.world == var2.level
         && var2.player != null
         && !var1.player().equals(var2.player.getUUID())
         && this.field_417__C_781G7imWXPfUQrzq_xM5PFzpUpiOE5hb0_ehex05.server.equals(var1.server())
         && this.field_417__C_781G7imWXPfUQrzq_xM5PFzpUpiOE5hb0_ehex05.dimension.equals(var1.dimension())) {
         Player var3 = var2.level.getPlayerByUUID(var1.player());
         if (var3 == null || !var3.getGameProfile().name().equalsIgnoreCase(var1.name())) {
            var3 = var2.level.players().stream().filter(var1xx -> var1xx.getGameProfile().name().equalsIgnoreCase(var1.name())).findFirst().orElse(null);
         }

         if (var3 != null && var3 != var2.player && !var3.getUUID().equals(var2.player.getUUID())) {
            boolean var4 = PartyController.method_418__lPc430LIkyo22MjR_waxm6x().И(var1.party(), var1.member(), var1.player(), var1.partySession());
            return var1.visibleTo(this.field_445__BooleanSupplier_rfnif1.getAsBoolean(), var4) ? var3.getUUID() : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private EmotePartySync.PresenceContext И(Minecraft var1, IrcConnection var2) {
      if (var1.player != null && var1.level != null) {
         ServerData var3 = var1.getConnection() == null ? null : var1.getConnection().getServerData();
         String var4 = var3 != null && !var1.isLocalServer() ? var3.ip.trim().toLowerCase(Locale.ROOT) : "";
         if (var4.endsWith(МГ)) {
            var4 = var4.substring(0, var4.length() - 6);
         }

         PartyController var5 = PartyController.method_418__lPc430LIkyo22MjR_waxm6x();
         String var6 = var5.ИЕ();
         return new EmotePartySync.PresenceContext(
            var1.level,
            var1.player.getUUID(),
            var1.player.getGameProfile().name(),
            var2 == null ? "" : var2.method_34__C_48J1Sm55bqn1XY3x_ups3mb().method_32_42e(),
            var4,
            var1.level.dimension().identifier().toString(),
            var6,
            var6.isEmpty() ? null : var5.method_418__UUID_1wvzyt7()
         );
      } else {
         return null;
      }
   }

   public void кЗ() {
      this.ке();
      this.Пй(true);
   }

   public void И(BooleanSupplier var1, BooleanSupplier var2, BooleanSupplier var3) {
      this.с = var1;
      this.field_445__BooleanSupplier_rfnif1 = var2;
      this.必 = var3;
      if (!this.аР) {
         this.аР = true;
         ClientTickEvents.END_CLIENT_TICK.register(this::у);
      }
   }

   private void И(EmoteSyncMessage var1, long var2) {
      UUID var4 = this.И(var1);
      if (var4 != null) {
         EmoteDefinition var5 = Еп.get(var1.emote());
         if (var5 != null && var5.animations().contains(var1.variant())) {
            long var6 = Math.max(0L, System.currentTimeMillis() - var2);
            if (var6 < 3500L) {
               long var8 = System.nanoTime();
               if (this.sessionCache.accept(var4, var1, var8)) {
                  EmotePoseAnimator.Э(var4, var1, var5, var8, var1.transitMillis(var2) + var6);
               }
            }
         }
      }
   }

   public static EmotePartySync method_418__C_781G7imWXPfUQrzq_13ehp0o() {
      return field_417__C_781G7imWXPfUQrzq_13ehp0o;
   }

   private void Пй(boolean var1) {
      EmotePoseAnimator.EmotePlayback var2 = EmotePoseAnimator.method_42d__C_92HteVpCfgjeBrdQ_IrothwLWHxKWOXii_1ghe3nd();
      if (this.Вд() && var2 != null && this.field_417__C_781G7imWXPfUQrzq_xM5PFzpUpiOE5hb0_ehex05 != null) {
         long var3 = System.nanoTime();
         if (var1 || this.emoteSyncMessage == null || var3 - this.НЫ >= 1000000000L) {
            if (this.п() == EmoteSyncMessage.Scope.PARTY && !this.И(this.field_417__C_781G7imWXPfUQrzq_xM5PFzpUpiOE5hb0_ehex05)) {
               if (var1) {
                  this.Па(МА);
               }
            } else if (!this.И(this.field_445__Channel_13hedfl)) {
               if (var1) {
                  this.Па(Мг);
               }
            } else {
               EmoteSyncMessage.Scope var5 = this.п();
               String var6 = var5 == EmoteSyncMessage.Scope.PARTY ? this.field_417__C_781G7imWXPfUQrzq_xM5PFzpUpiOE5hb0_ehex05.party : "";
               UUID var7 = var5 == EmoteSyncMessage.Scope.PARTY ? this.field_417__C_781G7imWXPfUQrzq_xM5PFzpUpiOE5hb0_ehex05.partySession : null;
               EmoteSyncMessage var8 = new EmoteSyncMessage(
                  1,
                  this.ф,
                  ++this.Нп,
                  var2.П,
                  this.field_417__C_781G7imWXPfUQrzq_xM5PFzpUpiOE5hb0_ehex05.player,
                  this.field_417__C_781G7imWXPfUQrzq_xM5PFzpUpiOE5hb0_ehex05.name,
                  this.field_417__C_781G7imWXPfUQrzq_xM5PFzpUpiOE5hb0_ehex05.member,
                  this.field_417__C_781G7imWXPfUQrzq_xM5PFzpUpiOE5hb0_ehex05.server,
                  this.field_417__C_781G7imWXPfUQrzq_xM5PFzpUpiOE5hb0_ehex05.dimension,
                  var6,
                  var7,
                  var5,
                  var2.emoteDefinition.id(),
                  var2.аО,
                  var2.emoteTimeline.stoppedAtNanos == 0L ? EmoteSyncMessage.State.PLAY : EmoteSyncMessage.State.STOP,
                  Math.max(0L, (var3 - var2.emoteTimeline.startedAtNanos) / 1000000L),
                  var2.emoteTimeline.stoppedAtNanos == 0L ? 0L : Math.max(0L, (var3 - var2.emoteTimeline.stoppedAtNanos) / 1000000L),
                  System.currentTimeMillis()
               );
               if (var8.valid()) {
                  this.emoteSyncMessage = var8;
                  this.НЫ = var3;
                  this.И(this.field_445__Channel_13hedfl, var8);
               }
            }
         }
      }
   }

   boolean И(UUID var1, long var2) {
      EmoteSyncMessage var4 = this.sessionCache.getVisible(var1, var2);
      return var4 != null && var1.equals(this.И(var4));
   }

   public void ке() {
      Minecraft var1 = Minecraft.getInstance();
      IrcConnection var2 = IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj();
      Channel var3 = var2 == null ? null : var2.method_34__C_48J1Sm55bqn1XY3x_ups3mb().getChannel();
      if (var3 != null && !var3.isActive()) {
         var3 = null;
      }

      if (this.field_445__Channel_13hedfl != var3) {
         this.кЦ();
         this.field_445__Channel_13hedfl = var3;
         if (var3 != null) {
            this.п(var2, var3, var1);
         }
      }

      if (var3 != null && System.nanoTime() - this.Н诶 >= 1000000000L) {
         this.Н诶 = System.nanoTime();
         this.п(var2, var3, var1);
      }

      EmotePartySync.PresenceContext var4 = this.И(var1, var2);
      if (!Objects.equals(this.field_417__C_781G7imWXPfUQrzq_xM5PFzpUpiOE5hb0_ehex05, var4)) {
         this.кЦ();
         this.field_417__C_781G7imWXPfUQrzq_xM5PFzpUpiOE5hb0_ehex05 = var4;
      }

      if (!this.Вд()) {
         this.кЦ();
      } else if (this.emoteSyncMessage != null && this.emoteSyncMessage.scope() != this.п()) {
         this.к2();
      }
   }

   private static record PresenceContext(
      Object world, UUID player, String name, String member, String server, String dimension, String party, UUID partySession
   ) {
   }
}
