package io.github.adullstar.infinium.game.mobs.spawn;



import io.github.adullstar.infinium.api.mobcap.InfiniumMobCap.InfiniumMob;
import io.github.adullstar.infinium.game.mobs.spawnCustomCreatures;
import org.bukkit.entity.*;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;

import java.util.concurrent.ThreadLocalRandom;

public final class EndSpawns {

    private static final SpawnHelper.Day35Profile DAY35_PROFILE = new SpawnHelper.Day35Profile(
            90, 90, 90, 15, 20, false, true, true
    );

    private EndSpawns() {}

    public static LivingEntity handle(CreatureSpawnEvent event, long day) {
        LivingEntity ent = event.getEntity();
        EntityType type = ent.getType();
        SpawnReason reason = event.getSpawnReason();
        ThreadLocalRandom rng = ThreadLocalRandom.current();

        if (day < 35) {
            EntityType target = type;
            if (reason == SpawnReason.NATURAL) {
                target = switch (rng.nextInt(12)) {
                    case 0 -> EntityType.PILLAGER;
                    case 1 -> EntityType.CREEPER;
                    case 2 -> EntityType.ENDERMAN;
                    case 3 -> EntityType.SKELETON;
                    case 4 -> EntityType.SHULKER;
                    default -> EntityType.ZOMBIE;
                };
            }

            if (target == EntityType.CHICKEN) {
                event.setCancelled(true);
                return null;
            }

            boolean needsSpawn = target != type;
            return switch (target) {
                case ENDERMAN -> SpawnHelper.convert(event, Enderman.class, needsSpawn, InfiniumMob.VOID_ENDERMAN, reason, spawnCustomCreatures::VoidEnderman);
                case PILLAGER -> SpawnHelper.convert(event, Pillager.class, needsSpawn, InfiniumMob.VOID_RAIDER, reason, spawnCustomCreatures::VoidRaider);
                case SKELETON -> SpawnHelper.convert(event, Skeleton.class, needsSpawn, InfiniumMob.VOID_SKELETON, reason, spawnCustomCreatures::VoidSkeleton);
                case CREEPER -> SpawnHelper.convert(event, Creeper.class, needsSpawn, InfiniumMob.VOID_CREEPER, reason, spawnCustomCreatures::VoidCreeper);
                case SHULKER -> SpawnHelper.convert(event, Shulker.class, needsSpawn, InfiniumMob.VOID_SHULKER, reason, spawnCustomCreatures::VoidShulker);
                case SPIDER -> SpawnHelper.convert(event, Spider.class, needsSpawn, InfiniumMob.VOID_SPIDER, reason, spawnCustomCreatures::VoidSpider);
                case ZOMBIE -> SpawnHelper.convert(event, Zombie.class, needsSpawn, InfiniumMob.VOID_ZOMBIE, reason, spawnCustomCreatures::VoidZombie);
                case GHAST -> SpawnHelper.convert(event, Ghast.class, needsSpawn, InfiniumMob.VOID_GHAST, reason, spawnCustomCreatures::VoidGhast);
                default -> ent;
            };
        }

        EntityType target = type;
        if (reason == SpawnReason.NATURAL) {
            target = switch (rng.nextInt(35)) {
                case 0 -> EntityType.GHAST;
                case 1 -> EntityType.HOGLIN;
                case 2 -> EntityType.PIGLIN_BRUTE;
                case 4 -> EntityType.SHULKER;
                case 6 -> EntityType.BLAZE;
                case 7 -> EntityType.WITHER_SKELETON;
                case 8 -> EntityType.EVOKER;
                case 9 -> EntityType.VINDICATOR;
                case 10 -> EntityType.PILLAGER;
                case 11 -> EntityType.RAVAGER;
                case 12 -> EntityType.ZOMBIE;
                case 13 -> EntityType.SPIDER;
                case 14 -> EntityType.CREEPER;
                case 15 -> EntityType.SKELETON;
                default -> type;
            };
        }

        return SpawnHelper.applyDay35(event, target, reason, rng, DAY35_PROFILE);
    }
}
