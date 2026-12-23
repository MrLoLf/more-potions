package net.mrlolf.morepotions;

import java.util.ArrayList;
import java.util.Collection;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.potion.Potion;
import net.minecraft.potion.Potions;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.recipe.BrewingRecipeRegistry;

public final class MorePotions {

	private MorePotions() {}

	private static final Collection<RecipeToInit> RECIPES = new ArrayList<>();

	public static final RegistryEntry<Potion> HASTE = register("haste", new Potion("haste", new StatusEffectInstance(StatusEffects.HASTE, 3600)), Items.GOLD_NUGGET, Potions.SWIFTNESS);
	public static final RegistryEntry<Potion> LONG_HASTE = register("long_haste", new Potion("long_haste", new StatusEffectInstance(StatusEffects.HASTE, 9600)));
	public static final RegistryEntry<Potion> STRONG_HASTE = register("strong_haste", new Potion("strong_haste", new StatusEffectInstance(StatusEffects.HASTE, 1800, 1)));

	public static final RegistryEntry<Potion> MINING_FATIGUE = register("mining_fatigue", new Potion("mining_fatigue", new StatusEffectInstance(StatusEffects.MINING_FATIGUE, 3600)), Items.FERMENTED_SPIDER_EYE, HASTE);
	public static final RegistryEntry<Potion> LONG_MINING_FATIGUE = register("long_mining_fatigue", new Potion("long_mining_fatigue", new StatusEffectInstance(StatusEffects.MINING_FATIGUE, 9600)));
	public static final RegistryEntry<Potion> STRONG_MINING_FATIGUE = register("strong_mining_fatigue", new Potion("strong_mining_fatigue", new StatusEffectInstance(StatusEffects.MINING_FATIGUE, 1800, 1)));

	public static final RegistryEntry<Potion> UNLUCK = register("unluck", new Potion("unluck", new StatusEffectInstance(StatusEffects.UNLUCK, 6000)), Items.FERMENTED_SPIDER_EYE, Potions.LUCK);

	public static final RegistryEntry<Potion> NAUSEA = register("nausea", new Potion("nausea", new StatusEffectInstance(StatusEffects.NAUSEA, 900)), Items.POISONOUS_POTATO, Potions.AWKWARD);
	public static final RegistryEntry<Potion> LONG_NAUSEA = register("long_nausea", new Potion("long_nausea", new StatusEffectInstance(StatusEffects.NAUSEA, 1800)));

	public static final RegistryEntry<Potion> BLINDNESS = register("blindness", new Potion("blindness", new StatusEffectInstance(StatusEffects.BLINDNESS, 400)), Items.INK_SAC, Potions.AWKWARD);
	public static final RegistryEntry<Potion> LONG_BLINDNESS = register("long_blindness", new Potion("long_blindness", new StatusEffectInstance(StatusEffects.BLINDNESS, 800)));

	public static final RegistryEntry<Potion> LEVITATION = register("levitation", new Potion("levitation", new StatusEffectInstance(StatusEffects.LEVITATION, 200)), Items.FERMENTED_SPIDER_EYE, Potions.SLOW_FALLING);
	public static final RegistryEntry<Potion> LONG_LEVITATION = register("long_levitation", new Potion("long_levitation", new StatusEffectInstance(StatusEffects.LEVITATION, 300)));
	public static final RegistryEntry<Potion> STRONG_LEVITATION = register("strong_levitation", new Potion("strong_levitation", new StatusEffectInstance(StatusEffects.LEVITATION, 30, 9)));

	public static final RegistryEntry<Potion> RESISTANCE = register("resistance", new Potion("resistance", new StatusEffectInstance(StatusEffects.RESISTANCE, 3600)), Items.NAUTILUS_SHELL, Potions.AWKWARD);
	public static final RegistryEntry<Potion> LONG_RESISTANCE = register("long_resistance", new Potion("long_resistance", new StatusEffectInstance(StatusEffects.RESISTANCE, 9600)));
	public static final RegistryEntry<Potion> STRONG_RESISTANCE = register("strong_resistance", new Potion("strong_resistance", new StatusEffectInstance(StatusEffects.RESISTANCE, 1800, 1)));

