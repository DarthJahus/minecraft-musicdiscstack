package net.jahus.musicdiscstack.mixin;

import net.jahus.musicdiscstack.DiscComponents;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Forge cannot attach default components to vanilla items: override the max stack size on read. */
@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
	@Inject(method = "getComponents", at = @At("RETURN"), cancellable = true)
	private void musicDiscStack$getComponents(CallbackInfoReturnable<DataComponentMap> cir) {
		DataComponentMap original = cir.getReturnValue();
		if (!original.has(DataComponents.JUKEBOX_PLAYABLE)) {
			return;
		}
		Integer size = original.get(DataComponents.MAX_STACK_SIZE);
		if (size != null && size == 1) {
			// second argument wins: override the vanilla value of 1
			cir.setReturnValue(DataComponentMap.composite(original, DiscComponents.STACK_16));
		}
	}
}
