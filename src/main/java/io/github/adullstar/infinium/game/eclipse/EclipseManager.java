package io.github.adullstar.infinium.game.eclipse;

import io.github.adullstar.infinium.InfiniumSMP;
import io.github.adullstar.infinium.api.json.data.GameData;
import io.github.adullstar.infinium.api.utils.ChatFormatter;
import io.github.adullstar.infinium.api.utils.Registrable;
import io.github.adullstar.infinium.game.eclipse.event.StartEclipseEvent;
import io.github.adullstar.infinium.game.eclipse.event.StopEclipseEvent;
import io.github.adullstar.infinium.game.world.WorldsManager;
import lombok.Getter;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.title.Title;
import org.bukkit.Bukkit;
import org.bukkit.GameRules;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.scheduler.BukkitTask;

import java.time.Duration;
import java.util.List;

@Registrable
public class EclipseManager implements Listener {

    @Getter
    private static final BossBar bossBar = BossBar.bossBar(
            ChatFormatter.component("&8&l&k? &7&lEclipse Solar &8&l&k?: &60:00:00 &6&l☀"),
            1.0f,
            BossBar.Color.PURPLE,
            BossBar.Overlay.NOTCHED_6
    );

    private static BukkitTask tickTask = null;
    private static BukkitTask deathTriggerTask = null;

    private static long endTimeMillis = 0L;
    private static long totalDurationMillis = 0L;
    private static int animTick = 0;
    private static boolean uhcAppliedDuringEclipse = false;

    public static void start(double hours) {
        start(hours, false);
    }

    public static void start(double hours, boolean natural) {
        long now = System.currentTimeMillis();
        if (hours <= 0) hours = 0.5D;
        long addedMillis = (long) (hours * 3_600_000.0D);

        boolean wasActive = isActive(now);
        if (!wasActive) {
            endTimeMillis = now;
            totalDurationMillis = 0L;
            animTick = 0;

            World overworld = WorldsManager.overWorld;
            if (overworld != null) {
                overworld.setTime(18000L);
                overworld.setGameRule(GameRules.ADVANCE_TIME, false);
            }

            Bukkit.getPluginManager().callEvent(new StartEclipseEvent(natural));
            applyStartEffects();
        }

        endTimeMillis += addedMillis;
        totalDurationMillis += addedMillis;

        updateBossBar(now);
        ensureTaskRunning();
    }

    private static void applyStartEffects() {
        for (Player p : Bukkit.getOnlinePlayers()) {
            bossBar.addViewer(p);
            p.playSound(p.getLocation(), "eclipse_start", 5.0f, 0.05f);
        }

        Title title = Title.title(
                ChatFormatter.component("&8&l&k? &7Eclipse Solar &8&l&k?"),
                ChatFormatter.component("&8Se ha activado un &7Eclipse Solar"),
                Title.Times.times(Duration.ofSeconds(1), Duration.ofSeconds(6), Duration.ofSeconds(4))
        );
        Bukkit.getServer().showTitle(title);

        int day = InfiniumSMP.getInstance().getDataManager().getGameData().getDay();
        if (day >= 42) {
            uhcAppliedDuringEclipse = true;
            setNaturalRegenerationAllWorlds(false);
            Bukkit.broadcast(ChatFormatter.component("&8Se ha activado el modo &4UHC!"));
        }
    }

    private static void ensureTaskRunning() {
        if (tickTask != null && !tickTask.isCancelled()) return;

        tickTask = Bukkit.getScheduler().runTaskTimer(InfiniumSMP.getInstance(), () -> {
            long now = System.currentTimeMillis();
            long remaining = getRemainingMillis(now);

            if (remaining <= 0L || totalDurationMillis <= 0L) {
                end(StopEclipseEvent.StopReason.NATURAL);
                return;
            }

            updateBossBar(now);
            animTick++;
            if (animTick >= 21) animTick = 0;
        }, 0L, 20L);
    }

    private static void updateBossBar(long now) {
        long remaining = Math.max(0L, getRemainingMillis(now));
        float progress = totalDurationMillis > 0L
                ? (float) Math.clamp((double) remaining / totalDurationMillis, 0.0d, 1.0d)
                : 0.0f;

        String sunIcon = (animTick <= 10) ? " &6&l☀" : " &8&l☀";
        String formatted = formatDuration(remaining);

        bossBar.color(BossBar.Color.PURPLE);
        bossBar.overlay(BossBar.Overlay.NOTCHED_6);
        bossBar.progress(progress);
        bossBar.name(ChatFormatter.component("&8&l&k? &7&lEclipse Solar &8&l&k?: &6" + formatted + sunIcon));
    }

    public static void end() {
        end(StopEclipseEvent.StopReason.MANUAL);
    }

