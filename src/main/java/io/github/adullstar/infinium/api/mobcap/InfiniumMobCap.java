package io.github.adullstar.infinium.api.mobcap;

import io.github.adullstar.infinium.api.utils.PersistentData;
import org.bukkit.Chunk;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.persistence.PersistentDataType;

import java.util.EnumSet;
import java.util.Set;

public class InfiniumMobCap {

    private static final Set<SpawnReason> BYPASS_CAP_REASONS = EnumSet.of(
            SpawnReason.SPAWNER,
            //SpawnReason.SPAWNER_EGG,
            SpawnReason.COMMAND,
            SpawnReason.BUILD_WITHER,
            SpawnReason.CUSTOM
    );

    public enum InfiniumMob {
        // --- Con mobcap ---
        POWERED_CREEPER(EntityType.CREEPER, 2, 1, 1.3),
        POWER_XXV_SKELETON(EntityType.SKELETON, 2, 1, 1.3),

        NIGHTMARE_SKELETON(EntityType.SKELETON, 2, 1, 1.5),
        NIGHTMARE_BLAZE(EntityType.BLAZE, 2, 1, 1.5),
        NIGHTMARE_HOGLIN(EntityType.HOGLIN, 2, 1, 1.5),
        NIGHTMARE_BRUTE(EntityType.PIGLIN_BRUTE, 2, 1, 1.5),
        NIGHTMARE_WSKELETON(EntityType.WITHER_SKELETON, 2, 1, 1.5),
        NIGHTMARE_GHAST(EntityType.GHAST, 2, 1, 1.5),

        GHOUL_ZOMBIE(EntityType.ZOMBIE, 2, 2, 1.2),
        GHOUL_SKELETON(EntityType.WITHER_SKELETON, 2, 2, 1.2),
        GHOUL_ENDERMAN(EntityType.ENDERMAN, 2, 2, 1.2),
        GHOUL_SPIDER(EntityType.SPIDER, 2, 2, 1.2),
        GHOUL_CREEPER(EntityType.CREEPER, 2, 2, 1.2),
        GHOUL_PHANTOM(EntityType.PHANTOM, 2, 2, 1.2),
        GHOUL_SCIENTIST(EntityType.WITCH, 2, 2, 1.2),

        VOID_ZOMBIE(EntityType.ZOMBIE, 2, 2, 1.2),
        VOID_SKELETON(EntityType.SKELETON, 2, 2, 1.2),
        VOID_ENDERMAN(EntityType.ENDERMAN, 2, 2, 1.2),
        VOID_SPIDER(EntityType.SPIDER, 2, 2, 1.2),
        VOID_CREEPER(EntityType.CREEPER, 2, 2, 1.2),
        VOID_SHULKER(EntityType.SHULKER, 2, 2, 1.2),
        VOID_GHAST(EntityType.GHAST, 2, 2, 1.2),
        VOID_RAIDER(EntityType.PILLAGER, 2, 2, 1.2),

        ABYSSAL_CHICKEN(EntityType.CHICKEN, 2, 2, 1.2),
        EXPLOSIVE_DOG(EntityType.WOLF, 2, 2, 1.2),
        LION_FISH(EntityType.PUFFERFISH, 1, 1, 1.0),
        NUCLEAR_SQUID(EntityType.SQUID, 1, 1, 1.0),

        BLACK_HOLE(EntityType.CREEPER, 1, 1, 1.0),
        EXPLOSIVE_SILVERFISH(EntityType.SILVERFISH, 1, 1, 1.0),
        EXPLOSIVE_ENDERMITE(EntityType.ENDERMITE, 1, 1, 1.0),
        EXPLOSIVE_SORCERER(EntityType.EVOKER, 1, 1, 1.0),

        // --- Sin mobcap ---
        RAIDER(EntityType.PILLAGER),
        BERSERKER(EntityType.VINDICATOR),
        BERSERKER_BEAST(EntityType.RAVAGER),
        SHATTERED_WITHER(EntityType.WITHER),
        MAGMA_WITHER(EntityType.WITHER),
        ENTE_ESPIRITUAL(EntityType.VEX),
        FIRENED(EntityType.DROWNED),
        KILLER_BEE(EntityType.BEE)

        ;

        private final EntityType type;
        private final int perPlayer;
        private final int perChunk;
        private final double multiplier;
        private final boolean hasCap;

        InfiniumMob(EntityType type, int perPlayer, int perChunk, double multiplier) {
            this.type = type;
            this.perPlayer = perPlayer;
            this.perChunk = perChunk;
            this.multiplier = multiplier;
            this.hasCap = true;
        }

        InfiniumMob(EntityType type) {
            this.type = type;
            this.perPlayer = -1;
            this.perChunk = -1;
            this.multiplier = 0;
            this.hasCap = false;
        }

        public EntityType type() {
            return type;
        }

        public int perPlayer() {
            return perPlayer;
        }

        public int perChunk() {
            return perChunk;
        }

        public double multiplier() {
            return multiplier;
        }

        public boolean hasCap() {
            return hasCap;
        }
    }

    public static boolean canSpawn(Location loc, InfiniumMob mob, SpawnReason reason) {
        if (!mob.hasCap() || BYPASS_CAP_REASONS.contains(reason)) {
            return true;
        }

        World world = loc.getWorld();
        if (world == null) return false;

        int players = playersInWorld(world);
        if (players == 0) return false;

        if (getInChunk(loc.getChunk(), mob.type()) >= mob.perChunk()) {
            return false;
        }

        int max = (int) (mob.multiplier() * mob.perPlayer() * players);
        return getInWorld(world, mob) < max;
    }

    private static int getInWorld(World world, InfiniumMob mob) {
        Class<? extends Entity> entityClass = mob.type().getEntityClass();
        if (entityClass == null) return 0;

        String id = mob.name();
        int count = 0;
        for (Entity ent : world.getEntitiesByClass(entityClass)) {
            if (ent.getType() == mob.type()
                    && !BYPASS_CAP_REASONS.contains(ent.getEntitySpawnReason())
                    && PersistentData.has(ent, id, PersistentDataType.INTEGER)) {
                count++;
            }
        }
        return count;
    }

    private static int getInChunk(Chunk chunk, EntityType type) {
        int chunkCount = 0;
        for (Entity ent : chunk.getEntities()) {
            if (ent.getType() == type) {
                chunkCount++;
            }
        }
        return chunkCount;
    }

    private static int playersInWorld(World world) {
        int count = 0;
        for (Player player : world.getPlayers()) {
            if (player.getGameMode() != GameMode.SPECTATOR) {
                count++;
            }
        }
        return count;
    }
}