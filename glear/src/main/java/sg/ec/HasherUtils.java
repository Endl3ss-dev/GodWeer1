package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class HasherUtils {
   private static final String хКл = new String("asset");
   private static final byte VERSION = 1;
   private static final int гП = 0;
   private static final int гф = 0;
   private static final String хКД = new String("plaintext");
   private static final String хКШ = new String("Data is already encrypted by HasherUtils");
   private static final String хКР = new String("AES/GCM/NoPadding");
   private static final String хКз = new String("AES");
   private static final String хКр = new String("asset");
   private static final String хКГ = new String("container");
   private static final String ЛЮ = null;
   private static final String Лъ = null;
   private static final String ЛЛ = null;
   private static final String ЛO = null;
   private static final String ЛТ = null;
   private static final String хКт = new String("Data is not a HasherUtils container");
   private static final String ЛЧ = null;
   private static final String хКА = new String("Encrypted container is truncated");
   private static final String хКг = new String("AES/GCM/NoPadding");
   private static final String хКЖ = new String("AES");
   private static final String хКЭ = new String("input");
   private static final String хКЙ = new String("input");
   private static final String хКФ = new String("input");
   private static final String хКЮ = new String("input");
   private static final String хКъ = new String("input");
   private static final String хКЛ = new String("HmacSHA256");
   private static final String хКO = new String("HmacSHA256");
   private static final String хКТ = new String("HmacSHA256");
   private static final String хКЧ = new String("HmacSHA256");
   private static final String хКв = new String("R5l4XDIL4QfF67Zk");
   private static final String хКж = new String("lgL2fFflxSMBXvpzcX9Z6MJSTBwyzb2EUG9CXOB6rv3W0vkwi+sqNVTj");
   private static final String хКщ = new String("AES/GCM/NoPadding");
   private static final String хК7 = new String("AES");
   private static final String хКl = new String("scIej/F4xKYzCaLOJ8foi2JBh/56mLrb4WQwA45hBFI=");
   private static final String хКо = new String("cthckz58zUCvwpdZQNxDoOQXuwL2VEQy8c7wUakb4l8=");
   private static final String хКЪ = new String("+fnl0yJfvVY2VwTkHbslVEV+IU/y29RsQKALXWAf7gw=");
   private static final String хКй = new String("SHA-256");
   private static final String хКЯ = new String("resourceContext");
   private static final String хКЦ = new String("/");
   private static final String хК4 = new String("resourceContext must not be empty");
   private static final String хКя = new String("output");
   private static final String хК5 = new String(".tmp");
   private static final String хКэ = new String("HasherUtils.MasterKey.v1");
   private static final String хК2 = new String("HasherUtils.Asset.v1");
   private static final String хК6 = new String("HasherUtils.AssetKey.v1");
   private static final String хК8 = new String("FrNjQZNRRPCHq8h+Kll0MgZNisPKPrfmYzzjEoL0s7I=");
   private static final byte[] MAGIC = new byte[]{72, 67, 85, 49};
   private static final int HEADER_SIZE = MAGIC.length + 1 + 12;
   private static final int MIN_CONTAINER_SIZE = HEADER_SIZE + 16;
   private static final byte[] MASTER_KEY_AAD = хКэ.getBytes(StandardCharsets.UTF_8);
   private static final byte[] ASSET_AAD_PREFIX = хК2.getBytes(StandardCharsets.UTF_8);
   private static final byte[] ASSET_KEY_INFO = хК6.getBytes(StandardCharsets.UTF_8);
   private static final byte[] KEY_DERIVATION_SALT = Base64.getDecoder().decode(хК8);
   private static final SecureRandom random = new SecureRandom();

   private static byte[] decodeMasterKey() throws GeneralSecurityException {
      byte[] var0 = deriveWrappingKey();
      byte[] sx = Base64.getDecoder().decode(хКв);
      byte[] sxx = Base64.getDecoder().decode(хКж);

      byte[] var4;
      try {
         Cipher sxxx = Cipher.getInstance(хКщ);
         sxxx.init(2, new SecretKeySpec(var0, хК7), new GCMParameterSpec(128, sx));
         sxxx.updateAAD(MASTER_KEY_AAD);
         var4 = sxxx.doFinal(sxx);
      } finally {
         Arrays.fill(var0, (byte)0);
         Arrays.fill(sx, (byte)0);
         Arrays.fill(sxx, (byte)0);
      }

      return var4;
   }

   public static byte[] encrypt(InputStream input, String resourceContext) throws IOException, GeneralSecurityException {
      Objects.requireNonNull(input, хКЭ);
      return encrypt(input.readAllBytes(), resourceContext);
   }

   public static InputStream openResource(InputStream input, String resourceContext) throws GeneralSecurityException, IOException {
      Objects.requireNonNull(input, хКФ);
      byte[] var2 = input.readAllBytes();
      byte[] var3 = isContainer(var2) ? decrypt(var2, resourceContext) : var2;
      return new ByteArrayInputStream(var3);
   }

   public static boolean isContainer(byte[] data) {
      if (data != null && data.length >= MAGIC.length + 1) {
         for (int var1 = 0; var1 < MAGIC.length; var1++) {
            if (data[var1] != MAGIC[var1]) {
               return false;
            }
         }

         return data[MAGIC.length] == 1;
      } else {
         return false;
      }
   }

   private HasherUtils() {
   }

   public static byte[] decrypt(byte[] container) throws GeneralSecurityException {
      return decrypt(container, хКр);
   }

   public static byte[] decrypt(InputStream input, String resourceContext) throws IOException, GeneralSecurityException {
      Objects.requireNonNull(input, хКЙ);
      return decrypt(input.readAllBytes(), resourceContext);
   }

   private static void writeAtomically(Path output, byte[] data) throws IOException {
      Objects.requireNonNull(output, хКя);
      Path var2 = output.toAbsolutePath().normalize();
      Path var3 = var2.getParent();
      if (var3 == null) {
         throw new IOException("Output path has no parent: " + output);
      } else {
         Files.createDirectories(var3);
         Path var4 = Files.createTempFile(var3, var2.getFileName().toString(), хК5);

         try {
            Files.write(var4, data);

            try {
               Files.move(var4, var2, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException var9) {
               Files.move(var4, var2, StandardCopyOption.REPLACE_EXISTING);
            }
         } finally {
            Files.deleteIfExists(var4);
         }
      }
   }

   public static void encrypt(Path input, Path output, String resourceContext) throws GeneralSecurityException, IOException {
      Objects.requireNonNull(input, хКЮ);
      byte[] var3 = Files.readAllBytes(input);

      try {
         writeAtomically(output, encrypt(var3, resourceContext));
      } finally {
         Arrays.fill(var3, (byte)0);
      }
   }

   private static byte[] deriveWrappingKey() throws GeneralSecurityException {
      byte[] var0 = Base64.getDecoder().decode(хКl);
      byte[] var1 = Base64.getDecoder().decode(хКо);
      byte[] var2 = Base64.getDecoder().decode(хКЪ);
      byte[] var3 = new byte[32];

      byte[] var9;
      try {
         for (int var4 = 0; var4 < var3.length; var4++) {
            int var5 = Byte.toUnsignedInt(var0[var4]) ^ Byte.toUnsignedInt(var1[var4 * 7 + 3 & 31]);
            var5 = rotateLeftByte(var5, var4 & 7);
            var5 ^= Byte.toUnsignedInt(var2[var4 * 11 + 5 & 31]);
            var5 ^= var4 * 29 + 93 & 0xFF;
            var3[var4] = (byte)var5;
         }

         var9 = MessageDigest.getInstance(хКй).digest(var3);
      } finally {
         Arrays.fill(var0, (byte)0);
         Arrays.fill(var1, (byte)0);
         Arrays.fill(var2, (byte)0);
         Arrays.fill(var3, (byte)0);
      }

      return var9;
   }

   public static void decrypt(Path input, Path output, String resourceContext) throws GeneralSecurityException, IOException {
      Objects.requireNonNull(input, хКъ);
      byte[] var3 = Files.readAllBytes(input);
      byte[] var4 = null;

      try {
         var4 = decrypt(var3, resourceContext);
         writeAtomically(output, var4);
      } finally {
         Arrays.fill(var3, (byte)0);
         if (var4 != null) {
            Arrays.fill(var4, (byte)0);
         }
      }
   }

   public static byte[] decrypt(byte[] container, String resourceContext) throws GeneralSecurityException {
      Objects.requireNonNull(container, хКГ);
      String var2 = normalizeContext(resourceContext);
      if (!isContainer(container)) {
         throw new IllegalArgumentException(хКт);
      } else if (container.length < MIN_CONTAINER_SIZE) {
         throw new IllegalArgumentException(хКА);
      } else {
         ByteBuffer var3 = ByteBuffer.wrap(container);
         var3.position(MAGIC.length);
         byte var4 = var3.get();
         if (var4 != 1) {
            throw new IllegalArgumentException("Unsupported format version: " + var4);
         } else {
            byte[] var5 = new byte[12];
            var3.get(var5);
            byte[] var6 = new byte[var3.remaining()];
            var3.get(var6);
            byte[] var7 = deriveAssetKey(var2);

            byte[] var9;
            try {
               Cipher var8 = Cipher.getInstance(хКг);
               var8.init(2, new SecretKeySpec(var7, хКЖ), new GCMParameterSpec(128, var5));
               var8.updateAAD(buildAssociatedData(var2));
               var9 = var8.doFinal(var6);
            } finally {
               Arrays.fill(var7, (byte)0);
               Arrays.fill(var6, (byte)0);
            }

            return var9;
         }
      }
   }

   public static byte[] encrypt(byte[] plaintext) throws GeneralSecurityException {
      return encrypt(plaintext, хКл);
   }

   private static String normalizeContext(String resourceContext) {
      Objects.requireNonNull(resourceContext, хКЯ);
      String var1 = resourceContext.trim().replace('\\', '/');

      while (var1.startsWith(хКЦ)) {
         var1 = var1.substring(1);
      }

      if (var1.isEmpty()) {
         throw new IllegalArgumentException(хК4);
      } else {
         return var1;
      }
   }

   private static byte[] buildAssociatedData(String resourceContext) {
      byte[] var1 = resourceContext.getBytes(StandardCharsets.UTF_8);
      ByteBuffer var2 = ByteBuffer.allocate(ASSET_AAD_PREFIX.length + 1 + var1.length);
      var2.put(ASSET_AAD_PREFIX);
      var2.put((byte)0);
      var2.put(var1);
      return var2.array();
   }

   private static int rotateLeftByte(int value, int distance) {
      value &= 255;
      distance &= 7;
      return distance == 0 ? value : (value << distance | value >>> 8 - distance) & 0xFF;
   }

   public static byte[] encrypt(byte[] plaintext, String resourceContext) throws GeneralSecurityException {
      Objects.requireNonNull(plaintext, хКД);
      String var2 = normalizeContext(resourceContext);
      if (isContainer(plaintext)) {
         throw new IllegalArgumentException(хКШ);
      } else {
         byte[] var3 = new byte[12];
         random.nextBytes(var3);
         byte[] var4 = deriveAssetKey(var2);

         byte[] var8;
         try {
            Cipher var5 = Cipher.getInstance(хКР);
            var5.init(1, new SecretKeySpec(var4, хКз), new GCMParameterSpec(128, var3));
            var5.updateAAD(buildAssociatedData(var2));
            byte[] var6 = var5.doFinal(plaintext);
            ByteBuffer var7 = ByteBuffer.allocate(HEADER_SIZE + var6.length);
            var7.put(MAGIC);
            var7.put((byte)1);
            var7.put(var3);
            var7.put(var6);
            var8 = var7.array();
         } finally {
            Arrays.fill(var4, (byte)0);
         }

         return var8;
      }
   }

   private static byte[] deriveAssetKey(String resourceContext) throws GeneralSecurityException {
      byte[] var1 = decodeMasterKey();
      byte[] var2 = null;

      byte[] var5;
      try {
         Mac var3 = Mac.getInstance(хКЛ);
         var3.init(new SecretKeySpec(KEY_DERIVATION_SALT, хКO));
         var2 = var3.doFinal(var1);
         Mac var4 = Mac.getInstance(хКТ);
         var4.init(new SecretKeySpec(var2, хКЧ));
         var4.update(ASSET_KEY_INFO);
         var4.update((byte)0);
         var4.update(resourceContext.getBytes(StandardCharsets.UTF_8));
         var4.update((byte)1);
         var5 = var4.doFinal();
      } finally {
         Arrays.fill(var1, (byte)0);
         if (var2 != null) {
            Arrays.fill(var2, (byte)0);
         }
      }

      return var5;
   }
}
