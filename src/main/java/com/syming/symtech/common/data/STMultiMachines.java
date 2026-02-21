package com.syming.symtech.common.data;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;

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
                    .aisle("    XXX    ", "    ###    ", "    ###    ", "    ###    ", "    XXX    ")
                    .aisle("   XXXXX   ", "   #   #   ", "   #   #   ", "   #   #   ", "   XXXXX   ")
                    .aisle("  XXXXXXX  ", "  #     #  ", "  #     #  ", "  #     #  ", "  XXXXXXX  ")
                    .aisle("  XXXXXXX  ", "  #  A  #  ", "  #     #  ", "  #     #  ", "  XXXXXXX  ")
                    .aisle("  XXXXXXX  ", "  #     #  ", "  #     #  ", "  #     #  ", "  XXXXXXX  ")
                    .aisle("   XXXXX   ", "   #   #   ", "   #   #   ", "   #   #   ", "   XXXXX   ")
                    .aisle("    XSX    ", "    ###    ", "    ###    ", "    ###    ", "    XXX    ")
                    .where('S', controller(blocks(multiblockMachineDefinition.getBlock())))
                    .where('X', blocks(CASING_MEGA_INDUSTRIAL_APIARY.get()).or(autoAbilities(
                            multiblockMachineDefinition.getRecipeTypes(), true, false, true, true, false, false)))
                    .where(' ', any())
                    .where('A', blocks(ApicultureBlocks.BASE.get(BlockTypeApiculture.APIARY).block()))
                    .where('#', blocks(Blocks.GLASS)).build())
            .workableCasingModel(SymTechMod.id("block/casings/solid/machine_casing_mega_industrial_apiary"),
                    GTCEu.id("block/multiblock/electric_blast_furnace"))
            .register();

    public static void init() {}
}
