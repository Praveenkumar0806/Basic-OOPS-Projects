package Inheritance;

public class CustomerMain {
    public static void main(String[] args) {
        OnlineOrder ono = new OnlineOrder("chennai", 1001, 101, "Mobile", "16-02-2026");
        System.out.println(ono.calculateTime("18-02-2026"));
    }
}


