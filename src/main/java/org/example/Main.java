package org.example;

import java.util.List;

class Main {
    public static void main(String[] args) {
        try {
            Apartment myApartment = new Apartment();

            ElectricalAppliance kettle = new Kettle("Bosch Kettle", 2000, 5.5);
            ElectricalAppliance microwave = new Microwave("Samsung Microwave", 1200, 15.0);
            ElectricalAppliance tv = new Television("Sony Bravia", 150, 8.2);
            ElectricalAppliance laptop = new Television("Gaming Laptop", 250, 3.5); // Using anonymous subclass logic or generic

            myApartment.addAppliance(kettle);
            myApartment.addAppliance(microwave);
            myApartment.addAppliance(tv);
            myApartment.addAppliance(laptop);

            System.out.println("--- Initial List ---");
            myApartment.printAppliances();

            kettle.plugIn();
            tv.plugIn();

            System.out.println("\n--- After Plugging In ---");
            myApartment.printAppliances();

            double totalPower = myApartment.calculateTotalPowerConsumption();
            System.out.println("\nTotal Power Consumption (Plugged In): " + totalPower + " Watts");

            System.out.println("\n--- Sorted by Power (Ascending) ---");
            myApartment.sortByPower();
            myApartment.printAppliances();

            double minRad = 4.0;
            double maxRad = 10.0;
            System.out.println("\n--- Searching for appliances with radiation [" + minRad + " - " + maxRad + "] ---");
            List<ElectricalAppliance> found = myApartment.findByRadiationRange(minRad, maxRad);

            if (found.isEmpty()) {
                System.out.println("No appliances found in this range.");
            } else {
                for (ElectricalAppliance app : found) {
                    System.out.println("Found: " + app);
                }
            }

        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
        }
    }
}
