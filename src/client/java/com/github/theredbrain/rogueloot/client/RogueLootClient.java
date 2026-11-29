package com.github.theredbrain.rogueloot.client;

import com.github.theredbrain.rogueloot.RogueLoot;
import com.github.theredbrain.rogueloot.client.network.packet.OpenRogueLootScreenPacketReceiver;
import com.github.theredbrain.rogueloot.client.renderer.blockentity.RogueLootVaultRenderer;
import com.github.theredbrain.rogueloot.network.packet.OpenRogueLootScreenPacket;
import com.github.theredbrain.rogueloot.registry.RogueLootEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.network.chat.Component;

import java.util.Optional;

public class RogueLootClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		registerBlockEntityRenderer();
		registerPackets();

		loadBuiltInResourcePacks();
	}

	private void registerBlockEntityRenderer() {
		BlockEntityRenderers.register(RogueLootEntities.ROGUE_LOOT_VAULT_BLOCK_ENTITY, RogueLootVaultRenderer::new);
	}

	private void registerPackets() {
		PayloadTypeRegistry.clientboundPlay().register(OpenRogueLootScreenPacket.PACKET_ID, OpenRogueLootScreenPacket.PACKET_CODEC);
		ClientPlayNetworking.registerGlobalReceiver(OpenRogueLootScreenPacket.PACKET_ID, new OpenRogueLootScreenPacketReceiver());
	}

	private static void loadBuiltInResourcePacks() {
		Optional<ModContainer> modContainer = FabricLoader.getInstance().getModContainer(RogueLoot.MOD_ID);
		if (modContainer.isPresent()) {
			if (RogueLoot.isLootNExploreLoaded) {
				ResourceLoader.registerBuiltinPack(RogueLoot.identifier("frozen_vault_model_from_loot_n_explore"), modContainer.get(), Component.translatable("resourcepack.rogueloot.frozen_vault_model_from_loot_n_explore.name"), PackActivationType.DEFAULT_ENABLED);
			}
		}
	}
}