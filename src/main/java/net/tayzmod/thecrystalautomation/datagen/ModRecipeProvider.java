package net.tayzmod.thecrystalautomation.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.tayzmod.thecrystalautomation.block.ModBlocks;
import net.tayzmod.thecrystalautomation.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipeContext, BootstrapContext<Advancement> advancementContext) {
        return new RecipeProvider(recipeContext, advancementContext) {
            @Override
            public void buildRecipes() {
                shaped(RecipeCategory.MISC, ModBlocks.FLAMMITE_ARC_FURNACE)
                        .pattern("SDS")
                        .pattern("RFR")
                        .pattern("SNS")
                        .define('S', ModItems.STEEL_INGOT)
                        .define('D', Items.DIAMOND)
                        .define('R', Items.REDSTONE)
                        .define('F', ModItems.FLAMMITE)
                        .define('N', Items.NETHERITE_INGOT)
                        .unlockedBy("has_flammite", has(ModItems.FLAMMITE))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.CRYO_FREEZER)
                        .pattern("SDS")
                        .pattern("IGI")
                        .pattern("SDS")
                        .define('S', ModItems.STEEL_INGOT)
                        .define('D', Items.DIAMOND)
                        .define('I', Items.IRON_BARS)
                        .define('F', ModItems.GLACCITE)
                        .unlockedBy("has_glaccite", has(ModItems.GLACCITE))
                        .save(output);


                shapeless(RecipeCategory.MISC, ModItems.STEEL_INGOT)
                        .requires(Items.COAL)
                        .requires(Items.IRON_INGOT)
                        .unlockedBy("has_iron", has(Items.IRON_INGOT))
                        .save(output);

                shapeless(RecipeCategory.MISC, ModItems.BLOSSOM_ICECREAM)
                        .requires(Items.CHERRY_LEAVES)
                        .requires(ModItems.ICECREAM)
                        .unlockedBy("has_icecream", has(ModItems.ICECREAM))
                        .save(output);

                shapeless(RecipeCategory.MISC, ModItems.CHOCOLATE_ICECREAM)
                        .requires(Items.COCOA_BEANS)
                        .requires(ModItems.ICECREAM)
                        .unlockedBy("has_icecream", has(ModItems.ICECREAM))
                        .save(output);

                shapeless(RecipeCategory.MISC, ModItems.GLACCITE)
                        .requires(ModItems.FLAMMITE)
                        .requires(Items.BLUE_ICE)
                        .unlockedBy("has_flammite", has(ModItems.FLAMMITE))
                        .save(output);
            }
        };

    }
    @Override
    public String getName() {
        return "CrystalAutomation Recipes:";
    }
}
