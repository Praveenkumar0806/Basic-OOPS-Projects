package Polymorphism;

public class BankMain {
    public static void main(String[] args)
    {

        BankAcc ba = new BankAcc();
        ba.display();
        System.out.println("DEPOSIT: "+ba.deposit(2000.00));
        System.out.println("WITHDRAW: "+ba.withdraw(500.00));
        ba.display();
        System.out.println();
        SavingsAcc sa = new SavingsAcc();
        sa.deposit(50);
        sa.withdraw(60);
        System.out.println("Balance : "+sa.getBalance());
    }
}

