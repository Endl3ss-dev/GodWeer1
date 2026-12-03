package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.phys.Vec3;

public final class HomeScannerModule extends Module {
   private static final int field_897f__int = 1;
   private static final int field_41a__int = 0;
   private static final int field_5f1f__int = 0;
   private static final int field_41e__int = 0;
   private static final int field_412__int = 0;
   private static final int Ь = 0;
   private static final int У = 0;
   private static final int б = 0;
   private static final long о = 0L;
   private static HomeScannerModule field_417__HomeScannerModule_y8zwp5;
   private final Map<String, HomeScannerModule.HomeEntry> 必 = new HashMap<>();
   private final AtomicInteger field_417__AtomicInteger_1do1f3b = new AtomicInteger();
   private final EventListener<PlayerTickEvent> playerTickEventListener = this::Х;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener = this::о;
   private volatile HomeScannerModule.ScanPhase field_417__HomeScannerModule_C_2lhN2vxDK7aTrwkO_1ljy9ub = HomeScannerModule.ScanPhase.IDLE;
   private String field_5f1f__String_10kvj7p;
   private String field_41e__String_10kvj7p;
   private boolean field_897f__boolean;
   private boolean field_41a__boolean;
   private int С;
   private int д = 1;
   private int И = 100;
   private int field_39 = 100;
   private int к = 1;
   private int field_33;
   private int 衣;
   private int Х;
   private int field_31;
   private int н;
   private long Ъ;
   private String field_412__String_10kvj7p;
   private static final String MODULE_NAME = new String("HomeScanner");
   private static final String MODULE_DESCRIPTION = new String("Сканирует дома и создаёт pvp1–pvpN через /pvp");
   private static final String свъ = new String("HomeScanner: сканирование остановлено.");
   private static final String свЛ = new String("HomeScanner: диапазон сканирования 1–100.");
   private static final String свO = new String("HomeScanner: количество домов 1–100.");
   private static final String свТ = new String("HomeScanner: уже запущен. Сначала используй .findpos stop.");
   private static final String свЧ = new String("HomeScanner: сначала зайди на сервер.");
   private static final String свв = new String("HomeScanner: сначала зайди на сервер.");
   private static final String свж = new String("HomeScanner: сканирование не запущено.");
   private static final String свщ = new String("Отправлено команд /sethome: ");
   private static final String св7 = new String("Сохранено новых точек: ");
   private static final String свl = new String("создаю pvp");
   private static final String сво = new String("сканирую pvp");
   private static final String свЪ = new String("ожидание");
   private static final String свй = new String("HomeScanner: некорректные координаты.");
   private static final String свЯ = new String("HomeScanner: сначала зайди в мир.");
   private static final String свЦ = new String("HomeScanner: нет сохранённых домов в этом измерении. Используй .findpos scan.");
   private static final String св4 = new String("HomeScanner: ближайший /home %s — X %.1f Y %.1f Z %.1f (%.1f блоков по X/Z)");
   private static final String свя = new String("HomeScanner: некорректные координаты цели.");
   private static final String св5 = new String("HomeScanner: сначала зайди на сервер.");
   private static final String свэ = new String("HomeScanner: в текущем измерении нет сохранённых хомов. Используй .findpos scan.");
   private static final String св2 = new String("HomeScanner: ближайший хом к %s — %s (%.1f блоков). Телепортируюсь: /home %s");
   private static final String св6 = new String("HomeScanner: кеш пуст. Используй .findpos scan.");
   private static final String св8 = new String("HomeScanner: кеш этого сервера очищен.");
   private static final String свю = new String("HomeScanner: потеряно подключение или изменился сервер; сканирование остановлено.");
   private static final String свм = new String("pvp");
   private static final String свь = new String("pvp");
   private static final String сви = new String("внимание!");
   private static final long све = 200000000L;
   private static final String свМ = new String("не найден алмазный меч в меню PVP");
   private static final long свч = 200000000L;
   private static final String свп = new String("pvp");
   private static final String свЫ = new String("после выбора головы не получена телепортация");
   private static final String св诶 = new String("телепортация не завершилась или меню PVP осталось открыто");
   private static final String свБ = new String("HomeScanner: %s сохранён: %.1f %.1f %.1f");
   private static final String св西 = new String("§.");
   private static final String свК = new String("[A-Za-z0-9_]{3,16}");
   private static final String св弟 = new String("§.");
   private static final String свО = new String("\\t");
   private static final String свВ = new String("pvp[1-9][0-9]*");
   private static final String свЬ = new String("SHA-256");
   private static final String свУ = new String("Dimasik");
   private static final String свб = new String("home-scanner");
   private static final String свС = new String("singleplayer");
   private static final int свд = Integer.MAX_VALUE;
   private static final String свИ = new String("начать pvp");
   private static final String св9 = new String("%s: %.1f %.1f %.1f [%s]");

