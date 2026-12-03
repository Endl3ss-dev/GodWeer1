package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import net.minecraft.client.Minecraft;
import org.slf4j.LoggerFactory;

public abstract class ConfigFile {
   private final String configName;
   private final String extension;
   private final File directory;
   private final File file;
   private static final String DEFAULT_EXTENSION = new String(".conf");
   private static final String ROOT_ENVIRONMENT = new String("DimasikRoot");
   private static final String ROOT_OVERRIDE_ENVIRONMENT = new String("DimasikRoot");
   private static final String PATH_EXTENSION = new String(".conf");
   private static final String LOAD_FAILURE_MESSAGE = new String("Could not load config {}");

   protected String readText() {
      String text = "";

      try {
         text = Files.readString(this.file.toPath());
      } catch (Exception var3) {
         System.out.println(var3.getMessage());
      }

      return text;
   }

   public ConfigFile(String directory, String name) {
      this.extension = DEFAULT_EXTENSION;
      String root = System.getenv(ROOT_ENVIRONMENT) == null ? Minecraft.getInstance().gameDirectory.toString() : System.getenv(ROOT_OVERRIDE_ENVIRONMENT);
      this.directory = new File(root + "/Dimas/", directory);
      this.file = new File(this.directory, name + ".conf");
      this.configName = name;
   }

   protected void writeText(String text) {
      try {
         Files.writeString(this.file.toPath(), text);
      } catch (Exception var3) {
         System.out.println(var3.getMessage());
      }
   }

   protected ConfigFile(Path directory, String name) {
      this.extension = PATH_EXTENSION;
      this.directory = directory.toFile();
      this.file = directory.resolve(name + ".conf").toFile();
      this.configName = name;
   }

   public void load() {
      this.ensureDirectory();

      try {
         this.readContent();
      } catch (Exception var2) {
         LoggerFactory.getLogger(ConfigFile.class).error(LOAD_FAILURE_MESSAGE, this.file, var2);
      }
   }

   protected void writeJson(JsonObject json) {
      String text = new GsonBuilder().setPrettyPrinting().create().toJson(json);

      try {
         Files.writeString(this.file.toPath(), text);
      } catch (Exception var4) {
         System.out.println(var4.getMessage());
      }
   }

   private void ensureDirectory() {
      if (!this.directory.exists()) {
         boolean created = this.directory.mkdirs();
         if (!created) {
            System.out.println("Can't create directory: " + this.directory.getAbsolutePath());
         }
      }
   }

   public void save() {
      this.ensureDirectory();

      try {
         this.writeContent();
         if (this instanceof ModuleConfigFile) {
            DimasikClient.getInstance().getManagers().getConfigs().setActiveConfigName(this.configName);
         }
      } catch (Exception var2) {
         System.out.println(var2.getMessage());
      }
   }

   protected final Path getPath() {
      return this.file.toPath();
   }

   protected abstract void readContent();

   protected abstract void writeContent();
}
