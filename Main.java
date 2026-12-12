package groupproject;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("===== MiniComputer Simulator =====");

        Computer computer = createComputer(input);
        boolean exit = false;

        while (!exit) {
            printMenu();
            int choice = readInt(input, "Choose an option: ");

            switch (choice) {
                case 1:
                    System.out.println(computer.turnOn() ? "Computer turned ON." : "Computer is already ON.");
                    break;
                case 2:
                    System.out.println(computer.turnOff() ? "Computer turned OFF." : "Computer is already OFF.");
                    break;
                case 3:
                    computer.displaySpecifications();
                    break;
                case 4: {
                    int amount = readPositiveInt(input, "RAM amount to allocate (MB): ");
                    System.out.println(computer.getRam().allocate(amount)
                            ? "RAM allocated successfully." : "Not enough available RAM.");
                    break;
                }
                case 5: {
                    int amount = readPositiveInt(input, "RAM amount to release (MB): ");
                    System.out.println(computer.getRam().release(amount)
                            ? "RAM released successfully." : "Cannot release more than used RAM.");
                    break;
                }
                case 6: {
                    String name = readText(input, "File name: ");
                    String data = readText(input, "Data to store: ");
                    int size = readPositiveInt(input, "File size (MB): ");
                    if (!computer.getStorage().write(name, data, size))
                        System.out.println("Write failed: duplicate name or not enough space.");
                    break;
                }
                case 7: {
                    String data = computer.getStorage().read(readText(input, "File name to read: "));
                    System.out.println(data != null ? "Stored data: " + data : "File not found.");
                    break;
                }
                case 8: {
                    boolean removed = computer.getStorage().remove(readText(input, "File name to remove: "));
                    System.out.println(removed ? "File removed." : "File not found.");
                    break;
                }
                case 9:
                    addPeripheral(input, computer);
                    break;
                case 10:
                    computer.displayConnectedPeripherals();
                    if (computer.getPeripheralCount() > 0) {
                        int index = readInt(input, "Enter peripheral index to disconnect: ");
                        System.out.println(computer.disconnectPeripheral(index)
                                ? "Peripheral disconnected." : "Invalid peripheral index.");
                    }
                    break;
                case 11:
                    computer.displayConnectedPeripherals();
                    break;
                case 12:
                    if (canReplace(computer))
                        replaceCPU(input, computer);
                    break;
                case 13:
                    if (canReplace(computer))
                        replaceRAM(input, computer);
                    break;
                case 14:
                    if (canReplace(computer))
                        replaceStorage(input, computer);
                    break;
                case 15:
                    computer.getCpu().resetRegisters();
                    System.out.println("CPU registers reset.");
                    break;
                case 0:
                    computer.turnOff();
                    exit = true;
                    System.out.println("Simulator closed.");
                    break;
                default:
                    System.out.println("Invalid menu option.");
            }
        }

        input.close();
    }

    private static Computer createComputer(Scanner input) {
        String computerName = readText(input, "Computer name: ");
        CPU cpu = readCPU(input);
        RAM ram = readRAM(input);
        Storage storage = readStorage(input);
        return new Computer(computerName, cpu, ram, storage);
    }

    private static CPU readCPU(Scanner input) {
        String model = readText(input, "CPU model: ");
        int cores = readPositiveInt(input, "Number of CPU cores: ");
        double speed = readPositiveDouble(input, "CPU clock speed (GHz): ");
        return new CPU(model, cores, speed);
    }

    private static RAM readRAM(Scanner input) {
        return new RAM(readCapacityGB(input, "RAM capacity (GB): ") * 1024);
    }

    private static Storage readStorage(Scanner input) {
        System.out.println("Choose storage type:\n1. HDD\n2. SSD");
        int type = readChoice(input);
        String name = readText(input, "Storage device name: ");
        int capacityMB = readCapacityGB(input, "Storage capacity (GB): ") * 1024;
        if (type == 1)
            return new HDD(name, capacityMB, readPositiveInt(input, "HDD rotation speed (RPM): "));
        return new SSD(name, capacityMB);
    }

    private static void printMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Turn ON computer");
        System.out.println("2. Turn OFF computer");
        System.out.println("3. Display computer specifications");
        System.out.println("4. Allocate RAM");
        System.out.println("5. Release RAM");
        System.out.println("6. Write data to storage");
        System.out.println("7. Read data from storage");
        System.out.println("8. Remove data from storage");
        System.out.println("9. Connect a peripheral");
        System.out.println("10. Disconnect a peripheral");
        System.out.println("11. Display connected peripherals");
        System.out.println("12. Replace CPU (computer must be OFF)");
        System.out.println("13. Replace RAM (computer must be OFF)");
        System.out.println("14. Replace Storage (computer must be OFF)");
        System.out.println("15. Reset CPU registers");
        System.out.println("0. Exit");
    }

    private static void addPeripheral(Scanner input, Computer computer) {
        System.out.println("Choose peripheral:\n1. Printer\n2. Keyboard");
        int type = readChoice(input);
        String name = readText(input, "Device name: ");
        Connectable device = type == 1 ? new Printer(name) : new Keyboard(name);
        System.out.println(computer.connectPeripheral(device)
                ? device.getDeviceName() + " connected successfully." : "Connection failed.");
    }

    private static boolean canReplace(Computer computer) {
        if (!computer.isPoweredOn())
            return true;
        System.out.println("Turn OFF the computer before replacing hardware.");
        return false;
    }

    private static void replaceCPU(Scanner input, Computer computer) {
        if (computer.replaceCPU(readCPU(input)))
            System.out.println("CPU replaced successfully.");
    }

    private static void replaceRAM(Scanner input, Computer computer) {
        if (computer.replaceRAM(readRAM(input)))
            System.out.println("RAM replaced successfully.");
    }

    private static void replaceStorage(Scanner input, Computer computer) {
        if (computer.replaceStorage(readStorage(input)))
            System.out.println("Storage replaced successfully.");
    }

    private static String readLine(Scanner input, String prompt) {
        System.out.print(prompt);
        if (!input.hasNextLine())
            System.exit(0);
        return input.nextLine().trim();
    }

    private static String readText(Scanner input, String prompt) {
        while (true) {
            String value = readLine(input, prompt);
            if (!value.isEmpty())
                return value;
            System.out.println("Input cannot be empty.");
        }
    }

    private static int readInt(Scanner input, String prompt) {
        while (true) {
            String value = readLine(input, prompt);
            if (value.matches("\\d{1,9}"))
                return Integer.parseInt(value);
            System.out.println("Please enter a valid non-negative integer.");
        }
    }

    private static int readPositiveInt(Scanner input, String prompt) {
        while (true) {
            int value = readInt(input, prompt);
            if (value > 0)
                return value;
            System.out.println("Value must be greater than zero.");
        }
    }

    private static int readCapacityGB(Scanner input, String prompt) {
        while (true) {
            int value = readPositiveInt(input, prompt);
            if (value <= 1_000_000)
                return value;
            System.out.println("Value is too large.");
        }
    }

    private static int readChoice(Scanner input) {
        while (true) {
            int value = readInt(input, "Choice: ");
            if (value == 1 || value == 2)
                return value;
            System.out.println("Please choose 1 or 2.");
        }
    }

    private static double readPositiveDouble(Scanner input, String prompt) {
        while (true) {
            String value = readLine(input, prompt);
            if (value.matches("\\d{1,3}(\\.\\d{1,2})?") && Double.parseDouble(value) > 0)
                return Double.parseDouble(value);
            System.out.println("Please enter a positive number, for example 3.5");
        }
    }
}
