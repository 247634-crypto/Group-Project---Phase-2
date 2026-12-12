package groupproject;

public class SSD extends Storage {
    private static final int SPEED_MB_PER_SEC = 500;

    public SSD(String deviceName, int capacityMB) {
        super(deviceName, capacityMB);
    }

    @Override
    public boolean write(String fileName, String data, int sizeMB) {
        if (!storeData(fileName, data, sizeMB))
            return false;
        System.out.println("SSD: written in " + transferTime(sizeMB) + " seconds.");
        return true;
    }

    @Override
    public String read(String fileName) {
        StoredData item = findData(fileName);
        if (item == null)
            return null;
        System.out.println("SSD: read in " + transferTime(item.getSizeMB()) + " seconds.");
        return item.getData();
    }

    private double transferTime(int sizeMB) {
        return (double) sizeMB / SPEED_MB_PER_SEC;
    }

    @Override
    public void displaySpecifications() {
        System.out.println("Storage Type: SSD");
        super.displaySpecifications();
        System.out.println("Speed: " + SPEED_MB_PER_SEC + " MB/s");
    }
}
