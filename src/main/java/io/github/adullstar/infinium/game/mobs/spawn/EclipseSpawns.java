package io.github.adullstar.infinium.game.mobs.spawn;

import io.github.adullstar.infinium.api.mobcap.InfiniumMobCap.InfiniumMob;
import io.github.adullstar.infinium.game.eclipse.EclipseManager;
import io.github.adullstar.infinium.game.mobs.spawnCustomCreatures;
import io.github.adullstar.infinium.game.world.WorldsManager;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.entity.*;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.concurrent.ThreadLocalRandom;

public final class EclipseSpawns {

    private static final int INF = Integer.MAX_VALUE;

    private EclipseSpawns() {}

    public static void handle(CreatureSpawnEvent event, long day) {
        if (!EclipseManager.isActive()) return;

        LivingEntity ent = event.getEntity();
        World world = ent.getWorld();
        Location loc = event.getLocation();
        ThreadLocalRandom rng = ThreadLocalRandom.current();
        int chance = rng.nextInt(100);

        if (world.equals(WorldsManager.theVoid) && rng.nextInt(300) == 1) {
            for (Entity nearby : ent.getNearbyEntities(25, 25, 25)) {
                if (nearby instanceof Player p) {
                    ent.teleport(p.getLocation());
                    world.playSound(loc, Sound.ENTITY_ENDERMAN_TELEPORT, 10F, 0.8F);
                    return;
                }
            }
        }

        if (ent.getType() == EntityType.PHANTOM && day >= 21 && chance >= 70) {
            SpawnHelper.convert(event, Ghast.class, true, InfiniumMob.NIGHTMARE_GHAST, event.getSpawnReason(), spawnCustomCreatures::NightmareGhast);
            return;
        }

        if (ent instanceof Monster monster) {
            applyEffects(monster, day, chance);
        }
    }

    public static void applyEffects(LivingEntity ent, long day) {
        if (!EclipseManager.isActive() || !(ent instanceof Monster monster)) return;
        applyEffects(monster, day, ThreadLocalRandom.current().nextInt(100));
    }

    private static void applyEffects(Monster monster, long day, int chance) {
        if (day >= 14) {
            monster.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, INF, 1));
            int speedAmp = (day >= 35 && chance == 1) ? 3 : 1;
            monster.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, INF, speedAmp));

            boolean invisible = (day >= 35 && chance >= 85)
                    || (day >= 21 && chance >= 96)
                    || chance == 1;
            if (invisible) {
                monster.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, INF, 0));
            }
        } else if (day >= 7) {
            monster.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, INF, 0));
            monster.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, INF, 0));
        }
    }
}
