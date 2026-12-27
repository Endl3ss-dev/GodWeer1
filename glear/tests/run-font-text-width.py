#!/usr/bin/env python3
"""Compile production text/width methods against CPU-only recording GPU adapters.

No downloads. Uses the Minecraft fastutil jar in the Gradle cache (or FASTUTIL_JAR).
Run with JAVA_HOME pointing to JDK 25.
--record prints the trace instead of checking it (for base/head comparison).
"""
import json
import os
from pathlib import Path
import re
import subprocess
import sys
import tempfile

ROOT = Path(__file__).resolve().parents[1]
JAVA = Path(os.environ.get("JAVA_HOME", "/opt/jdk/25")) / "bin"
SOURCE = ROOT / "src/main/java/sg/ec"
table = SOURCE / "GlyphTable.java"


def method(file, signature):
    text = (SOURCE / file).read_text()
    start = text.index(signature)
    brace = text.index("{", start)
    depth = 1
    end = brace + 1
    while depth:
        depth += (text[end] == "{") - (text[end] == "}")
        end += 1
    return text[start:end]


draw = method("FontTextRenderer.java", "public void 衣(SdfFont var1, String var2, float var3, float var4, float var5, int var6, float var7, float var8, float var9)")
width = method("SdfFontRenderer.java", "public float getWidth(String text, float size, float spacing, float advanceScale)")
width = width.replace("{", "{ widthCalls++;", 1)
clip = method("GuiRenderSupport.java", "default boolean isClipped(").replace("default ", "public ", 1)
normalize = method("ColorUtils.java", "public static Vector4f normalizedArgb(")
alpha = method("ColorUtils.java", "public static int alpha(")
component_draw = method("FontTextRenderer.java", "public void 衣(SdfFont var1, Component var2,")
condition = component_draw.split("if (", 1)[1].split(") {", 1)[0]
aliases = (SOURCE / "FontGlyphAliases.java").read_text()
aliases = re.sub(r"(?m)^(package|import) .*;\n", "", aliases)
aliases = aliases.replace("public class FontGlyphAliases", "static class FontGlyphAliases")
font = json.loads((ROOT / "src/main/resources/assets/dimasik/fonts/medium.json").read_text())
data = "\n".join(f"glyphs.put({g['unicode']}, new SdfGlyph({g['advance']}F));" for g in font["glyphs"])
data += "\n" + "\n".join(
    f"kernings.computeIfAbsent({k['unicode1']}, key -> new HashMap<>()).put({k['unicode2']}, {k['advance']}F);"
    for k in font.get("kerning", [])
)
data += "\nkernings.computeIfAbsent(75, key -> new HashMap<>()).put(101, -0.085F);"

