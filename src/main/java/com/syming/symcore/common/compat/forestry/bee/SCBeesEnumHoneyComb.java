package com.syming.symcore.common.compat.forestry.bee;

import com.gregtechceu.gtceu.GTCEu;

import net.minecraft.util.StringRepresentable;

import forestry.api.core.IBlockSubtype;
import forestry.api.core.IItemSubtype;
import lombok.Getter;

import java.awt.*;

public enum SCBeesEnumHoneyComb implements StringRepresentable, IItemSubtype, IBlockSubtype {

    // Organic
    COAL("coal", new Color(0x525252), new Color(0x666666)),
    COKE("coke", new Color(0x4B4B4B), new Color(0x7D7D7D)),
    STICKY("sticky", new Color(0x2E8F5B), new Color(0xDCC289)),
    OIL("oil", new Color(0x333333), new Color(0x4C4C4C)),
    APATITE("apatite", new Color(0xC1C1F6), new Color(0x676784)),
    ASH("ash", new Color(0x1E1A18), new Color(0xC6C6C6)),
    BIOMASS("biomass", new Color(0x17AF0E), new Color(0x21E118)),
    PHOSPHORUS("phosphorus", new Color(0xC1C1F6), new Color(0xFFC826)),

    // Industrial
    ENERGY("energy", new Color(0xC11F1F), new Color(0xEBB9B9)),
    LAPOTRON("lapotron", new Color(0x1414FF), new Color(0x6478FF)),

    // Alloy
    REDALLOY("redalloy", new Color(0xE60000), new Color(0xB80000)),
    STAINLESSSTEEL("stainlesssteel", new Color(0x778899), new Color(0xC8C8DC)),

    // Gem
    STONE("stone", new Color(0x808080), new Color(0x999999)),
    CERTUS("certus", new Color(0x57CFFB), new Color(0xBBEEFF)),
    FLUIX("fluix", new Color(0xA375FF), new Color(0xB591FF, GTCEu.Mods.isAE2Loaded())),
    REDSTONE("redstone", new Color(0x7D0F0F), new Color(0xD11919)),
    RAREEARTH("rareearth", new Color(0x555643), new Color(0x343428)),
    LAPIS("lapis", new Color(0x1947D1), new Color(0x476CDA)),
    RUBY("ruby", new Color(0xE6005C), new Color(0xCC0052)),
    SAPPHIRE("sapphire", new Color(0x0033CC), new Color(0x00248F)),
    DIAMOND("diamond", new Color(0xCCFFFF), new Color(0xA3CCCC)),
    OLIVINE("olivine", new Color(0x248F24), new Color(0x2EB82E)),
    EMERALD("emerald", new Color(0x248F24), new Color(0x2EB82E)),
    PYROPE("pyrope", new Color(0x763162), new Color(0x8B8B8B)),
    GROSSULAR("grossular", new Color(0x9B4E00), new Color(0x8B8B8B)),

    // Metal
    SLAG("slag", new Color(0xD4D4D4), new Color(0x58300B)),
    COPPER("copper", new Color(0xFF6600), new Color(0xE65C00)),
    TIN("tin", new Color(0xD4D4D4), new Color(0xDDDDDD)),
    LEAD("lead", new Color(0x666699), new Color(0xA3A3CC)),
    IRON("iron", new Color(0xDA9147), new Color(0xDE9C59)),
    STEEL("steel", new Color(0x808080), new Color(0x999999)),
    NICKEL("nickel", new Color(0x8585AD), new Color(0x9D9DBD)),
    ZINC("zinc", new Color(0xF0DEF0), new Color(0xF2E1F2)),
    SILVER("silver", new Color(0xC2C2D6), new Color(0xCECEDE)),
    GOLD("gold", new Color(0xE6B800), new Color(0xCFA600)),
    SULFUR("sulfur", new Color(0x6F6F01), new Color(0x8B8B8B)),
    GALLIUM("gallium", new Color(0x8B8B8B), new Color(0xC5C5E4)),
    ARSENIC("arsenic", new Color(0x736C52), new Color(0x292412)),

