#!/usr/bin/env python3
"""Source-level integration guards; not a substitute for an in-game GPU test."""
from pathlib import Path
import unittest

ROOT = Path(__file__).resolve().parents[1] / "src/main/java"

def source(path):
    return (ROOT / path).read_text(encoding="utf-8")

class AuraWiringTests(unittest.TestCase):
    def test_scene_event_uses_restored_final_depth(self):
        aura = source("sg/ec/render/AuraModule.java")
        self.assertIn("EventListener<WorldSceneEffectsEvent>", aura)
        self.assertNotIn("EventListener<WorldRenderEvent>", aura)
        renderer = source("sg/mx/GameRendererMixin.java")
        fallback = renderer.split("private void renderWorldEffectsFallback(", 1)[1].split("@Unique", 1)[0]
        self.assertLess(fallback.index("SceneEffectDepthManager.restoreFinalDepth()"), fallback.index("this.renderSceneEffects()"))
        scene = renderer.split("private void renderSceneEffects()", 1)[1].split("@Override", 1)[0]
        self.assertIn("post(new WorldSceneEffectsEvent(var1))", scene)
        self.assertLess(scene.index("post(new WorldSceneEffectsEvent(var1))"), scene.index("WorldRenderBuffers.shared().flush()"))

    def test_final_depth_is_restored_to_the_main_target(self):
        depth = source("sg/ec/SceneEffectDepthManager.java")
        self.assertIn("finalDepth.copyDepthFrom(target)", depth)
        self.assertIn("target.copyDepthFrom(finalDepth)", depth)
        self.assertIn("restoreTarget = target", depth)

    def test_effective_pipeline_keeps_reversed_depth_test(self):
        aura = source("sg/ec/render/AuraModule.java")
        pipeline = aura.split("private static final class RenderLayer", 1)[1]
        self.assertIn(".withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)", pipeline)
        self.assertIn(".withDepthWrite(false)", pipeline)
        self.assertNotIn("ALWAYS_PASS", pipeline)
        self.assertIn("RenderSetup.builder(PIPELINE).createRenderSetup()", pipeline)
        builder = source("sg/ec/RenderPipelineBuilder.java")
        self.assertIn("new DepthStencilState(this.depthTest, this.writeDepth,", builder)
        self.assertIn("this.depthTest == CompareOp.ALWAYS_PASS", builder)
        build = builder.split("public RenderPipeline build()", 1)[1]
        self.assertLess(build.index("this.applyPendingState()"), build.index("this.builder.build()"))
        buffers = source("sg/ec/WorldRenderBuffers.java")
        self.assertIn("renderType.prepare()", buffers)
        self.assertIn(".drawFromBuffer(executeInfo)", buffers)

    def test_surface_uses_interpolated_xz_and_actual_collision_tops(self):
        aura = source("sg/ec/render/AuraModule.java")
        self.assertIn("MC.player.getPosition(partialTick)", aura)
        self.assertIn("double surfaceY = this.findSurfaceY(feet)", aura)
        self.assertIn("AuraSurface.renderY(feet.y", aura)
        self.assertIn("this.lastSurfaceY = surfaceY", aura)
        self.assertIn("if (!Double.isFinite(surfaceY)) return", aura)
        self.assertIn("feet.x - camera.x", aura)
        self.assertIn("feet.z - camera.z", aura)
        self.assertIn("surfaceY + AuraSurface.HEIGHT - camera.y", aura)
        self.assertIn("MC.level.getMinY(), MC.level.getMaxY()", aura)
        self.assertIn("getCollisionShape(MC.level, this.surfaceBlock, context)", aura)
        self.assertIn("state.canOcclude()", aura)
        self.assertIn("state.getShape(MC.level, this.surfaceBlock, context)", aura)
        self.assertIn(".max(Direction.Axis.Y, localZ, localX)", aura)
        self.assertNotIn("getFluidState", aura)

    def test_glow_setting_controls_alpha_and_width(self):
        aura = source("sg/ec/render/AuraModule.java")
        mesh = source("sg/ec/render/AuraMesh.java")
        self.assertIn('"Сила свечения"', aura)
        self.assertIn("this.mesh.draw(event.getBuffers().getBuffer(RenderLayer.TYPE), this.pose, this.geometry, color)", aura)
        self.assertIn("geometry.glowAlpha(band)", mesh)
        self.assertIn("geometry.glowWidth(ring)", mesh)

    def test_slider_is_registered_and_used(self):
        aura = source("sg/ec/render/AuraModule.java")
        self.assertIn('"Расстояние между кольцами"', aura)
        self.assertIn("this.deformationSpeedSetting, this.ringSpacingSetting, this.glowStrengthSetting)", aura)
        self.assertIn("this.waveStrengthSetting.getValue(), this.ringSpacingSetting.getValue()", aura)

if __name__ == "__main__":
    unittest.main(verbosity=2)
