package groupproject;

public interface Connectable {
    boolean connect();
    boolean disconnect();
    boolean isConnected();
    String getDeviceName();
    void displayInfo();
}
