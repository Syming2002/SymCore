package com.syming.symcore.common.compat.forestry.recipes;

import com.gregtechceu.gtceu.common.data.GTRecipeTypes;
import com.syming.symcore.common.compat.forestry.bee.SCBeesItemHoneyComb;
import forestry.api.apiculture.genetics.IBeeSpecies;
import forestry.api.core.IProduct;
import forestry.apiculture.features.ApicultureItems;
import forestry.apiculture.items.EnumHoneyComb;
import forestry.apiculture.items.EnumPollenCluster;
import forestry.apiculture.items.EnumPropolis;
import forestry.apiculture.items.ItemHoneyComb;
import forestry.core.features.CoreItems;
import forestry.core.utils.SpeciesUtil;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.function.Consumer;

public class CombRecipes {

    public static void initForestryCombRecipes(Consumer<FinishedRecipe> consumer) {

        ItemStack beesWax = CoreItems.BEESWAX.stack();
        ItemStack refractoryWax = CoreItems.REFRACTORY_WAX.stack();

        ItemStack honeyDrop = ApicultureItems.HONEY_DROP.stack();
        ItemStack honeyDew = ApicultureItems.HONEYDEW.stack();

        ItemStack propolis = ApicultureItems.PROPOLIS.stack(EnumPropolis.NORMAL);

        for (IBeeSpecies beeSpecies : SpeciesUtil.getAllBeeSpecies()) {
            for (IProduct product : beeSpecies.getProducts()) {
                for (IProduct speciality : beeSpecies.getSpecialties()) {
                    if (product.item() instanceof ItemHoneyComb || speciality.item() instanceof ItemHoneyComb) {
                        if (product.item() == ApicultureItems.BEE_COMBS.item(EnumHoneyComb.HONEY)) {
                            GTRecipeTypes.CENTRIFUGE_RECIPES.recipeBuilder(product.item().toString() + '_' + "recipe")
                                    .inputItems(product.item())
                                    .duration(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeTime())
                                    .EUt(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeEnergy())
                                    .chancedOutput(beesWax, 10000, 1000)
                                    .chancedOutput(honeyDrop, 9000, 1000)
                                    .save(consumer);
                        }

                        if (product.item() == ApicultureItems.BEE_COMBS.item(EnumHoneyComb.COCOA)) {
                            GTRecipeTypes.CENTRIFUGE_RECIPES.recipeBuilder(product.item().toString() + '_' + "recipe")
                                    .inputItems(product.item())
                                    .duration(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeTime())
                                    .EUt(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeEnergy())
                                    .chancedOutput(beesWax, 10000, 1000)
                                    .chancedOutput(new ItemStack(Items.COCOA_BEANS), 5000, 1000)
                                    .save(consumer);
                        }

                        if (product.item() == ApicultureItems.BEE_COMBS.item(EnumHoneyComb.SIMMERING)) {
                            GTRecipeTypes.CENTRIFUGE_RECIPES.recipeBuilder(product.item().toString() + '_' + "recipe")
                                    .inputItems(product.item())
                                    .duration(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeTime())
                                    .EUt(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeEnergy())
                                    .chancedOutput(refractoryWax, 10000, 1000)
                                    .chancedOutput(honeyDrop, 7000, 1000)
                                    .save(consumer);
                        }

                        if (product.item() == ApicultureItems.BEE_COMBS.item(EnumHoneyComb.STRINGY)) {
                            GTRecipeTypes.CENTRIFUGE_RECIPES.recipeBuilder(product.item().toString() + '_' + "recipe")
                                    .inputItems(product.item())
                                    .duration(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeTime())
                                    .EUt(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeEnergy())
                                    .chancedOutput(propolis, 10000, 1000)
                                    .chancedOutput(honeyDrop, 4000, 1000)
                                    .save(consumer);
                        }

                        if (product.item() == ApicultureItems.BEE_COMBS.item(EnumHoneyComb.DRIPPING)) {
                            GTRecipeTypes.CENTRIFUGE_RECIPES.recipeBuilder(product.item().toString() + '_' + "recipe")
                                    .inputItems(product.item())
                                    .duration(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeTime())
                                    .EUt(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeEnergy())
                                    .chancedOutput(honeyDew, 10000, 1000)
                                    .chancedOutput(honeyDrop, 4000, 1000)
                                    .save(consumer);
                        }

                        if (product.item() == ApicultureItems.BEE_COMBS.item(EnumHoneyComb.FROZEN)) {
                            GTRecipeTypes.CENTRIFUGE_RECIPES.recipeBuilder(product.item().toString() + '_' + "recipe")
                                    .inputItems(product.item())
                                    .duration(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeTime())
                                    .EUt(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeEnergy())
                                    .chancedOutput(beesWax, 8000, 1000)
                                    .chancedOutput(honeyDrop, 7000, 1000)
                                    .chancedOutput(new ItemStack(Items.SNOWBALL), 4000, 1000)
                                    .chancedOutput(ApicultureItems.POLLEN_CLUSTER.stack(EnumPollenCluster.CRYSTALLINE), 2000, 1000)
                                    .save(consumer);
                        }

                        if (product.item() == ApicultureItems.BEE_COMBS.item(EnumHoneyComb.SILKY)) {
                            GTRecipeTypes.CENTRIFUGE_RECIPES.recipeBuilder(product.item().toString() + '_' + "recipe")
                                    .inputItems(product.item())
                                    .duration(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeTime())
                                    .EUt(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeEnergy())
                                    .chancedOutput(honeyDrop, 10000, 1000)
                                    .chancedOutput(ApicultureItems.PROPOLIS.stack(EnumPropolis.SILKY), 8000, 1000)
                                    .save(consumer);
                        }

                        if (product.item() == ApicultureItems.BEE_COMBS.item(EnumHoneyComb.PARCHED)) {
                            GTRecipeTypes.CENTRIFUGE_RECIPES.recipeBuilder(product.item().toString() + '_' + "recipe")
                                    .inputItems(product.item())
                                    .duration(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeTime())
                                    .EUt(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeEnergy())
                                    .chancedOutput(beesWax, 10000, 1000)
                                    .chancedOutput(honeyDrop, 9000, 1000)
                                    .save(consumer);
                        }

                        if (product.item() == ApicultureItems.BEE_COMBS.item(EnumHoneyComb.MYSTERIOUS)) {
                            GTRecipeTypes.CENTRIFUGE_RECIPES.recipeBuilder(product.item().toString() + '_' + "recipe")
                                    .inputItems(product.item())
                                    .duration(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeTime())
                                    .EUt(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeEnergy())
                                    .chancedOutput(ApicultureItems.PROPOLIS.stack(EnumPropolis.PULSATING), 10000, 1000)
                                    .chancedOutput(honeyDrop, 4000, 1000)
                                    .save(consumer);
                        }

                        if (product.item() == ApicultureItems.BEE_COMBS.item(EnumHoneyComb.POWDERY)) {
                            GTRecipeTypes.CENTRIFUGE_RECIPES.recipeBuilder(product.item().toString() + '_' + "recipe")
                                    .inputItems(product.item())
                                    .duration(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeTime())
                                    .EUt(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeEnergy())
                                    .chancedOutput(beesWax, 2000, 1000)
                                    .chancedOutput(honeyDrop, 2000, 1000)
                                    .chancedOutput(new ItemStack(Items.GUNPOWDER), 9000, 1000)
                                    .save(consumer);
                        }

                        if (product.item() == ApicultureItems.BEE_COMBS.item(EnumHoneyComb.WHEATEN)) {
                            GTRecipeTypes.CENTRIFUGE_RECIPES.recipeBuilder(product.item().toString() + '_' + "recipe")
                                    .inputItems(product.item())
                                    .duration(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeTime())
                                    .EUt(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeEnergy())
                                    .chancedOutput(beesWax, 2000, 1000)
                                    .chancedOutput(honeyDrop, 2000, 1000)
                                    .chancedOutput(new ItemStack(Items.WHEAT), 8000, 1000)
                                    .save(consumer);
                        }

                        if (product.item() == ApicultureItems.BEE_COMBS.item(EnumHoneyComb.MOSSY)) {
                            GTRecipeTypes.CENTRIFUGE_RECIPES.recipeBuilder(product.item().toString() + '_' + "recipe")
                                    .inputItems(product.item())
                                    .duration(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeTime())
                                    .EUt(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeEnergy())
                                    .chancedOutput(beesWax, 10000, 1000)
                                    .chancedOutput(honeyDrop, 9000, 1000)
                                    .save(consumer);
                        }

                        if (product.item() == ApicultureItems.BEE_COMBS.item(EnumHoneyComb.KAOLIN)) {
                            GTRecipeTypes.CENTRIFUGE_RECIPES.recipeBuilder(product.item().toString() + '_' + "recipe")
                                    .inputItems(product.item())
                                    .duration(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeTime())
                                    .EUt(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeEnergy())
                                    .chancedOutput(new ItemStack(Items.CLAY_BALL), 10000, 1000)
                                    .chancedOutput(honeyDrop, 9000, 1000)
                                    .save(consumer);
                        }

                        if (product.item() == ApicultureItems.BEE_COMBS.item(EnumHoneyComb.MELLOW)) {
                            GTRecipeTypes.CENTRIFUGE_RECIPES.recipeBuilder(product.item().toString() + '_' + "recipe")
                                    .inputItems(product.item())
                                    .duration(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeTime())
                                    .EUt(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeEnergy())
                                    .chancedOutput(honeyDew, 6000, 1000)
                                    .chancedOutput(beesWax, 2000, 1000)
                                    .chancedOutput(new ItemStack(Items.QUARTZ), 3000, 1000)
                                    .save(consumer);
                        }

                        if (product.item() == ApicultureItems.BEE_COMBS.item(EnumHoneyComb.VINTAGE)) {
                            GTRecipeTypes.CENTRIFUGE_RECIPES.recipeBuilder(product.item().toString() + '_' + "recipe")
                                    .inputItems(product.item())
                                    .duration(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeTime())
                                    .EUt(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeEnergy())
                                    .chancedOutput(beesWax, 10000, 1000)
                                    .chancedOutput(honeyDew, 9000, 1000)
                                    .chancedOutput(CoreItems.AMBER.stack(), 5000, 1000)
                                    .save(consumer);
                        }

                        if (product.item() == ApicultureItems.BEE_COMBS.item(EnumHoneyComb.SCULKEN)) {
                            GTRecipeTypes.CENTRIFUGE_RECIPES.recipeBuilder(product.item().toString() + '_' + "recipe")
                                    .inputItems(product.item())
                                    .duration(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeTime())
                                    .EUt(SCBeesItemHoneyComb.VoltageComb.ULV.getCentrifugeEnergy())
                                    .chancedOutput(beesWax, 10000, 1000)
                                    .chancedOutput(ApicultureItems.EXPERIENCE_DROP.stack(), 9000, 1000)
                                    .chancedOutput(new ItemStack(Items.SCULK), 2000, 1000)
                                    .save(consumer);
                        }
                    }
                }
            }
        }
    }
}
