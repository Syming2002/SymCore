package com.syming.symcore.common.data;

import com.gregtechceu.gtceu.api.GTValues;
import com.syming.symcore.common.compat.forestry.bee.SCBeesItemBeeDrop;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;

import com.syming.symcore.SymCoreMod;
import com.syming.symcore.common.compat.forestry.bee.SCBeesApicultureItems;
import com.syming.symcore.common.compat.forestry.bee.SCBeesItemHoneyComb;
import com.tterrag.registrate.util.entry.RegistryEntry;
import forestry.api.apiculture.genetics.IBeeSpecies;
import forestry.api.genetics.ILifeStage;
import forestry.core.utils.SpeciesUtil;

import static com.syming.symcore.common.registry.SCRegistration.REGISTRATE;

public class SCCreativeTabs {

    public static RegistryEntry<CreativeModeTab> SC_TAB = REGISTRATE.defaultCreativeTab(
            SymCoreMod.MOD_ID,
            builder -> builder
                    .displayItems(((itemDisplayParameters, output) -> {
                        output.accept(SCMultiMachines.MEGA_INDUSTRIAL_APIARY.asStack());

                        for (int i : GTValues.tiersBetween(GTValues.EV, GTValues.LuV)) {
                            output.accept(SCMachines.CRYOGENIC_HATCH[i].asStack());
                        }

                        for (int i : GTValues.tiersBetween(GTValues.EV, GTValues.LuV)) {
                            output.accept(SCMachines.GAZ_INTAKE_HATCH[i].asStack());
                        }

                        for (int i : GTValues.tiersBetween(GTValues.ULV, GTValues.OpV)) {
                            output.accept(SCMachines.INDUSTRIAL_APIARY[i].asStack());
                        }


                        // Bees
                        for (ILifeStage stage : SpeciesUtil.BEE_TYPE.get().getLifeStages()) {
                            for (IBeeSpecies species : SpeciesUtil.getAllBeeSpecies()) {
                                if (species.id().toString().contains("symcore")) {
                                    output.accept(species.createStack(stage));
                                }
                            }
                        }

                        // Combs
                        for (SCBeesItemHoneyComb comb : SCBeesApicultureItems.ST_BEES_COMB.getItems()) {
                            output.accept(comb);
                        }

                        // Drops
                        for (SCBeesItemBeeDrop drop : SCBeesApicultureItems.ST_BEES_DROP.getItems()) {
                            output.accept(drop);
                        }
                    }))
                    .icon(SCMultiMachines.MEGA_INDUSTRIAL_APIARY::asStack)
                    .title(Component.literal("SymCore"))
                    .build())
            .register();

    public static void init() {}
}
