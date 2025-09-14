package com.siladabraba.thechriststatue.blocks.invisibleBlockEntity;

import javax.annotation.Nullable;

import com.siladabraba.thechriststatue.blocks.baseBlockEntity.JesusStatueBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

// THE INVISIBLE BLOCK AS ENTITYBLOCK REPLACING DEFAULT BLOCK

public class InvisibleHitboxBlockEntity extends Block implements EntityBlock {

	public InvisibleHitboxBlockEntity(BlockBehaviour.Properties properties) {
		super(properties);
	}

	// Whenever the player destroys the invisible block
	@Override
	public void playerDestroy(Level world, Player player, BlockPos pos, BlockState state,
			@Nullable BlockEntity blockEntity, ItemStack stack) {
		super.playerDestroy(world, player, pos, state, blockEntity, stack);

		// Check if the world is on clientside and if this blockEntity (this actual
		// block) is instance
		// of InvisibleHitboxTileEntity, then gets access to InvisibleHitboxTileEntity
		// via tile
		if (!world.isClientSide && blockEntity instanceof InvisibleHitboxTileEntity tile) {
			// gets the base block position
			BlockPos basePos = tile.getBasePos();

			// Pass if base block exists (has a position)
			if (basePos != null) {
				// Gets the actual block state
				BlockState baseState = world.getBlockState(basePos);

				// Check if the base block that this instance stored position is instance of the
				// real base block
				if (baseState.getBlock() instanceof JesusStatueBlockEntity baseBlock) {
					// Call the base block playerDestroy method, that triggers the statue
					// destruction
					baseBlock.playerDestroy(world, player, basePos, baseState, world.getBlockEntity(basePos),
							ItemStack.EMPTY);

					// Asks the world to remove the base block
					world.removeBlock(basePos, false);
				}
			}
		}

	}
	// SET THIS ON TO MAKE THE BLOCKS INVISIBLE

	@Override
	public RenderShape getRenderShape(BlockState state) {
		return RenderShape.INVISIBLE;
	}

	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		// Full cube shape for collision
		return Block.box(0, 0, 0, 16, 16, 16);
	}

	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new InvisibleHitboxTileEntity(pos, state);
	}
}
