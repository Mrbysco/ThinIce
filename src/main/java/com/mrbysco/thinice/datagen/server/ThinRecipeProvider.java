package com.mrbysco.thinice.datagen.server;

import com.mrbysco.thinice.registry.ThinRegistry;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Blocks;

public class ThinRecipeProvider extends RecipeProvider {

	public ThinRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
		super(recipeOutput, advancementOutput);
	}

	@Override
	protected void buildRecipes() {
		carpet(ThinRegistry.ICE_CARPET.get(), Blocks.ICE);
		carpet(ThinRegistry.PACKED_ICE_CARPET.get(), Blocks.PACKED_ICE);
		carpet(ThinRegistry.BLUE_ICE_CARPET.get(), Blocks.BLUE_ICE);
		carpet(ThinRegistry.BRITTLE_ICE_CARPET.get(), Blocks.BRITTLE_ICE);
	}
}
