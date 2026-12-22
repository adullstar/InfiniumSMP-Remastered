package io.github.adullstar.infinium.game.mobs.spawn;

import io.github.adullstar.infinium.api.mobcap.InfiniumMobCap;
import io.github.adullstar.infinium.api.mobcap.InfiniumMobCap.InfiniumMob;
import io.github.adullstar.infinium.game.mobs.spawnCustomCreatures;
import org.bukkit.Location;
import org.bukkit.entity.*;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;

import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Consumer;

public final class SpawnHelper {

    private static int internalSpawnDepth = 0;

    private SpawnHelper() {}

    public record Day35Profile(
            int ghastAndSkeletonThreshold,
            int zombieSpiderEndermanThreshold,
            int creeperThreshold,
            int ghoulCreeperFuse,
            int voidCreeperFuse,
            boolean blackHoleUnderY40,
            boolean voidRaider,
            boolean includeExtraNetherAndIllagers
    ) {}

    public static boolean isInternalSpawn() {
        return internalSpawnDepth > 0;
    }

    public static <T extends LivingEntity> T spawnInternal(
            Location loc,
            Class<T> clazz,
            SpawnReason reason,
            Consumer<T> action
    ) {
        internalSpawnDepth++;
        try {
            return loc.getWorld().spawn(loc, clazz, reason, action);
        } finally {
            internalSpawnDepth--;
        }
    }

    public static <T extends LivingEntity> T convert(
            CreatureSpawnEvent e,
            Class<T> targetClass,
            boolean needsSpawn,
            InfiniumMob mob,
            SpawnReason originalReason,
            Consumer<T> action
    ) {
        Location loc = e.getLocation();
        if (!InfiniumMobCap.canSpawn(loc, mob, originalReason)) {
            e.setCancelled(true);
            return null;
        }

        if (needsSpawn) {
            e.setCancelled(true);
            return spawnInternal(loc, targetClass, originalReason, action);
        }

        T entity = targetClass.cast(e.getEntity());
        action.accept(entity);
        return entity;
    }

