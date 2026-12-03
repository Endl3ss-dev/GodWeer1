package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerScoreEntry;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;

public final class AutoBotFarmModule extends Module {
   private final BooleanSetting repeatCycleSetting;
   private final ModeSetting Ез;
   private final ModeSetting botSetting;
   private final SliderSetting botIntervalSecondsSetting;
   private final Set<String> ЕШ;
   private BotSession 必;
   private BotServerJoinController field_417__JjNxb2XyJa4h74AW_12njhv3;
   private BotTaskContext botTaskContext;
   private BattlePassQuestRunner field_417__EK6giJ5uZyRDjjNd_oai8xh;
   private LocalPlayer т;
   private Object С;
   private Object д;
   private String лй;
   private String лЯ;
   private String лЦ;
   private int з7;
   private int зl;
   private int зо;
   private int зЪ;
   private boolean ПШ;
   private boolean ПР;
   private boolean Пз;
   private long хГ;
   private long хт;
   private long хА;
   private long хг;
   private AutoBotFarmModule.FarmPhase field_417__AutoBotFarmModule_JrcIHmlFAUgDpW3m_1htlzz9;
   private List<ItemStack> ЗВ;
   private ItemStack в;
   private int зй;
   private int зЯ;
   private int зЦ;
   private int з4;
   private int зя;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private static final String MODULE_NAME = new String("AutoBotFarm");
   private static final String MODULE_DESCRIPTION = new String("Выполняет БП ботами и передаёт награды");
   private static final String цэ = new String("Повторять цикл");
   private static final String ц2 = new String("Цель ромашек");
   private static final String ц6 = new String("150 ромашек");
   private static final String ц8 = new String("79 ромашек");
   private static final String цю = new String("Бот");
   private static final String цм = new String("Автоматически");
   private static final String ць = new String("Пауза между ботами (сек)");
   private static final float ци = 3.0F;
   private static final float це = 30.0F;
   private static final String цМ = new String("Включи AutoBotFarm с основного аккаунта на сервере");
   private static final String цч = new String("Номер грифа не найден в скорборде");
   private static final String цп = new String("Основной аккаунт сменил мир, подключение или управление");
   private static final String цЫ = new String("нет подключения");
   private static final long ц诶 = 300000L;
   private static final String цБ = new String("Истекло время входа бота");
   private static final String ц西 = new String("Подключение бота было заменено");
   private static final long цК = 1000L;
   private static final String ц弟 = new String("Автоматически");
   private static final String цО = new String("Автоматически");
   private static final String цВ = new String("Выбранный профиль бота недоступен");
   private static final String цЬ = new String("[^A-Za-z0-9_]");
   private static final String цУ = new String("Farm");
   private static final String цб = new String("AutoBotFarm");
   private static final String цС = new String("-");
   private static final String цд = new String("Не удалось создать подключение бота");
   private static final String цИ = new String("79 ромашек");
   private static final String ц9 = new String("79E");
   private static final String цк = new String("149E");
   private static final String ц3 = new String("Бот погиб во время задания");
   private static final long ц衣 = 300000L;
   private static final String цХ = new String("Бот не получил приветствие ReallyWorld");
   private static final String ц1 = new String("bp");
   private static final String цн = new String("kit start");
   private static final String ц_ = new String("bp");
   private static final long ц0 = 120000L;
   private static final String цу = new String("Бот не вошёл на гриф");
   private static final long цI = 20000L;
   private static final String цы = new String("Меню БП не открылось");
   private static final String цш = new String("79 ромашек");
   private static final long цц = 20000L;
   private static final String ЕЕЕ = new String("Бот не получил кит старт");
   private static final String ЕЕЗ = new String("eventshop");
   private static final String ЕЕН = new String("Задания БП остановились до завершения");
   private static final String ЕЕЩ = new String("79 ромашек");
   private static final long ЕЕа = 20000L;
   private static final String ЕЕс = new String("Награда не появилась в /eventshop");
   private static final long ЕЕх = 20000L;
   private static final String ЕЕ必 = new String("Сервер не подтвердил покупку награды");
   private static final String ЕЕП = new String("Получено несколько разных предметов; передача остановлена");
   private static final float ЕЕф = 24.0F;
   private static final long ЕЕл = 15000L;
   private static final long ЕЕД = 800L;
   private static final long ЕЕШ = 120000L;
   private static final String ЕЕР = new String("Основной игрок не подтвердил телепортацию");
   private static final double ЕЕз = 1.5;
   private static final long ЕЕр = 60000L;
   private static final String ЕЕГ = new String("Бот не подошёл к основному игроку");
   private static final String ЕЕт = new String("Награда изменилась до передачи");
   private static final String ЕЕА = new String("Награда смешалась с прежним стеком; передача остановлена");
   private static final long ЕЕг = 20000L;
   private static final String ЕЕЖ = new String("Передача не подтверждена обоими инвентарями; повторного выброса не будет");
   private static final String ЕЕЭ = new String("Автоматически");
   private static final long ЕЕЙ = 1000L;
   private static final String ЕЕФ = new String("Автоматически");
   private static final String ЕЕЮ = new String("Цикл завершён");
   private static final long ЕЕъ = 1000L;
   private static final String ЕЕЛ = new String("Автоматически");

