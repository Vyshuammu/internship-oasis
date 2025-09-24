import java.util.*;

// 1. Transaction class
class Transaction {
    String type;
    double amount;
    Date date;
    String details;

    Transaction(String type, double amount, String details) {
        this.type = type;
        this.amount = amount;
        this.date = new Date();
        this.details = details;
    }

    @Override
    public String toString() {
        return date + " | " + type + " | " + amount + " | " + details;
    }
}

// 2. User class
class User {
    String userId;
    String pin;
    double balance;
    List<Transaction> history;

    User(String userId, String pin, double balance) {
        this.userId = userId;
        this.pin = pin;
        this.balance = balance;
        this.history = new ArrayList<>();
    }

    boolean authenticate(String enteredPin) {
        return this.pin.equals(enteredPin);
    }

    void addTransaction(String type, double amount, String details) {
        history.add(new Transaction(type, amount, details));
    }
}

// 3. Bank class (acts like database)
class Bank {
    Map<String, User> users = new HashMap<>();

    Bank() {
        // Demo users
        users.put("1001", new User("1001", "1234", 5000.0));
        users.put("1002", new User("1002", "5678", 8000.0));
    }

    User getUser(String userId) {
        return users.get(userId);
    }
}

// 4. ATM Operations
class ATMOperations {
    private User currentUser;
    private Bank bank;

    ATMOperations(User user, Bank bank) {
        this.currentUser = user;
        this.bank = bank;
    }

    void showMenu(Scanner sc) {
        boolean quit = false;

        while (!quit) {
            System.out.println("\n=== ATM Menu ===");
            System.out.println("1. Transactions History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: showHistory(); break;
                case 2: withdraw(sc); break;
                case 3: deposit(sc); break;
                case 4: transfer(sc); break;
                case 5: quit = true; System.out.println("Thank you! Goodbye."); break;
                default: System.out.println("Invalid option. Try again.");
            }
        }
    }

    void showHistory() {
        System.out.println("\n--- Transaction History ---");
        if (currentUser.history.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (Transaction t : currentUser.history) {
                System.out.println(t);
            }
        }
    }

    void withdraw(Scanner sc) {
        System.out.print("Enter amount to withdraw: ");
        double amt = sc.nextDouble();
        if (amt > currentUser.balance) {
            System.out.println("Insufficient balance.");
        } else {
            currentUser.balance -= amt;
            currentUser.addTransaction("Withdraw", amt, "Cash withdrawn");
            System.out.println("Withdrawal successful. Current balance: " + currentUser.balance);
        }
    }

    void deposit(Scanner sc) {
        System.out.print("Enter amount to deposit: ");
        double amt = sc.nextDouble();
        currentUser.balance += amt;
        currentUser.addTransaction("Deposit", amt, "Cash deposited");
        System.out.println("Deposit successful. Current balance: " + currentUser.balance);
    }

    void transfer(Scanner sc) {
        System.out.print("Enter recipient user ID: ");
        String recipientId = sc.next();
        User recipient = bank.getUser(recipientId);
        if (recipient == null) {
            System.out.println("Recipient not found.");
            return;
        }

        System.out.print("Enter amount to transfer: ");
        double amt = sc.nextDouble();
        if (amt > currentUser.balance) {
            System.out.println("Insufficient balance.");
        } else {
            currentUser.balance -= amt;
            recipient.balance += amt;

            currentUser.addTransaction("Transfer", amt, "Sent to " + recipientId);
            recipient.addTransaction("Transfer", amt, "Received from " + currentUser.userId);

            System.out.println("Transfer successful. Current balance: " + currentUser.balance);
        }
    }
}

// 5. ATM main class
public class ATMSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        System.out.println("=== Welcome to ATM ===");
        System.out.print("Enter User ID: ");
        String userId = sc.next();
        System.out.print("Enter PIN: ");
        String pin = sc.next();

        User user = bank.getUser(userId);
        if (user != null && user.authenticate(pin)) {
            System.out.println("Login successful! Hello User " + userId);
            ATMOperations ops = new ATMOperations(user, bank);
            ops.showMenu(sc);
        } else {
            System.out.println("Invalid user ID or PIN. Access Denied!");
        }

        sc.close();
    }
}