    // Rare Metal
    BAUXITE("bauxite", new Color(0x6B3600), new Color(0x8B8B8B)),
    ALUMINIUM("aluminium", new Color(0x008AB8), new Color(0xD6D6FF)),
    MANGANESE("manganese", new Color(0xD5D5D5), new Color(0xCDE1B9)),
    MAGNESIUM("magnesium", new Color(0xF1D9D9), new Color(0x8B8B8B)),
    TITANIUM("titanium", new Color(0xCC99FF), new Color(0xDBB8FF)),
    CHROME("chrome", new Color(0xEBA1EB), new Color(0xF2C3F2)),
    TUNGSTEN("tungsten", new Color(0x62626D), new Color(0x161620)),
    PLATINUM("platinum", new Color(0xE6E6E6), new Color(0xFFFFCC)),
    IRIDIUM("iridium", new Color(0xDADADA), new Color(0xA1E4E4)),
    MOLYBDENUM("molybdenum", new Color(0xAEAED4), new Color(0x8B8B8B)),
    OSMIUM("osmium", new Color(0x2B2BDA), new Color(0x8B8B8B)),
    LITHIUM("lithium", new Color(0xF0328C), new Color(0xE1DCFF)),
    SALT("salt", new Color(0xF0C8C8), new Color(0xFAFAFA)),
    ELECTROTINE("electrotine", new Color(0x1E90FF), new Color(0x3CB4C8)),
    ALMANDINE("almandine", new Color(0xC60000), new Color(0x8B8B8B)),
    INDIUM("indium", new Color(0x8F5D99), new Color(0xFFA9FF)),

    // Radioactive
    URANIUM("uranium", new Color(0x16AF16), new Color(0x169E16)),
    PLUTONIUM("plutonium", new Color(0x240000), new Color(0x570000)),
    NAQUADAH("naquadah", new Color(0x000000), new Color(0x004400)),
    NAQUADRIA("naquadria", new Color(0x000000), new Color(0x002400)),
    TRINIUM("trinium", new Color(0x9973BD), new Color(0xC8C8D2)),
    THORIUM("thorium", new Color(0x001E00), new Color(0x005000)),
    LUTETIUM("lutetium", new Color(0x0059FF), new Color(0x00AAFF)),
    AMERICIUM("americium", new Color(0x0C453A), new Color(0x287869)),
    NEUTRONIUM("neutronium", new Color(0xFFF0F0), new Color(0xFAFAFA)),

    // Noble Gas
    HELIUM("helium", new Color(0xFFA9FF), new Color(0xFFFFC3)),
    ARGON("argon", new Color(0x00FF00), new Color(0x160822)),
    XENON("xenon", new Color(0x160822), new Color(0xFFC826)),
    NEON("neon", new Color(0xFAB4B4), new Color(0xFFC826)),
    KRYPTON("krypton", new Color(0x80FF80), new Color(0xFFFFC3)),
    NITROGEN("nitrogen", new Color(0x00BFC1), new Color(0xFFFFFF)),
    OXYGEN("oxygen", new Color(0x8F8FFF), new Color(0xFFFFFF)),
    HYDROGEN("hydrogen", new Color(0x0000B5), new Color(0xFFFFFF)),
    FLUORINE("fluorine", new Color(0xFF6D00), new Color(0x86AFF0));

    private final String name;
    @Getter
    private final Color primaryColor;
    @Getter
    private final Color secondaryColor;
    private final boolean isShow;

    SCBeesEnumHoneyComb(String name, Color primaryColor, Color secondaryColor) {
        this(name, primaryColor, secondaryColor, true);
    }

    SCBeesEnumHoneyComb(String name, Color primaryColor, Color secondaryColor, boolean isShow) {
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
