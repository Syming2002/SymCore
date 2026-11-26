package com.syming.symcore;

import com.gregtechceu.gtceu.api.addon.GTAddon;
import com.gregtechceu.gtceu.api.addon.IGTAddon;
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;

import com.syming.symcore.common.data.SCRecipeInit;
import com.syming.symcore.common.data.SCRecipeTypes;
import com.syming.symcore.common.registry.SCRegistration;
import net.minecraft.data.recipes.RecipeOutput;

import java.util.function.Consumer;

@GTAddon(value = SymCoreMod.MOD_ID)
public class SCAddon implements IGTAddon {

    @Override
    public GTRegistrate getRegistrate() {
        return SCRegistration.REGISTRATE;
    }

    @Override
    public void addRecipes(RecipeOutput recipeOutput) {
        SCRecipeTypes.init();
        SCRecipeInit.init(recipeOutput);
    }

    @Override
    public boolean requiresHighTier() {
        return true;
    }
}
