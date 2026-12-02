class BankAccount {
    // the super key work help the child class to access the member of the 
    // constractor of it parent class b/c constrctor don'gt inherited
    // however child constractor can call parent constractor using super()

    // and this and super cann't be in one constractor useing them in one constractor case compile time errror

    String accountHolder;
    Double balance;

    BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    void deposite(double amount) {
        balance += amount;
        System.out.println("Deposited: $ " + amount);
    }

    void withdaw(double amount) {

        if (balance < amount) {
            System.out.println("Insufficeent found");
        } else {
            balance -= amount;
            System.out.println("Withdrawd: $" + amount);
            System.out.println("Balance: $ " + balance);
        }
    }

}

class SavingAcount extends BankAccount {
    double interesRate;

    SavingAcount(String accountHolder, double balance) {
        super(accountHolder, balance);

    }

}

public class Main {

    public static void main(String[] args) {

        SavingAcount savingAcount = new SavingAcount("yoseph", 1000);

        System.out.println(savingAcount.accountHolder);

        System.out.println(savingAcount.balance);

        System.out.println(savingAcount.interesRate);

    }
}