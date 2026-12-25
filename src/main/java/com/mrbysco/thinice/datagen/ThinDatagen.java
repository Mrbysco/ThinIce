package com.mrbysco.thinice.datagen;

import com.mrbysco.thinice.datagen.client.ThinLanguageProvider;
import com.mrbysco.thinice.datagen.client.ThinModelProvider;
import com.mrbysco.thinice.datagen.server.ThinBlockLootProvider;
import com.mrbysco.thinice.datagen.server.ThinDatamapProvider;
import com.mrbysco.thinice.datagen.server.ThinRecipeProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber
public class ThinDatagen {
	@SubscribeEvent
	static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
		event.recipe(ThinRecipeProvider::new);
		event.lootTable(
				new LootTableProvider.SubProviderEntry(ThinBlockLootProvider::new, LootContextParamSets.BLOCK)
		);
	}

	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		event.addProvider(ThinLanguageProvider::new);
		event.addProvider(ThinModelProvider::new);
		event.addProvider(ThinDatamapProvider::new);
	}
}
