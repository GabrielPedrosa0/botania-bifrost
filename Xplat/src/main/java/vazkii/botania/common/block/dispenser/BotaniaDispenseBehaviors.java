package vazkii.botania.common.block.dispenser;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.dispenser.DispenseBehaviorIds;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

import vazkii.botania.common.block.BotaniaBlocks;
import vazkii.botania.common.item.BotaniaItems;

import java.util.List;
import java.util.function.BiConsumer;

import static vazkii.botania.api.BotaniaAPI.botaniaRL;

/**
 * PORT-26.4: dispense behaviors are data now. The types are registered here, data/botania/dispense_behavior lists
 * what each behavior does, and the items refer to those lists through their dispense_behavior component.
 */
public final class BotaniaDispenseBehaviors {
	private BotaniaDispenseBehaviors() {}

	public static void registerTypes(BiConsumer<Identifier, MapCodec<? extends DispenseBehavior>> types) {
		types.accept(botaniaRL("cocoa_beans"), CocoaBeansBehavior.MAP_CODEC);
		types.accept(botaniaRL("corporea_spark"), CorporeaSparkBehavior.MAP_CODEC);
		types.accept(botaniaRL("ender_essence_bottling"), EnderEssenceBottlingBehavior.MAP_CODEC);
		types.accept(botaniaRL("fel_pumpkin"), FelPumpkinBehavior.MAP_CODEC);
		types.accept(botaniaRL("grass_seeds"), GrassSeedsBehavior.MAP_CODEC);
		types.accept(botaniaRL("mana_pool_minecart"), ManaPoolMinecartBehavior.MAP_CODEC);
		types.accept(botaniaRL("mana_spark"), ManaSparkBehavior.MAP_CODEC);
		types.accept(botaniaRL("phantom_ink"), PhantomInkBehavior.MAP_CODEC);
		types.accept(botaniaRL("plant_seeds"), SeedsBehavior.MAP_CODEC);
		types.accept(botaniaRL("floral_obedience_stick"), StickBehavior.MAP_CODEC);
		types.accept(botaniaRL("wand"), WandBehavior.MAP_CODEC);
	}

	public static void assignToItems(BiConsumer<ItemLike, ResourceKey<List<DispenseBehavior>>> items) {
		items.accept(BotaniaItems.WAND_OF_THE_FOREST, key("wand"));
		items.accept(BotaniaItems.WAND_OF_THE_ELVEN_FOREST, key("wand"));
		items.accept(BotaniaItems.PHANTOM_INK, key("phantom_ink"));
		items.accept(BotaniaItems.FLORAL_OBEDIENCE_STICK, key("floral_obedience_stick"));
		items.accept(BotaniaItems.MANA_POOL_MINECART, key("mana_pool_minecart"));
		items.accept(BotaniaBlocks.FEL_PUMPKIN, key("fel_pumpkin"));
		items.accept(BotaniaItems.MANA_SPARK, key("mana_spark"));
		items.accept(BotaniaItems.CORPOREA_SPARK, key("corporea_spark"));
		items.accept(BotaniaItems.MASTER_CORPOREA_SPARK, key("corporea_spark"));
		items.accept(BotaniaItems.CREATIVE_CORPOREA_SPARK, key("corporea_spark"));
		items.accept(BotaniaItems.ALFGLASS_FLASK, key("ender_essence_bottling"));
		items.accept(BotaniaItems.PASTURE_SEEDS, key("grass_seeds"));
		items.accept(BotaniaItems.BOREAL_SEEDS, key("grass_seeds"));
		items.accept(BotaniaItems.INFESTATION_SPORES, key("grass_seeds"));
		items.accept(BotaniaItems.DRY_SEEDS, key("grass_seeds"));
		items.accept(BotaniaItems.GOLDEN_SEEDS, key("grass_seeds"));
		items.accept(BotaniaItems.VIVID_SEEDS, key("grass_seeds"));
		items.accept(BotaniaItems.SCORCHED_SEEDS, key("grass_seeds"));
		items.accept(BotaniaItems.INFUSED_SEEDS, key("grass_seeds"));
		items.accept(BotaniaItems.MUTATED_SEEDS, key("grass_seeds"));
		items.accept(BotaniaBlocks.GAIA_HEAD, DispenseBehaviorIds.EQUIPMENT);
		items.accept(BotaniaItems.PURE_ENDER_ESSENCE, DispenseBehaviorIds.DEFAULT_PROJECTILE);
		items.accept(BotaniaItems.VINE_BALL, DispenseBehaviorIds.DEFAULT_PROJECTILE);
		items.accept(BotaniaItems.MANASTEEL_SHEARS, DispenseBehaviorIds.SHEARS);
		items.accept(BotaniaItems.ELEMENTIUM_SHEARS, DispenseBehaviorIds.SHEARS);

		// Copied from Quark, for the seed planting feature. Quark's own feature disables itself if Botania is present
		items.accept(Items.WHEAT_SEEDS, key("plant_wheat"));
		items.accept(Items.POTATO, key("plant_potatoes"));
		items.accept(Items.CARROT, key("plant_carrots"));
		items.accept(Items.NETHER_WART, key("plant_nether_wart"));
		items.accept(Items.PUMPKIN_SEEDS, key("plant_pumpkin_stem"));
		items.accept(Items.MELON_SEEDS, key("plant_melon_stem"));
		items.accept(Items.BEETROOT_SEEDS, key("plant_beetroots"));
		items.accept(Items.TORCHFLOWER_SEEDS, key("plant_torchflower_crop"));
		items.accept(Items.PITCHER_POD, key("plant_pitcher_crop"));
		items.accept(Items.CHORUS_FLOWER, key("plant_chorus_flower"));
		items.accept(Items.COCOA_BEANS, key("cocoa_beans"));
	}

	private static ResourceKey<List<DispenseBehavior>> key(String name) {
		return ResourceKey.create(Registries.DISPENSE_BEHAVIOR, botaniaRL(name));
	}
}
