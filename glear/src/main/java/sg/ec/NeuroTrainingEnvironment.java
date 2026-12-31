package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import offline.safety.Disabled;

public final class NeuroTrainingEnvironment implements MinecraftAccess {
   private static final String лР = "/assets/dimasik/neuro/";
   private static final String лз = null;
   private static volatile Process field_41d__Process_nhf8jf;
   private static volatile String лр;
   private static final String Нр2 = new String("dimasik");
   private static final String Нр6 = new String("neuro");
   private static final String Нр8 = new String("os.name");
   private static final String Нрю = new String("win");
   private static final String Нрм = new String("venv");
   private static final String Нрь = new String("Scripts");
   private static final String Нри = new String("python.exe");
   private static final String Нре = new String("bin");
   private static final String НрМ = new String("python");
   private static final String Нрч = new String("dimasik");
   private static final String Нрп = new String("aim_gru40");
   private static final String НрЫ = new String("dimasik");
   private static final String Нр诶 = new String("aim_gru");
   private static final String НрБ = new String("dimasik");
   private static final String Нр西 = new String("aim_gru_old");
   private static final String НрК = new String("dimasik");
   private static final String Нр弟 = new String("aim_gradient");
   private static final String НрО = new String("human-aim-data");
   private static final String НрВ = new String("train.log");
   private static final String НрЬ = new String("Python-окружение не установлено — .neuro setup");
   private static final String НрУ = new String("Окружение готово, обучение не идёт");
   private static final String Нрб = new String("Ничего не запущено");
   private static final String НрС = new String("auto");
   private static final String Нрд = new String("установка окружения");
   private static final String НрИ = new String("os.name");
   private static final String Нр9 = new String("mac");
   private static final String Нрк = new String("cpu");
   private static final String Нр衣 = new String("cu130");
   private static final String Нр1 = new String("cu126");
   private static final double Нр3 = 13.0;
   private static final String Нр_ = new String("rocm7.0");
   private static final double НрХ = 12.6;
   private static final String Нр0 = new String("rocm6.4");
   private static final double Нрн = 12.6;
   private static final String Нру = new String("gpu");
   private static final String НрI = new String("nvidia-smi");
   private static final String Нры = new String("CUDA (?:UMD )?Version:\\s*(\\d+)\\.(\\d+)");
   private static final String Нрш = new String("/opt/rocm");
   private static final String Нрц = new String("rocminfo");
   private static final String НГЕ = new String("-I");
   private static final String НГЗ = new String("-c");
   private static final String НГН = new String("import torch; print(torch.__version__)");
   private static final String НГЩ = new String("Нет Python-окружения — сначала .neuro setup");
   private static final String НГа = new String("Нет записей: запиши игру через AiTester (Record Bind)");
   private static final String НГс = new String("обучение");
   private static final String НГх = new String("last-run");
   private static final String НГ必 = new String("model.pt");
   private static final String НГП = new String("Нет Python-окружения — сначала .neuro setup");
   private static final String НГф = new String("Нет записей: запиши игру через AiTester (Record Bind)");
   private static final String НГл = new String("обучение SAC");
   private static final String НГД = new String("neuro-trainer");
   private static final String НГШ = new String("PYTHONUNBUFFERED");
   private static final String НГР = new String("1");
   private static final String НГз = new String("PYTHONIOENCODING");
   private static final String НГр = new String("utf-8");
   private static final String НГГ = new String("train.log");
   private static final String НГт = new String(" ");
   private static final String НГА = new String("[neuro] ");
   private static final String НГг = new String("[neuro] ");
   private static final String НГЖ = new String("PYTHONIOENCODING");
   private static final String НГЭ = new String("utf-8");
   private static final String НГЙ = new String("py");
   private static final String НГФ = new String("python");
   private static final String НГЮ = new String("python3");
   private static final String НГъ = new String("python3");
   private static final String НГЛ = new String("python");
   private static final String НГO = new String("--version");
   private static final String НГТ = new String("Python 3");
   private static final String НГЧ = new String("train_gru.py");
   private static final String НГв = new String("train_sac.py");
   private static final String НГж = new String("-I");
   private static final String НГщ = new String("--init");
   private static final String НГ7 = new String("--data");
   private static final String НГl = new String("--out");
   private static final String НГо = new String("--work");
   private static final String НГЪ = new String("sac-run");
   private static final String НГй = new String("--kl");
   private static final String НГЯ = new String("train.log");
   private static final String НГЦ = new String("Обучение SAC не удалось, текущая SAC-модель не тронута. См. train.log");
   private static final String НГ4 = new String("train_gru.py");
   private static final String НГя = new String("-I");
   private static final String НГ5 = new String("--data");
   private static final String НГэ = new String("--out");
   private static final String НГ2 = new String("--work");
   private static final String НГ6 = new String("last-run");
   private static final String НГ8 = new String("--aim-weight");
   private static final String НГю = new String("train.log");
   private static final String НГм = new String("Обучение не удалось, текущая модель не тронута. См. train.log");
   private static final String НГь = new String("Не найден Python 3 (python3/python/py) в PATH — установи его и повтори");
   private static final String НГи = new String("venv");
   private static final String НГе = new String("-m");
   private static final String НГМ = new String("venv");
   private static final String НГч = new String("venv");
   private static final String НГп = new String("Видеокарта NVIDIA/AMD не найдена (nvidia-smi / rocminfo). Для CPU: .neuro setup cpu");
   private static final String НГЫ = new String("-m");
   private static final String НГ诶 = new String("pip");
   private static final String НГБ = new String("install");
   private static final String НГ西 = new String("--upgrade");
   private static final String НГК = new String("pip");
   private static final String НГ弟 = new String("~200 МБ");
   private static final String НГО = new String("2–3 ГБ");
   private static final String НГВ = new String("-m");
   private static final String НГЬ = new String("pip");
   private static final String НГУ = new String("uninstall");
   private static final String НГб = new String("-y");
   private static final String НГС = new String("torch");
   private static final String НГд = new String("-m");
   private static final String НГИ = new String("pip");
   private static final String НГ9 = new String("install");
   private static final String НГк = new String("torch");
   private static final String НГ3 = new String("--index-url");
   private static final String НГ衣 = new String("-m");
   private static final String НГХ = new String("pip");
   private static final String НГ1 = new String("install");
   private static final String НГн = new String("numpy");
   private static final String НГ_ = new String("onnx");
   private static final String НГ0 = new String("onnxruntime");
   private static final String НГу = new String("-I");
   private static final String НГI = new String("-c");
   private static final String НГы = new String(
      "import torch\nif torch.cuda.is_available(): print('видеокарта ' + torch.cuda.get_device_name(0))\nelif getattr(torch.backends, 'mps', None) and torch.backends.mps.is_available(): print('видеокарта Apple (MPS)')\nelse: print('CPU')"
   );
   private static final String НГш = new String("?");
   private static final String НГц = new String("cpu");
   private static final String НтЕ = new String("mps");
   private static final NeuroTrainingEnvironment.TorchBackend З = NeuroTrainingEnvironment.TorchBackend.of(НГц);
   private static final NeuroTrainingEnvironment.TorchBackend field_41d__C_5rKCunhBEWjTNxwa_vztUT9qywsAwragH_vp9giy = new NeuroTrainingEnvironment.TorchBackend(
      НтЕ, "", null
   );

