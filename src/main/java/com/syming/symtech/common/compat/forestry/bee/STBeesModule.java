package com.syming.symtech.common.compat.forestry.bee;

import net.minecraft.resources.ResourceLocation;

import forestry.api.client.IClientModuleHandler;
import forestry.api.modules.ForestryModule;
import forestry.api.modules.IForestryModule;

import java.util.function.Consumer;

import static com.syming.symtech.SymTechMod.MOD_ID;

@ForestryModule
public class STBeesModule implements IForestryModule {

    @Override
    public ResourceLocation getId() {
        return symtech("core");
    }

    @Override
    public void registerClientHandler(Consumer<IClientModuleHandler> registrar) {
        registrar.accept(new STBeesCoreClientHandler());
    }

    public static ResourceLocation symtech(String path) {
        return new ResourceLocation(MOD_ID, path);
    }
}
