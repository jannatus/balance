

class Account {
    int accountNumber;
    double balance;

    Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Not enough balance!");
        }
    }

    void showBalance() {
        System.out.println("Account No: " + accountNumber + " | Balance: " + balance);
    }
}

class SavingsAccount extends Account {
    double interestRate;

    SavingsAccount(int accNo, double bal, double rate) {
        super(accNo, bal);
        interestRate = rate;
    }

    void addInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        System.out.println("Interest added: " + interest);
    }
}

class CurrentAccount extends Account {
    double overdraftLimit;

    CurrentAccount(int accNo, double bal, double limit) {
        super(accNo, bal);
        overdraftLimit = limit;
    }

    void withdraw(double amount) {
        if (balance + overdraftLimit >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Overdraft limit crossed!");
        }
    }
}

public class BankExample {
    public static void main(String[] args) {
        SavingsAccount s = new SavingsAccount(101, 5000, 5);
        CurrentAccount c = new CurrentAccount(102, 2000, 1000);

        System.out.println("=== Savings Account ===");
        s.deposit(1000);
        s.addInterest();
        s.showBalance();

        System.out.println("\n=== Current Account ===");
        c.withdraw(2500);
        c.showBalance();
    }
}