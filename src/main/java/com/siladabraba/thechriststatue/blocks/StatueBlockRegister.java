package com.siladabraba.thechriststatue.blocks;

import com.siladabraba.thechriststatue.TheChristStatue;
import com.siladabraba.thechriststatue.blocks.baseBlockEntity.JesusStatueBlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Material;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

// REGISTER BOTH BASE BLOCK & INVISIBLE BLOCK TO FORGE

@Mod.EventBusSubscriber(modid = TheChristStatue.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class StatueBlockRegister {
	
	public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(
			ForgeRegistries.BLOCKS, TheChristStatue.MOD_ID);

	// Register the base block (serves as the root block to handle placement & destruction)
	public static final RegistryObject<Block> JESUS_STATUE_BLOCK = BLOCKS.register(
			"jesus_statue_block", () -> new JesusStatueBlockEntity(BlockBehaviour.Properties.of(Material.STONE)
					.strength(TheChristStatue.BLOCK_STRENGH)));

	
	public static void register() {
		BLOCKS.register(FMLJavaModLoadingContext.get().getModEventBus());
	}
}