   public void method_38(int var1, int var2) {
      if (var1 < 1 || var1 > 100) {
         ChatMessages.show(свO);
      } else if (this.field_897f__boolean) {
         ChatMessages.show(свТ);
      } else if (var2 < 1 || var2 > var1) {
         ChatMessages.show("HomeScanner: начальный номер должен быть от 1 до " + var1 + ".");
      } else if (MC.player != null && MC.level != null && MC.getConnection() != null) {
         this.field_39 = var1;
         this.к = var2;
         if (this.isEnabled()) {
            this.method_31(true);
         } else {
            this.field_41a__boolean = true;
            this.enable();
         }
      } else {
         ChatMessages.show(свЧ);
      }
   }

   private void Я西() {
      Path var1 = this.method_425__Path_cmjjww();
      if (var1 != null) {
         try {
            Files.createDirectories(var1.getParent());
            ArrayList var2 = new ArrayList();
            this.必
               .values()
               .stream()
               .sorted(Comparator.comparingInt(var0 -> method_38(var0.name())))
               .forEach(var1x -> var2.add(var1x.name() + "\t" + var1x.x() + "\t" + var1x.y() + "\t" + var1x.z() + "\t" + var1x.dimension()));
            Path var3 = var1.resolveSibling(var1.getFileName().toString() + ".tmp");
            Files.write(var3, var2, StandardCharsets.UTF_8);

            try {
               Files.move(var3, var1, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException var5) {
               Files.move(var3, var1, StandardCopyOption.REPLACE_EXISTING);
            }
         } catch (IOException var61) {
            ChatMessages.show("HomeScanner: не удалось сохранить кеш: " + var61.getMessage());
         }
      }
   }

   @Override
   public void onDisable() {
      if (this.field_897f__boolean) {
         ChatMessages.show(свъ);
      }

      this.field_897f__boolean = false;
      this.field_41a__boolean = false;
      this.field_417__HomeScannerModule_C_2lhN2vxDK7aTrwkO_1ljy9ub = HomeScannerModule.ScanPhase.IDLE;
      this.field_417__AtomicInteger_1do1f3b.set(0);
   }

   private void Ял() {
      String var1 = this.method_444__String_10kvj7p();
      if (var1 != null && !var1.equals(this.field_5f1f__String_10kvj7p)) {
         this.field_5f1f__String_10kvj7p = var1;
         this.必.clear();
         Path var2 = this.method_425__Path_cmjjww();
         if (var2 != null && Files.exists(var2)) {
            try {
               for (String var4 : Files.readAllLines(var2, StandardCharsets.UTF_8)) {
                  String[] var5 = var4.split(свО, -1);
                  if (var5.length == 5 && var5[0].matches(свВ)) {
                     try {
                        double var6 = Double.parseDouble(var5[1]);
                        double var8 = Double.parseDouble(var5[2]);
                        double var10 = Double.parseDouble(var5[3]);
                        if (Double.isFinite(var6) && Double.isFinite(var8) && Double.isFinite(var10)) {
                           this.必.put(var5[0], new HomeScannerModule.HomeEntry(var5[0], var6, var8, var10, var5[4]));
                        }
                     } catch (NumberFormatException var12) {
                     }
                  }
               }
            } catch (IOException var13) {
               ChatMessages.show("HomeScanner: не удалось прочитать кеш: " + var13.getMessage());
            }
         }
      }
   }

   public HomeScannerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      field_417__HomeScannerModule_y8zwp5 = this;
   }

   @Override
   public void onEnable() {
      this.method_31(this.field_41a__boolean);
   }

   public static HomeScannerModule method_43e__HomeScannerModule_y8zwp5() {
      return field_417__HomeScannerModule_y8zwp5;
   }

