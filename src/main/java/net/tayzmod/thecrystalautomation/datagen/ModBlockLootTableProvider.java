package net.tayzmod.thecrystalautomation.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.tayzmod.thecrystalautomation.block.ModBlocks;
import net.tayzmod.thecrystalautomation.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.FLAMMITE_ARC_FURNACE);
        dropSelf(ModBlocks.CRYO_FREEZER);
        add(ModBlocks.ANCIENT_FLAMMITE, createOreDrop(ModBlocks.ANCIENT_FLAMMITE, ModItems.FLAMMITE));
    }
}
