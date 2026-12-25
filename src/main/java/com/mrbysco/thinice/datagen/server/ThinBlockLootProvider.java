package com.mrbysco.thinice.datagen.server;

import com.mrbysco.thinice.registry.ThinRegistry;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;

import java.util.Set;

public class ThinBlockLootProvider extends BlockLootSubProvider {
	public ThinBlockLootProvider(LootTableSubProvider.Context context) {
		super(Set.of(), FeatureFlags.REGISTRY.allFlags(), context);
	}

	@Override
	protected void generate() {
		dropWhenSilkTouch(ThinRegistry.ICE_CARPET.get());
		dropWhenSilkTouch(ThinRegistry.PACKED_ICE_CARPET.get());
		dropWhenSilkTouch(ThinRegistry.BLUE_ICE_CARPET.get());
		dropWhenSilkTouch(ThinRegistry.BRITTLE_ICE_CARPET.get());
		add(ThinRegistry.SNOW_LITTER.get(), this.createSegmentedBlockDrops(ThinRegistry.SNOW_LITTER.get()));
	}

	@Override
	protected Iterable<Block> getKnownBlocks() {
		return ThinRegistry.getBlockEntries().stream().map(holder -> (Block) holder.get())::iterator;
	}
}
