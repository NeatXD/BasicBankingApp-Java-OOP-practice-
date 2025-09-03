import java.util.Scanner;

class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance = 0;

    public double getBalance() {
        return balance;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public BankAccount(String accountNumber, String accountHolderName, double balance)
    {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public void PrintBalance()
    {
        System.out.println("Your current balance is: " + this.balance);
    }

    public void deposit(double amount)
    {
        balance = balance + amount;
        System.out.println("You current balance is: " + balance);
    }

    public void withdraw(double amount)
    {
        balance = balance - amount;
        System.out.println("Your current Balance is: " + balance);
    }


}

class SavingsAccount extends BankAccount{   

        private double interestRate;

        public void setInterestRate(double interestRate) {
            this.interestRate = interestRate;
        }

        public double getInterestRate() {
            return interestRate;
        }

        public SavingsAccount(String accountNumber, String accountHolderName, double balance, double interestRate) {
            
            super(accountNumber, accountHolderName, balance);
            this.interestRate = interestRate;

        }

        public void applyInterest()
        {
            double balance = getBalance();
            balance = balance + (balance * interestRate);
            setBalance(balance);
        }

    }