	public static final RegistryEntry<Potion> SATURATION = register("saturation", new Potion("saturation", new StatusEffectInstance(StatusEffects.SATURATION, 1, 7)), Items.BEETROOT, Potions.AWKWARD);
	public static final RegistryEntry<Potion> STRONG_SATURATION = register("strong_saturation", new Potion("strong_saturation", new StatusEffectInstance(StatusEffects.SATURATION, 1, 15)));

	public static final RegistryEntry<Potion> HUNGER = register("hunger", new Potion("hunger", new StatusEffectInstance(StatusEffects.HUNGER, 90 * 20)), Items.FERMENTED_SPIDER_EYE, SATURATION);
	public static final RegistryEntry<Potion> LONG_HUNGER = register("long_hunger", new Potion("long_hunger", new StatusEffectInstance(StatusEffects.HUNGER, 3 * 60 * 20)));
	public static final RegistryEntry<Potion> STRONG_HUNGER = register("strong_hunger", new Potion("strong_hunger", new StatusEffectInstance(StatusEffects.HUNGER, 60 * 20, 1)));

	public static final RegistryEntry<Potion> WITHER = register("wither", new Potion("wither", new StatusEffectInstance(StatusEffects.WITHER, 45 * 20)), Items.WITHER_ROSE, Potions.AWKWARD);
	public static final RegistryEntry<Potion> LONG_WITHER = register("long_wither", new Potion("long_wither", new StatusEffectInstance(StatusEffects.WITHER, 90 * 20)));
	public static final RegistryEntry<Potion> STRONG_WITHER = register("strong_wither", new Potion("strong_wither", new StatusEffectInstance(StatusEffects.WITHER, 450, 1)));

	public static final RegistryEntry<Potion> ABSORPTION = register("absorption", new Potion("absorption", new StatusEffectInstance(StatusEffects.ABSORPTION, 2 * 60 * 20, 1)), Items.GOLDEN_APPLE, Potions.AWKWARD);
	public static final RegistryEntry<Potion> LONG_ABSORPTION = register("long_absorption", new Potion("long_absorption", new StatusEffectInstance(StatusEffects.ABSORPTION, 4 * 60 * 20, 1)));
	public static final RegistryEntry<Potion> STRONG_ABSORPTION = register("strong_absorption", new Potion("strong_absorption", new StatusEffectInstance(StatusEffects.ABSORPTION, 1 * 60 * 20, 3)));

	public static final RegistryEntry<Potion> HEALTH_BOOST = register("health_boost", new Potion("health_boost", new StatusEffectInstance(StatusEffects.HEALTH_BOOST, 2 * 60 * 20)), Items.GLISTERING_MELON_SLICE, ABSORPTION);
	public static final RegistryEntry<Potion> LONG_HEALTH_BOOST = register("long_health_boost", new Potion("long_health_boost", new StatusEffectInstance(StatusEffects.HEALTH_BOOST, 4 * 60 * 20)));
	public static final RegistryEntry<Potion> STRONG_HEALTH_BOOST = register("strong_health_boost", new Potion("strong_health_boost", new StatusEffectInstance(StatusEffects.HEALTH_BOOST, 60 * 20, 1)));

	public static final RegistryEntry<Potion> CONDUIT_POWER = register("conduit_power", new Potion("conduit_power", new StatusEffectInstance(StatusEffects.CONDUIT_POWER, 3600)), Items.CONDUIT, Potions.AWKWARD);
	public static final RegistryEntry<Potion> LONG_CONDUIT_POWER = register("long_conduit_power", new Potion("long_conduit_power", new StatusEffectInstance(StatusEffects.CONDUIT_POWER, 9600)));
	public static final RegistryEntry<Potion> STRONG_CONDUIT_POWER = register("strong_conduit_power", new Potion("strong_conduit_power", new StatusEffectInstance(StatusEffects.CONDUIT_POWER, 1800, 1)));

