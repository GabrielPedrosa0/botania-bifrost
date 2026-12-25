/*
 * This class is distributed as part of the Botania Mod.
 * Get the Source Code in github:
 * https://github.com/Vazkii/Botania
 *
 * Botania is Open Source and distributed under the
 * Botania License: http://botaniamod.net/license.php
 */
package vazkii.botania.client.gui.box;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.social.EntityPortraitWidget;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

import vazkii.botania.client.lib.ResourcesLib;

public class TrinketCaseScreen extends AbstractContainerScreen<TrinketCaseMenu> {

	private static final Identifier texture = Identifier.parse(ResourcesLib.GUI_BAUBLE_BOX);

	public TrinketCaseScreen(TrinketCaseMenu container, Inventory playerInventory, Component title) {
		super(container, playerInventory, title);
	}

	@Override
	protected void extractLabels(GuiGraphicsExtractor guiGraphics) {
		// No-op, there's no space for gui titles
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics) {
		super.extractBackground(guiGraphics);
		guiGraphics.blit(GuiPipeline.TEXTURED, texture, leftPos, topPos, 0, 0, imageWidth, imageHeight, 256, 256);
		EntityPortraitWidget.extractEntityInInventoryFollowsMouse(guiGraphics,
				leftPos + 8, topPos + 8, leftPos + 57, topPos + 78,
				30F, 0.0625F, minecraft.player);
	}

}
