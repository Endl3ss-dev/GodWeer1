package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

public final class RgbaPngEncoder {
   private static final String CONSTRUCTOR_MESSAGE = new String("This is a utility class and cannot be instantiated");
   private static final byte[] PNG_SIGNATURE = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
   private static final byte[] IHDR_TYPE = new byte[]{73, 72, 68, 82};
   private static final byte[] IDAT_TYPE = new byte[]{73, 68, 65, 84};
   private static final int BIT_DEPTH = 8;
   private static final int COMPRESSION_METHOD = 0;
   private static final int FILTER_METHOD = 0;
   private static final String ъЬ = null;
   private static final byte[] IEND_TYPE = new byte[]{73, 69, 78, 68};

   private static byte[] deflate(byte[] bytes) {
      Deflater deflater = new Deflater(1);

      byte[] var4;
      try {
         deflater.setInput(bytes);
         deflater.finish();
         ByteArrayOutputStream output = new ByteArrayOutputStream(bytes.length / 2 + 64);
         byte[] buffer = new byte[8192];

         while (!deflater.finished()) {
            output.write(buffer, 0, deflater.deflate(buffer));
         }

         var4 = output.toByteArray();
      } finally {
         deflater.end();
      }

      return var4;
   }

   public static byte[] encode(ByteBuffer rgba, int width, int height) {
      byte[] scanlines = new byte[height * (1 + width * 4)];

      for (int row = 0; row < height; row++) {
         int offset = row * (1 + width * 4) + 1;

         for (int byteIndex = 0; byteIndex < width * 4; byteIndex++) {
            scanlines[offset + byteIndex] = rgba.get(row * width * 4 + byteIndex);
         }
      }

      ByteArrayOutputStream output = new ByteArrayOutputStream(scanlines.length / 2 + 128);
      output.writeBytes(PNG_SIGNATURE);
      writeChunk(output, IHDR_TYPE, header(width, height));
      writeChunk(output, IDAT_TYPE, deflate(scanlines));
      writeChunk(output, IEND_TYPE, new byte[0]);
      return output.toByteArray();
   }

   private static void writeChunk(ByteArrayOutputStream output, byte[] type, byte[] data) {
      byte[] lengthBytes = new byte[4];
      putIntBigEndian(lengthBytes, 0, data.length);
      output.writeBytes(lengthBytes);
      output.writeBytes(type);
      output.writeBytes(data);
      CRC32 crc = new CRC32();
      crc.update(type);
      crc.update(data);
      byte[] checksumBytes = new byte[4];
      putIntBigEndian(checksumBytes, 0, (int)crc.getValue());
      output.writeBytes(checksumBytes);
   }

   private RgbaPngEncoder() {
      throw new UnsupportedOperationException(CONSTRUCTOR_MESSAGE);
   }

   private static void putIntBigEndian(byte[] bytes, int offset, int value) {
      bytes[offset] = (byte)(value >>> 24);
      bytes[offset + 1] = (byte)(value >>> 16);
      bytes[offset + 2] = (byte)(value >>> 8);
      bytes[offset + 3] = (byte)value;
   }

   private static byte[] header(int width, int height) {
      byte[] bytes = new byte[13];
      putIntBigEndian(bytes, 0, width);
      putIntBigEndian(bytes, 4, height);
      bytes[8] = 8;
      bytes[9] = 6;
      return bytes;
   }
}
