package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.Window;
import java.util.List;
import net.fabricmc.loader.impl.FabricLoaderImpl;
import net.fabricmc.loader.impl.ModContainerImpl;
import net.minecraft.SharedConstants;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;
public final class ClientWindowBranding {
   private IrcConnection field_417__C_6xA1ET4pUwJEn90p_1dy01uj;
   private boolean Б;
   private String 西;
   private ModContainerImpl field_417__ModContainerImpl_qnsn5g;
   private int Ы = -1;
   private static final String НЛ7 = new String("dimasik");
   private static final String НЛl = new String("dimasik");

   private static void method_42e__void() {
      Minecraft var0 = Minecraft.getInstance();
      if (var0.gui != null && var0.gui.hud != null) {
         String var1 = DimasikClient.getInstance().getManagers().getCommands().getPrefix().toString();
         if (!var1.isEmpty()) {
            var0.gui.hud.getChat().getRecentChat().removeIf(var1xx -> var1xx != null && var1xx.stripLeading().startsWith(var1));
         }
      }
   }

   void ц() {
      Window var1 = Minecraft.getInstance().getWindow();
      this.西 = GLFW.glfwGetWindowTitle(var1.handle());
      var1.setTitle(method_43a__String_10kvj7p());
      this.field_417__C_6xA1ET4pUwJEn90p_1dy01uj = IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj();
      this.Б = this.field_417__C_6xA1ET4pUwJEn90p_1dy01uj != null && !this.field_417__C_6xA1ET4pUwJEn90p_1dy01uj.еI();
      if (this.field_417__C_6xA1ET4pUwJEn90p_1dy01uj != null) {
         this.field_417__C_6xA1ET4pUwJEn90p_1dy01uj.l6(true);
      }

      ChatMessages.clearTrackedMessages();
      method_42e__void();
      this.method_8863__void();
      ScriptManager var2 = ScriptManager.getInstance();
      if (var2 != null) {
         var2.setServicesSuspended(true);
      }
   }

   void method_41a__void() {
      ChatMessages.clearTrackedMessages();
      if (this.西 != null) {
         Minecraft.getInstance().getWindow().setTitle(this.西);
      }

      this.西 = null;
      if (this.Б && this.field_417__C_6xA1ET4pUwJEn90p_1dy01uj == IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj()) {
         this.field_417__C_6xA1ET4pUwJEn90p_1dy01uj.l6(false);
      }

      ScriptManager var1 = ScriptManager.getInstance();
      if (var1 != null) {
         var1.setServicesSuspended(false);
      }

      this.method_437__void();
      this.field_417__C_6xA1ET4pUwJEn90p_1dy01uj = null;
      this.Б = false;
   }

   private void method_437__void() {
      if (this.field_417__ModContainerImpl_qnsn5g != null) {
         List<ModContainerImpl> var1 = FabricLoaderImpl.INSTANCE.getModsInternal();
         boolean var2 = var1.stream().anyMatch(var0 -> НЛl.equals(var0.getMetadata().getId()));
         if (!var2) {
            var1.add(Math.max(0, Math.min(this.Ы, var1.size())), this.field_417__ModContainerImpl_qnsn5g);
         }

         this.field_417__ModContainerImpl_qnsn5g = null;
         this.Ы = -1;
      }
   }

   synchronized void method_423__void() {
      this.method_437__void();
   }

   synchronized void method_415__void() {
      if (this.field_417__ModContainerImpl_qnsn5g == null) {
         this.method_8863__void();
      }
   }

   private void method_8863__void() {
      List<ModContainerImpl> var1 = FabricLoaderImpl.INSTANCE.getModsInternal();

      for (int var2 = 0; var2 < var1.size(); var2++) {
         ModContainerImpl var3 = var1.get(var2);
         if (НЛ7.equals(var3.getMetadata().getId())) {
            this.field_417__ModContainerImpl_qnsn5g = var3;
            this.Ы = var2;
            var1.remove(var2);
            return;
         }
      }
   }

   public static String activeWindowTitle() {
      String playerName = Minecraft.getInstance().getUser().getName();
      return "glear • 26.2 • " + playerName;
   }

   static String method_43a__String_10kvj7p() {
      return activeWindowTitle();
   }
}
