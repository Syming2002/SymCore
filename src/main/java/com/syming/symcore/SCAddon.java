package com.syming.symcore;

import com.gregtechceu.gtceu.api.addon.GTAddon;
import com.gregtechceu.gtceu.api.addon.IGTAddon;
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;

import net.minecraft.data.recipes.FinishedRecipe;

import com.syming.symcore.common.data.SCRecipeInit;
import com.syming.symcore.common.data.SCRecipeTypes;
import com.syming.symcore.common.registry.SCRegistration;

import java.util.function.Consumer;

@GTAddon
public class SCAddon implements IGTAddon {

    @Override
    public GTRegistrate getRegistrate() {
        return SCRegistration.REGISTRATE;
    }

    @Override
    public void initializeAddon() {}

    @Override
    public void addRecipes(Consumer<FinishedRecipe> provider) {
        SCRecipeTypes.init();
        SCRecipeInit.init(provider);

    }

    @Override
    public String addonModId() {
        return SymCoreMod.MOD_ID;
    }
}
