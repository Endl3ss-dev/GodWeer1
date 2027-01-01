package glear;

import glear.modules.impl.movement.AutoSprint;
import glear.modules.impl.movement.GuiMove;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.resources.ResourceLocation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Glear implements ClientModInitializer {
	public static final String MOD_ID = "glear";
	public static final String MOD_NAME = "Glear";
	public static final String MOD_VERSION = "0.1";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

	private static Glear instance;

	public static Glear getInstance() {
		return instance;
	}

	@Override
	public void onInitializeClient() {
		instance = this;

		long start = System.nanoTime();

		// Автономные модули регистрируются здесь напрямую; позже этот вызов
		// переедет в ModuleManager, когда появится ClickGUI.
		AutoSprint.init();

		LOGGER.info("{} v{} loaded in {} ms", MOD_NAME, MOD_VERSION, (System.nanoTime() - start) / 1_000_000L);
	}

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}
