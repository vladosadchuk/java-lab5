package org.example;

/**
 * Abstract base class representing an electrical appliance.
 * Contains common properties like name, power consumption, and electromagnetic radiation level.
 */
public abstract class ElectricalAppliance {
    private String name;
    private double power; // Power in Watts
    private double electromagneticRadiation;
    private boolean isPluggedIn;

    /**
     * Constructor for ElectricalAppliance.
     *
     * @param name Name of the appliance.
     * @param power Power consumption in Watts (must be > 0).
     * @param electromagneticRadiation Radiation level (must be >= 0).
     * @throws IllegalArgumentException if power or radiation is negative.
     */
    public ElectricalAppliance(String name, double power, double electromagneticRadiation) {
        if (power <= 0) {
            throw new IllegalArgumentException("Power must be greater than 0.");
        }
        if (electromagneticRadiation < 0) {
            throw new IllegalArgumentException("Radiation level cannot be negative.");
        }
        this.name = name;
        this.power = power;
        this.electromagneticRadiation = electromagneticRadiation;
        this.isPluggedIn = false;
    }

    public void plugIn() {
        isPluggedIn = true;
    }

    public void unplug() {
        isPluggedIn = false;
    }

    public boolean isPluggedIn() {
        return isPluggedIn;
    }

    public double getPower() {
        return power;
    }

    public double getElectromagneticRadiation() {
        return electromagneticRadiation;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return String.format("Appliance{name='%s', power=%.1fW, radiation=%.1f, pluggedIn=%s}",
                name, power, electromagneticRadiation, isPluggedIn);
    }
}

// --- Concrete Classes ---

/**
 * Represents a Kettle.
 */
class Kettle extends ElectricalAppliance {
    public Kettle(String name, double power, double radiation) {
        super(name, power, radiation);
    }
}

/**
 * Represents a Microwave.
 */
class Microwave extends ElectricalAppliance {
    public Microwave(String name, double power, double radiation) {
        super(name, power, radiation);
    }
}

/**
 * Represents a Television.
 */
class Television extends ElectricalAppliance {
    public Television(String name, double power, double radiation) {
        super(name, power, radiation);
    }
}