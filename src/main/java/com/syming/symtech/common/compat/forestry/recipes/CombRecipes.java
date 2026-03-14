package com.syming.symtech.common.compat.forestry.recipes;

import com.gregtechceu.gtceu.common.data.GTRecipeTypes;
import com.gregtechceu.gtceu.data.recipe.builder.GTRecipeBuilder;
import com.syming.symtech.common.compat.forestry.bee.STBeesItemHoneyComb;
import forestry.api.IForestryApi;
import forestry.api.modules.ForestryModuleIds;
import forestry.core.utils.RecipeUtils;
import forestry.factory.features.FactoryRecipeTypes;
import forestry.factory.recipes.CentrifugeRecipe;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.List;
import java.util.function.Consumer;

public class CombRecipes {

    public static void initForestryCombRecipes(Consumer<FinishedRecipe> consumer) {
        if (!IForestryApi.INSTANCE.getModuleManager().isModuleLoaded(ForestryModuleIds.FACTORY)) return;

        if (RecipeUtils.getRecipeManager() == null) {
            System.out.println("Recipe Manager is null !!");
            return;
        }

        RecipeUtils.getRecipes(RecipeUtils.getRecipeManager(), FactoryRecipeTypes.CENTRIFUGE)
                .forEach(centrifuge -> {
                    if (centrifuge.getAllProducts().isEmpty()) return;
                    centrifuge.getAllProducts().forEach(product -> {
                        Ingredient combItem = centrifuge.getInput();
                        for (ItemStack combStack : combItem.getItems()) {
                            if (combStack.getItem() instanceof STBeesItemHoneyComb) return;
                            GTRecipeBuilder centrifugeBuilder = GTRecipeTypes.CENTRIFUGE_RECIPES.recipeBuilder(combItem.toString() + '_' + "recipes")
                                    .inputItems(combItem)
                                    .duration(STBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeTime())
                                    .EUt(STBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeEnergy());

                            if (product.chance() >= 1.0F) {
                                centrifugeBuilder.outputItems(product.createStack());
                            } else {
                                centrifugeBuilder.chancedOutput(product.createStack(), Math.max(1, Math.round(product.chance() * 10000)), 0);
                            }
                            centrifugeBuilder.save(consumer);
                            System.out.println("saved centrifuge");
                        }
                    });
                });
    }

}
