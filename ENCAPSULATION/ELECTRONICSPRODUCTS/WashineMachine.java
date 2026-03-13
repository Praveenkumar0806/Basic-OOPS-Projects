package Encapsulation;

public class WashineMachine extends ElectronicProdect{
    private int warPeriod;
    WashineMachine(int warPeriod,int proID,String name,int price)
    {
        super( proID, name, price);
        this. warPeriod=warPeriod;
    }
    public int extendWar(int extendwar) {
        return warPeriod += extendwar;
    }
    void showWar()
    {
        System.out.println("WARPERIOD:"+warPeriod);
    }
}

