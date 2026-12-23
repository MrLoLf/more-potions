package net.mrlolf.morepotions;

import java.util.ArrayList;
import java.util.Collection;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.Potions;


public final class MorePotions {

	private MorePotions() {}



	public static final Holder<Potion> HASTE = register("haste", new Potion("haste", new MobEffectInstance(MobEffects.HASTE, 3600)));
	public static final Holder<Potion> LONG_HASTE = register("long_haste", new Potion("long_haste", new MobEffectInstance(MobEffects.HASTE, 9600)));
	public static final Holder<Potion> STRONG_HASTE = register("strong_haste", new Potion("strong_haste", new MobEffectInstance(MobEffects.HASTE, 1800, 1)));

	public static final Holder<Potion> MINING_FATIGUE = register("mining_fatigue", new Potion("mining_fatigue", new MobEffectInstance(MobEffects.MINING_FATIGUE, 3600)));
	public static final Holder<Potion> LONG_MINING_FATIGUE = register("long_mining_fatigue", new Potion("long_mining_fatigue", new MobEffectInstance(MobEffects.MINING_FATIGUE, 9600)));
	public static final Holder<Potion> STRONG_MINING_FATIGUE = register("strong_mining_fatigue", new Potion("strong_mining_fatigue", new MobEffectInstance(MobEffects.MINING_FATIGUE, 1800, 1)));

	public static final Holder<Potion> UNLUCK = register("unluck", new Potion("unluck", new MobEffectInstance(MobEffects.UNLUCK, 6000)));

	public static final Holder<Potion> NAUSEA = register("nausea", new Potion("nausea", new MobEffectInstance(MobEffects.NAUSEA, 900)));
	public static final Holder<Potion> LONG_NAUSEA = register("long_nausea", new Potion("long_nausea", new MobEffectInstance(MobEffects.NAUSEA, 1800)));

	public static final Holder<Potion> BLINDNESS = register("blindness", new Potion("blindness", new MobEffectInstance(MobEffects.BLINDNESS, 400)));
	public static final Holder<Potion> LONG_BLINDNESS = register("long_blindness", new Potion("long_blindness", new MobEffectInstance(MobEffects.BLINDNESS, 800)));

	public static final Holder<Potion> LEVITATION = register("levitation", new Potion("levitation", new MobEffectInstance(MobEffects.LEVITATION, 200)));
	public static final Holder<Potion> LONG_LEVITATION = register("long_levitation", new Potion("long_levitation", new MobEffectInstance(MobEffects.LEVITATION, 300)));
	public static final Holder<Potion> STRONG_LEVITATION = register("strong_levitation", new Potion("strong_levitation", new MobEffectInstance(MobEffects.LEVITATION, 30, 9)));

	public static final Holder<Potion> RESISTANCE = register("resistance", new Potion("resistance", new MobEffectInstance(MobEffects.RESISTANCE, 3600)));
	public static final Holder<Potion> LONG_RESISTANCE = register("long_resistance", new Potion("long_resistance", new MobEffectInstance(MobEffects.RESISTANCE, 9600)));
	public static final Holder<Potion> STRONG_RESISTANCE = register("strong_resistance", new Potion("strong_resistance", new MobEffectInstance(MobEffects.RESISTANCE, 1800, 1)));

	public static final Holder<Potion> SATURATION = register("saturation", new Potion("saturation", new MobEffectInstance(MobEffects.SATURATION, 1, 7)));
	public static final Holder<Potion> STRONG_SATURATION = register("strong_saturation", new Potion("strong_saturation", new MobEffectInstance(MobEffects.SATURATION, 1, 15)));

	public static final Holder<Potion> HUNGER = register("hunger", new Potion("hunger", new MobEffectInstance(MobEffects.HUNGER, 90 * 20)));
	public static final Holder<Potion> LONG_HUNGER = register("long_hunger", new Potion("long_hunger", new MobEffectInstance(MobEffects.HUNGER, 3 * 60 * 20)));
	public static final Holder<Potion> STRONG_HUNGER = register("strong_hunger", new Potion("strong_hunger", new MobEffectInstance(MobEffects.HUNGER, 60 * 20, 1)));

	public static final Holder<Potion> WITHER = register("wither", new Potion("wither", new MobEffectInstance(MobEffects.WITHER, 45 * 20)));
	public static final Holder<Potion> LONG_WITHER = register("long_wither", new Potion("long_wither", new MobEffectInstance(MobEffects.WITHER, 90 * 20)));
	public static final Holder<Potion> STRONG_WITHER = register("strong_wither", new Potion("strong_wither", new MobEffectInstance(MobEffects.WITHER, 450, 1)));

	public static final Holder<Potion> ABSORPTION = register("absorption", new Potion("absorption", new MobEffectInstance(MobEffects.ABSORPTION, 2 * 60 * 20, 1)));
	public static final Holder<Potion> LONG_ABSORPTION = register("long_absorption", new Potion("long_absorption", new MobEffectInstance(MobEffects.ABSORPTION, 4 * 60 * 20, 1)));
	public static final Holder<Potion> STRONG_ABSORPTION = register("strong_absorption", new Potion("strong_absorption", new MobEffectInstance(MobEffects.ABSORPTION, 1 * 60 * 20, 3)));

