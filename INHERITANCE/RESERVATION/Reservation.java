package Inheritance;

public class Reservation {
   private int reserveId;
   private   String name;
    private String date;
    private String status;
    Reservation(int reserveId,String name,String date,String status)
    {
        this.reserveId=reserveId;
        this.name=name;
        this.date=date;
        this.status=status;
    }
    public void checkReserveStatus()
    {
        System.out.print("ReserveID: "+reserveId+"  ");
        System.out.print("ReserverName: "+name+"  ");
        System.out.println("CurrStatus: "+status);
    }
    public void modifyDate(String newDate)
    {
        this.date=newDate;
       // System.out.println("Date: "+date);
    }
}

