package net.tayzmod.thecrystalautomation.item;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.CookingFuel;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.providers.number.floats.ResolvableFloat;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ResolvableInt;
import net.tayzmod.thecrystalautomation.TheCrystalAutomation;
import net.tayzmod.thecrystalautomation.food.ModFoods;

import java.util.function.Function;

public class ModItems {
    public static final Item FLAMMITE = registerItem("flammite",
        Item::new,
        new Item.Properties()
                .component(
                        DataComponents.COOKING_FUEL,
                        new CookingFuel(
                                new ResolvableInt.Constant(12800),
                                new ResolvableFloat.Constant(2.5f)
                        )));

    public static Item STEEL_INGOT = registerItem("steel_ingot",
        Item::new,
        new Item.Properties());

    public static Item GLACCITE = registerItem("glaccite",
        Item::new,
        new Item.Properties());

    public static Item ICECREAM = registerItem("icecream",
        Item::new,
        new Item.Properties().food(ModFoods.ICECREAM_FOOD, ModFoods.ICECREAM_CONSUMABLE));

    public static Item BLOSSOM_ICECREAM = registerItem("blossom_icecream",
            Item::new,
            new Item.Properties().food(ModFoods.BLOSSOM_ICECREAM_FOOD, ModFoods.BLOSSOM_ICECREAM_CONSUMABLE));

    public static Item CHOCOLATE_ICECREAM = registerItem("chocolate_icecream",
            Item::new,
            new Item.Properties().food(ModFoods.CHOCOLATE_ICECREAM_FOOD, ModFoods.CHOCOLATE_ICECREAM_CONSUMABLE));





    private static Item registerItem(String name, Function<Item.Properties, Item> function, Item.Properties properties) {

        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(TheCrystalAutomation.MOD_ID, name),
                function.apply(properties.setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(TheCrystalAutomation.MOD_ID, name)))));
    }
    public static void registerModItems() {
        TheCrystalAutomation.LOGGER.info("Registering Mod Items for " + TheCrystalAutomation.MOD_ID);


    }
}
