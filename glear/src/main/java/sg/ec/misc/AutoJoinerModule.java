package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.util.StringUtil;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerScoreEntry;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;

public class AutoJoinerModule extends Module {
   private static final String ДЗ = "выбор сервера";
   private static final String ДН = null;
   private static final String ДЩ = null;
   private static final String MODULE_NAME = new String("AutoJoiner");
   private static final String MODULE_DESCRIPTION = new String("Авто заход на гриф RW");
   private static final String ЕГщ = new String("Гриф 1.21.11");
   private final SliderSetting Щ7 = new SliderSetting(ЕГщ, 1.0F, 1.0F, 88.0F).withStep(1.0F);
   private final SliderSetting speedSetting;
   private final ElapsedTimer ж;
   private final ElapsedTimer щ;
   private boolean ПХ;
   private boolean П1;
   private boolean Пн;
   private boolean П_;
   private AutoJoinerModule.ServerNetwork field_417__AutoJoinerModule_do0w6i6ZQSvuVEo3_tco7fg;
   private AutoJoinerModule.HolyWorldTarget holyTarget;
   private AutoJoinerModule.JoinPhase field_417__AutoJoinerModule_mJ1AOdeeo9y0DJV0_1km019e;
   private int рЫ;
   private ContainerScreen field_417__ContainerScreen_17s2qb2;
   private ClientLevel п;
   private ClientLevel Ы;
   private boolean П0;
   private boolean Пу;
   private ClientLevel 诶;
   private long хч;
   private long хп;
   private volatile int р诶;
   private volatile boolean ПI;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private static final String ЕГl = new String("Скорость");
   private static final String ЕГя = new String("выбор сервера");
   private static final String ЕГ5 = new String("гриф выживание (1.21.11)");
   private static final float ЕГ7 = 88.0F;
   private static final String ЕГэ = new String("hub");
   private static final float ЕГо = 3.0F;
   private static final float ЕГЪ = 20.0F;
   private static final long ЕГй = 1000L;
   private static final long ЕГЯ = 400L;
   private static final long ЕГЦ = 100L;
   private static final long ЕГ4 = 100L;
   private static final String ЕГ2 = new String("hub");
   private static final String ЕГ6 = new String("лайт");
   private static final String ЕГ8 = new String("light");
   private static final String ЕГю = new String("анарх");
   private static final String ЕГм = new String("anarch");
   private static final String ЕГь = new String("выбор сервера");
   private static final String ЕГи = new String("выбор мира грифа");
   private static final String ЕГе = new String("гриф выживание (1.21.11)");
   private static final String ЕГМ = new String("\\n");
   private static final String ЕГч = new String(" ");
   private static final String ЕГп = new String("не удалось подключиться к серверу newgrief-");
   private static final String ЕГЫ = new String("не удалось подключиться к серверу grief-");
   private static final String ЕГ诶 = new String("большой поток игроков");
   private static final String ЕГБ = new String("сервер переполнен");
   private static final String ЕГ西 = new String("reallyworld");
   private static final String ЕГК = new String("подождите несколько секунд");
   private static final String ЕГ弟 = new String("подключением");
   private static final String ЕГЬ = new String("Ошибка при заходе на гриф. Ошибка: большой поток.");
   private static final String ЕГУ = new String("AutoJoiner");
   private static final String ЕГб = new String("Ошибка при заходе на гриф. Ошибка: сервер переполнен.");
   private static final long ЕГО = 3000L;
   private static final long ЕГВ = 100L;
   private static final String ЕГС = new String("AutoJoiner");
   private static final String ЕГд = new String("выбор мира грифа");
   private static final String ЕГИ = new String("(?i)гриф\\s*#\\s*(\\d+)");
   private static final String ЕГ9 = new String("(?:#|№)\\s*(\\d+)");
   private static final String ЕГк = new String("(?<!\\d)1[.,]16(?!\\d)");
   private static final Pattern field_33 = Pattern.compile(ЕГИ);
   private static final Pattern 衣 = Pattern.compile(ЕГ9);
   private static final Pattern Х = Pattern.compile(ЕГк);

