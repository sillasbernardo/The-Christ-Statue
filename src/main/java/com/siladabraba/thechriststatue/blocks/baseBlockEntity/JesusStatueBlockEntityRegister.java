package com.siladabraba.thechriststatue.blocks.baseBlockEntity;

import com.siladabraba.thechriststatue.TheChristStatue;
import com.siladabraba.thechriststatue.blocks.StatueBlockRegister;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

// Registers the BlockEntityType with Forge
// Acts as a template/factory telling Minecraft
// how to create JesusStatueTileEntity instances and which blocks use them.
// Minecraft references this during mod loading; not per-block placement.

public class JesusStatueBlockEntityRegister {
	
	public static final DeferredRegister<BlockEntityType<?>> STATUE_BLOCK_ENTITY_REGISTER = DeferredRegister
			.create(ForgeRegistries.BLOCK_ENTITY_TYPES, TheChristStatue.MOD_ID);
	
	// Registrying StatueBlockEntityType to be used by BlockEntity subclass
	public static final RegistryObject<BlockEntityType<JesusStatueTileEntity>> STATUE_BLOCK_ENTITY = STATUE_BLOCK_ENTITY_REGISTER
			.register("statueblockentity", () -> BlockEntityType.Builder.of(JesusStatueTileEntity::new,
					StatueBlockRegister.JESUS_STATUE_BLOCK.get()).build(null));
	
	public static void register() {
		STATUE_BLOCK_ENTITY_REGISTER.register(FMLJavaModLoadingContext.get().getModEventBus());
	}
}