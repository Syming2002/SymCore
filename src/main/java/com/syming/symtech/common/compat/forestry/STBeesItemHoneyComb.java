package com.syming.symtech.common.compat.forestry;

import net.minecraft.world.item.ItemStack;

import forestry.core.items.ItemForestry;
import forestry.core.items.definitions.IColoredItem;

public class STBeesItemHoneyComb extends ItemForestry implements IColoredItem {

    private final STBeesEnumHoneyComb enumHoneyComb;

    public STBeesItemHoneyComb(STBeesEnumHoneyComb enumHoneyComb) {
        this.enumHoneyComb = enumHoneyComb;
    }

    public STBeesEnumHoneyComb getEnumHoneyComb() {
        return this.enumHoneyComb;
    }

    @Override
    public int getColorFromItemStack(ItemStack itemStack, int i) {
        STBeesEnumHoneyComb enumHoneyComb = this.enumHoneyComb;

        if (i == 1) {
            return enumHoneyComb.getPrimaryColor().getRGB();
        } else {
            return enumHoneyComb.getSecondaryColor().getRGB();
        }
    }
}
