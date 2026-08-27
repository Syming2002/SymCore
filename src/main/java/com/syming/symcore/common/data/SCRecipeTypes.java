package com.syming.symcore.common.data;

import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.gui.GuiTextures;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.common.data.GTSoundEntries;

import com.lowdragmc.lowdraglib.gui.texture.ProgressTexture;

import static com.gregtechceu.gtceu.common.data.GTRecipeTypes.*;

public class SCRecipeTypes {

    public static void init() {

    }

    public static final GTRecipeType INDUSTRIAL_APIARY = register("industrial_apiary", ELECTRIC)
            .setMaxIOSize(1, 9, 0, 0)
            .setSlotOverlay(false, false, GuiTextures.IN_SLOT_OVERLAY)
            .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
            .setSound(GTSoundEntries.SCIENCE)
            .setEUIO(IO.IN);

    public static final GTRecipeType MEGA_INDUSTRIAL_APIARY = register("mega_industrial_apiary", MULTIBLOCK)
            .setMaxIOSize(1, 9, 0, 0)
            .setSlotOverlay(false, false, GuiTextures.IN_SLOT_OVERLAY)
            .setProgressBar(GuiTextures.PROGRESS_BAR_ARROW, ProgressTexture.FillDirection.LEFT_TO_RIGHT)
            .setSound(GTSoundEntries.SCIENCE)
            .setEUIO(IO.IN);
}
