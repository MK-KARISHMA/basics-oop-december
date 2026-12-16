package inheritance.example;

public class WaterVehicle extends RoadVehicle {

    public void travelsOnWater() {
        System.out.println("These travels on water");
    }

    @Override
    public void start() {
        System.out.println("WaterVehicle started");
    }

    @Override
    public void stop() {
        System.out.println("WaterVehicle stopped");
    }

    @Override
    public void fuel() {
        System.out.println("WaterVehicle fueled");
    }
}
