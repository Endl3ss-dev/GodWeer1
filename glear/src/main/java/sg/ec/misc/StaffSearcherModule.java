package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Queue;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.util.StringUtil;
import org.joml.Matrix4f;

public final class StaffSearcherModule extends Module {
   private static final String MODULE_NAME = new String("StaffSearcher");
   private static final long сМ = 2500L;
   private static final String MODULE_DESCRIPTION = new String("Ищет скрытый персонал ReallyWorld");
   private static final String аФц = new String("\\s+");
   private final Queue<String> 必 = new ArrayDeque<>();
   private final Set<String> Ес = new LinkedHashSet<>();
   private final EventListener<PlayerTickEvent> playerTickEventListener = this::method_33_44c;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener = this::method_33_425;
   private final EventListener<HudRenderEvent> hudRenderEventListener = this::щ;
   private String лх;
   private String л必;
   private long сч;
   private long сп;
   private int Ра;
   private boolean 必7;
   private BotSession х;
   private boolean 必l;
   private static final String аЮЕ = new String(" ");
   private static final String аЮЗ = new String("добавлять можно только онлайн игроков.");
   private static final long аФш = 2500L;
   private static final String аЮН = new String("Завершение поиска...");
   private static final String аЮЩ = new String("Пауза перед следующей проверкой");
   private static final String аЮа = new String("Подготовка следующей проверки...");
   private static final String аЮШ = new String(", ");
   private static final String аЮР = new String("mantastyle");
   private static final String аЮз = new String("SaskelzNaruto");
   private static final float аЮс = 12.0F;
   private static final float аЮх = 8.0F;
   private static final float аЮ必 = 0.12F;
   private static final float аЮП = 3.0F;
   private static final double аЮф = 245.0;
   private static final long аЮл = 4300L;
   private static final long аЮД = 4601L;
   private static final String аЮр = new String("bifaf");
   private static final String аЮГ = new String("NebesniyDemon_");
   private static final String аЮт = new String("dersurt");
   private static final String аЮА = new String("cnic");
   private static final String аЮг = new String("essq");
   private static final String аЮЖ = new String("Savelka2001");
   private static final String аЮЭ = new String("Roronoa_King");
   private static final String аЮЙ = new String("galagrammax");
   private static final String аЮФ = new String("wixxnesRW");
   private static final String аЮЮ = new String("meowikis");
   private static final String аЮъ = new String("Regalia");
   private static final String аЮЛ = new String("_qwersii_");
   private static final String аЮO = new String("VexedUSSS");
   private static final String аЮТ = new String("SpidiBoost");
   private static final String аЮЧ = new String("laurenxshe");
   private static final String аЮв = new String("ML_Pelmen");
   private static final String аЮж = new String("maviushka");
   private static final String аЮщ = new String("Mist1kMan");
   private static final String аЮ7 = new String("Lardi");
   private static final String аЮl = new String("dert_kibbert");
   private static final String аЮо = new String("palpemambo");
   private static final String аЮЪ = new String("JlyHHoE_3aTMeHue");
   private static final String аЮй = new String("oplintika");
   private static final String аЮЯ = new String("timrtp");
   private static final String аЮЦ = new String("MineFix909");
   private static final String аЮ4 = new String("tachenok");
   private static final String аЮя = new String("xXxCaXaPoKxXx");
   private static final String аЮ5 = new String("TTapaHoya");
   private static final String аЮэ = new String("twink_Aldik1207");
   private static final String аЮ2 = new String("Boss_kPOC");
   private static final String аЮ6 = new String("thecokieboiyt");
   private static final String аЮ8 = new String("cBeTuk");
   private static final String аЮю = new String("Ne0n0vaa");
   private static final String аЮм = new String("POPSTAR03");
   private static final String аЮь = new String("Zloy__banan4ik");
   private static final String аЮи = new String("_Denely_");
   private static final String аЮе = new String("JuliaSwettie");
   private static final String аЮМ = new String("Zlyka_HiFis");
   private static final String аЮч = new String("DarklnessRw");
   private static final String аЮп = new String("Barrabulka");
   private static final String аЮЫ = new String("vmbill");
   private static final String аЮ诶 = new String("_Pon41k_");
   private static final String аЮБ = new String("ncuxocul");
   private static final String аЮ西 = new String("xTheMovement");
   private static final String аЮК = new String("4el0ve4ek23520");
   private static final String аЮ弟 = new String("KionaRW");
   private static final String аЮО = new String("MelissAZeRo_");
   private static final String аЮВ = new String("Alles_Fur_Dich");
   private static final String аЮЬ = new String("Silently");
   private static final String аЮУ = new String("skam_skamom");
   private static final String аЮб = new String("DiraMan");
   private static final String аЮС = new String("NeLimee_RW");
   private static final String аЮд = new String("_MrNozy39_");
   private static final String аЮИ = new String("dashutka123");
   private static final String аЮ9 = new String("Petruco890");
   private static final String аЮк = new String("Misantro");
   private static final String аЮ3 = new String("Dead_Insidi4ik");
   private static final String аЮ衣 = new String("xProblemAxq");
   private static final String аЮХ = new String("lop1k_");
   private static final String аЮ1 = new String("QuexL");
   private static final String аЮн = new String("SheWantslt");
   private static final String аЮ_ = new String("bybJl1k");
   private static final String аЮ0 = new String("FlameRW");
   private static final String аЮу = new String("MrMegaRW");
   private static final String аЮI = new String("REMEMBERYOU");
   private static final String аЮы = new String("Xarizma17");
   private static final String аЮш = new String("6ubaa");
   private static final String аЮц = new String("NoGletcherGang");
   private static final String аъЕ = new String("Zwiex");
   private static final String аъЗ = new String("Flower_lll");
   private static final String аъН = new String("hotwheels");
   private static final String аъЩ = new String("pmi");
   private static final String[] Ж = new String[]{
      аЮР,
      аЮз,
      аЮр,
      аЮГ,
      аЮт,
      аЮА,
      аЮг,
      аЮЖ,
      аЮЭ,
      аЮЙ,
      аЮФ,
      аЮЮ,
      аЮъ,
      аЮЛ,
      аЮO,
      аЮТ,
      аЮЧ,
      аЮв,
      аЮж,
      аЮщ,
      аЮ7,
      аЮl,
      аЮо,
      аЮЪ,
      аЮй,
      аЮЯ,
      аЮЦ,
      аЮ4,
      аЮя,
      аЮ5,
      аЮэ,
      аЮ2,
      аЮ6,
      аЮ8,
      аЮю,
      аЮм,
      аЮь,
      аЮи,
      аЮе,
      аЮМ,
      аЮч,
      аЮп,
      аЮЫ,
      аЮ诶,
      аЮБ,
      аЮ西,
      аЮК,
      аЮ弟,
      аЮО,
      аЮВ,
      аЮЬ,
      аЮУ,
      аЮб,
      аЮС,
      аЮд,
      аЮИ,
      аЮ9,
      аЮк,
      аЮ3,
      аЮ衣,
      аЮХ,
      аЮ1,
      аЮн,
      аЮ_,
      аЮ0,
      аЮу,
      аЮI,
      аЮы,
      аЮш,
      аЮц,
      аъЕ,
      аъЗ,
      аъН,
      аъЩ
   };
   private static final NicknamePool З = new NicknamePool(List.of(Ж));
   private static final Set<String> Еа = Collections.synchronizedSet(new LinkedHashSet<>());