   public void Яо() {
      if (!this.field_897f__boolean) {
         ChatMessages.show(свж);
      } else {
         boolean var1 = this.field_41a__boolean;
         this.field_897f__boolean = false;
         this.field_41a__boolean = false;
         this.field_417__HomeScannerModule_C_2lhN2vxDK7aTrwkO_1ljy9ub = HomeScannerModule.ScanPhase.IDLE;
         this.field_417__AtomicInteger_1do1f3b.set(0);
         ChatMessages.show("HomeScanner: остановлено. " + (var1 ? свщ : св7) + this.field_31 + ".");
      }
   }

   private void method_31(boolean var1) {
      if (MC.player != null && MC.level != null && MC.getConnection() != null) {
         this.Ял();
         if (this.field_5f1f__String_10kvj7p != null) {
            if (this.field_897f__boolean) {
               ChatMessages.show("HomeScanner: сканирование уже запущено (pvp" + this.д + ").");
            } else {
               this.И = this.field_39;
               this.field_41a__boolean = var1;
               this.field_412__String_10kvj7p = null;
               this.field_41e__String_10kvj7p = this.field_5f1f__String_10kvj7p;
               this.д = var1 ? this.к : 1;
               this.С = 0;
               this.field_31 = 0;
               this.н = 0;
               this.Х = 0;
               this.field_417__HomeScannerModule_C_2lhN2vxDK7aTrwkO_1ljy9ub = var1 ? HomeScannerModule.ScanPhase.OPEN_PVP : HomeScannerModule.ScanPhase.SEND;
               this.field_897f__boolean = true;
               this.field_417__AtomicInteger_1do1f3b.set(0);
               ChatMessages.show(
                  var1
                     ? "HomeScanner: начинаю /pvp → чужая голова → /sethome pvp" + this.д + " … pvp" + this.И + "."
                     : "HomeScanner: начинаю /home pvp1 ... /home pvp" + this.И + "."
               );
            }
         }
      } else {
         ChatMessages.show(свв);
      }
   }

   private void method_34(String var1) {
      ChatMessages.show("HomeScanner: " + var1 + "; остановлено на pvp" + this.д + ".");
      this.Яо();
   }

   private static String method_43b__String_10kvj7p(String var0) {
      return var0.replaceAll(св弟, "").toLowerCase(Locale.ROOT);
   }

   private String method_444__String_10kvj7p() {
      if (MC.getCurrentServer() != null) {
         return MC.getCurrentServer().ip.toLowerCase(Locale.ROOT);
      } else {
         return MC.hasSingleplayerServer() ? свС : null;
      }
   }

   private Path method_425__Path_cmjjww() {
      if (this.field_5f1f__String_10kvj7p == null) {
         return null;
      } else {
         try {
            byte[] var1 = MessageDigest.getInstance(свЬ).digest(this.field_5f1f__String_10kvj7p.getBytes(StandardCharsets.UTF_8));
            String var2 = HexFormat.of().formatHex(var1).substring(0, 24);
            return MC.gameDirectory.toPath().resolve(свУ).resolve(свб).resolve(var2 + ".tsv");
         } catch (NoSuchAlgorithmException var31) {
            throw new IllegalStateException(var31);
         }
      }
   }

   public void о(double var1, double var3) {
      if (Double.isFinite(var1) && Double.isFinite(var3)) {
         this.Ял();
         if (MC.level == null) {
            ChatMessages.show(свЯ);
         } else {
            String var5 = this.Д();
            HomeScannerModule.HomeEntry var6 = this.必
               .values()
               .stream()
               .filter(var1x -> var1x.dimension().equals(var5))
               .min(Comparator.comparingDouble(var4 -> var4.horizontalDistance(var1, var3)))
               .orElse(null);
            if (var6 == null) {
               ChatMessages.show(свЦ);
            } else {
               ChatMessages.show(String.format(Locale.ROOT, св4, var6.name(), var6.x(), var6.y(), var6.z(), var6.horizontalDistance(var1, var3)));
            }
         }
      } else {
         ChatMessages.show(свй);
      }
   }

