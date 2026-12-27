package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public final class WaypointManager implements MinecraftAccess {
   private static final String CONFIG_DIRECTORY = new String("dimasik");
   private final List<Waypoint> waypoints = new ArrayList<>();
   private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
   private final Path file;
   private final EventListener<HudRenderEvent> renderListener;
   private boolean initialized;
   private static final String FILE_NAME = new String("waypoints.json");
   private static final String BADGE_TEXT = new String("WAY");
   private static final String SAVE_NAME_KEY = new String("name");
   private static final float ЕрХ = 16.0F;
   private static final float Ер1 = 12.0F;
   private static final float Ерн = 12.0F;
   private static final float Ер_ = 16.0F;
   private static final float Ер0 = 32.0F;
   private static final float Еру = 0.5F;
   private static final float ЕрI = 0.5F;
   private static final float Еры = 10.0F;
   private static final float Ерш = 16.0F;
   private static final float Ерц = 11.0F;
   private static final float ЕГЕ = 6.0F;
   private static final float ЕГЗ = 7.0F;
   private static final float ЕГН = 9.0F;
   private static final double ЕГЩ = 255.0;
   private static final float ЕГа = 12.0F;
   private static final float ЕГс = 11.0F;
   private static final float ЕГх = 0.5F;
   private static final String SAVE_X_KEY = new String("x");
   private static final String SAVE_Y_KEY = new String("y");
   private static final String SAVE_Z_KEY = new String("z");
   private static final String LOAD_NAME_KEY = new String("name");
   private static final String LOAD_X_KEY = new String("x");
   private static final String LOAD_Y_KEY = new String("y");
   private static final String LOAD_Z_KEY = new String("z");
   private static final WaypointManager INSTANCE = new WaypointManager();

   public void load() {
      this.waypoints.clear();
      if (Files.exists(this.file)) {
         try {
            for (JsonElement element : JsonParser.parseString(Files.readString(this.file, StandardCharsets.UTF_8)).getAsJsonArray()) {
               JsonObject object = element.getAsJsonObject();
               this.waypoints
                  .add(
                     new Waypoint(
                        object.get(LOAD_NAME_KEY).getAsString(),
                        new BlockPos(object.get(LOAD_X_KEY).getAsInt(), object.get(LOAD_Y_KEY).getAsInt(), object.get(LOAD_Z_KEY).getAsInt())
                     )
                  );
            }
         } catch (Exception var4) {
            this.waypoints.clear();
         }
      }
   }

   public WaypointManager() {
      this.file = FabricLoader.getInstance().getConfigDir().resolve(CONFIG_DIRECTORY).resolve(FILE_NAME);
      this.renderListener = this::render;
   }

   public Optional<Waypoint> find(String name) {
      return this.waypoints.stream().filter(var1x -> var1x.name().equalsIgnoreCase(name)).findFirst();
   }

   public void initialize() {
      if (!this.initialized) {
         this.initialized = true;
         this.load();
         DimasikClient.getInstance().getEventBus().register(this);
      }
   }

   public int clear() {
      int count = this.waypoints.size();
      this.waypoints.clear();
      this.save();
      return count;
   }

   public static WaypointManager getInstance() {
      return INSTANCE;
   }

   public boolean remove(String name) {
      boolean removed = this.waypoints.removeIf(var1x -> var1x.name().equalsIgnoreCase(name));
      if (removed) {
         this.save();
      }

      return removed;
   }

   public void save() {
      try {
         Files.createDirectories(this.file.getParent());
         JsonArray array = new JsonArray();

         for (Waypoint waypoint : this.waypoints) {
            JsonObject object = new JsonObject();
            object.addProperty(SAVE_NAME_KEY, waypoint.name());
            object.addProperty(SAVE_X_KEY, waypoint.pos().getX());
            object.addProperty(SAVE_Y_KEY, waypoint.pos().getY());
            object.addProperty(SAVE_Z_KEY, waypoint.pos().getZ());
            array.add(object);
         }

         Files.writeString(this.file, this.gson.toJson(array), StandardCharsets.UTF_8);
      } catch (Exception var5) {
      }
   }

   public List<Waypoint> getWaypoints() {
      return List.copyOf(this.waypoints);
   }

   public boolean add(String name, BlockPos position) {
      if (this.find(name).isPresent()) {
         return false;
      } else {
         this.waypoints.add(new Waypoint(name, position));
         this.save();
         return true;
      }
   }

   private void render(HudRenderEvent event) {
      if (!UnhookState.诶Б() && MC.player != null && MC.level != null && !this.waypoints.isEmpty()) {
         for (Waypoint waypoint : this.waypoints) {
            Vec3 center = Vec3.atCenterOf(waypoint.pos());
            Vector2f screenPosition = ScreenProjection.projectToScreen(center);
            if (screenPosition != null) {
               double distance = MC.player.position().distanceTo(center);
               String badge = BADGE_TEXT;
               String name = waypoint.name();
               String distanceLabel = Math.round(distance) + "м";
               float badgeWidth = GuiRenderContext.getTextWidth(SdfFonts.medium(), badge, 10);
               float nameWidth = GuiRenderContext.getTextWidth(SdfFonts.medium(), name, 13);
               float distanceWidth = GuiRenderContext.getTextWidth(SdfFonts.regular(), distanceLabel, 11);
               float width = 16.0F + badgeWidth + 12.0F + nameWidth + 12.0F + distanceWidth + 16.0F;
               float height = 32.0F;
               float x = screenPosition.x - width * 0.5F;
               float y = screenPosition.y - height * 0.5F;
               GuiRenderContext.drawPanel(x, y, width, height, 10.0F);
               float badgeX = x + 16.0F;
               GuiRenderContext.drawText(SdfFonts.medium(), badge, badgeX, y + 11.0F, 11, ThemeEditor.Я(ThemeColorRole.MAIN));
               float separatorX = badgeX + badgeWidth + 6.0F;
               float nameX = separatorX + 7.0F;
               GuiRenderContext.drawText(SdfFonts.medium(), name, nameX, y + 9.0F, 13, ColorUtils.packArgb(235, 239, 247, 255.0));
               GuiRenderContext.drawText(
                  SdfFonts.regular(), distanceLabel, nameX + nameWidth + 12.0F, y + 11.0F, 11, ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), 0.5F)
               );
            }
         }
      }
   }
}
