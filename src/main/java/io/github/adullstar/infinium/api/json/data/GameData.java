package io.github.adullstar.infinium.api.json.data;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Getter
public class GameData {

    private LocalDate startDate;
    private @Setter long eclipseEnds;
    private @Setter long eclipseTotalTime;
    private @Setter long naturalEclipseIn;

    public GameData() {
        startDate = LocalDate.now();
        eclipseEnds = 0L;
        eclipseTotalTime = 0L;
        naturalEclipseIn = 0L;
    }

    public GameData(LocalDate startDate, long ends, long totalTime) {
        this(startDate, ends, totalTime, 0L);
    }

    public GameData(LocalDate startDate, long ends, long totalTime, long naturalEclipseIn) {
        this.startDate = startDate;
        this.eclipseEnds = ends;
        this.eclipseTotalTime = totalTime;
        this.naturalEclipseIn = naturalEclipseIn;
    }

    public int getDay() {
        return Math.toIntExact(ChronoUnit.DAYS.between(startDate, LocalDate.now()));
    }

    public void setDay(int day) {
        if (day < 0) {
            throw new IllegalArgumentException("Game day cannot be negative");
        }
        startDate = LocalDate.now().minusDays(day);
    }
}