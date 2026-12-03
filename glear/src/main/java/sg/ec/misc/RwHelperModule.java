package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.util.Mth;
import net.minecraft.util.StringUtil;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class RwHelperModule extends Module {
   private static final float ШХ = 16.0F;
   private static final long хЕ = 0L;
   private static final long хЗ = 0L;
   private static final long хН = 0L;
   private static final long хЩ = 0L;
   private static final float Ш1 = 0.0F;
   private static final String MODULE_NAME = new String("RwHelper");
   private static final String MODULE_DESCRIPTION = new String("Помощник донат-предметов ReallyWorld");
   private static final String ЕIЙ = new String("Бинд меню");
   private static final String ЕIФ = new String("Ловушка");
   private static final float Шн;
   private static final float Ш_;
   private final InventoryActionPause х = new InventoryActionPause();
   private final ActionSetting menuKeybindSetting = new ActionSetting(ЕIЙ).onAction(this::Цт).method_418__ActionSetting_1k40qf3();
   private final KeybindSetting trapKeybindSetting = new KeybindSetting(ЕIФ);
   private final KeybindSetting enderTrapKeybindSetting;
   private final KeybindSetting stoneTrapKeybindSetting;
   private final KeybindSetting infernalTrapKeybindSetting;
   private final KeybindSetting antiFlightKeybindSetting;
   private final KeybindSetting darkPulseKeybindSetting;
   private final SliderSetting targetDistanceSetting;
   private final BooleanSetting trapPreviewSetting;
   private final BooleanSetting renderAntiFlightSetting;
   private final BooleanSetting НР;
   private final BooleanSetting auctionHelperSetting;
   private final BooleanSetting Нр;
   private final BooleanSetting НГ;
   private final KeybindSetting Ы;
   private final RenderPipeline Зж;
   private final RenderPipeline Зщ;
   private RwHelperModule.UsePhase field_417__RwHelperModule_F3gIUKIvEW794NYA_1ljo9iw;
   private ReallyWorldSpecialItems.ProductKind field_417__giLXfaGuyMgwnvB9_vj1DouvFHSHH1tbC_umc9wg;
   private Player т;
   private UUID Ю;
   private long ха;
   private int РВ;
   private int РЬ;
   private int РУ;
   private int Рб;
   private long хс;
   private boolean 必Б;
   private Vec3 ЕФ;
   private boolean 必西;
   private boolean 必К;
   private long хх;
   private long х必;
   private ReallyWorldSpecialItems.ProductKind Н;
   private final List<RwHelperModule.TargetState> Зи;
   private final EventListener<InputKeyEvent> inputKeyEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<AttackEntityEvent> attackEntityEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private static final String ЕIЮ = new String("Эндер Ловушка");
   private static final String ЕIъ = new String("Каменная ловушка (BravoHvH)");
   private static final String ЕIЛ = new String("Адская ловушка (BravoHvH)");
   private static final String ЕIO = new String("АнтиПолёт");
   private static final String ЕIТ = new String("Тёмный Пульс");
   private static final String ЕIЧ = new String("Дистанция цели");
   private static final String ЕI7 = new String("Превью ловушки");
   private static final String ЕIl = new String("Рендер АнтиПолёта");
   private static final String ЕIо = new String("Обход закрытия сундука");
   private static final String ЕIЪ = new String("Аукцион хелпер");
   private static final float ЕIв = 6.0F;
   private static final float ЕIж = 12.0F;
   private static final float ЕIщ = 0.5F;
   private static final String ЕIй = new String("Автоматический Шар Крови");
   private static final String ЕIЯ = new String("CordDropper");
   private static final String ЕIЦ = new String("Бинд CordDropper");
   private static final String ЕI4 = new String("dimasik/rw_helper");
   private static final String ЕIя = new String("target_esp_crystal");
   private static final String ЕI5 = new String("target_esp_crystal");
   private static final String ЕIэ = new String("dimasik/rw_helper_anti_flight");
   private static final String ЕI2 = new String("target_esp_crystal");
   private static final String ЕI6 = new String("target_esp_crystal");
   private static final String ЕIю = new String("Ловушка");
   private static final String ЕIм = new String("Эндер Ловушка");
   private static final String ЕIь = new String("Каменная ловушка (BravoHvH)");
   private static final String ЕIи = new String("Адская ловушка (BravoHvH)");
   private static final long ЕI8 = -1L;
   private static final String ЕIе = new String("АнтиПолёт");
   private static final String ЕIМ = new String("Тёмный Пульс");
   private static final String ЕIч = new String("CordDropper");
   private static final String ЕIп = new String("ReallyWorld");
   private static final String ЕIЫ = new String("hud/ender_trap");
   private static final String ЕIС = new String("шар крови");
   private static final String ЕыО = new String("rwHelper");
   private static final String ЕыВ = new String("rwHelperVertices");
   private static final List<BlockPos> Зю = кА();
   private static final float ЕI诶 = 1.5F;
   private static final long ЕIБ = -1L;
   private static final long ЕI西 = 60000L;
   private static final long ЕIК = 380L;
   private static final long ЕI弟 = -1L;
   private static final float ЕIО = 8.0F;
   private static final long ЕIВ = 6000L;
   private static final long ЕIЬ = 3000L;
   private static final float ЕIУ = 2.5F;
   private static final double ЕIб = 100.0;
   private static final Set<Long> ЕД = щ(Зю);
   private static final long ЕIд = 350L;
   private static final long ЕIИ = 120L;
   private static final long ЕI9 = 60L;
   private static final float ЕIк = 0.03F;
   private static final float ЕI3 = 420.0F;
   private static final float ЕI衣 = 380.0F;
   private static final float ЕIХ = 0.01F;
   private static final float ЕI1 = 16.0F;
   private static final float ЕIн = 0.72F;
   private static final float ЕI_ = 0.28F;
   private static final float ЕI0 = 0.24F;
   private static final int ЕIу = -10696449;
   private static final float ЕII = 0.35F;
   private static final float ЕIы = 0.14F;
   private static final float ЕIш = 0.85F;
   private static final double ЕIц = Math.PI * 2;
   private static final double ЕыЕ = Math.PI * 2;
   private static final float ЕыЗ = 0.01F;
   private static final float ЕыН = 0.01F;
   private static final float ЕыЩ = 0.01F;
   private static final float Еыа = 0.01F;
   private static final float Еыс = 0.12F;
   private static final float Еых = 0.09F;
   private static final int Еы必 = -4162305;
   private static final int ЕыП = -10696449;
   private static final float Еыф = 0.62F;
   private static final int Еыл = -1521409;
   private static final int ЕыД = -4657921;
   private static final float ЕыШ = 0.5F;
   private static final float ЕыР = 0.001F;
   private static final float Еыз = 0.01F;
   private static final float Еыр = 0.01F;
   private static final float ЕыГ = 0.5F;
   private static final float Еыт = 0.5F;
   private static final float ЕыА = 0.5F;
   private static final float Еыг = 0.62F;
   private static final float ЕыЖ = 0.38F;
   private static final float ЕыЭ = 2.15F;
   private static final float ЕыЙ = 0.31F;
   private static final float ЕыФ = 0.5F;
   private static final float ЕыЮ = 0.01F;
   private static final float Еыъ = 0.55F;
   private static final float ЕыЛ = 0.45F;
   private static final float ЕыO = 2.8F;
   private static final float ЕыТ = 0.4F;
   private static final float ЕыЧ = 0.25F;
   private static final float Еыв = 0.35F;
   private static final float Еыж = 0.055F;
   private static final float Еыщ = 0.04F;
   private static final float Еы7 = 0.5F;
   private static final float Еыl = 0.01F;
   private static final float Еыо = 0.012F;
   private static final float ЕыЪ = 0.7F;
   private static final float Еый = 0.3F;
   private static final float ЕыЯ = 0.22F;
   private static final float ЕыЦ = 0.18F;
   private static final float Еы4 = 0.72F;
   private static final float Еыя = 0.22F;
   private static final float Еы5 = 0.18F;
   private static final float Еыэ = 0.04F;
   private static final float Еы2 = 1.0E-4F;
   private static final float Еы6 = 0.9F;
   private static final float Еы8 = 0.9F;
   private static final float Еыю = 1.0E-4F;
   private static final float Еым = 1.0E-4F;
   private static final float Еыь = 0.38F;
   private static final float Еыи = 6.0F;
   private static final float Еые = 15.0F;
   private static final float ЕыМ = 10.0F;
   private static final float Еыч = 255.0F;
   private static final int Еып = 16777215;
   private static final long ЕыЫ = 4294967295L;
   private static final long Еы诶 = 4294967295L;
   private static final long ЕыБ = 1023L;
   private static final long Еы西 = 1023L;
   private static final long ЕыК = 1023L;
   private static final double Еы弟 = 3.5;
   private static final List<RwHelperModule.FaceSpec> Зм = к诶();
   private static final List<RwHelperModule.Bounds> Зь = кВ();

   private int щ(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10, int var11) {
      float var12 = var6 - var3;
      float sx = var7 - var4;
      float sxx = var8 - var5;
      float sxxx = Mth.sqrt(var12 * var12 + sx * sx + sxx * sxx);
      if (sxxx < 1.0E-4F) {
         return 0;
      } else {
         float sxxxx = Math.abs(var12) < 0.9F ? 1.0F : 0.0F;
         float sxxxxx = Math.abs(var12) < 0.9F ? 0.0F : 1.0F;
         float sxxxxxx = sxxxxx * sxx;
         float sxxxxxxx = -sxxxx * sxx;
         float sxxxxxxxx = sxxxx * sx - sxxxxx * var12;
         float sxxxxxxxxx = Mth.sqrt(sxxxxxx * sxxxxxx + sxxxxxxx * sxxxxxxx + sxxxxxxxx * sxxxxxxxx);
         if (sxxxxxxxxx < 1.0E-4F) {
            return 0;
         } else {
            sxxxxxx = sxxxxxx / sxxxxxxxxx * var9;
            sxxxxxxx = sxxxxxxx / sxxxxxxxxx * var9;
            sxxxxxxxx = sxxxxxxxx / sxxxxxxxxx * var9;
            float sxxxxxxxxxx = sx * sxxxxxxxx - sxx * sxxxxxxx;
            float sxxxxxxxxxxx = sxx * sxxxxxx - var12 * sxxxxxxxx;
            float sxxxxxxxxxxxx = var12 * sxxxxxxx - sx * sxxxxxx;
            float sxxxxxxxxxxxxx = Mth.sqrt(sxxxxxxxxxx * sxxxxxxxxxx + sxxxxxxxxxxx * sxxxxxxxxxxx + sxxxxxxxxxxxx * sxxxxxxxxxxxx);
            if (sxxxxxxxxxxxxx < 1.0E-4F) {
               return 0;
            } else {
               sxxxxxxxxxx = sxxxxxxxxxx / sxxxxxxxxxxxxx * var9;
               sxxxxxxxxxxx = sxxxxxxxxxxx / sxxxxxxxxxxxxx * var9;
               sxxxxxxxxxxxx = sxxxxxxxxxxxx / sxxxxxxxxxxxxx * var9;
               Vector4f sxxxxxxxxxxxxxx = ColorUtils.normalizedArgb(var10);
               Vector4f sxxxxxxxxxxxxxxx = ColorUtils.normalizedArgb(var11);
               this.ш(
                  var1,
                  var2,
                  var3 + sxxxxxx,
                  var4 + sxxxxxxx,
                  var5 + sxxxxxxxx,
                  var3 - sxxxxxx,
                  var4 - sxxxxxxx,
                  var5 - sxxxxxxxx,
                  var6 - sxxxxxx,
                  var7 - sxxxxxxx,
                  var8 - sxxxxxxxx,
                  var6 + sxxxxxx,
                  var7 + sxxxxxxx,
                  var8 + sxxxxxxxx,
                  sxxxxxxxxxxxxxx
               );
               this.ш(
                  var1,
                  var2,
                  var3 + sxxxxxxxxxx,
                  var4 + sxxxxxxxxxxx,
                  var5 + sxxxxxxxxxxxx,
                  var3 - sxxxxxxxxxx,
                  var4 - sxxxxxxxxxxx,
                  var5 - sxxxxxxxxxxxx,
                  var6 - sxxxxxxxxxx,
                  var7 - sxxxxxxxxxxx,
                  var8 - sxxxxxxxxxxxx,
                  var6 + sxxxxxxxxxx,
                  var7 + sxxxxxxxxxxx,
                  var8 + sxxxxxxxxxxxx,
                  sxxxxxxxxxxxxxx
               );
               float sxxxxxxxxxxxxxxxx = 0.38F;
               this.ш(
                  var1,
                  var2,
                  var3 + sxxxxxx * sxxxxxxxxxxxxxxxx,
                  var4 + sxxxxxxx * sxxxxxxxxxxxxxxxx,
                  var5 + sxxxxxxxx * sxxxxxxxxxxxxxxxx,
                  var3 - sxxxxxx * sxxxxxxxxxxxxxxxx,
                  var4 - sxxxxxxx * sxxxxxxxxxxxxxxxx,
                  var5 - sxxxxxxxx * sxxxxxxxxxxxxxxxx,
                  var6 - sxxxxxx * sxxxxxxxxxxxxxxxx,
                  var7 - sxxxxxxx * sxxxxxxxxxxxxxxxx,
                  var8 - sxxxxxxxx * sxxxxxxxxxxxxxxxx,
                  var6 + sxxxxxx * sxxxxxxxxxxxxxxxx,
                  var7 + sxxxxxxx * sxxxxxxxxxxxxxxxx,
                  var8 + sxxxxxxxx * sxxxxxxxxxxxxxxxx,
                  sxxxxxxxxxxxxxxx
               );
               return 12;
            }
         }
      }
   }

   private void Ц诶() {
      if (this.必Б) {
         this.ЦЛ();
      }

      this.field_417__RwHelperModule_F3gIUKIvEW794NYA_1ljo9iw = RwHelperModule.UsePhase.IDLE;
      this.field_417__giLXfaGuyMgwnvB9_vj1DouvFHSHH1tbC_umc9wg = null;
      this.т = null;
      this.РВ = -1;
      this.РЬ = -1;
      this.РУ = -1;
      this.Рб = -1;
      this.хс = 0L;
   }

   private void ЦР() {
      if (this.field_417__giLXfaGuyMgwnvB9_vj1DouvFHSHH1tbC_umc9wg == null) {
         this.Ц诶();
      } else {
         if (this.РЬ == -1) {
            int var1 = this.щ(this.field_417__giLXfaGuyMgwnvB9_vj1DouvFHSHH1tbC_umc9wg);
            if (var1 == -1) {
               this.Ц诶();
               return;
            }

            if (var1 == 40) {
               MC.gameMode.useItem(MC.player, InteractionHand.OFF_HAND);
               MC.player.swing(InteractionHand.OFF_HAND);
               this.Ц诶();
               return;
            }

            this.РЬ = MC.player.getInventory().selected;
            if (var1 < 9) {
               this.РУ = var1;
            } else {
               this.РВ = this.И(var1);
            }
         }

         InventoryActionPause.ActionResult var2 = this.х.к(() -> {
            if (this.РУ != -1) {
               MC.player.getInventory().selected = this.РУ;
            } else {
               TrackedInventoryActions.swapWithHotbar(this.РЬ, this.РВ);
            }

            MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
            MC.player.swing(InteractionHand.MAIN_HAND);
         }, true);
         if (var2 == InventoryActionPause.ActionResult.SUCCESS) {
            this.field_417__RwHelperModule_F3gIUKIvEW794NYA_1ljo9iw = RwHelperModule.UsePhase.RESTORE_TRAP;
         }
      }
   }

   private void Цю() {
      this.ЕФ = null;
      this.必西 = false;
      this.хх = 0L;
      this.х必 = -1L;
   }

   private void ш(BufferBuilder var1, int var2, RenderPipeline var3) {
      MeshData var4 = var1.build();
      if (var4 != null) {
         if (var2 <= 0) {
            var4.close();
         } else {
            GpuBuffer var5 = null;

            try {
               DrawState var6 = var4.drawState();
               int var7 = var6.indexCount();
               if (var7 <= 0) {
                  return;
               }

               AutoStorageIndexBuffer var8 = RenderSystem.getSequentialBuffer(var6.primitiveTopology());
               GpuBuffer var9 = var8.getBuffer(var7);
               IndexType var10 = var8.type();
               var5 = RenderSystem.getDevice().createBuffer(() -> ЕыВ, 32, var4.vertexBuffer());
               CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
               RenderTarget var12 = MC.gameRenderer.mainRenderTarget();
               RenderPass var13 = var11.createRenderPass(
                  () -> ЕыО, var12.getColorTextureView(), Optional.empty(), var12.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var13);
                  var13.setPipeline(var3);
                  var13.setVertexBuffer(0, var5.slice());
                  var13.setIndexBuffer(var9, var10);
                  var13.drawIndexed(var7, 1, 0, 0, 0);
               } catch (Throwable var21) {
                  if (var13 != null) {
                     try {
                        var13.close();
                     } catch (Throwable var20) {
                        var21.addSuppressed(var20);
                     }
                  }

                  throw var21;
               }

               if (var13 != null) {
                  var13.close();
               }
            } finally {
               if (var5 != null) {
                  var5.close();
               }

               var4.close();
            }

            return;
         }
      }
   }

   private void я(WorldRenderEvent var1) {
      if (MC.player != null && MC.level != null && MC.gameRenderer != null) {
         float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Vec3 var3 = MC.gameRenderer.mainCamera().position();
         Matrix4f var4 = var1.getPoseStack().last().pose();
         BufferBuilder var5 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         int var6 = 0;
         if (this.renderAntiFlightSetting.getValue() && this.method_35_42b()) {
            var6 += this.щ(var5, var4, var3, var2);
            this.ш(var5, var6, this.Зщ);
            var5 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            var6 = 0;
         }

         if (this.trapPreviewSetting.getValue() && !this.Зи.isEmpty()) {
            ReallyWorldSpecialItems.ProductKind var7 = this.method_449__giLXfaGuyMgwnvB9_vj1DouvFHSHH1tbC_umc9wg();
            if (var7 != null) {
               this.Н = var7;
            }

            ReallyWorldSpecialItems.ProductKind var8 = this.Н != null ? this.Н : ReallyWorldSpecialItems.ProductKind.TRAP;
            var6 += this.щ(var5, var4, var3, var2, var8);
         }

         this.ш(var5, var6, this.Зж);
      }
   }

   public RwHelperModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.enderTrapKeybindSetting = new KeybindSetting(ЕIЮ);
      this.stoneTrapKeybindSetting = new KeybindSetting(ЕIъ);
      this.infernalTrapKeybindSetting = new KeybindSetting(ЕIЛ);
      this.antiFlightKeybindSetting = new KeybindSetting(ЕIO);
      this.darkPulseKeybindSetting = new KeybindSetting(ЕIТ);
      this.targetDistanceSetting = new SliderSetting(ЕIЧ, 6.0F, 2.0F, 12.0F).withStep(0.5F);
      this.trapPreviewSetting = new BooleanSetting(ЕI7, true);
      this.renderAntiFlightSetting = new BooleanSetting(ЕIl, true);
      this.НР = new BooleanSetting(ЕIо, true);
      this.auctionHelperSetting = new BooleanSetting(ЕIЪ, false);
      this.Нр = new BooleanSetting(ЕIй, false);
      this.НГ = new BooleanSetting(ЕIЯ, true);
      this.Ы = new KeybindSetting(ЕIЦ, -1, this.НГ::getValue);
      this.Зж = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(ЕI4)
         .withVertexShader(ResourceIdentifiers.core(ЕIя))
         .withFragmentShader(ResourceIdentifiers.core(ЕI5))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build();
      this.Зщ = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(ЕIэ)
         .withVertexShader(ResourceIdentifiers.core(ЕI2))
         .withFragmentShader(ResourceIdentifiers.core(ЕI6))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build();
      this.field_417__RwHelperModule_F3gIUKIvEW794NYA_1ljo9iw = RwHelperModule.UsePhase.IDLE;
      this.РВ = -1;
      this.РЬ = -1;
      this.РУ = -1;
      this.Рб = -1;
      this.х必 = -1L;
      this.Зи = new ArrayList<>(2);
      this.inputKeyEventListener = this::В;
      this.playerTickEventListener = this::ку;
      this.attackEntityEventListener = this::Ц;
      this.worldRenderEventListener = this::я;
      this.packetReceiveEventListener = this::кз;
      this.addSettings(
         new Setting[]{
            this.menuKeybindSetting,
            this.trapKeybindSetting,
            this.enderTrapKeybindSetting,
            this.stoneTrapKeybindSetting,
            this.infernalTrapKeybindSetting,
            this.antiFlightKeybindSetting,
            this.darkPulseKeybindSetting,
            this.НР,
            this.auctionHelperSetting,
            this.targetDistanceSetting,
            this.trapPreviewSetting,
            this.renderAntiFlightSetting,
            this.Нр,
            this.НГ,
            this.Ы
         }
      );
      List.of(
            this.trapKeybindSetting,
            this.enderTrapKeybindSetting,
            this.stoneTrapKeybindSetting,
            this.infernalTrapKeybindSetting,
            this.antiFlightKeybindSetting,
            this.darkPulseKeybindSetting,
            this.Ы
         )
         .forEach(var0 -> var0.visibleWhen(() -> false));
   }

   private int шр() {
      if (this.кш(MC.player.getOffhandItem())) {
         return 40;
      } else {
         for (int var1 = 0; var1 < 36; var1++) {
            if (this.кш(MC.player.getInventory().getItem(var1))) {
               return var1;
            }
         }

         return -1;
      }
   }

   private boolean method_35_423() {
      return this.т != null
         ? this.кш(MC.player.getOffhandItem())
         : this.field_417__giLXfaGuyMgwnvB9_vj1DouvFHSHH1tbC_umc9wg != null
            && ReallyWorldSpecialItems.必(MC.player.getOffhandItem()) == this.field_417__giLXfaGuyMgwnvB9_vj1DouvFHSHH1tbC_umc9wg;
   }

   private void Ц弟() {
      if (this.field_417__giLXfaGuyMgwnvB9_vj1DouvFHSHH1tbC_umc9wg == null && this.т == null) {
         this.Ц诶();
      } else if (this.method_35_423() || this.т != null && this.必Б) {
         if (this.т != null && !this.必Б) {
            if (!this.Нр.getValue()
               || this.method_442__Player_z1vgfo() != this.т
               || MC.gui.screen() != null
               || MC.player.getCooldowns().isOnCooldown(MC.player.getOffhandItem())) {
               if (this.Рб != -1) {
                  this.field_417__RwHelperModule_F3gIUKIvEW794NYA_1ljo9iw = RwHelperModule.UsePhase.RESTORE_OFFHAND;
                  this.хс = System.currentTimeMillis();
               } else {
                  this.Ц诶();
               }

               return;
            }

            this.Ю = this.т.getUUID();
            this.хс = System.currentTimeMillis();
         }

         this.ЦЪ();
         if (System.currentTimeMillis() - this.хс >= 120L) {
            this.ЦЛ();
            if (this.Рб != -1) {
               this.field_417__RwHelperModule_F3gIUKIvEW794NYA_1ljo9iw = RwHelperModule.UsePhase.RESTORE_OFFHAND;
               this.хс = System.currentTimeMillis();
            } else {
               this.Ц诶();
            }
         }
      } else if (System.currentTimeMillis() - this.хс > 350L) {
         if (this.т != null && this.Рб != -1) {
            this.field_417__RwHelperModule_F3gIUKIvEW794NYA_1ljo9iw = RwHelperModule.UsePhase.RESTORE_OFFHAND;
            this.хс = System.currentTimeMillis();
         } else {
            this.Ц诶();
         }
      }
   }

   private void ш(
      BufferBuilder var1,
      Matrix4f var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      Vector4f var15
   ) {
      this.р(var1, var2, var3, var4, var5, var15);
      this.р(var1, var2, var6, var7, var8, var15);
      this.р(var1, var2, var9, var10, var11, var15);
      this.р(var1, var2, var12, var13, var14, var15);
   }

   private static int 弟(int var0, float var1) {
      return Math.round(255.0F * Mth.clamp(var1, 0.0F, 1.0F)) << 24 | var0 & 16777215;
   }

   private float кд(float var1) {
      var1 = Mth.clamp(var1, 0.0F, 1.0F);
      return var1 * var1 * var1 * (var1 * (var1 * 6.0F - 15.0F) + 10.0F);
   }

   private ReallyWorldSpecialItems.ProductKind щ(int var1) {
      if (this.ш(this.trapKeybindSetting, var1)) {
         return ReallyWorldSpecialItems.ProductKind.TRAP;
      } else if (this.ш(this.enderTrapKeybindSetting, var1)) {
         return ReallyWorldSpecialItems.ProductKind.ENDER_TRAP;
      } else if (this.ш(this.stoneTrapKeybindSetting, var1)) {
         return ReallyWorldSpecialItems.ProductKind.STONE_TRAP;
      } else if (this.ш(this.infernalTrapKeybindSetting, var1)) {
         return ReallyWorldSpecialItems.ProductKind.HELL_TRAP;
      } else if (this.ш(this.antiFlightKeybindSetting, var1)) {
         return ReallyWorldSpecialItems.ProductKind.ANTI_FLIGHT;
      } else {
         return this.ш(this.darkPulseKeybindSetting, var1) ? ReallyWorldSpecialItems.ProductKind.DARK_PULSE : null;
      }
   }

   private int щ(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10) {
      Vector4f var11 = ColorUtils.normalizedArgb(var9);
      Vector4f var12 = ColorUtils.normalizedArgb(var10);
      this.р(var1, var2, var3, var4, var5, var11);
      this.р(var1, var2, var6, var4, var8, var11);
      this.р(var1, var2, var6, var7, var8, var12);
      this.р(var1, var2, var3, var7, var5, var12);
      return 4;
   }

   private float Б(float var1, float var2) {
      float var3 = 0.18F;
      return Mth.clamp((var2 + var3 - var1) / var3, 0.0F, 1.0F);
   }

   private void Цт() {
      ArrayList var1 = new ArrayList<>(
         List.of(
            new ItemBindScreen.BindEntry(
               ЕIю,
               ItemBindScreen.BindCategory.ITEMS,
               ReallyWorldSpecialItems.ProductKind.TRAP.method_428__Item_14b9q8u().getDefaultInstance(),
               this.trapKeybindSetting
            ),
            new ItemBindScreen.BindEntry(
               ЕIм,
               ItemBindScreen.BindCategory.ITEMS,
               ReallyWorldSpecialItems.ProductKind.ENDER_TRAP.method_428__Item_14b9q8u().getDefaultInstance(),
               this.enderTrapKeybindSetting
            ),
            new ItemBindScreen.BindEntry(
               ЕIь,
               ItemBindScreen.BindCategory.ITEMS,
               ReallyWorldSpecialItems.ProductKind.STONE_TRAP.method_428__Item_14b9q8u().getDefaultInstance(),
               this.stoneTrapKeybindSetting
            ),
            new ItemBindScreen.BindEntry(
               ЕIи,
               ItemBindScreen.BindCategory.ITEMS,
               ReallyWorldSpecialItems.ProductKind.HELL_TRAP.method_428__Item_14b9q8u().getDefaultInstance(),
               this.infernalTrapKeybindSetting
            ),
            new ItemBindScreen.BindEntry(
               ЕIе,
               ItemBindScreen.BindCategory.ITEMS,
               ReallyWorldSpecialItems.ProductKind.ANTI_FLIGHT.method_428__Item_14b9q8u().getDefaultInstance(),
               this.antiFlightKeybindSetting
            ),
            new ItemBindScreen.BindEntry(
               ЕIМ,
               ItemBindScreen.BindCategory.ITEMS,
               ReallyWorldSpecialItems.ProductKind.DARK_PULSE.method_428__Item_14b9q8u().getDefaultInstance(),
               this.darkPulseKeybindSetting
            )
         )
      );
      if (this.НГ.getValue()) {
         var1.add(new ItemBindScreen.BindEntry(ЕIч, ItemBindScreen.BindCategory.OTHER, Items.COMPASS.getDefaultInstance(), this.Ы));
      }

      MC.gui.setScreen(new ItemBindScreen(MC.gui.screen(), ЕIп, var1));
   }

   private void Цl() {
      if (this.Рб != -1 && MC.player != null) {
         if (System.currentTimeMillis() - this.хс >= 60L) {
            MC.gameMode.handleContainerInput(MC.player.containerMenu.containerId, this.Рб, 40, ContainerInput.SWAP, MC.player);
            if (MC.gui.screen() == null) {
               MC.player.connection.send(new ServerboundContainerClosePacket(MC.player.containerMenu.containerId));
            }

            this.Ц诶();
         }
      } else {
         this.Ц诶();
      }
   }

   private void Ц1() {
      long var1 = System.currentTimeMillis();
      boolean var3 = this.method_449__giLXfaGuyMgwnvB9_vj1DouvFHSHH1tbC_umc9wg() != null;
      float var4 = this.targetDistanceSetting.getValue() + 8.0F;
      Iterator var5 = this.Зи.iterator();

      while (var5.hasNext()) {
         RwHelperModule.TargetState var6 = (RwHelperModule.TargetState)var5.next();
         if (var6.дЩ()) {
            var5.remove();
         } else {
            Player var7 = this.method_449__Player_z1vgfo(var6.а);
            boolean var8 = !var3 || var7 == null || !var7.isAlive() || var7.isSpectator() || MC.player.distanceTo(var7) > var4 || var1 - var6.ЕO > 6000L;
            if (var8) {
               if (!var6.дI()) {
                  var6.жц();
               }

               if (var6.дЩ()) {
                  var5.remove();
               }
            }
         }
      }
   }

   private float Р(float var1, float var2, float var3) {
      return var2 + (var1 - var2) * var3;
   }

   public boolean method_35_431() {
      return this.isEnabled() && this.auctionHelperSetting.getValue();
   }

   private static double ъ(double var0, double var2, double var4) {
      return var0 * var0 + var2 * var2 + var4 * var4;
   }

   private static float[][] щ(RwHelperModule.FaceSpec var0) {
      float[][] var10000;
      switch (var0.axis()) {
         case 0:
            float var3 = var0.positive() ? 1.0F : 0.0F;
            var10000 = new float[][]{{var3, 0.0F, 0.0F}, {var3, 1.0F, 0.0F}, {var3, 1.0F, 1.0F}, {var3, 0.0F, 1.0F}};
            break;
         case 1:
            float var2 = var0.positive() ? 1.0F : 0.0F;
            var10000 = new float[][]{{0.0F, var2, 0.0F}, {1.0F, var2, 0.0F}, {1.0F, var2, 1.0F}, {0.0F, var2, 1.0F}};
            break;
         default:
            float var1 = var0.positive() ? 1.0F : 0.0F;
            var10000 = new float[][]{{0.0F, 0.0F, var1}, {1.0F, 0.0F, var1}, {1.0F, 1.0F, var1}, {0.0F, 1.0F, var1}};
      }

      return var10000;
   }

   private static List<RwHelperModule.Bounds> кВ() {
      LinkedHashSet var0 = new LinkedHashSet();
      ArrayList var1 = new ArrayList();

      for (RwHelperModule.FaceSpec var3 : Зм) {
         float var4 = (float)var3.ox();
         float var5 = (float)var3.oy();
         float var6 = (float)var3.oz();
         float[][] var7 = щ(var3);

         for (int var8 = 0; var8 < 4; var8++) {
            float[] var9 = var7[var8];
            float[] var10 = var7[var8 + 1 & 3];
            long var11 = щ(var4 + var9[0], var5 + var9[1], var6 + var9[2], var4 + var10[0], var5 + var10[1], var6 + var10[2]);
            if (var0.add(Long.valueOf(var11))) {
               var1.add(new RwHelperModule.Bounds(var4 + var9[0], var5 + var9[1], var6 + var9[2], var4 + var10[0], var5 + var10[1], var6 + var10[2]));
            }
         }
      }

      return List.copyOf(var1);
   }

   private static Set<Long> щ(List<BlockPos> var0) {
      LinkedHashSet var1 = new LinkedHashSet();

      for (BlockPos var3 : var0) {
         var1.add(Long.valueOf(BlockPos.asLong(var3.getX(), var3.getY(), var3.getZ())));
      }

      return Set.copyOf(var1);
   }

   public List<BoundItemEntry> кЯ() {
      return List.of(
         new BoundItemEntry(ReallyWorldSpecialItems.ProductKind.TRAP.method_428__Item_14b9q8u(), this.trapKeybindSetting.getValue()),
         new BoundItemEntry(
            ReallyWorldSpecialItems.ProductKind.ENDER_TRAP.method_428__Item_14b9q8u(), this.enderTrapKeybindSetting.getValue(), ResourceIdentifiers.image(ЕIЫ)
         ),
         new BoundItemEntry(ReallyWorldSpecialItems.ProductKind.STONE_TRAP.method_428__Item_14b9q8u(), this.stoneTrapKeybindSetting.getValue()),
         new BoundItemEntry(ReallyWorldSpecialItems.ProductKind.HELL_TRAP.method_428__Item_14b9q8u(), this.infernalTrapKeybindSetting.getValue()),
         new BoundItemEntry(ReallyWorldSpecialItems.ProductKind.ANTI_FLIGHT.method_428__Item_14b9q8u(), this.antiFlightKeybindSetting.getValue()),
         new BoundItemEntry(ReallyWorldSpecialItems.ProductKind.DARK_PULSE.method_428__Item_14b9q8u(), this.darkPulseKeybindSetting.getValue())
      );
   }

   private void ку(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null && MC.gameMode != null) {
         this.ЦЗ();
         this.Ц1();
         if (this.必Б && this.field_417__RwHelperModule_F3gIUKIvEW794NYA_1ljo9iw == RwHelperModule.UsePhase.IDLE) {
            this.ЦЛ();
         }

         this.ЦН();
         switch (this.field_417__RwHelperModule_F3gIUKIvEW794NYA_1ljo9iw) {
            case USE_TRAP:
               this.ЦР();
               break;
            case RESTORE_TRAP:
               this.ЦЧ();
               break;
            case SWAP_OFFHAND:
               this.Ць();
               break;
            case SNEAK:
               this.Ц弟();
               break;
            case RESTORE_OFFHAND:
               this.Цl();
         }
      } else {
         this.Ц诶();
         this.Цю();
         this.必К = false;
         this.Зи.clear();
         this.Ю = null;
         this.ха = 0L;
      }
   }

   private ReallyWorldSpecialItems.ProductKind method_449__giLXfaGuyMgwnvB9_vj1DouvFHSHH1tbC_umc9wg() {
      if (MC.player == null) {
         return null;
      } else {
         ReallyWorldSpecialItems.ProductKind var1 = ReallyWorldSpecialItems.必(MC.player.getMainHandItem());
         if (ш(var1)) {
            return var1;
         } else {
            ReallyWorldSpecialItems.ProductKind var2 = ReallyWorldSpecialItems.必(MC.player.getOffhandItem());
            return ш(var2) ? var2 : null;
         }
      }
   }

   private void В(InputKeyEvent var1) {
      if (var1.getAction() == 1 && var1.getKeyCode() >= 0 && MC.gui.screen() == null) {
         if (this.НГ.getValue() && this.ш(this.Ы, var1.getKeyCode())) {
            this.ЦЯ();
         } else if (this.field_417__RwHelperModule_F3gIUKIvEW794NYA_1ljo9iw == RwHelperModule.UsePhase.IDLE) {
            ReallyWorldSpecialItems.ProductKind var2 = this.щ(var1.getKeyCode());
            if (var2 != null) {
               int var3 = this.щ(var2);
               if (var3 == -1) {
                  ChatMessages.show(var2.lУ() + " не найдена");
               } else {
                  this.field_417__giLXfaGuyMgwnvB9_vj1DouvFHSHH1tbC_umc9wg = var2;
                  if (var2.method_428__giLXfaGuyMgwnvB9_dh5ZH99kow5jr0dW_dm9df2() == ReallyWorldSpecialItems.UseMode.USE) {
                     this.field_417__RwHelperModule_F3gIUKIvEW794NYA_1ljo9iw = RwHelperModule.UsePhase.USE_TRAP;
                  } else {
                     this.field_417__RwHelperModule_F3gIUKIvEW794NYA_1ljo9iw = RwHelperModule.UsePhase.SWAP_OFFHAND;
                  }

                  this.хс = System.currentTimeMillis();
               }
            }
         }
      }
   }

   private float к衣(float var1) {
      float var2 = 1.0F - Mth.clamp(var1, 0.0F, 1.0F);
      return 1.0F - var2 * var2 * var2;
   }

   private int щ(BufferBuilder var1, Matrix4f var2, Vec3 var3, float var4, ReallyWorldSpecialItems.ProductKind var5) {
      float var6 = ((float)MC.level.getGameTime() + var4) * 0.09F;
      boolean var7 = var5 == ReallyWorldSpecialItems.ProductKind.ENDER_TRAP;
      int var8 = ThemeEditor.Я(ThemeColorRole.MAIN);
      int var9 = ThemeEditor.Я(ThemeColorRole.MAIN_TWO);
      int var10 = ColorUtils.lerpRgba(var8, var7 ? -4162305 : -10696449, 0.62F);
      int var11 = ColorUtils.lerpRgba(var9, var7 ? -1521409 : -4657921, 0.5F);
      float var12 = Math.max(0.001F, Ш_ - Шн);
      int var13 = 0;

      for (RwHelperModule.TargetState var15 : this.Зи) {
         if (!var15.дЩ()) {
            float var16 = var15.юС();
            if (!(var16 <= 0.01F)) {
               float var17 = var15.юI();
               float var18 = var15.юЩ() * (1.0F - this.к衣(var15.юП()));
               if (!(var18 <= 0.01F)) {
                  Player var19 = this.method_449__Player_z1vgfo(var15.а);
                  double var20;
                  double var22;
                  double var24;
                  if (var19 != null) {
                     var20 = Mth.lerp((double)var4, var19.xo, var19.getX());
                     var22 = Mth.lerp((double)var4, var19.yo, var19.getY());
                     var24 = Mth.lerp((double)var4, var19.zo, var19.getZ());
                     var15.н(var20, var22, var24, var19.getId());
                  } else {
                     var20 = var15.ЕЦ;
                     var22 = var15.Е4;
                     var24 = var15.Ея;
                  }

                  BlockPos var26 = BlockPos.containing(var20, var22, var24).above();
                  float var27 = (float)var26.getX() + 0.5F;
                  float var28 = (float)var26.getY() + (Шн + Ш_) * 0.5F;
                  float var29 = (float)var26.getZ() + 0.5F;
                  float var30 = 0.62F + 0.38F * Mth.sin((double)(var6 * 2.15F + (float)var15.НТ * 0.31F));

                  for (RwHelperModule.FaceSpec var32 : Зм) {
                     float var33 = ((float)var32.oy() + 0.5F - Шн) / var12;
                     float var34 = this.Б(var33, var18);
                     if (!(var34 <= 0.01F)) {
                        BlockPos var35 = var26.offset(var32.ox(), var32.oy(), var32.oz());
                        float var36 = 0.55F
                           + 0.45F * Mth.sin((double)(var6 * 2.8F + (float)var32.ox() * 0.4F + (float)var32.oy() * 0.25F + (float)var32.oz() * 0.35F));
                        var13 += this.щ(
                           var1,
                           var2,
                           var3,
                           var35,
                           var32.axis(),
                           var32.positive(),
                           var27,
                           var28,
                           var29,
                           var17,
                           弟(var10, (0.055F + 0.04F * var36 * var30) * var16 * var34)
                        );
                     }
                  }

                  for (RwHelperModule.Bounds var43 : Зь) {
                     float var44 = (var43.y1() + var43.y2()) * 0.5F;
                     float var45 = (var44 - Шн) / var12;
                     float var46 = this.Б(var45, var18);
                     if (!(var46 <= 0.01F)) {
                        float var47 = this.Р((float)var26.getX() + var43.x1(), var27, var17) - (float)var3.x;
                        float var37 = this.Р((float)var26.getY() + var43.y1(), var28, var17) - (float)var3.y;
                        float var38 = this.Р((float)var26.getZ() + var43.z1(), var29, var17) - (float)var3.z;
                        float var39 = this.Р((float)var26.getX() + var43.x2(), var27, var17) - (float)var3.x;
                        float var40 = this.Р((float)var26.getY() + var43.y2(), var28, var17) - (float)var3.y;
                        float var41 = this.Р((float)var26.getZ() + var43.z2(), var29, var17) - (float)var3.z;
                        var13 += this.щ(
                           var1,
                           var2,
                           var47,
                           var37,
                           var38,
                           var39,
                           var40,
                           var41,
                           0.012F * (0.7F + 0.3F * var17),
                           弟(var11, (0.22F + 0.18F * var30) * var16 * var46),
                           弟(var10, (0.72F + 0.22F * var30) * var16 * var46)
                        );
                     }
                  }
               }
            }
         }
      }

      return var13;
   }

   private void ЦЧ() {
      if (this.РЬ != -1 && (this.РВ != -1 || this.РУ != -1)) {
         InventoryActionPause.ActionResult var1 = this.х.к(() -> {
            if (this.РУ != -1) {
               MC.player.getInventory().selected = this.РЬ;
            } else {
               TrackedInventoryActions.swapWithHotbar(this.РЬ, this.РВ);
            }
         }, true);
         if (var1 == InventoryActionPause.ActionResult.SUCCESS) {
            this.Ц诶();
         }
      } else {
         this.Ц诶();
      }
   }

   private int И(int var1) {
      return var1 < 9 ? var1 + 36 : var1;
   }

   private static long щ(float var0, float var1, float var2, float var3, float var4, float var5) {
      int var6 = Math.round(var0 * 2.0F);
      int var7 = Math.round(var1 * 2.0F);
      int var8 = Math.round(var2 * 2.0F);
      int var9 = Math.round(var3 * 2.0F);
      int var10 = Math.round(var4 * 2.0F);
      int var11 = Math.round(var5 * 2.0F);
      long var12 = щ(var6, var7, var8);
      long var14 = щ(var9, var10, var11);
      return var12 <= var14 ? var12 << 32 | var14 & 4294967295L : var14 << 32 | var12 & 4294967295L;
   }

   private static List<RwHelperModule.FaceSpec> к诶() {
      ArrayList var0 = new ArrayList();
      int[][] var1 = new int[][]{{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}};

      for (BlockPos var3 : Зю) {
         for (int var4 = 0; var4 < var1.length; var4++) {
            int var5 = var3.getX() + var1[var4][0];
            int var6 = var3.getY() + var1[var4][1];
            int var7 = var3.getZ() + var1[var4][2];
            if (!ЕД.contains(BlockPos.asLong(var5, var6, var7))) {
               int var8 = var4 / 2;
               boolean var9 = var4 % 2 == 0;
               var0.add(new RwHelperModule.FaceSpec(var3.getX(), var3.getY(), var3.getZ(), var8, var9));
            }
         }
      }

      return List.copyOf(var0);
   }

   private int щ(
      BufferBuilder var1,
      Matrix4f var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      int var15
   ) {
      Vector4f var16 = ColorUtils.normalizedArgb(var15);
      this.р(var1, var2, var3, var4, var5, var16);
      this.р(var1, var2, var6, var7, var8, var16);
      this.р(var1, var2, var9, var10, var11, var16);
      this.р(var1, var2, var12, var13, var14, var16);
      return 4;
   }

   private void ЦЯ() {
      if (MC.player != null) {
         BlockPos var1 = MC.player.blockPosition();
         ChatMessages.sendText("! " + var1.getX() + " " + var1.getY() + " " + var1.getZ());
      }
   }

   private void method_449__void(UUID var1) {
      for (RwHelperModule.TargetState var3 : this.Зи) {
         if (var3.а.equals(var1)) {
            var3.ж7();
            return;
         }
      }

      this.Зи.add(new RwHelperModule.TargetState(var1));
      int var5 = 0;

      for (RwHelperModule.TargetState var4 : this.Зи) {
         if (!var4.дI()) {
            var5++;
         }
      }

      if (var5 > 2) {
         for (RwHelperModule.TargetState var8 : this.Зи) {
            if (!var8.дI()) {
               var8.жц();
               break;
            }
         }
      }
   }

   private boolean ш(KeybindSetting var1, int var2) {
      return var1.getValue() >= 0 && var1.getValue() == var2;
   }

   private boolean method_35_42b() {
      return this.renderAntiFlightSetting.getValue() && this.ЕФ != null && (this.必西 || this.х必 >= 0L);
   }

   private Player method_449__Player_z1vgfo(UUID var1) {
      if (MC.level != null && var1 != null) {
         for (Player var3 : MC.level.players()) {
            if (var3.getUUID().equals(var1) && var3 != MC.player) {
               return var3;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private int щ(ReallyWorldSpecialItems.ProductKind var1) {
      if (MC.player != null && var1 != null) {
         if (ReallyWorldSpecialItems.必(MC.player.getOffhandItem()) == var1) {
            return 40;
         } else {
            for (int var2 = 0; var2 < 36; var2++) {
               if (ReallyWorldSpecialItems.必(MC.player.getInventory().getItem(var2)) == var1) {
                  return var2;
               }
            }

            return -1;
         }
      } else {
         return -1;
      }
   }

   private boolean кш(ItemStack var1) {
      return !var1.isEmpty() && var1.is(Items.PLAYER_HEAD) && ReallyWorldSpecialItems.Х2(StringUtil.stripColor(var1.getHoverName().getString())).equals(ЕIС);
   }

   private int щ(BufferBuilder var1, Matrix4f var2, Vec3 var3, float var4) {
      Vec3 var5 = this.ЕФ;
      if (this.必西) {
         var5 = MC.player.getPosition(var4);
      }

      float var6 = (float)(var5.x - var3.x);
      float var7 = (float)(var5.z - var3.z);
      float var8 = (float)(var5.y - var3.y) + 0.03F;
      float var9 = Mth.clamp((float)(System.currentTimeMillis() - this.хх) / 420.0F, 0.0F, 1.0F);
      float var10 = this.х必 < 0L ? 0.0F : Mth.clamp((float)(System.currentTimeMillis() - this.х必) / 380.0F, 0.0F, 1.0F);
      float var11 = this.кд(var9) * (1.0F - this.кд(var10));
      if (var11 <= 0.01F) {
         return 0;
      } else {
         float var12 = 16.0F * (0.72F + 0.28F * this.к衣(var9));
         float var13 = var12 - 0.24F;
         int var14 = ThemeEditor.Я(ThemeColorRole.MAIN);
         int var15 = ColorUtils.lerpRgba(var14, -10696449, 0.35F);
         int var16 = 弟(var15, 0.14F * var11);
         int var17 = 弟(var14, 0.85F * var11);
         int var18 = 0;
         short var19 = 128;

         for (int var20 = 0; var20 < var19; var20++) {
            double var21 = (Math.PI * 2) * (double)var20 / (double)var19;
            double var23 = (Math.PI * 2) * (double)(var20 + 1) / (double)var19;
            float var25 = (float)Math.cos(var21);
            float var26 = (float)Math.sin(var21);
            float var27 = (float)Math.cos(var23);
            float var28 = (float)Math.sin(var23);
            float var29 = var6 + var25 * var12;
            float var30 = var7 + var26 * var12;
            float var31 = var6 + var27 * var12;
            float var32 = var7 + var28 * var12;
            var18 += this.щ(var1, var2, var6, var8, var7, var29, var8, var30, var31, var8, var32, var6, var8, var7, var16);
            var18 += this.щ(
               var1,
               var2,
               var6 + var25 * var13,
               var8 + 0.01F,
               var7 + var26 * var13,
               var29,
               var8 + 0.01F,
               var30,
               var31,
               var8 + 0.01F,
               var32,
               var6 + var27 * var13,
               var8 + 0.01F,
               var7 + var28 * var13,
               var17
            );
            var18 += this.щ(var1, var2, var29, var8, var30, var31, var8 + 0.12F, var32, var17, var17);
         }

         return var18;
      }
   }

   private static long щ(int var0, int var1, int var2) {
      return ((long)(var0 + 512) & 1023L) << 20 | ((long)(var1 + 512) & 1023L) << 10 | (long)(var2 + 512) & 1023L;
   }

   private void ЦН() {
      if (!this.Нр.getValue()) {
         this.Ю = null;
      } else {
         Player var1 = this.method_442__Player_z1vgfo();
         if (var1 == null) {
            this.Ю = null;
         } else if (this.field_417__RwHelperModule_F3gIUKIvEW794NYA_1ljo9iw == RwHelperModule.UsePhase.IDLE
            && MC.gui.screen() == null
            && !MC.player.isShiftKeyDown()
            && !MC.options.keyShift.isDown()
            && !MC.player.isUsingItem()
            && !var1.getUUID().equals(this.Ю)
            && System.currentTimeMillis() >= this.ха) {
            int var2 = this.шр();
            if (var2 != -1) {
               ItemStack var3 = var2 == 40 ? MC.player.getOffhandItem() : MC.player.getInventory().getItem(var2);
               if (!MC.player.getCooldowns().isOnCooldown(var3)) {
                  this.т = var1;
                  this.ха = System.currentTimeMillis() + 3000L;
                  this.field_417__RwHelperModule_F3gIUKIvEW794NYA_1ljo9iw = RwHelperModule.UsePhase.SWAP_OFFHAND;
                  this.хс = System.currentTimeMillis();
               }
            }
         }
      }
   }

   private void р(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, Vector4f var6) {
      var1.addVertex(var2, var3, var4, var5).setUv(0.0F, 0.0F).setColor(var6.x, var6.y, var6.z, var6.w);
   }

   private boolean 弟(Player var1) {
      if (var1 != MC.player
         && var1.isAlive()
         && !var1.isSpectator()
         && !var1.isRemoved()
         && !(var1.getHealth() <= 0.0F)
         && !(var1.getHealth() >= 2.5F)
         && !(var1.getAbsorptionAmount() > 2.0F)
         && !(MC.player.distanceToSqr(var1) > 100.0)) {
         MobEffectInstance var2 = var1.getEffect(MobEffects.RESISTANCE);
         return var2 == null || var2.getAmplifier() < 1;
      } else {
         return false;
      }
   }

   private Player method_442__Player_z1vgfo() {
      ModuleRegistry var1 = DimasikClient.getInstance().getManagers().getModules();
      return var1.getAttackAura().isEnabled() && var1.getAttackAura().method_420__LivingEntity_2zo57r() instanceof Player var2 && this.弟(var2) ? var2 : null;
   }

   private void Ць() {
      if (this.field_417__giLXfaGuyMgwnvB9_vj1DouvFHSHH1tbC_umc9wg == null && this.т == null) {
         this.Ц诶();
      } else if (this.method_35_423()) {
         this.field_417__RwHelperModule_F3gIUKIvEW794NYA_1ljo9iw = RwHelperModule.UsePhase.SNEAK;
         this.хс = System.currentTimeMillis();
      } else {
         int var1 = this.т != null ? this.шр() : this.щ(this.field_417__giLXfaGuyMgwnvB9_vj1DouvFHSHH1tbC_umc9wg);
         if (var1 == -1) {
            if (this.field_417__giLXfaGuyMgwnvB9_vj1DouvFHSHH1tbC_umc9wg != null) {
               ChatMessages.show(this.field_417__giLXfaGuyMgwnvB9_vj1DouvFHSHH1tbC_umc9wg.lУ() + " не найдена");
            }

            this.Ц诶();
         } else if (var1 == 40) {
            this.field_417__RwHelperModule_F3gIUKIvEW794NYA_1ljo9iw = RwHelperModule.UsePhase.SNEAK;
            this.хс = System.currentTimeMillis();
         } else {
            this.Рб = this.И(var1);
            MC.gameMode.handleContainerInput(MC.player.containerMenu.containerId, this.Рб, 40, ContainerInput.SWAP, MC.player);
            if (MC.gui.screen() == null) {
               MC.player.connection.send(new ServerboundContainerClosePacket(MC.player.containerMenu.containerId));
            }

            this.field_417__RwHelperModule_F3gIUKIvEW794NYA_1ljo9iw = RwHelperModule.UsePhase.SNEAK;
            this.хс = System.currentTimeMillis();
         }
      }
   }

   private void ЦЛ() {
      if (this.必Б) {
         if (MC.options != null) {
            MC.options.keyShift.setDown(false);
         }

         this.必Б = false;
      }
   }

   private static boolean ш(ReallyWorldSpecialItems.ProductKind var0) {
      return var0 == ReallyWorldSpecialItems.ProductKind.TRAP
         || var0 == ReallyWorldSpecialItems.ProductKind.ENDER_TRAP
         || var0 == ReallyWorldSpecialItems.ProductKind.STONE_TRAP
         || var0 == ReallyWorldSpecialItems.ProductKind.HELL_TRAP;
   }

   public float шТ() {
      return this.targetDistanceSetting.getValue();
   }

   private void ЦЗ() {
      boolean var1 = ReallyWorldSpecialItems.必().method_5fc5__boolean(ReallyWorldSpecialItems.ProductKind.ANTI_FLIGHT);
      long var2 = System.currentTimeMillis();
      if (var1 && !this.必К && MC.player != null) {
         this.必西 = true;
         this.хх = var2;
         this.х必 = -1L;
         this.ЕФ = MC.player.position();
      }

      this.必К = var1;
      if (this.必西 || this.х必 >= 0L) {
         boolean var4 = this.必西 && var2 - this.хх < 60000L;
         if (var4 && MC.player != null) {
            this.ЕФ = MC.player.position();
         } else {
            if (this.必西) {
               this.必西 = false;
               this.х必 = var2;
            }

            if (this.х必 >= 0L && var2 - this.х必 >= 380L) {
               this.Цю();
            }
         }
      }
   }

   private int щ(
      BufferBuilder var1, Matrix4f var2, Vec3 var3, BlockPos var4, int var5, boolean var6, float var7, float var8, float var9, float var10, int var11
   ) {
      float var12 = 0.04F;
      float var13 = this.Р((float)var4.getX() + var12, var7, var10) - (float)var3.x;
      float var14 = this.Р((float)var4.getX() + 1.0F - var12, var7, var10) - (float)var3.x;
      float var15 = this.Р((float)var4.getY() + var12, var8, var10) - (float)var3.y;
      float var16 = this.Р((float)var4.getY() + 1.0F - var12, var8, var10) - (float)var3.y;
      float var17 = this.Р((float)var4.getZ() + var12, var9, var10) - (float)var3.z;
      float var18 = this.Р((float)var4.getZ() + 1.0F - var12, var9, var10) - (float)var3.z;
      Vector4f var19 = ColorUtils.normalizedArgb(var11);
      switch (var5) {
         case 0:
            float var22 = var6 ? var14 : var13;
            this.ш(var1, var2, var22, var15, var17, var22, var16, var17, var22, var16, var18, var22, var15, var18, var19);
            break;
         case 1:
            float var21 = var6 ? var16 : var15;
            this.ш(var1, var2, var13, var21, var17, var14, var21, var17, var14, var21, var18, var13, var21, var18, var19);
            break;
         default:
            float var20 = var6 ? var18 : var17;
            this.ш(var1, var2, var13, var15, var20, var14, var15, var20, var14, var16, var20, var13, var16, var20, var19);
      }

      return 4;
   }

   private void ЦЪ() {
      if (MC.options != null) {
         this.必Б = true;
         MC.options.keyShift.setDown(true);
      }
   }

   public void кз(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundContainerClosePacket && this.НР.getValue()) {
         var1.setCancelled(true);
      }
   }

   @Override
   public void onDisable() {
      this.Ц诶();
      this.Цю();
      this.必К = false;
      this.Зи.clear();
   }

   private void Ц(AttackEntityEvent var1) {
      if (var1.getStage() == AttackEntityEvent.Stage.POST
         && var1.getPlayer() == MC.player
         && var1.getTarget() instanceof Player var2
         && var2.isAlive()
         && !var2.isSpectator()
         && this.method_449__giLXfaGuyMgwnvB9_vj1DouvFHSHH1tbC_umc9wg() != null
         && !(MC.player.distanceTo(var2) > this.targetDistanceSetting.getValue() + 1.5F)) {
         this.method_449__void(var2.getUUID());
      }
   }

   private static List<BlockPos> кА() {
      LinkedHashSet var0 = new LinkedHashSet();
      double var1 = 3.5;
      double var3 = 1.0 / var1;
      int var5 = (int)Math.ceil(var1);

      label47:
      for (int var6 = 0; var6 <= var5; var6++) {
         double var7 = (double)var6 * var3;
         double var9 = (double)(var6 + 1) * var3;

         for (int var11 = 0; var11 <= var5; var11++) {
            double var12 = (double)var11 * var3;
            double var14 = (double)(var11 + 1) * var3;

            for (int var16 = 0; var16 <= var5; var16++) {
               double var17 = (double)var16 * var3;
               double var19 = (double)(var16 + 1) * var3;
               if (ъ(var7, var12, var17) > 1.0) {
                  if (var16 == 0) {
                     if (var11 == 0) {
                        return List.copyOf(var0);
                     }
                     continue label47;
                  }
                  break;
               }

               if (!(ъ(var9, var12, var17) <= 1.0) || !(ъ(var7, var14, var17) <= 1.0) || !(ъ(var7, var12, var19) <= 1.0)) {
                  var0.add(new BlockPos(var6, var11, var16));
                  var0.add(new BlockPos(-var6, var11, var16));
                  var0.add(new BlockPos(var6, -var11, var16));
                  var0.add(new BlockPos(var6, var11, -var16));
                  var0.add(new BlockPos(-var6, -var11, var16));
                  var0.add(new BlockPos(var6, -var11, -var16));
                  var0.add(new BlockPos(-var6, var11, -var16));
                  var0.add(new BlockPos(-var6, -var11, -var16));
               }
            }
         }
      }

      return List.copyOf(var0);
   }

   static {
      float var0 = Float.POSITIVE_INFINITY;
      float var1 = Float.NEGATIVE_INFINITY;

      for (BlockPos var3 : Зю) {
         var0 = Math.min(var0, (float)var3.getY());
         var1 = Math.max(var1, (float)var3.getY() + 1.0F);
      }

      Шн = var0;
      Ш_ = var1;
   }

   private static record Bounds(float x1, float y1, float z1, float x2, float y2, float z2) {
   }

   private static record FaceSpec(int ox, int oy, int oz, int axis, boolean positive) {
   }

   private static final class TargetState {
      private final UUID а;
      private final long ЕЛ;
      private long ЕO;
      private long ЕТ = -1L;
      private double ЕЦ;
      private double Е4;
      private double Ея;
      private int НТ;
      private static final long хьм = -1L;
      private static final long хьь = -1L;
      private static final long хьи = 380L;
      private static final float хье = 420.0F;
      private static final float хьМ = 380.0F;
      private static final float хьч = 6.0F;
      private static final float хьп = 15.0F;
      private static final float хьЫ = 10.0F;
      private static final float хь诶 = 6.0F;
      private static final float хьБ = 15.0F;
      private static final float хь西 = 10.0F;
      private static final float хьК = (float) Math.PI;
      private static final float хь弟 = 0.035F;
      private static final float хьО = 0.72F;
      private static final float хьВ = 0.28F;
      private static final float хьЬ = 0.08F;

      private float юЩ() {
         float var1 = this.юЫ();
         float sx = 1.0F - var1;
         return 1.0F - sx * sx * sx;
      }

      private boolean дI() {
         return this.ЕТ >= 0L;
      }

      private boolean дЩ() {
         return this.ЕТ >= 0L && System.currentTimeMillis() - this.ЕТ >= 380L;
      }

      private float юI() {
         float var1 = this.юЫ();
         float var2 = 1.0F - var1;
         float var3 = 1.0F - var2 * var2 * var2;
         float var4 = Mth.sin((double)(var1 * (float) Math.PI)) * 0.035F;
         return 0.72F + var3 * 0.28F + var4 + this.юП() * 0.08F;
      }

      private void н(double var1, double var3, double var5, int var7) {
         this.ЕЦ = var1;
         this.Е4 = var3;
         this.Ея = var5;
         this.НТ = var7;
      }

      private TargetState(UUID var1) {
         this.а = var1;
         long var2 = System.currentTimeMillis();
         this.ЕЛ = var2;
         this.ЕO = var2;
      }

      private void ж7() {
         this.ЕO = System.currentTimeMillis();
         this.ЕТ = -1L;
      }

      private float юЫ() {
         return Mth.clamp((float)(System.currentTimeMillis() - this.ЕЛ) / 420.0F, 0.0F, 1.0F);
      }

      private float юП() {
         return this.ЕТ < 0L ? 0.0F : Mth.clamp((float)(System.currentTimeMillis() - this.ЕТ) / 380.0F, 0.0F, 1.0F);
      }

      private float юС() {
         float var1 = this.юЫ();
         var1 = var1 * var1 * var1 * (var1 * (var1 * 6.0F - 15.0F) + 10.0F);
         float var2 = this.юП();
         var2 = var2 * var2 * var2 * (var2 * (var2 * 6.0F - 15.0F) + 10.0F);
         return var1 * (1.0F - var2);
      }

      private void жц() {
         if (this.ЕТ < 0L) {
            this.ЕТ = System.currentTimeMillis();
         }
      }
   }

   private static enum UsePhase {
      IDLE,
      USE_TRAP,
      RESTORE_TRAP,
      SWAP_OFFHAND,
      SNEAK,
      RESTORE_OFFHAND;
   }
}