	public static final RegistryEntry<Potion> DOLPHINS_GRACE = register("dolphins_grace", new Potion("dolphins_grace", new StatusEffectInstance(StatusEffects.DOLPHINS_GRACE, 3600)), Items.HEART_OF_THE_SEA, Potions.AWKWARD);
	public static final RegistryEntry<Potion> LONG_DOLPHINS_GRACE = register("long_dolphins_grace", new Potion("long_dolphins_grace", new StatusEffectInstance(StatusEffects.DOLPHINS_GRACE, 9600)));
	public static final RegistryEntry<Potion> STRONG_DOLPHINS_GRACE = register("strong_dolphins_grace", new Potion("strong_dolphins_grace", new StatusEffectInstance(StatusEffects.DOLPHINS_GRACE, 1800, 1)));

	public static final RegistryEntry<Potion> GLOWING = register("glowing", new Potion("glowing", new StatusEffectInstance(StatusEffects.GLOWING, 3600)), Items.GLOW_INK_SAC, Potions.AWKWARD);
	public static final RegistryEntry<Potion> LONG_GLOWING = register("long_glowing", new Potion("long_glowing", new StatusEffectInstance(StatusEffects.GLOWING, 9600)));
	public static final RegistryEntry<Potion> STRONG_GLOWING = register("strong_glowing", new Potion("strong_glowing", new StatusEffectInstance(StatusEffects.GLOWING, 1800, 1)));

	public static final RegistryEntry<Potion> DARKNESS = register("darkness", new Potion("darkness", new StatusEffectInstance(StatusEffects.DARKNESS, 3600)), Items.OBSIDIAN, Potions.AWKWARD);
	public static final RegistryEntry<Potion> LONG_DARKNESS = register("long_darkness", new Potion("long_darkness", new StatusEffectInstance(StatusEffects.DARKNESS, 9600)));
	public static final RegistryEntry<Potion> STRONG_DARKNESS = register("strong_darkness", new Potion("strong_darkness", new StatusEffectInstance(StatusEffects.DARKNESS, 1800, 1)));

	public static final RegistryEntry<Potion> TRIAL_OMEN = register("trial_omen", new Potion("trial_omen", new StatusEffectInstance(StatusEffects.TRIAL_OMEN, 1200)), Items.OMINOUS_BOTTLE, Potions.AWKWARD);
	public static final RegistryEntry<Potion> LONG_TRIAL_OMEN = register("long_trial_omen", new Potion("long_trial_omen", new StatusEffectInstance(StatusEffects.TRIAL_OMEN, 2400)));
	public static final RegistryEntry<Potion> STRONG_TRIAL_OMEN = register("strong_trial_omen", new Potion("strong_trial_omen", new StatusEffectInstance(StatusEffects.TRIAL_OMEN, 600, 1)));
	public static final RegistryEntry<Potion> RAID_OMEN = register("raid_omen", new Potion("raid_omen", new StatusEffectInstance(StatusEffects.RAID_OMEN, 1200)), Items.OMINOUS_TRIAL_KEY, Potions.AWKWARD);
	public static final RegistryEntry<Potion> LONG_RAID_OMEN = register("long_raid_omen", new Potion("long_raid_omen", new StatusEffectInstance(StatusEffects.RAID_OMEN, 2400)));
	public static final RegistryEntry<Potion> STRONG_RAID_OMEN = register("strong_raid_omen", new Potion("strong_raid_omen", new StatusEffectInstance(StatusEffects.RAID_OMEN, 600, 1)));

	public static final RegistryEntry<Potion> BREATH_OF_THE_NAUTILUS = register("breath_of_the_nautilus", new Potion("breath_of_the_nautilus", new StatusEffectInstance(StatusEffects.BREATH_OF_THE_NAUTILUS, 3600)), Items.NAUTILUS_SHELL, Potions.AWKWARD);
	public static final RegistryEntry<Potion> LONG_BREATH_OF_THE_NAUTILUS = register("long_breath_of_the_nautilus", new Potion("long_breath_of_the_nautilus", new StatusEffectInstance(StatusEffects.BREATH_OF_THE_NAUTILUS, 9600)));
	public static final RegistryEntry<Potion> STRONG_BREATH_OF_THE_NAUTILUS = register("strong_breath_of_the_nautilus", new Potion("strong_breath_of_the_nautilus", new StatusEffectInstance(StatusEffects.BREATH_OF_THE_NAUTILUS, 1800, 1)));

