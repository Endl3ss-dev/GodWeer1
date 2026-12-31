package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HashMap;
import java.util.Locale;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
public final class WebSocketMessageTransport implements AutoCloseable, BinaryMessageTransport {
   private static final String TLS_HANDSHAKE_PHASE = new String("TLS handshake");
   private final Socket socket;
   private ByteArrayOutputStream fragments;
   private static final String ENDPOINT_IDENTIFICATION_ALGORITHM = new String("HTTPS");
   private static final String HTTP_UPGRADE_PHASE = new String("HTTP upgrade");
   private static final String HEADERS_TOO_LARGE = new String("WebSocket headers too large");
   private static final int HTTP_HEADER_TERMINATOR = 218762506;
   private static final String UPGRADE_CLOSED = new String("WebSocket upgrade closed");
   private static final String HEADER_LINE_SEPARATOR = new String("\r\n");
   private static final String SWITCHING_PROTOCOLS_PREFIX = new String("HTTP/1.1 101 ");
   private static final String ACCEPT_DIGEST_ALGORITHM = new String("SHA-1");
   private static final String ACCEPT_HEADER = new String("sec-websocket-accept");
   private static final String WEBSOCKET_UPGRADE_VALUE = new String("websocket");
   private static final String UPGRADE_HEADER = new String("upgrade");
   private static final String CONNECTION_HEADER = new String("connection");
   private static final String UPGRADE_CONNECTION_TOKEN = new String("upgrade");
   private static final String INVALID_UPGRADE = new String("Invalid WebSocket upgrade response");
   private static final String OUTBOUND_MESSAGE_TOO_LARGE = new String("WebSocket message too large");
   private static final int MAX_OUTBOUND_MESSAGE_BYTES = 1048576;
   private static final String CONNECTION_CLOSED = new String("WebSocket closed");
   private static final int MAX_SHORT_PAYLOAD_BYTES = 65535;
   private static final String INVALID_SERVER_FRAME = new String("Invalid server WebSocket frame");
   private static final long FRAME_TIMEOUT_NANOS = 8000000000L;
   private static final String FRAME_LIMIT = new String("WebSocket frame limit");
   private static final long EXTENDED_LENGTH_THRESHOLD = 126L;
   private static final long SHORT_LENGTH_MARKER = 126L;
   private static final long MAX_FRAME_BYTES = 1048576L;
   private static final long MAX_CONTROL_PAYLOAD_BYTES = 125L;
   private static final String PEER_CLOSED = new String("WebSocket peer closed");
   private static final String INTERLEAVED_MESSAGE = new String("Interleaved WebSocket message");
   private static final String EXPECTED_BINARY_MESSAGE = new String("Expected binary WebSocket message");
   private static final String MESSAGE_LIMIT = new String("WebSocket message limit");
   private static final int MAX_ASSEMBLED_MESSAGE_BYTES = 1048576;
   private static final String FRAME_DEADLINE = new String("WebSocket frame deadline");
   private static final String TRUNCATED_FRAME = new String("Truncated WebSocket frame");
   private static final long NANOS_PER_MILLI = 1000000L;
   private static final SecureRandom RANDOM = new SecureRandom();

   private synchronized void sendFrame(int opcode, byte[] payload) throws IOException {
      if (payload.length > 1048576) {
         throw new IOException(OUTBOUND_MESSAGE_TOO_LARGE);
      } else {
         ByteArrayOutputStream frame = new ByteArrayOutputStream();
         frame.write(128 | opcode);
         if (payload.length < 126) {
            frame.write(128 | payload.length);
         } else if (payload.length <= 65535) {
            frame.write(254);
            frame.write(payload.length >>> 8);
            frame.write(payload.length);
         } else {
            frame.write(255);

            for (int sx = 7; sx >= 0; sx--) {
               frame.write((int)((long)payload.length >>> sx * 8));
            }
         }

         byte[] sx = new byte[4];
         RANDOM.nextBytes(sx);
         frame.writeBytes(sx);

         for (int index = 0; index < payload.length; index++) {
            frame.write(payload[index] ^ sx[index % 4]);
         }

         this.socket.getOutputStream().write(frame.toByteArray());
      }
   }

   @Override
   public byte[] receive(int timeoutMillis) throws IOException {
      while (true) {
         this.socket.setSoTimeout(timeoutMillis);

         int firstByte;
         try {
            firstByte = this.socket.getInputStream().read();
         } catch (SocketTimeoutException var15) {
            return null;
         }

         if (firstByte < 0) {
            throw new EOFException(CONNECTION_CLOSED);
         }

         long deadlineNanos = System.nanoTime() + 8000000000L;
         int secondByte = this.readExact(1, deadlineNanos)[0] & 255;
         if ((firstByte & 112) == 0 && (secondByte & 128) == 0) {
            int opcode = firstByte & 15;
            boolean finished = (firstByte & 128) != 0;
            long payloadLength = (long)(secondByte & 127);
            if (payloadLength >= 126L) {
               byte[] lengthBytes = this.readExact(payloadLength == 126L ? 2 : 8, deadlineNanos);
               payloadLength = 0L;

               for (byte lengthByte : lengthBytes) {
                  payloadLength = payloadLength << 8 | (long)(lengthByte & 255);
               }
            }

            if (payloadLength >= 0L && payloadLength <= 1048576L && (opcode < 8 || finished && payloadLength <= 125L)) {
               byte[] payload = this.readExact((int)payloadLength, deadlineNanos);
               if (opcode == 8) {
                  throw new EOFException(PEER_CLOSED);
               }

               if (opcode == 9) {
                  this.sendFrame(10, payload);
                  continue;
               }

               if (opcode == 10) {
                  continue;
               }

               if (opcode == 2) {
                  if (this.fragments != null) {
                     throw new IOException(INTERLEAVED_MESSAGE);
                  }

                  if (finished) {
                     return payload;
                  }

                  this.fragments = new ByteArrayOutputStream();
               } else if (opcode != 0 || this.fragments == null) {
                  throw new IOException(EXPECTED_BINARY_MESSAGE);
               }

               if (this.fragments.size() + payload.length > 1048576) {
                  throw new IOException(MESSAGE_LIMIT);
               }

               this.fragments.writeBytes(payload);
               if (!finished) {
                  continue;
               }

               byte[] message = this.fragments.toByteArray();
               this.fragments = null;
               return message;
            }

            throw new IOException(FRAME_LIMIT);
         }

         throw new IOException(INVALID_SERVER_FRAME);
      }
   }

