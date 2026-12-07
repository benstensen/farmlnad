package dev.bsten.farmlnad;


import com.mojang.logging.LogUtils;
import dev.bsten.farmlnad.init.BlockRegistry;
import dev.bsten.farmlnad.init.ItemRegistry;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;

public class Farmlnad {
    public static final String MOD_ID = "farmlnad";
    public static final String NAME = "Farmlnad";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Farmlnad(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        BlockRegistry.BLOCKS.register(modEventBus);
        ItemRegistry.ITEMS.register(modEventBus);

        NeoForge.EVENT_BUS.register(this);
    }

    private void commonSetup(FMLCommonSetupEvent event) {}

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) { LOGGER.info("Running Farmlnad#onServerStarting"); }
}
