package src.test.java;
import org.junit.jupiter.api.Test;

import src.main.java.BankAccount;

import static org.junit.jupiter.api.Assertions.*;


class BankTest
{
    @Test
    void withdraw_validAmount_reducesBalance()
    {
        BankAccount account = new BankAccount();
        account.deposit(100.0);

        boolean result = account.withdraw(40.0);

        assertTrue(result);
        assertEquals(60.0, account.getBalance(), 0.001);
    }

    @Test
    void withdraw_moreThanBalance_isRejected()
    {
        BankAccount account = new BankAccount();
        account.deposit(50.0);

        assertFalse(account.withdraw(100.0));
        assertEquals(50.0, account.getBalance(), 0.001);
    }

    @Test
    void withdraw_exactBalance_isApproved()
    {
        BankAccount account = new BankAccount();
        account.deposit(40.0);

        boolean result = account.withdraw(40.0);
        assertTrue(result);
        assertEquals(0.0, account.getBalance(), 0.001);
    }

    @Test
    void withdraw_negativeAmount_sameBal()
    {
        BankAccount account = new BankAccount();
        account.deposit(100.0);

        boolean result = account.withdraw(-10.0);

        assertFalse(result);
        assertEquals(100.0, account.getBalance(), 0.001);
    }

    @Test
    void deposit_validDeposit_increaseBalance()
    {
        BankAccount account = new BankAccount();
        account.deposit(-100.0);
        assertEquals(0.0, account.getBalance(), 0.001);
    }

    @Test
    void withdraw_zeroAmount_reject()
    {
        BankAccount account = new BankAccount();
        account.deposit(50.0);

        boolean result = account.withdraw(0.0);

        assertFalse(result);
        assertEquals(50.0, account.getBalance(), 0.001);
    }

    @Test
    void seriesOfEvents()
    {
        BankAccount account = new BankAccount();
        account.deposit(100.0);

        account.withdraw(30.0);

        account.deposit(20.0);

        assertEquals(90.0, account.getBalance(), 0.001);
    }
}