package be.artex.APEP.populators;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.generator.BlockPopulator;
import org.bukkit.generator.LimitedRegion;
import org.bukkit.generator.WorldInfo;
import org.jetbrains.annotations.NotNull;

import java.util.Random;

public class WaterFiller extends BlockPopulator {
    private static final int SEA_LEVEL = 30;
    private static final int MAX_DEPTH = 1;

    @Override
    public void populate(@NotNull WorldInfo info, @NotNull Random random, int chunkX, int chunkZ, @NotNull LimitedRegion region) {
        for (int xb = 0; xb < 16; xb++) {
            for (int zb = 0; zb < 16; zb++) {
                int x = chunkX * 16 + xb;
                int z = chunkZ * 16 + zb;

                for (int y = info.getMaxHeight() - 1; y > SEA_LEVEL; y--) {
                    if (isWater(region.getType(x, y, z))) {
                        if (y == 62)
                            region.setType(x, y, z, Material.GRASS_BLOCK);
                        else if (y < 62 && y > 59) {
                            region.setType(x, y, z, Material.DIRT);
                        } else
                            region.setType(x, y, z, Material.STONE);
                    }
                }
            }
        }
    }

    private boolean isWater(Material m) {
        return m == Material.WATER || m == Material.KELP || m == Material.KELP_PLANT
                || m == Material.SEAGRASS || m == Material.TALL_SEAGRASS;
    }
}
