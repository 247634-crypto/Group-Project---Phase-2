package groupproject;

public class CPU {
    private final String model;
    private final int numberOfCores;
    private final double clockSpeedGHz;
    private int accumulator;
    private int programCounter;

    public CPU(String model, int numberOfCores, double clockSpeedGHz) {
        this.model = (model == null || model.trim().isEmpty()) ? "Unknown CPU" : model.trim();
        this.numberOfCores = numberOfCores > 0 ? numberOfCores : 1;
        this.clockSpeedGHz = clockSpeedGHz > 0 ? clockSpeedGHz : 1.0;
        resetRegisters();
    }

    public String getModel() { return model; }
    public int getNumberOfCores() { return numberOfCores; }
    public double getClockSpeedGHz() { return clockSpeedGHz; }
    public int getAccumulator() { return accumulator; }
    public int getProgramCounter() { return programCounter; }

    public void resetRegisters() {
        accumulator = 0;
        programCounter = 0;
    }

    public void displaySpecifications() {
        System.out.println("CPU Model: " + model);
        System.out.println("Cores: " + numberOfCores);
        System.out.println("Clock Speed: " + clockSpeedGHz + " GHz");
        System.out.println("Accumulator: " + accumulator);
        System.out.println("Program Counter: " + programCounter);
    }
}
