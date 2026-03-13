package Encapsulation;

public class ElectronicMain {
    public static void main(String[] args)
    {

        WashineMachine ep=new WashineMachine(5,1001,"TableFan",1200);
        ep.display();
        ep.showWar();

        System.out.println("EXTEND WARENTY:"+  ep.extendWar(10));


    }
}

