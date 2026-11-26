package com.syming.symcore.common.machine.electric;

import brachy.modularui.ModularUI;
import com.gregtechceu.gtceu.api.blockentity.BlockEntityCreationInfo;
import com.gregtechceu.gtceu.api.capability.IControllable;
import com.gregtechceu.gtceu.api.machine.SimpleTieredMachine;
import com.gregtechceu.gtceu.api.machine.feature.IMuiMachine;
import com.gregtechceu.gtceu.common.data.machines.GTMachineUtils;
import forestry.api.IForestryApi;
import forestry.api.core.*;
import forestry.api.core.climate.IBiomeProvider;
import forestry.api.core.climate.IClimateProvider;
import forestry.core.platform.errors.ErrorLogic;
import it.unimi.dsi.fastutil.ints.Int2IntFunction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import org.jetbrains.annotations.Nullable;

public class IndustrialApiaryMachine extends SimpleTieredMachine implements IErrorLogicSource, IClimateProvider, IBiomeProvider, ILocationProvider, IControllable, IMuiMachine {

    private final ErrorLogic errorLogic = new ErrorLogic();

    public IndustrialApiaryMachine(BlockEntityCreationInfo blockEntityCreationInfo, int tier) {
        super(blockEntityCreationInfo, tier, GTMachineUtils.defaultTankSizeFunction);
    }

    @Override
    public Holder<Biome> getBiome() {
        return this.getLevel() != null ? this.getLevel().getBiome(getBlockPos()) : null;
    }

    @Override
    public TemperatureType temperature() {
        return IForestryApi.INSTANCE.getClimateManager().getTemperature(getBiome());
    }

    @Override
    public HumidityType humidity() {
        return IForestryApi.INSTANCE.getClimateManager().getHumidity(getBiome());
    }

    @Override
    public IErrorLogic getErrorLogic() {
        return this.errorLogic;
    }
}