	// Potion registration happens in the static initializers above; this only
	// forces class initialization when called from ModInitializer.
	public static void init() {}

	public static void registerRecipes(BrewingRecipeRegistry.Builder builder) {
		RECIPES.forEach(r -> r.init(builder));
		mapPotions(ABSORPTION, Items.FERMENTED_SPIDER_EYE, Potions.HARMING, builder);
		mapPotions(HEALTH_BOOST, Items.FERMENTED_SPIDER_EYE, Potions.HARMING, builder);
		mapPotions(Potions.AWKWARD, Items.EMERALD, Potions.LUCK, builder);
	}

	private static Identifier idOf(RegistryEntry<Potion> entry) {
		return entry.getKey().orElseThrow().getValue();
	}

	private static RegistryEntry<Potion> register(String id, Potion potion) {
		return Registry.registerReference(Registries.POTION, Identifier.of(Init.MODID, id), potion);
	}

	private static RegistryEntry<Potion> register(String id, Potion potion, Item ingredient, RegistryEntry<Potion> from) {
		RECIPES.add(new RecipeToInit(from, ingredient, potion, id));
		return register(id, potion);
	}

	private static void mapPotions(RegistryEntry<Potion> in, Item ingredient, RegistryEntry<Potion> result, BrewingRecipeRegistry.Builder builder) {
		Identifier inId = idOf(in);
		Identifier outId = idOf(result);
		var inLong = Registries.POTION.getEntry(Identifier.of(inId.getNamespace(), "long_" + inId.getPath()));
		var inStrong = Registries.POTION.getEntry(Identifier.of(inId.getNamespace(), "strong_" + inId.getPath()));
		var outLong = Registries.POTION.getEntry(Identifier.of(outId.getNamespace(), "long_" + outId.getPath()));
		var outStrong = Registries.POTION.getEntry(Identifier.of(outId.getNamespace(), "strong_" + outId.getPath()));
		if (outLong.isPresent() && inLong.isPresent()) {
			builder.registerPotionRecipe(inLong.get(), ingredient, outLong.get());
		}
		if (outStrong.isPresent() && inStrong.isPresent()) {
			builder.registerPotionRecipe(inStrong.get(), ingredient, outStrong.get());
		}
		builder.registerPotionRecipe(in, ingredient, result);
	}

	private static void variantRecipes(RegistryEntry<Potion> potion, BrewingRecipeRegistry.Builder builder) {
		Identifier id = idOf(potion);
		var lengthy = Registries.POTION.getEntry(Identifier.of(id.getNamespace(), "long_" + id.getPath()));
		var strong = Registries.POTION.getEntry(Identifier.of(id.getNamespace(), "strong_" + id.getPath()));
		if (lengthy.isPresent()) {
			builder.registerPotionRecipe(potion, Items.REDSTONE, lengthy.get());
		}
		if (strong.isPresent()) {
			builder.registerPotionRecipe(potion, Items.GLOWSTONE_DUST, strong.get());
		}
	}

	private static class RecipeToInit {
		private final RegistryEntry<Potion> in;
		private final Item ingredient;
		private final Potion resultPotion;
		private final String resultId;

		private RecipeToInit(RegistryEntry<Potion> in, Item ingredient, Potion resultPotion, String resultId) {
			this.in = in;
			this.ingredient = ingredient;
			this.resultPotion = resultPotion;
			this.resultId = resultId;
		}

		public void init(BrewingRecipeRegistry.Builder builder) {
			// Resolve the result entry by id (registration happens in static init).
			var result = Registries.POTION.getEntry(Identifier.of(Init.MODID, resultId));
			if (result.isEmpty()) return;
			mapPotions(in, ingredient, result.get(), builder);
			variantRecipes(result.get(), builder);
		}
	}
}
