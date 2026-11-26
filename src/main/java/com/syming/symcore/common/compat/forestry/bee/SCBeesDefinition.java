//package com.syming.symcore.common.compat.forestry.bee;
//
//import com.gregtechceu.gtceu.GTCEu;
//import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
//import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
//import com.gregtechceu.gtceu.common.data.GTBlocks;
//import com.gregtechceu.gtceu.common.data.GTItems;
//import com.gregtechceu.gtceu.common.data.GTMaterials;
//import com.syming.symcore.common.compat.forestry.SCMaterialMutationCondition;
//import com.syming.symcore.common.compat.forestry.SCTaxa;
//import forestry.api.apiculture.ForestryActivityTypes;
//import forestry.api.apiculture.ForestryBeeEffects;
//import forestry.api.apiculture.ForestryFlowerTypes;
//import forestry.api.core.genetics.alleles.BeeChromosomes;
//import forestry.api.core.genetics.alleles.ForestryAlleles;
//import forestry.apiculture.bees.EnumHoneyComb;
//import net.minecraft.network.chat.TextColor;
//import net.minecraft.tags.BiomeTags;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.item.Items;
//import net.minecraft.world.level.block.Blocks;
//
//import forestry.api.apiculture.ForestryBeeSpecies;
//import forestry.api.core.HumidityType;
//import forestry.api.core.TemperatureType;
//import forestry.api.plugin.IApicultureRegistration;
//import forestry.apiculture.features.ApicultureItems;
//import forestry.core.features.CoreItems;
//
//public class SCBeesDefinition {
//
//    public static void defineNewSTBees(IApicultureRegistration apicultureRegistration) {
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.CLAY, SCTaxa.GENUS_GT_ORGANIC, SCTaxa.CLAY, true,
//                        TextColor.fromRgb(0xC8C8DA))
//                .setBody(TextColor.fromRgb(0x0000FF))
//                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.HONEY), 0.3F)
//                .addProduct(new ItemStack(Items.CLAY_BALL), 0.15F)
//                .setTemperature(TemperatureType.NORMAL)
//                .setHumidity(HumidityType.DAMP)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_SLOWER);
//                    iGenomeBuilder.set(BeeChromosomes.HUMIDITY_TOLERANCE, ForestryAlleles.TOLERANCE_NONE);
//                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryFlowerTypes.VANILLA);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(ForestryBeeSpecies.INDUSTRIOUS, ForestryBeeSpecies.DILIGENT, 10)
//                            .requireResource(Blocks.TERRACOTTA.defaultBlockState());
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.SLIMEBALL, SCTaxa.GENUS_GT_ORGANIC, SCTaxa.SLIMEBALL, true,
//                        TextColor.fromRgb(0x4E9E55))
//                .setBody(TextColor.fromRgb(0x00FF15))
//                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.MOSSY), 0.3F)
//                .addProduct(new ItemStack(Items.SLIME_BALL), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.STICKY), 0.05F)
//                .addSpecialty(new ItemStack(Blocks.SLIME_BLOCK), 0.01F)
//                .setTemperature(TemperatureType.NORMAL)
//                .setHumidity(HumidityType.DAMP)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_SLOWER);
//                    iGenomeBuilder.set(BeeChromosomes.HUMIDITY_TOLERANCE, ForestryAlleles.TOLERANCE_BOTH_1);
//                    iGenomeBuilder.set(BeeChromosomes.TEMPERATURE_TOLERANCE, ForestryAlleles.TOLERANCE_BOTH_1);
//                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryFlowerTypes.MUSHROOMS);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(ForestryBeeSpecies.MARSHY, SCBeesSpecies.CLAY, 7)
//                            .requireResource(Blocks.SLIME_BLOCK.defaultBlockState());
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.PEAT, SCTaxa.GENUS_GT_ORGANIC, SCTaxa.PEAT, true,
//                        TextColor.fromRgb(0x906237))
//                .setBody(TextColor.fromRgb(0x58300B))
//                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.HONEY), 0.15F)
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.COAL), 0.15F)
//                .addSpecialty(CoreItems.PEAT.stack(), 0.3F)
//                .addSpecialty(CoreItems.MULCH.stack(), 0.05F)
//                .setTemperature(TemperatureType.NORMAL)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTER);
//                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_FASTER);
//                    iGenomeBuilder.set(BeeChromosomes.HUMIDITY_TOLERANCE, ForestryAlleles.TOLERANCE_NONE);
//                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryFlowerTypes.WHEAT);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(ForestryBeeSpecies.RURAL, SCBeesSpecies.CLAY, 10);
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.STICKYRESIN, SCTaxa.GENUS_GT_ORGANIC, SCTaxa.STICKYRESIN, true,
//                        TextColor.fromRgb(0x2E8F5B))
//                .setBody(TextColor.fromRgb(0xDCC289))
//                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.HONEY), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.STICKY), 0.15F)
//                .addSpecialty(GTItems.STICKY_RESIN.asStack(), 0.15F)
//                .setTemperature(TemperatureType.NORMAL)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_SLOWER);
//                    iGenomeBuilder.set(BeeChromosomes.HUMIDITY_TOLERANCE, ForestryAlleles.TOLERANCE_NONE);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.SLIMEBALL, SCBeesSpecies.PEAT, 15)
//                            .requireResource(GTBlocks.RUBBER_LOG.getDefaultState());
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.COAL, SCTaxa.GENUS_GT_ORGANIC, SCTaxa.COAL, true,
//                        TextColor.fromRgb(0x666666))
//                .setBody(TextColor.fromRgb(0x525252))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.COAL), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.COKE), 0.15F)
//                .setTemperature(TemperatureType.NORMAL)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWEST);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGER);
//                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_FASTER);
//                    iGenomeBuilder.set(BeeChromosomes.TEMPERATURE_TOLERANCE, ForestryAlleles.TOLERANCE_DOWN_2);
//                    iGenomeBuilder.set(BeeChromosomes.HUMIDITY_TOLERANCE, ForestryAlleles.TOLERANCE_DOWN_1);
//                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryFlowerTypes.CACTI);
//                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryBeeEffects.CREEPER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(ForestryBeeSpecies.INDUSTRIOUS, SCBeesSpecies.PEAT, 9)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Coal));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.OIL, SCTaxa.GENUS_GT_ORGANIC, SCTaxa.OIL, true,
//                        TextColor.fromRgb(0x4C4C4C))
//                .setBody(TextColor.fromRgb(0x333333))
//                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.HONEY), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.OIL), 0.75F)
//                .setTemperature(TemperatureType.NORMAL)
//                .setHumidity(HumidityType.DAMP)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_NORMAL);
//                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_SLOWER);
//                    iGenomeBuilder.set(BeeChromosomes.TEMPERATURE_TOLERANCE, ForestryAlleles.TOLERANCE_NONE);
//                    iGenomeBuilder.set(BeeChromosomes.HUMIDITY_TOLERANCE, ForestryAlleles.TOLERANCE_NONE);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.COAL, SCBeesSpecies.STICKYRESIN, 4);
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.ASH, SCTaxa.GENUS_GT_ORGANIC, SCTaxa.ASH, true,
//                        TextColor.fromRgb(0x1E1A18))
//                .setBody(TextColor.fromRgb(0xC6C6C6))
//                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.HONEY), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.ASH), 0.15F)
//                .setTemperature(TemperatureType.HOT)
//                .setHumidity(HumidityType.ARID)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_NORMAL);
//                    iGenomeBuilder.set(BeeChromosomes.TERRITORY, ForestryAlleles.TERRITORY_LARGE);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTER);
//                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_FASTER);
//                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryFlowerTypes.WHEAT);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.COAL, SCBeesSpecies.CLAY, 10)
//                            .restrictTemperature(TemperatureType.HELLISH);
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.APATITE, SCTaxa.GENUS_GT_ORGANIC, SCTaxa.APATITE, true,
//                        TextColor.fromRgb(0x7FCEF5))
//                .setBody(TextColor.fromRgb(0x654525))
//                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.HONEY), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.APATITE), 0.15F)
//                .setTemperature(TemperatureType.WARM)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_FASTEST);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGER);
//                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_FASTER);
//                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryFlowerTypes.WHEAT);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.ASH, SCBeesSpecies.COAL, 10)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Apatite));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.BIOMASS, SCTaxa.GENUS_GT_ORGANIC, SCTaxa.BIOMASS, true,
//                        TextColor.fromRgb(0x21E118))
//                .setBody(TextColor.fromRgb(0x17AF0E))
//                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.MOSSY), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.BIOMASS), 0.15F)
//                .setTemperature(TemperatureType.NORMAL)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_FASTEST);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
//                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_FASTER);
//                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryFlowerTypes.WHEAT);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(ForestryBeeSpecies.INDUSTRIOUS, ForestryBeeSpecies.RURAL, 10)
//                            .restrictBiomeType(BiomeTags.IS_FOREST);
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.FERTILIZER, SCTaxa.GENUS_GT_ORGANIC, SCTaxa.FERTILIZER, true,
//                        TextColor.fromRgb(0x7FCEF5))
//                .setBody(TextColor.fromRgb(0x654525))
//                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.MOSSY), 0.15F)
//                .addSpecialty(ChemicalHelper.get(TagPrefix.dustTiny, GTMaterials.Ash), 0.2F)
//                .addSpecialty(ChemicalHelper.get(TagPrefix.dustTiny, GTMaterials.DarkAsh), 0.2F)
//                .addSpecialty(GTItems.FERTILIZER.asStack(), 0.3F)
//                .addSpecialty(CoreItems.FERTILIZER_COMPOUND.stack(), 0.3F)
//                .setTemperature(TemperatureType.WARM)
//                .setHumidity(HumidityType.DAMP)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_FASTEST);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGER);
//                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_FASTER);
//                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryFlowerTypes.WHEAT);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.ASH, SCBeesSpecies.APATITE, 8);
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.PHOSPHORUS, SCTaxa.GENUS_GT_ORGANIC, SCTaxa.PHOSPHORUS, false,
//                        TextColor.fromRgb(0xFFC826))
//                .setBody(TextColor.fromRgb(0xC1C1F6))
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.PHOSPHORUS), 0.35F)
//                .setTemperature(TemperatureType.HOT)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
//                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryActivityTypes.NOCTURNAL);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.APATITE, SCBeesSpecies.ASH, 12)
//                            .restrictTemperature(TemperatureType.HOT)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.TricalciumPhosphate));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.SANDWICH, SCTaxa.GENUS_GT_ORGANIC, SCTaxa.SANDWICH, true,
//                        TextColor.fromRgb(0x32CD32))
//                .setBody(TextColor.fromRgb(0xDAA520))
//                .addSpecialty(new ItemStack(Items.COOKED_PORKCHOP), 0.05F)
//                .addSpecialty(new ItemStack(Items.COOKED_BEEF), 0.15F)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOW);
//                    iGenomeBuilder.set(BeeChromosomes.HUMIDITY_TOLERANCE, ForestryAlleles.TOLERANCE_BOTH_2);
//                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryBeeEffects.FERTILE);
//                    iGenomeBuilder.set(BeeChromosomes.TERRITORY, ForestryAlleles.TERRITORY_LARGE);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTER);
//                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryFlowerTypes.WHEAT);
//                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_FASTER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(ForestryBeeSpecies.AGRARIAN, ForestryBeeSpecies.IMPERIAL, 10);
//                });
//
//        // Gem
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.REDSTONE, SCTaxa.GENUS_GT_GEM, SCTaxa.REDSTONE, true,
//                        TextColor.fromRgb(0x7D0F0F))
//                .setBody(TextColor.fromRgb(0xD11919))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.STONE), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.REDSTONE), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.RAREEARTH), 0.15F)
//                .setTemperature(TemperatureType.NORMAL)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(ForestryBeeSpecies.INDUSTRIOUS, ForestryBeeSpecies.DEMONIC, 10)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Redstone));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.LAPIS, SCTaxa.GENUS_GT_GEM, SCTaxa.LAPIS, true,
//                        TextColor.fromRgb(0x1947D1))
//                .setBody(TextColor.fromRgb(0x476CDA))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.STONE), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.LAPIS), 0.15F)
//                .setTemperature(TemperatureType.NORMAL)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(ForestryBeeSpecies.DEMONIC, ForestryBeeSpecies.IMPERIAL, 10)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Lapis));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.CERTUS, SCTaxa.GENUS_GT_GEM, SCTaxa.CERTUS, true,
//                        TextColor.fromRgb(0x57CFFB))
//                .setBody(TextColor.fromRgb(0xBBEEFF))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.STONE), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.CERTUS), 0.15F)
//                .setTemperature(TemperatureType.NORMAL)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(ForestryBeeSpecies.HERMITIC, SCBeesSpecies.LAPIS, 10)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.CertusQuartz));
//                });
//        if (GTCEu.Mods.isAE2Loaded()) {
//            apicultureRegistration
//                    .registerSpecies(SCBeesSpecies.FLUIX, SCTaxa.GENUS_GT_GEM, SCTaxa.FLUIX, true,
//                            TextColor.fromRgb(0xA375FF))
//                    .setBody(TextColor.fromRgb(0xB591FF))
//                    .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.STONE), 0.3F)
//                    .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.FLUIX), 0.15F)
//                    .setTemperature(TemperatureType.NORMAL)
//                    .setHumidity(HumidityType.NORMAL)
//                    .setGenome(iGenomeBuilder -> {
//                        iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                    })
//                    .addMutations(iGenomeBuilder -> {
//                        iGenomeBuilder.add(SCBeesSpecies.REDSTONE, SCBeesSpecies.LAPIS, 7)
//                                .requireResource(AEBlocks.FLUIX_BLOCK.block().defaultBlockState());
//                    });
//        }
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.DIAMOND, SCTaxa.GENUS_GT_GEM, SCTaxa.DIAMOND, false,
//                        TextColor.fromRgb(0xCCFFFF))
//                .setBody(TextColor.fromRgb(0xA3CCCC))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.STONE), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.DIAMOND), 0.15F)
//                .setTemperature(TemperatureType.HOT)
//                .setHumidity(HumidityType.NORMAL)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.CERTUS, SCBeesSpecies.COAL, 3)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Diamond));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.RUBY, SCTaxa.GENUS_GT_GEM, SCTaxa.RUBY, false,
//                        TextColor.fromRgb(0xE6005C))
//                .setBody(TextColor.fromRgb(0xCC0052))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.STONE), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.RUBY), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.REDSTONE), 0.05F)
//                .setTemperature(TemperatureType.HOT)
//                .setHumidity(HumidityType.DAMP)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.REDSTONE, SCBeesSpecies.DIAMOND, 5)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Ruby));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.SAPPHIRE, SCTaxa.GENUS_GT_GEM, SCTaxa.SAPPHIRE, true,
//                        TextColor.fromRgb(0x0033CC))
//                .setBody(TextColor.fromRgb(0x00248F))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.STONE), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SAPPHIRE), 0.15F)
//                .setTemperature(TemperatureType.NORMAL)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.CERTUS, SCBeesSpecies.LAPIS, 5)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Sapphire));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.OLIVINE, SCTaxa.GENUS_GT_GEM, SCTaxa.OLIVINE, true,
//                        TextColor.fromRgb(0x248F24))
//                .setBody(TextColor.fromRgb(0xCCFFCC))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.STONE), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.OLIVINE), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.MAGNESIUM), 0.05F)
//                .setTemperature(TemperatureType.NORMAL)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.CERTUS, ForestryBeeSpecies.ENDED, 5)
//                            .restrictBiomeType(BiomeTags.IS_END);
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.EMERALD, SCTaxa.GENUS_GT_GEM, SCTaxa.EMERALD, false,
//                        TextColor.fromRgb(0x248F24))
//                .setBody(TextColor.fromRgb(0x2EB82E))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.STONE), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.EMERALD), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.ALUMINIUM), 0.05F)
//                .setTemperature(TemperatureType.COLD)
//                .setHumidity(HumidityType.NORMAL)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.OLIVINE, SCBeesSpecies.DIAMOND, 4)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Emerald));
//                });
//
//        // Metals
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.COPPER, SCTaxa.GENUS_GT_METAL, SCTaxa.COPPER, true,
//                        TextColor.fromRgb(0xFF6600))
//                .setBody(TextColor.fromRgb(0xE65C00))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.COPPER), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.GOLD), 0.05F)
//                .setTemperature(TemperatureType.NORMAL)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(ForestryBeeSpecies.MAJESTIC, SCBeesSpecies.CLAY, 13)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Copper));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.TIN, SCTaxa.GENUS_GT_METAL, SCTaxa.TIN, true,
//                        TextColor.fromRgb(0xD4D4D4))
//                .setBody(TextColor.fromRgb(0xDDDDDD))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.TIN), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.ZINC), 0.05F)
//                .setTemperature(TemperatureType.NORMAL)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.CLAY, ForestryBeeSpecies.DILIGENT, 13)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Tin));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.LEAD, SCTaxa.GENUS_GT_METAL, SCTaxa.LEAD, true,
//                        TextColor.fromRgb(0x666699))
//                .setBody(TextColor.fromRgb(0xA3A3CC))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.LEAD), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SULFUR), 0.05F)
//                .setTemperature(TemperatureType.WARM)
//                .setHumidity(HumidityType.DAMP)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.COAL, SCBeesSpecies.COPPER, 13)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Lead));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.IRON, SCTaxa.GENUS_GT_METAL, SCTaxa.IRON, true,
//                        TextColor.fromRgb(0xDA9147))
//                .setBody(TextColor.fromRgb(0xDE9C59))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.IRON), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.TIN), 0.05F)
//                .setTemperature(TemperatureType.NORMAL)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.TIN, SCBeesSpecies.COPPER, 13)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Iron));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.STEEL, SCTaxa.GENUS_GT_METAL, SCTaxa.STEEL, true,
//                        TextColor.fromRgb(0x808080))
//                .setBody(TextColor.fromRgb(0x999999))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.STEEL), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.IRON), 0.05F)
//                .setTemperature(TemperatureType.WARM)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.IRON, SCBeesSpecies.COAL, 10)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Steel))
//                            .restrictTemperature(TemperatureType.HOT);
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.NICKEL, SCTaxa.GENUS_GT_METAL, SCTaxa.NICKEL, true,
//                        TextColor.fromRgb(0x8585AD))
//                .setBody(TextColor.fromRgb(0x8585AD))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.NICKEL), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.PLATINUM), 0.02F)
//                .setTemperature(TemperatureType.NORMAL)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.IRON, SCBeesSpecies.COPPER, 13)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Nickel));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.ZINC, SCTaxa.GENUS_GT_METAL, SCTaxa.ZINC, true,
//                        TextColor.fromRgb(0xF0DEF0))
//                .setBody(TextColor.fromRgb(0xF2E1F2))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.ZINC), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.GALLIUM), 0.05F)
//                .setTemperature(TemperatureType.NORMAL)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.IRON, SCBeesSpecies.TIN, 13)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Zinc));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.SILVER, SCTaxa.GENUS_GT_METAL, SCTaxa.SILVER, true,
//                        TextColor.fromRgb(0xC2C2D6))
//                .setBody(TextColor.fromRgb(0xCECEDE))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SILVER), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SULFUR), 0.05F)
//                .setTemperature(TemperatureType.COLD)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.LEAD, SCBeesSpecies.TIN, 10)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Silver));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.GOLD, SCTaxa.GENUS_GT_METAL, SCTaxa.GOLD, true,
//                        TextColor.fromRgb(0xEBC633))
//                .setBody(TextColor.fromRgb(0xEDCC47))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.GOLD), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.NICKEL), 0.05F)
//                .setTemperature(TemperatureType.WARM)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.LEAD, SCBeesSpecies.COPPER, 13)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Gold))
//                            .restrictTemperature(TemperatureType.HOT);
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.ARSENIC, SCTaxa.GENUS_GT_METAL, SCTaxa.ARSENIC, true,
//                        TextColor.fromRgb(0x736C52))
//                .setBody(TextColor.fromRgb(0x292412))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.ARSENIC), 0.15F)
//                .setTemperature(TemperatureType.WARM)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.ZINC, SCBeesSpecies.SILVER, 10)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Arsenic));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.SILICON, SCTaxa.GENUS_GT_METAL, SCTaxa.SILICON, false,
//                        TextColor.fromRgb(0xADA2A7))
//                .setBody(TextColor.fromRgb(0x736675))
//                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.HONEY), 0.3F)
//                .addSpecialty(ChemicalHelper.get(TagPrefix.dust, GTMaterials.Silicon), 0.3F)
//                .setTemperature(TemperatureType.WARM)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOW);
//                    iGenomeBuilder.set(BeeChromosomes.TERRITORY, ForestryAlleles.TERRITORY_LARGER);
//                    iGenomeBuilder.set(BeeChromosomes.TOLERATES_RAIN, ForestryAlleles.TRUE);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.IRON, ForestryBeeSpecies.IMPERIAL, 17);
//                });
//
//        // Rare Metals
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.ALUMINIUM, SCTaxa.GENUS_GT_RARE_METAL, SCTaxa.ALUMINIUM, true,
//                        TextColor.fromRgb(0xB8B8FF))
//                .setBody(TextColor.fromRgb(0xD6D6FF))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.ALUMINIUM), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.BAUXITE), 0.05F)
//                .setTemperature(TemperatureType.HOT)
//                .setHumidity(HumidityType.ARID)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.NICKEL, SCBeesSpecies.ZINC, 9)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Aluminium));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.TITANIUM, SCTaxa.GENUS_GT_RARE_METAL, SCTaxa.TITANIUM, true,
//                        TextColor.fromRgb(0xCC99FF))
//                .setBody(TextColor.fromRgb(0xDBD8FF))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.TITANIUM), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.ALMANDINE), 0.05F)
//                .setTemperature(TemperatureType.HOT)
//                .setHumidity(HumidityType.ARID)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.REDSTONE, SCBeesSpecies.ALUMINIUM, 5)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Titanium));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.CHROME, SCTaxa.GENUS_GT_RARE_METAL, SCTaxa.CHROME, true,
//                        TextColor.fromRgb(0xEBA1EB))
//                .setBody(TextColor.fromRgb(0xF2C3F2))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.CHROME), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.MAGNESIUM), 0.05F)
//                .setTemperature(TemperatureType.HOT)
//                .setHumidity(HumidityType.ARID)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.TITANIUM, SCBeesSpecies.RUBY, 5)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Chromium));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.MANGANESE, SCTaxa.GENUS_GT_RARE_METAL, SCTaxa.MANGANESE, true,
//                        TextColor.fromRgb(0xD5D5D5))
//                .setBody(TextColor.fromRgb(0xAAAAAA))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.MANGANESE), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.IRON), 0.05F)
//                .setTemperature(TemperatureType.HOT)
//                .setHumidity(HumidityType.ARID)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.TITANIUM, SCBeesSpecies.ALUMINIUM, 5)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Manganese));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.TUNGSTEN, SCTaxa.GENUS_GT_RARE_METAL, SCTaxa.TUNGSTEN, false,
//                        TextColor.fromRgb(0x5C5C8A))
//                .setBody(TextColor.fromRgb(0x7D7DA1))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.TUNGSTEN), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.MOLYBDENUM), 0.05F)
//                .setTemperature(TemperatureType.HOT)
//                .setHumidity(HumidityType.ARID)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(ForestryBeeSpecies.HEROIC, SCBeesSpecies.MANGANESE, 5)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Tungsten));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.PLATINUM, SCTaxa.GENUS_GT_RARE_METAL, SCTaxa.PLATINUM, false,
//                        TextColor.fromRgb(0xE6E6E6))
//                .setBody(TextColor.fromRgb(0xFFFFCC))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.PLATINUM), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.IRIDIUM), 0.05F)
//                .setTemperature(TemperatureType.HOT)
//                .setHumidity(HumidityType.ARID)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.DIAMOND, SCBeesSpecies.CHROME, 5)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Platinum));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.IRIDIUM, SCTaxa.GENUS_GT_RARE_METAL, SCTaxa.IRIDIUM, false,
//                        TextColor.fromRgb(0xDADADA))
//                .setBody(TextColor.fromRgb(0xD1D1E0))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.IRIDIUM), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.OSMIUM), 0.05F)
//                .setTemperature(TemperatureType.HELLISH)
//                .setHumidity(HumidityType.ARID)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.TUNGSTEN, SCBeesSpecies.PLATINUM, 5)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Iridium));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.OSMIUM, SCTaxa.GENUS_GT_RARE_METAL, SCTaxa.OSMIUM, false,
//                        TextColor.fromRgb(0x2B2BDA))
//                .setBody(TextColor.fromRgb(0x8B8B8B))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.OSMIUM), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.IRIDIUM), 0.05F)
//                .setTemperature(TemperatureType.COLD)
//                .setHumidity(HumidityType.ARID)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.TUNGSTEN, SCBeesSpecies.PLATINUM, 5)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Osmium));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.SALTY, SCTaxa.GENUS_GT_RARE_METAL, SCTaxa.SALTY, true,
//                        TextColor.fromRgb(0xF0C8C8))
//                .setBody(TextColor.fromRgb(0xFAFAFA))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SALT), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.LITHIUM), 0.05F)
//                .setTemperature(TemperatureType.WARM)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.CLAY, SCBeesSpecies.ALUMINIUM, 5)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Salt));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.LITHIUM, SCTaxa.GENUS_GT_RARE_METAL, SCTaxa.LITHIUM, false,
//                        TextColor.fromRgb(0xF0328C))
//                .setBody(TextColor.fromRgb(0xE1DCFF))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.LITHIUM), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SALT), 0.05F)
//                .setTemperature(TemperatureType.COLD)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.SALTY, SCBeesSpecies.ALUMINIUM, 5)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Lithium));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.ELECTROTINE, SCTaxa.GENUS_GT_RARE_METAL, SCTaxa.ELECTROTINE, false,
//                        TextColor.fromRgb(0x1E90FF))
//                .setBody(TextColor.fromRgb(0x3CB4C8))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.ELECTROTINE), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.REDSTONE), 0.05F)
//                .setTemperature(TemperatureType.HOT)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.REDSTONE, SCBeesSpecies.GOLD, 5)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Electrotine));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.SULFUR, SCTaxa.GENUS_GT_RARE_METAL, SCTaxa.SULFUR, false,
//                        TextColor.fromRgb(0x6F6F01))
//                .setBody(TextColor.fromRgb(0x8B8B8B))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SULFUR), 0.7F)
//                .setTemperature(TemperatureType.HOT)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_NORMAL);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.ASH, SCBeesSpecies.PEAT, 15)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Electrotine));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.INDIUM, SCTaxa.GENUS_GT_RARE_METAL, SCTaxa.INDIUM, false,
//                        TextColor.fromRgb(0xFFA9FF))
//                .setBody(TextColor.fromRgb(0x8F5D99))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.INDIUM), 0.05F)
//                .setTemperature(TemperatureType.HOT)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWEST);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.LEAD, SCBeesSpecies.OSMIUM, 1)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Indium))
//                            .restrictBiomeType(BiomeTags.IS_END);
//                });
//
//        // Industrial
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.ENERGY, SCTaxa.GENUS_GT_INDUSTRIAL, SCTaxa.ENERGY, false,
//                        TextColor.fromRgb(0xC11F1F))
//                .setBody(TextColor.fromRgb(0xEBB9B9))
//                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.HONEY), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.ENERGY), 0.15F)
//                .setTemperature(TemperatureType.WARM)
//                .setHumidity(HumidityType.NORMAL)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGER);
//                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryBeeEffects.IGNITION);
//                    iGenomeBuilder.set(BeeChromosomes.TEMPERATURE_TOLERANCE, ForestryAlleles.TOLERANCE_DOWN_2);
//                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryActivityTypes.NOCTURNAL);
//                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryFlowerTypes.NETHER);
//                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_AVERAGE);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(ForestryBeeSpecies.DEMONIC, ForestryBeeSpecies.FIENDISH, 10)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Redstone));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.LAPOTRON, SCTaxa.GENUS_GT_INDUSTRIAL, SCTaxa.LAPOTRON, false,
//                        TextColor.fromRgb(0xFFEBC4))
//                .setBody(TextColor.fromRgb(0xE36400))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.LAPIS), 0.2F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.ENERGY), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.LAPOTRON), 0.1F)
//                .setTemperature(TemperatureType.ICY)
//                .setHumidity(HumidityType.DAMP)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGER);
//                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryBeeEffects.IGNITION);
//                    iGenomeBuilder.set(BeeChromosomes.TEMPERATURE_TOLERANCE, ForestryAlleles.TOLERANCE_UP_1);
//                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryActivityTypes.NOCTURNAL);
//                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryFlowerTypes.SNOW);
//                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_AVERAGE);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.LAPIS, SCBeesSpecies.ENERGY, 6)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Lapis))
//                            .restrictTemperature(TemperatureType.ICY);
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.EXPLOSIVE, SCTaxa.GENUS_GT_INDUSTRIAL, SCTaxa.EXPLOSIVE, false,
//                        TextColor.fromRgb(0x7E270F))
//                .setBody(TextColor.fromRgb(0x747474))
//                .addProduct(GTBlocks.INDUSTRIAL_TNT.asStack(), 0.2F)
//                .setTemperature(TemperatureType.HELLISH)
//                .setHumidity(HumidityType.ARID)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWEST);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
//                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryBeeEffects.SNOWING);
//                    iGenomeBuilder.set(BeeChromosomes.TEMPERATURE_TOLERANCE, ForestryAlleles.TOLERANCE_NONE);
//                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryFlowerTypes.SNOW);
//                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_AVERAGE);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(ForestryBeeSpecies.AUSTERE, SCBeesSpecies.COAL, 4)
//                            .requireResource(Blocks.TNT.defaultBlockState());
//                });
//
//        // Alloy
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.REDALLOY, SCTaxa.GENUS_GT_ALLOY, SCTaxa.REDALLOY, false,
//                        TextColor.fromRgb(0xE60000))
//                .setBody(TextColor.fromRgb(0xB80000))
//                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.PARCHED), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.REDALLOY), 0.15F)
//                .setTemperature(TemperatureType.NORMAL)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTER);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.COPPER, SCBeesSpecies.REDSTONE, 10)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.RedAlloy));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.STAINLESSSTEEL, SCTaxa.GENUS_GT_ALLOY, SCTaxa.STAINLESSSTEEL, false,
//                        TextColor.fromRgb(0xC8C8DC))
//                .setBody(TextColor.fromRgb(0x778899))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.STEEL), 0.1F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.STAINLESSSTEEL), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.CHROME), 0.05F)
//                .setTemperature(TemperatureType.HOT)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_FAST);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
//                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryBeeEffects.IGNITION);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.CHROME, SCBeesSpecies.STEEL, 9)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.StainlessSteel));
//                });
//
//        // Radioactive
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.URANIUM, SCTaxa.GENUS_GT_RADIOACTIVE, SCTaxa.URANIUM, true,
//                        TextColor.fromRgb(0x19AF19))
//                .setBody(TextColor.fromRgb(0x169E16))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.URANIUM), 0.15F)
//                .setTemperature(TemperatureType.COLD)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWEST);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
//                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryBeeEffects.RADIOACTIVE);
//                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryActivityTypes.NOCTURNAL);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(ForestryBeeSpecies.AVENGING, SCBeesSpecies.PLATINUM, 2)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Uranium238));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.PLUTONIUM, SCTaxa.GENUS_GT_RADIOACTIVE, SCTaxa.PLUTONIUM, false,
//                        TextColor.fromRgb(0x570000))
//                .setBody(TextColor.fromRgb(0x240000))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.LEAD), 0.15F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.PLUTONIUM), 0.15F)
//                .setTemperature(TemperatureType.ICY)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWEST);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
//                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryBeeEffects.RADIOACTIVE);
//                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryActivityTypes.NOCTURNAL);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.URANIUM, SCBeesSpecies.EMERALD, 2)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Plutonium239));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.NAQUADAH, SCTaxa.GENUS_GT_RADIOACTIVE, SCTaxa.NAQUADAH, false,
//                        TextColor.fromRgb(0x003300))
//                .setBody(TextColor.fromRgb(0x002400))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.NAQUADAH), 0.15F)
//                .setTemperature(TemperatureType.ICY)
//                .setHumidity(HumidityType.ARID)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWEST);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
//                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryBeeEffects.RADIOACTIVE);
//                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryActivityTypes.NOCTURNAL);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.PLUTONIUM, SCBeesSpecies.IRIDIUM, 1)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Naquadah));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.NAQUADRIA, SCTaxa.GENUS_GT_RADIOACTIVE, SCTaxa.NAQUADRIA, false,
//                        TextColor.fromRgb(0x000000))
//                .setBody(TextColor.fromRgb(0x002400))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.SLAG), 0.3F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.NAQUADAH), 0.2F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.NAQUADRIA), 0.15F)
//                .setTemperature(TemperatureType.ICY)
//                .setHumidity(HumidityType.ARID)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWEST);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
//                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryBeeEffects.RADIOACTIVE);
//                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryActivityTypes.NOCTURNAL);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.PLUTONIUM, SCBeesSpecies.IRIDIUM, 1)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Naquadria));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.TRINIUM, SCTaxa.GENUS_GT_RADIOACTIVE, SCTaxa.TRINIUM, false,
//                        TextColor.fromRgb(0xB0E0E6))
//                .setBody(TextColor.fromRgb(0xC8C8D2))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.TRINIUM), 0.75F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.NAQUADAH), 0.1F)
//                .setTemperature(TemperatureType.COLD)
//                .setHumidity(HumidityType.NORMAL)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_FASTEST);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
//                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryBeeEffects.RADIOACTIVE);
//                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryActivityTypes.NOCTURNAL);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.IRIDIUM, SCBeesSpecies.NAQUADAH, 4)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Trinium));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.THORIUM, SCTaxa.GENUS_GT_RADIOACTIVE, SCTaxa.THORIUM, false,
//                        TextColor.fromRgb(0x005000))
//                .setBody(TextColor.fromRgb(0x001E00))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.THORIUM), 0.75F)
//                .setTemperature(TemperatureType.COLD)
//                .setHumidity(HumidityType.NORMAL)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_FASTEST);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
//                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryBeeEffects.RADIOACTIVE);
//                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryActivityTypes.NOCTURNAL);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.COAL, SCBeesSpecies.URANIUM, 2)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Thorium));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.LUTETIUM, SCTaxa.GENUS_GT_RADIOACTIVE, SCTaxa.LUTETIUM, false,
//                        TextColor.fromRgb(0x00AAFF))
//                .setBody(TextColor.fromRgb(0x0059FF))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.LUTETIUM), 0.15F)
//                .setTemperature(TemperatureType.NORMAL)
//                .setHumidity(HumidityType.NORMAL)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_FASTEST);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
//                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryBeeEffects.RADIOACTIVE);
//                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryActivityTypes.NOCTURNAL);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.THORIUM, ForestryBeeSpecies.IMPERIAL, 1)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Lutetium));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.AMERICIUM, SCTaxa.GENUS_GT_RADIOACTIVE, SCTaxa.AMERICIUM, false,
//                        TextColor.fromRgb(0x287869))
//                .setBody(TextColor.fromRgb(0x0C453A))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.AMERICIUM), 0.05F)
//                .setTemperature(TemperatureType.NORMAL)
//                .setHumidity(HumidityType.NORMAL)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_FASTEST);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
//                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryBeeEffects.RADIOACTIVE);
//                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryActivityTypes.NOCTURNAL);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.LUTETIUM, SCBeesSpecies.CHROME, 1)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Americium));
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.NEUTRONIUM, SCTaxa.GENUS_GT_RADIOACTIVE, SCTaxa.NEUTRONIUM, false,
//                        TextColor.fromRgb(0xFFF0F0))
//                .setBody(TextColor.fromRgb(0xFAFAFA))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.NEUTRONIUM), 0.0001F)
//                .setTemperature(TemperatureType.HELLISH)
//                .setHumidity(HumidityType.DAMP)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_FASTEST);
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
//                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryBeeEffects.RADIOACTIVE);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.NAQUADRIA, SCBeesSpecies.AMERICIUM, 1)
//                            .addMutationCondition(new SCMaterialMutationCondition(GTMaterials.Neutronium));
//                });
//
//        // Noble Gases
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.HELIUM, SCTaxa.GENUS_GT_NOBLE_GAS, SCTaxa.HELIUM, false,
//                        TextColor.fromRgb(0xFFA9FF))
//                .setBody(TextColor.fromRgb(0xC8B8B4))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.HELIUM), 0.35F)
//                .setTemperature(TemperatureType.ICY)
//                .setHumidity(HumidityType.NORMAL)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
//                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryActivityTypes.NOCTURNAL);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.STAINLESSSTEEL, ForestryBeeSpecies.INDUSTRIOUS, 10)
//                            .restrictTemperature(TemperatureType.ICY);
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.ARGON, SCTaxa.GENUS_GT_NOBLE_GAS, SCTaxa.ARGON, false,
//                        TextColor.fromRgb(0x89D9E1))
//                .setBody(TextColor.fromRgb(0xBDA5C2))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.ARGON), 0.35F)
//                .setTemperature(TemperatureType.ICY)
//                .setHumidity(HumidityType.NORMAL)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
//                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryActivityTypes.NOCTURNAL);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.HELIUM, ForestryBeeSpecies.IMPERIAL, 8)
//                            .restrictTemperature(TemperatureType.ICY);
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.NEON, SCTaxa.GENUS_GT_NOBLE_GAS, SCTaxa.NEON, false,
//                        TextColor.fromRgb(0xFFC826))
//                .setBody(TextColor.fromRgb(0xFF7200))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.NEON), 0.35F)
//                .setTemperature(TemperatureType.ICY)
//                .setHumidity(HumidityType.NORMAL)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
//                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryActivityTypes.NOCTURNAL);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.ARGON, SCBeesSpecies.IRON, 6)
//                            .restrictTemperature(TemperatureType.ICY);
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.KRYPTON, SCTaxa.GENUS_GT_NOBLE_GAS, SCTaxa.KRYPTON, false,
//                        TextColor.fromRgb(0x8A97B0))
//                .setBody(TextColor.fromRgb(0x160822))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.KRYPTON), 0.35F)
//                .setTemperature(TemperatureType.ICY)
//                .setHumidity(HumidityType.NORMAL)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
//                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryActivityTypes.NOCTURNAL);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.NEON, ForestryBeeSpecies.AVENGING, 4)
//                            .restrictTemperature(TemperatureType.ICY);
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.XENON, SCTaxa.GENUS_GT_NOBLE_GAS, SCTaxa.XENON, false,
//                        TextColor.fromRgb(0x8A97B0))
//                .setBody(TextColor.fromRgb(0x160822))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.XENON), 0.525F)
//                .setTemperature(TemperatureType.ICY)
//                .setHumidity(HumidityType.NORMAL)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
//                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryActivityTypes.NOCTURNAL);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.KRYPTON, ForestryBeeSpecies.EDENIC, 2)
//                            .restrictTemperature(TemperatureType.ICY);
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.OXYGEN, SCTaxa.GENUS_GT_NOBLE_GAS, SCTaxa.OXYGEN, false,
//                        TextColor.fromRgb(0xFFFFFF))
//                .setBody(TextColor.fromRgb(0x8F8FFF))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.OXYGEN), 0.45F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.HYDROGEN), 0.2F)
//                .setTemperature(TemperatureType.ICY)
//                .setHumidity(HumidityType.NORMAL)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
//                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryActivityTypes.NOCTURNAL);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.HELIUM, ForestryBeeSpecies.ENDED, 15)
//                            .restrictTemperature(TemperatureType.ICY);
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.HYDROGEN, SCTaxa.GENUS_GT_NOBLE_GAS, SCTaxa.HYDROGEN, false,
//                        TextColor.fromRgb(0xFFFFFF))
//                .setBody(TextColor.fromRgb(0xFF1493))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.HYDROGEN), 0.45F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.NITROGEN), 0.2F)
//                .setTemperature(TemperatureType.ICY)
//                .setHumidity(HumidityType.NORMAL)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
//                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryActivityTypes.NOCTURNAL);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.OXYGEN, ForestryBeeSpecies.INDUSTRIOUS, 15)
//                            .restrictTemperature(TemperatureType.ICY);
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.NITROGEN, SCTaxa.GENUS_GT_NOBLE_GAS, SCTaxa.NITROGEN, false,
//                        TextColor.fromRgb(0xFFC832))
//                .setBody(TextColor.fromRgb(0xA52A2A))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.NITROGEN), 0.45F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.FLUORINE), 0.2F)
//                .setTemperature(TemperatureType.ICY)
//                .setHumidity(HumidityType.NORMAL)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
//                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryActivityTypes.NOCTURNAL);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.OXYGEN, SCBeesSpecies.HYDROGEN, 15)
//                            .restrictTemperature(TemperatureType.ICY);
//                });
//
//        apicultureRegistration
//                .registerSpecies(SCBeesSpecies.FLUORINE, SCTaxa.GENUS_GT_NOBLE_GAS, SCTaxa.FLUORINE, false,
//                        TextColor.fromRgb(0x86AFF0))
//                .setBody(TextColor.fromRgb(0xFF6D00))
//                .addProduct(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.FLUORINE), 0.45F)
//                .addSpecialty(SCBeesApicultureItems.ST_BEES_COMB.stack(SCBeesEnumHoneyComb.OXYGEN), 0.2F)
//                .setTemperature(TemperatureType.ICY)
//                .setHumidity(HumidityType.NORMAL)
//                .setGlint(true)
//                .setGenome(iGenomeBuilder -> {
//                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
//                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryActivityTypes.NOCTURNAL);
//                })
//                .addMutations(iGenomeBuilder -> {
//                    iGenomeBuilder.add(SCBeesSpecies.NITROGEN, SCBeesSpecies.HYDROGEN, 15)
//                            .restrictTemperature(TemperatureType.ICY);
//                });
//    }
//}
