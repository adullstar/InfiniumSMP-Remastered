package io.github.adullstar.infinium.game.listeners;

import io.github.adullstar.infinium.InfiniumSMP;
import io.github.adullstar.infinium.api.utils.ChatFormatter;
import io.github.adullstar.infinium.api.utils.PersistentData;
import io.github.adullstar.infinium.api.utils.Registrable;
import io.github.adullstar.infinium.game.mobs.spawnCustomCreatures;
import io.github.adullstar.infinium.game.player.InfiniumPlayer;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.EntityEffect;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.entity.Wither;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityResurrectEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.concurrent.ThreadLocalRandom;

import static io.github.adullstar.infinium.api.utils.ChatFormatter.DEATH_MESSAGE_COLOR;

@Registrable
public class PlayerListeners implements Listener {

    private enum TotemType {VANILLA, VOID, MAGMA}


    @EventHandler
    public void onDeath (PlayerDeathEvent event) {
        Player player = event.getPlayer();
        Location location = player.getLocation();

        String colorDeath = ChatFormatter.DEATH_COLOR_ANIMATION.get(6);
        Component deathMessage = ChatFormatter.component(DEATH_MESSAGE_COLOR +"El jugador " + colorDeath + "&l" + player.getName() + DEATH_MESSAGE_COLOR + " sucumbio ante el Vacio Infinito");
        Component locationMessage = ChatFormatter.component(String.format("&7X: %d | Y: %d | Z: %d"
                , location.getBlockX(), location.getBlockY(), location.getBlockZ()));


        InfiniumSMP.getServerManager().getPlayers().values().forEach(infiniumPlayers -> {
            infiniumPlayers.playSound("player_death", 10, 0.7F);
            infiniumPlayers.sendMessage(deathMessage);
            infiniumPlayers.sendMessage(locationMessage);
            infiniumPlayers.animation(player);
        });

    }

    @EventHandler
    public void onTotemUse (EntityResurrectEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (event.getHand() == null) return;
        int day = InfiniumSMP.getInstance().getDataManager().getGameData().getDay();

        InfiniumPlayer infiniumPlayer = InfiniumPlayer.getPlayer(player);
        infiniumPlayer.addSanity(-40);

        var data = infiniumPlayer.getPlayerData();
        int usedTotems = data.getUsedTotems() + 1;
        String totemTypeString = "&c&lTótem de la inmortalidad";
        String usedTotemsString = String.valueOf(usedTotems);
        TotemType type = getTotemType(player.getEquipment().getItem(event.getHand()));
        switch (type) {
            case VANILLA -> {
                if (day >= 42) {
                    usedTotemsString = String.format("#%02d, #%02d, #%02d, #%02d, y #%02d", usedTotems, usedTotems+1, usedTotems+2, usedTotems+3, usedTotems+4);
                    usedTotems += 4;

                    for (int i = 1; i <= 4; i++)
                        Bukkit.getScheduler().runTaskLater(InfiniumSMP.getInstance(), () -> player.playEffect(EntityEffect.PROTECTED_FROM_DEATH), i*20);
                }
            }
            case VOID -> {
                totemTypeString = "&b&lVoid Tótem";
                usedTotemsString = String.format("#%02d, #%02d, y #%02d", usedTotems, usedTotems+1, usedTotems+2);
                usedTotems += 2;
                Bukkit.getScheduler().runTask(InfiniumSMP.getInstance(), () -> player.addPotionEffect(new PotionEffect(PotionEffectType.LUCK, 20 * 10, 0)));
            }

            case MAGMA -> {
                totemTypeString = "&6&lMagma Totem";
                Bukkit.getScheduler().scheduleSyncDelayedTask(InfiniumSMP.getInstance(), () -> player.addPotionEffect(new PotionEffect(PotionEffectType.RESISTANCE, 20 * 10, 3)), 1);
            }
        }
        data.setUsedTotems(usedTotems);
        String totemMessage = String.format("&8&lEl jugador &5&l%s &8ha consumido un %s &8(%s) &7| Razon: %s"
        , player.getName(), totemTypeString, usedTotemsString , ChatFormatter.getLastCause(player.getLastDamageCause()));
        Bukkit.broadcast(ChatFormatter.prefix.append(ChatFormatter.component(totemMessage)));
        applyTotemDebuffs(player, usedTotems);
    }

