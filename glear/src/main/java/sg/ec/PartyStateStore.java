package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import java.util.function.Consumer;

public final class PartyStateStore {
   private static final long Ец = 200000000L;
   private static final long ЗЕ = 0L;
   public static final long ЗЗ = 0L;
   private static final long ЗН = 0L;
   private static final long ЗЩ = 0L;
   public static final int ЩЬ = 0;
   private final String Щф;
   private final Consumer<PartyPresenceMessage> Д;
   private final Map<String, PartyStateStore.MemberState> О = new HashMap<>();
   private final Map<UUID, Long> В = new HashMap<>();
   private final Map<UUID, PartyStateStore.PositionState> Ь = new HashMap<>();
   private final Map<UUID, PartyStateStore.PositionState> У = Collections.unmodifiableMap(this.Ь);
   private final Map<String, PartyStateStore.MarkerState> б = new HashMap<>();
   private final Map<String, PartyStateStore.MarkerState> С = Collections.unmodifiableMap(this.б);
   private PartyMarker partyMarker;
   private boolean ЗС;
   private final LinkedHashSet<UUID> field_417__LinkedHashSet_1xioz3v = new LinkedHashSet<>();
   private final LinkedHashMap<UUID, PartyStateStore.ReceivedChat> field_429__LinkedHashMap_1xiouk5 = new LinkedHashMap<>();
   private long За;
   private long Зс;
   private Set<String> Й = Set.of();
   private String Щл = "";
   private final Queue<String> а = new ArrayDeque<>();
   private UUID 必;
   private long Зх;
   private long З必;
   private PartyPosition field_417__zyajBcyfhkelrZDg_tfqdnl;
   private PartyPosition field_41d__zyajBcyfhkelrZDg_tfqdnl;
   private CosmeticSelection field_417__v7QUnjiyX8vQtrCr_hm9ze7;
   private CosmeticSelection field_41d__v7QUnjiyX8vQtrCr_hm9ze7;
   private static final CosmeticSelection field_429__v7QUnjiyX8vQtrCr_hm9ze7 = new CosmeticSelection(1, Map.of());
   private final Map<UUID, CosmeticSelection> д = new HashMap<>();
   private final Map<String, CosmeticSelection> И = new HashMap<>();
   private boolean Зд = true;
   private boolean ЗИ;
   private long ЗП;
   private long Зф;
   private static final String Ноа = new String("JOIN_REQUEST");
   private static final String Нос = new String("party.");
   private static final String Нох = new String("NOTICE_APPLY");
   private static final String Но必 = new String("party.created");
   private static final String НоП = new String("party.joined");
   private static final String Ноф = new String("party.leaved");
   private static final String Нол = new String("party.disband");
   private static final String НоД = new String("party.disbanded");
   private static final String НоШ = new String("party.deleted");
   private static final String НоР = new String("party.null");
   private static final String Ноз = new String("party.kicked");
   private static final String Нор = new String("party.exist");
   private static final String НоГ = new String("party.not.found");
   private static final String Нот = new String("party.password.incorrect");
   private static final String НоА = new String("party.already");
   private static final String Ног = new String("JOIN_IGNORED");
   private static final String НоЖ = new String("PARTY_CONFIRMED");
   private static final String НоЭ = new String(":");
   private static final String НоЙ = new String("DIRECTORY_APPLY");
   private static final String НоФ = new String("PARTY_REMOVED");
   private static final String НоЮ = new String("MEMBERS_CLEAR");
   private static final long Ноъ = 3000000000L;
   private static final long НоЛ = 300000000L;
   private static final long НоO = 1000000L;
   private static final String НоТ = new String("MARKER_PLACE");
   private static final long НоЧ = 30000000000L;
   private static final long Нов = 30000000000L;
   private static final long Нож = 30000000000L;
   private static final long Нощ = 30000000000L;
   private static final long Но7 = 30000000000L;
   private static final String Ноl = new String("LOCAL_CONTEXT");
   private static final long Ноо = 200000000L;
   private static final long НоЪ = 1000000000L;
   private static final String Ной = new String("no-confirmed-local-party");
   private static final String НоЯ = new String("null-presence");
   private static final String НоЦ = new String("invalid-presence");
   private static final String Но4 = new String("party-mismatch");
   private static final String Ноя = new String("self-irc-name");
   private static final String Но5 = new String("retired-peer-session");
   private static final long Ноэ = 2000L;
   private static final String Но2 = new String("PRESENCE_DROP");
   private static final String Но6 = new String("null");
   private static final String Но8 = new String("session-receive");
   private static final String Ною = new String("PRESENCE_APPLY");
   private static final String Ном = new String("PRESENCE_DROP");
   private static final String Ноь = new String("MEMBER_REMOVE");
   private static final String Нои = new String("MEMBER_INSERT");
   private static final String Ное = new String("COORDINATE_DROP");
   private static final String НоМ = new String("COORDINATE_DROP");
   private static final String Ноч = new String("COORDINATE_INSERT");
   private static final String Ноп = new String("COORDINATE_UPDATE");
   private static final long НоЫ = 1000000L;
   private static final String Но诶 = new String("MARKER_RECEIVE");
   private static final long НоБ = 180000L;
   private static final long Но西 = 1000000L;
   private static final String НоК = new String("session-send");
   private static final String Но弟 = new String("PRESENCE_SEND");
   private static final long НоО = 30000000000L;
   private static final String НоВ = new String("MEMBER_REMOVE");
   private static final long НоЬ = 1000000L;
   private static final long НоУ = 30000000000L;