   public void о(double var1, double var3, String var5) {
      if (Double.isFinite(var1) && Double.isFinite(var3)) {
         this.Ял();
         if (MC.player != null && MC.level != null && MC.getConnection() != null) {
            String var6 = this.Д();
            HomeScannerModule.HomeEntry var7 = this.必
               .values()
               .stream()
               .filter(var1x -> var1x.dimension().equals(var6))
               .min(Comparator.comparingDouble(var4 -> var4.horizontalDistance(var1, var3)))
               .orElse(null);
            if (var7 == null) {
               ChatMessages.show(свэ);
            } else {
               if (this.field_897f__boolean) {
                  this.Яо();
               }

               double var8 = var7.horizontalDistance(var1, var3);
               ChatMessages.show(String.format(Locale.ROOT, св2, var5, var7.name(), var8, var7.name()));
               MC.getConnection().sendCommand("home " + var7.name());
            }
         } else {
            ChatMessages.show(св5);
         }
      } else {
         ChatMessages.show(свя);
      }
   }

   public void Я9() {
      this.Ял();
      ChatMessages.show(
         "HomeScanner: "
            + (this.field_897f__boolean ? (this.field_41a__boolean ? свl : сво) + this.д + "/" + this.И : свЪ)
            + (this.field_41a__boolean && this.field_412__String_10kvj7p != null ? ", игрок: " + this.field_412__String_10kvj7p : "")
            + ", в кеше "
            + this.必.size()
            + " домов."
      );
   }

   public void method_434__void(int var1) {
      if (var1 >= 1 && var1 <= 100) {
         this.field_39 = var1;
         if (this.isEnabled()) {
            this.ЯЯ();
         } else {
            this.enable();
         }
      } else {
         ChatMessages.show(свЛ);
      }
   }

   public void щ(int var1) {
      this.method_38(var1, 1);
   }

   private void ЯХ() {
      this.д++;
      this.Х = this.С + 10;
      this.field_417__AtomicInteger_1do1f3b.set(0);
      this.field_417__HomeScannerModule_C_2lhN2vxDK7aTrwkO_1ljy9ub = HomeScannerModule.ScanPhase.SEND;
   }

