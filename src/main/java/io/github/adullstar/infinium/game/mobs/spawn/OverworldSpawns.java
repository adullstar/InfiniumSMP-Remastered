package io.github.adullstar.infinium.game.mobs.spawn;

import io.github.adullstar.infinium.api.mobcap.InfiniumMobCap.InfiniumMob;
import io.github.adullstar.infinium.game.mobs.spawnCustomCreatures;
import org.bukkit.Location;
import org.bukkit.entity.*;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.concurrent.ThreadLocalRandom;

public final class OverworldSpawns {

    private static final int INF = Integer.MAX_VALUE;
    private static final SpawnHelper.Day35Profile DAY35_PROFILE = new SpawnHelper.Day35Profile(
            70, 70, 70, 15, 20, true, false, true
    );

    private OverworldSpawns() {}

    public static LivingEntity handle(CreatureSpawnEvent event, long day) {
        LivingEntity ent = event.getEntity();
        EntityType type = ent.getType();
        Location loc = event.getLocation();
        SpawnReason reason = event.getSpawnReason();
        ThreadLocalRandom rng = ThreadLocalRandom.current();

        // Spawn aleatorio de Magma Wither (Día 42+)
        if (day >= 42 && rng.nextInt(1000) == 1 && !loc.getBlock().isLiquid()) {
            SpawnHelper.spawnInternal(loc, Wither.class, SpawnReason.CUSTOM, w -> {
                spawnCustomCreatures.MagmaWither(w);
                w.getBossBar().setVisible(false);
            });
        }

        // Conversiones persistentes (no chocan con etapas de Día 7/14/35)
        LivingEntity persistent = handlePersistent(event, type, day, reason, rng);
        if (persistent != ent || event.isCancelled()) {
            applyPostEffects(persistent, day);
            return persistent;
        }

        LivingEntity result;
        if (day >= 35) {
            result = handleDay35(event, ent, type, loc.getY(), reason, rng);
        } else if (day >= 14) {
            result = handleDay14To34(event, ent, type, loc.getY(), day, reason);
        } else if (day >= 7) {
            result = handleDay7To13(event, ent, type, reason, rng);
        } else {
            result = ent;
        }

        applyPostEffects(result, day);
        return result;
    }

    private static LivingEntity handlePersistent(
            CreatureSpawnEvent e,
            EntityType type,
            long day,
            SpawnReason reason,
            ThreadLocalRandom rng
    ) {
        if (day >= 7) {
            if (type == EntityType.WITCH) {
                return SpawnHelper.convert(e, Witch.class, false, InfiniumMob.GHOUL_SCIENTIST, reason, spawnCustomCreatures::GhoulScientist);
            }
            if (type == EntityType.VEX) {
                return SpawnHelper.convert(e, Vex.class, false, InfiniumMob.ENTE_ESPIRITUAL, reason, spawnCustomCreatures::EnteEspiritual);
            }
        }

        if (day >= 28) {
            switch (type) {
                case BAT -> {
                    return SpawnHelper.convert(e, Vex.class, true, InfiniumMob.ENTE_ESPIRITUAL, reason, spawnCustomCreatures::EnteEspiritual);
                }
                case GUARDIAN -> {
                    if (rng.nextInt(100) >= 50) return SpawnHelper.convert(e, Squid.class, true, InfiniumMob.NUCLEAR_SQUID, reason, spawnCustomCreatures::nuclearSquid);
                }
                /*ase PUFFERFISH -> {
                    if (rng.nextInt(100) <= 5) {
                        return spawnEmpa(e, reason);
                    }
                } */
                default -> {}
            }
        }

        if (day >= 21) {
            switch (type) {
                case WOLF -> {
                    return SpawnHelper.convert(e, Wolf.class, false, InfiniumMob.EXPLOSIVE_DOG, reason, spawnCustomCreatures::ExplosiveDog);
                }
                case CHICKEN -> {
                    return SpawnHelper.convert(e, Chicken.class, false, InfiniumMob.ABYSSAL_CHICKEN, reason, spawnCustomCreatures::AbyssChicken);
                }
                case DROWNED -> {
                    return SpawnHelper.convert(e, Drowned.class, false, InfiniumMob.FIRENED, reason, spawnCustomCreatures::Firened);
                }
                default -> {}
            }
        }

        if (day >= 14) {
            switch (type) {
                case PUFFERFISH -> {
                    return SpawnHelper.convert(e, PufferFish.class, false, InfiniumMob.LION_FISH, reason, spawnCustomCreatures::LionFish);
                }
                case TROPICAL_FISH, COD, SALMON -> {
                    return SpawnHelper.convert(e, PufferFish.class, true, InfiniumMob.LION_FISH, reason, spawnCustomCreatures::LionFish);
                }
                case SQUID -> {
                    return SpawnHelper.convert(e, Squid.class, false, InfiniumMob.NUCLEAR_SQUID, reason, spawnCustomCreatures::nuclearSquid);
                }
                case GLOW_SQUID -> {
                    return SpawnHelper.convert(e, Squid.class, true, InfiniumMob.NUCLEAR_SQUID, reason, spawnCustomCreatures::nuclearSquid);
                }
                default -> {}
            }
        }

        return e.getEntity();
    }

