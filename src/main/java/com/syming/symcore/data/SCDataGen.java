package com.syming.symcore.data;

import com.syming.symcore.common.compat.forestry.bee.SCBeesApicultureItems;
import com.syming.symcore.common.compat.forestry.bee.SCBeesEnumBeeDrop;
import com.syming.symcore.common.compat.forestry.bee.SCBeesEnumHoneyComb;
import com.syming.symcore.common.compat.forestry.bee.SCBeesSpecies;
import com.syming.symcore.common.registry.SCRegistration;
import com.tterrag.registrate.providers.ProviderType;
import forestry.api.apiculture.genetics.IBeeSpecies;
import forestry.core.platform.util.SpeciesUtil;

public class SCDataGen {

    public static void init() {
        registerForestryCompatLang();
        for (SCBeesEnumHoneyComb honeyComb : SCBeesEnumHoneyComb.values()) {
            registerForestryComb(honeyComb);
        }

        for (SCBeesEnumBeeDrop honeyDrop : SCBeesEnumBeeDrop.values()) {
            registerForestryDrop(honeyDrop);
        }

    }

    private static void registerForestryComb(SCBeesEnumHoneyComb honeyComb) {
        SCRegistration.REGISTRATE.addDataGenerator(ProviderType.ITEM_MODEL, registrateItemModelProvider -> {
            registrateItemModelProvider.withExistingParent(SCBeesApicultureItems.ST_BEES_COMB.get(honeyComb).getName(),
                    registrateItemModelProvider.modLoc("item/bee_comb"));
        });
    }

    private static void registerForestryDrop(SCBeesEnumBeeDrop honeyDrop) {
        SCRegistration.REGISTRATE.addDataGenerator(ProviderType.ITEM_MODEL, registrateItemModelProvider -> {
            registrateItemModelProvider.withExistingParent(SCBeesApicultureItems.ST_BEES_DROP.get(honeyDrop).getName(),
                    registrateItemModelProvider.modLoc("item/bee_drop"));
        });
    }

    private static void registerForestryCompatLang() {
        SCRegistration.REGISTRATE.addDataGenerator(ProviderType.LANG, registrateLangProvider -> {
            registrateLangProvider.add("mutation.symcore.block_of", "Block of %s");
            for (SCBeesEnumHoneyComb honeyComb : SCBeesEnumHoneyComb.values()) {

                if (honeyComb.ordinal() == 10) {
                    registrateLangProvider.add(
                            "item" + '.' + "symcore" + '.' + "bee" + '_' + "comb" + '_' + honeyComb.getSerializedName(),
                            honeyComb.getSerializedName().toUpperCase().charAt(0) +
                                    honeyComb.getSerializedName().toLowerCase().substring(1, 3) + ' ' +
                                    honeyComb.getSerializedName().toUpperCase().charAt(3) +
                                    honeyComb.getSerializedName().substring(4).toLowerCase() + ' ' + "Comb");
                } else if (honeyComb.ordinal() == 11) {
                    registrateLangProvider.add(
                            "item" + '.' + "symcore" + '.' + "bee" + '_' + "comb" + '_' + honeyComb.getSerializedName(),
                            honeyComb.getSerializedName().toUpperCase().charAt(0) +
                                    honeyComb.getSerializedName().toLowerCase().substring(1, 9) + ' ' +
                                    honeyComb.getSerializedName().toUpperCase().charAt(9) +
                                    honeyComb.getSerializedName().substring(10).toLowerCase() + ' ' + "Comb");
                } else if (honeyComb.ordinal() == 16) {
                    registrateLangProvider.add(
                            "item" + '.' + "symcore" + '.' + "bee" + '_' + "comb" + '_' + honeyComb.getSerializedName(),
                            honeyComb.getSerializedName().toUpperCase().charAt(0) +
                                    honeyComb.getSerializedName().toLowerCase().substring(1, 4) + ' ' +
                                    honeyComb.getSerializedName().toUpperCase().charAt(4) +
                                    honeyComb.getSerializedName().substring(5).toLowerCase() + ' ' + "Comb");
                } else {
                    registrateLangProvider.add(
                            "item" + '.' + "symcore" + '.' + "bee" + '_' + "comb" + '_' + honeyComb.getSerializedName(),
                            honeyComb.getSerializedName().toUpperCase().charAt(0) +
                                    honeyComb.getSerializedName().toLowerCase().substring(1) + ' ' + "Comb");
                }
            }

            for (IBeeSpecies beeSpecies : SpeciesUtil.getAllBeeSpecies()) {
                if (beeSpecies.id().toString().contains("symcore")) {
                    if (beeSpecies.id() == SCBeesSpecies.REDALLOY) {
                        registrateLangProvider.add(
                                "allele" + '.' + "forestry" + '.' + "bee" + '_' + "species" + '.' + "symcore" + '.' +
                                        beeSpecies.id().getPath(),
                                beeSpecies.getSpeciesName().toUpperCase().charAt(0) +
                                        beeSpecies.getSpeciesName().toLowerCase().substring(1, 3) + ' ' +
                                        beeSpecies.getSpeciesName().toUpperCase().charAt(3) +
                                        beeSpecies.getSpeciesName().substring(4).toLowerCase());
                    } else if (beeSpecies.id() == SCBeesSpecies.STAINLESSSTEEL) {
                        registrateLangProvider.add(
                                "allele" + '.' + "forestry" + '.' + "bee" + '_' + "species" + '.' + "symcore" + '.' +
                                        beeSpecies.id().getPath(),
                                beeSpecies.getSpeciesName().toUpperCase().charAt(0) +
                                        beeSpecies.getSpeciesName().toLowerCase().substring(1, 9) + ' ' +
                                        beeSpecies.getSpeciesName().toUpperCase().charAt(9) +
                                        beeSpecies.getSpeciesName().substring(10).toLowerCase());
                    } else {
                        registrateLangProvider.add(
                                "allele" + '.' + "forestry" + '.' + "bee" + '_' + "species" + '.' + "symcore" + '.' +
                                        beeSpecies.id().getPath(),
                                beeSpecies.getSpeciesName().toUpperCase().charAt(0) +
                                        beeSpecies.getSpeciesName().toLowerCase().substring(1));
                    }
                }
            }
        });
    }
}
