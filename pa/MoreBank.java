package pa;
public class MoreBank {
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
        MoreBank a = new MoreBank();
        a.owner = "Abebe";
        a.balance = 500;

        MoreBank b = a;

        a = new MoreBank();
        a.owner = "Dawit";
        a.balance = 1000;

        System.out.println(a.owner);
        System.out.println(a.balance);

        System.out.println(b.owner);
        System.out.println(b.balance);

        MoreBank am  = new MoreBank();
        am.balance = 100;
        MoreBank ab = am;
        MoreBank ac = ab;

        ac.balance = 900;
        ab = new MoreBank();
        ab.balance = 500;

        System.out.println(am.balance);
        System.out.println(ab.balance);
        System.out.println(ac.balance);

    }
}
