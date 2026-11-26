package com.syming.symcore.common.data;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.common.data.GTCreativeModeTabs;
import com.syming.symcore.common.compat.forestry.bee.SCBeesItemBeeDrop;
import forestry.api.core.genetics.ILifeStage;
import forestry.core.platform.util.SpeciesUtil;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;

import com.syming.symcore.SymCoreMod;
import com.syming.symcore.common.compat.forestry.bee.SCBeesApicultureItems;
import com.syming.symcore.common.compat.forestry.bee.SCBeesItemHoneyComb;
import com.tterrag.registrate.util.entry.RegistryEntry;
import forestry.api.apiculture.genetics.IBeeSpecies;

import static com.syming.symcore.common.registry.SCRegistration.REGISTRATE;

public class SCCreativeTabs {

    public static RegistryEntry<CreativeModeTab, CreativeModeTab> SC_TAB = REGISTRATE.defaultCreativeTab(
            SymCoreMod.MOD_ID,
            builder -> builder
                    .displayItems(new GTCreativeModeTabs.RegistrateDisplayItemsGenerator(SymCoreMod.MOD_ID,
                            REGISTRATE))
                    .icon(SCMultiMachines.MEGA_INDUSTRIAL_APIARY::asStack)
                    .title(Component.literal("SymCore"))
                    .build())
            .register();

    public static void init() {}
}