   private static String Е(Path var0) {
      String var1 = С(List.of(var0.toString(), НГЕ, НГЗ, НГН));
      return var1 == null ? null : var1.strip();
   }

   public static void оЛ() {
      Ъ(Double.NaN);
   }

   public static Path method_419__Path_cmjjww() {
      return method_412__Path_cmjjww().resolve(НГх).resolve(НГ必);
   }

   private static List<NeuroTrainingEnvironment.TorchBackend> ж(String var0) {
      String var1 = System.getProperty(НрИ, "").toLowerCase(Locale.ROOT);
      if (var1.contains(Нр9)) {
         return List.of(field_41d__C_5rKCunhBEWjTNxwa_vztUT9qywsAwragH_vp9giy);
      } else {
         ArrayList var2 = new ArrayList();
         if (!var0.equals(Нрк)) {
            double var3 = method_32__double();
            if (var3 >= 13.0) {
               var2.add(NeuroTrainingEnvironment.TorchBackend.of(Нр衣));
            }

            if (var3 >= 12.6) {
               var2.add(NeuroTrainingEnvironment.TorchBackend.of(Нр1));
            }

            if (var3 > 0.0 && var3 < 12.6) {
               Мз("Драйвер NVIDIA поддерживает только CUDA " + var3 + " — для обучения на видеокарте обнови драйвер (нужна 12.6+)");
            }

            if (var3 <= 0.0 && !method_33_446() && method_33_411()) {
               var2.add(NeuroTrainingEnvironment.TorchBackend.of(Нр_));
               var2.add(NeuroTrainingEnvironment.TorchBackend.of(Нр0));
            }
         }

         if (!var0.equals(Нру)) {
            var2.add(З);
         }

         return var2;
      }
   }

