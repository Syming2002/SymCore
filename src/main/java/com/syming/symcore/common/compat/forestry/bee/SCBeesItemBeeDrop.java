package com.syming.symcore.common.compat.forestry.bee;

import forestry.core.items.ItemForestry;
import forestry.core.items.definitions.IColoredItem;
import net.minecraft.world.item.ItemStack;

public class SCBeesItemBeeDrop extends ItemForestry implements IColoredItem {

    private final SCBeesEnumBeeDrop enumBeeDrop;

    public SCBeesItemBeeDrop(SCBeesEnumBeeDrop enumBeeDrop) {
        this.enumBeeDrop = enumBeeDrop;
    }

    public SCBeesEnumBeeDrop getEnumHoneyComb() {
        return this.enumBeeDrop;
    }

    @Override
    public int getColorFromItemStack(ItemStack itemStack, int i) {
        SCBeesEnumBeeDrop enumHoneyComb = this.enumBeeDrop;

        if (i == 1) {
            return enumHoneyComb.getPrimaryColor().getRGB();
        } else {
            return enumHoneyComb.getSecondaryColor().getRGB();
        }
    }
}
