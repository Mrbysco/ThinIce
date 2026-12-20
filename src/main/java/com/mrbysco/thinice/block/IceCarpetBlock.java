package com.mrbysco.thinice.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.sounds.AmbientIceBlockSoundsPlayer;
import net.minecraft.world.level.block.state.BlockState;

public class IceCarpetBlock extends SlipperyCarpetBlock{

	public IceCarpetBlock(Properties properties) {
		super(properties);
	}

	@Override
	protected boolean skipRendering(BlockState state, BlockState neighborState, Direction direction) {
		return neighborState.is(BlockTags.FACE_OCCLUDING_ICE_BLOCKS) ? true : super.skipRendering(state, neighborState, direction);
	}

	@Override
	public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
		AmbientIceBlockSoundsPlayer.playAmbientIceSounds(level, pos, random);
	}
}
