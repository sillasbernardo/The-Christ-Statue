package com.siladabraba.thechriststatue;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import com.siladabraba.thechriststatue.blocks.*;
import com.siladabraba.thechriststatue.blocks.baseBlockEntity.JesusStatueBlockEntityRegister;
import com.siladabraba.thechriststatue.blocks.invisibleBlockEntity.InvisibleHitboxBlockEntityRegister;
import com.siladabraba.thechriststatue.items.*;

// Main file
@Mod("thechriststatue")
public class TheChristStatue {
	
	/*
		--- CHECKLIST ---
		* Bug: Fix overshoot view
		* Block break shows particles of untextured block
		* Bad lighting
		* Invisible block won't break full statue in Creative mode, only survival
	
	*/
	
	
	public static final String MOD_ID = "thechriststatue";
	public static final String TEXTURE_LOCATION = "textures/block/jesus_statue.png";
	public static final Float BLOCK_STRENGH = 1f;

	public TheChristStatue() {
		IEventBus eventBus = FMLJavaModLoadingContext.get().getModEventBus();
		
		// Registers plain blocks
		StatueBlockRegister.register();
		InvisibleHitboxBlockRegister.register();
		
		// Register item
		StatueItem.register(eventBus);
		
		// Register BlockEntities
		JesusStatueBlockEntityRegister.register();
		InvisibleHitboxBlockEntityRegister.register();
	}
}
