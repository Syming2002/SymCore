package com.syming.symcore.client;

import com.syming.symcore.common.CommonProxy;
import net.neoforged.bus.api.IEventBus;

public class ClientProxy extends CommonProxy {

    public ClientProxy(IEventBus eventBus) {
        super(eventBus);
    }
}
