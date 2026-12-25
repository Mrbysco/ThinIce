package com.mrbysco.thinice.datagen.server;

import com.mrbysco.thinice.block.SnowLitterBlock;
import com.mrbysco.thinice.registry.ThinRegistry;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.BlockTransformer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.component.BlockTransformers;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.RuleBasedStateProvider;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
import net.neoforged.neoforge.registries.datamaps.builtin.Transformable;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class ThinDatamapProvider extends DataMapProvider {

	public ThinDatamapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
		super(packOutput, lookupProvider);
	}

	@Override
	protected void gather(HolderLookup.Provider provider) {
		this.transformables(Blocks.SNOW, Map.of(BlockTransformers.SHOVEL,
				BlockTransformer.BlockTransformData.builder(
								RuleBasedStateProvider.builder().ifTrueThenProvide(
										BlockPredicate.allOf(
												BlockPredicate.matchesBlocks(Blocks.SNOW), BlockPredicate.matchesTag(Direction.UP, BlockTags.AIR)
										),
										BlockStateProvider.of(ThinRegistry.SNOW_LITTER.get().defaultBlockState().setValue(SnowLitterBlock.AMOUNT, 4))
								).build()
						)
						.sound(SoundEvents.SHOVEL_FLATTEN)
						.disallowedFaces(List.of(Direction.DOWN))
						.build()));
	}

	public void transformables(Block block, Map<ResourceKey<BlockTransformer>, BlockTransformer.BlockTransformData> map) {
		this.builder(NeoForgeDataMaps.TRANSFORMABLES).add(BuiltInRegistries.BLOCK.getKey(block), new Transformable(map), false);
	}
}
