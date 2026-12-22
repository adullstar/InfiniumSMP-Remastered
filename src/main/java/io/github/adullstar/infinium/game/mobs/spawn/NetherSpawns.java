package io.github.adullstar.infinium.game.mobs.spawn;


import io.github.adullstar.infinium.api.mobcap.InfiniumMobCap.InfiniumMob;
import io.github.adullstar.infinium.game.mobs.spawnCustomCreatures;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.*;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;

import java.util.concurrent.ThreadLocalRandom;

public final class NetherSpawns {

    private static final SpawnHelper.Day35Profile DAY35_PROFILE = new SpawnHelper.Day35Profile(
            50, 40, 50, -1, 40, false, false, false
    );

    private NetherSpawns() {}

    public static LivingEntity handle(CreatureSpawnEvent event, long day) {
        LivingEntity ent = event.getEntity();
        EntityType type = ent.getType();
        SpawnReason reason = event.getSpawnReason();
        ThreadLocalRandom rng = ThreadLocalRandom.current();

        if (day >= 35) {
            EntityType target = type;
            if (reason == SpawnReason.NATURAL && !(ent instanceof Phantom)) {
                target = switch (rng.nextInt(18)) {
                    case 0 -> EntityType.CREEPER;
                    case 1 -> EntityType.SPIDER;
                    case 2 -> EntityType.ZOMBIE;
                    case 4 -> EntityType.SHULKER;
                    case 5 -> EntityType.ENDERMAN;
                    case 6 -> EntityType.SLIME;
                    default -> type;
                };
            }

            LivingEntity result = (target == EntityType.BEE)
                    ? SpawnHelper.convert(event, Bee.class, target != type, InfiniumMob.KILLER_BEE, reason, spawnCustomCreatures::KillerBee)
                    : SpawnHelper.applyDay35(event, target, reason, rng, DAY35_PROFILE);

            if (result != null && rng.nextInt(100) >= 55) {
                World world = result.getWorld();
                Location loc = event.getLocation();
                int topY = world.getHighestBlockYAt(loc.getBlockX(), loc.getBlockZ());
                double offset = rng.nextBoolean() ? -1.5 : 1.0;
                result.teleport(new Location(world, loc.getBlockX(), topY + offset, loc.getBlockZ()));
            }
            return result;
        }

        if (day >= 21) {
            return switch (type) {
                case GHAST -> SpawnHelper.convert(event, Ghast.class, false, InfiniumMob.NIGHTMARE_GHAST, reason, spawnCustomCreatures::NightmareGhast);
                case SKELETON -> SpawnHelper.convert(event, Skeleton.class, false, InfiniumMob.NIGHTMARE_SKELETON, reason, spawnCustomCreatures::NightmareSkeleton);
                case WITHER_SKELETON -> SpawnHelper.convert(event, WitherSkeleton.class, false, InfiniumMob.NIGHTMARE_WSKELETON, reason, spawnCustomCreatures::NightmareWSkeleton);
                case HOGLIN -> SpawnHelper.convert(event, Hoglin.class, false, InfiniumMob.NIGHTMARE_HOGLIN, reason, spawnCustomCreatures::NightmareHoglin);
                case BLAZE -> SpawnHelper.convert(event, Blaze.class, false, InfiniumMob.NIGHTMARE_BLAZE, reason, spawnCustomCreatures::NightmareBlaze);
                case ENDERMAN -> SpawnHelper.convert(event, Enderman.class, false, InfiniumMob.GHOUL_ENDERMAN, reason, spawnCustomCreatures::GhoulEnderman);
                case PIGLIN_BRUTE -> SpawnHelper.convert(event, PiglinBrute.class, false, InfiniumMob.NIGHTMARE_BRUTE, reason, spawnCustomCreatures::NightmareBrute);
                case ZOMBIFIED_PIGLIN, PIGLIN -> SpawnHelper.convert(event, PiglinBrute.class, true, InfiniumMob.NIGHTMARE_BRUTE, reason, spawnCustomCreatures::NightmareBrute);
                case MAGMA_CUBE, SLIME -> {
                    if (reason != SpawnReason.SLIME_SPLIT && ent instanceof Slime slime) {
                        slime.setSize(24);
                    }
                    yield ent;
                }
                default -> ent;
            };
        }

        if (day >= 14) {
            if (type == EntityType.ENDERMAN) {
                return SpawnHelper.convert(event, Enderman.class, false, InfiniumMob.GHOUL_ENDERMAN, reason, spawnCustomCreatures::GhoulEnderman);
            }
            if (type == EntityType.PIGLIN_BRUTE) {
                return SpawnHelper.convert(event, PiglinBrute.class, false, InfiniumMob.NIGHTMARE_BRUTE, reason, spawnCustomCreatures::NightmareBrute);
            }
            if (rng.nextInt(100) >= 80) {
                return switch (type) {
                    case GHAST -> SpawnHelper.convert(event, Ghast.class, false, InfiniumMob.NIGHTMARE_GHAST, reason, spawnCustomCreatures::NightmareGhast);
                    case SKELETON -> SpawnHelper.convert(event, Skeleton.class, false, InfiniumMob.NIGHTMARE_SKELETON, reason, spawnCustomCreatures::NightmareSkeleton);
                    case WITHER_SKELETON -> SpawnHelper.convert(event, WitherSkeleton.class, false, InfiniumMob.NIGHTMARE_WSKELETON, reason, spawnCustomCreatures::NightmareWSkeleton);
                    case HOGLIN -> SpawnHelper.convert(event, Hoglin.class, false, InfiniumMob.NIGHTMARE_HOGLIN, reason, spawnCustomCreatures::NightmareHoglin);
                    case BLAZE -> SpawnHelper.convert(event, Blaze.class, false, InfiniumMob.NIGHTMARE_BLAZE, reason, spawnCustomCreatures::NightmareBlaze);
                    case ZOMBIFIED_PIGLIN, PIGLIN -> SpawnHelper.convert(event, PiglinBrute.class, true, InfiniumMob.NIGHTMARE_BRUTE, reason, spawnCustomCreatures::NightmareBrute);
                    default -> ent;
                };
            }
        }

        return ent;
    }
}
