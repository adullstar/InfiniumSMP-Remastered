package io.github.adullstar.infinium.game.world.gen.nightmare;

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

public class NightmareGenerator extends ChunkGenerator {

    private static final int BASE_Y = 70;
    private static final int UP_Y = 140;
    private static final int BEDROCK_Y = 55;

    private volatile SimplexOctaveGenerator surfaceNoise;
    private volatile SimplexOctaveGenerator ceilingNoise;
    private volatile long cachedSeed = Long.MIN_VALUE;

    private synchronized void ensureGenerators(long seed) {
        if (surfaceNoise != null && ceilingNoise != null && cachedSeed == seed) return;

        SimplexOctaveGenerator surface = new SimplexOctaveGenerator(seed, 8);
        surface.setScale(0.00700D);

        SimplexOctaveGenerator ceiling = new SimplexOctaveGenerator(seed, 8);
        ceiling.setScale(0.024D);

        surfaceNoise = surface;
        ceilingNoise = ceiling;
        cachedSeed = seed;
    }

    @Override
    public void generateSurface(@NotNull WorldInfo worldInfo, @NotNull Random random, int chunkX, int chunkZ, @NotNull ChunkData chunkData) {
        ensureGenerators(worldInfo.getSeed());

        int baseX = chunkX * 16;
        int baseZ = chunkZ * 16;
        int minY = chunkData.getMinHeight();
        int maxY = chunkData.getMaxHeight();

        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                int height = (int) (surfaceNoise.noise(baseX + x, baseZ + z, 0.018D, 0.60D) * 42.5D);

                int upLimit = Math.min(height / 2, maxY - BASE_Y);
                for (int i = 0; i < upLimit; i++) {
                    Material mat = (random.nextInt(100) < 15)
                            ? Material.RED_NETHER_BRICKS
                            : Material.CRACKED_NETHER_BRICKS;
                    chunkData.setBlock(x, BASE_Y + i, z, mat);
                }

                int downLimit = Math.min((int) (height / 1.5D), BASE_Y - minY);
                for (int i = 0; i < downLimit; i++) {
                    Material mat = (random.nextInt(100) < 15)
                            ? Material.RED_NETHER_BRICKS
                            : Material.CRACKED_NETHER_BRICKS;
                    chunkData.setBlock(x, BASE_Y - i, z, mat);
                }
            }
        }
    }

    @Override
    public void generateBedrock(@NotNull WorldInfo worldInfo, @NotNull Random random, int chunkX, int chunkZ, @NotNull ChunkData chunkData) {
        ensureGenerators(worldInfo.getSeed());

        int baseX = chunkX * 16;
        int baseZ = chunkZ * 16;
        int maxY = chunkData.getMaxHeight();

        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                int height = (int) (ceilingNoise.noise(baseX + x, baseZ + z, 0.23D, 0.375D) * 15D);

                int ceilUpLimit = Math.min((int) (height / 2.25D), Math.min(148 - UP_Y, maxY - UP_Y));
                for (int i = 0; i < ceilUpLimit; i++) {
                    Material mat = (random.nextInt(100) < 30)
                            ? Material.RED_NETHER_BRICKS
                            : Material.CRACKED_NETHER_BRICKS;
                    chunkData.setBlock(x, UP_Y + i, z, mat);
                }

                int ceilDownLimit = Math.min((int) (height / 1.25D), UP_Y - chunkData.getMinHeight());
                for (int i = 0; i < ceilDownLimit; i++) {
                    Material mat = (random.nextInt(100) < 26)
                            ? Material.RED_NETHER_BRICKS
                            : Material.CRACKED_NETHER_BRICKS;
                    chunkData.setBlock(x, UP_Y - i, z, mat);
                }

                for (int y = BEDROCK_Y + 1; y < BASE_Y; y++) {
                    Material current = chunkData.getType(x, y, z);
                    if (current == Material.AIR || !isNightmareBlock(current)) {
                        chunkData.setBlock(x, y, z, Material.LAVA);
                    }
                }

                chunkData.setBlock(x, BEDROCK_Y, z, Material.BEDROCK);
            }
        }
    }

    @Override
    public @NotNull List<BlockPopulator> getDefaultPopulators(@NotNull World world) {
        return List.of(new NightmareTreePopulator());
    }

    @Override
    public @Nullable BiomeProvider getDefaultBiomeProvider(@NotNull WorldInfo worldInfo) {
        return new BiomeProvider() {
            @Override
            public @NotNull Biome getBiome(@NotNull WorldInfo worldInfo, int x, int y, int z) {
                return Biome.NETHER_WASTES;
            }

            @Override
            public @NotNull List<Biome> getBiomes(@NotNull WorldInfo worldInfo) {
                return List.of(Biome.NETHER_WASTES);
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

    private boolean isNightmareBlock(Material type) {
        return type == Material.CRACKED_NETHER_BRICKS || type == Material.RED_NETHER_BRICKS;
    }
}