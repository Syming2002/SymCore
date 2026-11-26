package com.syming.symcore.common.compat.forestry.bee;

import forestry.apiculture.bees.EnumHoneyComb;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import forestry.api.client.plugin.IClientRegistration;
import forestry.api.plugin.IApicultureRegistration;
import forestry.api.plugin.IForestryPlugin;
import forestry.api.plugin.IGeneticRegistration;
import forestry.apiculture.features.ApicultureItems;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

import static com.syming.symcore.common.compat.forestry.bee.SCBeesModule.symcore;

public class SCBeesPlugin implements IForestryPlugin {

    @Override
    public void registerGenetics(IGeneticRegistration genetics) {
//        SCBeesTaxonomy.defineTaxa(genetics);
    }

    @Override
    public void registerApiculture(IApicultureRegistration apiculture) {
//        SCBeesDefinition.defineNewSTBees(apiculture);
    }

    @Override
    public void registerClient(Consumer<Consumer<IClientRegistration>> registrar) {}

    @Override
    public ResourceLocation id() {
        return symcore("core");
    }

    @Override
    public boolean shouldLoad() {
        return true;
    }

    private static Supplier<List<ItemStack>> getHoneyComb(SCBeesEnumHoneyComb enumHoneyComb) {
        return () -> List.of(SCBeesApicultureItems.ST_BEES_COMB.stack(enumHoneyComb));
    }

    private static Supplier<List<ItemStack>> getBeeDrop(SCBeesEnumBeeDrop enumBeeDrop) {
        return () -> List.of(SCBeesApicultureItems.ST_BEES_DROP.stack(enumBeeDrop));
    }

    private static Supplier<List<ItemStack>> getForestryComb(EnumHoneyComb enumHoneyComb) {
        return () -> List.of(ApicultureItems.BEE_COMBS.stack(enumHoneyComb));
    }
}
