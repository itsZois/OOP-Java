//Acccount.java

public class Account {
    private double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount) throws AccountInsufficientFundsException {
        if (amount > balance) 
            throw new AccountInsufficientFundsException("Ανεπαρκες υπολοιπο", amount - balance);
        balance -= amount;
    }

    public static void main(String[] args) {
        Account account = new Account(300);
        try {
            account.withdraw(100); //success
            account.withdraw(500); //failure
        }
        catch (AccountInsufficientFundsException e) {
            System.err.printf("%s (λειπουν %.2f)%n",e.getMessage(),e.getShortfall());
        }
    }

}
