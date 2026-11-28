package com.github.theredbrain.rogueloot.data;

import com.github.theredbrain.rogueloot.registry.RogueLootRegistries;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public record RogueLootVaultConfig(
		Optional<Identifier> lootTableIdentifier,
		Mode lootTableMode,
		int rolls,
		int minChoices,
		int maxChoices,
		double activationRange,
		double deactivationRange,
		ItemStackTemplate keyItem,
		Optional<Identifier> displayLootTableIdentifier
) {
	public static RogueLootVaultConfig DEFAULT = new RogueLootVaultConfig();
	public static final Codec<RogueLootVaultConfig> CODEC = RecordCodecBuilder.<RogueLootVaultConfig>create(
					instance -> instance.group(
									Identifier.CODEC.optionalFieldOf("loot_table_identifier").forGetter(RogueLootVaultConfig::lootTableIdentifier),
									Mode.CODEC.optionalFieldOf("loot_table_mode", Mode.ROGUE_LOOT).forGetter(RogueLootVaultConfig::lootTableMode),
									Codec.INT.fieldOf("rolls").forGetter(RogueLootVaultConfig::rolls),
									Codec.INT.fieldOf("min_choices").forGetter(RogueLootVaultConfig::minChoices),
									Codec.INT.fieldOf("max_choices").forGetter(RogueLootVaultConfig::maxChoices),
									Codec.DOUBLE.fieldOf("activation_range").forGetter(RogueLootVaultConfig::activationRange),
									Codec.DOUBLE.fieldOf("deactivation_range").forGetter(RogueLootVaultConfig::deactivationRange),
									ItemStackTemplate.CODEC.fieldOf("key_item").forGetter(RogueLootVaultConfig::keyItem),
									Identifier.CODEC.optionalFieldOf("display_loot_table_identifier").forGetter(RogueLootVaultConfig::displayLootTableIdentifier)
							)
							.apply(instance, RogueLootVaultConfig::new)
			)
			.validate(RogueLootVaultConfig::validate);

	private RogueLootVaultConfig() {
		this(
				Optional.empty(),
				Mode.ROGUE_LOOT,
				3,
				1,
				1,
				4.0,
				4.5,
				new ItemStackTemplate(Items.TRIAL_KEY),
				Optional.empty()
		);
	}

	private DataResult<RogueLootVaultConfig> validate() {
		return this.activationRange > this.deactivationRange
				? DataResult.error(() -> "Activation range (" + this.activationRange + ") must be less or equal to deactivation range (" + this.deactivationRange + ")")
				: this.minChoices > this.maxChoices
				? DataResult.error(() -> "Min choices (" + this.minChoices + ") must be less or equal to max choices (" + this.maxChoices + ")")
				: DataResult.success(this);
	}

	public enum Mode implements StringRepresentable {
//		LOOTABLE_CHOICE("lootable_choice"), // lootables compat
//		LOOTABLE_RANDOM("lootable_random"), // lootables compat
		ROGUE_LOOT("rogue_loot");

		public static final Codec<Mode> CODEC = StringRepresentable.fromEnum(Mode::values);

		private final String name;

		Mode(final String name) {
			this.name = name;
		}

		@Override
		public String getSerializedName() {
			return this.name;
		}

		public Component asText() {
			return Component.translatable("gui.interactive_loot_block.mode." + this.name);
		}
	}

	@Nullable
	public static RogueLootVaultConfig getRogueLootVaultConfig(final RegistryAccess registryAccess, final Identifier identifier) {
		RogueLootVaultConfig rogueLootVaultConfig = null;
		Optional<Registry<RogueLootVaultConfig>> optionalRogueLootVaultConfigRegistry = registryAccess.lookup(RogueLootRegistries.ROGUE_LOOT_VAULT_CONFIG_REGISTRY_KEY);
		if (optionalRogueLootVaultConfigRegistry.isPresent()) {
			Optional<Holder.Reference<RogueLootVaultConfig>> optionalRogueLootVaultConfigReference = optionalRogueLootVaultConfigRegistry.get().get(identifier);
			if (optionalRogueLootVaultConfigReference.isPresent()) {
				rogueLootVaultConfig = optionalRogueLootVaultConfigReference.get().value();
			}
		}
		return rogueLootVaultConfig;
	}

}