   public String method_44f__String_10kvj7p(UUID var1, String var2) {
      if (!this.АС()) {
         return null;
      } else {
         for (PartyStateStore.MemberState var4 : this.О.values()) {
            if (var1 != null && var1.equals(var4.з)) {
               return var4.фА;
            }
         }

         if (var2 != null) {
            for (PartyStateStore.MemberState var6 : this.О.values()) {
               if (var2.equalsIgnoreCase(var6.фт)) {
                  return var6.фА;
               }
            }
         }

         return null;
      }
   }

   public void ь(long var1) {
      if (this.partyMarker != null) {
         this.partyMarker = null;
         this.За = 0L;
         this.б.remove(М(this.Щф));
         if (this.АС()) {
            this.А(PartyPresenceMessage.Kind.UPDATE, var1);
         }
      }
   }

   public void method_410__void(String var1, long var2) {
      if (var1.startsWith(Нос)) {
         PartyTrace.log(Нох, "key=" + var1 + " " + this.АШ());
      }

      switch (var1) {
         case "party.created":
         case "party.joined":
            String var6 = this.а.poll();
            if (var6 == null) {
               PartyTrace.log(Ног, "reason=no-pending-request key=" + var1);
               return;
            }

            this.OЯ();
            this.Щл = var6;
            this.必 = UUID.randomUUID();
            this.ЗИ = this.Й.contains(М(this.Щл));
            PartyTrace.log(НоЖ, this.АШ() + " awaitingPeerPresence=true");
            this.А(PartyPresenceMessage.Kind.HELLO, var2);
            break;
         case "party.leaved":
         case "party.disband":
         case "party.disbanded":
         case "party.deleted":
         case "party.null":
         case "party.kicked":
            this.OЯ();
            break;
         case "party.exist":
         case "party.not.found":
         case "party.password.incorrect":
         case "party.already":
            this.а.poll();
      }
   }

   public PartyStateStore(String var1, Consumer<PartyPresenceMessage> var2) {
      this.Щф = var1;
      this.Д = var2;
   }

   public UUID method_44f__UUID_1wvzyt7() {
      return this.必;
   }

   public List<PartyStateStore.LocalContext> 诶(long var1) {
      if (!this.АС()) {
         return List.of();
      } else {
         PartyPosition var3 = this.field_417__zyajBcyfhkelrZDg_tfqdnl;
         ArrayList var4 = new ArrayList();
         var4.add(
            new PartyStateStore.LocalContext(
               this.Щф == null ? "" : this.Щф,
               var3 == null ? null : var3.name(),
               var3 == null ? "" : var3.server(),
               var3 == null ? "" : var3.dimension(),
               var3 != null && var3.active()
            )
         );

         for (PartyStateStore.MemberState var6 : this.О.values()) {
            if (var1 >= var6.аА && var1 - var6.аА < 30000000000L) {
               PartyPosition var7 = null;
               if (var6.з != null) {
                  PartyStateStore.PositionState var8 = this.Ь.get(var6.з);
                  if (var8 != null && var1 >= var8.Щ_ && var1 - var8.Щ_ < 30000000000L && var8.partyPosition.valid()) {
                     var7 = var8.partyPosition;
                  }
               }

               String var9 = var6.фА != null ? var6.фА : (var6.фт == null ? "" : var6.фт);
               var4.add(
                  new PartyStateStore.LocalContext(
                     var9, var6.фт, var7 == null ? "" : var7.server(), var7 == null ? "" : var7.dimension(), var7 != null && var7.active()
                  )
               );
            }
         }

         var4.sort(Comparator.comparing(PartyStateStore.LocalContext::irc, String.CASE_INSENSITIVE_ORDER));
         return List.copyOf(var4);
      }
   }

