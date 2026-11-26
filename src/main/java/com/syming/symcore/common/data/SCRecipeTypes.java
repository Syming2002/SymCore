package com.syming.symcore.common.data;

import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.registry.registrate.entry.GTRecipeTypeEntry;
import com.gregtechceu.gtceu.common.data.GTSoundEntries;
import com.gregtechceu.gtceu.common.mui.GTGuiTextures;
import com.syming.symcore.common.registry.SCRegistration;

import static com.gregtechceu.gtceu.common.data.GTRecipeTypes.*;

public class SCRecipeTypes {

    public static final GTRecipeTypeEntry INDUSTRIAL_APIARY = SCRegistration.REGISTRATE.recipeType("industrial_apiary", ELECTRIC)
            .setMaxIOSize(1, 9, 0, 0)
            .UI(builder -> {
                builder.setProgressBar(GTGuiTextures.PROGRESS_ARROW);
                builder.setItemSlotOverlay(IO.IN, 0, GTGuiTextures.IN_SLOT_OVERLAY);
                return builder;
            })
            .setSound(GTSoundEntries.SCIENCE)
            .setEUIO(IO.IN)
            .register();

    public static final GTRecipeTypeEntry MEGA_INDUSTRIAL_APIARY = SCRegistration.REGISTRATE.recipeType("mega_industrial_apiary", MULTIBLOCK)
            .setMaxIOSize(1, 9, 0, 0)
            .UI(builder -> {
                builder.setProgressBar(GTGuiTextures.PROGRESS_ARROW);
                builder.setItemSlotOverlay(IO.IN, 0, GTGuiTextures.IN_SLOT_OVERLAY);
                return builder;
            })
            .setSound(GTSoundEntries.SCIENCE)
            .setEUIO(IO.IN)
            .register();

    public static void init() {

    }
}
