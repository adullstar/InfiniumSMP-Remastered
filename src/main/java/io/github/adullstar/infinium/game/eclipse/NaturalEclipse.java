package io.github.adullstar.infinium.game.eclipse;

import io.github.adullstar.infinium.InfiniumSMP;
import io.github.adullstar.infinium.api.json.data.GameData;
import io.github.adullstar.infinium.api.utils.Registrable;
import io.github.adullstar.infinium.game.eclipse.event.StartEclipseEvent;
import io.github.adullstar.infinium.game.eclipse.event.StopEclipseEvent;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.scheduler.BukkitTask;

import java.util.concurrent.ThreadLocalRandom;

@Registrable
public class NaturalEclipse implements Listener {

    private static long nextEclipseMillis = 0L;
    private static BukkitTask checkTask = null;

    public static void load() {
        GameData data = InfiniumSMP.getInstance().getDataManager().getGameData();
        long savedRemaining = data.getNaturalEclipseIn();

        if (savedRemaining > 0L) {
            nextEclipseMillis = System.currentTimeMillis() + savedRemaining;
            ensureTaskRunning();
        } else if (!EclipseManager.isActive()) {
            scheduleNextNaturalEclipse();
        }
    }

    public static void scheduleNextNaturalEclipse() {
        long randomDays = ThreadLocalRandom.current().nextLong(3, 8); // 3 a 7 días
        long delayMillis = randomDays * 24L * 3_600_000L;
        nextEclipseMillis = System.currentTimeMillis() + delayMillis;
        ensureTaskRunning();
    }

    public static void scheduleInSeconds(long seconds) {
        nextEclipseMillis = System.currentTimeMillis() + Math.max(1L, seconds) * 1000L;
        ensureTaskRunning();
    }

    private static void ensureTaskRunning() {
        if (checkTask != null && !checkTask.isCancelled()) return;

        checkTask = Bukkit.getScheduler().runTaskTimer(InfiniumSMP.getInstance(), () -> {
            if (nextEclipseMillis <= 0L) return;
            if (EclipseManager.isActive()) return;

            long now = System.currentTimeMillis();
            if (now >= nextEclipseMillis) {
                nextEclipseMillis = 0L;
                cancelTask();
                EclipseManager.start(1.0D, true);
            }
        }, 20L, 20L);
    }

    @EventHandler
    public void onStartEclipse(StartEclipseEvent event) {
        cancelTask();
    }

    @EventHandler
    public void onStopEclipse(StopEclipseEvent event) {
        if (event.getReason() == StopEclipseEvent.StopReason.NATURAL) {
            scheduleNextNaturalEclipse();
        }
    }

    public static void disable() {
        long remaining = nextEclipseMillis > 0L
                ? Math.max(0L, nextEclipseMillis - System.currentTimeMillis())
                : 0L;

        GameData data = InfiniumSMP.getInstance().getDataManager().getGameData();
        data.setNaturalEclipseIn(remaining);
        cancelTask();
    }

    private static void cancelTask() {
        if (checkTask != null) {
            checkTask.cancel();
            checkTask = null;
        }
    }
}