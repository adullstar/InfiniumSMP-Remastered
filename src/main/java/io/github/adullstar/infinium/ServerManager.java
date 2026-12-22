package io.github.adullstar.infinium;

import io.github.adullstar.infinium.game.data.DataManager;
import io.github.adullstar.infinium.game.eclipse.EclipseManager;
import io.github.adullstar.infinium.game.eclipse.NaturalEclipse;
import io.github.adullstar.infinium.game.player.InfiniumPlayer;
import io.github.adullstar.infinium.game.world.WorldsManager;
import lombok.Getter;
import org.bukkit.Bukkit;

import java.util.HashMap;
import java.util.UUID;
import java.util.logging.Level;

public class ServerManager {

    private final @Getter HashMap<UUID, InfiniumPlayer> players = new HashMap<>();
    private final InfiniumSMP instance;
    private int TICK_TASK_ID;
    private int SECOND_TASK_ID;
    private int playerTaskCooldown = 10;

    public ServerManager(InfiniumSMP instance) {
        this.instance = instance;
    }

    public void load() {

        try {
            WorldsManager.loadsAndCreateWorlds();
        } catch (RuntimeException exception) {
            instance.getLogger().log(Level.SEVERE, "No se han podido inicializar todos los mundos, apagando plugin...", exception);
            Bukkit.getPluginManager().disablePlugin(instance);
        }

        EclipseManager.load();
        NaturalEclipse.load();

        task();
    }

    public void disable() {
        players.values().forEach(InfiniumPlayer::disable);
        Bukkit.getScheduler().cancelTask(TICK_TASK_ID);
        Bukkit.getScheduler().cancelTask(SECOND_TASK_ID);
    }


    public void task() {
        TICK_TASK_ID = Bukkit.getScheduler().scheduleSyncRepeatingTask(instance, () -> {

            if (Bukkit.getOnlinePlayers().isEmpty()) return;

            players.values().forEach(infiniumPlayer -> {
                if (isOnCooldown()) infiniumPlayer.actionBarTick();
            });



        }, 0, 1L);

        SECOND_TASK_ID = Bukkit.getScheduler().scheduleSyncRepeatingTask(instance, () -> {
            if (Bukkit.getOnlinePlayers().isEmpty()) return;

            players.values().forEach(InfiniumPlayer::checkSanityTick);
        }, 0, 5L);

    }

    private boolean isOnCooldown() {
        playerTaskCooldown--;
        if (playerTaskCooldown == 0) {
            playerTaskCooldown = 10;
            return true;
        }
        return false;
    }

}
