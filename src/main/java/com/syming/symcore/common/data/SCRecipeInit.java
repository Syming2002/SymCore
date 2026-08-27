package com.syming.symcore.common.data;

import com.gregtechceu.gtceu.api.recipe.ingredient.NBTPredicateIngredient;
import com.gregtechceu.gtceu.api.recipe.ingredient.nbtpredicate.NBTPredicate;
import com.gregtechceu.gtceu.api.recipe.ingredient.nbtpredicate.NBTPredicates;
import com.gregtechceu.gtceu.data.recipe.builder.GTRecipeBuilder;

import com.syming.symcore.common.compat.forestry.recipes.CombRecipes;
import forestry.api.apiculture.genetics.IBee;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.alleles.BeeChromosomes;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.world.item.ItemStack;

import forestry.api.apiculture.genetics.BeeLifeStage;
import forestry.api.apiculture.genetics.IBeeSpecies;
import forestry.api.core.IProduct;
import forestry.core.utils.SpeciesUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class SCRecipeInit {

    public static void init(Consumer<FinishedRecipe> consumer) {
        megaIndustrialApiaryMachine(consumer);
        CombRecipes.initForestryCombRecipes(consumer);
    }

    private static void megaIndustrialApiaryMachine(Consumer<FinishedRecipe> provider) {
        for (IBeeSpecies beeSpecies : SpeciesUtil.getAllBeeSpecies()) {
            IBee bee = beeSpecies.createIndividual();
            ItemStack queenStack = bee.createStack(BeeLifeStage.QUEEN);

            List<IProduct> products = beeSpecies.getProducts();

            List<IProduct> specialities = beeSpecies.getSpecialties();

            GTRecipeBuilder builder = SCRecipeTypes.MEGA_INDUSTRIAL_APIARY.recipeBuilder(getId(beeSpecies) + '_' + "recipe");

            IGenome genome = bee.getGenome();

            queenStack.getOrCreateTag().putString("beeSpecies", getId(beeSpecies));

            List<NBTPredicate> predicates = new ArrayList<>();

            // Get species tag for getting the colors of the bees in JEI recipes

            predicates.add(
                    NBTPredicates.eqString(
                            "beeSpecies",
                            getId(beeSpecies)
                    )
            );

            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.analyzed",
                            Boolean.toString(bee.isPristine())
                    )
            );

            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.health",
                            Integer.toString(bee.getHealth())
                    )
            );

            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.max_health",
                            Integer.toString(bee.getMaxHealth())
                    )
            );

            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.pristine",
                            Boolean.toString(bee.isPristine())
                    )
            );

            // Active Alleles NBT

            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:cave_dwelling.active",
                            "forestry:" + genome.getActiveAllele(BeeChromosomes.CAVE_DWELLING).value()
                    )
            );

            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:fertility.active",
                            "forestry:" + genome.getActiveAllele(BeeChromosomes.FERTILITY).value()
                    )
            );

            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:speed.active",
                            "forestry:" + genome.getActiveAllele(BeeChromosomes.SPEED).value()
                    )
            );

            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:temperature_tolerance.active",
                            "forestry:" + genome.getActiveAllele(BeeChromosomes.TEMPERATURE_TOLERANCE).value()
                    )
            );

            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:territory.active",
                            "forestry:" + genome.getActiveAllele(BeeChromosomes.TERRITORY).value()
                    )
            );

            // Species

            if (beeSpecies.id().toString().contains("forestry")) {
                predicates.add(
                        NBTPredicates.eqString(
                                "ForgeCaps.Parent.genome.forestry:bee_species.active",
                                "forestry:" + genome.getActiveAllele(BeeChromosomes.SPECIES).value().id().getPath()
                        )
                );
            }

            if (beeSpecies.id().toString().contains("mobees")) {

                predicates.add(
                        NBTPredicates.eqString(
                                "ForgeCaps.Parent.genome.forestry:bee_species.active",
                                "mobees:" + genome.getActiveAllele(BeeChromosomes.SPECIES).value().id().getPath()
                        )
                );
            }
            if (beeSpecies.id().toString().contains("symcore")) {
                predicates.add(
                        NBTPredicates.eqString(
                                "ForgeCaps.Parent.genome.forestry:bee_species.active",
                                "symcore:" + genome.getActiveAllele(BeeChromosomes.SPECIES).value().id().getPath()
                        )
                );
            }

            // Species

            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:lifespan.active",
                            "forestry:" + genome.getActiveAllele(BeeChromosomes.LIFESPAN).value()
                    )
            );
            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:bee_effect.active",
                            "forestry:" + genome.getActiveAllele(BeeChromosomes.EFFECT).value()
                    )
            );
            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:pollination.active",
                            "forestry:" + genome.getActiveAllele(BeeChromosomes.POLLINATION).value()
                    )
            );
            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:flower_type.active",
                            "forestry:" + genome.getActiveAllele(BeeChromosomes.FLOWER_TYPE).value()
                    )
            );
            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:tolerates_rain.active",
                            "forestry:" + genome.getActiveAllele(BeeChromosomes.TOLERATES_RAIN).value()
                    )
            );
            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:activity.active",
                            "forestry:" + genome.getActiveAllele(BeeChromosomes.ACTIVITY).value()
                    )
            );
            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:humidity_tolerance.active",
                            "forestry:" + genome.getActiveAllele(BeeChromosomes.HUMIDITY_TOLERANCE).value()
                    )
            );
            
            // Inactive Alleles NBT

            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:cave_dwelling.inactive",
                            "forestry:" + genome.getInactiveAllele(BeeChromosomes.CAVE_DWELLING).value()
                    )
            );

            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:fertility.inactive",
                            "forestry:" + genome.getInactiveAllele(BeeChromosomes.FERTILITY).value()
                    )
            );

            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:speed.inactive",
                            "forestry:" + genome.getInactiveAllele(BeeChromosomes.SPEED).value()
                    )
            );

            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:temperature_tolerance.inactive",
                            "forestry:" + genome.getInactiveAllele(BeeChromosomes.TEMPERATURE_TOLERANCE).value()
                    )
            );

            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:territory.inactive",
                            "forestry:" + genome.getInactiveAllele(BeeChromosomes.TERRITORY).value()
                    )
            );

            // Species

            if (beeSpecies.id().toString().contains("forestry")) {
                predicates.add(
                        NBTPredicates.eqString(
                                "ForgeCaps.Parent.genome.forestry:bee_species.inactive",
                                "forestry:" + genome.getInactiveAllele(BeeChromosomes.SPECIES).value().id().getPath()
                        )
                );
            }

            if (beeSpecies.id().toString().contains("mobees")) {

                predicates.add(
                        NBTPredicates.eqString(
                                "ForgeCaps.Parent.genome.forestry:bee_species.inactive",
                                "mobees:" + genome.getInactiveAllele(BeeChromosomes.SPECIES).value().id().getPath()
                        )
                );
            }
            if (beeSpecies.id().toString().contains("symcore")) {
                predicates.add(
                        NBTPredicates.eqString(
                                "ForgeCaps.Parent.genome.forestry:bee_species.inactive",
                                "symcore:" + genome.getInactiveAllele(BeeChromosomes.SPECIES).value().id().getPath()
                        )
                );
            }

            // Species

            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:lifespan.inactive",
                            "forestry:" + genome.getInactiveAllele(BeeChromosomes.LIFESPAN).value()
                    )
            );
            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:bee_effect.inactive",
                            "forestry:" + genome.getInactiveAllele(BeeChromosomes.EFFECT).value()
                    )
            );
            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:pollination.inactive",
                            "forestry:" + genome.getInactiveAllele(BeeChromosomes.POLLINATION).value()
                    )
            );
            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:flower_type.inactive",
                            "forestry:" + genome.getInactiveAllele(BeeChromosomes.FLOWER_TYPE).value()
                    )
            );
            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:tolerates_rain.inactive",
                            "forestry:" + genome.getInactiveAllele(BeeChromosomes.TOLERATES_RAIN).value()
                    )
            );
            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:activity.inactive",
                            "forestry:" + genome.getInactiveAllele(BeeChromosomes.ACTIVITY).value()
                    )
            );
            predicates.add(
                    NBTPredicates.eqString(
                            "ForgeCaps.Parent.genome.forestry:humidity_tolerance.inactive",
                            "forestry:" + genome.getInactiveAllele(BeeChromosomes.HUMIDITY_TOLERANCE).value()
                    )
            );
            
            System.out.println(predicates);

            NBTPredicate combined = NBTPredicates.any(predicates);

            builder.notConsumable(new NBTPredicateIngredient(queenStack, combined));

            for (IProduct product : products) {

                float finalChance = product.chance() * 10000;

                builder
                        .EUt(getEUtFromProducts(beeSpecies))
                        .chancedOutput(new ItemStack(product.item()), (int) finalChance, 1000)
                        .duration(getDurationFromProducts(beeSpecies));
            }

            for (IProduct speciality : specialities) {

                float finalChance = speciality.chance() * 10000;

                builder
                        .EUt(getEUtFromProducts(beeSpecies))
                        .chancedOutput(new ItemStack(speciality.item()), (int) finalChance, 1000)
                        .duration(getDurationFromProducts(beeSpecies));
            }
            builder.save(provider);
        }
    }

    private static String getId(IBeeSpecies beeSpecies) {
        return beeSpecies.id().getPath().toLowerCase();
    }

    private static long getEUtFromProducts(IBeeSpecies beeSpecies) {

        long totalEUt = 0;

        totalEUt += getProductEUt(beeSpecies);

        return totalEUt;
    }

    private static int getDurationFromProducts(IBeeSpecies beeSpecies) {

        List<IProduct> products = beeSpecies.getProducts();
        List<IProduct> specialities = beeSpecies.getSpecialties();

        float minChance = Float.MAX_VALUE;

        for (IProduct product : products) {
            float chance = product.chance();
            if (chance > 0 && chance < minChance) {
                minChance = chance;
            }
        }

        for (IProduct speciality : specialities) {
            float c = speciality.chance();
            if (c > 0 && c < minChance) {
                minChance = c;
            }
        }

        float chance = Math.max(0.0001F, Math.min(minChance, 1.0F));

        double rarity = -Math.log10(chance);

        int base = 200;

        int duration = (int) (base * (1.0 + rarity));

        return Math.max(20, duration);
    }

    private static long getProductEUt(IBeeSpecies beeSpecies) {
        List<IProduct> products = beeSpecies.getProducts();
        List<IProduct> specialities = beeSpecies.getSpecialties();

        float minChance = Float.MAX_VALUE;

        for (IProduct product : products) {
            float chance = product.chance();
            if (chance > 0 && chance < minChance) {
                minChance = chance;
            }
        }

        for (IProduct speciality : specialities) {
            float c = speciality.chance();
            if (c > 0 && c < minChance) {
                minChance = c;
            }
        }

        double rarity = -Math.log10(minChance);

        return (long) (500 * rarity * rarity);
    }
}
