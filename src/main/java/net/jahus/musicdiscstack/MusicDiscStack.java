package net.jahus.musicdiscstack;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;


public class MusicDiscStack implements ModInitializer {

	public static int MUSIC_DISC_MAX_STACK_SIZE = 16;

	public static final String MOD_ID = "musicdiscstack";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		DefaultItemComponentEvents.MODIFY.register(context -> {
			for (Item item : BuiltInRegistries.ITEM) {
				if (item.components().has(DataComponents.JUKEBOX_PLAYABLE)) {
					context.modify(item, builder ->
						builder.set(DataComponents.MAX_STACK_SIZE, MUSIC_DISC_MAX_STACK_SIZE)
					);
				}
			}
		});

		LOGGER.info("Music discs are now stackable (%d)!".formatted(MUSIC_DISC_MAX_STACK_SIZE));
	}
}