   private static int б(List<ItemStack> var0, ItemStack var1) {
      return var0.stream().filter(var1xx -> п(var1xx, var1)).mapToInt(ItemStack::getCount).sum();
   }

   @Override
   public void onDisable() {
      this.РФ();
      this.field_417__AutoBotFarmModule_JrcIHmlFAUgDpW3m_1htlzz9 = AutoBotFarmModule.FarmPhase.OFF;
      this.С = this.д = null;
   }

   private void РР() {
      if (!BotWorldContexts.isBackgroundContext()) {
         if (!this.лЦ.isBlank()) {
            ChatMessages.show("AutoBotFarm: " + this.лЦ);
            this.лЦ = "";
            this.disable();
         } else if (MC.player != null && MC.level == this.д && MC.getConnection() == this.С && !BotWorldContexts.hasVisibleWorld()) {
            this.Р衣();
            if (this.field_417__AutoBotFarmModule_JrcIHmlFAUgDpW3m_1htlzz9 == AutoBotFarmModule.FarmPhase.NEXT) {
               if (this.必 != null) {
                  this.РФ();
               }

               if (System.currentTimeMillis() >= this.хГ) {
                  this.РЭ();
               }
            } else if (this.必 != null && !this.必.isClosed()) {
               if (!BotWorldQueries.isReady(this.必)) {
                  if (System.currentTimeMillis() - this.хт > 300000L) {
                     this.лЦ = цБ;
                  }
               } else if (BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().method_418__rpp1dTKyPPBFM5Qe_cvw0er(this.必.nickname()) != this.必) {
                  this.лЦ = ц西;
               } else {
                  try {
                     this.field_417__JjNxb2XyJa4h74AW_12njhv3.СК();
                     this.botTaskContext.runInContext(() -> {
                        this.т = MC.player;
                        BotContextOperations.setContainerViewSuppressed(true);
                        this.botTaskContext.tick();

                        for (String var2x : BotContextOperations.drainMessages(this.必)) {
                           this.field_417__JjNxb2XyJa4h74AW_12njhv3.method_34(this.必.nickname(), var2x);
                           this.botTaskContext.updateBalance(var2x);
                           if (this.field_417__EK6giJ5uZyRDjjNd_oai8xh != null) {
                              this.field_417__EK6giJ5uZyRDjjNd_oai8xh.Н(Component.literal(var2x));
                           }
                        }

                        this.зl++;
                        this.Рц();
                     });
                  } catch (RuntimeException var2) {
                     this.лЦ = var2.getMessage() == null ? var2.getClass().getSimpleName() : var2.getMessage();
                  }
               }
            } else {
               this.лЦ = "Бот отключился: " + (this.必 == null ? цЫ : BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().о(this.必.nickname()));
            }
         } else {
            this.лЦ = цп;
         }
      }
   }

