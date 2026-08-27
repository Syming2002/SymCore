package com.syming.symcore.common.compat.forestry.bee;

import forestry.api.core.IItemSubtype;
import lombok.Getter;
import net.minecraft.util.StringRepresentable;

import java.awt.*;

public enum SCBeesEnumBeeDrop implements StringRepresentable, IItemSubtype {

    OIL("oil", new Color(0x19191B), new Color(0x303032)),
    BIOMASS("biomass", new Color(0x21E118), new Color(0x17AF0E)),
    ETHANOL("ethanol", new Color(0xCE5504), new Color(0x853703)),
    MUTAGEN("mutagen", new Color(0xFFC100), new Color(0x00FF11));

    private final String name;
    @Getter
    private final Color primaryColor;
    @Getter
    private final Color secondaryColor;
    private final boolean isShow;

    SCBeesEnumBeeDrop(String name, Color primaryColor, Color secondaryColor) {
        this(name, primaryColor, secondaryColor, true);
    }

    SCBeesEnumBeeDrop(String name, Color primaryColor, Color secondaryColor, boolean isShow) {
        this.name = name;
        this.primaryColor = primaryColor;
        this.secondaryColor = secondaryColor;
        this.isShow = isShow;
    }

    @Override
    public String getSerializedName() {
        return this.name;
    }
}
