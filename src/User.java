import java.util.Scanner;

class User {
    private String name;
    private int IDNum;
    private int phoneNum;
    private char gender;
    private int age;
    private BankAccount bankAccount = null;
    private SavingsAccount savingsAccount = null;

    public SavingsAccount getSavingsAccount() {
        return savingsAccount;
    }

    public void setSavingsAccount(SavingsAccount savingsAccount) {
        this.savingsAccount = savingsAccount;
    }

    public void setBankAccount(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }

    public BankAccount getBankAccount() {
        return bankAccount;
    }

    public User(String name, int IDNum, int phoneNum, char gender, int age)
    {
        this.name = name;
        this.IDNum = IDNum;
        this.phoneNum = phoneNum;
        this.gender = gender;
        this.age = age;
    }

    public void setUserName(String name) {
        this.name = name;
    }

    public void setUserIDNum(int iDNum) {
        IDNum = iDNum;
    }

    public void setUserPhoneNum(int phoneNum) {
        this.phoneNum = phoneNum;
    }

    public void setUserGender(char gender) {
        this.gender = gender;
    }

    public void setUserAge(int age) {
        this.age = age;
    }

    public String getUserName() {
        return name;
    }

    public int getUserIDNum() {
        return IDNum;
    }

    public int getUserPhoneNum() {
        return phoneNum;
    }

    public char getUserGender() {
        return gender;
    }

    public int getUserAge() {
        return age;
    }

    public void createNewUser(User a, String name, int age, char gender, int phoneNum, int IDNum, String accountNumber,
            String accountHolderName, double balance) {

        a.setUserName(name);
        a.setUserAge(age);
        a.setUserGender(gender);
        a.setUserIDNum(IDNum);
        a.setUserPhoneNum(phoneNum);

        a.setUserName(name);
        a.setUserAge(age);
        a.setUserGender(gender);
        a.setUserIDNum(IDNum);
        a.setUserPhoneNum(phoneNum);

    }

    public void CreateBankAccount(String accountNumber, String accountHolderName, double balance, User a)
    {
        BankAccount b = new BankAccount(accountNumber, accountHolderName, balance);
        a.bankAccount = b;
    }

    public void CreateSavingsAccount(String accountNumber, String accountHolderName, double balance, double interestRate, User a)
    {
        SavingsAccount b = new SavingsAccount(accountNumber, accountHolderName, balance, interestRate);
        a.savingsAccount = b;
    }

    public void getUserInfo(User a)
    {
        System.out.println("Name: " + a.getUserName());
        System.out.println("ID: " + a.getUserIDNum());
        System.out.println("Phone: " + a.getUserPhoneNum());
        System.out.println("Age: " + a.getUserAge());
        System.out.println("Gender: " + a.getUserGender());
    }

    public void getBankAccountInfo(User a)
    {
        BankAccount b = a.bankAccount;
        System.out.println("Account number: " + b.getAccountNumber());
        System.out.println("Account Holder Name: " + b.getAccountHolderName());
        System.out.println("Account Balance: " + b.getBalance());
    }
    public void getSavingsAccountInfo(User a)
    {
        SavingsAccount b = a.savingsAccount;
        System.out.println("Account number: " + b.getAccountNumber());
        System.out.println("Account Holder Name: " + b.getAccountHolderName());
        System.out.println("Account Balance: " + b.getBalance());
        System.out.println("Interest Rate: " + b.getInterestRate());
    }

    
}
