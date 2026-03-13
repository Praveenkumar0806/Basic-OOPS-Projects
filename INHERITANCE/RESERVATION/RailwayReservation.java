package Inheritance;

public class RailwayReservation extends Reservation {
    int seatNo;
    RailwayReservation(int seatNo,int reserveId,String name,String date,String status)
    {
        super(reserveId,name,date,status);
        this.seatNo=seatNo;
    }
    public void checkReserveStatus()
    {
        super.checkReserveStatus();
        System.out.println("SeatNo: "+seatNo);
    }
    public void  modifySeatNo(int newSeatNo)
    {
        this.seatNo=newSeatNo;
        //System.out.println("Seat No: "+seatNo);
    }
}

