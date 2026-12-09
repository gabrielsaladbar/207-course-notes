//ignore this file, this was just practice for course notes 3  ex1
abstract class Account {

    protected double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        this.balance += amount;
    }

    public abstract boolean withdraw(double amount) ;
}

interface InterestBearing {

    void addInterest() ;
}

class ChequingAccount extends Account {

    private double overdraftLimit;

    public ChequingAccount(double balance) {
        super(balance);
    }

    public boolean withdraw(double amount) {
        if (amount > this.balance + this.overdraftLimit) {return false;}
        this.balance -= amount;
        return true;
    }

}

class SavingsAccount extends Account implements InterestBearing {

    private double rate;

    public SavingsAccount(double balance) {
        super(balance);
    }

    public boolean withdraw(double amount) {
        if (amount > this.balance) {return false;}
        this.balance -= amount;
        return true;
    }

    public void addInterest() {
        // ...
    }
}
