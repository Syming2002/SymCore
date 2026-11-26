package com.syming.symcore.common.compat.forestry.bee;

import forestry.core.platform.item.ITintedItem;
import forestry.core.platform.item.ItemForestry;
import net.minecraft.world.item.ItemStack;

import static com.gregtechceu.gtceu.api.GTValues.V;

public class SCBeesItemHoneyComb extends ItemForestry implements ITintedItem {

    private final SCBeesEnumHoneyComb enumHoneyComb;

    public SCBeesItemHoneyComb(SCBeesEnumHoneyComb enumHoneyComb) {
        this.enumHoneyComb = enumHoneyComb;
    }

    public SCBeesEnumHoneyComb getEnumHoneyComb() {
        return this.enumHoneyComb;
    }

    @Override
    public int getColorFromItemStack(ItemStack itemStack, int i) {
        SCBeesEnumHoneyComb enumHoneyComb = this.enumHoneyComb;

        if (i == 1) {
            return enumHoneyComb.getPrimaryColor().getRGB();
        } else {
            return enumHoneyComb.getSecondaryColor().getRGB();
        }
    }

    public enum VoltageComb {
        ULV,
        LV,
        MV,
        HV,
        EV,
        IV,
        LuV,
        ZPM,
        UV,
        UHV,
        UEV,
        UIV,
        UXV,
        OpV,
        MAX;

        public int getVoltage() {
            return (int) V[this.ordinal()];
        }

        public int getCentrifugeTime() {
            return 128 * (Math.max(1, ordinal()));
        }

        public int getCentrifugeEnergy() {
            return this == VoltageComb.ULV ? 5 : (getVoltage() / 16) * 15;
        }
    }
}
