package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.EquipmentSlot.Type;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class TargetHud extends HudElement implements HudInteractionHandler {
   private static final float зз = 200.0F;
   private static final float зр = 0.0F;
   private static final float зГ = 0.0F;
   private static final float зт = 0.0F;
   private static final float зА = 0.0F;
   private static final float зг = 0.0F;
   private static final float зЖ = 0.0F;
   private static final float зЭ = 0.0F;
   private static final float зЙ = 0.0F;
   private static final float зФ = 0.0F;
   private static final int зк = 0;
   private static final String З必й = new String("TargetHud");
   private final TimedAnimation Е西 = new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation ЕК = new TimedAnimation(0.0F, 5.5F, DoubleEasings.BACK_OUT);
   private final TimedAnimation Е弟 = new TimedAnimation(0.0F, 5.0F, DoubleEasings.CUBIC_OUT);
   private boolean Пж;
   private final ModeSetting targetHudSetting;
   private final ModeSetting healthBarSetting;
   private final BooleanSetting fromHeadSetting;
   private final BooleanSetting fromBarSetting;
   private final SliderSetting particleCountSetting;
   private final ModeSetting targetParticlesSetting;
   private final BooleanSetting replaceSkinSetting;
   private final BooleanSetting model3dSetting;
   private final SliderSetting size3dSetting;
   private final TimedAnimation ЕО;
   private final TimedAnimation ЕВ;
   private final TimedAnimation ЕЬ;
   private final TimedAnimation ЕУ;
   private final AnimatedIntegerTransition healthTransition;
   private final TimedAnimation Еб;
   private final TimedAnimation ЕС;
   private final DecimalFormat field_417__DecimalFormat_lkr5tf;
   private final CopyOnWriteArrayList<TargetHud.ParticleEmitter> ф;
   private Entity Д;
   private static final String З必6 = new String("TargetHUD");
   private final BatchedItemAtlas.Handle[] Н;
   private ItemStack ж;
   private float зЮ;
   private float зъ;
   private float зЛ;
   private float зO;
   private float зТ;
   private float зЧ;
   private float зв;
   private float зж;
   private float зщ;
   private float з7;
   private long хж;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private static final String З必8 = new String("1");
   private static final float З必Я = 10.0F;
   private static final float З必Ц = 10.0F;
   private static final float З必4 = 100.0F;
   private static final float З必я = 100.0F;
   private static final float З必5 = 10.0F;
   private static final float З必э = 5.5F;
   private static final float З必2 = 5.0F;
   private static final String З必ю = new String("2");
   private static final String З必м = new String("Полоска здоровья");
   private static final String З必ь = new String("От темы");
   private static final String З必и = new String("От здоровья");
   private static final String З必е = new String("От головы");
   private static final String З必М = new String("От полоски");
   private static final String З必ч = new String("Количество частиц");
   private static final String З必诶 = new String("Партиклы цели");
   private static final String З必Б = new String("Классика");
   private static final float З必п = 16.0F;
   private static final float З必Ы = 67.0F;
   private static final String З必西 = new String("Светлячки");
   private static final String З必К = new String("Заменить Скин");
   private static final String З必弟 = new String("3D модель");
   private static final String З必О = new String("Размер 3D");
   private static final String З必к = new String("0.0");
   private static final String З必у = new String("Информация о цели");
   private static final float З必В = 0.6F;
   private static final float З必Ь = 0.05F;
   private static final float З必У = 3.0F;
   private static final float З必б = 6.0F;
   private static final float З必С = 2.6F;
   private static final float З必д = 4.5F;
   private static final float З必И = 8.0F;
   private static final float З必9 = 3.0F;
   private static final String ЗПа = new String("2");
   private static final float З必3 = -1.0F;
   private static final float З必衣 = -1.0F;
   private static final float З必Х = -1.0F;
   private static final float З必1 = -1.0F;
   private static final float З必н = -1.0F;
   private static final float З必_ = -1.0F;
   private static final float З必0 = -1.0F;
   private static final String ЗП必 = new String("2");
   private static final float З必I = 0.05F;
   private static final float З必ы = 1.0E9F;
   private static final float З必ш = -1.0F;
   private static final float З必ц = -1.0F;
   private static final float ЗПЕ = -1.0F;
   private static final float ЗПЗ = -1.0F;
   private static final float ЗПН = -1.0F;
   private static final float ЗПЩ = -1.0F;
   private static final String ЗПШ = new String("2");
   private static final float ЗПс = 0.001F;
   private static final float ЗПх = 0.01F;
   private static final String ЗПъ = new String("От здоровья");
   private static final float ЗПП = 220.0F;
   private static final float ЗПф = 200.0F;
   private static final float ЗПл = 16.0F;
   private static final float ЗПД = 200.0F;
   private static final String ЗПе = new String("2");
   private static final float ЗПР = 16.0F;
   private static final float ЗПз = 8.0F;
   private static final float ЗПр = 74.0F;
   private static final float ЗПГ = 255.0F;
   private static final float ЗПт = 74.0F;
   private static final float ЗПА = 74.0F;
   private static final float ЗПг = 12.0F;
   private static final float ЗПЖ = 255.0F;
   private static final float ЗПЭ = 0.3F;
   private static final float ЗПЙ = 0.5F;
   private static final float ЗПФ = 255.0F;
   private static final float ЗПЮ = 0.3F;
   private static final String ЗПп = new String("От здоровья");
   private static final float ЗПЛ = 74.0F;
   private static final float ЗПO = 51.0F;
   private static final float ЗПТ = 12.0F;
   private static final float ЗПЧ = 4.0F;
   private static final float ЗПв = 74.0F;
   private static final float ЗПж = 51.0F;
   private static final float ЗПщ = 12.0F;
   private static final float ЗП7 = 4.0F;
   private static final float ЗПl = 74.0F;
   private static final float ЗПо = 51.0F;
   private static final float ЗПЪ = 12.0F;
   private static final float ЗПй = 4.0F;
   private static final float ЗПЯ = 74.0F;
   private static final float ЗПЦ = 51.0F;
   private static final float ЗП4 = 12.0F;
   private static final float ЗПя = 4.0F;
   private static final float ЗП5 = 0.5F;
   private static final float ЗПэ = 0.5F;
   private static final float ЗП2 = 74.0F;
   private static final float ЗП6 = 51.0F;
   private static final float ЗП8 = 12.0F;
   private static final float ЗПю = 4.0F;
   private static final float ЗПм = 0.5F;
   private static final float ЗПь = 0.5F;
   private static final float ЗПи = 76.0F;
   private static final String Зф0 = new String("N");
   private static final float ЗПМ = 63.0F;
   private static final float ЗПч = 74.0F;
   private static final String ЗлШ = new String("Классика");
   private static final double ЗПЫ = 0.7;
   private static final double ЗП诶 = 0.35;
   private static final float ЗПБ = 0.96F;
   private static final float ЗП西 = 0.04F;
   private static final float ЗПК = 192.0F;
   private static final float ЗП弟 = 32.0F;
   private static final float ЗПО = 17.25F;
   private static final float ЗПВ = 220.0F;
   private static final float ЗПЬ = 63.0F;
   private static final float ЗПУ = 31.5F;
   private static final float ЗПб = 31.5F;
   private static final float ЗПС = 255.0F;
   private static final float ЗПд = 220.0F;
   private static final float ЗПИ = 63.0F;
   private static final float ЗП9 = 220.0F;
   private static final float ЗПк = 63.0F;
   private static final float ЗП3 = 14.0F;
   private static final float ЗП衣 = 60.0F;
   private static final float ЗПХ = 14.0F;
   private static final float ЗП1 = 105.0F;
   private static final float ЗПн = 14.0F;
   private static final float ЗП_ = 33.0F;
   private static final float ЗП0 = 18.0F;
   private static final float ЗПу = 18.0F;
   private static final float ЗПI = 255.0F;
   private static final float ЗПы = 0.25F;
   private static final float ЗПш = 2.8F;
   private static final float ЗПц = 0.55F;
   private static final float ЗфЕ = 173.0F;
   private static final float ЗфЗ = 13.0F;
   private static final float ЗфН = 38.0F;
   private static final float ЗфЩ = 2.8F;
   private static final float Зфа = 0.001F;
   private static final float Зфс = 173.0F;
   private static final float Зфх = 13.0F;
   private static final float Зф必 = 38.0F;
   private static final float ЗфП = 2.8F;
   private static final float Зфф = 0.38F;
   private static final float Зфл = 0.001F;
   private static final float ЗфД = 0.01F;
   private static final float ЗфШ = 171.5F;
   private static final float ЗфР = 11.5F;
   private static final float Зфз = 41.0F;
   private static final float Зфр = 1.8F;
   private static final float ЗфГ = 0.22F;
   private static final float Зфт = 173.0F;
   private static final float ЗфА = 13.0F;
   private static final float Зфг = 38.0F;
   private static final float ЗфЖ = 0.001F;
   private static final float ЗфЭ = 173.0F;
   private static final float ЗфЙ = 13.0F;
   private static final float ЗфФ = 38.0F;
   private static final float ЗфЮ = 0.32F;
   private static final float Зфъ = 191.5F;
   private static final float ЗфЛ = 24.5F;
   private static final float ЗфO = 220.0F;
   private static final float ЗфТ = 63.0F;
   private static final float ЗфЧ = 10.0F;
   private static final float Зфв = 10.0F;
   private static final float Зфж = 43.0F;
   private static final float Зфщ = 43.0F;
   private static final float Зф7 = 10.0F;
   private static final float Зфl = 10.0F;
   private static final float Зфо = 43.0F;
   private static final float ЗфЪ = 43.0F;
   private static final float Зфй = 11.0F;
   private static final float ЗфЯ = 10.0F;
   private static final float ЗфЦ = 10.0F;
   private static final float Зф4 = 43.0F;
   private static final float Зфя = 43.0F;
   private static final float Зф5 = 11.0F;
   private static final float Зфэ = 0.125F;
   private static final float Зф2 = 0.01F;
   private static final float Зф6 = 5.5F;
   private static final float Зф8 = 10.0F;
   private static final float Зфю = 0.14F;
   private static final float Зфм = 0.12F;
   private static final float Зфь = 0.88F;
   private static final int Зфи = 15728880;
   private static final float Зфе = 188.0F;
   private static final float ЗфМ = 0.6F;
   private static final float Зфч = 1.8F;
   private static final float Зфп = 255.0F;
   private static final float ЗфЫ = 0.01F;
   private static final float Зф诶 = 1.28F;
   private static final float ЗфБ = (float) Math.PI;
   private static final float Зф西 = 1.52F;
   private static final float ЗфК = 8.0F;
   private static final float Зф弟 = 8.0F;
   private static final float ЗфО = 58.0F;
   private static final float ЗфВ = 58.0F;
   private static final float ЗфЬ = 8.0F;
   private static final float ЗфУ = 8.0F;
   private static final float Зфб = 58.0F;
   private static final float ЗфС = 58.0F;
   private static final float Зфд = 9.0F;
   private static final float ЗфИ = 9.0F;
   private static final float Зф9 = 9.0F;
   private static final float Зфк = 9.0F;
   private static final float Зф3 = 8.0F;
   private static final float Зф衣 = 8.0F;
   private static final float ЗфХ = 58.0F;
   private static final float Зф1 = 58.0F;
   private static final float Зфн = 9.0F;
   private static final float Зф_ = 0.125F;
   private static final String ЗДЦ = new String("hud/target_skin");
   private static final float Зфу = 14.0F;
   private static final float ЗфI = 20.0F;
   private static final float Зфы = 8.0F;
   private static final float Зфш = 8.0F;
   private static final float Зфц = 60.0F;
   private static final float ЗлЕ = 0.01F;
   private static final float ЗлЗ = 22.0F;
   private static final float ЗлН = 8.0F;
   private static final float ЗлЩ = 255.0F;
   private static final float Зла = 255.0F;
   private static final float Злс = 14.0F;
   private static final float Злх = 8.0F;
   private static final float Зл必 = 1.9F;
   private static final float ЗлП = 255.0F;
   private static final float Злф = 12.0F;
   private static final float Злл = 43.0F;
   private static final float ЗлД = 20.0F;
   private static final String ЗД4 = new String("hud/target_skin_hit");
   private static final float ЗлР = 76.0F;
   private static final float Злз = 38.0F;
   private static final float Злр = 38.0F;
   private static final float ЗлГ = 0.5F;
   private static final float Злт = 10.0F;
   private static final float ЗлА = 17.0F;
   private static final double Злг = Math.PI * 2;
   private static final double ЗлЖ = -0.3;
   private static final double ЗлЭ = 0.3;
   private static final double ЗлЙ = 4.0;
   private static final double ЗлФ = 20.0;
   private static final double ЗлЮ = 16.0;
   private static final double Злъ = 34.0;
   private static final double ЗлЛ = 6.0;
   private static final double ЗлO = Math.PI * 2;
   private static final double ЗлТ = 8.0;
   private static final double ЗлЧ = 22.0;
   private static final double Злв = -6.0;
   private static final float Злж = 6.0F;
   private static final double Злщ = -6.0;
   private static final float Зл7 = 6.0F;
   private static final double Злl = 5.0;
   private static final float Зло = 2.5F;
   private static final double ЗлЪ = Math.PI * 2;
   private static final double Злй = 6.0;
   private static final double ЗлЯ = 16.0;
   private static final double ЗлЦ = -6.0;
   private static final float Зл4 = 6.0F;
   private static final double Зля = -6.0;
   private static final float Зл5 = 6.0F;
   private static final double Злэ = 4.0;
   private static final float Зл2 = 0.05F;
   private static final float Зл6 = 0.35F;
   private static final float Зл8 = 1.5F;
   private static final float Злю = 58.0F;
   private static final float Злм = 0.06F;
   private static final float Зль = 74.0F;
   private static final double Зли = -3.5;
   private static final double Зле = 3.5;
   private static final double ЗлМ = -Math.PI * 9.0 / 10.0;
   private static final double Злч = Math.PI * 9.0 / 10.0;
   private static final double Злп = 20.0;
   private static final double ЗлЫ = 52.0;
   private static final double Зл诶 = 6.0;
   private static final double ЗлБ = 16.0;
   private static final float Зл西 = 0.05F;
   private static final float ЗлК = 0.002F;
   private static final float Зл弟 = 0.02F;
   private static final float ЗлО = 0.18F;
   private static final double ЗлВ = 1.0E-4;
   private static final double ЗлЬ = Math.PI;
   private static final double ЗлУ = 2.0;
   private static final double Злб = 1.4;
   private static final double ЗлС = 1.05;
   private static final double Злд = 2.4;
   private static final double ЗлИ = Math.PI;
   private static final double Зл9 = 2.0;
   private static final double Злк = -0.55;
   private static final double Зл3 = 0.55;
   private static final double Зл衣 = 0.35;
   private static final double ЗлХ = 1.05;
   private static final double Зл1 = -0.2;
   private static final double Злн = 0.35;
   private static final double Зл_ = -3.5;
   private static final double Зл0 = 3.5;
   private static final float Злу = 255.0F;
   private static final float ЗлI = 10.0F;
   private static final float Злы = 0.75F;
   private static final float Злш = 6.0F;
   private static final float Злц = 6.0F;
   private static final float ЗДЕ = 8.0F;
   private static final float ЗДЗ = 8.0F;
   private static final float ЗДН = 3.0F;
   private static final float ЗДЩ = 6.0F;
   private static final float ЗДа = 6.0F;
   private static final float ЗДс = 8.0F;
   private static final float ЗДх = 8.0F;
   private static final float ЗД必 = 3.0F;
   private static final float ЗДП = 0.15F;
   private static final float ЗДф = 0.6F;
   private static final float ЗДл = 0.4F;
   private static final float ЗДД = 3.0F;
   private static final float ЗДШ = 0.8F;
   private static final float ЗДР = 0.2F;
   private static final float ЗДз = 0.01F;
   private static final float ЗДр = 0.75F;
   private static final float ЗДГ = 0.25F;
   private static final double ЗДт = 255.0;
   private static final float ЗДА = 0.5F;
   private static final float ЗДг = 2.2F;
   private static final float ЗДЖ = 0.11F;
   private static final float ЗДЭ = 0.004F;
   private static final float ЗДЙ = 0.7F;
   private static final float ЗДФ = -22.0F;
   private static final float ЗДЮ = 20.0F;
   private static final float ЗДъ = 20.0F;
   private static final float ЗДЛ = 20.0F;
   private static final float ЗДO = 20.0F;
   private static final float ЗДТ = 20.0F;
   private static final float ЗДЧ = 20.0F;
   private static final float ЗДв = 20.0F;
   private static final float ЗДж = 20.0F;
   private static final float ЗДщ = 8.0F;
   private static final float ЗД7 = 74.0F;
   private static final float ЗДl = 10.0F;
   private static final float ЗДо = 26.0F;
   private static final float ЗДЪ = 74.0F;
   private static final float ЗДй = 10.0F;
   private static final float ЗДЯ = 31.0F;
   private static final int з3 = ColorUtils.opaqueRgb(255, 243, 0);
   private static final Identifier у = ResourceIdentifiers.image(ЗДЦ);
   private static final Identifier I = ResourceIdentifiers.image(ЗД4);
   private static final Map<EntityRenderState, float[]> Нл = new IdentityHashMap<>();

   private void в(float var1, float var2, boolean var3, float var4) {
      if (!this.fromBarSetting.getValue()) {
         this.М(var1, var2, var3);
      } else {
         float var5 = var3 ? this.зЛ : this.зЮ;
         float sx = var3 ? this.зO : this.зъ;
         boolean sxx = sx >= 0.0F && var2 < sx - 0.05F;
         boolean sxxx = var5 >= 0.0F && var1 < var5 - 0.35F;
         if (sxx || sxxx) {
            float sxxxx = Math.max(var1, var5);
            float sxxxxx = Math.max(1.5F, sxxxx - var1);
            float sxxxxxx = 58.0F;
            int sxxxxxxx = sxx ? Math.round(this.particleCountSetting.getValue()) : Math.max(1, Math.round(this.particleCountSetting.getValue() * 0.06F));
            ThreadLocalRandom sxxxxxxxx = ThreadLocalRandom.current();
            boolean sxxxxxxxxx = this.OР();
            int sxxxxxxxxxx = this.в(var2, var4, var3);

            for (int sxxxxxxxxxxx = 0; sxxxxxxxxxxx < sxxxxxxx; sxxxxxxxxxxx++) {
               double sxxxxxxxxxxxx = (double)(74.0F + var1) + sxxxxxxxx.nextDouble(0.0, (double)sxxxxx);
               double sxxxxxxxxxxxxx = (double)sxxxxxx + sxxxxxxxx.nextDouble(-3.5, 3.5);
               if (sxxxxxxxxx) {
                  this.ф.add(new TargetHud.ParticleEmitter(new Vec3(sxxxxxxxxxxxx, sxxxxxxxxxxxxx, 0.0), sxxxxxxxxxx));
               } else {
                  double sxxxxxxxxxxxxxx = sxxxxxxxx.nextDouble(-Math.PI * 9.0 / 10.0, Math.PI * 9.0 / 10.0);
                  double sxxxxxxxxxxxxxxx = sxxxxxxxx.nextDouble(20.0, 52.0);
                  this.ф
                     .add(
                        new TargetHud.ParticleEmitter(
                           sxxxxxxxxxxxx,
                           sxxxxxxxxxxxxx,
                           Math.cos(sxxxxxxxxxxxxxx) * sxxxxxxxxxxxxxxx,
                           Math.sin(sxxxxxxxxxxxxxx) * sxxxxxxxxxxxxxxx - sxxxxxxxx.nextDouble(6.0, 16.0),
                           sxxxxxxxxxx
                        )
                     );
               }
            }
         }

         this.М(var1, var2, var3);
      }
   }

   private void в(LivingEntity var1, ItemStack var2, float var3, float var4, GuiGraphicsExtractor var5, float var6) {
      float var7 = var3 + 8.0F;
      float var8 = var4 + 8.0F;
      float var9 = 60.0F;
      float var10 = this.Еб.getValue() * var6;
      if (!(var10 <= 0.01F)) {
         GuiDrawing.flush(SdfFonts.medium(), SdfFonts.icons());
         GuiDrawing.drawBlur(var7, var8, var9, var9, 22.0F, 8.0F, ColorUtils.packArgb(255, 255, 255, (double)(255.0F * var10)));
         ItemStack var11 = var2.isEmpty() ? this.ж : var2;
         if (!var11.isEmpty()) {
            GuiDrawing.flush(SdfFonts.medium(), SdfFonts.icons());
            GuiRenderContext.setOpacity(255.0F * var10);
            GuiRenderContext.drawItem(var11, var7 + 14.0F, var8 + 8.0F, 1.9F, false);
            GuiRenderContext.setOpacity(255.0F * this.Е西.getValue());
         }

         if (!var2.isEmpty()) {
            String var12 = this.М(var1);
            float var13 = SdfFonts.medium().getRenderer().getWidth(var12, 12.0F, 0.0F);
            GuiDrawing.drawText(SdfFonts.medium(), var12, var7 + var9 / 2.0F - var13 / 2.0F, var8 + 43.0F, 12, ColorUtils.withOpacity(-1, var10));
         }
      }
   }

   private float П(float var1, float var2) {
      float var3 = this.method_419__float();
      return var1 + ((float)Math.round(var1 + var2 * var3) - var1) / var3;
   }

   private void в(float var1, float var2, boolean var3, float var4, float var5, float var6) {
      if (!this.fromBarSetting.getValue()) {
         this.弟(var1, var2, var3);
      } else {
         float var7 = var3 ? this.зЧ : this.зТ;
         float var8 = var3 ? this.зO : this.зъ;
         boolean var9 = var8 >= 0.0F && var2 < var8 - 0.05F;
         boolean var10 = var7 >= 0.0F && var1 < var7 - 0.002F;
         if (var9 || var10) {
            float var11 = var7 < 0.0F ? var1 : var7;
            float var12 = Math.min(var1, var11);
            float var13 = Math.max(var1, var11);
            float var14 = Math.max(0.02F, var13 - var12);
            int var15 = var9 ? Math.round(this.particleCountSetting.getValue()) : Math.max(2, Math.round(this.particleCountSetting.getValue() * 0.18F));
            ThreadLocalRandom var16 = ThreadLocalRandom.current();
            boolean var17 = this.OР();
            int var18 = var3 ? з3 : 0;
            double var19 = (double)this.з7 > 1.0E-4 ? (double)(var14 / this.з7) * Math.PI * 2.0 : 1.4;

            for (int var21 = 0; var21 < var15; var21++) {
               double var22 = (double)var12 + (double)var14 * Math.pow(var16.nextDouble(), var9 ? 1.05 : 2.4);
               double var24 = var22 * Math.PI * 2.0;
               double var26 = (double)var6 + var16.nextDouble(-0.55, 0.55);
               double var28 = -var19 * var16.nextDouble(0.35, 1.05) + var16.nextDouble(-0.2, 0.35);
               double var30 = var16.nextDouble(-3.5, 3.5);
               this.ф.add(new TargetHud.ParticleEmitter((double)var4, (double)var5, var26, var24, var28, var30, var18, var17));
            }
         }

         this.弟(var1, var2, var3);
      }
   }

   private int в(float var1, float var2, boolean var3) {
      if (var3) {
         return з3;
      } else {
         return !this.healthBarSetting.is(ЗПп) ? 0 : this.в(var1, var2)[4];
      }
   }

   private float 弟衣() {
      return 1.0F - 0.14F * (1.0F - this.ЕК.getValue());
   }

   private void 弟(LivingEntity var1, float var2) {
      this.в(var1, var2, 76.0F, 38.0F, 38.0F);
   }

   private void в(Entity var1, float var2, float var3, int var4, float var5, GuiGraphicsExtractor var6) {
      if (!(var1 instanceof Player var7) || !this.в(var6, var7, var2 + 8.0F, var3 + 8.0F, 58.0F, 58.0F)) {
         if (this.replaceSkinSetting.getValue()) {
            Identifier var8 = у;
            if (var1 instanceof LivingEntity var9 && var9.hurtTime > 0) {
               var8 = I;
            }

            GuiDrawing.flush(SdfFonts.medium(), SdfFonts.icons());
            GuiDrawing.drawTexture(
               var2 + 8.0F,
               var3 + 8.0F,
               58.0F,
               58.0F,
               new Vector4f(9.0F, 9.0F, 9.0F, 9.0F),
               new Vector4f(0.0F, 0.0F, 1.0F, 1.0F),
               new Vector4i(ColorUtils.withOpacity(-1, var5)),
               var8
            );
         } else if (var1 instanceof LivingEntity var10) {
            GpuTextureView var11 = RenderTextureUtils.getEntityTextureView(var10);
            if (var11 == null) {
               return;
            }

            GuiDrawing.drawFlippedTextureNearest(var2 + 8.0F, var3 + 8.0F, 58.0F, 58.0F, new Vector4f(9.0F), new Vector4f(0.125F), new Vector4i(-1), var11);
         } else {
            GuiDrawing.drawText(SdfFonts.icons(), Зф0, var2 + 14.0F, var3 + 20.0F, 38, var4);
         }
      }
   }

   private void в(Entity var1, float var2, float var3, float var4, float var5, int var6, float var7) {
      String var8 = this.method_432__String_10kvj7p(var1);
      float var9 = Math.max(8.0F, var5 - 74.0F - 10.0F);
      float var10 = 26.0F;
      float var11 = var2 + 74.0F;
      GuiDrawing.drawTextFaded(SdfFonts.medium(), Component.literal(var8), var11, var3 + 10.0F, 16, var6, var9, var10);
      String var12 = "HP: " + this.field_417__DecimalFormat_lkr5tf.format((double)var4);
      if (var7 > 0.0F) {
         var12 = var12 + " (" + this.field_417__DecimalFormat_lkr5tf.format((double)var7) + ")";
      }

      GuiDrawing.drawTextFaded(SdfFonts.medium(), Component.literal(var12), var11, var3 + 31.0F, 13, var6, var9, var10);
   }

   private void в(LivingEntity var1, float var2, float var3, GuiGraphicsExtractor var4, float var5) {
      ArrayList var6 = new ArrayList();

      for (EquipmentSlot var8 : EquipmentSlotGroup.ARMOR) {
         if (var8.getType() == Type.HUMANOID_ARMOR) {
            ItemStack var9 = var1.getItemBySlot(var8);
            if (!var9.isEmpty()) {
               var6.add(var9);
            }
         }
      }

      int var16 = var6.size();
      ItemStack var17 = var1.getOffhandItem();
      ItemStack var18 = var1.getMainHandItem();
      int var10 = var16 + (var17.isEmpty() ? 0 : 1) + (var18.isEmpty() ? 0 : 1);
      if (var10 > 0) {
         int var11 = 0;
         float var12 = 0.0F;
         float var13 = this.П(var3, -22.0F);
         if (!var17.isEmpty()) {
            GuiDrawing.drawItem(this.П(var2, var12), var13, 20.0F, 20.0F, var17, true, this.Н[var11++]);
            var12 += 20.0F;
         }

         if (!var18.isEmpty()) {
            GuiDrawing.drawItem(this.П(var2, var12), var13, 20.0F, 20.0F, var18, true, this.Н[var11++]);
            var12 += 20.0F;
         }

         for (int var14 = 0; var14 < var16; var14++) {
            float var15 = this.П(var2, var12 + (float)(var14 * 20));
            GuiDrawing.drawItem(var15, var13, 20.0F, 20.0F, (ItemStack)var6.get(var14), true, this.Н[var11++]);
         }
      }
   }

   private void в(Entity var1, float var2, float var3, GuiGraphicsExtractor var4) {
      if (!(var1 instanceof Player var5) || !this.в(var4, var5, var2 + 10.0F, var3 + 10.0F, 43.0F, 43.0F)) {
         if (!this.replaceSkinSetting.getValue()) {
            if (var1 instanceof LivingEntity var8) {
               GpuTextureView var9 = RenderTextureUtils.getEntityTextureView(var8);
               if (var9 != null) {
                  GuiDrawing.drawFlippedTextureNearest(
                     var2 + 10.0F, var3 + 10.0F, 43.0F, 43.0F, new Vector4f(11.0F), new Vector4f(0.125F), new Vector4i(-1), var9
                  );
               }
            }
         } else {
            Identifier var10000;
            label22: {
               if (var1 instanceof LivingEntity var6 && var6.hurtTime > 0) {
                  var10000 = I;
                  break label22;
               }

               var10000 = у;
            }

            Identifier var7 = var10000;
            GuiDrawing.flush(SdfFonts.medium(), SdfFonts.icons());
            GuiDrawing.drawTexture(var2 + 10.0F, var3 + 10.0F, 43.0F, 43.0F, new Vector4f(11.0F), new Vector4f(0.0F, 0.0F, 1.0F, 1.0F), new Vector4i(-1), var7);
         }
      }
   }

   private String method_432__String_10kvj7p(Entity var1) {
      if (var1 == null) {
         return "";
      } else {
         return var1 instanceof Player var2 ? NameProtectText.getProtectedPlayerName(var2) : NameProtectText.protectText(var1.getName().getString());
      }
   }

   private void т_(float var1) {
      boolean var2 = var1 > 0.0F;
      if (var2 != this.Пж) {
         if (var2 && this.Е西.getValue() < 0.01F) {
            this.ЕК.reset(0.0F);
            this.Е弟.reset(0.0F);
         }

         this.ЕК.setEasing(var2 ? DoubleEasings.BACK_OUT : DoubleEasings.CUBIC_OUT);
         this.ЕК.setSpeed(var2 ? 5.5F : 10.0F);
         this.Пж = var2;
      }

      this.Е西.update(var1);
      this.ЕК.update(var1);
      if (var2) {
         this.Е弟.update(1.0F);
      }
   }

   private void Т(float var1, float var2, int var3) {
      AnimatedIntegerRenderer.draw(SdfFonts.medium(), this.healthTransition, var1, var2, 13, var3, true);
   }

   private float method_432__float(Entity var1) {
      if (this.targetHudSetting.is(ЗП必)) {
         return 220.0F;
      } else if (var1 == null) {
         return 200.0F;
      } else {
         float var2 = SdfFonts.medium().getRenderer().getWidth(this.method_432__String_10kvj7p(var1), 16.0F, 0.0F);
         return 200.0F;
      }
   }

   private boolean OР() {
      return this.targetParticlesSetting.is(ЗлШ);
   }

   private String М(LivingEntity var1) {
      float var2 = (float)Math.max(0, var1.getUseItemRemainingTicks()) / 20.0F;
      return this.field_417__DecimalFormat_lkr5tf.format((double)var2) + "s";
   }

   private float 弟ф() {
      return Math.clamp((this.Е弟.getValue() - 0.12F) / 0.88F, 0.0F, 1.0F);
   }

   @Override
   public void closeInteractions() {
      this.getSettingsPopup().close();
   }

   private void в(LivingEntity var1, float var2, float var3, float var4, float var5) {
      float var6 = var1.hurtTime > 0 ? Math.min(0.5F, (float)var1.hurtTime / (float)Math.max(1, var1.hurtDuration)) : 0.0F;
      if (!this.fromHeadSetting.getValue()) {
         this.зж = var6;
      } else {
         boolean var7 = this.OР();
         int var8 = Math.max(1, Math.round(this.particleCountSetting.getValue()));
         ThreadLocalRandom var9 = ThreadLocalRandom.current();
         if (var6 > this.зж) {
            if (var7) {
               for (int var10 = 0; var10 < var8; var10++) {
                  this.ф.add(new TargetHud.ParticleEmitter(new Vec3((double)(var4 + 2.0F), (double)(var5 + 2.0F), 0.0)));
               }
            } else {
               int var19 = Math.max(1, Math.round((float)var8 * 10.0F / 17.0F));
               int var11 = Math.max(0, var8 - var19);

               for (int var12 = 0; var12 < var19; var12++) {
                  double var13 = (Math.PI * 2) * (double)var12 / (double)var19 + var9.nextDouble(-0.3, 0.3);
                  double var15 = var9.nextDouble(4.0, 20.0);
                  double var17 = var9.nextDouble(16.0, 34.0);
                  this.ф
                     .add(
                        new TargetHud.ParticleEmitter(
                           (double)var4 + Math.cos(var13) * var15,
                           (double)var5 + Math.sin(var13) * var15,
                           Math.cos(var13) * var17,
                           Math.sin(var13) * var17 - 6.0
                        )
                     );
               }

               for (int var21 = 0; var21 < var11; var21++) {
                  double var23 = var9.nextDouble(Math.PI * 2);
                  double var24 = var9.nextDouble(8.0, 22.0);
                  this.ф
                     .add(
                        new TargetHud.ParticleEmitter(
                           var9.nextDouble(-6.0, (double)(var2 + 6.0F)),
                           var9.nextDouble(-6.0, (double)(var3 + 6.0F)),
                           Math.cos(var23) * var24,
                           Math.sin(var23) * var24 - 5.0
                        )
                     );
               }
            }
         }

         this.зж = var6;
         if (!var7) {
            this.зщ = this.зщ + this.з7 * 2.5F;

            while (this.зщ >= 1.0F) {
               this.зщ--;
               if (this.ф.size() >= Math.max(40, var8 * 2)) {
                  break;
               }

               double var20 = var9.nextDouble(Math.PI * 2);
               double var22 = var9.nextDouble(6.0, 16.0);
               this.ф
                  .add(
                     new TargetHud.ParticleEmitter(
                        var9.nextDouble(-6.0, (double)(var2 + 6.0F)),
                        var9.nextDouble(-6.0, (double)(var3 + 6.0F)),
                        Math.cos(var20) * var22,
                        Math.sin(var20) * var22 - 4.0
                     )
                  );
            }
         }
      }
   }

   private void 弟(float var1, float var2, boolean var3) {
      if (var3) {
         this.зЧ = var1;
         this.зO = var2;
      } else {
         this.зТ = var1;
         this.зъ = var2;
      }
   }

   private boolean в(GuiGraphicsExtractor var1, Player var2, float var3, float var4, float var5, float var6) {
      if (this.model3dSetting.getValue() && var1 != null && var2 != null) {
         Window var7 = MC.getWindow();
         if (!var7.isIconified() && var7.getScreenWidth() > 0 && var7.getScreenHeight() > 0) {
            float var8 = (float)var7.getGuiScale();
            if (Float.isFinite(var8) && !(var8 <= 0.0F)) {
               Vector2f var9 = ScreenProjection.transformPixelPosition(var3, var4);
               Vector2f var10 = ScreenProjection.transformPixelPosition(var3 + var5, var4 + var6);
               if (Float.isFinite(var9.x) && Float.isFinite(var9.y) && Float.isFinite(var10.x) && Float.isFinite(var10.y)) {
                  float var11 = Math.min(var9.x, var10.x);
                  float var12 = Math.min(var9.y, var10.y);
                  float var13 = Math.abs(var10.x - var9.x);
                  float var14 = Math.abs(var10.y - var9.y);
                  if (!(var13 < 1.0F) && !(var14 < 1.0F)) {
                     int var15 = Math.max(1, Math.round(Math.min(var5, var6) * this.method_419__float() / var8));
                     EntityRenderDispatcher var16 = MC.getEntityRenderDispatcher();
                     float var17 = MC.getDeltaTracker().getGameTimeDeltaPartialTick(true);
                     EntityRenderState var18 = var16.extractEntity(var2, var17);
                     if (var18 instanceof LivingEntityRenderState var19) {
                        var18.lightCoords = 15728880;
                        var18.shadowPieces.clear();
                        var18.outlineColor = 0;
                        var19.isInvisible = false;
                        var19.isInvisibleToPlayer = false;
                        var19.bodyRot = 188.0F;
                        var19.yRot = 0.0F;
                        var19.xRot = 0.0F;
                        var19.pose = Pose.STANDING;
                        var19.scale = 1.0F;
                        var19.boundingBoxWidth = 0.6F;
                        var19.boundingBoxHeight = 1.8F;
                        if (var19 instanceof AvatarRenderState var20) {
                           var20.walkAnimationSpeed = 0.0F;
                           var20.walkAnimationPos = 0.0F;
                           var20.attackTime = 0.0F;
                        }

                        float var25 = Math.clamp(GuiRenderContext.getOpacity() / 255.0F, 0.0F, 1.0F);
                        if (var25 <= 0.01F) {
                           return true;
                        } else {
                           int var21 = Math.max(1, Math.round((float)var15 / 1.28F * this.size3dSetting.getValue()));
                           Quaternionf var22 = new Quaternionf().rotateZ((float) Math.PI);
                           Quaternionf var23 = new Quaternionf();
                           Vector3f var24 = new Vector3f(0.0F, 1.52F, 0.0F);
                           EntityPreviewEffects.register(var18, var25);
                           Нл.put(var18, new float[]{var11, var12, var13, var14});
                           var1.entity(var18, (float)var21, var24, var22, var23, 0, 0, var15, var15);
                           return true;
                        }
                     } else {
                        return false;
                     }
                  } else {
                     return false;
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public void releaseMouse() {
      this.getSettingsPopup().releaseMouse();
   }

   private void М(float var1, float var2, boolean var3) {
      if (var3) {
         this.зЛ = var1;
         this.зO = var2;
      } else {
         this.зЮ = var1;
         this.зъ = var2;
      }
   }

   private void в(Entity var1, float var2, float var3, float var4, HudRenderEvent var5) {
      if (var1 instanceof LivingEntity var6) {
         if (this.targetHudSetting.is(ЗПШ)) {
            this.в(var1, var6, var2, var3, var5.getGraphics());
         } else {
            var3 += 16.0F * (1.0F - this.ЕК.getValue());
            float var7 = this.Е西.getValue();
            float var8 = var4 - 8.0F - 74.0F;
            float var9 = this.ъ(var6);
            float var10 = var6.getAbsorptionAmount();
            float var11 = ((LivingHandAnimationState)var6).dimasik_26_2_main$getFixedMaxHp();
            ItemStack var12 = this.method_432__ItemStack_1batz4a(var6);
            if (!var12.isEmpty()) {
               this.ж = var12.copy();
            }

            this.Еб.update(var12.isEmpty() ? 0.0F : 1.0F);
            float var13 = Math.min(this.ЕО.getValue() / var11, 1.0F);
            float var14 = var8 * var13;
            float var15 = Math.min(this.ЕС.getValue() / var11, 1.0F);
            float var16 = var8 * var15;
            this.弟(var6, var4);
            this.в(var14, var9, false, var11);
            this.в(var16, var10, true, var11);
            float var17 = this.弟衣();
            float var18 = this.弟ф();
            GuiRenderContext.setOpacity(255.0F * this.Е西.getValue());
            ScreenProjection.scaleAroundRect(var2, var3, var4, 74.0F, var17);
            GuiDrawing.beginBatch(SdfFonts.medium(), SdfFonts.icons());
            GuiDrawing.drawThemedPanel(var2, var3, var4, 74.0F, 12.0F);
            this.в(var1, var2, var3, -1, var7, var5.getGraphics());
            this.в(var6, var12, var2, var3, var5.getGraphics(), var7);
            int var19 = ThemeEditor.Я(ThemeColorRole.MAIN);
            int var20 = ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), ThemeEditor.method_37(ThemeColorRole.MAIN) / 255.0F * 0.3F);
            int var21 = ColorUtils.withOpacity(PackedColorMath.scaleBrightness(var19, 0.5F), ThemeEditor.method_37(ThemeColorRole.MAIN) / 255.0F * 0.3F);
            int[] var22 = this.в(var9, var11);
            if (this.healthBarSetting.is(ЗПъ)) {
               GuiDrawing.drawRoundedRect(var2 + 74.0F, var3 + 51.0F, var8, 12.0F, 4.0F, new Vector4i(var22[0], var22[1], var22[1], var22[0]));
               GuiDrawing.drawRoundedRect(var2 + 74.0F, var3 + 51.0F, var14 * var18, 12.0F, 4.0F, new Vector4i(var22[2], var22[4], var22[4], var22[2]));
            } else {
               GuiDrawing.drawRoundedRect(var2 + 74.0F, var3 + 51.0F, var8, 12.0F, 4.0F, new Vector4i(var20, var21, var21, var20));
               GuiDrawing.drawRoundedRect(
                  var2 + 74.0F,
                  var3 + 51.0F,
                  var14 * var18,
                  12.0F,
                  4.0F,
                  new Vector4i(PackedColorMath.scaleBrightness(var19, 0.5F), var19, var19, PackedColorMath.scaleBrightness(var19, 0.5F))
               );
            }

            if (var16 > 0.0F) {
               GuiDrawing.drawRoundedRect(
                  var2 + 74.0F,
                  var3 + 51.0F,
                  var16 * var18,
                  12.0F,
                  4.0F,
                  new Vector4i(
                     PackedColorMath.scaleBrightness(PackedColorMath.rgb(255, 210, 0), 0.5F),
                     PackedColorMath.rgb(255, 210, 0),
                     PackedColorMath.rgb(255, 210, 0),
                     PackedColorMath.scaleBrightness(PackedColorMath.rgb(255, 210, 0), 0.5F)
                  )
               );
            }

            this.в(var1, var2, var3, var9, var4, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT), var10);
            GuiRenderContext.disableScissor();
            this.в(var6, var2, var3, var5.getGraphics(), var7);
            this.method_38(var2, var3, var7);
            GuiDrawing.endBatch(SdfFonts.medium(), SdfFonts.icons());
            ScreenProjection.unscaleAroundRect(var2, var3, var4, 76.0F, var17);
            GuiRenderContext.resetOpacity();
         }
      }
   }

   private int[] в(float var1, float var2) {
      if ((double)var1 >= (double)var2 * 0.7) {
         return new int[]{
            PackedColorMath.rgb(0, 40, 8),
            PackedColorMath.rgb(0, 80, 15),
            PackedColorMath.rgb(0, 60, 12),
            PackedColorMath.rgb(0, 160, 40),
            PackedColorMath.rgb(0, 190, 45)
         };
      } else {
         return (double)var1 >= (double)var2 * 0.35
            ? new int[]{
               PackedColorMath.rgb(50, 55, 25),
               PackedColorMath.rgb(85, 70, 50),
               PackedColorMath.rgb(55, 50, 22),
               PackedColorMath.rgb(140, 130, 60),
               PackedColorMath.rgb(160, 150, 70)
            }
            : new int[]{
               PackedColorMath.rgb(50, 35, 25),
               PackedColorMath.rgb(70, 45, 40),
               PackedColorMath.rgb(80, 42, 32),
               PackedColorMath.rgb(160, 90, 70),
               PackedColorMath.rgb(180, 100, 75)
            };
      }
   }

   private void в(Entity var1, LivingEntity var2, float var3, float var4, GuiGraphicsExtractor var5) {
      float var6 = this.Е西.getValue();
      float var7 = 0.96F + 0.04F * var6;
      float var8 = this.ЕВ.getValue();
      float var9 = this.ЕЬ.getValue();
      float var10 = this.ЕУ.getValue();
      float var11 = Math.max(1.0F, var2.getMaxHealth());
      float var12 = Math.clamp(var8 / var11, 0.0F, 1.0F);
      float var13 = Math.clamp(var9 / var11, 0.0F, 1.0F);
      float var14 = var2.getAbsorptionAmount();
      float var15 = Math.clamp(this.ЕС.getValue() / var11, 0.0F, 1.0F);
      float var16 = 192.0F;
      float var17 = 32.0F;
      float var18 = 17.25F;
      this.в(var2, 220.0F, 63.0F, 31.5F, 31.5F);
      this.в(var12, this.ъ(var2), false, var16, var17, var18);
      this.в(var15, var14, true, var16, var17, var18);
      GuiRenderContext.setOpacity(255.0F * var6);
      ScreenProjection.scaleAroundRect(var3, var4, 220.0F, 63.0F, var7);
      GuiDrawing.beginBatch(SdfFonts.medium(), SdfFonts.icons());
      GuiDrawing.drawThemedPanel(var3, var4, 220.0F, 63.0F, 14.0F);
      this.в(var1, var3, var4, var5);
      String var19 = this.method_432__String_10kvj7p(var1);
      GuiDrawing.drawTextFaded(SdfFonts.medium(), Component.literal(var19), var3 + 60.0F, var4 + 14.0F, 14, ColorUtils.opaqueRgb(255, 255, 255), 105.0F, 14.0F);
      ItemStack[] var20 = new ItemStack[]{
         var2.getItemBySlot(EquipmentSlot.FEET),
         var2.getItemBySlot(EquipmentSlot.LEGS),
         var2.getItemBySlot(EquipmentSlot.CHEST),
         var2.getItemBySlot(EquipmentSlot.HEAD),
         var2.getMainHandItem(),
         var2.getOffhandItem()
      };
      ArrayList var21 = new ArrayList();

      for (ItemStack var25 : var20) {
         if (!var25.isEmpty()) {
            var21.add(var25);
         }
      }

      for (int var26 = 0; var26 < var21.size(); var26++) {
         float var28 = this.П(var3, (float)(60 + var26 * 18));
         float var30 = this.П(var4, 33.0F);
         GuiDrawing.drawItem(var28, var30, 18.0F, 18.0F, (ItemStack)var21.get(var26), false, this.Н[var26]);
      }

      int var27 = ThemeEditor.Я(ThemeColorRole.MAIN);
      int var29 = ColorUtils.withOpacity(var27, ThemeEditor.method_37(ThemeColorRole.MAIN) / 255.0F * 0.25F);
      float var31 = 2.8F + 0.55F * var10;
      GuiDrawing.drawProgressRing(var3 + 173.0F, var4 + 13.0F, 38.0F, 2.8F, 1.0F, var29);
      if (var13 > var12 + 0.001F) {
         GuiDrawing.drawProgressRing(var3 + 173.0F, var4 + 13.0F, 38.0F, 2.8F, var13, ColorUtils.withOpacity(var27, 0.38F));
      }

      if (var12 > 0.001F) {
         if (var10 > 0.01F) {
            GuiDrawing.drawProgressRing(var3 + 171.5F, var4 + 11.5F, 41.0F, 1.8F, var12, ColorUtils.withOpacity(var27, 0.22F * var10));
         }

         GuiDrawing.drawProgressRing(var3 + 173.0F, var4 + 13.0F, 38.0F, var31, var12, var27);
      }

      if (var15 > 0.001F) {
         GuiDrawing.drawProgressRing(var3 + 173.0F, var4 + 13.0F, 38.0F, var31, var15, з3);
      }

      int var32 = ColorUtils.lerpRgbaVector(ColorUtils.opaqueRgb(255, 255, 255), var27, 0.32F * var10);
      this.Т(var3 + 191.5F, var4 + 24.5F, var32);
      GuiRenderContext.disableScissor();
      this.method_38(var3, var4, var6);
      GuiDrawing.endBatch(SdfFonts.medium(), SdfFonts.icons());
      ScreenProjection.unscaleAroundRect(var3, var4, 220.0F, 63.0F, var7);
      GuiRenderContext.resetOpacity();
   }

   public static float[] в(EntityRenderState var0) {
      return Нл.remove(var0);
   }

   private Entity method_432__Entity_vffyji(LivingEntity var1) {
      return (Entity)(var1 == null && MC.gui.screen() instanceof ChatScreen ? MC.player : var1);
   }

   private void method_38(float var1, float var2, float var3) {
      if (this.fromHeadSetting.getValue() || this.fromBarSetting.getValue() || !this.ф.isEmpty()) {
         long var4 = System.currentTimeMillis();
         this.ф.removeIf(var2x -> var4 - var2x.аг > var2x.аЖ);
         int var6 = ThemeEditor.Я(ThemeColorRole.MAIN);

         for (TargetHud.ParticleEmitter var8 : this.ф) {
            int var9 = var8.лМ != 0 ? var8.лМ : var6;
            float var10 = var8.лМ != 0 ? 1.0F : ThemeEditor.method_37(ThemeColorRole.MAIN) / 255.0F;
            if (var8.хР && !var8.хз) {
               var8.ДЪ = MathUtils.approachFrame(var8.ДЪ, 1.0F, 10.0F);
               var8.ЕЗ = MathUtils.lerpFrame(var8.ЕЗ, var8.ЕН, 0.75F);
               float var27 = 1.0F - (float)(var4 - var8.аг) / (float)var8.аЖ;
               float var29 = var1 + (float)var8.ЕЗ.x;
               float var31 = var2 + (float)var8.ЕЗ.y;
               GuiDrawing.drawRoundedRect(var29 - 6.0F, var31 - 6.0F, 8.0F, 8.0F, 3.0F, ColorUtils.withOpacity(var9, var10 * var8.ДЪ * var27 * var3));
            } else {
               var8.Ь(this.з7, var4);
               if (var8.хР) {
                  float var26 = 1.0F - (float)(var4 - var8.аг) / (float)var8.аЖ;
                  float var28 = var1 + (float)var8.аЕ;
                  float var30 = var2 + (float)var8.аЗ;
                  GuiDrawing.drawRoundedRect(var28 - 6.0F, var30 - 6.0F, 8.0F, 8.0F, 3.0F, ColorUtils.withOpacity(var9, var10 * var26 * var3));
               } else {
                  float var11 = (float)(var4 - var8.аг) / (float)var8.аЖ;
                  float var12 = Math.min(var11 / 0.15F, 1.0F);
                  float var13 = 1.0F - Math.max(0.0F, (var11 - 0.6F) / 0.4F);
                  float var14 = var12 * var12 * (3.0F - 2.0F * var12) * var13;
                  float var15 = 0.8F + 0.2F * (float)Math.sin((double)((float)(var4 - var8.аг) * 0.01F + var8.Дl));
                  float var16 = var8.Д7 * (0.75F + 0.25F * var13);
                  int var17 = ColorUtils.lerpRgbaVector(var9, ColorUtils.packArgb(255, 255, 255, 255.0), var8.До * 0.5F);
                  float var18 = var1 + (float)var8.аЕ;
                  float var19 = var2 + (float)var8.аЗ;
                  float var20 = var3 * var14 * var15;
                  float var21 = var16 * 2.2F;

                  for (int var22 = (int)var21; var22 > 0; var22--) {
                     float var23 = 1.0F - (float)var22 / var21;
                     float var24 = var20 * 0.11F * var23 * var23;
                     if (!(var24 <= 0.004F)) {
                        float var25 = var16 + (float)var22;
                        GuiDrawing.drawRoundedRect(var18 - var25, var19 - var25, var25 * 2.0F, var25 * 2.0F, var25 - 1.0F, ColorUtils.withOpacity(var9, var24));
                     }
                  }

                  GuiDrawing.drawRoundedRect(
                     var18 - var16, var19 - var16, var16 * 2.0F, var16 * 2.0F, var16 - 1.0F, ColorUtils.withOpacity(var17, var20 * 0.7F)
                  );
               }
            }
         }
      }
   }

   public CopyOnWriteArrayList<TargetHud.ParticleEmitter> method_5f1f__CopyOnWriteArrayList_giui9w() {
      return this.ф;
   }

   @Override
   public boolean mouseClicked(float var1, float var2, int var3) {
      if (var3 == 1
         && ScreenProjection.containsPoint(
            (double)var1, (double)var2, (double)this.method_435__float(), (double)this.method_41c__float(), (double)this.уе(), (double)this.у诶()
         )) {
         this.getSettingsPopup().toggleAt(var1, var2);
         return true;
      } else {
         return this.getSettingsPopup().mouseClicked(var1, var2, var3);
      }
   }

   public void у(HudRenderEvent var1) {
      if (!DimasikClient.getInstance().getManagers().getModules().getHud().getElementsSetting().isSelected(З必у)) {
         this.Е西.reset(0.0F);
         this.ЕК.reset(0.0F);
         this.Е弟.reset(0.0F);
         this.Пж = false;
         this.ф.clear();
         this.хж = 0L;
         this.п(0.0F);
         this.О(0.0F);
      } else {
         GuiRenderContext.setMatrix(new Matrix4f());
         long var2 = System.nanoTime();
         this.з7 = this.хж == 0L ? 0.0F : Math.min(0.05F, (float)(var2 - this.хж) / 1.0E9F);
         this.хж = var2;
         LivingEntity var4 = DimasikClient.getInstance().getManagers().getModules().getAttackAura().method_420__LivingEntity_2zo57r();
         Entity var5 = this.method_432__Entity_vffyji(var4);
         float var6 = var5 != null ? 1.0F : 0.0F;
         if ((var5 != null ? var5 : this.Д) instanceof LivingEntity var8) {
            float var9 = this.ъ(var8);
            float var10 = var8.getAbsorptionAmount();
            if (var5 != this.Д && var5 != null) {
               this.ЕО.reset(var9);
               this.ЕВ.reset(var9);
               this.ЕЬ.reset(var9);
               this.ЕУ.reset(0.0F);
               this.зв = var9;
               this.healthTransition.reset(Math.round(var9));
               this.ЕС.reset(var10);
               this.Еб.reset(0.0F);
               this.ж = ItemStack.EMPTY;
               this.зЮ = -1.0F;
               this.зъ = -1.0F;
               this.зЛ = -1.0F;
               this.зO = -1.0F;
               this.зТ = -1.0F;
               this.зЧ = -1.0F;
               this.зж = 0.0F;
               this.зщ = 0.0F;
               this.ф.clear();
            }

            this.ЕС.update(var10);
            this.ЕО.update(var9);
            if (this.targetHudSetting.is(ЗПа)) {
               if (this.зв >= 0.0F && Math.abs(var9 - this.зв) > 0.001F) {
                  this.ЕУ.reset(1.0F);
               }

               this.ЕВ.update(var9);
               this.ЕЬ.update(var9);
               this.ЕУ.update(0.0F);
               this.healthTransition.update(Math.round(var9), this.з7);
               this.зв = var9;
            }
         }

         this.т_(var6);
         if (this.Е西.getValue() < 0.01F) {
            this.ф.clear();
            this.п(0.0F);
            this.О(0.0F);
         } else {
            Entity var15 = var5 != null ? var5 : this.Д;
            float var16 = this.method_432__float(var15);
            this.О(this.弟2());
            this.п(var16);
            float var17 = this.method_435__float();
            float var11 = this.method_41c__float();
            if (this.Е西.getValue() > 0.0F) {
               this.зШ();

               try {
                  this.в(var15, var17, var11, var16, var1);
               } finally {
                  this.зЯ();
               }
            }

            this.Д = var5 != null ? var5 : this.Д;
         }
      }
   }

   private float ъ(LivingEntity var1) {
      boolean var2 = DimasikClient.getInstance().getManagers().getModules().getScoreboardHP().isEnabled();
      if (var2) {
         float var3 = EntityHealthUtils.getHealth(var1);
         float var4 = var1.getHealth() + var1.getAbsorptionAmount();
         return (double)var3 == Math.floor((double)var4) ? var1.getHealth() : Math.max(0.0F, var3);
      } else {
         return var1.getHealth();
      }
   }

   private float 弟2() {
      return this.targetHudSetting.is(ЗПе) ? 63.0F : 74.0F;
   }

   public TargetHud() {
      super(З必й, 10.0F, 10.0F, 100.0F, 100.0F);
      this.targetHudSetting = new ModeSetting(З必6, 1, new SettingOption(З必8), new SettingOption(З必ю));
      this.healthBarSetting = new ModeSetting(З必м, 1, new SettingOption(З必ь), new SettingOption(З必и));
      this.fromHeadSetting = new BooleanSetting(З必е, true);
      this.fromBarSetting = new BooleanSetting(З必М, true);
      this.particleCountSetting = new SliderSetting(З必ч, 16.0F, 1.0F, 67.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.fromHeadSetting.getValue() || this.fromBarSetting.getValue());
      this.targetParticlesSetting = new ModeSetting(З必诶, 1, new SettingOption(З必Б), new SettingOption(З必西))
         .visibleWhen(() -> this.fromHeadSetting.getValue() || this.fromBarSetting.getValue());
      this.replaceSkinSetting = new BooleanSetting(З必К, false);
      this.model3dSetting = new BooleanSetting(З必弟, false);
      this.size3dSetting = new SliderSetting(З必О, 1.0F, 0.6F, 2.0F).withStep(0.05F).visibleWhen(this.model3dSetting::getValue);
      this.ЕО = new TimedAnimation(0.0F, 3.0F, DoubleEasings.CUBIC_OUT);
      this.ЕВ = new TimedAnimation(0.0F, 6.0F, DoubleEasings.CUBIC_OUT);
      this.ЕЬ = new TimedAnimation(0.0F, 2.6F, DoubleEasings.CUBIC_OUT);
      this.ЕУ = new TimedAnimation(0.0F, 4.5F, DoubleEasings.CUBIC_OUT);
      this.healthTransition = new AnimatedIntegerTransition();
      this.Еб = new TimedAnimation(0.0F, 8.0F, DoubleEasings.CUBIC_OUT);
      this.ЕС = new TimedAnimation(0.0F, 3.0F, DoubleEasings.CUBIC_OUT);
      this.field_417__DecimalFormat_lkr5tf = new DecimalFormat(З必к, new DecimalFormatSymbols(Locale.US));
      this.ф = new CopyOnWriteArrayList<>();
      this.Д = null;
      this.Н = new BatchedItemAtlas.Handle[6];
      this.ж = ItemStack.EMPTY;
      this.зЮ = -1.0F;
      this.зъ = -1.0F;
      this.зЛ = -1.0F;
      this.зO = -1.0F;
      this.зТ = -1.0F;
      this.зЧ = -1.0F;
      this.зв = -1.0F;
      this.зж = 0.0F;
      this.hudRenderEventListener = this::у;

      for (int var1 = 0; var1 < this.Н.length; var1++) {
         this.Н[var1] = new BatchedItemAtlas.Handle(true);
      }

      this.у(
         new Setting[]{
            this.targetHudSetting,
            this.healthBarSetting,
            this.fromHeadSetting,
            this.fromBarSetting,
            this.particleCountSetting,
            this.targetParticlesSetting,
            this.replaceSkinSetting,
            this.model3dSetting,
            this.size3dSetting
         }
      );
   }

   private ItemStack method_432__ItemStack_1batz4a(LivingEntity var1) {
      if (!var1.isUsingItem()) {
         return ItemStack.EMPTY;
      } else {
         ItemStack var2 = var1.getUseItem();
         if (var2.isEmpty()) {
            return ItemStack.EMPTY;
         } else {
            ItemUseAnimation var3 = var2.getUseAnimation();
            return var3 != ItemUseAnimation.EAT && var3 != ItemUseAnimation.DRINK ? ItemStack.EMPTY : var2;
         }
      }
   }

   public static class ParticleEmitter {
      private final boolean хР;
      private final boolean хз;
      private final int лМ;
      private final long аг = System.currentTimeMillis();
      private final long аЖ;
      private final float Д7;
      private final float Дl = ThreadLocalRandom.current().nextFloat() * 10.0F;
      private final float До = ThreadLocalRandom.current().nextFloat();
      private double аЕ;
      private double аЗ;
      private double аН;
      private double аЩ;
      private double аа;
      private double ас;
      private double ах;
      private double а必;
      private double аП;
      private Vec3 ЕЗ;
      private Vec3 ЕН;
      private float ДЪ;
      private static final float сдЬ = 10.0F;
      private static final long сдУ = 900L;
      private static final long сдб = 700L;
      private static final float сдС = 1.8F;
      private static final float сдд = 1.8F;
      private static final float сдИ = 10.0F;
      private static final long сд9 = 1250L;
      private static final long сдк = 750L;
      private static final float сд3 = 4.0F;
      private static final long сд衣 = 900L;
      private static final long сдХ = 700L;
      private static final float сд1 = 1.8F;
      private static final float сдн = 1.8F;
      private static final float сд_ = 10.0F;
      private static final float сд0 = -75.0F;
      private static final float сду = 75.0F;
      private static final float сдI = -75.0F;
      private static final float сды = 75.0F;
      private static final float сдш = -75.0F;
      private static final float сдц = 75.0F;
      private static final long сИЕ = 1250L;
      private static final long сИЗ = 750L;
      private static final float сИН = 4.0F;
      private static final float сИЩ = 10.0F;
      private static final double сИа = 0.7;
      private static final double сИс = 3.2;
      private static final double сИх = 0.004;
      private static final float сИ必 = 4.0F;
      private static final double сИП = 0.4;
      private static final double сИф = 0.55;
      private static final double сИл = 0.55;
      private static final float сИД = 18.0F;
      private static final double сИШ = 0.002;
      private static final float сИР = 4.0F;
      private static final double сИз = 6.0;
      private static final double сИр = 0.0017;
      private static final float сИГ = 3.0F;
      private static final double сИт = 4.0;

      public ParticleEmitter(double var1, double var3, double var5, double var7) {
         this(var1, var3, var5, var7, 0);
      }

      public ParticleEmitter(Vec3 var1) {
         this(var1, 0);
      }

      public ParticleEmitter(double var1, double var3, double var5, double var7, int var9) {
         this.хР = false;
         this.хз = false;
         this.лМ = var9;
         this.аЕ = var1;
         this.аЗ = var3;
         this.аН = var5;
         this.аЩ = var7;
         this.аЖ = 900L + ThreadLocalRandom.current().nextLong(700L);
         this.Д7 = 1.8F + ThreadLocalRandom.current().nextFloat() * 1.8F;
      }

      public ParticleEmitter(double var1, double var3, double var5, double var7, double var9, double var11, int var13, boolean var14) {
         this.хР = var14;
         this.хз = true;
         this.лМ = var13;
         this.аа = var1;
         this.ас = var3;
         this.ах = var5;
         this.а必 = var5;
         this.аП = var7;
         this.аН = var9;
         this.аЩ = var11;
         this.аЕ = var1 + Math.sin(var7) * var5;
         this.аЗ = var3 - Math.cos(var7) * var5;
         if (var14) {
            this.аЖ = 1250L + ThreadLocalRandom.current().nextLong(750L);
            this.Д7 = 4.0F;
         } else {
            this.аЖ = 900L + ThreadLocalRandom.current().nextLong(700L);
            this.Д7 = 1.8F + ThreadLocalRandom.current().nextFloat() * 1.8F;
         }
      }

      private void Ь(float var1, long var2) {
         if (this.хз) {
            this.аП = this.аП + this.аН * (double)var1;
            this.ах = this.ах + this.аЩ * (double)var1;
            this.ах = this.ах + (this.а必 - this.ах) * (double)Math.min(1.0F, var1 * 10.0F);
            this.аН = this.аН * Math.exp((double)(-var1) * 0.7);
            this.аЩ = this.аЩ * Math.exp((double)(-var1) * 3.2);
            double var4 = Math.sin((double)var2 * 0.004 + (double)(this.Дl * 4.0F)) * 0.4;
            this.аЕ = this.аа + Math.sin(this.аП) * (this.ах + var4);
            this.аЗ = this.ас - Math.cos(this.аП) * (this.ах + var4);
         } else {
            this.аН = this.аН * Math.exp((double)(-var1) * 0.55);
            this.аЩ = this.аЩ * Math.exp((double)(-var1) * 0.55);
            this.аЩ += (double)(18.0F * var1);
            this.аЕ = this.аЕ + this.аН * (double)var1 + Math.sin((double)var2 * 0.002 + (double)(this.Дl * 4.0F)) * 6.0 * (double)var1;
            this.аЗ = this.аЗ + this.аЩ * (double)var1 + Math.cos((double)var2 * 0.0017 + (double)(this.Дl * 3.0F)) * 4.0 * (double)var1;
         }
      }

      public ParticleEmitter(Vec3 var1, int var2) {
         this.хР = true;
         this.хз = false;
         this.лМ = var2;
         this.ЕЗ = var1;
         this.ЕН = var1.add(
            (double)(-ThreadLocalRandom.current().nextFloat(-75.0F, 75.0F)),
            (double)(-ThreadLocalRandom.current().nextFloat(-75.0F, 75.0F)),
            (double)(-ThreadLocalRandom.current().nextFloat(-75.0F, 75.0F))
         );
         this.аЖ = 1250L + ThreadLocalRandom.current().nextLong(750L);
         this.Д7 = 4.0F;
      }
   }
}
