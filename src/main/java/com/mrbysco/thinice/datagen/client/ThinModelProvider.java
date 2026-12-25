package com.mrbysco.thinice.datagen.client;

import com.mrbysco.thinice.registry.ThinRegistry;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class ThinModelProvider extends ModelProvider {
	public ThinModelProvider(PackOutput output) {
		super(output);
	}

	@Override
	protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
		createCarpet(blockModels, ThinRegistry.ICE_CARPET.get(), Blocks.ICE);
		createCarpet(blockModels, ThinRegistry.PACKED_ICE_CARPET.get(), Blocks.PACKED_ICE);
		createCarpet(blockModels, ThinRegistry.BLUE_ICE_CARPET.get(), Blocks.BLUE_ICE);
		createBrittleCarpet(blockModels, ThinRegistry.BRITTLE_ICE_CARPET.get());
		createSnowLitter(blockModels, ThinRegistry.SNOW_LITTER.get());
	}

	private void createCarpet(BlockModelGenerators blockModels, Block block, Block originalBlock) {
		TextureMapping carpetMapping = new TextureMapping().put(TextureSlot.WOOL, TextureMapping.getBlockTexture(originalBlock));
		Identifier model = ModelTemplates.CARPET.create(block, carpetMapping, blockModels.modelOutput);
		blockModels.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(block, BlockModelGenerators.plainVariant(model)));
		blockModels.registerSimpleItemModel(block, model);
	}

	private void createBrittleCarpet(BlockModelGenerators blockModels, Block block) {
		blockModels.blockStateOutput
				.accept(
						MultiVariantGenerator.dispatch(block)
								.with(
										PropertyDispatch.initial(BlockStateProperties.AGE_3)
												.select(0,
														BlockModelGenerators.plainVariant(
																blockModels.createSuffixedVariant(block, "_0", ModelTemplates.CARPET,
																		this::brittleMapping)))
												.select(1,
														BlockModelGenerators.plainVariant(
																blockModels.createSuffixedVariant(block, "_1", ModelTemplates.CARPET,
																		this::brittleMapping)))
												.select(2,
														BlockModelGenerators.plainVariant(
																blockModels.createSuffixedVariant(block, "_2", ModelTemplates.CARPET,
																		this::brittleMapping)))
												.select(3,
														BlockModelGenerators.plainVariant(
																blockModels.createSuffixedVariant(block, "_3", ModelTemplates.CARPET,
																		this::brittleMapping)))
								)
				);

		blockModels.registerSimpleItemModel(block, ModelLocationUtils.getModelLocation(block, "_0"));
	}

	private void createSnowLitter(BlockModelGenerators blockModels, Block block) {
		MultiVariant model1 = BlockModelGenerators.plainVariant(TexturedModel.LEAF_LITTER_1.create(block, blockModels.modelOutput));
		MultiVariant model2 = BlockModelGenerators.plainVariant(TexturedModel.LEAF_LITTER_2.create(block, blockModels.modelOutput));
		MultiVariant model3 = BlockModelGenerators.plainVariant(TexturedModel.LEAF_LITTER_3.create(block, blockModels.modelOutput));
		MultiVariant model4 = BlockModelGenerators.plainVariant(TexturedModel.LEAF_LITTER_4.create(block, blockModels.modelOutput));
		blockModels.registerSimpleFlatItemModel(block.asItem());
		blockModels.createSegmentedBlock(
				block,
				model1,
				BlockModelGenerators.LEAF_LITTER_MODEL_1_SEGMENT_CONDITION,
				model2,
				BlockModelGenerators.LEAF_LITTER_MODEL_2_SEGMENT_CONDITION,
				model3,
				BlockModelGenerators.LEAF_LITTER_MODEL_3_SEGMENT_CONDITION,
				model4,
				BlockModelGenerators.LEAF_LITTER_MODEL_4_SEGMENT_CONDITION
		);
	}

	private TextureMapping brittleMapping(Material material) {
		return new TextureMapping().put(TextureSlot.WOOL, new Material(
				Identifier.withDefaultNamespace(
						material.sprite().getPath().replace("_carpet", "")
				)
		));
	}
}
