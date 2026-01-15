public class bankAccount {

    private String accountHolder;
    private String accountNumber;
    private double balance;
    protected String accountStatus;

    // Constructor
    public bankAccount(String accountHolder, String accountNumber, double initialDeposit) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = initialDeposit;
        this.accountStatus = "ACTIVE";
    }

    // Getters
    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (accountStatus.equals("FROZEN")) {
            System.out.println("Account is frozen. Withdrawal not allowed.");
            return;
        }

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > 1000) {
            System.out.println("Withdrawal limit exceeded.");
        } else if (amount > balance) {
            System.out.println("Insufficient funds.");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
        }

        // Overdraft fee
        if (balance < 0) {
            balance -= 10;
            System.out.println("Overdraft fee charged: $10");
        }
    }

    // Freeze account
    public void freezeAccount() {
        accountStatus = "FROZEN";
        System.out.println("Account has been frozen.");
    }

    // Print account details
    public void printAccountDetails() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: $" + balance);
        System.out.println("Status: " + accountStatus);
        System.out.println("---------------------------");
    }
}