   public Map<String, PartyStateStore.MarkerState> method_44d__Map_i9eozg() {
      return this.С;
   }

   public PartyMarker getLocalMarker() {
      return this.partyMarker;
   }

   private void А(PartyPresenceMessage.Kind var1, long var2) {
      this.ЗС = false;
      this.З必 = var2;
      this.field_41d__zyajBcyfhkelrZDg_tfqdnl = this.field_417__zyajBcyfhkelrZDg_tfqdnl;
      this.field_41d__v7QUnjiyX8vQtrCr_hm9ze7 = this.field_417__v7QUnjiyX8vQtrCr_hm9ze7;
      PartyMarker var4 = this.partyMarker != null && var1 != PartyPresenceMessage.Kind.LEAVE && var2 < this.За
         ? this.partyMarker.remaining((int)Math.min(180000L, Math.max(1L, (this.За - var2) / 1000000L)))
         : null;
      PartyPresenceMessage var5 = new PartyPresenceMessage(
         2,
         this.Щл,
         this.Щф,
         this.必,
         ++this.Зх,
         var1,
         this.field_417__zyajBcyfhkelrZDg_tfqdnl,
         var4,
         var1 == PartyPresenceMessage.Kind.LEAVE ? null : this.field_417__v7QUnjiyX8vQtrCr_hm9ze7
      );
      if (PartyTrace.shouldLogMember(НоК, var5)) {
         PartyTrace.log(Но弟, PartyTrace.describePresence(var5));
      }

      this.Д.accept(var5);
   }

   public Map<UUID, PartyStateStore.PositionState> method_425__Map_i9eozg() {
      return this.У;
   }

   public boolean АС() {
      return this.必 != null;
   }

   public void Ol() {
      this.а.clear();
   }

   public boolean method_44f__boolean(UUID var1, String var2) {
      for (PartyStateStore.MemberState var4 : this.О.values()) {
         if (var1.equals(var4.з) || var2.equalsIgnoreCase(var4.фт)) {
            return true;
         }
      }

      return false;
   }

   public void А(PartyPosition var1, long var2) {
      this.А(var1, null, var2);
   }

   public String Ау() {
      return this.Щл;
   }

   public List<PartyChatMessage> А(long var1) {
      ArrayList var3 = new ArrayList();
      Iterator var4 = this.field_429__LinkedHashMap_1xiouk5.values().iterator();

      while (var4.hasNext()) {
         PartyStateStore.ReceivedChat var5 = (PartyStateStore.ReceivedChat)var4.next();
         if (var1 - var5.received >= 3000000000L) {
            var4.remove();
         } else if (this.АС() && this.я(var5.chat)) {
            var4.remove();
            if (this.诶(var5.chat)) {
               var3.add(var5.chat);
            }
         }
      }

      return var3;
   }

   private boolean я(PartyChatMessage var1) {
      if (this.Щф.equalsIgnoreCase(var1.member())) {
         return this.必.equals(var1.session());
      } else {
         PartyStateStore.MemberState var2 = this.О.get(М(var1.member()));
         return var2 != null && var2.Р.equals(var1.session());
      }
   }

   public boolean я(PartyPosition var1) {
      return this.field_417__zyajBcyfhkelrZDg_tfqdnl != null
         && this.field_417__zyajBcyfhkelrZDg_tfqdnl.active()
         && var1 != null
         && var1.active()
         && this.field_417__zyajBcyfhkelrZDg_tfqdnl.dimension().equals(var1.dimension());
   }

   private static String М(String var0) {
      return var0.trim().toLowerCase(Locale.ROOT);
   }