    @EventHandler
    public void onJoin (PlayerJoinEvent event) {
        InfiniumPlayer player = new InfiniumPlayer(event.getPlayer());
        InfiniumSMP.getServerManager().getPlayers().put(event.getPlayer().getUniqueId(), player);
    }

    @EventHandler
    public void onQuit (PlayerQuitEvent event) {
        InfiniumPlayer.getPlayer(event.getPlayer()).quit();
    }


    private boolean randomEffect() {
        return ThreadLocalRandom.current().nextBoolean();
    }

    private TotemType getTotemType(ItemStack item) {
        if (!PersistentData.has(item.getItemMeta(),"TOTEM_TYPE", PersistentDataType.STRING)) return TotemType.VANILLA;
        return (PersistentData.equals(item.getItemMeta(), "TOTEM_TYPE", PersistentDataType.STRING, "VOID") ? TotemType.VOID : TotemType.MAGMA);
    }

    private void applyTotemDebuffs(Player player, int usedTotems) {
        if (usedTotems >= 5) {
            PotionEffectType effect = randomEffect()
                    ? PotionEffectType.SLOWNESS
                    : PotionEffectType.MINING_FATIGUE;
            int amplifier = effect == PotionEffectType.SLOWNESS ? 3 : 2;
            player.addPotionEffect(new PotionEffect(effect, 20 * 20, amplifier));
        }

        if (usedTotems >= 10) {
            player.removePotionEffect(PotionEffectType.FIRE_RESISTANCE);
            player.removePotionEffect(PotionEffectType.REGENERATION);
            player.removePotionEffect(PotionEffectType.ABSORPTION);

            if (randomEffect()) {
                player.addPotionEffect(new PotionEffect(PotionEffectType.MINING_FATIGUE, 20 * 60, 3));
                player.addPotionEffect(new PotionEffect(PotionEffectType.POISON, 20 * 40, 3));
            }
        }

        if (usedTotems == 15) {
            setTotemDebuff(player, 4);
            player.addPotionEffect(new PotionEffect(PotionEffectType.UNLUCK, 20 * 10, 5));
            applyBlindnessOrWither(player, 20 * 15, 0);
        } else if (usedTotems >= 16) {
            player.addPotionEffect(new PotionEffect(PotionEffectType.UNLUCK, 20 * 10, 5));
            applyBlindnessOrWither(player, 20 * 10, 1);
        }

        if (usedTotems == 20) {
            setTotemDebuff(player, 8);
            if (randomEffect()) {
                player.addPotionEffect(new PotionEffect(PotionEffectType.WEAKNESS, 20 * 60, 4));
                player.addPotionEffect(new PotionEffect(PotionEffectType.LEVITATION, 20 * 4, 0));
            }
        } else if (usedTotems >= 21 && randomEffect()) {
            player.addPotionEffect(new PotionEffect(PotionEffectType.WEAKNESS, 20 * 60, 5));
            player.addPotionEffect(new PotionEffect(PotionEffectType.LEVITATION, 20 * 4, 0));
        }

        if (usedTotems == 25) {
            setTotemDebuff(player, 12);
            player.setSaturation(0);
            player.setExhaustion(Integer.MAX_VALUE);
        } else if (usedTotems >= 26) {
            player.setSaturation(0);
            player.setExhaustion(Integer.MAX_VALUE);
        }

        if (usedTotems >= 30) {
            setTotemDebuff(player, 4 * usedTotems);

            if (randomEffect()) {
                Wither wither = player.getWorld().spawn(player.getLocation(), Wither.class);
                spawnCustomCreatures.MagmaWither(wither);
                Bukkit.broadcast(ChatFormatter.prefix.append(ChatFormatter.component(
                        "&8El jugador &5&l" + player.getName() + " &8ha invocado un &6&lMagma Wither"
                )));
            }
        }
    }

    private void applyBlindnessOrWither(Player player, int blindnessDuration, int blindnessAmplifier) {
        if (randomEffect()) {
            player.addPotionEffect(new PotionEffect(
                    PotionEffectType.BLINDNESS, blindnessDuration, blindnessAmplifier
            ));
        } else {
            player.addPotionEffect(new PotionEffect(PotionEffectType.WITHER, 20 * 20, 1));
        }
    }

    private void setTotemDebuff(Player player, int health) {
        InfiniumPlayer infiniumPlayer = InfiniumPlayer.getPlayer(player);
        infiniumPlayer.getPlayerData().setHealthTotemDebuff(health);
        infiniumPlayer.applyHealthTotemDebuff();
    }
}
