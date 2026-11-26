package com.syming.symcore.common.data.materials;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialIconSet;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.HazardProperty;
import com.gregtechceu.gtceu.api.fluids.FluidBuilder;
import com.gregtechceu.gtceu.common.data.GTMedicalConditions;
import com.syming.symcore.SymCoreMod;
import com.syming.symcore.common.registry.SCRegistration;

import static com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialFlags.*;
import static com.syming.symcore.common.data.SCMaterials.Cryotheum;

public class SCCryogenicMaterials {

    public static void register() {
        Cryotheum = SCRegistration.REGISTRATE.material("cryotheum", materialBuilder -> materialBuilder
                .color(0x35F2FF)
                .secondaryColor(0xB3FFF2)
                .iconSet(MaterialIconSet.FLUID)
                .liquid(new FluidBuilder().temperature(45).block())
                .hazard(HazardProperty.HazardTrigger.SKIN_CONTACT, GTMedicalConditions.CHEMICAL_BURNS));
    }

}