   public boolean С(int var1) {
      SliderSetting var2 = this.Щ7;
      if (!((float)var1 < var2.getMinimum()) && !((float)var1 > var2.getMaximum())) {
         var2.setValue((float)var1);
         this.field_417__AutoJoinerModule_do0w6i6ZQSvuVEo3_tco7fg = AutoJoinerModule.ServerNetwork.REALLY_WORLD;
         this.holyTarget = null;
         this.field_417__AutoJoinerModule_mJ1AOdeeo9y0DJV0_1km019e = AutoJoinerModule.JoinPhase.IDLE;
         this.Ч9();
         this.рЫ = -1;
         this.П1 = true;
         this.Пн = true;
         this.П_ = false;
         this.ПХ = false;
         this.ж.reset();
         this.щ.reset();
         if (!this.isEnabled()) {
            this.enable();
         }

         return true;
      } else {
         return false;
      }
   }

   private static boolean Ж8(String var0) {
      return var0.contains(ЕГ6) || var0.contains(ЕГ8);
   }

   private void method_37_43e(String var1) {
      this.ПХ = this.ЖЯ(var1).contains(ЕГд);
   }

   public boolean Ы(int var1) {
      if (MC.player == null || MC.player.connection == null) {
         return false;
      } else if (!this.С(var1)) {
         return false;
      } else {
         this.Пу = true;
         this.诶 = MC.level;
         MC.player.connection.sendCommand(ЕГэ);
         return true;
      }
   }

   private void ЖЗ(int var1) {
      if (MC.gameMode != null && MC.player != null) {
         MC.gameMode.handleContainerInput(MC.player.containerMenu.containerId, var1, 0, ContainerInput.PICKUP, MC.player);
      }
   }

   private void ЖН(int var1) {
      this.ЖЗ(var1);
      AbstractContainerMenu var2 = MC.player.containerMenu;
      if (!var2.getCarried().isEmpty()) {
         this.ЖЗ(var1);
      }
   }

   private String ЖЯ(String var1) {
      return Жм(var1);
   }

