package Inheritance;

public class ResortReservation extends Reservation{
    int roomNo;
    ResortReservation(int roomNo,int reserveId,String name,String date,String status)
    {
        super(reserveId,name,date,status);
        this.roomNo=roomNo;
    }
    public void checkReserveStatus()
    {
        super.checkReserveStatus();
        System.out.println("RoomNo: "+roomNo);
    }
    public void modifyRoomNo(int newRoomNo)
    {
        this.roomNo=newRoomNo;
       // System.out.println("ROOM NO: "+roomNo);
    }



}