   public static void оИ() {
      Ма(НрС);
   }

   private static double method_32__double() {
      String var0 = С(List.of(НрI));
      if (var0 == null) {
         return 0.0;
      } else {
         Matcher var1 = Pattern.compile(Нры).matcher(var0);
         return var1.find() ? Double.parseDouble(var1.group(1) + "." + var1.group(2)) : 0.0;
      }
   }

   public static void ок() {
      Process var0 = field_41d__Process_nhf8jf;
      if (var0 != null && var0.isAlive()) {
         var0.descendants().forEach(ProcessHandle::destroy);
         var0.destroy();
         Мз("Остановлено: " + лр);
      } else {
         Мз(Нрб);
      }
   }

   private static void М(String var0, NeuroTrainingEnvironment.CheckedTask var1) {
      лр = var0;
      Thread var2 = new Thread(() -> {
         try {
            Files.createDirectories(method_412__Path_cmjjww());
            var1.ЗТ();
         } catch (Exception var6) {
            Мз("Ошибка (" + var0 + "): " + var6.getMessage());
         } finally {
            field_41d__Process_nhf8jf = null;
            лр = null;
         }
      }, НГД);
      var2.setDaemon(true);
      var2.start();
   }

   public static void Ма(String var0) {
      if (method_33_42a()) {
         Мз("Уже идёт: " + лр);
      } else {
         М(
            Нрд,
            () -> {
               Path var1 = method_444__Path_cmjjww();
               if (!Files.exists(var1)) {
                  String var2 = ю8();
                  if (var2 == null) {
                     Мз(НГь);
                     return false;
                  }

                  Мз("Создаю venv: " + method_412__Path_cmjjww().resolve(НГи));
                  if (м(List.of(var2, НГе, НГМ, method_412__Path_cmjjww().resolve(НГч).toString())) != 0) {
                     return false;
                  }
               }

               List<NeuroTrainingEnvironment.TorchBackend> var8 = ж(var0);
               if (var8.isEmpty()) {
                  Мз(НГп);
                  return false;
               } else if (м(List.of(var1.toString(), НГЫ, НГ诶, НГБ, НГ西, НГК)) != 0) {
                  return false;
               } else {
                  String var3 = Е(var1);
                  NeuroTrainingEnvironment.TorchBackend var4 = null;

                  for (NeuroTrainingEnvironment.TorchBackend var6 : var8) {
                     if (var3 != null && var6 != field_41d__C_5rKCunhBEWjTNxwa_vztUT9qywsAwragH_vp9giy && var3.endsWith(var6.suffix())) {
                        Мз("torch " + var3 + " уже стоит");
                        var4 = var6;
                        break;
                     }

                     Мз(
                        "Ставлю torch ("
                           + var6.name()
                           + ", "
                           + (var6 != З && var6 != field_41d__C_5rKCunhBEWjTNxwa_vztUT9qywsAwragH_vp9giy ? НГО : НГ弟)
                           + ", это несколько минут)..."
                     );
                     if (var3 != null && var6 != field_41d__C_5rKCunhBEWjTNxwa_vztUT9qywsAwragH_vp9giy) {
                        м(List.of(var1.toString(), НГВ, НГЬ, НГУ, НГб, НГС));
                        var3 = null;
                     }

                     ArrayList<String> var7 = new ArrayList<>(List.of(var1.toString(), НГд, НГИ, НГ9, НГк));
                     if (var6.index() != null) {
                        var7.addAll(List.of(НГ3, var6.index()));
                     }

                     if (м(var7) == 0) {
                        var4 = var6;
                        break;
                     }

                     Мз("Не вышло поставить torch " + var6.name());
                  }

                  if (var4 == null) {
                     return false;
                  } else if (м(List.of(var1.toString(), НГ衣, НГХ, НГ1, НГн, НГ_, НГ0)) != 0) {
                     return false;
                  } else {
                     String var9 = С(List.of(var1.toString(), НГу, НГI, НГы));
                     Мз("Окружение готово, обучение пойдёт на: " + (var9 == null ? НГш : var9.strip()) + ". Теперь .neuro train");
                     return true;
                  }
               }
            }
         );
      }
   }

