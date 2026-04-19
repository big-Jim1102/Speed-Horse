package dalton.speedhorse.datagen;

import dalton.speedhorse.ModItemTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
	public ModItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
		super(output, completableFuture);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		valueLookupBuilder(ModItemTags.ENCHANTABLE_HORSE_ARMOR)
			.add(Items.LEATHER_HORSE_ARMOR)
			.add(Items.IRON_HORSE_ARMOR)
			.add(Items.GOLDEN_HORSE_ARMOR)
			.add(Items.DIAMOND_HORSE_ARMOR);
	}
}
