package com.syming.symtech.data;

import com.syming.symtech.common.compat.forestry.bee.STBeesApicultureItems;
import com.syming.symtech.common.compat.forestry.bee.STBeesEnumBeeDrop;
import com.syming.symtech.common.compat.forestry.bee.STBeesEnumHoneyComb;
import com.syming.symtech.common.compat.forestry.bee.STBeesSpecies;
import com.syming.symtech.common.registry.STRegistration;
import com.tterrag.registrate.providers.ProviderType;
import forestry.api.apiculture.genetics.IBeeSpecies;
import forestry.core.utils.SpeciesUtil;

public class STDataGen {

    public static void init() {
        registerForestryCompatLang();
        for (STBeesEnumHoneyComb honeyComb : STBeesEnumHoneyComb.values()) {
            registerForestryComb(honeyComb);
        }

        for (STBeesEnumBeeDrop honeyDrop : STBeesEnumBeeDrop.values()) {
            registerForestryDrop(honeyDrop);
        }

    }

    private static void registerForestryComb(STBeesEnumHoneyComb honeyComb) {
        STRegistration.REGISTRATE.addDataGenerator(ProviderType.ITEM_MODEL, registrateItemModelProvider -> {
            registrateItemModelProvider.withExistingParent(STBeesApicultureItems.ST_BEES_COMB.get(honeyComb).getName(),
                    registrateItemModelProvider.modLoc("item/bee_comb"));
        });
    }

    private static void registerForestryDrop(STBeesEnumBeeDrop honeyDrop) {
        STRegistration.REGISTRATE.addDataGenerator(ProviderType.ITEM_MODEL, registrateItemModelProvider -> {
            registrateItemModelProvider.withExistingParent(STBeesApicultureItems.ST_BEES_DROP.get(honeyDrop).getName(),
                    registrateItemModelProvider.modLoc("item/bee_drop"));
        });
    }

    private static void registerForestryCompatLang() {
        STRegistration.REGISTRATE.addDataGenerator(ProviderType.LANG, registrateLangProvider -> {
            registrateLangProvider.add("mutation.symtech.block_of", "Block of %s");
            for (STBeesEnumHoneyComb honeyComb : STBeesEnumHoneyComb.values()) {

                if (honeyComb.ordinal() == 10) {
                    registrateLangProvider.add(
                            "item" + '.' + "symtech" + '.' + "bee" + '_' + "comb" + '_' + honeyComb.getSerializedName(),
                            honeyComb.getSerializedName().toUpperCase().charAt(0) +
                                    honeyComb.getSerializedName().toLowerCase().substring(1, 3) + ' ' +
                                    honeyComb.getSerializedName().toUpperCase().charAt(3) +
                                    honeyComb.getSerializedName().substring(4).toLowerCase() + ' ' + "Comb");
                } else if (honeyComb.ordinal() == 11) {
                    registrateLangProvider.add(
                            "item" + '.' + "symtech" + '.' + "bee" + '_' + "comb" + '_' + honeyComb.getSerializedName(),
                            honeyComb.getSerializedName().toUpperCase().charAt(0) +
                                    honeyComb.getSerializedName().toLowerCase().substring(1, 9) + ' ' +
                                    honeyComb.getSerializedName().toUpperCase().charAt(9) +
                                    honeyComb.getSerializedName().substring(10).toLowerCase() + ' ' + "Comb");
                } else if (honeyComb.ordinal() == 16) {
                    registrateLangProvider.add(
                            "item" + '.' + "symtech" + '.' + "bee" + '_' + "comb" + '_' + honeyComb.getSerializedName(),
                            honeyComb.getSerializedName().toUpperCase().charAt(0) +
                                    honeyComb.getSerializedName().toLowerCase().substring(1, 4) + ' ' +
                                    honeyComb.getSerializedName().toUpperCase().charAt(4) +
                                    honeyComb.getSerializedName().substring(5).toLowerCase() + ' ' + "Comb");
                } else {
                    registrateLangProvider.add(
                            "item" + '.' + "symtech" + '.' + "bee" + '_' + "comb" + '_' + honeyComb.getSerializedName(),
                            honeyComb.getSerializedName().toUpperCase().charAt(0) +
                                    honeyComb.getSerializedName().toLowerCase().substring(1) + ' ' + "Comb");
                }
            }

            for (IBeeSpecies beeSpecies : SpeciesUtil.getAllBeeSpecies()) {
                if (beeSpecies.id().toString().contains("symtech")) {
                    if (beeSpecies.id() == STBeesSpecies.REDALLOY) {
                        registrateLangProvider.add(
                                "allele" + '.' + "forestry" + '.' + "bee" + '_' + "species" + '.' + "symtech" + '.' +
                                        beeSpecies.id().getPath(),
                                beeSpecies.getSpeciesName().toUpperCase().charAt(0) +
                                        beeSpecies.getSpeciesName().toLowerCase().substring(1, 3) + ' ' +
                                        beeSpecies.getSpeciesName().toUpperCase().charAt(3) +
                                        beeSpecies.getSpeciesName().substring(4).toLowerCase());
                    } else if (beeSpecies.id() == STBeesSpecies.STAINLESSSTEEL) {
                        registrateLangProvider.add(
                                "allele" + '.' + "forestry" + '.' + "bee" + '_' + "species" + '.' + "symtech" + '.' +
                                        beeSpecies.id().getPath(),
                                beeSpecies.getSpeciesName().toUpperCase().charAt(0) +
                                        beeSpecies.getSpeciesName().toLowerCase().substring(1, 9) + ' ' +
                                        beeSpecies.getSpeciesName().toUpperCase().charAt(9) +
                                        beeSpecies.getSpeciesName().substring(10).toLowerCase());
                    } else {
                        registrateLangProvider.add(
                                "allele" + '.' + "forestry" + '.' + "bee" + '_' + "species" + '.' + "symtech" + '.' +
                                        beeSpecies.id().getPath(),
                                beeSpecies.getSpeciesName().toUpperCase().charAt(0) +
                                        beeSpecies.getSpeciesName().toLowerCase().substring(1));
                    }
                }
            }
        });
    }
}
