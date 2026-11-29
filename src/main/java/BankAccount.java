package src.main.java;
public class BankAccount
{
    private double accountBalance = 0;

    public void deposit(double depositAmt)
    {
        if (depositAmt > 0)
            accountBalance += depositAmt;
    }

    public boolean withdraw(double withdrawAmt)
    {
        if (withdrawAmt <= accountBalance && withdrawAmt > 0)
        {
            accountBalance -= withdrawAmt;
            System.out.println("Amount withdrawed: " +withdrawAmt);
            return true;
        }

        System.out.println("Overdraft, you do not have enough to withdraw " +withdrawAmt);
        return false;
    }

    public double getBalance()
    {
        return accountBalance;
    }

}