   public static Set<String> method_43d__Set_i9etj6() {
      synchronized (Еа) {
         return Set.copyOf(Еа);
      }
   }

   private void method_33_425(PacketReceiveEvent var1) {
      if (this.х == null
         && !BotWorldContexts.isBackgroundContext()
         && !BotWorldContexts.isIsolatedScreenContext()
         && var1.getPacket() instanceof ClientboundSystemChatPacket var2
         && this.лх != null
         && this.method_33_419(var2.content().getString())) {
         var1.setCancelled(true);
      }
   }

   private void Ъе() {
      if (this.х != null) {
         З.discard(this);
      }

      this.лх = null;
      this.л必 = null;
      this.Ра++;
      long var1 = ThreadLocalRandom.current().nextLong(4300L, 4601L);
      this.сч = System.currentTimeMillis() + var1;
   }

   private void щ(HudRenderEvent var1) {
      if (MC.player != null && MC.level != null && MC.getWindow() != null) {
         String var2;
         if (this.лх != null) {
            var2 = "Ожидание ответа: " + this.лх;
         } else if (this.必.isEmpty()) {
            var2 = аЮН;
         } else if (System.currentTimeMillis() < this.сч) {
            var2 = аЮЩ;
         } else {
            var2 = аЮа;
         }

         String var3 = "StaffSearcher  " + (this.Ра + (this.лх == null ? 0 : 1)) + "/" + Ж.length + "  ·  " + var2 + "  ·  найдено: " + this.Ес.size();
         byte var4 = 14;
         float var5 = SdfFonts.medium().getRenderer().getWidth(var3, (float)var4, 0.0F);
         float var6 = GuiRenderContext.getCapHeight(SdfFonts.medium(), (float)var4);
         float var7 = 12.0F;
         float var8 = 8.0F;
         float var9 = var5 + var7 * 2.0F;
         float var10 = var6 + var8 * 2.0F;
         float var11 = ((float)MC.getWindow().getScreenWidth() - var9) / 2.0F;
         float var12 = (float)MC.getWindow().getScreenHeight() * 0.12F;
         float var13 = GuiRenderContext.getTextCenteredY(SdfFonts.medium(), var3, var12 + var10 / 3.0F, (float)var4);
         GuiRenderContext.setMatrix(new Matrix4f());
         GuiDrawing.beginBatch(SdfFonts.medium());

         try {
            GuiDrawing.drawText(SdfFonts.medium(), var3, var11 + var7, var13, var4, ColorUtils.packArgb(235, 240, 250, 245.0));
         } finally {
            GuiDrawing.endBatch(SdfFonts.medium());
         }
      }
   }

