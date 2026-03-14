package com.syming.symtech;

import com.gregtechceu.gtceu.api.addon.GTAddon;
import com.gregtechceu.gtceu.api.addon.IGTAddon;
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;

import com.syming.symtech.common.compat.forestry.recipes.CombRecipes;
import net.minecraft.data.recipes.FinishedRecipe;

import com.syming.symtech.common.data.STRecipeInit;
import com.syming.symtech.common.data.STRecipeTypes;
import com.syming.symtech.common.registry.STRegistration;

import java.util.function.Consumer;

@GTAddon
public class STAddon implements IGTAddon {

    @Override
    public GTRegistrate getRegistrate() {
        return STRegistration.REGISTRATE;
    }

    @Override
    public void initializeAddon() {}

    @Override
    public void addRecipes(Consumer<FinishedRecipe> provider) {
        STRecipeTypes.init();
        STRecipeInit.init(provider);
        CombRecipes.initForestryCombRecipes(provider);
    }

    @Override
    public String addonModId() {
        return SymTechMod.MOD_ID;
    }
}
