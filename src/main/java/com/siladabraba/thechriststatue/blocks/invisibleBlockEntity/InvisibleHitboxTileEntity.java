package com.siladabraba.thechriststatue.blocks.invisibleBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/*
 * CUSTOM BLOCKENTITY FOR INVISIBLE BLOCK THAT STORES THE BASEBLOCK OF THE STATUE
 * */

public class InvisibleHitboxTileEntity extends BlockEntity {
	
	// Will store base block position;
	private BlockPos basePos;
	
	public InvisibleHitboxTileEntity(BlockPos pos, BlockState state) {
		super(InvisibleHitboxBlockEntityRegister.INVISIBLE_HITBOX_ENTITY.get(), pos, state);
	}
	
	// Call this method to set the base block position to basePos
	public void setBasePos(BlockPos basePos) {
		this.basePos = basePos;
		setChanged();
	}
	
	// Call this method to get the base block position;
	public BlockPos getBasePos() {
		return basePos;
	}
	
	@Override
	protected void saveAdditional(CompoundTag tag) {
		super.saveAdditional(tag);
		
		if (basePos != null) {
			tag.putInt("BaseX", basePos.getX());
			tag.putInt("BaseY", basePos.getY());
			tag.putInt("BaseZ", basePos.getZ());
		}
	}
	
	@Override
	public void load(CompoundTag tag) {
		super.load(tag);
			
		if(tag.contains("BaseX")) {
			this.basePos = new BlockPos(tag.getInt("BaseX"), tag.getInt("BaseY"), tag.getInt("BaseZ"));
		}
	}
}