   private void Х(PlayerTickEvent var1) {
      if (this.field_897f__boolean) {
         this.С++;
         if (MC.player != null && MC.level != null && MC.getConnection() != null && this.field_41e__String_10kvj7p.equals(this.method_444__String_10kvj7p())) {
            switch (this.field_417__HomeScannerModule_C_2lhN2vxDK7aTrwkO_1ljy9ub) {
               case SEND:
                  if (this.С < this.Х) {
                     return;
                  }

                  if (this.д > this.И) {
                     this.field_897f__boolean = false;
                     this.field_417__HomeScannerModule_C_2lhN2vxDK7aTrwkO_1ljy9ub = HomeScannerModule.ScanPhase.IDLE;
                     ChatMessages.show("HomeScanner: готово! Успешно: " + this.field_31 + ", пропущено: " + this.н + ", всего в кеше: " + this.必.size() + ".");
                     return;
                  }

                  this.field_417__AtomicInteger_1do1f3b.set(0);
                  this.field_33 = this.С;
                  this.field_417__HomeScannerModule_C_2lhN2vxDK7aTrwkO_1ljy9ub = HomeScannerModule.ScanPhase.WAIT_TELEPORT;
                  MC.getConnection().sendCommand("home pvp" + this.д);
                  ChatMessages.show("HomeScanner: /home pvp" + this.д + " (" + this.д + "/" + this.И + ")");
                  break;
               case WAIT_TELEPORT:
                  if (this.field_417__AtomicInteger_1do1f3b.getAndSet(0) > 0) {
                     this.衣 = this.С + 3;
                     this.field_417__HomeScannerModule_C_2lhN2vxDK7aTrwkO_1ljy9ub = HomeScannerModule.ScanPhase.SETTLE;
                  } else if (this.С - this.field_33 > 100) {
                     ChatMessages.show("HomeScanner: pvp" + this.д + " — нет подтверждённого TP, пропуск.");
                     this.н++;
                     this.ЯХ();
                  }
                  break;
               case SETTLE:
                  if (this.С < this.衣) {
                     return;
                  }

                  Vec3 var10 = MC.player.position();
                  if (Double.isFinite(var10.x) && Double.isFinite(var10.y) && Double.isFinite(var10.z)) {
                     String var12 = "pvp" + this.д;
                     this.必.put(var12, new HomeScannerModule.HomeEntry(var12, var10.x, var10.y, var10.z, this.Д()));
                     this.Я西();
                     this.field_31++;
                     ChatMessages.show(String.format(Locale.ROOT, свБ, var12, var10.x, var10.y, var10.z));
                  } else {
                     this.н++;
                  }

                  this.ЯХ();
                  break;
               case OPEN_PVP:
                  if (this.С < this.Х) {
                     return;
                  }

                  if (MC.gui.screen() instanceof AbstractContainerScreen) {
                     MC.player.closeContainer();
                  }

                  this.field_33 = this.С;
                  this.field_417__HomeScannerModule_C_2lhN2vxDK7aTrwkO_1ljy9ub = HomeScannerModule.ScanPhase.WAIT_PVP_MENU;
                  MC.getConnection().sendCommand(свм);
                  break;
               case WAIT_PVP_MENU:
                  if (MC.gui.screen() instanceof AbstractContainerScreen var9
                     && (
                        method_43b__String_10kvj7p(var9.getTitle().getString()).contains(свь)
                           || method_43b__String_10kvj7p(var9.getTitle().getString()).strip().equals(сви)
                     )
                     && MC.gameMode != null) {
                     for (Slot var13 : var9.getMenu().slots) {
                        if (var13.container != MC.player.getInventory() && var13.getItem().is(Items.DIAMOND_SWORD)) {
                           this.field_33 = this.С;
                           this.field_417__HomeScannerModule_C_2lhN2vxDK7aTrwkO_1ljy9ub = HomeScannerModule.ScanPhase.WAIT_PVP_HEAD;
                           this.Ъ = System.nanoTime() + 200000000L;
                           MC.gameMode.handleContainerInput(var9.getMenu().containerId, var13.index, 0, ContainerInput.PICKUP, MC.player);
                           return;
                        }
                     }
                  }

                  if (this.С - this.field_33 > 300) {
                     this.method_34(свМ);
                  }
                  break;
               case WAIT_PVP_HEAD:
                  long var8 = System.nanoTime();
                  if (var8 < this.Ъ) {
                     return;
                  }

                  this.Ъ = var8 + 200000000L;
                  if (MC.gui.screen() instanceof AbstractContainerScreen var4
                     && method_43b__String_10kvj7p(var4.getTitle().getString()).contains(свп)
                     && MC.gameMode != null) {
                     for (Slot var6 : var4.getMenu().slots) {
                        if (var6.container != MC.player.getInventory()) {
                           String var7 = this.о(var6);
                           if (var7 != null && (this.field_412__String_10kvj7p == null || this.field_412__String_10kvj7p.equalsIgnoreCase(var7))) {
                              if (this.field_412__String_10kvj7p == null) {
                                 this.field_412__String_10kvj7p = var7;
                                 ChatMessages.show(
                                    "HomeScanner: запомнил игрока " + this.field_412__String_10kvj7p + ". До конца запуска выбираю только его голову."
                                 );
                              }

                              this.field_417__AtomicInteger_1do1f3b.set(0);
                              this.field_33 = this.С;
                              this.field_417__HomeScannerModule_C_2lhN2vxDK7aTrwkO_1ljy9ub = HomeScannerModule.ScanPhase.WAIT_PVP_TELEPORT;
                              MC.gameMode.handleContainerInput(var4.getMenu().containerId, var6.index, 0, ContainerInput.PICKUP, MC.player);
                              return;
                           }
                        }
                     }
                  }
                  break;
               case WAIT_PVP_TELEPORT:
                  if (this.field_417__AtomicInteger_1do1f3b.getAndSet(0) > 0) {
                     this.衣 = this.С + 3;
                     this.field_417__HomeScannerModule_C_2lhN2vxDK7aTrwkO_1ljy9ub = HomeScannerModule.ScanPhase.SETTLE_PVP;
                  } else if (this.С - this.field_33 > 300) {
                     this.method_34(свЫ);
                  }
                  break;
               case SETTLE_PVP:
                  if (this.С - this.field_33 > 300) {
                     this.method_34(св诶);
                     return;
                  }

                  if (this.field_417__AtomicInteger_1do1f3b.getAndSet(0) > 0) {
                     this.衣 = this.С + 3;
                  }

                  if (this.С < this.衣 || MC.gui.screen() instanceof AbstractContainerScreen) {
                     return;
                  }

                  String var2 = "pvp" + this.д;
                  MC.getConnection().sendCommand("sethome " + var2);
                  this.必.remove(var2);
                  this.Я西();
                  this.field_31++;
                  ChatMessages.show("HomeScanner: отправлено /sethome " + var2 + " (" + this.д + "/" + this.И + ").");
                  this.Х = this.С + 30;
                  this.field_417__HomeScannerModule_C_2lhN2vxDK7aTrwkO_1ljy9ub = HomeScannerModule.ScanPhase.NEXT_PVP;
                  break;
               case NEXT_PVP:
                  if (this.С < this.Х) {
                     return;
                  }

                  this.д++;
                  if (this.д > this.И) {
                     this.field_897f__boolean = false;
                     this.field_41a__boolean = false;
                     this.field_417__HomeScannerModule_C_2lhN2vxDK7aTrwkO_1ljy9ub = HomeScannerModule.ScanPhase.IDLE;
                     ChatMessages.show(
                        "HomeScanner: готово! Отправлено команд /sethome: " + this.field_31 + ". Для обновления координат: .findpos scan " + this.И + "."
                     );
                  } else {
                     this.field_417__HomeScannerModule_C_2lhN2vxDK7aTrwkO_1ljy9ub = HomeScannerModule.ScanPhase.OPEN_PVP;
                  }
            }
         } else {
            ChatMessages.show(свю);
            this.field_897f__boolean = false;
            this.field_41a__boolean = false;
            this.field_417__HomeScannerModule_C_2lhN2vxDK7aTrwkO_1ljy9ub = HomeScannerModule.ScanPhase.IDLE;
         }
      }
   }

