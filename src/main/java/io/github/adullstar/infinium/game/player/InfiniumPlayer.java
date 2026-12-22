package io.github.adullstar.infinium.game.player;

import io.github.adullstar.infinium.InfiniumSMP;
import io.github.adullstar.infinium.api.animation.Animation;
import io.github.adullstar.infinium.api.json.JsonConfig;
import io.github.adullstar.infinium.api.json.Restorable;
import io.github.adullstar.infinium.api.json.data.PlayerData;
import io.github.adullstar.infinium.api.utils.ChatFormatter;
import io.github.adullstar.infinium.api.utils.PersistentData;
import io.github.adullstar.infinium.game.world.WorldsManager;
import lombok.Getter;
import lombok.Setter;
import net.kyori.adventure.text.Component;
import org.bukkit.*;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.concurrent.ThreadLocalRandom;

@Getter
public class InfiniumPlayer implements Restorable {


    public static InfiniumPlayer getPlayer(Player player) {
        if (InfiniumSMP.getServerManager().getPlayers().containsKey(player.getUniqueId())) {
            return InfiniumSMP.getServerManager().getPlayers().get(player.getUniqueId());
        }
        InfiniumPlayer infiniumPlayer = new InfiniumPlayer(player);
        InfiniumSMP.getServerManager().getPlayers().put(player.getUniqueId(), infiniumPlayer);
        return infiniumPlayer;
    }


    private final Player player;
    private PlayerData playerData;
    private @Setter JsonConfig playerDataJson;

    private int regenerationCooldown = 1;
    private int fullHealthCooldown = 12;
    private int nearMonstersCooldown = 5;
    private int nightOutdoorCooldown = 9;


    public InfiniumPlayer(Player player) {
        this.player = player;

        try {
            this.playerDataJson = JsonConfig.playerConfig(player.getUniqueId()+".json", InfiniumSMP.getInstance());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        restore(playerDataJson);

        applyHealthTotemDebuff();
    }


    public void animation(Player died) {
        if (playerData.getAnimationType().equals(Animation.AnimationType.ANIMATION)) {
            Animation.initImageTo(player);
        } else {
            Animation.initTitleTo(player, died);
        }
    }

    public void checkSanityTick() {
        long day = InfiniumSMP.getInstance().getDataManager().getGameData().getDay();

        int regenerationEffect = (player.hasPotionEffect(PotionEffectType.REGENERATION) ? player.getPotionEffect(PotionEffectType.REGENERATION).getAmplifier() + 1 : 0);

        if (regenerationEffect > 0) {
            regenerationCooldown--;
            if (regenerationCooldown == 0) {
                regenerationCooldown = 5;

                if (day <  28) {
                    addSanity(3);
                } else {
                    if (ThreadLocalRandom.current().nextInt(100) + 1 <= 20) addSanity(1);
                }
            }
        } else if (regenerationCooldown != 5) regenerationCooldown++;


        AttributeInstance maxHealthAttr = player.getAttribute(Attribute.MAX_HEALTH);

        if (player.getHealth() >= maxHealthAttr.getValue()) {
            fullHealthCooldown--;

            if (fullHealthCooldown == 0) {
                fullHealthCooldown = 60;
                addSanity(5);
            }
        } else if (fullHealthCooldown != 60) fullHealthCooldown++;


        double radius = 7.5d;
        short nearMonsters = 0;
        for (Monster monster : player.getLocation().getNearbyEntitiesByType(Monster.class, radius, radius, radius))
            if (!monster.isDead() && monster.isValid()) nearMonsters++;

        if (nearMonsters > 10) {
            nearMonstersCooldown--;

            if (nearMonstersCooldown == 0) {
                nearMonstersCooldown = 5;
                addSanity(-(ThreadLocalRandom.current().nextInt(12) + 2));
            }
        } else if(nearMonstersCooldown != 25) nearMonstersCooldown++;


        if (day >= 35 && player.getWorld().equals(WorldsManager.overWorld)) {
            long time = player.getWorld().getTime();

            if (time >= 13085 && time < 23000) {
                nightOutdoorCooldown--;

                if (nightOutdoorCooldown == 0) {
                    nightOutdoorCooldown = 45;

                    if (InfiniumSMP.getInstance().getDataManager().getGameData().getDay() >= 35) addSanity(-10);
                    else addSanity(-5);

                }
            } else {
                nightOutdoorCooldown = 45;
            }
        }

    }

    public void actionBarTick() {
        int sanity = playerData.getSanity();
        Integer curse = PersistentData.get(player, "CURSE", PersistentDataType.INTEGER);
        Component component;
        if (curse != null && curse != 0) {

            component = ChatFormatter.component("&5&l|| &5&k&l??? &c&lMaldición del Vacio &5&k&l??? &5&l||");

        } else {

            component = ChatFormatter.component("&8&l[&9Cordura&8&l]&7: " + colorSanityActionBar(sanity) + sanity + "%");
            PotionEffect unLuck = player.getPotionEffect(PotionEffectType.UNLUCK);

            if (unLuck != null) component = component.append(ChatFormatter.component(" &8|| &8&l[&4Locura&8&l]&7: " + (unLuck.getAmplifier() + 1)));

        }

        player.sendActionBar(component);
    }

    public void quit() {
        disable();
        InfiniumSMP.getServerManager().getPlayers().remove(player.getUniqueId());
    }

    public void disable() {
        save(playerDataJson);
    }

    @Override
    public void restore(JsonConfig jsonConfig) {
        if (jsonConfig.getJsonObject().entrySet().isEmpty()) this.playerData = new PlayerData(this.player.getUniqueId());
        else this.playerData = InfiniumSMP.getGson().fromJson(jsonConfig.getJsonObject(), PlayerData.class);

    }

    @Override
    public void save(JsonConfig jsonConfig) {
        jsonConfig.setJsonObject(InfiniumSMP.getGson().toJsonTree(playerData).getAsJsonObject());
        try {
            jsonConfig.save();
        } catch (Exception ignored) {}
    }

    public void addSanity(int amount) {
        playerData.setSanity(playerData.getSanity() + amount);
    }

    public World getWorld() {
        return player.getWorld();
    }

    public void playSound(Sound sound, float volume, float pitch) {
        this.player.playSound(this.player.getLocation(), sound, volume, pitch);
    }

    public void playSound(String sound, float volume, float pitch) {
        this.player.playSound(this.player.getLocation(), sound, volume, pitch);
    }

    public Location getLocation() {
        return this.player.getLocation();
    }

    public void sendMessage(Component message) {
        this.player.sendMessage(message);
    }

    private String colorSanityActionBar(int sanity) {
        if (sanity > 80) return "&a";
        if (sanity > 60) return "&e";
        if (sanity > 40) return "&c";
        if (sanity > 20) return "&4";
        return "&4&l";
    }


    public void applyHealthTotemDebuff() {
        if (playerData.getHealthTotemDebuff() == 0) return;
        var maxHealth = player.getAttribute(Attribute.MAX_HEALTH);
        if (maxHealth == null) return;
        maxHealth.setBaseValue(maxHealth.getBaseValue() - playerData.getHealthTotemDebuff());

    }
}
