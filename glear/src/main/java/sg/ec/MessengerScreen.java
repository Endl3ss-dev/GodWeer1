package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import sg.ec.compat.FilterMode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import sg.ec.compat.CharacterEvent;
import sg.ec.compat.KeyEvent;
import sg.ec.compat.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector4f;

public final class MessengerScreen extends Screen {
   private static final String Нис = new String("Мессенджер");
   private static final String Них = new String("dimasik/messenger/contacts.json");
   private final Screen field_429__Screen_1tyywuw;
   private final MessengerClient field_41d__os5yWULlFNfJ5be1_7e4ht = MessengerClient.method_437__os5yWULlFNfJ5be1_7e4ht();
   private final MessengerPanel field_417__C_7pZNH7m3tn41tTLl_1e7rtpr = new MessengerPanel();
   private final MessengerPanel.PanelState field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff = new MessengerPanel.PanelState();
   private final MessengerScreen.SpriteCache field_417__szr82WpQH4gbNRwD_DGMGVE2oS8ATNXbh_18uraz8 = new MessengerScreen.SpriteCache();
   private final Map<String, EditBox> field_32 = new HashMap<>();
   private final Map<EditBox, Integer> field_36 = new IdentityHashMap<>();
   private List<MessengerPanel.HitRegion> п = List.of();
   private MessengerContactStore contactsStore;
   private EditBox field_417__EditBox_1a8fy18;
   private EditBox field_41d__EditBox_1a8fy18;
   private EditBox field_429__EditBox_1a8fy18;
   private EditBox а;
   private EditBox с;
   private JsonObject П;
   private String ЗЯ = "";
   private String ЗЦ = "";
   private String З4 = "";
   private long ЕЦ;
   private float НБ = 1.0F;
   private float Н西;
   private float НК;
   private static final String Ни必 = new String("Не удалось прочитать контакты");
   private static final String НиП = new String("id");
   private static final String Ниф = new String("self");
   private static final String Нил = new String("chat");
   private static final String НиД = new String("messages");
   private static final String Низ = new String("id");
   private static final String Нир = new String("people");
   private static final long НиШ = 1000L;
   private static final long НиР = 500L;
   private static final String НиГ = new String("id");
   private static final String Нит = new String("chats");
   private static final String НиА = new String("profile");
   private static final String Ниг = new String("id");
   private static final String НиЖ = new String("peer");
   private static final String НиЭ = new String("id");
   private static final String НиЙ = new String("id");
   private static final String Нив = new String("chat");
   private static final String Ниж = new String("id");
   private static final float НиФ = 0.1F;
   private static final float НиЮ = 32.0F;
   private static final float Ниъ = 1000.0F;
   private static final float НиЛ = 32.0F;
   private static final float НиO = 700.0F;
   private static final float НиТ = 1000.0F;
   private static final float НиЧ = 700.0F;
   private static final String Нищ = new String("global");
   private static final String Ни7 = new String("self");
   private static final String Ни8 = new String("id");
   private static final String Нию = new String("global");
   private static final float Ниl = 12.0F;
   private static final float Нио = 32.0F;
   private static final float НиЪ = 12.0F;
   private static final float Ний = 32.0F;
   private static final float НиЯ = 12.0F;
   private static final float НиЦ = 32.0F;
   private static final float Ни4 = 13.0F;
   private static final float Ния = 14.0F;
   private static final float Ни5 = 12.0F;
   private static final float Ниэ = 14.0F;
   private static final float Ни2 = 161.0F;
   private static final float Ни6 = 9.0F;
   private static final String Ним = new String("text");
   private static final String Ниь = new String("Сообщение скопировано");
   private static final String Нии = new String("id");
   private static final String Ние = new String("Имя аккаунта скопировано");
   private static final String НиМ = new String("author");
   private static final String Нич = new String("global");
   private static final String Нип = new String("delete");
   private static final String НиЫ = new String("hide");
   private static final String Ни诶 = new String("emoji");
   private static final String НиБ = new String("react");
   private static final String Ни西 = new String("status");
   private static final String НиК = new String("status");
   private static final String Ни弟 = new String("profile");
   private static final String НиО = new String("Звонки пока недоступны");
   private static final String НиВ = new String("id");
   private static final String НиЬ = new String("id");
   private static final String НиУ = new String("Не удалось прочитать контакты");
   private static final String Ниб = new String("^@");
   private static final String НиС = new String("Контакт уже добавлен");
   private static final String Нид = new String("Не удалось сохранить контакт");
   private static final String НиИ = new String("text");
   private static final String Ни9 = new String("chat");
   private static final String Ник = new String("reply");
   private static final String Ни3 = new String("id");
   private static final String Ни衣 = new String("send");
   private static final String НиХ = new String("sourceChat");
   private static final String Ни1 = new String("chat");
   private static final String Нин = new String("forward");
   private static final String Ниш = new String("self");
   private static final String Ниц = new String("❤");
   private static final long Ни_ = 5000L;
   private static final float Ни0 = 248.0F;
   private static final float Ниу = 42.0F;
   private static final float НиI = 65.0F;
   private static final float Ниы = 46.0F;
   private static final String НеЕ = new String("ð");
   private static final String НеЗ = new String("ð");
   private static final String НеН = new String("ð");
   private static final String НеЩ = new String("ð");
   private static final String Неа = new String("ð");
   private static final String Нес = new String("ð");
   private static final String[] л = new String[]{Ниц, НеЕ, НеЗ, НеН, НеЩ, Неа, Нес};
   private static final Vector4f[] field_417__Vector4f_j3d7qtArray1 = new Vector4f[]{
      new Vector4f(9.0F, 12.0F, 78.0F, 68.0F).div(96.0F),
      new Vector4f(17.0F, 0.0F, 62.0F, 75.0F).div(96.0F),
      new Vector4f(18.0F, 0.0F, 61.0F, 75.0F).div(96.0F),
      new Vector4f(17.0F, 0.0F, 59.0F, 75.0F).div(96.0F),
      new Vector4f(7.0F, 0.0F, 83.0F, 80.0F).div(96.0F),
      new Vector4f(9.0F, 2.0F, 78.0F, 78.0F).div(96.0F),
      new Vector4f(9.0F, 0.0F, 78.0F, 78.0F).div(96.0F)
   };
   private static final float Нех = 9.0F;
   private static final float Не必 = 12.0F;
   private static final float НеП = 78.0F;
   private static final float Неф = 68.0F;
   private static final float Нел = 96.0F;
   private static final float НеД = 17.0F;
   private static final float НеШ = 62.0F;
   private static final float НеР = 75.0F;
   private static final float Нез = 96.0F;
   private static final float Нер = 18.0F;
   private static final float НеГ = 61.0F;
   private static final float Нет = 75.0F;
   private static final float НеА = 96.0F;
   private static final float Нег = 17.0F;
   private static final float НеЖ = 59.0F;
   private static final float НеЭ = 75.0F;
   private static final float НеЙ = 96.0F;
   private static final float НеФ = 7.0F;
   private static final float НеЮ = 83.0F;
   private static final float Неъ = 80.0F;
   private static final float НеЛ = 96.0F;
   private static final float НеO = 9.0F;
   private static final float НеТ = 78.0F;
   private static final float НеЧ = 78.0F;
   private static final float Нев = 96.0F;
   private static final float Неж = 9.0F;
   private static final float Нещ = 78.0F;
   private static final float Не7 = 78.0F;
   private static final float Неl = 96.0F;

