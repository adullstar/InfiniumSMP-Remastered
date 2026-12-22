package io.github.adullstar.infinium.game.eclipse.event;

import lombok.Getter;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

public class StartEclipseEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    @Getter
    private final boolean natural;

    public StartEclipseEvent(boolean natural) {
        this.natural = natural;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
