package edu.pacific.comp55;

public enum ShipSystems {
    REACTOR("Reactor"),
    HELM("Helm"),
    OXYGEN("Oxygen"),
    ENGINE("Engine"),
    RADAR("Radar"),
    AIRLOCK("Airlock"),
    MINIGUN("Minigun");

    private final String string;

    ShipSystems(String description) {
        this.string = description;
    }

    public String getString() {
        return string;
    }
}
