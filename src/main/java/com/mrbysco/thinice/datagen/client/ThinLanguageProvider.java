package com.mrbysco.thinice.datagen.client;

import com.mrbysco.thinice.registry.ThinRegistry;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ThinLanguageProvider extends LanguageProvider {
	public ThinLanguageProvider(PackOutput output) {
		super(output, "en_us");
	}

	@Override
	protected void addTranslations() {
		this.add("itemGroup.thinice", "Thin Ice");

		this.addBlock(ThinRegistry.ICE_CARPET, "Ice Carpet");
		this.addBlock(ThinRegistry.PACKED_ICE_CARPET, "Packed Ice Carpet");
		this.addBlock(ThinRegistry.BLUE_ICE_CARPET, "Blue Ice Carpet");
		this.addBlock(ThinRegistry.BRITTLE_ICE_CARPET, "Brittle Ice Carpet");
		this.addBlock(ThinRegistry.SNOW_LITTER, "Snow Litter");
	}
}
