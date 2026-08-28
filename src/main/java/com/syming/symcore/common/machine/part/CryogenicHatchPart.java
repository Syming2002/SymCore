package com.syming.symcore.common.machine.part;

import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.machine.IMachineBlockEntity;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.common.machine.multiblock.part.FluidHatchPartMachine;
import com.syming.symcore.common.data.SCMaterials;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;

public class CryogenicHatchPart extends FluidHatchPartMachine {
    public CryogenicHatchPart(IMachineBlockEntity holder, int tier, int initialCapacity, int slots) {
        super(holder, tier, IO.IN, initialCapacity, slots);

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
