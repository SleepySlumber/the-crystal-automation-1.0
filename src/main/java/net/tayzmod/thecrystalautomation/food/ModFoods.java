package net.tayzmod.thecrystalautomation.food;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.ClearAllStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.RemoveStatusEffectsConsumeEffect;

public class ModFoods {
    public static final FoodProperties ICECREAM_FOOD = new FoodProperties.Builder().nutrition(10).saturationModifier(0.25f).build();
    public static final FoodProperties BLOSSOM_ICECREAM_FOOD = new FoodProperties.Builder().nutrition(10).saturationModifier(0.25f).build();
    public static final FoodProperties CHOCOLATE_ICECREAM_FOOD = new FoodProperties.Builder().nutrition(10).saturationModifier(0.25f).build();


    public static final Consumable ICECREAM_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(1.85f)
            .onConsume(new ClearAllStatusEffectsConsumeEffect()).build();

    public static final Consumable BLOSSOM_ICECREAM_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(1.85f)
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.REGENERATION, 14000))).build();

    public static final Consumable CHOCOLATE_ICECREAM_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(1.85f)
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.ABSORPTION, 14000))).build();
}
