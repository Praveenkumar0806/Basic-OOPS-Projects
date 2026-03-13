package Polymorphism;

public class SavingsAcc extends BankAcc{
    public double withdraw(double withAmount)
    {

        if(getBalance()<100)
        {
            System.out.println("Minimum Balance is Compulsory 100.0 RS!..");
        }
        else
        {
            setBalance(getBalance()-withAmount);
            System.out.println("WITHDRAW SUCCESSFULLY!..");
        }

        return getBalance();
    }
}

