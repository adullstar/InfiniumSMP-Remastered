package io.github.adullstar.infinium.game.data;

import io.github.adullstar.infinium.InfiniumSMP;
import io.github.adullstar.infinium.api.json.JsonConfig;
import io.github.adullstar.infinium.api.json.Restorable;
import io.github.adullstar.infinium.api.json.data.GameData;
import lombok.Getter;


public class DataManager implements Restorable {
    private final InfiniumSMP infinium;

    private @Getter GameData gameData;
    private final JsonConfig gameDataJson;

    public DataManager(final InfiniumSMP inf) throws Exception {
        this.infinium = inf;
        this.gameDataJson = JsonConfig.config("gameData.json", inf);
        this.restore(gameDataJson);


    }

    public void disable() {
        save(gameDataJson);
    }

    public void setDay(int day) {
        gameData.setDay(day);
        save(gameDataJson);
    }


    @Override
    public void restore(JsonConfig jsonConfig) {
        if (jsonConfig.getJsonObject().entrySet().isEmpty()) {
            this.gameData = new GameData();
        } else {
            this.gameData = InfiniumSMP.getGson().fromJson(jsonConfig.getJsonObject(), GameData.class);
        }
    }

    @Override
    public void save(JsonConfig jsonConfig) {
        jsonConfig.setJsonObject(InfiniumSMP.getGson().toJsonTree(gameData).getAsJsonObject());
        try {
            jsonConfig.save();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
