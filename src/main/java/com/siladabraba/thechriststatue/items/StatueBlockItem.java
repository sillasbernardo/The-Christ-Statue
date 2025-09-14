package com.siladabraba.thechriststatue.items;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class StatueBlockItem extends BlockItem {
	public StatueBlockItem(Block block, Item.Properties properties) {
		super(block, properties);
	}
	
	@Override
	public String getDescriptionId() {
		return this.getBlock().getDescriptionId();
	}
}
