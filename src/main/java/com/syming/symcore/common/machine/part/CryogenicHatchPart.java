package com.syming.symcore.common.machine.part;

import com.gregtechceu.gtceu.api.blockentity.BlockEntityCreationInfo;
import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.common.machine.multiblock.part.FluidHatchPartMachine;
import com.syming.symcore.common.data.SCMaterials;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;

public class CryogenicHatchPart extends FluidHatchPartMachine {
    public CryogenicHatchPart(BlockEntityCreationInfo blockEntityCreationInfo, int tier, int initialCapacity, int slots) {
        super(blockEntityCreationInfo, tier, IO.IN, initialCapacity, slots);

        this.tank.setFilter(fluidStack -> fluidStack.getFluid().is(SCMaterials.Cryotheum.getFluidTag()));
    }

    public static int getTankCapacity(int initialCapacity, int tier) {
        return initialCapacity * (1 << Math.max(4, tier));
    }

    @Override
    public boolean swapIO() {
        return false;
    }

}
