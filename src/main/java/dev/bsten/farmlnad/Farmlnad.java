package dev.bsten.farmlnad;


import com.mojang.logging.LogUtils;
import dev.bsten.farmlnad.block.FarmlnadBlock;
import dev.bsten.farmlnad.setup.BlockRegistry;
import dev.bsten.farmlnad.setup.Config;
import dev.bsten.farmlnad.setup.ItemRegistry;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;

@Mod(Farmlnad.MOD_ID)
public class Farmlnad {
    public static final String MOD_ID = "farmlnad";
    public static final String NAME = "Farmlnad";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Farmlnad(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        BlockRegistry.BLOCKS.register(modEventBus);
        ItemRegistry.ITEMS.register(modEventBus);

        NeoForge.EVENT_BUS.register(this);

        modEventBus.addListener(this::addCreative);

        modContainer.registerConfig(ModConfig.Type.SYNCED, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {}

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            event.accept(BlockRegistry.FARMLNAD);
            event.accept(BlockRegistry.RICH_FARMLNAD);
            event.accept(BlockRegistry.RICHER_FARMLNAD);
            event.accept(BlockRegistry.RICHEST_FARMLNAD);
        }
    }

    @SubscribeEvent
    private void onFarmlandTrample(BlockEvent.FarmlandTrampleEvent event) {
        BlockState blockState = event.getLevel().getBlockState(event.getPos());
        if (blockState.getBlock() instanceof FarmlnadBlock) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) { LOGGER.info("Running Farmlnad#onServerStarting"); }
}
