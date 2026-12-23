package net.mrlolf.morepotions.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.recipe.BrewingRecipeRegistry;
import net.mrlolf.morepotions.MorePotions;

@Mixin(BrewingRecipeRegistry.class)
public class BrewingRecipeRegistryMixin {
	@Inject(method = "registerDefaults", at = @At("TAIL"))
	private static void morepotions$registerRecipes(BrewingRecipeRegistry.Builder builder, CallbackInfo ci) {
		MorePotions.registerRecipes(builder);
	}
}
