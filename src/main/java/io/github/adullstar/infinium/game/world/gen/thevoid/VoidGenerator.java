package io.github.adullstar.infinium.game.world.gen.thevoid;

import io.github.adullstar.infinium.game.world.gen.end.EndTreePopulator;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Biome;
import org.bukkit.generator.BiomeProvider;
import org.bukkit.generator.BlockPopulator;
import org.bukkit.generator.ChunkGenerator;
import org.bukkit.generator.WorldInfo;
import org.bukkit.util.noise.SimplexOctaveGenerator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Random;

public class VoidGenerator extends ChunkGenerator {

    private static final int BASE_Y = 100;

    private volatile SimplexOctaveGenerator noiseGen;
    private volatile long cachedSeed = Long.MIN_VALUE;

    private synchronized SimplexOctaveGenerator getNoiseGen(long seed) {
        if (noiseGen == null || cachedSeed != seed) {
            SimplexOctaveGenerator gen = new SimplexOctaveGenerator(seed, 8);
            gen.setScale(0.030D);
            cachedSeed = seed;
            noiseGen = gen;
        }
        return noiseGen;
    }

    @Override
    public void generateSurface(@NotNull WorldInfo worldInfo, @NotNull Random random, int chunkX, int chunkZ, @NotNull ChunkData chunkData) {
        SimplexOctaveGenerator gen = getNoiseGen(worldInfo.getSeed());

        int baseX = chunkX * 16;
        int baseZ = chunkZ * 16;
        int minY = chunkData.getMinHeight();
        int maxY = chunkData.getMaxHeight();

        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                int height = (int) (gen.noise(baseX + x, baseZ + z, 0.42D, 0.45D) * 16.5D);

                int upLimit = Math.min((int) (height / 2.75D), maxY - BASE_Y);
                for (int i = 0; i < upLimit; i++) {
                    chunkData.setBlock(x, BASE_Y + i, z, Material.END_STONE);
                }

                int downLimit = Math.min(height / 2, BASE_Y - minY);
                for (int i = 0; i < downLimit; i++) {
                    chunkData.setBlock(x, BASE_Y - i, z, Material.END_STONE);
                }
            }
        }
    }

    @Override
    public @NotNull List<BlockPopulator> getDefaultPopulators(@NotNull World world) {
        return List.of(new VoidTreePopulator());
    }

    @Override
    public @Nullable BiomeProvider getDefaultBiomeProvider(@NotNull WorldInfo worldInfo) {
        return new BiomeProvider() {
            @Override
            public @NotNull Biome getBiome(@NotNull WorldInfo worldInfo, int x, int y, int z) {
                return Biome.THE_END;
            }

            @Override
            public @NotNull List<Biome> getBiomes(@NotNull WorldInfo worldInfo) {
                return List.of(Biome.THE_END);
            }
        };
    }

    @Override
    public boolean shouldGenerateStructures(@NotNull WorldInfo worldInfo, @NotNull Random random, int chunkX, int chunkZ) {
        return false;
    }

    @Override
    public boolean shouldGenerateSurface(@NotNull WorldInfo worldInfo, @NotNull Random random, int chunkX, int chunkZ) {
        return false;
    }

    @Override
    public boolean shouldGenerateNoise(@NotNull WorldInfo worldInfo, @NotNull Random random, int chunkX, int chunkZ) {
        return false;
    }

    @Override
    public boolean shouldGenerateCaves(@NotNull WorldInfo worldInfo, @NotNull Random random, int chunkX, int chunkZ) {
        return false;
    }

    @Override
    public boolean shouldGenerateDecorations(@NotNull WorldInfo worldInfo, @NotNull Random random, int chunkX, int chunkZ) {
        return false;
    }
}