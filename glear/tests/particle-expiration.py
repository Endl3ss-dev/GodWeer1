#!/usr/bin/env python3
"""Compile production lifetime loops with fixtures (no Minecraft/GPU dependencies).

JAVA_HOME=/opt/jdk/25 python3 glear/tests/particle-expiration.py [--bench]
The fixture tests collection processing/call order, not Minecraft physics/rendering.
"""
import os
from pathlib import Path
import re
import subprocess
import sys
import tempfile


def production_loop(name, field):
    source = (Path(__file__).resolve().parents[1] /
              f"src/main/java/sg/ec/render/{name}.java").read_text()
    compact = re.search(rf"int retained = 0;(?:(?!\n   \}}).)*?"
                        rf"this\.{field}\.subList\(retained, index\)\.clear\(\);\s+\}}",
                        source, re.S)
    if compact:
        return compact.group()
    # Extract the actual lifetime loop, including its declaration/lambda.
    pattern = (rf"Iterator(?:<[^;\n]+>)? \w+ = this\.{field}\.iterator\(\);"
               rf"\s+while \([^{{]+\) \{{|this\.{field}\.removeIf\([^{{]+\{{")
    start = re.search(pattern, source)
    if start is None:
        raise ValueError(f"Cannot locate lifetime loop in {name}")
    opening = source.index("{", start.start())
    depth = 1
    end = opening + 1
    while depth:
        depth += (source[end] == "{") - (source[end] == "}")
        end += 1
    if source[end:end + 2] == ");":
        end += 2
    return source[start.start():end]


