package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import io.netty.channel.Channel;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public final class PartyController {
   private static final String Щф必 = new String("Дождитесь ответа на предыдущую операцию с группой.");
   private final PartyOperationTracker operations = new PartyOperationTracker();
   private final ArrayBlockingQueue<PartyController.ReceivedPacket> field_417__ArrayBlockingQueue_nol4cb = new ArrayBlockingQueue<>(512);
   private final Map<UUID, LivingEntity> 西 = new HashMap<>();
   private Channel Щ;
   private PartyStateStore field_417__fduwBxlM7uzzs6ZM_1n8ulz5;
   private boolean Зl;
   private boolean Зо;
   private PartyController.PendingOperation field_417__lPc430LIkyo22MjR_Hw7Fs9s96iLy26Io_14xak3j;
   private static final long Щфс = 999999L;
   private static final long Щфх = 1000000L;
   private static final String ЩфП = new String("Название и пароль группы: до 128 символов, латиница, цифры, _, -, + и точка.");
   private static final String Щфф = new String("Сначала покиньте текущую группу.");
   private static final String Щфл = new String("IRC ещё не инициализирован.");
   private static final String ЩфД = new String("Ожидаю готовности IRC; запрос группы поставлен в очередь.");
   private static final String ЩфШ = new String("IRC недоступен. Операция с группой не отправлена.");
   private static final String ЩфР = new String("Операция с группой уже выполняется или содержит неверные данные.");
   private static final String Щфз = new String("IRC недоступен или ещё проходит авторизацию. Сообщение не отправлено.");
   private static final String Щфр = new String("Вы не состоите в подтверждённой группе.");
   private static final String ЩфГ = new String("Дождитесь завершения операции с группой.");
   private static final String Щфт = new String("Сообщение должно содержать от 1 до 512 символов без управляющих кодов и §.");
   private static final String ЩфА = new String("IRC недоступен или ещё проходит авторизацию. Сообщение не отправлено.");
   private static final String Щфг = new String("Сообщение должно содержать от 1 до 512 символов без управляющих кодов и §.");
   private static final String ЩфЖ = new String("[\\p{Cntrl}]");
   private static final String ЩфЭ = new String("Соединение потеряно до ответа на операцию с группой. Результат неизвестен.");
   private static final String ЩфЙ = new String(":25565");
   private static final String ЩфЮ = new String("IRC не подтвердил операцию с группой. Результат неизвестен; соединение будет обновлено.");
   private static final long ЩфФ = 30000000000L;
   private static final String ЩфЛ = new String("Не удалось дождаться IRC. Запрос группы отменён.");
   private static final long Щфъ = 30000000000L;
   private static final String ЩфO = new String("tracking-tick");
   private static final String ЩфЧ = new String("TICK_STATUS");
   private static final long ЩфТ = 5000L;
   private static final String Щфв = new String("null");
   private static final String Щфж = new String("none");
   private static final String Щфщ = new String("null");
   private static final String Щф7 = new String("dimasik-party");
   private static final String Щфl = new String("dimasik-party");
   private static final String Щфо = new String("inbound");
   private static final String ЩфЪ = new String("dimasik-party");
   private static final String Щфй = new String(":");
   private static final String ЩфЯ = new String("party.disbanded");
   private static final String ЩфЦ = new String("Не удалось отправить сообщение в IRC.");
   private static final String Щф4 = new String("Не удалось отправить сообщение в группу.");
   private static final String Щфя = new String("Не удалось отправить операцию с группой. Соединение будет восстановлено.");
   private static final PartyController field_417__lPc430LIkyo22MjR_waxm6x = new PartyController();

   public Map<UUID, PartyStateStore.PositionState> method_445__Map_i9eozg() {
      return this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5 == null ? Map.of() : this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.method_425__Map_i9eozg();
   }

   public static PartyController method_418__lPc430LIkyo22MjR_waxm6x() {
      return field_417__lPc430LIkyo22MjR_waxm6x;
   }

   public boolean И(String var1, String var2, UUID var3, UUID var4) {
      return var1 != null
         && !var1.isEmpty()
         && var1.equalsIgnoreCase(this.ИЕ())
         && this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5 != null
         && this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.А(var2, var3, var4);
   }

   public List<PartyStateStore.LocalContext> method_419__List_1wvunsu() {
      return this.ИЕ().isEmpty() ? List.of() : this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.诶(System.nanoTime());
   }

   public boolean ИO() {
      return this.И(PartyOperationTracker.Action.LEAVE, "", "");
   }

   public boolean м(String var1) {
      this.Мм();
      if (!this.ИЗ()) {
         return к(ЩфА);
      } else if (var1 != null && !var1.isBlank() && var1.length() <= 512 && !var1.codePoints().anyMatch(var0 -> Character.isISOControl(var0) || var0 == 167)) {
         this.Щ.writeAndFlush(new IrcMessagePacket(ChatRoleFormatter.prefixLocalRole(var1))).addListener(var0 -> {
            if (!var0.isSuccess()) {
               ChatMessages.show(ЩфЦ);
            }
         });
         return true;
      } else {
         return к(Щфг);
      }
   }

   private void Му() {
      DimasikClient var1 = DimasikClient.getInstance();
      if (var1 != null && var1.getManagers() != null && var1.getManagers().getModules() != null) {
         PartyModule var2 = var1.getManagers().getModules().getParty();
         if (var2 != null && !var2.isEnabled()) {
            var2.enable();
         }
      }
   }

   public boolean method_418__boolean(PartyMarker var1) {
      return this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5 != null && this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.я(var1);
   }

   public LivingEntity method_418__LivingEntity_2zo57r(PartyMarker var1) {
      LivingEntity var2 = this.西.get(var1.entityUuid());
      return var2 != null && !var2.isRemoved() && var2.isAlive() ? var2 : null;
   }

   public boolean И(String var1, String var2, boolean var3) {
      return this.И(var3 ? PartyOperationTracker.Action.CREATE : PartyOperationTracker.Action.JOIN, var1, var2);
   }

   private boolean И(PartyOperationTracker.Action var1, String var2, String var3) {
      this.Мм();
      if (this.Иц()) {
         return к(Щф必);
      } else {
         boolean var4 = var1 == PartyOperationTracker.Action.JOIN || var1 == PartyOperationTracker.Action.CREATE;
         if (!var4 || PartyOperationTracker.isValidPartyToken(var2) && PartyOperationTracker.isValidPassword(var3)) {
            if (var4 && this.И5()) {
               return к(Щфф);
            } else if (!this.ИЗ()) {
               IrcConnection var5 = IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj();
               if (var5 == null) {
                  return к(Щфл);
               } else {
                  if (!var4) {
                     this.operations.clearSavedCredentials();
                  }

                  this.field_417__lPc430LIkyo22MjR_Hw7Fs9s96iLy26Io_14xak3j = new PartyController.PendingOperation(var1, var2, var3, System.nanoTime());
                  var5.тЕ();
                  ChatMessages.show(ЩфД);
                  return true;
               }
            } else {
               return this.И(var1, var2, var3, false);
            }
         } else {
            return к(ЩфП);
         }
      }
   }

   public long method_424__long() {
      return this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5 == null
         ? 0L
         : (this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.method_44f__long(System.nanoTime()) + 999999L) / 1000000L;
   }

   private void Мм() {
      IrcConnection var1 = IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj();
      Channel var2 = var1 == null ? null : var1.method_431__Channel_13hedfl();
      if (var2 != null && !var2.isActive()) {
         var2 = null;
      }

      if (this.Щ != var2) {
         if (this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5 != null) {
            if (this.operations.getPendingOperation() != null) {
               ChatMessages.show(ЩфЭ);
            }

            this.operations.handleDisconnect(this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5);
         }

         this.Щ = var2;
         this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5 = null;
         this.Зо = false;
         this.西.clear();
         this.field_417__ArrayBlockingQueue_nol4cb.clear();
         if (var2 != null) {
            Channel var3 = var2;
            Minecraft var4 = Minecraft.getInstance();
            PartyStateStore var5 = new PartyStateStore(var1.method_34__C_48J1Sm55bqn1XY3x_ups3mb().method_32_42e(), var2x -> {
               if (this.Щ == var3 && this.ИЗ()) {
                  var3.writeAndFlush(new PartyIrcInboundHandler.PresenceHandler(var2x.encode(), null)).addListener(var1xx -> {
                     if (!var1xx.isSuccess()) {
                        var3.close();
                     }
                  });
               }
            });
            this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5 = var5;
            var3.eventLoop()
               .execute(
                  () -> {
                     if (var1.method_431__Channel_13hedfl() == var3 && var3.isActive()) {
                        CustomIrcPacketList var5x = var1.method_34__qlmoHdirG78xlsAM_cmpk9n().getCustomPackets();
                        var5x.removeIf(
                           var0 -> var0 instanceof PartyIrcInboundHandler.PresenceHandler || var0 instanceof PartyIrcInboundHandler.PartyChatHandler
                        );
                        var5x.add(
                           new PartyIrcInboundHandler.PresenceHandler(
                              "",
                              var2xx -> this.field_417__ArrayBlockingQueue_nol4cb.offer(new PartyController.ReceivedPacket(var3, var2xx, System.nanoTime()))
                           )
                        );
                        var5x.add(
                           new PartyIrcInboundHandler.PartyChatHandler(
                              "",
                              var2xx -> this.field_417__ArrayBlockingQueue_nol4cb.offer(new PartyController.ReceivedPacket(var3, var2xx, System.nanoTime()))
                           )
                        );
                        if (var3.pipeline().get(Щф7) != null) {
                           var3.pipeline().remove(Щфl);
                        }

                        var3.pipeline().addAfter(Щфо, ЩфЪ, new PartyIrcInboundHandler(var4xxx -> var4.execute(() -> {
                              if (this.Щ == var3 && var3.isActive()) {
                                 boolean var4xxxx = var5.АС();
                                 this.operations.handleReply(var5, var4xxx, System.nanoTime());
                                 if (!var4xxxx && var5.АС()) {
                                    this.Му();
                                 }

                                 if (!var5.АС()) {
                                    this.西.clear();
                                 }
                              }
                           }), var4xxx -> var4.execute(() -> {
                              if (this.Щ == var3 && var3.isActive()) {
                                 boolean var4xxxx = var5.АС();
                                 var5.method_36_36(var4xxx);
                                 if (var4xxxx && !var5.АС()) {
                                    this.operations.handleReply(var5, ЩфЯ, System.nanoTime());
                                    this.西.clear();
                                 }
                              }
                           }), () -> var4.execute(this::Мм)));
                        String var6 = String.join(
                           Щфй, var1.method_34__qlmoHdirG78xlsAM_cmpk9n().getPartyMembers().stream().map(var0 -> var0.getName()).toList()
                        );
                        var4.execute(() -> {
                           if (this.Щ == var3 && var3.isActive()) {
                              var5.method_36_36(var6);
                              this.Зо = true;
                           }
                        });
                     }
                  }
               );
         }
      }
   }

   public List<String> method_44e__List_1wvunsu() {
      return this.ИЕ().isEmpty() ? List.of() : this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.method_44f__List_1wvunsu(System.nanoTime());
   }

   public void Мк() {
      if (this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5 != null) {
         this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.ь(System.nanoTime());
      }
   }

   public PartyPosition findPlayerPosition(String name) {
      return this.ИЕ().isEmpty() ? null : this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.findPlayerPosition(name, System.nanoTime());
   }

   private boolean ИЗ() {
      IrcConnection var1 = IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj();
      return this.Зо && var1 != null && var1.е7() && var1.method_431__Channel_13hedfl() == this.Щ && this.Щ != null && this.Щ.isActive() && this.Щ.isWritable();
   }

   public boolean И5() {
      return !this.ИЕ().isEmpty();
   }

   public UUID method_418__UUID_1wvzyt7() {
      return this.Щ != null && this.Щ.isActive() && this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5 != null
         ? this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.method_44f__UUID_1wvzyt7()
         : null;
   }

   public boolean И(String var1, double var2, double var4, double var6, int var8) {
      return this.ИЗ()
         && !this.Иц()
         && this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5 != null
         && this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.А(var1, var2, var4, var6, var8, System.nanoTime());
   }

   public String Ид() {
      IrcConnection var1 = IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj();
      return "channel="
         + (this.Щ == null ? Щфв : this.Щ.id())
         + " ready="
         + (var1 != null && var1.е7())
         + " bridgeReady="
         + this.Зо
         + " pending="
         + (this.operations.getPendingOperation() == null ? Щфж : this.operations.getPendingOperation().action())
         + " session="
         + (this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5 == null ? Щфщ : this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.АШ());
   }

   public boolean у(String var1) {
      return !this.ИЕ().isEmpty() && this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.method_42e__boolean(var1);
   }

   public boolean Иц() {
      return this.operations.getPendingOperation() != null || this.field_417__lPc430LIkyo22MjR_Hw7Fs9s96iLy26Io_14xak3j != null;
   }

   private void И(Minecraft var1, PartyPosition var2) {
      this.西.clear();
      if (var2 != null && var1.level != null) {
         HashSet var3 = new HashSet();

         for (PartyStateStore.MarkerState var5 : this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.method_44d__Map_i9eozg().values()) {
            PartyMarker var6 = var5.getMarker();
            if (var6.entityUuid() != null && this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.я(var6)) {
               var3.add(var6.entityUuid());
            }
         }

         if (!var3.isEmpty()) {
            for (Entity var9 : var1.level.entitiesForRendering()) {
               if (var9 instanceof LivingEntity) {
                  LivingEntity var11 = (LivingEntity)var9;
                  if (var11.isAlive() && var3.contains(var9.getUUID())) {
                     this.西.put(var9.getUUID(), var11);
                  }
               }
            }

            PartyMarker var8 = this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.getLocalMarker();
            if (var8 != null && var8.entityUuid() != null) {
               LivingEntity var10 = this.西.get(var8.entityUuid());
               if (var10 != null) {
                  this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.А(var10.getUUID(), var10.getX(), var10.getY(), var10.getZ());
               }
            }
         }
      }
   }

   public String method_418__String_10kvj7p(UUID var1, String var2) {
      return this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5 == null ? null : this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.method_44f__String_10kvj7p(var1, var2);
   }

   public CosmeticSelection getPlayerSelection(UUID uuid, String name) {
      return this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5 == null ? null : this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.getPlayerSelection(uuid, name);
   }

   private static boolean к(String var0) {
      ChatMessages.show(var0);
      return false;
   }

   public boolean И(PartyPosition var1) {
      return this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5 != null && this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.я(var1);
   }

   public boolean И(String var1, LivingEntity var2, int var3) {
      if (this.ИЗ() && !this.Иц() && this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5 != null && var2 != null && var2.isAlive()) {
         String var4 = var2.getName().getString().replaceAll(ЩфЖ, "").strip();
         if (var4.isEmpty()) {
            var4 = var2.getType().getDescription().getString();
         }

         if (var4.length() > 64) {
            var4 = var4.substring(0, 64);
         }

         boolean var5 = this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5
            .А(
               var1,
               var2.getX(),
               var2.getY(),
               var2.getZ(),
               var3,
               var2.getUUID(),
               BuiltInRegistries.ENTITY_TYPE.getKey(var2.getType()).toString(),
               var4,
               System.nanoTime()
            );
         if (var5) {
            this.西.put(var2.getUUID(), var2);
         }

         return var5;
      } else {
         return false;
      }
   }

   private boolean И(PartyOperationTracker.Action var1, String var2, String var3, boolean var4) {
      if (this.ИЗ() && this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5 != null) {
         PartyStateStore var5 = this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5;
         Channel var6 = this.Щ;
         PartyOperationTracker.PendingOperation var7 = this.operations.beginOperation(var5, var1, var2, var3, var4, System.nanoTime());
         if (var7 == null) {
            return к(ЩфР);
         } else {
            String var8 = var3.isEmpty() ? var2 : var2 + ":" + var3;

            IrcPacket var9 = (IrcPacket)(switch (var1) {
               case JOIN -> new IrcPartyJoinPacket(var8);
               case CREATE -> new IrcPartyCreatePacket(var8);
               case LEAVE -> new IrcPartyLeavePacket();
               case DISBAND -> new IrcPartyDisbandPacket();
            });
            var6.writeAndFlush(var9).addListener(var4x -> {
               if (!var4x.isSuccess()) {
                  Minecraft.getInstance().execute(() -> {
                     if (this.Щ == var6 && this.operations.cancelOperation(var5, var7)) {
                        ChatMessages.show(Щфя);
                        var6.close();
                     }
                  });
               }
            });
            return true;
         }
      } else {
         return к(ЩфШ);
      }
   }

   public boolean Б(String var1) {
      this.Мм();
      if (!this.ИЗ()) {
         return к(Щфз);
      } else if (!this.И5()) {
         return к(Щфр);
      } else if (this.Иц()) {
         return к(ЩфГ);
      } else {
         PartyStateStore var2 = this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5;
         PartyChatMessage var3 = var2.createChatMessage(var1 == null ? "" : var1.strip());
         if (var3 == null) {
            return к(Щфт);
         } else {
            Channel var4 = this.Щ;
            var4.writeAndFlush(new PartyIrcInboundHandler.PartyChatHandler(var3.encode(), null)).addListener(var3xx -> Minecraft.getInstance().execute(() -> {
                  if (!var3xx.isSuccess()) {
                     ChatMessages.show(Щф4);
                  } else if (this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5 == var2 && var2.А(var3)) {
                     ChatMessages.show(ChatRoleFormatter.formatPartyChat(var3));
                  }
               }));
            return true;
         }
      }
   }

   public void МБ() {
      this.ИO();
   }

   public boolean method_418__boolean(UUID var1, String var2) {
      return this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5 != null && this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.method_44f__boolean(var1, var2);
   }

   public void Мт() {
      if (!this.Зl) {
         this.Зl = true;
         this.Мм();
         ClientTickEvents.END_CLIENT_TICK.register(this::ж);
      }
   }

   private void ж(Minecraft var1) {
      this.Мм();
      long var2 = System.nanoTime();
      if (this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5 != null) {
         PartyPosition var4 = null;
         ServerData var5 = var1.getConnection() == null ? null : var1.getConnection().getServerData();
         if (var1.level != null && var1.player != null && !var1.isLocalServer() && var5 != null) {
            String var6 = var5.ip.trim().toLowerCase(Locale.ROOT);
            if (var6.endsWith(ЩфЙ)) {
               var6 = var6.substring(0, var6.length() - 6);
            }

            var4 = new PartyPosition(
               1,
               IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj().method_34__C_48J1Sm55bqn1XY3x_ups3mb().method_32_42e(),
               var1.player.getUUID(),
               var1.player.getGameProfile().name(),
               var6,
               var1.level.dimension().identifier().toString(),
               var1.player.getX(),
               var1.player.getY(),
               var1.player.getZ(),
               true
            );
         }

         for (int var13 = 0; var13 < 128; var13++) {
            PartyController.ReceivedPacket var7 = this.field_417__ArrayBlockingQueue_nol4cb.poll();
            if (var7 == null) {
               break;
            }

            if (var7.channel == this.Щ && var2 - var7.received < 30000000000L) {
               if (var7.packet instanceof PartyPresenceMessage var8) {
                  this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.А(var8, var7.received);
               } else if (var7.packet instanceof PartyChatMessage var9 && this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.А(var9, var7.received)) {
                  ChatMessages.show(ChatRoleFormatter.formatPartyChat(var9));
               }
            }
         }

         this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.А(var4, CosmeticSettings.getLocalSelection(), var2);
         this.И(var1, var4);

         for (PartyChatMessage var15 : this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.А(var2)) {
            ChatMessages.show(ChatRoleFormatter.formatPartyChat(var15));
         }

         if (this.operations.hasTimedOut(var2)) {
            this.operations.cancelOperation(this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5, this.operations.getPendingOperation());
            ChatMessages.show(ЩфЮ);
            this.Щ.close();
            return;
         }
      }

      if (this.field_417__lPc430LIkyo22MjR_Hw7Fs9s96iLy26Io_14xak3j != null) {
         PartyController.PendingOperation var11 = this.field_417__lPc430LIkyo22MjR_Hw7Fs9s96iLy26Io_14xak3j;
         if (var2 - var11.started >= 30000000000L) {
            this.field_417__lPc430LIkyo22MjR_Hw7Fs9s96iLy26Io_14xak3j = null;
            ChatMessages.show(ЩфЛ);
         } else if (this.ИЗ()) {
            this.field_417__lPc430LIkyo22MjR_Hw7Fs9s96iLy26Io_14xak3j = null;
            this.И(var11.action, var11.name, var11.password, false);
         }
      } else if (this.ИЗ() && this.operations.getPendingOperation() == null && this.operations.getRestoreCredentials() != null) {
         PartyOperationTracker.Credentials var12 = this.operations.getRestoreCredentials();
         this.И(PartyOperationTracker.Action.JOIN, var12.name(), var12.password(), true);
      }

      if (PartyTrace.shouldLog(ЩфO, 5000L)) {
         PartyTrace.log(ЩфЧ, this.Ид());
      }
   }

   public boolean И8() {
      return this.И(PartyOperationTracker.Action.DISBAND, "", "");
   }

   public String ИЕ() {
      return this.Щ != null && this.Щ.isActive() && this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5 != null && this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.АС()
         ? this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.Ау()
         : "";
   }

   public Map<String, PartyStateStore.MarkerState> method_42e__Map_i9eozg() {
      return this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5 == null ? Map.of() : this.field_417__fduwBxlM7uzzs6ZM_1n8ulz5.method_44d__Map_i9eozg();
   }

   private static record PendingOperation(PartyOperationTracker.Action action, String name, String password, long started) {
   }

   private static record ReceivedPacket(Channel channel, Object packet, long received) {
   }
}
