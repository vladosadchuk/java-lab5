package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Manages a collection of electrical appliances in an apartment.
 */
public class Apartment {
    private List<ElectricalAppliance> appliances;

    public Apartment() {
        this.appliances = new ArrayList<>();
    }

    public void addAppliance(ElectricalAppliance appliance) {
        appliances.add(appliance);
    }

    /**
     * Calculates the total power consumption of all PLUGGED IN appliances.
     * @return Total power in Watts.
     */
    public double calculateTotalPowerConsumption() {
        double totalPower = 0;
        for (ElectricalAppliance appliance : appliances) {
            if (appliance.isPluggedIn()) {
                totalPower += appliance.getPower();
            }
        }
        return totalPower;
    }

    /**
     * Sorts appliances by power consumption in ascending order.
     */
    public void sortByPower() {
        appliances.sort(Comparator.comparingDouble(ElectricalAppliance::getPower));
    }

    /**
     * Finds appliances within a specific range of electromagnetic radiation.
     *
     * @param minVal Minimum radiation value.
     * @param maxVal Maximum radiation value.
     * @return List of matching appliances.
     * @throws IllegalArgumentException if minVal > maxVal.
     */
    public List<ElectricalAppliance> findByRadiationRange(double minVal, double maxVal) {
        if (minVal > maxVal) {
            throw new IllegalArgumentException("Minimum value cannot be greater than maximum value.");
        }

        List<ElectricalAppliance> result = new ArrayList<>();
        for (ElectricalAppliance appliance : appliances) {
            if (appliance.getElectromagneticRadiation() >= minVal &&
                    appliance.getElectromagneticRadiation() <= maxVal) {
                result.add(appliance);
            }
        }
        return result;
    }

    public void printAppliances() {
        for (ElectricalAppliance app : appliances) {
            System.out.println(app);
        }
    }
}
