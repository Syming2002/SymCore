package com.syming.symtech.common.compat.forestry;

import forestry.modules.features.FeatureItemGroup;
import forestry.modules.features.FeatureProvider;
import forestry.modules.features.IFeatureRegistry;
import forestry.modules.features.ModFeatureRegistry;

import static com.syming.symtech.common.compat.forestry.STBeesModule.symtech;

@FeatureProvider
public class STBeesApicultureItems {

    public static final IFeatureRegistry REGISTRY = ModFeatureRegistry.get(symtech("core"));

    public static final FeatureItemGroup<STBeesItemHoneyComb, STBeesEnumHoneyComb> ST_BEES_COMB = REGISTRY
            .itemGroup(STBeesItemHoneyComb::new, "bee_comb", STBeesEnumHoneyComb.values());
}
