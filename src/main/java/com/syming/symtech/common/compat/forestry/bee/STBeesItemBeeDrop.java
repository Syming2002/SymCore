package com.syming.symtech.common.compat.forestry.bee;

import forestry.core.items.ItemForestry;
import forestry.core.items.definitions.IColoredItem;
import net.minecraft.world.item.ItemStack;

public class STBeesItemBeeDrop extends ItemForestry implements IColoredItem {

    private final STBeesEnumBeeDrop enumBeeDrop;

    public STBeesItemBeeDrop(STBeesEnumBeeDrop enumBeeDrop) {
        this.enumBeeDrop = enumBeeDrop;
    }

    public STBeesEnumBeeDrop getEnumHoneyComb() {
        return this.enumBeeDrop;
    }

    @Override
    public int getColorFromItemStack(ItemStack itemStack, int i) {
        STBeesEnumBeeDrop enumHoneyComb = this.enumBeeDrop;

        if (i == 1) {
            return enumHoneyComb.getPrimaryColor().getRGB();
        } else {
            return enumHoneyComb.getSecondaryColor().getRGB();
        }
    }
}
