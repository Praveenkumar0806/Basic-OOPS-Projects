package Polymorphism;

public class VehicleMain {
    public static void main(String[] args)
    {

        Vehicle v1=new Car();
        v1.startEngine();
        v1.stopEngine();
        System.out.println("===================================");
        Vehicle v2=new MotorCycle();
        v2.startEngine();
        v2.stopEngine();
    }
}