   private static Path method_39(String var0) throws IOException {
      Path var1 = method_412__Path_cmjjww().resolve(var0);

      try (InputStream var2 = NeuroTrainingEnvironment.class.getResourceAsStream("/assets/dimasik/neuro/" + var0)) {
         if (var2 == null) {
            Мз("В сборке нет /assets/dimasik/neuro/" + var0);
            return null;
         }

         Files.copy(var2, var1, StandardCopyOption.REPLACE_EXISTING);
      }

      return var1;
   }

   private static String С(List<String> var0) {
      try {
         ProcessBuilder var1 = new ProcessBuilder(var0).redirectErrorStream(true);
         var1.environment().put(НГЖ, НГЭ);
         Disabled.reject();
         Process var2 = var1.start();
         String var3 = new String(var2.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
         return var2.waitFor() == 0 ? var3 : null;
      } catch (InterruptedException | IOException var41) {
         return null;
      }
   }

   public static void оУ() {
      ц(Double.NaN);
   }

   public static Path method_412__Path_cmjjww() {
      return MC.gameDirectory.toPath().resolve(Нр2).resolve(Нр6);
   }

   private static void Мз(String var0) {
      MC.execute(() -> ChatMessages.show(var0));
   }

   private static String ю8() {
      for (String var1 : method_33_446() ? List.of(НГЙ, НГФ, НГЮ) : List.of(НГъ, НГЛ)) {
         try {
            ProcessBuilder var10000 = new ProcessBuilder(var1, НГO).redirectErrorStream(true);
            Disabled.reject();
            Process var2 = var10000.start();
            String var3 = new String(var2.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            if (var2.waitFor() == 0 && var3.startsWith(НГТ)) {
               return var1;
            }
         } catch (InterruptedException | IOException var5) {
         }
      }

      return null;
   }

   public static String юх() {
      if (method_33_42a()) {
         return "Идёт: " + лр + ". Лог: " + method_412__Path_cmjjww().resolve(НрВ);
      } else {
         return !Files.exists(method_444__Path_cmjjww()) ? НрЬ : НрУ;
      }
   }

   public static void ц(double var0) {
      if (method_33_42a()) {
         Мз("Уже идёт: " + лр);
      } else {
         Path var2 = method_444__Path_cmjjww();
         if (!Files.exists(var2)) {
            Мз(НГЩ);
         } else {
            List<Path> var3 = ба();
            if (var3.isEmpty()) {
               Мз(НГа);
            } else {
               М(
                  НГс,
                  () -> {
                     Path var4 = method_39(НГ4);
                     if (var4 == null) {
                        return false;
                     } else {
                        ArrayList<String> var5 = new ArrayList<>(List.of(var2.toString(), НГя, var4.toString(), НГ5));
                        var3.forEach(var1x -> var5.add(var1x.toString()));
                        var5.addAll(
                           List.of(НГэ, NeuroRotationStrategy.method_437__Path_cmjjww().toString(), НГ2, method_412__Path_cmjjww().resolve(НГ6).toString())
                        );
                        if (!Double.isNaN(var0)) {
                           var5.addAll(List.of(НГ8, String.valueOf(var0)));
                        }

                        Мз("Обучение запущено. Подробности: " + method_412__Path_cmjjww().resolve(НГю));
                        if (м(var5) != 0) {
                           Мз(НГм);
                           return false;
                        } else {
                           MC.execute(() -> ChatMessages.show(NeuroRotationStrategy.method_41d__String_10kvj7p()));
                           return true;
                        }
                     }
                  }
               );
            }
         }
      }
   }

   private static int м(List<String> var0) throws InterruptedException, IOException {
      ProcessBuilder var1 = new ProcessBuilder(var0).directory(method_412__Path_cmjjww().toFile()).redirectErrorStream(true);
      var1.environment().put(НГШ, НГР);
      var1.environment().put(НГз, НГр);
      Disabled.reject();
      Process var2 = var1.start();
      field_41d__Process_nhf8jf = var2;

      try (
         BufferedReader var3 = new BufferedReader(new InputStreamReader(var2.getInputStream(), StandardCharsets.UTF_8));
         BufferedWriter var4 = Files.newBufferedWriter(
            method_412__Path_cmjjww().resolve(НГГ), StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND
         );
      ) {
         var4.write("$ " + String.join(НГт, var0) + "\n");

         String var5;
         while ((var5 = var3.readLine()) != null) {
            var4.write(var5);
            var4.newLine();
            var4.flush();
            if (var5.startsWith(НГА)) {
               Мз(var5.substring(НГг.length()));
            }
         }
      }

      return var2.waitFor();
   }

   private static Path method_444__Path_cmjjww() {
      Path var0 = method_412__Path_cmjjww().resolve(Нрм);
      return method_33_446() ? var0.resolve(Нрь).resolve(Нри) : var0.resolve(Нре).resolve(НрМ);
   }

   private static boolean method_33_446() {
      return System.getProperty(Нр8, "").toLowerCase(Locale.ROOT).contains(Нрю);
   }

   private NeuroTrainingEnvironment() {
   }

   public static void Ъ(double var0) {
      if (method_33_42a()) {
         Мз("Уже идёт: " + лр);
      } else {
         Path var2 = method_444__Path_cmjjww();
         if (!Files.exists(var2)) {
            Мз(НГП);
         } else if (!Files.exists(method_419__Path_cmjjww())) {
            Мз("Нет весов обычной модели (" + method_419__Path_cmjjww() + ") — сначала .neuro train");
         } else {
            List<Path> var3 = ба();
            if (var3.isEmpty()) {
               Мз(НГф);
            } else {
               М(
                  НГл,
                  () -> {
                     if (method_39(НГЧ) == null) {
                        return false;
                     } else {
                        Path var4 = method_39(НГв);
                        if (var4 == null) {
                           return false;
                        } else {
                           ArrayList<String> var5 = new ArrayList<>(
                              List.of(var2.toString(), НГж, var4.toString(), НГщ, method_419__Path_cmjjww().toString(), НГ7)
                           );
                           var3.forEach(var1x -> var5.add(var1x.toString()));
                           var5.addAll(
                              List.of(НГl, NeuroRotationStrategy.method_440__Path_cmjjww().toString(), НГо, method_412__Path_cmjjww().resolve(НГЪ).toString())
                           );
                           if (!Double.isNaN(var0)) {
                              var5.addAll(List.of(НГй, String.valueOf(var0)));
                           }

                           Мз("Обучение SAC запущено. Подробности: " + method_412__Path_cmjjww().resolve(НГЯ));
                           if (м(var5) != 0) {
                              Мз(НГЦ);
                              return false;
                           } else {
                              MC.execute(() -> ChatMessages.show(NeuroRotationStrategy.у()));
                              return true;
                           }
                        }
                     }
                  }
               );
            }
         }
      }
   }

   public static List<Path> ба() {
      Path var0 = MC.gameDirectory.toPath();
      ArrayList var1 = new ArrayList();

      for (Path var3 : List.of(
         var0.resolve(Нрч).resolve(Нрп), var0.resolve(НрЫ).resolve(Нр诶), var0.resolve(НрБ).resolve(Нр西), var0.resolve(НрК).resolve(Нр弟), var0.resolve(НрО)
      )) {
         if (Files.isDirectory(var3)) {
            var1.add(var3);
         }
      }

      return var1;
   }

   private static boolean method_33_411() {
      return Files.isDirectory(Path.of(Нрш)) || С(List.of(Нрц)) != null;
   }

   public static boolean method_33_42a() {
      Process var0 = field_41d__Process_nhf8jf;
      return лр != null || var0 != null && var0.isAlive();
   }

   private interface CheckedTask {
      boolean ЗТ() throws Exception;
   }

   private static record TorchBackend(String name, String suffix, String index) {
      static NeuroTrainingEnvironment.TorchBackend of(String var0) {
         return new NeuroTrainingEnvironment.TorchBackend(var0, "+" + var0, "https://download.pytorch.org/whl/" + var0);
      }
   }
}
