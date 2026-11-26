package com.syming.symcore.common.data;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.property.GTMachineModelProperties;
import com.gregtechceu.gtceu.api.registry.registrate.entry.MachineEntry;
import com.gregtechceu.gtceu.common.machine.multiblock.part.FluidHatchPartMachine;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.syming.symcore.SymCoreMod;
import com.syming.symcore.common.machine.electric.IndustrialApiaryMachine;
import com.syming.symcore.common.machine.part.CryogenicHatchPart;
import com.syming.symcore.common.machine.part.GazIntakeHatchPart;
import com.syming.symcore.common.registry.SCRegistration;
import net.minecraft.network.chat.Component;

import static com.gregtechceu.gtceu.common.data.machines.GTMachineUtils.*;
import static com.gregtechceu.gtceu.common.data.models.GTMachineModels.OVERLAY_FLUID_HATCH_INPUT;

public class SCMachines {

    public static MachineEntry<MachineDefinition>[] CRYOGENIC_HATCH;

    public static MachineEntry<MachineDefinition>[] GAZ_INTAKE_HATCH;

    public static MachineEntry<MachineDefinition>[] INDUSTRIAL_APIARY;

    public static void init() {
        SCMultiMachines.init();

        CRYOGENIC_HATCH = registerTieredMachines(SCRegistration.REGISTRATE,
                "cryogenic_hatch",
                (holder, tier) -> new CryogenicHatchPart(holder, tier, FluidHatchPartMachine.INITIAL_TANK_CAPACITY_1X * tier, 1),
                (tier, builder) -> {
                    String var10001 = GTValues.VNF[tier];
                    builder.langValue(var10001 + " " + "Cryogenic Hatch")
                            .rotationState(RotationState.ALL)
                            .colorOverlayTieredHullModel(GTCEu.id("block/overlay/machine/" + OVERLAY_FLUID_HATCH_INPUT), GTCEu.id("block/overlay/machine/overlay_pipe"), SymCoreMod.id("block/overlay/machine/overlay_cryogenic_pipe_in_emissive"))
                            .abilities(PartAbility.IMPORT_FLUIDS, PartAbility.IMPORT_FLUIDS_1X)
                            .modelProperty(GTMachineModelProperties.IS_FORMED, false)
                            .tooltips(new Component[]{Component.translatable("sc.machine." + "cryogenic_hatch" + ".tooltip")})
                            .allowCoverOnFront(true);
                    builder.tooltips(new Component[]{Component.translatable("gtceu.universal.tooltip.fluid_storage_capacity", new Object[]{FormattingUtil.formatNumbers(CryogenicHatchPart.getTankCapacity(FluidHatchPartMachine.INITIAL_TANK_CAPACITY_1X, tier))})});
                    return builder.register();
                }, GTValues.tiersBetween(GTValues.EV, GTValues.LuV));

        GAZ_INTAKE_HATCH = registerTieredMachines(SCRegistration.REGISTRATE,
                "gaz_intake_hatch",
                (holder, tier) -> new GazIntakeHatchPart(holder, tier, 1, FluidHatchPartMachine.INITIAL_TANK_CAPACITY_1X, 250 * tier),
                (tier, builder) -> {
                    String var10001 = GTValues.VNF[tier];
                    builder.langValue(var10001 + " " + "Gaz Intake Hatch")
                            .rotationState(RotationState.ALL)
                            .colorOverlayTieredHullModel(GTCEu.id("block/overlay/machine/" + OVERLAY_FLUID_HATCH_INPUT), GTCEu.id("block/overlay/machine/overlay_pipe"), GTCEu.id("block/overlay/machine/overlay_pipe"))
                            .abilities(PartAbility.IMPORT_FLUIDS, PartAbility.IMPORT_FLUIDS_1X)
                            .modelProperty(GTMachineModelProperties.IS_FORMED, false)
                            .tooltips(new Component[]{Component.translatable("sc.machine." + "gaz_intake_hatch" + ".tooltip")})
                            .allowCoverOnFront(true);
                    builder.tooltips(new Component[]{Component.translatable("gtceu.universal.tooltip.fluid_storage_capacity", new Object[]{FormattingUtil.formatNumbers(GazIntakeHatchPart.getTankCapacity(FluidHatchPartMachine.INITIAL_TANK_CAPACITY_1X, tier))})});
                    return builder.register();
                }, GTValues.tiersBetween(GTValues.EV, GTValues.LuV));

        INDUSTRIAL_APIARY = registerTieredMachines(SCRegistration.REGISTRATE,
                "industrial_apiary",
                IndustrialApiaryMachine::new,
                (tier, builder) -> {
                    String var10001 = GTValues.VNF[tier];
                    builder.langValue(var10001 + " " + "Industrial Apiary")
                            .rotationState(RotationState.ALL)
                            .workableTieredHullModel(SymCoreMod.id("block/overlay/machine/industrial_apiary"))
                            .abilities(PartAbility.IMPORT_ITEMS, PartAbility.EXPORT_ITEMS)
                            .modelProperty(GTMachineModelProperties.IS_FORMED, false)
                            .recipeType(SCRecipeTypes.INDUSTRIAL_APIARY)
                            .tooltips(new Component[]{Component.translatable("sc.machine." + "industrial_apiary" + ".tooltip")})
                            .allowCoverOnFront(false);
                    builder.tooltips(new Component[]{});
                    return builder.register();
                }, GTValues.tiersBetween(GTValues.ULV, GTValues.OpV));
    }
}
