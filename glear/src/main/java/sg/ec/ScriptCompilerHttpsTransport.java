package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.security.GeneralSecurityException;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertificateException;
import java.util.Locale;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
public final class ScriptCompilerHttpsTransport {
   private static final String ош = new String("https");
   private static final String оц = new String("HTTPS-соединение с ");
   private static final String ЪЕ = new String(" оборвано и при повторе через TLS 1.2: ");
   private static final String ЪЗ = new String("pkix");
   private static final String ЪН = new String("certificate");
   private static final String ЪЩ = new String("subject alternative");
   private static final String Ъа = new String("reset");
   private static final String Ъс = new String("broken pipe");
   private static final String Ъх = new String("abort");
   private static final String Ъ必 = new String("reset");
   private static final String ЪП = new String("terminated");
   private static final String Ъф = new String("closed");
   private static final String Ъл = new String("POST");
   private static final String ЪД = new String("Content-Type");
   private static final String ЪШ = new String("application/json; charset=utf-8");
   private static final String ЪР = new String("Accept");
   private static final String Ъз = new String("application/json");
   private static final String Ър = new String("User-Agent");
   private static final String ЪГ = new String("Dimasik-ScriptCompiler/1");
   private static final String Ът = new String("Connection");
   private static final String ЪА = new String("close");
   private static final String Ъг = new String("Ответ сервера компиляции слишком большой");
   private static final String ЪЖ = new String("API сервера компиляции отличается от API клиента. Обновите API на VDS вместе с клиентом.");
   private static final String ЪЭ = new String("Скрипт превышает лимит сервера компиляции");
   private static final String ЪЙ = new String("Сервер компиляции занят. Повторите перезагрузку скриптов позже.");
   private static final String ЪФ = new String("Сервер не успел скомпилировать скрипт");
   private static final String ЪЮ = new String("Сервер компиляции вернул HTTP ");

   static byte[] Ж(URI var0, byte[] var1, int var2) throws IOException {
      try {
         return Ж(var0, var1, var2, false);
      } catch (IOException var8) {
         if (ош.equals(var0.getScheme()) && Т(var8)) {
            try {
               return Ж(var0, var1, var2, true);
            } catch (IOException var7) {
               var7.addSuppressed(var8);
               if (!Т(var7)) {
                  throw var7;
               } else if (WindowsScriptCompilerTransport.ИИ()) {
                  try {
                     return WindowsScriptCompilerTransport.method_37(var0, var1, var2);
                  } catch (IOException var6) {
                     var6.addSuppressed(var7);
                     throw var6;
                  }
               } else {
                  throw new IOException(Localization.translate(оц) + var0.getHost() + Localization.translate(ЪЕ) + var7.getMessage(), var7);
               }
            }
         } else {
            throw var8;
         }
      }
   }

   static void method_35(int var0) throws IOException {
      if (var0 != 200) {
         throw new IOException(switch (var0) {
            case 409 -> Localization.translate(ЪЖ);
            case 413 -> Localization.translate(ЪЭ);
            case 429, 503 -> Localization.translate(ЪЙ);
            case 504 -> Localization.translate(ЪФ);
            default -> Localization.translate(ЪЮ) + var0;
         });
      }
   }

   private static boolean Т(IOException var0) {
      for (Throwable var1 = var0; var1 != null; var1 = var1.getCause()) {
         if (var1 instanceof CertificateException || var1 instanceof CertPathValidatorException || var1 instanceof CertPathBuilderException) {
            return false;
         }
      }

      if (var0 instanceof SSLPeerUnverifiedException) {
         return false;
      } else {
         String var2 = String.valueOf(var0.getMessage()).toLowerCase(Locale.ROOT);
         return var2.contains(ЪЗ) || var2.contains(ЪН) || var2.contains(ЪЩ)
            ? false
            : var0 instanceof SocketTimeoutException
               || var0 instanceof SSLHandshakeException
               || var0 instanceof SSLProtocolException
               || var0 instanceof SocketException && (var2.contains(Ъа) || var2.contains(Ъс) || var2.contains(Ъх))
               || var0 instanceof SSLException && (var2.contains(Ъ必) || var2.contains(ЪП) || var2.contains(Ъф));
      }
   }

   private static byte[] Ж(URI var0, byte[] var1, int var2, boolean var3) throws IOException {
      HttpURLConnection var4 = (HttpURLConnection)var0.toURL().openConnection();

      byte[] var22;
      try {
         if (var3) {
            ((HttpsURLConnection)var4).setSSLSocketFactory(new ScriptCompilerHttpsTransport.Tls12SocketFactory());
         }

         var4.setConnectTimeout(5000);
         var4.setReadTimeout(25000);
         var4.setInstanceFollowRedirects(false);
         var4.setRequestMethod(Ъл);
         var4.setDoOutput(true);
         var4.setFixedLengthStreamingMode(var1.length);
         var4.setRequestProperty(ЪД, ЪШ);
         var4.setRequestProperty(ЪР, Ъз);
         var4.setRequestProperty(Ър, ЪГ);
         var4.setRequestProperty(Ът, ЪА);

         try (OutputStream var5 = var4.getOutputStream()) {
            var5.write(var1);
         }

         int var21 = var4.getResponseCode();
         method_35(var21);

         byte[] var6;
         try (InputStream var7 = var4.getInputStream()) {
            var6 = var7.readNBytes(var2 + 1);
         }

         if (var6.length > var2) {
            throw new IOException(Localization.translate(Ъг));
         }

         var22 = var6;
      } finally {
         var4.disconnect();
      }

      return var22;
   }

   private static final class Tls12SocketFactory extends SSLSocketFactory {
      private final SSLSocketFactory З;
      private static final String а05 = new String("TLSv1.2");
      private static final String а0э = new String("Не удалось инициализировать TLS 1.2");
      private static final String а02 = new String("TLSv1.2");

      @Override
      public Socket createSocket() throws IOException {
         return this.б(this.З.createSocket());
      }

      Tls12SocketFactory() throws IOException {
         try {
            SSLContext var1 = SSLContext.getInstance(а05);
            var1.init(null, null, null);
            this.З = var1.getSocketFactory();
         } catch (GeneralSecurityException var21) {
            throw new IOException(Localization.translate(а0э), var21);
         }
      }

      @Override
      public String[] getSupportedCipherSuites() {
         return this.З.getSupportedCipherSuites();
      }

      @Override
      public Socket createSocket(String var1, int var2) throws IOException {
         return this.б(this.З.createSocket(var1, var2));
      }

      @Override
      public Socket createSocket(InetAddress var1, int var2, InetAddress var3, int var4) throws IOException {
         return this.б(this.З.createSocket(var1, var2, var3, var4));
      }

      @Override
      public String[] getDefaultCipherSuites() {
         return this.З.getDefaultCipherSuites();
      }

      @Override
      public Socket createSocket(InetAddress var1, int var2) throws IOException {
         return this.б(this.З.createSocket(var1, var2));
      }

      @Override
      public Socket createSocket(Socket var1, String var2, int var3, boolean var4) throws IOException {
         return this.б(this.З.createSocket(var1, var2, var3, var4));
      }

      @Override
      public Socket createSocket(String var1, int var2, InetAddress var3, int var4) throws IOException {
         return this.б(this.З.createSocket(var1, var2, var3, var4));
      }

      private Socket б(Socket var1) {
         ((SSLSocket)var1).setEnabledProtocols(new String[]{а02});
         return var1;
      }
   }
}
