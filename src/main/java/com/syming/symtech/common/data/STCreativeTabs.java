package com.syming.symtech.common.data;

import com.gregtechceu.gtceu.common.data.GTCreativeModeTabs;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;

import com.syming.symtech.SymTechMod;
import com.syming.symtech.common.compat.forestry.STBeesApicultureItems;
import com.syming.symtech.common.compat.forestry.STBeesItemHoneyComb;
import com.syming.symtech.common.compat.forestry.STBeesSpecies;
import com.tterrag.registrate.util.entry.RegistryEntry;
import forestry.api.apiculture.genetics.BeeLifeStage;
import forestry.api.apiculture.genetics.IBeeSpecies;
import forestry.api.genetics.ILifeStage;
import forestry.core.utils.SpeciesUtil;

import static com.syming.symtech.common.registry.STRegistration.REGISTRATE;

public class STCreativeTabs {

    public static RegistryEntry<CreativeModeTab> ST_TAB = REGISTRATE.defaultCreativeTab(
            SymTechMod.MOD_ID,
            builder -> builder
                    .displayItems(new GTCreativeModeTabs.RegistrateDisplayItemsGenerator(SymTechMod.MOD_ID, REGISTRATE))
                    .icon(STBlocks.CASING_MEGA_INDUSTRIAL_APIARY::asStack)
                    .title(Component.literal("Symtech"))
                    .build())
            .register();

    public static RegistryEntry<CreativeModeTab> ST_FORESTRY_TAB = REGISTRATE.defaultCreativeTab(
            SymTechMod.MOD_ID, builder -> builder.displayItems(((itemDisplayParameters, output) -> {
                // Bees
                for (ILifeStage stage : SpeciesUtil.BEE_TYPE.get().getLifeStages()) {
                    for (IBeeSpecies species : SpeciesUtil.getAllBeeSpecies()) {
                        if (species.id().toString().contains("symtech")) {
                            output.accept(species.createStack(stage));
                        }
                    }
                }

                // Combs
                for (STBeesItemHoneyComb comb : STBeesApicultureItems.ST_BEES_COMB.getItems()) {
                    output.accept(comb);
                }
            }))
                    .icon(() -> SpeciesUtil.BEE_TYPE.get().createStack(STBeesSpecies.URANIUM, BeeLifeStage.QUEEN))
                    .title(Component.literal("Symtech Forestry Integration"))
                    .build())
            .register();

    public static void init() {}
}
