package com.syming.symtech.common.data;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;

import com.gregtechceu.gtceu.api.pattern.util.RelativeDirection;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;

import com.syming.symtech.SymTechMod;
import com.syming.symtech.common.machine.multiblock.electric.MegaIndustrialApiaryMachine;
import forestry.apiculture.blocks.BlockTypeApiculture;
import forestry.apiculture.features.ApicultureBlocks;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static com.syming.symtech.common.data.STBlocks.CASING_MEGA_INDUSTRIAL_APIARY;
import static com.syming.symtech.common.registry.STRegistration.REGISTRATE;

public class STMultiMachines {

    //////////////////////////////////////
    // ******* Multiblock *******//
    //////////////////////////////////////

    public static final MultiblockMachineDefinition MEGA_INDUSTRIAL_APIARY = REGISTRATE
            .multiblock("mega_industrial_apiary", MegaIndustrialApiaryMachine::new)
            .rotationState(RotationState.ALL)
            .recipeType(STRecipeTypes.MEGA_INDUSTRIAL_APIARY)
            .appearanceBlock(CASING_MEGA_INDUSTRIAL_APIARY)
            .pattern(multiblockMachineDefinition -> FactoryBlockPattern.start()
                    .aisle("       ", "       ", "       ", "       ", "       ", "       ")
                    .aisle("       ", "  AAA  ", "  AGA  ", "  AGA  ", "  AAA  ", "       ")
                    .aisle("  AAA  ", " A   A ", " A   A ", " A   A ", " A   A ", "  AAA  ")
                    .aisle("  AAA  ", " A S A ", " G   G ", " G   G ", " A   A ", "  AAA  ")
                    .aisle("  AAA  ", " A   A ", " A   A ", " A   A ", " A   A ", "  AAA  ")
                    .aisle("       ", "  AAA  ", "  AGA  ", "  AGA  ", "  AAA  ", "       ")
                    .aisle("       ", "       ", "       ", "       ", "       ", "       ")
                    .where('S', controller(blocks(multiblockMachineDefinition.getBlock())))
                    .where('A', blocks(CASING_MEGA_INDUSTRIAL_APIARY.get()).or(blocks(Blocks.IRON_DOOR)).or(autoAbilities(
                            multiblockMachineDefinition.getRecipeTypes(), true, false, true, true, false, false)))
                    .where(' ', any())
                    .where('G', blocks(Blocks.GLASS).or(blocks(Blocks.IRON_DOOR))).build())
            .workableCasingModel(SymTechMod.id("block/casings/solid/machine_casing_mega_industrial_apiary"),
                    SymTechMod.id("block/multiblock/mega_industrial_apiary"))

            .register();

    public static void init() {}
}
