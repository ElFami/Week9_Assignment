public class SmartPhone extends Device implements Power, VolumeControl, Device.Connectivity {
    private int currentVolume = 0;
    private String connectedNetwork = null;

    public SmartPhone(String brand, String model) {
        super(brand, model);
    }

    @Override
    public void turnOn() {
        System.out.println("Turning on the device...");
    }

    @Override
    public void turnOff() {
        System.out.println("Turning off the device...");
    }

    @Override
    public void increaseVolume(int suara) {
        currentVolume += suara;
        System.out.println("Increasing volume by " + suara + " levels.");
    }

    @Override
    public void decreaseVolume(int suara) {
        currentVolume = Math.max(0, currentVolume - suara);
        System.out.println("Decreasing volume by " + suara + " levels.");
    }

    @Override
    public void connectToWiFi(String networkName) {
        connectedNetwork = networkName;
        System.out.println("Connecting to WiFi: " + connectedNetwork);
    }

    @Override
    public void disconnectFromWiFi() {
        if (connectedNetwork != null) {
            System.out.println("Disconnecting from WiFi...");
            connectedNetwork = null;
        } else {
            System.out.println("No WiFi network connected.");
        }
    }
}
