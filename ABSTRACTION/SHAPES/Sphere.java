package Abstraction;

public class Sphere extends Shape3D {

    public void calculateVolume(int radius)
    {
        double sVolume=(4/3)*(3.14)*(radius^3);
        System.out.println("SPHERE VOLUME: "+sVolume);
    }
    public void calculateSurArea(int radius)
    {
        double sArea=4*(3.14)*(radius^2);
        System.out.println("SPHERE AREA: "+sArea);
    }
}


