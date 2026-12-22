package io.github.adullstar.infinium.api.json.data;

import io.github.adullstar.infinium.api.animation.Animation;
import lombok.Setter;
import lombok.Getter;

import java.util.UUID;

public class PlayerData {
    private final UUID uuid;
    private @Getter @Setter Animation.AnimationType animationType;
    private @Getter @Setter int usedTotems;
    private @Getter int sanity;
    private @Getter @Setter double healthTotemDebuff;


    public PlayerData(UUID uuid) {

        this.uuid = uuid;
        animationType = Animation.AnimationType.TITLE;
        this.sanity = 100;
        this.healthTotemDebuff = 0;

    }

    public PlayerData(UUID uuid, Animation.AnimationType type, int sanity, int usedTotems, double healthTotemDebuff) {
        this.uuid = uuid;
        this.animationType = type;
        this.sanity = sanity;
        this.usedTotems = usedTotems;
        this.healthTotemDebuff = healthTotemDebuff;
    }

    public void setSanity(int amount) {
        sanity = Math.clamp(amount, 0, 100);
    }
}
