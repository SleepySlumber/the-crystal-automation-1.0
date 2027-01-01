package net.tayzmod.thecrystalautomation.world;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;

import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;



public final class AncientFlammiteGen {
    private AncientFlammiteGen() {
    }

    public static void register() {
        ResourceKey<PlacedFeature> feature =
                ResourceKey.create(Registries.PLACED_FEATURE,
                Identifier.fromNamespaceAndPath("the-crystal-automation", "ancient_flammite"));

                BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(), GenerationStep.Decoration.UNDERGROUND_ORES, feature);
    }
}
