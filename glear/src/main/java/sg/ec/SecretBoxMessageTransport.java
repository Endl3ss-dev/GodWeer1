package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.iwebpp.crypto.TweetNaclFast.SecretBox;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class SecretBoxMessageTransport implements BinaryMessageTransport {
   private static final String INVALID_SESSION_KEY = new String("Invalid session key");
   private static final int BLAKE2B_BLOCK_BYTES = 128;
   private static final String INVALID_KEY_TRANSCRIPT = new String("Invalid key exchange transcript");
   private static final String ENCRYPTION_FAILED = new String("Encryption failed");
   final Socket socket;
   private SecretBox sendBox;
   private SecretBox receiveBox;
   private long sendCounter;
   private long receiveCounter;
   private static final String INVALID_MESSAGE_AUTHENTICATION = new String("Invalid encrypted message authentication");
   private static final String HANDSHAKE_TIMEOUT = new String("Handshake timed out");
   private static final String COUNTER_EXHAUSTED = new String("Session counter exhausted");
   private static final String INVALID_BLAKE2B_PARAMETERS = new String("Invalid BLAKE2b parameters");
   private static final String KEY_DERIVATION_DOMAIN_TEXT = new String("rdkx-spl");
   private static final byte[] KEY_DERIVATION_DOMAIN = KEY_DERIVATION_DOMAIN_TEXT.getBytes(StandardCharsets.US_ASCII);
   private static final long[] BLAKE2B_IV = new long[]{
      7640891576956012808L,
      -4942790177534073029L,
      4354685564936845355L,
      -6534734903238641935L,
      5840696475078001361L,
      -7276294671716946913L,
      2270897969802886507L,
      6620516959819538809L
   };
   private static final long BLAKE2B_PARAMETER_PREFIX = 16842752L;
   private static final long BLAKE2B_BLOCK_BYTES_LONG = 128L;
   private static final long FINAL_BLOCK_MASK = -1L;
   private static final int[][] BLAKE2B_SIGMA = new int[][]{
      {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15},
      {14, 10, 4, 8, 9, 15, 13, 6, 1, 12, 0, 2, 11, 7, 5, 3},
      {11, 8, 12, 0, 5, 2, 15, 13, 10, 14, 3, 6, 7, 1, 9, 4},
      {7, 9, 3, 1, 13, 12, 11, 14, 2, 6, 5, 10, 4, 0, 15, 8},
      {9, 0, 5, 7, 2, 4, 10, 15, 14, 1, 11, 12, 6, 8, 3, 13},
      {2, 12, 6, 10, 0, 11, 8, 3, 4, 13, 7, 5, 15, 14, 1, 9},
      {12, 5, 1, 15, 14, 13, 4, 10, 0, 7, 6, 3, 9, 2, 8, 11},
      {13, 11, 7, 14, 12, 1, 3, 9, 5, 0, 15, 4, 8, 6, 2, 10},
      {6, 15, 14, 9, 11, 3, 0, 8, 12, 2, 13, 7, 1, 4, 10, 5},
      {10, 2, 8, 4, 7, 6, 1, 5, 15, 11, 9, 14, 3, 12, 13, 0},
      {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15},
      {14, 10, 4, 8, 9, 15, 13, 6, 1, 12, 0, 2, 11, 7, 5, 3}
   };
   private static final long IV0 = 7640891576956012808L;
   private static final long IV1 = -4942790177534073029L;
   private static final long IV2 = 4354685564936845355L;
   private static final long IV3 = -6534734903238641935L;
   private static final long IV4 = 5840696475078001361L;
   private static final long IV5 = -7276294671716946913L;
   private static final long IV6 = 2270897969802886507L;
   private static final long IV7 = 6620516959819538809L;

   void initializeEncryption(byte[] key, boolean initiator, byte[] firstPublicKey, byte[] secondPublicKey, int protocol, int version) throws IOException {
      if (version <= 0) {
         this.initializeLegacyEncryption(key);
      } else {
         if (version != 1) {
            throw new IOException("Unsupported key exchange version " + version);
         }

         if (key == null
            || key.length != 32
            || firstPublicKey == null
            || firstPublicKey.length != 32
            || secondPublicKey == null
            || secondPublicKey.length != 32) {
            throw new IOException(INVALID_KEY_TRANSCRIPT);
         }

         byte[] initiatorKey = deriveDirectionKey(key, 1, firstPublicKey, secondPublicKey, protocol, version);
         byte[] responderKey = deriveDirectionKey(key, 2, firstPublicKey, secondPublicKey, protocol, version);
         if (initiator) {
            this.sendBox = new SecretBox(initiatorKey);
            this.receiveBox = new SecretBox(responderKey);
         } else {
            this.sendBox = new SecretBox(responderKey);
            this.receiveBox = new SecretBox(initiatorKey);
         }

         this.sendCounter = this.receiveCounter = 0L;
      }
   }

   private static byte[] nonceForCounter(long counter) throws IOException {
      if (counter <= 0L) {
         throw new IOException(COUNTER_EXHAUSTED);
      } else {
         return ByteBuffer.allocate(24).order(ByteOrder.LITTLE_ENDIAN).putLong(counter).array();
      }
   }

   @Override
   public byte[] receive(int timeoutMillis) throws IOException {
      byte[] payload = RuDesktopWireCodec.Я(this.socket, timeoutMillis);
      if (payload != null && payload.length > 1 && this.receiveBox != null) {
         byte[] plaintext = this.receiveBox.open(payload, nonceForCounter(++this.receiveCounter));
         if (plaintext == null) {
            throw new IOException(INVALID_MESSAGE_AUTHENTICATION);
         } else {
            return plaintext;
         }
      } else {
         return payload;
      }
   }

   private static byte[] blake2b(byte[] key, byte[] message, int outputBytes) throws IOException {
      if (key != null && key.length <= 64 && outputBytes >= 1 && outputBytes <= 64) {
         long[] state = (long[])BLAKE2B_IV.clone();
         state[0] ^= 16842752L ^ (long)key.length << 8 ^ (long)outputBytes;
         byte[] input;
         if (key.length == 0) {
            input = message == null ? new byte[0] : message;
         } else {
            int messageLength = message == null ? 0 : message.length;
            input = new byte[128 + messageLength];
            System.arraycopy(key, 0, input, 0, key.length);
            if (messageLength != 0) {
               System.arraycopy(message, 0, input, 128, messageLength);
            }
         }

         long processedBytes = 0L;
         short offset = 0;
         if (input.length == 0) {
            compress(state, new byte[128], 0L, true);
         } else {
            while (offset + 128 < input.length) {
               processedBytes += 128L;
               compress(state, Arrays.copyOfRange(input, offset, offset + 128), processedBytes, false);
               offset = (short)(offset + 128);
            }

            int remaining = input.length - offset;
            byte[] block = new byte[128];
            System.arraycopy(input, offset, block, 0, remaining);
            processedBytes += (long)remaining;
            compress(state, block, processedBytes, true);
         }

         ByteBuffer digest = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);

         for (long word : state) {
            digest.putLong(word);
         }

         return Arrays.copyOf(digest.array(), outputBytes);
      } else {
         throw new IOException(INVALID_BLAKE2B_PARAMETERS);
      }
   }

   synchronized void sendEmptyFrame() throws IOException {
      this.socket.getOutputStream().write(RuDesktopWireCodec.method_42f__byteArray1(RuDesktopWireCodec.Щ));
   }

   void initializeLegacyEncryption(byte[] key) throws IOException {
      if (key != null && key.length == 32) {
         this.sendBox = new SecretBox(key);
         this.receiveBox = new SecretBox(key);
         this.sendCounter = this.receiveCounter = 0L;
      } else {
         throw new IOException(INVALID_SESSION_KEY);
      }
   }

   @Override
   public synchronized void send(byte[] payload) throws IOException {
      byte[] ciphertext = this.sendBox == null ? payload : this.sendBox.box(payload, nonceForCounter(++this.sendCounter));
      if (ciphertext == null) {
         throw new IOException(ENCRYPTION_FAILED);
      } else {
         this.socket.getOutputStream().write(RuDesktopWireCodec.method_42f__byteArray1(ciphertext));
      }
   }

   SecretBoxMessageTransport(Socket socket) {
      this.socket = socket;
   }

   private static void mix(long[] state, int a, int b, int c, int d, long x, long y) {
      state[a] = state[a] + state[b] + x;
      state[d] = Long.rotateRight(state[d] ^ state[a], 32);
      state[c] += state[d];
      state[b] = Long.rotateRight(state[b] ^ state[c], 24);
      state[a] = state[a] + state[b] + y;
      state[d] = Long.rotateRight(state[d] ^ state[a], 16);
      state[c] += state[d];
      state[b] = Long.rotateRight(state[b] ^ state[c], 63);
   }

   private static void compress(long[] state, byte[] block, long processedBytes, boolean lastBlock) {
      long[] words = new long[16];
      ByteBuffer input = ByteBuffer.wrap(block).order(ByteOrder.LITTLE_ENDIAN);

      for (int wordIndex = 0; wordIndex < 16; wordIndex++) {
         words[wordIndex] = input.getLong();
      }

      long[] work = new long[16];
      System.arraycopy(state, 0, work, 0, 8);
      System.arraycopy(BLAKE2B_IV, 0, work, 8, 8);
      work[12] ^= processedBytes;
      if (lastBlock) {
         work[14] = ~work[14];
      }

      for (int round = 0; round < 12; round++) {
         int[] schedule = BLAKE2B_SIGMA[round];
         mix(work, 0, 4, 8, 12, words[schedule[0]], words[schedule[1]]);
         mix(work, 1, 5, 9, 13, words[schedule[2]], words[schedule[3]]);
         mix(work, 2, 6, 10, 14, words[schedule[4]], words[schedule[5]]);
         mix(work, 3, 7, 11, 15, words[schedule[6]], words[schedule[7]]);
         mix(work, 0, 5, 10, 15, words[schedule[8]], words[schedule[9]]);
         mix(work, 1, 6, 11, 12, words[schedule[10]], words[schedule[11]]);
         mix(work, 2, 7, 8, 13, words[schedule[12]], words[schedule[13]]);
         mix(work, 3, 4, 9, 14, words[schedule[14]], words[schedule[15]]);
      }

      for (int index = 0; index < 8; index++) {
         state[index] ^= work[index] ^ work[index + 8];
      }
   }

   byte[] receiveHandshake() throws IOException {
      byte[] message = this.receive(8000);
      if (message == null) {
         throw new SocketTimeoutException(HANDSHAKE_TIMEOUT);
      } else {
         return message;
      }
   }

   static byte[] deriveDirectionKey(byte[] key, int direction, byte[] firstPublicKey, byte[] secondPublicKey, int protocol, int version) throws IOException {
      ByteBuffer transcript = ByteBuffer.allocate(KEY_DERIVATION_DOMAIN.length + 1 + 4 + 4 + firstPublicKey.length + secondPublicKey.length)
         .order(ByteOrder.LITTLE_ENDIAN);
      transcript.put(KEY_DERIVATION_DOMAIN);
      transcript.put((byte)direction);
      transcript.putInt(protocol);
      transcript.putInt(version);
      transcript.put(firstPublicKey);
      transcript.put(secondPublicKey);
      return blake2b(key, transcript.array(), 32);
   }
}
