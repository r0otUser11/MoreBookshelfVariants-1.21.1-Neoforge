package com.r0otUser11.bookshelfmod;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = "bookshelfmod", bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModMainClient {

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        // ваш код
    }
}