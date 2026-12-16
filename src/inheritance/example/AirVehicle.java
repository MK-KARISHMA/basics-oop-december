package inheritance.example;

public class AirVehicle extends Vehicle {

    public void travelsOnAir() {

        super.color = "red";
        System.out.println("These travels on Air");
        System.out.println("AirVehicle color is : " + color);

    }

    @Override
    public void start() {
        super.start();
        System.out.println("AirVehicle started");
    }

    @Override
    public void stop() {
        System.out.println("AirVehicle stopped");
    }

    @Override
    public void fuel() {
        System.out.println("AirVehicle fueled");
    }
}
