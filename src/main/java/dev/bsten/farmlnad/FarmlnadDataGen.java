package dev.bsten.farmlnad;

import dev.bsten.farmlnad.datagen.ModBlockModelProvider;
import dev.bsten.farmlnad.datagen.ModBlockTagProvider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber
public class FarmlnadDataGen {
    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        event.createProvider(ModBlockModelProvider::new);
        event.createProvider(ModBlockTagProvider::new);
    }
}
