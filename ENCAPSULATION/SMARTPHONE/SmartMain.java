package Encapsulation;

public class SmartMain {
    public static void main(String[] args)
    {
        SmartPhone smp=new SmartPhone("S23 Ultra","iPhone",0);
        smp.display();
        smp.increaseCapa(10);
        smp.display();
    }
}

