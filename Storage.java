package groupproject;

import java.util.LinkedHashMap;
import java.util.Map;

public abstract class Storage {
    private final String deviceName;
    private final int capacityMB;
    private int usedMB;
    private final Map<String, StoredData> storedItems = new LinkedHashMap<>();

    protected Storage(String deviceName, int capacityMB) {
        this.deviceName = (deviceName == null || deviceName.trim().isEmpty())
                ? "Unnamed Storage" : deviceName.trim();
        this.capacityMB = capacityMB > 0 ? capacityMB : 1024;
    }

    public abstract boolean write(String fileName, String data, int sizeMB);
    public abstract String read(String fileName);

    public boolean remove(String fileName) {
        if (fileName == null)
            return false;
        StoredData removed = storedItems.remove(fileName.trim());
        if (removed == null)
            return false;
        usedMB -= removed.sizeMB;
        return true;
    }

    protected boolean storeData(String fileName, String data, int sizeMB) {
        if (fileName == null || fileName.trim().isEmpty() || data == null
                || sizeMB <= 0 || sizeMB > getAvailableMB()
                || storedItems.containsKey(fileName.trim()))
            return false;
        storedItems.put(fileName.trim(), new StoredData(data, sizeMB));
        usedMB += sizeMB;
        return true;
    }

    protected StoredData findData(String fileName) {
        return fileName == null ? null : storedItems.get(fileName.trim());
    }

    public String getDeviceName() { return deviceName; }
    public int getCapacityMB() { return capacityMB; }
    public int getUsedMB() { return usedMB; }
    public int getAvailableMB() { return capacityMB - usedMB; }

    public void displaySpecifications() {
        System.out.println("Storage Device: " + deviceName);
        System.out.println("Total Capacity: " + capacityMB + " MB");
        System.out.println("Used Capacity: " + usedMB + " MB");
        System.out.println("Available Capacity: " + getAvailableMB() + " MB");
        System.out.println("Stored Items: " + storedItems.size());
    }

    protected static class StoredData {
        private final String data;
        private final int sizeMB;

        private StoredData(String data, int sizeMB) {
            this.data = data;
            this.sizeMB = sizeMB;
        }

        public String getData() { return data; }
        public int getSizeMB() { return sizeMB; }
    }
}
