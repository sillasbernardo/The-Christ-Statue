package com.siladabraba.thechriststatue.items;

import com.siladabraba.thechriststatue.TheChristStatue;
import com.siladabraba.thechriststatue.blocks.StatueBlockRegister;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus; 
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

// REGISTER THE BLOCK ITEM IN THE WORLD

public class StatueItem {
	public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(
			ForgeRegistries.ITEMS, TheChristStatue.MOD_ID);
	
	public static final RegistryObject<Item> JESUS_STATUE_ITEM = 
			ITEMS.register("jesus_statue", () -> new StatueBlockItem(StatueBlockRegister.JESUS_STATUE_BLOCK.get(),
					new Item.Properties().tab(CreativeModeTab.TAB_DECORATIONS)));
	
	public static void register(IEventBus eventBus) {
		ITEMS.register(eventBus);
	}
}
