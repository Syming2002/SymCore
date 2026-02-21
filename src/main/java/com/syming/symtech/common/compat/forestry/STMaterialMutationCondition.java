package com.syming.symtech.common.compat.forestry;

import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.stack.MaterialEntry;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import forestry.api.apiculture.IBeeHousing;
import forestry.api.climate.IClimateProvider;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.IMutation;
import forestry.api.genetics.IMutationCondition;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.Set;

public class STMaterialMutationCondition implements IMutationCondition {

    private final Component displayName;
    private final Set<BlockState> acceptableBlockStates = new HashSet<>();

    public STMaterialMutationCondition(@NotNull Material material) {
        this.displayName = Component.translatable("mutation.symtech.block_of", material.getLocalizedName());
        MaterialEntry blockMaterialEntry = new MaterialEntry(TagPrefix.block, material);
        MaterialEntry blockOreRawMaterialEntry = new MaterialEntry(TagPrefix.rawOreBlock, material);

        for (Block oreBlock : ChemicalHelper.getBlocks(blockMaterialEntry)) {
            if (!blockMaterialEntry.isEmpty()) {
                if (oreBlock != Blocks.AIR) {
                    this.acceptableBlockStates.addAll(oreBlock.getStateDefinition().getPossibleStates());
                }
            }
        }

        for (Block oreBlock : ChemicalHelper.getBlocks(blockOreRawMaterialEntry)) {
            if (!blockOreRawMaterialEntry.isEmpty()) {
                if (oreBlock != Blocks.AIR) {
                    this.acceptableBlockStates.addAll(oreBlock.getStateDefinition().getPossibleStates());
                }
            }
        }
    }

    @Override
    public float modifyChance(Level level, BlockPos blockPos, IMutation<?> iMutation, IGenome iGenome, IGenome iGenome1,
                              IClimateProvider iClimateProvider, float v) {
        BlockEntity blockEntity;
        do {
            blockPos = blockPos.below();
            blockEntity = level.getBlockEntity(blockPos);
        } while (blockEntity instanceof IBeeHousing);

        BlockState blockState = level.getBlockState(blockPos);
        return this.acceptableBlockStates.contains(blockState) ? 1.0F : 0.0F;
    }

    @Override
    public Component getDescription() {
        return Component.translatable("for.mutation.condition.resource", this.displayName);
    }
}