support = r"""
package sg.ec;
import java.util.*;
import java.util.Map.Entry;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;
import java.lang.management.ManagementFactory;
import java.util.function.Supplier;

public class FontTextWidthHarness {
 static boolean recording = true;
 static final StringBuilder trace = new StringBuilder();
 static long widthCalls;
 static volatile long sink;
 static void record(Object... args) {
   if (recording) trace.append(Arrays.toString(args)).append('\n');
 }
 final Object ЗШ = new Object();
 static final String сщА="fontPass", сщШ="Sampler0", сщр="Params", сщГ="Scissors";
 final Encoder П = new Encoder();
 static final Game MC = new Game();
 DRAW
 CLIP
 static int flattened;
 record Styled(String value) {
   String getString() { flattened++; return value; }
 }
 boolean componentGuard(SdfFont var1, Styled var2, float var3, float var4, float var5, int var6) {
   return CONDITION;
 }
 public GpuBufferSlice uploadScissor(Vector4f b, MemoryStack s) {
   record("scissor", b.x, b.y, b.z, b.w);
   return new GpuBufferSlice();
 }
 public void drawMesh(BufferBuilder b, RenderPass p, Object pipeline) { record("mesh"); }
 static final class Vector4f {
   float x,y,z,w;
   Vector4f(float x,float y,float z,float w) { this.x=x;this.y=y;this.z=z;this.w=w; }
 }
 static final class ColorUtils {
   NORMALIZE
   ALPHA
   static int opaqueRgb(int r,int g,int b) { return 0xff000000 | r<<16 | g<<8 | b; }
 }
 static final class GuiRenderContext {
   static boolean enabled;
   static final Vector4f bounds=new Vector4f(-10,-10,500,500);
   static Vector4f getScissor() { return bounds; }
   static boolean isScissorEnabled() { return enabled; }
 }
 static final class SdfGlyph {
   final float advance;
   SdfGlyph(float advance) { this.advance=advance; }
   float getAdvance(float size) { return advance*size; }
 }
 static final class SdfFont {
   final SdfFontRenderer renderer=new SdfFontRenderer();
   SdfFontRenderer getRenderer() { return renderer; }
 }
 static final class SdfFontRenderer {
   final Map<Integer,SdfGlyph> glyphs=new HashMap<>();
   final Map<Integer,Map<Integer,Float>> kernings=new HashMap<>();
   SdfFontRenderer() { DATA }
   WIDTH
   float getWidth(String value,float size,float spacing) { return getWidth(value,size,spacing,1f); }
   void render(BufferBuilder b,String text,float size,float spacing,float extra,float x,float y,int color) {
     record("render",text,size,spacing,extra,x,y,color);
   }
   SdfFontRenderer getAtlas() { return this; }
   float getDistanceRange() { return 10; }
   SdfFontRenderer getMetrics() { return this; }
   float getBaselineOffset() { return 0.75F; }
   SdfFontRenderer getTexture() { return this; }
   Object getTextureView() { return null; }
 }
 static final class PrimitiveTopology { static final Object QUADS=null; }
 static final class DefaultVertexFormat { static final Object POSITION_TEX_COLOR=null; }
 static final class FilterMode { static final Object LINEAR=null; }
 static final class BufferBuilder {}
 static final class ManagedVertexBuffer {
   static final ManagedVertexBuffer INSTANCE=new ManagedVertexBuffer();
   static ManagedVertexBuffer shared() { return INSTANCE; }
   BufferBuilder begin(Object a,Object b) { record("begin"); return new BufferBuilder(); }
 }
 static final class RenderPass {
   void bindTexture(String a,Object b,Object c) { record("texture",a); }
   void setUniform(String name,GpuBufferSlice b) { record("uniform",name); }
   void close() { record("close"); }
 }
 static final class Encoder {
   RenderPass createRenderPass(Supplier<String> name,Object target,Optional<?> clear) {
     record("pass",name.get()); return new RenderPass();
   }
 }
 static final class Game {
   final Game gameRenderer=this;
   Game mainRenderTarget() { return this; }
   Object getColorTextureView() { return null; }
 }
 static final class RenderSystem {
   static void bindDefaultUniforms(RenderPass p) { record("default uniforms"); }
   static RenderSystem getSamplerCache() { return new RenderSystem(); }
   Object getClampToEdge(Object filter) { return null; }
 }
 static final class MemoryStack implements AutoCloseable {
   static MemoryStack stackPush() { record("stack push"); return new MemoryStack(); }
   public void close() { record("stack close"); }
 }
 static final class Std140Builder {
   static Std140Builder onStack(MemoryStack s,int bytes) { record("bytes",bytes); return new Std140Builder(); }
   Std140Builder putFloat(float f) { record("float",f); return this; }
   ByteBuffer get() { return null; }
 }
 static final class GpuBufferSlice {}
 static final class GpuStaging {
   static GpuBufferSlice uploadUniforms(ByteBuffer b) { record("upload"); return new GpuBufferSlice(); }
 }
 ALIASES
 static final String[] TEXTS={
   null,"","FPS: 144","Координаты: -123 64 456","速度 日本語 中文","§aЗелёный §rтекст",
   "Ke AV To","ꔀ PLAYER ꔄ HERO ★","ᴀʙᴄ","emoji 😃 missing \uFFFF","§","§zA",
   "Длинная строка уведомления ".repeat(10)
 };
 static void cases(FontTextWidthHarness h,SdfFont font) {
   float[] sizes={-2,0,0.1F,12,16,Float.NaN,Float.POSITIVE_INFINITY};
   int[] colors={0,0x00ffffff,0x01010203,0x7fabcdef,0xff123456};
   for(boolean enabled:new boolean[]{false,true}) {
     GuiRenderContext.enabled=enabled;
     for(float x:new float[]{-500,0,490,Float.NaN}) for(String text:TEXTS)
       for(float size:sizes) for(int color:colors) {
         record("case",enabled,x,text,size,color);
         h.衣(font,text,x,3,size,color,0.1F,0.5F,0.95F);
       }
   }
 }
 static void bench(FontTextWidthHarness h,SdfFont font,int count) {
   for(int i=0;i<count;i++) h.衣(font,TEXTS[2+i% (TEXTS.length-2)],5,7,12,0xffabcdef,0,0.5F,1);
   sink=widthCalls;
 }
 static void testComponents(FontTextWidthHarness h, SdfFont font) {
   for (boolean scissor : new boolean[]{false,true}) {
     GuiRenderContext.enabled=scissor;
     for (int a=0;a<256;a++) for(float x:new float[]{-300,2,495,Float.NaN}) {
       String text="§eПроверка Ke ꔀ";
       int color=(a<<24)|0x123456;
       boolean expected=!h.isClipped(x,3,font.getRenderer().getWidth(text,15,0),15*1.25f)
         || ColorUtils.normalizedArgb(color).w!=0f;
       if (h.componentGuard(font,new Styled(text),x,3,15,color)!=expected) throw new AssertionError("styled guard");
     }
   }
   System.out.println("component guards=2048 getString calls="+flattened);
 }
 public static void main(String[] args) throws Exception {
   FontTextWidthHarness h=new FontTextWidthHarness();
   SdfFont font=new SdfFont();
   cases(h,font);
   String digest=HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(trace.toString().getBytes(StandardCharsets.UTF_8)));
   System.out.println("trace_sha256="+digest+" width_calls="+widthCalls);
   if(args.length==0) {
     if(!digest.equals("5a61c8a84a5e6882aa73a0b5e5e830f016ac40c4ab5e8663c5dce8757170bf10"))
       throw new AssertionError("render trace changed: "+digest);
     if(widthCalls!=EXPECTED_CALLS) throw new AssertionError("width traversal count: "+widthCalls);
   }
   testComponents(h,font);
   if (args.length==0 && flattened!=8) throw new AssertionError("unexpected component flattening");
   recording=false;
   GuiRenderContext.enabled=false;
   for(int i=0;i<5;i++) bench(h,font,20000);
   com.sun.management.ThreadMXBean bean=(com.sun.management.ThreadMXBean)ManagementFactory.getThreadMXBean();
   bean.setThreadAllocatedMemoryEnabled(true);
   long tid=Thread.currentThread().threadId();
   for(int i=0;i<5;i++) {
     widthCalls=0;
     long bytes=bean.getThreadAllocatedBytes(tid), start=System.nanoTime();
     bench(h,font,50000);
     long elapsed=System.nanoTime()-start, allocated=bean.getThreadAllocatedBytes(tid)-bytes;
     System.out.printf(Locale.ROOT,"sample ns/draw=%.1f bytes/draw=%.1f width_calls=%d%n",elapsed/50000.0,allocated/50000.0,widthCalls);
   }
 }
}
"""
cp = []
sources = []
if table.exists():
    cache = Path(os.environ.get("GRADLE_USER_HOME", Path.home()/".gradle"))
    jars = sorted((cache/"caches/modules-2/files-2.1/it.unimi.dsi/fastutil").glob("*/*/fastutil-[0-9]*.jar"))
    fastutil = os.environ.get("FASTUTIL_JAR", str(jars[-1]) if jars else "")
    if not Path(fastutil).is_file():
        sys.exit("Run Gradle to resolve fastutil or set FASTUTIL_JAR to Minecraft's fastutil jar")
    cp = [fastutil]
    sources = [str(table)]
    support = support.replace("package sg.ec;", "package sg.ec;\nimport it.unimi.dsi.fastutil.ints.*;")
    support = support.replace("final Map<Integer,SdfGlyph> glyphs=new HashMap<>();",
                              "final GlyphTable<SdfGlyph> glyphs=new GlyphTable<>();")
    support = support.replace("final Map<Integer,Map<Integer,Float>> kernings=new HashMap<>();",
                              "final GlyphTable<Int2FloatMap> kernings=new GlyphTable<>();")
    data = "Map<Integer,Map<Integer,Float>> rows=new HashMap<>();\n" + data.replace("kernings.", "rows.")
    data += "\nrows.forEach((left, row) -> kernings.put(left, new Int2FloatOpenHashMap(row)));"

for token, value in [("DRAW", draw), ("CLIP", clip), ("NORMALIZE", normalize), ("ALPHA", alpha), ("CONDITION", condition),
                     ("DATA", data), ("WIDTH", width), ("ALIASES", aliases)]:
    support = support.replace(token, value)
# --record also works on the unmodified base. No performance thresholds.
support = support.replace("EXPECTED_CALLS", "3080")
with tempfile.TemporaryDirectory(prefix=".font-width-test.", dir=ROOT) as out:
    source = Path(out) / "FontTextWidthHarness.java"
    source.write_text(support)
    classpath = os.pathsep.join([out, *cp])
    subprocess.run([str(JAVA / "javac"), "-Xlint:all,-rawtypes", "-Werror", "-cp", classpath,
                    "-d", out, str(source), *sources], check=True)
    subprocess.run([str(JAVA / "java"), "-Xms128m", "-Xmx128m", "-cp", classpath,
                    "sg.ec.FontTextWidthHarness", *sys.argv[1:]], check=True)
