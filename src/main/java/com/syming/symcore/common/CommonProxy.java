package com.syming.symcore.common;

import net.neoforged.bus.api.IEventBus;

public class CommonProxy {

    public CommonProxy(IEventBus eventBus) {
        eventBus.register(this);
    }
}
