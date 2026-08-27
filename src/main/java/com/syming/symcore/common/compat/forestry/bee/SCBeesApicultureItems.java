package com.syming.symcore.common.compat.forestry.bee;

import forestry.modules.features.FeatureItemGroup;
import forestry.modules.features.FeatureProvider;
import forestry.modules.features.IFeatureRegistry;
import forestry.modules.features.ModFeatureRegistry;

import static com.syming.symcore.common.compat.forestry.bee.SCBeesModule.symcore;

@FeatureProvider
public class SCBeesApicultureItems {

    public static final IFeatureRegistry REGISTRY = ModFeatureRegistry.get(symcore("core"));

    public static final FeatureItemGroup<SCBeesItemHoneyComb, SCBeesEnumHoneyComb> ST_BEES_COMB = REGISTRY
            .itemGroup(SCBeesItemHoneyComb::new, "bee_comb", SCBeesEnumHoneyComb.values());

    public static final FeatureItemGroup<SCBeesItemBeeDrop, SCBeesEnumBeeDrop> ST_BEES_DROP = REGISTRY
            .itemGroup(SCBeesItemBeeDrop::new, "bee_drop", SCBeesEnumBeeDrop.values());
}
