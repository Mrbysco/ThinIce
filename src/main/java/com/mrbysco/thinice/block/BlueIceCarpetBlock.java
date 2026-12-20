package com.mrbysco.thinice.block;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.CarpetBlock;
import net.minecraft.world.level.block.state.BlockState;

public class BlueIceCarpetBlock extends CarpetBlock implements SlipperyCarpet {

	public BlueIceCarpetBlock(Properties properties) {
		super(properties);
	}

	@Override
	protected boolean skipRendering(BlockState state, BlockState neighborState, Direction direction) {
		return neighborState.is(this) ? true : super.skipRendering(state, neighborState, direction);
	}
}