   private String о(Slot var1) {
      ItemStack var2 = var1.getItem();
      if (!var2.is(Items.PLAYER_HEAD)) {
         return null;
      } else {
         String var3 = var2.getHoverName().getString().replaceAll(св西, "").strip();
         if (var3.matches(свК) && !var3.equalsIgnoreCase(MC.player.getGameProfile().name())) {
            ItemLore var4 = (ItemLore)var2.get(DataComponents.LORE);
            if (var4 == null) {
               return null;
            } else {
               return var4.lines().stream().map(var0 -> method_43b__String_10kvj7p(var0.getString())).anyMatch(var0 -> var0.contains(свИ)) ? var3 : null;
            }
         } else {
            return null;
         }
      }
   }

   private void о(PacketReceiveEvent var1) {
      if (this.field_897f__boolean
         && (
            this.field_417__HomeScannerModule_C_2lhN2vxDK7aTrwkO_1ljy9ub == HomeScannerModule.ScanPhase.WAIT_TELEPORT
               || this.field_417__HomeScannerModule_C_2lhN2vxDK7aTrwkO_1ljy9ub == HomeScannerModule.ScanPhase.WAIT_PVP_TELEPORT
               || this.field_417__HomeScannerModule_C_2lhN2vxDK7aTrwkO_1ljy9ub == HomeScannerModule.ScanPhase.SETTLE_PVP
         )
         && var1.getPacket() instanceof ClientboundPlayerPositionPacket) {
         this.field_417__AtomicInteger_1do1f3b.incrementAndGet();
      }
   }

   public void Я8() {
      if (this.field_897f__boolean) {
         this.Яо();
      }

      this.Ял();
      this.必.clear();
      this.Я西();
      ChatMessages.show(св8);
   }

   private String Д() {
      return MC.level.dimension().toString();
   }

   private static int method_38(String var0) {
      try {
         return Integer.parseInt(var0.substring(3));
      } catch (RuntimeException var2) {
         return Integer.MAX_VALUE;
      }
   }

   public void Я衣() {
      this.Ял();
      if (this.必.isEmpty()) {
         ChatMessages.show(св6);
      } else {
         ChatMessages.show("HomeScanner: сохранено " + this.必.size() + " домов:");
         this.必
            .values()
            .stream()
            .sorted(Comparator.comparingInt(var0 -> method_38(var0.name())))
            .forEach(var0 -> ChatMessages.show(String.format(Locale.ROOT, св9, var0.name(), var0.x(), var0.y(), var0.z(), var0.dimension())));
      }
   }

   public void ЯЯ() {
      this.method_31(false);
   }

   public static record HomeEntry(String name, double x, double y, double z, String dimension) {
      public double horizontalDistance(double var1, double var3) {
         return Math.hypot(this.x - var1, this.z - var3);
      }
   }

   private static enum ScanPhase {
      IDLE,
      SEND,
      WAIT_TELEPORT,
      SETTLE,
      OPEN_PVP,
      WAIT_PVP_MENU,
      WAIT_PVP_HEAD,
      WAIT_PVP_TELEPORT,
      SETTLE_PVP,
      NEXT_PVP;
   }
}