   private void useDraft(String var1) {
      if (this.а != null) {
         this.field_41d__os5yWULlFNfJ5be1_7e4ht.field_430__Map_i9eozg.put(this.ЗЯ, this.а.getValue());
      }

      this.а = this.field_32.computeIfAbsent(var1, var1x -> {
         EditBox var2 = this.field(2000);
         var2.setValue(this.field_41d__os5yWULlFNfJ5be1_7e4ht.field_430__Map_i9eozg.getOrDefault(var1x, ""));
         return var2;
      });
      this.ЗЯ = var1;
      this.focus(this.а);
   }

   @Override
   public boolean keyPressed(int keyCode, int scancode, int modifiers) {
      return this.keyPressedOriginalCompat(new sg.ec.compat.KeyEvent(keyCode, scancode, 1, modifiers));
   }

   public boolean keyPressedOriginalCompat(KeyEvent var1) {
      if (this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.л0) {
         return true;
      } else if (var1.key() == 256) {
         if (this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.г != null) {
            this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.г = null;
         } else if (this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.лн) {
            this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.лн = false;
         } else if (this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp
            != MessengerPanel.PanelMode.CHATS) {
            this.page(MessengerPanel.PanelMode.CHATS);
            this.focus(this.а);
         } else {
            this.onClose();
         }

         return true;
      } else if (this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.г != null) {
         return true;
      } else if (var1.key() != 257 && var1.key() != 335) {
         for (EditBox var3 : this.fields()) {
            if (var3.isFocused()) {
               int var4 = var3.getCursorPosition();
               boolean var5 = !var3.getHighlighted().isEmpty();
               var3.keyPressed(var1);
               if (var3.getHighlighted().isEmpty()) {
                  this.field_36.put(var3, var3.getCursorPosition());
               } else if (var1.key() == 65 && (var1.modifiers() & 2) != 0) {
                  this.field_36.put(var3, 0);
               } else if (!var5) {
                  this.field_36.put(var3, var4);
               }
               break;
            }
         }

         return true;
      } else {
         if (this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp
            == MessengerPanel.PanelMode.NEW_CONTACT) {
            this.addContact();
         } else if (this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp
            == MessengerPanel.PanelMode.STATUS) {
            this.act(MessengerPanel.Action.SAVE_STATUS, new MessengerPanel.HitRegion(0.0F, 0.0F, 0.0F, 0.0F, null, null, null, 0), 0.0F);
         } else if (this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp
               == MessengerPanel.PanelMode.CHATS
            && this.а.isFocused()) {
            this.send();
         }

         return true;
      }
   }

