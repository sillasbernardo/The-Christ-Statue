package com.siladabraba.thechriststatue.blocks;

import com.siladabraba.thechriststatue.TheChristStatue;
import com.siladabraba.thechriststatue.blocks.invisibleBlockEntity.InvisibleHitboxBlockEntity;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Material;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class InvisibleHitboxBlockRegister {
	public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, TheChristStatue.MOD_ID);
	
	public static final RegistryObject<Block> INVISIBLE_HITBOX_BLOCK = BLOCKS.register("invisible_hitbox_block", () -> new InvisibleHitboxBlockEntity(BlockBehaviour.Properties.of(Material.STONE).strength(TheChristStatue.BLOCK_STRENGH).noOcclusion()));
	
	public static void register() {
		BLOCKS.register(FMLJavaModLoadingContext.get().getModEventBus());
	}
}
