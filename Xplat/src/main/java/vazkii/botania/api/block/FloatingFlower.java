/*
 * This class is distributed as part of the Botania Mod.
 * Get the Source Code in github:
 * https://github.com/Vazkii/Botania
 *
 * Botania is Open Source and distributed under the
 * Botania License: http://botaniamod.net/license.php
 */
package vazkii.botania.api.block;

import net.minecraft.core.HolderGetter;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;

public interface FloatingFlower {

	IslandType getIslandType();

	void setIslandType(IslandType type);

	Tag writeNBT(HolderGetter.Provider registries);

	void readNBT(CompoundTag nbt, HolderGetter.Provider registries);

}
