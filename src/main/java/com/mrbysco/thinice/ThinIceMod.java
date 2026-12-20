package com.mrbysco.thinice;

import com.mojang.logging.LogUtils;
import com.mrbysco.thinice.registry.ThinRegistry;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(ThinIceMod.MOD_ID)
public class ThinIceMod {
	public static final String MOD_ID = "thinice";
	public static final Logger LOGGER = LogUtils.getLogger();

	public ThinIceMod(IEventBus eventBus, Dist dist, ModContainer container) {
		ThinRegistry.init(eventBus);
	}
}