   public AutoJoinerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.speedSetting = new SliderSetting(ЕГl, 3.0F, 1.0F, 20.0F).withStep(1.0F);
      this.ж = new ElapsedTimer();
      this.щ = new ElapsedTimer();
      this.field_417__AutoJoinerModule_do0w6i6ZQSvuVEo3_tco7fg = AutoJoinerModule.ServerNetwork.REALLY_WORLD;
      this.field_417__AutoJoinerModule_mJ1AOdeeo9y0DJV0_1km019e = AutoJoinerModule.JoinPhase.IDLE;
      this.рЫ = -1;
      this.packetReceiveEventListener = this::ЖШ;
      this.playerTickEventListener = this::ЖЯ;
      this.addSettings(new Setting[]{this.Щ7, this.speedSetting});
   }

   private static boolean Ж6(String var0) {
      return Х.matcher(var0).find();
   }

   private static AutoJoinerModule.JoinFailure method_37__AutoJoinerModule_vtlKzditnhYyA5n3_1h1nmro(String var0) {
      String var1 = Жм(var0).replace(ЕГМ, ЕГч).strip();
      boolean var2 = var1.startsWith(ЕГп) || var1.startsWith(ЕГЫ);
      if (var2 && var1.contains(ЕГ诶)) {
         return AutoJoinerModule.JoinFailure.BUSY;
      } else if (var2 && var1.contains(ЕГБ)) {
         return AutoJoinerModule.JoinFailure.FULL;
      } else {
         return var1.startsWith(ЕГ西) && var1.contains(ЕГК) && var1.contains(ЕГ弟) ? AutoJoinerModule.JoinFailure.COOLDOWN : null;
      }
   }

   private boolean АЩ() {
      return this.field_417__AutoJoinerModule_do0w6i6ZQSvuVEo3_tco7fg != AutoJoinerModule.ServerNetwork.HOLY_WORLD
         ? щУ() == this.Щ7.getValue().intValue()
         : this.holyTarget != null && this.holyTarget.equals(getCurrentHolyTarget());
   }

   private static AutoJoinerModule.HolyWorldTarget parseHolyTarget(String text) {
      String normalized = Жм(text);
      if (!Ж8(normalized)) {
         return null;
      } else {
         AutoJoinerModule.HolyWorldCategory category = AutoJoinerModule.HolyWorldCategory.findInText(normalized);
         if (category == null) {
            return null;
         } else {
            Matcher numberMatcher = 衣.matcher(normalized);
            if (!numberMatcher.find()) {
               return null;
            } else {
               try {
                  return new AutoJoinerModule.HolyWorldTarget(category, Integer.parseInt(numberMatcher.group(1)));
               } catch (NumberFormatException var5) {
                  return null;
               }
            }
         }
      }
   }

   private int ч(Item var1) {
      if (MC.player == null) {
         return -1;
      } else {
         for (int var2 = 0; var2 < 9; var2++) {
            if (MC.player.getInventory().getItem(var2).is(var1)) {
               return var2;
            }
         }

         return -1;
      }
   }

   private static String Жм(String var0) {
      String var1 = StringUtil.stripColor(var0);
      if (var1 == null) {
         var1 = var0;
      }

      return var1.toLowerCase(Locale.ROOT).replace('ё', 'е');
   }

   public boolean method_37(AutoJoinerModule.HolyWorldTarget var1) {
      if (MC.player == null || MC.player.connection == null) {
         return false;
      } else if (!this.щ(var1)) {
         return false;
      } else {
         this.Пу = true;
         this.诶 = MC.level;
         MC.player.connection.sendCommand(ЕГ2);
         return true;
      }
   }

   private static String 诶(ItemStack var0) {
      StringBuilder var1 = new StringBuilder(var0.getHoverName().getString());
      ItemLore var2 = (ItemLore)var0.getComponents().get(DataComponents.LORE);
      if (var2 != null) {
         for (Component var4 : var2.lines()) {
            var1.append(' ').append(var4.getString());
         }
      }

      return Жм(var1.toString());
   }

   private void Ч9() {
      this.р诶++;
      this.field_417__ContainerScreen_17s2qb2 = null;
      this.п = null;
      this.Ы = null;
      this.Пу = false;
      this.诶 = null;
      this.хч = 0L;
      this.П0 = false;
      this.хп = 0L;
      this.ПI = this.isEnabled() && this.field_417__AutoJoinerModule_do0w6i6ZQSvuVEo3_tco7fg == AutoJoinerModule.ServerNetwork.REALLY_WORLD;
   }

   @Override
   public void onDisable() {
      this.ПI = false;
      this.р诶++;
      this.field_417__ContainerScreen_17s2qb2 = null;
      this.п = null;
      this.Ы = null;
      this.Пу = false;
      this.诶 = null;
      this.П0 = false;
      this.хч = 0L;
      this.хп = 0L;
      this.ж.reset();
      this.щ.reset();
      this.ПХ = false;
      this.П1 = false;
      this.Пн = false;
      this.П_ = false;
      this.field_417__AutoJoinerModule_do0w6i6ZQSvuVEo3_tco7fg = AutoJoinerModule.ServerNetwork.REALLY_WORLD;
      this.holyTarget = null;
      this.field_417__AutoJoinerModule_mJ1AOdeeo9y0DJV0_1km019e = AutoJoinerModule.JoinPhase.IDLE;
      this.рЫ = -1;
      super.onDisable();
   }

   private void method_37(ChestMenu var1) {
      if (this.holyTarget != null
         && this.field_417__AutoJoinerModule_mJ1AOdeeo9y0DJV0_1km019e != AutoJoinerModule.JoinPhase.IDLE
         && this.field_417__AutoJoinerModule_mJ1AOdeeo9y0DJV0_1km019e != AutoJoinerModule.JoinPhase.WAITING_FOR_HUB
         && var1.containerId != this.рЫ) {
         Slot var2 = this.method_37(var1, true);
         if (var2 == null) {
            var2 = this.method_37(var1, false);
         }

         if (var2 != null) {
            if (this.field_417__AutoJoinerModule_mJ1AOdeeo9y0DJV0_1km019e == AutoJoinerModule.JoinPhase.SELECT_SERVER) {
               this.ЧА();
            }

            this.ЖН(var2.index);
            this.рЫ = var1.containerId;
            this.ж.reset();

            this.field_417__AutoJoinerModule_mJ1AOdeeo9y0DJV0_1km019e = switch (this.field_417__AutoJoinerModule_mJ1AOdeeo9y0DJV0_1km019e) {
               case SELECT_LIGHT -> AutoJoinerModule.JoinPhase.SELECT_CATEGORY;
               case SELECT_CATEGORY -> AutoJoinerModule.JoinPhase.SELECT_SERVER;
               case SELECT_SERVER -> AutoJoinerModule.JoinPhase.COMPLETE;
               default -> this.field_417__AutoJoinerModule_mJ1AOdeeo9y0DJV0_1km019e;
            };
         }
      }
   }

   private Slot method_37(ChestMenu var1, boolean var2) {
      for (Slot var4 : var1.slots) {
         if (var4.container != MC.player.getInventory() && var4.hasItem()) {
            String var5 = var2 ? Жм(var4.getItem().getHoverName().getString()) : 诶(var4.getItem());

            boolean var6 = switch (this.field_417__AutoJoinerModule_mJ1AOdeeo9y0DJV0_1km019e) {
               case SELECT_LIGHT -> Ж8(var5) && Жт(var5) && Ж6(var5);
               case SELECT_CATEGORY -> this.holyTarget.category().matchesText(var5);
               case SELECT_SERVER -> this.holyTarget.category().matchesText(var5) && Р(var5, this.holyTarget.number());
               default -> false;
            };
            if (var6) {
               return var4;
            }
         }
      }

      return null;
   }

   public boolean ю(AbstractContainerScreen<?> var1) {
      return this.isEnabled()
         && MC.player != null
         && MC.level != null
         && MC.player.isAlive()
         && !MC.player.isRemoved()
         && !this.П0
         && !this.Пу
         && (!this.П_ || this.Ы == MC.level)
         && MC.player.containerMenu == var1.getMenu()
         && this.щ(var1);
   }

   public void ЖЯ(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null && MC.gameMode != null) {
         if (!this.П_
            || !this.П0
               && this.Ы == MC.level
               && (
                  this.field_417__AutoJoinerModule_do0w6i6ZQSvuVEo3_tco7fg != AutoJoinerModule.ServerNetwork.HOLY_WORLD
                     || System.currentTimeMillis() - this.хч < 1000L
                     || !this.АЩ()
               )) {
            if (MC.player.isAlive() && !MC.player.isRemoved()) {
               if (this.Пу) {
                  if (MC.level == this.诶) {
                     return;
                  }

                  this.Пу = false;
                  this.щ.reset();
               }

               this.Ч西();
               if (System.currentTimeMillis() >= this.хп) {
                  if (this.Пн) {
                     long var10 = Math.max(400L, (long)this.speedSetting.getValue().intValue() * 100L);
                     if (this.щ.hasElapsed(var10) && this.АД()) {
                        this.рЫ = -1;
                        if (this.field_417__AutoJoinerModule_do0w6i6ZQSvuVEo3_tco7fg == AutoJoinerModule.ServerNetwork.HOLY_WORLD) {
                           this.field_417__AutoJoinerModule_mJ1AOdeeo9y0DJV0_1km019e = AutoJoinerModule.JoinPhase.SELECT_LIGHT;
                        }

                        this.щ.reset();
                        this.ж.reset();
                     }
                  } else if (MC.gui.screen() instanceof ContainerScreen
                     && MC.player.containerMenu instanceof ChestMenu var2
                     && this.ж.hasElapsed((long)this.speedSetting.getValue().intValue() * 100L)) {
                     if (this.field_417__AutoJoinerModule_do0w6i6ZQSvuVEo3_tco7fg == AutoJoinerModule.ServerNetwork.HOLY_WORLD) {
                        this.method_37(var2);
                     } else {
                        String var11 = this.ЖЯ(MC.gui.screen().getTitle().getString());
                        this.method_37_43e(var11);
                        boolean var4 = var11.contains(ЕГя);
                        String var5 = String.valueOf(this.Щ7.getValue().intValue());

                        for (Slot var7 : var2.slots) {
                           if (var7.container != MC.player.getInventory() && var7.hasItem()) {
                              if (var4 && var7.getItem().is(Items.TNT)) {
                                 this.ЖЗ(var7.index);
                                 this.ж.reset();
                                 return;
                              }

                              String var8 = this.ЖЯ(var7.getItem().getHoverName().getString());
                              if (var8.contains(ЕГ5)) {
                                 this.ЖЗ(var7.index);
                                 this.ж.reset();
                                 return;
                              }

                              Matcher var9 = field_33.matcher(var8);
                              if (this.ПХ && var9.find() && var9.group(1).equals(var5)) {
                                 this.ЧА();
                                 this.ЖН(var7.index);
                                 this.ж.reset();
                                 return;
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            this.disable();
         }
      }
   }

   public void ЖШ(PacketReceiveEvent var1) {
      int var2 = this.р诶;
      if (this.ПI && var1.getPacket() instanceof ClientboundSystemChatPacket var3 && !var3.overlay()) {
         AutoJoinerModule.JoinFailure var5 = method_37__AutoJoinerModule_vtlKzditnhYyA5n3_1h1nmro(var3.content().getString());
         if (var5 != null) {
            var1.setCancelled(true);
            MC.execute(() -> {
               if (this.isEnabled() && this.р诶 == var2) {
                  this.method_37(var5);
               }
            });
         }
      } else if (var1.getPacket() instanceof ClientboundLoginPacket || var1.getPacket() instanceof ClientboundRespawnPacket) {
         MC.execute(() -> {
            if (this.isEnabled() && this.р诶 == var2) {
               this.П0 = this.П_;
               this.field_417__ContainerScreen_17s2qb2 = null;
               this.п = null;
               if (!this.П_) {
                  this.Пу = false;
                  this.Пн = true;
                  this.ПХ = false;
                  if (this.field_417__AutoJoinerModule_do0w6i6ZQSvuVEo3_tco7fg == AutoJoinerModule.ServerNetwork.HOLY_WORLD) {
                     this.field_417__AutoJoinerModule_mJ1AOdeeo9y0DJV0_1km019e = AutoJoinerModule.JoinPhase.WAITING_FOR_HUB;
                  }

                  this.щ.reset();
               }
            }
         });
      }
   }

   private static AutoJoinerModule.HolyWorldTarget findHolyTarget(Scoreboard scoreboard, Objective objective) {
      if (objective == null) {
         return null;
      } else {
         AutoJoinerModule.HolyWorldTarget target = parseHolyTarget(objective.getDisplayName().getString());
         if (target != null) {
            return target;
         } else {
            for (PlayerScoreEntry score : scoreboard.listPlayerScores(objective)) {
               target = parseHolyTarget(score.ownerName().getString());
               if (target != null) {
                  return target;
               }

               MutableComponent formatted = PlayerTeam.formatNameForTeam(scoreboard.getPlayersTeam(score.owner()), score.ownerName());
               target = parseHolyTarget(formatted.getString());
               if (target != null) {
                  return target;
               }

               target = parseHolyTarget(score.owner());
               if (target != null) {
                  return target;
               }
            }

            return null;
         }
      }
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.Ч9();
      this.ж.reset();
      this.щ.reset();
      this.ПХ = false;
      this.П_ = false;
      this.рЫ = -1;
      if (!this.П1) {
         this.Пн = true;
         if (MC.player != null && MC.level != null) {
            this.Ч西();
         }

         if (this.Пн) {
            this.АД();
         }
      }
   }

   private boolean щ(AbstractContainerScreen<?> var1) {
      if (!(var1 instanceof ContainerScreen)) {
         return false;
      } else if (this.field_417__AutoJoinerModule_do0w6i6ZQSvuVEo3_tco7fg == AutoJoinerModule.ServerNetwork.HOLY_WORLD) {
         return this.П1
            && this.field_417__AutoJoinerModule_mJ1AOdeeo9y0DJV0_1km019e != AutoJoinerModule.JoinPhase.IDLE
            && this.field_417__AutoJoinerModule_mJ1AOdeeo9y0DJV0_1km019e != AutoJoinerModule.JoinPhase.WAITING_FOR_HUB;
      } else {
         String var2 = this.ЖЯ(var1.getTitle().getString());
         return var2.contains(ЕГь) || var2.contains(ЕГи) || var2.contains(ЕГе);
      }
   }

   private void ЧА() {
      if (!this.П_) {
         this.Ы = MC.level;
         this.хч = System.currentTimeMillis();
      }

      this.П_ = true;
   }

   public static AutoJoinerModule.HolyWorldTarget getCurrentHolyTarget() {
      if (MC.level == null) {
         return null;
      } else {
         Scoreboard scoreboard = MC.level.getScoreboard();
         Objective sidebar = scoreboard.getDisplayObjective(DisplaySlot.SIDEBAR);
         AutoJoinerModule.HolyWorldTarget target = findHolyTarget(scoreboard, sidebar);
         if (target != null) {
            return target;
         } else {
            for (Objective objective : scoreboard.getObjectives()) {
               if (objective != sidebar) {
                  target = findHolyTarget(scoreboard, objective);
                  if (target != null) {
                     return target;
                  }
               }
            }

            return null;
         }
      }
   }

   private void method_37(AutoJoinerModule.JoinFailure var1) {
      long var2 = var1 == AutoJoinerModule.JoinFailure.COOLDOWN ? 3000L : (long)this.speedSetting.getValue().intValue() * 100L;
      this.хп = Math.max(this.хп, System.currentTimeMillis() + var2);
      this.ж.reset();
      this.щ.reset();
      if (var1 == AutoJoinerModule.JoinFailure.BUSY) {
         ChatMessages.showWithPrefix(ЕГЬ, ЕГУ);
      } else if (var1 == AutoJoinerModule.JoinFailure.FULL) {
         ChatMessages.showWithPrefix(ЕГб, ЕГС);
      }
   }

   private static boolean Жт(String var0) {
      return var0.contains(ЕГю) || var0.contains(ЕГм);
   }

   private void Ч西() {
      if (MC.gui.screen() instanceof ContainerScreen var1 && var1.getMenu() == MC.player.containerMenu && this.щ(var1)) {
         this.field_417__ContainerScreen_17s2qb2 = var1;
         this.п = MC.level;
         this.Пн = false;
         return;
      }

      if (this.field_417__ContainerScreen_17s2qb2 != null && this.п == MC.level && MC.player.containerMenu == this.field_417__ContainerScreen_17s2qb2.getMenu()
         )
       {
         MC.gui.setScreen(this.field_417__ContainerScreen_17s2qb2);
      } else {
         this.field_417__ContainerScreen_17s2qb2 = null;
         this.п = null;
         if (!this.Пн) {
            this.Пн = true;
            this.щ.reset();
         }
      }
   }

   private boolean АД() {
      if (MC.player != null && MC.gameMode != null) {
         int var1 = this.ч(Items.COMPASS);
         if (var1 == -1) {
            return false;
         } else {
            MC.player.getInventory().setSelectedSlot(var1);
            MC.player.connection.send(new ServerboundSetCarriedItemPacket(var1));
            MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
            return true;
         }
      } else {
         return false;
      }
   }

   public boolean щ(AutoJoinerModule.HolyWorldTarget holyTarget) {
      if (holyTarget != null && holyTarget.number() >= 1) {
         this.field_417__AutoJoinerModule_do0w6i6ZQSvuVEo3_tco7fg = AutoJoinerModule.ServerNetwork.HOLY_WORLD;
         this.holyTarget = holyTarget;
         this.field_417__AutoJoinerModule_mJ1AOdeeo9y0DJV0_1km019e = AutoJoinerModule.JoinPhase.WAITING_FOR_HUB;
         this.Ч9();
         this.рЫ = -1;
         this.П1 = true;
         this.Пн = true;
         this.П_ = false;
         this.ПХ = false;
         this.ж.reset();
         this.щ.reset();
         if (!this.isEnabled()) {
            this.enable();
         }

         return true;
      } else {
         return false;
      }
   }

   private static boolean Р(String var0, int var1) {
      Matcher var2 = 衣.matcher(var0);

      while (var2.find()) {
         try {
            if (Integer.parseInt(var2.group(1)) == var1) {
               return true;
            }
         } catch (NumberFormatException var4) {
            return false;
         }
      }

      return false;
   }

   public static int щУ() {
      if (MC.level == null) {
         return -1;
      } else {
         for (Objective var1 : MC.level.getScoreboard().getObjectives()) {
            String var2 = var1.getDisplayName().getString();
            String var3 = StringUtil.stripColor(var2);
            if (var3 == null) {
               var3 = var2;
            }

            Matcher var4 = field_33.matcher(var3);
            if (var4.find()) {
               try {
                  return Integer.parseInt(var4.group(1));
               } catch (NumberFormatException var6) {
                  return -1;
               }
            }
         }

         return -1;
      }
   }

   public static enum HolyWorldCategory {
      SOLO("соло", "solo"),
      DUO("дуо", "duo"),
      TRIO("трио", "trio"),
      CLAN("клан", "clan");

      private final String[] aliases;

      private HolyWorldCategory(String... aliases) {
         this.aliases = aliases;
      }

      private boolean matchesText(String text) {
         for (String alias : this.aliases) {
            if (text.contains(alias)) {
               return true;
            }
         }

         return false;
      }

      private static AutoJoinerModule.HolyWorldCategory findInText(String text) {
         for (AutoJoinerModule.HolyWorldCategory category : values()) {
            if (category.matchesText(text)) {
               return category;
            }
         }

         return null;
      }
   }

   public static record HolyWorldTarget(AutoJoinerModule.HolyWorldCategory category, int number) {
   }

   private static enum JoinFailure {
      BUSY,
      FULL,
      COOLDOWN;
   }

   private static enum JoinPhase {
      IDLE,
      WAITING_FOR_HUB,
      SELECT_LIGHT,
      SELECT_CATEGORY,
      SELECT_SERVER,
      COMPLETE;
   }

   private static enum ServerNetwork {
      REALLY_WORLD,
      HOLY_WORLD;
   }
}
