package com.syming.symtech.common.data;

import com.syming.symtech.common.compat.forestry.bee.STBeesItemBeeDrop;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;

import com.syming.symtech.SymTechMod;
import com.syming.symtech.common.compat.forestry.bee.STBeesApicultureItems;
import com.syming.symtech.common.compat.forestry.bee.STBeesItemHoneyComb;
import com.tterrag.registrate.util.entry.RegistryEntry;
import forestry.api.apiculture.genetics.IBeeSpecies;
import forestry.api.genetics.ILifeStage;
import forestry.core.utils.SpeciesUtil;

import static com.syming.symtech.common.registry.STRegistration.REGISTRATE;

public class STCreativeTabs {

    public static RegistryEntry<CreativeModeTab> ST_TAB = REGISTRATE.defaultCreativeTab(
            SymTechMod.MOD_ID,
            builder -> builder
                    .displayItems(((itemDisplayParameters, output) -> {
                        output.accept(STBlocks.CASING_MEGA_INDUSTRIAL_APIARY);
                        output.accept(STMultiMachines.MEGA_INDUSTRIAL_APIARY.asStack());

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

                        // Drops
                        for (STBeesItemBeeDrop drop : STBeesApicultureItems.ST_BEES_DROP.getItems()) {
                            output.accept(drop);
                        }
                    }))
                    .icon(STBlocks.CASING_MEGA_INDUSTRIAL_APIARY::asStack)
                    .title(Component.literal("Symtech"))
                    .build())
            .register();

    public static void init() {}
}
