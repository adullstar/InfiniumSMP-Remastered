package io.github.adullstar.infinium.game.world;

import io.github.adullstar.infinium.game.world.gen.end.EndGenerator;
import io.github.adullstar.infinium.game.world.gen.nightmare.NightmareGenerator;
import io.github.adullstar.infinium.game.world.gen.thevoid.VoidGenerator;
import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.WorldType;

import java.util.List;

@Getter
public final class WorldsManager {

    public static World overWorld;
    public static World nether;
    public static World theEnd;
    public static World theEndCustom;
    public static World nightmare;
    public static World theVoid;
    public static List<World> worlds;

    public static void loadsAndCreateWorlds() {
        overWorld = Bukkit.getWorld("world");
        nether = Bukkit.getWorld("world_nether");
        theEnd = Bukkit.getWorld("world_the_end");

        nightmare = getWorld("nightmare", World.Environment.NETHER, new NightmareGenerator());
        theVoid = getWorld("the_void", World.Environment.THE_END, new VoidGenerator());
        theEndCustom = getWorld("end_custom", World.Environment.THE_END, new EndGenerator());
        worlds = List.of(overWorld, nether, theEnd, nightmare, theVoid, theEndCustom);

    }

    private static World getWorld(String name, World.Environment env, org.bukkit.generator.ChunkGenerator generator) {
        World existing = Bukkit.getWorld(name);
        if (existing != null) return existing;

        WorldCreator creator = new WorldCreator(name).environment(env);

        if (generator != null) {
            creator.generateStructures(false)
                    .type(WorldType.FLAT)
                    .generator(generator);
        }

        World world = creator.createWorld();
        if (world == null) {
            throw new IllegalStateException("No se pudo cargar o crear el mundo obligatorio: " + name);
        }
        return world;
    }
}