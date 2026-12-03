package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.lwjgl.glfw.GLFW;

public final class CosmeticsPanel {
   private static final float хия = 10.0F;
   private static boolean previewAlphaPending;
   private static final int РХ = 4;
   private static final float Рх = 0.0F;
   private static final float Р必 = 0.0F;
   private static final float РП = 0.0F;
   private static final float Рф = 0.0F;
   private static final float Рл = 0.0F;
   private static final float РД = 0.0F;
   private static final float РШ = 0.0F;
   private static final float РР = 0.0F;
   private static final float Рз = 0.0F;
   private static final float Рр = 0.0F;
   private static final float РГ = 0.0F;
   private int backgroundColor;
   private int cellBackgroundColor;
   private int outlineColor;
   private int accentColor;
   private int textColor;
   private int secondaryTextColor;
   private int shadowColor;
   private int dividerColor;
   private int selectedColor;
   private int activeStateColor;
   private int inactiveStateColor;
   private int categoryTextColor;
   private int inactiveCategoryTextColor;
   private int scrollbarColor;
   private static final String лЮ = null;
   private static final String лъ = null;
   private static final String лЛ = null;
   private final ModuleLayoutContext context;
   private final WingPreviewBatch wingPreviews = new WingPreviewBatch();
   private final HatPreviewBatch modelPreviews = new HatPreviewBatch();
   private final BackpackPreviewBatch backpackPreviews = new BackpackPreviewBatch();
   private final Map<WingVariant, TimedAnimation> wingAnimations = new EnumMap<>(WingVariant.class);
   private final Map<MaskVariant, TimedAnimation> maskAnimations = new EnumMap<>(MaskVariant.class);
   private final Map<String, TimedAnimation> hatAnimations = new HashMap<>();
   private final Map<WeaponModelVariant, TimedAnimation> swordAnimations = new EnumMap<>(WeaponModelVariant.class);
   private final Map<WeaponModelVariant, TimedAnimation> maceAnimations = new EnumMap<>(WeaponModelVariant.class);
   private final Map<BackpackVariant, TimedAnimation> backpackAnimations = new EnumMap<>(BackpackVariant.class);
   private final Map<String, TimedAnimation> catalogAnimations = new HashMap<>();
   private final Map<CosmeticsPanel.Tab, TimedAnimation> tabAnimations = new EnumMap<>(CosmeticsPanel.Tab.class);
   private final Map<CosmeticsPanel.Tab, TimedAnimation> enabledAnimations = new EnumMap<>(CosmeticsPanel.Tab.class);
   private final Map<CosmeticsPanel.Tab, TimedAnimation> enabledHoverAnimations = new EnumMap<>(CosmeticsPanel.Tab.class);
   private final Map<CosmeticsPanel.WeaponTab, TimedAnimation> weaponTabAnimations = new EnumMap<>(CosmeticsPanel.WeaponTab.class);
   private final Map<CosmeticsPanel.WeaponTab, TimedAnimation> weaponTabHoverAnimations = new EnumMap<>(CosmeticsPanel.WeaponTab.class);
   private final Map<CosmeticsPanel.BodyPartTab, TimedAnimation> bodyPartTabAnimations = new EnumMap<>(CosmeticsPanel.BodyPartTab.class);
   private final Map<CosmeticsPanel.BodyPartTab, TimedAnimation> bodyPartTabHoverAnimations = new EnumMap<>(CosmeticsPanel.BodyPartTab.class);
   private final TimedAnimation selfVisibilityAnimation = new TimedAnimation(1.0F, 10.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation secondaryVisibilityAnimation = new TimedAnimation(1.0F, 10.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation othersVisibilityAnimation = new TimedAnimation(1.0F, 10.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation appearAnimation = new TimedAnimation(0.0F, 8.0F, DoubleEasings.CUBIC_OUT);
   private float mouseX;
   private float mouseY;
   private float previewYaw;
   private float lastDragMouseX;
   private boolean draggingPreview;
   private long lastRotationTime;
   private final Map<TimedAnimation, TimedAnimation> checkboxHoverAnimations = new IdentityHashMap<>();
   private final Map<String, TimedAnimation> cellAnimations = new HashMap<>();
   private long lastRenderTime;
   private float entranceOffset;
   private CosmeticsPanel.Tab selectedTab = CosmeticsPanel.Tab.WINGS;
   private CosmeticsPanel.WeaponTab selectedWeaponTab = CosmeticsPanel.WeaponTab.SWORDS;
   private CosmeticsPanel.BodyPartTab selectedBodyPartTab = CosmeticsPanel.BodyPartTab.EARS;
   private String query = "";
   private boolean searchFocused;
   private boolean capturingInspectKey;
   private boolean searchSelectedAll;
   private boolean filterDirty = true;
   private boolean filterEnglish;
   private int[] filteredIndices = new int[0];
   private int visibleCount;
   private List<HatDefinition> cachedHats = List.of();
   private List<CosmeticDefinition> cachedCatalogItems = List.of();
   private static final float хи5 = 10.0F;
   private static final float хиэ = 10.0F;
   private static final float хи2 = 8.0F;
   private static final float хи6 = 96.0F;
   private static final float хи8 = 174.0F;
   private static final float хию = 10.0F;
   private static final float хим = 10.0F;
   private static final float хиь = 16.0F;
   private static final float хии = 16.0F;
   private static final float хие = 88.0F;
   private static final float хиМ = 26.0F;
   private static final float хич = 10.0F;
   private static final float хип = 16.0F;
   private static final float хиЫ = 32.0F;
   private static final float хи诶 = 0.5F;
   private static final float хиБ = 16.0F;
   private static final float хи西 = 14.0F;
   private static final float хиК = 24.0F;
   private static final float хи弟 = 32.0F;
   private static final float хиО = 5.0F;
   private static final float хиВ = 220.0F;
   private static final float хиЬ = 140.0F;
   private static final float хиУ = 580.0F;
   private static final float хиб = 16.0F;
   private static final float хиС = 64.0F;
   private static final float хид = 18.0F;
   private static final float хиИ = -1.0F;
   private static final long хи9 = 150L;
   private static final float хик = 16.0F;
   private static final float хи3 = 18.0F;
   private static final String хи衣 = new String("Ничего не найдено");
   private static final String хиХ = new String("No cosmetics found");
   private static final float хи1 = 0.5F;
   private static final float хин = 124.0F;
   private static final String хи_ = new String("Попробуйте другое название");
   private static final String хи0 = new String("Try a different name");
   private static final float хиу = 0.5F;
   private static final float хиI = 147.0F;
   private static final double хиы = 5.1;
   private static final double хиш = 15.3;
   private static final double хиц = 10.2;
   private static final float хеЕ = 0.16F;
   private static final double хеЗ = 20.4;
   private static final float хеН = 0.7F;
   private static final float хеЩ = 0.2F;
   private static final float хеа = 16.0F;
   private static final float хес = 62.0F;
   private static final float хех = 16.0F;
   private static final float хе必 = 24.0F;
   private static final float хеП = 30.0F;
   private static final float хеф = 12.0F;
   private static final float хел = 12.0F;
   private static final float хеД = 24.0F;
   private static final float хеШ = 22.0F;
   private static final float хеР = 16.0F;
   private static final float хез = 16.0F;
   private static final float хер = 16.0F;
   private static final float хеГ = 26.0F;
   private static final float хет = 0.3F;
   private static final float хеА = 26.0F;
   private static final float хег = 7.0F;
   private static final float хеЖ = 12.0F;
   private static final float хеЭ = 17.0F;
   private static final float хеЙ = 0.5F;
   private static final float хеФ = 7.0F;
   private static final float хеЮ = 11.0F;
   private static final float хеъ = 17.0F;
   private static final float хеЛ = 7.0F;
   private static final float хеO = 14.0F;
   private static final float хеТ = 16.0F;
   private static final float хеЧ = 4.0F;
   private static final float хев = 132.0F;
   private static final float хеж = 72.0F;
   private static final String хещ = new String("КОСМЕТИКА");
   private static final String хе7 = new String("COSMETICS");
   private static final float хеl = 3.0F;
   private static final String хео = new String("Коллекция");
   private static final String хеЪ = new String("Collection");
   private static final float хей = 14.0F;
   private static final float хеЯ = 190.0F;
   private static final float хеЦ = 18.0F;
   private static final float хе4 = 286.0F;
   private static final float хея = 18.0F;
   private static final float хе5 = 72.0F;
   private static final String хеэ = new String("Себя");
   private static final String хе2 = new String("Self");
   private static final float хе6 = 18.0F;
   private static final float хе8 = 72.0F;
   private static final float хею = 28.0F;
   private static final float хем = 78.0F;
   private static final float хеь = 18.0F;
   private static final float хеи = 80.0F;
   private static final String хее = new String("Друзья");
   private static final String хеМ = new String("Friends");
   private static final float хеч = 78.0F;
   private static final float хеп = 18.0F;
   private static final float хеЫ = 80.0F;
   private static final float хе诶 = 28.0F;
   private static final float хеБ = 164.0F;
   private static final float хе西 = 18.0F;
   private static final float хеК = 82.0F;
   private static final String хе弟 = new String("Другие");
   private static final String хеО = new String("Others");
   private static final float хеВ = 164.0F;
   private static final float хеЬ = 18.0F;
   private static final float хеУ = 82.0F;
   private static final float хеб = 28.0F;
   private static final float хеС = 1.0E9F;
   private static final float хед = 0.05F;
   private static final float хеИ = 0.8F;
   private static final float хе9 = 180.0F;
   private static final float хек = 360.0F;
   private static final float хе3 = 360.0F;
   private static final float хе衣 = 360.0F;
   private static final float хеХ = 180.0F;
   private static final float хе1 = -10.0F;
   private static final float хен = 0.01F;
   private static final float хе_ = 20.0F;
   private static final float хе0 = 12.0F;
   private static final float хеу = 230.0F;
   private static final float хеI = 54.0F;
   private static final String хеы = new String("P");
   private static final float хеш = 16.0F;
   private static final float хец = 18.0F;
   private static final float хМЕ = 16.0F;
   private static final float хМЗ = 18.0F;
   private static final String хМН = new String("Предпросмотр");
   private static final String хМЩ = new String("Preview");
   private static final float хМа = 42.0F;
   private static final float хМс = 20.0F;
   private static final float хМх = 72.0F;
   private static final float хМ必 = 255.0F;
   private static final int хМП = 15728880;
   private static final float хМф = 180.0F;
   private static final float хМл = 166.0F;
   private static final float хМД = 0.38F;
   private static final float хМШ = 0.65F;
   private static final float хМР = 0.8F;
   private static final float хМз = (float) Math.PI;
   private static final float хМр = 0.05F;
   private static final float хМГ = 166.0F;
   private static final float хМт = 0.38F;
   private static final float хМА = 0.65F;
   private static final float хМг = 0.8F;
   private static final float хМЖ = 78.0F;
   private static final float хМЭ = 504.0F;
   private static final float хМЙ = 0.12F;
   private static final float хМФ = 0.5F;
   private static final float хМЮ = 0.62F;
   private static final String хМъ = new String("Участники парти");
   private static final String хМЛ = new String("Party members");
   private static final float хМO = 4.0F;
   private static final float хМТ = 4.0F;
   private static final String хМЧ = new String("Только я");
   private static final String хМв = new String("Only me");
   private static final float хМж = 0.5F;
   private static final float хМщ = 48.0F;
   private static final float хМ7 = 10.0F;
   private static final float хМl = 20.0F;
   private static final float хМо = 112.0F;
   private static final float хМЪ = 12.0F;
   private static final float хМй = 32.0F;
   private static final float хМЯ = 24.0F;
   private static final String хМЦ = new String("Показывать косметику");
   private static final String хМ4 = new String("Show cosmetics on");
   private static final float хМя = 14.0F;
   private static final float хМ5 = 22.0F;
   private static final String хМэ = new String("Себя");
   private static final String хМ2 = new String("Self");
   private static final float хМ6 = 28.0F;
   private static final float хМ8 = 36.0F;
   private static final String хМю = new String("Друзья");
   private static final String хМм = new String("Friends");
   private static final float хМь = 36.0F;
   private static final float хМи = 28.0F;
   private static final float хМе = 72.0F;
   private static final String хММ = new String("На остальных");
   private static final float хМч = 72.0F;
   private static final float хМп = 28.0F;
   private static final String хМЫ = new String("Снять");
   private static final String хМ诶 = new String("Unequip");
   private static final String хМБ = new String("Надеть");
   private static final String хМ西 = new String("Equip");
   private static final float хМК = 28.0F;
   private static final float хМ弟 = 28.0F;
   private static final float хМО = 6.0F;
   private static final float хМВ = 28.0F;
   private static final float хМЬ = 8.0F;
   private static final float хМУ = 0.5F;
   private static final float хМб = 7.0F;
   private static final float хМС = 0.45F;
   private static final float хМд = 54.0F;
   private static final float хМИ = 280.0F;
   private static final float хМ9 = 12.0F;
   private static final float хМк = 28.0F;
   private static final float хМ3 = 28.0F;
   private static final float хМ衣 = 6.0F;
   private static final float хМХ = 0.5F;
   private static final float хМ1 = 8.0F;
   private static final float хМн = 28.0F;
   private static final float хМ_ = 7.0F;
   private static final float хМ0 = 9.0F;
   private static final float хМу = 8.0F;
   private static final float хМI = 31.0F;
   private static final float хМы = 7.0F;
   private static final float хМш = 0.45F;
   private static final float хМц = 0.4F;
   private static final float хчЕ = 28.0F;
   private static final float хчЗ = 16.0F;
   private static final float хчН = 8.0F;
   private static final float хчЩ = 3.0F;
   private static final float хча = 12.0F;
   private static final float хчс = 3.0F;
   private static final float хчх = 10.0F;
   private static final float хч必 = 10.0F;
   private static final float хчП = 5.0F;
   private static final float хчф = 13.0F;
   private static final float хчл = 13.0F;
   private static final float хчД = 3.0F;
   private static final float хчШ = 13.0F;
   private static final float хчР = 13.0F;
   private static final float хчз = 3.0F;
   private static final float хчр = 0.01F;
   private static final String хчГ = new String("8");
   private static final float хчт = 0.5F;
   private static final float хчА = 11.0F;
   private static final float хчг = 11.0F;
   private static final String хчЖ = new String("\ue160");
   private static final String хчЭ = new String("\ue151");
   private static final String хчЙ = new String("\ue152");
   private static final String хчФ = new String("\ue153");
   private static final String хчЮ = new String("\ue154");
   private static final String хчъ = new String("\ue156");
   private static final String хчЛ = new String("\ue157");
   private static final String хчO = new String("\ue158");
   private static final float хчТ = 12.0F;
   private static final float хчЧ = 10.0F;
   private static final float хчв = 0.76F;
   private static final float хчж = 0.24F;
   private static final float хчщ = 12.0F;
   private static final float хч7 = 10.0F;
   private static final float хчl = 0.76F;
   private static final float хчо = 0.24F;
   private static final float хчЪ = 15.0F;
   private static final float хчй = 205.0F;
   private static final float хчЯ = 0.76F;
   private static final float хчЦ = 0.24F;
   private static final float хч4 = 12.0F;
   private static final float хчя = 10.0F;
   private static final float хч5 = 12.0F;
   private static final float хчэ = 10.0F;
   private static final float хч2 = 0.76F;
   private static final float хч6 = 0.24F;
   private static final float хч8 = 16.0F;
   private static final float хчю = 104.0F;
   private static final float хчм = 8.0F;
   private static final float хчь = 28.0F;
   private static final float хчи = 28.0F;
   private static final float хче = 10.0F;
   private static final String хчМ = new String("Мечи");
   private static final String хчч = new String("Swords");
   private static final String хчп = new String("Ножи");
   private static final String хчЫ = new String("Knives");
   private static final String хч诶 = new String("Булава");
   private static final String хчБ = new String("Mace");
   private static final float хч西 = 92.0F;
   private static final float хчК = 148.0F;
   private static final float хч弟 = 28.0F;
   private static final float хчО = 8.0F;
   private static final float хчВ = 28.0F;
   private static final String хчЬ = new String("Осмотр предмета");
   private static final String хчУ = new String("Inspect item");
   private static final float хчб = 10.0F;
   private static final float хчС = 9.0F;
   private static final String хчд = new String("Нажмите клавишу · Esc — отмена · Del — убрать");
   private static final String хчИ = new String("Press a key · Esc cancels · Del clears");
   private static final float хч9 = 10.0F;
   private static final float хчк = 9.0F;
   private static final String хч3 = new String("Не назначено");
   private static final String хч衣 = new String("Unbound");
   private static final String хчХ = new String("Left Ctrl");
   private static final String хч1 = new String("Right Ctrl");
   private static final String хчн = new String("Left Shift");
   private static final String хч_ = new String("Right Shift");
   private static final String хч0 = new String("Left Alt");
   private static final String хчу = new String("Right Alt");
   private static final String хчI = new String("Space");
   private static final float хчы = 0.5F;
   private static final float хчш = 0.5F;
   private static final float хчц = 0.76F;
   private static final float хпЕ = 0.24F;
   private static final float хпЗ = 12.0F;
   private static final float хпН = 10.0F;
   private static final float хпЩ = 8.0F;
   private static final float хпа = 28.0F;
   private static final float хпс = 28.0F;
   private static final float хпх = 10.0F;
   private static final float хп必 = 0.35F;
   private static final float хпП = 0.76F;
   private static final float хпф = 0.24F;
   private static final float хпл = 12.0F;
   private static final float хпД = 10.0F;
   private static final String хпШ = new String("idle");
   private static final long хпР = 120000000000L;
   private static final float хпз = 1.0E9F;
   private static final float хпр = 15.0F;
   private static final float хпГ = 205.0F;
   private static final float хпт = 32.0F;
   private static final float хпА = 0.14F;
   private static final float хпг = 11.0F;
   private static final float хпЖ = 0.45F;
   private static final float хпЭ = 11.0F;
   private static final float хпЙ = 6.0F;
   private static final float хпФ = 6.0F;
   private static final float хпЮ = 12.0F;
   private static final float хпъ = 55.0F;
   private static final float хпЛ = 8.0F;
   private static final float хпO = 0.4F;
   private static final float хпТ = 25.0F;
   private static final float хпЧ = 23.0F;
   private static final float хпв = 12.0F;
   private static final float хпж = 22.0F;
   private static final float хпщ = 0.001F;
   private static final float хп7 = 86.0F;
   private static final float хпl = 12.0F;
   private static final float хпо = 150.0F;
   private static final float хпЪ = 12.0F;
   private static final float хпй = 0.5F;
   private static final float хпЯ = 206.0F;
   private static final float хпЦ = 30.0F;
   private static final float хп4 = 26.0F;
   private static final float хпя = 26.0F;
   private static final float хп5 = 30.0F;
   private static final float хпэ = 28.0F;
   private static final float хп2 = 0.5F;
   private static final float хп6 = 0.62F;
   private static final float хп8 = 28.0F;
   private static final float хпю = 4.0F;
   private static final float хпм = 4.0F;
   private static final float хпь = 28.0F;
   private static final float хпи = 48.0F;
   private static final float хпе = 18.0F;
   private static final float хпМ = 28.0F;
   private static final float хпч = 10.0F;
   private static final float хпп = 302.0F;
   private static final float хпЫ = 112.0F;
   private static final float хп诶 = 18.0F;
   private static final float хпБ = 22.0F;
   private static final float хп西 = 72.0F;
   private static final float хпК = 28.0F;
   private static final float хп弟 = 78.0F;
   private static final float хпО = 36.0F;
   private static final float хпВ = 22.0F;
   private static final float хпЬ = 80.0F;
   private static final float хпУ = 28.0F;
   private static final float хпб = 164.0F;
   private static final float хпС = 72.0F;
   private static final float хпд = 22.0F;
   private static final float хпИ = 82.0F;
   private static final float хп9 = 28.0F;
   private static final float хпк = 92.0F;
   private static final float хп3 = 148.0F;
   private static final float хп衣 = 28.0F;
   private static final float хпХ = 16.0F;
   private static final float хп1 = 104.0F;
   private static final float хпн = 8.0F;
   private static final float хп_ = 28.0F;
   private static final float хп0 = 8.0F;
   private static final float хпу = 28.0F;
   private static final float хпI = 106.0F;
   private static final float хпы = 4.0F;
   private static final float хпш = 106.0F;
   private static final float хпц = 16.0F;
   private static final float хЫЕ = 30.0F;
   private static final float хЫЗ = 8.0F;
   private static final float хЫН = 0.55F;
   private static final float хЫЩ = 30.0F;
   private static final String хЫа = new String("t");
   private static final float хЫс = 10.0F;
   private static final float хЫх = 9.0F;
   private static final float хЫ必 = 12.0F;
   private static final float хЫП = 12.0F;
   private static final float хЫф = 30.0F;
   private static final float хЫл = 62.0F;
   private static final float хЫД = 4.0F;
   private static final float хЫШ = 22.0F;
   private static final float хЫР = 6.0F;
   private static final float хЫз = 18.0F;
   private static final float хЫр = 0.25F;
   private static final String хЫГ = new String("Поиск в категории…");
   private static final String хЫт = new String("Search category…");
   private static final float хЫА = 8.0F;
   private static final long хЫг = 1000L;
   private static final long хЫЖ = 500L;
   private static final float хЫЭ = 8.0F;
   private static final float хЫЙ = 13.0F;
   private static final String хЫФ = new String("9");
   private static final float хЫЮ = 23.0F;
   private static final float хЫъ = 9.0F;
   private static final float хЫЛ = 12.0F;
   private static final float хЫO = 12.0F;
   private static final float хЫТ = 106.0F;
   private static final float хЫЧ = 26.0F;
   private static final float хЫв = 6.0F;
   private static final float хЫж = 6.0F;
   private static final float хЫщ = 130.0F;
   private static final float хЫ7 = 92.0F;
   private static final float хЫl = 54.0F;
   private static final float хЫо = 186.0F;
   private static final float хЫЪ = 148.0F;
   private static final float хЫй = 110.0F;
   private static final float хЫЯ = 106.0F;
   private static final float хЫЦ = 110.0F;
   private static final float хЫ4 = 106.0F;
   private static final float хЫя = 14.0F;
   private static final float хЫ5 = 106.0F;
   private static final float хЫэ = 7.0F;
   private static final float хЫ2 = 0.5F;
   private static final float хЫ6 = 12.0F;
   private static final float хЫ8 = 43.0F;
   private static final float хЫю = 10.0F;
   private static final float хЫм = 12.0F;
   private static final float хЫь = 12.0F;
   private static final float хЫи = 10.0F;
   private static final float хЫе = 12.0F;
   private static final float хЫМ = 10.0F;
   private static final float хЫч = 12.0F;
   private static final float хЫп = 12.0F;
   private static final float хЫЫ = 10.0F;
   private static final float хЫ诶 = 10.0F;
   private static final float хЫБ = 12.0F;
   private static float previewAlpha = 1.0F;

   private void renderBackpacks(GuiGraphicsExtractor graphics, float gridX, float scroll) {
      this.backpackPreviews.clear();
      this.modelPreviews.clear();
      BackpackVariant[] var4 = BackpackVariant.values();

      for (int sx = 0; sx < var4.length; sx++) {
         BackpackVariant sxx = var4[sx];
         float sxxx = this.getCellX(gridX, sx);
         float sxxxx = this.getCellY(sx, scroll);
         if (this.isRowVisible(sxxxx)) {
            boolean sxxxxx = CosmeticSettings.areBackpacksEnabled()
               && !CosmeticSettings.isCatalogSelection(CosmeticCategory.BACKPACKS)
               && CosmeticSettings.getSelectedBackpackVariant() == sxx;
            float sxxxxxx = this.selectionProgress(this.backpackAnimations, sxx, sxxxxx);
            this.drawCellBackground(sxxx, sxxxx, sxxxxx);
            float sxxxxxxx = (0.76F + sxxxxxx * 0.24F) * this.context.getGuiAlpha() * this.appearAnimation.getValue() * this.context.getLayoutContentAlpha(0);
            this.backpackPreviews.enqueue(sxx, sxxx + 12.0F, sxxxx + 10.0F, this.getPreviewWidth(), this.getPreviewHeight(), sxxxxxxx);
            this.drawCellLabel(sxx.getDisplayName(), sxxx, sxxxx, sxxxxx);
         }
      }

      this.renderCatalogItems(gridX, scroll, CosmeticCategory.BACKPACKS, var4.length);
      this.backpackPreviews.extract(graphics, gridX, this.context.getGuiY() + this.getClipOffsetY(), this.getGridWidth(), this.getClipHeight());
      this.modelPreviews.extract(graphics, gridX, this.context.getGuiY() + this.getClipOffsetY(), this.getGridWidth(), this.getClipHeight());
   }

   private <T> float selectionProgress(Map<T, TimedAnimation> animations, T key, boolean selected) {
      TimedAnimation animation = animations.computeIfAbsent(key, var1x -> new TimedAnimation(selected ? 1.0F : 0.0F, 10.0F, DoubleEasings.CUBIC_OUT));
      animation.update(selected ? 1.0F : 0.0F);
      return animation.getValue();
   }

   private void disableScissor(GuiGraphicsExtractor graphics) {
      graphics.disableScissor();
      GuiRenderContext.disableScissor();
   }

   private float getGridWidth() {
      return this.isDocked() ? (this.context.getGuiWidth() - this.getGridInset() - 32.0F) * 0.5F : this.context.getGuiWidth() - this.getGridInset() - 16.0F;
   }

   public CosmeticsPanel(ModuleLayoutContext context) {
      this.context = context;
   }

   private void renderStandaloneHeader(float x, float y) {
      GuiRenderContext.drawText(SdfFonts.medium(), Localization.choose(хещ, хе7), x, y - 3.0F, 10, this.accentColor);
      GuiRenderContext.drawText(SdfFonts.medium(), Localization.choose(хео, хеЪ) + " · " + this.visibleCount, x, y + 14.0F, 15, this.textColor);
      this.drawEnabledButton(x + 190.0F, this.context.getGuiY() + 18.0F, this.mouseX, this.mouseY);
      float var3 = x + 286.0F;
      this.drawCheckboxRow(
         var3,
         this.context.getGuiY() + 18.0F,
         72.0F,
         Localization.choose(хеэ, хе2),
         CosmeticSettings.isShownOnSelf(),
         this.selfVisibilityAnimation,
         this.contains(this.mouseX, this.mouseY, var3, this.context.getGuiY() + 18.0F, 72.0F, 28.0F) ? 1.0F : 0.0F
      );
      this.drawCheckboxRow(
         var3 + 78.0F,
         this.context.getGuiY() + 18.0F,
         80.0F,
         Localization.choose(хее, хеМ),
         CosmeticSettings.isShownOnFriends(),
         this.secondaryVisibilityAnimation,
         this.contains(this.mouseX, this.mouseY, var3 + 78.0F, this.context.getGuiY() + 18.0F, 80.0F, 28.0F) ? 1.0F : 0.0F
      );
      this.drawCheckboxRow(
         var3 + 164.0F,
         this.context.getGuiY() + 18.0F,
         82.0F,
         Localization.choose(хе弟, хеО),
         CosmeticSettings.isShownOnOthers(),
         this.othersVisibilityAnimation,
         this.contains(this.mouseX, this.mouseY, var3 + 164.0F, this.context.getGuiY() + 18.0F, 82.0F, 28.0F) ? 1.0F : 0.0F
      );
   }

   private void refreshColors() {
      if (this.context.method_41a__boolean()) {
         this.backgroundColor = ThemeEditor.Я(ThemeColorRole.WINDOW_BACKGROUND);
         this.cellBackgroundColor = ThemeAlphaColors.outline(5.1);
         this.outlineColor = ThemeAlphaColors.outline(15.3);
         this.accentColor = ThemeEditor.Я(ThemeColorRole.MAIN);
         this.textColor = ThemeEditor.Я(ThemeColorRole.TEXT);
         this.secondaryTextColor = ThemeEditor.Я(ThemeColorRole.SUR_TEXT);
         this.shadowColor = ThemeEditor.Я(ThemeColorRole.WINDOW_SHADOW);
         this.dividerColor = ThemeAlphaColors.outline(10.2);
         this.selectedColor = ColorUtils.withOpacity(this.accentColor, 0.16F);
         this.activeStateColor = this.accentColor;
         this.inactiveStateColor = ThemeAlphaColors.outline(20.4);
         this.categoryTextColor = this.textColor;
         this.inactiveCategoryTextColor = this.secondaryTextColor;
         this.scrollbarColor = ColorUtils.withOpacity(this.accentColor, 0.7F);
      } else {
         this.backgroundColor = ThemeEditor.Я(ThemeColorRole.BACKGROUND);
         this.cellBackgroundColor = ColorUtils.withOpacity(this.backgroundColor, 0.2F);
         this.outlineColor = ThemeEditor.Я(ThemeColorRole.OUTLINE);
         this.accentColor = ThemeEditor.Я(ThemeColorRole.MAIN);
         this.textColor = ThemeEditor.Я(ThemeColorRole.ACTIVE_TEXT);
         this.secondaryTextColor = ThemeEditor.Я(ThemeColorRole.DEACTIVE_TEXT);
         this.shadowColor = ThemeEditor.Я(ThemeColorRole.SHADOW);
         this.dividerColor = ThemeEditor.Я(ThemeColorRole.LINE);
         this.selectedColor = ThemeEditor.Я(ThemeColorRole.SELECTED);
         this.activeStateColor = ThemeEditor.Я(ThemeColorRole.ACTIVE_STATE);
         this.inactiveStateColor = ThemeEditor.Я(ThemeColorRole.DEACTIVE_STATE);
         this.categoryTextColor = ThemeEditor.Я(ThemeColorRole.CATEGORY_TEXT);
         this.inactiveCategoryTextColor = ThemeEditor.Я(ThemeColorRole.DESELECT_CATEGORY_TEXT);
         this.scrollbarColor = ThemeEditor.Я(ThemeColorRole.SCROLL);
      }
   }

   private boolean isRowVisible(float y) {
      return y + this.getCellHeight() >= this.context.getGuiY() + this.getClipOffsetY()
         && y <= this.context.getGuiY() + 106.0F + this.getScrollViewportHeight();
   }

   private void enableScissor(GuiGraphicsExtractor graphics, float x, float y, float width, float height) {
      GuiRenderContext.setScissor(x, y, width, height);
      GuiPreviewViewport var6 = GuiPreviewViewport.of(x, y, width, height);
      graphics.enableScissor(var6.x1(), var6.y1(), var6.x2(), var6.y2());
   }

   private float getTabY(CosmeticsPanel.Tab tab, float guiY) {
      return this.isDocked() ? guiY + 132.0F + (float)(tab.ordinal() * 34) : guiY + 72.0F;
   }

   private void renderCatalogItems(float gridX, float scroll, CosmeticCategory category, int startIndex) {
      List items = CosmeticCatalog.getByCategory(category);
      CosmeticDefinition selectedCosmetic = CosmeticSettings.getSelectedCosmetic(category);

      for (int index = 0; index < items.size(); index++) {
         int itemIndex = startIndex + index;
         CosmeticDefinition cosmetic = (CosmeticDefinition)items.get(index);
         float x = this.getCellX(gridX, itemIndex);
         float y = this.getCellY(itemIndex, scroll);
         if (this.isRowVisible(y)) {
            boolean selected = CosmeticSettings.isCategoryEnabled(category)
               && CosmeticSettings.isCatalogSelection(category)
               && selectedCosmetic != null
               && selectedCosmetic.name().equals(cosmetic.name());
            String animationKey = category.getId() + "/" + cosmetic.name();
            float progress = this.selectionProgress(this.catalogAnimations, animationKey, selected);
            this.drawCellBackground(x, y, selected);
            float alpha = (0.76F + progress * 0.24F) * this.context.getGuiAlpha() * this.appearAnimation.getValue() * this.context.getLayoutContentAlpha(0);
            this.modelPreviews
               .enqueue(
                  cosmetic.preview(),
                  x + 12.0F,
                  y + 10.0F,
                  this.getPreviewWidth(),
                  this.getPreviewHeight(),
                  alpha,
                  category == CosmeticCategory.PETS,
                  CosmeticRenderOptions.forCosmetic(cosmetic).resolveAnimation(cosmetic, хпШ, cosmetic.animation()),
                  (float)(System.nanoTime() % 120000000000L) / 1.0E9F * CosmeticRenderOptions.forCosmetic(cosmetic).speed,
                  new CosmeticPreviewStyle(
                     15.0F, 205.0F, 1.0F, CosmeticRenderOptions.forCosmetic(cosmetic).copyAppearance(), cosmetic.attach() == CosmeticAttachment.HEAD, cosmetic
                  )
               );
            this.drawCellLabel(cosmetic.displayName(), x, y, selected);
         }
      }
   }

   private float getPreviewX() {
      return this.context.getGuiX() + this.getGridInset() + this.getGridWidth() + 16.0F;
   }

   public boolean mouseScrolled(float mouseX, float mouseY, double amount) {
      return false;
   }

   private float getCellHeight() {
      return this.isDocked() ? 96.0F : 174.0F;
   }

   public boolean keyPressed(int keyCode, int modifiers) {
      if (this.capturingInspectKey) {
         if (keyCode != 256) {
            CosmeticSettings.setMeleeInspectKey(keyCode != 261 && keyCode != 259 ? keyCode : -1);
            this.saveConfig();
         }

         this.capturingInspectKey = false;
         return true;
      } else {
         boolean controlDown = (modifiers & 2) != 0;
         if (keyCode == 70 && controlDown) {
            this.searchFocused = true;
            this.searchSelectedAll = !this.query.isEmpty();
            return true;
         } else if (!this.searchFocused) {
            return false;
         } else {
            if (keyCode == 256 || keyCode == 257 || keyCode == 335 || keyCode == 258) {
               this.clearInputFocus();
            } else if (keyCode == 65 && controlDown) {
               this.searchSelectedAll = !this.query.isEmpty();
            } else if (keyCode == 86 && controlDown) {
               this.charTyped(Minecraft.getInstance().keyboardHandler.getClipboard());
            } else if (keyCode == 259) {
               if (this.searchSelectedAll || controlDown) {
                  this.setQuery("");
               } else if (!this.query.isEmpty()) {
                  this.setQuery(this.query.substring(0, this.query.offsetByCodePoints(this.query.length(), -1)));
               }

               this.searchSelectedAll = false;
            } else if (keyCode == 261) {
               this.setQuery("");
               this.searchSelectedAll = false;
            }

            return true;
         }
      }
   }

   public static float consumePreviewAlpha() {
      if (!previewAlphaPending) {
         return -1.0F;
      } else {
         previewAlphaPending = false;
         return previewAlpha;
      }
   }

   public void stopPreviewDrag() {
      this.draggingPreview = false;
   }

   private void renderPlayerPreview(GuiGraphicsExtractor graphics, float mouseX, float mouseY) {
      if (this.isDocked()) {
         this.updatePreviewRotation(mouseX);
      }

      float var4 = this.isDocked() ? this.getPreviewX() : this.context.getGuiX() + this.context.getGuiWidth() + 20.0F;
      float var5 = this.context.getGuiY();
      float var6 = this.isDocked() ? this.context.getGuiX() + this.context.getGuiWidth() - var4 - 12.0F : 230.0F;
      float var7 = this.context.getGuiHeight();
      if (!this.isDocked()) {
         this.drawPanelBackground(var4, var5, var6, var7);
      }

      if (!this.isDocked()) {
         GuiRenderContext.drawRoundedRect(var4, var5 + 54.0F, var6, 1.0F, 0.0F, this.dividerColor);
         this.drawIcon(хеы, var4 + 16.0F, var5 + 18.0F, 16.0F, 18.0F, 16, this.accentColor);
         GuiRenderContext.drawText(SdfFonts.medium(), Localization.choose(хМН, хМЩ), var4 + 42.0F, var5 + 20.0F, 12, this.textColor);
      }

      if (Minecraft.getInstance().player != null) {
         float var8 = this.isDocked() ? 0.0F : 72.0F;
         float var9 = var4 + (float)(this.isDocked() ? 8 : 6) - var8;
         float var10 = var5 + (float)(this.isDocked() ? 120 : 42) - var8;
         float var11 = var4 + var6 - (float)(this.isDocked() ? 8 : 6) + var8;
         float var12 = var5 + var7 - (float)(this.isDocked() ? 70 : 186) + var8;
         GuiPreviewViewport var13 = GuiPreviewViewport.of(var9, var10, var11 - var9, var12 - var10);
         previewAlpha = Math.clamp(GuiRenderContext.getOpacity() / 255.0F, 0.0F, 1.0F);
         previewAlphaPending = true;
         if (this.isDocked()) {
            EntityRenderState var14 = Minecraft.getInstance().getEntityRenderDispatcher().extractEntity(Minecraft.getInstance().player, 1.0F);
            var14.lightCoords = 15728880;
            var14.shadowPieces.clear();
            var14.outlineColor = 0;
            if (var14 instanceof LivingEntityRenderState var15) {
               var15.bodyRot = 180.0F;
               var15.yRot = 0.0F;
               var15.xRot = 0.0F;
               var15.pose = Pose.STANDING;
            }

            int var25 = Math.max(1, Math.round(Math.min((var7 - 166.0F) * 0.38F, var6 * 0.65F) * 0.8F * var13.scaleY()));
            Quaternionf var16 = new Quaternionf().rotateZ((float) Math.PI).rotateY((float)Math.toRadians((double)this.previewYaw));
            Quaternionf var17 = new Quaternionf().rotateY((float)Math.toRadians((double)this.previewYaw));
            graphics.entity(
               var14,
               (float)var25,
               new Vector3f(0.0F, var14.boundingBoxHeight / 2.0F + 0.05F, 0.0F),
               var16,
               var17,
               var13.x1(),
               var13.y1(),
               var13.x2(),
               var13.y2()
            );
         } else {
            InventoryScreen.extractEntityInInventoryFollowsMouse(
               graphics,
               var13.x1(),
               var13.y1(),
               var13.x2(),
               var13.y2(),
               Math.max(
                  1, Math.round((this.isDocked() ? Math.min((var7 - 166.0F) * 0.38F, var6 * 0.65F) * 0.8F : 78.0F + (var7 - 504.0F) * 0.12F) * var13.scaleY())
               ),
               1.0F,
               var13.screenX(mouseX),
               var13.screenY(mouseY),
               Minecraft.getInstance().player
            );
         }
      }

      if (this.isDocked()) {
         float var18 = this.getPreviewToggleRowWidth(var6);
         float var20 = var4 + (var6 - var18) * 0.5F;
         float var22 = var18 * 0.62F;
         PartyModule var24 = DimasikClient.getInstance().getManagers().getModules().getParty();
         this.drawPreviewToggle(
            var20, this.getPreviewToggleY(), var22, Localization.choose(хМъ, хМЛ), var24.shouldShowCosmetics(), this.secondaryVisibilityAnimation
         );
         this.drawPreviewToggle(
            var20 + var22 + 4.0F,
            this.getPreviewToggleY(),
            var18 - var22 - 4.0F,
            Localization.choose(хМЧ, хМв),
            CosmeticSettings.isShownOnSelf(),
            this.selfVisibilityAnimation
         );
         this.drawEnabledButton(var4 + (var6 - this.getEnabledButtonWidth()) * 0.5F, var5 + var7 - 48.0F, mouseX, mouseY);
      }

      if (!this.isDocked() && this.selectedTab != CosmeticsPanel.Tab.ITEMS) {
         float var19 = var4 + 10.0F;
         float var21 = var6 - 20.0F;
         float var23 = var5 + var7 - 112.0F;
         GuiRenderContext.drawRoundedRect(var4 + 12.0F, var23 - 32.0F, var6 - 24.0F, 1.0F, 0.0F, this.dividerColor);
         GuiRenderContext.drawText(SdfFonts.medium(), Localization.choose(хМЦ, хМ4), var4 + 14.0F, var23 - 22.0F, 10, this.secondaryTextColor);
         this.drawCheckboxRow(
            var19,
            var23,
            var21,
            Localization.choose(хМэ, хМ2),
            CosmeticSettings.isShownOnSelf(),
            this.selfVisibilityAnimation,
            this.contains(mouseX, mouseY, var19, var23, var21, 28.0F) ? 1.0F : 0.0F
         );
         this.drawCheckboxRow(
            var19,
            var23 + 36.0F,
            var21,
            Localization.choose(хМю, хМм),
            CosmeticSettings.isShownOnFriends(),
            this.secondaryVisibilityAnimation,
            this.contains(mouseX, mouseY, var19, var23 + 36.0F, var21, 28.0F) ? 1.0F : 0.0F
         );
         this.drawCheckboxRow(
            var19,
            var23 + 72.0F,
            var21,
            Localization.translate(хММ),
            CosmeticSettings.isShownOnOthers(),
            this.othersVisibilityAnimation,
            this.contains(mouseX, mouseY, var19, var23 + 72.0F, var21, 28.0F) ? 1.0F : 0.0F
         );
      }
   }

   private void renderTabs(float mouseX, float mouseY) {
      for (CosmeticsPanel.Tab var6 : CosmeticsPanel.Tab.values()) {
         float var7 = this.getTabX(var6);
         float var8 = this.getTabY(var6, this.context.getGuiY());
         float var9 = this.getTabWidth();
         boolean var10 = var6 == this.selectedTab;
         TimedAnimation var11 = this.tabAnimations.computeIfAbsent(var6, var0 -> new TimedAnimation(0.0F, 12.0F, DoubleEasings.CUBIC_OUT));
         var11.update(var10 ? 1.0F : (this.contains(mouseX, mouseY, var7, var8, var9, 26.0F) ? 0.3F : 0.0F));
         if (this.isDocked()) {
            ((ModuleBrowserScreen)this.context).renderCosmeticCategoryRow(Localization.translate(var6.label), this.getTabIcon(var6), var8, var11.getValue());
         } else {
            this.drawControlBackground(var7, var8, var9, 26.0F, 7.0F, var11.getValue(), 0.0F);
            String var12 = Localization.translate(var6.label);
            float var13 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var12, 10);
            float var14 = this.isDocked() ? var7 + 12.0F : var7 + (var9 - var13 - 17.0F) * 0.5F;
            this.drawTabIcon(var6, var14, var8 + 7.0F, 11.0F, var10 ? this.accentColor : this.secondaryTextColor);
            GuiRenderContext.drawText(
               SdfFonts.medium(), var12, var14 + 17.0F, var8 + 7.0F, 10, ColorUtils.lerpRgbaVector(this.secondaryTextColor, this.accentColor, var11.getValue())
            );
         }
      }
   }

   private void drawCenteredText(String text, float centerX, float y, int size, int color) {
      float textWidth = GuiRenderContext.getTextWidth(SdfFonts.medium(), text, size);
      GuiRenderContext.drawText(SdfFonts.medium(), text, centerX - textWidth / 2.0F, y, size, color);
   }

   private void refreshFilter() {
      CosmeticCategory category = switch (this.selectedTab) {
         case HATS -> CosmeticCategory.HATS;
         case MASKS -> CosmeticCategory.MASKS;
         case WINGS -> CosmeticCategory.WINGS;
         case BACKPACKS -> CosmeticCategory.BACKPACKS;
         case AURAS -> CosmeticCategory.AURAS;
         case PETS -> CosmeticCategory.PETS;
         case FURRY -> this.selectedBodyPartTab.category;
         case ITEMS -> null;
      };
      List catalogItems = category == null ? List.of() : CosmeticCatalog.getByCategory(category);
      if (catalogItems != this.cachedCatalogItems) {
         this.cachedCatalogItems = catalogItems;
         this.filterDirty = true;
      }

      if (this.selectedTab == CosmeticsPanel.Tab.HATS) {
         List hats = HatRegistry.getHats();
         if (!hats.equals(this.cachedHats)) {
            this.cachedHats = hats;
            this.filterDirty = true;
         }
      }

      if (this.filterDirty || this.filterEnglish != Localization.isEnglish()) {
         ArrayList labels = new ArrayList();
         switch (this.selectedTab) {
            case HATS:
               for (HatDefinition hat : this.cachedHats) {
                  labels.add(hat.displayName());
               }
               break;
            case MASKS:
               for (MaskVariant mask : MaskVariant.values()) {
                  labels.add(mask.getDisplayName());
               }
               break;
            case WINGS:
               for (WingVariant wing : WingVariant.values()) {
                  labels.add(wing.getDisplayName());
               }
               break;
            case BACKPACKS:
               for (BackpackVariant backpack : BackpackVariant.values()) {
                  labels.add(backpack.getDisplayName());
               }
            case AURAS:
            case PETS:
            case FURRY:
            default:
               break;
            case ITEMS:
               for (WeaponModelVariant variant : this.getWeaponVariants()) {
                  labels.add(variant.getDisplayName());
               }
         }

         for (CosmeticDefinition cosmetic : this.cachedCatalogItems) {
            labels.add(cosmetic.displayName());
         }

         this.filteredIndices = new int[labels.size()];
         Arrays.fill(this.filteredIndices, -1);
         this.visibleCount = 0;
         String normalizedQuery = this.query.strip().toLowerCase(Locale.ROOT);

         for (int index = 0; index < labels.size(); index++) {
            String label = (String)labels.get(index);
            if (label.toLowerCase(Locale.ROOT).contains(normalizedQuery) || Localization.translate(label).toLowerCase(Locale.ROOT).contains(normalizedQuery)) {
               this.filteredIndices[index] = this.visibleCount++;
            }
         }

         this.filterDirty = false;
         this.filterEnglish = Localization.isEnglish();
      }
   }

   private void selectBuiltin(CosmeticCategory category, boolean alreadySelected, Runnable select) {
      boolean enable = !alreadySelected || CosmeticSettings.isCatalogSelection(category) || !CosmeticSettings.isCategoryEnabled(category);
      select.run();
      CosmeticSettings.setCategoryEnabled(category, enable);
   }

   private void renderBodyPartTabs(float gridX, float mouseX, float mouseY) {
      float y = this.context.getGuiY() + (float)(this.isDocked() ? 54 : 110);
      float width = this.getBodyPartTabWidth();
      float gap = 8.0F;
      CosmeticsPanel.BodyPartTab[] tabs = CosmeticsPanel.BodyPartTab.values();

      for (int index = 0; index < tabs.length; index++) {
         CosmeticsPanel.BodyPartTab tab = tabs[index];
         float x = gridX + (float)index * (width + gap);
         boolean selected = this.selectedBodyPartTab == tab;
         boolean hovered = this.contains(mouseX, mouseY, x, y, width, 28.0F);
         TimedAnimation selectionAnimation = this.bodyPartTabAnimations
            .computeIfAbsent(tab, var1x -> new TimedAnimation(selected ? 1.0F : 0.0F, 12.0F, DoubleEasings.CUBIC_OUT));
         TimedAnimation hoverAnimation = this.bodyPartTabHoverAnimations.computeIfAbsent(tab, var0 -> new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT));
         selectionAnimation.update(selected ? 1.0F : 0.0F);
         hoverAnimation.update(hovered ? 1.0F : 0.0F);
         float enabled = CosmeticSettings.isCategoryEnabled(tab.category) ? 1.0F : 0.0F;
         this.drawControlBackground(x, y, width, 28.0F, 10.0F, Math.max(selectionAnimation.getValue(), enabled * 0.35F), hoverAnimation.getValue());
         this.drawTabLabel(x, y, width, tab.label, selectionAnimation.getValue(), hoverAnimation.getValue());
      }
   }

   private float getTabX(CosmeticsPanel.Tab tab) {
      return this.isDocked() ? this.context.getGuiX() + 14.0F : this.context.getGuiX() + 16.0F + (float)tab.ordinal() * (this.getTabWidth() + 4.0F);
   }

   private float getGridTopOffset() {
      if (this.isDocked()) {
         if (this.selectedTab == CosmeticsPanel.Tab.ITEMS && this.selectedWeaponTab == CosmeticsPanel.WeaponTab.KNIVES) {
            return 130.0F;
         } else {
            return this.selectedTab != CosmeticsPanel.Tab.ITEMS && this.selectedTab != CosmeticsPanel.Tab.FURRY ? 54.0F : 92.0F;
         }
      } else if (this.selectedTab == CosmeticsPanel.Tab.ITEMS && this.selectedWeaponTab == CosmeticsPanel.WeaponTab.KNIVES) {
         return 186.0F;
      } else {
         return this.selectedTab != CosmeticsPanel.Tab.ITEMS && this.selectedTab != CosmeticsPanel.Tab.FURRY ? 110.0F : 148.0F;
      }
   }

   private void drawTabLabel(float x, float y, float width, String label, float selection, float hover) {
      label = Localization.translate(label);
      float textWidth = GuiRenderContext.getTextWidth(SdfFonts.medium(), label, 11);
      GuiRenderContext.drawText(
         SdfFonts.medium(),
         label,
         x + (width - textWidth) / 2.0F,
         y + 7.0F,
         11,
         ColorUtils.lerpRgbaVector(this.secondaryTextColor, this.textColor, Math.max(selection, hover * 0.5F))
      );
   }

   private float getTabWidth() {
      return this.isDocked()
         ? ((ModuleBrowserScreen)this.context).cosmeticSidebarWidth() - 26.0F
         : (this.getGridWidth() - (float)(4 * (CosmeticsPanel.Tab.values().length - 1))) / (float)CosmeticsPanel.Tab.values().length;
   }

   private void drawIcon(String icon, float x, float y, float width, float height, int size, int color) {
      float textWidth = GuiRenderContext.getTextWidth(SdfFonts.icons(), icon, size);
      float textY = GuiRenderContext.getTextCenteredY(SdfFonts.icons(), icon, y + height * 0.5F, (float)size);
      GuiRenderContext.drawText(SdfFonts.icons(), icon, x + (width - textWidth) * 0.5F, textY, size, color);
   }

   public boolean mouseClicked(float mouseX, float mouseY, int button) {
      if (this.capturingInspectKey) {
         CosmeticSettings.setMeleeInspectKey(button);
         this.capturingInspectKey = false;
         this.saveConfig();
         return true;
      } else {
         this.refreshFilter();
         if (this.isDocked()
            && button == 1
            && this.contains(
               mouseX,
               mouseY,
               this.getPreviewX(),
               this.context.getGuiY() + 86.0F,
               this.context.getGuiX() + this.context.getGuiWidth() - this.getPreviewX() - 12.0F,
               this.context.getGuiHeight() - 150.0F
            )) {
            this.draggingPreview = true;
            this.lastDragMouseX = mouseX;
            this.lastRotationTime = System.nanoTime();
            return true;
         } else if (button != 0) {
            return false;
         } else {
            float var4 = this.context.getGuiX() + this.context.getGuiWidth() - this.getPreviewX() - 12.0F;
            float var5 = this.isDocked() ? this.getPreviewX() + (var4 - this.getEnabledButtonWidth()) * 0.5F : this.context.getGuiX() + 206.0F;
            float var6 = this.context.getGuiY();
            float var7 = this.getSearchY();
            if (!this.isDocked() && this.contains(mouseX, mouseY, this.getSearchX(), var7, this.getSearchWidth(), 30.0F)) {
               this.searchFocused = true;
               this.searchSelectedAll = false;
               if (!this.query.isEmpty() && this.contains(mouseX, mouseY, this.getSearchX() + this.getSearchWidth() - 26.0F, var7, 26.0F, 30.0F)) {
                  this.setQuery("");
               }

               return true;
            } else {
               this.clearInputFocus();
               CosmeticsPanel.Tab[] var8 = CosmeticsPanel.Tab.values();

               for (CosmeticsPanel.Tab var12 : var8) {
                  float var13 = this.getTabY(var12, var6);
                  if (this.contains(mouseX, mouseY, this.getTabX(var12), var13, this.getTabWidth(), 28.0F)) {
                     if (this.selectedTab != var12) {
                        this.selectedTab = var12;
                        if (!this.isDocked()) {
                           this.appearAnimation.reset(0.0F);
                        }

                        this.filterDirty = true;
                        this.context.resetGuiScroll();
                     }

                     return true;
                  }
               }

               if (this.isDocked()) {
                  float var18 = this.getPreviewToggleRowWidth(var4);
                  float var20 = this.getPreviewX() + (var4 - var18) * 0.5F;
                  float var22 = var18 * 0.62F;
                  if (this.contains(mouseX, mouseY, var20, this.getPreviewToggleY(), var22, 28.0F)) {
                     PartyModule var32 = DimasikClient.getInstance().getManagers().getModules().getParty();
                     var32.setShowCosmetics(!var32.shouldShowCosmetics());
                     DimasikClient.getInstance().getManagers().getConfigs().getModules().save();
                     return true;
                  }

                  if (this.contains(mouseX, mouseY, var20 + var22 + 4.0F, this.getPreviewToggleY(), var18 - var22 - 4.0F, 28.0F)) {
                     CosmeticSettings.setShowOnSelf(!CosmeticSettings.isShownOnSelf());
                     this.saveConfig();
                     return true;
                  }
               }

               float var19 = this.context.getGuiX() + this.getGridInset();
               float var21 = this.context.getGuiScroll();
               float var23 = this.context.getGuiY() + (this.isDocked() ? this.context.getGuiHeight() - 48.0F : 18.0F);
               if (this.contains(mouseX, mouseY, var5, var23, this.getEnabledButtonWidth(), 28.0F)) {
                  switch (this.selectedTab) {
                     case HATS:
                        CosmeticSettings.setHatsEnabled(!CosmeticSettings.areHatsEnabled());
                        break;
                     case MASKS:
                        CosmeticSettings.setMasksEnabled(!CosmeticSettings.areMasksEnabled());
                        break;
                     case WINGS:
                        CosmeticSettings.toggleWings();
                        break;
                     case BACKPACKS:
                        CosmeticSettings.setBackpacksEnabled(!CosmeticSettings.areBackpacksEnabled());
                        break;
                     case AURAS:
                        CosmeticSettings.setCategoryEnabled(CosmeticCategory.AURAS, !CosmeticSettings.isCategoryEnabled(CosmeticCategory.AURAS));
                        break;
                     case PETS:
                        CosmeticSettings.setPetsEnabled(!CosmeticSettings.arePetsEnabled());
                        break;
                     case FURRY:
                        CosmeticSettings.setCategoryEnabled(
                           this.selectedBodyPartTab.category, !CosmeticSettings.isCategoryEnabled(this.selectedBodyPartTab.category)
                        );
                        break;
                     case ITEMS:
                        CosmeticSettings.setWeaponsEnabled(!CosmeticSettings.areWeaponsEnabled());
                  }

                  this.saveConfig();
                  return true;
               } else {
                  if (!this.isDocked() && this.selectedTab != CosmeticsPanel.Tab.ITEMS) {
                     float var24 = this.isDocked() ? this.getPreviewX() + 10.0F : this.context.getGuiX() + 302.0F;
                     float var33 = this.isDocked() ? this.context.getGuiY() + this.context.getGuiHeight() - 112.0F : this.context.getGuiY() + 18.0F;
                     if (this.contains(
                        mouseX, mouseY, var24, var33, this.isDocked() ? this.context.getGuiX() + this.context.getGuiWidth() - var24 - 22.0F : 72.0F, 28.0F
                     )) {
                        CosmeticSettings.setShowOnSelf(!CosmeticSettings.isShownOnSelf());
                        this.saveConfig();
                        return true;
                     }

                     if (this.contains(
                        mouseX,
                        mouseY,
                        this.isDocked() ? var24 : var24 + 78.0F,
                        this.isDocked() ? var33 + 36.0F : var33,
                        this.isDocked() ? this.context.getGuiX() + this.context.getGuiWidth() - var24 - 22.0F : 80.0F,
                        28.0F
                     )) {
                        CosmeticSettings.setShowOnFriends(!CosmeticSettings.isShownOnFriends());
                        this.saveConfig();
                        return true;
                     }

                     if (this.contains(
                        mouseX,
                        mouseY,
                        this.isDocked() ? var24 : var24 + 164.0F,
                        this.isDocked() ? var33 + 72.0F : var33,
                        this.isDocked() ? this.context.getGuiX() + this.context.getGuiWidth() - var24 - 22.0F : 82.0F,
                        28.0F
                     )) {
                        CosmeticSettings.setShowOnOthers(!CosmeticSettings.isShownOnOthers());
                        this.saveConfig();
                        return true;
                     }
                  }

                  if (this.selectedTab == CosmeticsPanel.Tab.ITEMS) {
                     if (this.selectedWeaponTab == CosmeticsPanel.WeaponTab.KNIVES
                        && this.contains(mouseX, mouseY, var19, this.context.getGuiY() + (this.isDocked() ? 92.0F : 148.0F), this.getGridWidth(), 28.0F)) {
                        this.capturingInspectKey = true;
                        return true;
                     }

                     float var25 = this.context.getGuiY() + (float)(this.isDocked() ? 54 : 110);
                     float var34 = this.isDocked() ? (this.getGridWidth() - 16.0F) / (float)CosmeticsPanel.WeaponTab.values().length : 104.0F;
                     float var14 = 8.0F;

                     for (int var15 = 0; var15 < CosmeticsPanel.WeaponTab.values().length; var15++) {
                        if (this.contains(mouseX, mouseY, var19 + (float)var15 * (var34 + var14), var25, var34, 28.0F)) {
                           CosmeticsPanel.WeaponTab var16 = CosmeticsPanel.WeaponTab.values()[var15];
                           if (this.selectedWeaponTab != var16) {
                              this.selectedWeaponTab = var16;
                              this.filterDirty = true;
                              this.context.resetGuiScroll();
                           }

                           return true;
                        }
                     }
                  } else if (this.selectedTab == CosmeticsPanel.Tab.FURRY) {
                     float var26 = this.context.getGuiY() + (float)(this.isDocked() ? 54 : 110);
                     float var35 = this.getBodyPartTabWidth();
                     float var41 = 8.0F;
                     CosmeticsPanel.BodyPartTab[] var47 = CosmeticsPanel.BodyPartTab.values();

                     for (int var49 = 0; var49 < var47.length; var49++) {
                        if (this.contains(mouseX, mouseY, var19 + (float)var49 * (var35 + var41), var26, var35, 28.0F)) {
                           CosmeticsPanel.BodyPartTab var17 = var47[var49];
                           if (this.selectedBodyPartTab != var17) {
                              this.selectedBodyPartTab = var17;
                              this.filterDirty = true;
                              this.context.resetGuiScroll();
                           }

                           return true;
                        }
                     }
                  }

                  if (!this.isViewportHovered(mouseX, mouseY)) {
                     return false;
                  } else {
                     switch (this.selectedTab) {
                        case HATS:
                           List var31 = this.cachedHats;

                           for (int var40 = 0; var40 < var31.size(); var40++) {
                              if (this.contains(
                                 mouseX, mouseY, this.getCellX(var19, var40), this.getCellY(var40, var21), this.getCellWidth(), this.getCellHeight()
                              )) {
                                 HatDefinition var46 = (HatDefinition)var31.get(var40);
                                 this.selectBuiltin(
                                    CosmeticCategory.HATS, CosmeticSettings.getHatKey().equals(var46.key()), () -> CosmeticSettings.setHatKey(var46.key())
                                 );
                                 this.saveConfig();
                                 return true;
                              }
                           }

                           if (this.clickCatalogItem(mouseX, mouseY, var19, var21, CosmeticCategory.HATS, var31.size())) {
                              return true;
                           }
                           break;
                        case MASKS:
                           MaskVariant[] var30 = MaskVariant.values();

                           for (int var39 = 0; var39 < var30.length; var39++) {
                              if (this.contains(
                                 mouseX, mouseY, this.getCellX(var19, var39), this.getCellY(var39, var21), this.getCellWidth(), this.getCellHeight()
                              )) {
                                 MaskVariant var45 = var30[var39];
                                 this.selectBuiltin(
                                    CosmeticCategory.MASKS, CosmeticSettings.getMaskVariant() == var45, () -> CosmeticSettings.setMaskVariant(var45)
                                 );
                                 this.saveConfig();
                                 return true;
                              }
                           }

                           if (this.clickCatalogItem(mouseX, mouseY, var19, var21, CosmeticCategory.MASKS, var30.length)) {
                              return true;
                           }
                           break;
                        case WINGS:
                           WingVariant[] var29 = WingVariant.values();

                           for (int var38 = 0; var38 < var29.length; var38++) {
                              if (this.contains(
                                 mouseX, mouseY, this.getCellX(var19, var38), this.getCellY(var38, var21), this.getCellWidth(), this.getCellHeight()
                              )) {
                                 WingVariant var44 = var29[var38];
                                 this.selectBuiltin(
                                    CosmeticCategory.WINGS, CosmeticSettings.getSelectedWingVariant() == var44, () -> CosmeticSettings.setWingVariant(var44)
                                 );
                                 this.saveConfig();
                                 return true;
                              }
                           }

                           if (this.clickCatalogItem(mouseX, mouseY, var19, var21, CosmeticCategory.WINGS, var29.length)) {
                              return true;
                           }
                           break;
                        case BACKPACKS:
                           BackpackVariant[] var28 = BackpackVariant.values();

                           for (int var37 = 0; var37 < var28.length; var37++) {
                              if (this.contains(
                                 mouseX, mouseY, this.getCellX(var19, var37), this.getCellY(var37, var21), this.getCellWidth(), this.getCellHeight()
                              )) {
                                 BackpackVariant var43 = var28[var37];
                                 this.selectBuiltin(
                                    CosmeticCategory.BACKPACKS,
                                    CosmeticSettings.getSelectedBackpackVariant() == var43,
                                    () -> CosmeticSettings.setBackpackVariant(var43)
                                 );
                                 this.saveConfig();
                                 return true;
                              }
                           }

                           if (this.clickCatalogItem(mouseX, mouseY, var19, var21, CosmeticCategory.BACKPACKS, var28.length)) {
                              return true;
                           }
                           break;
                        case AURAS:
                           if (this.clickCatalogItem(mouseX, mouseY, var19, var21, CosmeticCategory.AURAS, 0)) {
                              return true;
                           }
                           break;
                        case PETS:
                           if (this.clickCatalogItem(mouseX, mouseY, var19, var21, CosmeticCategory.PETS, 0)) {
                              return true;
                           }
                           break;
                        case FURRY:
                           if (this.clickCatalogItem(mouseX, mouseY, var19, var21, this.selectedBodyPartTab.category, 0)) {
                              return true;
                           }
                           break;
                        case ITEMS:
                           WeaponModelVariant[] var27 = this.getWeaponVariants();

                           for (int var36 = 0; var36 < var27.length; var36++) {
                              if (this.contains(
                                 mouseX, mouseY, this.getCellX(var19, var36), this.getCellY(var36, var21), this.getCellWidth(), this.getCellHeight()
                              )) {
                                 boolean var42 = (
                                       this.selectedWeaponTab == CosmeticsPanel.WeaponTab.MACE
                                          ? CosmeticSettings.getMaceVariant()
                                          : CosmeticSettings.getSwordVariant()
                                    )
                                    == var27[var36];
                                 boolean var48 = !var42 || !CosmeticSettings.areWeaponsEnabled();
                                 if (this.selectedWeaponTab == CosmeticsPanel.WeaponTab.MACE) {
                                    CosmeticSettings.setMaceVariant(var27[var36]);
                                 } else {
                                    CosmeticSettings.setSwordVariant(var27[var36]);
                                 }

                                 CosmeticSettings.setWeaponsEnabled(var48);
                                 this.saveConfig();
                                 return true;
                              }
                           }
                     }

                     return false;
                  }
               }
            }
         }
      }
   }

   private float getPreviewHeight() {
      return this.getCellHeight() - 10.0F - (float)(this.isDocked() ? 10 : 50);
   }

   public void render(GuiGraphicsExtractor graphics, float mouseX, float mouseY, float scroll) {
      this.mouseX = mouseX;
      this.mouseY = mouseY;
      this.refreshColors();
      if (this.isDocked()) {
         this.cellBackgroundColor = WindowThemePalette.getTranslucentBackground();
         this.backgroundColor = WindowThemePalette.getPanelBackground();
      }

      if (this.isDocked()) {
         this.searchFocused = false;
         if (!this.query.isEmpty()) {
            this.query = "";
            this.filterDirty = true;
         }
      }

      this.refreshFilter();
      long now = System.currentTimeMillis();
      if (!this.isDocked() && now - this.lastRenderTime > 150L) {
         this.appearAnimation.reset(0.0F);
      }

      this.lastRenderTime = now;
      this.appearAnimation.update(1.0F);
      float appear = this.isDocked() ? 1.0F : this.appearAnimation.getValue();
      this.entranceOffset = 16.0F * (1.0F - appear);
      float previousOpacity = GuiRenderContext.getOpacity();
      GuiRenderContext.setOpacity(this.isDocked() ? previousOpacity : previousOpacity * appear * this.context.getLayoutContentAlpha(0));
      float gridX = this.context.getGuiX() + this.getGridInset();
      this.renderWindowBackground();
      this.renderTabs(mouseX, mouseY);
      if (!this.isDocked()) {
         this.renderStandaloneHeader(gridX, this.context.getGuiY() + 18.0F);
      }

      if (!this.isDocked()) {
         this.renderSearch(this.getSearchX(), this.getSearchY(), mouseX, mouseY);
      }

      if (this.selectedTab == CosmeticsPanel.Tab.FURRY) {
         this.renderBodyPartTabs(gridX, mouseX, mouseY);
      }

      if (this.selectedTab == CosmeticsPanel.Tab.ITEMS) {
         this.renderWeaponTabs(gridX, mouseX, mouseY);
      }

      this.enableScissor(graphics, gridX, this.context.getGuiY() + this.getClipOffsetY(), this.getGridWidth(), this.getClipHeight());

      try {
         switch (this.selectedTab) {
            case HATS:
               this.renderHats(graphics, gridX, scroll);
               break;
            case MASKS:
               this.renderMasks(graphics, gridX, scroll);
               break;
            case WINGS:
               this.renderWings(graphics, gridX, scroll);
               break;
            case BACKPACKS:
               this.renderBackpacks(graphics, gridX, scroll);
               break;
            case AURAS:
               this.renderCatalogCategory(graphics, gridX, scroll, CosmeticCategory.AURAS);
               break;
            case PETS:
               this.renderPets(graphics, gridX, scroll);
               break;
            case FURRY:
               this.renderBodyPartItems(graphics, gridX, scroll);
               break;
            case ITEMS:
               this.renderWeapons(graphics, gridX, scroll);
         }
      } finally {
         this.disableScissor(graphics);
      }

      if (this.visibleCount == 0) {
         this.drawCenteredText(
            Localization.choose(хи衣, хиХ), gridX + this.getGridWidth() * 0.5F, this.context.getGuiY() + this.getGridTopOffset() + 124.0F, 14, this.textColor
         );
         this.drawCenteredText(
            Localization.choose(хи_, хи0),
            gridX + this.getGridWidth() * 0.5F,
            this.context.getGuiY() + this.getGridTopOffset() + 147.0F,
            11,
            this.secondaryTextColor
         );
      }

      if (!this.isDocked()) {
         this.renderScrollbar(gridX, scroll);
      }

      if (this.isDocked()) {
         this.renderPlayerPreview(graphics, mouseX, mouseY);
      }

      GuiRenderContext.setOpacity(previousOpacity);
   }

   private void drawCheckboxRow(float x, float y, float width, String label, boolean enabled, TimedAnimation animation, float hover) {
      animation.update(enabled ? 1.0F : 0.0F);
      float progress = Math.clamp(animation.getValue(), 0.0F, 1.0F);
      TimedAnimation hoverAnimation = this.checkboxHoverAnimations.computeIfAbsent(animation, var0 -> new TimedAnimation(0.0F, 12.0F, DoubleEasings.CUBIC_OUT));
      hoverAnimation.update(hover);
      hover = hoverAnimation.getValue();
      this.drawControlBackground(x, y, width, 28.0F, 7.0F, 0.0F, hover);
      this.drawCheckbox(x + 9.0F, y + 8.0F, progress);
      GuiRenderContext.drawText(
         SdfFonts.medium(),
         label,
         x + 31.0F,
         y + 7.0F,
         11,
         ColorUtils.lerpRgbaVector(this.secondaryTextColor, this.textColor, Math.max(progress, hover * 0.45F))
      );
   }

   private boolean clickCatalogItem(float mouseX, float mouseY, float gridX, float scroll, CosmeticCategory category, int startIndex) {
      List items = CosmeticCatalog.getByCategory(category);

      for (int index = 0; index < items.size(); index++) {
         int itemIndex = startIndex + index;
         if (this.contains(mouseX, mouseY, this.getCellX(gridX, itemIndex), this.getCellY(itemIndex, scroll), this.getCellWidth(), this.getCellHeight())) {
            CosmeticDefinition cosmetic = (CosmeticDefinition)items.get(index);
            boolean selected = CosmeticSettings.isCatalogSelection(category) && cosmetic.name().equals(CosmeticSettings.getSelectedCosmeticName(category));
            boolean enable = !selected || !CosmeticSettings.isCategoryEnabled(category);
            CosmeticSettings.setSelectedCosmetic(cosmetic);
            CosmeticSettings.setCategoryEnabled(category, enable);
            this.saveConfig();
            return true;
         }
      }

      return false;
   }

   private float getCellWidth() {
      return (this.getGridWidth() - (float)(this.getColumnCount() - 1) * 14.0F) / (float)this.getColumnCount();
   }

   public void clearInputFocus() {
      this.capturingInspectKey = false;
      this.searchFocused = false;
      this.searchSelectedAll = false;
   }

   private void updatePreviewRotation(float mouseX) {
      long now = System.nanoTime();
      float deltaSeconds = this.lastRotationTime == 0L ? 0.0F : Math.min((float)(now - this.lastRotationTime) / 1.0E9F, 0.05F);
      this.lastRotationTime = now;
      if (this.draggingPreview) {
         if (GLFW.glfwGetMouseButton(Minecraft.getInstance().getWindow().handle(), 1) != 1) {
            this.draggingPreview = false;
         } else {
            this.previewYaw = this.previewYaw + (mouseX - this.lastDragMouseX) * 0.8F;
            this.previewYaw = ((this.previewYaw + 180.0F) % 360.0F + 360.0F) % 360.0F - 180.0F;
         }

         this.lastDragMouseX = mouseX;
      }

      if (!this.draggingPreview) {
         this.previewYaw = this.previewYaw + -this.previewYaw * (1.0F - (float)Math.exp((double)(-10.0F * deltaSeconds)));
         if (Math.abs(this.previewYaw) < 0.01F) {
            this.previewYaw = 0.0F;
         }
      }
   }

   private void drawCellBackground(float x, float y, boolean selected) {
      if (this.isDocked()) {
         String var7 = "docked:"
            + this.selectedTab.name()
            + ":"
            + Math.round(x)
            + ":"
            + Math.round(
               (y - this.context.getGuiY() - this.getGridTopOffset() - this.context.getGuiScroll() - this.entranceOffset)
                  / (this.getCellHeight() + this.getRowGap())
            );
         TimedAnimation var8 = this.cellAnimations.computeIfAbsent(var7, var1x -> new TimedAnimation(selected ? 1.0F : 0.0F, 12.0F, DoubleEasings.CUBIC_OUT));
         var8.update(selected ? 1.0F : 0.0F);
         float var6 = WindowThemePalette.negativeRadius(32.0F);
         GuiRenderContext.drawRoundedRect(x, y, this.getCellWidth(), this.getCellHeight(), var6, WindowThemePalette.getTranslucentBackground());
         GuiRenderContext.drawRoundedRect(
            x,
            y,
            this.getCellWidth(),
            this.getCellHeight(),
            var6,
            ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.MAIN), 0.14F * var8.getValue())
         );
      } else {
         GuiRenderContext.drawRoundedRect(x, y, this.getCellWidth(), this.getCellHeight(), 11.0F, this.cellBackgroundColor);
         String var4 = this.selectedTab.name()
            + ":"
            + Math.round(x)
            + ":"
            + Math.round(
               (y - this.context.getGuiY() - this.getGridTopOffset() - this.context.getGuiScroll() - this.entranceOffset)
                  / (this.getCellHeight() + this.getRowGap())
            );
         TimedAnimation var5 = this.cellAnimations.computeIfAbsent(var4, var1x -> new TimedAnimation(selected ? 1.0F : 0.0F, 12.0F, DoubleEasings.CUBIC_OUT));
         var5.update(selected ? 1.0F : (this.contains(this.mouseX, this.mouseY, x, y, this.getCellWidth(), this.getCellHeight()) ? 0.45F : 0.0F));
         GuiRenderContext.drawOutline(
            x, y, this.getCellWidth(), this.getCellHeight(), 1.0F, 11.0F, ColorUtils.lerpRgbaVector(this.outlineColor, this.accentColor, var5.getValue())
         );
         GuiRenderContext.drawRoundedRect(
            x + 6.0F, y + 6.0F, this.getCellWidth() - 12.0F, this.getCellHeight() - 55.0F, 8.0F, ColorUtils.withOpacity(this.backgroundColor, 0.4F)
         );
         this.drawCheckbox(x + this.getCellWidth() - 25.0F, y + this.getCellHeight() - 23.0F, selected ? 1.0F : 0.0F);
         GuiRenderContext.drawText(
            SdfFonts.medium(), Localization.translate(this.selectedTab.label), x + 12.0F, y + this.getCellHeight() - 22.0F, 9, this.secondaryTextColor
         );
      }
   }

   private void drawCellLabel(String label, float x, float y, boolean selected) {
      if (!this.isDocked()) {
         label = Localization.translate(label);
         String var5 = label;

         while (
            var5.length() > 1
               && GuiRenderContext.getTextWidth(SdfFonts.medium(), var5 + "…", this.isDocked() ? 13 : 12)
                  > this.getCellWidth() - (float)(this.isDocked() ? 62 : 24)
         ) {
            var5 = var5.substring(0, var5.length() - 1);
         }

         if (!var5.equals(label)) {
            var5 = var5 + "…";
         }

         GuiRenderContext.drawText(SdfFonts.medium(), var5, x + 12.0F, y + this.getCellHeight() - 43.0F, 12, this.textColor);
      }
   }

   private float getEnabledButtonWidth() {
      return 88.0F;
   }

   private void drawEnabledButton(float x, float y, float mouseX, float mouseY) {
      boolean enabled = switch (this.selectedTab) {
         case HATS -> CosmeticSettings.areHatsEnabled();
         case MASKS -> CosmeticSettings.areMasksEnabled();
         case WINGS -> CosmeticSettings.areWingsEnabled();
         case BACKPACKS -> CosmeticSettings.areBackpacksEnabled();
         case AURAS -> CosmeticSettings.isCategoryEnabled(CosmeticCategory.AURAS);
         case PETS -> CosmeticSettings.arePetsEnabled();
         case FURRY -> CosmeticSettings.isCategoryEnabled(this.selectedBodyPartTab.category);
         case ITEMS -> CosmeticSettings.areWeaponsEnabled();
      };
      String label = enabled ? Localization.choose(хМЫ, хМ诶) : Localization.choose(хМБ, хМ西);
      TimedAnimation animation = this.enabledAnimations
         .computeIfAbsent(this.selectedTab, var1x -> new TimedAnimation(enabled ? 1.0F : 0.0F, 10.0F, DoubleEasings.CUBIC_OUT));
      TimedAnimation hoverAnimation = this.enabledHoverAnimations
         .computeIfAbsent(this.selectedTab, var0 -> new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT));
      animation.update(enabled ? 1.0F : 0.0F);
      hoverAnimation.update(this.contains(mouseX, mouseY, x, y, this.getEnabledButtonWidth(), 28.0F) ? 1.0F : 0.0F);
      float progress = Math.clamp(animation.getValue(), 0.0F, 1.0F);
      float hover = hoverAnimation.getValue();
      if (this.isDocked()) {
         GuiRenderContext.drawRoundedRect(x, y, this.getEnabledButtonWidth(), 28.0F, 6.0F, WindowThemePalette.getTranslucentBackground());
      } else {
         this.drawControlBackground(x, y, this.getEnabledButtonWidth(), 28.0F, 8.0F, progress, hover);
      }

      this.drawCenteredText(
         label,
         x + this.getEnabledButtonWidth() * 0.5F,
         y + 7.0F,
         11,
         ColorUtils.lerpRgbaVector(this.secondaryTextColor, this.textColor, Math.max(progress, hover * 0.45F))
      );
   }

   private boolean contains(float mouseX, float mouseY, float x, float y, float width, float height) {
      return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
   }

   private float getPreviewToggleRowWidth(float previewWidth) {
      return Math.min(280.0F, previewWidth - 12.0F);
   }

   private float getSearchY() {
      return this.context.getGuiY() + (this.isDocked() ? 64.0F : 18.0F);
   }

   private float getRowGap() {
      return this.isDocked() ? 10.0F : 16.0F;
   }

   private void renderCatalogCategory(GuiGraphicsExtractor graphics, float gridX, float scroll, CosmeticCategory category) {
      this.modelPreviews.clear();
      this.renderCatalogItems(gridX, scroll, category, 0);
      this.modelPreviews.extract(graphics, gridX, this.context.getGuiY() + this.getClipOffsetY(), this.getGridWidth(), this.getClipHeight());
   }

   private void drawPreviewToggle(float x, float y, float width, String label, boolean enabled, TimedAnimation animation) {
      animation.update(enabled ? 1.0F : 0.0F);
      float progress = animation.getValue();
      boolean hovered = this.contains(this.mouseX, this.mouseY, x, y, width, 28.0F);
      GuiRenderContext.drawRoundedRect(x, y, width, 28.0F, 6.0F, WindowThemePalette.getTranslucentBackground());
      this.drawCenteredText(label, x + width * 0.5F, y + 8.0F, 12, ColorUtils.lerpRgbaVector(this.secondaryTextColor, this.textColor, progress));
   }

   private float getClipHeight() {
      return 106.0F + this.getScrollViewportHeight() - this.getClipOffsetY();
   }

   private String getTabIcon(CosmeticsPanel.Tab tab) {
      return switch (tab) {
         case HATS -> хчЭ;
         case MASKS -> хчЙ;
         case WINGS -> хчФ;
         case BACKPACKS -> хчЮ;
         case AURAS -> хчЖ;
         case PETS -> хчъ;
         case FURRY -> хчЛ;
         case ITEMS -> хчO;
      };
   }

   public boolean mouseDragged(float mouseX, float mouseY) {
      if (!this.draggingPreview) {
         return false;
      } else {
         this.updatePreviewRotation(mouseX);
         return true;
      }
   }

   private void renderWindowBackground() {
      if (!this.isDocked()) {
         this.drawPanelBackground(this.context.getGuiX(), this.context.getGuiY(), this.context.getGuiWidth(), this.context.getGuiHeight());
         GuiRenderContext.drawRoundedRect(this.context.getGuiX() + 16.0F, this.context.getGuiY() + 62.0F, this.getGridWidth(), 1.0F, 0.0F, this.dividerColor);
      }
   }

   private void renderSearch(float x, float y, float mouseX, float mouseY) {
      this.drawControlBackground(
         x,
         y,
         this.getSearchWidth(),
         30.0F,
         8.0F,
         this.searchFocused ? 0.55F : 0.0F,
         this.contains(mouseX, mouseY, x, y, this.getSearchWidth(), 30.0F) ? 1.0F : 0.0F
      );
      this.drawIcon(хЫа, x + 10.0F, y + 9.0F, 12.0F, 12.0F, 11, this.accentColor);
      float textX = x + 30.0F;
      float textWidth = GuiRenderContext.getTextWidth(SdfFonts.medium(), this.query, 11);
      float availableWidth = this.getSearchWidth() - 62.0F;
      float scrollOffset = this.searchFocused ? Math.max(0.0F, textWidth - availableWidth + 2.0F) : 0.0F;
      GuiRenderContext.setScissor(textX, y + 4.0F, availableWidth, 22.0F);
      if (this.searchSelectedAll && !this.query.isEmpty()) {
         GuiRenderContext.drawRoundedRect(textX - scrollOffset, y + 6.0F, textWidth, 18.0F, 2.0F, ColorUtils.withOpacity(this.accentColor, 0.25F));
      }

      GuiRenderContext.drawText(
         SdfFonts.medium(),
         this.query.isEmpty() ? Localization.choose(хЫГ, хЫт) : this.query,
         textX - scrollOffset,
         y + 8.0F,
         11,
         this.query.isEmpty() ? this.secondaryTextColor : this.textColor
      );
      if (this.searchFocused && !this.searchSelectedAll && System.currentTimeMillis() % 1000L < 500L) {
         GuiRenderContext.drawRoundedRect(textX + textWidth - scrollOffset, y + 8.0F, 1.0F, 13.0F, 0.0F, this.accentColor);
      }

      GuiRenderContext.disableScissor();
      if (!this.query.isEmpty()) {
         this.drawIcon(хЫФ, x + this.getSearchWidth() - 23.0F, y + 9.0F, 12.0F, 12.0F, 9, this.secondaryTextColor);
      }
   }

   private WeaponModelVariant[] getWeaponVariants() {
      return Arrays.stream(WeaponModelVariant.values()).filter(var1 -> {
         return switch (this.selectedWeaponTab) {
            case SWORDS -> !var1.isKnife();
            case KNIVES -> var1.isKnife();
            case MACE -> !var1.isKnife() && var1 != WeaponModelVariant.GLADIATOR_SWORD;
         };
      }).toArray(WeaponModelVariant[]::new);
   }

   private void drawPanelBackground(float x, float y, float width, float height) {
      if (this.context.method_41a__boolean()) {
         if (ThemePanels.isGlassStyle()) {
            ThemePanels.drawGlassWindow(x, y, width, height, 16.0F);
         } else {
            HudModule var5 = DimasikClient.getInstance().getManagers().getModules().getHud();
            if (var5.getGlowSetting().getValue()) {
               GuiRenderContext.drawShadow(x, y, width, height, 24.0F, this.shadowColor);
            }

            if (var5.getBlurSetting().getValue()) {
               GuiRenderContext.drawBlur(x, y, width, height, 30.0F, 12.0F, -1);
            }

            ThemePanels.drawSolidPanel(x, y, width, height, 12.0F, false);
         }
      } else {
         GuiRenderContext.drawShadow(x, y, width, height, 24.0F, this.shadowColor);
         if (ClickGuiConfig.getQuality() > 0) {
            GuiRenderContext.drawBlur(x, y, width, height, 22.0F, 16.0F, -1);
         }

         GuiRenderContext.drawRoundedRect(x, y, width, height, 16.0F, this.backgroundColor);
         GuiRenderContext.drawOutline(x, y, width, height, 1.0F, 16.0F, this.outlineColor);
      }
   }

   public float getViewportOffsetY() {
      return this.getClipOffsetY();
   }

   private void renderHats(GuiGraphicsExtractor graphics, float gridX, float scroll) {
      this.modelPreviews.clear();
      List var4 = this.cachedHats;

      for (int var5 = 0; var5 < var4.size(); var5++) {
         HatDefinition var6 = (HatDefinition)var4.get(var5);
         float var7 = this.getCellX(gridX, var5);
         float var8 = this.getCellY(var5, scroll);
         if (this.isRowVisible(var8)) {
            boolean var9 = CosmeticSettings.areHatsEnabled()
               && !CosmeticSettings.isCatalogSelection(CosmeticCategory.HATS)
               && CosmeticSettings.getHatKey().equals(var6.key());
            float var10 = this.selectionProgress(this.hatAnimations, var6.key(), var9);
            this.drawCellBackground(var7, var8, var9);
            float var11 = (0.76F + var10 * 0.24F) * this.context.getGuiAlpha() * this.appearAnimation.getValue() * this.context.getLayoutContentAlpha(0);
            this.modelPreviews.enqueue(var6, var7 + 12.0F, var8 + 10.0F, this.getPreviewWidth(), this.getPreviewHeight(), var11);
            this.drawCellLabel(var6.displayName(), var7, var8, var9);
         }
      }

      this.renderCatalogItems(gridX, scroll, CosmeticCategory.HATS, var4.size());
      this.modelPreviews.extract(graphics, gridX, this.context.getGuiY() + this.getClipOffsetY(), this.getGridWidth(), this.getClipHeight());
   }

   public boolean isViewportHovered(float mouseX, float mouseY) {
      return this.contains(
         mouseX,
         mouseY,
         this.context.getGuiX() + this.getGridInset(),
         this.context.getGuiY() + this.getClipOffsetY(),
         this.getGridWidth(),
         this.getClipHeight()
      );
   }

   private float getSearchX() {
      return this.isDocked()
         ? this.context.getGuiX() + this.getGridInset()
         : this.context.getGuiX() + this.context.getGuiWidth() - 16.0F - this.getSearchWidth();
   }

   private void drawCheckbox(float x, float y, float progress) {
      GuiRenderContext.drawRoundedRect(x, y, 13.0F, 13.0F, 3.0F, ColorUtils.lerpRgbaVector(this.inactiveStateColor, this.activeStateColor, progress));
      GuiRenderContext.drawOutline(x, y, 13.0F, 13.0F, 1.0F, 3.0F, this.outlineColor);
      if (progress > 0.01F) {
         this.drawIcon(хчГ, x + 0.5F, y + 1.0F, 11.0F, 11.0F, 8, ColorUtils.withOpacity(this.textColor, progress));
      }
   }

   private void drawControlBackground(float x, float y, float width, float height, float radius, float selection, float hover) {
      float selectionClamped = Math.clamp(selection, 0.0F, 1.0F);
      float hoverClamped = Math.clamp(hover, 0.0F, 1.0F);
      GuiRenderContext.drawRoundedRect(
         x, y, width, height, radius, ColorUtils.lerpRgbaVector(this.cellBackgroundColor, this.selectedColor, Math.max(selectionClamped, hoverClamped * 0.4F))
      );
      GuiRenderContext.drawOutline(x, y, width, height, 1.0F, radius, this.outlineColor);
   }

   private float getPreviewWidth() {
      return this.getCellWidth() - 24.0F;
   }

   private float getGridInset() {
      return this.isDocked() ? ((ModuleBrowserScreen)this.context).cosmeticSidebarWidth() + 10.0F : 16.0F;
   }

   private int getColumnCount() {
      return this.isDocked() ? 3 : 4;
   }

   private String ellipsize(String text, float maxWidth) {
      if (GuiRenderContext.getTextWidth(SdfFonts.medium(), text, 10) <= maxWidth) {
         return text;
      } else {
         int endIndex = text.length();

         while (endIndex > 0 && GuiRenderContext.getTextWidth(SdfFonts.medium(), text.substring(0, endIndex) + "…", 10) > maxWidth) {
            endIndex = text.offsetByCodePoints(endIndex, -1);
         }

         return text.substring(0, endIndex) + "…";
      }
   }

   private void renderWeapons(GuiGraphicsExtractor graphics, float gridX, float scroll) {
      WeaponModelVariant[] var4 = this.getWeaponVariants();

      for (int var5 = 0; var5 < var4.length; var5++) {
         WeaponModelVariant var6 = var4[var5];
         float var7 = this.getCellX(gridX, var5);
         float var8 = this.getCellY(var5, scroll);
         if (this.isRowVisible(var8)) {
            boolean var9 = this.selectedWeaponTab == CosmeticsPanel.WeaponTab.MACE;
            boolean var10 = CosmeticSettings.areWeaponsEnabled() && (var9 ? CosmeticSettings.getMaceVariant() : CosmeticSettings.getSwordVariant()) == var6;
            float var11 = this.selectionProgress(var9 ? this.maceAnimations : this.swordAnimations, var6, var10);
            this.drawCellBackground(var7, var8, var10);
            this.drawWeaponPreview(var6, var9, var7 + 12.0F, var8 + 10.0F, this.getPreviewWidth(), this.getPreviewHeight(), 0.76F + var11 * 0.24F);
            String var12 = var6.getDisplayName();
            this.drawCellLabel(var12, var7, var8, var10);
         }
      }
   }

   public float getScrollViewportHeight() {
      return this.context.getGuiHeight() - 106.0F - 16.0F;
   }

   public float getContentHeight() {
      this.refreshFilter();
      int rows = (this.visibleCount + this.getColumnCount() - 1) / this.getColumnCount();
      return this.getGridTopOffset() - 106.0F + (float)rows * (this.getCellHeight() + this.getRowGap()) - (rows == 0 ? 0.0F : this.getRowGap()) + 4.0F;
   }

   private void renderPets(GuiGraphicsExtractor graphics, float gridX, float scroll) {
      this.modelPreviews.clear();
      this.renderCatalogItems(gridX, scroll, CosmeticCategory.PETS, 0);
      this.modelPreviews.extract(graphics, gridX, this.context.getGuiY() + this.getClipOffsetY(), this.getGridWidth(), this.getClipHeight());
   }

   private float getPreviewToggleY() {
      return this.context.getGuiY() + 54.0F;
   }

   private float getClipOffsetY() {
      return 106.0F + this.getGridTopOffset() - 110.0F;
   }

   private boolean isDocked() {
      return this.context instanceof ModuleBrowserScreen;
   }

   private void renderBodyPartItems(GuiGraphicsExtractor graphics, float gridX, float scroll) {
      this.modelPreviews.clear();
      this.renderCatalogItems(gridX, scroll, this.selectedBodyPartTab.category, 0);
      this.modelPreviews.extract(graphics, gridX, this.context.getGuiY() + this.getClipOffsetY(), this.getGridWidth(), this.getClipHeight());
   }

   private void setQuery(String value) {
      if (!this.query.equals(value)) {
         this.query = value;
         this.filterDirty = true;
         this.context.resetGuiScroll();
      }
   }

   private void drawToggleSwitch(float x, float y, float progress) {
      float clamped = Math.clamp(progress, 0.0F, 1.0F);
      int color = ColorUtils.lerpRgbaVector(this.inactiveStateColor, this.activeStateColor, clamped);
      GuiRenderContext.drawRoundedRect(x, y, 28.0F, 16.0F, 8.0F, color);
      GuiRenderContext.drawRoundedRect(
         x + 3.0F + 12.0F * clamped, y + 3.0F, 10.0F, 10.0F, 5.0F, ColorUtils.lerpRgbaVector(this.secondaryTextColor, this.categoryTextColor, clamped)
      );
   }

   private void drawTabIcon(CosmeticsPanel.Tab tab, float x, float y, float size, int color) {
      this.drawIcon(this.getTabIcon(tab), x, y, size, size, Math.round(size), color);
   }

   private float getBodyPartTabWidth() {
      return (this.getGridWidth() - 32.0F) / 5.0F;
   }

   private void renderWeaponTabs(float gridX, float mouseX, float mouseY) {
      float y = this.context.getGuiY() + (float)(this.isDocked() ? 54 : 110);
      float width = this.isDocked() ? (this.getGridWidth() - 16.0F) / (float)CosmeticsPanel.WeaponTab.values().length : 104.0F;
      float gap = 8.0F;

      for (int index = 0; index < CosmeticsPanel.WeaponTab.values().length; index++) {
         CosmeticsPanel.WeaponTab tab = CosmeticsPanel.WeaponTab.values()[index];
         float x = gridX + (float)index * (width + gap);
         boolean selected = this.selectedWeaponTab == tab;
         boolean hovered = this.contains(mouseX, mouseY, x, y, width, 28.0F);
         TimedAnimation selectionAnimation = this.weaponTabAnimations
            .computeIfAbsent(tab, var1x -> new TimedAnimation(selected ? 1.0F : 0.0F, 12.0F, DoubleEasings.CUBIC_OUT));
         TimedAnimation hoverAnimation = this.weaponTabHoverAnimations.computeIfAbsent(tab, var0 -> new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT));
         selectionAnimation.update(selected ? 1.0F : 0.0F);
         hoverAnimation.update(hovered ? 1.0F : 0.0F);
         this.drawControlBackground(x, y, width, 28.0F, 10.0F, selectionAnimation.getValue(), hoverAnimation.getValue());

         this.drawTabLabel(x, y, width, switch (tab) {
            case SWORDS -> Localization.choose(хчМ, хчч);
            case KNIVES -> Localization.choose(хчп, хчЫ);
            case MACE -> Localization.choose(хч诶, хчБ);
         }, selectionAnimation.getValue(), hoverAnimation.getValue());
      }

      if (this.selectedWeaponTab == CosmeticsPanel.WeaponTab.KNIVES) {
         float inspectY = this.context.getGuiY() + (this.isDocked() ? 92.0F : 148.0F);
         this.drawControlBackground(
            gridX,
            inspectY,
            this.getGridWidth(),
            28.0F,
            8.0F,
            this.capturingInspectKey ? 1.0F : 0.0F,
            this.contains(mouseX, mouseY, gridX, inspectY, this.getGridWidth(), 28.0F) ? 1.0F : 0.0F
         );
         GuiRenderContext.drawText(SdfFonts.medium(), Localization.choose(хчЬ, хчУ), gridX + 10.0F, inspectY + 9.0F, 10, this.textColor);
         String keyLabel = this.capturingInspectKey ? Localization.choose(хчд, хчИ) : this.getInspectKeyLabel();
         GuiRenderContext.drawText(
            SdfFonts.medium(),
            keyLabel,
            gridX + this.getGridWidth() - 10.0F - GuiRenderContext.getTextWidth(SdfFonts.medium(), keyLabel, 10),
            inspectY + 9.0F,
            10,
            this.textColor
         );
      }
   }

   private float getSearchWidth() {
      return this.isDocked() ? this.getGridWidth() : Math.min(220.0F, Math.max(140.0F, this.context.getGuiWidth() - 580.0F));
   }

   public float getViewportHeight() {
      return this.getClipHeight();
   }

   private void saveConfig() {
      DimasikClient.getInstance().getManagers().getConfigs().getModules().save();
   }

   private float getCellX(float gridX, int itemIndex) {
      int filteredIndex = this.filteredIndices[itemIndex];
      return filteredIndex < 0 ? Float.NaN : gridX + (float)(filteredIndex % this.getColumnCount()) * (this.getCellWidth() + 14.0F);
   }

   private void renderWings(GuiGraphicsExtractor graphics, float gridX, float scroll) {
      this.wingPreviews.clear();
      this.modelPreviews.clear();
      WingVariant[] var4 = WingVariant.values();

      for (int var5 = 0; var5 < var4.length; var5++) {
         WingVariant var6 = var4[var5];
         float var7 = this.getCellX(gridX, var5);
         float var8 = this.getCellY(var5, scroll);
         if (this.isRowVisible(var8)) {
            boolean var9 = CosmeticSettings.areWingsEnabled()
               && !CosmeticSettings.isCatalogSelection(CosmeticCategory.WINGS)
               && CosmeticSettings.getSelectedWingVariant() == var6;
            float var10 = this.selectionProgress(this.wingAnimations, var6, var9);
            this.drawCellBackground(var7, var8, var9);
            this.wingPreviews
               .enqueue(
                  var6,
                  var7 + 12.0F,
                  var8 + 10.0F,
                  this.getPreviewWidth(),
                  this.getPreviewHeight(),
                  (0.76F + var10 * 0.24F) * this.context.getGuiAlpha() * this.appearAnimation.getValue() * this.context.getLayoutContentAlpha(0)
               );
            this.drawCellLabel(var6.getDisplayName(), var7, var8, var9);
         }
      }

      this.renderCatalogItems(gridX, scroll, CosmeticCategory.WINGS, var4.length);
      this.wingPreviews.extract(graphics, gridX, this.context.getGuiY() + this.getClipOffsetY(), this.getGridWidth(), this.getClipHeight());
      this.modelPreviews.extract(graphics, gridX, this.context.getGuiY() + this.getClipOffsetY(), this.getGridWidth(), this.getClipHeight());
   }

   private void drawWeaponPreview(WeaponModelVariant variant, boolean mace, float x, float y, float width, float height, float alpha) {
      if (!(alpha <= 0.001F)) {
         ItemStack stack = new ItemStack(mace ? Items.MACE : Items.DIAMOND_SWORD);
         stack.set(DataComponents.ITEM_MODEL, variant.getModelId());
         float previousOpacity = GuiRenderContext.getOpacity();
         GuiRenderContext.setOpacity(previousOpacity * alpha);

         try {
            GuiRenderContext.drawFittedItem(stack, x, y, width, height);
         } finally {
            GuiRenderContext.setOpacity(previousOpacity);
         }
      }
   }

   private String getInspectKeyLabel() {
      int keyCode = CosmeticSettings.getMeleeInspectKey();
      if (keyCode == -1) {
         return Localization.choose(хч3, хч衣);
      } else if (keyCode >= 0 && keyCode <= 7) {
         return "Mouse " + (keyCode + 1);
      } else {
         return switch (keyCode) {
            case 32 -> хчI;
            case 340 -> хчн;
            case 341 -> хчХ;
            case 342 -> хч0;
            case 344 -> хч_;
            case 345 -> хч1;
            case 346 -> хчу;
            default -> {
               String keyName = GLFW.glfwGetKeyName(keyCode, 0);
               yield keyName != null ? keyName.toUpperCase(Locale.ROOT) : (keyCode >= 290 && keyCode <= 314 ? "F" + (keyCode - 290 + 1) : "Key " + keyCode);
            }
         };
      }
   }

   private void renderScrollbar(float gridX, float scroll) {
      float contentHeight = this.getContentHeight() - (this.getClipOffsetY() - 106.0F);
      float viewportHeight = this.getClipHeight();
      if (!(contentHeight <= viewportHeight)) {
         float thumbHeight = Math.max(26.0F, viewportHeight * viewportHeight / contentHeight);
         float scrollProgress = Math.clamp(-scroll / (contentHeight - viewportHeight), 0.0F, 1.0F);
         float trackY = this.context.getGuiY() + this.getClipOffsetY();
         GuiRenderContext.drawRoundedRect(gridX + this.getGridWidth() + 6.0F, trackY, 2.0F, viewportHeight, 1.0F, this.outlineColor);
         GuiRenderContext.drawRoundedRect(
            gridX + this.getGridWidth() + 6.0F, trackY + (viewportHeight - thumbHeight) * scrollProgress, 2.0F, thumbHeight, 1.0F, this.scrollbarColor
         );
      }
   }

   private void renderMasks(GuiGraphicsExtractor graphics, float gridX, float scroll) {
      this.modelPreviews.clear();
      MaskVariant[] var4 = MaskVariant.values();

      for (int var5 = 0; var5 < var4.length; var5++) {
         MaskVariant var6 = var4[var5];
         float var7 = this.getCellX(gridX, var5);
         float var8 = this.getCellY(var5, scroll);
         if (this.isRowVisible(var8)) {
            boolean var9 = CosmeticSettings.areMasksEnabled()
               && !CosmeticSettings.isCatalogSelection(CosmeticCategory.MASKS)
               && CosmeticSettings.getMaskVariant() == var6;
            float var10 = this.selectionProgress(this.maskAnimations, var6, var9);
            this.drawCellBackground(var7, var8, var9);
            CosmeticModel var11 = MaskCubeModel.getModel();
            CosmeticDefinition var12 = new CosmeticDefinition(
               var6.name(),
               var6.getDisplayName(),
               CosmeticCategory.MASKS,
               1.0F,
               0.0F,
               0.0F,
               0.0F,
               var6.getTexture(),
               var11,
               null,
               CosmeticAttachment.HEAD,
               Map.of()
            );
            this.modelPreviews
               .enqueue(
                  var12.preview(),
                  var7 + 12.0F,
                  var8 + 10.0F,
                  this.getPreviewWidth(),
                  this.getPreviewHeight(),
                  (0.76F + var10 * 0.24F) * this.context.getGuiAlpha() * this.appearAnimation.getValue(),
                  false,
                  null,
                  0.0F,
                  new CosmeticPreviewStyle(15.0F, 205.0F, 1.0F, new CosmeticRenderOptions(), true, var12)
               );
            this.drawCellLabel(var6.getDisplayName(), var7, var8, var9);
         }
      }

      this.renderCatalogItems(gridX, scroll, CosmeticCategory.MASKS, var4.length);
      this.modelPreviews.extract(graphics, gridX, this.context.getGuiY() + this.getClipOffsetY(), this.getGridWidth(), this.getClipHeight());
   }

   public boolean charTyped(String text) {
      if (!this.searchFocused) {
         return false;
      } else {
         String prefix = this.searchSelectedAll ? "" : this.query;
         int remainingCodePoints = 64 - prefix.codePointCount(0, prefix.length());
         StringBuilder result = new StringBuilder(prefix);
         text.codePoints().filter(var0 -> !Character.isISOControl(var0)).limit((long)Math.max(0, remainingCodePoints)).forEach(result::appendCodePoint);
         this.setQuery(result.toString());
         this.searchSelectedAll = false;
         return true;
      }
   }

   private float getCellY(int itemIndex, float scroll) {
      int filteredIndex = this.filteredIndices[itemIndex];
      return filteredIndex < 0
         ? Float.NaN
         : this.context.getGuiY()
            + this.getGridTopOffset()
            + (float)(filteredIndex / this.getColumnCount()) * (this.getCellHeight() + this.getRowGap())
            + scroll
            + this.entranceOffset
            + this.context.getLayoutOffset(filteredIndex);
   }

   private static enum BodyPartTab {
      EARS("Ушки", CosmeticCategory.EARS),
      TAILS("Хвостики", CosmeticCategory.TAILS),
      PAWS("Лапки", CosmeticCategory.PAWS),
      STOCKINGS("Чулочки", CosmeticCategory.STOCKINGS),
      HEADS("Головы", CosmeticCategory.HEADS);

      private final String label;
      private final CosmeticCategory category;

      private BodyPartTab(String label, CosmeticCategory category) {
         this.label = label;
         this.category = category;
      }
   }

   private static enum Tab {
      HATS("Шляпы"),
      MASKS("Маски"),
      WINGS("Крылья"),
      BACKPACKS("Рюкзаки"),
      AURAS("Ауры"),
      PETS("Питомцы"),
      FURRY("Фурри"),
      ITEMS("Предметы");

      private final String label;

      private Tab(String label) {
         this.label = label;
      }
   }

   private static enum WeaponTab {
      SWORDS,
      KNIVES,
      MACE;
   }
}
