package net.mrlolf.morepotions.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.world.item.alchemy.PotionBrewing;
import net.mrlolf.morepotions.MorePotions;

@Mixin(PotionBrewing.class)
public class PotionBrewingMixin {
	@Inject(method = "addVanillaMixes", at = @At("TAIL"))
	private static void morepotions$registerRecipes(PotionBrewing.Builder builder, CallbackInfo ci) {
		MorePotions.registerRecipes(builder);
	}
}
