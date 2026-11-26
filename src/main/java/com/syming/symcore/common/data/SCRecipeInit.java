package com.syming.symcore.common.data;

import com.gregtechceu.gtceu.data.recipe.builder.GTRecipeBuilder;

import com.syming.symcore.common.compat.forestry.recipes.CombRecipes;
import forestry.api.apiculture.genetics.IBee;
import forestry.core.platform.util.SpeciesUtil;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.ItemStack;

import forestry.api.apiculture.genetics.BeeLifeStage;
import forestry.api.apiculture.genetics.IBeeSpecies;
import forestry.api.core.IProduct;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class SCRecipeInit {

    public static void init(RecipeOutput recipeOutput) {
        megaIndustrialApiaryMachine(recipeOutput);
        CombRecipes.initForestryCombRecipes(recipeOutput);
    }

    private static void megaIndustrialApiaryMachine(RecipeOutput recipeOutput) {
        for (IBeeSpecies beeSpecies : SpeciesUtil.getAllBeeSpecies()) {
            List<IProduct> products = beeSpecies.getProducts();
            List<IProduct> specialities = beeSpecies.getSpecialties();
            for (IProduct product : products) {

                float finalChance = product.chance() * 1000;

                System.out.println("Here we go in recipe ! " + finalChance);

                SCRecipeTypes.MEGA_INDUSTRIAL_APIARY.recipeBuilder("mage_industrial_apiary_" + getId(beeSpecies) + "_recipe")
                        .EUt(getEUtFromProducts(beeSpecies))
                        .chancedOutput(new ItemStack(product.item()), (int) finalChance)
                        .duration(getDurationFromProducts(beeSpecies))
                        .save(recipeOutput);
            }

            for (IProduct speciality : specialities) {

                float finalChance = speciality.chance() * 1000;

                SCRecipeTypes.MEGA_INDUSTRIAL_APIARY.recipeBuilder("mage_industrial_apiary_" + getId(beeSpecies) + "_recipe_specialities")
                        .EUt(getEUtFromProducts(beeSpecies))
                        .chancedOutput(new ItemStack(speciality.item()), (int) finalChance)
                        .duration(getDurationFromProducts(beeSpecies))
                        .save(recipeOutput);
            }

        }
    }

    private static String getId(IBeeSpecies beeSpecies) {
        return beeSpecies.id().getPath().toLowerCase();
    }

    private static long getEUtFromProducts(IBeeSpecies beeSpecies) {

        long totalEUt = 0;

        totalEUt += getProductEUt(beeSpecies);

        return totalEUt;
    }

    private static int getDurationFromProducts(IBeeSpecies beeSpecies) {

        List<IProduct> products = beeSpecies.getProducts();
        List<IProduct> specialities = beeSpecies.getSpecialties();

        float minChance = Float.MAX_VALUE;

        for (IProduct product : products) {
            float chance = product.chance();
            if (chance > 0 && chance < minChance) {
                minChance = chance;
            }
        }

        for (IProduct speciality : specialities) {
            float c = speciality.chance();
            if (c > 0 && c < minChance) {
                minChance = c;
            }
        }

        float chance = Math.max(0.0001F, Math.min(minChance, 1.0F));

        double rarity = -Math.log10(chance);

        int base = 200;

        int duration = (int) (base * (1.0 + rarity));

        return Math.max(20, duration);
    }

    private static long getProductEUt(IBeeSpecies beeSpecies) {
        List<IProduct> products = beeSpecies.getProducts();
        List<IProduct> specialities = beeSpecies.getSpecialties();

        float minChance = Float.MAX_VALUE;

        for (IProduct product : products) {
            float chance = product.chance();
            if (chance > 0 && chance < minChance) {
                minChance = chance;
            }
        }

        for (IProduct speciality : specialities) {
            float c = speciality.chance();
            if (c > 0 && c < minChance) {
                minChance = c;
            }
        }

        double rarity = -Math.log10(minChance);

        return (long) (500 * rarity * rarity);
    }
}
