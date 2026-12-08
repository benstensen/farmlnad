package dev.bsten.farmlnad.setup;

import dev.bsten.farmlnad.Farmlnad;
import dev.bsten.farmlnad.block.FarmlnadBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class BlockRegistry {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Farmlnad.MOD_ID);

    public static final DeferredBlock<Block> FARMLNAD = registerBlock(
            "farmlnad",
            properties -> new FarmlnadBlock(
                    properties
                            .mapColor(MapColor.DIRT)
                            .strength(0.6F)
                            .sound(SoundType.GRAVEL)
                            .isSuffocating((blockState, blockGetter, blockPos) -> true)
                            .lightLevel(state -> 8)
            )
    );

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function) {
        DeferredBlock<T> block = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, block);
        return block;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ItemRegistry.ITEMS.registerItem(name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()));
    }
}
