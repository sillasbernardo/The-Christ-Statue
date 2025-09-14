package com.siladabraba.thechriststatue.blocks.invisibleBlockEntity;

import com.siladabraba.thechriststatue.TheChristStatue;
import com.siladabraba.thechriststatue.blocks.InvisibleHitboxBlockRegister;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class InvisibleHitboxBlockEntityRegister {

	public static final DeferredRegister<BlockEntityType<?>> INVISIBLE_HITBOX_ENTITY_REGISTER = DeferredRegister
			.create(ForgeRegistries.BLOCK_ENTITY_TYPES, TheChristStatue.MOD_ID);
	
	public static final RegistryObject<BlockEntityType<InvisibleHitboxTileEntity>> INVISIBLE_HITBOX_ENTITY = INVISIBLE_HITBOX_ENTITY_REGISTER
			.register("invisiblehitboxentity", () -> BlockEntityType.Builder.of(InvisibleHitboxTileEntity::new, 
					InvisibleHitboxBlockRegister.INVISIBLE_HITBOX_BLOCK.get()).build(null));
	
	public static void register() {
		INVISIBLE_HITBOX_ENTITY_REGISTER.register(FMLJavaModLoadingContext.get().getModEventBus());
	}
}
