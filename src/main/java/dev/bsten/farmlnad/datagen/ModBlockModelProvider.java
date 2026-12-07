package dev.bsten.farmlnad.datagen;

import dev.bsten.farmlnad.Farmlnad;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.data.PackOutput;

public class ModBlockModelProvider extends ModelProvider {
    public ModBlockModelProvider(PackOutput output) {
        super(output, Farmlnad.MOD_ID);
    }
}