    public static void end(StopEclipseEvent.StopReason reason) {
        if (tickTask != null) {
            tickTask.cancel();
            tickTask = null;
        }

        endTimeMillis = 0L;
        totalDurationMillis = 0L;
        animTick = 0;

        World overworld = WorldsManager.overWorld;
        if (overworld != null) {
            if (InfiniumSMP.getInstance().getDataManager().getGameData().getDay() < 35) {
                overworld.setGameRule(GameRules.ADVANCE_TIME, true);
            } else {
                overworld.setGameRule(GameRules.ADVANCE_TIME, false);
                overworld.setTime(18000L);
            }
        }

        if (uhcAppliedDuringEclipse) {
            setNaturalRegenerationAllWorlds(true);
            uhcAppliedDuringEclipse = false;
        }

        for (Player p : Bukkit.getOnlinePlayers()) {
            bossBar.removeViewer(p);
            p.playSound(p.getLocation(), Sound.ITEM_TRIDENT_RETURN, 100.0f, 0.02f);
        }

        bossBar.progress(0.0f);
        Bukkit.getPluginManager().callEvent(new StopEclipseEvent(reason));
    }

    public static void load() {
        GameData data = InfiniumSMP.getInstance().getDataManager().getGameData();
        long savedRemaining = Math.max(0L, data.getEclipseEnds());
        long savedTotal = Math.max(0L, data.getEclipseTotalTime());

        if (savedRemaining > 0L) {
            long now = System.currentTimeMillis();
            endTimeMillis = now + savedRemaining;
            totalDurationMillis = Math.max(savedTotal, savedRemaining);

            World overworld = WorldsManager.overWorld;
            if (overworld != null) {
                overworld.setGameRule(GameRules.ADVANCE_TIME, false);
                overworld.setTime(18000L);
            }

            Bukkit.getOnlinePlayers().forEach(bossBar::addViewer);
            updateBossBar(now);
            ensureTaskRunning();
        }
    }

    public static void disable() {
        long remaining = Math.max(0L, getRemainingMillis(System.currentTimeMillis()));

        GameData data = InfiniumSMP.getInstance().getDataManager().getGameData();
        data.setEclipseEnds(remaining);
        data.setEclipseTotalTime(remaining > 0L ? totalDurationMillis : 0L);

        if (tickTask != null) {
            tickTask.cancel();
            tickTask = null;
        }
        if (deathTriggerTask != null) {
            deathTriggerTask.cancel();
            deathTriggerTask = null;
        }

        for (Player p : Bukkit.getOnlinePlayers()) {
            bossBar.removeViewer(p);
        }

        if (remaining > 0L) {
            Bukkit.getPluginManager().callEvent(new StopEclipseEvent(StopEclipseEvent.StopReason.DISABLE));
        }
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        if (isActive()) {
            bossBar.addViewer(event.getPlayer());
        }
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        bossBar.removeViewer(event.getPlayer());
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        if (deathTriggerTask != null && !deathTriggerTask.isCancelled()) {
            return;
        }

        deathTriggerTask = Bukkit.getScheduler().runTaskLater(InfiniumSMP.getInstance(), () -> {
            deathTriggerTask = null;
            int day = InfiniumSMP.getInstance().getDataManager().getGameData().getDay();
            double hours = calculateDeathEclipseHours(day);
            start(hours, false);
        }, (long) (20 * 12.55F));
    }

    private static double calculateDeathEclipseHours(int day) {
        if (day <= 0 || day % 7 == 0) return 0.5D;
        int mod = day % 7;
        return (day < 7) ? day : (mod - 0.5D);
    }

    private static void setNaturalRegenerationAllWorlds(boolean value) {

        for (World world : WorldsManager.worlds) {
            if (world != null) {
                world.setGameRule(GameRules.NATURAL_HEALTH_REGENERATION, value);
            }
        }
    }


    public static long getRemainingMillis(long now) {
        return endTimeMillis - now;
    }

    public static boolean isActive() {
        return isActive(System.currentTimeMillis());
    }

    public static boolean isActive(long now) {
        return endTimeMillis > now;
    }

    public static String getTime() {
        long now = System.currentTimeMillis();
        return isActive(now) ? formatDuration(getRemainingMillis(now)) : " ";
    }

    private static String formatDuration(long millis) {
        long segs = Math.max(0L, millis) / 1000L;
        long days = segs / 86400L;
        long hours = (segs % 86400L) / 3600L;
        long mins = (segs % 3600L) / 60L;
        segs %= 60L;
        return (days > 0L ? String.format("%02d:", days) : "")
                + String.format("%02d:%02d:%02d", hours, mins, segs);
    }
}