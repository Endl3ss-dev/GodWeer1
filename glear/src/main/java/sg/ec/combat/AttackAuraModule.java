package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.lwjgl.glfw.GLFW;

public class AttackAuraModule extends Module {
   private final ModeSetting modeSetting;
   private final SliderSetting distanceSetting;
   private final SliderSetting fovSetting;
   private final ColorSetting fovCircleColorSetting;
   private final SliderSetting fovCircleOpacitySetting;
   private final SliderSetting attackDistanceSetting;
   private final SliderSetting snapTicksSetting;
   private final MultiToggleSetting optionsSetting;
   private final ModeSetting ЕО;
   private final ModeSetting sortModeSetting;
   private final BooleanSetting clientRotationSetting;
   private final ModeSetting targetDisplaySetting;
   private final SliderSetting bladeCountSetting;
   private final SliderSetting bladeSizeSetting;
   private final BooleanSetting bladesThroughWallsSetting;
   private final ModeSetting typeSetting;
   private final BooleanSetting redOnHitSetting;
   private final BooleanSetting throughWallsSetting;
   private final SliderSetting jellyParticleSizeSetting;
   private final SliderSetting jellyLayersSetting;
   private final SliderSetting ringSpeedSetting;
   private final SliderSetting soulCountSetting;
   private final BooleanSetting crystalsSeeThroughSetting;
   private final BooleanSetting Щ7;
   private final BooleanSetting lightingSetting;
   private final BooleanSetting glowSetting;
   private final BooleanSetting ЩЪ;
   private final BooleanSetting distortionSetting;
   private final SliderSetting distortionStrengthSetting;
   private final BooleanSetting useThemeColorSetting;
   private final ColorSetting displayColorSetting;
   private final ColorSetting crystalGradientColorSetting;
   private final AttackReadiness.Settings field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5;
   private final EntityTargetQuery.TargetFilter field_417__cCSVaCuFLEOR5i6a_BRFmICxeoy9fc07f_w5l10u;
   private LivingEntity Ч;
   private RotationStrategy rotationStrategy;
   private boolean лЯ;
   private boolean лЦ;
   private final ModelRotationStrategy modelRotationStrategy;
   // --- Combat core ported from sk 26.2 Aura (AttackAuraModule). The sk options excluded by the
   // task are deliberately absent here: Through walls / Hit through doors (glear AttackReadiness
   // bypass is kept instead), AntiAim (glear AntiAimModule), and Camera jitter ("Дрожание").
   // The 1.8 burst clock (AuraClicks/AuraBurst) was added back on a later request together with
   // "Режим кликов" (AuraHumanClicks): human click imitation that only applies in the 1.8 mode.
   private final AuraTargets auraTargets = new AuraTargets();
   private final AuraSprint auraSprint = new AuraSprint();
   private final AuraClicks clicks = new AuraClicks();
   private final AuraBurst burst = new AuraBurst();
   private final AuraHumanClicks humanClicks = new AuraHumanClicks();
   private final AuraHvHRotationStrategy auraHvHRotationStrategy;
   private final BooleanSetting breakShieldSetting;
   private final BooleanSetting disableOnDeathSetting;
   private boolean canCrit;
   private long lastAttackTime;
   private long attackCounter;
   private int auraTick;
   private int nextAttackTick;
   private static final long ATTACK_DELAY_MS = 473L;
   private static final String SKYCORE_HVH_MODE = new String("HvH");
   private static final String SKYCORE_ALL_SORT = new String("Все");
   private static final String SKYCORE_ONLY_CRITS = new String("Только криты");
   private static final String SKYCORE_ONLY_WITH_SPACE = new String("Только с пробелом");
   private static final String SKYCORE_TPS_SYNC = new String("Синхронизация с тпс");
   private int АЧ;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private final EventListener<PlayerTickEvent.Post> postListener;
   private final EventListener<ClientWorldTickEvent> clientWorldTickEventListener;
   private final EventListener<MovementInputEvent> movementInputEventListener;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private static final String MODULE_NAME = new String("AttackAura");
   private static final String MODULE_DESCRIPTION = new String("Автоматически наводится и атакует выбранную цель");
   private static final String Щжф = new String("Mode");
   private static final String Щжл = new String("Плавная");
   private static final String ЩжД = new String("Снапы");
   private static final String ЩжШ = new String("Фантайм");
   private static final String ЩжР = new String("ML");
   private static final String Щжз = new String("Fov");
   private static final String Щжр = new String("Дистанция");
   private static final float ЩжГ = 3.0F;
   private static final float Щжт = 5.0F;
   private static final float ЩжА = 0.1F;
   private static final String Щжг = new String("FOV");
   private static final float ЩжЖ = 90.0F;
   private static final float ЩжЭ = 180.0F;
   private static final String ЩжЙ = new String("Цвет круга FOV");
   private static final String ЩжФ = new String("Прозрачность круга FOV");
   private static final float ЩжЮ = 70.0F;
   private static final float Щжъ = 100.0F;
   private static final String ЩжЛ = new String("Дистанция перед аттакой");
   private static final float ЩжO = 1.5F;
   private static final float ЩжТ = 5.0F;
   private static final float ЩжЧ = 0.1F;
   private static final String Щжв = new String("Тики снапов");
   private static final float Щжж = 20.0F;
   private static final String Щжщ = new String("Настройки");
   private static final String Щж7 = new String("Только криты");
   private static final String Щжl = new String("Только с пробелом");
   private static final String Щжо = new String("Проверка на наводку");
   private static final String ЩжЪ = new String("Не бить через стены");
   private static final String Щжй = new String("Не бить когда ешь");
   private static final String ЩжЯ = new String("Отжимать щит");
   private static final String ЩжЦ = new String("Синхронизация с тпс");
   private static final String Щж4 = new String("Коррекция");
   private static final String Щжя = new String("Полная");
   private static final String Щж5 = new String("Сфокусированная");
   private static final String Щжэ = new String("Незаметная");
   private static final String Щж2 = new String("Тип сортировки");
   private static final String Щж6 = new String("Дистанция");
   private static final String Щж8 = new String("Здоровье");
   private static final String Щжю = new String("Броня");
   private static final String Щжч = new String("Ротация от клиента");
   private static final String Щжп = new String("Отображение цели");
   private static final String ЩжЫ = new String("Квадрат");
   private static final String Щж诶 = new String("Кольцо");
   private static final String ЩжБ = new String("Кристалики");
   private static final String Щж西 = new String("Куб");
   private static final String ЩжК = new String("Молнии");
   private static final String Щж弟 = new String("Обруч");
   private static final String ЩжО = new String("Пентограмма");
   private static final String ЩжВ = new String("Призраки");
   private static final String ЩжЬ = new String("Ромбики");
   private static final String ЩжУ = new String("Скан");
   private static final String Щжб = new String("Клинки");
   private static final String ЩжС = new String("Треугольник");
   private static final String Щжд = new String("Количество клинков");
   private static final float ЩжИ = 10.0F;
   private static final float Щж9 = 3.0F;
   private static final float Щжк = 16.0F;
   private static final String Щж3 = new String("Размер клинков");
   private static final float Щж衣 = 0.8F;
   private static final float ЩжХ = 0.35F;
   private static final float Щж1 = 1.5F;
   private static final float Щжн = 0.05F;
   private static final String Щж_ = new String("Клинки сквозь стены");
   private static final String Щж0 = new String("Тип");
   private static final String Щжу = new String("Тип 1");
   private static final String ЩжI = new String("Тип 2");
   private static final String Щжы = new String("Тип 3");
   private static final String Щжш = new String("Тип 4");
   private static final String Щжц = new String("Тип 5");
   private static final String ЩщЕ = new String("Тип 6");
   private static final String ЩщЗ = new String("Тип 7");
   private static final String ЩщН = new String("Тип 8");
   private static final String ЩщЩ = new String("Тип 9");
   private static final String Щща = new String("Красный при ударе");
   private static final String Щщс = new String("Сквозь стены");
   private static final String Щщх = new String("Размер частиц желе");
   private static final float Щщ必 = 0.2F;
   private static final float ЩщП = 0.08F;
   private static final float Щщф = 0.45F;
   private static final float Щщл = 0.01F;
   private static final String ЩщД = new String("Слои желе");
   private static final float ЩщШ = 14.0F;
   private static final float ЩщР = 6.0F;
   private static final float Щщз = 22.0F;
   private static final String Щщр = new String("Скорость кольца");
   private static final float ЩщГ = 1.2F;
   private static final float Щщт = 0.1F;
   private static final float ЩщА = 5.0F;
   private static final float Щщг = 0.1F;
   private static final String ЩщЖ = new String("Кол-во душ");
   private static final float ЩщЭ = 3.0F;
   private static final float ЩщЙ = 4.0F;
   private static final String ЩщФ = new String("Просвечивать кристаллы");
   private static final String ЩщЮ = new String("Просвечивать");
   private static final String Щщъ = new String("Освещение");
   private static final String ЩщЛ = new String("Свечение");
   private static final String ЩщO = new String("Просвечивать");
   private static final String ЩщТ = new String("Искажение");
   private static final String ЩщЧ = new String("Сила искажения");
   private static final float Щщв = 12.0F;
   private static final float Щщж = 3.0F;
   private static final float Щщщ = 30.0F;
   private static final String Щщ7 = new String("Авто цвет под тему");
   private static final String Щщl = new String("Цвет отображения");
   private static final int Щщо = -65400;
   private static final String ЩщЪ = new String("Цвет градиента кристаллов");
   private static final int Щщй = -11486721;
   private static final String ЩщЯ = new String("Fov");
   private static final String ЩщЦ = new String("Полная");
   private static final String Щщ4 = new String("Незаметная");
   private static final String Щщя = new String("Fov");
   private static final String Щщ5 = new String("Плавная");
   private static final String Щщэ = new String("Фантайм");
   private static final String Щщ2 = new String("Снапы");
   private static final String Щщ6 = new String("Только криты");
   private static final String Щщ8 = new String("ML");
   private static final String Щщю = new String("Отжимать щит");
   private static final String Щщм = new String("Не бить когда ешь");
   private static final String Щщь = new String("Проверка на наводку");
   private static final String Щщи = new String("Не бить через стены");
   private static final String Щще = new String("Только с пробелом");
   private static final String ЩщМ = new String("Только криты");
   private static final String Щщч = new String("Не бить когда ешь");
   private static final String Щщп = new String("Синхронизация с тпс");
   private static final String ЩщЫ = new String("Бить после перегона");
   private static final float Щщ诶 = 999.0F;
   private static final String ЩщБ = new String("Перегон");
   private static final String Щщ西 = new String("Игроки");
   private static final String ЩщК = new String("Голые");
   private static final String Щщ弟 = new String("Друзья");
   private static final String ЩщО = new String("Мобы");
   private static final String Щщб = new String("Fov");
   private static final float ЩщС = 255.0F;
   private static final float Щщд = 100.0F;
   private static final float ЩщИ = 1.5F;
   private static final int Щщ9 = 16777215;
   private static final String Щщк = new String("Клинки");
   private static final String Щщ3 = new String("Ромбики");
   private static final String Щщ衣 = new String("Кольцо");
   private static final String ЩщХ = new String("Тип 2");
   private static final String Щщ1 = new String("Призраки");
   private static final String Щщн = new String("Тип 2");
   private static final String Щщ_ = new String("Тип 3");
   private static final String Щщ0 = new String("Тип 4");
   private static final String Щщу = new String("Тип 5");
   private static final String ЩщI = new String("Тип 9");
   private static final String Щщы = new String("Кольцо");
   private static final String Щщш = new String("Тип 3");
   private static final String Щщц = new String("Скан");
   private static final String Щ7Е = new String("Клинки");
   private static final String Щ7З = new String("Призраки");
   private static final String Щ7Н = new String("Тип 2");
   private static final String Щ7Щ = new String("Тип 4");
   private static final String Щ7а = new String("Тип 5");
   private static final String Щ7с = new String("Тип 9");
   private static final String Щ7х = new String("Кольцо");
   private static final String Щ7必 = new String("Тип 3");
   private static final String Щ7П = new String("Скан");
   private static final String Щ7ф = new String("Клинки");
   private static final String Щ7л = new String("Призраки");
   private static final String Щ7Д = new String("Тип 2");
   private static final String Щ7Ш = new String("Тип 4");
   private static final String Щ7Р = new String("Тип 5");
   private static final String Щ7з = new String("Тип 9");
   private static final String Щ7р = new String("Призраки");
   private static final String Щ7Г = new String("Тип 2");
   private static final String Щ7т = new String("Тип 4");
   private static final String Щ7А = new String("Тип 5");
   private static final String Щ7г = new String("Тип 9");
   private static final String Щ7Ж = new String("Призраки");
   private static final String Щ7Э = new String("Тип 2");
   private static final String Щ7Й = new String("Призраки");
   private static final String Щ7Ф = new String("Кристалики");
   private static final String Щ7Ю = new String("Молнии");
   private static final String Щ7ъ = new String("Скан");
   private static final String Щ7Л = new String("Клинки");
   private static final String Щ7O = new String("Молнии");
   private static final String Щ7Т = new String("Кристалики");
   private static final String Щ7Ч = new String("Призраки");
   private static final String Щ7в = new String("Тип 6");
   private static final String Щ7ж = new String("Кольцо");
   private static final String Щ7щ = new String("Тип 3");
   private static final String Щ77 = new String("Кольцо");
   private static final String Щ7l = new String("Тип 3");
   private static final String Щ7о = new String("Кольцо");
   private static final String Щ7Ъ = new String("Тип 3");
   private static final String Щ7й = new String("Кольцо");
   private static final String Щ7Я = new String("Тип 3");
   private static final String Щ7Ц = new String("Кольцо");
   private static final String Щ74 = new String("Квадрат");
   private static final String Щ7я = new String("Призраки");
   private static final String Щ75 = new String("Кристалики");
   private static final String Щ7э = new String("Молнии");
   private static final String Щ72 = new String("Призраки");
   private static final String Щ76 = new String("Призраки");
   private static final String Щ78 = new String("Призраки");
   private static final String Щ7ю = new String("Призраки");
   private static final String Щ7м = new String("Призраки");
   private static final String Щ7ь = new String("Призраки");
   private static final String Щ7и = new String("Кристалики");
   private static final String Щ7е = new String("Кольцо");
   private static final String Щ7М = new String("Призраки");
   private static final String Щ7ч = new String("Кристалики");
   private static final String Щ7п = new String("Молнии");
   private static final String Щ7Ы = new String("Кольцо");
   private static final String Щ7诶 = new String("Квадрат");
   private static final String Щ7Б = new String("Призраки");
   private static final String Щ7西 = new String("Кристалики");
   private static final String Щ7К = new String("Молнии");
   private static final String Щ7弟 = new String("Кольцо");
   private static final String Щ7О = new String("Квадрат");
   private static final String Щ7В = new String("Призраки");
   private static final String Щ7Ь = new String("Кристалики");
   private static final String Щ7У = new String("Молнии");
   private static final String Щ7б = new String("Клинки");
   private static final String Щ7С = new String("Клинки");
   private static final String Щ7д = new String("Клинки");
   private static final String Щ7И = new String("Только криты");
   private static final String Щ79 = new String("Снапы");
   private static final String Щ7к = new String("Fov");
   private static final String Щ73 = new String("Fov");
   private static final String Щ7衣 = new String("Fov");

