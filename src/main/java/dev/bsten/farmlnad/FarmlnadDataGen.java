package dev.bsten.farmlnad;

import dev.bsten.farmlnad.datagen.ModBlockLootTableProvider;
import dev.bsten.farmlnad.datagen.ModBlockModelProvider;
import dev.bsten.farmlnad.datagen.ModBlockTagProvider;
import dev.bsten.farmlnad.datagen.ModRecipeProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber
public class FarmlnadDataGen {
    @SubscribeEvent
    public static void gatherDataRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.recipe(ModRecipeProvider::new)
                .lootTable(new LootTableProvider.SubProviderEntry(ModBlockLootTableProvider::new, LootContextParamSets.BLOCK));
    }

    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        event.createProvider(ModBlockModelProvider::new);
        event.createProvider(ModBlockTagProvider::new);
    }
}
