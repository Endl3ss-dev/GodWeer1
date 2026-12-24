#!/usr/bin/env python3
"""Compile the production light methods/callbacks with small Minecraft test doubles.

No Minecraft download or launch. JAVA_HOME must point to JDK 25.
Use --baseline with the pre-optimization source to record the original work.
"""
import os
from pathlib import Path
import re
import subprocess
import sys
import tempfile

ROOT = Path(__file__).resolve().parents[1]
BASELINE = "--baseline" in sys.argv


def methods(path, pattern):
    source = (ROOT / "src/main/java" / path).read_text()
    result = []
    for match in re.finditer(pattern, source):
        start = source.index("{", match.start())
        depth = 1
        end = start + 1
        while depth:
            depth += (source[end] == "{") - (source[end] == "}")
            end += 1
        result.append(source[match.start():end].replace("private ", "public ", 1))
    if not result:
        raise AssertionError(f"No production methods found in {path}")
    return "\n".join(result)


light = methods("sg/ec/render/FullBrightModule.java",
                r"(?:public|private) (?:static )?(?:int applyDynamicLight|boolean needsLightProbe)\(")
entity = methods("sg/mx/EntityRendererMixin.java",
                 r"private void applyAdaptiveFullBright\(")
block = methods("sg/mx/LightCoordsUtilMixin.java",
                r"private static void applyAdaptiveFullBright\(")

