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
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;

import vazkii.botania.api.block.Wandable;

public class WandBehavior implements DispenseBehavior {
	public static final MapCodec<WandBehavior> MAP_CODEC = MapCodec.unit(new WandBehavior());


	@Override
	public DispenseResult execute(BlockSource source, ItemStack stack) {
		Level world = source.level();
		Direction facing = source.state().getValue(DispenserBlock.FACING);
		BlockPos pos = source.pos().relative(facing);
		BlockState state = world.getBlockState(pos);
		Direction side = facing.getOpposite();
		Wandable wandable = Wandable.LOOKUP.find(world, pos, state, null, side);
		return (wandable != null && wandable.onUsedByWand(null, stack, side))
				? DispenseResult.success(stack)
				: DispenseResult.stoppingFailure();
	}

	@Override
	public MapCodec<? extends DispenseBehavior> codec() {
		return MAP_CODEC;
	}
}
