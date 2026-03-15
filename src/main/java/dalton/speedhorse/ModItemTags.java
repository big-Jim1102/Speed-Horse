package dalton.speedhorse;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModItemTags {
	public static final TagKey<Item> ENCHANTABLE_HORSE_ARMOR = TagKey.create(
		Registries.ITEM,
		Identifier.fromNamespaceAndPath(SpeedHorse.MOD_ID, "enchantable/horse_armor")
	);
}
