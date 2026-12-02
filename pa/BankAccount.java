package pa;
public class BankAccount {
    String owner;
    double balance;

    String deposit(double amount) {
        balance += amount;
        String message = "you have deposited" + amount + " BIRR";
        return message;
    }

    void display() {
        System.out.println("Name " + owner);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount bankAccount1 = new BankAccount();
        BankAccount bankAccount2 = new BankAccount();

        bankAccount1.owner = "yoseph";
        bankAccount1.balance = 500;

        bankAccount2.owner = "doctor";
        bankAccount2.balance = 10;

        bankAccount1.deposit(1000);

        BankAccount bankAccount3 = bankAccount1;
        bankAccount3.balance = 3000;

        bankAccount1.display();
        bankAccount2.display();

        // String message = bankAccount2.deposit(200);
        // System.out.println(message);
    }
}
