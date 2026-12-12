package groupproject;

public class RAM {
    private final int capacityMB;
    private int usedMB;

    public RAM(int capacityMB) {
        this.capacityMB = capacityMB > 0 ? capacityMB : 1024;
        this.usedMB = 0;
    }

    public boolean allocate(int amountMB) {
        if (amountMB <= 0 || amountMB > getAvailableMB())
            return false;
        usedMB += amountMB;
        return true;
    }

    public boolean release(int amountMB) {
        if (amountMB <= 0 || amountMB > usedMB)
            return false;
        usedMB -= amountMB;
        return true;
    }

    public int getCapacityMB() { return capacityMB; }
    public int getUsedMB() { return usedMB; }
    public int getAvailableMB() { return capacityMB - usedMB; }

    public void displayMemory() {
        System.out.println("RAM Total: " + capacityMB + " MB");
        System.out.println("RAM Used: " + usedMB + " MB");
        System.out.println("RAM Available: " + getAvailableMB() + " MB");
    }
}
