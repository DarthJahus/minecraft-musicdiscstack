package net.jahus.musicdiscstack;

import net.minecraft.core.component.DataComponents;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(MusicDiscStack.MOD_ID)
public class MusicDiscStack {
	public static final int MUSIC_DISC_MAX_STACK_SIZE = 16;
	public static final String MOD_ID = "musicdiscstack";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public MusicDiscStack(IEventBus modBus) {
		modBus.addListener(this::onModifyDefaultComponents);
	}

	private void onModifyDefaultComponents(ModifyDefaultComponentsEvent event) {
		event.modifyMatching(
			(item, components) -> components.has(DataComponents.JUKEBOX_PLAYABLE),
			(components, context, item) ->
					components.set(DataComponents.MAX_STACK_SIZE, MUSIC_DISC_MAX_STACK_SIZE)
		);
		LOGGER.info("Music discs are now stackable ({})!", MUSIC_DISC_MAX_STACK_SIZE);
	}
}