   protected void extractPanorama(GuiGraphics var1, float var2) {
   }

   private void send() {
      String var1 = this.а.getValue();
      if (!var1.isBlank()) {
         EditBox var2 = this.а;
         String var3 = this.ЗЯ;
         JsonObject var4 = this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Ж;
         JsonObject var5 = new JsonObject();
         var5.addProperty(НиИ, var1);
         var5.addProperty(Ни9, var3);
         if (var4 != null) {
            var5.addProperty(Ник, MessengerClient.method_437__long(var4, Ни3));
         }

         this.field_41d__os5yWULlFNfJ5be1_7e4ht.з(Ни衣, var5, () -> {
            if (var2.getValue().equals(var1)) {
               var2.setValue("");
               this.field_41d__os5yWULlFNfJ5be1_7e4ht.field_430__Map_i9eozg.put(var3, "");
            }

            if (var3.equals(this.ЗЯ)) {
               if (this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Ж == var4) {
                  this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Ж = null;
               }

               this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Аь = 0.0F;
            }
         });
      }
   }

   private void notice(String var1) {
      this.ЗЦ = Localization.translate(var1);
      this.ЕЦ = System.currentTimeMillis() + 5000L;
   }

   private void page(MessengerPanel.PanelMode var1) {
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp = var1;
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.г = null;
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.лн = false;
      this.focus(null);
   }

   protected void extractMenuBackground(GuiGraphics var1, int var2, int var3, int var4, int var5) {
   }

   private void addContact() {
      if (this.contactsStore == null) {
         this.notice(НиУ);
      } else {
         try {
            String var1 = this.field_429__EditBox_1a8fy18.getValue();
            String var2 = MessengerContactStore.normalizeAccountId(var1);
            if (!this.contactsStore.addContact(this.field_41d__os5yWULlFNfJ5be1_7e4ht.method_44b__String_10kvj7p(), var2, var1.strip().replaceFirst(Ниб, ""))) {
               this.notice(НиС);
               return;
            }

            this.field_429__EditBox_1a8fy18.setValue("");
            this.field_41d__EditBox_1a8fy18.setValue("");
            this.page(MessengerPanel.PanelMode.CONTACTS);
         } catch (IllegalArgumentException var3) {
            this.notice(var3.getMessage());
         } catch (IOException var41) {
            this.notice(Нид);
         }
      }
   }

