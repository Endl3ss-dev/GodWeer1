package offline.safety;

public final class LocalIdentity {
   private static final LocalIdentity.Profile PLAYER = new LocalIdentity.Profile(
      System.getProperty("dimasik.offline.name", "tmereadysrs"), 0, new LocalIdentity.Role("DEFAULT"), null
   );

   private LocalIdentity() {
   }

   public static LocalIdentity.Profile model() {
      return PLAYER;
   }

   public static record Profile(String name, int userIdentifier, LocalIdentity.Role role, LocalIdentity.Subscription subscriptionObject) {
      public LocalIdentity.Subscription getSubscriptionObject() {
         return this.subscriptionObject;
      }

      public String getName() {
         return this.name;
      }

      public int getUserIdentifier() {
         return this.userIdentifier;
      }

      public LocalIdentity.Role getRole() {
         return this.role;
      }
   }

   public static record Role(String name) {
      @Override
      public String toString() {
         return this.name;
      }
   }

   public static record Subscription(String stringTill) {
      public String getStringTill() {
         return this.stringTill;
      }
   }
}
