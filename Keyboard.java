package groupproject;

public class Keyboard implements Connectable {
    private final String deviceName;
    private boolean connected;

    public Keyboard(String deviceName) {
        this.deviceName = (deviceName == null || deviceName.trim().isEmpty())
                ? "Unnamed Keyboard" : deviceName.trim();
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
        System.out.println("Peripheral: Keyboard");
        System.out.println("Name: " + deviceName);
        System.out.println("Status: " + (connected ? "Connected" : "Disconnected"));
    }
}