    public static LivingEntity applyDay35(
            CreatureSpawnEvent e,
            EntityType targetType,
            SpawnReason reason,
            ThreadLocalRandom rng,
            Day35Profile profile
    ) {
        boolean needsSpawn = targetType != e.getEntityType();
        int chance = rng.nextInt(100);

        return switch (targetType) {
            case GHAST -> (chance >= profile.ghastAndSkeletonThreshold())
                    ? convert(e, Ghast.class, needsSpawn, InfiniumMob.NIGHTMARE_GHAST, reason, spawnCustomCreatures::NightmareGhast)
                    : convert(e, Ghast.class, needsSpawn, InfiniumMob.VOID_GHAST, reason, spawnCustomCreatures::VoidGhast);

            case WITHER_SKELETON -> (chance >= 50)
                    ? convert(e, WitherSkeleton.class, needsSpawn, InfiniumMob.NIGHTMARE_WSKELETON, reason, spawnCustomCreatures::NightmareWSkeleton)
                    : convert(e, WitherSkeleton.class, needsSpawn, InfiniumMob.GHOUL_SKELETON, reason, spawnCustomCreatures::GhoulSkeleton);

            case SKELETON -> (chance >= profile.ghastAndSkeletonThreshold())
                    ? convert(e, Skeleton.class, needsSpawn, InfiniumMob.NIGHTMARE_SKELETON, reason, spawnCustomCreatures::NightmareSkeleton)
                    : convert(e, Skeleton.class, needsSpawn, InfiniumMob.VOID_SKELETON, reason, spawnCustomCreatures::VoidSkeleton);

            case ZOMBIE -> (chance >= profile.zombieSpiderEndermanThreshold())
                    ? convert(e, Zombie.class, needsSpawn, InfiniumMob.GHOUL_ZOMBIE, reason, spawnCustomCreatures::GhoulZombie)
                    : convert(e, Zombie.class, needsSpawn, InfiniumMob.VOID_ZOMBIE, reason, spawnCustomCreatures::VoidZombie);

            case SPIDER -> (chance >= profile.zombieSpiderEndermanThreshold())
                    ? convert(e, Spider.class, needsSpawn, InfiniumMob.GHOUL_SPIDER, reason, spawnCustomCreatures::GhoulSpider)
                    : convert(e, Spider.class, needsSpawn, InfiniumMob.VOID_SPIDER, reason, spawnCustomCreatures::VoidSpider);

            case ENDERMAN -> (chance >= profile.zombieSpiderEndermanThreshold())
                    ? convert(e, Enderman.class, needsSpawn, InfiniumMob.GHOUL_ENDERMAN, reason, spawnCustomCreatures::GhoulEnderman)
                    : convert(e, Enderman.class, needsSpawn, InfiniumMob.VOID_ENDERMAN, reason, spawnCustomCreatures::VoidEnderman);

            case CREEPER -> {
                if (profile.blackHoleUnderY40() && e.getLocation().getY() <= 40) {
                    yield convert(e, Creeper.class, needsSpawn, InfiniumMob.BLACK_HOLE, reason, c -> {
                        spawnCustomCreatures.BlackHole(c);
                        c.setMaxFuseTicks(4);
                        c.setFuseTicks(4);
                    });
                }

                Creeper creeper;
                if (chance >= profile.creeperThreshold()) {
                    creeper = convert(e, Creeper.class, needsSpawn, InfiniumMob.GHOUL_CREEPER, reason, c -> {
                        spawnCustomCreatures.GhoulCreeper(c);
                        if (profile.ghoulCreeperFuse() > 0) {
                            c.setMaxFuseTicks(profile.ghoulCreeperFuse());
                            c.setFuseTicks(profile.ghoulCreeperFuse());
                        }
                    });
                } else {
                    creeper = convert(e, Creeper.class, needsSpawn, InfiniumMob.VOID_CREEPER, reason, c -> {
                        spawnCustomCreatures.VoidCreeper(c);
                        if (profile.voidCreeperFuse() > 0) {
                            c.setMaxFuseTicks(profile.voidCreeperFuse());
                            c.setFuseTicks(profile.voidCreeperFuse());
                        }
                    });
                }

                if (creeper != null) {
                    tryCreeperStack(creeper, reason, rng);
                }
                yield creeper;
            }

            case SLIME, MAGMA_CUBE -> handleDay35Slime(e, targetType, needsSpawn, reason, rng);
            case SHULKER -> convert(e, Shulker.class, needsSpawn, InfiniumMob.VOID_SHULKER, reason, spawnCustomCreatures::VoidShulker);

            case PHANTOM -> (profile.includeExtraNetherAndIllagers() && chance >= 80)
                    ? convert(e, Ghast.class, true, InfiniumMob.VOID_GHAST, reason, spawnCustomCreatures::VoidGhast)
                    : e.getEntity();

            case VINDICATOR -> profile.includeExtraNetherAndIllagers()
                    ? convert(e, Vindicator.class, needsSpawn, InfiniumMob.BERSERKER, reason, spawnCustomCreatures::Berserker)
                    : e.getEntity();

            case EVOKER -> profile.includeExtraNetherAndIllagers()
                    ? convert(e, Evoker.class, needsSpawn, InfiniumMob.EXPLOSIVE_SORCERER, reason, spawnCustomCreatures::ExplosiveSorcerer)
                    : e.getEntity();

            case RAVAGER -> profile.includeExtraNetherAndIllagers()
                    ? convert(e, Ravager.class, needsSpawn, InfiniumMob.BERSERKER_BEAST, reason, spawnCustomCreatures::BerserkerBeast)
                    : e.getEntity();

            case PILLAGER -> {
                if (!profile.includeExtraNetherAndIllagers()) yield e.getEntity();
                yield profile.voidRaider()
                        ? convert(e, Pillager.class, needsSpawn, InfiniumMob.VOID_RAIDER, reason, spawnCustomCreatures::VoidRaider)
                        : convert(e, Pillager.class, needsSpawn, InfiniumMob.RAIDER, reason, spawnCustomCreatures::Raider);
            }

            case BLAZE -> profile.includeExtraNetherAndIllagers()
                    ? convert(e, Blaze.class, needsSpawn, InfiniumMob.NIGHTMARE_BLAZE, reason, spawnCustomCreatures::NightmareBlaze)
                    : e.getEntity();

            case HOGLIN -> profile.includeExtraNetherAndIllagers()
                    ? convert(e, Hoglin.class, needsSpawn, InfiniumMob.NIGHTMARE_HOGLIN, reason, spawnCustomCreatures::NightmareHoglin)
                    : e.getEntity();

            case PIGLIN_BRUTE -> profile.includeExtraNetherAndIllagers()
                    ? convert(e, PiglinBrute.class, needsSpawn, InfiniumMob.NIGHTMARE_BRUTE, reason, spawnCustomCreatures::NightmareBrute)
                    : e.getEntity();

            default -> {
                if (needsSpawn) {
                    e.setCancelled(true);
                    Class<? extends Entity> clazz = targetType.getEntityClass();
                    if (clazz != null && LivingEntity.class.isAssignableFrom(clazz)) {
                        Class<? extends LivingEntity> livingClass = clazz.asSubclass(LivingEntity.class);
                        yield spawnInternal(e.getLocation(), livingClass, reason, ent -> {});
                    }
                    yield null;
                }
                yield e.getEntity();
            }
        };
    }

