package com.siladabraba.thechriststatue.blocks.baseBlockEntity;

import javax.annotation.Nullable;

import com.siladabraba.thechriststatue.blocks.InvisibleHitboxBlockRegister;
import com.siladabraba.thechriststatue.blocks.invisibleBlockEntity.InvisibleHitboxBlockEntity;
import com.siladabraba.thechriststatue.blocks.invisibleBlockEntity.InvisibleHitboxTileEntity;
import com.siladabraba.thechriststatue.items.StatueItem;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;

// THE BASE BLOCK AS ENTITYBLOCK REPLACING DEFAULT BLOCK

public class JesusStatueBlockEntity extends Block implements EntityBlock {
	public JesusStatueBlockEntity(BlockBehaviour.Properties properties) {
		super(properties);
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
	}

	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(FACING);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
	}

	// Handles block placement (creates the statue bone structure calling
	// InvisibleHitboxBlock and stacking up)
	@Override
	public void setPlacedBy(Level world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
		super.setPlacedBy(world, pos, state, placer, stack);

		if (!world.isClientSide) {
			Block invisible = InvisibleHitboxBlockRegister.INVISIBLE_HITBOX_BLOCK.get();

			Direction facing = state.getValue(FACING);

			// Main vertical stick: 10 blocks up from base
			for (int y = 1; y <= 10; y++) {
				BlockPos p = pos.above(y);
				world.setBlock(p, invisible.defaultBlockState(), 3);

				BlockEntity te = world.getBlockEntity(p);
				if (te instanceof InvisibleHitboxTileEntity invTE) {
					invTE.setBasePos(pos);
				}

			}

			// Horizontal arms at Y=8
			BlockPos armBase = pos.above(8);
			for (int x = 1; x <= 4; x++) {

				// Rotate arms
				BlockPos p1, p2;

				if (facing == Direction.NORTH || facing == Direction.SOUTH) {
					p1 = armBase.east(x);
					p2 = armBase.west(x);
				} else {
					p1 = armBase.north(x);
					p2 = armBase.south(x);
				}

				for (BlockPos p : new BlockPos[] { p1, p2 }) {
					world.setBlock(p, invisible.defaultBlockState(), 3);

					BlockEntity te = world.getBlockEntity(p);
					if (te instanceof InvisibleHitboxTileEntity invTE) {
						invTE.setBasePos(pos);
					}
				}
			}
		}
	}

	private void breakAllBlocks(Level world, BlockPos basePos, BlockState state) {
		if (world.isClientSide)
			return;

		// Remove vertical stick
		for (int y = 1; y <= 10; y++) {
			BlockPos p = basePos.above(y);
			if (world.getBlockState(p).getBlock() instanceof InvisibleHitboxBlockEntity
					|| world.getBlockState(p).getBlock() instanceof JesusStatueBlockEntity) {
				world.removeBlock(p, false);
			}
		}

		// Remove horizontal arms at Y=8
		Direction facing = state.getValue(FACING);
		BlockPos armBase = basePos.above(8);
		
		if (facing == Direction.NORTH || facing == Direction.SOUTH) {
			for (int x = 1; x <= 4; x++) {
				world.removeBlock(armBase.east(x), false);
				world.removeBlock(armBase.west(x), false);
			}	
		} else {
			for (int x = 1; x <= 4; x++) {
				world.removeBlock(armBase.north(x), false);
				world.removeBlock(armBase.south(x), false);
			}
		}
	}

	// Handles block removal (does the inverse removing the blocks once created)
	@Override
	public void onRemove(BlockState state, Level world, BlockPos pos, BlockState newState, boolean isMoving) {

		breakAllBlocks(world, pos, state);

		super.onRemove(state, world, pos, newState, isMoving);
	}

	// Decides what to do after the block is broken by the player (in this case,
	// drop the statueItem)
	@Override
	public void playerDestroy(Level world, Player player, BlockPos pos, BlockState state,
			@Nullable BlockEntity blockEntity, ItemStack stack) {
		super.playerDestroy(world, player, pos, state, blockEntity, stack);

		breakAllBlocks(world, pos, state);
		Block.popResource(world, pos, new ItemStack(StatueItem.JESUS_STATUE_ITEM.get()));
	}

	// Returns the block when placed (only for EntityBlock)
	@Override
	public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
		return new JesusStatueTileEntity(pos, state);
	}

	@Override
	public RenderShape getRenderShape(BlockState state) {
		return RenderShape.INVISIBLE;
	}
}
