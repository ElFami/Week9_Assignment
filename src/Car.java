public class Car implements Vehicle.Action{
    private Vehicle vehicle;

    public Car(String name) {
        vehicle = new Vehicle(name);
    }

    @Override
    public void start() {
        System.out.println(vehicle.getName() + " is Starting");
    }

    public void stop() {
        System.out.println(vehicle.getName() + " is Stopping");
    }

    public void showInfo() {
        vehicle.displayInfo();
    }
}
