import java.util.*;

public class BankSystem {

    LinkedList<BankAccount> accounts = new LinkedList<>();
    Stack<String> history = new Stack<>();
    Queue<String> billQueue = new LinkedList<>();
    Queue<BankAccount> requests = new LinkedList<>();

    Scanner sc = new Scanner(System.in);

    // 🔍 поиск аккаунта
    public BankAccount findAccount(String name) {
        for (BankAccount acc : accounts) {
            if (acc.getUsername().equals(name)) {
                return acc;
            }
        }
        return null;
    }

    // ➕ добавить аккаунт
    public void addAccount() {
        System.out.print("Enter name: ");
        String name = sc.next();
        requests.add(new BankAccount(0, name, 0));
        System.out.println("Request added!");
    }

    // 👨‍💼 обработка заявки
    public void processRequest() {
        if (!requests.isEmpty()) {
            BankAccount acc = requests.poll();
            acc = new BankAccount(accounts.size() + 1, acc.getUsername(), 0);
            accounts.add(acc);
            System.out.println("Account created: " + acc.getUsername());
        } else {
            System.out.println("No requests");
        }
    }

    // 💰 депозит
    public void deposit() {
        System.out.print("Enter name: ");
        String name = sc.next();

        BankAccount acc = findAccount(name);
        if (acc == null) {
            System.out.println("Not found");
            return;
        }

        System.out.print("Amount: ");
        double amount = sc.nextDouble();

        acc.deposit(amount);
        history.push("Deposit " + amount + " to " + name);

        System.out.println("New balance: " + acc.getBalance());
    }

    // 💸 снять деньги
    public void withdraw() {
        System.out.print("Enter name: ");
        String name = sc.next();

        BankAccount acc = findAccount(name);
        if (acc == null) {
            System.out.println("Not found");
            return;
        }

        System.out.print("Amount: ");
        double amount = sc.nextDouble();

        if (acc.withdraw(amount)) {
            history.push("Withdraw " + amount + " from " + name);
            System.out.println("Success!");
        } else {
            System.out.println("Not enough money");
        }
    }

    // 📜 история
    public void showLastTransaction() {
        if (!history.isEmpty()) {
            System.out.println("Last: " + history.peek());
        }
    }

    public void undoTransaction() {
        if (!history.isEmpty()) {
            System.out.println("Undo: " + history.pop());
        }
    }

    // ⚡ счета
    public void addBill() {
        System.out.print("Enter bill: ");
        String bill = sc.next();
        billQueue.add(bill);
    }

    public void processBill() {
        if (!billQueue.isEmpty()) {
            System.out.println("Processing: " + billQueue.poll());
        }
    }

    public void showBills() {
        System.out.println(billQueue);
    }

    // 📋 показать аккаунты
    public void showAccounts() {
        for (BankAccount acc : accounts) {
            acc.display();
        }
    }
}