   private void act(MessengerPanel.Action var1, MessengerPanel.HitRegion var2, float var3) {
      JsonObject var4 = var2.item();
      switch (var1) {
         case CHAT:
            this.choose(MessengerClient.з(var4, Нив, MessengerClient.з(var4, Ниж, Нищ)));
            break;
         case CONTACTS:
            this.page(MessengerPanel.PanelMode.CONTACTS);
            this.focus(this.field_41d__EditBox_1a8fy18);
            break;
         case NEW_CONTACT:
            this.page(MessengerPanel.PanelMode.NEW_CONTACT);
            this.field_429__EditBox_1a8fy18.setValue("");
            this.focus(this.field_429__EditBox_1a8fy18);
            break;
         case CLOSE_PANEL:
            this.page(MessengerPanel.PanelMode.CHATS);
            this.focus(this.а);
            break;
         case PROFILE:
            this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.А = var4 == null
               ? MessengerClient.method_437__JsonObject_76xh9f(this.field_41d__os5yWULlFNfJ5be1_7e4ht.method_437__JsonObject_76xh9f(), Ни7)
               : var4;
            this.page(MessengerPanel.PanelMode.PROFILE);
            break;
         case SEARCH:
            this.position(this.field_417__EditBox_1a8fy18, var2, var3, 12.0F, 600, 32.0F);
            break;
         case CONTACT_SEARCH:
            this.position(this.field_41d__EditBox_1a8fy18, var2, var3, 12.0F, 600, 32.0F);
            break;
         case CONTACT_NAME:
            this.position(this.field_429__EditBox_1a8fy18, var2, var3, 12.0F, 600, 32.0F);
            break;
         case COMPOSER:
            this.position(this.а, var2, var3, 13.0F, 500, 14.0F);
            break;
         case STATUS_FIELD:
            this.position(this.с, var2, var3, 12.0F, 500, 14.0F);
            break;
         case ADD_CONTACT:
            this.addContact();
            break;
         case SEND:
            this.send();
            break;
         case SMILE:
            if (var2.argument() == 0) {
               this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.лн = !this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.лн;
            } else {
               this.а.insertText(л[var2.argument() - 1]);
               this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.лн = false;
               this.focus(this.а);
            }
            break;
         case CONTEXT:
            this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.г = var4;
            this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.лн = false;
            this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.АМ = var2.x() + var2.width() - 161.0F;
            this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Ач = this.field_417__C_7pZNH7m3tn41tTLl_1e7rtpr.Щ(var2.y() + var2.height() + 9.0F);
            this.focus(null);
            break;
         case CLOSE_CONTEXT:
            this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.г = null;
            break;
         case REPLY:
            this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Ж = var4;
            this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.г = null;
            this.focus(this.а);
            break;
         case FORWARD:
            this.П = var4;
            this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.г = null;
            this.page(MessengerPanel.PanelMode.FORWARD);
            this.focus(this.field_41d__EditBox_1a8fy18);
            break;
         case FORWARD_TO:
            this.forward(MessengerClient.з(var4, Ни8, Нию));
            break;
         case COPY:
            this.minecraft.keyboardHandler.setClipboard(MessengerClient.з(var4, Ним, ""));
            this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.г = null;
            this.notice(Ниь);
            break;
         case COPY_ID:
            this.minecraft.keyboardHandler.setClipboard("@" + MessengerClient.з(var4, Нии, ""));
            this.notice(Ние);
            break;
         case DELETE:
            JsonObject var9 = id(var4);
            boolean var6 = MessengerClient.з(var4, НиМ, "").equals(this.field_41d__os5yWULlFNfJ5be1_7e4ht.method_44b__String_10kvj7p());
            String var7 = var6 || this.field_41d__os5yWULlFNfJ5be1_7e4ht.method_445__String_10kvj7p().equals(Нич) && ChatRoleFormatter.method_38_414()
               ? Нип
               : НиЫ;
            this.field_41d__os5yWULlFNfJ5be1_7e4ht.з(var7, var9, () -> {
               if (this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.г == var4) {
                  this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.г = null;
               }
            });
            break;
         case OLDER:
            this.field_41d__os5yWULlFNfJ5be1_7e4ht.method_4f__void();
            this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Аь = 0.0F;
            break;
         case LATEST:
            this.field_41d__os5yWULlFNfJ5be1_7e4ht.method_43d__void();
            this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Аь = 0.0F;
            break;
         case REACT:
            if (var2.argument() >= 0 && var2.argument() < л.length) {
               JsonObject var8 = id(var4);
               var8.addProperty(Ни诶, л[var2.argument()]);
               this.field_41d__os5yWULlFNfJ5be1_7e4ht.з(НиБ, var8, null);
            }
            break;
         case EDIT_STATUS:
            this.с.setValue(MessengerClient.з(this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.А, Ни西, ""));
            this.page(MessengerPanel.PanelMode.STATUS);
            this.focus(this.с);
            break;
         case SAVE_STATUS:
            JsonObject var5 = new JsonObject();
            var5.addProperty(НиК, this.с.getValue());
            this.field_41d__os5yWULlFNfJ5be1_7e4ht
               .з(
                  Ни弟,
                  var5,
                  () -> {
                     this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.А = MessengerClient.method_437__JsonObject_76xh9f(
                        this.field_41d__os5yWULlFNfJ5be1_7e4ht.method_437__JsonObject_76xh9f(), Ниш
                     );
                     if (this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp
                        == MessengerPanel.PanelMode.STATUS) {
                        this.page(MessengerPanel.PanelMode.PROFILE);
                     }
                  }
               );
            break;
         case CANCEL_REPLY:
            this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Ж = this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Э = null;
            break;
         case CALL:
            this.notice(НиО);
      }
   }

   private void choose(String var1) {
      this.page(MessengerPanel.PanelMode.CHATS);
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Ж = this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Э = null;
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Аь = 0.0F;
      this.field_41d__os5yWULlFNfJ5be1_7e4ht.method_5f__void(var1);
      this.useDraft(var1);
   }

   private static JsonObject id(JsonObject var0) {
      JsonObject var1 = new JsonObject();
      var1.addProperty(НиВ, MessengerClient.method_437__long(var0, НиЬ));
      return var1;
   }

   @Override
   public boolean charTyped(char codePoint, int modifiers) {
      return this.charTypedOriginalCompat(new sg.ec.compat.CharacterEvent(codePoint, modifiers));
   }

   public boolean charTypedOriginalCompat(CharacterEvent var1) {
      if (this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.л0) {
         return true;
      } else {
         if (this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.г == null) {
            for (EditBox var3 : this.fields()) {
               if (var3.isFocused()) {
                  var3.charTyped(var1);
                  this.field_36.put(var3, var3.getCursorPosition());
                  break;
               }
            }
         }

         return true;
      }
   }

