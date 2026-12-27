package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class PartyOperationTracker {
   private PartyOperationTracker.PendingOperation pendingOperation;
   private PartyOperationTracker.Credentials savedCredentials;
   private boolean restorePending;
   private static final String PARTY_TOKEN_REGEX = new String("[A-Za-z0-9_.+\\-]{1,128}");
   private static final String CREATED_REPLY = new String("party.created");
   private static final String JOINED_REPLY = new String("party.joined");
   private static final String ALREADY_JOINED_REPLY = new String("party.already");
   private static final String RESTORED_JOINED_REPLY = new String("party.joined");
   private static final String LEFT_REPLY = new String("party.leaved");
   private static final String DISBAND_REPLY = new String("party.disband");
   private static final String DISBANDED_REPLY = new String("party.disbanded");
   private static final String DELETED_REPLY = new String("party.deleted");
   private static final String NO_PARTY_REPLY = new String("party.null");
   private static final String KICKED_REPLY = new String("party.kicked");
   private static final String LEAVE_NOT_OWNER_REPLY = new String("party.not.owner");
   private static final String UNKNOWN_DATA_REPLY = new String("unknown.data");
   private static final String NOT_OWNER_REPLY = new String("party.not.owner");
   private static final String NOT_FOUND_REPLY = new String("party.not.found");
   private static final String PARTY_EXISTS_REPLY = new String("party.exist");
   private static final String INCORRECT_PASSWORD_REPLY = new String("party.password.incorrect");
   private static final String FAILURE_ALREADY_JOINED_REPLY = new String("party.already");
   private static final long OPERATION_TIMEOUT_NANOS = 5000000000L;

   public PartyOperationTracker.PendingOperation beginOperation(
      PartyStateStore client, PartyOperationTracker.Action action, String name, String password, boolean restoring, long nowNanos
   ) {
      if (this.pendingOperation != null) {
         return null;
      } else {
         boolean joining = action == PartyOperationTracker.Action.JOIN || action == PartyOperationTracker.Action.CREATE;
         if (!joining || isValidPartyToken(name) && isValidPassword(password) && client.а(name)) {
            this.pendingOperation = new PartyOperationTracker.PendingOperation(
               action, joining ? new PartyOperationTracker.Credentials(name, password) : null, nowNanos, restoring
            );
            if (!joining) {
               this.restorePending = false;
            }

            return this.pendingOperation;
         } else {
            return null;
         }
      }
   }

   public void handleReply(PartyStateStore client, String reply, long nowNanos) {
      PartyOperationTracker.PendingOperation pending = this.pendingOperation;
      boolean joined = reply.equals(CREATED_REPLY) || reply.equals(JOINED_REPLY);
      if (pending != null
         && pending.restoring
         && reply.equals(ALREADY_JOINED_REPLY)
         && this.savedCredentials != null
         && this.savedCredentials.name.equalsIgnoreCase(pending.credentials.name)) {
         reply = RESTORED_JOINED_REPLY;
         joined = true;
      }

      client.method_410__void(reply, nowNanos);

      boolean left = switch (reply) {
         case "party.leaved", "party.disband", "party.disbanded", "party.deleted", "party.null", "party.kicked" -> true;
         default -> false;
      };
      if (left) {
         this.pendingOperation = null;
         this.savedCredentials = null;
         this.restorePending = false;
         client.Ol();
      } else if (pending != null && pending.joining() && joined && client.АС()) {
         this.savedCredentials = pending.credentials;
         this.restorePending = false;
         this.pendingOperation = null;
      } else if (pending != null && this.isFailureReply(reply)) {
         PartyOperationTracker.Credentials previousCredentials = this.savedCredentials;
         this.cancelOperation(client, pending);
         if (!pending.joining() && reply.equals(LEAVE_NOT_OWNER_REPLY) && client.АС()) {
            this.savedCredentials = previousCredentials;
         }
      }
   }

   public void clearSavedCredentials() {
      this.savedCredentials = null;
      this.restorePending = false;
   }

   public boolean cancelOperation(PartyStateStore client, PartyOperationTracker.PendingOperation operation) {
      if (operation != null && this.pendingOperation == operation) {
         this.pendingOperation = null;
         client.Ol();
         if (operation.restoring || !operation.joining()) {
            this.savedCredentials = null;
            this.restorePending = false;
         }

         return true;
      } else {
         return false;
      }
   }

   public PartyOperationTracker.PendingOperation getPendingOperation() {
      return this.pendingOperation;
   }

   public PartyOperationTracker.Credentials getRestoreCredentials() {
      return this.restorePending ? this.savedCredentials : null;
   }

   public void handleDisconnect(PartyStateStore client) {
      if (this.pendingOperation != null && !this.pendingOperation.joining()) {
         this.savedCredentials = null;
      }

      this.pendingOperation = null;
      this.restorePending = this.savedCredentials != null;
      client.Oх();
   }

   public boolean hasTimedOut(long nowNanos) {
      return this.pendingOperation != null && nowNanos - this.pendingOperation.started >= 5000000000L;
   }

   private boolean isFailureReply(String reply) {
      return reply.equals(UNKNOWN_DATA_REPLY)
         || reply.equals(NOT_OWNER_REPLY)
         || reply.equals(NOT_FOUND_REPLY)
         || reply.equals(PARTY_EXISTS_REPLY)
         || reply.equals(INCORRECT_PASSWORD_REPLY)
         || reply.equals(FAILURE_ALREADY_JOINED_REPLY);
   }

   public static boolean isValidPartyToken(String text) {
      return text != null && text.matches(PARTY_TOKEN_REGEX);
   }

   public static boolean isValidPassword(String text) {
      return text != null && (text.isEmpty() || isValidPartyToken(text));
   }

   public static enum Action {
      JOIN,
      CREATE,
      LEAVE,
      DISBAND;
   }

   public static record Credentials(String name, String password) {
   }

   public static record PendingOperation(PartyOperationTracker.Action action, PartyOperationTracker.Credentials credentials, long started, boolean restoring) {
      public boolean joining() {
         return this.action == PartyOperationTracker.Action.JOIN || this.action == PartyOperationTracker.Action.CREATE;
      }
   }
}