    private static LivingEntity handleDay35(
            CreatureSpawnEvent e,
            LivingEntity ent,
            EntityType type,
            double y,
            SpawnReason reason,
            ThreadLocalRandom rng
    ) {
        EntityType target = type;

        if (reason == SpawnReason.NATURAL) {
            boolean skipPool = (ent instanceof WaterMob && rng.nextInt(50) != 1)
                    || (ent instanceof Guardian && rng.nextInt(50) != 1)
                    || ent instanceof Phantom;

            if (!skipPool) {
                target = switch (rng.nextInt(30)) {
                    case 0 -> (y >= 65) ? EntityType.GHAST : EntityType.BLAZE;
                    case 1 -> EntityType.HOGLIN;
                    case 2 -> EntityType.PIGLIN_BRUTE;
                    case 4 -> EntityType.SHULKER;
                    case 5 -> (y >= 65) ? (rng.nextInt(100) >= 50 ? EntityType.MAGMA_CUBE : EntityType.HOGLIN) : null;
                    case 6 -> EntityType.BLAZE;
                    case 7 -> EntityType.WITHER_SKELETON;
                    case 8 -> EntityType.EVOKER;
                    case 9 -> EntityType.VINDICATOR;
                    case 10 -> EntityType.PILLAGER;
                    case 11 -> EntityType.RAVAGER;
                    default -> type;
                };

                if (target == null) {
                    e.setCancelled(true);
                    return null;
                }
            }
        }

        return SpawnHelper.applyDay35(e, target, reason, rng, DAY35_PROFILE);
    }

    private static LivingEntity handleDay14To34(
            CreatureSpawnEvent e,
            LivingEntity ent,
            EntityType type,
            double y,
            long day,
            SpawnReason reason
    ) {
        return switch (type) {
            case PILLAGER -> SpawnHelper.convert(e, Pillager.class, false, InfiniumMob.RAIDER, reason, spawnCustomCreatures::Raider);
            case EVOKER -> SpawnHelper.convert(e, Evoker.class, false, InfiniumMob.EXPLOSIVE_SORCERER, reason, spawnCustomCreatures::ExplosiveSorcerer);
            case VINDICATOR -> SpawnHelper.convert(e, Vindicator.class, false, InfiniumMob.BERSERKER, reason, spawnCustomCreatures::Berserker);
            case RAVAGER -> SpawnHelper.convert(e, Ravager.class, false, InfiniumMob.BERSERKER_BEAST, reason, spawnCustomCreatures::BerserkerBeast);
            case ZOMBIE -> SpawnHelper.convert(e, Zombie.class, false, InfiniumMob.GHOUL_ZOMBIE, reason, spawnCustomCreatures::GhoulZombie);
            case HUSK, ZOMBIE_VILLAGER -> SpawnHelper.convert(e, Zombie.class, true, InfiniumMob.GHOUL_ZOMBIE, reason, spawnCustomCreatures::GhoulZombie);
            case CREEPER -> (day >= 28 && y <= 40)
                    ? SpawnHelper.convert(e, Creeper.class, false, InfiniumMob.BLACK_HOLE, reason, spawnCustomCreatures::BlackHole)
                    : SpawnHelper.convert(e, Creeper.class, false, InfiniumMob.GHOUL_CREEPER, reason, spawnCustomCreatures::GhoulCreeper);
            case ENDERMAN -> SpawnHelper.convert(e, Enderman.class, false, InfiniumMob.GHOUL_ENDERMAN, reason, spawnCustomCreatures::GhoulEnderman);
            case PHANTOM -> SpawnHelper.convert(e, Phantom.class, false, InfiniumMob.GHOUL_PHANTOM, reason, spawnCustomCreatures::GhoulPhantom);
            case SPIDER -> SpawnHelper.convert(e, Spider.class, false, InfiniumMob.GHOUL_SPIDER, reason, spawnCustomCreatures::GhoulSpider);
            case CAVE_SPIDER -> SpawnHelper.convert(e, Spider.class, true, InfiniumMob.GHOUL_SPIDER, reason, spawnCustomCreatures::GhoulSpider);
            case SKELETON, STRAY -> (reason == SpawnReason.NATURAL)
                    ? SpawnHelper.convert(e, WitherSkeleton.class, true, InfiniumMob.GHOUL_SKELETON, reason, spawnCustomCreatures::GhoulSkeleton)
                    : ent;
            case PIGLIN, ZOMBIFIED_PIGLIN -> (day >= 28)
                    ? SpawnHelper.convert(e, PiglinBrute.class, true, InfiniumMob.NIGHTMARE_BRUTE, reason, spawnCustomCreatures::NightmareBrute)
                    : ent;
            case SLIME -> {
                if (day >= 21 && reason != SpawnReason.SLIME_SPLIT && ent instanceof Slime slime) {
                    slime.setSize(slime.getSize() * 3);
                }
                yield ent;
            }
            default -> ent;
        };
    }

