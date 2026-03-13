package Abstraction;

public class ShapeMain {
    public static void main(String[] args)
    {
        Sphere s = new Sphere();
        s.calculateVolume(6);
        s.calculateSurArea(4);
        System.out.println("==============================");
        Cube c = new Cube();
        c.calculateVolume(8);
        c.calculateSurArea(4);

    }
}