	public static final Holder<Potion> HEALTH_BOOST = register("health_boost", new Potion("health_boost", new MobEffectInstance(MobEffects.HEALTH_BOOST, 2 * 60 * 20)));
	public static final Holder<Potion> LONG_HEALTH_BOOST = register("long_health_boost", new Potion("long_health_boost", new MobEffectInstance(MobEffects.HEALTH_BOOST, 4 * 60 * 20)));
	public static final Holder<Potion> STRONG_HEALTH_BOOST = register("strong_health_boost", new Potion("strong_health_boost", new MobEffectInstance(MobEffects.HEALTH_BOOST, 60 * 20, 1)));

	public static final Holder<Potion> CONDUIT_POWER = register("conduit_power", new Potion("conduit_power", new MobEffectInstance(MobEffects.CONDUIT_POWER, 3600)));
	public static final Holder<Potion> LONG_CONDUIT_POWER = register("long_conduit_power", new Potion("long_conduit_power", new MobEffectInstance(MobEffects.CONDUIT_POWER, 9600)));
	public static final Holder<Potion> STRONG_CONDUIT_POWER = register("strong_conduit_power", new Potion("strong_conduit_power", new MobEffectInstance(MobEffects.CONDUIT_POWER, 1800, 1)));

	public static final Holder<Potion> DOLPHINS_GRACE = register("dolphins_grace", new Potion("dolphins_grace", new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 3600)));
	public static final Holder<Potion> LONG_DOLPHINS_GRACE = register("long_dolphins_grace", new Potion("long_dolphins_grace", new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 9600)));
	public static final Holder<Potion> STRONG_DOLPHINS_GRACE = register("strong_dolphins_grace", new Potion("strong_dolphins_grace", new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 1800, 1)));

	public static final Holder<Potion> GLOWING = register("glowing", new Potion("glowing", new MobEffectInstance(MobEffects.GLOWING, 3600)));
	public static final Holder<Potion> LONG_GLOWING = register("long_glowing", new Potion("long_glowing", new MobEffectInstance(MobEffects.GLOWING, 9600)));
	public static final Holder<Potion> STRONG_GLOWING = register("strong_glowing", new Potion("strong_glowing", new MobEffectInstance(MobEffects.GLOWING, 1800, 1)));

	public static final Holder<Potion> DARKNESS = register("darkness", new Potion("darkness", new MobEffectInstance(MobEffects.DARKNESS, 3600)));
	public static final Holder<Potion> LONG_DARKNESS = register("long_darkness", new Potion("long_darkness", new MobEffectInstance(MobEffects.DARKNESS, 9600)));
	public static final Holder<Potion> STRONG_DARKNESS = register("strong_darkness", new Potion("strong_darkness", new MobEffectInstance(MobEffects.DARKNESS, 1800, 1)));

	public static final Holder<Potion> TRIAL_OMEN = register("trial_omen", new Potion("trial_omen", new MobEffectInstance(MobEffects.TRIAL_OMEN, 1200)));
	public static final Holder<Potion> LONG_TRIAL_OMEN = register("long_trial_omen", new Potion("long_trial_omen", new MobEffectInstance(MobEffects.TRIAL_OMEN, 2400)));
	public static final Holder<Potion> STRONG_TRIAL_OMEN = register("strong_trial_omen", new Potion("strong_trial_omen", new MobEffectInstance(MobEffects.TRIAL_OMEN, 600, 1)));
	public static final Holder<Potion> RAID_OMEN = register("raid_omen", new Potion("raid_omen", new MobEffectInstance(MobEffects.RAID_OMEN, 1200)));
	public static final Holder<Potion> LONG_RAID_OMEN = register("long_raid_omen", new Potion("long_raid_omen", new MobEffectInstance(MobEffects.RAID_OMEN, 2400)));
	public static final Holder<Potion> STRONG_RAID_OMEN = register("strong_raid_omen", new Potion("strong_raid_omen", new MobEffectInstance(MobEffects.RAID_OMEN, 600, 1)));

	public static final Holder<Potion> BREATH_OF_THE_NAUTILUS = register("breath_of_the_nautilus", new Potion("breath_of_the_nautilus", new MobEffectInstance(MobEffects.BREATH_OF_THE_NAUTILUS, 3600)));
	public static final Holder<Potion> LONG_BREATH_OF_THE_NAUTILUS = register("long_breath_of_the_nautilus", new Potion("long_breath_of_the_nautilus", new MobEffectInstance(MobEffects.BREATH_OF_THE_NAUTILUS, 9600)));
	public static final Holder<Potion> STRONG_BREATH_OF_THE_NAUTILUS = register("strong_breath_of_the_nautilus", new Potion("strong_breath_of_the_nautilus", new MobEffectInstance(MobEffects.BREATH_OF_THE_NAUTILUS, 1800, 1)));

	// Potion registration happens in the static initializers above; this only
	// forces class initialization when called from ModInitializer.
	public static void init() {}


	private static Holder<Potion> register(String id, Potion potion) {
		return Registry.registerForHolder(BuiltInRegistries.POTION, Identifier.fromNamespaceAndPath(Init.MODID, id), potion);
	}







}
