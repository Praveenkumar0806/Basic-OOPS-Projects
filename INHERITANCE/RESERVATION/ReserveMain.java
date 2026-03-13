package Inheritance;

public class ReserveMain {
    public static void main(String[] args)
    {
        ResortReservation resort = new ResortReservation(101,1001,"Praveen","10-10-2025","Booked");
        RailwayReservation railway = new RailwayReservation(75,1002,"Praveen","10-10-2025","Booked");
        resort.checkReserveStatus();
        railway.checkReserveStatus();
        resort.modifyDate("10-09-2025");
        resort.modifyRoomNo(102);
        railway.modifySeatNo(83);
        System.out.println();
        System.out.println("After Modify....");
        System.out.println();
        resort.checkReserveStatus();
        railway.checkReserveStatus();
    }
}

