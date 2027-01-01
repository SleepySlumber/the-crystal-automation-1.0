package net.tayzmod.thecrystalautomation;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;
import net.tayzmod.thecrystalautomation.block.ModBlocks;
import net.tayzmod.thecrystalautomation.creativemodetab.ModCreativeModeTabs;
import net.tayzmod.thecrystalautomation.item.ModItems;
import net.tayzmod.thecrystalautomation.world.AncientFlammiteGen;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TheCrystalAutomation implements ModInitializer {
	public static final String MOD_ID = "the-crystal-automation";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		LOGGER.info("Hello Fabric world!");
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
		ModCreativeModeTabs.registerModCreativeModeTabs();
		AncientFlammiteGen.register();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

}
