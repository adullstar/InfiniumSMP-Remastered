package io.github.adullstar.infinium.game.world.gen.end;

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

public class EndGenerator extends ChunkGenerator {

    private static final int BASE_Y = 75;
    private static final Material[] PALETTE = {
            Material.DEEPSLATE,
            Material.DEEPSLATE,
            Material.DEEPSLATE_BRICKS,
            Material.DEEPSLATE_BRICKS,
            Material.CRACKED_DEEPSLATE_BRICKS,
            Material.CRACKED_DEEPSLATE_BRICKS,
            Material.COBBLED_DEEPSLATE,
            Material.COBBLED_DEEPSLATE,
            Material.DEEPSLATE_TILES,
            Material.DEEPSLATE_TILES
    };

    private volatile SimplexOctaveGenerator noiseGen;
    private volatile long cachedSeed = Long.MIN_VALUE;

    private synchronized SimplexOctaveGenerator getNoiseGen(long seed) {
        if (noiseGen == null || cachedSeed != seed) {
            SimplexOctaveGenerator gen = new SimplexOctaveGenerator(seed, 8);
            gen.setScale(0.0082);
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

        if (chunkX == 0 && chunkZ == 0 && chunkData.getType(0, 83, 0) == Material.AIR) {
            chunkData.setBlock(0, 83, 0, Material.DEEPSLATE);
        }

        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                int height = (int) (gen.noise(baseX + x, baseZ + z, 0.425D, 0.375D) * 47.5D);

                int upLimit = Math.min(height / 4, 89 - BASE_Y);
                for (int i = 0; i < upLimit; i++) {
                    chunkData.setBlock(x, BASE_Y + i, z, PALETTE[random.nextInt(PALETTE.length)]);
                }

                int minY = chunkData.getMinHeight();
                int downLimit = Math.min(height, BASE_Y - minY);
                for (int i = 0; i < downLimit; i++) {
                    chunkData.setBlock(x, BASE_Y - i, z, PALETTE[random.nextInt(PALETTE.length)]);
                }
            }
        }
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
    public @NotNull List<BlockPopulator> getDefaultPopulators(@NotNull World world) {
        return List.of(new EndTreePopulator());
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