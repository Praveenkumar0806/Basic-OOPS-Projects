package Polymorphism;

public class BankAcc {


    private double balance;

    public double getBalance()
    {
        return balance;
    }
    public void setBalance(double amount)
    {
        this.balance=amount;
    }
    public double deposit(double desAmount)
    {
        return balance+=desAmount;
    }
    public double withdraw(double withAmount)
    {
        if(getBalance()<withAmount){
            System.out.println("Insufficient balance");
        }
        return balance-=withAmount;
    }

    void display()
    {
        System.out.println("BALANCE: "+balance);
    }
}

