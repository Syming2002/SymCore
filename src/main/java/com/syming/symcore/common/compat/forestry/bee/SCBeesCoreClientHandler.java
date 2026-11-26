package com.syming.symcore.common.compat.forestry.bee;

import forestry.api.client.IClientModuleHandler;
import forestry.apiculture.features.ApicultureItems;
import forestry.core.platform.models.ClientManager;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

public class SCBeesCoreClientHandler implements IClientModuleHandler {

    @Override
    public void registerEvents(IEventBus modBus) {
        modBus.addListener(SCBeesCoreClientHandler::registerItemColors);
    }

    private static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        event.register(ClientManager.FORESTRY_ITEM_COLOR,
                ApicultureItems.BEE_LARVAE.item(),
                ApicultureItems.BEE_DRONE.item(),
                ApicultureItems.BEE_PRINCESS.item(),
                ApicultureItems.BEE_QUEEN.item());
        event.register(ClientManager.FORESTRY_ITEM_COLOR, SCBeesApicultureItems.ST_BEES_COMB.itemArray());
        event.register(ClientManager.FORESTRY_ITEM_COLOR, SCBeesApicultureItems.ST_BEES_DROP.itemArray());
    }
}
