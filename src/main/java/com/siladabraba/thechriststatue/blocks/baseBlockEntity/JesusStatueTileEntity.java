package com.siladabraba.thechriststatue.blocks.baseBlockEntity;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

/*
 * Purpose: The actual dynamic instance of your block in the world.
 * Constructor: Called by JesusStatueEntityBlock.newBlockEntity().
 * Stores per-block data, logic, or custom rendering 
 (even if currently empty, this is the object Minecraft instantiates when you place the block).
*/

public class JesusStatueTileEntity extends BlockEntity {
	
	public boolean hasDropped = false;
	
	public List<BlockPos> hitboxPositions = new ArrayList<>();
	
	public JesusStatueTileEntity(BlockPos pos, BlockState state) {
		super(JesusStatueBlockEntityRegister.STATUE_BLOCK_ENTITY.get(), pos, state);
	}
	
	public void removeAllHitboxes() {
		if (level == null) return;
		
		for (BlockPos hitboxPos : hitboxPositions) {
			level.removeBlock(hitboxPos, false);
		}
	}
	
	@Override
	public AABB getRenderBoundingBox() {
		return new AABB(this.worldPosition).inflate(3.0);
	}
}
