package be.artex.APEP;

import org.bukkit.block.Biome;
import org.bukkit.generator.BiomeProvider;
import org.bukkit.generator.WorldInfo;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class PBiomeProvider extends BiomeProvider {
    @Override
    public @NotNull Biome getBiome(@NotNull WorldInfo worldInfo, int x, int y, int z) {
        double dist = Math.sqrt((double) x * x + (double) z * z);

        if (dist < 300)
            return Biome.DARK_FOREST;
        if (dist < 500)
            return Biome.TAIGA;
        if (dist < 800)
            return Biome.PLAINS;
        if (dist < 1000)
            return Biome.FOREST;

        return Biome.WINDSWEPT_HILLS;
    }

    @Override
    public @NotNull List<Biome> getBiomes(@NotNull WorldInfo worldInfo) {
        return List.of(Biome.DARK_FOREST, Biome.TAIGA, Biome.PLAINS, Biome.FOREST, Biome.WINDSWEPT_HILLS);
    }
}
