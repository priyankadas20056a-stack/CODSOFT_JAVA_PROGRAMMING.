import java.util.Scanner;

// BankAccount class to store and manage balance
class BankAccount {
    private double balance;

    // constructor
    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    // deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("✅ Deposit successful! New Balance: " + balance);
        } else {
            System.out.println("⚠ Invalid deposit amount!");
        }
    }

    // withdraw money
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("✅ Withdrawal successful! New Balance: " + balance);
        } else if (amount > balance) {
            System.out.println("❌ Insufficient balance!");
        } else {
            System.out.println("⚠ Invalid withdrawal amount!");
        }
    }

    // check balance
    public void checkBalance() {
        System.out.println("💰 Current Balance: " + balance);
    }
}

// ATM class to provide interface
class ATM {
    private BankAccount account;
    private Scanner sc;

    // constructor
    public ATM(BankAccount account) {
        this.account = account;
        this.sc = new Scanner(System.in);
    }

    // show ATM menu
    public void showMenu() {
        int choice;
        do {
            System.out.println("\n===== ATM INTERFACE =====");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.println("\n======================================    ======================================");
            
            System.out.print("👉 Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) 
            {
                case 1:
                 System.out.println("\n======================================    ======================================\n");

                    System.out.print("Enter amount to withdraw: ");
                    double wAmt = sc.nextDouble();
                    account.withdraw(wAmt);
                    break;
                case 2:
                 System.out.println("\n======================================    ======================================\n");

                    System.out.print("Enter amount to deposit: ");
                    double dAmt = sc.nextDouble();
                    account.deposit(dAmt);
                    break;
                case 3:
                 System.out.println("\n======================================    ======================================\n");

                    account.checkBalance();
                    break;
                case 4:
                    System.out.println("\n======================================    ======================================\n");

                    System.out.println("👋 Thank you for using ATM. Goodbye!");
                    break;
                default:
                 System.out.println("\n======================================    ======================================\n");

                    System.out.println("⚠ Invalid choice. Try again!");
            }
        } while (choice != 4);
    }
}

// Main class
public class ATM_MACHINE {
    public static void main(String[] args) {
        // create user account with initial balance
        BankAccount myAccount = new BankAccount(1000);

        // create ATM and connect it with account
        ATM atm = new ATM(myAccount);

        // start ATM interface
         
        atm.showMenu();
    }
}
