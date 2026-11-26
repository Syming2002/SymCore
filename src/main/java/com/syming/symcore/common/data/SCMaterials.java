package com.syming.symcore.common.data;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.registry.registrate.entry.MaterialRegistryEntry;
import com.syming.symcore.common.data.materials.SCCryogenicMaterials;

public class SCMaterials {


    public static void init() {
        SCCryogenicMaterials.register();
    }


    /*
     * Cryogenic Materials
     */

    public static MaterialRegistryEntry Cryotheum;

}
