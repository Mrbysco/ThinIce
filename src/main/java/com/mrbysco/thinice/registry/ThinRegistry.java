package com.mrbysco.thinice.registry;

import com.mrbysco.thinice.ThinIceMod;
import com.mrbysco.thinice.block.BlueIceCarpetBlock;
import com.mrbysco.thinice.block.BrittleIceCarpetBlock;
import com.mrbysco.thinice.block.IceCarpetBlock;
import com.mrbysco.thinice.block.SlipperyCarpetBlock;
import com.mrbysco.thinice.block.SnowLitterBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Collection;
import java.util.List;
import java.util.function.Supplier;

public class ThinRegistry {
	private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ThinIceMod.MOD_ID);
	private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ThinIceMod.MOD_ID);
	private static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ThinIceMod.MOD_ID);

	public static final DeferredBlock<IceCarpetBlock> ICE_CARPET = BLOCKS.registerBlock("ice_carpet", IceCarpetBlock::new, properties -> properties
			.friction(0.98F)
			.mapColor(MapColor.ICE)
			.sound(BlockSoundSets.ICE)
			.pushReaction(PushReaction.POPPED)
			.noOcclusion()
			.strength(0.1F)
	);
	public static final DeferredItem<BlockItem> ICE_CARPET_ITEM = ITEMS.registerSimpleBlockItem(ICE_CARPET);

	public static final DeferredBlock<SlipperyCarpetBlock> PACKED_ICE_CARPET = BLOCKS.registerBlock("packed_ice_carpet", SlipperyCarpetBlock::new, properties -> properties
			.friction(0.98F)
			.mapColor(MapColor.ICE)
			.sound(BlockSoundSets.PACKED_ICE)
			.pushReaction(PushReaction.POPPED)
			.strength(0.1F)
	);
	public static final DeferredItem<BlockItem> PACKED_ICE_CARPET_ITEM = ITEMS.registerSimpleBlockItem(PACKED_ICE_CARPET);

	public static final DeferredBlock<BlueIceCarpetBlock> BLUE_ICE_CARPET = BLOCKS.registerBlock("blue_ice_carpet", BlueIceCarpetBlock::new, properties -> properties
			.friction(0.989F)
			.mapColor(MapColor.ICE)
			.sound(BlockSoundSets.BLUE_ICE)
			.pushReaction(PushReaction.POPPED)
			.strength(0.1F)
	);
	public static final DeferredItem<BlockItem> BLUE_ICE_CARPET_ITEM = ITEMS.registerSimpleBlockItem(BLUE_ICE_CARPET);

	public static final DeferredBlock<BrittleIceCarpetBlock> BRITTLE_ICE_CARPET = BLOCKS.registerBlock("brittle_ice_carpet", BrittleIceCarpetBlock::new, properties -> properties
			.friction(0.98F)
			.mapColor(MapColor.ICE)
			.sound(BlockSoundSets.BRITTLE_ICE)
			.pushReaction(PushReaction.POPPED)
			.noOcclusion()
			.strength(0.1F)
	);
	public static final DeferredItem<BlockItem> BRITTLE_ICE_CARPET_ITEM = ITEMS.registerSimpleBlockItem(BRITTLE_ICE_CARPET);

	public static final DeferredBlock<SnowLitterBlock> SNOW_LITTER = BLOCKS.registerBlock("snow_litter", SnowLitterBlock::new, properties -> properties
			.mapColor(MapColor.SNOW)
			.replaceable()
			.noCollision()
			.strength(0.1F)
			.sound(BlockSoundSets.SNOW)
			.isViewBlocking(Blocks.NEAR_PLANE_INTERSECTS_BOUNDS)
			.pushReaction(PushReaction.POPPED)

	);
	public static final DeferredItem<BlockItem> SNOW_LITTER_ITEM = ITEMS.registerSimpleBlockItem(SNOW_LITTER);

	public static final Supplier<CreativeModeTab> TAB = CREATIVE_MODE_TABS.register("tab", (properties) -> CreativeModeTab.builder()
			.icon(() -> new ItemStack(ICE_CARPET.get()))
			.withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
			.title(Component.translatable("itemGroup.thinice"))
			.displayItems((features, output) -> {
				List<ItemStack> stacks = ITEMS.getEntries().stream().map(reg -> new ItemStack(reg.get())).toList();
				output.acceptAll(stacks);
			}).build());

	public static void init(IEventBus eventBus) {
		BLOCKS.register(eventBus);
		ITEMS.register(eventBus);
		CREATIVE_MODE_TABS.register(eventBus);
	}

	public static Collection<DeferredHolder<Block, ? extends Block>> getBlockEntries() {
		return BLOCKS.getEntries();
	}
}
