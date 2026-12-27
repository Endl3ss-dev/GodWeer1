#!/usr/bin/env python3
"""Run extracted production palette math with JDK 25; no Minecraft/GPU required."""
import os
from pathlib import Path
import re
import subprocess
import tempfile

ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / "src/main/java/sg/ec/render/FogAtmosphereModule.java"
JAVA = Path(os.environ.get("JAVA_HOME", "/opt/jdk/25")) / "bin"


def method(source, name):
    match = re.search(r"   private static [^\n]+\b" + name + r"\(", source)
    if match is None:
        raise ValueError(f"Production method not found: {name}")
    start = source.index("{", match.start())
    depth = 1
    end = start + 1
    while depth:
        depth += (source[end] == "{") - (source[end] == "}")
        end += 1
    return source[match.start():end]


HARNESS = r"""
import java.lang.management.ManagementFactory;
import java.util.Random;

class FogPaletteHarness {
    static volatile float sink;
    static final float[][] inputs = new float[2048][7];
    static {
        Random random = new Random(0xF0625);
        float[] blends = {0, 0.14f, 0.28f, 0.3f, 0.35f, 0.42f, 0.45f, 1};
        float[] edges = {0, -0.0f, 0.04045f, Math.nextDown(0.04045f),
                         Math.nextUp(0.04045f), 0.0031308f, 1};
        for (int i = 0; i < inputs.length; i++) {
            for (int c = 0; c < 6; c++)
                inputs[i][c] = i < edges.length * edges.length
                    ? edges[(i + c) % edges.length] : random.nextFloat();
            inputs[i][6] = blends[i % blends.length];
        }
    }
    static void reference(float[] p, int o, float r, float g, float b,
                          float tr, float tg, float tb, float blend) {
        float l = (float)Math.cbrt((double)(0.41222146f * s(r) + 0.53633255f * s(g) + 0.051445995f * s(b)));
        float m = (float)Math.cbrt((double)(0.2119035f * s(r) + 0.6806995f * s(g) + 0.10739696f * s(b)));
        float z = (float)Math.cbrt((double)(0.08830246f * s(r) + 0.28171885f * s(g) + 0.6299787f * s(b)));
        float tl = (float)Math.cbrt((double)(0.41222146f * s(tr) + 0.53633255f * s(tg) + 0.051445995f * s(tb)));
        float tm = (float)Math.cbrt((double)(0.2119035f * s(tr) + 0.6806995f * s(tg) + 0.10739696f * s(tb)));
        float tz = (float)Math.cbrt((double)(0.08830246f * s(tr) + 0.28171885f * s(tg) + 0.6299787f * s(tb)));
        l = l + Math.clamp(blend, 0, 1) * (tl - l);
        m = m + Math.clamp(blend, 0, 1) * (tm - m);
        z = z + Math.clamp(blend, 0, 1) * (tz - z);
        l = l * l * l; m = m * m * m; z = z * z * z;
        p[o] = linear(4.0767417f * l - 3.3077116f * m + 0.23096994f * z);
        p[o+1] = linear(-1.268438f * l + 2.6097574f * m - 0.34131938f * z);
        p[o+2] = linear(-0.0041960864f * l - 0.7034186f * m + 1.7076147f * z);
    }
    static float s(float v) {
        return v <= 0.04045f ? v / 12.92f : (float)Math.pow((double)((v + 0.055f) / 1.055f), 2.4);
    }
    static float linear(float v) {
        v = Math.clamp(v, 0, 1);
        return v <= 0.0031308f ? v * 12.92f : (float)(1.055 * Math.pow((double)v, 0.4166666666666667) - 0.055);
    }
    static float run(int iterations) {
        float[] p = new float[18];
        float sum = 0;
        for (int i = 0; i < iterations; i++) {
            float[] c = inputs[i & (inputs.length - 1)];
            FogPaletteProduction.evaluate(p, (i % 6) * 3, c);
            sum += p[(i % 6) * 3];
        }
        return sum;
    }
    public static void main(String[] args) {
        float[] expected = new float[18], actual = new float[18];
        long checks = 0;
        for (float[] c : inputs) for (int offset = 0; offset < 18; offset += 3) {
            java.util.Arrays.fill(expected, -7f);
            java.util.Arrays.fill(actual, -7f);
            reference(expected, offset, c[0], c[1], c[2], c[3], c[4], c[5], c[6]);
            FogPaletteProduction.evaluate(actual, offset, c);
            for (int i = 0; i < 18; i++) {
                if (Float.floatToRawIntBits(expected[i]) != Float.floatToRawIntBits(actual[i]))
                    throw new AssertionError("Palette bits differ at offset " + offset + ", channel " + i);
                checks++;
            }
        }
        for (int i = 0; i < 5; i++) sink = run(200_000);
        var bean = (com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean();
        long thread = Thread.currentThread().threadId();
        for (int sample = 0; sample < 5; sample++) {
            long bytes = bean.getThreadAllocatedBytes(thread), start = System.nanoTime();
            sink = run(500_000);
            long elapsed = System.nanoTime() - start;
            long allocated = bean.getThreadAllocatedBytes(thread) - bytes;
            System.out.printf("sample %d: %.1f ns/mix, %.5f B/mix%n", sample, elapsed / 500_000.0, allocated / 500_000.0);
        }
        System.out.println("PASS: " + checks + " raw-float comparisons, six palette offsets; checksum=" + sink);
    }
}
"""


def main():
    source = SOURCE.read_text()
    methods = "\n".join(method(source, name) for name in
                        ("srgbToLinear", "linearToSrgb", "clampUnit", "writeMixedPaletteColor"))
    # Only Minecraft dependencies in these extracted methods: float clamp and lerp.
    wrapper = """class FogPaletteProduction {
    static class Mth {
        static float clamp(float v, float min, float max) { return Math.min(Math.max(v, min), max); }
        static float lerp(float delta, float start, float end) { return start + delta * (end - start); }
    }
    static void evaluate(float[] p, int o, float[] c) {
        writeMixedPaletteColor(p, o, c[0], c[1], c[2], c[3], c[4], c[5], c[6]);
    }
    """ + methods + "\n}"
    with tempfile.TemporaryDirectory(prefix="fog-palette-", dir=ROOT) as temporary:
        directory = Path(temporary)
        (directory / "FogPaletteProduction.java").write_text(wrapper)
        (directory / "FogPaletteHarness.java").write_text(HARNESS)
        subprocess.run([str(JAVA / "javac"), "-d", temporary,
                        str(directory / "FogPaletteProduction.java"),
                        str(directory / "FogPaletteHarness.java")], check=True)
        bytecode = subprocess.check_output([str(JAVA / "javap"), "-classpath", temporary,
                                           "-c", "-private", "FogPaletteProduction"], text=True)
        print("sRGB conversion call sites per mix:",
              len(re.findall(r"invokestatic.*Method srgbToLinear:", bytecode)), flush=True)
        subprocess.run([str(JAVA / "java"), "-cp", temporary, "FogPaletteHarness"], check=True)


if __name__ == "__main__":
    main()