    private static LivingEntity handleDay7To13(
            CreatureSpawnEvent e,
            LivingEntity ent,
            EntityType type,
            SpawnReason reason,
            ThreadLocalRandom rng
    ) {
        switch (type) {
            case PILLAGER -> {
                return SpawnHelper.convert(e, Pillager.class, false, InfiniumMob.RAIDER, reason, spawnCustomCreatures::Raider);
            }
            case EVOKER -> {
                return SpawnHelper.convert(e, Evoker.class, false, InfiniumMob.EXPLOSIVE_SORCERER, reason, spawnCustomCreatures::ExplosiveSorcerer);
            }
            case VINDICATOR -> {
                return SpawnHelper.convert(e, Vindicator.class, false, InfiniumMob.BERSERKER, reason, spawnCustomCreatures::Berserker);
            }
            case RAVAGER -> {
                return SpawnHelper.convert(e, Ravager.class, false, InfiniumMob.BERSERKER_BEAST, reason, spawnCustomCreatures::BerserkerBeast);
            }
            default -> {}
        }

        if (rng.nextInt(100) >= 80) {
            return switch (type) {
                case SKELETON, STRAY -> (reason == SpawnReason.NATURAL)
                        ? SpawnHelper.convert(e, WitherSkeleton.class, true, InfiniumMob.GHOUL_SKELETON, reason, spawnCustomCreatures::GhoulSkeleton)
                        : ent;
                case ZOMBIE -> SpawnHelper.convert(e, Zombie.class, false, InfiniumMob.GHOUL_ZOMBIE, reason, spawnCustomCreatures::GhoulZombie);
                case CREEPER -> SpawnHelper.convert(e, Creeper.class, false, InfiniumMob.GHOUL_CREEPER, reason, spawnCustomCreatures::GhoulCreeper);
                case ENDERMAN -> SpawnHelper.convert(e, Enderman.class, false, InfiniumMob.GHOUL_ENDERMAN, reason, spawnCustomCreatures::GhoulEnderman);
                case PHANTOM -> SpawnHelper.convert(e, Phantom.class, false, InfiniumMob.GHOUL_PHANTOM, reason, spawnCustomCreatures::GhoulPhantom);
                case SPIDER -> SpawnHelper.convert(e, Spider.class, false, InfiniumMob.GHOUL_SPIDER, reason, spawnCustomCreatures::GhoulSpider);
                case CAVE_SPIDER -> SpawnHelper.convert(e, Spider.class, true, InfiniumMob.GHOUL_SPIDER, reason, spawnCustomCreatures::GhoulSpider);
                default -> ent;
            };
        }

        return switch (type) {
            case CREEPER -> SpawnHelper.convert(e, Creeper.class, false, InfiniumMob.POWERED_CREEPER, reason, spawnCustomCreatures::PoweredCreeper);
            case SKELETON -> SpawnHelper.convert(e, Skeleton.class, false, InfiniumMob.POWER_XXV_SKELETON, reason, spawnCustomCreatures::PowerXXVSkeleton);
            default -> ent;
        };
    }

    private static void applyPostEffects(LivingEntity ent, long day) {
        if (ent == null) return;

        if (day >= 42) {
            if (ent.getType() == EntityType.CREEPER) {
                ent.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, INF, 4));
            } else if (ent instanceof Enderman enderman) {
                for (Entity nearby : enderman.getNearbyEntities(40, 40, 40)) {
                    if (nearby instanceof Player p) {
                        enderman.setTarget(p);
                        break;
                    }
                }
            }
        }

        if (day >= 56 && ent instanceof Mob mob) {
            mob.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, INF, 2));
            mob.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, INF, 2));
            mob.addPotionEffect(new PotionEffect(PotionEffectType.STRENGTH, INF, 2));
        }
    }
}
