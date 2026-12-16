package inheritance.example;

public class RoadVehicle extends Vehicle{

    public void travelsOnRoad() {
        System.out.println("These travels on Road");
    }

    @Override
    public void start() {
        System.out.println("RoadVehicle started");
    }

    @Override
    public void stop() {
        System.out.println("RoadVehicle stopped");
    }

    @Override
    public void fuel() {
        System.out.println("RoadVehicle fueled");
    }
}


