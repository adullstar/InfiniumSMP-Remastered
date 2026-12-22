package io.github.adullstar.infinium.game.world.gen.end;

import org.bukkit.Material;
import org.bukkit.TreeType;
import org.bukkit.generator.BlockPopulator;
import org.bukkit.generator.LimitedRegion;
import org.bukkit.generator.WorldInfo;
import org.jetbrains.annotations.NotNull;

import java.util.Random;

public class EndTreePopulator extends BlockPopulator {

    @Override
    public void populate(@NotNull WorldInfo worldInfo, @NotNull Random random, int chunkX, int chunkZ, @NotNull LimitedRegion limitedRegion) {
        if (random.nextInt(100) < 35) return;

        int x = chunkX * 16 + random.nextInt(16);
        int z = chunkZ * 16 + random.nextInt(16);
        int y = 74;

        int maxY = worldInfo.getMaxHeight() - 2;
        while (y < maxY && limitedRegion.isInRegion(x, y, z) && limitedRegion.getType(x, y, z) != Material.AIR) {
            y++;
        }

        if (!limitedRegion.isInRegion(x, y, z) || !limitedRegion.isInRegion(x, y - 1, z)) return;

        Material base = limitedRegion.getType(x, y - 1, z);
        if (base == Material.DEEPSLATE
                || base == Material.DEEPSLATE_BRICKS
                || base == Material.COBBLED_DEEPSLATE
                || base == Material.DEEPSLATE_TILES
                || base == Material.CRACKED_DEEPSLATE_BRICKS) {
            limitedRegion.setType(x, y - 1, z, Material.END_STONE);
            limitedRegion.generateTree(new org.bukkit.Location(null, x, y, z), random, TreeType.CHORUS_PLANT);
            limitedRegion.setType(x, y - 1, z, base);
        }
    }
}