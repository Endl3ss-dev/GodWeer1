package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.multiplayer.ClientRegistryLayer;
import net.minecraft.core.LayeredRegistryAccess;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistrySynchronization;
import net.minecraft.core.Registry.PendingTags;
import net.minecraft.core.RegistryAccess.Frozen;
import net.minecraft.core.RegistrySynchronization.PackedRegistryEntry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.RegistryDataLoader;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.RegistryDataLoader.NetworkedRegistryData;
import net.minecraft.server.packs.resources.ResourceProvider;
import net.minecraft.tags.TagLoader;
import net.minecraft.tags.TagNetworkSerialization.NetworkPayload;
import net.minecraft.util.Util;
public final class RemoteRegistryCollector {
   private final Map<ResourceKey<? extends Registry<?>>, NetworkedRegistryData> registryData = new HashMap<>();
   private final Map<ResourceKey<? extends Registry<?>>, NetworkPayload> tagPayloads = new HashMap<>();

   private static <T> PendingTags<T> prepareTags(Frozen registries, ResourceKey<? extends Registry<? extends T>> registryKey, NetworkPayload payload) {
      Registry registry = registries.lookupOrThrow(registryKey);
      return registry.prepareTagReload(payload.resolve(registry));
   }

   void appendTags(Map<ResourceKey<? extends Registry<?>>, NetworkPayload> payloads) {
      this.tagPayloads.putAll(payloads);
   }

   Frozen collect(Frozen existingRegistries) {
      Frozen result;
      if (this.registryData.isEmpty()) {
         this.tagPayloads.forEach((registryKey, payload) -> {
            if (RegistrySynchronization.isNetworkable(registryKey)) {
               prepareTags(existingRegistries, registryKey, payload).apply();
            }
         });
         result = existingRegistries;
      } else {
         LayeredRegistryAccess<ClientRegistryLayer> layers = ClientRegistryLayer.createRegistryAccess();
         Frozen remoteRegistries = layers.getAccessForLoading(ClientRegistryLayer.REMOTE);
         ArrayList<PendingTags<?>> pendingTags = new ArrayList<>();
         this.tagPayloads
            .forEach(
               (registryKeyWithTags, tagPayload) -> {
                  if (RegistrySynchronization.isNetworkable(registryKeyWithTags)) {
                     this.registryData
                        .compute(
                           (ResourceKey<? extends Registry<?>>)registryKeyWithTags,
                           (computedKey, previousData) -> new NetworkedRegistryData(previousData == null ? List.of() : previousData.elements(), tagPayload)
                        );
                  } else {
                     pendingTags.add(prepareTags(remoteRegistries, registryKeyWithTags, tagPayload));
                  }
               }
            );
         Frozen loadedRegistries = (Frozen)RegistryDataLoader.load(
               this.registryData,
               ResourceProvider.EMPTY,
               TagLoader.buildUpdatedLookups(remoteRegistries, pendingTags),
               RegistryDataLoader.SYNCHRONIZED_REGISTRIES,
               Util.backgroundExecutor()
            )
            .join();
         result = layers.replaceFrom(ClientRegistryLayer.REMOTE, new Frozen[]{loadedRegistries}).compositeAccess();
      }

      BuiltInRegistries.DATA_COMPONENT_INITIALIZERS.build(result).forEach(initializer -> {
         if (RegistrySynchronization.isNetworkable(initializer.key())) {
            initializer.apply();
         }
      });
      return result;
   }

   void appendEntries(ResourceKey<? extends Registry<?>> registryKey, List<PackedRegistryEntry> entries) {
      ArrayList allEntries = new ArrayList();
      if (this.registryData.containsKey(registryKey)) {
         allEntries.addAll(this.registryData.get(registryKey).elements());
      }

      allEntries.addAll(entries);
      this.registryData.put(registryKey, new NetworkedRegistryData(allEntries, NetworkPayload.EMPTY));
   }
}