   public EntityTargetQuery.TargetFilter method_444__cCSVaCuFLEOR5i6a_BRFmICxeoy9fc07f_w5l10u() {
      return this.field_417__cCSVaCuFLEOR5i6a_BRFmICxeoy9fc07f_w5l10u;
   }

   private void аи() {
      this.ьП();
      this.Ч = EntityTargetQuery.method_33(this.Ч, this.field_417__cCSVaCuFLEOR5i6a_BRFmICxeoy9fc07f_w5l10u);
      DimasikClient.getInstance().getManagers().getModules().getRedBallExploit().г(this.Ч);
   }

   /**
    * Selection predicate shared by acquisition, target locking and the final pre-hit check.
    * The Aura "Профиль целей" is applied first so every other rule (FOV, sort, distance) only
    * ever sees entities the profile allows; the profile replaces the old "Таргеты" switches.
    */
   private boolean method_38(LivingEntity var1) {
      if (MC.player == null || !this.auraTargets.allows(MC.player, var1)) {
         return false;
      }
      if (!this.modeSetting.is(ЩщЯ)) {
         return true;
      } else {
         Vector2f var2 = ScreenProjection.projectToScreen(var1.getBoundingBox().getCenter());
         return var2 == null
            ? false
            : ScreenRadiusMath.contains((double)var2.x, (double)var2.y, MC.getWindow().getScreenWidth(), MC.getWindow().getScreenHeight(), (double)this.ль());
      }
   }

