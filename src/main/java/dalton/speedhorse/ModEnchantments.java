package dalton.speedhorse;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantment;

public class ModEnchantments {
	public static final ResourceKey<Enchantment> SWIFTNESS = ResourceKey.create(
		Registries.ENCHANTMENT,
		Identifier.fromNamespaceAndPath(SpeedHorse.MOD_ID, "swiftness")
	);
}
