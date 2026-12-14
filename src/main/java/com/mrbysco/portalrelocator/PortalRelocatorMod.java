package com.mrbysco.portalrelocator;

import com.mojang.logging.LogUtils;
import com.mrbysco.portalrelocator.config.PortalConfig;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(PortalRelocatorMod.MOD_ID)
public class PortalRelocatorMod {
	public static final String MOD_ID = "portalrelocator";
	public static final Logger LOGGER = LogUtils.getLogger();

	public PortalRelocatorMod() {
		ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, PortalConfig.commonSpec);
	}
}