   public LivingEntity method_420__LivingEntity_2zo57r() {
      return this.Ч;
   }

   private void ае() {
      if (this.modeSetting.is(Щщя)) {
         if (this.rotationStrategy != null) {
            this.rotationStrategy.setTargetPosition((Vec3)null);
            RotationStrategyRegistry var2 = DimasikClient.getInstance().getManagers().getRotationStrategies();
            if (var2.getSelectedStrategy() == this.rotationStrategy) {
               var2.setSelectedStrategy(null);
            }

            DimasikClient.getInstance().getServices().getSelectedRotationService().releaseStrategy(this.rotationStrategy);
         }

         this.rotationStrategy = null;
         this.АЧ = 0;
      } else {
         ElytraTargetModule var1 = DimasikClient.getInstance().getManagers().getModules().getElytraTarget();
         if (var1.тУ()) {
            this.rotationStrategy = DimasikClient.getInstance().getManagers().getRotationStrategies().getSmoothStrategy();
         } else if (this.modeSetting.is(Щщ5)) {
            this.rotationStrategy = DimasikClient.getInstance().getManagers().getRotationStrategies().getSmoothStrategy();
         } else if (this.modeSetting.is(Щщэ)) {
            this.rotationStrategy = DimasikClient.getInstance().getManagers().getRotationStrategies().method_41c__oefEc8dl7feww1dn_ab5w6l();
         } else if (this.modeSetting.is(Щщ2)) {
            this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5.а(false);
            this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5.Ж(false);
            this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5
               .Л(
                  this.optionsSetting.isSelected(Щщ6)
                     && !DimasikClient.getInstance().getManagers().getModules().getAirStuck().I0()
                     && (MC.player == null || !MC.player.getMainHandItem().is(Items.MACE))
               );
            if (this.Ч != null && AttackReadiness.т(this.Ч, this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5)) {
               this.АЧ = this.snapTicksSetting.getValue().intValue();
            }

            if (this.АЧ > 0) {
               this.rotationStrategy = DimasikClient.getInstance().getManagers().getRotationStrategies().getSmoothStrategy();
               this.АЧ--;
            } else {
               this.rotationStrategy = null;
            }
         } else if (this.modeSetting.is(SKYCORE_HVH_MODE)) {
            // sk 26.2 Aura rotation mode: the only rotation left in sk (see AuraHvHRotationStrategy).
            this.rotationStrategy = this.auraHvHRotationStrategy;
         } else if (this.modeSetting.is(Щщ8)) {
            this.rotationStrategy = this.modelRotationStrategy;
         }
      }
   }

   public void р(ClientWorldTickEvent var1) {
      this.auraTick++;
      if (this.disableOnDeathSetting.getValue() && MC.player != null && !MC.player.isAlive()) {
         // sk 26.2: "Disable on death" (default true) turns the module off in updateBeforePhysics.
         this.disable();
         return;
      }

      this.аи();
      this.ае();
      this.а9();
      if (!DimasikClient.getInstance().getManagers().getModules().getCriticals().method_39_423()) {
         this.аЩ();
      }
   }

   private void аЪ() {
      ModuleRegistry var1 = DimasikClient.getInstance().getManagers().getModules();
      ElytraTargetModule var2 = var1.getElytraTarget();
      this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5.а(this.optionsSetting.isSelected(Щщь));
      this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5.Ж(this.optionsSetting.isSelected(Щщи));
      this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5.э(this.distanceSetting.getValue());
      this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5.method_34(this.optionsSetting.isSelected(Щще));
      this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5.Л(this.optionsSetting.isSelected(ЩщМ));
      this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5.э(this.optionsSetting.isSelected(Щщч));
      this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5.Ю(this.optionsSetting.isSelected(Щщп));
      this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5.ж(true);
      this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5.method_30(true);
      if (var2.method_416__boolean(this.Ч)) {
         if (var2.getOptionsSetting().isSelected(ЩщЫ)) {
            this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5.э(999.0F);
         }

         this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5.ж(var2.Х(this.Ч));
         if (var2.getOptionsSetting().isSelected(ЩщБ)) {
            this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5.а(false);
            this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5.Ж(false);
         }
      }

      if (var1.getAirStuck().I0()) {
         this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5.э(var1.getAirStuck().getDistanceSetting().getValue());
         this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5.Л(false);
      }
   }

   public AttackReadiness.Settings method_444__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5() {
      return this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5;
   }