SOURCE = r"""
import java.lang.management.ManagementFactory;
import java.util.Random;

class Vec3 {
    static long created;
    final double x, y, z;
    Vec3(double x, double y, double z) { this.x=x; this.y=y; this.z=z; created++; }
    double distanceTo(Vec3 p) {
        double dx=p.x-x, dy=p.y-y, dz=p.z-z;
        return Math.sqrt(dx*dx+dy*dy+dz*dz);
    }
    double distanceToSqr(double x, double y, double z) {
        double dx=x-this.x, dy=y-this.y, dz=z-this.z;
        return dx*dx+dy*dy+dz*dz;
    }
}
class BlockPos {
    final int x, y, z;
    BlockPos(int x, int y, int z) { this.x=x; this.y=y; this.z=z; }
    int getX() { return x; } int getY() { return y; } int getZ() { return z; }
}
class Entity {
    long probes;
    Runnable duringProbe;
    double x, y, z;
    Vec3 getLightProbePosition(float partial) {
        probes++;
        if (duringProbe != null) duringProbe.run();
        return new Vec3(x + partial, y, z);
    }
}
class LightCoordsUtil {
    static int block(int p) { return (p >> 4) & 15; }
    static int sky(int p) { return (p >> 20) & 15; }
    static int pack(int block, int sky) { return (block << 4) | (sky << 20); }
}
class CallbackInfoReturnable<T> {
    T value;
    long writes;
    CallbackInfoReturnable(T value) { this.value=value; }
    T getReturnValue() { return value; }
    void setReturnValue(T value) { this.value=value; writes++; }
}
class BrightnessGetter {}
class BlockAndLightGetter {}
class BlockState {}
class DimasikClient {
    static DimasikClient instance = new DimasikClient();
    FullBrightModule module = new FullBrightModule();
    static DimasikClient getInstance() { return instance; }
    DimasikClient getManagers() { return this; }
    DimasikClient getModules() { return this; }
    FullBrightModule getFullBright() { return module; }
}
class FullBrightModule {
    volatile Vec3 lightPosition;
    volatile int lightLevel;
    // PRODUCTION_LIGHT
}
class EntityCallback {
    // PRODUCTION_ENTITY
}
class BlockCallback {
    // PRODUCTION_BLOCK
}
public class AdaptiveLightHarness {
    static final boolean BASELINE = Boolean.getBoolean("baseline");
    static final FullBrightModule light = DimasikClient.instance.module;
    static final EntityCallback entityCallback = new EntityCallback();
    static final Entity entity = new Entity();
    static final BlockPos block = new BlockPos(0, 0, 0);
    static final CallbackInfoReturnable<Integer> callback = new CallbackInfoReturnable<>(0);
    static volatile long sink;
    static long cases;

    static void check(boolean ok, String message) {
        if (!ok) throw new AssertionError(message);
    }
    static int reference(int packed, Vec3 point, Vec3 source, int level) {
        if (source == null || level <= 0) return packed;
        double distance = point.distanceTo(source);
        int dynamic = Math.clamp((long)((int)Math.floor((double)level-distance+0.5)), 0, 15);
        return dynamic <= LightCoordsUtil.block(packed) ? packed
            : LightCoordsUtil.pack(dynamic, LightCoordsUtil.sky(packed));
    }
    static void verify(Vec3 source, int level, int packed, double x, double y, double z) {
        light.lightPosition=source; light.lightLevel=level;
        Vec3 point = new Vec3(x, y, z);
        check(light.applyDynamicLight(packed, point) == reference(packed, point, source, level), "Vec3 result");
        BlockPos pos = new BlockPos((int)Math.floor(x), (int)Math.floor(y), (int)Math.floor(z));
        Vec3 center = new Vec3(pos.x+0.5, pos.y+0.5, pos.z+0.5);
        callback.value=packed;
        long writes=callback.writes;
        BlockCallback.applyAdaptiveFullBright(null, null, null, pos, callback);
        int expected=reference(packed, center, source, level);
        check(callback.value == expected, "block result");
        check(callback.writes-writes == 1, "block cancellation preserved");
        entity.x=x; entity.y=y; entity.z=z; callback.value=packed;
        writes=callback.writes;
        entityCallback.applyAdaptiveFullBright(entity, 0.25f, callback);
        expected=reference(packed, new Vec3(x+0.25, y, z), source, level);
        check(callback.value == expected, "entity result");
        check(callback.writes-writes == 1, "entity cancellation preserved");
        cases++;
    }
    static void correctness() {
        Random random=new Random(0xadd1);
        for (int level=0; level<=15; level++) {
            for (int i=0; i<2000; i++) {
                Vec3 source = i%9 == 0 ? null : new Vec3(4.25, -62.5, 1000.75);
                int packed = LightCoordsUtil.pack(random.nextInt(16), random.nextInt(16)) | (i%3 == 0 ? 0x40000000 : 0);
                verify(source, level, packed, random.nextDouble()*40-16, random.nextDouble()*40-80,
                    random.nextDouble()*40+984);
            }
            for (int sky=0; sky<=15; sky++) for (int b=0; b<=15; b++) {
                for (double offset : new double[] {-1e-12, 0, 1e-12}) {
                    verify(new Vec3(0, 0, 0), level, LightCoordsUtil.pack(b, sky), level-0.5+offset, 0, 0);
                }
            }
        }
        // The inactive path must avoid work even when stale level/position remains.
        for (int state=0; state<3; state++) {
            light.lightPosition=state == 1 ? new Vec3(0, 0, 0) : null;
            light.lightLevel=state == 2 ? 15 : 0;
            long probes=entity.probes, vectors=Vec3.created, writes=callback.writes;
            callback.value=0;
            BlockCallback.applyAdaptiveFullBright(null, null, null, block, callback);
            entityCallback.applyAdaptiveFullBright(entity, 0.25f, callback);
            check(BASELINE || entity.probes == probes, "inactive probe");
            check(BASELINE || Vec3.created == vectors, "inactive allocation");
            check(callback.writes == writes+2, "inactive cancellation preserved");
        }
        // A source that cannot beat the existing block light needs no probe.
        light.lightPosition=new Vec3(0, 0, 0);
        long oldProbes=entity.probes, oldVectors=Vec3.created;
        for (int level=1; level<=15; level++) {
            light.lightLevel=level;
            for (int existing=level; existing<=15; existing++) {
                int original=LightCoordsUtil.pack(existing,3) | 0x40000000;
                callback.value=original;
                BlockCallback.applyAdaptiveFullBright(null, null, null, block, callback);
                entityCallback.applyAdaptiveFullBright(entity, 0.25f, callback);
                check(callback.value == original, "brighter existing light");
            }
        }
        System.out.printf("already bright: probes=%d Vec3=%d%n",entity.probes-oldProbes,Vec3.created-oldVectors);
        check(BASELINE || (oldProbes==entity.probes && oldVectors==Vec3.created), "redundant light work");
        // As before, the actual calculation must observe a source cleared during the probe.
        light.lightLevel=15;
        entity.x=entity.y=entity.z=0;
        entity.duringProbe=() -> { light.lightPosition=null; light.lightLevel=0; };
        callback.value=0;
        entityCallback.applyAdaptiveFullBright(entity, 0.25f, callback);
        check(callback.value == 0, "stale light after probe");
        entity.duringProbe=null;
        long writes=callback.writes;
        DimasikClient.instance.module=null;
        BlockCallback.applyAdaptiveFullBright(null, null, null, block, callback);
        entityCallback.applyAdaptiveFullBright(entity, 0.25f, callback);
        DimasikClient.instance.module=light;
        DimasikClient saved=DimasikClient.instance;
        DimasikClient.instance=null;
        BlockCallback.applyAdaptiveFullBright(null, null, null, block, callback);
        entityCallback.applyAdaptiveFullBright(entity, 0.25f, callback);
        DimasikClient.instance=saved;
        check(callback.writes == writes, "missing module/client cancellation preserved");
        System.out.println("PASS equivalence cases="+cases+" (Vec3, block and entity); lifecycle/callback checks");
    }
    static void run(int count, int original) {
        long sum=0;
        for (int i=0; i<count; i++) {
            callback.value=original;
            BlockCallback.applyAdaptiveFullBright(null, null, null, block, callback);
            sum+=callback.value;
            callback.value=original;
            entityCallback.applyAdaptiveFullBright(entity, 0.25f, callback);
            sum+=callback.value;
        }
        sink=sum;
    }
    static void benchmark(String name, boolean active, int original) {
        light.lightPosition=active ? new Vec3(0, 0, 0) : null;
        light.lightLevel=active ? 15 : 0;
        entity.x=entity.y=entity.z=0;
        for (int i=0; i<5; i++) run(500_000, original);
        var bean=(com.sun.management.ThreadMXBean)ManagementFactory.getThreadMXBean();
        long id=Thread.currentThread().threadId();
        long[] times=new long[5], bytes=new long[5];
        long probes=entity.probes, vectors=Vec3.created, writes=callback.writes;
        for (int i=0; i<5; i++) {
            long before=bean.getThreadAllocatedBytes(id), start=System.nanoTime();
            run(400_000, original);
            times[i]=System.nanoTime()-start;
            bytes[i]=bean.getThreadAllocatedBytes(id)-before;
        }
        java.util.Arrays.sort(times);
        java.util.Arrays.sort(bytes);
        System.out.printf("%s: pairs=2000000 ns/pair=%.2f bytes/pair=%.2f probes=%d Vec3=%d callbackWrites=%d checksum=%d%n",
            name, times[2]/400_000.0, bytes[2]/400_000.0, entity.probes-probes, Vec3.created-vectors, callback.writes-writes, sink);
    }
    public static void main(String[] args) {
        correctness();
        if (args.length != 0) {
            benchmark("inactive", false, 0);
            benchmark("active", true, 0);
            benchmark("bright", true, LightCoordsUtil.pack(15,0));
        }
    }
}
"""
SOURCE = SOURCE.replace("// PRODUCTION_LIGHT", light).replace(
    "// PRODUCTION_ENTITY", entity).replace("// PRODUCTION_BLOCK", block)
java_home = Path(os.environ.get("JAVA_HOME", "/opt/jdk/25"))
with tempfile.TemporaryDirectory(prefix="adaptive-light-", dir=ROOT / "tests") as directory:
    source = Path(directory) / "AdaptiveLightHarness.java"
    source.write_text(SOURCE)
    subprocess.run([str(java_home / "bin/javac"), "-Xlint:all,-cast", "-Werror", "-d", directory, str(source)], check=True)
    subprocess.run([str(java_home / "bin/java"), "-Xms192m", "-Xmx192m", f"-Dbaseline={str(BASELINE).lower()}",
                    "-cp", directory, "AdaptiveLightHarness"] + (["--bench"] if "--bench" in sys.argv else []), check=True)
