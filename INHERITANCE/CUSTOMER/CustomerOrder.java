package Inheritance;

public class CustomerOrder {
    int orderId;
    String name;
    String orderDate;
    CustomerOrder(int orderId, String name,String orderDate)
    {
        this.orderId=orderId;
        this.name=name;
        this.orderDate=orderDate;
    }

    public int passDays(String currDate)
    {

        String[] o=orderDate.split("-");
        int totalOrders=Integer.parseInt(o[0])+Integer.parseInt(o[1])*30+Integer.parseInt(o[2])*365;
        String[] c=currDate.split("-");
        int totalCurrs=Integer.parseInt(c[0])+Integer.parseInt(c[1])*30+Integer.parseInt(c[2])*365;
        return totalCurrs-totalOrders;
    }
}

