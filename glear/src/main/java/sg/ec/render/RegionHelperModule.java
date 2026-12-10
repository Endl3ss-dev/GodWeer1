package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public final class RegionHelperModule extends Module {
   private static final String MODULE_NAME = new String("RegionHelper");
   private static final long сж = 500L;
   private final ModeSetting modeSetting;
   private final ModeSetting roleSetting;
   private final TextSetting friendNicknameSetting;
   private final SliderSetting Нч;
   private final ActionSetting startAddingSetting;
   private final ActionSetting stopAddingSetting;
   private boolean х1;
   private final ModeSetting rankSetting;
   private final ModeSetting regionSizeSetting;
   private final DiscreteSliderSetting З;
   private final BooleanSetting autoSetting;
   private final TextSetting baseNameSetting;
   private final SliderSetting rayHeightSetting;
   private final SliderSetting rayWidthSetting;
   private final ColorSetting firstPositionColorSetting;
   private final ColorSetting secondPositionColorSetting;
   private final ActionSetting restoreRaysSetting;
   private final List<RegionHelperModule.SelectionState> ЗO;
   private final Deque<RegionHelperModule.NameInput> Н;
   private long сщ;
   private boolean хн;
   private volatile boolean х_;
   private String фО;
   private int Д衣;
   private boolean х0;
   private int ДХ;
   private int Д1;
   private int Дн;
   private boolean ху;
   private ClientLevel field_32;
   private String фВ;
   private String фЬ;
   private int Д_;
   private boolean хI;
   private int Д0;
   private int Ду;
   private final EventListener<ClientWorldTickEvent> clientWorldTickEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private final EventListener<BlockDamageEvent> blockDamageEventListener;
   private final EventListener<UseItemOnBlockEvent> useItemOnBlockEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private static final String MODULE_DESCRIPTION = new String("Помощник разметки регионов по чанкам");
   private static final String Н_И = new String("Режим");
   private static final String Н_9 = new String("Разметка");
   private static final String Н_к = new String("Добавление в РГ");
   private static final String Н_3 = new String("Роль");
   private static final String Н_衣 = new String("Owner");
   private static final String Н_Х = new String("Member");
   private static final String Н_1 = new String("FriendNick");
   private static final String Н_н = new String("РГ");
   private static final String Н_у = new String("Начать добавление");
   private static final float Н__ = 200.0F;
   private static final float Н_0 = 1000.0F;
   private static final String Н_I = new String("Остановить добавление");
   private static final String Н_ы = new String("Donate");
   private static final String Н_ш = new String("Player");
   private static final String Н_ц = new String("Hero");
   private static final String Н0Е = new String("Titan");
   private static final String Н0З = new String("Avenger");
   private static final String Н0Н = new String("Overlord");
   private static final String Н0Щ = new String("Magister");
   private static final String Н0а = new String("Imperator");
   private static final String Н0с = new String("Dragon+");
   private static final String Н0х = new String("Region Size");
   private static final String Н0必 = new String("1x1 Chunk");
   private static final String Н0П = new String("2x2 Chunks");
   private static final String Н0ф = new String("3x3 Chunks");
   private static final String Н0л = new String("Count");
   private static final String Н0Ш = new String("Auto");
   private static final float Н0Д = 225.0F;
   private static final String Н0Р = new String("Base Name");
   private static final String Н0з = new String("base");
   private static final String Н0р = new String("Ray Height");
   private static final String Н0г = new String("Ray Width");
   private static final float Н0Г = 30.0F;
   private static final float Н0т = 20.0F;
   private static final float Н0А = 50.0F;
   private static final String Н0Ф = new String("Pos 1 Color");
   private static final float Н0Ж = 2.5F;
   private static final float Н0Э = 6.0F;
   private static final float Н0Й = 0.5F;
   private static final String Н0ъ = new String("Pos 2 Color");
   private static final int Н0Ю = -430899346;
   private static final String Н0O = new String("Restore Rays");
   private static final int Н0Л = -419476661;
   private static final String Н0Т = new String("Добавление в РГ");
   private static final String Н0Ч = new String("RegionHelper: включи модуль в режиме добавления и зайди на сервер.");
   private static final String Н0в = new String("[A-Za-z0-9_\\-]+");
   private static final String Н0ж = new String("[A-Za-z0-9_]{1,16}");
   private static final String Н0щ = new String("RegionHelper: укажи Base Name и FriendNick без пробелов; ник — до 16 символов.");
   private static final String Н07 = new String("Owner");
   private static final String Н0l = new String("/rg addowner ");
   private static final String Н0о = new String("/rg addmember ");
   private static final String Н0Ц = new String("§.");
   private static final double Н0Ъ = 0.5;
   private static final double Н0й = 0.5;
   private static final float Н0Я = 1.0E-5F;
   private static final String Н04 = new String("не спамь");
   private static final String Н0Ы = new String("ЛКМ");
   private static final float Н0я = 8.0F;
   private static final float Н05 = 8.0F;
   private static final double Н0э = 0.5;
   private static final double Н02 = 2.35;
   private static final double Н06 = 0.5;
   private static final float Н08 = 5.0F;
   private static final float Н0ю = 3.0F;
   private static final float Н0м = 6.0F;
   private static final float Н0ь = 12.0F;
   private static final float Н0и = 3.0F;
   private static final double Н0е = 170.0;
   private static final float Н0М = 0.5F;
   private static final int Н0ч = -16777216;
   private static final int Н0п = 16777215;
   private static final String Н0诶 = new String("ПКМ");
   private static final String Н0Б = new String("base");
   private static final String Н0К = new String("\\s+");
   private static final long Н0西 = 500L;
   private static final String Н0弟 = new String("[^A-Za-z0-9_\\-]");
   private static final String Н0О = new String("RegionHelper: все команды добавления отправлены.");
   private static final String Н0Ь = new String("Grim");
   private static final long Н0В = 500L;
   private static final String Н0У = new String("1x1 Chunk");
   private static final String Н0б = new String("2x2 Chunks");
   private static final String Н0С = new String("3x3 Chunks");
   private static final String Н0д = new String("3x3 Chunks");
   private static final String Н0И = new String("2x2 Chunks");
   private static final String Н09 = new String("Player");
   private static final String Н0к = new String("Dragon+");
   private static final String Н03 = new String("Hero");
   private static final String Н0衣 = new String("Titan");
   private static final String Н0Х = new String("Avenger");
   private static final String Н01 = new String("Overlord");
   private static final String Н0н = new String("Magister");
   private static final String Н0_ = new String("Imperator");
   private static final String Н00 = new String("Dragon+");
   private static final float[] д = new float[]{1.0F, 9.0F, 25.0F, 49.0F, 81.0F, 121.0F, 169.0F, 225.0F};
   private static final float Н0у = 9.0F;
   private static final float Н0I = 25.0F;
   private static final float Н0ы = 49.0F;
   private static final float Н0ш = 81.0F;
   private static final float Н0ц = 121.0F;
   private static final float НуЕ = 169.0F;
   private static final float НуЗ = 225.0F;

   private static void 衣(
      PoseStack var0, VertexConsumer var1, Vec3 var2, double var3, double var5, double var7, double var9, double var11, double var13, int var15, float var16
   ) {
      float var17 = (float)(var3 - var2.x);
      float sx = (float)(var5 - var2.y);
      float sxx = (float)(var7 - var2.z);
      float sxxx = (float)(var9 - var2.x);
      float sxxxx = (float)(var11 - var2.y);
      float sxxxxx = (float)(var13 - var2.z);
      float sxxxxxx = sxxx - var17;
      float sxxxxxxx = sxxxx - sx;
      float sxxxxxxxx = sxxxxx - sxx;
      float sxxxxxxxxx = (float)Math.sqrt((double)(sxxxxxx * sxxxxxx + sxxxxxxx * sxxxxxxx + sxxxxxxxx * sxxxxxxxx));
      if (!(sxxxxxxxxx <= 1.0E-5F)) {
         sxxxxxx /= sxxxxxxxxx;
         sxxxxxxx /= sxxxxxxxxx;
         sxxxxxxxx /= sxxxxxxxxx;
         Pose sxxxxxxxxxx = var0.last();
         var1.addVertex(sxxxxxxxxxx, var17, sx, sxx).setColor(var15).setNormal(sxxxxxxxxxx, sxxxxxx, sxxxxxxx, sxxxxxxxx).setLineWidth(var16);
         var1.addVertex(sxxxxxxxxxx, sxxx, sxxxx, sxxxxx).setColor(var15).setNormal(sxxxxxxxxxx, sxxxxxx, sxxxxxxx, sxxxxxxxx).setLineWidth(var16);
      }
   }

   private RegionHelperModule.SelectionState 衣(int var1, RegionHelperModule.SelectionPoint var2) {
      for (RegionHelperModule.SelectionState var4 : this.ЗO) {
         if (var4.Ак == var1 && var4.З == var2) {
            return var4;
         }
      }

      return null;
   }

   private void еп() {
      if (this.х0 && MC.options != null) {
         GuiMoveModule var1 = DimasikClient.getInstance().getManagers().getModules().getGuiMove();
         var1.з(false);
         this.х0 = false;
         if (MC.gui.screen() == null) {
            for (KeyMapping var5 : this.method_434__KeyMapping_1r4gwlbArray1()) {
               var5.setDown(InputConstants.isKeyDown(MC.getWindow(), var5.key.getValue()));
            }
         }
      }
   }

   private void method_5f(BlockPos var1) {
      for (RegionHelperModule.SelectionState var3 : this.ЗO) {
         if (!var3.л西 && this.衣(var3, var1)) {
            var3.л西 = true;
         }
      }
   }

   private int 衣Б() {
      if (this.rankSetting.is(Н09)) {
         return 1;
      } else {
         return this.rankSetting.is(Н0к) ? 3 : 2;
      }
   }

   private void method_38(HudRenderEvent var1) {
      if (!this.чШ() && this.ху && !this.ЗO.isEmpty() && MC.player != null && MC.level != null) {
         if (this.autoSetting.getValue()) {
            this.еЯ();
         } else {
            this.еИ();
         }
      }
   }

   private int 衣2() {
      if (this.regionSizeSetting.is(Н0д)) {
         return 3;
      } else {
         return this.regionSizeSetting.is(Н0И) ? 2 : 1;
      }
   }

   private void еР() {
      this.ЗO.clear();
      if (this.ху) {
         int var1 = this.衣2();
         int var2 = Math.max(1, Math.round(this.З.getValue()));
         int var3 = Math.max(1, (int)Math.ceil(Math.sqrt((double)var2)));
         int var4 = -var3 / 2;
         int var5 = this.ДХ - var1 / 2;
         int var6 = this.Д1 - var1 / 2;
         int var7 = 0;

         for (int var8 = 0; var8 < var3; var8++) {
            int var9 = var4 + var8;

            for (int var10 = 0; var10 < var3; var10++) {
               if (var7 >= var2) {
                  return;
               }

               int var11 = var4 + var10;
               int var12 = var5 + var11 * var1;
               int var13 = var6 + var9 * var1;
               int var14 = var12 << 4;
               int var15 = var13 << 4;
               int var16 = var1 << 4;
               int var17 = var14 + var16 - 1;
               int var18 = var15 + var16 - 1;
               if (this.autoSetting.getValue()) {
                  int var19 = var16 / 2;
                  int var20 = var14 + var19 - 1;
                  int var21 = var15 + var19 - 1;
                  int var22 = var14 + var19;
                  int var23 = var15 + var19;
                  BlockPos var24 = new BlockPos(var20, this.Дн - 1, var21);
                  BlockPos var25 = new BlockPos(var22, this.Дн - 1, var23);
                  this.ЗO.add(new RegionHelperModule.SelectionState(var7, var24, RegionHelperModule.SelectionPoint.POS_1));
                  this.ЗO.add(new RegionHelperModule.SelectionState(var7, var25, RegionHelperModule.SelectionPoint.POS_2));
               } else {
                  BlockPos var26 = new BlockPos(var14, this.Дн - 1, var15);
                  BlockPos var27 = new BlockPos(var17, this.Дн - 1, var18);
                  this.ЗO.add(new RegionHelperModule.SelectionState(var7, var26, RegionHelperModule.SelectionPoint.POS_1));
                  this.ЗO.add(new RegionHelperModule.SelectionState(var7, var27, RegionHelperModule.SelectionPoint.POS_2));
               }

               var7++;
            }
         }
      }
   }

   private static int Х(int var0) {
      return 0xFF000000 | var0 & 16777215;
   }

   @Override
   public void onEnable() {
      this.еФ();
      this.еХ();
      this.х1 = this.чШ();
      if (this.х1) {
         this.ЗO.clear();
         super.onEnable();
      } else {
         this.ек();
         this.ев();
         this.еР();
         this.еЭ();
         super.onEnable();
      }
   }

   private void еЯ() {
      SdfFont var1 = SdfFonts.medium();
      float var2 = 8.0F;
      int var3 = Math.round(this.З.getValue());

      for (int var4 = 0; var4 < var3; var4++) {
         RegionHelperModule.SelectionState var5 = this.衣(var4, RegionHelperModule.SelectionPoint.POS_1);
         RegionHelperModule.SelectionState var6 = this.衣(var4, RegionHelperModule.SelectionPoint.POS_2);
         if (var5 != null && var6 != null && (!var5.л西 || !var6.л西)) {
            String var7;
            int var8;
            BlockPos var9;
            if (!var5.л西) {
               var7 = var4 + 1 + ". ЛКМ -> ПКМ";
               var8 = this.firstPositionColorSetting.getValue();
               var9 = var5.Ы;
            } else {
               var7 = var4 + 1 + ". ПКМ";
               var8 = this.secondPositionColorSetting.getValue();
               var9 = var6.Ы;
            }

            this.衣(var9, var7, var8, var1, var2);
         }
      }
   }

   private int 衣ъ() {
      if (this.rankSetting.is(Н03)) {
         return 2;
      } else if (this.rankSetting.is(Н0衣)) {
         return 4;
      } else if (this.rankSetting.is(Н0Х)) {
         return 8;
      } else if (this.rankSetting.is(Н01)) {
         return 16;
      } else if (this.rankSetting.is(Н0н)) {
         return 48;
      } else if (this.rankSetting.is(Н0_)) {
         return 96;
      } else {
         return this.rankSetting.is(Н00) ? 999 : 1;
      }
   }

   private void ек() {
      int var1 = this.衣Б();
      int var2 = this.衣2();
      if (var2 > var1) {
         if (var1 <= 1) {
            this.regionSizeSetting.selectByName(Н0У);
         } else if (var1 == 2) {
            this.regionSizeSetting.selectByName(Н0б);
         } else {
            this.regionSizeSetting.selectByName(Н0С);
         }
      }
   }

   private void 衣(PoseStack var1, VertexConsumer var2, Vec3 var3, RegionHelperModule.SelectionPoint var4, int var5, float var6, float var7) {
      for (RegionHelperModule.SelectionState var9 : this.ЗO) {
         if (!var9.л西 && var9.З == var4) {
            double var10 = (double)var9.Ы.getX() + 0.5;
            double var12 = (double)var9.Ы.getZ() + 0.5;
            衣(var1, var2, var3, var10, (double)this.Дн, var12, var10, (double)((float)this.Дн + var7), var12, var5, var6);
         }
      }
   }

   private String 衣(RegionHelperModule.SelectionState var1) {
      int var2 = var1.Ак * 2 + (var1.З == RegionHelperModule.SelectionPoint.POS_1 ? 1 : 2);
      return var2 + ". " + (var1.З == RegionHelperModule.SelectionPoint.POS_1 ? Н0Ы : Н0诶);
   }

   private void ЮР(int var1) {
      this.еп();
      this.Н.clear();
      this.хн = false;
      this.х_ = false;
      this.фО = null;
      this.Д衣 = 2;
      int var2 = this.衣2() << 4;
      int var3 = (var2 - 2) / 2;
      this.Н.addLast(new RegionHelperModule.NameInput("//expand " + var3 + " south,west,north,east"));
      String var4 = this.Юы(this.baseNameSetting.getValue());
      if (var4.isEmpty()) {
         var4 = Н0Б;
      }

      this.Н.addLast(new RegionHelperModule.NameInput("/rg claim " + var4 + (var1 + 1)));
      this.сщ = System.currentTimeMillis() + 500L;
   }

   private void 衣ч(String var1) {
      if (MC.player != null && MC.player.connection != null) {
         String var2 = var1 == null ? "" : var1.trim();
         if (!var2.isEmpty()) {
            ChatMessages.sendText(var2);
         }
      }
   }

   private boolean ч诶() {
      if (MC.player != null && MC.options != null) {
         GuiMoveModule var1 = DimasikClient.getInstance().getManagers().getModules().getGuiMove();
         if (!var1.method_41d__ModeSetting_auoqtu().is(Н0Ь)) {
            this.еп();
            return true;
         } else {
            for (KeyMapping var5 : this.method_434__KeyMapping_1r4gwlbArray1()) {
               var5.setDown(false);
            }

            var1.з(true);
            this.х0 = true;
            if (FlightMovementHelper.method_37_42d()) {
               this.Д衣 = 2;
               return false;
            } else if (this.Д衣 > 0) {
               this.Д衣--;
               return false;
            } else {
               return true;
            }
         }
      } else {
         return false;
      }
   }

   private void Г(BlockDamageEvent var1) {
      if (!this.чШ() && var1.getPhase() == BlockDamageEvent.Phase.START && !var1.isCancelled()) {
         if (this.autoSetting.getValue()) {
            this.ш(var1.getPosition());
         } else {
            this.method_5f(var1.getPosition());
         }
      }
   }

   private void еЭ() {
      this.фВ = Д(this.rankSetting);
      this.фЬ = Д(this.regionSizeSetting);
      this.Д_ = this.З.getRevision();
      this.хI = this.autoSetting.getValue();
   }

   private boolean Юю(String var1) {
      String var2 = var1.replace(' ', ' ').replaceAll(Н0Ц, "").toLowerCase(Locale.ROOT);
      return var2.contains(Н04);
   }

   private RegionHelperModule.SelectionState 衣(BlockPos var1, RegionHelperModule.SelectionPoint var2) {
      for (RegionHelperModule.SelectionState var4 : this.ЗO) {
         if (!var4.л西 && var4.З == var2 && this.衣(var4, var1)) {
            return var4;
         }
      }

      return null;
   }

   private void э(PacketReceiveEvent var1) {
      Packet var2 = var1.getPacket();
      String var3 = null;
      if (var2 instanceof ClientboundSystemChatPacket var4) {
         var3 = var4.content().getString();
      }

      if (var3 != null && this.Юю(var3) && (this.чШ() || this.autoSetting.getValue() && this.Ду != -1) && this.хн) {
         this.х_ = true;
         this.Д衣 = 2;
      }
   }

   private boolean 衣(RegionHelperModule.SelectionState var1, BlockPos var2) {
      int var3 = Mth.floor((float)this.Дн + this.rayHeightSetting.getValue());
      boolean var4 = var2.getX() == var1.Ы.getX() && var2.getZ() == var1.Ы.getZ();
      boolean var5 = var2.getY() >= var1.Ы.getY() && var2.getY() <= var3;
      return var4 && var5;
   }

   private void 衣(BlockPos var1, String var2, int var3, SdfFont var4, float var5) {
      Vec3 var6 = new Vec3((double)var1.getX() + 0.5, (double)this.Дн + 2.35, (double)var1.getZ() + 0.5);
      Vector2f var7 = ScreenProjection.projectToScreen(var6);
      if (var7 != null) {
         float var8 = GuiRenderContext.getTextWidth(var4, var2, var5, 1.0F);
         float var9 = var7.x - var8 / 2.0F;
         float var10 = var7.y - 5.0F;
         int var11 = Х(var3);
         GuiRenderContext.drawRoundedRect(var9 - 3.0F, var10 - 2.0F, var8 + 6.0F, 12.0F, 3.0F, ColorUtils.packArgb(0, 0, 0, 170.0));
         GuiRenderContext.drawStyledText(var4, var2, var9, var10, var5, var11, 0.0F, 0.5F, 1.0F);
      }
   }

   private void Ъ(ClientWorldTickEvent var1) {
      // Тик идёт всегда; без включённого модуля вся работа ниже (чШ(), пересборка
      // регионов, еФ()) не нужна и только съедает тик.
      if (this.isEnabled() && MC.player != null && MC.level != null) {
         if (this.х1 != this.чШ()) {
            this.еХ();
            this.ЗO.clear();
            this.ху = false;
            this.х1 = this.чШ();
         }

         if (this.чШ()) {
            if (this.field_32 != MC.level) {
               this.еХ();
               this.еФ();
            }

            this.еС();
         } else if (this.ху && this.field_32 == MC.level) {
            this.еС();
            boolean var2 = false;
            String var3 = Д(this.rankSetting);
            if (!Objects.equals(this.фВ, var3)) {
               this.ек();
               this.ев();
               var2 = true;
            }

            String var4 = Д(this.regionSizeSetting);
            if (!Objects.equals(this.фЬ, var4)) {
               this.ек();
               var2 = true;
            }

            if (this.Д_ != this.З.getRevision()) {
               var2 = true;
            }

            if (this.хI != this.autoSetting.getValue()) {
               var2 = true;
            }

            if (var2) {
               this.еХ();
               this.еР();
               this.еЭ();
            }
         } else {
            this.еФ();
            this.еХ();
            this.ек();
            this.ев();
            this.еР();
            this.еЭ();
         }
      } else {
         this.еХ();
      }
   }

   private void еХ() {
      this.еп();
      this.Н.clear();
      this.Д0 = -1;
      this.Ду = -1;
      this.сщ = 0L;
      this.хн = false;
      this.х_ = false;
      this.фО = null;
      this.Д衣 = 2;
   }

   private void ш(BlockPos var1) {
      if (this.Ду == -1 && this.Д0 == -1) {
         RegionHelperModule.SelectionState var2 = this.衣(var1, RegionHelperModule.SelectionPoint.POS_1);
         if (var2 != null) {
            var2.л西 = true;
            this.Д0 = var2.Ак;
         }
      }
   }

   private void еИ() {
      SdfFont var1 = SdfFonts.medium();
      float var2 = 8.0F;

      for (RegionHelperModule.SelectionState var4 : this.ЗO) {
         if (!var4.л西) {
            String var5 = this.衣(var4);
            int var6 = var4.З == RegionHelperModule.SelectionPoint.POS_1
               ? this.firstPositionColorSetting.getValue()
               : this.secondPositionColorSetting.getValue();
            this.衣(var4.Ы, var5, var6, var1, var2);
         }
      }
   }

   private void д(UseItemOnBlockEvent var1) {
      if (!this.чШ() && !var1.isCancelled() && var1.getHitResult() != null) {
         if (this.autoSetting.getValue()) {
            this.с(var1.getHitResult().getBlockPos());
         } else {
            this.method_5f(var1.getHitResult().getBlockPos());
         }
      }
   }

   private void еФ() {
      if (MC.player != null && MC.level != null) {
         ChunkPos var1 = MC.player.chunkPosition();
         this.ДХ = var1.x();
         this.Д1 = var1.z();
         this.Дн = Mth.floor(MC.player.getY());
         this.ху = true;
         this.field_32 = MC.level;
      } else {
         this.ху = false;
         this.field_32 = null;
      }
   }

   private KeyMapping[] method_434__KeyMapping_1r4gwlbArray1() {
      return new KeyMapping[]{MC.options.keyUp, MC.options.keyDown, MC.options.keyLeft, MC.options.keyRight, MC.options.keyJump, MC.options.keySprint};
   }

   private String Юы(String var1) {
      return var1 == null ? "" : var1.trim().replaceAll(Н0К, "").replaceAll(Н0弟, "");
   }

   private void с(BlockPos var1) {
      if (this.Ду == -1 && this.Д0 != -1) {
         RegionHelperModule.SelectionState var2 = this.衣(this.Д0, RegionHelperModule.SelectionPoint.POS_2);
         if (var2 != null && !var2.л西 && this.衣(var2, var1)) {
            var2.л西 = true;
            this.Ду = this.Д0;
            this.Д0 = -1;
            this.ЮР(this.Ду);
         }
      }
   }

   @Override
   public void onDisable() {
      this.ЗO.clear();
      this.ху = false;
      this.field_32 = null;
      this.еХ();
      super.onDisable();
   }

   private void ев() {
      this.З.snapToStop();
   }

   private void еС() {
      if ((this.чШ() || this.autoSetting.getValue()) && !this.Н.isEmpty()) {
         if (MC.player != null && MC.player.connection != null) {
            long var1 = System.currentTimeMillis();
            if (var1 >= this.сщ) {
               if (!this.хн) {
                  this.method_37(var1);
               } else if (this.х_) {
                  this.х_ = false;
                  this.method_37(var1);
               } else {
                  this.Н.removeFirst();
                  this.хн = false;
                  this.фО = null;
                  if (this.Н.isEmpty()) {
                     this.Ду = -1;
                     this.сщ = 0L;
                     if (this.чШ()) {
                        ChatMessages.show(Н0О);
                     }
                  } else {
                     this.method_37(var1);
                  }
               }
            }
         } else {
            this.еХ();
         }
      }
   }

   private static String Д(ModeSetting var0) {
      return var0.getSelectedOption() == null ? "" : var0.getSelectedOption().getName();
   }

   private void ы(WorldRenderEvent var1) {
      if (!this.чШ() && this.ху && !this.ЗO.isEmpty()) {
         PoseStack var2 = var1.getPoseStack();
         VertexConsumer var3 = var1.getBuffers().getBuffer(XrayRenderTypes.LINES);
         float var4 = this.rayHeightSetting.getValue();
         float var5 = this.rayWidthSetting.getValue();
         this.衣(var2, var3, var1.getCameraPosition(), RegionHelperModule.SelectionPoint.POS_1, this.firstPositionColorSetting.getValue(), var5, var4);
         this.衣(var2, var3, var1.getCameraPosition(), RegionHelperModule.SelectionPoint.POS_2, this.secondPositionColorSetting.getValue(), var5, var4);
      }
   }

   private void еО() {
      this.еХ();

      for (RegionHelperModule.SelectionState var2 : this.ЗO) {
         var2.л西 = false;
      }
   }

   private boolean чШ() {
      return this.modeSetting.is(Н0Т);
   }

   private void method_37(long var1) {
      RegionHelperModule.NameInput var3 = this.Н.peekFirst();
      if (var3 != null && this.ч诶()) {
         this.衣ч(var3.У);
         this.фО = var3.У;
         this.хн = true;
         this.х_ = false;
         this.сщ = var1 + 500L;
         this.еп();
         this.Д衣 = 2;
      }
   }

   private void ез() {
      if (this.isEnabled() && this.чШ() && MC.player != null && MC.player.connection != null && MC.level != null) {
         String var1 = this.baseNameSetting.getValue().trim();
         String var2 = this.friendNicknameSetting.getValue().trim();
         if (var1.matches(Н0в) && var2.matches(Н0ж)) {
            this.еХ();
            this.еФ();
            this.х1 = true;
            this.ЗO.clear();
            String var3 = this.roleSetting.is(Н07) ? Н0l : Н0о;
            int var4 = this.Нч.getValue().intValue();

            for (int var5 = 1; var5 <= var4; var5++) {
               this.Н.addLast(new RegionHelperModule.NameInput(var3 + var1 + var5 + " " + var2));
            }

            this.сщ = System.currentTimeMillis();
            ChatMessages.show("RegionHelper: отправка " + var4 + " команд для " + var2 + " (" + Д(this.roleSetting) + ").");
         } else {
            ChatMessages.show(Н0щ);
         }
      } else {
         ChatMessages.show(Н0Ч);
      }
   }

   public RegionHelperModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.modeSetting = new ModeSetting(Н_И, new SettingOption(Н_9), new SettingOption(Н_к));
      this.roleSetting = new ModeSetting(Н_3, new SettingOption(Н_衣), new SettingOption(Н_Х)).visibleWhen(this::чШ);
      this.friendNicknameSetting = new TextSetting(Н_1, "").visibleWhen(this::чШ);
      this.Нч = new SliderSetting(Н_н, 200.0F, 1.0F, 1000.0F).withStep(1.0F).visibleWhen(this::чШ);
      this.startAddingSetting = new ActionSetting(Н_у).method_418__ActionSetting_1k40qf3().onAction(this::ез).visibleWhen(this::чШ);
      this.stopAddingSetting = new ActionSetting(Н_I).method_418__ActionSetting_1k40qf3().onAction(this::еХ).visibleWhen(this::чШ);
      this.rankSetting = new ModeSetting(
         Н_ы,
         new SettingOption(Н_ш),
         new SettingOption(Н_ц),
         new SettingOption(Н0Е),
         new SettingOption(Н0З),
         new SettingOption(Н0Н),
         new SettingOption(Н0Щ),
         new SettingOption(Н0а),
         new SettingOption(Н0с)
      );
      this.regionSizeSetting = new ModeSetting(Н0х, new SettingOption(Н0必), new SettingOption(Н0П), new SettingOption(Н0ф));
      this.З = new DiscreteSliderSetting(Н0л, 1.0F, 1.0F, 225.0F, 1.0F, () -> (float)this.衣ъ(), д);
      this.autoSetting = new BooleanSetting(Н0Ш, false);
      this.baseNameSetting = new TextSetting(Н0Р, Н0з).visibleWhen(() -> this.чШ() || this.autoSetting.getValue());
      this.rayHeightSetting = new SliderSetting(Н0р, 30.0F, 20.0F, 50.0F).withStep(1.0F);
      this.rayWidthSetting = new SliderSetting(Н0г, 2.5F, 1.0F, 6.0F).withStep(0.5F);
      this.firstPositionColorSetting = new ColorSetting(Н0Ф, true, -430899346);
      this.secondPositionColorSetting = new ColorSetting(Н0ъ, true, -419476661);
      this.restoreRaysSetting = new ActionSetting(Н0O).method_418__ActionSetting_1k40qf3().onAction(this::еО);
      this.ЗO = new ArrayList<>();
      this.Н = new ArrayDeque<>();
      this.Д衣 = 2;
      this.Д0 = -1;
      this.Ду = -1;
      this.clientWorldTickEventListener = this::Ъ;
      this.worldRenderEventListener = this::ы;
      this.hudRenderEventListener = this::method_38;
      this.blockDamageEventListener = this::Г;
      this.useItemOnBlockEventListener = this::д;
      this.packetReceiveEventListener = this::э;
      this.addSettings(
         new Setting[]{
            this.modeSetting,
            this.roleSetting,
            this.friendNicknameSetting,
            this.Нч,
            this.startAddingSetting,
            this.stopAddingSetting,
            this.rankSetting,
            this.regionSizeSetting,
            this.З,
            this.autoSetting,
            this.baseNameSetting,
            this.rayHeightSetting,
            this.rayWidthSetting,
            this.firstPositionColorSetting,
            this.secondPositionColorSetting,
            this.restoreRaysSetting
         }
      );

      for (Setting var2 : List.of(
         this.rankSetting,
         this.regionSizeSetting,
         this.З,
         this.autoSetting,
         this.rayHeightSetting,
         this.rayWidthSetting,
         this.firstPositionColorSetting,
         this.secondPositionColorSetting,
         this.restoreRaysSetting
      )) {
         var2.setVisibility(() -> !this.чШ());
      }
   }

   private static final class NameInput {
      private final String У;

      private NameInput(String var1) {
         this.У = var1;
      }
   }

   private static enum SelectionPoint {
      POS_1,
      POS_2;
   }

   private static final class SelectionState {
      private final int Ак;
      private final BlockPos Ы;
      private final RegionHelperModule.SelectionPoint З;
      private boolean л西;

      private SelectionState(int var1, BlockPos var2, RegionHelperModule.SelectionPoint var3) {
         this.Ак = var1;
         this.Ы = var2.immutable();
         this.З = var3;
      }
   }
}
