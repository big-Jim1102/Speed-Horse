package dalton.speedhorse.datagen;

import dalton.speedhorse.ModEnchantments;
import dalton.speedhorse.ModItemTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.LevelBasedValue;
import net.minecraft.world.item.enchantment.effects.EnchantmentAttributeEffect;

import java.util.concurrent.CompletableFuture;

public class ModEnchantmentProvider extends FabricDynamicRegistryProvider {
	public ModEnchantmentProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(output, registriesFuture);
	}

	@Override
	protected void configure(HolderLookup.Provider registries, Entries entries) {
		var itemLookup = registries.lookupOrThrow(Registries.ITEM);

		entries.add(ModEnchantments.SWIFTNESS,
			Enchantment.enchantment(
				Enchantment.definition(
					itemLookup.getOrThrow(ModItemTags.ENCHANTABLE_HORSE_ARMOR),
					10,
					5,
					Enchantment.dynamicCost(1, 10),
					Enchantment.dynamicCost(51, 10),
					2,
					EquipmentSlotGroup.BODY
				)
			)
			.withEffect(
				EnchantmentEffectComponents.ATTRIBUTES,
				new EnchantmentAttributeEffect(
					Identifier.fromNamespaceAndPath("speed-horse", "enchantment.swiftness"),
					Attributes.MOVEMENT_SPEED,
					new LevelBasedValue.Linear(0.1163f, 0.1163f),
					AttributeModifier.Operation.ADD_VALUE
				)
			)
			.build(Identifier.fromNamespaceAndPath("speed-horse", "swiftness"))
		);
	}

	@Override
	public String getName() {
		return "Speed Horse Enchantments";
	}
}