   private byte[] readExact(int length, long deadlineNanos) throws IOException {
      byte[] bytes = new byte[length];
      int offset = 0;

      while (offset < length) {
         long remainingNanos = deadlineNanos - System.nanoTime();
         if (remainingNanos <= 0L) {
            throw new SocketTimeoutException(FRAME_DEADLINE);
         }

         this.socket.setSoTimeout((int)Math.max(1L, remainingNanos / 1000000L));
         int count = this.socket.getInputStream().read(bytes, offset, length - offset);
         if (count < 0) {
            throw new EOFException(TRUNCATED_FRAME);
         }

         offset += count;
      }

      return bytes;
   }

   @Override
   public void close() throws IOException {
      this.socket.close();
   }

   WebSocketMessageTransport(Socket socket) {
      this.socket = socket;
   }

   @Override
   public void send(byte[] payload) throws IOException {
      this.sendFrame(2, payload);
   }

   static WebSocketMessageTransport upgradeTls(Socket socket, String host, int port, SSLContext context) throws Exception {
      SSLSocket tlsSocket = (SSLSocket)context.getSocketFactory().createSocket(socket, host, port, true);
      String phase = TLS_HANDSHAKE_PHASE;

      try {
         SSLParameters parameters = tlsSocket.getSSLParameters();
         parameters.setEndpointIdentificationAlgorithm(ENDPOINT_IDENTIFICATION_ALGORITHM);
         tlsSocket.setSSLParameters(parameters);
         tlsSocket.setSoTimeout(8000);
         tlsSocket.startHandshake();
         phase = HTTP_UPGRADE_PHASE;
         byte[] nonce = new byte[16];
         RANDOM.nextBytes(nonce);
         String key = Base64.getEncoder().encodeToString(nonce);
         String request = "GET /v1/ HTTP/1.1\r\nHost: "
            + host
            + ":"
            + port
            + "\r\nUpgrade: websocket\r\nConnection: Upgrade\r\nSec-WebSocket-Version: 13\r\nSec-WebSocket-Key: "
            + key
            + "\r\n\r\n";
         tlsSocket.getOutputStream().write(request.getBytes(StandardCharsets.US_ASCII));
         ByteArrayOutputStream response = new ByteArrayOutputStream();
         int terminator = 0;

         while (terminator != 218762506) {
            if (response.size() >= 16384) {
               throw new IOException(HEADERS_TOO_LARGE);
            }

            int nextByte = tlsSocket.getInputStream().read();
            if (nextByte < 0) {
               throw new EOFException(UPGRADE_CLOSED);
            }

            response.write(nextByte);
            terminator = terminator << 8 | nextByte;
         }

         String[] lines = response.toString(StandardCharsets.US_ASCII).split(HEADER_LINE_SEPARATOR);
         if (!lines[0].startsWith(SWITCHING_PROTOCOLS_PREFIX)) {
            throw new IOException("WebSocket upgrade: " + lines[0]);
         } else {
            HashMap<String, String> headers = new HashMap<>();

            for (int lineIndex = 1; lineIndex < lines.length; lineIndex++) {
               int separatorIndex = lines[lineIndex].indexOf(58);
               if (separatorIndex > 0) {
                  headers.put(lines[lineIndex].substring(0, separatorIndex).toLowerCase(Locale.ROOT), lines[lineIndex].substring(separatorIndex + 1).trim());
               }
            }

            String expectedAccept = Base64.getEncoder()
               .encodeToString(
                  MessageDigest.getInstance(ACCEPT_DIGEST_ALGORITHM).digest((key + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").getBytes(StandardCharsets.US_ASCII))
               );
            if (expectedAccept.equals(headers.get(ACCEPT_HEADER))
               && WEBSOCKET_UPGRADE_VALUE.equalsIgnoreCase(headers.get(UPGRADE_HEADER))
               && headers.getOrDefault(CONNECTION_HEADER, "").toLowerCase(Locale.ROOT).contains(UPGRADE_CONNECTION_TOKEN)) {
               return new WebSocketMessageTransport(tlsSocket);
            } else {
               throw new IOException(INVALID_UPGRADE);
            }
         }
      } catch (Exception var16) {
         tlsSocket.close();
         throw new IOException(host + ": " + phase + ": " + var16.getMessage(), var16);
      }
   }
}
