package sg.ec;

import net.minecraft.client.Minecraft;

/** Keeps the native window title in sync with the active client identity. */
public final class BuildInfoFormatter {
   private static String lastTitle;
   private static long nextUpdateNanos;

   private BuildInfoFormatter() {
   }

   public static void ъ(Minecraft minecraft) {
      if (UnhookState.诶Б()) {
         lastTitle = null;
         return;
      }

      long now = System.nanoTime();
      if (now < nextUpdateNanos) {
         return;
      }
      nextUpdateNanos = now + 16_000_000L;

      String title = ClientWindowBranding.activeWindowTitle();
      if (!title.equals(lastTitle)) {
         minecraft.getWindow().setTitle(title);
         lastTitle = title;
      }
   }
}
