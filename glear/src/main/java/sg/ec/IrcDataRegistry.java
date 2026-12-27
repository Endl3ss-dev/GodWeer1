package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class IrcDataRegistry {
   private final IrcPacketTemplates packetTemplates = new IrcPacketTemplates();
   private final CustomIrcPacketList customPackets = new CustomIrcPacketList();
   private final IrcMessageDictionary messages = new IrcMessageDictionary();
   private final IrcClientList clients = new IrcClientList();
   private final IrcPartyMemberList partyMembers = new IrcPartyMemberList();
   private final IrcPendingRequests pendingRequests = new IrcPendingRequests();

   public CustomIrcPacketList getCustomPackets() {
      return this.customPackets;
   }

   public IrcPartyMemberList getPartyMembers() {
      return this.partyMembers;
   }

   public IrcClientList getClients() {
      return this.clients;
   }

   public IrcPendingRequests getPendingRequests() {
      return this.pendingRequests;
   }

   public IrcMessageDictionary getMessages() {
      return this.messages;
   }

   public IrcPacketTemplates getPacketTemplates() {
      return this.packetTemplates;
   }
}
