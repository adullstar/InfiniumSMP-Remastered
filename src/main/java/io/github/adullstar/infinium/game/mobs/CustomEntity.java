package io.github.adullstar.infinium.game.mobs;

import io.github.adullstar.infinium.api.utils.PersistentData;
import org.bukkit.entity.Entity;
import org.bukkit.persistence.PersistentDataType;

public final class CustomEntity {

    private static final String CUSTOM_ENTITY_KEY = "CUSTOM_ENTITY";
    private static final String MOB_TYPE_KEY = "MOB_TYPE";

    private CustomEntity() {}

    public static boolean has(Entity ent) {
        return PersistentData.has(ent, CUSTOM_ENTITY_KEY, PersistentDataType.STRING);
    }

    public static void set(Entity ent, String id) {
        PersistentData.set(ent, CUSTOM_ENTITY_KEY, PersistentDataType.STRING, id);
    }

    public static String get(Entity ent) {
        return PersistentData.get(ent, CUSTOM_ENTITY_KEY, PersistentDataType.STRING);
    }

    public static boolean equals(Entity ent, String id) {
        String current = get(ent);
        return current != null && current.equals(id);
    }

    public static boolean hasType(Entity ent) {
        return PersistentData.has(ent, MOB_TYPE_KEY, PersistentDataType.STRING);
    }

    public static void setType(Entity ent, String type) {
        PersistentData.set(ent, MOB_TYPE_KEY, PersistentDataType.STRING, type);
    }

    public static String getType(Entity ent) {
        return PersistentData.get(ent, MOB_TYPE_KEY, PersistentDataType.STRING);
    }

    public static boolean isType(Entity ent, String type) {
        String current = getType(ent);
        return current != null && current.equals(type);
    }
}
