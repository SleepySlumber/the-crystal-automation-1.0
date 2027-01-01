package net.tayzmod.thecrystalautomation.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.tayzmod.thecrystalautomation.block.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
       builder(BlockTags.MINEABLE_WITH_PICKAXE)
               .add(BuiltInRegistries.BLOCK.getResourceKey(ModBlocks.ANCIENT_FLAMMITE).orElseThrow())
               .add(BuiltInRegistries.BLOCK.getResourceKey(ModBlocks.FLAMMITE_ARC_FURNACE).orElseThrow())
               .add(BuiltInRegistries.BLOCK.getResourceKey(ModBlocks.CRYO_FREEZER).orElseThrow());

       builder(BlockTags.NEEDS_DIAMOND_TOOL)
               .add(BuiltInRegistries.BLOCK.getResourceKey(ModBlocks.ANCIENT_FLAMMITE).orElseThrow());

       builder(BlockTags.NEEDS_STONE_TOOL)
               .add(BuiltInRegistries.BLOCK.getResourceKey(ModBlocks.FLAMMITE_ARC_FURNACE).orElseThrow())
               .add(BuiltInRegistries.BLOCK.getResourceKey(ModBlocks.CRYO_FREEZER).orElseThrow());

    }
}
