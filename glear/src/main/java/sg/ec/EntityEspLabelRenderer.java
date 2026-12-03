package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.textures.GpuTextureView;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import net.minecraft.ChatFormatting;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public final class EntityEspLabelRenderer implements MinecraftAccess {
   private static final long Щд = 1000L;
   private static final long ЩИ = 0L;
   private static final long Щ9 = 0L;
   private static final float аХO = 0.001F;
   private static final float аХТ = 0.001F;
   private static final float аХЧ = 0.001F;
   private static final long аХв = 50L;
   private static final float аХж = 100.0F;
   private static final float аХщ = 0.5F;
   private static final float аХ7 = 256.0F;
   private static final float лЖ = 0.0F;
   private static final float лЭ = 0.0F;
   private static final float лЙ = 0.0F;
   private static final float лФ = 0.0F;
   private static final float аХl = 0.5F;
   private final Function<Entity, EntityEspCategorySettings> settingsResolver;
   private final Map<Integer, EntityEspLabelRenderer.CachedEntry> entries = new HashMap<>();
   private final List<EntityEspLabelRenderer.CachedEntry> visibleEntries = new ArrayList<>();
   private long nextEntityRefresh;
   private EntityEspLabelRenderer.LabelState previewState;
   private ClientLevel cachedLevel;
   private static final float аХо = 26.0F;
   private static final float аХЪ = 24.0F;
   private static final float аХй = 18.0F;
   private static final float аХЯ = 26.0F;
   private static final float аХЦ = 0.001F;
   private static final float аХ4 = 0.5F;
   private static final float аХя = 0.5F;
   private static final float аХ5 = 7.0F;
   private static final float аХэ = 7.0F;
   private static final float аХ2 = 0.22F;
   private static final float аХ6 = 5.0F;
   private static final float аХ8 = 4.0F;
   private static final String аХю = new String("N");
   private static final float аХм = 3.5F;
   private static final float аХь = 7.5F;
   private static final float аХи = 6.0F;
   private static final float аХе = 7.0F;
   private static final float аХМ = 14.0F;
   private static final float аХч = 11.8125F;
   private static final float аХп = 18.0F;
   private static final float аХЫ = 6.0F;
   private static final float аХ诶 = 8.0F;
   private static final String аХБ = new String("E");
   private static final float аХ西 = 5.0F;
   private static final float аХК = 3.0F;
   private static final float аХ弟 = 6.0F;
   private static final float аХО = 0.5F;
   private static final float аХВ = 11.0F;
   private static final float аХЬ = 22.0F;
   private static final float аХУ = 4.0F;
   private static final float аХб = 5.0F;
   private static final float аХС = 3.0F;
   private static final float аХд = 28.0F;
   private static final float аХИ = 24.0F;
   private static final float аХ9 = 0.5F;
   private static final float аХк = 24.0F;
   private static final float аХ3 = 6.0F;
   private static final float аХ衣 = 28.0F;
   private static final float аХХ = 24.0F;
   private static final float аХ1 = 24.0F;
   private static final float аХн = 12.0F;
   private static final float аХ_ = 12.0F;
   private static final float аХ0 = 10.0F;
   private static final double аХу = 255.0;
   private static final float аХI = 0.5F;
   private static final float аХы = 10.0F;
   private static final float аХш = 18.0F;
   private static final String аХц = new String("E");
   private static final float а1Е = 5.0F;
   private static final float а1З = 6.0F;
   private static final float а1Н = 8.0F;
   private static final float а1Щ = 3.0F;
   private static final float а1а = 5.0F;
   private static final float а1с = 18.0F;
   private static final float а1х = 26.0F;
   private static final long а1必 = 50L;
   private static final long а1П = 250L;
   private static final long а1ф = 250L;
   private static final String а1л = new String(" / ");
   private static final float а1Д = 10.0F;
   private static final float а1Ш = 10.0F;
   private static final float а1Р = 1.2F;
   private static final float а1з = 1.2F;
   private static final double а1р = 0.25;
   private static final double а1Г = 0.25;
   private static final float а1т = 26.0F;
   private static final float а1А = 26.0F;
   private static final String а1г = new String("Sh");
   private static final String а1Ж = new String("Pr");
   private static final float а1Э = 0.001F;
   private static final float а1Й = 5.0F;
   private static final float а1Ф = 0.125F;
   private static final String а1Ю = new String("dimasik");
   private static final String а1ъ = new String("textures/pulse/icon.png");
   private static final double а1Л = 255.0;
   private static final Vector4f headRadii = new Vector4f(5.0F);
   private static final Vector4f headUvRect = new Vector4f(0.125F);
   private static final Vector4i whiteColors = new Vector4i(-1);
   private static final Identifier clientBadgeTexture = Identifier.fromNamespaceAndPath(а1Ю, а1ъ);
   private static final Vector4f squareRadii = new Vector4f(0.0F);
   private static final EquipmentSlot[] equipmentSlots = new EquipmentSlot[]{
      EquipmentSlot.OFFHAND, EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET, EquipmentSlot.MAINHAND
   };
   private static final Comparator<EntityEspLabelRenderer.CachedEntry> farToNear = Comparator.comparingDouble(var0 -> -var0.state.distanceSquared);
   private static final int friendColor = ColorUtils.packArgb(64, 255, 64, 255.0);

   private Component getDisplayName(LivingEntity entity) {
      if (entity instanceof Player player && NameProtectText.isEnabled()) {
         boolean self = MC.player != null && Objects.equals(player.getUUID(), MC.player.getUUID());
         Component name = player.getDisplayName();
         return self ? NameProtectText.protectSelfName(name) : NameProtectText.К(name);
      }

      return NameProtectText.protectComponent(entity.getDisplayName());
   }

   private float measureText(Component text, int size) {
      float[] width = new float[]{0.0F};
      text.visit((var2x, var3x) -> {
         width[0] += SdfFonts.medium().getRenderer().getWidth(var3x, (float)size, 0.0F);
         return Optional.empty();
      }, Style.EMPTY);
      return width[0];
   }

   private void drawText(String text, float x, float y, int size, int color) {
      GuiDrawing.drawText(SdfFonts.medium(), text, x, y, size, color);
   }

   private void drawComponent(Component text, float x, float y, int size, int color) {
      GuiDrawing.drawText(SdfFonts.medium(), text, x, y, size, color);
   }

   public void clear() {
      this.entries.clear();
      this.visibleEntries.clear();
      this.nextEntityRefresh = 0L;
      this.previewState = null;
      this.cachedLevel = null;
   }

   public Collection<EntityEspLabelRenderer.CachedEntry> getCachedEntries() {
      return List.copyOf(this.entries.values());
   }

   private EntityEspLabelRenderer.LabelBounds renderNameTag(EntityEspLabelRenderer.LabelState state, LivingEntity entity) {
      EntityEspLabelRenderer.NameTagLayout layout = state.nameTagLayout;
      if (layout == null) {
         state.nameTagLayout = layout = this.createNameTagLayout(state);
      }

      float x = state.screenX - layout.width * 0.5F;
      float y = state.screenY - layout.height * 0.5F;
      int accentColor = ThemeEditor.Я(ThemeColorRole.MAIN);
      int textColor = ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT);
      int healthColor = state.isFriend() ? friendColor : accentColor;
      GuiDrawing.drawWindowBackground(x, y, layout.width, layout.height, 7.0F);
      if (state.isFriend()) {
         GuiDrawing.drawRoundedRect(x, y, layout.width, layout.height, 7.0F, ColorUtils.withOpacity(friendColor, 0.22F));
      }

      float cursorX = x + 5.0F;
      GpuTextureView headTexture = state.headTexture;
      if (entity instanceof Player && headTexture != null && !headTexture.isClosed()) {
         GuiDrawing.drawFlippedTextureNearest(cursorX, y + 4.0F, layout.headSize, layout.headSize, headRadii, headUvRect, whiteColors, headTexture);
      } else {
         this.drawIcon(аХю, cursorX + 3.5F, y + 7.5F, layout.iconSize, accentColor);
      }

      cursorX += layout.headSize + 6.0F;
      if (state.clientBadge) {
         GuiDrawing.drawTexture(cursorX, y + 7.0F, 14.0F, 11.8125F, squareRadii, whiteColors, clientBadgeTexture);
         cursorX += 18.0F;
      }

      this.drawComponent(state.displayName, cursorX, y + 6.0F, layout.fontSize, -1);
      cursorX += layout.nameWidth + 8.0F;
      this.drawIcon(аХБ, cursorX, y + 5.0F, layout.healthIconSize, healthColor);
      cursorX += layout.healthIconWidth + 3.0F;
      this.drawText(state.healthText, cursorX, y + 6.0F, layout.fontSize, textColor);
      return new EntityEspLabelRenderer.LabelBounds(x, y, layout.width, layout.height);
   }

   private void refreshMetadata(EntityEspLabelRenderer.LabelState state, long now) {
      Language language = Language.getInstance();
      boolean languageChanged = state.language != language;
      boolean privacyEnabled = NameProtectText.isEnabled();
      boolean privacyChanged = privacyEnabled != state.privacyEnabled;
      if (languageChanged || privacyChanged || now >= state.nextMetadataRefresh) {
         state.language = language;
         state.privacyEnabled = privacyEnabled;
         if (languageChanged) {
            for (EntityEspLabelRenderer.EquipmentCache equipment : state.equipmentCaches) {
               if (equipment != null) {
                  equipment.enchantmentsValid = false;
               }
            }
         }

         state.nextMetadataRefresh = now + 50L;
         Entity entity = state.entity;
         if (entity instanceof LivingEntity livingEntity) {
            if (state.settings.getNameTag().getValue()) {
               boolean layoutDirty;
               boolean var10000;
               label108: {
                  layoutDirty = languageChanged || privacyChanged || state.nameTagLayout == null;
                  if (livingEntity instanceof Player player
                     && state.settings.getClientBadge() != null
                     && state.settings.getClientBadge().getValue()
                     && DimasikClient.getInstance().getManagers().getModules().getPulseEmu().西(player)) {
                     var10000 = true;
                     break label108;
                  }

                  var10000 = false;
               }

               boolean hasClientBadge = var10000;
               layoutDirty |= state.clientBadge != hasClientBadge;
               state.clientBadge = hasClientBadge;
               if (layoutDirty || now >= state.nextNameRefresh) {
                  state.nextNameRefresh = now + 250L;
                  Component displayName = this.getDisplayName(livingEntity);
                  layoutDirty |= !state.displayName.equals(displayName);
                  state.displayName = displayName;
                  state.headTexture = livingEntity instanceof Player ? RenderTextureUtils.getEntityTextureView(livingEntity) : null;
               }

               int health = Math.max(0, Math.round(EntityHealthUtils.getHealth(livingEntity)));
               if (health != state.health || state.healthText.isEmpty()) {
                  state.health = health;
                  state.healthText = Integer.toString(health);
                  layoutDirty = true;
               }

               if (layoutDirty) {
                  state.nameTagLayout = this.createNameTagLayout(state);
               }
            }

            this.refreshEquipment(state, livingEntity, languageChanged);
         } else if (entity instanceof ItemEntity itemEntity) {
            ItemStack itemStack = itemEntity.getItem();
            if (languageChanged || privacyChanged || now >= state.nextNameRefresh || !ItemStack.matches(itemStack, state.itemStack)) {
               state.nextNameRefresh = now + 250L;
               state.itemStack = itemStack.copy();
               Component itemName = itemStack.getHoverName();
               if (!itemStack.has(DataComponents.CUSTOM_NAME) && itemName.getStyle().getColor() == null) {
                  ChatFormatting rarityColor = itemStack.getRarity().color();
                  itemName = itemName.copy().withStyle(rarityColor == null ? ChatFormatting.WHITE : rarityColor);
               }

               state.displayName = NameProtectText.protectComponent(itemName);
               state.itemCount = itemStack.getCount();
               MutableComponent label = state.displayName.copy();
               if (state.itemCount > 1) {
                  label.append(Component.literal(а1л).setStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY)));
                  label.append(Component.literal(state.itemCount + "x").setStyle(Style.EMPTY.withColor(ChatFormatting.RED)));
               }

               state.itemLabel = label;
               state.itemLabelWidth = GuiRenderContext.getTextWidth(SdfFonts.medium(), label.getString(), 12) + 10.0F;
            }
         }
      }
   }

   public EntityEspLabelRenderer(Function<Entity, EntityEspCategorySettings> settingsResolver) {
      this.settingsResolver = settingsResolver;
   }

   private void refreshEquipment(EntityEspLabelRenderer.LabelState state, LivingEntity entity, boolean languageChanged) {
      if (state.settings.getArmor() != null && state.settings.getArmor().getValue()) {
         boolean showEnchantments = state.settings.getEnchantments() != null && state.settings.getEnchantments().getValue();
         state.equipment.clear();
         state.enchantmentHeight = 0.0F;

         for (int slotIndex = 0; slotIndex < equipmentSlots.length; slotIndex++) {
            ItemStack stack = entity.getItemBySlot(equipmentSlots[slotIndex]);
            EntityEspLabelRenderer.EquipmentCache cache = state.equipmentCaches[slotIndex];
            if (cache == null) {
               state.equipmentCaches[slotIndex] = cache = new EntityEspLabelRenderer.EquipmentCache();
            }

            if (!ItemStack.matches(stack, cache.stack)) {
               cache.stack = stack.copy();
               cache.enchantmentsValid = false;
            }

            if (!stack.isEmpty()) {
               state.equipment.add(cache.stack);
               if (showEnchantments) {
                  if (!cache.enchantmentsValid || languageChanged) {
                     cache.enchantments = this.buildEnchantmentLabels(cache.stack);
                     cache.enchantmentsValid = true;
                  }

                  state.enchantmentHeight = Math.max(state.enchantmentHeight, (float)cache.enchantments.size() * 10.0F);
               }
            }
         }
      }
   }

   private void renderItemLabel(EntityEspLabelRenderer.LabelState state) {
      if (state.settings.getNameTag().getValue()) {
         float width = state.itemLabelWidth;
         float x = state.screenX - width * 0.5F;
         float y = state.screenY - 11.0F;
         GuiDrawing.drawWindowBackground(x, y, width, 22.0F, 4.0F);
         GuiDrawing.drawText(SdfFonts.medium(), state.itemLabel, x + 5.0F, y + 3.0F, 12, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT));
      }
   }

   private void renderLabel(EntityEspLabelRenderer.LabelState state) {
      if (state.entity instanceof LivingEntity entity) {
         this.renderLivingLabel(state, entity);
      } else if (state.entity instanceof ItemEntity) {
         this.renderItemLabel(state);
      }
   }

   public boolean isLabelVisible(Entity entity) {
      EntityEspLabelRenderer.CachedEntry entry = entity == null ? null : this.entries.get(entity.getId());
      return entry != null && entry.state.opacity > 0.001F;
   }

   private boolean hasLabelContent(EntityEspCategorySettings settings) {
      return settings.getNameTag().getValue() ? true : settings.getArmor() != null && settings.getArmor().getValue();
   }

   private void renderLivingLabel(EntityEspLabelRenderer.LabelState state, LivingEntity entity) {
      EntityEspCategorySettings settings = state.settings;
      boolean showName = settings.getNameTag().getValue();
      EntityEspLabelRenderer.LabelBounds bounds = showName
         ? this.renderNameTag(state, entity)
         : new EntityEspLabelRenderer.LabelBounds(state.screenX, state.screenY, 0.0F, 0.0F);
      if (settings.getArmor() != null) {
         float equipmentY = showName ? bounds.y : state.screenY;
         this.renderEquipment(state, entity, equipmentY);
      }
   }

   private List<EntityEspLabelRenderer.EnchantmentLabel> buildEnchantmentLabels(ItemStack stack) {
      Set<Entry<Holder<Enchantment>>> enchantments = EnchantmentHelper.getEnchantmentsForCrafting(stack).entrySet();
      if (enchantments.isEmpty()) {
         return List.of();
      } else {
         ArrayList<java.util.Map.Entry<Holder<Enchantment>, Integer>> sortedEnchantments = new ArrayList<>(enchantments);
         sortedEnchantments.sort(java.util.Map.Entry.comparingByValue(Comparator.reverseOrder()));
         ArrayList labels = new ArrayList(sortedEnchantments.size());

         for (java.util.Map.Entry<Holder<Enchantment>, Integer> enchantment : sortedEnchantments) {
            String fullName = Enchantment.getFullname(enchantment.getKey(), enchantment.getValue()).getString();
            String abbreviation = fullName.substring(0, Math.min(2, fullName.length()));
            String text = abbreviation + enchantment.getValue();
            float width = SdfFonts.medium().getRenderer().getWidth(text, 10.0F, 0.0F);
            labels.add(new EntityEspLabelRenderer.EnchantmentLabel(text, width, this.isOverLevelled(abbreviation, enchantment.getValue())));
         }

         return labels;
      }
   }

   public void renderHud(HudRenderEvent event) {
      if (MC.level != null && MC.player != null && event.getGraphics() != null) {
         if (this.cachedLevel != MC.level) {
            this.clear();
            this.cachedLevel = MC.level;
         }

         long now = System.currentTimeMillis();
         float tickDelta = MC.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         this.refreshEntities(now);
         this.visibleEntries.clear();
         Vec3 cameraPosition = MC.gameRenderer.mainCamera().position();
         Iterator<EntityEspLabelRenderer.CachedEntry> entries = this.entries.values().iterator();

         while (entries.hasNext()) {
            EntityEspLabelRenderer.CachedEntry entry = entries.next();
            EntityEspLabelRenderer.LabelState state = entry.state;
            if (this.isSelfFirstPerson(state.entity)) {
               state.hideImmediately();
               if (!entry.present) {
                  entries.remove();
               }
            } else {
               boolean eligible = entry.present
                  && this.isEntityPresent(state.entity)
                  && state.settings.getEnabled().getValue()
                  && this.hasLabelContent(state.settings);
               boolean projected = eligible && this.projectEntity(state, tickDelta);
               state.setVisible(projected, now);
               state.updateFade(now);
               if (!projected && state.opacity > 0.001F && state.hasAnchor) {
                  this.projectCachedAnchor(state);
               }

               if (state.opacity > 0.001F && state.projected && this.isOnScreen(state)) {
                  this.refreshMetadata(state, now);
                  double dx = state.anchorX - cameraPosition.x;
                  double dy = state.anchorY - cameraPosition.y;
                  double dz = state.anchorZ - cameraPosition.z;
                  state.distanceSquared = dx * dx + dy * dy + dz * dz;
                  this.visibleEntries.add(entry);
               }

               if (!entry.present && state.opacity <= 0.001F) {
                  entries.remove();
               }
            }
         }

         if (!this.visibleEntries.isEmpty()) {
            this.visibleEntries.sort(farToNear);
            GuiRenderContext.resetTransform();
            float previousOpacity = GuiRenderContext.getOpacity();
            GuiDrawing.reset();
            GuiDrawing.beginBatch(SdfFonts.medium(), SdfFonts.icons());

            try {
               for (EntityEspLabelRenderer.CachedEntry renderEntry : this.visibleEntries) {
                  EntityEspLabelRenderer.LabelState renderState = renderEntry.state;
                  float entryOpacity = GuiRenderContext.getOpacity();
                  GuiRenderContext.setOpacity(entryOpacity * renderState.opacity);

                  try {
                     this.renderLabel(renderState);
                  } finally {
                     GuiRenderContext.setOpacity(entryOpacity);
                  }
               }
            } finally {
               GuiRenderContext.setOpacity(previousOpacity);
               GuiDrawing.endBatch(SdfFonts.medium(), SdfFonts.icons());
            }
         }
      } else {
         this.clear();
      }
   }

   private void renderEquipment(EntityEspLabelRenderer.LabelState state, LivingEntity entity, float labelY) {
      EntityEspCategorySettings settings = state.settings;
      boolean showEquipment = settings.getArmor() != null && settings.getArmor().getValue();
      if (showEquipment && !state.equipment.isEmpty()) {
         float rowWidth = (float)(state.equipment.size() - 1) * 28.0F + 24.0F;
         float rowX = state.screenX - rowWidth * 0.5F;
         float rowY = labelY - 24.0F - 6.0F;
         boolean showEnchantments = settings.getEnchantments() != null && settings.getEnchantments().getValue();
         int visibleIndex = 0;

         for (EntityEspLabelRenderer.EquipmentCache equipment : state.equipmentCaches) {
            if (equipment != null && !equipment.stack.isEmpty()) {
               float x = rowX + (float)(visibleIndex++) * 28.0F;
               GuiDrawing.drawItem(x, rowY, 24.0F, 24.0F, equipment.stack, true, equipment.atlasHandle);
               if (showEnchantments) {
                  this.renderEnchantments(equipment, x + 12.0F, rowY - 12.0F);
               }
            }
         }
      }
   }

   private boolean isEntityPresent(Entity entity) {
      return !entity.isRemoved();
   }

   private void refreshEntities(long now) {
      if (now >= this.nextEntityRefresh) {
         this.nextEntityRefresh = now + 50L;

         for (EntityEspLabelRenderer.CachedEntry entry : this.entries.values()) {
            entry.present = false;
         }

         for (Entity entity : MC.level.entitiesForRendering()) {
            EntityEspCategorySettings settings = this.settingsResolver.apply(entity);
            if (settings != null
               && settings.getEnabled().getValue()
               && this.hasLabelContent(settings)
               && !entity.isRemoved()
               && !this.isSelfFirstPerson(entity)) {
               EntityEspLabelRenderer.CachedEntry cached = this.entries.get(entity.getId());
               if (cached == null || cached.state.entity != entity) {
                  cached = new EntityEspLabelRenderer.CachedEntry(new EntityEspLabelRenderer.LabelState(entity));
                  this.entries.put(entity.getId(), cached);
               }

               cached.present = true;
               cached.state.settings = settings;
            }
         }
      }
   }

   private void renderEnchantments(EntityEspLabelRenderer.EquipmentCache equipment, float centerX, float y) {
      float cursorY = y;

      for (EntityEspLabelRenderer.EnchantmentLabel label : equipment.enchantments) {
         int color = label.overLevelled ? ColorUtils.packArgb(212, 78, 74, 255.0) : ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT);
         GuiDrawing.drawText(SdfFonts.medium(), label.text, centerX - label.width * 0.5F, cursorY, 10, color);
         cursorY -= 10.0F;
      }
   }

   private boolean isOverLevelled(String abbreviation, int level) {
      return abbreviation.equalsIgnoreCase(а1г) && level > 5 || abbreviation.equalsIgnoreCase(а1Ж) && level > 4;
   }

   private boolean projectEntity(EntityEspLabelRenderer.LabelState state, float tickDelta) {
      Entity entity = state.entity;
      double x = entity.xo + (entity.getX() - entity.xo) * (double)tickDelta;
      double y = entity.yo + (entity.getY() - entity.yo) * (double)tickDelta;
      double z = entity.zo + (entity.getZ() - entity.zo) * (double)tickDelta;
      if (entity instanceof ItemEntity) {
         state.setAnchor(x, y + (double)(entity.getBbHeight() * 1.2F), z);
         Vector2f itemPosition = ScreenProjection.projectToScreen(new Vec3(x, y + (double)(entity.getBbHeight() * 1.2F), z), false);
         if (itemPosition == null) {
            return false;
         } else {
            state.screenX = itemPosition.x;
            state.screenY = itemPosition.y;
            state.projected = true;
            return true;
         }
      } else {
         state.setAnchor(x, y + (double)entity.getBbHeight() + 0.25, z);
         Vector2f livingPosition = ScreenProjection.projectToScreen(new Vec3(x, y + (double)entity.getBbHeight() + 0.25, z), true);
         if (livingPosition == null) {
            return false;
         } else {
            state.screenX = livingPosition.x;
            state.screenY = livingPosition.y - 26.0F;
            state.projected = true;
            return true;
         }
      }
   }

   private boolean isOnScreen(EntityEspLabelRenderer.LabelState state) {
      float halfWidth = Math.max(
         100.0F, state.itemEntity ? state.itemLabelWidth * 0.5F : (state.nameTagLayout == null ? 256.0F : state.nameTagLayout.width * 0.5F)
      );
      float top = state.screenY - 26.0F - 24.0F - 18.0F - state.enchantmentHeight;
      return state.screenX + halfWidth >= 0.0F
         && state.screenX - halfWidth <= (float)MC.getWindow().getScreenWidth()
         && state.screenY + 26.0F >= 0.0F
         && top <= (float)MC.getWindow().getScreenHeight();
   }

   private void projectCachedAnchor(EntityEspLabelRenderer.LabelState state) {
      Vector2f position = ScreenProjection.projectToScreen(new Vec3(state.anchorX, state.anchorY, state.anchorZ), !state.itemEntity);
      if (position == null) {
         state.projected = false;
      } else {
         state.screenX = position.x;
         state.screenY = position.y - (state.itemEntity ? 0.0F : 26.0F);
         state.projected = true;
      }
   }

   public void renderPreview(Entity entity, EntityEspCategorySettings settings, float x, float y, float alpha) {
      if (entity != null && settings != null && !(alpha <= 0.001F)) {
         if (this.previewState == null || this.previewState.entity != entity) {
            this.previewState = new EntityEspLabelRenderer.LabelState(entity);
         }

         EntityEspLabelRenderer.LabelState state = this.previewState;
         state.entity = entity;
         state.settings = settings;
         state.screenX = x;
         state.screenY = y;
         state.projected = true;
         state.opacity = Math.clamp(alpha, 0.0F, 1.0F);
         this.refreshMetadata(state, System.currentTimeMillis());
         float previousOpacity = GuiRenderContext.getOpacity();
         GuiDrawing.reset();
         GuiDrawing.beginBatch(SdfFonts.medium(), SdfFonts.icons());
         GuiRenderContext.setOpacity(previousOpacity * state.opacity);

         try {
            this.renderLabel(state);
         } finally {
            GuiRenderContext.setOpacity(previousOpacity);
            GuiDrawing.endBatch(SdfFonts.medium(), SdfFonts.icons());
         }
      }
   }

   private boolean isSelfFirstPerson(Entity entity) {
      return entity == MC.player && MC.options.getCameraType().isFirstPerson();
   }

   private EntityEspLabelRenderer.NameTagLayout createNameTagLayout(EntityEspLabelRenderer.LabelState state) {
      byte fontSize = 12;
      byte iconSize = 13;
      byte healthIconSize = 14;
      float headSize = 18.0F;
      float nameWidth = this.measureText(state.displayName, fontSize);
      float healthWidth = SdfFonts.medium().getRenderer().getWidth(state.healthText, (float)fontSize, 0.0F);
      float healthIconWidth = SdfFonts.icons().getRenderer().getWidth(аХц, (float)iconSize, 0.0F);
      float width = 5.0F + headSize + 6.0F + nameWidth + 8.0F + healthIconWidth + 3.0F + healthWidth + 5.0F;
      if (state.clientBadge) {
         width += 18.0F;
      }

      state.nameWidth = nameWidth;
      return new EntityEspLabelRenderer.NameTagLayout(width, 26.0F, fontSize, iconSize, healthIconSize, headSize, nameWidth, healthWidth, healthIconWidth);
   }

   private void drawIcon(String icon, float x, float y, int size, int color) {
      GuiDrawing.drawText(SdfFonts.icons(), icon, x, y, size, color);
   }

   public static final class CachedEntry {
      private final EntityEspLabelRenderer.LabelState state;
      private boolean present;

      private CachedEntry(EntityEspLabelRenderer.LabelState state) {
         this.state = state;
      }

      public EntityEspLabelRenderer.LabelState getState() {
         return this.state;
      }

      public boolean isPresent() {
         return this.present;
      }
   }

   private static record EnchantmentLabel(String text, float width, boolean overLevelled) {
   }

   private static final class EquipmentCache {
      private ItemStack stack = ItemStack.EMPTY;
      private final BatchedItemAtlas.Handle atlasHandle = new BatchedItemAtlas.Handle();
      private List<EntityEspLabelRenderer.EnchantmentLabel> enchantments = List.of();
      private boolean enchantmentsValid;
   }

   public static record LabelBounds(float x, float y, float width, float height) {
   }

   public static final class LabelState {
      private final int entityId;
      private final List<ItemStack> equipment = new ArrayList<>(6);
      private final EntityEspLabelRenderer.EquipmentCache[] equipmentCaches = new EntityEspLabelRenderer.EquipmentCache[EntityEspLabelRenderer.equipmentSlots.length];
      private Language language;
      private boolean privacyEnabled;
      private boolean clientBadge;
      private EntityEspLabelRenderer.NameTagLayout nameTagLayout;
      private GpuTextureView headTexture;
      private ItemStack itemStack = ItemStack.EMPTY;
      private Component itemLabel = Component.empty();
      private float itemLabelWidth;
      private float enchantmentHeight;
      private double distanceSquared;
      private long nextMetadataRefresh;
      private long nextNameRefresh;
      private Entity entity;
      private EntityEspCategorySettings settings;
      private boolean itemEntity;
      private boolean projected;
      private boolean visible;
      private Component displayName = Component.empty();
      private String healthText = "";
      private float nameWidth;
      private float screenX;
      private float screenY;
      private float opacity;
      private float fadeFrom;
      private float fadeTo;
      private boolean hasAnchor;
      private double anchorX;
      private double anchorY;
      private double anchorZ;
      private int health;
      private int itemCount;
      private long fadeStartTime;
      private static final float Еэы = 1000.0F;
      private static final float Еэш = 6.0F;
      private static final float Еэц = 15.0F;
      private static final float Е2Е = 10.0F;
      private static final String Е2З = new String("players_friends");

      public Entity getEntity() {
         return this.entity;
      }

      public long getNextMetadataRefresh() {
         return this.nextMetadataRefresh;
      }

      private LabelState(Entity entity) {
         this.entity = entity;
         this.entityId = entity.getId();
         this.itemEntity = entity instanceof ItemEntity;
      }

      public double getAnchorX() {
         return this.anchorX;
      }

      public float getEnchantmentHeight() {
         return this.enchantmentHeight;
      }

      public long getNextNameRefresh() {
         return this.nextNameRefresh;
      }

      public int getItemCount() {
         return this.itemCount;
      }

      public float getOpacity() {
         return this.opacity;
      }

      public float getFadeTo() {
         return this.fadeTo;
      }

      public boolean isProjected() {
         return this.projected;
      }

      public boolean hasClientBadge() {
         return this.clientBadge;
      }

      public boolean isVisible() {
         return this.visible;
      }

      public boolean isPrivacyEnabled() {
         return this.privacyEnabled;
      }

      public ItemStack getItemStack() {
         return this.itemStack;
      }

      public long getFadeStartTime() {
         return this.fadeStartTime;
      }

      public float getScreenX() {
         return this.screenX;
      }

      public EntityEspCategorySettings getSettings() {
         return this.settings;
      }

      public float getScreenY() {
         return this.screenY;
      }

      public String getHealthText() {
         return this.healthText;
      }

      private void showImmediately() {
         if (!this.visible || !(this.opacity >= 1.0F) || this.fadeStartTime != 0L) {
            this.visible = true;
            this.opacity = 1.0F;
            this.fadeFrom = 1.0F;
            this.fadeTo = 1.0F;
            this.fadeStartTime = 0L;
         }
      }

      public int getHealth() {
         return this.health;
      }

      public Language getLanguage() {
         return this.language;
      }

      public EntityEspLabelRenderer.NameTagLayout getNameTagLayout() {
         return this.nameTagLayout;
      }

      public Component getDisplayName() {
         return this.displayName;
      }

      private boolean isFriend() {
         return this.settings != null && Е2З.equals(this.settings.getConfigKey());
      }

      public float getItemLabelWidth() {
         return this.itemLabelWidth;
      }

      public float getNameWidth() {
         return this.nameWidth;
      }

      public List<ItemStack> getEquipment() {
         return this.equipment;
      }

      public EntityEspLabelRenderer.EquipmentCache[] getEquipmentCaches() {
         return this.equipmentCaches;
      }

      public double getAnchorZ() {
         return this.anchorZ;
      }

      public int getEntityId() {
         return this.entityId;
      }

      public double getAnchorY() {
         return this.anchorY;
      }

      public Component getItemLabel() {
         return this.itemLabel;
      }

      private void setVisible(boolean visible, long now) {
         if (visible) {
            this.showImmediately();
         } else if (!(this.entity instanceof Player)) {
            this.hideImmediately();
         } else if (this.visible != visible) {
            this.updateFade(now);
            this.visible = false;
            this.fadeFrom = this.opacity;
            this.fadeTo = 0.0F;
            this.fadeStartTime = now;
         }
      }

      public boolean hasAnchor() {
         return this.hasAnchor;
      }

      public double getDistanceSquared() {
         return this.distanceSquared;
      }

      public boolean isItemEntity() {
         return this.itemEntity;
      }

      public GpuTextureView getHeadTexture() {
         return this.headTexture;
      }

      public float getFadeFrom() {
         return this.fadeFrom;
      }

      private void setAnchor(double x, double y, double z) {
         this.anchorX = x;
         this.anchorY = y;
         this.anchorZ = z;
         this.hasAnchor = true;
      }

      private void hideImmediately() {
         this.visible = false;
         this.opacity = 0.0F;
         this.fadeFrom = 0.0F;
         this.fadeTo = 0.0F;
         this.fadeStartTime = 0L;
      }

      private void updateFade(long now) {
         if (this.fadeStartTime == 0L) {
            this.opacity = this.visible ? 1.0F : 0.0F;
         } else {
            float progress = Math.clamp((float)(now - this.fadeStartTime) / 1000.0F, 0.0F, 1.0F);
            float eased = progress * progress * progress * (progress * (progress * 6.0F - 15.0F) + 10.0F);
            this.opacity = this.fadeFrom + (this.fadeTo - this.fadeFrom) * eased;
            if (progress >= 1.0F) {
               this.opacity = this.fadeTo;
               this.fadeStartTime = 0L;
            }
         }
      }
   }

   private static record NameTagLayout(
      float width, float height, int fontSize, int iconSize, int healthIconSize, float headSize, float nameWidth, float healthWidth, float healthIconWidth
   ) {
   }
}
