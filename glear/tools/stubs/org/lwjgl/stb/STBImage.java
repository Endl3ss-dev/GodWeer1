package org.lwjgl.stb;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;

/**
 * Compile-only stub of {@code org.lwjgl.stb.STBImage}.
 *
 * <p>See {@code tools/stubs/org/lwjgl/glfw/GLFW.java} for why these stubs
 * exist. The real artifact ships with Minecraft's LWJGL dependency.</p>
 */
public final class STBImage {
    private STBImage() {
    }

    /**
     * Matches the LWJGL 3.3.x overload used by Minecraft's {@code NativeImage}:
     * {@code ByteBuffer stbi_load_from_memory(ByteBuffer, IntBuffer, IntBuffer, IntBuffer, int)}.
     */
    public static native ByteBuffer stbi_load_from_memory(ByteBuffer buffer, IntBuffer width, IntBuffer height, IntBuffer channels, int desired_channels);

    public static native ByteBuffer stbi_load_from_memory(ByteBuffer buffer, int len, IntBuffer width, IntBuffer height, IntBuffer channels, int desired_channels);

    public static native void stbi_image_free(ByteBuffer retval);

    public static native String stbi_failure_reason();
}
