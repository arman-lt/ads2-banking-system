import java.util.*;

public class Main {
    public static void main(String[] args) {

        BankSystem bank = new BankSystem();
        Scanner sc = new Scanner(System.in);

        // ARRAY (Task 6)
        BankAccount[] arr = {
                new BankAccount(1, "Ali", 100000),
                new BankAccount(2, "Sara", 200000),
                new BankAccount(3, "Arman", 300000)
        };

        System.out.println("=== ARRAY DATA ===");
        for (BankAccount a : arr) {
            a.display();
        }

        while (true) {
            System.out.println("\n1 Bank\n2 ATM\n3 Admin\n4 Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> bankMenu(bank);
                case 2 -> atmMenu(bank);
                case 3 -> adminMenu(bank);
                case 4 -> System.exit(0);
            }
        }
    }

    static void bankMenu(BankSystem bank) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1 Request Account\n2 Deposit\n3 Withdraw\n4 Add Bill");
        int ch = sc.nextInt();

        switch (ch) {
            case 1 -> bank.addAccount();
            case 2 -> bank.deposit();
            case 3 -> bank.withdraw();
            case 4 -> bank.addBill();
        }
    }

    static void atmMenu(BankSystem bank) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1 Balance\n2 Withdraw");
        int ch = sc.nextInt();

        System.out.print("Enter name: ");
        String name = sc.next();

        BankAccount acc = bank.findAccount(name);

        if (acc == null) {
            System.out.println("Not found");
            return;
        }

        if (ch == 1) {
            System.out.println("Balance: " + acc.getBalance());
        } else {
            bank.withdraw();
        }
    }

    static void adminMenu(BankSystem bank) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1 Process Requests\n2 View Bills\n3 Process Bill\n4 Accounts");
        int ch = sc.nextInt();

        switch (ch) {
            case 1 -> bank.processRequest();
            case 2 -> bank.showBills();
            case 3 -> bank.processBill();
            case 4 -> bank.showAccounts();
        }
    }
}