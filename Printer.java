package groupproject;

public class Printer implements Connectable {
    private final String deviceName;
    private boolean connected;

    public Printer(String deviceName) {
        this.deviceName = (deviceName == null || deviceName.trim().isEmpty())
                ? "Unnamed Printer" : deviceName.trim();
    }

    @Override
    public boolean connect() {
        if (connected)
            return false;
        connected = true;
        return true;
    }

    @Override
    public boolean disconnect() {
        if (!connected)
            return false;
        connected = false;
        return true;
    }

    @Override
    public boolean isConnected() { return connected; }

    @Override
    public String getDeviceName() { return deviceName; }

    @Override
    public void displayInfo() {
        System.out.println("Peripheral: Printer");
        System.out.println("Name: " + deviceName);
        System.out.println("Status: " + (connected ? "Connected" : "Disconnected"));
    }
}
