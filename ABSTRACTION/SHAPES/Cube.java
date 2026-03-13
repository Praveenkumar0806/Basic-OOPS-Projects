package Abstraction;

public class Cube extends Shape3D {

    public void  calculateVolume(int square)
    {
       double cVolume= (square^3);
      System.out.println("CUBE VOLUME: "+cVolume);
    }
    public void calculateSurArea(int square)
    {
        double cArea=6*(square^2);
        System.out.println("CUBE AREA: "+cArea);
    }
}

