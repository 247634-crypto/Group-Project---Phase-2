package groupproject;

import java.util.ArrayList;

public class Computer {
    private final String computerName;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean poweredOn;
    private final ArrayList<Connectable> peripherals = new ArrayList<>();

    public Computer(String computerName, CPU cpu, RAM ram, Storage storage) {
        this.computerName = (computerName == null || computerName.trim().isEmpty())
                ? "MiniComputer" : computerName.trim();
        this.cpu = cpu != null ? cpu : new CPU("Unknown CPU", 1, 1.0);
        this.ram = ram != null ? ram : new RAM(1024);
        this.storage = storage != null ? storage : new HDD("Default HDD", 1024, 5400);
    }

    public boolean turnOn() {
        if (poweredOn)
            return false;
        poweredOn = true;
        return true;
    }

    public boolean turnOff() {
        if (!poweredOn)
            return false;
        poweredOn = false;
        return true;
    }

    public boolean isPoweredOn() { return poweredOn; }

    public void displaySpecifications() {
        System.out.println("\n===== " + computerName + " =====");
        System.out.println("Power Status: " + (poweredOn ? "ON" : "OFF"));
        System.out.println("\n--- CPU ---");
        cpu.displaySpecifications();
        System.out.println("\n--- RAM ---");
        ram.displayMemory();
        System.out.println("\n--- Storage ---");
        storage.displaySpecifications();
        System.out.println("\n--- Connected Peripherals ---");
        displayConnectedPeripherals();
    }

    public boolean connectPeripheral(Connectable device) {
        if (device == null || !device.connect())
            return false;
        peripherals.add(device);
        return true;
    }

    public boolean disconnectPeripheral(int index) {
        if (index < 0 || index >= peripherals.size() || !peripherals.get(index).disconnect())
            return false;
        peripherals.remove(index);
        return true;
    }

    public void displayConnectedPeripherals() {
        if (peripherals.isEmpty()) {
            System.out.println("No peripherals connected.");
            return;
        }
        for (int i = 0; i < peripherals.size(); i++) {
            System.out.println("[" + i + "]");
            peripherals.get(i).displayInfo();
        }
    }

    public boolean replaceCPU(CPU newCPU) {
        if (poweredOn || newCPU == null)
            return false;
        cpu = newCPU;
        return true;
    }

    public boolean replaceRAM(RAM newRAM) {
        if (poweredOn || newRAM == null)
            return false;
        ram = newRAM;
        return true;
    }

    public boolean replaceStorage(Storage newStorage) {
        if (poweredOn || newStorage == null)
            return false;
        storage = newStorage;
        return true;
    }

    public CPU getCpu() { return cpu; }
    public RAM getRam() { return ram; }
    public Storage getStorage() { return storage; }
    public String getComputerName() { return computerName; }
    public int getPeripheralCount() { return peripherals.size(); }
}