   private void Ъа() {
      if (this.Ес.isEmpty()) {
         ChatMessages.show("Поиск стаффа завершён: новых игроков не найдено (" + this.Ра + "/" + Ж.length + ")");
      } else {
         ChatMessages.show("Поиск стаффа завершён, найдено: " + String.join(аЮШ, this.Ес));
      }

      this.ЪЦ();
   }

   private boolean method_33_419(String var1) {
      if (this.лх != null && this.л必 != null) {
         String var2 = StringUtil.stripColor(var1);
         if (var2 == null) {
            return false;
         } else {
            String var3 = var2.toLowerCase(Locale.ROOT).replaceAll(аФц, аЮЕ).trim();
            if (var3.contains("игрок " + this.лх.toLowerCase(Locale.ROOT) + " не онлайн.") && var3.contains(аЮЗ)) {
               String var5 = this.лх;
               this.Ес.removeIf(var5::equalsIgnoreCase);
               Еа.removeIf(var5::equalsIgnoreCase);
               DimasikClient.getInstance().getManagers().getStaffNames().removeIf(var5::equalsIgnoreCase);
               this.Ъе();
               return true;
            } else if (var3.contains("no region could be found with the name of '" + this.л必 + "'.")) {
               this.Ес.add(this.лх);
               Еа.add(this.лх);
               StaffNameRegistry var4 = DimasikClient.getInstance().getManagers().getStaffNames();
               if (!var4.containsIgnoreCase(this.лх)) {
                  var4.add(this.лх);
               }

               this.Ъе();
               return true;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private void ЪЦ() {
      if (this.х == null) {
         this.disable();
      } else {
         this.ЪЫ();
      }
   }

   private void method_33_44c(PlayerTickEvent var1) {
      if (!BotWorldContexts.isBackgroundContext()
         && !BotWorldContexts.isIsolatedScreenContext()
         && (this.х != null || MC.player != null && MC.level != null && MC.getConnection() != null)) {
         if (this.х != null && !this.х.isInPlay()) {
            this.ЪЫ();
         } else {
            long var2 = System.currentTimeMillis();
            if (this.лх != null) {
               if (var2 >= this.сп) {
                  this.Ъе();
               }
            } else if (var2 >= this.сч) {
               if (this.х == null && this.必.isEmpty()) {
                  this.Ъа();
               } else {
                  this.лх = this.х == null ? this.必.poll() : З.acquire(this);
                  if (this.лх != null) {
                     String var4 = this.Хн();
                     this.сп = var2 + 2500L;
                     if (this.х == null) {
                        MC.getConnection().sendCommand(var4);
                     } else if (!this.х.chat("/" + var4)) {
                        this.ЪЫ();
                     }
                  }
               }
            }
         }
      }
   }

   private String Хн() {
      ThreadLocalRandom var1 = ThreadLocalRandom.current();
      int var2 = var1.nextInt(10, 16);
      StringBuilder var3 = new StringBuilder(var2);

      for (int var4 = 0; var4 < var2; var4++) {
         var3.append((char)(97 + var1.nextInt(26)));
      }

      this.л必 = var3.toString();
      return "rg addowner " + this.л必 + " " + this.лх;
   }

   @Override
   public void onEnable() {
      this.必.clear();
      this.Ес.clear();
      if (this.х == null) {
         Collections.addAll(this.必, Ж);
      }

      ArrayList var1 = new ArrayList<>(this.必);
      Collections.shuffle(var1, (Random)ThreadLocalRandom.current());
      this.必.clear();
      this.必.addAll(var1);
      if (this.х == null) {
         Еа.clear();
      }

      this.Ра = 0;
      this.лх = null;
      this.л必 = null;
      this.сч = System.currentTimeMillis();
      this.сп = 0L;
      this.必7 = false;
      super.onEnable();
   }

   @Override
   public void onDisable() {
      this.必.clear();
      this.лх = null;
      this.л必 = null;
      super.onDisable();
   }

   public StaffSearcherModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
   }

   public boolean method_33_44e(String var1) {
      return this.必l && this.method_33_419(var1);
   }

   public void method_39(BotSession var1) {
      this.х = var1;
      this.必l = true;
      this.onEnable();
      З.register(this);
   }

   public void ЪЫ() {
      this.必l = false;
      З.unregister(this);
      this.必.clear();
      this.лх = null;
      this.л必 = null;
   }

   public boolean чЮ() {
      return this.必l;
   }

   public void Ъl() {
      if (this.必l) {
         this.method_33_44c(null);
      }
   }
}
