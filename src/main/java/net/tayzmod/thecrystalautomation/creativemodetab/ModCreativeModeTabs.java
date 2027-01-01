package net.tayzmod.thecrystalautomation.creativemodetab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.tayzmod.thecrystalautomation.TheCrystalAutomation;
import net.tayzmod.thecrystalautomation.block.ModBlocks;
import net.tayzmod.thecrystalautomation.item.ModItems;

public class ModCreativeModeTabs {

    public static final CreativeModeTab CRYSTALS_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(TheCrystalAutomation.MOD_ID, "mod_items"),
            FabricCreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.FLAMMITE))
                    .title(Component.translatable("creativemodetab.thecrystalautomation.crystal_items"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.ANCIENT_FLAMMITE);
                        output.accept(ModItems.FLAMMITE);
                        output.accept(ModItems.GLACCITE);
                        output.accept(ModItems.STEEL_INGOT);
                        output.accept(ModBlocks.FLAMMITE_ARC_FURNACE);
                        output.accept(ModBlocks.CRYO_FREEZER);
                        output.accept(ModItems.ICECREAM);
                        output.accept(ModItems.BLOSSOM_ICECREAM);
                        output.accept(ModItems.CHOCOLATE_ICECREAM);

                    })
                    .build());

    public static void registerModCreativeModeTabs()  {
        TheCrystalAutomation.LOGGER.info("Registering creative tab for " + TheCrystalAutomation.MOD_ID);
    }
}
