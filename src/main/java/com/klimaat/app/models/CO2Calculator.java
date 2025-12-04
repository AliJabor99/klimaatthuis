package com.klimaat.app.models;

/**
 * Klasse voor CO2 berekeningen
 */
public class CO2Calculator {
    
    private double insideTemp;
    private double outsideTemp;
    private String isolation;
    private boolean windowsOpen;

    public CO2Calculator(double insideTemp, double outsideTemp, String isolation, boolean windowsOpen) {
        this.insideTemp = insideTemp;
        this.outsideTemp = outsideTemp;
        this.isolation = isolation;
        this.windowsOpen = windowsOpen;
    }

    /**
     * Berekent de CO2 uitstoot in kg per dag
     * @return CO2 uitstoot in kg
     */
    public double calculateCO2() {
        double isolationFactor = getIsolationFactor();
        double windowFactor = windowsOpen ? 1.5 : 1.0;
        double tempDifference = insideTemp - outsideTemp;
        
        double baseEmission = tempDifference * isolationFactor * windowFactor;
        return Math.max(0, baseEmission);
    }

    /**
     * Converteert CO2 uitstoot naar autokilometers
     * @param kgCO2 CO2 in kilogram
     * @return equivalent in autokilometers
     */
    public double convertToKm(double kgCO2) {
        return kgCO2 / 0.12;
    }

    /**
     * Bepaalt de isolatiefactor op basis van isolatiekwaliteit
     * @return isolatiefactor
     */
    private double getIsolationFactor() {
        switch (isolation.toLowerCase()) {
            case "goed":
                return 0.5;
            case "gemiddeld":
                return 1.0;
            case "slecht":
                return 2.0;
            default:
                return 1.0;
        }
    }

    public double getInsideTemp() {
        return insideTemp;
    }

    public double getOutsideTemp() {
        return outsideTemp;
    }

    public String getIsolation() {
        return isolation;
    }

    public boolean isWindowsOpen() {
        return windowsOpen;
    }
}
