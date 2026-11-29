package com.github.theredbrain.rogueloot_test;

import com.github.theredbrain.rogueloot.RogueLoot;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

public class RogueLootTest implements ModInitializer {
	public static final String MOD_ID = "rogueloot_test";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Testing Rogue Loot!");
		loadBuiltInResourcePacks();
	}

	private static void loadBuiltInResourcePacks() {
		Optional<ModContainer> modContainer = FabricLoader.getInstance().getModContainer(MOD_ID);
		if (modContainer.isPresent()) {
			if (RogueLoot.isManaAttributesLoaded) {
				ResourceLoader.registerBuiltinPack(identifier("mana_attributes_compat"), modContainer.get(), Component.translatable("resourcepack.rogueloot_test.mana_attributes_compat.name"), PackActivationType.DEFAULT_ENABLED);
			}
			if (RogueLoot.isStaminaAttributesLoaded) {
				ResourceLoader.registerBuiltinPack(identifier("stamina_attributes_compat"), modContainer.get(), Component.translatable("resourcepack.rogueloot_test.stamina_attributes_compat.name"), PackActivationType.DEFAULT_ENABLED);
			}
		}
	}

	public static Identifier identifier(final String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

}
