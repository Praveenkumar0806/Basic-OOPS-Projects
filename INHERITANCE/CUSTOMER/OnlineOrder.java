package Inheritance;

public class OnlineOrder extends CustomerOrder {
    String deliveryAddress;
    int trackingId;
    String trackingSts;

    // Status array
    String[] statuses = {
            "Order Confirmed!..",
            "Order will be Packed!..",
            "Order will be Shipped!..",
            "Out for Delivery!..",
            "Order Delivered!.."
    };

    OnlineOrder(String deliveryAddress, int trackingId, int orderId, String name, String orderDate) {
        super(orderId, name, orderDate);
        this.deliveryAddress = deliveryAddress;
        this.trackingId = trackingId;
        this.trackingSts = statuses[0];
    }

    public String calculateTime(String currDate) {
        int day = passDays(currDate);

        if(day < 0) {
            trackingSts = "Current date cannot be before order date!..";
        } else {

            int index;
            if(day == 0) index = 0;
            else if(day <= 2) index = 1;
            else if(day <= 4) index = 2;
            else if(day == 5) index = 3;
            else index = 4;

            trackingSts = statuses[index];
        }

        return "ORDER DATE: " + orderDate +
                " CURRENT DATE: " + currDate +
                " STATUS: " + trackingSts;
    }
}
