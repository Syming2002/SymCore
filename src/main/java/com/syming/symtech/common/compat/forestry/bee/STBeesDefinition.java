package com.syming.symtech.common.compat.forestry.bee;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTItems;
import com.gregtechceu.gtceu.common.data.GTMaterials;

import com.syming.symtech.common.compat.forestry.STMaterialMutationCondition;
import com.syming.symtech.common.compat.forestry.STTaxa;
import net.minecraft.network.chat.TextColor;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import appeng.core.definitions.AEBlocks;
import forestry.api.apiculture.ForestryBeeSpecies;
import forestry.api.core.HumidityType;
import forestry.api.core.TemperatureType;
import forestry.api.genetics.alleles.BeeChromosomes;
import forestry.api.genetics.alleles.ForestryAlleles;
import forestry.api.plugin.IApicultureRegistration;
import forestry.apiculture.features.ApicultureItems;
import forestry.apiculture.items.EnumHoneyComb;
import forestry.core.features.CoreItems;

public class STBeesDefinition {

    public static void defineNewSTBees(IApicultureRegistration apicultureRegistration) {
        apicultureRegistration
                .registerSpecies(STBeesSpecies.CLAY, STTaxa.GENUS_GT_ORGANIC, STTaxa.CLAY, true,
                        TextColor.fromRgb(0xC8C8DA))
                .setBody(TextColor.fromRgb(0x0000FF))
                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.HONEY), 0.3F)
                .addProduct(new ItemStack(Items.CLAY_BALL), 0.15F)
                .setTemperature(TemperatureType.NORMAL)
                .setHumidity(HumidityType.DAMP)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_SLOWER);
                    iGenomeBuilder.set(BeeChromosomes.HUMIDITY_TOLERANCE, ForestryAlleles.TOLERANCE_NONE);
                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryAlleles.FLOWER_TYPE_VANILLA);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(ForestryBeeSpecies.INDUSTRIOUS, ForestryBeeSpecies.DILIGENT, 10)
                            .requireResource(Blocks.TERRACOTTA.defaultBlockState());
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.SLIMEBALL, STTaxa.GENUS_GT_ORGANIC, STTaxa.SLIMEBALL, true,
                        TextColor.fromRgb(0x4E9E55))
                .setBody(TextColor.fromRgb(0x00FF15))
                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.MOSSY), 0.3F)
                .addProduct(new ItemStack(Items.SLIME_BALL), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.STICKY), 0.05F)
                .addSpecialty(new ItemStack(Blocks.SLIME_BLOCK), 0.01F)
                .setTemperature(TemperatureType.NORMAL)
                .setHumidity(HumidityType.DAMP)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_SLOWER);
                    iGenomeBuilder.set(BeeChromosomes.HUMIDITY_TOLERANCE, ForestryAlleles.TOLERANCE_BOTH_1);
                    iGenomeBuilder.set(BeeChromosomes.TEMPERATURE_TOLERANCE, ForestryAlleles.TOLERANCE_BOTH_1);
                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryAlleles.FLOWER_TYPE_MUSHROOMS);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(ForestryBeeSpecies.MARSHY, STBeesSpecies.CLAY, 7)
                            .requireResource(Blocks.SLIME_BLOCK.defaultBlockState());
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.PEAT, STTaxa.GENUS_GT_ORGANIC, STTaxa.PEAT, true,
                        TextColor.fromRgb(0x906237))
                .setBody(TextColor.fromRgb(0x58300B))
                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.HONEY), 0.15F)
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.COAL), 0.15F)
                .addSpecialty(CoreItems.PEAT.stack(), 0.3F)
                .addSpecialty(CoreItems.MULCH.stack(), 0.05F)
                .setTemperature(TemperatureType.NORMAL)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTER);
                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_FASTER);
                    iGenomeBuilder.set(BeeChromosomes.HUMIDITY_TOLERANCE, ForestryAlleles.TOLERANCE_NONE);
                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryAlleles.FLOWER_TYPE_WHEAT);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(ForestryBeeSpecies.RURAL, STBeesSpecies.CLAY, 10);
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.STICKYRESIN, STTaxa.GENUS_GT_ORGANIC, STTaxa.STICKYRESIN, true,
                        TextColor.fromRgb(0x2E8F5B))
                .setBody(TextColor.fromRgb(0xDCC289))
                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.HONEY), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.STICKY), 0.15F)
                .addSpecialty(GTItems.STICKY_RESIN.asStack(), 0.15F)
                .setTemperature(TemperatureType.NORMAL)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_SLOWER);
                    iGenomeBuilder.set(BeeChromosomes.HUMIDITY_TOLERANCE, ForestryAlleles.TOLERANCE_NONE);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.SLIMEBALL, STBeesSpecies.PEAT, 15)
                            .requireResource(GTBlocks.RUBBER_LOG.getDefaultState());
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.COAL, STTaxa.GENUS_GT_ORGANIC, STTaxa.COAL, true,
                        TextColor.fromRgb(0x666666))
                .setBody(TextColor.fromRgb(0x525252))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.COAL), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.COKE), 0.15F)
                .setTemperature(TemperatureType.NORMAL)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWEST);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGER);
                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_FASTER);
                    iGenomeBuilder.set(BeeChromosomes.TEMPERATURE_TOLERANCE, ForestryAlleles.TOLERANCE_DOWN_2);
                    iGenomeBuilder.set(BeeChromosomes.HUMIDITY_TOLERANCE, ForestryAlleles.TOLERANCE_DOWN_1);
                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryAlleles.FLOWER_TYPE_CACTI);
                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryAlleles.EFFECT_CREEPER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(ForestryBeeSpecies.INDUSTRIOUS, STBeesSpecies.PEAT, 9)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Coal));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.OIL, STTaxa.GENUS_GT_ORGANIC, STTaxa.OIL, true,
                        TextColor.fromRgb(0x4C4C4C))
                .setBody(TextColor.fromRgb(0x333333))
                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.HONEY), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.OIL), 0.75F)
                .setTemperature(TemperatureType.NORMAL)
                .setHumidity(HumidityType.DAMP)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_NORMAL);
                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_SLOWER);
                    iGenomeBuilder.set(BeeChromosomes.TEMPERATURE_TOLERANCE, ForestryAlleles.TOLERANCE_NONE);
                    iGenomeBuilder.set(BeeChromosomes.HUMIDITY_TOLERANCE, ForestryAlleles.TOLERANCE_NONE);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.COAL, STBeesSpecies.STICKYRESIN, 4);
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.ASH, STTaxa.GENUS_GT_ORGANIC, STTaxa.ASH, true,
                        TextColor.fromRgb(0x1E1A18))
                .setBody(TextColor.fromRgb(0xC6C6C6))
                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.HONEY), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.ASH), 0.15F)
                .setTemperature(TemperatureType.HOT)
                .setHumidity(HumidityType.ARID)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_NORMAL);
                    iGenomeBuilder.set(BeeChromosomes.TERRITORY, ForestryAlleles.TERRITORY_LARGE);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTER);
                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_FASTER);
                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryAlleles.FLOWER_TYPE_WHEAT);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.COAL, STBeesSpecies.CLAY, 10)
                            .restrictTemperature(TemperatureType.HELLISH);
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.APATITE, STTaxa.GENUS_GT_ORGANIC, STTaxa.APATITE, true,
                        TextColor.fromRgb(0x7FCEF5))
                .setBody(TextColor.fromRgb(0x654525))
                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.HONEY), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.APATITE), 0.15F)
                .setTemperature(TemperatureType.WARM)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_FASTEST);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGER);
                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_FASTER);
                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryAlleles.FLOWER_TYPE_WHEAT);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.ASH, STBeesSpecies.COAL, 10)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Apatite));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.BIOMASS, STTaxa.GENUS_GT_ORGANIC, STTaxa.BIOMASS, true,
                        TextColor.fromRgb(0x21E118))
                .setBody(TextColor.fromRgb(0x17AF0E))
                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.MOSSY), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.BIOMASS), 0.15F)
                .setTemperature(TemperatureType.NORMAL)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_FASTEST);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_FASTER);
                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryAlleles.FLOWER_TYPE_WHEAT);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(ForestryBeeSpecies.INDUSTRIOUS, ForestryBeeSpecies.RURAL, 10)
                            .restrictBiomeType(BiomeTags.IS_FOREST);
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.FERTILIZER, STTaxa.GENUS_GT_ORGANIC, STTaxa.FERTILIZER, true,
                        TextColor.fromRgb(0x7FCEF5))
                .setBody(TextColor.fromRgb(0x654525))
                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.MOSSY), 0.15F)
                .addSpecialty(ChemicalHelper.get(TagPrefix.dustTiny, GTMaterials.Ash), 0.2F)
                .addSpecialty(ChemicalHelper.get(TagPrefix.dustTiny, GTMaterials.DarkAsh), 0.2F)
                .addSpecialty(GTItems.FERTILIZER.asStack(), 0.3F)
                .addSpecialty(CoreItems.FERTILIZER_COMPOUND.stack(), 0.3F)
                .setTemperature(TemperatureType.WARM)
                .setHumidity(HumidityType.DAMP)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_FASTEST);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGER);
                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_FASTER);
                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryAlleles.FLOWER_TYPE_WHEAT);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.ASH, STBeesSpecies.APATITE, 8);
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.PHOSPHORUS, STTaxa.GENUS_GT_ORGANIC, STTaxa.PHOSPHORUS, false,
                        TextColor.fromRgb(0xFFC826))
                .setBody(TextColor.fromRgb(0xC1C1F6))
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.PHOSPHORUS), 0.35F)
                .setTemperature(TemperatureType.HOT)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryAlleles.ACTIVITY_NOCTURNAL);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.APATITE, STBeesSpecies.ASH, 12)
                            .restrictTemperature(TemperatureType.HOT)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.TricalciumPhosphate));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.SANDWICH, STTaxa.GENUS_GT_ORGANIC, STTaxa.SANDWICH, true,
                        TextColor.fromRgb(0x32CD32))
                .setBody(TextColor.fromRgb(0xDAA520))
                .addSpecialty(new ItemStack(Items.COOKED_PORKCHOP), 0.05F)
                .addSpecialty(new ItemStack(Items.COOKED_BEEF), 0.15F)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOW);
                    iGenomeBuilder.set(BeeChromosomes.HUMIDITY_TOLERANCE, ForestryAlleles.TOLERANCE_BOTH_2);
                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryAlleles.EFFECT_FERTILE);
                    iGenomeBuilder.set(BeeChromosomes.TERRITORY, ForestryAlleles.TERRITORY_LARGE);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTER);
                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryAlleles.FLOWER_TYPE_WHEAT);
                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_FASTER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(ForestryBeeSpecies.AGRARIAN, ForestryBeeSpecies.IMPERIAL, 10);
                });

        // Gem
        apicultureRegistration
                .registerSpecies(STBeesSpecies.REDSTONE, STTaxa.GENUS_GT_GEM, STTaxa.REDSTONE, true,
                        TextColor.fromRgb(0x7D0F0F))
                .setBody(TextColor.fromRgb(0xD11919))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.STONE), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.REDSTONE), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.RAREEARTH), 0.15F)
                .setTemperature(TemperatureType.NORMAL)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(ForestryBeeSpecies.INDUSTRIOUS, ForestryBeeSpecies.DEMONIC, 10)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Redstone));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.LAPIS, STTaxa.GENUS_GT_GEM, STTaxa.LAPIS, true,
                        TextColor.fromRgb(0x1947D1))
                .setBody(TextColor.fromRgb(0x476CDA))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.STONE), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.LAPIS), 0.15F)
                .setTemperature(TemperatureType.NORMAL)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(ForestryBeeSpecies.DEMONIC, ForestryBeeSpecies.IMPERIAL, 10)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Lapis));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.CERTUS, STTaxa.GENUS_GT_GEM, STTaxa.CERTUS, true,
                        TextColor.fromRgb(0x57CFFB))
                .setBody(TextColor.fromRgb(0xBBEEFF))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.STONE), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.CERTUS), 0.15F)
                .setTemperature(TemperatureType.NORMAL)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(ForestryBeeSpecies.HERMITIC, STBeesSpecies.LAPIS, 10)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.CertusQuartz));
                });
        if (GTCEu.Mods.isAE2Loaded()) {
            apicultureRegistration
                    .registerSpecies(STBeesSpecies.FLUIX, STTaxa.GENUS_GT_GEM, STTaxa.FLUIX, true,
                            TextColor.fromRgb(0xA375FF))
                    .setBody(TextColor.fromRgb(0xB591FF))
                    .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.STONE), 0.3F)
                    .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.FLUIX), 0.15F)
                    .setTemperature(TemperatureType.NORMAL)
                    .setHumidity(HumidityType.NORMAL)
                    .setGenome(iGenomeBuilder -> {
                        iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                    })
                    .addMutations(iGenomeBuilder -> {
                        iGenomeBuilder.add(STBeesSpecies.REDSTONE, STBeesSpecies.LAPIS, 7)
                                .requireResource(AEBlocks.FLUIX_BLOCK.block().defaultBlockState());
                    });
        }

        apicultureRegistration
                .registerSpecies(STBeesSpecies.DIAMOND, STTaxa.GENUS_GT_GEM, STTaxa.DIAMOND, false,
                        TextColor.fromRgb(0xCCFFFF))
                .setBody(TextColor.fromRgb(0xA3CCCC))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.STONE), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.DIAMOND), 0.15F)
                .setTemperature(TemperatureType.HOT)
                .setHumidity(HumidityType.NORMAL)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.CERTUS, STBeesSpecies.COAL, 3)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Diamond));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.RUBY, STTaxa.GENUS_GT_GEM, STTaxa.RUBY, false,
                        TextColor.fromRgb(0xE6005C))
                .setBody(TextColor.fromRgb(0xCC0052))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.STONE), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.RUBY), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.REDSTONE), 0.05F)
                .setTemperature(TemperatureType.HOT)
                .setHumidity(HumidityType.DAMP)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.REDSTONE, STBeesSpecies.DIAMOND, 5)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Ruby));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.SAPPHIRE, STTaxa.GENUS_GT_GEM, STTaxa.SAPPHIRE, true,
                        TextColor.fromRgb(0x0033CC))
                .setBody(TextColor.fromRgb(0x00248F))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.STONE), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SAPPHIRE), 0.15F)
                .setTemperature(TemperatureType.NORMAL)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.CERTUS, STBeesSpecies.LAPIS, 5)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Sapphire));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.OLIVINE, STTaxa.GENUS_GT_GEM, STTaxa.OLIVINE, true,
                        TextColor.fromRgb(0x248F24))
                .setBody(TextColor.fromRgb(0xCCFFCC))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.STONE), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.OLIVINE), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.MAGNESIUM), 0.05F)
                .setTemperature(TemperatureType.NORMAL)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.CERTUS, ForestryBeeSpecies.ENDED, 5)
                            .restrictBiomeType(BiomeTags.IS_END);
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.EMERALD, STTaxa.GENUS_GT_GEM, STTaxa.EMERALD, false,
                        TextColor.fromRgb(0x248F24))
                .setBody(TextColor.fromRgb(0x2EB82E))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.STONE), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.EMERALD), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.ALUMINIUM), 0.05F)
                .setTemperature(TemperatureType.COLD)
                .setHumidity(HumidityType.NORMAL)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.OLIVINE, STBeesSpecies.DIAMOND, 4)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Emerald));
                });

        // Metals
        apicultureRegistration
                .registerSpecies(STBeesSpecies.COPPER, STTaxa.GENUS_GT_METAL, STTaxa.COPPER, true,
                        TextColor.fromRgb(0xFF6600))
                .setBody(TextColor.fromRgb(0xE65C00))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.COPPER), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.GOLD), 0.05F)
                .setTemperature(TemperatureType.NORMAL)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(ForestryBeeSpecies.MAJESTIC, STBeesSpecies.CLAY, 13)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Copper));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.TIN, STTaxa.GENUS_GT_METAL, STTaxa.TIN, true,
                        TextColor.fromRgb(0xD4D4D4))
                .setBody(TextColor.fromRgb(0xDDDDDD))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.TIN), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.ZINC), 0.05F)
                .setTemperature(TemperatureType.NORMAL)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.CLAY, ForestryBeeSpecies.DILIGENT, 13)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Tin));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.LEAD, STTaxa.GENUS_GT_METAL, STTaxa.LEAD, true,
                        TextColor.fromRgb(0x666699))
                .setBody(TextColor.fromRgb(0xA3A3CC))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.LEAD), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SULFUR), 0.05F)
                .setTemperature(TemperatureType.WARM)
                .setHumidity(HumidityType.DAMP)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.COAL, STBeesSpecies.COPPER, 13)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Lead));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.IRON, STTaxa.GENUS_GT_METAL, STTaxa.IRON, true,
                        TextColor.fromRgb(0xDA9147))
                .setBody(TextColor.fromRgb(0xDE9C59))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.IRON), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.TIN), 0.05F)
                .setTemperature(TemperatureType.NORMAL)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.TIN, STBeesSpecies.COPPER, 13)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Iron));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.STEEL, STTaxa.GENUS_GT_METAL, STTaxa.STEEL, true,
                        TextColor.fromRgb(0x808080))
                .setBody(TextColor.fromRgb(0x999999))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.STEEL), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.IRON), 0.05F)
                .setTemperature(TemperatureType.WARM)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.IRON, STBeesSpecies.COAL, 10)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Steel))
                            .restrictTemperature(TemperatureType.HOT);
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.NICKEL, STTaxa.GENUS_GT_METAL, STTaxa.NICKEL, true,
                        TextColor.fromRgb(0x8585AD))
                .setBody(TextColor.fromRgb(0x8585AD))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.NICKEL), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.PLATINUM), 0.02F)
                .setTemperature(TemperatureType.NORMAL)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.IRON, STBeesSpecies.COPPER, 13)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Nickel));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.ZINC, STTaxa.GENUS_GT_METAL, STTaxa.ZINC, true,
                        TextColor.fromRgb(0xF0DEF0))
                .setBody(TextColor.fromRgb(0xF2E1F2))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.ZINC), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.GALLIUM), 0.05F)
                .setTemperature(TemperatureType.NORMAL)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.IRON, STBeesSpecies.TIN, 13)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Zinc));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.SILVER, STTaxa.GENUS_GT_METAL, STTaxa.SILVER, true,
                        TextColor.fromRgb(0xC2C2D6))
                .setBody(TextColor.fromRgb(0xCECEDE))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SILVER), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SULFUR), 0.05F)
                .setTemperature(TemperatureType.COLD)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.LEAD, STBeesSpecies.TIN, 10)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Silver));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.GOLD, STTaxa.GENUS_GT_METAL, STTaxa.GOLD, true,
                        TextColor.fromRgb(0xEBC633))
                .setBody(TextColor.fromRgb(0xEDCC47))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.GOLD), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.NICKEL), 0.05F)
                .setTemperature(TemperatureType.WARM)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.LEAD, STBeesSpecies.COPPER, 13)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Gold))
                            .restrictTemperature(TemperatureType.HOT);
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.ARSENIC, STTaxa.GENUS_GT_METAL, STTaxa.ARSENIC, true,
                        TextColor.fromRgb(0x736C52))
                .setBody(TextColor.fromRgb(0x292412))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.ARSENIC), 0.15F)
                .setTemperature(TemperatureType.WARM)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.ZINC, STBeesSpecies.SILVER, 10)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Arsenic));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.SILICON, STTaxa.GENUS_GT_METAL, STTaxa.SILICON, false,
                        TextColor.fromRgb(0xADA2A7))
                .setBody(TextColor.fromRgb(0x736675))
                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.HONEY), 0.3F)
                .addSpecialty(ChemicalHelper.get(TagPrefix.dust, GTMaterials.Silicon), 0.3F)
                .setTemperature(TemperatureType.WARM)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOW);
                    iGenomeBuilder.set(BeeChromosomes.TERRITORY, ForestryAlleles.TERRITORY_LARGER);
                    iGenomeBuilder.set(BeeChromosomes.TOLERATES_RAIN, ForestryAlleles.TRUE);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.IRON, ForestryBeeSpecies.IMPERIAL, 17);
                });

        // Rare Metals
        apicultureRegistration
                .registerSpecies(STBeesSpecies.ALUMINIUM, STTaxa.GENUS_GT_RARE_METAL, STTaxa.ALUMINIUM, true,
                        TextColor.fromRgb(0xB8B8FF))
                .setBody(TextColor.fromRgb(0xD6D6FF))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.ALUMINIUM), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.BAUXITE), 0.05F)
                .setTemperature(TemperatureType.HOT)
                .setHumidity(HumidityType.ARID)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.NICKEL, STBeesSpecies.ZINC, 9)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Aluminium));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.TITANIUM, STTaxa.GENUS_GT_RARE_METAL, STTaxa.TITANIUM, true,
                        TextColor.fromRgb(0xCC99FF))
                .setBody(TextColor.fromRgb(0xDBD8FF))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.TITANIUM), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.ALMANDINE), 0.05F)
                .setTemperature(TemperatureType.HOT)
                .setHumidity(HumidityType.ARID)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.REDSTONE, STBeesSpecies.ALUMINIUM, 5)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Titanium));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.CHROME, STTaxa.GENUS_GT_RARE_METAL, STTaxa.CHROME, true,
                        TextColor.fromRgb(0xEBA1EB))
                .setBody(TextColor.fromRgb(0xF2C3F2))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.CHROME), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.MAGNESIUM), 0.05F)
                .setTemperature(TemperatureType.HOT)
                .setHumidity(HumidityType.ARID)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.TITANIUM, STBeesSpecies.RUBY, 5)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Chromium));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.MANGANESE, STTaxa.GENUS_GT_RARE_METAL, STTaxa.MANGANESE, true,
                        TextColor.fromRgb(0xD5D5D5))
                .setBody(TextColor.fromRgb(0xAAAAAA))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.MANGANESE), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.IRON), 0.05F)
                .setTemperature(TemperatureType.HOT)
                .setHumidity(HumidityType.ARID)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.TITANIUM, STBeesSpecies.ALUMINIUM, 5)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Manganese));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.TUNGSTEN, STTaxa.GENUS_GT_RARE_METAL, STTaxa.TUNGSTEN, false,
                        TextColor.fromRgb(0x5C5C8A))
                .setBody(TextColor.fromRgb(0x7D7DA1))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.TUNGSTEN), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.MOLYBDENUM), 0.05F)
                .setTemperature(TemperatureType.HOT)
                .setHumidity(HumidityType.ARID)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(ForestryBeeSpecies.HEROIC, STBeesSpecies.MANGANESE, 5)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Tungsten));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.PLATINUM, STTaxa.GENUS_GT_RARE_METAL, STTaxa.PLATINUM, false,
                        TextColor.fromRgb(0xE6E6E6))
                .setBody(TextColor.fromRgb(0xFFFFCC))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.PLATINUM), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.IRIDIUM), 0.05F)
                .setTemperature(TemperatureType.HOT)
                .setHumidity(HumidityType.ARID)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.DIAMOND, STBeesSpecies.CHROME, 5)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Platinum));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.IRIDIUM, STTaxa.GENUS_GT_RARE_METAL, STTaxa.IRIDIUM, false,
                        TextColor.fromRgb(0xDADADA))
                .setBody(TextColor.fromRgb(0xD1D1E0))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.IRIDIUM), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.OSMIUM), 0.05F)
                .setTemperature(TemperatureType.HELLISH)
                .setHumidity(HumidityType.ARID)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.TUNGSTEN, STBeesSpecies.PLATINUM, 5)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Iridium));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.OSMIUM, STTaxa.GENUS_GT_RARE_METAL, STTaxa.OSMIUM, false,
                        TextColor.fromRgb(0x2B2BDA))
                .setBody(TextColor.fromRgb(0x8B8B8B))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.OSMIUM), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.IRIDIUM), 0.05F)
                .setTemperature(TemperatureType.COLD)
                .setHumidity(HumidityType.ARID)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.TUNGSTEN, STBeesSpecies.PLATINUM, 5)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Osmium));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.SALTY, STTaxa.GENUS_GT_RARE_METAL, STTaxa.SALTY, true,
                        TextColor.fromRgb(0xF0C8C8))
                .setBody(TextColor.fromRgb(0xFAFAFA))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SALT), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.LITHIUM), 0.05F)
                .setTemperature(TemperatureType.WARM)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.CLAY, STBeesSpecies.ALUMINIUM, 5)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Salt));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.LITHIUM, STTaxa.GENUS_GT_RARE_METAL, STTaxa.LITHIUM, false,
                        TextColor.fromRgb(0xF0328C))
                .setBody(TextColor.fromRgb(0xE1DCFF))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.LITHIUM), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SALT), 0.05F)
                .setTemperature(TemperatureType.COLD)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.SALTY, STBeesSpecies.ALUMINIUM, 5)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Lithium));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.ELECTROTINE, STTaxa.GENUS_GT_RARE_METAL, STTaxa.ELECTROTINE, false,
                        TextColor.fromRgb(0x1E90FF))
                .setBody(TextColor.fromRgb(0x3CB4C8))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.ELECTROTINE), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.REDSTONE), 0.05F)
                .setTemperature(TemperatureType.HOT)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.REDSTONE, STBeesSpecies.GOLD, 5)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Electrotine));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.SULFUR, STTaxa.GENUS_GT_RARE_METAL, STTaxa.SULFUR, false,
                        TextColor.fromRgb(0x6F6F01))
                .setBody(TextColor.fromRgb(0x8B8B8B))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SULFUR), 0.7F)
                .setTemperature(TemperatureType.HOT)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_NORMAL);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.ASH, STBeesSpecies.PEAT, 15)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Electrotine));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.INDIUM, STTaxa.GENUS_GT_RARE_METAL, STTaxa.INDIUM, false,
                        TextColor.fromRgb(0xFFA9FF))
                .setBody(TextColor.fromRgb(0x8F5D99))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.INDIUM), 0.05F)
                .setTemperature(TemperatureType.HOT)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWEST);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.LEAD, STBeesSpecies.OSMIUM, 1)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Indium))
                            .restrictBiomeType(BiomeTags.IS_END);
                });

        // Industrial

        apicultureRegistration
                .registerSpecies(STBeesSpecies.ENERGY, STTaxa.GENUS_GT_INDUSTRIAL, STTaxa.ENERGY, false,
                        TextColor.fromRgb(0xC11F1F))
                .setBody(TextColor.fromRgb(0xEBB9B9))
                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.HONEY), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.ENERGY), 0.15F)
                .setTemperature(TemperatureType.WARM)
                .setHumidity(HumidityType.NORMAL)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGER);
                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryAlleles.EFFECT_IGNITION);
                    iGenomeBuilder.set(BeeChromosomes.TEMPERATURE_TOLERANCE, ForestryAlleles.TOLERANCE_DOWN_2);
                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryAlleles.ACTIVITY_NOCTURNAL);
                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryAlleles.FLOWER_TYPE_NETHER);
                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_AVERAGE);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(ForestryBeeSpecies.DEMONIC, ForestryBeeSpecies.FIENDISH, 10)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Redstone));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.LAPOTRON, STTaxa.GENUS_GT_INDUSTRIAL, STTaxa.LAPOTRON, false,
                        TextColor.fromRgb(0xFFEBC4))
                .setBody(TextColor.fromRgb(0xE36400))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.LAPIS), 0.2F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.ENERGY), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.LAPOTRON), 0.1F)
                .setTemperature(TemperatureType.ICY)
                .setHumidity(HumidityType.DAMP)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGER);
                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryAlleles.EFFECT_IGNITION);
                    iGenomeBuilder.set(BeeChromosomes.TEMPERATURE_TOLERANCE, ForestryAlleles.TOLERANCE_UP_1);
                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryAlleles.ACTIVITY_NOCTURNAL);
                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryAlleles.FLOWER_TYPE_SNOW);
                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_AVERAGE);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.LAPIS, STBeesSpecies.ENERGY, 6)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Lapis))
                            .restrictTemperature(TemperatureType.ICY);
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.EXPLOSIVE, STTaxa.GENUS_GT_INDUSTRIAL, STTaxa.EXPLOSIVE, false,
                        TextColor.fromRgb(0x7E270F))
                .setBody(TextColor.fromRgb(0x747474))
                .addProduct(GTBlocks.INDUSTRIAL_TNT.asStack(), 0.2F)
                .setTemperature(TemperatureType.HELLISH)
                .setHumidity(HumidityType.ARID)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWEST);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryAlleles.EFFECT_SNOWING);
                    iGenomeBuilder.set(BeeChromosomes.TEMPERATURE_TOLERANCE, ForestryAlleles.TOLERANCE_NONE);
                    iGenomeBuilder.set(BeeChromosomes.FLOWER_TYPE, ForestryAlleles.FLOWER_TYPE_SNOW);
                    iGenomeBuilder.set(BeeChromosomes.POLLINATION, ForestryAlleles.POLLINATION_AVERAGE);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(ForestryBeeSpecies.AUSTERE, STBeesSpecies.COAL, 4)
                            .requireResource(Blocks.TNT.defaultBlockState());
                });

        // Alloy
        apicultureRegistration
                .registerSpecies(STBeesSpecies.REDALLOY, STTaxa.GENUS_GT_ALLOY, STTaxa.REDALLOY, false,
                        TextColor.fromRgb(0xE60000))
                .setBody(TextColor.fromRgb(0xB80000))
                .addProduct(ApicultureItems.BEE_COMBS.stack(EnumHoneyComb.PARCHED), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.REDALLOY), 0.15F)
                .setTemperature(TemperatureType.NORMAL)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWER);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTER);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.COPPER, STBeesSpecies.REDSTONE, 10)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.RedAlloy));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.STAINLESSSTEEL, STTaxa.GENUS_GT_ALLOY, STTaxa.STAINLESSSTEEL, false,
                        TextColor.fromRgb(0xC8C8DC))
                .setBody(TextColor.fromRgb(0x778899))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.STEEL), 0.1F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.STAINLESSSTEEL), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.CHROME), 0.05F)
                .setTemperature(TemperatureType.HOT)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_FAST);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryAlleles.EFFECT_IGNITION);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.CHROME, STBeesSpecies.STEEL, 9)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.StainlessSteel));
                });

        // Radioactive
        apicultureRegistration
                .registerSpecies(STBeesSpecies.URANIUM, STTaxa.GENUS_GT_RADIOACTIVE, STTaxa.URANIUM, true,
                        TextColor.fromRgb(0x19AF19))
                .setBody(TextColor.fromRgb(0x169E16))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.URANIUM), 0.15F)
                .setTemperature(TemperatureType.COLD)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWEST);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryAlleles.EFFECT_RADIOACTIVE);
                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryAlleles.ACTIVITY_NOCTURNAL);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(ForestryBeeSpecies.AVENGING, STBeesSpecies.PLATINUM, 2)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Uranium238));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.PLUTONIUM, STTaxa.GENUS_GT_RADIOACTIVE, STTaxa.PLUTONIUM, false,
                        TextColor.fromRgb(0x570000))
                .setBody(TextColor.fromRgb(0x240000))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.LEAD), 0.15F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.PLUTONIUM), 0.15F)
                .setTemperature(TemperatureType.ICY)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWEST);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryAlleles.EFFECT_RADIOACTIVE);
                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryAlleles.ACTIVITY_NOCTURNAL);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.URANIUM, STBeesSpecies.EMERALD, 2)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Plutonium239));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.NAQUADAH, STTaxa.GENUS_GT_RADIOACTIVE, STTaxa.NAQUADAH, false,
                        TextColor.fromRgb(0x003300))
                .setBody(TextColor.fromRgb(0x002400))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.NAQUADAH), 0.15F)
                .setTemperature(TemperatureType.ICY)
                .setHumidity(HumidityType.ARID)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWEST);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryAlleles.EFFECT_RADIOACTIVE);
                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryAlleles.ACTIVITY_NOCTURNAL);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.PLUTONIUM, STBeesSpecies.IRIDIUM, 1)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Naquadah));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.NAQUADRIA, STTaxa.GENUS_GT_RADIOACTIVE, STTaxa.NAQUADRIA, false,
                        TextColor.fromRgb(0x000000))
                .setBody(TextColor.fromRgb(0x002400))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.SLAG), 0.3F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.NAQUADAH), 0.2F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.NAQUADRIA), 0.15F)
                .setTemperature(TemperatureType.ICY)
                .setHumidity(HumidityType.ARID)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_SLOWEST);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryAlleles.EFFECT_RADIOACTIVE);
                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryAlleles.ACTIVITY_NOCTURNAL);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.PLUTONIUM, STBeesSpecies.IRIDIUM, 1)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Naquadria));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.TRINIUM, STTaxa.GENUS_GT_RADIOACTIVE, STTaxa.TRINIUM, false,
                        TextColor.fromRgb(0xB0E0E6))
                .setBody(TextColor.fromRgb(0xC8C8D2))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.TRINIUM), 0.75F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.NAQUADAH), 0.1F)
                .setTemperature(TemperatureType.COLD)
                .setHumidity(HumidityType.NORMAL)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_FASTEST);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryAlleles.EFFECT_RADIOACTIVE);
                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryAlleles.ACTIVITY_NOCTURNAL);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.IRIDIUM, STBeesSpecies.NAQUADAH, 4)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Trinium));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.THORIUM, STTaxa.GENUS_GT_RADIOACTIVE, STTaxa.THORIUM, false,
                        TextColor.fromRgb(0x005000))
                .setBody(TextColor.fromRgb(0x001E00))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.THORIUM), 0.75F)
                .setTemperature(TemperatureType.COLD)
                .setHumidity(HumidityType.NORMAL)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_FASTEST);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryAlleles.EFFECT_RADIOACTIVE);
                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryAlleles.ACTIVITY_NOCTURNAL);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.COAL, STBeesSpecies.URANIUM, 2)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Thorium));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.LUTETIUM, STTaxa.GENUS_GT_RADIOACTIVE, STTaxa.LUTETIUM, false,
                        TextColor.fromRgb(0x00AAFF))
                .setBody(TextColor.fromRgb(0x0059FF))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.LUTETIUM), 0.15F)
                .setTemperature(TemperatureType.NORMAL)
                .setHumidity(HumidityType.NORMAL)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_FASTEST);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryAlleles.EFFECT_RADIOACTIVE);
                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryAlleles.ACTIVITY_NOCTURNAL);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.THORIUM, ForestryBeeSpecies.IMPERIAL, 1)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Lutetium));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.AMERICIUM, STTaxa.GENUS_GT_RADIOACTIVE, STTaxa.AMERICIUM, false,
                        TextColor.fromRgb(0x287869))
                .setBody(TextColor.fromRgb(0x0C453A))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.AMERICIUM), 0.05F)
                .setTemperature(TemperatureType.NORMAL)
                .setHumidity(HumidityType.NORMAL)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_FASTEST);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryAlleles.EFFECT_RADIOACTIVE);
                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryAlleles.ACTIVITY_NOCTURNAL);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.LUTETIUM, STBeesSpecies.CHROME, 1)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Americium));
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.NEUTRONIUM, STTaxa.GENUS_GT_RADIOACTIVE, STTaxa.NEUTRONIUM, false,
                        TextColor.fromRgb(0xFFF0F0))
                .setBody(TextColor.fromRgb(0xFAFAFA))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.NEUTRONIUM), 0.0001F)
                .setTemperature(TemperatureType.HELLISH)
                .setHumidity(HumidityType.DAMP)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.SPEED, ForestryAlleles.SPEED_FASTEST);
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_LONGEST);
                    iGenomeBuilder.set(BeeChromosomes.EFFECT, ForestryAlleles.EFFECT_RADIOACTIVE);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.NAQUADRIA, STBeesSpecies.AMERICIUM, 1)
                            .addMutationCondition(new STMaterialMutationCondition(GTMaterials.Neutronium));
                });

        // Noble Gases

        apicultureRegistration
                .registerSpecies(STBeesSpecies.HELIUM, STTaxa.GENUS_GT_NOBLE_GAS, STTaxa.HELIUM, false,
                        TextColor.fromRgb(0xFFA9FF))
                .setBody(TextColor.fromRgb(0xC8B8B4))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.HELIUM), 0.35F)
                .setTemperature(TemperatureType.ICY)
                .setHumidity(HumidityType.NORMAL)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryAlleles.ACTIVITY_NOCTURNAL);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.STAINLESSSTEEL, ForestryBeeSpecies.INDUSTRIOUS, 10)
                            .restrictTemperature(TemperatureType.ICY);
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.ARGON, STTaxa.GENUS_GT_NOBLE_GAS, STTaxa.ARGON, false,
                        TextColor.fromRgb(0x89D9E1))
                .setBody(TextColor.fromRgb(0xBDA5C2))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.ARGON), 0.35F)
                .setTemperature(TemperatureType.ICY)
                .setHumidity(HumidityType.NORMAL)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryAlleles.ACTIVITY_NOCTURNAL);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.HELIUM, ForestryBeeSpecies.IMPERIAL, 8)
                            .restrictTemperature(TemperatureType.ICY);
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.NEON, STTaxa.GENUS_GT_NOBLE_GAS, STTaxa.NEON, false,
                        TextColor.fromRgb(0xFFC826))
                .setBody(TextColor.fromRgb(0xFF7200))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.NEON), 0.35F)
                .setTemperature(TemperatureType.ICY)
                .setHumidity(HumidityType.NORMAL)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryAlleles.ACTIVITY_NOCTURNAL);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.ARGON, STBeesSpecies.IRON, 6)
                            .restrictTemperature(TemperatureType.ICY);
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.KRYPTON, STTaxa.GENUS_GT_NOBLE_GAS, STTaxa.KRYPTON, false,
                        TextColor.fromRgb(0x8A97B0))
                .setBody(TextColor.fromRgb(0x160822))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.KRYPTON), 0.35F)
                .setTemperature(TemperatureType.ICY)
                .setHumidity(HumidityType.NORMAL)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryAlleles.ACTIVITY_NOCTURNAL);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.NEON, ForestryBeeSpecies.AVENGING, 4)
                            .restrictTemperature(TemperatureType.ICY);
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.XENON, STTaxa.GENUS_GT_NOBLE_GAS, STTaxa.XENON, false,
                        TextColor.fromRgb(0x8A97B0))
                .setBody(TextColor.fromRgb(0x160822))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.XENON), 0.525F)
                .setTemperature(TemperatureType.ICY)
                .setHumidity(HumidityType.NORMAL)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryAlleles.ACTIVITY_NOCTURNAL);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.KRYPTON, ForestryBeeSpecies.EDENIC, 2)
                            .restrictTemperature(TemperatureType.ICY);
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.OXYGEN, STTaxa.GENUS_GT_NOBLE_GAS, STTaxa.OXYGEN, false,
                        TextColor.fromRgb(0xFFFFFF))
                .setBody(TextColor.fromRgb(0x8F8FFF))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.OXYGEN), 0.45F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.HYDROGEN), 0.2F)
                .setTemperature(TemperatureType.ICY)
                .setHumidity(HumidityType.NORMAL)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryAlleles.ACTIVITY_NOCTURNAL);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.HELIUM, ForestryBeeSpecies.ENDED, 15)
                            .restrictTemperature(TemperatureType.ICY);
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.HYDROGEN, STTaxa.GENUS_GT_NOBLE_GAS, STTaxa.HYDROGEN, false,
                        TextColor.fromRgb(0xFFFFFF))
                .setBody(TextColor.fromRgb(0xFF1493))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.HYDROGEN), 0.45F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.NITROGEN), 0.2F)
                .setTemperature(TemperatureType.ICY)
                .setHumidity(HumidityType.NORMAL)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryAlleles.ACTIVITY_NOCTURNAL);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.OXYGEN, ForestryBeeSpecies.INDUSTRIOUS, 15)
                            .restrictTemperature(TemperatureType.ICY);
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.NITROGEN, STTaxa.GENUS_GT_NOBLE_GAS, STTaxa.NITROGEN, false,
                        TextColor.fromRgb(0xFFC832))
                .setBody(TextColor.fromRgb(0xA52A2A))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.NITROGEN), 0.45F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.FLUORINE), 0.2F)
                .setTemperature(TemperatureType.ICY)
                .setHumidity(HumidityType.NORMAL)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryAlleles.ACTIVITY_NOCTURNAL);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.OXYGEN, STBeesSpecies.HYDROGEN, 15)
                            .restrictTemperature(TemperatureType.ICY);
                });

        apicultureRegistration
                .registerSpecies(STBeesSpecies.FLUORINE, STTaxa.GENUS_GT_NOBLE_GAS, STTaxa.FLUORINE, false,
                        TextColor.fromRgb(0x86AFF0))
                .setBody(TextColor.fromRgb(0xFF6D00))
                .addProduct(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.FLUORINE), 0.45F)
                .addSpecialty(STBeesApicultureItems.ST_BEES_COMB.stack(STBeesEnumHoneyComb.OXYGEN), 0.2F)
                .setTemperature(TemperatureType.ICY)
                .setHumidity(HumidityType.NORMAL)
                .setGlint(true)
                .setGenome(iGenomeBuilder -> {
                    iGenomeBuilder.set(BeeChromosomes.LIFESPAN, ForestryAlleles.LIFESPAN_SHORTEST);
                    iGenomeBuilder.set(BeeChromosomes.ACTIVITY, ForestryAlleles.ACTIVITY_NOCTURNAL);
                })
                .addMutations(iGenomeBuilder -> {
                    iGenomeBuilder.add(STBeesSpecies.NITROGEN, STBeesSpecies.HYDROGEN, 15)
                            .restrictTemperature(TemperatureType.ICY);
                });
    }
}
