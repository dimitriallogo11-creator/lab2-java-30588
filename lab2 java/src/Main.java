public class Main {
    public static void main(String[] args) {

        bankAccount account1 = new bankAccount(
                "Elisha Benson",
                "12345",
                500.0
        );

        account1.printAccountDetails();

        account1.deposit(200);
        account1.printAccountDetails();

        account1.withdraw(100);
        account1.printAccountDetails();

        account1.withdraw(700); // Insufficient funds

        // Loop deposits & withdrawals
        for (int i = 1; i <= 3; i++) {
            account1.deposit(50);
            account1.withdraw(30);
        }

        account1.printAccountDetails();

        // Freeze account test
        account1.freezeAccount();
        account1.withdraw(50);
    }
}