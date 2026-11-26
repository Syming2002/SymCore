//package com.syming.symcore.common.compat.forestry.bee;
//
//import com.syming.symcore.common.compat.forestry.SCTaxa;
//import forestry.api.apiculture.ForestryBeeEffects;
//import forestry.api.core.genetics.ForestryTaxa;
//import forestry.api.core.genetics.alleles.BeeChromosomes;
//import forestry.api.core.genetics.alleles.ForestryAlleles;
//import forestry.api.plugin.IGeneticRegistration;
//
//public class SCBeesTaxonomy {
//
//    public static void defineTaxa(IGeneticRegistration geneticRegistration) {
//        geneticRegistration.defineTaxon(ForestryTaxa.CLASS_INSECTS, ForestryTaxa.ORDER_HYMNOPTERA, order -> {
//            order.defineSubTaxon(ForestryTaxa.FAMILY_BEES, family -> {
//                family.defineSubTaxon(SCTaxa.GENUS_GT_ORGANIC, iTaxonBuilder -> {
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.TEMPERATURE_TOLERANCE,
//                            ForestryAlleles.TOLERANCE_NONE);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.HUMIDITY_TOLERANCE,
//                            ForestryAlleles.TOLERANCE_BOTH_2);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_SLOW);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTER);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWEST);
//                });
//            });
//        });
//
//        geneticRegistration.defineTaxon(ForestryTaxa.CLASS_INSECTS, ForestryTaxa.ORDER_HYMNOPTERA, order -> {
//            order.defineSubTaxon(ForestryTaxa.FAMILY_BEES, family -> {
//                family.defineSubTaxon(SCTaxa.GENUS_GT_INDUSTRIAL, iTaxonBuilder -> {
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.TEMPERATURE_TOLERANCE,
//                            ForestryAlleles.TOLERANCE_UP_1);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.HUMIDITY_TOLERANCE,
//                            ForestryAlleles.TOLERANCE_BOTH_1);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_FASTER);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORT);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOW);
//                });
//            });
//        });
//        geneticRegistration.defineTaxon(ForestryTaxa.CLASS_INSECTS, ForestryTaxa.ORDER_HYMNOPTERA, order -> {
//            order.defineSubTaxon(ForestryTaxa.FAMILY_BEES, family -> {
//                family.defineSubTaxon(SCTaxa.GENUS_GT_ALLOY, iTaxonBuilder -> {
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.TEMPERATURE_TOLERANCE,
//                            ForestryAlleles.TOLERANCE_NONE);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.TOLERATES_RAIN, ForestryAlleles.TRUE);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_AVERAGE);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.SPEED, ForestryAlleles.SPEED_FAST);
//                });
//            });
//        });
//        geneticRegistration.defineTaxon(ForestryTaxa.CLASS_INSECTS, ForestryTaxa.ORDER_HYMNOPTERA, order -> {
//            order.defineSubTaxon(ForestryTaxa.FAMILY_BEES, family -> {
//                family.defineSubTaxon(SCTaxa.GENUS_GT_GEM, iTaxonBuilder -> {
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.TEMPERATURE_TOLERANCE,
//                            ForestryAlleles.TOLERANCE_NONE);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_AVERAGE);
//
//                });
//            });
//        });
//        geneticRegistration.defineTaxon(ForestryTaxa.CLASS_INSECTS, ForestryTaxa.ORDER_HYMNOPTERA, order -> {
//            order.defineSubTaxon(ForestryTaxa.FAMILY_BEES, family -> {
//                family.defineSubTaxon(SCTaxa.GENUS_GT_METAL, iTaxonBuilder -> {
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.TEMPERATURE_TOLERANCE,
//                            ForestryAlleles.TOLERANCE_DOWN_2);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.CAVE_DWELLING, ForestryAlleles.TRUE);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_SLOWER);
//                });
//            });
//        });
//        geneticRegistration.defineTaxon(ForestryTaxa.CLASS_INSECTS, ForestryTaxa.ORDER_HYMNOPTERA, order -> {
//            order.defineSubTaxon(ForestryTaxa.FAMILY_BEES, family -> {
//                family.defineSubTaxon(SCTaxa.GENUS_GT_RARE_METAL, iTaxonBuilder -> {
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.TEMPERATURE_TOLERANCE,
//                            ForestryAlleles.TOLERANCE_DOWN_1);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_FAST);
//                });
//            });
//        });
//        geneticRegistration.defineTaxon(ForestryTaxa.CLASS_INSECTS, ForestryTaxa.ORDER_HYMNOPTERA, order -> {
//            order.defineSubTaxon(ForestryTaxa.FAMILY_BEES, family -> {
//                family.defineSubTaxon(SCTaxa.GENUS_GT_RADIOACTIVE, iTaxonBuilder -> {
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.TEMPERATURE_TOLERANCE,
//                            ForestryAlleles.TOLERANCE_BOTH_2);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.HUMIDITY_TOLERANCE,
//                            ForestryAlleles.TOLERANCE_BOTH_1);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_AVERAGE);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.EFFECT, ForestryBeeEffects.RADIOACTIVE);
//                });
//            });
//        });
//        geneticRegistration.defineTaxon(ForestryTaxa.CLASS_INSECTS, ForestryTaxa.ORDER_HYMNOPTERA, order -> {
//            order.defineSubTaxon(ForestryTaxa.FAMILY_BEES, family -> {
//                family.defineSubTaxon(SCTaxa.GENUS_GT_NOBLE_GAS, iTaxonBuilder -> {
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.TEMPERATURE_TOLERANCE,
//                            ForestryAlleles.TOLERANCE_BOTH_2);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.TOLERATES_RAIN, ForestryAlleles.TRUE);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_FASTEST);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_NORMAL);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.SPEED, ForestryAlleles.SPEED_FASTEST);
//                    iTaxonBuilder.setDefaultChromosome(BeeChromosomes.TERRITORY, ForestryAlleles.TERRITORY_AVERAGE);
//                });
//            });
//        });
//    }
//}