   public void П西(WorldRenderEvent var1) {
      TargetBladeRenderer.ч(this.bladeCountSetting.getValue().intValue(), this.bladeSizeSetting.getValue(), this.bladesThroughWallsSetting.getValue());
      TargetHighlightRenderer.в(this.distortionSetting.getValue(), this.distortionStrengthSetting.getValue());
      TargetHighlightRenderer.в(this.glowSetting.getValue(), this.ЩЪ.getValue());
      TargetHighlightRenderer.в(this.throughWallsSetting.getValue(), this.jellyParticleSizeSetting.getValue(), this.jellyLayersSetting.getValue().intValue());
      TargetHighlightRenderer.в(
         this.ringSpeedSetting.getValue(),
         this.typeSetting.getSelectedOption().getName(),
         this.soulCountSetting.getValue().intValue(),
         this.redOnHitSetting.getValue(),
         this.typeSetting.getSelectedOption().getName(),
         this.typeSetting.getSelectedOption().getName(),
         this.crystalsSeeThroughSetting.getValue(),
         this.typeSetting.getSelectedOption().getName(),
         this.Щ7.getValue(),
         this.lightingSetting.getValue(),
         this.typeSetting.getSelectedOption().getName()
      );
      int var2 = this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.displayColorSetting.getValue();
      int var3 = this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN_TWO) : this.crystalGradientColorSetting.getValue();
      TargetHighlightRenderer.в(var1, this.Ч, this.targetDisplaySetting.getSelectedOption().getName(), var2, var3);
   }

   public void Пе(boolean var1) {
      this.лЯ = var1;
      if (var1) {
         RotationStrategyRegistry var2 = DimasikClient.getInstance().getManagers().getRotationStrategies();
         if (var2.getSelectedStrategy() == this.rotationStrategy) {
            var2.setSelectedStrategy(null);
         }

         DimasikClient.getInstance().getServices().getSelectedRotationService().releaseStrategy(this.rotationStrategy);
      }
   }

   public void б(PlayerTickEvent.Post var1) {
      if (DimasikClient.getInstance().getManagers().getModules().getCriticals().method_39_423()) {
         this.аЩ();
      }
   }

   public AttackAuraModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.modeSetting = new ModeSetting(
         Щжф, new SettingOption(Щжл), new SettingOption(ЩжД), new SettingOption(ЩжШ), new SettingOption(ЩжР), new SettingOption(Щжз), new SettingOption(SKYCORE_HVH_MODE)
      );
      this.distanceSetting = new SliderSetting(Щжр, 3.0F, 1.0F, 5.0F).withStep(0.1F);
      this.fovSetting = new SliderSetting(Щжг, 90.0F, 1.0F, 180.0F).withStep(1.0F).visibleWhen(() -> this.modeSetting.is(Щ7衣));
      this.fovCircleColorSetting = new ColorSetting(ЩжЙ, false, -1).visibleWhen(() -> this.modeSetting.is(Щ73));
      this.fovCircleOpacitySetting = new SliderSetting(ЩжФ, 70.0F, 0.0F, 100.0F).withStep(1.0F).visibleWhen(() -> this.modeSetting.is(Щ7к));
      this.attackDistanceSetting = new SliderSetting(ЩжЛ, 1.5F, 0.0F, 5.0F).withStep(0.1F);
      this.snapTicksSetting = new SliderSetting(Щжв, 1.0F, 1.0F, 20.0F).withStep(1.0F).visibleWhen(() -> this.modeSetting.is(Щ79));
      this.optionsSetting = new MultiToggleSetting(
         Щжщ,
         new SettingOption(Щж7, true),
         new SettingOption(Щжl, false).visibleWhen(this::ыь),
         new SettingOption(Щжо, true),
         new SettingOption(ЩжЪ, true),
         new SettingOption(Щжй, true),
         new SettingOption(ЩжЯ, true),
         new SettingOption(ЩжЦ, true)
      );
      this.ЕО = new ModeSetting(Щж4, new SettingOption(Щжя), new SettingOption(Щж5), new SettingOption(Щжэ));
      // Order matters: DISTANCE is first so the default ("Дистанция") is the mode that actually
      // fights back - the old list defaulted to "Здоровье" while the field defaulted to HEALTH,
      // so the UI showed one option and the field carried another.
      this.sortModeSetting = new ModeSetting(
         Щж2, new SettingOption(Щж6), new SettingOption(Щж8), new SettingOption(Щжю), new SettingOption(SKYCORE_ALL_SORT)
      );
      this.clientRotationSetting = new BooleanSetting(Щжч, false).visibleWhen(() -> FabricLoader.getInstance().isDevelopmentEnvironment());
      this.targetDisplaySetting = new ModeSetting(
         Щжп,
         new SettingOption(ЩжЫ),
         new SettingOption(Щж诶),
         new SettingOption(ЩжБ),
         new SettingOption(Щж西),
         new SettingOption(ЩжК),
         new SettingOption(Щж弟),
         new SettingOption(ЩжО),
         new SettingOption(ЩжВ),
         new SettingOption(ЩжЬ),
         new SettingOption(ЩжУ),
         new SettingOption(Щжб),
         new SettingOption(ЩжС)
      );
      this.bladeCountSetting = new SliderSetting(Щжд, 10.0F, 3.0F, 16.0F).withStep(1.0F).visibleWhen(() -> this.targetDisplaySetting.is(Щ7д));
      this.bladeSizeSetting = new SliderSetting(Щж3, 0.8F, 0.35F, 1.5F).withStep(0.05F).visibleWhen(() -> this.targetDisplaySetting.is(Щ7С));
      this.bladesThroughWallsSetting = new BooleanSetting(Щж_, false).visibleWhen(() -> this.targetDisplaySetting.is(Щ7б));
      this.typeSetting = new ModeSetting(
            Щж0,
            new SettingOption(Щжу)
               .visibleWhen(
                  () -> this.targetDisplaySetting.is(Щ7弟)
                        || this.targetDisplaySetting.is(Щ7О)
                        || this.targetDisplaySetting.is(Щ7В)
                        || this.targetDisplaySetting.is(Щ7Ь)
                        || this.targetDisplaySetting.is(Щ7У)
               ),
            new SettingOption(ЩжI)
               .visibleWhen(
                  () -> this.targetDisplaySetting.is(Щ7Ы)
                        || this.targetDisplaySetting.is(Щ7诶)
                        || this.targetDisplaySetting.is(Щ7Б)
                        || this.targetDisplaySetting.is(Щ7西)
                        || this.targetDisplaySetting.is(Щ7К)
               ),
            new SettingOption(Щжы)
               .visibleWhen(
                  () -> this.targetDisplaySetting.is(Щ7е)
                        || this.targetDisplaySetting.is(Щ7М)
                        || this.targetDisplaySetting.is(Щ7ч)
                        || this.targetDisplaySetting.is(Щ7п)
               ),
            new SettingOption(Щжш).visibleWhen(() -> this.targetDisplaySetting.is(Щ7ь) || this.targetDisplaySetting.is(Щ7и)),
            new SettingOption(Щжц).visibleWhen(() -> this.targetDisplaySetting.is(Щ7м)),
            new SettingOption(ЩщЕ).visibleWhen(() -> this.targetDisplaySetting.is(Щ7ю)),
            new SettingOption(ЩщЗ).visibleWhen(() -> this.targetDisplaySetting.is(Щ78)),
            new SettingOption(ЩщН).visibleWhen(() -> this.targetDisplaySetting.is(Щ76)),
            new SettingOption(ЩщЩ).visibleWhen(() -> this.targetDisplaySetting.is(Щ72))
         )
         .visibleWhen(
            () -> this.targetDisplaySetting.is(Щ7Ц)
                  || this.targetDisplaySetting.is(Щ74)
                  || this.targetDisplaySetting.is(Щ7я)
                  || this.targetDisplaySetting.is(Щ75)
                  || this.targetDisplaySetting.is(Щ7э)
         );
      this.redOnHitSetting = new BooleanSetting(Щща, true);
      this.throughWallsSetting = new BooleanSetting(Щщс, true).visibleWhen(() -> this.targetDisplaySetting.is(Щ7й) && this.typeSetting.is(Щ7Я));
      this.jellyParticleSizeSetting = new SliderSetting(Щщх, 0.2F, 0.08F, 0.45F)
         .withStep(0.01F)
         .visibleWhen(() -> this.targetDisplaySetting.is(Щ7о) && this.typeSetting.is(Щ7Ъ));
      this.jellyLayersSetting = new SliderSetting(ЩщД, 14.0F, 6.0F, 22.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.targetDisplaySetting.is(Щ77) && this.typeSetting.is(Щ7l));
      this.ringSpeedSetting = new SliderSetting(Щщр, 1.2F, 0.1F, 5.0F)
         .withStep(0.1F)
         .visibleWhen(() -> this.targetDisplaySetting.is(Щ7ж) && !this.typeSetting.is(Щ7щ));
      this.soulCountSetting = new SliderSetting(ЩщЖ, 3.0F, 2.0F, 4.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.targetDisplaySetting.is(Щ7Ч) && this.typeSetting.is(Щ7в));
      this.crystalsSeeThroughSetting = new BooleanSetting(ЩщФ, true).visibleWhen(() -> this.targetDisplaySetting.is(Щ7Т));
      this.Щ7 = new BooleanSetting(ЩщЮ, false).visibleWhen(() -> this.targetDisplaySetting.is(Щ7O));
      this.lightingSetting = new BooleanSetting(Щщъ, true)
         .visibleWhen(
            () -> this.targetDisplaySetting.is(Щ7Й)
                  || this.targetDisplaySetting.is(Щ7Ф)
                  || this.targetDisplaySetting.is(Щ7Ю)
                  || this.targetDisplaySetting.is(Щ7ъ)
                  || this.targetDisplaySetting.is(Щ7Л)
         );
      this.glowSetting = new BooleanSetting(ЩщЛ, false).visibleWhen(() -> this.targetDisplaySetting.is(Щ7Ж) && this.typeSetting.is(Щ7Э));
      this.ЩЪ = new BooleanSetting(ЩщO, true)
         .visibleWhen(
            () -> this.targetDisplaySetting.is(Щ7р)
                  && (this.typeSetting.is(Щ7Г) || this.typeSetting.is(Щ7т) || this.typeSetting.is(Щ7А) || this.typeSetting.is(Щ7г))
         );
      this.distortionSetting = new BooleanSetting(ЩщТ, true)
         .visibleWhen(
            () -> (!this.targetDisplaySetting.is(Щ7х) || !this.typeSetting.is(Щ7必))
                  && !this.targetDisplaySetting.is(Щ7П)
                  && !this.targetDisplaySetting.is(Щ7ф)
                  && (
                     !this.targetDisplaySetting.is(Щ7л)
                        || !this.typeSetting.is(Щ7Д) && !this.typeSetting.is(Щ7Ш) && !this.typeSetting.is(Щ7Р) && !this.typeSetting.is(Щ7з)
                  )
         );
      this.distortionStrengthSetting = new SliderSetting(ЩщЧ, 12.0F, 3.0F, 30.0F)
         .withStep(1.0F)
         .visibleWhen(
            () -> (!this.targetDisplaySetting.is(Щщы) || !this.typeSetting.is(Щщш))
                  && !this.targetDisplaySetting.is(Щщц)
                  && !this.targetDisplaySetting.is(Щ7Е)
                  && (
                     !this.targetDisplaySetting.is(Щ7З)
                        || !this.typeSetting.is(Щ7Н) && !this.typeSetting.is(Щ7Щ) && !this.typeSetting.is(Щ7а) && !this.typeSetting.is(Щ7с)
                  )
                  && this.distortionSetting.getValue()
         );
      this.useThemeColorSetting = new BooleanSetting(Щщ7, true);
      this.displayColorSetting = new ColorSetting(Щщl, false, -65400).visibleWhen(() -> !this.useThemeColorSetting.getValue());
      this.crystalGradientColorSetting = new ColorSetting(ЩщЪ, false, -11486721)
         .visibleWhen(
            () -> !this.useThemeColorSetting.getValue()
                  && (
                     this.targetDisplaySetting.is(Щщк)
                        || this.targetDisplaySetting.is(Щщ3)
                        || this.targetDisplaySetting.is(Щщ衣) && this.typeSetting.is(ЩщХ)
                        || this.targetDisplaySetting.is(Щщ1)
                           && (
                              this.typeSetting.is(Щщн)
                                 || this.typeSetting.is(Щщ_)
                                 || this.typeSetting.is(Щщ0)
                                 || this.typeSetting.is(Щщу)
                                 || this.typeSetting.is(ЩщI)
                           )
                  )
         );
      this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5 = new AttackReadiness.Settings();
      this.field_417__cCSVaCuFLEOR5i6a_BRFmICxeoy9fc07f_w5l10u = new EntityTargetQuery.TargetFilter();
      this.Ч = null;
      this.rotationStrategy = null;
      this.modelRotationStrategy = new ModelRotationStrategy(null, this::method_420__LivingEntity_2zo57r);
      this.auraHvHRotationStrategy = new AuraHvHRotationStrategy(null, this::method_420__LivingEntity_2zo57r);
      this.breakShieldSetting = new BooleanSetting("Ломать щит", true);
      this.disableOnDeathSetting = new BooleanSetting("Отключать при смерти", true);
      this.canCrit = true;
      this.АЧ = 0;
      this.worldRenderEventListener = this::П西;
      this.postListener = this::б;
      this.clientWorldTickEventListener = this::р;
      this.movementInputEventListener = this::弟;
      this.hudRenderEventListener = var1 -> {
         if (this.modeSetting.is(Щщб) && MC.player != null && !MC.gui.hud.isHidden()) {
            float var2 = this.ль();
            if (var2 > 0.0F) {
               int var3 = Math.round(255.0F * (1.0F - this.fovCircleOpacitySetting.getValue() / 100.0F));
               GuiRenderContext.drawOutline(
                  (float)MC.getWindow().getScreenWidth() / 2.0F - var2,
                  (float)MC.getWindow().getScreenHeight() / 2.0F - var2,
                  var2 * 2.0F,
                  var2 * 2.0F,
                  1.5F,
                  var2,
                  this.fovCircleColorSetting.getValue() & 16777215 | var3 << 24
               );
            }
         }
      };
      // The 1.8 burst group and "Режим кликов" only exist while the 1.8 mode is selected; the
      // jitter sliders additionally hide under Normal Click, which is static by definition.
      this.burst.attacksPerTick.visibleWhen(this::usesBurstClicks);
      this.burst.antiKick.visibleWhen(this::usesBurstClicks);
      this.burst.antiKickDelay.visibleWhen(() -> this.usesBurstClicks() && this.burst.antiKick.getValue());
      this.humanClicks.mode.visibleWhen(this::usesBurstClicks);
      this.humanClicks.variance.visibleWhen(() -> this.usesBurstClicks() && !this.humanClicks.isNormal());
      this.humanClicks.doubleClickChance.visibleWhen(() -> this.usesBurstClicks() && !this.humanClicks.isNormal());
      this.humanClicks.pauseChance.visibleWhen(() -> this.usesBurstClicks() && !this.humanClicks.isNormal());
      this.humanClicks.drift.visibleWhen(() -> this.usesBurstClicks() && !this.humanClicks.isNormal());
      this.addSettings(new Setting[]{this.fovSetting, this.fovCircleColorSetting, this.fovCircleOpacitySetting});
      this.addSettings(
         new Setting[]{
            this.modeSetting,
            this.distanceSetting,
            this.attackDistanceSetting,
            this.optionsSetting,
            this.ЕО,
            this.sortModeSetting,
            this.auraTargets.profile,
            this.auraTargets.bedWars,
            this.auraTargets.standard,
            this.breakShieldSetting,
            this.disableOnDeathSetting,
            this.auraSprint.mode,
            this.clicks.mode,
            this.burst.attacksPerTick,
            this.burst.antiKick,
            this.burst.antiKickDelay,
            this.humanClicks.mode,
            this.humanClicks.variance,
            this.humanClicks.doubleClickChance,
            this.humanClicks.pauseChance,
            this.humanClicks.drift,
            this.clientRotationSetting,
            this.targetDisplaySetting,
            this.typeSetting,
            this.bladeCountSetting,
            this.bladeSizeSetting,
            this.bladesThroughWallsSetting,
            this.redOnHitSetting,
            this.throughWallsSetting,
            this.jellyParticleSizeSetting,
            this.jellyLayersSetting,
            this.ringSpeedSetting,
            this.soulCountSetting,
            this.crystalsSeeThroughSetting,
            this.Щ7,
            this.lightingSetting,
            this.glowSetting,
            this.ЩЪ,
            this.distortionSetting,
            this.distortionStrengthSetting,
            this.useThemeColorSetting,
            this.displayColorSetting,
            this.crystalGradientColorSetting
         }
      );
   }

   private void а9() {
      if (!this.лЯ) {
         if (this.Ч != null) {
            if (this.rotationStrategy != null) {
               ElytraTargetModule var1 = DimasikClient.getInstance().getManagers().getModules().getElytraTarget();
               boolean var2 = false;
               if (var1.method_416__boolean(this.Ч)) {
                  Vec3 var3 = var1.Ь(this.Ч);
                  if (var3 != null) {
                     this.rotationStrategy.setTargetPosition(var3.add(0.0, (double)(this.Ч.getBbHeight() / 2.0F), 0.0));
                     var2 = true;
                  }
               }

               if (!var2) {
                  this.rotationStrategy
                     .setTargetPosition(
                        this.rotationStrategy instanceof NeuroRotationStrategy
                           ? this.Ч.getBoundingBox().getCenter()
                           : this.Ч.getInterpolation().position().add(0.0, (double)(this.Ч.getBbHeight() / 2.0F), 0.0)
                     );
               }

               this.rotationStrategy.setCameraUnlocked(this.clientRotationSetting.getValue() && FabricLoader.getInstance().isDevelopmentEnvironment());
            }

            DimasikClient.getInstance().getManagers().getRotationStrategies().setSelectedStrategy(this.rotationStrategy);
         } else {
            if (this.rotationStrategy != null) {
               this.rotationStrategy.setTargetPosition((Vec3)null);
            }

            DimasikClient.getInstance().getManagers().getRotationStrategies().setSelectedStrategy(null);
         }
      }
   }

   public void 弟(MovementInputEvent var1) {
      if (!this.лЯ) {
         if (this.ЕО.is(ЩщЦ) && this.Ч != null) {
            Vec3 var2 = MC.player.getEyePosition();
            Vec3 var3 = this.Ч.position().add(0.0, (double)(this.Ч.getBbHeight() / 2.0F), 0.0);
            Vec3 var4 = var3.subtract(var2).normalize();
            float var5 = (float)Math.toDegrees(Math.atan2(-var4.x, var4.z));
            FlightMovementHelper.method_37(var1, var5);
         } else if (this.ЕО.is(Щщ4)) {
            FlightMovementHelper.Н(var1, DimasikClient.getInstance().getServices().getSelectedRotationService().getCameraRotation().x);
         }
      }
   }

   private float ль() {
      Matrix4f var1 = ScreenProjection.getProjectionMatrixCopy();
      return var1 == null
         ? 0.0F
         : ScreenRadiusMath.projectRadius(MC.getWindow().getScreenWidth(), MC.getWindow().getScreenHeight(), var1.m11(), this.fovSetting.getValue());
   }

   public boolean 诶и() {
      return this.лЦ;
   }

   @Override
   public void onEnable() {
      // sk 26.2 onEnable: lastAttackTime = 0, canCrit = true (burst/jitter/anti-aim resets are
      // excluded together with those options).
      this.lastAttackTime = 0L;
      this.canCrit = true;
   }

   @Override
   public void onDisable() {
      if (this.rotationStrategy != null) {
         this.rotationStrategy.setTargetPosition((Vec3)null);
      }

      this.Ч = null;
      this.rotationStrategy = null;
      this.лЯ = false;
      this.лЦ = false;
      this.burst.reset();
      this.humanClicks.reset();
      this.modelRotationStrategy.onDeactivate();
      DimasikClient.getInstance().getManagers().getRotationStrategies().setSelectedStrategy(null);
   }

   private void ьП() {
      this.field_417__cCSVaCuFLEOR5i6a_BRFmICxeoy9fc07f_w5l10u.Р(this::method_38);
      ElytraTargetModule var1 = DimasikClient.getInstance().getManagers().getModules().getElytraTarget();
      this.field_417__cCSVaCuFLEOR5i6a_BRFmICxeoy9fc07f_w5l10u.衣(this.distanceSetting.getValue() + this.attackDistanceSetting.getValue());
      // The setting's own option names are the source of truth here. The old code compared against
      // ЩщВ/ЩщЬ/ЩщУ ("Здоровье"/"Броня"/"Дистанция", used by "Тип сортировки" upstream) while the
      // options added to this setting are Щж6/Щж8/Щжю, so no branch ever matched, the filter kept its
      // field default and every sort mode behaved identically. Mapping through the option constants
      // of this very setting keeps the two lists from drifting apart again.
      if (this.sortModeSetting.is(Щж8)) {
         this.field_417__cCSVaCuFLEOR5i6a_BRFmICxeoy9fc07f_w5l10u.Р(EntityTargetQuery.SortMode.HEALTH);
      } else if (this.sortModeSetting.is(Щжю)) {
         this.field_417__cCSVaCuFLEOR5i6a_BRFmICxeoy9fc07f_w5l10u.Р(EntityTargetQuery.SortMode.ARMOR);
      } else if (this.sortModeSetting.is(SKYCORE_ALL_SORT)) {
         this.field_417__cCSVaCuFLEOR5i6a_BRFmICxeoy9fc07f_w5l10u.Р(EntityTargetQuery.SortMode.ALL);
      } else {
         // "Дистанция" and any unknown option: order by distance, which is what a killaura user
         // expects when the setting is simply left alone.
         this.field_417__cCSVaCuFLEOR5i6a_BRFmICxeoy9fc07f_w5l10u.Р(EntityTargetQuery.SortMode.DISTANCE);
      }

      if (var1.т8()) {
         this.field_417__cCSVaCuFLEOR5i6a_BRFmICxeoy9fc07f_w5l10u.衣(var1.getDistanceSetting().getValue() + var1.getAttackDistanceSetting().getValue());
      }
   }

   private void аЩ() {
      this.лЦ = false;
      if (this.Ч != null && MC.player != null && MC.level != null && this.method_38(this.Ч)) {
         this.аЪ();
         this.refreshCanCrit();
         if (this.optionsSetting.isSelected(Щщю)
            && MC.player.getOffhandItem().getItem() == Items.SHIELD
            && MC.player.getUsedItemHand() == InteractionHand.OFF_HAND) {
            this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5.э(false);
            if (AttackReadiness.т(
               LivingEntitySnapshot.method_426__gj3bpRtHCNGJ1zmJ_wHzDkMSbXVGlwDVr_zg3q5m(MC.player, 1),
               LivingEntitySnapshot.method_426__gj3bpRtHCNGJ1zmJ_wHzDkMSbXVGlwDVr_zg3q5m(this.Ч, 1),
               this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5
            )) {
               MC.options.keyUse.setDown(false);
            }

            this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5.э(this.optionsSetting.isSelected(Щщм));
         }

         // glear AttackReadiness stays the raycast/through-walls gate (kept per task); the sk
         // canAttack() cadence + crit gates are ANDed on top. canAttack() runs first on purpose:
         // AttackReadiness.т() resets its internal 10-tick timer on success, and that reset must
         // only happen when the sk gates also pass (i.e. an attack is really going to happen).
         // In the 1.8 burst mode the burst clock owns the cadence instead, so the gate is the
         // burstReady variant (same Settings, no cooldown/crit/timer); "Режим кликов" then
         // humanizes burst size and interval, with CPS still sourced from "Атак за тик".
         boolean burstMode = this.usesBurstClicks();
         this.лЦ = this.canAttack()
            && (burstMode
               ? AttackReadiness.burstReady(this.Ч, this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5)
               : AttackReadiness.т(this.Ч, this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5));
         // An axe swap per swing makes no sense inside a burst, so shield breaking stays
         // single-hit only (sk 26.2 keeps the same rule).
         if (this.лЦ && !burstMode && this.breakShieldSetting.getValue() && ShieldBreakActions.tryBreakShield(this.Ч)) {
            this.lastAttackTime = System.currentTimeMillis();
            this.nextAttackTick = this.auraTick + 1;
         } else if (this.лЦ) {
            int baseDelayTicks = burstMode ? this.burst.baseDelayTicks() : 0;
            int swings = burstMode ? this.humanClicks.nextBurstSize(this.burst.attacks(), baseDelayTicks) : 1;
            if (swings <= 0) {
               // Human pause from "Режим кликов" (or a budget below one click): no swing this
               // burst, but the burst clock still records, so a pause costs exactly one interval
               // and the owed clicks are repaid by the following bursts. lastAttackTime is
               // refreshed as well: the pause is still an attack attempt as far as the 1.12
               // cooldown bookkeeping is concerned, and a stale timestamp would otherwise make a
               // mode switch right after a pause fire instantly with a fully charged cooldown.
               this.lastAttackTime = System.currentTimeMillis();
               this.burst.recordBurst(this.auraTick, this.humanClicks.nextDelayTicks(baseDelayTicks));
               this.лЦ = false;
            } else {
               for (int i = 0; i < swings; i++) {
                  // sk 26.2: sprint reset immediately before every swing.
                  this.auraSprint.beforeAttack(MC.player);
                  MC.gameMode.attack(MC.player, this.Ч);
                  MC.player.swing(InteractionHand.MAIN_HAND);
                  this.attackCounter++;
               }
               TargetBladeRenderer.н(this.Ч);
               if (this.rotationStrategy != null) {
                  this.rotationStrategy.onAttack();
               }

               MC.options.keyUse.setDown(GLFW.glfwGetMouseButton(MC.getWindow().handle(), MC.options.keyUse.key.getValue()) == 1);
               this.lastAttackTime = System.currentTimeMillis();
               if (burstMode) {
                  // The burst clock, not nextAttackTick (that one only gates the elytra branch of
                  // canAttack, which the burst branch returns before), owns the 1.8 cadence.
                  this.burst.recordBurst(this.auraTick, this.humanClicks.nextDelayTicks(baseDelayTicks));
               } else {
                  this.nextAttackTick = this.auraTick + 1;
               }
            }
         }

         this.field_417__Hxn794s6kJ2wRi7L_eSgog4rFcsyiY90c_uff2j5.method_30(false);
      }
   }

   // --- Everything below in this block is ported from sk 26.2 AttackAuraModule (same Minecraft
   // 26.2 / Java 25, so the vanilla calls are unchanged). The camera jitter hook and the AntiAim
   // render-state hook stay excluded per task; sk's ray-trace/through-walls check is replaced by
   // the existing glear AttackReadiness gate (the burstReady variant in the 1.8 mode).

   /** sk name: true while the 1.8 burst click mode ("Режим атак" = 1.8) is selected. */
   public boolean usesBurstClicks() {
      return this.clicks.usesBurst();
   }

   /** sk name for the existing glear target getter {@link #method_420__LivingEntity_2zo57r()}. */
   public LivingEntity currentTarget() {
      return this.isEnabled() && this.Ч != null ? this.Ч : null;
   }

   public boolean canPlayerCritical() {
      LocalPlayer player = MC.player;
      if (player == null) {
         return false;
      }

      if (!player.hasEffect(MobEffects.LEVITATION)) {
         if (!player.hasEffect(MobEffects.BLINDNESS)) {
            if (!player.isInWater()) {
               if (!player.isEyeInFluid(FluidTags.WATER) && !player.isEyeInFluid(FluidTags.LAVA) && !player.getAbilities().flying) {
                  if (!player.isFallFlying() && !player.onClimbable()) {
                     if (!player.isPassenger() && !player.onGround() && player.getDeltaMovement().y < 0.0 && player.fallDistance > 0.0) {
                        return true;
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   public boolean isValidAttackCondition() {
      LocalPlayer player = MC.player;
      if (player == null) {
         return false;
      }

      if (!player.hasEffect(MobEffects.LEVITATION)) {
         if (!player.hasEffect(MobEffects.BLINDNESS) && !player.isInWater()) {
            if (!player.isEyeInFluid(FluidTags.WATER)) {
               if (!player.isEyeInFluid(FluidTags.LAVA)) {
                  if (!player.getInBlockState().is(Blocks.COBWEB) && !player.getAbilities().flying && !player.isFallFlying()) {
                     if (!player.onClimbable() && !player.isPassenger()) {
                        return true;
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   public float getAICooldown() {
      LocalPlayer player = MC.player;
      if (player == null) {
         return 0.93F;
      } else {
         ItemStack mainHandItem = player.getMainHandItem();
         if (!mainHandItem.isEmpty() && mainHandItem.getItem() != Items.AIR) {
            return !mainHandItem.is(ItemTags.AXES) && !mainHandItem.is(Items.WOODEN_SHOVEL) ? 0.93F : 0.95F;
         } else {
            return 0.9F;
         }
      }
   }

   public long millisSinceAttack() {
      return System.currentTimeMillis() - this.lastAttackTime;
   }

   /**
    * sk attackDistance(): ElytraTarget range while gliding, AirStuck distance while frozen,
    * otherwise the module attack range. In glear the same values are written into
    * AttackReadiness.Settings by {@code аЪ()}; this accessor mirrors sk for parity.
    */
   public double attackDistance() {
      LocalPlayer player = MC.player;
      if (player != null && player.isFallFlying()) {
         ElytraTargetModule elytraTarget = DimasikClient.getInstance().getManagers().getModules().getElytraTarget();
         if (elytraTarget != null && elytraTarget.isEnabled()) {
            return elytraTarget.getAttackDistanceSetting().getValue();
         }
      }

      if (DimasikClient.getInstance().getManagers().getModules().getAirStuck().I0()) {
         return DimasikClient.getInstance().getManagers().getModules().getAirStuck().getDistanceSetting().getValue();
      }

      return this.distanceSetting.getValue();
   }

   private void refreshCanCrit() {
      if (this.Ч == null) {
         this.canCrit = false;
      } else if (DimasikClient.getInstance().getManagers().getModules().getAirStuck().I0()) {
         // sk: AirStuckModule.INSTANCE.isFrozen(). glear AirStuck has no public frozen flag;
         // I0() (enabled && extra-distance) is the signal аЪ() already uses for AirStuck.
         this.canCrit = true;
      } else {
         if (MC.player.fallDistance > 0.1F) {
            InputPredictor inputPredictor = InputPredictor.simulateLocalPlayer(1);
            if (inputPredictor.onGround()) {
               this.canCrit = false;
               return;
            }
         }

         this.canCrit = true;
      }
   }

   private boolean allowsAuraCritical() {
      CriticalsModule criticals = DimasikClient.getInstance().getManagers().getModules().getCriticals();
      LocalPlayer player = MC.player;
      if (criticals == null || !criticals.isEnabled() || player == null || player.isInWater() || player.isInLava() || player.isFallFlying()) {
         return false;
      } else if (criticals.method_39_423()) {
         // glear slow-falling mode, same predicate sk uses via usesSlowFallingMode().
         return !player.onGround() && player.fallDistance >= 0.001F;
      } else {
         // sk also required its Criticals "В паутине" toggle here; that setting is private in
         // glear CriticalsModule without a getter, so the in-web signal AttackReadiness uses
         // (WebSlowdownState) stands in for it.
         return ((WebSlowdownState) player).dimas$isInWeb();
      }
   }

   private boolean isManualBlockPlacement() {
      LocalPlayer player = MC.player;
      if (player == null || MC.gui.screen() != null || MC.options == null) {
         return false;
      }
      if (!MC.options.keyUse.isDown()) {
         return false;
      }
      if (player.isFallFlying()) {
         return false;
      }
      if (!(player.getMainHandItem().getItem() instanceof BlockItem)) {
         return false;
      }
      if (MC.hitResult != null) {
         return MC.hitResult.getType() == HitResult.Type.BLOCK;
      }

      return false;
   }

   /**
    * sk canAttack(). In the 1.8 mode the retained burst clock replaces cooldown and crit
    * gating entirely (one burst per tick, Anti-kick spacing in {@link AuraBurst}); range,
    * aim raycast and the glear through-walls bypass are enforced by the AttackReadiness
    * gate that calls this. In the 1.12 mode what remains from sk is the 473 ms +
    * item-cooldown cadence and the crit logic (Only crits / Smart crits = glear
    * "Только с пробелом" / canPlayerCritical / predicted canCrit / packet Criticals),
    * plus the manual-block-placement and elytra next-tick gates. The sk projectile
    * branch does not apply: glear targets are always LivingEntity.
    */
   private boolean canAttack() {
      LocalPlayer player = MC.player;
      if (player == null || this.Ч == null) {
         return false;
      }
      if (this.isManualBlockPlacement()) {
         return false;
      }
      if (this.usesBurstClicks()) {
         // sk 1.8: one burst per game tick at most, Anti-kick spacing measured in ticks.
         return this.burst.ready(this.auraTick) && !MC.isPaused();
      }

      ElytraTargetModule elytraTarget = DimasikClient.getInstance().getManagers().getModules().getElytraTarget();
      if (elytraTarget != null && elytraTarget.isEnabled() && player.isFallFlying()) {
         // sk gates this branch on the attack charge as well: "getAttackStrengthScale(1.5F) > 0.92F".
         // Without it the elytra branch ignored the cooldown completely and fired on a vanilla tick
         // interval, i.e. on a barely charged swing - the "0.5 hp hit" symptom. The charge is read
         // with a plain 1.5F partial tick, so it means the same thing as the sk check.
         return this.auraTick >= this.nextAttackTick && player.getAttackStrengthScale(1.5F) > 0.92F;
      }

      float partialTick = this.optionsSetting.isSelected(SKYCORE_TPS_SYNC) ? 1.0F : 1.5F;
      if (this.millisSinceAttack() < ATTACK_DELAY_MS || player.getAttackStrengthScale(partialTick) <= this.getAICooldown()) {
         return false;
      }
      if (CriticalHelper.isJumpBlockedByCeiling()) {
         return true;
      } else if (DimasikClient.getInstance().getManagers().getModules().getAirStuck().I0()) {
         return true;
      } else if (!this.optionsSetting.isSelected(SKYCORE_ONLY_CRITS)) {
         return true;
      } else if (!this.isValidAttackCondition()) {
         return true;
      } else {
         boolean smartGround = this.optionsSetting.isSelected(SKYCORE_ONLY_WITH_SPACE)
            && !MC.options.keyJump.isDown() && player.onGround();
         if (smartGround) {
            return true;
         }
         CriticalsModule criticals = DimasikClient.getInstance().getManagers().getModules().getCriticals();
         boolean packetCriticals = criticals != null && criticals.isEnabled();
         return packetCriticals
            ? this.canPlayerCritical() || this.allowsAuraCritical()
            : this.canPlayerCritical() && this.canCrit;
      }
   }

   private boolean ыь() {
      return this.optionsSetting.isSelected(Щ7И);
   }
}
