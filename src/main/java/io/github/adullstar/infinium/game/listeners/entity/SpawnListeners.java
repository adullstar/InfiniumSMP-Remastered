package io.github.adullstar.infinium.game.listeners.entity;

import io.github.adullstar.infinium.InfiniumSMP;
import io.github.adullstar.infinium.api.mobcap.InfiniumMobCap.InfiniumMob;
import io.github.adullstar.infinium.api.utils.PersistentData;
import io.github.adullstar.infinium.api.utils.Registrable;
import io.github.adullstar.infinium.game.mobs.spawn.*;
import io.github.adullstar.infinium.game.mobs.spawnCustomCreatures;
import org.bukkit.entity.EvokerFangs;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Wither;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.event.entity.EntitySpawnEvent;
import org.bukkit.persistence.PersistentDataType;

import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

@Registrable
public class SpawnListeners implements Listener {

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onEclipseMobSpawn(CreatureSpawnEvent event) {
        if (SpawnHelper.isInternalSpawn()) return;
        EclipseSpawns.handle(event, InfiniumSMP.getInstance().getDataManager().getGameData().getDay());
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onMobSpawn(CreatureSpawnEvent event) {
        if (SpawnHelper.isInternalSpawn()) return;

        LivingEntity ent = event.getEntity();
        SpawnReason reason = event.getSpawnReason();
        if (reason == SpawnReason.CUSTOM) return;
        //if (PersistentData.has(ent, "NO_REPLACE", PersistentDataType.STRING)) return;

        int day = InfiniumSMP.getInstance().getDataManager().getGameData().getDay();

        if (ent instanceof Wither wither) {
            if (reason == SpawnReason.BUILD_WITHER) {
                if (day < 42) {
                    spawnCustomCreatures.ShatteredWither(wither);
                } else {
                    spawnCustomCreatures.MagmaWither(wither);
                }
            }
            return;
        }

        LivingEntity result = switch (ent.getWorld().getName().toLowerCase(Locale.ROOT)) {
            case "world" -> OverworldSpawns.handle(event, day);
            case "world_nether", "nightmare" -> NetherSpawns.handle(event, day);
            case "end_custom", "world_the_end", "the_void" -> EndSpawns.handle(event, day);
            default -> ent;
        };

        if (result != null && result != ent) {
            EclipseSpawns.applyEffects(result, day);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onSpawnEvokerFangs(EntitySpawnEvent event) {
        if (!(event.getEntity() instanceof EvokerFangs fangs)) return;
        LivingEntity owner = fangs.getOwner();
        if (owner == null) return;
        if (!PersistentData.has(owner, InfiniumMob.EXPLOSIVE_SORCERER.name(), PersistentDataType.INTEGER)) return;
        if (ThreadLocalRandom.current().nextInt(100) < 75) return;

        int day = InfiniumSMP.getInstance().getDataManager().getGameData().getDay();
        float power;
        if (day >= 7 && day < 14) power = 2.0F;
        else if (day >= 14 && day < 21) power = 3.0F;
        else if (day >= 21 && day < 42) power = 4.0F;
        else power = 5.0F;

        fangs.getWorld().createExplosion(fangs.getLocation(), power);
    }
}
