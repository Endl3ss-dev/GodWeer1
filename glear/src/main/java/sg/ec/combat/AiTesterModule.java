package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class AiTesterModule extends Module {
   private static final double ЗС = 6.0;
   private static final double Зд = 0.0;
   private final KeybindSetting recordKeybindSetting;
   private boolean Нц;
   private BufferedWriter а;
   private int сЪ;
   private int сй;
   private int сЯ;
   private long Зу;
   private boolean ЩЕ;
   private double ЗИ;
   private double З9;
   private double Зк;
   private double З3;
   private double З衣;
   private long ЗI;
   private double ЗХ;
   private double[] field_444__doubleArray1;
   private double[] л;
   private long Зы;
   private double З1;
   private double Зн;
   private double З_;
   private double З0;
   private long Зш;
   private long Зц;
   private Player field_444__Player_z1vgfo;
   private final EventListener<InputKeyEvent> inputKeyEventListener;
   private final EventListener<Frame40HzEvent> frame40HzEventListener;
   private static final String MODULE_NAME = new String("AiTester");
   private static final String MODULE_DESCRIPTION = new String("Функция для разработчиков");
   private static final String ЩНе = new String("Record Bind");
   private static final long ЩНМ = Long.MIN_VALUE;
   private static final String ЩНч = new String("dimasik");
   private static final String ЩНп = new String("aim_gru40");
   private static final String ЩНЫ = new String("session_%03d.csv");
   private static final String ЩН诶 = new String("session_%03d.csv");
   private static final String ЩНБ = new String(
      "session,episode,step,err_yaw,err_pitch,dyaw,dpitch,game_tick,time_ms,distance,pre_dyaw,pre_dpitch,player_vside,player_vup,player_vfwd,target_vside,target_vup,target_vfwd,target_size_yaw,target_size_pitch,attack_cooldown\n"
   );
   private static final long ЩН西 = 40L;
   private static final String ЩНК = new String("%d,%d,%d,%.5f,%.5f,%.5f,%.5f,%d,%.2f,%.3f,%.5f,%.5f,%.5f,%.5f,%.5f,%.5f,%.5f,%.5f,%.4f,%.4f,%.4f\n");
   private static final double ЩН弟 = 1000000.0;
   private static final double ЩНО = 7.5;
   private static final double ЩНВ = 60.0;
   private static final double ЩНЬ = 6.0;
   private static final double ЩНУ = 1.0E-4;
   private static final double ЩНб = -1.0;

   public AiTesterModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.recordKeybindSetting = new KeybindSetting(ЩНе, -1);
      this.Нц = false;
      this.Зц = Long.MIN_VALUE;
      this.inputKeyEventListener = this::衣;
      this.frame40HzEventListener = this::Е;
      this.addSettings(new Setting[]{this.recordKeybindSetting});
   }

   private void method_35_43b() {
      if (this.сЯ > 0) {
         this.сй++;
      }

      this.сЯ = 0;
      this.ЩЕ = false;
      this.field_444__Player_z1vgfo = null;
   }

   public void 衣(InputKeyEvent var1) {
      if (MC.gui.screen() == null && var1.getAction() == 1 && var1.getKeyCode() == this.recordKeybindSetting.getValue()) {
         if (this.Нц) {
            this.method_35_435();
         } else {
            this.method_35_443();
         }
      }
   }

   private void method_35_435() {
      if (this.Нц) {
         this.Нц = false;
         this.method_35_43b();

         try {
            this.а.close();
         } catch (IOException var2) {
         }

         this.а = null;
         ChatMessages.show("Stopped recording, " + this.Зу + " steps (~" + this.Зу / 40L + " s) in session " + this.сЪ + ". Обучить: .neuro train");
      }
   }

   private void method_35_443() {
      Path var1 = MC.gameDirectory.toPath().resolve(ЩНч).resolve(ЩНп);

      try {
         Files.createDirectories(var1);
         this.сЪ = 0;

         while (Files.exists(var1.resolve(String.format(ЩНЫ, this.сЪ)))) {
            this.сЪ++;
         }

         this.а = Files.newBufferedWriter(var1.resolve(String.format(ЩН诶, this.сЪ)), StandardCharsets.UTF_8);
         this.а.write(ЩНБ);
      } catch (IOException var3) {
         ChatMessages.show("Recording failed: " + var3.getMessage());
         return;
      }

      this.Зу = 0L;
      this.сй = 0;
      this.Зы = System.nanoTime();
      this.method_35_43b();
      this.Нц = true;
      ChatMessages.show("Started recording, session " + this.сЪ);
   }

   private Player method_41d__Player_z1vgfo() {
      if (this.field_444__Player_z1vgfo != null && this.К(this.field_444__Player_z1vgfo, 7.5)) {
         return this.field_444__Player_z1vgfo;
      } else {
         Vec3 var1 = MC.player.getEyePosition();
         Vec3 var2 = MC.player.getLookAngle();
         Player var3 = null;
         double var4 = 60.0;

         for (Entity var7 : MC.level.entitiesForRendering()) {
            if (var7 instanceof Player) {
               Player var8 = (Player)var7;
               if (this.К(var8, 6.0)) {
                  Vec3 var9 = var8.getBoundingBox().getCenter().subtract(var1);
                  double var10 = var9.length();
                  if (!(var10 < 1.0E-4)) {
                     double var12 = Math.toDegrees(Math.acos(AngleStatisticsMath.clamp(var9.dot(var2) / var10, -1.0, 1.0)));
                     if (var12 < var4) {
                        var4 = var12;
                        var3 = var8;
                     }
                  }
               }
            }
         }

         return var3;
      }
   }

   private void method_35_5f() {
      if (MC.player != null && MC.level != null && MC.gui.screen() == null && !MC.player.isSpectator()) {
         double var1 = (double)MC.player.getYRot();
         double var3 = (double)MC.player.getXRot();
         double var5 = this.Зц == this.Зш - 1L ? AngleStatisticsMath.wrapDegrees(var1 - this.З_) : Double.NaN;
         double var7 = this.Зц == this.Зш - 1L ? var3 - this.З0 : Double.NaN;
         this.З_ = var1;
         this.З0 = var3;
         this.Зц = this.Зш;
         if (this.ЩЕ) {
            try {
               double[] var9 = this.field_444__doubleArray1;
               double[] var10 = this.л;
               this.а
                  .write(
                     String.format(
                        Locale.ROOT,
                        ЩНК,
                        this.сЪ,
                        this.сй,
                        this.сЯ,
                        this.ЗИ,
                        this.З9,
                        AngleStatisticsMath.wrapDegrees(var1 - this.З1),
                        var3 - this.Зн,
                        this.ЗI,
                        this.ЗХ,
                        this.Зк,
                        this.З3,
                        this.З衣,
                        var9[0],
                        var9[1],
                        var9[2],
                        var9[3],
                        var9[4],
                        var9[5],
                        var10[1],
                        var10[2],
                        var10[3]
                     )
                  );
               this.Зу++;
               this.сЯ++;
            } catch (IOException var17) {
               ChatMessages.show("Recording failed: " + var17.getMessage());
               this.method_35_435();
               return;
            }

            this.ЩЕ = false;
         }

         Player var18 = this.method_41d__Player_z1vgfo();
         if (var18 == null) {
            this.method_35_43b();
         } else {
            if (var18 != this.field_444__Player_z1vgfo) {
               this.method_35_43b();
               this.field_444__Player_z1vgfo = var18;
            }

            Vec3 var19 = MC.player.getEyePosition();
            Vec3 var11 = this.field_444__Player_z1vgfo.getBoundingBox().getCenter();
            Vec3 var12 = var11.subtract(var19).normalize();
            double var13 = Math.toDegrees(Math.atan2(-var12.x, var12.z));
            double var15 = -Math.toDegrees(Math.asin(var12.y));
            this.field_444__doubleArray1 = NeuroRotationStrategy.В(MC.player, this.field_444__Player_z1vgfo, var13);
            this.л = NeuroRotationStrategy.В(MC.player, this.field_444__Player_z1vgfo, var11);
            this.Зк = this.л[0];
            this.З3 = var5;
            this.З衣 = var7;
            this.ЗI = MC.level.getGameTime();
            this.ЗХ = (double)(System.nanoTime() - this.Зы) / 1000000.0;
            this.ЗИ = AngleStatisticsMath.wrapDegrees(var13 - var1);
            this.З9 = var15 - var3;
            this.З1 = var1;
            this.Зн = var3;
            this.ЩЕ = true;
         }
      } else {
         this.method_35_43b();
      }
   }

   @Override
   public void onDisable() {
      this.method_35_435();
   }

   private boolean К(Player var1, double var2) {
      return var1 != MC.player && var1.isAlive() && !var1.isRemoved() && !var1.isSpectator() && (double)MC.player.distanceTo(var1) <= var2;
   }

   public void Е(Frame40HzEvent var1) {
      this.Зш++;
      if (this.Нц) {
         this.method_35_5f();
      }
   }
}
