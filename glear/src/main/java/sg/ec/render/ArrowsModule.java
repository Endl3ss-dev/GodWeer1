package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class ArrowsModule extends Module {
   private static final String MODULE_NAME = new String("Arrows");
   private static final String MODULE_DESCRIPTION = new String("Указатели на игроков");
   private final ModeSetting styleSetting;
   private PlasmaArrowRenderer plasmaRenderer;
   private final long Зл;
   private final MultiToggleSetting displaySetting;
   private final MultiToggleSetting optionsSetting;
   private final SliderSetting sizeSetting;
   private final ColorSetting groupPlayerColorSetting;
   private final ColorSetting friendColorSetting;
   private final Map<Integer, Vec3> field_33;
   private final Map<Integer, Vec3> 衣;
   private final List<ArrowsModule.ArrowState> В;
   private final Matrix4f л;
   private final Matrix4f Д;
   private final Vector4i field_417__Vector4i_j3d7qw;
   private long ЗД;
   private int Щб;
   private int ЩС;
   private int Щд;
   private String Щз;
   private final TimedAnimation timedAnimation;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private static final String ЩМш = new String("Стиль");
   private static final String ЩМц = new String("Обычные");
   private static final String ЩчЕ = new String("Плазма");
   private static final String ЩчЗ = new String("Отображать");
   private static final String ЩчН = new String("Игроков");
   private static final String ЩчЩ = new String("Голых");
   private static final String Щча = new String("Невидимых");
   private static final String Щчс = new String("Друзей");
   private static final String Щчх = new String("Игроков группы");
   private static final String Щч必 = new String("Настройки");
   private static final String ЩчП = new String("Имя");
   private static final String Щчф = new String("Дистанция");
   private static final String Щчл = new String("Размер");
   private static final String ЩчР = new String("Цвет игроков группы");
   private static final String Щчр = new String("Цвет друзей");
   private static final float ЩчД = 5.0F;
   private static final float ЩчШ = 0.1F;
   private static final String Щчт = new String("never-rendered");
   private static final int Щчз = -9840385;
   private static final String Щчг = new String("Settings");
   private static final int ЩчГ = -9840385;
   private static final String ЩчЖ = new String("Settings");
   private static final float ЩчА = 6.6667F;
   private static final String ЩчЭ = new String("Плазма");
   private static final String ЩчЙ = new String("Пламя");
   private static final String ЩчФ = new String("Энергия");
   private static final String ЩчЮ = new String("Пламя №26");
   private static final String Щчъ = new String("Стрела №31");
   private static final String ЩчЛ = new String("Плазма");
   private static final String ЩчO = new String("arrows-frame");
   private static final String ЩчЧ = new String("no-world-or-player");
   private static final String Щчв = new String("ARROWS_SKIP");
   private static final long ЩчТ = 5000L;
   private static final String ЩчЪ = new String("Имя");
   private static final String Щчй = new String("Дистанция");
   private static final float Щчж = 0.1F;
   private static final float Щчщ = 0.5F;
   private static final float Щч7 = 0.5F;
   private static final float Щчl = 30.0F;
   private static final float Щчо = 6.0F;
   private static final String ЩчЯ = new String("Игроков группы");
   private static final String ЩчЦ = new String("rendering");
   private static final String Щч4 = new String("party-visibility-off");
   private static final String Щчя = new String("ARROWS_READ");
   private static final String Щч5 = new String("ARROW_FILTER");
   private static final String Щчэ = new String("ARROW_FILTER");
   private static final String Щч2 = new String("ARROW_QUEUE");
   private static final String Щч6 = new String("ARROW_FILTER");
   private static final String Щч8 = new String("ARROW_FILTER");
   private static final String Щчю = new String("ARROW_DEDUP");
   private static final String Щчм = new String("ARROW_QUEUE");
   private static final String Щчь = new String("loaded-entity");
   private static final String Щчи = new String("stored-irc-position");
   private static final String Щче = new String("no-arrow-entries");
   private static final String ЩчМ = new String("party-visibility-off");
   private static final String Щчч = new String("ARROWS_EMPTY");
   private static final String Щчп = new String("Плазма");
   private static final String ЩчУ = new String("ARROW_SUBMIT");
   private static final String Щч3 = new String("batch-completed");
   private static final float ЩчЫ = -1.0F;
   private static final float Щч诶 = 1.0E9F;
   private static final float ЩчБ = 4096.0F;
   private static final float Щч西 = 1.6632F;
   private static final float ЩчК = 0.5F;
   private static final float Щч弟 = 0.5F;
   private static final float ЩчО = 1.37F;
   private static final float ЩчВ = 0.5F;
   private static final float ЩчЬ = 0.5F;
   private static final String Щч衣 = new String("ARROWS_BATCH_END");
   private static final float Щчб = 0.5F;
   private static final float ЩчС = 20.0F;
   private static final float Щчд = 14.0F;
   private static final float ЩчИ = 0.5F;
   private static final float Щч9 = 13.0F;
   private static final float Щчк = 6.0F;
   private static final String ЩчХ = new String("ARROWS_ENABLE");
   private static final String Щч1 = new String("ARROWS_DISABLE");
   private static final String ЩчI = new String("ARROW_FILTER");
   private static final String Щчш = new String("ARROW_FILTER");
   private static final double Щчн = 90.0;
   private static final float Щч_ = 60.0F;
   private static final float Щч0 = 1.15F;
   private static final float Щчу = 0.5F;
   private static final String Щчц = new String("Игроков группы");
   private static final int Щчы = -43691;
   private static final String ЩпЩ = new String("Невидимых");
   private static final String Щпа = new String("Голых");
   private static final long ЩпЕ = -1L;
   private static final long ЩпЗ = 1000000L;
   private static final int ЩпН = -16777216;
   private static final String Щпс = new String("Игроков группы");
   private static final String Щпх = new String("Друзей");
   private static final String Щп必 = new String("Голых");
   private static final String ЩпП = new String("Игроков");
   private static final String Щпф = new String("Друзей");
   private static final String Щпл = new String("Игроков группы");
   private static final String ЩпД = new String("^\\w{3,16}$");
   private static final String ЩпШ = new String("hud/arrow");
   private static final Pattern ъ = Pattern.compile(ЩпД);
   private static final Identifier field_433__Identifier_1cexznr = ResourceIdentifiers.image(ЩпШ);

   public String method_30_44a() {
      return "arrowsEnabled="
         + this.isEnabled()
         + " partyVisible="
         + this.displaySetting.isSelected(Щчц)
         + " stored="
         + this.Щб
         + " queued="
         + this.ЩС
         + " submitted="
         + this.Щд
         + " frame="
         + this.Щз
         + " renderAgeMs="
         + (this.ЗД == 0L ? -1L : (System.nanoTime() - this.ЗД) / 1000000L);
   }

   private boolean Р(Entity var1) {
      if (var1 instanceof Player var2 && var2 != MC.player && var2.getId() != 1337 && !var2.isRemoved() && var2.isAlive() && !var2.isSpectator()) {
         String var3 = var2.getGameProfile().name();
         if (!ъ.matcher(var3).matches()) {
            return false;
         }

         if (var2.isInvisible() && !this.displaySetting.isSelected(ЩпЩ)) {
            return false;
         }

         boolean var4 = var2.getItemBySlot(EquipmentSlot.HEAD).isEmpty()
            && var2.getItemBySlot(EquipmentSlot.CHEST).isEmpty()
            && var2.getItemBySlot(EquipmentSlot.LEGS).isEmpty()
            && var2.getItemBySlot(EquipmentSlot.FEET).isEmpty();
         if (var4 && !this.displaySetting.isSelected(Щпа)) {
            return false;
         }

         if (PartyController.method_418__lPc430LIkyo22MjR_waxm6x().method_418__boolean(var2.getUUID(), var3)) {
            return this.displaySetting.isSelected(Щпс);
         }

         if (DimasikClient.getInstance().getManagers().getFriends().containsName(var3)) {
            return this.displaySetting.isSelected(Щпх);
         }

         return var4 ? this.displaySetting.isSelected(Щп必) : this.displaySetting.isSelected(ЩпП);
      }

      return false;
   }

   @Override
   public void onDisable() {
      PartyTrace.log(Щч1, this.method_30_44a());
      this.field_33.clear();
      this.衣.clear();
   }

   @Override
   public void loadSettings(JsonObject var1) {
      if (var1 != null && var1.has(Щчг)) {
         JsonObject var2 = var1.getAsJsonObject(ЩчЖ);
         if (var2.has(this.styleSetting.getName())) {
            String var3 = var2.get(this.styleSetting.getName()).getAsString();
            if (Set.of(ЩчЭ, ЩчЙ, ЩчФ, ЩчЮ, Щчъ).contains(var3)) {
               var2.addProperty(this.styleSetting.getName(), ЩчЛ);
            }
         }
      }

      super.loadSettings(var1);
   }

   @Override
   public void onEnable() {
      PartyTrace.log(ЩчХ, this.method_30_44a());
   }

   private void method_34(PlayerTickEvent var1) {
      if (MC.level != null && MC.player != null) {
         for (Player var3 : MC.level.players()) {
            if (var3 != MC.player && this.Р(var3)) {
               this.field_33.put(var3.getId(), this.衣.getOrDefault(var3.getId(), var3.position()));
               this.衣.put(var3.getId(), var3.position());
            }
         }

         this.field_33.keySet().removeIf(var1x -> MC.level.getEntity(var1x) == null || !this.Р(MC.level.getEntity(var1x)));
         this.衣.keySet().removeIf(var1x -> MC.level.getEntity(var1x) == null || !this.Р(MC.level.getEntity(var1x)));
      }
   }

   public ArrowsModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.styleSetting = new ModeSetting(ЩМш, new SettingOption(ЩМц), new SettingOption(ЩчЕ));
      this.Зл = System.nanoTime();
      this.displaySetting = new MultiToggleSetting(
         ЩчЗ,
         new SettingOption(ЩчН, true),
         new SettingOption(ЩчЩ, true),
         new SettingOption(Щча, true),
         new SettingOption(Щчс, true),
         new SettingOption(Щчх, true)
      );
      this.optionsSetting = new MultiToggleSetting(Щч必, new SettingOption(ЩчП, true), new SettingOption(Щчф, true));
      this.sizeSetting = new SliderSetting(Щчл, 2.0F, 1.0F, 5.0F).withStep(0.1F);
      this.groupPlayerColorSetting = new ColorSetting(ЩчР, true, -9840385).visibleWhen(() -> this.displaySetting.isSelected(Щпл));
      this.friendColorSetting = new ColorSetting(Щчр, true, -9840385).visibleWhen(() -> this.displaySetting.isSelected(Щпф));
      this.field_33 = new HashMap<>();
      this.衣 = new HashMap<>();
      this.В = new ArrayList<>();
      this.л = new Matrix4f();
      this.Д = new Matrix4f();
      this.field_417__Vector4i_j3d7qw = new Vector4i();
      this.Щз = Щчт;
      this.timedAnimation = new TimedAnimation(0.0F, 6.6667F, DoubleEasings.QUAD_OUT);
      this.playerTickEventListener = this::method_34;
      this.hudRenderEventListener = this::е;
      this.addSettings(
         new Setting[]{this.styleSetting, this.displaySetting, this.optionsSetting, this.friendColorSetting, this.groupPlayerColorSetting, this.sizeSetting}
      );
   }

   private int method_30(Entity var1, int var2) {
      if (var1 instanceof Player var3) {
         return DimasikClient.getInstance().getManagers().getFriends().containsName(var3.getGameProfile().name())
            ? this.friendColorSetting.getValue()
            : var2 | 0xFF000000;
      } else {
         return -1;
      }
   }

   private void е(HudRenderEvent var1) {
      this.ЗД = System.nanoTime();
      this.ЩС = 0;
      this.Щд = 0;
      boolean var2 = PartyTrace.shouldLog(ЩчO, 5000L);
      if (MC.level != null && MC.player != null) {
         this.timedAnimation.update(this.timedAnimation.getTarget());
         float var3 = MC.gameRenderer.mainCamera().yRot();
         if (Math.abs(var3 - this.timedAnimation.getTarget()) >= 0.1F) {
            this.timedAnimation.update(var3);
         }

         float var4 = MC.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         double var5 = Mth.lerp((double)var4, MC.player.xOld, MC.player.getX());
         double var7 = Mth.lerp((double)var4, MC.player.zOld, MC.player.getZ());
         float var9 = this.sizeSetting.getValue();
         int var10 = MC.getWindow().getScreenWidth();
         int var11 = MC.getWindow().getScreenHeight();
         float var12 = (float)var10 * 0.5F;
         float var13 = (float)var11 * 0.5F;
         float var14 = 30.0F * var9;
         float var15 = (float)var10 / (float)var11;
         float var16 = this.timedAnimation.getValue();
         int var17 = ThemeEditor.Я(ThemeColorRole.MAIN);
         int var18 = Math.max(1, Math.round(6.0F * var9));
         boolean var19 = this.optionsSetting.isSelected(ЩчЪ);
         boolean var20 = this.optionsSetting.isSelected(Щчй);
         int var21 = 0;
         PartyController var22 = PartyController.method_418__lPc430LIkyo22MjR_waxm6x();
         boolean var23 = this.displaySetting.isSelected(ЩчЯ);
         this.Щб = var22.method_445__Map_i9eozg().size();
         this.Щз = var23 ? ЩчЦ : Щч4;
         if (var2) {
            PartyTrace.log(Щчя, this.method_30_44a() + " viewport=" + var10 + "x" + var11);
         }

         HashSet var24 = new HashSet();

         for (Player var26 : MC.level.players()) {
            if (var26 != MC.player && var26.getId() != 1337 && !var26.isRemoved()) {
               String var27 = var26.getGameProfile().name();
               boolean var28 = var22.method_418__boolean(var26.getUUID(), var27);
               if (var28) {
                  var24.add(var26.getUUID());
               }

               if (var28 && !var23) {
                  if (var2) {
                     PartyTrace.log(Щч5, "reason=party-visibility-off loaded=true uuid=" + var26.getUUID());
                  }
               } else if (this.Р(var26)) {
                  if (!ъ.matcher(var27).matches()) {
                     if (var2 && var28) {
                        PartyTrace.log(Щчэ, "reason=invalid-player-name name=" + var27);
                     }
                  } else {
                     Vec3 var29 = this.衣.getOrDefault(var26.getId(), var26.position());
                     Vec3 var30 = this.field_33.getOrDefault(var26.getId(), var29);
                     double var31 = Mth.lerp((double)var4, var30.x, var29.x) - var5;
                     double var33 = Mth.lerp((double)var4, var30.z, var29.z) - var7;
                     int var35 = var21;
                     String var36 = var28 ? var22.method_418__String_10kvj7p(var26.getUUID(), var27) : var27;
                     var21 = this.method_30(
                        var21,
                        var27,
                        var36,
                        var31,
                        var33,
                        var16,
                        var12,
                        var13,
                        var9,
                        var14,
                        var10,
                        var11,
                        var17,
                        var18,
                        var19,
                        var20,
                        var28,
                        var2 && var28,
                        var26
                     );
                     if (var21 > var35 && var28) {
                        this.В.get(var35).必8 = true;
                        this.ЩС++;
                        if (var2) {
                           PartyTrace.log(Щч2, "source=loaded-member uuid=" + var26.getUUID() + " name=" + var27);
                        }
                     }
                  }
               }
            }
         }

         long var38 = System.nanoTime();

         for (PartyStateStore.PositionState var41 : var22.method_445__Map_i9eozg().values()) {
            if (!var23) {
               if (var2) {
                  PartyTrace.log(Щч6, "reason=party-visibility-off stored=" + this.Щб);
               }
               break;
            }

            PartyPosition var43 = var41.getPosition();
            if (var43.uuid().equals(MC.player.getUUID())) {
               if (var2) {
                  PartyTrace.log(Щч8, "reason=self-uuid uuid=" + var43.uuid());
               }
            } else if (var24.contains(var43.uuid())) {
               if (var2) {
                  PartyTrace.log(Щчю, "reason=loaded-party-member-priority uuid=" + var43.uuid());
               }
            } else {
               boolean var45 = var22.И(var43);
               if (var45) {
                  Player var48 = MC.level.getPlayerByUUID(var43.uuid());
                  if (var48 == null || this.Р(var48)) {
                     double var32 = var41.Ы(var38);
                     double var34 = var41.诶(var38);
                     if (var48 != null && !var48.isRemoved()) {
                        Vec3 var58 = this.衣.getOrDefault(var48.getId(), var48.position());
                        Vec3 var37 = this.field_33.getOrDefault(var48.getId(), var58);
                        var32 = Mth.lerp((double)var4, var37.x, var58.x);
                        var34 = Mth.lerp((double)var4, var37.z, var58.z);
                     }

                     int var59 = var21;
                     var21 = this.method_30(
                        var21,
                        var43.name(),
                        var43.member(),
                        var32 - var5,
                        var34 - var7,
                        var16,
                        var12,
                        var13,
                        var9,
                        var14,
                        var10,
                        var11,
                        var17,
                        var18,
                        var19,
                        var20,
                        true,
                        var2,
                        var48
                     );
                     if (var21 > var59) {
                        ArrowsModule.ArrowState var60 = this.В.get(var59);
                        var60.必8 = true;
                        this.ЩС++;
                        if (var2) {
                           PartyTrace.log(
                              Щчм,
                              "irc="
                                 + var43.member()
                                 + " uuid="
                                 + var43.uuid()
                                 + " source="
                                 + (var48 != null && !var48.isRemoved() ? Щчь : Щчи)
                                 + " localWorld="
                                 + var45
                                 + " worldXZ="
                                 + var32
                                 + ","
                                 + var34
                                 + " screenXY="
                                 + var60.Ш弟
                                 + ","
                                 + var60.ШО
                                 + " angle="
                                 + var60.ШЬ
                                 + " alpha="
                                 + (var60.Рг >>> 24)
                           );
                        }
                     }
                  }
               }
            }
         }

         if (var21 == 0) {
            this.Щз = var23 ? Щче : ЩчМ;
            if (var2) {
               PartyTrace.log(Щчч, this.method_30_44a());
            }
         } else {
            GuiRenderContext.setMatrix(this.л.identity());
            this.Д.set(GuiRenderContext.getMatrix());
            GuiDrawing.beginBatch(SdfFonts.medium());
            GuiDrawing.setLightningBlend(true);
            boolean var40 = this.styleSetting.is(Щчп);
            if (var40 && this.plasmaRenderer == null) {
               this.plasmaRenderer = new PlasmaArrowRenderer();
            }

            GpuTextureView var42 = var40 ? null : MC.getTextureManager().getTexture(field_433__Identifier_1cexznr).getTextureView();
            Matrix4f var44 = GuiRenderContext.getMatrix();

            for (int var46 = 0; var46 < var21; var46++) {
               ArrowsModule.ArrowState var49 = this.В.get(var46);
               float var51 = -1.0F + var49.Ш弟 * 2.0F / (float)var10;
               float var54 = 1.0F - var49.ШО * 2.0F / (float)var11;
               var44.set(this.Д)
                  .translate(var51, var54, 0.0F)
                  .scale(1.0F, var15, 1.0F)
                  .rotateZ((float)(-Math.toRadians((double)var49.ШЬ)))
                  .scale(1.0F, 1.0F / var15, 1.0F)
                  .translate(-var51, -var54, 0.0F);
               this.field_417__Vector4i_j3d7qw.set(var49.Рг);
               if (var40) {
                  float var56 = (float)(System.nanoTime() - this.Зл) / 1.0E9F % 4096.0F;
                  float var57 = var49.ШВ * 1.6632F;
                  this.plasmaRenderer.draw(var49.Ш弟 - var57 * 0.5F, var49.ШО - var57 * 0.5F, var57, var57, var49.Рг, var56 + (float)var46 * 1.37F);
               } else {
                  GuiDrawing.drawFlippedTexture(
                     var49.Ш弟 - var49.ШВ * 0.5F,
                     var49.ШО - var49.ШВ * 0.5F,
                     var49.ШВ + 1.0F,
                     var49.ШВ + 1.0F,
                     new Vector4f(0.0F),
                     new Vector4f(0.0F, 0.0F, 1.0F, 1.0F),
                     this.field_417__Vector4i_j3d7qw,
                     var42
                  );
               }

               if (var49.必8) {
                  this.Щд++;
                  if (var2) {
                     PartyTrace.log(
                        ЩчУ, "name=" + var49.лД + " screenXY=" + var49.Ш弟 + "," + var49.ШО + " texture=hud/arrow batch=true alpha=" + (var49.Рг >>> 24)
                     );
                  }
               }
            }

            var44.set(this.Д);
            GuiDrawing.setLightningBlend(false);

            for (int var47 = 0; var47 < var21; var47++) {
               ArrowsModule.ArrowState var50 = this.В.get(var47);
               if (var50.必2) {
                  float var52 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var50.лД, var50.РЖ);
                  GuiDrawing.drawText(SdfFonts.medium(), var50.лД, var50.Ш弟 - var52 * 0.5F, var50.ШО - (var40 ? 20.0F : 14.0F) * var50.ШУ, var50.РЖ, -1);
               }

               if (var50.必6) {
                  String var53 = var50.д2();
                  float var55 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var53, var50.РЖ);
                  GuiDrawing.drawText(SdfFonts.medium(), var53, var50.Ш弟 - var55 * 0.5F, var50.ШО + (var40 ? 13.0F : 6.0F) * var50.ШУ, var50.РЖ, -1);
               }
            }

            GuiDrawing.endBatch(SdfFonts.medium());
            var44.set(this.Д);
            this.Щз = Щч3;
            if (var2) {
               PartyTrace.log(Щч衣, "allEntries=" + var21 + " " + this.method_30_44a());
            }
         }
      } else {
         this.Щз = ЩчЧ;
         if (var2) {
            PartyTrace.log(Щчв, this.method_30_44a());
         }
      }
   }

   private int method_30(
      int var1,
      String var2,
      String var3,
      double var4,
      double var6,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      int var13,
      int var14,
      int var15,
      int var16,
      boolean var17,
      boolean var18,
      boolean var19,
      boolean var20,
      Player var21
   ) {
      float var22 = (float)(Math.toDegrees(Math.atan2(var6, var4)) - (double)var8 - 90.0);
      double var23 = Math.toRadians((double)var22);
      float var25 = 60.0F * var11 * (var19 ? 1.15F : 1.0F);
      float var26 = var9 + var25 * (float)Math.sin(var23);
      float var27 = var10 - var25 * (float)Math.cos(var23);
      float var28 = (var12 + 1.0F) * 0.5F;
      if (!(var26 + var28 <= 0.0F) && !(var26 - var28 >= (float)var13) && !(var27 + var28 <= 0.0F) && !(var27 - var28 >= (float)var14)) {
         int var29 = var19 ? this.groupPlayerColorSetting.getValue() : this.method_30(var21, var15);
         if (SelectedPlayerHighlight.isSelected(var2)) {
            var29 = -43691;
         }

         if (var29 >>> 24 == 0) {
            if (var20) {
               PartyTrace.log(Щчш, "reason=zero-color-alpha name=" + var2);
            }

            return var1;
         } else {
            ArrowsModule.ArrowState var30;
            if (var1 < this.В.size()) {
               var30 = this.В.get(var1);
            } else {
               var30 = new ArrowsModule.ArrowState();
               this.В.add(var30);
            }

            var30.В(
               var26,
               var27,
               var12,
               var22,
               var11,
               var29,
               var16,
               var3,
               (int)Mth.sqrt((float)(var4 * var4 + var6 * var6)),
               var17 && var3 != null && !var3.isBlank(),
               var18
            );
            return var1 + 1;
         }
      } else {
         if (var20) {
            PartyTrace.log(ЩчI, "reason=outside-viewport name=" + var2 + " screenXY=" + var26 + "," + var27);
         }

         return var1;
      }
   }

   private static final class ArrowState {
      private float Ш弟;
      private float ШО;
      private float ШВ;
      private float ШЬ;
      private float ШУ;
      private int Рг;
      private int РЖ;
      private String лД;
      private int РЭ;
      private int РЙ = Integer.MIN_VALUE;
      private String лШ;
      private boolean 必2;
      private boolean 必6;
      private boolean 必8;
      private static final int а5Щ = Integer.MIN_VALUE;

      private String д2() {
         if (this.РЭ != this.РЙ) {
            this.РЙ = this.РЭ;
            this.лШ = this.РЭ + "m";
         }

         return this.лШ;
      }

      private void В(float var1, float var2, float var3, float var4, float var5, int var6, int var7, String var8, int var9, boolean var10, boolean var11) {
         this.Ш弟 = var1;
         this.ШО = var2;
         this.ШВ = var3;
         this.ШЬ = var4;
         this.ШУ = var5;
         this.Рг = var6;
         this.РЖ = var7;
         this.лД = var8;
         this.РЭ = var9;
         this.必2 = var10;
         this.必6 = var11;
         this.必8 = false;
      }
   }
}