   public void А(PartyPosition var1, CosmeticSelection var2, long var3) {
      this.Зд = true;
      boolean var5 = this.field_417__zyajBcyfhkelrZDg_tfqdnl == null
         ? var1 != null
         : var1 == null
            || !this.field_417__zyajBcyfhkelrZDg_tfqdnl.uuid().equals(var1.uuid())
            || !this.field_417__zyajBcyfhkelrZDg_tfqdnl.server().equals(var1.server())
            || !this.field_417__zyajBcyfhkelrZDg_tfqdnl.dimension().equals(var1.dimension());
      this.field_417__zyajBcyfhkelrZDg_tfqdnl = var1;
      this.field_417__v7QUnjiyX8vQtrCr_hm9ze7 = var2;
      if (var5) {
         PartyTrace.log(Ноl, PartyTrace.describePosition(this.field_417__zyajBcyfhkelrZDg_tfqdnl));
      }

      if (this.АС()) {
         this.В.values().removeIf(var2x -> var3 - var2x >= 30000000000L);
         this.О.entrySet().removeIf(var3xx -> {
            PartyStateStore.MemberState var4 = var3xx.getValue();
            if (var3 - var4.аА < 30000000000L) {
               return false;
            } else {
               PartyTrace.log(НоВ, "reason=heartbeat-timeout irc=" + var3xx.getKey() + " uuid=" + var4.з + " ageMs=" + (var3 - var4.аА) / 1000000L);
               if (var4.з != null) {
                  this.Ь.remove(var4.з);
               }

               return true;
            }
         });
         this.б.values().removeIf(var2x -> var3 >= var2x.хO);
         boolean var6 = this.partyMarker != null && var3 >= this.За;
         if (var6) {
            this.partyMarker = null;
         }

         if (var5) {
            this.б.remove(М(this.Щф));
            this.partyMarker = null;
            this.За = 0L;
            this.А(PartyPresenceMessage.Kind.HELLO, var3);
         } else if (var6
            || var3 - this.З必 >= 200000000L
               && (
                  this.ЗС
                     || var3 - this.З必 >= 1000000000L
                     || !А(this.field_417__zyajBcyfhkelrZDg_tfqdnl, this.field_41d__zyajBcyfhkelrZDg_tfqdnl)
                     || !Objects.equals(this.field_417__v7QUnjiyX8vQtrCr_hm9ze7, this.field_41d__v7QUnjiyX8vQtrCr_hm9ze7)
               )) {
            this.А(PartyPresenceMessage.Kind.UPDATE, var3);
         }
      }
   }

