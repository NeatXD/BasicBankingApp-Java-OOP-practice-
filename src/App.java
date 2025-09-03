public class App {
    public static void main(String[] args) throws Exception {
        User a = new User("Yazan", 1234, 12345678, 'm', 20);
        a.CreateBankAccount("987654321", a.getUserName(), 0, a);

        a.CreateSavingsAccount("67891011", "Yazan", 0, 0.05, a);

        a.getBankAccount().setBalance(1500);

        a.getSavingsAccount().setBalance(5000);

        a.getSavingsAccount().applyInterest();

        a.getUserInfo(a);
        System.out.println("------------------------------------------------------------------------------------------------");
        a.getBankAccountInfo(a);
        System.out.println("------------------------------------------------------------------------------------------------");
        a.getSavingsAccountInfo(a);
        System.out.println("------------------------------------------------------------------------------------------------");
    }
}
