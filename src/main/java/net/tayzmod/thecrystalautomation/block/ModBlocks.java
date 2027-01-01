package net.tayzmod.thecrystalautomation.block;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.tayzmod.thecrystalautomation.TheCrystalAutomation;
import net.tayzmod.thecrystalautomation.block.custom.ArcFurnace;
import net.tayzmod.thecrystalautomation.block.custom.CryoFreezer;

import java.util.function.Function;

public class ModBlocks {

    // Ancient Flammite Info
    public static final Block ANCIENT_FLAMMITE = registerBlock("ancient_flammite",
            properties -> new DropExperienceBlock(UniformInt.of(10, 15),
                    properties.strength(5.65f, 1200.0f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.CINNABAR)));

    // Flammite Arc Furnace Info
    public static final Block FLAMMITE_ARC_FURNACE = registerBlock("flammite_arc_furnace",
            properties -> new ArcFurnace(properties.strength(3.65f)
                    .requiresCorrectToolForDrops()
                    .noOcclusion()
                    .sound(SoundType.ANCIENT_DEBRIS)));

    // Cryo Freezer Info
        public static final Block CRYO_FREEZER = registerBlock("cryo_freezer",
            properties -> new CryoFreezer(properties.strength(3.65f)
                    .requiresCorrectToolForDrops()
                    .noOcclusion()
                    .sound(SoundType.ANCIENT_DEBRIS)));



    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(TheCrystalAutomation.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(TheCrystalAutomation.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(TheCrystalAutomation.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(TheCrystalAutomation.MOD_ID, name)))));
    }

    public static void registerModBlocks() {
        TheCrystalAutomation.LOGGER.info("Registering Mod Blocks for " + TheCrystalAutomation.MOD_ID);


    }
 }
