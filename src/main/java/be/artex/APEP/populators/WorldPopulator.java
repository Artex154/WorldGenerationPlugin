package be.artex.APEP.populators;

import org.bukkit.Material;
import org.bukkit.generator.BlockPopulator;
import org.bukkit.generator.LimitedRegion;
import org.bukkit.generator.WorldInfo;
import org.jetbrains.annotations.NotNull;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class WorldPopulator extends BlockPopulator {
    private static final Random random = ThreadLocalRandom.current();

    @Override
    public void populate(@NotNull WorldInfo worldInfo, @NotNull Random random, int chunkX, int chunkZ, @NotNull LimitedRegion limitedRegion) {
        for (int xb = 0; xb < 16; xb++) {
            for (int zb = 0; zb < 16; zb++) {
                int x = chunkX * 16 + xb;
                int z = chunkZ * 16 + zb;

                for (int y = worldInfo.getMaxHeight() - 1; y > worldInfo.getMinHeight() + 1; y--) {
                    if (y > 62) {
                        continue;
                    } else if (y == 62) {
                        limitedRegion.setType(x, y, z, Material.GRASS_BLOCK);
                    } else if (y > 59) {
                        limitedRegion.setType(x, y, z, Material.DIRT);
                    } else if (y > 4) {
                        limitedRegion.setType(x, y, z, Material.STONE);
                    } else if (y > -5) {
                        if (random.nextFloat() <= (0.5 + 0.1 * y)) {
                            limitedRegion.setType(x, y, z, Material.STONE);
                        } else {
                            limitedRegion.setType(x, y, z, Material.DEEPSLATE);
                        }
                    } else if (y > -59) {
                        limitedRegion.setType(x, y, z, Material.DEEPSLATE);
                    } else if (y > -63) {
                        if (random.nextFloat() <= (0.5 + 0.1 * y)) {
                            limitedRegion.setType(x, y, z, Material.DEEPSLATE);
                        } else {
                            limitedRegion.setType(x, y, z, Material.BEDROCK);
                        }
                    } else
                        limitedRegion.setType(x, y, z, Material.BEDROCK);
                }
            }
        }
    }
}
