package com.syming.symcore.common.compat.forestry.bee;

import net.minecraft.resources.ResourceLocation;

import forestry.api.client.IClientModuleHandler;
import forestry.api.modules.ForestryModule;
import forestry.api.modules.IForestryModule;

import java.util.function.Consumer;

import static com.syming.symcore.SymCoreMod.MOD_ID;

@ForestryModule
public class SCBeesModule implements IForestryModule {

    @Override
    public ResourceLocation getId() {
        return symcore("core");
    }

    @Override
    public void registerClientHandler(Consumer<IClientModuleHandler> registrar) {
        registrar.accept(new SCBeesCoreClientHandler());
    }

    public static ResourceLocation symcore(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