    private static LivingEntity handleDay35Slime(
            CreatureSpawnEvent e,
            EntityType targetType,
            boolean needsSpawn,
            SpawnReason reason,
            ThreadLocalRandom rng
    ) {
        if (reason == SpawnReason.SLIME_SPLIT) {
            if (rng.nextInt(50) == 1) {
                return spawnSlimeSplitNightmare(e, reason, rng);
            }
            return e.getEntity();
        }

        if (needsSpawn) {
            e.setCancelled(true);
            if (targetType == EntityType.MAGMA_CUBE) {
                return spawnInternal(e.getLocation(), MagmaCube.class, reason, m -> m.setSize(12));
            }
            return spawnInternal(e.getLocation(), Slime.class, reason, s -> s.setSize(12));
        }

        LivingEntity ent = e.getEntity();
        if (ent instanceof MagmaCube magma) {
            magma.setSize(12);
        } else if (ent instanceof Slime slime) {
            slime.setSize(12);
        }
        return ent;
    }

    private static LivingEntity spawnSlimeSplitNightmare(CreatureSpawnEvent e, SpawnReason reason, ThreadLocalRandom rng) {
        return switch (rng.nextInt(5)) {
            case 0 -> convert(e, Hoglin.class, true, InfiniumMob.NIGHTMARE_HOGLIN, reason, spawnCustomCreatures::NightmareHoglin);
            case 1 -> convert(e, Skeleton.class, true, InfiniumMob.NIGHTMARE_SKELETON, reason, spawnCustomCreatures::NightmareSkeleton);
            case 2 -> convert(e, Blaze.class, true, InfiniumMob.NIGHTMARE_BLAZE, reason, spawnCustomCreatures::NightmareBlaze);
            case 3 -> convert(e, Ghast.class, true, InfiniumMob.NIGHTMARE_GHAST, reason, spawnCustomCreatures::NightmareGhast);
            default -> convert(e, PiglinBrute.class, true, InfiniumMob.NIGHTMARE_BRUTE, reason, spawnCustomCreatures::NightmareBrute);
        };
    }

    private static void tryCreeperStack(Creeper base, SpawnReason reason, ThreadLocalRandom rng) {
        if (reason == SpawnReason.COMMAND || rng.nextInt(15) != 1) return;

        Creeper current = base;
        int count = rng.nextInt(30) + 5;
        for (int i = 0; i < count; i++) {
            Creeper next = spawnInternal(current.getLocation(), Creeper.class, SpawnReason.CUSTOM, c -> {});
            current.addPassenger(next);
            current = next;
        }
    }
}