   private void жу(boolean var1) {
      this.field_417__JjNxb2XyJa4h74AW_12njhv3.Г(this.必, this.з7, var1);
      this.б(AutoBotFarmModule.FarmPhase.JOIN);
   }

   private void б(AutoBotFarmModule.FarmPhase var1) {
      this.field_417__AutoBotFarmModule_JrcIHmlFAUgDpW3m_1htlzz9 = var1;
      this.зl = 0;
      this.хт = System.currentTimeMillis();
   }

   private void РЕ() {
      BotContextOperations.stopNavigation();
      if (this.repeatCycleSetting.getValue() && this.botSetting.is(ЕЕФ)) {
         this.хГ = System.currentTimeMillis() + this.botIntervalSecondsSetting.getValue().longValue() * 1000L;
         this.б(AutoBotFarmModule.FarmPhase.NEXT);
      } else {
         this.б(AutoBotFarmModule.FarmPhase.DONE);
         this.лЦ = ЕЕЮ;
      }
   }

   public AutoBotFarmModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.repeatCycleSetting = new BooleanSetting(цэ, true);
      this.Ез = new ModeSetting(ц2, new SettingOption(ц6), new SettingOption(ц8));
      this.botSetting = new ModeSetting(цю, new SettingOption(цм));
      this.botIntervalSecondsSetting = new SliderSetting(ць, 3.0F, 1.0F, 30.0F).withStep(1.0F);
      this.ЕШ = new HashSet<>();
      this.лй = "";
      this.лЯ = "";
      this.лЦ = "";
      this.field_417__AutoBotFarmModule_JrcIHmlFAUgDpW3m_1htlzz9 = AutoBotFarmModule.FarmPhase.OFF;
      this.ЗВ = List.of();
      this.в = ItemStack.EMPTY;
      this.зй = -1;
      this.playerTickEventListener = var1 -> this.РР();
      this.addSettings(new Setting[]{this.repeatCycleSetting, this.Ез, this.botSetting, this.botIntervalSecondsSetting});
   }

   private void Ра() {
      if (this.必 != null) {
         this.ПШ = true;
      }

      this.botSetting.selectByName(ЕЕЭ);
      this.б(AutoBotFarmModule.FarmPhase.NEXT);
      this.хГ = System.currentTimeMillis() + this.botIntervalSecondsSetting.getValue().longValue() * 1000L;
   }

   private void Р衣() {
      long var1 = System.currentTimeMillis();
      if (var1 - this.хг >= 1000L) {
         this.хг = var1;
         ArrayList var3 = new ArrayList();
         var3.add(new SettingOption(ц弟));
         BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks()
            .method_412__List_1wvunsu()
            .stream()
            .filter(var1x -> var1x.address().equalsIgnoreCase(this.лЯ))
            .map(BotSessionManager.SavedBot::nickname)
            .forEach(var1x -> var3.add(new SettingOption(var1x)));
         this.botSetting.replaceOptions(var3);
      }
   }

   private static int я(ItemStack var0) {
      LocalPlayer var1 = BotWorldContexts.getPrimaryPlayer();
      if (var1 == null) {
         return 0;
      } else {
         int var2 = 0;

         for (int var3 = 0; var3 < var1.getInventory().getContainerSize(); var3++) {
            ItemStack var4 = var1.getInventory().getItem(var3);
            if (п(var4, var0)) {
               var2 += var4.getCount();
            }
         }

         return var2;
      }
   }

   private void Рц() {
      if (MC.player.isDeadOrDying()) {
         this.лЦ = ц3;
      } else {
         switch (this.field_417__AutoBotFarmModule_JrcIHmlFAUgDpW3m_1htlzz9) {
            case CONNECT:
               if (!BotContextOperations.isAuthenticated(this.必)) {
                  this.ч(300000L, цХ);
                  return;
               }

               if (мБ() == this.з7) {
                  BotTaskContext.sendCommand(ц1);
                  this.б(AutoBotFarmModule.FarmPhase.PROBE);
               } else {
                  this.жу(true);
               }
               break;
            case JOIN:
               if (!this.field_417__JjNxb2XyJa4h74AW_12njhv3.й(this.必.nickname()) && мБ() == this.з7 && this.зl > 40) {
                  MC.player.closeContainer();
                  BotTaskContext.sendCommand(this.ПР ? цн : ц_);
                  this.б(this.ПР ? AutoBotFarmModule.FarmPhase.KIT : AutoBotFarmModule.FarmPhase.PROBE);
               } else {
                  this.ч(120000L, цу);
               }
               break;
            case PROBE:
               if (this.зl < 10 || MC.player.containerMenu == MC.player.inventoryMenu) {
                  this.ч(20000L, цы);
                  return;
               }

               if (MC.player.containerMenu.slots.stream().noneMatch(var0 -> var0.container != MC.player.getInventory() && var0.getItem().is(Items.SUNFLOWER))) {
                  return;
               }

               BattlePassQuestRunner.QuestAvailability var11 = this.field_417__EK6giJ5uZyRDjjNd_oai8xh
                  .method_419__EK6giJ5uZyRDjjNd_rqfer9NZoLSIauXg_obg06u(MC.player.containerMenu, this.Ез.is(цш) ? 79 : 149);
               MC.player.closeContainer();
               if (!var11.suitable()) {
                  ChatMessages.show("AutoBotFarm: у " + this.必.nickname() + " нет подходящей пары заданий");
                  this.Ра();
                  return;
               }

               this.ПР = true;
               this.жу(false);
               break;
            case KIT:
               if (this.зl >= 20 && this.field_417__EK6giJ5uZyRDjjNd_oai8xh.Ю5()) {
                  this.field_417__EK6giJ5uZyRDjjNd_oai8xh.Я(true);
                  this.б(AutoBotFarmModule.FarmPhase.QUESTS);
               } else {
                  this.ч(20000L, ЕЕЕ);
               }
               break;
            case QUESTS:
               this.field_417__EK6giJ5uZyRDjjNd_oai8xh.Юш();
               if (!this.field_417__EK6giJ5uZyRDjjNd_oai8xh.method_42e_445__boolean()) {
                  if (this.field_417__EK6giJ5uZyRDjjNd_oai8xh.method_419__EK6giJ5uZyRDjjNd_oAaS896r5r8E933o_491l2o()
                     == BattlePassQuestRunner.RunState.COMPLETED) {
                     MC.player.closeContainer();
                     BotTaskContext.sendCommand(ЕЕЗ);
                     this.б(AutoBotFarmModule.FarmPhase.SHOP);
                  } else {
                     this.лЦ = ЕЕН;
                  }
               }
               break;
            case SHOP:
               AbstractContainerMenu var10 = MC.player.containerMenu;
               int var15 = ReallyWorldText.menuActionSlot(this.Ез.is(ЕЕЩ) ? 79 : 150);
               if (this.зl < 10 || var10 == MC.player.inventoryMenu || var15 >= var10.slots.size() || var10.getSlot(var15).getItem().isEmpty()) {
                  this.ч(20000L, ЕЕс);
                  return;
               }

               this.ЗВ = жь();
               MC.gameMode.handleContainerInput(var10.containerId, var15, 0, ContainerInput.PICKUP, MC.player);
               MC.player.closeContainer();
               this.б(AutoBotFarmModule.FarmPhase.PURCHASE);
               break;
            case PURCHASE:
               if (this.зl < 5) {
                  return;
               }

               List<ItemStack> var9 = жь();
               ArrayList<Integer> var14 = new ArrayList<>();

               for (int var3 = 0; var3 < 36; var3++) {
                  ItemStack var16 = var9.get(var3);
                  if (!var16.isEmpty()) {
                     int var5 = б(var9, var16) - б(this.ЗВ, var16);
                     if (var5 > 0 && var14.stream().noneMatch(var2x -> п(var9.get(var2x), var16))) {
                        var14.add(var3);
                     }
                  }
               }

               if (var14.size() == 1) {
                  this.зй = var14.getFirst();
                  this.в = var9.get(this.зй).copy();
                  this.зЯ = б(var9, this.в) - б(this.ЗВ, this.в);
                  MC.player.closeContainer();
                  this.хА = 0L;
                  this.Пз = false;
                  this.б(AutoBotFarmModule.FarmPhase.TPA);
               } else {
                  this.ч(20000L, var14.isEmpty() ? ЕЕ必 : ЕЕП);
               }
               break;
            case TPA:
               AbstractClientPlayer var8 = MC.level
                  .players()
                  .stream()
                  .filter(var1x -> var1x.getGameProfile().name().equalsIgnoreCase(this.лй))
                  .findFirst()
                  .orElse(null);
               if (var8 != null && MC.player.distanceTo(var8) < 24.0F) {
                  this.б(AutoBotFarmModule.FarmPhase.APPROACH);
                  return;
               }

               long var13 = System.currentTimeMillis();
               if (var13 - this.хА >= 15000L) {
                  BotTaskContext.sendCommand("tpa " + this.лй);
                  this.хА = var13;
                  this.Пз = false;
               } else if (!this.Пз && var13 - this.хА >= 800L) {
                  ClientPacketListener var4 = BotWorldContexts.getPrimaryConnection();
                  if (var4 != null) {
                     var4.sendCommand("tpaccept " + this.必.nickname());
                     this.Пз = true;
                  }
               }

               this.ч(120000L, ЕЕР);
               break;
            case APPROACH:
               AbstractClientPlayer var7 = MC.level
                  .players()
                  .stream()
                  .filter(var1x -> var1x.getGameProfile().name().equalsIgnoreCase(this.лй))
                  .findFirst()
                  .orElse(null);
               if (var7 == null) {
                  this.б(AutoBotFarmModule.FarmPhase.TPA);
                  return;
               }

               if (MC.player.distanceTo(var7) > 2.0F) {
                  BotContextOperations.comeWithin(var7.blockPosition(), 1.5);
                  this.ч(60000L, ЕЕГ);
                  return;
               }

               BotContextOperations.stopNavigation();
               Vec2 var12 = BotTaskContext.rotationsTo(var7.getEyePosition());
               BotTaskContext.setRotation(var12);
               if (this.зl < 5) {
                  return;
               }

               if (this.зй < 0 || !п(MC.player.getInventory().getItem(this.зй), this.в)) {
                  this.лЦ = ЕЕт;
                  return;
               }

               this.з4 = б(жь(), this.в);
               this.зЦ = я(this.в);
               this.зя = 0;
               this.б(AutoBotFarmModule.FarmPhase.DROP);
               break;
            case DROP:
               if (MC.player.containerMenu != MC.player.inventoryMenu) {
                  MC.player.closeContainer();
               }

               int var6 = this.зй < 9 ? this.зй + 36 : this.зй;
               if (this.зl == 1) {
                  if (this.зЯ != MC.player.getInventory().getItem(this.зй).getCount()) {
                     this.лЦ = ЕЕА;
                     return;
                  }

                  MC.gameMode.handleContainerInput(0, var6, 1, ContainerInput.THROW, MC.player);
                  this.б(AutoBotFarmModule.FarmPhase.CONFIRM);
               }
               break;
            case CONFIRM:
               int var1 = б(жь(), this.в);
               int var2 = я(this.в) - this.зЦ;
               if (this.з4 - var1 >= this.зЯ && var2 >= this.зЯ) {
                  if (++this.зя >= 3) {
                     this.зо++;
                     ChatMessages.show("AutoBotFarm: награда передана, циклов " + this.зо);
                     this.РЕ();
                  }
               } else {
                  this.зя = 0;
               }

               this.ч(20000L, ЕЕЖ);
         }
      }
   }

   private void РЭ() {
      this.РФ();
      BotSessionManager var1 = BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks();
      String var2 = this.botSetting.getSelectedOption().getName();
      BotSessionManager.SavedBot var3 = var1.method_412__List_1wvunsu()
         .stream()
         .filter(var1x -> var1x.address().equalsIgnoreCase(this.лЯ))
         .filter(var2xx -> var2.equals(ЕЕЛ) ? !this.ЕШ.contains(var2xx.nickname().toLowerCase(Locale.ROOT)) : var2.equals(var2xx.nickname()))
         .findFirst()
         .orElse(null);
      String var4;
      if (var3 == null) {
         if (!var2.equals(цО)) {
            this.лЦ = цВ;
            return;
         }

         do {
            String var5 = "_" + ++this.зЪ;
            String var6 = this.лй.replaceAll(цЬ, "");
            if (var6.isEmpty()) {
               var6 = цУ;
            }

            var4 = var6.substring(0, Math.min(var6.length(), 16 - var5.length())) + var5;
         } while (
            var1.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var4) != null
               || var1.method_412__List_1wvunsu().stream().map(BotSessionManager.SavedBot::nickname).toList().contains(var4)
         );

         var1.К(null, var4, this.лЯ, null, цб, UUID.randomUUID().toString().replace(цС, "").substring(0, 16), true);
      } else {
         var4 = var3.nickname();
      }

      this.ЕШ.add(var4.toLowerCase(Locale.ROOT));
      this.必 = var1.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var4);
      this.ПШ = this.必 == null || this.必.isClosed();
      if (this.ПШ) {
         BotContextOperations.createManagedBot(var1, var4, this.лЯ);
         this.必 = var1.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var4);
      }

      if (this.必 == null) {
         this.лЦ = цд;
      } else {
         var1.нФ(var4);
         BotContextOperations.register(this.必);
         this.botTaskContext = new BotTaskContext(this.必);
         this.field_417__EK6giJ5uZyRDjjNd_oai8xh = new BattlePassQuestRunner();
         this.field_417__EK6giJ5uZyRDjjNd_oai8xh.н(var4);
         this.field_417__EK6giJ5uZyRDjjNd_oai8xh.Г(true);
         this.field_417__EK6giJ5uZyRDjjNd_oai8xh.О(this.Ез.is(цИ) ? ц9 : цк);
         this.ПР = false;
         this.в = ItemStack.EMPTY;
         this.зй = -1;
         this.б(AutoBotFarmModule.FarmPhase.CONNECT);
      }
   }

   public String ч9() {
      return this.必 == null ? "" : this.必.nickname();
   }

   private static List<ItemStack> жь() {
      ArrayList var0 = new ArrayList();

      for (int var1 = 0; var1 < 36; var1++) {
         var0.add(MC.player.getInventory().getItem(var1).copy());
      }

      return var0;
   }

   private void ч(long var1, String var3) {
      if (System.currentTimeMillis() - this.хт > var1) {
         this.лЦ = var3;
      }
   }

   public int мИ() {
      return this.зо;
   }

   private void РФ() {
      if (this.field_417__JjNxb2XyJa4h74AW_12njhv3 != null) {
         this.field_417__JjNxb2XyJa4h74AW_12njhv3.СЪ();
      }

      if (this.必 != null) {
         if (!this.必.isClosed()) {
            BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().нФ(this.必.nickname());
         }

         if (this.botTaskContext != null) {
            this.botTaskContext.runInContext(() -> {
               if (this.field_417__EK6giJ5uZyRDjjNd_oai8xh != null) {
                  this.field_417__EK6giJ5uZyRDjjNd_oai8xh.Я(false);
                  this.field_417__EK6giJ5uZyRDjjNd_oai8xh.Й(MC.player);
               }

               BotContextOperations.stopNavigation();
               MC.player.closeContainer();
               BotContextOperations.setContainerViewSuppressed(false);
            });
         }

         if (this.field_417__EK6giJ5uZyRDjjNd_oai8xh != null) {
            this.field_417__EK6giJ5uZyRDjjNd_oai8xh.Ю必();
            if (this.т != null) {
               this.field_417__EK6giJ5uZyRDjjNd_oai8xh.Й(this.т);
            }
         }

         if (this.botTaskContext != null) {
            this.botTaskContext.clearScheduled();
         }

         BotContextOperations.unregister(this.必);
         if (this.ПШ && !this.必.isClosed()) {
            BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().нЗ(this.必.nickname());
         }

         this.必 = null;
         this.botTaskContext = null;
         this.field_417__EK6giJ5uZyRDjjNd_oai8xh = null;
         this.т = null;
         this.ПШ = false;
      }
   }

   private static int мБ() {
      if (MC.level == null) {
         return -1;
      } else {
         Scoreboard var0 = MC.level.getScoreboard();
         StringBuilder var1 = new StringBuilder();

         for (Objective var3 : var0.getObjectives()) {
            var1.append(' ').append(var3.getDisplayName().getString());

            for (PlayerScoreEntry var5 : var0.listPlayerScores(var3)) {
               var1.append(' ').append(var5.owner());
               if (var5.display() != null) {
                  var1.append(' ').append(var5.display().getString());
               }
            }
         }

         for (PlayerTeam var7 : var0.getPlayerTeams()) {
            var1.append(' ').append(var7.getPlayerPrefix().getString()).append(var7.getPlayerSuffix().getString());
         }

         return ReallyWorldText.griefNumber(var1.toString());
      }
   }

   @Override
   public void onEnable() {
      this.field_417__JjNxb2XyJa4h74AW_12njhv3 = new BotServerJoinController(BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks());
      this.лЦ = "";
      this.ЕШ.clear();
      this.зо = this.зЪ = 0;
      this.必 = null;
      this.botTaskContext = null;
      this.field_417__EK6giJ5uZyRDjjNd_oai8xh = null;
      if (MC.player != null && MC.level != null && MC.getConnection() != null && MC.getCurrentServer() != null && !BotWorldContexts.hasVisibleWorld()) {
         this.лй = MC.player.getGameProfile().name();
         this.лЯ = MC.getCurrentServer().ip;
         this.С = MC.getConnection();
         this.д = MC.level;
         this.з7 = мБ();
         if (this.з7 < 1) {
            this.лЦ = цч;
         } else {
            this.хГ = 0L;
            this.б(AutoBotFarmModule.FarmPhase.NEXT);
         }
      } else {
         this.лЦ = цМ;
      }
   }

   private static boolean п(ItemStack var0, ItemStack var1) {
      return !var0.isEmpty()
         && !var1.isEmpty()
         && var0.getItem() == var1.getItem()
         && Objects.equals(var0.get(DataComponents.ITEM_MODEL), var1.get(DataComponents.ITEM_MODEL))
         && Objects.equals(var0.get(DataComponents.CUSTOM_MODEL_DATA), var1.get(DataComponents.CUSTOM_MODEL_DATA))
         && Objects.equals(var0.get(DataComponents.PROFILE), var1.get(DataComponents.PROFILE));
   }

   public String чО() {
      return this.field_417__AutoBotFarmModule_JrcIHmlFAUgDpW3m_1htlzz9.фн;
   }

   private static enum FarmPhase {
      OFF("Выключен"),
      NEXT("Следующий бот"),
      CONNECT("Вход"),
      JOIN("Выбор грифа"),
      PROBE("Проверка заданий"),
      KIT("Кит старт"),
      QUESTS("Задания БП"),
      SHOP("Покупка награды"),
      PURCHASE("Подтверждение покупки"),
      TPA("Телепортация"),
      APPROACH("Передача награды"),
      DROP("Передача награды"),
      CONFIRM("Подтверждение передачи"),
      DONE("Завершено");

      final String фн;

      private FarmPhase(String var3) {
         this.фн = var3;
      }
   }
}
