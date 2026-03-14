package com.syming.symtech.common.compat.forestry.bee;

import forestry.modules.features.FeatureItemGroup;
import forestry.modules.features.FeatureProvider;
import forestry.modules.features.IFeatureRegistry;
import forestry.modules.features.ModFeatureRegistry;

import static com.syming.symtech.common.compat.forestry.bee.STBeesModule.symtech;

@FeatureProvider
public class STBeesApicultureItems {

    public static final IFeatureRegistry REGISTRY = ModFeatureRegistry.get(symtech("core"));

    public static final FeatureItemGroup<STBeesItemHoneyComb, STBeesEnumHoneyComb> ST_BEES_COMB = REGISTRY
            .itemGroup(STBeesItemHoneyComb::new, "bee_comb", STBeesEnumHoneyComb.values());

    public static final FeatureItemGroup<STBeesItemBeeDrop, STBeesEnumBeeDrop> ST_BEES_DROP = REGISTRY
            .itemGroup(STBeesItemBeeDrop::new, "bee_drop", STBeesEnumBeeDrop.values());
}
