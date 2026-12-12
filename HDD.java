package groupproject;

public class HDD extends Storage {
    private static final int SPEED_MB_PER_SEC = 150;
    private final int rotationSpeedRPM;

    public HDD(String deviceName, int capacityMB, int rotationSpeedRPM) {
        super(deviceName, capacityMB);
        this.rotationSpeedRPM = rotationSpeedRPM > 0 ? rotationSpeedRPM : 5400;
    }

    @Override
    public boolean write(String fileName, String data, int sizeMB) {
        if (!storeData(fileName, data, sizeMB))
            return false;
        System.out.println("HDD: written in " + transferTime(sizeMB) + " seconds.");
        return true;
    }

    @Override
    public String read(String fileName) {
        StoredData item = findData(fileName);
        if (item == null)
            return null;
        System.out.println("HDD: read in " + transferTime(item.getSizeMB()) + " seconds.");
        return item.getData();
    }

    private double transferTime(int sizeMB) {
        return (double) sizeMB / SPEED_MB_PER_SEC;
    }

    @Override
    public void displaySpecifications() {
        System.out.println("Storage Type: HDD");
        super.displaySpecifications();
        System.out.println("Speed: " + SPEED_MB_PER_SEC + " MB/s");
        System.out.println("Rotation Speed: " + rotationSpeedRPM + " RPM");
    }
}
