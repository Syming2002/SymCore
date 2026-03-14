package com.syming.symtech.common.compat.forestry.bee;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import forestry.api.client.plugin.IClientRegistration;
import forestry.api.plugin.IApicultureRegistration;
import forestry.api.plugin.IForestryPlugin;
import forestry.api.plugin.IGeneticRegistration;
import forestry.apiculture.features.ApicultureItems;
import forestry.apiculture.items.EnumHoneyComb;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

import static com.syming.symtech.common.compat.forestry.bee.STBeesModule.symtech;

public class STBeesPlugin implements IForestryPlugin {

    @Override
    public void registerGenetics(IGeneticRegistration genetics) {
        STBeesTaxonomy.defineTaxa(genetics);
    }

    @Override
    public void registerApiculture(IApicultureRegistration apiculture) {
        STBeesDefinition.defineNewSTBees(apiculture);
    }

    @Override
    public void registerClient(Consumer<Consumer<IClientRegistration>> registrar) {}

    @Override
    public ResourceLocation id() {
        return symtech("core");
    }

    @Override
    public boolean shouldLoad() {
        return true;
    }

    private static Supplier<List<ItemStack>> getHoneyComb(STBeesEnumHoneyComb enumHoneyComb) {
        return () -> List.of(STBeesApicultureItems.ST_BEES_COMB.stack(enumHoneyComb));
    }

    private static Supplier<List<ItemStack>> getBeeDrop(STBeesEnumBeeDrop enumBeeDrop) {
        return () -> List.of(STBeesApicultureItems.ST_BEES_DROP.stack(enumBeeDrop));
    }

    private static Supplier<List<ItemStack>> getForestryComb(EnumHoneyComb enumHoneyComb) {
        return () -> List.of(ApicultureItems.BEE_COMBS.stack(enumHoneyComb));
    }
}
