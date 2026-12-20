package com.mrbysco.thinice.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BrittleIceBlock;
import net.minecraft.world.level.block.sounds.AmbientIceBlockSoundsPlayer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class BrittleIceCarpetBlock extends BrittleIceBlock implements SlipperyCarpet {
	private static final VoxelShape SHAPE = Block.column(16.0, 0.0, 1.0);

	public BrittleIceCarpetBlock(Properties properties) {
		super(properties);
	}

	@Override
	protected boolean skipRendering(BlockState state, BlockState neighborState, Direction direction) {
		return neighborState.is(BlockTags.FACE_OCCLUDING_ICE_BLOCKS) ? true : super.skipRendering(state, neighborState, direction);
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return SHAPE;
	}

	@Override
	protected BlockState updateShape(
			BlockState state,
			LevelReader level,
			ScheduledTickAccess ticks,
			BlockPos pos,
			Direction directionToNeighbour,
			BlockPos neighbourPos,
			BlockState neighbourState,
			RandomSource random
	) {
		return !state.canSurvive(level, pos)
				? Blocks.AIR.defaultBlockState()
				: super.updateShape(state, level, ticks, pos, directionToNeighbour, neighbourPos, neighbourState, random);
	}

	@Override
	protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
		return !level.isEmptyBlock(pos.below());
	}

	@Override
	public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
		AmbientIceBlockSoundsPlayer.playAmbientIceSounds(level, pos, random);
	}

	@Override
	public void stepOn(Level level, BlockPos pos, BlockState onState, Entity entity) {
		if (level instanceof ServerLevel serverLevel
				&& this.shouldEntityIncreaseCracking(entity, pos, serverLevel)
				&& !serverLevel.getBlockTicks().hasScheduledTick(pos, this)) {
			if (this.slightlyMelt(onState, serverLevel, pos)) {
				this.propagateMelting(serverLevel, pos, serverLevel.getRandom());
			}

			serverLevel.scheduleTick(pos, this, this.getTickDelay(serverLevel.getRandom()));
		}
	}

	protected boolean shouldEntityIncreaseCracking(Entity entity, BlockPos pos, ServerLevel level) {
		if (!(entity instanceof LivingEntity) || entity.is(EntityTypeTags.DOES_NOT_BREAK_BRITTLE_ICE)) {
			return false;
		} else {
			return entity instanceof Player player
					? !level.getServer().isUnderSpawnProtection(level, pos, player)
					: level.getGameRules().get(GameRules.MOB_GRIEFING);
		}
	}

	@Override
	protected int getTickDelay(RandomSource random) {
		return 24;
	}

	@Override
	protected void melt(BlockState state, Level level, BlockPos pos) {
		level.destroyBlock(pos, false);
	}

	@Override
	protected void playCrackingIceParticle(BlockState state, Level level, BlockPos pos) {
		int age = state.getValue(AGE);
		if (age == 0) {
			level.levelEvent(2014, pos, getId(state));
		}
	}

	@Override
	protected SoundEvent getCrackingIceSound() {
		return SoundEvents.BRITTLE_ICE_CRACK;
	}

	@Override
	public BlockState meltsInto() {
		return Blocks.AIR.defaultBlockState();
	}
}
