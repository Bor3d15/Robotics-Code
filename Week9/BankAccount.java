public class BankAccount {
    // camelCase for variables and methods 
    // PascalCase foor class names

    // Private instance field 
    private String accountHolder;
    private double balance; 

    // constructor 
    public BankAccount() {
        this.accountHolder = "Unknown";
        this.balance = 0.0;
    } 
    // Parameterized constructor 
    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance; 
    }

    // Getters 
    public String getAccountHolder() {
        return accountHolder;
    }
    
    public double getBalance() {
        return balance; 
    }

    // Setters 
    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder; 
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Error: Balance cannot be negative. Balance remains unchanged.");
        }
    }
}