JAVA = r"""
import java.util.*;
import java.lang.management.ManagementFactory;

public class ParticleExpirationTest {
    static boolean tracing;
    static int failAt = -1;
    static final StringBuilder trace = new StringBuilder();
    static long sink;
    static void visit(int id, int op) {
        if (tracing) trace.append(id).append(':').append(op).append(';');
        if (tracing && id == failAt && (op == 3 || op == 4)) throw new IllegalStateException("test interruption");
    }
    record Vec3(double x) {}
    static class State {
        final int id;
        final float сэ = 0.75F;
        boolean expired;
        double x;
        int updates;
        State(int id) { this.id = id; }
        boolean ч(long now) { visit(id, 1); return expired; }
        boolean ф(long now) { visit(id, 1); return expired; }
        double о(Vec3 p) { visit(id, 2); double d = x - p.x; return d * d; }
        double т(Vec3 p) { return о(p); }
        void чШ() { visit(id, 3); x += 0.125; updates++; }
        void т(boolean physics, float radius, float speed, float strength) {
            visit(id, 4);
            // Include all arguments in the trace to catch arithmetic/ordering changes.
            if (tracing) trace.append(physics).append(':').append(Float.floatToIntBits(radius))
                .append(':').append(Float.floatToIntBits(speed)).append(':')
                .append(Float.floatToIntBits(strength)).append(';');
            x += 0.125; updates++;
        }
    }
    static class Setting<T> {
        final T value;
        Setting(T value) { this.value = value; }
        T getValue() { visit(-1, 5); return value; }
    }
    static class CountingList<T> extends ArrayList<T> {
        long shifted;
        @Override public T remove(int i) {
            shifted += size() - i - 1;
            return super.remove(i);
        }
    }
    static class ParticlesModule {
        static final class Particle extends State { Particle(int id) { super(id); } }
        final CountingList<Particle> ш = new CountingList<>();
        void tick(long var11, Vec3 var5, Vec3 var6, double var7) {
            // PRODUCTION_PARTICLES
        }
        void reference(long now, Vec3 player, Vec3 camera, double range) {
            Iterator<Particle> it = ш.iterator();
            while (it.hasNext()) {
                Particle p = it.next();
                if (!p.ч(now) && !(p.о(player) > 6400.0) && !(p.о(camera) > range))
                    p.чШ();
                else it.remove();
            }
        }
    }
    static class WorldParticlesModule {
        static final class Particle extends State { Particle(int id) { super(id); } }
        final CountingList<Particle> Зщ = new CountingList<>();
        final Setting<Boolean> physicsSetting = new Setting<>(true);
        final Setting<Float> animationSpeedSetting = new Setting<>(1.25F);
        final float[] к = {0.0F, 0.75F};
        void tick(long var2, Vec3 var7, double var12, float var14, float var23, float var22) {
            // PRODUCTION_WORLD
        }
        void reference(long now, Vec3 player, double range, float glow, float scale, float strength) {
            Iterator<Particle> it = Зщ.iterator();
            while (it.hasNext()) {
                Particle p = it.next();
                p.т(physicsSetting.getValue(), p.сэ * glow * 1.4142135F * scale,
                    animationSpeedSetting.getValue(), к[1] * strength);
                if (p.ф(now) || p.т(player) > range) it.remove();
            }
        }
    }
    static final Vec3 PLAYER = new Vec3(0), CAMERA = new Vec3(1);
    static void run(Object module, boolean reference) {
        if (module instanceof ParticlesModule p) {
            if (reference) p.reference(10000, PLAYER, CAMERA, 4900);
            else p.tick(10000, PLAYER, CAMERA, 4900);
        } else {
            WorldParticlesModule p = (WorldParticlesModule) module;
            if (reference) p.reference(10000, PLAYER, 1600, .36F, 1.22F, 1F);
            else p.tick(10000, PLAYER, 1600, .36F, 1.22F, 1F);
        }
    }
    static List<? extends State> list(Object module) {
        return module instanceof ParticlesModule p ? p.ш : ((WorldParticlesModule)module).Зщ;
    }
    static Object fixture(boolean world, int n, int mode) {
        Object module = world ? new WorldParticlesModule() : new ParticlesModule();
        for (int i = 0; i < n; i++) {
            State s = world ? new WorldParticlesModule.Particle(i) : new ParticlesModule.Particle(i);
            s.expired = mode == 1 || mode == 2 && i % 60 == 0 || mode == 3 && i % 2 == 0;
            s.x = mode == 4 ? new double[]{0, 39.875, 40, 69.875, 70, 80,
                Double.NaN, Double.POSITIVE_INFINITY}[i % 8] : i % 10;
            if (world) ((WorldParticlesModule)module).Зщ.add((WorldParticlesModule.Particle)s);
            else ((ParticlesModule)module).ш.add((ParticlesModule.Particle)s);
        }
        return module;
    }
    static long result(Object module) {
        long hash = 1;
        for (State p : list(module))
            hash = hash * 31 + p.id + Double.doubleToRawLongBits(p.x) + p.updates;
        return hash;
    }
    static void equivalence() {
        tracing = true;
        for (boolean world : new boolean[]{false, true})
            for (int n : new int[]{0, 1, 2, 60, 300, 3600})
                for (int mode = 0; mode < 5; mode++) {
                    Object actual = fixture(world, n, mode), expected = fixture(world, n, mode);
                    // Retain removed objects too: WorldParticles must update even expired ones.
                    State[] a = list(actual).toArray(State[]::new);
                    State[] e = list(expected).toArray(State[]::new);
                    trace.setLength(0); run(expected, true); String et = trace.toString();
                    trace.setLength(0); run(actual, false);
                    if (!et.contentEquals(trace) || result(actual) != result(expected)
                            || list(actual).size() != list(expected).size())
                        throw new AssertionError("loop mismatch: " + world + "/" + n + "/" + mode);
                    for (int i = 0; i < list(actual).size(); i++)
                        if (list(actual).get(i).id != list(expected).get(i).id)
                            throw new AssertionError("survivor order mismatch");
                    for (int i = 0; i < n; i++)
                        if (a[i].updates != e[i].updates ||
                            Double.doubleToRawLongBits(a[i].x) != Double.doubleToRawLongBits(e[i].x))
                            throw new AssertionError("removed particle update mismatch");
                }
        for (boolean world : new boolean[]{false, true}) {
            for (int id : new int[]{1, 3, 17, 59}) {
                Object actual = fixture(world, 60, 3), expected = fixture(world, 60, 3);
                failAt = id;
                try { run(expected, true); throw new AssertionError("missing interruption"); }
                catch (IllegalStateException expectedFailure) { }
                try { run(actual, false); throw new AssertionError("suppressed interruption"); }
                catch (IllegalStateException expectedFailure) { }
                if (list(actual).size() != list(expected).size() || result(actual) != result(expected))
                    throw new AssertionError("unprocessed particles changed");
            }
        }
        tracing = false;
        System.out.println("PASS: 60 production/reference cases and 8 interruptions; survivor order/state, removed updates, exact call trace");
    }
    @SuppressWarnings({"rawtypes", "unchecked"})
    static void benchmark(boolean world, int mode, boolean reference) {
        int n = world ? 300 : 3600, iterations = 4000;
        Object module = fixture(world, n, mode);
        List particles = list(module);
        Object[] seed = particles.toArray();
        Runnable one = () -> {
            particles.clear();
            for (Object item : seed) { ((State)item).x = ((State)item).id % 10; particles.add(item); }
            run(module, reference); sink += particles.size();
        };
        for (int i = 0; i < 3000; i++) one.run();
        var bean = (com.sun.management.ThreadMXBean)ManagementFactory.getThreadMXBean();
        long thread = Thread.currentThread().threadId();
        double[] ns = new double[5], bytes = new double[5];
        for (int sample = 0; sample < ns.length; sample++) {
            long allocated = bean.getThreadAllocatedBytes(thread), start = System.nanoTime();
            for (int i = 0; i < iterations; i++) one.run();
            ns[sample] = (System.nanoTime() - start) / (double)iterations;
            bytes[sample] = (bean.getThreadAllocatedBytes(thread) - allocated) / (double)iterations;
        }
        Arrays.sort(ns); Arrays.sort(bytes);
        System.out.printf(Locale.ROOT, "%s %s %s n=%d median=%.0f ns/tick allocation=%.0f B/tick"
                + " remove(int)-shifted-refs/tick=%d%n",
            reference ? "reference" : "production",
            world ? "WorldParticles" : "Particles", mode == 1 ? "burst" : "steady(1/60 expire)",
            n, ns[2], bytes[2],
            ((CountingList<?>)particles).shifted / (3000 + 5L * iterations));
    }
    public static void main(String[] args) {
        equivalence();
        if (args.length != 0) {
            for (boolean world : new boolean[]{false, true})
                for (int mode : new int[]{1, 2})
                    for (boolean reference : new boolean[]{true, false}) benchmark(world, mode, reference);
        }
    }
}
"""

java = JAVA.replace("// PRODUCTION_PARTICLES", production_loop("ParticlesModule", "ш"))
java = java.replace("// PRODUCTION_WORLD", production_loop("WorldParticlesModule", "Зщ"))
jdk = Path(os.environ.get("JAVA_HOME", "/opt/jdk/25")) / "bin"
with tempfile.TemporaryDirectory(prefix="particle-expiration-", dir=Path(__file__).parent) as tmp:
    path = Path(tmp) / "ParticleExpirationTest.java"
    path.write_text(java)
    subprocess.run([str(jdk / "javac"), "-encoding", "UTF-8", "-d", tmp, str(path)], check=True)
    subprocess.run([str(jdk / "java"), "-cp", tmp, "ParticleExpirationTest"] +
                   (["--bench"] if "--bench" in sys.argv else []), check=True)