   public List<String> method_44f__List_1wvunsu(long var1) {
      if (!this.АС()) {
         return List.of();
      } else {
         TreeSet var3 = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);

         for (PartyStateStore.MemberState var5 : this.О.values()) {
            if (var5.з != null && var5.фт != null && !var5.фт.isBlank() && var1 >= var5.аА && var1 - var5.аА < 30000000000L) {
               var3.add(var5.фт);
            }
         }

         return List.copyOf(var3);
      }
   }

   public CosmeticSelection getPlayerSelection(UUID uuid, String name) {
      if (!this.АС()) {
         return null;
      } else {
         if (this.Зд) {
            this.д.clear();
            this.И.clear();
            long var3 = System.nanoTime();

            for (PartyStateStore.MemberState var6 : this.О.values()) {
               if (var6.з != null && var3 - var6.аА < 30000000000L) {
                  PartyStateStore.PositionState var7 = this.Ь.get(var6.з);
                  boolean var8 = var7 != null
                     && this.field_417__zyajBcyfhkelrZDg_tfqdnl != null
                     && this.field_417__zyajBcyfhkelrZDg_tfqdnl.active()
                     && var7.partyPosition.active()
                     && this.field_417__zyajBcyfhkelrZDg_tfqdnl.server().equals(var7.partyPosition.server())
                     && this.field_417__zyajBcyfhkelrZDg_tfqdnl.dimension().equals(var7.partyPosition.dimension());
                  CosmeticSelection var9 = var8 && var6.cosmeticSelection != null ? var6.cosmeticSelection : field_429__v7QUnjiyX8vQtrCr_hm9ze7;
                  this.д.put(var6.з, var9);
                  if (var6.фт != null) {
                     this.И.put(М(var6.фт), var9);
                  }
               }
            }

            this.Зд = false;
         }

         return uuid != null ? this.д.get(uuid) : (name == null ? null : this.И.get(М(name)));
      }
   }

   public boolean А(PartyChatMessage var1, long var2) {
      if (!this.АС() || var1 == null || !var1.valid() || !this.Щл.equalsIgnoreCase(var1.party()) || this.field_417__LinkedHashSet_1xioz3v.contains(var1.id())) {
         return false;
      } else if (!this.я(var1)) {
         if (this.field_429__LinkedHashMap_1xiouk5.size() < 128) {
            this.field_429__LinkedHashMap_1xiouk5.putIfAbsent(var1.id(), new PartyStateStore.ReceivedChat(var1, var2));
         }

         return false;
      } else {
         this.field_429__LinkedHashMap_1xiouk5.remove(var1.id());
         return this.诶(var1);
      }
   }

   public boolean А(String var1, UUID var2, UUID var3) {
      if (this.АС() && var1 != null && var2 != null && var3 != null) {
         PartyStateStore.MemberState var4 = this.О.get(М(var1));
         return var4 != null && var3.equals(var4.Р) && var2.equals(var4.з);
      } else {
         return false;
      }
   }

   private boolean 诶(PartyChatMessage var1) {
      if (!this.field_417__LinkedHashSet_1xioz3v.add(var1.id())) {
         return false;
      } else {
         if (this.field_417__LinkedHashSet_1xioz3v.size() > 128) {
            this.field_417__LinkedHashSet_1xioz3v.removeFirst();
         }

         return true;
      }
   }

   public PartyChatMessage createChatMessage(String text) {
      if (!this.АС()) {
         return null;
      } else {
         PartyChatMessage var2 = new PartyChatMessage(UUID.randomUUID(), this.Щл, this.Щф, this.必, ChatRoleFormatter.getLocalRole(), text);
         return var2.valid() ? var2 : null;
      }
   }

   public boolean А(String var1, double var2, double var4, double var6, int var8, UUID var9, String var10, String var11, long var12) {
      if (this.АС()
         && this.field_417__zyajBcyfhkelrZDg_tfqdnl != null
         && this.field_417__zyajBcyfhkelrZDg_tfqdnl.active()
         && this.method_44f__long(var12) <= 0L) {
         PartyMarker var14 = new PartyMarker(
            UUID.randomUUID(),
            var1,
            this.field_417__zyajBcyfhkelrZDg_tfqdnl.server(),
            this.field_417__zyajBcyfhkelrZDg_tfqdnl.dimension(),
            var2,
            var4,
            var6,
            var8,
            var9,
            var10,
            var11
         );
         String var15 = М(this.Щф);
         if (!var14.valid() || !this.б.containsKey(var15) && this.б.size() >= 32) {
            return false;
         } else {
            this.partyMarker = var14;
            this.За = var12 + (long)var8 * 1000000L;
            this.Зс = var12;
            this.б.put(var15, new PartyStateStore.MarkerState(this.Щф, this.field_417__zyajBcyfhkelrZDg_tfqdnl.name(), var14, var12));
            PartyTrace.log(НоТ, "irc=" + this.Щф + " id=" + var14.id() + " name=" + var14.name());
            this.А(PartyPresenceMessage.Kind.UPDATE, var12);
            return true;
         }
      } else {
         return false;
      }
   }

   public long method_44f__long(long var1) {
      return this.Зс == 0L ? 0L : Math.max(0L, 300000000L - (var1 - this.Зс));
   }

   public void method_36_36(String var1) {
      HashSet var2 = new HashSet();
      if (var1 != null) {
         for (String var6 : var1.split(НоЭ)) {
            if (!var6.isBlank()) {
               var2.add(М(var6));
            }
         }
      }

      this.Й = var2;
      PartyTrace.log(НоЙ, "entries=" + var2 + " " + this.АШ());
      if (this.АС()) {
         if (var2.contains(М(this.Щл))) {
            this.ЗИ = true;
         } else if (this.ЗИ) {
            PartyTrace.log(НоФ, "reason=confirmed-party-missing-from-directory party=" + this.Щл);
            this.OЯ();
         }
      }
   }

   public boolean я(PartyMarker var1) {
      return this.field_417__zyajBcyfhkelrZDg_tfqdnl != null
         && this.field_417__zyajBcyfhkelrZDg_tfqdnl.active()
         && var1 != null
         && this.field_417__zyajBcyfhkelrZDg_tfqdnl.dimension().equals(var1.dimension());
   }

   public boolean А(PartyChatMessage var1) {
      return this.А(var1, System.nanoTime());
   }

   public boolean А(String var1, double var2, double var4, double var6, int var8, long var9) {
      return this.А(var1, var2, var4, var6, var8, null, null, null, var9);
   }

   private void OЯ() {
      this.д.clear();
      this.И.clear();
      this.Зд = true;
      PartyTrace.log(НоЮ, this.АШ());
      this.Щл = "";
      this.必 = null;
      this.Зх = 0L;
      this.З必 = 0L;
      this.field_41d__zyajBcyfhkelrZDg_tfqdnl = null;
      this.field_417__v7QUnjiyX8vQtrCr_hm9ze7 = null;
      this.field_41d__v7QUnjiyX8vQtrCr_hm9ze7 = null;
      this.ЗИ = false;
      this.О.clear();
      this.В.clear();
      this.Ь.clear();
      this.б.clear();
      this.field_417__LinkedHashSet_1xioz3v.clear();
      this.field_429__LinkedHashMap_1xiouk5.clear();
      this.partyMarker = null;
      this.За = 0L;
      this.Зс = 0L;
   }

   public PartyPosition findPlayerPosition(String name, long nowNanos) {
      if (!this.method_42e__boolean(name)) {
         return null;
      } else {
         for (PartyStateStore.PositionState var5 : this.Ь.values()) {
            PartyPosition var6 = var5.partyPosition;
            if (name.equalsIgnoreCase(var6.name())
               && var6.active()
               && var6.valid()
               && nowNanos >= var5.Щ_
               && nowNanos - var5.Щ_ < 30000000000L
               && this.я(var6)
               && this.method_44f__boolean(var6.uuid(), var6.name())) {
               return var6;
            }
         }

         return null;
      }
   }

   public void И(long var1) {
      if (this.АС()) {
         this.А(PartyPresenceMessage.Kind.LEAVE, var1);
      }

      this.а.clear();
      this.OЯ();
   }

   public boolean method_42e__boolean(String var1) {
      if (this.АС() && var1 != null) {
         for (PartyStateStore.MemberState var3 : this.О.values()) {
            if (var1.equalsIgnoreCase(var3.фт)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public void Oх() {
      this.а.clear();
      this.Й = Set.of();
      this.field_417__zyajBcyfhkelrZDg_tfqdnl = null;
      this.OЯ();
   }

   public boolean а(String var1) {
      if (this.а.isEmpty() && PartyOperationTracker.isValidPartyToken(var1)) {
         this.а.add(var1);
         PartyTrace.log(Ноа, "requestedParty=" + var1 + " " + this.АШ());
         return true;
      } else {
         return false;
      }
   }

   private static boolean А(PartyPosition var0, PartyPosition var1) {
      return var0 == var1
         || var0 != null && var1 != null && var0.uuid().equals(var1.uuid()) && var0.x() == var1.x() && var0.y() == var1.y() && var0.z() == var1.z();
   }

   public String АШ() {
      return "active="
         + this.АС()
         + " party="
         + this.Щл
         + " selfIrc="
         + this.Щф
         + " pending="
         + this.а
         + " members="
         + this.О.size()
         + " memberAccounts="
         + this.О.keySet()
         + " coordinates="
         + this.Ь.size()
         + " received="
         + this.ЗП
         + " accepted="
         + this.Зф
         + " txSequence="
         + this.Зх;
   }

   public void А(PartyPresenceMessage var1, long var2) {
      this.ЗП++;
      String var4 = !this.АС()
         ? Ной
         : (
            var1 == null
               ? НоЯ
               : (
                  !var1.valid()
                     ? НоЦ
                     : (
                        !this.Щл.equalsIgnoreCase(var1.party())
                           ? Но4
                           : (this.Щф.equalsIgnoreCase(var1.member()) ? Ноя : (this.В.containsKey(var1.session()) ? Но5 : null))
                     )
               )
         );
      if (var4 != null) {
         if (PartyTrace.shouldLog("session-drop:" + var4, 2000L)) {
            PartyTrace.log(Но2, "reason=" + var4 + " " + this.АШ() + " remote=" + (var1 == null ? Но6 : PartyTrace.describePresence(var1)));
         }
      } else {
         boolean var5 = PartyTrace.shouldLogMember(Но8, var1);
         if (var5) {
            PartyTrace.log(Ною, PartyTrace.describePresence(var1));
         }

         String var6 = М(var1.member());
         PartyStateStore.MemberState var7 = this.О.get(var6);
         if (var7 == null || !var7.Р.equals(var1.session()) || var1.sequence() > var7.ат) {
            this.Зф++;
            this.Зд = true;
            if (var1.kind() == PartyPresenceMessage.Kind.LEAVE) {
               this.В.put(var1.session(), var2);
               if (var7 == null || var7.Р.equals(var1.session())) {
                  this.б.remove(var6);
               }

               if (var7 != null && var7.Р.equals(var1.session())) {
                  if (var7.з != null) {
                     this.Ь.remove(var7.з);
                  }

                  this.О.remove(var6);
                  this.б.remove(var6);
                  PartyTrace.log(Ноь, "reason=leave irc=" + var6 + " uuid=" + var7.з);
               }
            } else {
               boolean var8 = var7 == null || !var7.Р.equals(var1.session());
               if (var8) {
                  if (var7 != null) {
                     this.В.put(var7.Р, var2);
                     if (var7.з != null) {
                        this.Ь.remove(var7.з);
                     }

                     this.б.remove(var6);
                  }

                  var7 = new PartyStateStore.MemberState(var1.session());
                  this.О.put(var6, var7);
                  PartyTrace.log(Нои, "irc=" + var6 + " session=" + var7.Р + " members=" + this.О.size());
               }

               var7.ат = var1.sequence();
               var7.аА = var2;
               var7.фА = var1.member();
               var7.cosmeticSelection = var1.cosmetics() != null && !var1.cosmetics().models().isEmpty()
                  ? new CosmeticSelection(1, Map.copyOf(var1.cosmetics().models()))
                  : field_429__v7QUnjiyX8vQtrCr_hm9ze7;
               PartyPosition var9 = var1.position();
               if (var9 != null && var9.active()) {
                  if (var7.з != null && !var7.з.equals(var9.uuid())) {
                     this.Ь.remove(var7.з);
                  }

                  var7.з = var9.uuid();
                  var7.фт = var9.name();
                  if (this.field_417__zyajBcyfhkelrZDg_tfqdnl != null && this.field_417__zyajBcyfhkelrZDg_tfqdnl.uuid().equals(var9.uuid())) {
                     this.Ь.remove(var9.uuid());
                     if (var5) {
                        PartyTrace.log(
                           НоМ,
                           "reason=self-minecraft-uuid irc="
                              + var6
                              + " local="
                              + PartyTrace.describePosition(this.field_417__zyajBcyfhkelrZDg_tfqdnl)
                              + " remote="
                              + PartyTrace.describePosition(var9)
                        );
                     }
                  } else {
                     PartyStateStore.PositionState var10 = this.Ь.get(var9.uuid());
                     if (var10 == null) {
                        this.Ь.put(var9.uuid(), new PartyStateStore.PositionState(var9, var2));
                     } else {
                        var10.Ы(var9, var2);
                     }

                     if (var10 == null || var5) {
                        PartyTrace.log(
                           var10 == null ? Ноч : Ноп,
                           "irc=" + var6 + " seq=" + var1.sequence() + " coordinates=" + this.Ь.size() + " " + PartyTrace.describePosition(var9)
                        );
                     }
                  }
               } else {
                  if (var7.з != null) {
                     this.Ь.remove(var7.з);
                  }

                  var7.з = null;
                  var7.фт = null;
                  if (var5) {
                     PartyTrace.log(Ное, "reason=missing-or-inactive-position irc=" + var6);
                  }
               }

               PartyMarker var12 = var1.marker();
               if (var12 == null) {
                  this.б.remove(var6);
               } else {
                  PartyStateStore.MarkerState var11 = this.б.get(var6);
                  if (var11 != null && var11.partyMarker.id().equals(var12.id())) {
                     var11.хO = Math.min(var11.хO, var2 + (long)var12.remainingMillis() * 1000000L);
                     if (var11.partyMarker.entityUuid() != null
                        && var11.partyMarker.entityUuid().equals(var12.entityUuid())
                        && var11.partyMarker.entityType().equals(var12.entityType())
                        && var11.partyMarker.dimension().equals(var12.dimension())) {
                        var11.partyMarker = var12;
                     }
                  } else if (var11 != null || this.б.size() < 32) {
                     this.б.put(var6, new PartyStateStore.MarkerState(var1.member(), var9.name(), var12, var2));
                     PartyTrace.log(Но诶, "irc=" + var6 + " id=" + var12.id() + " name=" + var12.name());
                  }
               }

               if (var1.kind() == PartyPresenceMessage.Kind.HELLO || var8) {
                  this.А(PartyPresenceMessage.Kind.UPDATE, var2);
               }
            }
         } else if (var5) {
            PartyTrace.log(Ном, "reason=old-sequence last=" + var7.ат + " " + PartyTrace.describePresence(var1));
         }
      }
   }

   public void А(UUID var1, double var2, double var4, double var6) {
      if (this.partyMarker != null
         && var1 != null
         && var1.equals(this.partyMarker.entityUuid())
         && (this.partyMarker.x() != var2 || this.partyMarker.y() != var4 || this.partyMarker.z() != var6)) {
         PartyMarker var8 = this.partyMarker.position(var2, var4, var6);
         if (var8.valid()) {
            this.partyMarker = var8;
            this.ЗС = true;
            PartyStateStore.MarkerState var9 = this.б.get(М(this.Щф));
            if (var9 != null && var9.partyMarker.id().equals(var8.id())) {
               var9.partyMarker = var8;
            }
         }
      }
   }

   public static record LocalContext(String irc, String game, String server, String dimension, boolean active) {
   }

   public static final class MarkerState {
      private final String л6;
      private final String л8;
      private PartyMarker partyMarker;
      private final long хЛ;
      private long хO;
      private static final long еХ = 1000000L;

      public String Лт() {
         return this.л6;
      }

      private MarkerState(String var1, String var2, PartyMarker partyMarker, long var4) {
         this.л6 = var1;
         this.л8 = var2;
         this.partyMarker = partyMarker;
         this.хЛ = var4;
         this.хO = var4 + (long)partyMarker.remainingMillis() * 1000000L;
      }

      public PartyMarker getMarker() {
         return this.partyMarker;
      }

      public String Лк() {
         return this.л8;
      }

      public long method_41d__long() {
         return this.хO;
      }

      public long method_442__long() {
         return this.хЛ;
      }
   }

   private static final class MemberState {
      private final UUID Р;
      private long ат;
      private long аА;
      private UUID з;
      private String фт;
      private String фА;
      private CosmeticSelection cosmeticSelection;

      private MemberState(UUID var1) {
         this.Р = var1;
      }
   }

   public static final class PositionState {
      private PartyPosition partyPosition;
      private double Щй;
      private double ЩЯ;
      private long Щ_;
      private static final double ан7 = 4096.0;
      private static final double анl = 2.0E8;

      private double Ш(long var1) {
         return Math.clamp((double)(var1 - this.Щ_) / 2.0E8, 0.0, 1.0);
      }

      public double 诶(long var1) {
         return this.ЩЯ + (this.partyPosition.z() - this.ЩЯ) * this.Ш(var1);
      }

      private void Ы(PartyPosition partyPosition, long var2) {
         this.Щй = this.Ы(var2);
         this.ЩЯ = this.诶(var2);
         double var4 = partyPosition.x() - this.partyPosition.x();
         double var6 = partyPosition.z() - this.partyPosition.z();
         if (!this.partyPosition.server().equals(partyPosition.server())
            || !this.partyPosition.dimension().equals(partyPosition.dimension())
            || var4 * var4 + var6 * var6 > 4096.0) {
            this.Щй = partyPosition.x();
            this.ЩЯ = partyPosition.z();
         }

         this.partyPosition = partyPosition;
         this.Щ_ = var2;
      }

      private PositionState(PartyPosition partyPosition, long var2) {
         this.partyPosition = partyPosition;
         this.Щй = partyPosition.x();
         this.ЩЯ = partyPosition.z();
         this.Щ_ = var2;
      }

      public double Ы(long var1) {
         return this.Щй + (this.partyPosition.x() - this.Щй) * this.Ш(var1);
      }

      public PartyPosition getPosition() {
         return this.partyPosition;
      }
   }

   private static record ReceivedChat(PartyChatMessage chat, long received) {
   }
}
