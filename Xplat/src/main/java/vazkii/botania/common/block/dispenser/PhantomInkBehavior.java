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

import vazkii.botania.api.block.PhantomInkableBlock;

public class PhantomInkBehavior implements DispenseBehavior {
	public static final MapCodec<PhantomInkBehavior> MAP_CODEC = MapCodec.unit(new PhantomInkBehavior());

	@Override
	public DispenseResult execute(BlockSource source, ItemStack stack) {
		Level world = source.level();
		Direction facing = source.state().getValue(DispenserBlock.FACING);
		BlockPos pos = source.pos().relative(facing);
		PhantomInkableBlock inkable = PhantomInkableBlock.LOOKUP.find(world, pos);
		return (inkable != null && inkable.onPhantomInked(null, stack, facing.getOpposite()))
				? DispenseResult.success(stack)
				: DispenseResult.stoppingFailure();
	}

	@Override
	public MapCodec<? extends DispenseBehavior> codec() {
		return MAP_CODEC;
	}
}
