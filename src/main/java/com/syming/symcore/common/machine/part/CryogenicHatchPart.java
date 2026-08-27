package com.syming.symcore.common.machine.part;

import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.machine.IMachineBlockEntity;
import com.gregtechceu.gtceu.common.machine.multiblock.part.FluidHatchPartMachine;

public class CryogenicHatchPart extends FluidHatchPartMachine {
    public CryogenicHatchPart(IMachineBlockEntity holder, int tier, IO io, int initialCapacity, int slots) {
        super(holder, tier, io, initialCapacity, slots);
    }
}