   private void focus(EditBox var1) {
      for (EditBox var3 : this.fields()) {
         var3.setFocused(var3 == var1);
      }
   }

   @Override
   public boolean mouseReleased(double mouseX, double mouseY, int button) {
      return this.mouseReleasedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 0, 0));
   }

   public boolean mouseReleasedOriginalCompat(MouseButtonEvent var1) {
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.лу = false;
      return true;
   }

   private MessengerPanel.TextState value(EditBox var1) {
      int var2 = var1.getCursorPosition();
      int var3 = var1.getHighlighted().isEmpty() ? var2 : this.field_36.getOrDefault(var1, var2);
      return new MessengerPanel.TextState(var1.getValue(), var2, var3, var1.isFocused());
   }

   public void removed() {
      this.field_32.forEach((var1, var2) -> this.field_41d__os5yWULlFNfJ5be1_7e4ht.field_430__Map_i9eozg.put(var1, var2.getValue()));
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.л0) {
         return true;
      } else {
         Vector2f var9 = ScreenProjection.guiToPixels(var1, var3);
         if ((var9.x - this.Н西) / this.НБ < 248.0F) {
            this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Аи = Math.max(
               0.0F, this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Аи - (float)var7 * 42.0F
            );
         } else if (this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.г == null) {
            if (this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp
                  == MessengerPanel.PanelMode.CONTACTS
               || this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp
                  == MessengerPanel.PanelMode.FORWARD) {
               this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Ае = Math.max(
                  0.0F, this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Ае - (float)var7 * 65.0F
               );
            } else if (this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp
               == MessengerPanel.PanelMode.CHATS) {
               this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Аь = Math.max(
                  0.0F, this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Аь + (float)var7 * 46.0F
               );
            }
         }

         return true;
      }
   }

   public void render(GuiGraphics var1, int var2, int var3, float var4) {
      GuiRenderContext.setMatrix(new Matrix4f());
      GuiRenderContext.disableScissor();
      GuiRenderContext.resetOpacity();
      float var5 = (float)this.minecraft.getWindow().getScreenWidth();
      float var6 = (float)this.minecraft.getWindow().getScreenHeight();
      this.НБ = Math.max(0.1F, Math.min(1.0F, Math.min((var5 - 32.0F) / 1000.0F, (var6 - 32.0F) / 700.0F)));
      this.Н西 = (var5 - 1000.0F * this.НБ) / 2.0F;
      this.НК = (var6 - 700.0F * this.НБ) / 2.0F;
      Vector2f var7 = ScreenProjection.transformPixelPosition((float)var2, (float)var3);
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Ап = (var7.x - this.Н西) / this.НБ;
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.АЫ = (var7.y - this.НК) / this.НБ;
      this.refresh();

      try {
         this.п = this.field_417__C_7pZNH7m3tn41tTLl_1e7rtpr
            .С(this.field_417__szr82WpQH4gbNRwD_DGMGVE2oS8ATNXbh_18uraz8, this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff);
      } finally {
         GuiRenderContext.resetOpacity();
         GuiRenderContext.disableScissor();
         GuiRenderContext.setMatrix(new Matrix4f());
      }

      if (this.field_417__C_7pZNH7m3tn41tTLl_1e7rtpr.ДЧ()) {
         this.minecraft.setScreen(this.field_429__Screen_1tyywuw);
      }
   }

   private void position(EditBox var1, MessengerPanel.HitRegion var2, float var3, float var4, int var5, float var6) {
      this.focus(var1);
      String var7 = var1.getValue();
      int var8 = Math.clamp((long)var2.argument(), 0, var7.length());

      while (var8 < var7.length()) {
         int var9 = var7.offsetByCodePoints(var8, 1);
         float var10 = this.field_417__szr82WpQH4gbNRwD_DGMGVE2oS8ATNXbh_18uraz8.В(var7.substring(var2.argument(), var8), var4, var5);
         float var11 = this.field_417__szr82WpQH4gbNRwD_DGMGVE2oS8ATNXbh_18uraz8.В(var7.substring(var2.argument(), var9), var4, var5);
         if (var3 - var2.x() - var6 < (var10 + var11) / 2.0F) {
            break;
         }

         var8 = var9;
      }

      var1.moveCursorTo(var8, false);
      this.field_36.put(var1, var8);
   }

   private void forward(String var1) {
      if (this.П != null) {
         JsonObject var2 = id(this.П);
         var2.addProperty(НиХ, this.field_41d__os5yWULlFNfJ5be1_7e4ht.method_445__String_10kvj7p());
         var2.addProperty(Ни1, var1);
         this.field_41d__os5yWULlFNfJ5be1_7e4ht
            .з(
               Нин,
               var2,
               () -> {
                  this.П = null;
                  if (this.minecraft.screen == this
                     && this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp
                        == MessengerPanel.PanelMode.FORWARD) {
                     this.choose(var1);
                  }
               }
            );
      }
   }

   protected void init() {
      if (this.field_417__EditBox_1a8fy18 == null) {
         this.field_417__EditBox_1a8fy18 = this.field(64);
         this.field_41d__EditBox_1a8fy18 = this.field(64);
         this.field_429__EditBox_1a8fy18 = this.field(65);
         this.с = this.field(80);
         this.useDraft(this.field_41d__os5yWULlFNfJ5be1_7e4ht.method_445__String_10kvj7p());

         try {
            this.contactsStore = new MessengerContactStore(this.minecraft.gameDirectory.toPath().resolve(Них));
         } catch (RuntimeException | IOException var5) {
            this.З4 = Localization.translate(Ни必);
         }
      }

      for (KeyMapping var4 : new KeyMapping[]{
         this.minecraft.options.keyUp,
         this.minecraft.options.keyDown,
         this.minecraft.options.keyLeft,
         this.minecraft.options.keyRight,
         this.minecraft.options.keyJump,
         this.minecraft.options.keyShift,
         this.minecraft.options.keySprint
      }) {
         var4.setDown(false);
      }

      this.field_41d__os5yWULlFNfJ5be1_7e4ht.method_439__void();
   }

   private void refresh() {
      if (!this.ЗЯ.equals(this.field_41d__os5yWULlFNfJ5be1_7e4ht.method_445__String_10kvj7p())) {
         this.useDraft(this.field_41d__os5yWULlFNfJ5be1_7e4ht.method_445__String_10kvj7p());
      }

      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.т = this.field_41d__os5yWULlFNfJ5be1_7e4ht.method_437__JsonObject_76xh9f();
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛШ = this.field_41d__os5yWULlFNfJ5be1_7e4ht.method_445__String_10kvj7p();
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛР = this.field_41d__os5yWULlFNfJ5be1_7e4ht.method_44b__String_10kvj7p();
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.л衣 = this.field_41d__os5yWULlFNfJ5be1_7e4ht.method_42f__boolean();
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.л1 = this.field_41d__os5yWULlFNfJ5be1_7e4ht.method_445__boolean();
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.лХ = this.field_41d__os5yWULlFNfJ5be1_7e4ht.method_44b__boolean();
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Лз = this.field_41d__os5yWULlFNfJ5be1_7e4ht.method_416__String_10kvj7p();
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Лр = System.currentTimeMillis() < this.ЕЦ
         ? this.ЗЦ
         : this.field_41d__os5yWULlFNfJ5be1_7e4ht.method_42f__String_10kvj7p();
      if ((
            this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp
                  == MessengerPanel.PanelMode.CONTACTS
               || this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp
                  == MessengerPanel.PanelMode.NEW_CONTACT
         )
         && !this.З4.isEmpty()) {
         this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Лз = this.З4;
      }

      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛГ = ChatRoleFormatter.getLocalRole();
      if (this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp == MessengerPanel.PanelMode.PROFILE
         && MessengerClient.з(this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.А, НиП, "")
            .equals(this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛР)) {
         this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.А = MessengerClient.method_437__JsonObject_76xh9f(
            this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.т, Ниф
         );
      }

      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Не = this.contacts();
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.НМ = this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff
            .ЛШ
            .equals(MessengerClient.з(this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.т, Нил, ""))
         ? MessengerClient.method_437__JsonArray_p8b051(this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.т, НиД)
            .asList()
            .stream()
            .map(var0 -> var0.getAsJsonObject())
            .toList()
         : List.of();
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.field_417__C_7pZNH7m3tn41tTLl_qeY5TtrqWsqMIuHX_hh8jdk = this.value(
         this.field_417__EditBox_1a8fy18
      );
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Н = this.value(this.field_41d__EditBox_1a8fy18);
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Щ = this.value(this.field_429__EditBox_1a8fy18);
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.а = this.value(this.а);
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.с = this.value(this.с);
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.л_ = System.currentTimeMillis() % 1000L < 500L;
      if (this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp == MessengerPanel.PanelMode.CHATS
         && !this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.НМ.isEmpty()) {
         this.field_41d__os5yWULlFNfJ5be1_7e4ht
            .з(MessengerClient.method_437__long(this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.НМ.getLast(), Низ));
      }
   }

   public MessengerScreen(Screen var1) {
      super(Component.literal(Localization.translate(Нис)));
      this.field_429__Screen_1tyywuw = var1;
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      return this.mouseClickedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 1, 0), false);
   }

   public boolean mouseClickedOriginalCompat(MouseButtonEvent var1, boolean var2) {
      if (this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.л0) {
         return true;
      } else {
         this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.лу = var1.button() == 0;
         Vector2f var3 = ScreenProjection.guiToPixels(var1.x(), var1.y());
         float var4 = (var3.x - this.Н西) / this.НБ;
         float var5 = (var3.y - this.НК) / this.НБ;

         for (int var6 = this.п.size() - 1; var6 >= 0; var6--) {
            MessengerPanel.HitRegion var7 = this.п.get(var6);
            MessengerPanel.Action var8 = var1.button() == 0 ? var7.action() : (var1.button() == 1 ? var7.secondary() : null);
            if (var8 != null && var7.contains(var4, var5)) {
               this.act(var8, var7, var4);
               return true;
            }
         }

         if (var1.button() == 0) {
            this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.г = null;
            this.focus(null);
         }

         return true;
      }
   }

   public void onClose() {
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.л0 = true;
      this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.лу = false;
      this.focus(null);
   }

   private List<EditBox> fields() {
      return List.of(this.field_417__EditBox_1a8fy18, this.field_41d__EditBox_1a8fy18, this.field_429__EditBox_1a8fy18, this.а, this.с);
   }

   private EditBox field(int var1) {
      EditBox var2 = new EditBox(this.minecraft.font, Component.empty());
      var2.setMaxLength(var1);
      var2.setBordered(false);
      this.field_36.put(var2, 0);
      return var2;
   }

   private List<JsonObject> contacts() {
      if (this.contactsStore != null && !this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛР.isEmpty()) {
         HashMap var1 = new HashMap();

         for (JsonElement var3 : MessengerClient.method_437__JsonArray_p8b051(this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.т, Нир)) {
            JsonObject var4 = var3.getAsJsonObject();
            var1.put(MessengerClient.з(var4, НиГ, ""), var4);
         }

         for (JsonElement var11 : MessengerClient.method_437__JsonArray_p8b051(this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.т, Нит)) {
            JsonObject var13 = MessengerClient.method_437__JsonObject_76xh9f(var11.getAsJsonObject(), НиА);
            var1.put(MessengerClient.з(var13, Ниг, ""), var13);
         }

         JsonObject var10 = MessengerClient.method_437__JsonObject_76xh9f(this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.т, НиЖ);
         var1.put(MessengerClient.з(var10, НиЭ, ""), var10);
         ArrayList var12 = new ArrayList();

         for (JsonObject var5 : this.contactsStore.listContacts(this.field_41d__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛР)) {
            JsonObject var6 = (JsonObject)var1.get(MessengerClient.з(var5, НиЙ, ""));
            if (var6 != null) {
               for (Entry var8 : var6.entrySet()) {
                  var5.add((String)var8.getKey(), ((JsonElement)var8.getValue()).deepCopy());
               }
            }

            var12.add(var5);
         }

         return var12;
      } else {
         return List.of();
      }
   }

   public boolean isPauseScreen() {
      return false;
   }

   private final class SpriteCache implements MessengerPanel.Painter {
      private final Map<String, ResourceLocation> НO;
      private static final float ЕГ3 = 255.0F;
      private static final int ЕГ衣 = 16777215;
      private static final float ЕГХ = 255.0F;
      private static final int ЕГ1 = 16777215;
      private static final int ЕГн = 65039;
      private static final float ЕГ_ = 255.0F;
      private static final int ЕГ0 = 65039;
      private static final float ЕГу = 0.5F;

      private SpriteCache() {
         Objects.requireNonNull(MessengerScreen.this);
         super();
         this.НO = new HashMap<>();
      }

      @Override
      public void Й(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
         GuiRenderContext.drawBlur(
            this.method_38_443(var1),
            this.method_38_5fc5(var2),
            var3 * MessengerScreen.this.НБ,
            var4 * MessengerScreen.this.НБ,
            var6 * MessengerScreen.this.НБ,
            var5 * MessengerScreen.this.НБ,
            Math.round(var7 * 255.0F) << 24 | 16777215
         );
      }

      @Override
      public void р(float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
         GuiRenderContext.drawOutline(
            this.method_38_443(var1),
            this.method_38_5fc5(var2),
            var3 * MessengerScreen.this.НБ,
            var4 * MessengerScreen.this.НБ,
            var6 * MessengerScreen.this.НБ,
            var5 * MessengerScreen.this.НБ,
            var7
         );
      }

      private float method_38_5fc5(float var1) {
         return MessengerScreen.this.НК + var1 * MessengerScreen.this.НБ;
      }

      @Override
      public void ъ(int var1, float var2, float var3, float var4) {
         this.ъ(var1, var2, var3, var4, 1.0F);
      }

      private float method_38_443(float var1) {
         return MessengerScreen.this.Н西 + var1 * MessengerScreen.this.НБ;
      }

      @Override
      public void ю(float var1, float var2, float var3, float var4) {
         GuiRenderContext.pushScissor(this.method_38_443(var1), this.method_38_5fc5(var2), var3 * MessengerScreen.this.НБ, var4 * MessengerScreen.this.НБ);
      }

      @Override
      public void Ч(float var1, float var2, float var3, float var4, float var5, int var6) {
         GuiRenderContext.drawRoundedRect(
            this.method_38_443(var1),
            this.method_38_5fc5(var2),
            var3 * MessengerScreen.this.НБ,
            var4 * MessengerScreen.this.НБ,
            new Vector4f(var5, var5, 0.0F, 0.0F).mul(MessengerScreen.this.НБ),
            var6
         );
      }

      @Override
      public String method_36_425(String var1) {
         return Localization.translate(var1);
      }

      @Override
      public float В(String var1, float var2, int var3) {
         float var4 = 0.0F;
         StringBuilder var5 = new StringBuilder();

         for (int var9 : var1.codePoints().toArray()) {
            int var10 = List.of(MessengerScreen.л).indexOf(Character.toString(var9));
            if (var10 >= 0) {
               var4 += GuiRenderContext.getTextWidth(MessengerFonts.get(var3), var5.toString(), var2, 1.0F) + var2 + 2.0F;
               var5.setLength(0);
            } else if (var9 != 65039) {
               var5.appendCodePoint(var9);
            }
         }

         return var4 + GuiRenderContext.getTextWidth(MessengerFonts.get(var3), var5.toString(), var2, 1.0F);
      }

      @Override
      public void ЧЛ() {
         GuiRenderContext.popScissor();
      }

      private void Й(String var1, float var2, float var3, float var4, int var5, int var6) {
         GuiRenderContext.drawStyledText(
            MessengerFonts.get(var5), var1, this.method_38_443(var2), this.method_38_5fc5(var3), var4 * MessengerScreen.this.НБ, var6, 0.0F, 0.5F, 1.0F
         );
      }

      @Override
      public void ъ(int var1, float var2, float var3, float var4, float var5) {
         if (var1 >= 0 && var1 < MessengerScreen.л.length) {
            ResourceLocation var6 = this.НO.computeIfAbsent("messenger/reaction_" + var1, ResourceIdentifiers::image);
            GuiRenderContext.drawTexture(
               this.method_38_443(var2),
               this.method_38_5fc5(var3),
               var4 * MessengerScreen.this.НБ,
               var4 * MessengerScreen.this.НБ,
               0.0F,
               MessengerScreen.field_417__Vector4f_j3d7qtArray1[var1],
               Math.round(var5 * 255.0F) << 24 | 16777215,
               var6,
               FilterMode.LINEAR
            );
         }
      }

      @Override
      public void Ъ(String var1, float var2, float var3, float var4, float var5, float var6) {
         UiSymbolRenderer.drawWithOpacity(
            var1, this.method_38_443(var2), this.method_38_5fc5(var3), var4 * MessengerScreen.this.НБ, var5 * MessengerScreen.this.НБ, var6
         );
      }

      @Override
      public void а(float var1, float var2, float var3, int var4) {
         this.Ч(0.0F, 0.0F, var1, var2, var3, var4);
      }

      @Override
      public void Чб() {
         GuiIntermediatePass.render();
         GuiRenderContext.disableScissor();
         GuiRenderContext.resetOpacity();
      }

      @Override
      public void а(String var1, float var2, float var3, float var4, int var5, int var6) {
         float var7 = var2;
         StringBuilder var8 = new StringBuilder();

         for (int var12 : var1.codePoints().toArray()) {
            int var13 = List.of(MessengerScreen.л).indexOf(Character.toString(var12));
            if (var13 >= 0) {
               this.Й(var8.toString(), var7, var3, var4, var5, var6);
               var7 += this.В(var8.toString(), var4, var5);
               var8.setLength(0);
               this.ъ(var13, var7, var3, var4 + 2.0F, (float)(var6 >>> 24) / 255.0F);
               var7 += var4 + 2.0F;
            } else if (var12 != 65039) {
               var8.appendCodePoint(var12);
            }
         }

         this.Й(var8.toString(), var7, var3, var4, var5, var6);
      }

      @Override
      public void ъ(String var1, float var2, float var3, float var4, float var5) {
         UiSymbolRenderer.draw(var1, this.method_38_443(var2), this.method_38_5fc5(var3), var4 * MessengerScreen.this.НБ, var5 * MessengerScreen.this.НБ);
      }

      @Override
      public void х(float var1, float var2, float var3, float var4, float var5, int var6) {
         GuiRenderContext.drawRoundedRect(
            this.method_38_443(var1),
            this.method_38_5fc5(var2),
            var3 * MessengerScreen.this.НБ,
            var4 * MessengerScreen.this.НБ,
            var5 * MessengerScreen.this.НБ,
            var6
         );
      }

      @Override
      public void Э(float var1, float var2, float var3, float var4, float var5, float var6) {
         this.Й(var1, var2, var3, var4, var5, var6, 1.0F);
      }
   }
}
