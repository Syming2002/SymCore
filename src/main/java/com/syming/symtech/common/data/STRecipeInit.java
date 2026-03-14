package com.syming.symtech.common.data;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.recipe.ingredient.NBTPredicateIngredient;
import com.gregtechceu.gtceu.api.recipe.ingredient.nbtpredicate.NBTPredicate;
import com.gregtechceu.gtceu.api.recipe.ingredient.nbtpredicate.NBTPredicates;
import com.gregtechceu.gtceu.data.recipe.builder.GTRecipeBuilder;

import com.gregtechceu.gtceu.utils.GTUtil;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import forestry.api.apiculture.genetics.BeeLifeStage;
import forestry.api.apiculture.genetics.IBee;
import forestry.api.apiculture.genetics.IBeeSpecies;
import forestry.api.core.IProduct;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.alleles.BeeChromosomes;
import forestry.api.genetics.alleles.IIntegerAllele;
import forestry.core.utils.SpeciesUtil;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

import static forestry.api.genetics.alleles.ForestryAlleles.*;

public class STRecipeInit {

    public static void init(Consumer<FinishedRecipe> consumer) {
        megaIndustrialApiaryMachine(consumer);
    }

    private static void megaIndustrialApiaryMachine(Consumer<FinishedRecipe> provider) {
        for (IBeeSpecies beeSpecies : SpeciesUtil.getAllBeeSpecies()) {
            if (beeSpecies.id().toString().contains("forestry")) {
                ItemStack queenStack = beeSpecies.createStack(BeeLifeStage.QUEEN);

                if (queenStack.getTag() != null) {
                    NBTPredicate forestryPredicate = NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:bee_species.active", "forestry:" + getId(beeSpecies));

                    GTRecipeBuilder builder = STRecipeTypes.MEGA_INDUSTRIAL_APIARY
                            .recipeBuilder(getId(beeSpecies) + '_' + "recipes")
                            .notConsumable(new NBTPredicateIngredient(queenStack, forestryPredicate))
                            .EUt(getPollination(beeSpecies))
                            .duration(getLifespan(beeSpecies));

                    Map<Item, Integer> outputs = collectBeeOutputs(beeSpecies);

                    for (Map.Entry<Item, Integer> entry : outputs.entrySet()) {
                        builder.chancedOutput(
                                new ItemStack(entry.getKey()),
                                entry.getValue(),
                                1000);
                    }
                    builder.save(provider);
                }
            }

            if (beeSpecies.id().toString().contains("symtech")) {
                ItemStack queenStack = beeSpecies.createStack(BeeLifeStage.QUEEN);

                if (queenStack.getTag() != null) {
                    NBTPredicate symtechPredicate = NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:bee_species.active", "symtech:" + getId(beeSpecies));

                    GTRecipeBuilder builder = STRecipeTypes.MEGA_INDUSTRIAL_APIARY
                            .recipeBuilder(getId(beeSpecies) + '_' + "recipes")
                            .notConsumable(new NBTPredicateIngredient(queenStack, symtechPredicate))
                            .EUt(getPollination(beeSpecies))
                            .duration(getLifespan(beeSpecies));

                    Map<Item, Integer> outputs = collectBeeOutputs(beeSpecies);

                    for (Map.Entry<Item, Integer> entry : outputs.entrySet()) {
                        builder.chancedOutput(
                                new ItemStack(entry.getKey()),
                                entry.getValue(),
                                1000);
                    }
                    builder.save(provider);
                }
            }
        }
    }

    private static String getId(IBeeSpecies beeSpecies) {
        return beeSpecies.id().getPath().toLowerCase();
    }

    private static int getPollination(IBeeSpecies beeSpecies) {
        IBee bee = beeSpecies.createIndividual();
        IGenome genome = bee.getGenome();
        IIntegerAllele pollination = genome.getActiveAllele(BeeChromosomes.POLLINATION);
        return GTValues.VH[pollination.value() / GTValues.IV];
    }

    private static int getLifespan(IBeeSpecies beeSpecies) {
        IBee bee = beeSpecies.createIndividual();
        IGenome genome = bee.getGenome();
        IIntegerAllele lifespan = genome.getActiveAllele(BeeChromosomes.LIFESPAN);
        if (lifespan == LIFESPAN_SHORTEST) {
            return GTValues.VH[lifespan.value() / GTValues.IV];
        } else if (lifespan == LIFESPAN_IMMORTAL) {
            return GTValues.VH[GTValues.IV];
        } else {
            return GTValues.VH[lifespan.value() / 25];
        }
    }

    private static Map<Item, Integer> collectBeeOutputs(IBeeSpecies species) {
        Map<Item, Integer> outputs = new HashMap<>();

        for (IProduct product : species.getProducts()) {
            addProduct(outputs, product);
        }

        for (IProduct product : species.getProducts()) {
            addProduct(outputs, product);
        }

        for (IProduct product : species.getSpecialties()) {
            addProduct(outputs, product);
        }

        return outputs;
    }

    private static void addProduct(Map<Item, Integer> map, IProduct product) {
        ItemStack stack = product.createStack();
        Item item = stack.getItem();

        int chance = (int) (product.chance() * 10000);

        map.put(item, chance);
    }
}
