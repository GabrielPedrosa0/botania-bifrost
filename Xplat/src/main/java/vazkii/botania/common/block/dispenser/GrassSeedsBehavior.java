/*
 * This class is distributed as part of the Botania Mod.
 * Get the Source Code in github:
 * https://github.com/Vazkii/Botania
 *
 * Botania is Open Source and distributed under the
 * Botania License: http://botaniamod.net/license.php
 */

package vazkii.botania.common.block.dispenser;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;

import vazkii.botania.common.item.GrassSeedsItem;
import vazkii.botania.network.clientbound.GrassSeedsEffectPacket;
import vazkii.botania.xplat.XplatAbstractions;

public class GrassSeedsBehavior implements DispenseBehavior {
	public static final MapCodec<GrassSeedsBehavior> MAP_CODEC = MapCodec.unit(new GrassSeedsBehavior());

	@Override
	public DispenseResult execute(BlockSource source, ItemStack stack) {
		if (stack.getItem() instanceof GrassSeedsItem seedsItem) {
			ServerLevel world = source.level();
			BlockPos pos = source.pos().relative(source.state().getValue(DispenserBlock.FACING));

			if (seedsItem.applySeeds(world, pos, stack).consumesAction()) {
				XplatAbstractions.INSTANCE.sendToNear(world, pos,
						new GrassSeedsEffectPacket(pos, seedsItem.getColor()));
				return DispenseResult.success(stack);
			}
		}
		// the next behavior in the list drops the item
		return DispenseResult.failure();
	}

	@Override
	public MapCodec<? extends DispenseBehavior> codec() {
		return MAP_CODEC;
	}
}
