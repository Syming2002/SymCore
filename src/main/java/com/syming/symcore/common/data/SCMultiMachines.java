package com.syming.symcore.common.data;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;

import com.gregtechceu.gtceu.api.pattern.util.RelativeDirection;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;

import com.syming.symcore.SymCoreMod;
import com.syming.symcore.common.machine.multiblock.electric.MegaIndustrialApiaryMachine;
import net.minecraft.world.level.levelgen.LegacyRandomSource;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static com.syming.symcore.common.registry.SCRegistration.REGISTRATE;

public class SCMultiMachines {

    //////////////////////////////////////
    // ******* Multiblock *******//
    //////////////////////////////////////

    public static final MultiblockMachineDefinition MEGA_INDUSTRIAL_APIARY = REGISTRATE
            .multiblock("mega_industrial_apiary", MegaIndustrialApiaryMachine::new)
            .rotationState(RotationState.ALL)
            .recipeType(SCRecipeTypes.MEGA_INDUSTRIAL_APIARY)
            .appearanceBlock(GTBlocks.BRONZE_HULL)
            .pattern(multiblockMachineDefinition -> FactoryBlockPattern.start(RelativeDirection.FRONT, RelativeDirection.RIGHT, RelativeDirection.DOWN)
                    .aisle("AAAAA", "AAAAA", "AAAAA", "AAAAA", "AAAAA")
                    .aisle("AGGGA", "G   G", "G   G", "G   G", "AGGGA")
                    .aisle("AGGGA", "G   G", "G   G", "G   G", "AGGGA")
                    .aisle("AGGGA", "GFFFG", "GFSFG", "GFFFG", "AGGGA")
                    .aisle("AAAAA", "ADDDA", "ADDDA", "ADDDA", "AAAAA")
                    .where('S', controller(blocks(multiblockMachineDefinition.getBlock())))
                    .where('A', blocks(GTBlocks.BRONZE_HULL.get()).or(autoAbilities(
                            multiblockMachineDefinition.getRecipeTypes(), true, false, true, true, false, false)))
                    .where(' ', any())
                    .where('G', blocks(Blocks.GLASS).or(blocks(Blocks.IRON_DOOR)))
                    .where('D', blocks(Blocks.GRASS_BLOCK).or(blocks(Blocks.DIRT)))
                    .where('F', blockTag(BlockTags.FLOWERS).setMinGlobalLimited(3, RandomSource.create().nextInt(9) + 1).or(any())).build())
            .workableCasingModel(GTCEu.id("block/casings/steam/bronze/top"),
                    SymCoreMod.id("block/multiblock/mega_industrial_apiary"))

            .register();

    public static void init() {}
}
