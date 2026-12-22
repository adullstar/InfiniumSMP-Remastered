package io.github.adullstar.infinium.game.eclipse.event;

import lombok.Getter;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

public class StopEclipseEvent extends Event {

    public enum StopReason {
        NATURAL,
        MANUAL,
        DISABLE
    }

    private static final HandlerList HANDLERS = new HandlerList();

    @Getter
    private final StopReason reason;

    public StopEclipseEvent(StopReason reason) {
        this.reason = reason;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
