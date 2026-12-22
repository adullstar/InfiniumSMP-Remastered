package io.github.adullstar.infinium;

import co.aikar.commands.PaperCommandManager;
import co.aikar.taskchain.BukkitTaskChainFactory;
import co.aikar.taskchain.TaskChain;
import co.aikar.taskchain.TaskChainFactory;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import io.github.adullstar.infinium.api.json.serializer.LocalDateSerializer;
import io.github.adullstar.infinium.api.utils.Registrable;
import io.github.adullstar.infinium.game.command.InfiniumCommand;
import io.github.adullstar.infinium.game.command.StaffCommand;
import io.github.adullstar.infinium.game.data.DataManager;
import io.github.adullstar.infinium.game.eclipse.EclipseManager;
import io.github.adullstar.infinium.game.eclipse.NaturalEclipse;
import io.github.adullstar.infinium.game.item.CustomItems;
import io.github.adullstar.infinium.game.world.gen.end.EndGenerator;
import io.github.adullstar.infinium.game.world.gen.nightmare.NightmareGenerator;
import io.github.adullstar.infinium.game.world.gen.thevoid.VoidGenerator;
import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.generator.ChunkGenerator;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.reflections.Reflections;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.logging.Level;


public final class InfiniumSMP extends JavaPlugin {

    private @Getter static final Gson gson = new GsonBuilder().setPrettyPrinting().registerTypeAdapter(LocalDate.class, new LocalDateSerializer()).serializeNulls().create();
    private @Getter static InfiniumSMP instance;
    private @Getter static ServerManager serverManager;
    private @Getter DataManager dataManager;
    private TaskChainFactory taskChainFactory;

    @Override
    public void onEnable() {
        instance = this;
        initDataManager();
        serverManager = new ServerManager(this);
        serverManager.load();
        taskChainFactory = BukkitTaskChainFactory.create(instance);
        initCommands();
        loadListeners();
    }

    @Override
    public void onDisable() {
        EclipseManager.disable();
        NaturalEclipse.disable();
        dataManager.disable();
        serverManager.disable();

    }

    private void initDataManager() {
        try {
            instance.dataManager = new DataManager(instance);
        } catch (Exception exception) {
            instance.getLogger().log(Level.SEVERE, "Error critico al inicializar DataManager.json, apagando servidor...", exception);
            Bukkit.shutdown();
        }
    }

    private void initCommands() {
        PaperCommandManager cmdManager = new PaperCommandManager(this);
        cmdManager.getCommandCompletions().registerCompletion("staffitems", context -> {
            ArrayList<String> completions = new ArrayList<>();
            completions.add("menu");
            for (CustomItems item : CustomItems.values()) completions.add(item.name());
            return completions;
        });
        cmdManager.registerCommand(new InfiniumCommand());
        cmdManager.registerCommand(new StaffCommand());
    }


    private void loadListeners() {
        Reflections reflections = new Reflections("io.github.adullstar.infinium");
        for(Class<?> clazz : reflections.getTypesAnnotatedWith(Registrable.class)) {
            try {
                if (clazz.getDeclaredConstructor().newInstance() instanceof Listener list) Bukkit.getServer().getPluginManager().registerEvents(list, getInstance());
            } catch (Exception ignored) {}
        }
    }


    public <T> TaskChain<T> newChain() {
        return taskChainFactory.newChain();
    }

    @Override
    public ChunkGenerator getDefaultWorldGenerator(@NotNull String worldName, String id) {
        return switch (worldName) {
            case "nightmare" -> new NightmareGenerator();
            case "the_void" -> new VoidGenerator();
            case "world_end" -> new EndGenerator();
            default -> super.getDefaultWorldGenerator(worldName, id);
        };
    }
}
