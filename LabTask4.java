import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

class BankAccount {
    private int balance;
    private final AtomicInteger netChange = new AtomicInteger(0);

    public BankAccount(int initialBalance) {
        this.balance = initialBalance;
    }

    public synchronized void deposit(String clientName, int amount) {
        balance += amount;
        netChange.addAndGet(amount);
        System.out.printf("%-10s deposited  $%-4d | Current Balance: $%d%n", clientName, amount, balance);
    }

    public synchronized void withdraw(String clientName, int amount) {
        if (balance >= amount) {
            balance -= amount;
            netChange.addAndGet(-amount);
            System.out.printf("%-10s withdrew   $%-4d | Current Balance: $%d%n", clientName, amount, balance);
        } else {
            System.out.printf("%-10s failed to withdraw $%-4d (Insufficient Funds) | Balance: $%d%n",
                    clientName, amount, balance);
        }
    }

    public synchronized int getBalance() {
        return balance;
    }

    public int getNetChange() {
        return netChange.get();
    }
}

class ClientThread extends Thread {
    private final BankAccount account;
    private final Random random = new Random();

    public ClientThread(String name, BankAccount account) {
        super(name);
        this.account = account;
    }

    @Override
    public void run() {
        for (int i = 0; i < 4; i++) {
            int amount = (random.nextInt(5) + 1) * 50; // Random amount: $50 to $250
            if (random.nextBoolean()) {
                account.deposit(getName(), amount);
            } else {
                account.withdraw(getName(), amount);
            }

            try {
                Thread.sleep(30);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

public class LabTask4 {
    public static void main(String[] args) throws InterruptedException {
        int initialBalance = 1000;
        BankAccount sharedAccount = new BankAccount(initialBalance);

        Thread client1 = new ClientThread("Client-1", sharedAccount);
        Thread client2 = new ClientThread("Client-2", sharedAccount);
        Thread client3 = new ClientThread("Client-3", sharedAccount);

        client1.start();
        client2.start();
        client3.start();

        client1.join();
        client2.join();
        client3.join();

        int expectedBalance = initialBalance + sharedAccount.getNetChange();
        System.out.println("\n--- Transaction Summary ---");
        System.out.println("Initial Balance : $" + initialBalance);
        System.out.println("Net Change      : $" + sharedAccount.getNetChange());
        System.out.println("Expected Balance: $" + expectedBalance);
        System.out.println("Actual Balance  : $" + sharedAccount.getBalance());
    }
}