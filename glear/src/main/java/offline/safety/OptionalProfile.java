package offline.safety;

public final class OptionalProfile {
   private final Object api;

   private OptionalProfile(Object api) {
      this.api = api;
   }

   public static OptionalProfile get() {
      try {
         Object api = Class.forName("ru.dreamix.protection.api.impl.profile.ProfileAPI").getMethod("get").invoke(null);
         return api == null ? null : new OptionalProfile(api);
      } catch (LinkageError | ReflectiveOperationException var1) {
         return null;
      }
   }

   public LocalIdentity.Profile getModel() throws ReflectiveOperationException {
      Object model = this.api.getClass().getMethod("getModel").invoke(this.api);
      if (model == null) {
         return null;
      } else {
         Class<?> type = model.getClass();
         String name = (String)type.getMethod("getName").invoke(model);
         int uid = ((Number)type.getMethod("getUserIdentifier").invoke(model)).intValue();
         Object role = type.getMethod("getRole").invoke(model);
         Object subscription = type.getMethod("getSubscriptionObject").invoke(model);
         String till = subscription == null ? null : (String)subscription.getClass().getMethod("getStringTill").invoke(subscription);
         return new LocalIdentity.Profile(
            name, uid, role == null ? null : new LocalIdentity.Role(role.toString()), subscription == null ? null : new LocalIdentity.Subscription(till)
         );
      }
   }
}
