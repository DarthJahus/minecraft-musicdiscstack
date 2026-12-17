package net.jahus.musicdiscstack;

import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;

public final class DiscComponents {
	public static int MUSIC_DISC_MAX_STACK_SIZE = 16;

	public static final DataComponentMap STACK_16 = DataComponentMap.builder()
			.set(DataComponents.MAX_STACK_SIZE, MUSIC_DISC_MAX_STACK_SIZE)
			.build();

	private DiscComponents() {}
}
