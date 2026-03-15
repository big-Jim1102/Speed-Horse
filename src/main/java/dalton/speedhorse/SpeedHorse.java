package dalton.speedhorse;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantable;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SpeedHorse implements ModInitializer {
	public static final String MOD_ID = "speed-horse";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		DefaultItemComponentEvents.MODIFY.register(context -> {
			context.modify(item ->
				item == Items.LEATHER_HORSE_ARMOR ||
				item == Items.IRON_HORSE_ARMOR ||
				item == Items.GOLDEN_HORSE_ARMOR ||
				item == Items.DIAMOND_HORSE_ARMOR,
				(builder, item) -> builder.set(DataComponents.ENCHANTABLE, new Enchantable(10))
			);
		});

		LOGGER.info("Speed Horse initialized!");
	}
}